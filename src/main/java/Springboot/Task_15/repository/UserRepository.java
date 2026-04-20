package Springboot.Task_15.repository;


import Springboot.Task_15.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
