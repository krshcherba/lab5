package ru.ablaeva.study;

public class Cat {
    private String name;
    
    public Cat(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("У котика должно быть имя!");
        }
        this.name = name;
    }

    public void meow() {
        System.out.println(name +": мяу!");
    }

    @Override
    public String toString() { 
        return "Кот: " + name; 
    }
}
