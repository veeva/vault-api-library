package com.veeva.vault.vapil.api.request;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.veeva.vault.vapil.api.model.common.BulkWorkflowParticipantGroup;
import com.veeva.vault.vapil.api.model.response.BulkWorkflowActionDetailsResponse;
import com.veeva.vault.vapil.api.model.response.BulkWorkflowActionsResponse;
import com.veeva.vault.vapil.api.model.response.BulkWorkflowJobStartResponse;
import com.veeva.vault.vapil.api.model.response.BulkWorkflowRemoveParticipantResultsResponse;
import com.veeva.vault.vapil.api.model.response.BulkWorkflowRemoveParticipantsResultsResponse;
import com.veeva.vault.vapil.api.model.response.BulkWorkflowReplaceParticipantResultsResponse;
import com.veeva.vault.vapil.api.model.response.BulkWorkflowReplaceParticipantsResultsResponse;
import com.veeva.vault.vapil.connector.HttpRequestConnector;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * The Bulk Active Workflow APIs retrieve information about actions and action details and to execute actions.
 *
 * @vapil.apicoverage <a href="https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions">https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions</a>
 */
public class BulkActiveWorkflowActionRequest extends VaultRequest<BulkActiveWorkflowActionRequest> {

	// API Endpoints
	private static final String URL_BULK_WORKFLOW_ACTIONS = "/object/workflow/actions";
	private static final String URL_BULK_WORKFLOW_ACTION_DETAILS = "/object/workflow/actions/{action}";
	private static final String URL_INITIATE_BULK_WORKFLOW_ACTION = URL_BULK_WORKFLOW_ACTION_DETAILS;
	private static final String URL_REMOVE_PARTICIPANTS_MULTIPLE_WORKFLOWS_RESULTS = "/object/workflow/actions/removeparticipants/results/{job_id}";
	private static final String URL_REPLACE_PARTICIPANTS_MULTIPLE_WORKFLOWS_RESULTS = "/object/workflow/actions/replaceparticipants/results/{job_id}";
	private static final String URL_REPLACE_PARTICIPANT_ALL_ACTIVE_WORKFLOWS_RESULTS = "/object/workflow/actions/replaceparticipant/results/{job_id}";
	private static final String URL_REMOVE_PARTICIPANT_ALL_ACTIVE_WORKFLOWS_RESULTS = "/object/workflow/actions/removeparticipant/results/{job_id}";

	// Body Params
	private static final String PARAM_ITEMS = "items";
	private static final String PARAM_CURRENT_USER_ID = "current_user_id";
	private static final String PARAM_CURRENT_GROUP_ID = "current_group_id";
	private static final String PARAM_NEW_USER_ID = "new_user_id";
	private static final String PARAM_NEW_GROUP_ID = "new_group_id";
	private static final String PARAM_USER_ID = "user_id";
	private static final String PARAM_GROUP_ID = "group_id";

	// Query Params
	private static final String PARAM_LIMIT = "limit";
	private static final String PARAM_OFFSET = "offset";

	private List<Integer> taskIds;
	private List<Integer> userIds;
	private Integer limit;
	private Integer offset;
	private Integer currentUserId;
	private Integer currentGroupId;
	private Integer newUserId;
	private Integer newGroupId;
	private Integer userId;
	private Integer groupId;

	BulkActiveWorkflowActionRequest() {
	}

	/**
	 * <b>Cancel Workflow Tasks</b> <br>
	 *
	 * @return BulkWorkflowJobStartResponse
	 * @vapil.api <pre>
	 * POST /api/{version}/object/workflow/actions/canceltasks</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/initiate-workflow-actions-on-multiple-workflows' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/initiate-workflow-actions-on-multiple-workflows</a>
	 * @vapil.request <pre>
	 * <i>Example 1 - Cancel By Task Ids</i>
	 * List&lt;Integer&gt; ids = Arrays.asList(new Integer[]{1000,1001});
	 * BulkWorkflowJobStartResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.setTaskIds(ids)
	 * 				.cancelWorkflowTasks();</pre>
	 * @vapil.request <pre>
	 * <i>Example 2 - Cancel By User Ids</i>
	 * List&lt;Integer&gt; ids = Arrays.asList(new Integer[]{1000,1001});
	 * BulkWorkflowJobStartResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.setUserIds(ids)
	 * 				.cancelWorkflowTasks();</pre>
	 * @vapil.response <pre>
	 * if (response.isSuccessful() {
	 *   if (response.getData()) {
	 *     System.out.println("JobId = " + response.getData().getJobId());
	 *   }
	 * }
	 * </pre>
	 */
	public BulkWorkflowJobStartResponse cancelWorkflowTasks() {
		String url = vaultClient.getAPIEndpoint(URL_INITIATE_BULK_WORKFLOW_ACTION)
				.replace("{action}", "canceltasks");
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);

		if (taskIds != null) {
			request.addBodyParam("task_ids", taskIds.stream().map(String::valueOf).collect(Collectors.joining(",")));
		}

		if (userIds != null) {
			request.addBodyParam("user_ids", userIds.stream().map(String::valueOf).collect(Collectors.joining(",")));
		}

		return send(HttpRequestConnector.HttpMethod.POST, request, BulkWorkflowJobStartResponse.class);
	}


	/**
	 * <b>Cancel Active Workflows</b> <br>
	 *
	 * @param workflowIds workflow_id__v field values. Maximum 500 workflows.
	 * @return BulkWorkflowJobStartResponse
	 * @vapil.api <pre>
	 * POST /api/{version}/object/workflow/actions/cancelworkflows</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/initiate-workflow-actions-on-multiple-workflows' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/initiate-workflow-actions-on-multiple-workflows</a>
	 * @vapil.request <pre>
	 * List&lt;String&gt; ids = Arrays.asList(new String[]{"1","2","3"});
	 * BulkWorkflowJobStartResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.cancelWorkflows(ids);</pre>
	 * @vapil.response <pre>
	 * if (response.isSuccessful() {
	 *   if (response.getData()) {
	 *     System.out.println("JobId = " + response.getData().getJobId());
	 *   }
	 * }
	 * </pre>
	 */
	public BulkWorkflowJobStartResponse cancelWorkflows(List<Integer> workflowIds) {
		String url = vaultClient.getAPIEndpoint(URL_INITIATE_BULK_WORKFLOW_ACTION)
				.replace("{action}", "cancelworkflows");
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);
		request.addBodyParam("workflow_ids", workflowIds.stream().map(String::valueOf).collect(Collectors.joining(",")));
		return send(HttpRequestConnector.HttpMethod.POST, request, BulkWorkflowJobStartResponse.class);
	}

	/**
	 * <b>Reassign Workflow Tasks</b> <br>
	 *
	 * Note that this action can reassign a maximum of 500 tasks.
	 *
	 * @param currentTaskAssignee Input the user ID of the user whose tasks you wish to reassign. You cannot reassign specific tasks for a user, only all tasks currently assigned to a user.
	 * @param newTaskAssignee Input the user ID of the user who will receive the newly assigned tasks.
	 * @return BulkWorkflowJobStartResponse
	 * @vapil.api <pre>
	 * POST /api/{version}/object/workflow/actions/reassigntasks</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/initiate-workflow-actions-on-multiple-workflows' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/initiate-workflow-actions-on-multiple-workflows</a>
	 * @vapil.request <pre>
	 * BulkWorkflowJobStartResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.reassignTasks(12345, 67890);</pre>
	 * @vapil.response <pre>
	 * if (response.isSuccessful() {
	 *   if (response.getData()) {
	 *     System.out.println("JobId = " + response.getData().getJobId());
	 *   }
	 * }
	 * </pre>
	 */
	public BulkWorkflowJobStartResponse reassignTasks(Integer currentTaskAssignee, Integer newTaskAssignee) {
		String url = vaultClient.getAPIEndpoint(URL_INITIATE_BULK_WORKFLOW_ACTION)
				.replace("{action}", "reassigntasks");
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);
		request.addBodyParam("current_task_assignee", String.valueOf(currentTaskAssignee));
		request.addBodyParam("new_task_assignee", String.valueOf(newTaskAssignee));

		return send(HttpRequestConnector.HttpMethod.POST, request, BulkWorkflowJobStartResponse.class);
	}

	/**
	 * <b>Replace Workflow Owner</b> <br>
	 *
	 * @param currentWorkflowOwner Input the ID of the user who will become the current workflow owner.
	 * @param newWorkflowOwner Input the ID of the user who will become the new workflow owner.
	 * @return BulkWorkflowJobStartResponse
	 * @vapil.api <pre>
	 * POST /api/{version}/object/workflow/actions/replaceworkflowowner</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/initiate-workflow-actions-on-multiple-workflows' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/initiate-workflow-actions-on-multiple-workflows</a>
	 * @vapil.request <pre>
	 * BulkWorkflowJobStartResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.replaceWorkflowOwner(12345, 67890);</pre>
	 * @vapil.response <pre>
	 * if (response.isSuccessful() {
	 *   if (response.getData()) {
	 *     System.out.println("JobId = " + response.getData().getJobId());
	 *   }
	 * }
	 * </pre>
	 */
	public BulkWorkflowJobStartResponse replaceWorkflowOwner(Integer currentWorkflowOwner, Integer newWorkflowOwner) {
		String url = vaultClient.getAPIEndpoint(URL_INITIATE_BULK_WORKFLOW_ACTION)
				.replace("{action}", "replaceworkflowowner");
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);
		request.addBodyParam("current_workflow_owner", String.valueOf(currentWorkflowOwner));
		request.addBodyParam("new_workflow_owner", String.valueOf(newWorkflowOwner));
		return send(HttpRequestConnector.HttpMethod.POST, request, BulkWorkflowJobStartResponse.class);
	}

	/**
	 * <b>Remove Participants from Multiple Workflows</b>
	 * <p>
	 * Remove members from participant groups across multiple active workflows in a single
	 * asynchronous job. Each item must be a unique (workflow id, participant group name) pair.
	 * Maximum 500 workflows per request.
	 *
	 * @param items The workflows and participant groups to remove members from. Each item
	 *              requires a workflow id, a participant group name, and either user ids or
	 *              group ids (or both).
	 * @return BulkWorkflowJobStartResponse
	 * @vapil.api <pre>
	 * POST /api/{version}/object/workflow/actions/removeparticipants</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/remove-participants-from-multiple-workflows' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/remove-participants-from-multiple-workflows</a>
	 * @vapil.request <pre>
	 * List&lt;Integer&gt; userIds = new ArrayList&lt;&gt;();
	 * userIds.add(removedUserId);
	 *
	 * BulkWorkflowParticipantGroup item = new BulkWorkflowParticipantGroup();
	 * item.setWorkflowId(workflowId);
	 * item.setParticipantGroupName(participantGroupName);
	 * item.setUserIds(userIds);
	 *
	 * List&lt;BulkWorkflowParticipantGroup&gt; items = new ArrayList&lt;&gt;();
	 * items.add(item);
	 *
	 * BulkWorkflowJobStartResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.removeParticipantsFromMultipleWorkflows(items);</pre>
	 * @vapil.response <pre>
	 * System.out.println("JobId = " + response.getData().getJobId());</pre>
	 */
	public BulkWorkflowJobStartResponse removeParticipantsFromMultipleWorkflows(List<BulkWorkflowParticipantGroup> items) {
		String url = vaultClient.getAPIEndpoint(URL_INITIATE_BULK_WORKFLOW_ACTION)
				.replace("{action}", "removeparticipants");
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_CONTENT_TYPE, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);

		Map<String, Object> body = new LinkedHashMap<>();
		body.put(PARAM_ITEMS, items);

		ObjectMapper objectMapper = super.getBaseObjectMapper();
		String bodyData = "";
		try {
			bodyData = objectMapper.writeValueAsString(body);
		} catch (JsonProcessingException e) {
			//e.printStackTrace();
		}
		request.addRawString(HttpRequestConnector.HTTP_CONTENT_TYPE_JSON, bodyData);

		return send(HttpRequestConnector.HttpMethod.POST, request, BulkWorkflowJobStartResponse.class);
	}

	/**
	 * <b>Replace Participants on Multiple Workflows</b>
	 * <p>
	 * Replace members of participant groups across multiple active workflows in a single
	 * asynchronous job. Each item must be a unique (workflow id, participant group name) pair.
	 * For each group, Vault atomically removes the members not in the new set and adds the
	 * members that are new. Maximum 500 workflows per request.
	 *
	 * @param items The workflows and participant groups to replace membership for. Each item
	 *              requires a workflow id, a participant group name, and either the complete
	 *              set of user ids or group ids (or both) that will make up the new membership.
	 * @return BulkWorkflowJobStartResponse
	 * @vapil.api <pre>
	 * POST /api/{version}/object/workflow/actions/replaceparticipants</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/replace-participants-on-multiple-workflows' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/replace-participants-on-multiple-workflows</a>
	 * @vapil.request <pre>
	 * List&lt;Integer&gt; userIds = new ArrayList&lt;&gt;();
	 * userIds.add(newUserId);
	 *
	 * BulkWorkflowParticipantGroup item = new BulkWorkflowParticipantGroup();
	 * item.setWorkflowId(workflowId);
	 * item.setParticipantGroupName(participantGroupName);
	 * item.setUserIds(userIds);
	 *
	 * List&lt;BulkWorkflowParticipantGroup&gt; items = new ArrayList&lt;&gt;();
	 * items.add(item);
	 *
	 * BulkWorkflowJobStartResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.replaceParticipantsOnMultipleWorkflows(items);</pre>
	 * @vapil.response <pre>
	 * System.out.println("JobId = " + response.getData().getJobId());</pre>
	 */
	public BulkWorkflowJobStartResponse replaceParticipantsOnMultipleWorkflows(List<BulkWorkflowParticipantGroup> items) {
		String url = vaultClient.getAPIEndpoint(URL_INITIATE_BULK_WORKFLOW_ACTION)
				.replace("{action}", "replaceparticipants");
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_CONTENT_TYPE, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);

		Map<String, Object> body = new LinkedHashMap<>();
		body.put(PARAM_ITEMS, items);

		ObjectMapper objectMapper = super.getBaseObjectMapper();
		String bodyData = "";
		try {
			bodyData = objectMapper.writeValueAsString(body);
		} catch (JsonProcessingException e) {
			//e.printStackTrace();
		}
		request.addRawString(HttpRequestConnector.HTTP_CONTENT_TYPE_JSON, bodyData);

		return send(HttpRequestConnector.HttpMethod.POST, request, BulkWorkflowJobStartResponse.class);
	}

	/**
	 * <b>Replace Participant on All Active Workflows</b>
	 * <p>
	 * Replace one user or group for another across every active workflow in which the
	 * current user or group is a member. This endpoint is a one-for-one swap: the current
	 * user or group is removed and the new user or group is added in each affected
	 * participant group. Supply exactly one of currentUserId or currentGroupId, and exactly
	 * one of newUserId or newGroupId.
	 *
	 * @return BulkWorkflowJobStartResponse
	 * @vapil.api <pre>
	 * POST /api/{version}/object/workflow/actions/replaceparticipant</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/replace-participant-on-all-active-workflows' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/replace-participant-on-all-active-workflows</a>
	 * @vapil.request <pre>
	 * BulkWorkflowJobStartResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.setCurrentUserId(currentUserId)
	 * 				.setNewUserId(newUserId)
	 * 				.replaceParticipantOnAllActiveWorkflows();</pre>
	 * @vapil.response <pre>
	 * System.out.println("JobId = " + response.getData().getJobId());</pre>
	 */
	public BulkWorkflowJobStartResponse replaceParticipantOnAllActiveWorkflows() {
		String url = vaultClient.getAPIEndpoint(URL_INITIATE_BULK_WORKFLOW_ACTION)
				.replace("{action}", "replaceparticipant");
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_CONTENT_TYPE, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);

		Map<String, Object> body = new LinkedHashMap<>();
		if (currentUserId != null) {
			body.put(PARAM_CURRENT_USER_ID, currentUserId);
		}
		if (currentGroupId != null) {
			body.put(PARAM_CURRENT_GROUP_ID, currentGroupId);
		}
		if (newUserId != null) {
			body.put(PARAM_NEW_USER_ID, newUserId);
		}
		if (newGroupId != null) {
			body.put(PARAM_NEW_GROUP_ID, newGroupId);
		}

		ObjectMapper objectMapper = super.getBaseObjectMapper();
		String bodyData = "";
		try {
			bodyData = objectMapper.writeValueAsString(body);
		} catch (JsonProcessingException e) {
			//e.printStackTrace();
		}
		request.addRawString(HttpRequestConnector.HTTP_CONTENT_TYPE_JSON, bodyData);

		return send(HttpRequestConnector.HttpMethod.POST, request, BulkWorkflowJobStartResponse.class);
	}

	/**
	 * <b>Remove Participant from All Active Workflows</b>
	 * <p>
	 * Remove a single user or single group from every active workflow in which it currently
	 * appears as a member of an eligible participant group. Supply exactly one of userId or
	 * groupId. Organizations may use this endpoint in cases like offboarding, to remove a
	 * departing user from every active workflow they participate in.
	 *
	 * @return BulkWorkflowJobStartResponse
	 * @vapil.api <pre>
	 * POST /api/{version}/object/workflow/actions/removeparticipant</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/remove-participant-from-all-active-workflows' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/remove-participant-from-all-active-workflows</a>
	 * @vapil.request <pre>
	 * BulkWorkflowJobStartResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.setUserId(userId)
	 * 				.removeParticipantFromAllActiveWorkflows();</pre>
	 * @vapil.response <pre>
	 * System.out.println("JobId = " + response.getData().getJobId());</pre>
	 */
	public BulkWorkflowJobStartResponse removeParticipantFromAllActiveWorkflows() {
		String url = vaultClient.getAPIEndpoint(URL_INITIATE_BULK_WORKFLOW_ACTION)
				.replace("{action}", "removeparticipant");
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_CONTENT_TYPE, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);

		Map<String, Object> body = new LinkedHashMap<>();
		if (userId != null) {
			body.put(PARAM_USER_ID, userId);
		}
		if (groupId != null) {
			body.put(PARAM_GROUP_ID, groupId);
		}

		ObjectMapper objectMapper = super.getBaseObjectMapper();
		String bodyData = "";
		try {
			bodyData = objectMapper.writeValueAsString(body);
		} catch (JsonProcessingException e) {
			//e.printStackTrace();
		}
		request.addRawString(HttpRequestConnector.HTTP_CONTENT_TYPE_JSON, bodyData);

		return send(HttpRequestConnector.HttpMethod.POST, request, BulkWorkflowJobStartResponse.class);
	}

	/**
	 * <b>Retrieve Remove Participants from Multiple Workflows Results</b>
	 * <p>
	 * Retrieve per-workflow outcomes for a completed Remove Participants from Multiple
	 * Workflows request. Results are available once the job completes; while the job is
	 * still running, Vault returns an OPERATION_IN_PROGRESS error. Results are retained
	 * for 14 days after the job completes.
	 *
	 * @param jobId The job id returned by removeParticipantsFromMultipleWorkflows.
	 * @return BulkWorkflowRemoveParticipantsResultsResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/object/workflow/actions/removeparticipants/results/{job_id}</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/retrieve-remove-participants-from-multiple-workflows-results' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/retrieve-remove-participants-from-multiple-workflows-results</a>
	 * @vapil.request <pre>
	 * BulkWorkflowRemoveParticipantsResultsResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.retrieveRemoveParticipantsFromMultipleWorkflowsResults(jobId);</pre>
	 * @vapil.response <pre>
	 * System.out.println("Job Status = " + response.getData().getJob().getJobStatus());
	 * for (BulkWorkflowRemoveParticipantsResultsResponse.WorkflowResult result : response.getData().getResults()) {
	 *   System.out.println("-----Result-----");
	 *   System.out.println("Workflow Id = " + result.getWorkflowId());
	 *   System.out.println("Participant Group Name = " + result.getParticipantGroupName());
	 *   System.out.println("Response Status = " + result.getResponseStatus());
	 * }</pre>
	 */
	public BulkWorkflowRemoveParticipantsResultsResponse retrieveRemoveParticipantsFromMultipleWorkflowsResults(Integer jobId) {
		String url = vaultClient.getAPIEndpoint(URL_REMOVE_PARTICIPANTS_MULTIPLE_WORKFLOWS_RESULTS)
				.replace("{job_id}", String.valueOf(jobId));
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);

		if (limit != null) {
			request.addQueryParam(PARAM_LIMIT, limit);
		}

		if (offset != null) {
			request.addQueryParam(PARAM_OFFSET, offset);
		}

		return send(HttpRequestConnector.HttpMethod.GET, request, BulkWorkflowRemoveParticipantsResultsResponse.class);
	}

	/**
	 * <b>Retrieve Replace Participants on Multiple Workflows Results</b>
	 * <p>
	 * Retrieve per-workflow outcomes for a completed Replace Participants on Multiple
	 * Workflows request. Results are available once the job completes; while the job is
	 * still running, Vault returns an OPERATION_IN_PROGRESS error. Results are retained
	 * for 14 days after the job completes.
	 *
	 * @param jobId The job id returned by replaceParticipantsOnMultipleWorkflows.
	 * @return BulkWorkflowReplaceParticipantsResultsResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/object/workflow/actions/replaceparticipants/results/{job_id}</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/retrieve-replace-participants-on-multiple-workflows-results' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/retrieve-replace-participants-on-multiple-workflows-results</a>
	 * @vapil.request <pre>
	 * BulkWorkflowReplaceParticipantsResultsResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.retrieveReplaceParticipantsOnMultipleWorkflowsResults(jobId);</pre>
	 * @vapil.response <pre>
	 * System.out.println("Job Status = " + response.getData().getJob().getJobStatus());
	 * for (BulkWorkflowReplaceParticipantsResultsResponse.WorkflowResult result : response.getData().getResults()) {
	 *   System.out.println("-----Result-----");
	 *   System.out.println("Workflow Id = " + result.getWorkflowId());
	 *   System.out.println("Participant Group Name = " + result.getParticipantGroupName());
	 *   System.out.println("Response Status = " + result.getResponseStatus());
	 * }</pre>
	 */
	public BulkWorkflowReplaceParticipantsResultsResponse retrieveReplaceParticipantsOnMultipleWorkflowsResults(Integer jobId) {
		String url = vaultClient.getAPIEndpoint(URL_REPLACE_PARTICIPANTS_MULTIPLE_WORKFLOWS_RESULTS)
				.replace("{job_id}", String.valueOf(jobId));
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);

		if (limit != null) {
			request.addQueryParam(PARAM_LIMIT, limit);
		}

		if (offset != null) {
			request.addQueryParam(PARAM_OFFSET, offset);
		}

		return send(HttpRequestConnector.HttpMethod.GET, request, BulkWorkflowReplaceParticipantsResultsResponse.class);
	}

	/**
	 * <b>Retrieve Replace Participant on All Active Workflows Results</b>
	 * <p>
	 * Retrieve per-workflow outcomes for a completed Replace Participant on All Active
	 * Workflows request. Results are available once the job completes; while the job is
	 * still running, Vault returns an OPERATION_IN_PROGRESS error. Results are retained
	 * for 14 days after the job completes.
	 *
	 * @param jobId The job id returned by replaceParticipantOnAllActiveWorkflows.
	 * @return BulkWorkflowReplaceParticipantResultsResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/object/workflow/actions/replaceparticipant/results/{job_id}</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/retrieve-replace-participant-on-all-active-workflows-results' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/retrieve-replace-participant-on-all-active-workflows-results</a>
	 * @vapil.request <pre>
	 * BulkWorkflowReplaceParticipantResultsResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.retrieveReplaceParticipantOnAllActiveWorkflowsResults(jobId);</pre>
	 * @vapil.response <pre>
	 * System.out.println("Job Status = " + response.getData().getJob().getJobStatus());
	 * for (BulkWorkflowReplaceParticipantResultsResponse.WorkflowResult result : response.getData().getResults()) {
	 *   System.out.println("-----Result-----");
	 *   System.out.println("Workflow Id = " + result.getWorkflowId());
	 *   System.out.println("Participant Group Name = " + result.getParticipantGroupName());
	 *   System.out.println("Response Status = " + result.getResponseStatus());
	 *   System.out.println("Removed Identity Type = " + result.getRemovedIdentity().getType());
	 *   System.out.println("Removed Identity Id = " + result.getRemovedIdentity().getId());
	 *   System.out.println("Added Identity Type = " + result.getAddedIdentity().getType());
	 *   System.out.println("Added Identity Id = " + result.getAddedIdentity().getId());
	 * }</pre>
	 */
	public BulkWorkflowReplaceParticipantResultsResponse retrieveReplaceParticipantOnAllActiveWorkflowsResults(Integer jobId) {
		String url = vaultClient.getAPIEndpoint(URL_REPLACE_PARTICIPANT_ALL_ACTIVE_WORKFLOWS_RESULTS)
				.replace("{job_id}", String.valueOf(jobId));
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);

		if (limit != null) {
			request.addQueryParam(PARAM_LIMIT, limit);
		}

		if (offset != null) {
			request.addQueryParam(PARAM_OFFSET, offset);
		}

		return send(HttpRequestConnector.HttpMethod.GET, request, BulkWorkflowReplaceParticipantResultsResponse.class);
	}

	/**
	 * <b>Retrieve Remove Participant from All Active Workflows Results</b>
	 * <p>
	 * Retrieve per-workflow outcomes for a completed Remove Participant from All Active
	 * Workflows request. Results are available once the job completes; while the job is
	 * still running, Vault returns an OPERATION_IN_PROGRESS error. Results are retained
	 * for 14 days after the job completes.
	 *
	 * @param jobId The job id returned by removeParticipantFromAllActiveWorkflows.
	 * @return BulkWorkflowRemoveParticipantResultsResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/object/workflow/actions/removeparticipant/results/{job_id}</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/retrieve-remove-participant-from-all-active-workflows-results' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/retrieve-remove-participant-from-all-active-workflows-results</a>
	 * @vapil.request <pre>
	 * BulkWorkflowRemoveParticipantResultsResponse response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.retrieveRemoveParticipantFromAllActiveWorkflowsResults(jobId);</pre>
	 * @vapil.response <pre>
	 * System.out.println("Job Status = " + response.getData().getJob().getJobStatus());
	 * for (BulkWorkflowRemoveParticipantResultsResponse.WorkflowResult result : response.getData().getResults()) {
	 *   System.out.println("-----Result-----");
	 *   System.out.println("Workflow Id = " + result.getWorkflowId());
	 *   System.out.println("Participant Group Name = " + result.getParticipantGroupName());
	 *   System.out.println("Response Status = " + result.getResponseStatus());
	 *   System.out.println("Removed Identity Type = " + result.getRemovedIdentity().getType());
	 *   System.out.println("Removed Identity Id = " + result.getRemovedIdentity().getId());
	 * }</pre>
	 */
	public BulkWorkflowRemoveParticipantResultsResponse retrieveRemoveParticipantFromAllActiveWorkflowsResults(Integer jobId) {
		String url = vaultClient.getAPIEndpoint(URL_REMOVE_PARTICIPANT_ALL_ACTIVE_WORKFLOWS_RESULTS)
				.replace("{job_id}", String.valueOf(jobId));
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);

		if (limit != null) {
			request.addQueryParam(PARAM_LIMIT, limit);
		}

		if (offset != null) {
			request.addQueryParam(PARAM_OFFSET, offset);
		}

		return send(HttpRequestConnector.HttpMethod.GET, request, BulkWorkflowRemoveParticipantResultsResponse.class);
	}

	/**
	 * <b>Retrieve Cancel Workflow Action Details</b> <br>
	 *
	 * @param action The name of the workflow action
	 * @return BulkWorkflowActionDetailsResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/object/workflow/actions/{action}</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/retrieve-bulk-workflow-action-details' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/retrieve-bulk-workflow-action-details</a>
	 * @vapil.request <pre>
	 * BulkWorkflowActionDetailsResponse resp = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.retrieveBulkWorkflowActionDetails();</pre>
	 * @vapil.response <pre>
	 * if (resp.isSuccessful() {
	 *   if (resp.getDetails() != null) {
	 *     System.out.println("Name " + resp.getName() +"\n");
	 *     if resp.getDetails().getControls() != null &amp;&amp; !resp.getDetails().getControls().isEmpty()) {
	 *       System.out.println("Controls Exist\n");
	 *
	 *       for (Control control : resp.getControls()) {
	 *         System.out.println("  ------------------------------");
	 *         System.out.println("  Type " + control.getType());
	 *         System.out.println("  Label " + action.getLabel());
	 *
	 *         if control.getPrompts() != null &amp;&amp; !control.getPrompts().isEmpty()) {
	 *           System.out.println("  Prompts Exist");
	 *           System.out.println("    ------------------------------");
	 *           for (Prompt prompt : control.getPrompts()) {
	 *               System.out.println("    Name " + prompt.getName());
	 *               System.out.println("    Label " + prompt.getLabel());
	 *               System.out.println("    Required " + prompt.getRequired());
	 *               System.out.println("    Multi-Value " + prompt.getMultiValue());
	 *           }
	 *         } else {
	 *             System.out.println("  No Prompts Exist");
	 *         }
	 *       } else {
	 *         System.out.println("No Controls Exist\n");
	 *       }
	 *     }
	 *   }
	 * }
	 *   </pre>
	 */
	public BulkWorkflowActionDetailsResponse retrieveBulkWorkflowActionDetails(String action) {
		String url = vaultClient.getAPIEndpoint(URL_BULK_WORKFLOW_ACTION_DETAILS)
				.replace("{action}", action);
		HttpRequestConnector request = new HttpRequestConnector(url);
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);
		return send(HttpRequestConnector.HttpMethod.GET, request, BulkWorkflowActionDetailsResponse.class);
	}

	/**
	 * <b>Retrieve Bulk Workflow Actions</b> <br>
	 * Retrieve All available workflow actions that can be initiated on a workflow which:
	 * <ul>
	 *     <li>The authenticated user has permissions to view or initiate</li>
	 *     <li>Can be initiated through the API</li>
	 * </ul>
	 *
	 * @return BulkWorkflowActionsResponse
	 * @vapil.api <pre>
	 * GET /api/{version}/object/workflow/actions</pre>
	 * @vapil.vaultlink <a href='https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/retrieve-bulk-workflow-actions' target='_blank'>https://general.veevavault.dev/vault-api/api-reference/26.3/workflows/bulk-active-workflow-actions/retrieve-bulk-workflow-actions</a>
	 * @vapil.request <pre>
	 * BulkWorkflowActionsResponse resp = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
	 * 				.retrieveBulkWorkflowActions();</pre>
	 * @vapil.response <pre>
	 * if (resp.isSuccessful() &amp;&amp; resp.getActionsItems() != null &amp;&amp; !resp.getActionsItems().isEmpty()) {
	 *   System.out.println("Actions Exist\n");
	 *
	 *   for (ActionItem action : resp.getActionsItems()) {
	 *     System.out.println("------------------------------");
	 *     System.out.println("Name " + action.getName());
	 *     System.out.println("Label " + action.getLabel());
	 *     }
	 * } else {
	 *   System.out.println("No Actions Exist\n");
	 * }</pre>
	 */
	public BulkWorkflowActionsResponse retrieveBulkWorkflowActions() {
		HttpRequestConnector request = new HttpRequestConnector(vaultClient.getAPIEndpoint(URL_BULK_WORKFLOW_ACTIONS));
		request.addHeaderParam(HttpRequestConnector.HTTP_HEADER_ACCEPT, HttpRequestConnector.HTTP_CONTENT_TYPE_JSON);
		return send(HttpRequestConnector.HttpMethod.GET, request, BulkWorkflowActionsResponse.class);
	}

	/**
	 *
	 *
	 * @param taskIds list of task ids
	 * @return BulkActiveWorkflowActionRequest
	 */
	public BulkActiveWorkflowActionRequest setTaskIds(List<Integer> taskIds) {
		this.taskIds = taskIds;
		return this;
	}

	/**
	 *
	 *
	 * @param userIds list of user ids
	 * @return BulkActiveWorkflowActionRequest
	 */
	public BulkActiveWorkflowActionRequest setUserIds(List<Integer> userIds) {
		this.userIds = userIds;
		return this;
	}

	/**
	 *
	 *
	 * @param limit The page size, ranging from 1 to 500. Defaults to 200.
	 * @return BulkActiveWorkflowActionRequest
	 */
	public BulkActiveWorkflowActionRequest setLimit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/**
	 *
	 *
	 * @param offset Paginate the results displayed per page by specifying the amount of offset. If omitted, defaults to 0.
	 * @return BulkActiveWorkflowActionRequest
	 */
	public BulkActiveWorkflowActionRequest setOffset(Integer offset) {
		this.offset = offset;
		return this;
	}

	/**
	 *
	 *
	 * @param currentUserId The Vault user ID to swap out. Supply exactly one of currentUserId or currentGroupId.
	 * @return BulkActiveWorkflowActionRequest
	 */
	public BulkActiveWorkflowActionRequest setCurrentUserId(Integer currentUserId) {
		this.currentUserId = currentUserId;
		return this;
	}

	/**
	 *
	 *
	 * @param currentGroupId The Vault user group ID to swap out. Supply exactly one of currentUserId or currentGroupId.
	 * @return BulkActiveWorkflowActionRequest
	 */
	public BulkActiveWorkflowActionRequest setCurrentGroupId(Integer currentGroupId) {
		this.currentGroupId = currentGroupId;
		return this;
	}

	/**
	 *
	 *
	 * @param newUserId The Vault user ID to swap in. Supply exactly one of newUserId or newGroupId.
	 * @return BulkActiveWorkflowActionRequest
	 */
	public BulkActiveWorkflowActionRequest setNewUserId(Integer newUserId) {
		this.newUserId = newUserId;
		return this;
	}

	/**
	 *
	 *
	 * @param newGroupId The Vault user group ID to swap in. Supply exactly one of newUserId or newGroupId.
	 * @return BulkActiveWorkflowActionRequest
	 */
	public BulkActiveWorkflowActionRequest setNewGroupId(Integer newGroupId) {
		this.newGroupId = newGroupId;
		return this;
	}

	/**
	 *
	 *
	 * @param userId The Vault user ID to remove. Supply exactly one of userId or groupId.
	 * @return BulkActiveWorkflowActionRequest
	 */
	public BulkActiveWorkflowActionRequest setUserId(Integer userId) {
		this.userId = userId;
		return this;
	}

	/**
	 *
	 *
	 * @param groupId The Vault user group ID to remove. Supply exactly one of userId or groupId.
	 * @return BulkActiveWorkflowActionRequest
	 */
	public BulkActiveWorkflowActionRequest setGroupId(Integer groupId) {
		this.groupId = groupId;
		return this;
	}
}
