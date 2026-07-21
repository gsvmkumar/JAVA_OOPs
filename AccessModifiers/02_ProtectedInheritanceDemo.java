class ProtectedParent {
    protected void show() {
        System.out.println("Protected access in inheritance");
    }
}

class ProtectedChild extends ProtectedParent {
    public static void main(String[] args) {
        new ProtectedChild().show();
    }
}