//package org.example.mini_project.repositories;
//
//import org.example.mini_project.entities.Employe;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.web.bind.annotation.PathVariable;
//
//import java.util.List;
//
//public interface EmployeRepository extends JpaRepository<Employe, Long> {
//
//    //1
//    @Query(value = "SELECT * FROM employe WHERE sal > 3000 AND (prof = :prof OR comm IS NOT NULL)", nativeQuery = true)
//    List<Employe> findbysalAndprofOrComm(String prof);
//    //2p
//    @Query(value = "SELECT * FROM employe WHERE prof = :prof", nativeQuery = true)
//    List<Employe> findbyProfession(@Param("prof") String profession);
//    //3
//    @Query(value = "SELECT * FROM employe WHERE nom_e LIKE CONCAT(:prefix, '%')", nativeQuery = true)
//    List<Employe> findByNameStartingWith(@Param("prefix") String prefix);
//    //4
//    @Query(value = "SELECT * FROM employe WHERE sal BETWEEN :minSal AND :maxSal", nativeQuery = true)
//    List<Employe> findEmployeBySalaireRange(@Param("minSal") Long minSal, @Param("maxSal") Long maxSal);
//    //5
//    @Query(value = "SELECT COUNT(*) FROM employe", nativeQuery = true)
//    Long countAllEmployes();
//    //6
//    @Query(value = "SELECT DISTINCT prof FROM employe", nativeQuery = true)
//    List<Employe> findDistinctProfessions();
//    //7
//    @Query(value = "SELECT prof FROM employe GROUP BY prof HAVING COUNT(N_E) >= 2", nativeQuery = true)
//    List<Employe> findProfessionsWithMultipleEmployes();
//    //8
//    @Query(value = "SELECT * FROM employe WHERE prof = ('DEVELOPER' OR 'SALESMAN' OR 'ANALYST')", nativeQuery = true)
//    List<Employe> findByProfessions();
//    //9
//    @Query(value = "SELECT * FROM employe WHERE comm IS NULL", nativeQuery = true)
//    List<Employe> findByComm();
//    //10
//    @Query(value = "SELECT * FROM employe ORDER BY sal DESC LIMIT 5", nativeQuery = true)
//    List<Employe> findByHighSal();
//    //11
//    @Query(value = "SELECT N_dep, COUNT(*) FROM employe GROUP BY N_dep", nativeQuery = true)
//    List<Object[]> countEmployeesByDepartment();
//    //12
//    @Query(value = "SELECT SUM(sal) FROM employe", nativeQuery = true)
//    Long totalOfSal();
//    //13
//
//}