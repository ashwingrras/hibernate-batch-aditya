package org.example.relations_with_annotations;

/*
    Relations:
    1. one to one
    2. one to many
    3. many to one
    4. many to many

    Annotations:
    1. oneToOne : Employee, Departments ( one employee have one department )

        Employee    : id, name, departmentId
        Department  : id , name

    2. oneToMany : Departments, Employee ( in one department can have many Employees )

            Employee    : id, name,
            Department  : id , name ( Finance ),  employeeId ( 1001 )
                          id , name ( Finance ),  employeeId ( 1002 )

    3. manyToOne : Student, Course ( one student have many courses, one course have many students )

                    Student : id, name ( aditya )
                    Course  : id, name ( java )
                    student_course : id, studentId, courseId
    4. joinTable : ( tableName, joinColumn, inverseColumn )
    5. joinColumn : foreign key
    6. inverseColumn :






 */
public class MainClass
{

}
