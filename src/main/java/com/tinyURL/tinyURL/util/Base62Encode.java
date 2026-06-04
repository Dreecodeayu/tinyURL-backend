package com.tinyURL.tinyURL.util;

public class Base62Encode {

    private static final String allowed_char = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final int base = allowed_char.length();;
    public static String encode(Long id){
        if(id == 0){
            return String.valueOf(allowed_char.charAt(0));
        }
        StringBuilder sb = new StringBuilder();
        while(id > 0){

            int rem = (int)(id%base);
            sb.append(allowed_char.charAt(rem));
            id /= base;
        }

        return sb.reverse().toString();
    }
    public static void main(String[] args){

    }

}
