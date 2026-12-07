package benakka.transferservice.query.repository;

import benakka.transferservice.query.entities.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<Transfer, String> {
}