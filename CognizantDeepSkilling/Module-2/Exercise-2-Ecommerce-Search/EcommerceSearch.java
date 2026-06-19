public class EcommerceSearch{
    static class Product{
        int productId;
        String productName;
        String category;

        Product(int productId, String productName, String category){
            this.productId = productId;
            this.productName = productName;
            this.category = category;
        }

        @Override
        public String toString(){
            return "Product ID: " + productId + ", Product Name: "+ productName + ", Category: "+category;
        }
    }

    public static Product linearSearch(Product[] products, int targetID){
        for(Product product:products){
            if(product.productId == targetID){
                return product;
            }
        }
        return null;        
    }

    public static Product binarySearch(Product[] products, int targetID){
        int low = 0;
        int high = products.length - 1;

        while(low <= high){
            int mid = low+(high-low) / 2;

            if(products[mid].productId == targetID){
                return products[mid];
            }

            if(products[mid].productId < targetID){
                low = mid+1;
            } else{
                high = mid-1;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Product[] products = {
                new Product(101, "Laptop", "Electronics"),
                new Product(102, "Mobile", "Electronics"),
                new Product(103, "Shoes", "Fashion"),
                new Product(104, "Watch", "Accessories"),
                new Product(105, "Book", "Education")
        };

        int searchId = 104;

        System.out.println("===== Linear Search =====");

        Product linearResult = linearSearch(products, searchId);

        if(linearResult != null){
            System.out.println("Product Found");
            System.out.println(linearResult);
        } else{
            System.out.println("Product not found");
        }

        System.out.println("===== Binary Search =====");
        
        Product binaryResult = binarySearch(products, searchId);

        if(binaryResult != null){
            System.out.println("Product Found");
            System.out.println(binaryResult);
        } else{
            System.out.println("Product not found");
        }

        System.out.println("\n===== ANALYSIS =====");

        System.out.println("Linear Search:");
        System.out.println("Best Case  : O(1)");
        System.out.println("Average Case : O(n)");
        System.out.println("Worst Case : O(n)");

        System.out.println();

        System.out.println("Binary Search:");
        System.out.println("Best Case  : O(1)");
        System.out.println("Average Case : O(log n)");
        System.out.println("Worst Case : O(log n)");

        System.out.println();

        System.out.println("Conclusion:");
        System.out.println(
                "Binary Search is more suitable for large e-commerce platforms " +
                "because it provides faster searching on sorted data with O(log n) complexity."
        );
    }
}