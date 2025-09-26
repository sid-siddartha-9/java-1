import java.util.*;
class Product 
{
   int id;
   String name;

   public Product(int id,String name)
   {
        this.name = name;
        this.id = id;
   }

   public String toString() {
    return "Product ID: " + id + ", Product Name: " + name;
}
}
public class que_30 {
    public static void main(String[] args) 
    {
        LinkedList<Product> prodList = new LinkedList<>();
        prodList.add(new Product(1,"Laptop"));
        prodList.add(new Product(2, "Phone"));
        prodList.add(new Product(3, "Tablet"));
        prodList.add(new Product(4, "book"));
        prodList.add(new Product(5, "mouse"));
        prodList.add(new Product(6, "keypad"));

        Scanner sc = new Scanner(System.in);
        Boolean found;
        int prodId;

        while (true) 
        {
            System.out.println("\n1. Search Product\n2. Update Product\n3. Delete Product\n4. Display Products\n5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: 
                    System.out.println("Enter the product id to be searched : ");
                    prodId = sc.nextInt();
                    found = false;
                    for(Product p : prodList)
                    {
                        if(p.id == prodId)
                        {
                            System.out.println("Product found "+p);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Product not found.");
                    }
                    break;
                
                case 2:
                    System.out.println("Enter the product id which you want to update : ");
                    prodId = sc.nextInt();
                    found = false;
                    for(Product p : prodList)
                    {
                        if(p.id == prodId)
                        {
                            System.out.println("Enter the prduct name to be modify : ");
                            String prodName = sc.next();
                            p.name = prodName;
                            System.out.println("Product updated successfully.");
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Product not found.");
                    }
                    break;

                case 3:
                    System.out.println("Enter the product id to Delete : ");
                    prodId = sc.nextInt();
                    found = false;
                    Iterator<Product> iterator = prodList.iterator();
                    while(iterator.hasNext())
                    {
                        if(prodId == iterator.next().id)
                        {
                            iterator.remove();
                            System.out.println("Product deleted successfully.");
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Product not found.");
                    }
                    break;

                case 4:
                    System.out.println("Product list : ");
                    for(Product p : prodList)
                    {
                        System.out.println(p);
                    }
                break;
            
                default:
                    break;
            }
        }
    }
}
