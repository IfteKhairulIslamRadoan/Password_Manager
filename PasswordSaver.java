
package PasswordManager;

import java.util.HashMap;
public class PasswordSaver {
  private HashMap<String, String> credentials = new HashMap<>();

    public void addCredential(String site, String password) {
        credentials.put(site, Encryption.encrypt(password));
    }

    public void deleteCredential(String site) {
        credentials.remove(site);
    }

    public String getPassword(String site) {
        if (credentials.containsKey(site)) {
            return Encryption.decrypt(credentials.get(site));
        }
        return null;
    }

    public void listCredentials() {
        for (String site : credentials.keySet()) {
            System.out.println("Site: " + site + " | Password: " + getPassword(site));
        }
    }  
}
