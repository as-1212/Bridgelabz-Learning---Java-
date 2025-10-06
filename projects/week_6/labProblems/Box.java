class Box {
    void pack() {
        System.out.println("Packing box");
    }
    void unpack() {
        System.out.println("Unpacking box");
    }
}

class GiftBox extends Box {
    @Override
    void pack() {
        super.pack();
        System.out.println("Adding ribbon and decoration");
    }
    @Override
    void unpack() {
        super.unpack();
        System.out.println("Unwrapping gift wrap");
    }

    public static void main(String[] args) {
        GiftBox gb = new GiftBox();
        gb.pack();
        gb.unpack();
    }
}
