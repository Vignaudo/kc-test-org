package com.vignaudo.kc.test;

import org.keycloak.component.ComponentModel;
import org.keycloak.models.KeycloakSession;
import org.keycloak.storage.UserStorageProviderFactory;

public class MyUserStorageProviderFactory implements UserStorageProviderFactory<MyUserStorageProvider> {

    @Override
    public MyUserStorageProvider create(final KeycloakSession session, final ComponentModel model) {
        return new MyUserStorageProvider();
    }

    @Override
    public String getId() {
        return "my-storage";
    }

}
