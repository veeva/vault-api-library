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

import java.util.List;

/**
 * Model for the following API calls responses:
 * <p>
 * GET /api/{version}/configuration/settings/{type}
 */
public class SettingsTypeValuesResponse extends VaultResponse {

	@JsonProperty("data")
	public SettingTypeValues getData() {
		return (SettingTypeValues) this.get("data");
	}

	public void setData(SettingTypeValues data) {
		this.set("data", data);
	}

	public static class SettingTypeValues extends VaultModel {

		@JsonProperty("groups")
		public List<SettingGroup> getGroups() {
			return (List<SettingGroup>) this.get("groups");
		}

		public void setGroups(List<SettingGroup> groups) {
			this.set("groups", groups);
		}
	}

	public static class SettingGroup extends VaultModel {

		@JsonProperty("name")
		public String getName() {
			return this.getString("name");
		}

		public void setName(String name) {
			this.set("name", name);
		}

		@JsonProperty("settings")
		public List<Setting> getSettings() {
			return (List<Setting>) this.get("settings");
		}

		public void setSettings(List<Setting> settings) {
			this.set("settings", settings);
		}
	}

	public static class Setting extends VaultModel {

		@JsonProperty("name")
		public String getName() {
			return this.getString("name");
		}

		public void setName(String name) {
			this.set("name", name);
		}

		@JsonProperty("value")
		public Object getValue() {
			return this.get("value");
		}

		public void setValue(Object value) {
			this.set("value", value);
		}
	}
}
