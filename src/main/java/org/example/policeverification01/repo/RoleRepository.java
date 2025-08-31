package org.example.policeverification01.repo;

import org.example.policeverification01.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface RoleRepository extends JpaRepository<Role,Long> {

    @Query("SELECT r FROM Role r WHERE r.id IN :roleIds")
    Set<Role> findAllByIds(@Param("roleIds") Set<Long> roleIds);
}
