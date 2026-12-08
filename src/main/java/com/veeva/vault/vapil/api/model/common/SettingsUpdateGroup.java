/*---------------------------------------------------------------------
 *	Copyright (c) 2021 Veeva Systems Inc.  All Rights Reserved.
 *	This code is based on pre-existing content developed and
 *	owned by Veeva Systems Inc. and may only be used in connection
 *	with the deliverable with which it was provided to Customer.
 *---------------------------------------------------------------------
 */
package com.veeva.vault.vapil.api.model.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.veeva.vault.vapil.api.model.VaultModel;

import java.util.List;

/**
 * Model representing a settings group and the settings to update within it, used as
 * input to the Update Settings Values API.
 */
public class SettingsUpdateGroup extends VaultModel {

	@JsonProperty("name")
	public String getName() {
		return this.getString("name");
	}

	public void setName(String name) {
		this.set("name", name);
	}

	@JsonProperty("settings")
	public List<SettingsUpdate> getSettings() {
		return (List<SettingsUpdate>) this.get("settings");
	}

	public void setSettings(List<SettingsUpdate> settings) {
		this.set("settings", settings);
	}
}
