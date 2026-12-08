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
 * Model representing a participant group and a set of user and/or group ids, used as
 * input to the Replace Participants on Active Workflow and Remove Participants from
 * Active Workflow APIs.
 */
public class WorkflowParticipantGroup extends VaultModel {

	@JsonProperty("participant_group_name")
	public String getParticipantGroupName() {
		return this.getString("participant_group_name");
	}

	public void setParticipantGroupName(String participantGroupName) {
		this.set("participant_group_name", participantGroupName);
	}

	@JsonProperty("user_ids")
	public List<Integer> getUserIds() {
		return this.getListInteger("user_ids");
	}

	public void setUserIds(List<Integer> userIds) {
		this.set("user_ids", userIds);
	}

	@JsonProperty("group_ids")
	public List<Integer> getGroupIds() {
		return this.getListInteger("group_ids");
	}

	public void setGroupIds(List<Integer> groupIds) {
		this.set("group_ids", groupIds);
	}
}
