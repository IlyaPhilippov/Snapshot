package com.test;

import java.util.ArrayDeque;

public class UndoableStringBuilder {

    private StringBuilder data;

    private ArrayDeque<Snapshot> history;

    public UndoableStringBuilder() {
        data = new StringBuilder();
        history = new ArrayDeque<>();
    }

    public UndoableStringBuilder(String data) {
        this.data = new StringBuilder(data);
        history = new ArrayDeque<>();
    }

    public UndoableStringBuilder append(String str) {
        save();
        data.append(str);
        return this;
    }

    public void undo(){
        if(!history.isEmpty()){
            Snapshot snapShot = history.pop();
            data.replace(0, data.length(), snapShot.state);
        }
    }

    public String toString(){
        return data.toString();
    }

    private void save(){
        history.push(new Snapshot(data.toString()));
    }

    public static class Snapshot{
        final String state;

        private Snapshot(String state){
            this.state = state;
        }
    }

}
