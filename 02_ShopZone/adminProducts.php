<?php
include 'connection.php';

// 👉 Use the correct table name
$result = $con->query("SELECT * FROM productaddition");

// Debug SQL error
if (!$result) {
    die("SQL ERROR: " . $con->error);
}
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>All Products - Admin</title>
    <link rel="stylesheet" href="adminProducts.css">
</head>
<body>

<div class="container">
    <h1>📦 All Products</h1>
    <a href="adminAddProducts.php" class="add-btn">➕ Add New Product</a>

    <table>
        <tr>
            <th>ID</th>
            <th>Image</th>
            <th>Name</th>
            <th>Price</th>
            <th>Description</th>
            <th>Action</th>
        </tr>

        <?php while ($row = $result->fetch_assoc()) { ?>
            <tr>
                <td><?php echo $row['id']; ?></td>

                <td>
                    <img src="uploads/<?php echo $row['file']; ?>" alt="" class="prod-img">
                </td>

                <td><?php echo $row['name']; ?></td>

                <td>$<?php echo number_format($row['price'], 2); ?></td>

                <td class="desc">
                    <?php echo substr($row['description'], 0, 50); ?>...
                </td>

                <td>
                    <a href="adminEditProducts.php?id=<?php echo $row['id']; ?>" class="edit">✏ Edit</a>
                    <a href="adminRemoveProducts.php?id=<?php echo $row['id']; ?>" class="delete"
                       onclick="return confirm('Are you sure you want to delete this product?')">🗑 Delete</a>
                </td>
            </tr>
        <?php } ?>

    </table>
</div>

</body>
</html>
