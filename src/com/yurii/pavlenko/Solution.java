package com.yurii.pavlenko;

import java.util.HashMap;
import java.util.Map;

/**
 * User registry simulation demonstrating record removal from a HashMap.
 */
public class Solution {

    public static void main(String[] args) {
        // Initialize the user registry map
        Map<Integer, String> userRegistry = new HashMap<>();

        // Populate the registry with users
        userRegistry.put(1, "Ivan");
        userRegistry.put(2, "Maria");

        // Remove the user with ID 1 (Ivan)
        userRegistry.remove(1);

        // Attempt to retrieve the deleted user to verify removal
        String deletedUser = userRegistry.get(1);

        // Output the result (should be null)
        System.out.println("User with ID 1 after removal: " + deletedUser);
    }
}