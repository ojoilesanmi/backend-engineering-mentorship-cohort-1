package com.cohort;


import com.cohort.taskmanager.model.Task;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Task> tasks = new ArrayList<>();

        tasks.add(new Task(1L, "Vote buying"));
        tasks.add(new Task(2L, "Vote buying attempt"));
        tasks.add(new Task(3L, "Vote buying conversion"));

        tasks.get(1).markAsCompleted();

        for(Task task : tasks) {
            System.out.println(task.getTitle() + " | Completed: " + task.isCompleted());
        }


    }
}