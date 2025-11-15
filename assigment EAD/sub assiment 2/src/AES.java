class AES implements Encryptable {
    @Override
    public String encrypt(String data) {
        if (data == null || data.isEmpty()) {
            throw new IllegalArgumentException("Data cannot be null or empty for encryption");
        }
        return "AES Encrypted: " + data;
    }

    @Override
    public String decrypt(String encryptedData) {
        if (encryptedData == null || !encryptedData.startsWith("AES Encrypted: ")) {
            throw new IllegalArgumentException("Invalid AES encrypted data");
        }
        return encryptedData.replace("AES Encrypted: ", "");
    }
}
