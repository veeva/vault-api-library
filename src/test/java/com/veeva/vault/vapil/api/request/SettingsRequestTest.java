package com.veeva.vault.vapil.api.request;

import com.veeva.vault.vapil.api.client.VaultClient;
import com.veeva.vault.vapil.api.model.common.Setting;
import com.veeva.vault.vapil.api.model.common.SettingsUpdate;
import com.veeva.vault.vapil.api.model.common.SettingsUpdateGroup;
import com.veeva.vault.vapil.api.model.response.SettingsGroupMetadataResponse;
import com.veeva.vault.vapil.api.model.response.SettingsMetadataResponse;
import com.veeva.vault.vapil.api.model.response.SettingsTypeMetadataResponse;
import com.veeva.vault.vapil.api.model.response.SettingsTypeValuesResponse;
import com.veeva.vault.vapil.api.model.response.SettingsTypesResponse;
import com.veeva.vault.vapil.api.model.response.VaultResponse;
import com.veeva.vault.vapil.extension.VaultClientParameterResolver;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("SmokeTest")
@Tag("SettingsRequestTest")
@ExtendWith(VaultClientParameterResolver.class)
@DisplayName("Settings request should")
public class SettingsRequestTest {

    private static VaultClient vaultClient;

    @BeforeAll
    static void setup(VaultClient client) {
        vaultClient = client;
        Assertions.assertTrue(vaultClient.getAuthenticationResponse().isSuccessful());
    }

    @Nested
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully list settings types")
    class TestListSettingsTypes {

        private SettingsTypesResponse response = null;

        @Test
        @Order(1)
        public void testRequest() {
            response = vaultClient.newRequest(SettingsRequest.class)
                    .listSettingsTypes();

            assertTrue(response != null);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            List<SettingsTypesResponse.SettingType> types = response.getTypes();
            assertNotNull(types);
            for (SettingsTypesResponse.SettingType type : types) {
                assertNotNull(type.getName());
                assertNotNull(type.getLabel());
                assertNotNull(type.getDescription());
            }
        }
    }

    @Nested
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully retrieve settings type values")
    class TestRetrieveSettingsTypeValues {

        private SettingsTypeValuesResponse response = null;

        @Test
        @Order(1)
        public void testRequest() {
            response = vaultClient.newRequest(SettingsRequest.class)
                    .retrieveSettingsTypeValues("email_settings__sys");

            assertTrue(response != null);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            SettingsTypeValuesResponse.SettingTypeValues data = response.getData();
            assertNotNull(data);
            assertNotNull(data.getGroups());
            for (SettingsTypeValuesResponse.SettingGroup group : data.getGroups()) {
                assertNotNull(group.getName());
                assertNotNull(group.getSettings());
                for (SettingsTypeValuesResponse.Setting setting : group.getSettings()) {
                    assertNotNull(setting.getName());
                }
            }
        }
    }

    @Nested
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully retrieve settings type metadata")
    class TestRetrieveSettingsTypeMetadata {

        private SettingsTypeMetadataResponse response = null;

        @Test
        @Order(1)
        public void testRequest() {
            response = vaultClient.newRequest(SettingsRequest.class)
                    .retrieveSettingsTypeMetadata("email_settings__sys");

            assertTrue(response != null);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            SettingsTypeMetadataResponse.SettingTypeMetadata data = response.getData();
            assertNotNull(data);
            assertNotNull(data.getName());
            assertNotNull(data.getLabel());
            assertNotNull(data.getGroups());
            for (SettingsTypeMetadataResponse.SettingGroup group : data.getGroups()) {
                assertNotNull(group.getName());
                assertNotNull(group.getLabel());
                assertNotNull(group.getSettings());
                for (Setting setting : group.getSettings()) {
                    assertNotNull(setting.getName());
                    assertNotNull(setting.getLabel());
                    assertNotNull(setting.getType());
                }
            }
        }
    }

    @Nested
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully retrieve settings group metadata")
    class TestRetrieveSettingsGroupMetadata {

        private SettingsGroupMetadataResponse response = null;

        @Test
        @Order(1)
        public void testRequest() {
            response = vaultClient.newRequest(SettingsRequest.class)
                    .retrieveSettingsGroupMetadata("general_settings__sys", "vault_information");

            assertTrue(response != null);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            SettingsGroupMetadataResponse.SettingGroupMetadata data = response.getData();
            assertNotNull(data);
            assertNotNull(data.getName());
            assertNotNull(data.getLabel());
            assertNotNull(data.getSettings());
            for (Setting setting : data.getSettings()) {
                assertNotNull(setting.getName());
                assertNotNull(setting.getLabel());
                assertNotNull(setting.getType());
            }
        }
    }

    @Nested
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully retrieve setting metadata")
    class TestRetrieveSettingMetadata {

        private SettingsMetadataResponse response = null;

        @Test
        @Order(1)
        public void testRequest() {
            response = vaultClient.newRequest(SettingsRequest.class)
                    .retrieveSettingMetadata("general_settings__sys", "vault_information", "vault_name");

            assertTrue(response != null);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            Setting data = response.getData();
            assertNotNull(data);
            assertNotNull(data.getName());
            assertNotNull(data.getLabel());
            assertNotNull(data.getType());
            assertNotNull(data.isReadOnly());
        }
    }

    @Nested
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully update settings values")
    class TestUpdateSettingsValues {

        private VaultResponse response = null;

        @Test
        @Order(1)
        public void testRequest() {
            SettingsUpdate setting = new SettingsUpdate();
            setting.setName("enable_binder_export");
            setting.setValue(true);

            SettingsUpdateGroup group = new SettingsUpdateGroup();
            group.setName("binder_options");
            group.setSettings(Collections.singletonList(setting));

            response = vaultClient.newRequest(SettingsRequest.class)
                    .setIgnoreUnknown(true)
                    .updateSettingsValues("general_settings__sys", Collections.singletonList(group));

            assertTrue(response != null);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
        }
    }
}
