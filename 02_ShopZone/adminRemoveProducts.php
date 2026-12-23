<?php
include 'connection.php';

// Handle deletion if 'delete' parameter exists
if(isset($_GET['delete'])){
    $id = $_GET['delete'];

    // Get the image filename
    $imgQuery = $con->query("SELECT file FROM productaddition WHERE id = $id");
    if(!$imgQuery){
        die("SQL Error: " . $con->error);
    }

    $imgData = $imgQuery->fetch_assoc();
    $imagePath = 'uploads/' . $imgData['file'];

    // Delete the image file if it exists
    if(file_exists($imagePath)){
        unlink($imagePath);
    }

    // Delete the product
    $deleteQuery = $con->query("DELETE FROM productaddition WHERE id = $id");
    if(!$deleteQuery){
        die("Error deleting product: " . $con->error);
    }
}

// Fetch all products for display
$result = $con->query("SELECT * FROM productaddition");
if(!$result){
    die("SQL Error: " . $con->error);
}
?>



<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Remove Products</title>
    <link rel="stylesheet" href="adminRemoveProducts.css">
</head>
<body>

<div class="container">
    <h1>❌ Remove Products</h1>

    <table>
        <tr>
            <th>ID</th>
            <th>Image</th>
            <th>Name</th>
            <th>Price</th>
            <th>Action</th>
        </tr>

        <?php while ($row = $result->fetch_assoc()) { ?>
            <tr>
                <td><?php echo $row['id']; ?></td>

                <td>
                    <img src="uploads/<?php echo $row['file']; ?>" class="prod-img">
                </td>

                <td><?php echo $row['name']; ?></td>

                <td>$<?php echo number_format($row['price'], 2); ?></td>

                <td>
                    <a onclick="return confirm('Are you sure you want to delete this product?');"
                       href="adminRemoveProducts.php?delete=<?php echo $row['id']; ?>"
                       class="delete-btn">🗑 Delete</a>
                </td>
            </tr>
        <?php } ?>

    </table>
</div>

</body>
</html>
