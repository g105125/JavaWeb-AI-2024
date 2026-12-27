package org.example.tlias.utils;

public class CurrentHolder {
    private static final ThreadLocal<Integer> CURRENT_LOCAL =new ThreadLocal<>();

    public static Integer getCurrentId(){
        return CURRENT_LOCAL.get();
    }

    public static void setCurrentId(Integer id){
        CURRENT_LOCAL.set(id);
    }

    public static void remove(){
        CURRENT_LOCAL.remove();
    }
}
