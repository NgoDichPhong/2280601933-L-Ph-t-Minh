package com.hutech.demo.controller;

import com.hutech.demo.model.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;

@Controller
public class HomeController {

    @GetMapping("/")
    public String hello(Model model) {

        // ===== CÂU 1 =====
        Product p = new Product(
                1,
                "MacBook Pro M3",
                42000000,
                3,
                "Laptop",
                true
        );

        // ===== CÂU 2 =====
        List<Product> products = new ArrayList<>();

        products.add(new Product(1, "MacBook Pro M3", 42000000, 3, "Laptop", true));
        products.add(new Product(2, "Dell XPS 13", 35000000, 5, "Laptop", true));
        products.add(new Product(3, "iPhone 15 Pro", 33000000, 10, "Phone", true));
        products.add(new Product(4, "Samsung S24 Ultra", 31000000, 0, "Phone", false));
        products.add(new Product(5, "AirPods Pro", 6500000, 15, "Accessories", true));
        products.add(new Product(6, "Magic Mouse", 2500000, 8, "Accessories", true));

        // ===== CÂU 3 =====
        List<Map<String, Object>> namePriceList = new ArrayList<>();

        for (Product item : products) {
            Map<String, Object> map = new HashMap<>();
            map.put("name", item.getName());
            map.put("price", item.getPrice());
            namePriceList.add(map);
        }

        // ===== CÂU 4 - SẢN PHẨM CÒN HÀNG =====
        List<Product> inStockProducts = new ArrayList<>();

        for (Product item : products) {
            if (item.getQuantity() > 0) {
                inStockProducts.add(item);
            }
        }

        // ===== CÂU 5 =====
        boolean hasExpensiveProduct = false;

        for (Product item : products) {
            if (item.getPrice() > 30000000) {
                hasExpensiveProduct = true;
                break;
            }
        }

        // ===== CÂU 6 =====
        boolean allAccessoriesAvailable = true;

        for (Product item : products) {
            if (item.getCategory().equals("Accessories")) {
                if (!item.isAvailable()) {
                    allAccessoriesAvailable = false;
                    break;
                }
            }
        }

        // ===== CÂU 7 =====
        double totalInventoryValue = 0;

        for (Product item : products) {
            totalInventoryValue += item.getPrice() * item.getQuantity();
        }

        // ===== CÂU 8 =====
        List<String> productInfoList = new ArrayList<>();

        for (Product item : products) {
            String status = item.isAvailable() ? "Đang bán" : "Ngừng bán";
            productInfoList.add(
                    item.getName() + " - " + item.getCategory() + " - " + status
            );
        }

        // ===== CÂU 9 =====
        List<Map<String, Object>> productPropertiesList = new ArrayList<>();

        for (Product item : products) {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("id", item.getId());
            map.put("name", item.getName());
            map.put("price", item.getPrice());
            map.put("quantity", item.getQuantity());
            map.put("category", item.getCategory());
            map.put("isAvailable", item.isAvailable());

            productPropertiesList.add(map);
        }

        // ===== CÂU 10 =====
        List<String> sellingAndInStockNames = new ArrayList<>();

        for (Product item : products) {
            if (item.isAvailable() && item.getQuantity() > 0) {
                sellingAndInStockNames.add(item.getName());
            }
        }

        model.addAttribute("message", "Lê Phát Minh - aka Ngô Dịch Phong - 2280601933");
        model.addAttribute("product", p);               // Câu 1
        model.addAttribute("products", products);       // Câu 2
        model.addAttribute("namePriceList", namePriceList); // Câu 3
        model.addAttribute("inStockProducts", inStockProducts); // Câu 4
        model.addAttribute("hasExpensiveProduct", hasExpensiveProduct); // Câu 5
        model.addAttribute("allAccessoriesAvailable", allAccessoriesAvailable); // Câu 6
        model.addAttribute("totalInventoryValue", totalInventoryValue); // Câu 7
        model.addAttribute("productInfoList", productInfoList); // Câu 8
        model.addAttribute("productPropertiesList", productPropertiesList); // Câu 9
        model.addAttribute("sellingAndInStockNames", sellingAndInStockNames); // Câu 10

        return "home/home";
    }
}
