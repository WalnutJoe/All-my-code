<?php
session_start();
include 'connection.php';

if ($_SERVER["REQUEST_METHOD"] == "POST") {

    $email    = $_POST['email'];
    $password = $_POST['password'];

    // Fetch user by email
    $query = $con->prepare("SELECT id, name, password FROM user WHERE email = ?");
    $query->bind_param("s", $email);
    $query->execute();
    $result = $query->get_result();

    if ($result->num_rows === 1) {

        $row = $result->fetch_assoc();

        // Verify hashed password
        if (password_verify($password, $row['password'])) {

            $_SESSION['user_id']  = $row['id'];
            $_SESSION['username'] = $row['name'];

            header("Location: index.php");
            exit();

        } else {
            $error = "❌ Incorrect password!";
        }

    } else {
        $error = "❌ No user found with this email!";
    }
}
?>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Login</title>
<link rel="stylesheet" href="login.css">
</head>
<body>

<h2>🔐 Login</h2>

<?php 
if (isset($_SESSION["message"])) { 
    echo "<p style='color:green;'>".$_SESSION['message']."</p>";
    unset($_SESSION['message']);
}
if (isset($error)) echo "<p style='color:red;'>$error</p>"; 
?>

<form method="POST">
    <input type="email" name="email" placeholder="Email" required><br>
    <input type="password" name="password" placeholder="Password" required><br>
    <button type="submit">Login</button>
</form>

<p>Don't have an account? <a href="register.php">Register</a></p>

</body>
</html>
