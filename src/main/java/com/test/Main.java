package com.test;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        UndoableStringBuilder undoableStringBuilder = new UndoableStringBuilder();
        undoableStringBuilder.append("A");
        System.out.println(undoableStringBuilder);
        undoableStringBuilder.append("B");
        System.out.println(undoableStringBuilder);
        undoableStringBuilder.append("C");
        System.out.println(undoableStringBuilder);

        undoableStringBuilder.undo();

        System.out.println(undoableStringBuilder);
    }
}
