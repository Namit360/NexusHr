package com.example.HrNexusProject.security;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.HrNexusProject.Enum.Permissions;
import com.example.HrNexusProject.model.UserAuth;
import com.example.HrNexusProject.repository.UserAuthRepository;

@Service
public class CustomUserDetailService implements UserDetailsService{
	@Autowired
	private UserAuthRepository userRepo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		UserAuth user= userRepo.findByUserEmail(username)
		        .orElseThrow(()-> new RuntimeException("User not found"));

		Set<Permissions>permissions= RoleBasedPermissions.getRoleBasedPermision()
				                  .get(user.getRole());
		
		return new org.springframework.security.core.userdetails
		      .User(user.getUserEmail(), user.getPassword(), null);
	}

//	@Override
//	public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {
//		UserAuth user = userRepo.findByUserEmail(userEmail)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + userEmail));
//
//        Set<Permissions> permissions = RoleBasedPermissions.getRoleBasedPermision()
//                .get(user.getRole());
//
//        List<GrantedAuthority> authorities = (permissions == null)
//                ? Collections.emptyList()
//                : permissions.stream()
//                        .map(p -> new SimpleGrantedAuthority(p.name()))
//                        .collect(Collectors.toList());
//
//        return new User(user.getUserEmail(), user.getPassword(), authorities);
//	}
}