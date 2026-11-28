<?php
header('Content-Type: application/json');

$conn = new mysqli("localhost", "root", "", "resqfood_db");
if ($conn->connect_error) {
    echo json_encode(["result" => "ERROR", "message" => "Koneksi database gagal"]);
    exit();
}

$id = $_GET['id'] ?? '';
if (empty($id)) {
    echo json_encode(["result" => "ERROR", "message" => "Parameter id wajib diisi"]);
    exit();
}

$stmt = $conn->prepare("SELECT 
            f.id, 
            f.merchant_id, 
            m.name AS merchant_name, 
            m.address AS merchant_address,
            m.distance_km,
            f.name, 
            f.description, 
            f.category,
            f.original_price, 
            f.discount_price, 
            f.stock, 
            f.pickup_start,
            f.pickup_end,
            f.image_url 
        FROM foods f
        LEFT JOIN merchants m ON f.merchant_id = m.id
        WHERE f.id = ?");
$stmt->bind_param("i", $id);
$stmt->execute();
$res = $stmt->get_result();

if ($row = $res->fetch_assoc()) {
    echo json_encode([
        "result" => "SUCCESS",
        "data"   => $row
    ]);
} else {
    echo json_encode([
        "result"  => "ERROR",
        "message" => "Makanan tidak ditemukan"
    ]);
}

$stmt->close();
$conn->close();
?>