package model;

public class Cart {
    private int cartId;
    private int userId;
    private int fruitId;
    private int quantity;
    private float fruitPrice;
    private String fruitName;

    // Getter and setter methods
    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        this.cartId = cartId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getFruitId() {
        return fruitId;
    }

    public void setFruitId(int fruitId) {
        this.fruitId = fruitId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public float getFruitPrice() {
        return fruitPrice;
    }

    public void setFruitPrice(float fruitPrice) {
        this.fruitPrice = fruitPrice;
    }

    public String getFruitName() {
        return fruitName;
    }

    public void setFruitName(String fruitName) {
        this.fruitName = fruitName;
    }

    // Constructor
    public Cart(int cartId, int userId, int fruitId, int quantity, String fruitName, float fruitPrice) {
        this.cartId = cartId;
        this.userId = userId;
        this.fruitId = fruitId;
        this.quantity = quantity;
        this.fruitName = fruitName;
        this.fruitPrice = fruitPrice;
    }
 // 默认构造函数
    public Cart() {
        // 可以在此进行默认初始化
    }

}
