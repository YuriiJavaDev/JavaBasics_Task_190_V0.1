# User Registry Manager (JavaBasics_Task_190_V0.1)

## 📖 Description
This project demonstrates how to manage a simple user database using `HashMap`. It specifically focuses on the `remove()` method, which is essential for deleting data based on a unique key. The program confirms successful deletion by attempting to retrieve the removed record and verifying it returns `null`.

## 📋 Requirements Compliance
- **Task**: Create a `HashMap<Integer, String>` named `userRegistry`.
- **Action**: Add "Ivan" (ID: 1) and "Maria" (ID: 2).
- **Operation**: Remove the user with ID: 1.
- **Verification**: Attempt to access ID: 1 and display the result (`null`).
- **Goal**: Master data deletion and entry verification in associative arrays.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
In a `HashMap`, the `remove(Object key)` method deletes the entire key-value pair associated with the provided key. If the key is not found during a subsequent `get()` call, the map returns `null`. This behavior is a key feature of the Map interface for handling missing or deleted data.

## 📋 Expected result
```text
User with ID 1 after removal: null
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    public static void main(String[] args) {

        Map<Integer, String> userRegistry = new HashMap<>();
        userRegistry.put(1, "Ivan");
        userRegistry.put(2, "Maria");

        userRegistry.remove(1);

        String deletedUser = userRegistry.get(1);

        System.out.println("User with ID 1 after removal: " + deletedUser);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
