package Adapter;

record BasicBachelor(String name, int age, Group group) implements Bachelor {

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public Group getGroup() {
        return group;
    }
}
