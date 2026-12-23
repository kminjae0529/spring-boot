package com.korai.study05.domain.student.dto;

import com.korai.study05.domain.student.entity.Student;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateStudentRequest {
    private int studentId;
    private String name;
    private int age;
    private String address;

    //프론트로부터 받은 객체 toStudent로 변환하기
    public Student toStudent(){
        return new Student(0, name, age, address);
    }
}
