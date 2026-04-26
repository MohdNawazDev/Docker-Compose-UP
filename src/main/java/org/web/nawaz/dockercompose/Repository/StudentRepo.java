package org.web.nawaz.dockercompose.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.web.nawaz.dockercompose.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {


}
