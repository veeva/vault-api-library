/*---------------------------------------------------------------------
 *	Copyright (c) 2021 Veeva Systems Inc.  All Rights Reserved.
 *	This code is based on pre-existing content developed and
 *	owned by Veeva Systems Inc. and may only be used in connection
 *	with the deliverable with which it was provided to Customer.
 *---------------------------------------------------------------------
 */
package com.veeva.vault.vapil.api.model.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.veeva.vault.vapil.api.model.VaultModel;

/**
 * Model for the following API call response:
 * <p>
 * POST /api/{version}/objects/objectworkflows/{workflow_id}/actions/replaceparticipants
 */
public class ObjectWorkflowReplaceParticipantsResponse extends VaultResponse {

	@JsonProperty("data")
	public List<ParticipantGroupResult> getData() {
		return (List<ParticipantGroupResult>) this.get("data");
	}

	public void setData(List<ParticipantGroupResult> data) {
		this.set("data", data);
	}

	public static class ParticipantGroupResult extends VaultModel {

		@JsonProperty("participant_group_name")
		public String getParticipantGroupName() {
			return this.getString("participant_group_name");
		}

		public void setParticipantGroupName(String participantGroupName) {
			this.set("participant_group_name", participantGroupName);
		}

		@JsonProperty("responseStatus")
		public String getResponseStatus() {
			return this.getString("responseStatus");
		}

		public void setResponseStatus(String responseStatus) {
			this.set("responseStatus", responseStatus);
		}

		@JsonProperty("added")
		public MemberChange getAdded() {
			return (MemberChange) this.get("added");
		}

		public void setAdded(MemberChange added) {
			this.set("added", added);
		}

		@JsonProperty("removed")
		public MemberChange getRemoved() {
			return (MemberChange) this.get("removed");
		}

		public void setRemoved(MemberChange removed) {
			this.set("removed", removed);
		}
	}

	public static class MemberChange extends VaultModel {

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
}
