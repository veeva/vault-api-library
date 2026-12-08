package com.veeva.vault.vapil.api.request;

import com.veeva.vault.vapil.api.client.VaultClient;
import com.veeva.vault.vapil.api.model.common.BulkWorkflowParticipantGroup;
import com.veeva.vault.vapil.api.model.response.*;
import com.veeva.vault.vapil.extension.JobStatusHelper;
import com.veeva.vault.vapil.extension.ObjectRecordRequestHelper;
import com.veeva.vault.vapil.extension.VaultClientParameterResolver;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Tag("BulkWorkflow")
@ExtendWith(VaultClientParameterResolver.class)
public class BulkActiveWorkflowActionRequestTest {

    static final String OBJECT_NAME = "vapil_test_object__c";
    static final String MULTI_RECORD_WORKFLOW_NAME = "Objectworkflow.vapil_test_object_workflow__c";
    private static VaultClient vaultClient;

    @BeforeAll
    static void setup(VaultClient client) {
        vaultClient = client;
        Assertions.assertTrue(vaultClient.getAuthenticationResponse().isSuccessful());
    }

    @Test
    @Disabled
    public void restCancelTasks(VaultClient vaultClient) {
        List<Integer> ids = Arrays.asList(new Integer[]{1000,1001});
        //Dummy IDs, the job will be initialized successfully, but likely to fail since the IDs are not real.
        BulkWorkflowJobStartResponse resp = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                .setTaskIds(ids)
                .cancelWorkflowTasks();
        Assertions.assertTrue(resp.isSuccessful());
        Assertions.assertNotNull(resp.getData());
        Assertions.assertNotNull(resp.getData().getJobId());

    }

    @Test
    @Disabled
    public void restCancelWorkflow(VaultClient vaultClient) {
        List<Integer> ids = Arrays.asList(new Integer[]{1000,1001});
        //Dummy IDs, the job will be initialized successfully, but likely to fail since the IDs are not real.
        BulkWorkflowJobStartResponse resp = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                .cancelWorkflows(ids);
        Assertions.assertTrue(resp.isSuccessful());
        Assertions.assertNotNull(resp.getData());
        Assertions.assertNotNull(resp.getData().getJobId());

    }

    @Test
    @Disabled
    public void testReassignTasks(VaultClient vaultClient) {
        BulkWorkflowJobStartResponse resp = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                .reassignTasks(12345, 67890);
        Assertions.assertTrue(resp.isSuccessful());
        Assertions.assertNotNull(resp.getData());
        Assertions.assertNotNull(resp.getData().getJobId());
    }

    @Test
    @Disabled
    public void testReplaceWorkflowOwner(VaultClient vaultClient) {
        BulkWorkflowJobStartResponse resp = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                .replaceWorkflowOwner(12345, 67890);
        Assertions.assertTrue(resp.isSuccessful());
        Assertions.assertNotNull(resp.getData());
        Assertions.assertNotNull(resp.getData().getJobId());
    }

    @Test
    @Disabled
    public void testRetrieveBulkWorkflowActions( VaultClient vaultClient) {
        BulkWorkflowActionsResponse resp = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                .retrieveBulkWorkflowActions();
        Assertions.assertTrue(resp.isSuccessful());
        Assertions.assertNotNull(resp.getData());
        Assertions.assertNotEquals(0, resp.getData().size());
    }

    @Test
    @Disabled
    public void testRetrieveBulkWorkflowActionDetails( VaultClient vaultClient) {
        BulkWorkflowActionsResponse prep = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                .retrieveBulkWorkflowActions();
        Assertions.assertTrue(prep.isSuccessful());
        Assertions.assertNotNull(prep.getData());
        Assertions.assertFalse(prep.getData().isEmpty());

        String action = prep.getData().get(0).getName();
        BulkWorkflowActionDetailsResponse resp = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                .retrieveBulkWorkflowActionDetails(action);
        Assertions.assertTrue(resp.isSuccessful());
        Assertions.assertNotNull(resp.getData());

        BulkWorkflowActionDetailsResponse.BulkWorkflowActionDetails detail = resp.getData();
        Assertions.assertNotNull(detail.getName());
        Assertions.assertNotNull(detail.getControls());
        Assertions.assertFalse(detail.getControls().isEmpty());

        BulkWorkflowActionDetailsResponse.Control control = detail.getControls().get(0);
        Assertions.assertNotNull(control.getLabel());
        Assertions.assertNotNull(control.getType());
        Assertions.assertNotNull(control.getPrompts());
        Assertions.assertFalse(control.getPrompts().isEmpty());

        BulkWorkflowActionDetailsResponse.Prompt prompt = control.getPrompts().get(0);
        Assertions.assertNotNull(prompt.getRequired());
        Assertions.assertNotNull(prompt.getLabel());
        Assertions.assertNotNull(prompt.getMultiValue());
        Assertions.assertNotNull(prompt.getName());

    }

    @Nested
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("remove participants on multiple active workflows")
    class TestRemoveParticipantsFromMultipleWorkflows {

        static final String PARTICIPANT_GROUP_NAME = "part_owners__c";

        BulkWorkflowJobStartResponse response = null;
        List<String> recordIds = new ArrayList<>();
        int workflowId;
        Integer jobId;

        @BeforeAll
        public void setup() throws InterruptedException, IOException {
//            Create Object record
            ObjectRecordBulkResponse createResponse = ObjectRecordRequestHelper.createMultipleObjectRecords(vaultClient, 1);
            assertTrue(createResponse.isSuccessful());

            for (ObjectRecordResponse objectRecordResponse : createResponse.getData()) {
                assertTrue(objectRecordResponse.isSuccessful());
                recordIds.add(objectRecordResponse.getData().getId());
            }
            Thread.sleep(3000);

//            Initiate Workflow on Object record
            Map<String, Object> bodyParams = new HashMap<>();
            bodyParams.put("contents__sys", String.format("Object:%s.%s", OBJECT_NAME, recordIds.get(0)));
            bodyParams.put("description__sys", "Description for Test Workflow");
            bodyParams.put("part_owners__c", "user:" + vaultClient.getUserId());

            ObjectMultiRecordWorkflowInitiateResponse initiateWorkflowResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .setBodyParams(bodyParams)
                    .initiateMultiRecordWorkflow(MULTI_RECORD_WORKFLOW_NAME);
            assertTrue(initiateWorkflowResponse.isSuccessful());
            workflowId = Integer.parseInt(initiateWorkflowResponse.getData().getWorkflowId());
            Thread.sleep(3000);
        }

        @AfterAll
        public void teardown() throws IOException {
//            Wait for the remove participants job to complete
            boolean jobCompleted = JobStatusHelper.checkJobCompletion(vaultClient, jobId);
            assertTrue(jobCompleted);

//            Cancel Workflow
            VaultResponse actionResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .initiateWorkflowAction(workflowId, "cancel");
            assertTrue(actionResponse.isSuccessful());

//            Delete Object record
            ObjectRecordBulkResponse deleteResponse = ObjectRecordRequestHelper.deleteObjectRecords(vaultClient, recordIds);
            assertTrue(deleteResponse.isSuccessful());
        }

        @Test
        @Order(1)
        void testRequest() {
            List<Integer> userIds = new ArrayList<>();
            userIds.add(Integer.parseInt(vaultClient.getUserId()));

            BulkWorkflowParticipantGroup item = new BulkWorkflowParticipantGroup();
            item.setWorkflowId(workflowId);
            item.setParticipantGroupName(PARTICIPANT_GROUP_NAME);
            item.setUserIds(userIds);

            List<BulkWorkflowParticipantGroup> items = new ArrayList<>();
            items.add(item);

            response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                    .removeParticipantsFromMultipleWorkflows(items);

            Assertions.assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getData());
            assertNotNull(response.getData().getJobId());
            assertNotNull(response.getData().getUrl());
            assertNotNull(response.getData().getResultsUrl());

            jobId = response.getData().getJobId();
        }
    }

    @Nested
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("replace participants on multiple active workflows")
    class TestReplaceParticipantsOnMultipleWorkflows {

        static final String PARTICIPANT_GROUP_NAME = "part_owners__c";

        BulkWorkflowJobStartResponse response = null;
        List<String> recordIds = new ArrayList<>();
        int workflowId;
        Integer jobId;

        @BeforeAll
        public void setup() throws InterruptedException, IOException {
//            Create Object record
            ObjectRecordBulkResponse createResponse = ObjectRecordRequestHelper.createMultipleObjectRecords(vaultClient, 1);
            assertTrue(createResponse.isSuccessful());

            for (ObjectRecordResponse objectRecordResponse : createResponse.getData()) {
                assertTrue(objectRecordResponse.isSuccessful());
                recordIds.add(objectRecordResponse.getData().getId());
            }
            Thread.sleep(3000);

//            Initiate Workflow on Object record
            Map<String, Object> bodyParams = new HashMap<>();
            bodyParams.put("contents__sys", String.format("Object:%s.%s", OBJECT_NAME, recordIds.get(0)));
            bodyParams.put("description__sys", "Description for Test Workflow");
            bodyParams.put("part_owners__c", "user:" + vaultClient.getUserId());

            ObjectMultiRecordWorkflowInitiateResponse initiateWorkflowResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .setBodyParams(bodyParams)
                    .initiateMultiRecordWorkflow(MULTI_RECORD_WORKFLOW_NAME);
            assertTrue(initiateWorkflowResponse.isSuccessful());
            workflowId = Integer.parseInt(initiateWorkflowResponse.getData().getWorkflowId());
            Thread.sleep(3000);
        }

        @AfterAll
        public void teardown() throws IOException {
//            Wait for the replace participants job to complete
            boolean jobCompleted = JobStatusHelper.checkJobCompletion(vaultClient, jobId);
            assertTrue(jobCompleted);

//            Cancel Workflow
            VaultResponse actionResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .initiateWorkflowAction(workflowId, "cancel");
            assertTrue(actionResponse.isSuccessful());

//            Delete Object record
            ObjectRecordBulkResponse deleteResponse = ObjectRecordRequestHelper.deleteObjectRecords(vaultClient, recordIds);
            assertTrue(deleteResponse.isSuccessful());
        }

        @Test
        @Order(1)
        void testRequest() {
            List<Integer> userIds = new ArrayList<>();
            userIds.add(Integer.parseInt(vaultClient.getUserId()));

            BulkWorkflowParticipantGroup item = new BulkWorkflowParticipantGroup();
            item.setWorkflowId(workflowId);
            item.setParticipantGroupName(PARTICIPANT_GROUP_NAME);
            item.setUserIds(userIds);

            List<BulkWorkflowParticipantGroup> items = new ArrayList<>();
            items.add(item);

            response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                    .replaceParticipantsOnMultipleWorkflows(items);

            Assertions.assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getData());
            assertNotNull(response.getData().getJobId());
            assertNotNull(response.getData().getUrl());
            assertNotNull(response.getData().getResultsUrl());

            jobId = response.getData().getJobId();
        }
    }

    @Nested
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("replace participant on all active workflows")
    class TestReplaceParticipantOnAllActiveWorkflows {

        static final String NEW_USER_USERNAME = "vapil.test@developersupport.com";

        BulkWorkflowJobStartResponse response = null;
        List<String> recordIds = new ArrayList<>();
        int workflowId;
        Integer jobId;
        Integer newUserId;

        @BeforeAll
        public void setup() throws InterruptedException, IOException {
//            Query for a second user to swap in
            String query = String.format("SELECT id FROM user__sys WHERE username__sys = '%s'", NEW_USER_USERNAME);
            QueryResponse queryResponse = vaultClient.newRequest(QueryRequest.class)
                    .query(query);
            assertFalse(queryResponse.hasErrors());
            assertNotNull(queryResponse.getData());
            assertFalse(queryResponse.getData().isEmpty());
            newUserId = Integer.parseInt(queryResponse.getData().get(0).getString("id"));

//            Create Object record
            ObjectRecordBulkResponse createResponse = ObjectRecordRequestHelper.createMultipleObjectRecords(vaultClient, 1);
            assertTrue(createResponse.isSuccessful());

            for (ObjectRecordResponse objectRecordResponse : createResponse.getData()) {
                assertTrue(objectRecordResponse.isSuccessful());
                recordIds.add(objectRecordResponse.getData().getId());
            }
            Thread.sleep(3000);

//            Initiate Workflow on Object record
            Map<String, Object> bodyParams = new HashMap<>();
            bodyParams.put("contents__sys", String.format("Object:%s.%s", OBJECT_NAME, recordIds.get(0)));
            bodyParams.put("description__sys", "Description for Test Workflow");
            bodyParams.put("part_owners__c", "user:" + vaultClient.getUserId());

            ObjectMultiRecordWorkflowInitiateResponse initiateWorkflowResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .setBodyParams(bodyParams)
                    .initiateMultiRecordWorkflow(MULTI_RECORD_WORKFLOW_NAME);
            assertTrue(initiateWorkflowResponse.isSuccessful());
            workflowId = Integer.parseInt(initiateWorkflowResponse.getData().getWorkflowId());
            Thread.sleep(3000);
        }

        @AfterAll
        public void teardown() throws IOException {
//            Wait for the replace participant job to complete
            boolean jobCompleted = JobStatusHelper.checkJobCompletion(vaultClient, jobId);
            assertTrue(jobCompleted);

//            Cancel Workflow
            VaultResponse actionResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .initiateWorkflowAction(workflowId, "cancel");
            assertTrue(actionResponse.isSuccessful());

//            Delete Object record
            ObjectRecordBulkResponse deleteResponse = ObjectRecordRequestHelper.deleteObjectRecords(vaultClient, recordIds);
            assertTrue(deleteResponse.isSuccessful());
        }

        @Test
        @Order(1)
        void testRequest() {
            response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                    .setCurrentUserId(Integer.parseInt(vaultClient.getUserId()))
                    .setNewUserId(newUserId)
                    .replaceParticipantOnAllActiveWorkflows();

            Assertions.assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getData());
            assertNotNull(response.getData().getJobId());
            assertNotNull(response.getData().getUrl());
            assertNotNull(response.getData().getResultsUrl());

            jobId = response.getData().getJobId();
        }
    }

    @Nested
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("remove participant on all active workflows")
    class TestRemoveParticipantFromAllActiveWorkflows {

        BulkWorkflowJobStartResponse response = null;
        List<String> recordIds = new ArrayList<>();
        int workflowId;
        Integer jobId;

        @BeforeAll
        public void setup() throws InterruptedException, IOException {
//            Create Object record
            ObjectRecordBulkResponse createResponse = ObjectRecordRequestHelper.createMultipleObjectRecords(vaultClient, 1);
            assertTrue(createResponse.isSuccessful());

            for (ObjectRecordResponse objectRecordResponse : createResponse.getData()) {
                assertTrue(objectRecordResponse.isSuccessful());
                recordIds.add(objectRecordResponse.getData().getId());
            }
            Thread.sleep(3000);

//            Initiate Workflow on Object record
            Map<String, Object> bodyParams = new HashMap<>();
            bodyParams.put("contents__sys", String.format("Object:%s.%s", OBJECT_NAME, recordIds.get(0)));
            bodyParams.put("description__sys", "Description for Test Workflow");
            bodyParams.put("part_owners__c", "user:" + vaultClient.getUserId());

            ObjectMultiRecordWorkflowInitiateResponse initiateWorkflowResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .setBodyParams(bodyParams)
                    .initiateMultiRecordWorkflow(MULTI_RECORD_WORKFLOW_NAME);
            assertTrue(initiateWorkflowResponse.isSuccessful());
            workflowId = Integer.parseInt(initiateWorkflowResponse.getData().getWorkflowId());
            Thread.sleep(3000);
        }

        @AfterAll
        public void teardown() throws IOException {
//            Wait for the remove participant job to complete
            boolean jobCompleted = JobStatusHelper.checkJobCompletion(vaultClient, jobId);
            assertTrue(jobCompleted);

//            Cancel Workflow
            VaultResponse actionResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .initiateWorkflowAction(workflowId, "cancel");
            assertTrue(actionResponse.isSuccessful());

//            Delete Object record
            ObjectRecordBulkResponse deleteResponse = ObjectRecordRequestHelper.deleteObjectRecords(vaultClient, recordIds);
            assertTrue(deleteResponse.isSuccessful());
        }

        @Test
        @Order(1)
        void testRequest() {
            response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                    .setUserId(Integer.parseInt(vaultClient.getUserId()))
                    .removeParticipantFromAllActiveWorkflows();

            Assertions.assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getData());
            assertNotNull(response.getData().getJobId());
            assertNotNull(response.getData().getUrl());
            assertNotNull(response.getData().getResultsUrl());

            jobId = response.getData().getJobId();
        }
    }

    @Nested
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("retrieve replace participant on all active workflows results")
    class TestRetrieveReplaceParticipantOnAllActiveWorkflowsResults {

        static final String NEW_USER_USERNAME = "vapil.test@developersupport.com";

        BulkWorkflowReplaceParticipantResultsResponse response = null;
        List<String> recordIds = new ArrayList<>();
        int workflowId;
        Integer jobId;
        Integer newUserId;

        @BeforeAll
        public void setup() throws InterruptedException, IOException {
//            Query for a second user to swap in
            String query = String.format("SELECT id FROM user__sys WHERE username__sys = '%s'", NEW_USER_USERNAME);
            QueryResponse queryResponse = vaultClient.newRequest(QueryRequest.class)
                    .query(query);
            assertFalse(queryResponse.hasErrors());
            assertNotNull(queryResponse.getData());
            assertFalse(queryResponse.getData().isEmpty());
            newUserId = Integer.parseInt(queryResponse.getData().get(0).getString("id"));

//            Create Object record
            ObjectRecordBulkResponse createResponse = ObjectRecordRequestHelper.createMultipleObjectRecords(vaultClient, 1);
            assertTrue(createResponse.isSuccessful());

            for (ObjectRecordResponse objectRecordResponse : createResponse.getData()) {
                assertTrue(objectRecordResponse.isSuccessful());
                recordIds.add(objectRecordResponse.getData().getId());
            }
            Thread.sleep(3000);

//            Initiate Workflow on Object record
            Map<String, Object> bodyParams = new HashMap<>();
            bodyParams.put("contents__sys", String.format("Object:%s.%s", OBJECT_NAME, recordIds.get(0)));
            bodyParams.put("description__sys", "Description for Test Workflow");
            bodyParams.put("part_owners__c", "user:" + vaultClient.getUserId());

            ObjectMultiRecordWorkflowInitiateResponse initiateWorkflowResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .setBodyParams(bodyParams)
                    .initiateMultiRecordWorkflow(MULTI_RECORD_WORKFLOW_NAME);
            assertTrue(initiateWorkflowResponse.isSuccessful());
            workflowId = Integer.parseInt(initiateWorkflowResponse.getData().getWorkflowId());
            Thread.sleep(3000);

//            Replace Participant on All Active Workflows to get a Job Id
            BulkWorkflowJobStartResponse replaceParticipantResponse = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                    .setCurrentUserId(Integer.parseInt(vaultClient.getUserId()))
                    .setNewUserId(newUserId)
                    .replaceParticipantOnAllActiveWorkflows();
            assertTrue(replaceParticipantResponse.isSuccessful());
            assertNotNull(replaceParticipantResponse.getData());
            jobId = replaceParticipantResponse.getData().getJobId();
            assertNotNull(jobId);

//            Wait for the replace participant job to complete
            boolean jobCompleted = JobStatusHelper.checkJobCompletion(vaultClient, jobId);
            assertTrue(jobCompleted);
        }

        @AfterAll
        public void teardown() throws IOException {
//            Cancel Workflow
            VaultResponse actionResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .initiateWorkflowAction(workflowId, "cancel");
            assertTrue(actionResponse.isSuccessful());

//            Delete Object record
            ObjectRecordBulkResponse deleteResponse = ObjectRecordRequestHelper.deleteObjectRecords(vaultClient, recordIds);
            assertTrue(deleteResponse.isSuccessful());
        }

        @Test
        @Order(1)
        void testRequest() {
            response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                    .setLimit(200)
                    .setOffset(0)
                    .retrieveReplaceParticipantOnAllActiveWorkflowsResults(jobId);

            Assertions.assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getData());
            assertNotNull(response.getData().getUrl());

            assertNotNull(response.getData().getResponseDetails());
            assertNotNull(response.getData().getResponseDetails().getLimit());
            assertNotNull(response.getData().getResponseDetails().getOffset());
            assertNotNull(response.getData().getResponseDetails().getSize());
            assertNotNull(response.getData().getResponseDetails().getTotal());

            assertNotNull(response.getData().getJob());
            assertNotNull(response.getData().getJob().getJobId());
            assertNotNull(response.getData().getJob().getAction());
            assertNotNull(response.getData().getJob().getJobStatus());
            assertNotNull(response.getData().getJob().getStartedDate());
            assertNotNull(response.getData().getJob().getCompletedDate());
            assertNotNull(response.getData().getJob().getSucceededCount());
            assertNotNull(response.getData().getJob().getWarningCount());
            assertNotNull(response.getData().getJob().getFailedCount());

            assertNotNull(response.getData().getResults());
            assertFalse(response.getData().getResults().isEmpty());

            BulkWorkflowReplaceParticipantResultsResponse.WorkflowResult result = response.getData().getResults().get(0);
            assertNotNull(result.getWorkflowId());
            assertNotNull(result.getParticipantGroupName());
            assertNotNull(result.getResponseStatus());

            assertNotNull(result.getRemovedIdentity());
            assertNotNull(result.getRemovedIdentity().getType());
            assertNotNull(result.getRemovedIdentity().getId());

            assertNotNull(result.getAddedIdentity());
            assertNotNull(result.getAddedIdentity().getType());
            assertNotNull(result.getAddedIdentity().getId());
        }
    }

    @Nested
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("retrieve remove participants on multiple workflows results")
    class TestRetrieveRemoveParticipantsFromMultipleWorkflowsResults {

        static final String PARTICIPANT_GROUP_NAME = "part_owners__c";

        BulkWorkflowRemoveParticipantsResultsResponse response = null;
        List<String> recordIds = new ArrayList<>();
        int workflowId;
        Integer jobId;

        @BeforeAll
        public void setup() throws InterruptedException, IOException {
//            Create Object record
            ObjectRecordBulkResponse createResponse = ObjectRecordRequestHelper.createMultipleObjectRecords(vaultClient, 1);
            assertTrue(createResponse.isSuccessful());

            for (ObjectRecordResponse objectRecordResponse : createResponse.getData()) {
                assertTrue(objectRecordResponse.isSuccessful());
                recordIds.add(objectRecordResponse.getData().getId());
            }
            Thread.sleep(3000);

//            Initiate Workflow on Object record
            Map<String, Object> bodyParams = new HashMap<>();
            bodyParams.put("contents__sys", String.format("Object:%s.%s", OBJECT_NAME, recordIds.get(0)));
            bodyParams.put("description__sys", "Description for Test Workflow");
            bodyParams.put("part_owners__c", "user:" + vaultClient.getUserId());

            ObjectMultiRecordWorkflowInitiateResponse initiateWorkflowResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .setBodyParams(bodyParams)
                    .initiateMultiRecordWorkflow(MULTI_RECORD_WORKFLOW_NAME);
            assertTrue(initiateWorkflowResponse.isSuccessful());
            workflowId = Integer.parseInt(initiateWorkflowResponse.getData().getWorkflowId());
            Thread.sleep(3000);

//            Remove Participants from the Workflow to get a Job Id
            List<Integer> userIds = new ArrayList<>();
            userIds.add(Integer.parseInt(vaultClient.getUserId()));

            BulkWorkflowParticipantGroup item = new BulkWorkflowParticipantGroup();
            item.setWorkflowId(workflowId);
            item.setParticipantGroupName(PARTICIPANT_GROUP_NAME);
            item.setUserIds(userIds);

            List<BulkWorkflowParticipantGroup> items = new ArrayList<>();
            items.add(item);

            BulkWorkflowJobStartResponse removeParticipantsResponse = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                    .removeParticipantsFromMultipleWorkflows(items);
            assertTrue(removeParticipantsResponse.isSuccessful());
            assertNotNull(removeParticipantsResponse.getData());
            jobId = removeParticipantsResponse.getData().getJobId();
            assertNotNull(jobId);

//            Wait for the remove participants job to complete
            boolean jobCompleted = JobStatusHelper.checkJobCompletion(vaultClient, jobId);
            assertTrue(jobCompleted);
        }

        @AfterAll
        public void teardown() throws IOException {
//            Cancel Workflow
            VaultResponse actionResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .initiateWorkflowAction(workflowId, "cancel");
            assertTrue(actionResponse.isSuccessful());

//            Delete Object record
            ObjectRecordBulkResponse deleteResponse = ObjectRecordRequestHelper.deleteObjectRecords(vaultClient, recordIds);
            assertTrue(deleteResponse.isSuccessful());
        }

        @Test
        @Order(1)
        void testRequest() {
            response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                    .setLimit(200)
                    .setOffset(0)
                    .retrieveRemoveParticipantsFromMultipleWorkflowsResults(jobId);

            Assertions.assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getData());
            assertNotNull(response.getData().getUrl());

            assertNotNull(response.getData().getResponseDetails());
            assertNotNull(response.getData().getResponseDetails().getLimit());
            assertNotNull(response.getData().getResponseDetails().getOffset());
            assertNotNull(response.getData().getResponseDetails().getSize());
            assertNotNull(response.getData().getResponseDetails().getTotal());

            assertNotNull(response.getData().getJob());
            assertNotNull(response.getData().getJob().getJobId());
            assertNotNull(response.getData().getJob().getAction());
            assertNotNull(response.getData().getJob().getJobStatus());
            assertNotNull(response.getData().getJob().getStartedDate());
            assertNotNull(response.getData().getJob().getCompletedDate());
            assertNotNull(response.getData().getJob().getSucceededCount());
            assertNotNull(response.getData().getJob().getWarningCount());
            assertNotNull(response.getData().getJob().getFailedCount());

            assertNotNull(response.getData().getResults());
            assertFalse(response.getData().getResults().isEmpty());

            BulkWorkflowRemoveParticipantsResultsResponse.WorkflowResult result = response.getData().getResults().get(0);
            assertNotNull(result.getWorkflowId());
            assertNotNull(result.getParticipantGroupName());
            assertNotNull(result.getResponseStatus());

//            Vault always includes "removed" for this scenario (an actual member is removed), but
//            only includes "skipped" when a requested member was not present to remove; check it
//            defensively since it's conditionally returned.
            assertNotNull(result.getRemoved());
            assertNotNull(result.getRemoved().getUserIds());
            assertNotNull(result.getRemoved().getGroupIds());

            if (result.getSkipped() != null) {
                assertNotNull(result.getSkipped().getUserIds());
                assertNotNull(result.getSkipped().getGroupIds());
            }
        }
    }

    @Nested
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("retrieve replace participants on multiple workflows results")
    class TestRetrieveReplaceParticipantsOnMultipleWorkflowsResults {

        static final String PARTICIPANT_GROUP_NAME = "part_owners__c";

        BulkWorkflowReplaceParticipantsResultsResponse response = null;
        List<String> recordIds = new ArrayList<>();
        int workflowId;
        Integer jobId;

        @BeforeAll
        public void setup() throws InterruptedException, IOException {
//            Create Object record
            ObjectRecordBulkResponse createResponse = ObjectRecordRequestHelper.createMultipleObjectRecords(vaultClient, 1);
            assertTrue(createResponse.isSuccessful());

            for (ObjectRecordResponse objectRecordResponse : createResponse.getData()) {
                assertTrue(objectRecordResponse.isSuccessful());
                recordIds.add(objectRecordResponse.getData().getId());
            }
            Thread.sleep(3000);

//            Initiate Workflow on Object record
            Map<String, Object> bodyParams = new HashMap<>();
            bodyParams.put("contents__sys", String.format("Object:%s.%s", OBJECT_NAME, recordIds.get(0)));
            bodyParams.put("description__sys", "Description for Test Workflow");
            bodyParams.put("part_owners__c", "user:" + vaultClient.getUserId());

            ObjectMultiRecordWorkflowInitiateResponse initiateWorkflowResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .setBodyParams(bodyParams)
                    .initiateMultiRecordWorkflow(MULTI_RECORD_WORKFLOW_NAME);
            assertTrue(initiateWorkflowResponse.isSuccessful());
            workflowId = Integer.parseInt(initiateWorkflowResponse.getData().getWorkflowId());
            Thread.sleep(3000);

//            Replace Participants on the Workflow to get a Job Id
            List<Integer> userIds = new ArrayList<>();
            userIds.add(Integer.parseInt(vaultClient.getUserId()));

            BulkWorkflowParticipantGroup item = new BulkWorkflowParticipantGroup();
            item.setWorkflowId(workflowId);
            item.setParticipantGroupName(PARTICIPANT_GROUP_NAME);
            item.setUserIds(userIds);

            List<BulkWorkflowParticipantGroup> items = new ArrayList<>();
            items.add(item);

            BulkWorkflowJobStartResponse replaceParticipantsResponse = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                    .replaceParticipantsOnMultipleWorkflows(items);
            assertTrue(replaceParticipantsResponse.isSuccessful());
            assertNotNull(replaceParticipantsResponse.getData());
            jobId = replaceParticipantsResponse.getData().getJobId();
            assertNotNull(jobId);

//            Wait for the replace participants job to complete
            boolean jobCompleted = JobStatusHelper.checkJobCompletion(vaultClient, jobId);
            assertTrue(jobCompleted);
        }

        @AfterAll
        public void teardown() throws IOException {
//            Cancel Workflow
            VaultResponse actionResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .initiateWorkflowAction(workflowId, "cancel");
            assertTrue(actionResponse.isSuccessful());

//            Delete Object record
            ObjectRecordBulkResponse deleteResponse = ObjectRecordRequestHelper.deleteObjectRecords(vaultClient, recordIds);
            assertTrue(deleteResponse.isSuccessful());
        }

        @Test
        @Order(1)
        void testRequest() {
            response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                    .setLimit(200)
                    .setOffset(0)
                    .retrieveReplaceParticipantsOnMultipleWorkflowsResults(jobId);

            Assertions.assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getData());
            assertNotNull(response.getData().getUrl());

            assertNotNull(response.getData().getResponseDetails());
            assertNotNull(response.getData().getResponseDetails().getLimit());
            assertNotNull(response.getData().getResponseDetails().getOffset());
            assertNotNull(response.getData().getResponseDetails().getSize());
            assertNotNull(response.getData().getResponseDetails().getTotal());

            assertNotNull(response.getData().getJob());
            assertNotNull(response.getData().getJob().getJobId());
            assertNotNull(response.getData().getJob().getAction());
            assertNotNull(response.getData().getJob().getJobStatus());
            assertNotNull(response.getData().getJob().getStartedDate());
            assertNotNull(response.getData().getJob().getCompletedDate());
            assertNotNull(response.getData().getJob().getSucceededCount());
            assertNotNull(response.getData().getJob().getWarningCount());
            assertNotNull(response.getData().getJob().getFailedCount());

            assertNotNull(response.getData().getResults());
            assertFalse(response.getData().getResults().isEmpty());

            BulkWorkflowReplaceParticipantsResultsResponse.WorkflowResult result = response.getData().getResults().get(0);
            assertNotNull(result.getWorkflowId());
            assertNotNull(result.getParticipantGroupName());
            assertNotNull(result.getResponseStatus());

            assertNotNull(result.getAdded());
            assertNotNull(result.getAdded().getUserIds());
            assertNotNull(result.getAdded().getGroupIds());

            assertNotNull(result.getRemoved());
            assertNotNull(result.getRemoved().getUserIds());
            assertNotNull(result.getRemoved().getGroupIds());
        }
    }

    @Nested
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @DisplayName("retrieve remove participant from all active workflows results")
    class TestRetrieveRemoveParticipantFromAllActiveWorkflowsResults {

        BulkWorkflowRemoveParticipantResultsResponse response = null;
        List<String> recordIds = new ArrayList<>();
        int workflowId;
        Integer jobId;

        @BeforeAll
        public void setup() throws InterruptedException, IOException {
//            Create Object record
            ObjectRecordBulkResponse createResponse = ObjectRecordRequestHelper.createMultipleObjectRecords(vaultClient, 1);
            assertTrue(createResponse.isSuccessful());

            for (ObjectRecordResponse objectRecordResponse : createResponse.getData()) {
                assertTrue(objectRecordResponse.isSuccessful());
                recordIds.add(objectRecordResponse.getData().getId());
            }
            Thread.sleep(3000);

//            Initiate Workflow on Object record
            Map<String, Object> bodyParams = new HashMap<>();
            bodyParams.put("contents__sys", String.format("Object:%s.%s", OBJECT_NAME, recordIds.get(0)));
            bodyParams.put("description__sys", "Description for Test Workflow");
            bodyParams.put("part_owners__c", "user:" + vaultClient.getUserId());

            ObjectMultiRecordWorkflowInitiateResponse initiateWorkflowResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .setBodyParams(bodyParams)
                    .initiateMultiRecordWorkflow(MULTI_RECORD_WORKFLOW_NAME);
            assertTrue(initiateWorkflowResponse.isSuccessful());
            workflowId = Integer.parseInt(initiateWorkflowResponse.getData().getWorkflowId());
            Thread.sleep(3000);

//            Remove Participant from All Active Workflows to get a Job Id
            BulkWorkflowJobStartResponse removeParticipantResponse = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                    .setUserId(Integer.parseInt(vaultClient.getUserId()))
                    .removeParticipantFromAllActiveWorkflows();
            assertTrue(removeParticipantResponse.isSuccessful());
            assertNotNull(removeParticipantResponse.getData());
            jobId = removeParticipantResponse.getData().getJobId();
            assertNotNull(jobId);

//            Wait for the remove participant job to complete
            boolean jobCompleted = JobStatusHelper.checkJobCompletion(vaultClient, jobId);
            assertTrue(jobCompleted);
        }

        @AfterAll
        public void teardown() throws IOException {
//            Cancel Workflow
            VaultResponse actionResponse = vaultClient.newRequest(ObjectLifecycleWorkflowRequest.class)
                    .initiateWorkflowAction(workflowId, "cancel");
            assertTrue(actionResponse.isSuccessful());

//            Delete Object record
            ObjectRecordBulkResponse deleteResponse = ObjectRecordRequestHelper.deleteObjectRecords(vaultClient, recordIds);
            assertTrue(deleteResponse.isSuccessful());
        }

        @Test
        @Order(1)
        void testRequest() {
            response = vaultClient.newRequest(BulkActiveWorkflowActionRequest.class)
                    .setLimit(200)
                    .setOffset(0)
                    .retrieveRemoveParticipantFromAllActiveWorkflowsResults(jobId);

            Assertions.assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getData());
            assertNotNull(response.getData().getUrl());

            assertNotNull(response.getData().getResponseDetails());
            assertNotNull(response.getData().getResponseDetails().getLimit());
            assertNotNull(response.getData().getResponseDetails().getOffset());
            assertNotNull(response.getData().getResponseDetails().getSize());
            assertNotNull(response.getData().getResponseDetails().getTotal());

            assertNotNull(response.getData().getJob());
            assertNotNull(response.getData().getJob().getJobId());
            assertNotNull(response.getData().getJob().getAction());
            assertNotNull(response.getData().getJob().getJobStatus());
            assertNotNull(response.getData().getJob().getStartedDate());
            assertNotNull(response.getData().getJob().getCompletedDate());
            assertNotNull(response.getData().getJob().getSucceededCount());
            assertNotNull(response.getData().getJob().getWarningCount());
            assertNotNull(response.getData().getJob().getFailedCount());

            assertNotNull(response.getData().getResults());
            assertFalse(response.getData().getResults().isEmpty());

            BulkWorkflowRemoveParticipantResultsResponse.WorkflowResult result = response.getData().getResults().get(0);
            assertNotNull(result.getWorkflowId());
            assertNotNull(result.getParticipantGroupName());
            assertNotNull(result.getResponseStatus());

            assertNotNull(result.getRemovedIdentity());
            assertNotNull(result.getRemovedIdentity().getType());
            assertNotNull(result.getRemovedIdentity().getId());
        }
    }
}
