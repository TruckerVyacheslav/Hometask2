package Adapter;

class StudentAdapter implements Bachelor {
    private final Student student;

    StudentAdapter(Student student) {
        this.student = student;
    }

    @Override
    public String getName() {
        return student.getName();
    }

    @Override
    public int getAge() {
        return student.getAge();
    }

    @Override
    public Group getGroup() {
        return null;
    }
}
