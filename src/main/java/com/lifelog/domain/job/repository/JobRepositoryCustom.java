package com.lifelog.domain.job.repository;

import com.lifelog.domain.job.entity.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface JobRepositoryCustom {

    /**
     * null 조건을 생략하고 직무를 코드 오름차순으로 페이징 조회한다.
     * @param keyword : 이름 부분 일치 검색어
     * @param code : 세분류 코드
     * @param mainCategoryCode : 대분류 코드
     * @param middleCategoryCode : 중분류 코드
     * @param subCategoryCode : 소분류 코드
     * @param pageable : 조회할 페이지와 크기
     * @return : 검색 조건에 맞는 직무 페이지
     */
    Page<Job> search(String keyword, String code, String mainCategoryCode,
                     String middleCategoryCode, String subCategoryCode, Pageable pageable);
}
