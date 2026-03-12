import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List<Product> products = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do{
            System.out.println("""
                    ========= PRODUCT MANAGEMENT SYSTEM =========
                    1. Thêm sản phẩm mới
                    2. Hiển thị danh sách sản phẩm
                    3. Cập nhật số lượng theo ID
                    4. Xóa sản phẩm đã hết hàng
                    5. Thoát chương trình
                    =============================================
                    """);
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:{
                    System.out.print("Nhập id: ");
                    int id = Integer.parseInt(sc.nextLine());

                    Product pro = products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
                    if (pro != null) {
                        throw new InvalidProductException("Trùng ID!");
                    }

                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();

                    System.out.print("Nhập giá: ");
                    double price = Double.parseDouble(sc.nextLine());

                    System.out.print("Nhập so luong: ");
                    int quantity = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập thể loại: ");
                    String category = sc.nextLine();

                    Product newProduct = new Product(category, quantity, price, name, id);
                    products.add(newProduct);
                    System.out.println("Thêm thành công!");

                    break;
                }

                case 2:{
                    if(products.isEmpty()){
                        System.out.println("Danh sách rỗng");
                    }else{
                        System.out.println("Danh sách: ");
                        for(Product p : products){
                            System.out.println(p.toString());
                        }
                    }

                    break;
                }

                case 3:{
                    if(products.isEmpty()){
                        System.out.println("Danh sách rỗng");
                    }else{
                        System.out.print("Nhập id muốn câp nhật: ");
                        int id = Integer.parseInt(sc.nextLine());

                        Product pro = products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
                        if (pro == null) {
//                            System.out.println("Không tồn tại ID!");
                            throw new InvalidProductException("Không tồn tại ID!");
//                            break;
                        }

                        System.out.print("Nhập tên: ");
                        String name = sc.nextLine();

                        System.out.print("Nhập giá: ");
                        double price = Double.parseDouble(sc.nextLine());

                        System.out.print("Nhập so luong: ");
                        int quantity = Integer.parseInt(sc.nextLine());

                        System.out.print("Nhập thể loại: ");
                        String category = sc.nextLine();

                        Product newProduct = new Product(category, quantity, price, name, id);
                        products.set(pro.getId(), newProduct);
                        System.out.println("Sửa thành công!");
                    }

                    break;
                }

                case 4:{
                    if(products.isEmpty()){
                        System.out.println("Danh sách rỗng");
                    }else{
                        System.out.print("Nhập id muốn xóa: ");
                        int id = Integer.parseInt(sc.nextLine());

                        Product pro = products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
                        if (pro == null) {
                            throw new InvalidProductException("Không tồn tại ID!");
//                            System.out.println("Không tồn tại ID!");
//                            break;
                        }
                        products.remove(pro);
                        System.out.println("Xóa thành công!");
                    }
                    break;
                }

                case 5:{
                    System.out.println("Thoát!");
                    break;
                }
                default:{
                    System.out.println("Lựa chọn không hợp lệ!");
                }
            }
        }while(choice != 5);

    }

    public static int checkID (int id) throws InvalidProductException{
        Product pro = products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
        if (pro != null) {
            throw new InvalidProductException("Trùng ID!");
        }

        return 1;
    }
}