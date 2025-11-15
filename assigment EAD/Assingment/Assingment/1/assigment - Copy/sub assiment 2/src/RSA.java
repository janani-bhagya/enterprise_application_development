class RSA implements Encryptable {
    @Override
    public String encrypt(String data) {
        if (data == null || data.isEmpty()) {
            throw new IllegalArgumentException("Data cannot be null or empty for encryption");
        }
        return "RSA Encrypted: " + data;
    }

    @Override
    public String decrypt(String encryptedData) {
        if (encryptedData == null || !encryptedData.startsWith("RSA Encrypted: ")) {
            throw new IllegalArgumentException("Invalid RSA encrypted data");
        }
        return encryptedData.replace("RSA Encrypted: ", "");
    }
}
