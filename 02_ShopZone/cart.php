<?php
session_start();
error_reporting(E_ALL);
ini_set('display_errors', 1);

include 'connection.php';

// Ensure cart exists
if (!isset($_SESSION['cart'])) {
    $_SESSION['cart'] = [];
}

// Handle POST requests
if ($_SERVER['REQUEST_METHOD'] === 'POST') {

    // Add product
    if (isset($_POST['product_id'])) {
        $product_id = intval($_POST['product_id']);
        $quantity = isset($_POST['quantity']) ? intval($_POST['quantity']) : 1;

        $stmt = $con->prepare("SELECT * FROM productaddition WHERE id = ?");
        $stmt->bind_param("i", $product_id);
        $stmt->execute();
        $product = $stmt->get_result()->fetch_assoc();

        if (!$product) die("Product not found");

        if (isset($_SESSION['cart'][$product_id])) {
            $_SESSION['cart'][$product_id]['quantity'] += $quantity;
        } else {
            $_SESSION['cart'][$product_id] = [
                'name' => $product['name'],
                'price' => $product['price'],
                'quantity' => $quantity,
                'file' => $product['file']
            ];
        }

        header("Location: cart.php");
        exit();
    }

    // Update quantities
    if (isset($_POST['update'])) {
        foreach ($_POST['quantities'] as $id => $qty) {
            if (isset($_SESSION['cart'][$id])) {
                $_SESSION['cart'][$id]['quantity'] = max(1, intval($qty));
            }
        }
        header("Location: cart.php");
        exit();
    }

    // Remove item
    if (isset($_POST['remove_id'])) {
        $remove_id = $_POST['remove_id'];
        unset($_SESSION['cart'][$remove_id]);
        header("Location: cart.php");
        exit();
    }

    // Clear cart
    if (isset($_POST['clear_cart'])) {
        $_SESSION['cart'] = [];
        header("Location: cart.php");
        exit();
    }
}
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Shopping Cart - ShopZone</title>
    <link rel="stylesheet" href="cart.css">
</head>
<body>

<div class="cart-container">
    <div class="cart-header">
        <h1>Your Shopping Cart</h1>
        <a href="index.php" class="btn btn-continue">← Continue Shopping</a>
    </div>

    <?php if (empty($_SESSION['cart'])): ?>
        <div class="empty-cart">
            <h2>Your cart is empty</h2>
            <p>Browse our products and add some items to your cart!</p>
            <a href="index.php">Start Shopping</a>
        </div>
    <?php else: ?>
        <form method="POST" action="cart.php">
            <?php 
            $subtotal = 0;
            $total_items = 0;
            ?>
            
            <?php foreach ($_SESSION['cart'] as $id => $item): ?>
                <div class="cart-item">
                    <img src="uploads/<?php echo htmlspecialchars($item['file']); ?>" 
                         alt="<?php echo htmlspecialchars($item['name']); ?>" 
                         class="item-image">
                    
                    <div class="item-details">
                        <div class="item-name"><?php echo htmlspecialchars($item['name']); ?></div>
                        <div class="item-price">$<?php echo number_format($item['price'], 2); ?></div>
                    </div>
                    
                    <div class="quantity-controls">
                        <label>Qty:</label>
                        <input type="number" 
                               name="quantities[<?php echo $id; ?>]" 
                               value="<?php echo $item['quantity']; ?>" 
                               min="1" 
                               class="quantity-input">
                    </div>
                    
                    <div class="item-total">
                        $<?php echo number_format($item['price'] * $item['quantity'], 2); ?>
                    </div>
                    
                    <button type="submit" 
                            name="remove_id" 
                            value="<?php echo $id; ?>" 
                            class="remove-btn">
                        Remove
                    </button>
                </div>
                
                <?php 
                $subtotal += $item['price'] * $item['quantity'];
                $total_items += $item['quantity'];
                ?>
            <?php endforeach; ?>
            
            <div class="cart-actions">
                <button type="submit" name="update" class="btn btn-update">Update Cart</button>
                <button type="submit" name="clear_cart" class="btn btn-clear" 
                        onclick="return confirm('Are you sure you want to clear your cart?')">
                    Clear Cart
                </button>
            </div>
        </form>
        
        <div class="cart-summary">
            <div class="summary-row">
                <span>Items (<?php echo $total_items; ?>):</span>
                <span>$<?php echo number_format($subtotal, 2); ?></span>
            </div>
            <div class="summary-row">
                <span>Shipping:</span>
                <span>$0.00</span>
            </div>
            <div class="summary-row">
                <span>Tax:</span>
                <span>$<?php echo number_format($subtotal * 0.1, 2); ?></span>
            </div>
            <div class="summary-row total">
                <span>Total:</span>
                <span>$<?php echo number_format($subtotal * 1.1, 2); ?></span>
            </div>
            
            <div class="cart-actions">
                <a href="index.php" class="btn btn-continue">Continue Shopping</a>
                <a href="checkout.php" class="btn btn-checkout">Proceed to Checkout</a>
            </div>
        </div>
    <?php endif; ?>
</div>

</body>
</html>