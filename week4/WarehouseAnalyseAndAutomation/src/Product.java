public class Product {
    private int id;
    private String name;
    private String category;
    private int stock;
    private int minStock;

    public Product(int id, String name, String category, int stock, int minStock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.stock = stock;
        this.minStock = minStock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getStock() {
        return stock;
    }

    public int getMinStock() {
        return minStock;
    }

    @Override
    public String toString() {
        return "id=" + id + " name=" + name +
                " category=" + category  +
                " stock=" + stock +
                " minStock=" + minStock;
    }
}
