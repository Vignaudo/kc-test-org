# install

```bash
mvn clean package
```

Copy `my-org-adapter.jar` to provider folder.

In keycloak:
- Create a realm.
- In `User federation` Add `My-storage` provider.
- In `Realm settings` enable organizations.
- Jump to organizations tab.

# Before *26.4.4*

```
2026-01-14 14:40:12,409 INFO  [com.vignaudo.kc.test.MyOrganizationProviderFactory] (executor-thread-1) Creating MyOrganizationProvider for realm my-realm, provider=My storage name
```

# After *26.4.2*

```
2026-01-14 14:41:31,150 INFO  [com.vignaudo.kc.test.MyOrganizationProviderFactory] (executor-thread-1) Creating MyOrganizationProvider for realm master, provider=[no provider found]
```
