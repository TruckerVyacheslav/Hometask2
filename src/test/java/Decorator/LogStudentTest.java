package Decorator;


import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LogStudentTest {
    private static Student student;

    @BeforeAll
    public static void setup() {
        Student body = new BasicStudent("Victor", 19, Group.PM);
        student = new LogStudent(body);
    }

    @Test
    public void testLog() {
        student.getAge();
        student.getGroup();
        student.getName();
        assertEquals("Victor, 19, PM, Лог: Got age; Got group; Got name;",student.toString());
    }
}