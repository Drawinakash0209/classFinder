package lk.classfinder.api.dto;

import lk.classfinder.api.entity.Class.ClassLanguage;
import lk.classfinder.api.entity.Class.ClassType;
import lombok.Data;

@Data
public class ClassRequestDTO {

    private String title;
    private String subject;
    private String grade;
    private String location;
    private String timeAndDays;
    private double price;
    private String description;

    // FIX: Changed field name and type to match the Class entity
    private ClassType classType;

    // FIX: Changed field name to match the Class entity
    private ClassLanguage classLanguage;

    private Long teacherId;
}
