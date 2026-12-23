<?php
session_start();
include 'connection.php';

// If product ID is missing
if (!isset($_GET['id'])) {
    die("Product ID not provided.");
}

$id = $_GET['id'];

// Fetch product data
$sql = "SELECT * FROM productaddition WHERE id = $id";
$result = $con->query($sql);

if ($result->num_rows == 0) {
    die("Product not found!");
}

$product = $result->fetch_assoc();

// Update Logic
if (isset($_POST['update'])) {

    $name = $_POST['name'];
    $price = $_POST['price'];
    $desc = $_POST['description'];
    $old_image = $product['file'];

    // Image upload logic
    if (!empty($_FILES['image']['name'])) {
        $new_image = time() . "_" . basename($_FILES['file']['name']);
        $target = "uploads/" . $new_image;

        if (move_uploaded_file($_FILES['file']['tmp_name'], $target)) {

            // Delete old image if exists
            if (file_exists("uploads/" . $old_image)) {
                unlink("uploads/" . $old_image);
            }

        } else {
            die("Error uploading new image.");
        }

    } else {
        $new_image = $old_image; // keep old image
    }

    // Update SQL
    $update_sql = "UPDATE productaddition 
                   SET name='$name', price='$price', description='$desc', file='$new_image'
                   WHERE id=$id";

    if ($con->query($update_sql)) {
        echo "<script>alert('Product updated successfully!'); window.location='adminProducts.php';</script>";
    } else {
        echo "Update Failed: " . $con->error;
    }
}
?>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Product</title>
    <link rel="stylesheet" href="adminEditProducts.css">
</head>
<body>

<div class="container">
    <h1>✏ Edit Product</h1>

    <form method="POST" enctype="multipart/form-data">

        <label>Product Name</label>
        <input type="text" name="name" value="<?php echo $product['name']; ?>" required>

        <label>Price ($)</label>
        <input type="number" step="0.01" name="price" value="<?php echo $product['price']; ?>" required>

        <label>Description</label>
        <textarea name="description" required><?php echo $product['description']; ?></textarea>

        <label>Current Image</label>
        <img src="uploads/<?php echo $product['file']; ?>" width="120" style="display:block; margin-bottom:10px;">

        <label>Upload New Image (optional)</label>
        <input type="file" name="file">

         <button type="submit" name="update" class="btn">Update Product</button>
        <a href="adminProducts.php" class="back-btn">Cancel</a>

    </form>
</div>

</body>
</html>
