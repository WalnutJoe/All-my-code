<?php
include 'connection.php';

// Fetch all users
$result = $con->query("SELECT * FROM user");
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Manage Users - Admin</title>
    <link rel="stylesheet" href="adminUsers.css">
</head>
<body>

<div class="container">
    <h1>👥 Manage Users</h1>

    <table>
        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Email</th>
            <th>Action</th>
        </tr>

        <?php while ($row = $result->fetch_assoc()) { ?>
            <tr>
                <td><?php echo $row['id']; ?></td>
                <td><?php echo $row['name']; ?></td>
                <td><?php echo $row['email']; ?></td>

                <td>
                    <a class="delete" 
                       href="admin_remove_user.php?id=<?php echo $row['id']; ?>"
                       onclick="return confirm('Are you sure you want to delete this user?')">
                       🗑 Delete
                    </a>
                </td>
            </tr>
        <?php } ?>

    </table>
</div>

</body>
</html>
