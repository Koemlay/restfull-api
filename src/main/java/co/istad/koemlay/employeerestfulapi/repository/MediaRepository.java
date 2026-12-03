package co.istad.koemlay.employeerestfulapi.repository;

import co.istad.koemlay.employeerestfulapi.domain.Media;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MediaRepository extends JpaRepository<Media, Long> {
}
