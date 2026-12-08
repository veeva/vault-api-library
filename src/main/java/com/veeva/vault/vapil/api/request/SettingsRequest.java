/*---------------------------------------------------------------------
 *	Copyright (c) 2021 Veeva Systems Inc.  All Rights Reserved.
 *	This code is based on pre-existing content developed and
 *	owned by Veeva Systems Inc. and may only be used in connection
 *	with the deliverable with which it was provided to Customer.
 *---------------------------------------------------------------------
 */
package com.veeva.vault.vapil.api.request;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.veeva.vault.vapil.api.model.common.SettingsUpdateGroup;
import com.veeva.vault.vapil.api.model.response.SettingsGroupMetadataResponse;
import com.veeva.vault.vapil.api.model.response.SettingsMetadataResponse;
import com.veeva.vault.vapil.api.model.response.SettingsTypeMetadataResponse;
import com.veeva.vault.vapil.api.model.response.SettingsTypeValuesResponse;
import com.veeva.vault.vapil.api.model.response.SettingsTypesResponse;
import com.veeva.vault.vapil.api.model.response.VaultResponse;
import com.veeva.vault.vapil.connector.HttpRequestConnector;
import com.veeva.vault.vapil.connector.HttpRequestConnector.HttpMethod;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Vault Settings
 *
 * @vapil.apicoverage <a href="https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings">https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings</a>
 */
public class SettingsRequest extends VaultRequest<SettingsRequest> {

	// API Endpoints
	private static final String URL_SETTINGS = "/configuration/settings";
	private static final String URL_SETTINGS_TYPE_VALUES = "/configuration/settings/{type}";
	private static final String URL_SETTINGS_TYPE_METADATA = "/configuration/settings/{type}/metadata";
	private static final String URL_SETTINGS_GROUP_METADATA = "/configuration/settings/{type}/metadata/{group}";
	private static final String URL_SETTINGS_SETTING_METADATA = "/configuration/settings/{type}/metadata/{group}/{setting}";

	// API Query Parameters
	private static final String PARAM_IGNORE_UNKNOWN = "ignore_unknown";

	private Boolean ignoreUnknown;

	private SettingsRequest() {
	}

	/**
	 * <b>List Settings Types</b>
	 * <p>
	 * Retrieves all available settings types including their names, labels, and descriptions.
	 *
	 * @return SettingsTypesResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/configuration/settings</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings/list-settings-types' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings/list-settings-types</a>
	 * @vapil.request <pre>
	 * SettingsTypesResponse response = vaultClient.newRequest(SettingsRequest.class)
	 * 		.listSettingsTypes();</pre>
	 * @vapil.response <pre>
	 * for (SettingsTypesResponse.SettingType type : response.getTypes()) {
	 * 		System.out.println("-----Type-----");
	 * 		System.out.println("Name = " + type.getName());
	 * 		System.out.println("Label = " + type.getLabel());
	 * 		System.out.println("Description = " + type.getDescription());
	 * }</pre>
	 */
	public SettingsTypesResponse listSettingsTypes() {
		HttpRequestConnector request = new HttpRequestConnector(vaultClient.getAPIEndpoint(URL_SETTINGS));

		return send(HttpMethod.GET, request, SettingsTypesResponse.class);
	}

	/**
	 * <b>Retrieve Settings Type Values</b>
	 * <p>
	 * Retrieves the metadata for a settings type, including any nested groups.
	 *
	 * @param type The API name of the settings type (e.g., {@code email_settings__sys})
	 * @return SettingsTypeValuesResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/configuration/settings/{type}</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings/retrieve-settings-type' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings/retrieve-settings-type</a>
	 * @vapil.request <pre>
	 * SettingsTypeValuesResponse response = vaultClient.newRequest(SettingsRequest.class)
	 * 		.retrieveSettingsTypeValues("email_settings__sys");</pre>
	 * @vapil.response <pre>
	 * SettingsTypeValuesResponse.SettingTypeValues data = response.getData();
	 * for (SettingsTypeValuesResponse.SettingGroup group : data.getGroups()) {
	 * 		System.out.println("-----Group-----");
	 * 		System.out.println("Name = " + group.getName());
	 * 		for (SettingsTypeValuesResponse.Setting setting : group.getSettings()) {
	 * 				System.out.println("-----Setting-----");
	 * 				System.out.println("Name = " + setting.getName());
	 * 				System.out.println("Value = " + setting.getValue());
	 * 		}
	 * }</pre>
	 */
	public SettingsTypeValuesResponse retrieveSettingsTypeValues(String type) {
		String url = vaultClient.getAPIEndpoint(URL_SETTINGS_TYPE_VALUES)
				.replace("{type}", type);

		HttpRequestConnector request = new HttpRequestConnector(url);

		return send(HttpMethod.GET, request, SettingsTypeValuesResponse.class);
	}

	/**
	 * <b>Retrieve Settings Type Metadata</b>
	 * <p>
	 * Retrieves the schema, labels, and descriptions for a settings type, including its setting groups and their settings.
	 *
	 * @param type The API name of the settings type (e.g., {@code general_settings__sys})
	 * @return SettingsTypeMetadataResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/configuration/settings/{type}/metadata</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings/retrieve-settings-type-metadata' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings/retrieve-settings-type-metadata</a>
	 * @vapil.request <pre>
	 * SettingsTypeMetadataResponse response = vaultClient.newRequest(SettingsRequest.class)
	 * 		.retrieveSettingsTypeMetadata("email_settings__sys");</pre>
	 * @vapil.response <pre>
	 * SettingsTypeMetadataResponse.SettingTypeMetadata data = response.getData();
	 * System.out.println("Name = " + data.getName());
	 * System.out.println("Label = " + data.getLabel());
	 * for (SettingsTypeMetadataResponse.SettingGroup group : data.getGroups()) {
	 * 		System.out.println("-----Group-----");
	 * 		System.out.println("Name = " + group.getName());
	 * 		for (Setting setting : group.getSettings()) {
	 * 				System.out.println("-----Setting-----");
	 * 				System.out.println("Name = " + setting.getName());
	 * 				System.out.println("Type = " + setting.getType());
	 * 		}
	 * }</pre>
	 */
	public SettingsTypeMetadataResponse retrieveSettingsTypeMetadata(String type) {
		String url = vaultClient.getAPIEndpoint(URL_SETTINGS_TYPE_METADATA)
				.replace("{type}", type);

		HttpRequestConnector request = new HttpRequestConnector(url);

		return send(HttpMethod.GET, request, SettingsTypeMetadataResponse.class);
	}

	/**
	 * <b>Retrieve Settings Group Metadata</b>
	 * <p>
	 * Retrieves metadata for a specific settings group.
	 *
	 * @param type  The API name of the settings type (e.g., {@code general_settings__sys})
	 * @param group The API name of the settings group (e.g., {@code currency})
	 * @return SettingsGroupMetadataResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/configuration/settings/{type}/metadata/{group}</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings/retrieve-setting-metadata' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings/retrieve-setting-metadata</a>
	 * @vapil.request <pre>
	 * SettingsGroupMetadataResponse response = vaultClient.newRequest(SettingsRequest.class)
	 * 		.retrieveSettingsGroupMetadata("general_settings__sys", "vault_information");</pre>
	 * @vapil.response <pre>
	 * SettingsGroupMetadataResponse.SettingGroupMetadata data = response.getData();
	 * System.out.println("Name = " + data.getName());
	 * System.out.println("Label = " + data.getLabel());
	 * for (Setting setting : data.getSettings()) {
	 * 		System.out.println("-----Setting-----");
	 * 		System.out.println("Name = " + setting.getName());
	 * 		System.out.println("Type = " + setting.getType());
	 * 		System.out.println("Read Only = " + setting.isReadOnly());
	 * }</pre>
	 */
	public SettingsGroupMetadataResponse retrieveSettingsGroupMetadata(String type, String group) {
		String url = vaultClient.getAPIEndpoint(URL_SETTINGS_GROUP_METADATA)
				.replace("{type}", type)
				.replace("{group}", group);

		HttpRequestConnector request = new HttpRequestConnector(url);

		return send(HttpMethod.GET, request, SettingsGroupMetadataResponse.class);
	}

	/**
	 * <b>Retrieve Setting Metadata</b>
	 * <p>
	 * Retrieves metadata for a specific setting nested within a settings group.
	 *
	 * @param type    The API name of the settings type (e.g., {@code general_settings__sys})
	 * @param group   The API name of the settings group (e.g., {@code vault_information})
	 * @param setting The API name of the setting within the group (e.g., {@code vault_name})
	 * @return SettingsMetadataResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/configuration/settings/{type}/metadata/{group}/{setting}</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings/retrieve-grouped-setting-metadata' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings/retrieve-grouped-setting-metadata</a>
	 * @vapil.request <pre>
	 * SettingsMetadataResponse response = vaultClient.newRequest(SettingsRequest.class)
	 * 		.retrieveSettingMetadata("general_settings__sys", "vault_information", "vault_name");</pre>
	 * @vapil.response <pre>
	 * Setting data = response.getData();
	 * System.out.println("Name = " + data.getName());
	 * System.out.println("Label = " + data.getLabel());
	 * System.out.println("Type = " + data.getType());
	 * System.out.println("Read Only = " + data.isReadOnly());</pre>
	 */
	public SettingsMetadataResponse retrieveSettingMetadata(String type, String group, String setting) {
		String url = vaultClient.getAPIEndpoint(URL_SETTINGS_SETTING_METADATA)
				.replace("{type}", type)
				.replace("{group}", group)
				.replace("{setting}", setting);

		HttpRequestConnector request = new HttpRequestConnector(url);

		return send(HttpMethod.GET, request, SettingsMetadataResponse.class);
	}

	/**
	 * <b>Update Settings Values</b>
	 * <p>
	 * Update the values for specific settings. Vault only modifies the settings provided in the
	 * request while all other settings retain their current value.
	 *
	 * @param type   The API name of the settings type to update (e.g., {@code general_settings__sys})
	 * @param groups The settings groups and the settings within each group to update
	 * @return VaultResponse
	 * @vapil.api <pre>
	 * PUT /api/{version}/configuration/settings/{type}</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings/update-settings-values' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/vault-settings/update-settings-values</a>
	 * @vapil.request <pre>
	 * SettingsUpdate setting = new SettingsUpdate();
	 * setting.setName("enable_binder_export");
	 * setting.setValue(true);
	 *
	 * SettingsUpdateGroup group = new SettingsUpdateGroup();
	 * group.setName("binder_options");
	 * group.setSettings(Collections.singletonList(setting));
	 *
	 * VaultResponse response = vaultClient.newRequest(SettingsRequest.class)
	 * 		.setIgnoreUnknown(true)
	 * 		.updateSettingsValues("general_settings__sys", Collections.singletonList(group));</pre>
	 * @vapil.response <pre>
	 * System.out.println(response.getResponseStatus());</pre>
	 */
	public VaultResponse updateSettingsValues(String type, List<SettingsUpdateGroup> groups) {
		String url = vaultClient.getAPIEndpoint(URL_SETTINGS_TYPE_VALUES)
				.replace("{type}", type);

		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_CONTENT_TYPE, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);

		if (ignoreUnknown != null)
			request.addQueryParam(PARAM_IGNORE_UNKNOWN, ignoreUnknown);

		Map<String, Object> body = new LinkedHashMap<>();
		body.put("groups", groups);

		ObjectMapper objectMapper = getBaseObjectMapper();
		String bodyData = "";
		try {
			bodyData = objectMapper.writeValueAsString(body);
		} catch (JsonProcessingException e) {
			//e.printStackTrace();
		}
		request.addRawString(HttpRequestConnector.HTTP_CONTENT_TYPE_JSON, bodyData);

		return send(HttpMethod.PUT, request, VaultResponse.class);
	}

	/**
	 * Determine if Vault should ignore unknown setting names in the payload rather than
	 * returning an {@code INVALID_SETTING} error. Used by {@link #updateSettingsValues(String, List)}.
	 *
	 * @param ignoreUnknown true to ignore unknown setting names, defaults to false
	 * @return The request
	 */
	public SettingsRequest setIgnoreUnknown(Boolean ignoreUnknown) {
		this.ignoreUnknown = ignoreUnknown;
		return this;
	}
}
