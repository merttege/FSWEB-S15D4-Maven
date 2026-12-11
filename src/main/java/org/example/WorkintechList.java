package org.example;

import java.util.ArrayList;
import java.util.Collections;

public class WorkintechList extends ArrayList {
    @Override
    public boolean add(Object o){
        if (!contains(o)){
            return super.add(o);
        }
        return false;
    }
    public void sort(){
        Collections.sort(this);
    }
    public boolean remove(Object object){
        boolean removed = super.remove(object);
        sort();
        return removed;
    }
}
