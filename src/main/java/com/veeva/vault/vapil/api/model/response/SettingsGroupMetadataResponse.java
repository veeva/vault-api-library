/*---------------------------------------------------------------------
 *	Copyright (c) 2021 Veeva Systems Inc.  All Rights Reserved.
 *	This code is based on pre-existing content developed and
 *	owned by Veeva Systems Inc. and may only be used in connection
 *	with the deliverable with which it was provided to Customer.
 *---------------------------------------------------------------------
 */
package com.veeva.vault.vapil.api.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.veeva.vault.vapil.api.model.VaultModel;
import com.veeva.vault.vapil.api.model.common.Setting;

import java.util.List;

/**
 * Model for the following API calls responses:
 * <p>
 * GET /api/{version}/configuration/settings/{type}/metadata/{group}
 */
public class SettingsGroupMetadataResponse extends VaultResponse {

	@JsonProperty("data")
	public SettingGroupMetadata getData() {
		return (SettingGroupMetadata) this.get("data");
	}

	public void setData(SettingGroupMetadata data) {
		this.set("data", data);
	}

	public static class SettingGroupMetadata extends VaultModel {

		@JsonProperty("name")
		public String getName() {
			return this.getString("name");
		}

		public void setName(String name) {
			this.set("name", name);
		}

		@JsonProperty("label")
		public String getLabel() {
			return this.getString("label");
		}

		public void setLabel(String label) {
			this.set("label", label);
		}

		@JsonProperty("description")
		public String getDescription() {
			return this.getString("description");
		}

		public void setDescription(String description) {
			this.set("description", description);
		}

		@JsonProperty("settings")
		public List<Setting> getSettings() {
			return (List<Setting>) this.get("settings");
		}

		public void setSettings(List<Setting> settings) {
			this.set("settings", settings);
		}
	}

}
