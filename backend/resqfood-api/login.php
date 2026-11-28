<?php
header('Content-Type: application/json');

$conn = new mysqli("localhost", "root", "", "resqfood_db");
if ($conn->connect_error) {
    echo json_encode(["result" => "ERROR", "message" => "Koneksi database gagal"]);
    exit();
}

$email    = $_POST['email'] ?? '';
$password = $_POST['password'] ?? '';

if (empty($email) || empty($password)) {
    echo json_encode(["result" => "ERROR", "message" => "Email dan password wajib diisi"]);
    exit();
}

$stmt = $conn->prepare("SELECT id, name, email, phone FROM users WHERE email = ? AND password = ?");
$stmt->bind_param("ss", $email, $password);
$stmt->execute();
$res = $stmt->get_result();

if ($row = $res->fetch_assoc()) {
    echo json_encode([
        "result"  => "SUCCESS",
        "message" => "Login berhasil",
        "data"    => $row
    ]);
} else {
    echo json_encode([
        "result"  => "ERROR",
        "message" => "Email atau password salah"
    ]);
}

$stmt->close();
$conn->close();
?>