package murach.business;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.Locale; // <--- 1. BẠN PHẢI THÊM DÒNG NÀY

public class Product implements Serializable {
    private String code;
    private String description;
    private double price;

    public Product() {}

    public Product(String code, String description, double price) {
        this.code = code;
        this.description = description;
        this.price = price;
    }

    public void setCode(String code) { this.code = code; }
    public String getCode() { return code; }

    public void setDescription(String description) { this.description = description; }
    public String getDescription() { return description; }

    public void setPrice(double price) { this.price = price; }
    public double getPrice() { return price; }

    // --- ĐÂY LÀ CHỖ CẦN SỬA ---
    public String getPriceCurrencyFormat() {
        // Thêm Locale.US vào trong ngoặc để ép buộc dùng tiền Đô la Mỹ
        NumberFormat currency = NumberFormat.getCurrencyInstance(Locale.US);
        return currency.format(price);
    }
}