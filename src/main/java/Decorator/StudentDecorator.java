package Decorator;

class StudentDecorator implements Student {
    private final Student inner;

    public StudentDecorator(Student inner) {
        this.inner = inner;
    }

    @Override
    public String getName() {
        return inner.getName();
    }

    @Override
    public int getAge() {
        return inner.getAge();
    }

    @Override
    public Group getGroup() {
        return inner.getGroup();
    }

    @Override
    public String toString() {
        return inner.toString();
    }
}
