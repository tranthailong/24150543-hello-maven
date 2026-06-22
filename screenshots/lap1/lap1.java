package vn.edu.student;

import java.util.List;

public class lap1 {

    // 1. Định nghĩa một 'Record' (Tính năng giúp tạo nhanh class dữ liệu DTO)
    public record Product(int id, String name, double price, String category) {}

    public static void main(String[] args) {

        // 2. Sử dụng 'var' để tự động suy luận kiểu dữ liệu
        var products = List.of(
                new Product(1, "Laptop ASUS", 15000000, "Electronics"),
                new Product(2, "Điện thoại iPhone", 25000000, "Electronics"),
                new Product(3, "Bàn phím cơ", 1200000, "Accessories"),
                new Product(4, "Chuột không dây", 450000, "Accessories"),
                new Product(5, "Tai nghe Sony", 3500000, "Electronics")
        );

        System.out.println("=== TẤT CẢ SẢN PHẨM ===");
        products.forEach(p -> System.out.println(p.name() + " - " + p.price() + " VND"));

        // Mức giá muốn lọc
        var priceThreshold = 1000000.0;

        // 3. Sử dụng 'Stream API' để lọc dữ liệu
        var expensiveProducts = products.stream()
                .filter(p -> p.price() > priceThreshold) // Lọc sản phẩm giá > 1,000,000
                .filter(p -> p.category().equals("Electronics")) // Lọc thêm theo danh mục đồ điện tử
                .toList(); // Thu gom lại thành một List mới

        System.out.println("\n=== SẢN PHẨM ĐIỆN TỬ CÓ GIÁ TRÊN 1 TRIỆU ===");

        // ĐÃ SỬA LỖI: Sử dụng biểu thức Lambda để in danh sách an toàn, không lo sai cú pháp
        expensiveProducts.forEach(p -> System.out.println(p));
    }
}