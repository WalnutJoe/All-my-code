<?php
session_start();
include 'connection.php';

// ✅ Correct session variable check
if (!isset($_SESSION['user_id'])) {
    die("You must login first.");
}

$user_id = $_SESSION['user_id'];

// ✅ Fetch only THIS user's products
$sql = "SELECT * FROM productaddition WHERE id = ?";
$query = $con->prepare($sql);

if (!$query) {
    die("SQL ERROR: " . $con->error);
}

$query->bind_param("i", $user_id);
$query->execute();
$result = $query->get_result();
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard - ShopZone</title>
    <link rel="stylesheet" href="admin_dashboard.css">
</head>
<body>

<div class="sidebar">
    <h2 class="logo">ShopZone Admin</h2>
    <a href="adminAddProducts.php">➕ Add Product</a>
    <a href="adminProducts.php">📦 My Products</a>
    <a href="remove.php">❌ Remove Product</a>
    <a href="adminUsers.php">👥 Manage Users</a>
    <a href="index.php">🏬 View Website</a>
    <a href="logout.php" class="logout">🚪 Logout</a>
</div>

<div class="main">
    <h1>Welcome, <?php echo $_SESSION['username']; ?> 👋</h1>
    <p>Select an option from the sidebar to manage your store.</p>

    <h2>Your Products</h2>
    <div class="product-list">
        <?php
        if ($result->num_rows > 0) {
            while ($row = $result->fetch_assoc()) {
                echo "<div class='product-card'>";
                echo "<h3>" . htmlspecialchars($row['name']) . "</h3>";
                echo "<p>Price: $" . htmlspecialchars($row['price']) . "</p>";
                echo "</div>";
            }
        } else {
            echo "<p>You have not added any products yet.</p>";
        }
        ?>
    </div>

    <div class="cards">
        <div class="card">
            <h3>Products</h3>
            <p>Add, edit, or remove shop items.</p>
            <a href="adminProducts.php">Manage</a>
        </div>
        <div class="card">
            <h3>Add New Product</h3>
            <p>Upload a new item to your store.</p>
            <a href="adminAddProducts.php">Add Now</a>
        </div>
        <div class="card">
            <h3>Users</h3>
            <p>View all registered users.</p>
            <a href="adminUsers.php">View</a>
        </div>
    </div>
</div>
</body>
</html>