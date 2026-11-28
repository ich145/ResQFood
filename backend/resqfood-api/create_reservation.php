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

$merchant_id = isset($_POST['merchant_id']) ? (int)$_POST['merchant_id'] : 1;
$customer_name = isset($_POST['customer_name']) ? $_POST['customer_name'] : 'Pelanggan';
$reservation_date = isset($_POST['reservation_date']) ? $_POST['reservation_date'] : '';
$reservation_time = isset($_POST['reservation_time']) ? $_POST['reservation_time'] : '';
$guest_count = isset($_POST['guest_count']) ? (int)$_POST['guest_count'] : 0;

if (empty($reservation_date) || empty($reservation_time) || $guest_count <= 0) {
    echo json_encode(array('result' => 'ERROR', 'message' => 'Tanggal, jam, dan jumlah tamu wajib diisi'));
    die();
}

$sql = "INSERT INTO reservations (merchant_id, customer_name, reservation_date, reservation_time, guest_count) VALUES (?, ?, ?, ?, ?)";
$stmt = $c->prepare($sql);
$stmt->bind_param("isssi", $merchant_id, $customer_name, $reservation_date, $reservation_time, $guest_count);

if ($stmt->execute()) {
    echo json_encode(array(
        'result' => 'SUCCESS',
        'message' => 'Reservasi berhasil disimpan',
        'reservation_id' => $c->insert_id
    ));
} else {
    echo json_encode(array('result' => 'ERROR', 'message' => 'Gagal menyimpan reservasi'));
}
?>