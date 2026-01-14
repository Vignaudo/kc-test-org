package com.vignaudo.kc.test;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import org.jboss.logging.Logger;
import org.keycloak.Config.Scope;
import org.keycloak.component.ComponentModel;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;
import org.keycloak.organization.OrganizationProvider;
import org.keycloak.organization.OrganizationProviderFactory;
import org.keycloak.organization.jpa.JpaOrganizationProviderFactory;
import org.keycloak.storage.UserStorageProvider;

public class MyOrganizationProviderFactory implements OrganizationProviderFactory {
    public static final String ID = "my-jpa";
    private static final Logger LOG = Logger.getLogger(MyOrganizationProviderFactory.class);

    @Override
    public OrganizationProvider create(final KeycloakSession session) {
        Stream<ComponentModel> p0 = session.getContext().getRealm().getStorageProviders(UserStorageProvider.class);
        String provider = Optional.of(p0.toList())
                .filter(x -> !x.isEmpty())
                .map(List::getFirst)
                .map(ComponentModel::getName)
                .orElse("[no provider found]");
        LOG.infof("Creating MyOrganizationProvider for realm %s, provider=%s", session.getContext().getRealm().getName(), provider);
        return new JpaOrganizationProviderFactory().create(session);
    }

    @Override
    public void init(final Scope config) {
        LOG.info("MyOrganizationProviderFactory initialized");
    }

    @Override
    public void postInit(final KeycloakSessionFactory factory) {
        LOG.info("MyOrganizationProviderFactory post-initialized");
    }

    @Override
    public void close() {
        LOG.info("MyOrganizationProviderFactory closed");
    }

    @Override
    public String getId() {
        return ID;
    }

    @Override
    public int order() {
        return 1000;
    }

}
