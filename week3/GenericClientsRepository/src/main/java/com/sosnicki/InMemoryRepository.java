package com.sosnicki;

import java.util.*;

public class InMemoryRepository <T extends Identifiable> {

    private Map<Integer, T> map = new HashMap<>();

    public void save(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Class cannot be null");
        }

        if(map.containsKey(entity.getId())) {
            throw new IllegalArgumentException("ID cannot be duplicated");
        }

        System.out.println("Saved");
        map.put(entity.getId(), entity);
    }

    public Optional<T> findById(int id) {
//        if(map.containsKey(id)){
//            System.out.println("ID Found");
//            return Optional.of(map.get(id));
//        }
//        return Optional.empty();

        //Enhance version
        return Optional.ofNullable(map.get(id));
    }

    public boolean deleteById(int id) {
        if(map.containsKey(id)){
            map.remove(id);
            return true;
        }
        return false;
    }

    public List<T> findAll() {
        List<T> listOfCustomers = new ArrayList<>(map.values());
        return listOfCustomers;

    }

}
