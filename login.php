<?php
session_start();

// Database Connection
$host = "localhost";
$user = "root";
$password = "";
$database = "taxi_booking";

$conn = mysqli_connect($host, $user, $password, $database);

if (!$conn) {
    die("Database Connection Failed: " . mysqli_connect_error());
}

// Get Form Data
$username = $_POST['username'];
$password = $_POST['password'];

// Check Login
$sql = "SELECT * FROM users WHERE username=? AND password=?";

$stmt = mysqli_prepare($conn, $sql);

mysqli_stmt_bind_param($stmt, "ss", $username, $password);

mysqli_stmt_execute($stmt);

$result = mysqli_stmt_get_result($stmt);

if (mysqli_num_rows($result) > 0) {

    $_SESSION['username'] = $username;

    header("Location: dashboard.php");
    exit();

} else {

    echo "<script>
            alert('Invalid Username or Password');
            window.location='login.html';
          </script>";

}

mysqli_close($conn);

?>