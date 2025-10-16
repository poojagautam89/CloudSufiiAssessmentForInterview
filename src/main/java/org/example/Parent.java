package org.example;

public abstract class Parent {
    private int height;
    private int weight;

    public Parent(){

    }

    public Parent(int height, int weight) {
        this.height = height;
        this.weight = weight;
    }

    // Concrete method in parent class
    public void displayInfo(){
        System.out.println("Parent Info - Height: " + height + ", Weight: " + weight);
    }

    public abstract void say();
}
