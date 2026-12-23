package com.korai.study05.domain.student.mapper;

import com.korai.study05.domain.student.entity.Student;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface StudentMapper {
    int insert(Student student);
}
