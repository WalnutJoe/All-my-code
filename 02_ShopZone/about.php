<?php
session_start();
?>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>About - ShopZone</title>
  <link rel="stylesheet" href="products.css">
  <style>
    main {
      display: flex;
      justify-content: center;
      align-items: flex-start;
      margin: 3rem auto;
      padding: 0 1rem;
    }

    .about-block {
      background: white;
      max-width: 900px;
      width: 100%;
      padding: 2.5rem 2rem;
      border-radius: 12px;
      box-shadow: 0 8px 25px rgba(0,0,0,0.12);
      text-align: left;
    }

    .about-block h1 {
      font-size: 2rem;
      margin-bottom: 1rem;
      text-align: center;
    }

    .about-block h3 {
      font-size: 1.4rem;
      margin-top: 1.5rem;
      margin-bottom: 0.6rem;
      color: #2d3748;
    }

    .about-block p {
      font-size: 1rem;
      line-height: 1.6;
      color: #4a5568;
      margin-bottom: 1rem;
    }

    @media (max-width: 768px) {
      .about-block {
        padding: 2rem 1.2rem;
      }
    }
  </style>
</head>
<body>

  <!-- HEADER -->
  <header>
    <div class="logo">🛍️ ShopZone</div>
    <nav>
      <ul class="nav-links">
        <li><a href="index.php">Home</a></li>
        <li><a href="products.php">Products</a></li>
        <li><a class="active" href="about.php">About</a></li>
        <?php if(isset($_SESSION['user_id'])): ?>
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
          <li><a href="login.php">Sign In</a></li>
          <li><a href="register.php">Register</a></li>
        <?php endif; ?>
      </ul>
    </nav>
  </header>

  <!-- MAIN CONTENT -->
  <main>
    <div class="about-block">
      <h1>About ShopZone</h1>
      <p>
        This website is a student e-commerce project created for the <strong>COSC213</strong> course.  
        The project demonstrates skills in PHP, MySQL, HTML, CSS, and responsive design, while keeping the interface clean and functional.
      </p>
      <p>
        It includes features such as user registration and login, a product listing page with responsive layout, 
        and consistent styling throughout the site. The project is designed as a practical student assignment.
      </p>

      <h3>Authors</h3>
      <p><strong>Author 1:</strong> Student of COSC213 – N/A</p>
      <p><strong>Author 2:</strong> Student of COSC213 – N/A</p>
    </div>
  </main>

</body>
</html>
