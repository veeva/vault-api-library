/*---------------------------------------------------------------------
 *	Copyright (c) 2021 Veeva Systems Inc.  All Rights Reserved.
 *	This code is based on pre-existing content developed and
 *	owned by Veeva Systems Inc. and may only be used in connection
 *	with the deliverable with which it was provided to Customer.
 *---------------------------------------------------------------------
 */
package com.veeva.vault.vapil.api.request;

import com.veeva.vault.vapil.api.model.response.DomainResponse;
import com.veeva.vault.vapil.api.model.response.DomainsResponse;
import com.veeva.vault.vapil.api.model.response.VaultInformationResponse;
import com.veeva.vault.vapil.api.model.response.VaultResponse;
import com.veeva.vault.vapil.connector.HttpRequestConnector;
import com.veeva.vault.vapil.connector.HttpRequestConnector.HttpMethod;

/**
 * Retrieve Vault and Domain information
 *
 * @vapil.apicoverage <a href="https://general.veevavault.dev/vault-api/api-reference/26.3/vault-and-domain-information">https://general.veevavault.dev/vault-api/api-reference/26.3/vault-and-domain-information</a>
 */
public class DomainRequest extends VaultRequest<DomainRequest> {

	// API Endpoints
	private static final String URL_VAULT_INFORMATION = "/vault";
	private static final String URL_DOMAIN = "/objects/domain";
	private static final String URL_DOMAINS = "/objects/domains";

	// API Request Parameters
	private Boolean includeApplications;

	private DomainRequest() {
		this.includeApplications = false;
	}

	/**
	 * <b>Retrieve Vault Information</b>
	 * <p>
	 * Retrieve the basic configuration information in your Vault, such as the Vault name, ID, and URL.
	 *
	 * @return VaultInformationResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/vault</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/vault-and-domain-information/retrieve-vault-information' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/vault-and-domain-information/retrieve-vault-information</a>
	 * @vapil.request <pre>
	 * VaultInformationResponse response = vaultClient.newRequest(DomainRequest.class)
	 * 		.retrieveVaultInformation();</pre>
	 * @vapil.response <pre>
	 * VaultInformationResponse.VaultInformation vault = response.getData();
	 * System.out.println("Vault ID = " + vault.getId());
	 * System.out.println("Vault Name = " + vault.getName());
	 * System.out.println("Vault DNS = " + vault.getDns());
	 * System.out.println("Vault Type = " + vault.getVaultType());
	 *
	 * VaultInformationResponse.VaultInformation.VaultFamily family = vault.getVaultFamily();
	 * if (family != null) {
	 * 		System.out.println("Family Name = " + family.getName());
	 * 		System.out.println("Is Vault Basics = " + family.isVaultBasics());
	 * }
	 * </pre>
	 */
	public VaultInformationResponse retrieveVaultInformation() {
		HttpRequestConnector request = new HttpRequestConnector(vaultClient.getAPIEndpoint(URL_VAULT_INFORMATION));

		return send(HttpMethod.GET, request, VaultInformationResponse.class);
	}

	/**
	 * <b>Retrieve Domain Information</b>
	 * <p>
	 * Domain Admins can use this request to retrieve a list of all vaults currently in their domain.
	 *
	 * @return DomainResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/objects/domain</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/vault-and-domain-information/retrieve-domain-information' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/vault-and-domain-information/retrieve-domain-information</a>
	 * @vapil.request <pre>
	 * DomainResponse resp = vaultClient.newRequest(DomainRequest.class)
	 * 		.setIncludeApplications(includeApplication)
	 * 		.retrieveDomainInformation();</pre>
	 * @vapil.response <pre>
	 * System.out.println("Domain Name = " + response.getDomain().getDomainName());
	 * System.out.println("Domain Type = " + response.getDomain().getDomainType());
	 * for (DomainResponse.Domain.DomainVault vault : response.getDomain().getVaults()) {
	 * 		System.out.println(("--------Vault--------"));
	 * 		System.out.println("Id = " + vault.getId());
	 * 		System.out.println("Name = " + vault.getVaultName());
	 * 		System.out.println("Status = " + vault.getVaultStatus());
	 * }
	 * </pre>
	 */
	public DomainResponse retrieveDomainInformation() {
		HttpRequestConnector request = new HttpRequestConnector(vaultClient.getAPIEndpoint(URL_DOMAIN));

		if (includeApplications != null && includeApplications)
			request.addQueryParam("include_application", Boolean.toString(includeApplications));

		return send(HttpMethod.GET, request, DomainResponse.class);
	}

	/**
	 * <b>Retrieve Domains</b>
	 * <p>
	 * Retrieve a list of all vaults currently in their domain,
	 * including the domain of the current vault. This endpoint can
	 * be used for non-domain admins.
	 *
	 * @return DomainsResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/objects/domains</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/vault-and-domain-information/retrieve-domains' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/vault-and-domain-information/retrieve-domains</a>
	 * @vapil.request <pre>
	 * DomainsResponse response = vaultClient.newRequest(DomainRequest.class)
	 * 		.retrieveDomains();
	 * </pre>
	 * @vapil.response <pre>
	 * for (DomainsResponse.Domain domain : response.getDomains()) {
	 * 		System.out.println(("--------Domain--------"));
	 * 		System.out.println("Name = " + domain.getName());
	 * 		System.out.println("Type = " + domain.getType());
	 * }
	 * </pre>
	 */
	public DomainsResponse retrieveDomains() {
		HttpRequestConnector request = new HttpRequestConnector(vaultClient.getAPIEndpoint(URL_DOMAINS));

		return send(HttpMethod.GET, request, DomainsResponse.class);
	}

	/*
	 *
	 * Request parameter setters
	 *
	 */

	/**
	 * To include Vault application type information in the response,
	 * set includeApplications to true. If false, application information
	 * is not included.
	 *
	 * @param includeApplications Set to true to include application type information
	 * @return The request
	 */
	public DomainRequest setIncludeApplications(Boolean includeApplications) {
		this.includeApplications = includeApplications;
		return this;
	}

}
