package integration.agreement;

import static ch.agridata.common.utils.AuthenticationUtil.ADMIN_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.CONSUMER_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.PRODUCER_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.PROVIDER_ROLE;
import static ch.agridata.common.utils.AuthenticationUtil.SUPPORT_ROLE;
import static integration.testutils.AccessTestUtils.HttpMethod.DELETE;
import static integration.testutils.AccessTestUtils.HttpMethod.GET;
import static integration.testutils.AccessTestUtils.HttpMethod.POST;
import static integration.testutils.AccessTestUtils.HttpMethod.PUT;
import static integration.testutils.TestDataIdentifiers.ConsentRequest.SQ83_CHE102000002;
import static io.restassured.http.ContentType.MULTIPART;

import ch.agridata.agreement.controller.ConsentRequestController;
import ch.agridata.agreement.controller.ContractRevisionController;
import ch.agridata.agreement.controller.ContractTemplateAdminController;
import ch.agridata.agreement.controller.DataRequestController;
import integration.testutils.AccessTestUtils;
import io.quarkus.test.junit.QuarkusTest;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;

@QuarkusTest
@RequiredArgsConstructor
class AccessTest {

  @Test
  void testAccess_ConsentRequestController() {
    AccessTestUtils.assertForbiddenForAllExcept(GET, ConsentRequestController.PATH,
        PRODUCER_ROLE, SUPPORT_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(PUT, ConsentRequestController.PATH + "/1/status",
        PRODUCER_ROLE, CONSUMER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(POST, ConsentRequestController.PATH + "/cleanup",
        ADMIN_ROLE);
  }

  @Test
  void testAccess_ContractRevisionController() {
    AccessTestUtils.assertForbiddenForAllExcept(GET, ContractRevisionController.PATH + "/1",
        ADMIN_ROLE, CONSUMER_ROLE, PROVIDER_ROLE);
    AccessTestUtils.assertForbiddenForAllExcept(POST, ContractRevisionController.PATH + "/1/signatures/1/otp-challenges",
        CONSUMER_ROLE, PROVIDER_ROLE);
    AccessTestUtils.assertForbiddenForAllExcept(POST,
        ContractRevisionController.PATH + "/1/signatures/1/otp-challenges/1/verification", CONSUMER_ROLE, PROVIDER_ROLE);
    AccessTestUtils.assertForbiddenForAllExcept(POST, ContractRevisionController.PATH + "/1/seals",
        ADMIN_ROLE);
    AccessTestUtils.assertForbiddenForAllExcept(GET, ContractRevisionController.PATH + "/1/seals/status",
        ADMIN_ROLE);
    AccessTestUtils.assertForbiddenForAllExcept(GET, ContractRevisionController.PATH + "/1/pdf",
        ADMIN_ROLE, PROVIDER_ROLE, CONSUMER_ROLE, PRODUCER_ROLE, SUPPORT_ROLE);
  }

  @Test
  void testAccess_ContractTemplateAdminController() {
    AccessTestUtils.assertForbiddenForAllExcept(GET, ContractTemplateAdminController.PATH,
        ADMIN_ROLE);
  }

  @Test
  void testAccess_DataRequestController() {
    AccessTestUtils.assertForbiddenForAllExcept(GET, DataRequestController.PATH_V1,
        CONSUMER_ROLE, ADMIN_ROLE, PROVIDER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(POST, DataRequestController.PATH_V1,
        CONSUMER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(GET, DataRequestController.PATH_V1 + "/1",
        CONSUMER_ROLE, ADMIN_ROLE, PROVIDER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(PUT, DataRequestController.PATH_V1 + "/1",
        CONSUMER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(DELETE, DataRequestController.PATH_V1 + "/1",
        CONSUMER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(PUT, DataRequestController.PATH_V1 + "/1/logo", MULTIPART,
        CONSUMER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(PUT, DataRequestController.PATH_V1 + "/1/status",
        CONSUMER_ROLE, PROVIDER_ROLE, ADMIN_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(PUT,
        DataRequestController.PATH_V1 + "/1/valid-redirect-uri-regex",
        ADMIN_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(GET, DataRequestController.PATH_V2 + "/1/kt-id-p/1/consent-requests",
        CONSUMER_ROLE, ADMIN_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(GET, DataRequestController.PATH_V1 + "/1/uids/1/consent-requests",
        CONSUMER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(GET, DataRequestController.PATH_V1 + "/1/consent-requests",
        PROVIDER_ROLE, CONSUMER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(PUT, DataRequestController.PATH_V1 + "/1/consent-requests/CHE101000001/open",
        CONSUMER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(PUT, DataRequestController.PATH_V1 + "/1/consent-requests/open",
        PRODUCER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(GET, DataRequestController.PATH_V1 + "/1/consent-requests/status-summary",
        CONSUMER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(GET, DataRequestController.PATH_V1 + "/1/consent-requests/export",
        CONSUMER_ROLE, ADMIN_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(GET, ConsentRequestController.PATH + "/" + SQ83_CHE102000002,
        PRODUCER_ROLE, SUPPORT_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(PUT, DataRequestController.PATH_V1 + "/1/signature-type",
        CONSUMER_ROLE, PROVIDER_ROLE);

    AccessTestUtils.assertForbiddenForAllExcept(POST, DataRequestController.PATH_V1 + "/termination",
        ADMIN_ROLE);
  }

}
