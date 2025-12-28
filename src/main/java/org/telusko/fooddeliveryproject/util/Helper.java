package org.telusko.fooddeliveryproject.util;

import java.util.UUID;

public class Helper {

    public static String generateRandomID() {
        return UUID.randomUUID().toString();
    }


}