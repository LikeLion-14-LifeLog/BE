package com.lifelog.domain.job.repository;

import com.lifelog.domain.job.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Collection;
import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long>, JobRepositoryCustom {

    List<Job> findByCodeIn(Collection<String> codes);
    Optional<Job> findById(Long id);
}
