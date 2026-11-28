<?php
header('Content-Type: application/json');

$conn = new mysqli("localhost", "root", "", "resqfood_db");
if ($conn->connect_error) {
    echo json_encode(["result" => "ERROR", "message" => "Koneksi database gagal"]);
    exit();
}

$user_id       = !empty($_POST['user_id']) ? (int)$_POST['user_id'] : null;
$food_id       = $_POST['food_id'] ?? '';
$quantity      = (int)($_POST['quantity'] ?? 0);
$customer_name = $_POST['customer_name'] ?? '';
$pickup_time   = $_POST['pickup_time'] ?? '';

if (empty($food_id) || $quantity <= 0) {
    echo json_encode(["result" => "ERROR", "message" => "food_id dan quantity wajib diisi"]);
    exit();
}

$stmt = $conn->prepare("SELECT discount_price, stock FROM foods WHERE id = ?");
$stmt->bind_param("i", $food_id);
$stmt->execute();
$res = $stmt->get_result();

if (!$food = $res->fetch_assoc()) {
    echo json_encode(["result" => "ERROR", "message" => "Makanan tidak ditemukan"]);
    exit();
}
$stmt->close();

if ($food['stock'] < $quantity) {
    echo json_encode(["result" => "ERROR", "message" => "Stok tidak mencukupi"]);
    exit();
}

if (empty($customer_name) && !empty($user_id)) {
    $uStmt = $conn->prepare("SELECT name FROM users WHERE id = ?");
    $uStmt->bind_param("i", $user_id);
    $uStmt->execute();
    if ($uRow = $uStmt->get_result()->fetch_assoc()) {
        $customer_name = $uRow['name'];
    }
    $uStmt->close();
}

if (empty($customer_name)) {
    $customer_name = "Pelanggan ResQFood";
}

$total_price = $food['discount_price'] * $quantity;
$status = "pending";

$ins = $conn->prepare("INSERT INTO orders (user_id, food_id, customer_name, quantity, total_price, pickup_time, status) VALUES (?, ?, ?, ?, ?, ?, ?)");
$ins->bind_param("iisiiss", $user_id, $food_id, $customer_name, $quantity, $total_price, $pickup_time, $status);

if ($ins->execute()) {
    $order_id = $ins->insert_id;
    $upd = $conn->prepare("UPDATE foods SET stock = stock - ? WHERE id = ?");
    $upd->bind_param("ii", $quantity, $food_id);
    $upd->execute();
    $upd->close();

    echo json_encode([
        "result"      => "SUCCESS",
        "message"     => "Pesanan berhasil dibuat",
        "order_id"    => $order_id,
        "total_price" => $total_price,
        "status"      => $status
    ]);
} else {
    echo json_encode(["result" => "ERROR", "message" => "Gagal membuat pesanan"]);
}

$ins->close();
$conn->close();
?>