package etiqa.com.my.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import etiqa.com.my.model.Customers;


@Repository
public interface CustomerRepository extends JpaRepository<Customers, Long> {
	 Optional<Customers> findByOfficeEmail(String email);
	    Optional<Customers> findByPersonalEmail(String email);
	    List<Customers> findByLastName(String lastName);
}

