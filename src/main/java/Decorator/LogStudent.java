package Decorator;

class LogStudent extends StudentDecorator {

    private String log;

    public LogStudent(Student inner) {
        super(inner);
        log = "";
    }

    @Override
    public String getName() {
        log += " Got name;";
        return super.getName();
    }

    @Override
    public int getAge() {
        log += " Got age;";
        return super.getAge();
    }

    @Override
    public Group getGroup() {
        log += " Got group;";
        return super.getGroup();
    }

    @Override
    public String toString() {
        return super.toString() + ", Лог:" + log;
    }
}
