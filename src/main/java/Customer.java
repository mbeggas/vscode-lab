class Customer {
    private String name;
    private boolean isMember;

    public Customer(String name, boolean isMember) { // ← أضف هذا
        this.name = name;
        this.isMember = isMember;
    }

    public String getName() {
        return name;
    }

    public boolean isMember() {
        return isMember;
    }
}