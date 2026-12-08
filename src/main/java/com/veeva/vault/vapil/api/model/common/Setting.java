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

public class Setting extends VaultModel {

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

	@JsonProperty("type")
	public String getType() {
		return this.getString("type");
	}

	public void setType(String type) {
		this.set("type", type);
	}

	@JsonProperty("default")
	public Object getDefault() {
		return this.get("default");
	}

	public void setDefault(Object defaultValue) {
		this.set("default", defaultValue);
	}

	@JsonProperty("read_only")
	public Boolean isReadOnly() {
		return this.getBoolean("read_only");
	}

	public void setReadOnly(Boolean readOnly) {
		this.set("read_only", readOnly);
	}
}
