class CloneCreation implements Cloneable {
    @Override
    protected CloneCreation clone() throws CloneNotSupportedException {
        return (CloneCreation) super.clone();
    }

    public static void main(String[] args) throws Exception {
        CloneCreation original = new CloneCreation();
        CloneCreation copy = original.clone();
        System.out.println(original != copy);
    }
}