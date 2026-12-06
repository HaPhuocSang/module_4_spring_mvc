package com.example.blogmanagement.repository;

import com.example.blogmanagement.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAccountRepository extends JpaRepository<Account,String> {
    Account findByUsername(String username);
}
