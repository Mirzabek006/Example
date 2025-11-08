package entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Student {
    private Long id;
    private String name;
    private Integer age;
    private Double gpa;
    private Group group;
}
