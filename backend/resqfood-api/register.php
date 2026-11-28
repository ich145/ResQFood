<?php
header('Content-Type: application/json');

$conn = new mysqli("localhost", "root", "", "resqfood_db");
if ($conn->connect_error) {
    echo json_encode(["result" => "ERROR", "message" => "Koneksi database gagal"]);
    exit();
}

$name     = $_POST['name'] ?? '';
$email    = $_POST['email'] ?? '';
$password = $_POST['password'] ?? '';
$phone    = $_POST['phone'] ?? '';

if (empty($name) || empty($email) || empty($password)) {
    echo json_encode(["result" => "ERROR", "message" => "Nama, email, dan password wajib diisi"]);
    exit();
}

// Cek apakah email sudah pernah didaftarkan
$cek = $conn->prepare("SELECT id FROM users WHERE email = ?");
$cek->bind_param("s", $email);
$cek->execute();
if ($cek->get_result()->num_rows > 0) {
    echo json_encode(["result" => "ERROR", "message" => "Email sudah terdaftar"]);
    $cek->close();
    $conn->close();
    exit();
}
$cek->close();

// Simpan user baru
$stmt = $conn->prepare("INSERT INTO users (name, email, password, phone) VALUES (?, ?, ?, ?)");
$stmt->bind_param("ssss", $name, $email, $password, $phone);

if ($stmt->execute()) {
    echo json_encode([
        "result"  => "SUCCESS",
        "message" => "Registrasi berhasil",
        "data"    => [
            "id"    => $stmt->insert_id,
            "name"  => $name,
            "email" => $email,
            "phone" => $phone
        ]
    ]);
} else {
    echo json_encode(["result" => "ERROR", "message" => "Gagal melakukan registrasi"]);
}

$stmt->close();
$conn->close();
?>