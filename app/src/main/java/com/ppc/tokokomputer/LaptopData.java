package com.ppc.tokokomputer;

import java.util.ArrayList;

public class LaptopData {
    public static ArrayList<Laptop> getLaptopList() {
        ArrayList<Laptop> laptops = new ArrayList<>();

        laptops.add(new Laptop(
                "Lenovo",
                "ThinkPad X1 Carbon Gen 10",
                4.5,
                25000000,
                15,
                "Laptop bisnis premium dengan performa tinggi dan bodi ringan dari serat karbon.",
                "Intel Core i7-1260P",
                "16GB LPDDR5",
                "1TB SSD NVMe",
                "14\" WUXGA (1920x1200)",
                "Intel Iris Xe Graphics",
                "Windows 11 Pro",
                "57Wh",
                "1.12 kg",
                "2023",
                "2x Thunderbolt 4, 2x USB-A 3.2, HDMI 2.0, Audio Jack",
                "Wi-Fi 6E, Bluetooth 5.2"
        ));

        laptops.add(new Laptop(
                "ASUS",
                "ROG Zephyrus G14",
                4.7,
                28000000,
                8,
                "Laptop gaming 14 inci yang powerful dengan desain compact dan performa maksimal.",
                "AMD Ryzen 9 6900HS",
                "16GB DDR5",
                "1TB SSD NVMe",
                "14\" QHD (2560x1600) 120Hz",
                "NVIDIA GeForce RTX 3060 6GB",
                "Windows 11 Home",
                "76Wh",
                "1.65 kg",
                "2023",
                "2x USB-C 3.2, 2x USB-A 3.2, HDMI 2.0, MicroSD Card Reader",
                "Wi-Fi 6E, Bluetooth 5.2"
        ));

        laptops.add(new Laptop(
                "Apple",
                "MacBook Air M2",
                4.8,
                19000000,
                20,
                "MacBook Air terbaru dengan chip M2, desain tipis dan ringan, baterai tahan lama.",
                "Apple M2 (8-core)",
                "8GB Unified Memory",
                "256GB SSD",
                "13.6\" Liquid Retina (2560x1664)",
                "Apple 8-core GPU",
                "macOS Ventura",
                "52.6Wh",
                "1.24 kg",
                "2022",
                "2x Thunderbolt 4 / USB 4, MagSafe 3",
                "Wi-Fi 6, Bluetooth 5.0"
        ));

        laptops.add(new Laptop(
                "Dell",
                "XPS 13 Plus",
                4.6,
                23000000,
                12,
                "Laptop ultrabook dengan desain modern, layar InfinityEdge dan performa tinggi.",
                "Intel Core i7-1280P",
                "16GB LPDDR5",
                "512GB SSD",
                "13.4\" UHD+ (3840x2400)",
                "Intel Iris Xe Graphics",
                "Windows 11 Home",
                "60Wh",
                "1.26 kg",
                "2023",
                "2x Thunderbolt 4, Audio Jack",
                "Wi-Fi 6E, Bluetooth 5.2"
        ));

        laptops.add(new Laptop(
                "HP",
                "Spectre x360 14",
                4.4,
                21000000,
                10,
                "Laptop convertible 2-in-1 dengan layar sentuh OLED dan desain premium.",
                "Intel Core i7-1255U",
                "16GB LPDDR4x",
                "1TB SSD",
                "13.5\" OLED (3000x2000)",
                "Intel Iris Xe Graphics",
                "Windows 11 Home",
                "66Wh",
                "1.36 kg",
                "2023",
                "2x Thunderbolt 4, 1x USB-A, HDMI, MicroSD",
                "Wi-Fi 6E, Bluetooth 5.2"
        ));

        laptops.add(new Laptop(
                "Acer",
                "Swift 5",
                4.3,
                15000000,
                18,
                "Laptop ultraportable dengan bodi magnesium-aluminium yang ringan.",
                "Intel Core i5-1240P",
                "8GB LPDDR5",
                "512GB SSD",
                "14\" WUXGA (1920x1200)",
                "Intel Iris Xe Graphics",
                "Windows 11 Home",
                "56Wh",
                "1.2 kg",
                "2023",
                "2x Thunderbolt 4, 2x USB-A, HDMI",
                "Wi-Fi 6E, Bluetooth 5.2"
        ));

        return laptops;
    }

    public static ArrayList<Laptop> getLaptopsByBrand(String brand) {
        ArrayList<Laptop> allLaptops = getLaptopList();
        ArrayList<Laptop> filteredLaptops = new ArrayList<>();

        for (Laptop laptop : allLaptops) {
            if (laptop.getVendor().equalsIgnoreCase(brand)) {
                filteredLaptops.add(laptop);
            }
        }

        return filteredLaptops;
    }

    public static ArrayList<Laptop> getPromoLaptops() {
        ArrayList<Laptop> allLaptops = getLaptopList();
        // Ambil 3 laptop pertama sebagai promo
        return new ArrayList<>(allLaptops.subList(0, Math.min(3, allLaptops.size())));
    }
}