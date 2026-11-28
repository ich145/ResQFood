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

$sql = "SELECT * FROM foods ORDER BY id DESC";
$stmt = $c->prepare($sql);
$stmt->execute();
$result = $stmt->get_result();
$array = array();

if ($result->num_rows > 0) {
    while ($row = $result->fetch_assoc()) {
        $array[] = $row;
    }
    echo json_encode(array('result' => 'SUCCESS', 'data' => $array));
} else {
    echo json_encode(array('result' => 'ERROR', 'message' => 'No data found'));
    die();
}
?>