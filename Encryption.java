
package PasswordManager;

class Encryption {
    public static String encrypt(String password) {
    
        return new StringBuilder(password).reverse().toString(); 
    }

    public static String decrypt(String encrypted) {
        return new StringBuilder(encrypted).reverse().toString();
    }
}

