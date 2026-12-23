<?php
session_start();
include 'connection.php';

// Fetch all products from productaddition table
$productQuery = $con->query("SELECT * FROM productaddition ORDER BY id DESC");
if (!$productQuery) {
    die("SQL Error: " . $con->error);
}
?>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>ShopZone</title>
  <link rel="stylesheet" href="index.css">
</head>
<body>

  <!-- HEADER -->
  <header>
    <div class="logo">🛍️ ShopZone</div>
    <nav>
      <ul class="nav-links">
        <li><a href="index.php">Home</a></li>
        <li><a class="active" href="products.php">Products</a></li>
        <li><a href="about.php">About</a></li>
        <?php if(isset($_SESSION['user_id'])): ?>
          <!-- User is logged in - Show dropdown menu -->
          <li class="user-menu">
            <button class="username-btn">
              👤 <?php echo htmlspecialchars($_SESSION['username']); ?> ▼
            </button>
            <div class="user-dropdown">
              <a href="adminDashboard.php">Admin Dashboard</a>
              <a href="profile.php">My Profile</a>
              <a href="logout.php">Logout</a>
            </div>
          </li>
        <?php else: ?>
          <!-- User is not logged in -->
          <li><a href="login.php">Sign In</a></li>
          <li><a href="register.php">Register</a></li>
        <?php endif; ?>
      </ul>
    </nav>
  </header>

  <!-- SLIDER -->
  <div class="poster">
    <div class="slider-container">
      <img class="slider" src="https://www.asus.com/WebsitesBanner/CAen/banners/rilie2ndhjcccq0j/rilie2ndhjcccq0j-0_0_desktop_0_2X.jpg?webp">
      <img class="slider" src="https://forumstatic.oneplusmobile.com/opforum-gl/upload/backend/banner/image/2025/10/13/1970698666029088775.png?x-ocs-process=image/format,webp">
    </div>
  </div>

  <!-- PRODUCTS GRID -->
  <main>
    <div class="products-container">
      <?php while($row = $productQuery->fetch_assoc()): ?>
        <div class="product">
          <img src="uploads/<?php echo htmlspecialchars($row['file']); ?>" alt="<?php echo htmlspecialchars($row['name']); ?>">
          <h3><?php echo htmlspecialchars($row['name']); ?></h3>
          <p><?php echo htmlspecialchars(substr($row['description'], 0, 80)) . '...'; ?></p>
          <p><strong>$<?php echo number_format($row['price'], 2); ?></strong></p>
          <div class="buttons">
            <a href="product.php?id=<?php echo $row['id']; ?>" class="buy-btn">Buy</a>
          </div>
        </div>
      <?php endwhile; ?>
    </div>
  </main>

  <!-- FOOTER -->
  <footer>
    <div class="ower-info">
      <p>@ShopZone</p>
      <p>Gurveer X Harry</p>
    </div>
    <div class="social-links">
      <a href="https://www.facebook.com/"><img src="https://png.pngtree.com/png-clipart/20200224/original/pngtree-facebook-icon-vector-free-download-png-image_5228741.jpg" alt="Facebook"></a>
      <a href="https://mail.google.com/"><img src="https://i.pinimg.com/736x/a1/d1/4b/a1d14ba7881740c8c3e428a75132a2ae.jpg" alt="Gmail"></a>
      <a href="https://www.instagram.com/"><img src="https://img.freepik.com/premium-psd/instagram-logo_971166-164438.jpg?semt=ais_hybrid&w=740&q=80" alt="Instagram"></a>
    </div>
  </footer>

</body>
</html>