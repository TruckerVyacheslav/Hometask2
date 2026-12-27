package Adapter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;

class StudentAdapterTest {
    @Test
    public void adapterTest() {
        Student student = new BasicStudent("Ali", 19);
        Bachelor fakeBachelor = new StudentAdapter(student);

        assertNull(fakeBachelor.getGroup());
    }
}