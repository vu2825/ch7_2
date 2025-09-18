package com.example.data;

import java.io.*;
import java.util.*;

import com.example.business.Product;

public class ProductIO {

    public static Product getProduct(String code, String filepath) {
        if (code == null || filepath == null) return null;
        File file = new File(filepath);
        if (!file.exists()) {
            // minimal fallback descriptions if file missing
            return fallback(code);
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = in.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] parts = line.split("\\|", 2);
                if (parts.length == 2) {
                    String c = parts[0].trim();
                    String d = parts[1].trim();
                    if (c.equalsIgnoreCase(code)) {
                        return new Product(c, d);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return fallback(code);
    }

    private static Product fallback(String code) {
        String desc;
        switch (code) {
            case "8601": desc = "86 (the band) - True Life Songs and Pictures"; break;
            case "pf01": desc = "Paddlefoot - The First CD"; break;
            case "pf02": desc = "Paddlefoot - The Second CD"; break;
            case "jr01": desc = "Joe Rut - Genuine Wood Grained Finish"; break;
            default: desc = code;
        }
        return new Product(code, desc);
    }
}
