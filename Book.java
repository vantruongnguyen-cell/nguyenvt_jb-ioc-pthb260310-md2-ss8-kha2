package BaiKha2;

public class Book {
    // 1. Khai báo các thuộc tính (biến thành viên)
    String title;
    String author;
    double price;

    // 2. Constructor nhận 3 tham số trùng tên với thuộc tính
    public Book(String title, String author, double price) {
        // Sử dụng từ khóa this để phân biệt:
        // this.title là thuộc tính của lớp (biến thành viên)
        // title là giá trị truyền vào từ tham số (biến cục bộ)
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public static void main(String[] args) {
        // 3. Tạo ít nhất một đối tượng Book
        Book myBook = new Book("Lap trinh Java", "Nguyen Van A", 150000.0);

        // 4. In thông tin theo định dạng yêu cầu
        System.out.println("Title: " + myBook.title +
                ", Author: " + myBook.author +
                ", Price: " + myBook.price);
    }
}