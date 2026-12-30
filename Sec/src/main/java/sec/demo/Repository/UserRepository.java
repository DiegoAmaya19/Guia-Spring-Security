package sec.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sec.demo.Model.Entity.UserSec;

public interface UserRepository extends JpaRepository<UserSec, Long>{
    
}