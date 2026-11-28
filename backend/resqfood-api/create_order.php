<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=utf-8");

try {
    $c = new mysqli("127.0.0.1", "root", "", "resqfood_db");
} catch (Exception $e) {
    $info = array(
        "result" => "ERROR",
        "message" => $e->getMessage()
    );
    echo json_encode($info);
    die();
}

$food_id = isset($_POST['food_id']) ? (int)$_POST['food_id'] : 0;
$quantity = isset($_POST['quantity']) ? (int)$_POST['quantity'] : 0;
$customer_name = isset($_POST['customer_name']) ? $_POST['customer_name'] : 'Pelanggan';

if ($food_id <= 0 || $quantity <= 0) {
    echo json_encode(array('result' => 'ERROR', 'message' => 'Food ID dan quantity wajib diisi'));
    die();
}

// Cek harga dan stok makanan
$sqlCek = "SELECT price, quantity FROM foods WHERE id = ?";
$stmtCek = $c->prepare($sqlCek);
$stmtCek->bind_param("i", $food_id);
$stmtCek->execute();
$resCek = $stmtCek->get_result();

if ($resCek->num_rows == 0) {
    echo json_encode(array('result' => 'ERROR', 'message' => 'Makanan tidak ditemukan'));
    die();
}

$food = $resCek->fetch_assoc();
if ($food['quantity'] < $quantity) {
    echo json_encode(array('result' => 'ERROR', 'message' => 'Stok makanan tidak cukup'));
    die();
}

$total_price = $food['price'] * $quantity;

// Simpan ke tabel orders
$sqlInsert = "INSERT INTO orders (food_id, customer_name, quantity, total_price) VALUES (?, ?, ?, ?)";
$stmtInsert = $c->prepare($sqlInsert);
$stmtInsert->bind_param("isii", $food_id, $customer_name, $quantity, $total_price);

if ($stmtInsert->execute()) {
    // Kurangi stok di tabel foods
    $sqlUpdate = "UPDATE foods SET quantity = quantity - ? WHERE id = ?";
    $stmtUpdate = $c->prepare($sqlUpdate);
    $stmtUpdate->bind_param("ii", $quantity, $food_id);
    $stmtUpdate->execute();

    echo json_encode(array(
        'result' => 'SUCCESS',
        'message' => 'Order berhasil dibuat',
        'order_id' => $c->insert_id,
        'total_price' => $total_price
    ));
} else {
    echo json_encode(array('result' => 'ERROR', 'message' => 'Gagal membuat order'));
}
?>