package ru.ablaeva.animal;

public class Cat implements Meowable{
    private String name;
    
    public Cat(String n) {
        setName(n);
    }

    public String getName() {
        return name;
    }

    public void setName(String n) {
        if (n == null || n.isBlank()) {
            throw new IllegalArgumentException("У котика должно быть имя!");
        }
        this.name = n;
    }

    @Override
    public void meow() {
        System.out.println(name +": мяу!");
    }

    @Override
    public String toString() { 
        return "Кот: " + name; 
    }
}
