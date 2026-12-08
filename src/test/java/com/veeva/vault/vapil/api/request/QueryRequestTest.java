/*---------------------------------------------------------------------
*	Copyright (c) 2021 Veeva Systems Inc.  All Rights Reserved.
*	This code is based on pre-existing content developed and
*	owned by Veeva Systems Inc. and may only be used in connection
*	with the deliverable with which it was provided to Customer.
*---------------------------------------------------------------------
*/
package com.veeva.vault.vapil.api.request;

import com.veeva.vault.vapil.api.client.VaultClient;
import com.veeva.vault.vapil.api.model.response.QueryResponse;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import com.veeva.vault.vapil.extension.VaultClientParameterResolver;

import static org.junit.jupiter.api.Assertions.*;


@Tag("QueryRequestTest")
@Tag("SmokeTest")
@ExtendWith(VaultClientParameterResolver.class)
@DisplayName("Query request should")
public class QueryRequestTest {

	private static VaultClient vaultClient;

	@BeforeAll
	static void setup(VaultClient client) {
		vaultClient = client;
		assertTrue(vaultClient.getAuthenticationResponse().isSuccessful());
	}

	@Nested
	@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
	@TestInstance(TestInstance.Lifecycle.PER_CLASS)
	@DisplayName("successfully send a valid query")
	class TestQuery {
		QueryResponse queryResponse = null;

		@Test
		@Order(1)
		void testRequest() {
			String query = "SELECT id, username__sys FROM user__sys";
			queryResponse = vaultClient.newRequest(QueryRequest.class)
					.setDescribeQuery(true)
					.query(query);

			assertNotNull(queryResponse);
		}

		@Test
		@Order(2)
		void testResponse() {
			assertFalse(queryResponse.hasErrors());
			assertNotNull(queryResponse.getData());
			assertNotNull(queryResponse.getQueryDescribe());
			assertNotNull(queryResponse.getQueryDescribe().getQueryObject());
			assertNotNull(queryResponse.getQueryDescribe().getQueryObject().getName());
			assertNotNull(queryResponse.getQueryDescribe().getFields());
		}
	}

	@Nested
	@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
	@TestInstance(TestInstance.Lifecycle.PER_CLASS)
	@DisplayName("successfully paginate query results")
	class TestQueryPagination {
		QueryResponse queryResponse = null;

		@Test
		@Order(1)
		void testRequest() {
			String query = "SELECT id, username__sys FROM user__sys PAGESIZE 1";
			queryResponse = vaultClient.newRequest(QueryRequest.class)
					.query(query);

			assertNotNull(queryResponse);
		}

		@Test
		@Order(2)
		void testResponse() {
			assertFalse(queryResponse.hasErrors());

			if (queryResponse.isPaginated()) {
				QueryResponse paginatedResponse = vaultClient.newRequest(QueryRequest.class)
						.queryByPage(queryResponse.getResponseDetails().getNextPage());
				assertFalse(paginatedResponse.hasErrors());
				assertNotNull(paginatedResponse.getResponseDetails().getSize());
			}
		}
	}

	@Nested
	@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
	@TestInstance(TestInstance.Lifecycle.PER_CLASS)
	@DisplayName("successfully return the document properties object with query results")
	class TestQueryDocumentProperties {
		QueryResponse queryResponse = null;

		@Test
		@Order(1)
		void testRequest() {
			String query = "SELECT id, name__v FROM documents MAXROWS 2";
			queryResponse = vaultClient.newRequest(QueryRequest.class)
					.setDocumentProperties(QueryRequest.DocumentPropertyType.ALL)
					.query(query);

			assertNotNull(queryResponse);
		}

		@Test
		@Order(2)
		void testResponse() {
			assertFalse(queryResponse.hasErrors());
			assertNotNull(queryResponse.getDocumentProperties());
			for (QueryResponse.DocumentProperty documentProperty : queryResponse.getDocumentProperties()) {
				assertNotNull(documentProperty.getId());
				assertNotNull(documentProperty.getVersionId());

				QueryResponse.DocumentProperty.FieldProperties fieldProperties = documentProperty.getFieldProperties();
				assertNotNull(fieldProperties);
				assertNotNull(fieldProperties.getEdit());
				assertNotNull(fieldProperties.getReadOnly());

				QueryResponse.DocumentProperty.DocumentPermissions permissions = documentProperty.getPermissions();
				assertNotNull(permissions);
				assertNotNull(permissions.getAnnotate());
				assertNotNull(permissions.getChangeCoordinator());
				assertNotNull(permissions.getChangeOwner());
				assertNotNull(permissions.getCreateAnchors());
				assertNotNull(permissions.getDelete());
				assertNotNull(permissions.getDownloadSource());
				assertNotNull(permissions.getEditDocument());
				assertNotNull(permissions.getEditFields());
				assertNotNull(permissions.getEditRelationships());
				assertNotNull(permissions.getEditSharingSettings());
				assertNotNull(permissions.getManageViewableRendition());
				assertNotNull(permissions.getMultiChannelActions());
				assertNotNull(permissions.getReclassify());
				assertNotNull(permissions.getVersion());
				assertNotNull(permissions.getViewContent());
				assertNotNull(permissions.getViewDocument());
			}
		}
	}

	@Nested
	@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
	@TestInstance(TestInstance.Lifecycle.PER_CLASS)
	@DisplayName("successfully return the record properties object with query results")
	class TestQueryRecordProperties {
		QueryResponse queryResponse = null;

		@Test
		@Order(1)
		void testRequest() {
			String query = "SELECT id, username__sys FROM user__sys MAXROWS 2";
			queryResponse = vaultClient.newRequest(QueryRequest.class)
					.setRecordProperties(QueryRequest.RecordPropertyType.ALL)
					.query(query);

			assertNotNull(queryResponse);
		}

		@Test
		@Order(2)
		void testResponse() {
			assertFalse(queryResponse.hasErrors());
			assertNotNull(queryResponse.getRecordProperties());
			for (QueryResponse.RecordProperty recordProperty : queryResponse.getRecordProperties()) {
				assertNotNull(recordProperty.getId());
				assertNotNull(recordProperty.getFieldAdditionalData());
				assertNotNull(recordProperty.getFieldProperties());
			}
		}
	}

	@Nested
	@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
	@TestInstance(TestInstance.Lifecycle.PER_CLASS)
	@DisplayName("successfully return a query explain plan instead of query results")
	class TestQueryExplainVerbose {
		QueryResponse queryResponse = null;

		@Test
		@Order(1)
		void testRequest() {
			// PAGESIZE 1 forces a paging phase so the explain plan's paging_query is populated
			String query = "SELECT id, username__sys FROM user__sys PAGESIZE 1";
			queryResponse = vaultClient.newRequest(QueryRequest.class)
					.setExplain(QueryRequest.ExplainType.VERBOSE)
					.query(query);

			assertNotNull(queryResponse);
		}

		@Test
		@Order(2)
		void testResponse() {
			assertFalse(queryResponse.hasErrors());
			assertNotNull(queryResponse.getExplainLevel());
			assertNotNull(queryResponse.getQueryString());
			assertNotNull(queryResponse.getExplainPlan());
			assertNotNull(queryResponse.getExplainPlan().getCardinalityBasis());
			assertNotNull(queryResponse.getExplainPlan().getTargets());

			for (QueryResponse.ExplainPlan.ExplainTarget target : queryResponse.getExplainPlan().getTargets()) {
				assertNotNull(target.getId());
				assertNotNull(target.getObject());
				assertNotNull(target.getTargetType());
				assertNotNull(target.getPosition());
				assertNotNull(target.getInitialRowCount());
				assertNotNull(target.getInitialRowCountExecutionMs());
				assertNotNull(target.getAppliedFilters());
				assertNotNull(target.getAppliedOrder());
				assertNotNull(target.getMemoryEstimateBytesPerRow());

				QueryResponse.ExplainPlan.ExplainQueryPhase initialQuery = target.getInitialQuery();
				assertNotNull(initialQuery);
				assertNotNull(initialQuery.getCostFactors());
				assertNotNull(initialQuery.getCostFactors().getTargetComplexity());
				assertNotNull(initialQuery.getCostFactors().getComplexityFactors());
				assertNotNull(initialQuery.getCostFactors().getSecurity());
				assertNotNull(initialQuery.getCostFactors().getSecurity().getRecordLevel());

				QueryResponse.ExplainPlan.ExplainQueryPhase pagingQuery = target.getPagingQuery();
				assertNotNull(pagingQuery);
				assertNotNull(pagingQuery.getCostFactors());
				assertNotNull(pagingQuery.getCostFactors().getTargetComplexity());
				assertNotNull(pagingQuery.getCostFactors().getComplexityFactors());
				assertNotNull(pagingQuery.getCostFactors().getSecurity());
				assertNotNull(pagingQuery.getCostFactors().getSecurity().getFieldLevel());
			}
		}
	}

	@Nested
	@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
	@TestInstance(TestInstance.Lifecycle.PER_CLASS)
	@DisplayName("successfully return a query explain plan with analyze-level execution statistics")
	class TestQueryExplainAnalyze {
		QueryResponse queryResponse = null;

		@Test
		@Order(1)
		void testRequest() {
			// PAGESIZE 1 forces a paging phase so the explain plan's paging_query is populated
			String query = "SELECT id, username__sys FROM user__sys PAGESIZE 1";
			queryResponse = vaultClient.newRequest(QueryRequest.class)
					.setExplain(QueryRequest.ExplainType.ANALYZE)
					.query(query);

			assertNotNull(queryResponse);
		}

		@Test
		@Order(2)
		void testResponse() {
			assertFalse(queryResponse.hasErrors());
			assertNotNull(queryResponse.getExplainLevel());
			assertNotNull(queryResponse.getQueryString());
			assertNotNull(queryResponse.getExplainPlan());
			assertNotNull(queryResponse.getExplainPlan().getCardinalityBasis());
			assertNotNull(queryResponse.getExplainPlan().getTargets());

			for (QueryResponse.ExplainPlan.ExplainTarget target : queryResponse.getExplainPlan().getTargets()) {
				assertNotNull(target.getId());
				assertNotNull(target.getObject());
				assertNotNull(target.getTargetType());
				assertNotNull(target.getPosition());
				assertNotNull(target.getInitialRowCount());
				assertNotNull(target.getInitialRowCountExecutionMs());
				assertNotNull(target.getActualRowCount());
				assertNotNull(target.getActualPageSize());
				assertNotNull(target.getAppliedFilters());
				assertNotNull(target.getAppliedOrder());
				assertNotNull(target.getMemoryEstimateBytesPerRow());

				QueryResponse.ExplainPlan.ExplainQueryPhase initialQuery = target.getInitialQuery();
				assertNotNull(initialQuery);
				assertNotNull(initialQuery.getExecutionMs());
				assertNotNull(initialQuery.getCostFactors());
				assertNotNull(initialQuery.getCostFactors().getTargetComplexity());
				assertNotNull(initialQuery.getCostFactors().getComplexityFactors());
				assertNotNull(initialQuery.getCostFactors().getSecurity());
				assertNotNull(initialQuery.getCostFactors().getSecurity().getRecordLevel());

				QueryResponse.ExplainPlan.ExplainQueryPhase pagingQuery = target.getPagingQuery();
				assertNotNull(pagingQuery);
				assertNotNull(pagingQuery.getExecutionMs());
				assertNotNull(pagingQuery.getCostFactors());
				assertNotNull(pagingQuery.getCostFactors().getTargetComplexity());
				assertNotNull(pagingQuery.getCostFactors().getComplexityFactors());
				assertNotNull(pagingQuery.getCostFactors().getSecurity());
				assertNotNull(pagingQuery.getCostFactors().getSecurity().getFieldLevel());
				assertNotNull(pagingQuery.getCostFactors().getSecurity().getFieldLevelMs());
			}

			assertNotNull(queryResponse.getExplainPlan().getVqlEngine());
			assertNotNull(queryResponse.getExplainPlan().getVqlEngine().getOperations());

			assertNotNull(queryResponse.getExplainPlan().getSummary());
			assertNotNull(queryResponse.getExplainPlan().getSummary().getRecordsReturned());
			assertNotNull(queryResponse.getExplainPlan().getSummary().getActualPageCount());
			assertNotNull(queryResponse.getExplainPlan().getSummary().getActualPageSize());
			assertNotNull(queryResponse.getExplainPlan().getSummary().getTotalExecutionMs());
		}
	}
}
