package com.burakbaslik.spring_data_jpa.repository;

import com.burakbaslik.spring_data_jpa.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student,Integer> {
    //HBQ ile yazılır bunun nedeni, HBQ nun özelliği Class ve değişken isimleriyle hareket etmesidir. BUrada veritabanı isimleri kullanılmaz
    //Hibernate Sorgusu gibi
    //Native olsaydı database isimlerinden ilerleyecektik. SQL kullanmış olacaktık
    //Custom sql sorgusu yapıyoruz
    //@Query(value = "select * from student", nativeQuery = true) // sqlden çekiyor tablodan
    @Query(value = "from Student", nativeQuery = false)
    public List<Student> findAllStudent();

    @Query("from Student s where s.id = :studentId")
    Optional<Student> findStudentById(Integer studentId);


}

