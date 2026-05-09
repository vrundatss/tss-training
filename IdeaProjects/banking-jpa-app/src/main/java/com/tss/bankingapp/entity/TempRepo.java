package com.tss.bankingapp.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TempRepo extends JpaRepository<TempTable , Long> {
//
//    @Query("""
//            SELECT EXISTS(
//            SELECT 1 FROM TempTable t
//            WHERE t.agencyId = :agencyId
//            AND t.webHook = :webHook
//            AND :value MEMBER OF t.caseTypeIds)
//            """)
//    boolean existsRecord(@Param("agencyId") Long agencyId,
//                         @Param("webHook") WebHook webHook,
//                         @Param("value") Long value);

//    @Query(value = """
//SELECT EXISTS (
//  SELECT 1
//  FROM temp_table t
//  WHERE t.agency_id = :agencyId
//    AND t.web_hook = :webHook
//    AND :value = ANY(t.case_type_ids)
//)
//""", nativeQuery = true)
//    boolean existsRecord(@Param("agencyId") Long agencyId,
//                         @Param("webHook") WebHook webHook,
//                         @Param("value") Long value);


}
