package in.ankit.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ankit.models.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
