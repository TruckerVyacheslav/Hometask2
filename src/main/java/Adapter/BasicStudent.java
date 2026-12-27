package Adapter;

record BasicStudent(String name, int age) implements Student {

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }
}
