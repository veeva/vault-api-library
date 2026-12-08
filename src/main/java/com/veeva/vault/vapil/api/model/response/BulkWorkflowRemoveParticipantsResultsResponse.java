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
 * GET /api/{version}/object/workflow/actions/removeparticipants/results/{job_id}
 */
public class BulkWorkflowRemoveParticipantsResultsResponse extends VaultResponse {

	@JsonProperty("data")
	public ResultsData getData() {
		return (ResultsData) this.get("data");
	}

	public void setData(ResultsData data) {
		this.set("data", data);
	}

	public static class ResultsData extends VaultModel {

		@JsonProperty("url")
		public String getUrl() {
			return this.getString("url");
		}

		public void setUrl(String url) {
			this.set("url", url);
		}

		@JsonProperty("responseDetails")
		public ResponseDetails getResponseDetails() {
			return (ResponseDetails) this.get("responseDetails");
		}

		public void setResponseDetails(ResponseDetails responseDetails) {
			this.set("responseDetails", responseDetails);
		}

		@JsonProperty("job")
		public Job getJob() {
			return (Job) this.get("job");
		}

		public void setJob(Job job) {
			this.set("job", job);
		}

		@JsonProperty("results")
		public List<WorkflowResult> getResults() {
			return (List<WorkflowResult>) this.get("results");
		}

		public void setResults(List<WorkflowResult> results) {
			this.set("results", results);
		}
	}

	public static class ResponseDetails extends VaultModel {

		@JsonProperty("limit")
		public Integer getLimit() {
			return this.getInteger("limit");
		}

		public void setLimit(Integer limit) {
			this.set("limit", limit);
		}

		@JsonProperty("offset")
		public Integer getOffset() {
			return this.getInteger("offset");
		}

		public void setOffset(Integer offset) {
			this.set("offset", offset);
		}

		@JsonProperty("size")
		public Integer getSize() {
			return this.getInteger("size");
		}

		public void setSize(Integer size) {
			this.set("size", size);
		}

		@JsonProperty("total")
		public Integer getTotal() {
			return this.getInteger("total");
		}

		public void setTotal(Integer total) {
			this.set("total", total);
		}

		@JsonProperty("next_page")
		public String getNextPage() {
			return this.getString("next_page");
		}

		public void setNextPage(String nextPage) {
			this.set("next_page", nextPage);
		}

		@JsonProperty("previous_page")
		public String getPreviousPage() {
			return this.getString("previous_page");
		}

		public void setPreviousPage(String previousPage) {
			this.set("previous_page", previousPage);
		}
	}

	public static class Job extends VaultModel {

		@JsonProperty("job_id")
		public Integer getJobId() {
			return this.getInteger("job_id");
		}

		public void setJobId(Integer jobId) {
			this.set("job_id", jobId);
		}

		@JsonProperty("action")
		public String getAction() {
			return this.getString("action");
		}

		public void setAction(String action) {
			this.set("action", action);
		}

		@JsonProperty("job_status")
		public String getJobStatus() {
			return this.getString("job_status");
		}

		public void setJobStatus(String jobStatus) {
			this.set("job_status", jobStatus);
		}

		@JsonProperty("started_date")
		public String getStartedDate() {
			return this.getString("started_date");
		}

		public void setStartedDate(String startedDate) {
			this.set("started_date", startedDate);
		}

		@JsonProperty("completed_date")
		public String getCompletedDate() {
			return this.getString("completed_date");
		}

		public void setCompletedDate(String completedDate) {
			this.set("completed_date", completedDate);
		}

		@JsonProperty("succeeded_count")
		public Integer getSucceededCount() {
			return this.getInteger("succeeded_count");
		}

		public void setSucceededCount(Integer succeededCount) {
			this.set("succeeded_count", succeededCount);
		}

		@JsonProperty("warning_count")
		public Integer getWarningCount() {
			return this.getInteger("warning_count");
		}

		public void setWarningCount(Integer warningCount) {
			this.set("warning_count", warningCount);
		}

		@JsonProperty("failed_count")
		public Integer getFailedCount() {
			return this.getInteger("failed_count");
		}

		public void setFailedCount(Integer failedCount) {
			this.set("failed_count", failedCount);
		}
	}

	public static class WorkflowResult extends VaultModel {

		@JsonProperty("workflow_id")
		public Integer getWorkflowId() {
			return this.getInteger("workflow_id");
		}

		public void setWorkflowId(Integer workflowId) {
			this.set("workflow_id", workflowId);
		}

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

		@JsonProperty("removed")
		public MemberChange getRemoved() {
			return (MemberChange) this.get("removed");
		}

		public void setRemoved(MemberChange removed) {
			this.set("removed", removed);
		}

		@JsonProperty("skipped")
		public MemberChange getSkipped() {
			return (MemberChange) this.get("skipped");
		}

		public void setSkipped(MemberChange skipped) {
			this.set("skipped", skipped);
		}

		@JsonProperty("warnings")
		public List<Warning> getWarnings() {
			return (List<Warning>) this.get("warnings");
		}

		public void setWarnings(List<Warning> warnings) {
			this.set("warnings", warnings);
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

	public static class Warning extends VaultModel {

		@JsonProperty("warning_type")
		public String getWarningType() {
			return this.getString("warning_type");
		}

		public void setWarningType(String warningType) {
			this.set("warning_type", warningType);
		}

		@JsonProperty("message")
		public String getMessage() {
			return this.getString("message");
		}

		public void setMessage(String message) {
			this.set("message", message);
		}
	}
}
