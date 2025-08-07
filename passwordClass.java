
package PasswordManager;

class passwordClass {
    public static boolean isValidStructure(String password){
        if(password.length() >=8){
            return true;
        }else{
            return false;
        }
    }
}
