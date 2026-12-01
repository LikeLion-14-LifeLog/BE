package com.lifelog.domain.job.repository;

import com.lifelog.domain.job.entity.Job;
import com.lifelog.domain.job.entity.QJob;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQueryFactory;
import jakarta.persistence.EntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Locale;

public class JobRepositoryCustomImpl implements JobRepositoryCustom {

    private static final char ESCAPE = '\\';

    private final JPAQueryFactory queryFactory;

    public JobRepositoryCustomImpl(EntityManager entityManager) {
        this.queryFactory = new JPAQueryFactory(entityManager);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Page<Job> search(String keyword, String code, String mainCategoryCode,
                            String middleCategoryCode, String subCategoryCode, Pageable pageable) {
        QJob job = QJob.job;
        BooleanBuilder condition = new BooleanBuilder();

        if (keyword != null) {
            String pattern = "%" + escapeLike(keyword.toLowerCase(Locale.ROOT)) + "%";
            condition.and(job.name.lower().like(pattern, ESCAPE));
        }
        if (code != null) {
            condition.and(job.code.eq(code));
        }
        if (mainCategoryCode != null) {
            condition.and(job.mainCategoryCode.eq(mainCategoryCode));
        }
        if (middleCategoryCode != null) {
            condition.and(job.middleCategoryCode.eq(middleCategoryCode));
        }
        if (subCategoryCode != null) {
            condition.and(job.subCategoryCode.eq(subCategoryCode));
        }

        List<Job> content = queryFactory.selectFrom(job)
                .where(condition)
                .orderBy(job.code.asc())
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .fetch();
        Long total = queryFactory.select(job.count())
                .from(job)
                .where(condition)
                .fetchOne();

        return new PageImpl<>(content, pageable, total != null ? total : 0L);
    }

    // 검색어의 %, _ 를 와일드카드가 아닌 문자 그대로 검색
    private static String escapeLike(String value) {
        return value.replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_");
    }
}
