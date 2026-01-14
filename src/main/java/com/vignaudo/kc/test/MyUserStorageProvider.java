package com.vignaudo.kc.test;

import java.util.Map;
import java.util.stream.Stream;

import org.keycloak.credential.CredentialInput;
import org.keycloak.credential.CredentialInputUpdater;
import org.keycloak.credential.CredentialInputValidator;
import org.keycloak.models.GroupModel;
import org.keycloak.models.RealmModel;
import org.keycloak.models.UserModel;
import org.keycloak.storage.UserStorageProvider;
import org.keycloak.storage.user.UserLookupProvider;
import org.keycloak.storage.user.UserQueryProvider;
import org.keycloak.storage.user.UserRegistrationProvider;

public class MyUserStorageProvider implements UserRegistrationProvider, UserStorageProvider, UserLookupProvider, CredentialInputValidator, UserQueryProvider, CredentialInputUpdater {

    @Override
    public void close() {
        // TODO Auto-generated method stub

    }

    @Override
    public Stream<UserModel> searchForUserStream(final RealmModel realm, final Map<String, String> params, final Integer firstResult, final Integer maxResults) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Stream<UserModel> getGroupMembersStream(final RealmModel realm, final GroupModel group, final Integer firstResult, final Integer maxResults) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Stream<UserModel> searchForUserByUserAttributeStream(final RealmModel realm, final String attrName, final String attrValue) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean updateCredential(final RealmModel realm, final UserModel user, final CredentialInput input) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void disableCredentialType(final RealmModel realm, final UserModel user, final String credentialType) {
        // TODO Auto-generated method stub

    }

    @Override
    public Stream<String> getDisableableCredentialTypesStream(final RealmModel realm, final UserModel user) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean supportsCredentialType(final String credentialType) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean isConfiguredFor(final RealmModel realm, final UserModel user, final String credentialType) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean isValid(final RealmModel realm, final UserModel user, final CredentialInput credentialInput) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public UserModel getUserById(final RealmModel realm, final String id) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public UserModel getUserByUsername(final RealmModel realm, final String username) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public UserModel getUserByEmail(final RealmModel realm, final String email) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public UserModel addUser(final RealmModel realm, final String username) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean removeUser(final RealmModel realm, final UserModel user) {
        // TODO Auto-generated method stub
        return false;
    }

}
