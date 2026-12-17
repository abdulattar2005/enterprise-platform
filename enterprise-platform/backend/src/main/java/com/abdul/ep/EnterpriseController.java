package com.abdul.ep;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import org.slf4j.*;
import org.springframework.cache.annotation.*;
import org.springframework.dao.TransientDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.retry.annotation.Retryable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController @RequestMapping("/api/enterprises")
public class EnterpriseController {
  private static final Logger audit = LoggerFactory.getLogger("AUDIT");
  private final EnterpriseRepository repo;
  EnterpriseController(EnterpriseRepository repo) { this.repo = repo; }

  @GetMapping @Retryable(retryFor = TransientDataAccessException.class)
  public List<Enterprise> all() { return repo.findAll(); }

  @GetMapping("/{id}") @Cacheable("enterprise")
  public Enterprise one(@PathVariable Long id) {
    return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
  }

  @PostMapping @ResponseStatus(HttpStatus.CREATED)
  public Enterprise create(@Valid @RequestBody Enterprise e, Principal user) {
    Enterprise saved = repo.save(e);
    audit.info("CREATE id={} by={}", saved.getId(), user.getName());
    return saved;
  }

  @DeleteMapping("/{id}") @CacheEvict("enterprise") @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable Long id, Principal user) {
    repo.deleteById(id);
    audit.info("DELETE id={} by={}", id, user.getName());
  }

  @Scheduled(cron = "0 0 3 * * *")
  public void dailyReport() { audit.info("DAILY_REPORT total={}", repo.count()); }
}
