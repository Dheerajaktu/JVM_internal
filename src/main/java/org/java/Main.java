package org.java;


public class Main {
    public static void main(String[] args) {

        System.out.print("Hello and welcome from Main Class....");

        while(true){
            createNewObjects();
        }
    }

    static void createNewObjects(){
        System.out.println("Creating New Objects....");

        for(int i = 0; i<10000; i++){
            DummObject dummObject = new DummObject();
        }
        System.out.println("Finished Creating New Objects...");

    }
}