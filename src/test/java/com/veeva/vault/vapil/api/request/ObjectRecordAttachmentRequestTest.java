/*---------------------------------------------------------------------
 *	Copyright (c) 2021 Veeva Systems Inc.  All Rights Reserved.
 *	This code is based on pre-existing content developed and
 *	owned by Veeva Systems Inc. and may only be used in connection
 *	with the deliverable with which it was provided to Customer.
 *---------------------------------------------------------------------
 */
package com.veeva.vault.vapil.api.request;

import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.veeva.vault.vapil.api.client.VaultClient;
import com.veeva.vault.vapil.api.model.common.AttachmentVersion;
import com.veeva.vault.vapil.api.model.response.*;
import com.veeva.vault.vapil.extension.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import com.veeva.vault.vapil.extension.VaultClientParameterResolver;

import java.io.IOException;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("ObjectRecordAttachmentRequest")
@Tag("SmokeTest")
@ExtendWith(VaultClientParameterResolver.class)
@DisplayName("Object Record Attachment Request should")
public class ObjectRecordAttachmentRequestTest {

    static final String PATH_EXPORT_RECORD_ATTACHMENTS_JSON = ObjectRecordAttachmentRequestHelper.PATH_EXPORT_RECORD_ATTACHMENTS_JSON;

    private static VaultClient vaultClient;
    static final String OBJECT_NAME = ObjectRecordRequestHelper.OBJECT_NAME;
    static final String RECORD_ID = "";
    static final int ATTACHMENT_ID = 0;
    static final int VERSION_ID = 1;

    private static String recordId;
    private static int attachmentId;
    private static int attachmentVersion;


    @BeforeAll
    static void setup(VaultClient client) {
        vaultClient = client;
        Assertions.assertTrue(vaultClient.getAuthenticationResponse().isSuccessful());

        //		Query for doc with Attachments
        String query = "SELECT id, " +
                "(SELECT attachment_id__sys, attachment_version__sys FROM attachments__sysr) " +
                "FROM vapil_test_object__c WHERE id IN (SELECT object_record_id__sys FROM attachments__sysr) " +
                "ORDER BY id ASC MAXROWS 1";
        QueryResponse queryResponse = vaultClient.newRequest(QueryRequest.class).query(query);
        assertFalse(queryResponse.isFailure());

        recordId = queryResponse.getData().get(0).getString("id");
        attachmentId = queryResponse.getData().get(0).getSubQuery("attachments__sysr").getData().get(0).getInteger("attachment_id__sys");
        attachmentVersion = queryResponse.getData().get(0).getSubQuery("attachments__sysr").getData().get(0).getInteger("attachment_version__sys");
    }

    @Disabled
    @Test
    public void testAttachmentsEnabled(VaultClient vaultClient) {
        Boolean attachmentsEnabled = vaultClient.newRequest(ObjectRecordAttachmentRequest.class).attachmentsEnabled(OBJECT_NAME);
        Assertions.assertNotNull(attachmentsEnabled);
    }

    @Disabled
    @Test
    public void testRetrieveObjectRecordAttachments(VaultClient vaultClient) {
        ObjectRecordAttachmentResponse response = vaultClient
                .newRequest(ObjectRecordAttachmentRequest.class)
                .retrieveObjectRecordAttachments(OBJECT_NAME, RECORD_ID);
        Assertions.assertNotNull(response.isSuccessful());
    }

    @Disabled
    @Test
    public void testRetrieveObjectRecordAttachmentMetadata(VaultClient vaultClient) {
        ObjectRecordAttachmentResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class).retrieveObjectRecordAttachmentMetadata(
                OBJECT_NAME,
                RECORD_ID,
                ATTACHMENT_ID);
        Assertions.assertNotNull(response.isSuccessful());
        Assertions.assertNotNull(response.getData());
    }

    @Disabled
    @Test
    public void testRetrieveObjectRecordAttachmentVersions(VaultClient vaultClient) {
        ObjectRecordAttachmentVersionResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class).retrieveObjectRecordAttachmentVersions(
                OBJECT_NAME,
                RECORD_ID,
                ATTACHMENT_ID);
        Assertions.assertNotNull(response.isSuccessful());
        Assertions.assertNotNull(response.getData());
    }

    @Disabled
    @Test
    public void testRetrieveObjectRecordAttachmentVersionMetadata(VaultClient vaultClient) {
        ObjectRecordAttachmentResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class).retrieveObjectRecordAttachmentVersionMetadata(
                OBJECT_NAME,
                RECORD_ID,
                ATTACHMENT_ID,
                VERSION_ID);
        Assertions.assertNotNull(response.isSuccessful());
        Assertions.assertNotNull(response.getData());
    }

    @Disabled
    @Test
    public void testDownloadObjectRecordAttachmentFileBytes(VaultClient vaultClient) {
        VaultResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class).downloadObjectRecordAttachmentFile(
                OBJECT_NAME,
                RECORD_ID,
                ATTACHMENT_ID);
        Assertions.assertNotNull(response.isSuccessful());
        Assertions.assertNotNull(response.getBinaryContent());
    }

    // Test Manually
    @Disabled
    @Test
    public void testDownloadObjectRecordAttachmentFile(VaultClient vaultClient) {
        String filePath = "";
        VaultResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                .setOutputPath(filePath)
                .downloadObjectRecordAttachmentFile(OBJECT_NAME, RECORD_ID, ATTACHMENT_ID);
        Assertions.assertNotNull(response.isSuccessful());
        Assertions.assertNotNull(response.getBinaryContent());
    }

    @Disabled
    @Test
    public void testDownloadObjectRecordAttachmentVersionFileBytes(VaultClient vaultClient) {
        VaultResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class).downloadObjectRecordAttachmentVersionFile(
                OBJECT_NAME,
                RECORD_ID,
                ATTACHMENT_ID,
                VERSION_ID);
        Assertions.assertNotNull(response.isSuccessful());
        Assertions.assertNotNull(response.getBinaryContent());
    }

    // Test Manually
    @Disabled
    @Test
    public void testDownloadObjectRecordAttachmentVersionFile(VaultClient vaultClient) {
        String filePath = "";
        VaultResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                .setOutputPath(filePath)
                .downloadObjectRecordAttachmentVersionFile(OBJECT_NAME, RECORD_ID, ATTACHMENT_ID, VERSION_ID);
        Assertions.assertNotNull(response.isSuccessful());
        Assertions.assertNotNull(response.getBinaryContent());
    }

    @Disabled
    @Test
    public void testDownloadAllObjectRecordAttachmentFilesBytes(VaultClient vaultClient) {
        VaultResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class).downloadAllObjectRecordAttachmentFiles(
                OBJECT_NAME,
                RECORD_ID);
        Assertions.assertNotNull(response.isSuccessful());
        Assertions.assertNotNull(response.getBinaryContent());
    }

    // Run Manually
    @Disabled
    @Test
    public void testDownloadAllObjectRecordAttachmentFiles(VaultClient vaultClient) {
        String filePath = "";
        VaultResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                .setOutputPath(filePath)
                .downloadAllObjectRecordAttachmentFiles(OBJECT_NAME, RECORD_ID);
        Assertions.assertNotNull(response.isSuccessful());
        Assertions.assertNotNull(response.getBinaryContent());
    }


    // Run Manually
    @Disabled
    @Test
    public void testCreateObjectRecordAttachment(VaultClient vaultClient) {
        String filePath = "";
        ObjectRecordAttachmentResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                .setInputPath(filePath)
                .createObjectRecordAttachment(OBJECT_NAME, RECORD_ID);
        Assertions.assertNotNull(response.isSuccessful());
        Assertions.assertNotNull(response.getBinaryContent());
    }

    @Disabled
    @Test
    public void testRestoreObjectRecordAttachmentVersion(VaultClient vaultClient) {
        ObjectRecordAttachmentResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                .restoreObjectRecordAttachmentVersion(OBJECT_NAME, RECORD_ID, ATTACHMENT_ID, VERSION_ID);
        Assertions.assertNotNull(response.isSuccessful());
    }

    @Disabled
    @Test
    public void testUpdateObjectRecordAttachmentDescription(VaultClient vaultClient) {
        ObjectRecordAttachmentResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                .updateObjectRecordAttachmentDescription(OBJECT_NAME, RECORD_ID, ATTACHMENT_ID, "VAPIL Test - " + ZonedDateTime.now().toString());
        Assertions.assertNotNull(response.isSuccessful());
    }

    @Disabled
    @Test
    public void testDeleteObjectRecordAttachmentDescription(VaultClient vaultClient) {
        ObjectRecordAttachmentResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                .deleteObjectRecordAttachment(OBJECT_NAME, RECORD_ID, ATTACHMENT_ID);
        Assertions.assertNotNull(response.isSuccessful());
    }

    @Disabled
    @Test
    public void testDeleteObjectRecordAttachmentVersion(VaultClient vaultClient) {
        ObjectRecordAttachmentResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                .deleteObjectRecordAttachmentVersion(OBJECT_NAME, RECORD_ID, ATTACHMENT_ID, VERSION_ID);
        Assertions.assertNotNull(response.isSuccessful());
    }

    @Nested
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully retrieve Deleted Object Record Attachments")
    @Tag("SmokeTest")
    class TestRetrieveDeletedObjectRecordAttachments {
        ObjectRecordAttachmentDeletionResponse response = null;

        @Test
        @Order(1)
        public void testRequest() {
            ZonedDateTime startDate = ZonedDateTime.now().minusDays(28);
            ZonedDateTime endDate = ZonedDateTime.now();
            response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                    .setStartDate(startDate)
                    .setEndDate(endDate)
                    .retrieveDeletedObjectRecordAttachments(OBJECT_NAME);

            assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());

            assertNotNull(response.getResponseDetails());
            assertNotNull(response.getResponseDetails().getLimit());
            assertNotNull(response.getResponseDetails().getSize());
            assertNotNull(response.getResponseDetails().getTotal());
            assertNotNull(response.getResponseDetails().getOffset());

            assertNotNull(response.getData());
            for (ObjectRecordAttachmentDeletionResponse.DeleteRecordAttachment attachment : response.getData()) {
                assertNotNull(attachment.getDateDeleted());
                assertNotNull(attachment.getDeletionType());
                assertNotNull(attachment.getId());
                assertNotNull(attachment.getRecordId());
//                assertNotNull(attachment.getExternalId());
                assertNotNull(attachment.getVersion());
            }
        }
    }

    @Nested
    @Tag("SmokeTest")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully retrieve object record attachment versions")
    class TestRetrieveObjectRecordAttachmentVersions {
        ObjectRecordAttachmentVersionResponse response = null;

        @Test
        @Order(1)
        public void testRequest() {
            response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                    .retrieveObjectRecordAttachmentVersions(OBJECT_NAME, recordId, attachmentId);

            assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            List<AttachmentVersion> data = response.getData();
            assertNotNull(data);

            for (AttachmentVersion attachment : data) {
                assertNotNull(attachment.getVersion());
                assertNotNull(attachment.getUrl());
            }
        }
    }

    @Nested
    @Tag("SmokeTest")
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully delete an object record attachment")
    class TestDeleteObjectRecordAttachment {
        ObjectRecordAttachmentResponse response = null;
        String recordId;
        int attachmentId;

        @BeforeAll
        public void setup() throws InterruptedException, IOException {
//            Query for a record ID
            QueryResponse queryResponse = ObjectRecordRequestHelper.queryForRecordId(vaultClient);
            recordId = queryResponse.getData().get(0).getString("id");

//            Create Record Attachment
            ObjectRecordAttachmentResponse response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                    .setInputPath(FileHelper.PATH_LOCAL_TEST_FILE)
                    .createObjectRecordAttachment(OBJECT_NAME, recordId);
            assertNotNull(response);
            assertTrue(response.isSuccessful());
            attachmentId = response.getData().get(0).getId();
        }

        @Test
        @Order(1)
        public void testRequest() {
            response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                    .deleteObjectRecordAttachment(OBJECT_NAME, recordId, attachmentId);

            assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
        }
    }

    @Nested
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully export object record attachments from request string")
    class TestExportObjectRecordAttachmentsFromRequestString {

        private ObjectRecordAttachmentExportResponse response = null;
        private String requestString = "";
        private int attachmentId;

        @BeforeAll
        void setup() throws IOException {
            QueryResponse queryResponse = ObjectRecordAttachmentRequestHelper.queryForRecordIdWithAttachment(vaultClient);
            assertFalse(queryResponse.isFailure());
            String recordId = queryResponse.getData().get(0).getString("id");
            attachmentId = queryResponse.getData().get(0).getSubQuery("attachments__sysr").getData().get(0).getInteger("attachment_id__sys");

            ArrayNode arrayNode = JsonNodeFactory.instance.arrayNode();
            ObjectNode jsonObject = JsonNodeFactory.instance.objectNode();
            jsonObject.put("id", recordId);
            ArrayNode attachmentIds = JsonNodeFactory.instance.arrayNode();
            attachmentIds.add(attachmentId);
            jsonObject.set("attachment_ids", attachmentIds);
            arrayNode.add(jsonObject);
            requestString = arrayNode.toString();
        }

        @Test
        @Order(1)
        public void testRequest() {
            response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                    .setAllVersions(true)
                    .setRequestString(requestString)
                    .exportObjectRecordAttachments(OBJECT_NAME);

            assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getData());
            assertNotNull(response.getData().getJobId());
            assertNotNull(response.getData().getRecords());
            for (ObjectRecordAttachmentExportResponse.Data.ExportResult result : response.getData().getRecords()) {
                assertNotNull(result.getResponseStatus());
            }
        }
    }

    @Nested
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully export object record attachments from input path")
    class TestExportObjectRecordAttachmentsFromInputPath {

        private ObjectRecordAttachmentExportResponse response = null;

        @BeforeAll
        void setup() throws IOException {
            List<String> recordIds = new ArrayList<>();
            QueryResponse queryResponse = ObjectRecordAttachmentRequestHelper.queryForRecordIdWithAttachment(vaultClient);
            assertFalse(queryResponse.isFailure());
            recordIds.add(queryResponse.getData().get(0).getString("id"));
            ObjectRecordAttachmentRequestHelper.writeToExportRecordAttachmentsJson(recordIds);
        }

        @Test
        @Order(1)
        public void testRequest() {
            response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                    .setAllVersions(true)
                    .setInputPath(PATH_EXPORT_RECORD_ATTACHMENTS_JSON)
                    .exportObjectRecordAttachments(OBJECT_NAME);

            assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getData());
            assertNotNull(response.getData().getJobId());
            assertNotNull(response.getData().getRecords());
            for (ObjectRecordAttachmentExportResponse.Data.ExportResult result : response.getData().getRecords()) {
                assertNotNull(result.getResponseStatus());
            }
        }
    }

    @Nested
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully export object record attachments from binary file")
    class TestExportObjectRecordAttachmentsFromBinary {

        private ObjectRecordAttachmentExportResponse response = null;

        @BeforeAll
        void setup() throws IOException {
            List<String> recordIds = new ArrayList<>();
            QueryResponse queryResponse = ObjectRecordAttachmentRequestHelper.queryForRecordIdWithAttachment(vaultClient);
            assertFalse(queryResponse.isFailure());
            recordIds.add(queryResponse.getData().get(0).getString("id"));
            ObjectRecordAttachmentRequestHelper.writeToExportRecordAttachmentsJson(recordIds);
        }

        @Test
        @Order(1)
        public void testRequest() throws IOException {
            java.io.File file = new java.io.File(PATH_EXPORT_RECORD_ATTACHMENTS_JSON);
            byte[] bytesArray = java.nio.file.Files.readAllBytes(file.toPath());

            response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                    .setAllVersions(true)
                    .setBinaryFile("export_record_attachments.json", bytesArray)
                    .exportObjectRecordAttachments(OBJECT_NAME);

            assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getData());
            assertNotNull(response.getData().getJobId());
            assertNotNull(response.getData().getRecords());
            for (ObjectRecordAttachmentExportResponse.Data.ExportResult result : response.getData().getRecords()) {
                assertNotNull(result.getResponseStatus());
            }
        }
    }

    @Nested
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully retrieve results from export object record attachments job")
    class TestRetrieveObjectRecordAttachmentsExportResults {

        private ObjectRecordAttachmentExportResultsResponse response = null;
        private String jobId = "";

        @BeforeAll
        void setup() throws IOException {
//            Get record ID with attachment and write to json file
            List<String> recordIds = new ArrayList<>();
            QueryResponse queryResponse = ObjectRecordAttachmentRequestHelper.queryForRecordIdWithAttachment(vaultClient);
            assertFalse(queryResponse.isFailure());
            recordIds.add(queryResponse.getData().get(0).getString("id"));
            ObjectRecordAttachmentRequestHelper.writeToExportRecordAttachmentsJson(recordIds);

//            Export object record attachments and get job ID
            ObjectRecordAttachmentExportResponse exportResponse = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                    .setInputPath(PATH_EXPORT_RECORD_ATTACHMENTS_JSON)
                    .exportObjectRecordAttachments(OBJECT_NAME);
            assertTrue(exportResponse.isSuccessful());
            jobId = exportResponse.getData().getJobId();

            boolean jobCompletion = JobStatusHelper.checkJobCompletion(vaultClient, Integer.parseInt(jobId));
            assertTrue(jobCompletion);
        }

        @Test
        @Order(1)
        public void testRequest() {
            response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                    .retrieveObjectRecordAttachmentsExportResults(OBJECT_NAME, jobId);

            assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getData());
            assertNotNull(response.getData().getName());
            assertNotNull(response.getData().getFilename());
            assertNotNull(response.getData().getSize());
            assertNotNull(response.getData().getFileparts());
        }
    }

    @Nested
    @TestMethodOrder(MethodOrderer.OrderAnnotation.class)
    @TestInstance(TestInstance.Lifecycle.PER_CLASS)
    @DisplayName("successfully download object record attachments export file")
    class TestDownloadObjectRecordAttachmentsExportFile {

        private VaultResponse response = null;
        private String filePartName;

        @BeforeAll
        void setup() throws IOException {
//            Get record ID with attachment and write to json file
            List<String> recordIds = new ArrayList<>();
            QueryResponse queryResponse = ObjectRecordAttachmentRequestHelper.queryForRecordIdWithAttachment(vaultClient);
            assertFalse(queryResponse.isFailure());
            recordIds.add(queryResponse.getData().get(0).getString("id"));
            ObjectRecordAttachmentRequestHelper.writeToExportRecordAttachmentsJson(recordIds);

//            Export object record attachments and get job ID
            ObjectRecordAttachmentExportResponse exportResponse = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                    .setInputPath(PATH_EXPORT_RECORD_ATTACHMENTS_JSON)
                    .exportObjectRecordAttachments(OBJECT_NAME);
            assertTrue(exportResponse.isSuccessful());
            String jobId = exportResponse.getData().getJobId();

            boolean jobCompletion = JobStatusHelper.checkJobCompletion(vaultClient, Integer.parseInt(jobId));
            assertTrue(jobCompletion);

//            Get File Part Name
            ObjectRecordAttachmentExportResultsResponse exportResultsResponse = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                    .retrieveObjectRecordAttachmentsExportResults(OBJECT_NAME, jobId);
            assertTrue(exportResultsResponse.isSuccessful());

            filePartName = exportResultsResponse.getData().getFilepartDetails().get(0).getName();
        }

        @Test
        @Order(1)
        public void testRequest() {
            response = vaultClient.newRequest(ObjectRecordAttachmentRequest.class)
                    .downloadObjectRecordAttachmentsExportFile(OBJECT_NAME, filePartName);

            assertNotNull(response);
        }

        @Test
        @Order(2)
        public void testResponse() {
            assertTrue(response.isSuccessful());
            assertNotNull(response.getBinaryContent());
        }
    }

}
