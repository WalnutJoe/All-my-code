<?php
session_start();

// Destroy ALL session data
session_unset();
session_destroy();

// Redirect to login page (or homepage)
header("Location: login.php");
exit();
?>
