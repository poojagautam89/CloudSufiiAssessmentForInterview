package org.example;

public class Child extends Parent{
    private int height;
    
    public Child(int height){
        super(); // Parent class का default constructor call करना
        this.height=height;
    }
    
    public Child(int height, int weight){
        super(height, weight); // Parent class का parameterized constructor call करना
        this.height = height;
    }
    
    public void say(){
        System.out.println("i am child class");
        System.out.println("my height is "+height);
        
        // Parent class का method call करने के तरीके:
        
        // Method 1: Direct call (यदि method public है)
        super.displayInfo(); // Parent class का displayInfo method call करना
        
        // Method 2: यदि आपको parent class का कोई specific method call करना है
        // super.methodName();
    }
    
    // Child class में अपना method जो parent method को call करता है
    public void callParentMethod(){
        System.out.println("Calling parent method from child:");
        super.displayInfo(); // Parent का method call
    }

    public static void main(String[] args) {
        // Example usage
        Child child1 = new Child(150);
        child1.say(); // Child का method जो parent method भी call करता है
        
        System.out.println("\n---");
        
        Child child2 = new Child(160, 60);
        child2.callParentMethod(); // सिर्फ parent method call करना
    }
}
