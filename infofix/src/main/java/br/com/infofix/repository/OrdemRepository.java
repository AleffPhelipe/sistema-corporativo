package br.com.infofix.repository;
import br.com.infofix.model.OrdemServico;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface OrdemRepository extends JpaRepository<OrdemServico,Long> {
 List<OrdemServico> findAllByOrderByAberturaDesc();
 @Lock(LockModeType.PESSIMISTIC_WRITE) @Query("select o from OrdemServico o where o.id = :id") Optional<OrdemServico> buscarParaAtualizar(@Param("id") Long id);
}
