package org.java.designPatterns;


public class SingletonPattern {
    private static SingletonPattern instance;

    public static synchronized SingletonPattern getInstance(){
        if(instance == null){
            instance = new SingletonPattern();
        }
        return instance;
    }

}
