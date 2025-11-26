package ma.zeineb.bdcczeinebspringmvc.repository;

import ma.zeineb.bdcczeinebspringmvc.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.Repository;

public interface ProductRepository extends JpaRepository <Product, Long> {
}
