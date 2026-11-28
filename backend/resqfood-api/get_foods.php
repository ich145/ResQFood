<?php
header('Content-Type: application/json');

$conn = new mysqli("localhost", "root", "", "resqfood_db");
if ($conn->connect_error) {
    echo json_encode(["result" => "ERROR", "message" => "Koneksi database gagal"]);
    exit();
}

$sql = "SELECT 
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
        ORDER BY f.id DESC";

$res = $conn->query($sql);
$data = [];

while ($row = $res->fetch_assoc()) {
    $data[] = $row;
}

echo json_encode([
    "result" => "SUCCESS",
    "data"   => $data
]);

$conn->close();
?>