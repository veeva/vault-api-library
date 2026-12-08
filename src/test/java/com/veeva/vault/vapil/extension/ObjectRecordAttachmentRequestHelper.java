package com.veeva.vault.vapil.extension;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.veeva.vault.vapil.api.client.VaultClient;
import com.veeva.vault.vapil.api.model.response.QueryResponse;
import com.veeva.vault.vapil.api.request.QueryRequest;

import java.io.File;
import java.io.IOException;
import java.util.List;


public class ObjectRecordAttachmentRequestHelper {

    public static final String PATH_RESOURCES_VAULT_OBJECTS_RECORD_ATTACHMENTS_FOLDER =
            ObjectRecordRequestHelper.PATH_RESOURCES_VAULT_OBJECTS_FOLDER + File.separator + "record_attachments";
    public static final String PATH_EXPORT_RECORD_ATTACHMENTS_JSON =
            PATH_RESOURCES_VAULT_OBJECTS_RECORD_ATTACHMENTS_FOLDER + File.separator + "export_record_attachments.json";

    private static final String OBJECT_NAME = ObjectRecordRequestHelper.OBJECT_NAME;

    public static QueryResponse queryForRecordIdWithAttachment(VaultClient vaultClient) {
        String query = """
                SELECT id,
                (SELECT attachment_id__sys FROM attachments__sysr)
                FROM %s
                WHERE id IN (SELECT object_record_id__sys FROM attachments__sysr)
                MAXROWS 1
                """.formatted(OBJECT_NAME);

        return vaultClient.newRequest(QueryRequest.class)
                .query(query);
    }

    public static void writeToExportRecordAttachmentsJson(List<String> recordIds) throws IOException {
        FileHelper.createFile(PATH_EXPORT_RECORD_ATTACHMENTS_JSON);
        File exportFile = new File(PATH_EXPORT_RECORD_ATTACHMENTS_JSON);

        ObjectMapper mapper = new ObjectMapper();
        ArrayNode rootNode = mapper.createArrayNode();

        for (String id : recordIds) {
            ObjectNode objectNode = mapper.createObjectNode();
            objectNode.put("id", id);
            rootNode.add(objectNode);
        }

        mapper.writerWithDefaultPrettyPrinter().writeValue(exportFile, rootNode);
    }
}
