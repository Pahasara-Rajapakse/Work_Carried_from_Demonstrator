package Question_02;

public class TestCompanyProduct {
    public static void main(String[] args){
        TestCompanyProduct test = new TestCompanyProduct();
        HeaderCompany header = new HeaderCompany(5);

        test.loadData(header);

        System.out.println("______________This is the answer of part A____________");
        System.out.println();

        String productNorth = test.bestSellingProductInNorth(header);
        String productSouth = test.bestSellingProductInSouth(header);
        String productEast = test.bestSellingProductInEast(header);

        if (productNorth != null && productSouth != null && productEast != null) {
            System.out.println("Best Selling Product in North: " + productNorth);
            System.out.println("Best Selling Product in South: " + productSouth);
            System.out.println("Best Selling Product in East : " + productEast);
        }else{
            System.out.println("Best Selling Product is NOT FOUND");
        }


        System.out.println("\n\n______________This is the answer of part B____________");
        System.out.println();

        String Bestproduct = test.overallBestSellingProduct(header);
        if (Bestproduct != null) {
            System.out.println("Best Selling Product in the first quarter: " + Bestproduct);
        }else{
            System.out.println("Best Selling Product is NOT FOUND");
        }

        header.traversalList();

    }

    public void loadData(HeaderCompany hCompany){
        String productName[] = {"Product A", "Product B", "Product C", "Product D"};
        int north[] = {1450, 5678, 2987, 829};
        int south[] = {467, 4829, 270, 1500};
        int east[] = {3800, 2791, 6983, 29};

        for(int a = 0; a < productName.length; a++){
            Product product  = new Product();
            product.productName = productName[a];
            product.north = north[a];
            product.south = south[a];
            product.east = east[a];
            hCompany.insertLast(product);
        }
    }

    // Find the bestselling product in each region.

    // Find the bestselling product in north.
    public String bestSellingProductInNorth(HeaderCompany header){
        if(header.IsListEmpty()) {
            System.out.println("The list is empty.");
            return null;
        }

        Product bestProductNorth = header.ProductArray[0];
        for(int i = 1; i <= header.position; i++) {
            if(header.ProductArray[i].north > bestProductNorth.north) {
                bestProductNorth = header.ProductArray[i];
            }
        }

        return bestProductNorth.productName;
    }

    // Find the bestselling product in South.
    public String bestSellingProductInSouth(HeaderCompany header){
        if(header.IsListEmpty()) {
            System.out.println("The list is empty.");
            return null;
        }

        Product bestProductSouth = header.ProductArray[0];
        for(int i = 1; i <= header.position; i++) {
            if(header.ProductArray[i].south > bestProductSouth.south) {
                bestProductSouth = header.ProductArray[i];
            }
        }

        return bestProductSouth.productName;
    }

    // Find the bestselling product in east.
    public String bestSellingProductInEast(HeaderCompany header){
        if(header.IsListEmpty()) {
            System.out.println("The list is empty.");
            return null;
        }

        Product bestProductEast = header.ProductArray[0];
        for(int i = 1; i <= header.position; i++) {
            if(header.ProductArray[i].east > bestProductEast.east) {
                bestProductEast = header.ProductArray[i];
            }
        }

        return bestProductEast.productName;
    }

    // Determine the overall best-selling product in the first quarter.
    public String overallBestSellingProduct(HeaderCompany header){
        if (header.IsListEmpty()) {
            System.out.println("The list is empty.");
            return null;
        }

        Product bestProduct = header.ProductArray[0];
        for (int i = 1; i <= header.position; i++) {
            if (header.ProductArray[i].north + header.ProductArray[i].south + header.ProductArray[i].east >
                    bestProduct.north + bestProduct.south + bestProduct.east) {
                bestProduct = header.ProductArray[i];
            }
        }

        return bestProduct.productName;
    }

}
