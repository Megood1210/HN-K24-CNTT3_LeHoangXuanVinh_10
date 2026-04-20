package com.laptop.laptopmanagement.service;

import com.laptop.laptopmanagement.model.Laptop;

import java.util.ArrayList;
import java.util.List;

public class LaptopService {
    private static List<Laptop> list = new ArrayList<>();

    public List<Laptop> findAll(){
        return list;
    }

    public void save(Laptop l){
        list.removeIf(x -> x.getId().equals(l.getId()));
        list.add(l);
    }

    public Laptop findById(Long id){
        return list.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
    }

    public void delete(Long id){
        list.removeIf(x -> x.getId().equals(id));
    }
}