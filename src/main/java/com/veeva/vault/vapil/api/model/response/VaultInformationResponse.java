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
 * GET /api/{version}/vault
 */
public class VaultInformationResponse extends VaultResponse {

	@JsonProperty("data")
	public VaultInformation getData() {
		return (VaultInformation) this.get("data");
	}

	public void setData(VaultInformation data) {
		this.set("data", data);
	}

	public static class VaultInformation extends VaultModel {

		@JsonProperty("id")
		public String getId() {
			return this.getString("id");
		}

		public void setId(String id) {
			this.set("id", id);
		}

		@JsonProperty("name__sys")
		public String getName() {
			return this.getString("name__sys");
		}

		public void setName(String name) {
			this.set("name__sys", name);
		}

		@JsonProperty("dns__sys")
		public String getDns() {
			return this.getString("dns__sys");
		}

		public void setDns(String dns) {
			this.set("dns__sys", dns);
		}

		@JsonProperty("domain__sys")
		public String getDomain() {
			return this.getString("domain__sys");
		}

		public void setDomain(String domain) {
			this.set("domain__sys", domain);
		}

		@JsonProperty("time_zone__sys")
		public String getTimeZone() {
			return this.getString("time_zone__sys");
		}

		public void setTimeZone(String timeZone) {
			this.set("time_zone__sys", timeZone);
		}

		@JsonProperty("language__sys")
		public String getLanguage() {
			return this.getString("language__sys");
		}

		public void setLanguage(String language) {
			this.set("language__sys", language);
		}

		@JsonProperty("locale__sys")
		public String getLocale() {
			return this.getString("locale__sys");
		}

		public void setLocale(String locale) {
			this.set("locale__sys", locale);
		}

		@JsonProperty("vault_type__sys")
		public String getVaultType() {
			return this.getString("vault_type__sys");
		}

		public void setVaultType(String vaultType) {
			this.set("vault_type__sys", vaultType);
		}

		@JsonProperty("domain_type__sys")
		public String getDomainType() {
			return this.getString("domain_type__sys");
		}

		public void setDomainType(String domainType) {
			this.set("domain_type__sys", domainType);
		}

		@JsonProperty("vault_family__sys")
		public VaultFamily getVaultFamily() {
			return (VaultFamily) this.get("vault_family__sys");
		}

		public void setVaultFamily(VaultFamily vaultFamily) {
			this.set("vault_family__sys", vaultFamily);
		}

		public static class VaultFamily extends VaultModel {

			@JsonProperty("name__sys")
			public String getName() {
				return this.getString("name__sys");
			}

			public void setName(String name) {
				this.set("name__sys", name);
			}

			@JsonProperty("label__sys")
			public String getLabel() {
				return this.getString("label__sys");
			}

			public void setLabel(String label) {
				this.set("label__sys", label);
			}

			@JsonProperty("vault_basics__sys")
			public Boolean isVaultBasics() {
				return this.getBoolean("vault_basics__sys");
			}

			public void setVaultBasics(Boolean vaultBasics) {
				this.set("vault_basics__sys", vaultBasics);
			}

			@JsonProperty("applications__sys")
			public List<Application> getApplications() {
				return (List<Application>) this.get("applications__sys");
			}

			public void setApplications(List<Application> applications) {
				this.set("applications__sys", applications);
			}

			public static class Application extends VaultModel {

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

				@JsonProperty("enabled")
				public Boolean isEnabled() {
					return this.getBoolean("enabled");
				}

				public void setEnabled(Boolean enabled) {
					this.set("enabled", enabled);
				}
			}
		}
	}
}
