<?php
session_start();
include 'connection.php';

// Check if admin is logged in
if (!isset($_SESSION['user_id'])) {
    echo "
    <h2>You are not logged in ❌</h2>
    <a href='login.php' style='padding:10px 20px; background:black; color:white; text-decoration:none; border-radius:5px;'>Login</a>
    ";
    exit();
}

// Handle Add Product Form Submission
if (isset($_POST['add_product'])) {

    $name = $_POST['name'];
    $price = $_POST['price'];
    $description = $_POST['description'];

    // Handle file upload
    if (isset($_FILES['file']) && $_FILES['file']['error'] === 0) {
        $file_name = time() . '_' . $_FILES['file']['name'];
        $target = "uploads/" . $file_name;
        if (!move_uploaded_file($_FILES['file']['tmp_name'], $target)) {
            $error = "Failed to upload image!";
        }
    } else {
        $error = "Please select an image!";
    }

    if (!isset($error)) {
        $stmt = $con->prepare("INSERT INTO productaddition (name, price, description, file) VALUES (?, ?, ?, ?)");
        $stmt->bind_param("sdss", $name, $price, $description, $file_name);
        if ($stmt->execute()) {
            $success = "Product added successfully!";
        } else {
            $error = "Database error: " . $con->error;
        }
    }
}

// Handle Delete Product
if (isset($_GET['delete_id'])) {
    $delete_id = $_GET['delete_id'];

    // Get image file to delete
    $res = $con->query("SELECT file FROM productaddition WHERE id = $delete_id");
    if ($res && $res->num_rows > 0) {
        $row = $res->fetch_assoc();
        if (file_exists("uploads/" . $row['file'])) {
            unlink("uploads/" . $row['file']);
        }
    }

    // Delete from DB
    $con->query("DELETE FROM productaddition WHERE id = $delete_id");
    header("Location: adminAddProducts.php");
    exit();
}

// Fetch all products
$products = $con->query("SELECT * FROM productaddition");
?>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Admin - Add Products</title>
    <link rel="stylesheet" href="productAdd.css">
</head>
<body>
    <center>
<div class="container">

    <h1>➕ Add New Product</h1>

    <?php if (isset($error)) echo "<p style='color:red;'>$error</p>"; ?>
    <?php if (isset($success)) echo "<p style='color:green;'>$success</p>"; ?>

    <form method="POST" enctype="multipart/form-data">
        <input type="text" name="name" placeholder="Product Name" required><br>
        <input type="number" step="0.01" name="price" placeholder="Price" required><br>
        <textarea name="description" placeholder="Description" required></textarea><br>
        <input type="file" name="file" accept="image/*" required><br>
        <button type="submit" name="add_product">Add Product</button>
    </form>

    <h2>📦 Existing Products</h2>
    <table border="1" cellpadding="10" cellspacing="0">
        <tr>
            <th>ID</th>
            <th>Image</th>
            <th>Name</th>
            <th>Price</th>
            <th>Description</th>
            <th>Action</th>
        </tr>

        <?php while ($row = $products->fetch_assoc()) { ?>
            <tr>
                <td><?php echo $row['id']; ?></td>
                <td><img src="uploads/<?php echo $row['file']; ?>" width="80" alt=""></td>
                <td><?php echo $row['name']; ?></td>
                <td>$<?php echo number_format($row['price'], 2); ?></td>
                <td><?php echo substr($row['description'], 0, 50); ?>...</td>
                <td>
                    <a href="adminAddProducts.php?delete_id=<?php echo $row['id']; ?>"
                       onclick="return confirm('Are you sure?')">🗑 Delete</a>
                </td>
            </tr>
        <?php } ?>

    </table>
</div>
        </center>
</body>
</html>
