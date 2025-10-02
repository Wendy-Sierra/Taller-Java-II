package com.parquesoftti.tess.services;

import com.parquesoftti.tess.model.AppUser;

import java.util.List;
import java.util.Optional;

public interface AppUserService {
    List<AppUser> getAllUser();
    Optional<AppUser> getAppUser(Long id);
    AppUser saveAppUser(AppUser appUser);
    void deleteAppUser(Long id);
    AppUser updateAppUser (AppUser appUser);

    AppUser updateAppUser(AppUser appUser, Long id);

    Optional<AppUser> findByEmailAndEnabled(String email, Boolean enabled);
}
