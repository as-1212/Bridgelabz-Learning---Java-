class Tool {
    private String privateField = "Private Info";
    protected String protectedField = "Protected Info";
    public String publicField = "Public Info";

    public String getPrivateField() {
        return privateField;
    }
}

class Hammer extends Tool {
    void display() {
        // System.out.println(privateField); // ❌ Not accessible
        System.out.println(protectedField); // ✅ Accessible
        System.out.println(publicField);    // ✅ Accessible
        System.out.println(getPrivateField()); // ✅ Via getter
    }

    public static void main(String[] args) {
        Hammer h = new Hammer();
        h.display();
    }
}
