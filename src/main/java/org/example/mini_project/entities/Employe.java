//package org.example.mini_project.entities;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Entity
//@AllArgsConstructor
//@NoArgsConstructor
//public class Employe {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long N_dep;
//    private String Nom_dep;
//    private String ville;
//
//    @ManyToOne
//    @JoinColumn(name = "N_dep")
//    private Departement departement;
//
//    public Long getN_dep() {
//        return N_dep;
//    }
//
//    public void setN_dep(Long n_dep) {
//        N_dep = n_dep;
//    }
//
//    public String getNom_dep() {
//        return Nom_dep;
//    }
//
//    public void setNom_dep(String nom_dep) {
//        Nom_dep = nom_dep;
//    }
//
//    public String getVille() {
//        return ville;
//    }
//
//    public void setVille(String ville) {
//        this.ville = ville;
//    }
//
//    public Departement getDepartement() {
//        return departement;
//    }
//
//    public void setDepartement(Departement departement) {
//        this.departement = departement;
//    }
//}
