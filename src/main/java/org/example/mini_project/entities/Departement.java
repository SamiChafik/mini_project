//package org.example.mini_project.entities;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.NoArgsConstructor;
//
//import java.util.List;
//
//@Entity
//@AllArgsConstructor
//@NoArgsConstructor
//public class Departement {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long N_E;
//    private String Nom_E;
//    private String prof;
//    private Long sal;
//    private Long comm;
//
//    @OneToMany(mappedBy = "departement", cascade = CascadeType.ALL)
//    private List<Employe> employes;
//
//    public Long getN_E() {
//        return N_E;
//    }
//
//    public void setN_E(Long n_E) {
//        N_E = n_E;
//    }
//
//    public String getNom_E() {
//        return Nom_E;
//    }
//
//    public void setNom_E(String nom_E) {
//        Nom_E = nom_E;
//    }
//
//    public String getProf() {
//        return prof;
//    }
//
//    public void setProf(String prof) {
//        this.prof = prof;
//    }
//
//    public Long getSal() {
//        return sal;
//    }
//
//    public void setSal(Long sal) {
//        this.sal = sal;
//    }
//
//    public Long getComm() {
//        return comm;
//    }
//
//    public void setComm(Long comm) {
//        this.comm = comm;
//    }
//
//    public List<Employe> getEmployes() {
//        return employes;
//    }
//
//    public void setEmployes(List<Employe> employes) {
//        this.employes = employes;
//    }
//}
