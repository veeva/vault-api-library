/*---------------------------------------------------------------------
 *	Copyright (c) 2021 Veeva Systems Inc.  All Rights Reserved.
 *	This code is based on pre-existing content developed and
 *	owned by Veeva Systems Inc. and may only be used in connection
 *	with the deliverable with which it was provided to Customer.
 *---------------------------------------------------------------------
 */
package com.veeva.vault.vapil.api.model.common;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Model representing a single workflow/participant group item, used as input to the
 * Remove Participants from Multiple Workflows and Replace Participants on Multiple
 * Workflows APIs.
 */
public class BulkWorkflowParticipantGroup extends WorkflowParticipantGroup {

	@JsonProperty("workflow_id")
	public Integer getWorkflowId() {
		return this.getInteger("workflow_id");
	}

	public void setWorkflowId(Integer workflowId) {
		this.set("workflow_id", workflowId);
	}
}
