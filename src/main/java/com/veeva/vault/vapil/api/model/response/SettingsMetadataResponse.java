/*---------------------------------------------------------------------
 *	Copyright (c) 2021 Veeva Systems Inc.  All Rights Reserved.
 *	This code is based on pre-existing content developed and
 *	owned by Veeva Systems Inc. and may only be used in connection
 *	with the deliverable with which it was provided to Customer.
 *---------------------------------------------------------------------
 */
package com.veeva.vault.vapil.api.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.veeva.vault.vapil.api.model.common.Setting;

/**
 * Model for the following API calls responses:
 * <p>
 * GET /api/{version}/configuration/settings/{type}/metadata/{group}/{setting}
 */
public class SettingsMetadataResponse extends VaultResponse {

	@JsonProperty("data")
	public Setting getData() {
		return (Setting) this.get("data");
	}

	public void setData(Setting data) {
		this.set("data", data);
	}
}
