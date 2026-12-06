package com.example.blogmanagement.service.user_info_detail;

import com.example.blogmanagement.dto.UserInfoUserDetails;
import com.example.blogmanagement.entity.Account;
import com.example.blogmanagement.repository.IAccountRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserInfoDetailService implements UserDetailsService {
    private final IAccountRepository accountRepository;

    public UserInfoDetailService(IAccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Account account = accountRepository.findByUsername(username);
        if (account == null) {
            throw new UsernameNotFoundException("Username not found");
        }
        return new UserInfoUserDetails(account);
    }
}
