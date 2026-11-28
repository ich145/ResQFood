<?php
header('Content-Type: application/json');

$conn = new mysqli("localhost", "root", "", "resqfood_db");
if ($conn->connect_error) {
    echo json_encode(["result" => "ERROR", "message" => "Koneksi database gagal"]);
    exit();
}

$user_id       = $_GET['user_id'] ?? '';
$customer_name = $_GET['customer_name'] ?? '';

$baseSql = "SELECT 
                o.id,
                o.user_id,
                o.food_id,
                f.name AS food_name,
                m.name AS merchant_name,
                o.customer_name,
                o.quantity,
                o.total_price,
                o.pickup_time,
                o.status,
                o.created_at
            FROM orders o
            LEFT JOIN foods f ON o.food_id = f.id
            LEFT JOIN merchants m ON f.merchant_id = m.id";

if (!empty($user_id)) {
    $stmt = $conn->prepare($baseSql . " WHERE o.user_id = ? ORDER BY o.id DESC");
    $stmt->bind_param("i", $user_id);
} elseif (!empty($customer_name)) {
    $stmt = $conn->prepare($baseSql . " WHERE o.customer_name = ? ORDER BY o.id DESC");
    $stmt->bind_param("s", $customer_name);
} else {
    $stmt = $conn->prepare($baseSql . " ORDER BY o.id DESC");
}

$stmt->execute();
$res = $stmt->get_result();
$data = [];

while ($row = $res->fetch_assoc()) {
    $data[] = $row;
}

echo json_encode([
    "result" => "SUCCESS",
    "data"   => $data
]);

$stmt->close();
$conn->close();
?>