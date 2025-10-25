package todo;

import java.util.ArrayList;
import java.util.List;

public class TodoList {
     List todoList = new ArrayList<TodoItem>();

    public TodoList(){}

     public void addToList(TodoItem input){

              input.setId(todoList.size());
              todoList.add(input);

     }
     public void rmList(int id){
         if (!todoList.isEmpty()){
              todoList.remove(id);
         }
     }

     @Override
     public String toString() {
          return "TodoList:\n" +  todoList ;
     }

     public boolean isEmpty(){
         return todoList.isEmpty();
     }
}
