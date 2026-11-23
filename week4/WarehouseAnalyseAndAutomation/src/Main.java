void main() {
 Product product1 = new Product(1, "Table", "Furniture", 2, 1);
 Product product2 = new Product(2, "Chair", "Furniture", 1, 4);
 Product product3 = new Product(3, "Hammer", "Tool", 10, 1);
 Product product4 = new Product(4, "Shovel", "Tool", 5, 1);
 Product product5 = new Product(5, "TV", "Electronic", 50, 1);
 Product product6 = new Product(6, "PC", "Electronic", 0, 1);


 InventoryAnalyzer inventoryAnalyzer = new InventoryAnalyzer(new ArrayList<>(List.of(product1, product2, product3, product4, product5, product6)));

 System.out.println(inventoryAnalyzer.findLowStock());

 System.out.println(inventoryAnalyzer.groupByCategory());

 System.out.println(inventoryAnalyzer.countProductsByCategory());

 System.out.println(inventoryAnalyzer.generateRestockReport());



}
