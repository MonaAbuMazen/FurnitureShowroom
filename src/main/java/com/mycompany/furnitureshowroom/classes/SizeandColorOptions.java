/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.furnitureshowroom.classes;

import java.util.Arrays;
import java.util.Map;

/**
 *
 * @author Home
 */
public class SizeandColorOptions {
    
    private static final String[] BEDS = {"Single", "Double", "Queen", "King"};
    private static final String[] WARDROBE = {"2-Door", "3-Door", "4-Door"};
    private static final String[] SEATING = {"4-Seater", "6-Seater", "7-Seater", "8-Seater", "L-Shape"};
    private static final String[] SMALL = {"Small", "Medium", "Large", "Standard"};
    
    
    public static final Map<String, String[]> SIZES = Map.ofEntries(
    
            Map.entry("Kids Bed", BEDS),
            Map.entry("Adult Bed", BEDS),
            Map.entry("Wardrobe", WARDROBE),
            Map.entry("Sofa Set", SEATING),
            Map.entry("Dining Set", SEATING),
            Map.entry("Dining Table", SEATING),
            Map.entry("NightStand", SMALL),
            Map.entry("Dining Chairs", SMALL),
            Map.entry("Kitchen Cabinet Set", SMALL),
            Map.entry("Coffee Table", SMALL)
    
    );
    
    public static final String[] Colors = {"brown", "black", "white", "gray", "beige"};
    
    public static String[] sizesFor(String category){
        
        return SIZES.getOrDefault(category, new String[0]);
        
    }
    
    public static boolean isValidSize(String category, String size){
        
        return Arrays.asList(sizesFor(category)).contains(size);
        
    }
    
}
