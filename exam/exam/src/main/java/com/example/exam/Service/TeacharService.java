package com.example.exam.Service;

import com.example.exam.Model.Teatchar;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TeacharService {
    ArrayList<Teatchar>teatcharArrayList=new ArrayList<>();


    public  ArrayList<Teatchar> get(){
        return teatcharArrayList;
    }
    public void add(Teatchar teatchar){
        teatcharArrayList.add(teatchar);
    }

    public boolean update(String id,Teatchar teatchar){
        for (int i=0;i<teatcharArrayList.size();i++){
            if (teatcharArrayList.get(i).getId().equals(id)){
                teatcharArrayList.set(i,teatchar);
                return true;
            }
        }return false;
    }
    public boolean delete(String id ){
        for (int i=0;i<teatcharArrayList.size();i++){
            if (teatcharArrayList.get(i).getId().equals(id)){
                teatcharArrayList.remove(i);
                return true;
            }
        }return false;
    }





    public Teatchar teatcharById(String id){

        for (int i=0;i<teatcharArrayList.size();i++) {
            if (teatcharArrayList.get(i).getId().equals(id)) {
              return teatcharArrayList.get(i);
            }
        }
        return null;
}
 public ArrayList<Teatchar>bySalary(double salary){
        ArrayList<Teatchar>newArray=new ArrayList<>();
     for (int i=0;i<teatcharArrayList.size();i++) {
         if (teatcharArrayList.get(i).getSalary()>=salary) {
             newArray.add(teatcharArrayList.get(i));
         }
     }return newArray;
 }






}
