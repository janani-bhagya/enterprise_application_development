public class Main {
    public static void main(String[] args) {
        try {
            Encryptable aes = new AES();
            Encryptable rsa = new RSA();

            String aesEncrypted = aes.encrypt("SecretMessage");
            System.out.println(aesEncrypted);
            System.out.println(aes.decrypt(aesEncrypted));

            String rsaEncrypted = rsa.encrypt("SecretMessage");
            System.out.println(rsaEncrypted);
            System.out.println(rsa.decrypt(rsaEncrypted));
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}