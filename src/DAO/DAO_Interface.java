    /*
     * To change this license header, choose License Headers in Project Properties.
     * To change this template file, choose Tools | Templates
     * and open the template in the editor.
     */
    package DAO;

    import java.util.List;

    /**
     *
     * @author user
     */
    public interface DAO_Interface <A> {
        public void insert(A Objext);
        public void update(A Objext);
        public void delete(String nim);
        public List<A> getAll();
        public List<A> getCari(String key);
    }