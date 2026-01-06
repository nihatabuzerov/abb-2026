package lesson2.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Car {

    private String name;
    private String color;
    private int speed;
    private int id;
    private String dbCode;

    public Car() {
        this.color = color;
        this.speed = speed;
        this.name = name;
        this.id = id;
    }


}


