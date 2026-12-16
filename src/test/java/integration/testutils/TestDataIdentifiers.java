package integration.testutils;

import static ch.agridata.user.dto.LegalFormEnum.AKTIENGESELLSCHAFT;
import static ch.agridata.user.dto.LegalFormEnum.EINFACHE_GESELLSCHAFT;
import static ch.agridata.user.dto.LegalFormEnum.EQUIDENEIGENTUEMER;
import static ch.agridata.user.dto.LegalFormEnum.NATUERLICHE_PERSON;
import static ch.agridata.user.dto.LegalFormEnum.OEFF_RECHT_KOERPERSCHAFT_VERWALTUNG;
import static ch.agridata.user.dto.LegalFormEnum.VEREIN;

import ch.agridata.agreement.persistence.ConsentRequestEntity;
import ch.agridata.agreement.persistence.DataRequestEntity;
import ch.agridata.product.persistence.DataProductEntity;
import ch.agridata.product.persistence.DataProviderEntity;
import ch.agridata.product.persistence.DataSourceSystemEntity;
import ch.agridata.user.dto.LegalFormEnum;
import ch.agridata.user.persistence.AgbRevisionEntity;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

public class TestDataIdentifiers {

  private static <E> Identifier<E> id(String uuid) {
    return new Identifier<>(UUID.fromString(uuid));
  }

  public record Identifier<E>(UUID uuid) {
    @Override
    public @NotNull String toString() {
      return uuid.toString();
    }
  }

  public static class AgbRevision {
    /**
     * The revision that is current after the migrations, before any test publishes a new one.
     */
    public static final Identifier<AgbRevisionEntity> VERSION_1_4 = id("e1ae6e9d-9b01-4f31-9b99-f18e445c0532");
  }

  public static class DataRequest {
    /**
     * DRAFT, only the title is filled in (Bio Suisse, AGIS).
     */
    public static final Identifier<DataRequestEntity> HM42 = id("00000000-aeaf-5fc6-81f9-91c6dfbbee07");

    /**
     * DRAFT, complete and ready to be submitted (Bio Suisse, AGIS).
     */
    public static final Identifier<DataRequestEntity> PD17 = id("00000000-b717-48d7-94da-e475e607e8bc");

    /**
     * IN_REVIEW (Bio Suisse, Acontrol).
     */
    public static final Identifier<DataRequestEntity> NB63 = id("00000000-70ed-5c57-9e0d-c160ed7019f5");

    /**
     * TO_BE_SIGNED_BY_CONSUMER, individual consumer signature open (Bio Suisse, AGIS).
     */
    public static final Identifier<DataRequestEntity> GL05 = id("00000000-ebf9-5cb2-a66a-4b15c1401aab");

    /**
     * TO_BE_SIGNED_BY_CONSUMER, collective consumer signature 0/2 (BLV, TVD).
     */
    public static final Identifier<DataRequestEntity> WC38 = id("00000000-7ab7-540f-ba87-fff909eed0cd");

    /**
     * TO_BE_SIGNED_BY_CONSUMER, collective consumer signature 1/2 by Maria (BLV, AGIS).
     */
    public static final Identifier<DataRequestEntity> XJ71 = id("00000000-c94b-57c6-a219-808ebca9e922");

    /**
     * TO_BE_RELEASED_BY_CONSUMER, collective consumer signature 2/2 (BLV, Acontrol).
     */
    public static final Identifier<DataRequestEntity> DU24 = id("00000000-c5e3-4054-ab78-e64cd4c221c0");

    /**
     * TO_BE_SIGNED_BY_PROVIDER, individual provider signature open (Bio Suisse, AGIS).
     */
    public static final Identifier<DataRequestEntity> LF86 = id("00000000-b46c-5d60-aaff-f062efa44ad4");

    /**
     * TO_BE_SIGNED_BY_PROVIDER, individual provider signature open (BLV, ZO, consent-required products).
     */
    public static final Identifier<DataRequestEntity> KT58 = id("00000000-084c-451f-aaf9-7db7561d157d");

    /**
     * TO_BE_SIGNED_BY_PROVIDER, collective provider signature 1/2 by Anna (BLV, Acontrol).
     */
    public static final Identifier<DataRequestEntity> YR13 = id("00000000-87ac-5c1e-b2d9-492071df8c39");

    /**
     * TO_BE_RELEASED_BY_PROVIDER, signed by both parties (BLV, TVD).
     */
    public static final Identifier<DataRequestEntity> CS57 = id("00000000-b389-5f0b-9eb0-0fb094415b60");

    /**
     * TO_BE_ACTIVATED, seal COMPLETED (Bio Suisse, AGIS).
     */
    public static final Identifier<DataRequestEntity> VA92 = id("00000000-694d-55e6-a75c-8c1f5b92a330");

    /**
     * TO_BE_ACTIVATED, seal FAILED (BLV, ZO).
     */
    public static final Identifier<DataRequestEntity> MT40 = id("00000000-005c-575b-b496-4bc6c95d27c1");

    /**
     * ACTIVE, UID based with mixed consent request states (Bio Suisse, AGIS).
     */
    public static final Identifier<DataRequestEntity> BK68 = id("00000000-d3c2-48af-b8d0-02bc95146468");

    /**
     * ACTIVE, BUR based with consent per farm (Bio Suisse, Acontrol).
     */
    public static final Identifier<DataRequestEntity> EN31 = id("00000000-a0cc-4193-928f-129c9402f415");

    /**
     * ACTIVE, consent requests migrated from MAF (Bio Suisse, AGIS).
     */
    public static final Identifier<DataRequestEntity> JP09 = id("00000000-9497-413a-99c5-237e72621ca7");

    /**
     * ACTIVE, UID and BUR based, consent requests migrated from TVD (BLV, TVD).
     */
    public static final Identifier<DataRequestEntity> UG75 = id("00000000-e792-4855-bcd9-e3559cea3d18");

    /**
     * ACTIVE, equids, ownership list per equid owner (BLV, TVD).
     */
    public static final Identifier<DataRequestEntity> ZH22 = id("00000000-c35c-5a02-b578-18b5d8519019");

    /**
     * ACTIVE, consent-free products only, legally permitted (BLV, ZO).
     */
    public static final Identifier<DataRequestEntity> FX54 = id("00000000-f4a9-43f8-becb-a040ccd41996");

    /**
     * ACTIVE, consent requests with distinct request dates for the producer view (IP-Suisse, AGIS).
     */
    public static final Identifier<DataRequestEntity> SQ83 = id("00000000-0162-4986-9e9e-ee5c65f86316");

    /**
     * PAUSED (Bio Suisse, AGIS).
     */
    public static final Identifier<DataRequestEntity> RD46 = id("00000000-7929-56e8-87d6-fd4d627f0340");

    /**
     * TERMINATION_PENDING, termination period ended yesterday, terminated by the next termination run (Bio Suisse, Acontrol).
     */
    public static final Identifier<DataRequestEntity> MN42 = id("00000000-5b47-4e9a-8c61-3d2e7f90b1a4");

    /**
     * TERMINATION_PENDING, termination period ends today, not terminated yet (Bio Suisse, Acontrol).
     */
    public static final Identifier<DataRequestEntity> PL57 = id("00000000-6c58-4f0b-9d72-4e3f8a01c2b5");

    /**
     * TERMINATED (Bio Suisse, Acontrol).
     */
    public static final Identifier<DataRequestEntity> HG63 = id("00000000-7d69-4a1c-ae83-5f4a9b12d3c6");

    /**
     * ACTIVE but archived (Bio Suisse, AGIS).
     */
    public static final Identifier<DataRequestEntity> AW19 = id("00000000-22e3-5f4b-a5c8-1c0090e0e265");
  }

  public static class ConsentRequest {
    public static final Identifier<ConsentRequestEntity> BK68_CHE101000001 = id("00000000-ceb6-5644-ab98-cd54c0ae4b6a");
    public static final Identifier<ConsentRequestEntity> BK68_CHE102000001 = id("00000000-6d43-5a02-a759-034d76cffa38");
    public static final Identifier<ConsentRequestEntity> BK68_CHE102000002 = id("00000000-8c38-54b1-8ee4-f8f3021b0f73");
    public static final Identifier<ConsentRequestEntity> BK68_CHE103000001 = id("00000000-9e6b-5c0a-a31a-5248ec792f16");
    public static final Identifier<ConsentRequestEntity> BK68_CHE103000002 = id("00000000-b8da-5a56-b946-3d7e1804e3db");
    public static final Identifier<ConsentRequestEntity> BK68_CHE104000002 = id("00000000-7aad-5a2a-bb5b-a7873c10296b");

    public static final Identifier<ConsentRequestEntity> EN31_CHE101000001 = id("00000000-fb63-5dce-bd82-ea51d6551514");
    public static final Identifier<ConsentRequestEntity> EN31_CHE101000001_A99910002 = id("00000000-e927-5ef8-82eb-a8b5ffea88f1");
    public static final Identifier<ConsentRequestEntity> EN31_CHE101000001_A99910003 = id("00000000-a62b-5b4e-adec-b49ba51dceb0");
    public static final Identifier<ConsentRequestEntity> EN31_CHE101000001_A99910004 = id("00000000-77c3-50b9-9c74-d7f47790c683");
    public static final Identifier<ConsentRequestEntity> EN31_CHE101000001_A99910006 = id("00000000-9d88-512c-9edb-005403d4a8ee");
    public static final Identifier<ConsentRequestEntity> EN31_CHE102000001 = id("00000000-4efe-51f4-a7f4-e41bb288548f");
    public static final Identifier<ConsentRequestEntity> EN31_CHE102000001_A99920004 = id("00000000-bf38-5fdc-9509-01d863ffc853");
    public static final Identifier<ConsentRequestEntity> EN31_CHE102000001_A99920006 = id("00000000-1cf4-5d5c-9d22-aa1dd9988272");
    public static final Identifier<ConsentRequestEntity> EN31_CHE103000001 = id("00000000-11a3-5041-8070-1ebfe5ded4ac");
    public static final Identifier<ConsentRequestEntity> EN31_CHE103000001_A99930004 = id("00000000-d408-5d5e-aba9-72ca2bb7a093");
    public static final Identifier<ConsentRequestEntity> EN31_CHE103000002 = id("00000000-4a17-5496-a412-c657446d89a5");
    public static final Identifier<ConsentRequestEntity> EN31_CHE103000002_A99930005 = id("00000000-3cf0-5c6e-8c02-0d75c639e279");
    public static final Identifier<ConsentRequestEntity> EN31_CHE104000002 = id("00000000-239b-56c0-8261-c31e186050ca");
    public static final Identifier<ConsentRequestEntity> EN31_CHE104000002_A99940003 = id("00000000-3d10-5b2d-9027-8092cde3a8a7");
    public static final Identifier<ConsentRequestEntity> EN31_CHE104000002_A99940004 = id("00000000-c731-5563-a0ad-3000cd0c9602");

    public static final Identifier<ConsentRequestEntity> JP09_CHE101000001 = id("00000000-13f1-5ad3-a624-b41c869dc582");
    public static final Identifier<ConsentRequestEntity> JP09_CHE102000002 = id("00000000-0fdc-52a7-b8fa-148bf8e764e7");
    public static final Identifier<ConsentRequestEntity> JP09_CHE103000001 = id("00000000-b442-579e-86a2-db48b0f0fb8f");
    public static final Identifier<ConsentRequestEntity> JP09_CHE103000002 = id("00000000-3d3f-5527-81fc-1d9b6b2d5dea");

    public static final Identifier<ConsentRequestEntity> UG75_CHE101000001 = id("00000000-6c45-5c3f-b223-66301c67f67e");
    public static final Identifier<ConsentRequestEntity> UG75_CHE101000001_A99910002 = id("00000000-877e-592b-ae85-1ee51bec773e");
    public static final Identifier<ConsentRequestEntity> UG75_CHE101000001_A99910003 = id("00000000-2b69-584d-9bf3-4a3616b6ce00");
    public static final Identifier<ConsentRequestEntity> UG75_CHE103000001 = id("00000000-1f8e-5a75-aa63-f4a45af90776");
    public static final Identifier<ConsentRequestEntity> UG75_CHE103000001_A99930004 = id("00000000-a58a-53b3-a2f5-92222a641a53");
    public static final Identifier<ConsentRequestEntity> UG75_ZZZ199984068 = id("00000000-108e-5130-9ded-fb3a7abf1d92");

    public static final Identifier<ConsentRequestEntity> ZH22_ZZZ199984051 = id("00000000-5a42-5442-a6de-234e19dbac09");
    public static final Identifier<ConsentRequestEntity> ZH22_ZZZ199984068 = id("00000000-9301-58a8-8cb8-e75169abf007");

    public static final Identifier<ConsentRequestEntity> FX54_CHE101000001 = id("00000000-1e2a-56f4-aa3a-cbd5144c7542");
    public static final Identifier<ConsentRequestEntity> FX54_CHE101000001_A99910002 = id("00000000-2c5a-5ae1-a450-5de2cdf601d0");
    public static final Identifier<ConsentRequestEntity> FX54_CHE103000002 = id("00000000-c192-5980-8c57-e0e76805e687");
    public static final Identifier<ConsentRequestEntity> FX54_CHE103000002_A99930005 = id("00000000-d1a9-588c-8646-5000df02e65a");

    public static final Identifier<ConsentRequestEntity> SQ83_CHE101000001 = id("00000000-8acd-5532-aba3-a50d40feda44");
    public static final Identifier<ConsentRequestEntity> SQ83_CHE102000001 = id("00000000-7a4e-574a-b9a3-1907a60fc2e5");
    public static final Identifier<ConsentRequestEntity> SQ83_CHE102000002 = id("00000000-e9bb-5334-9a7a-a341f09615e9");
    public static final Identifier<ConsentRequestEntity> SQ83_CHE103000001 = id("00000000-3057-54e8-8e83-1eb8507bcd5f");
    public static final Identifier<ConsentRequestEntity> SQ83_CHE103000002 = id("00000000-b67c-5097-b0fc-c6ff784f68ac");
    public static final Identifier<ConsentRequestEntity> SQ83_CHE104000002 = id("00000000-8b17-5c1d-b734-acc5fb18939b");

    public static final Identifier<ConsentRequestEntity> RD46_CHE101000001 = id("00000000-31ec-5c39-86e9-e294db92ba87");
    public static final Identifier<ConsentRequestEntity> RD46_CHE102000001 = id("00000000-b561-5c60-8d85-2a22f83a7774");

    public static final Identifier<ConsentRequestEntity> AW19_CHE101000001 = id("00000000-180a-5db8-8948-763888ad9b48");
    public static final Identifier<ConsentRequestEntity> AW19_CHE103000001 = id("00000000-2cac-5c48-bd86-d7932a84b2ef");
  }

  public static class DataProduct {
    // AGIS
    public static final Identifier<DataProductEntity> UUID_C661EA48 = id("c661ea48-106d-4d7a-a5d1-a9a6db48dd8c");
    public static final Identifier<DataProductEntity> UUID_147E8C40 = id("147e8c40-78cc-4db3-a909-65504aa62a64");
    public static final Identifier<DataProductEntity> UUID_085E4B72 = id("085e4b72-964d-4bd5-a3c9-224d8c5585af");
    public static final Identifier<DataProductEntity> UUID_A795D0B0 = id("a795d0b0-f177-4bb4-8e41-1ed12d358c79");
    public static final Identifier<DataProductEntity> UUID_0A808700 = id("0a808700-d89e-4fa0-a2b8-8edb15f3addd");
    public static final Identifier<DataProductEntity> UUID_EF4F42DD = id("ef4f42dd-eaa9-4af1-988c-86b47bd963fe");
    public static final Identifier<DataProductEntity> UUID_2375219C = id("2375219c-5fe3-458f-bd07-d3c2c87e2539");
    public static final Identifier<DataProductEntity> UUID_64E39DF0 = id("64e39df0-2e56-4204-9c44-a43e1e26a2e8");
    public static final Identifier<DataProductEntity> UUID_1DAD9F91 = id("1dad9f91-30d8-45c9-8c82-ad72f4cb22e7");
    public static final Identifier<DataProductEntity> UUID_46F8A883 = id("46f8a883-da7c-49b3-b986-10a24b1e09ef");
    public static final Identifier<DataProductEntity> UUID_7911D98D = id("7911d98d-59eb-4cf4-be61-bfe77fe9117e");
    // Animal Tracing
    public static final Identifier<DataProductEntity> UUID_6319423C = id("6319423c-e4fc-4a47-be6e-43888f58f94f");
    public static final Identifier<DataProductEntity> UUID_C4D3B0A3 = id("c4d3b0a3-b486-40b8-a324-5029034433cc");
    public static final Identifier<DataProductEntity> UUID_3E0BFD53 = id("3e0bfd53-94c7-4a73-8d71-0f2c64313c3f");
    public static final Identifier<DataProductEntity> UUID_593913AC = id("593913ac-0294-431b-adf3-5227ff8fddff");
    public static final Identifier<DataProductEntity> UUID_298B653C = id("298b653c-b326-40d3-a3d1-97e2e9d9ca22");
    public static final Identifier<DataProductEntity> UUID_E08AF9D2 = id("e08af9d2-99ec-41b3-a77c-d4457415944f");
    public static final Identifier<DataProductEntity> UUID_B17AE68A = id("b17ae68a-42a8-47fe-ba7b-ec7105c5c5c7");
    public static final Identifier<DataProductEntity> UUID_5DA9E6E0 = id("5da9e6e0-4c17-4683-af89-b49206472ae7");
    public static final Identifier<DataProductEntity> UUID_5AA2EE15 = id("5aa2ee15-4f66-46ed-aaf2-55e6db55f960");
    public static final Identifier<DataProductEntity> UUID_7E4B1B3E = id("7e4b1b3e-bcfb-4d94-923d-1277828de70b");
    public static final Identifier<DataProductEntity> UUID_C6F18E45 = id("c6f18e45-95f8-47b3-9b11-9cbae351a9b2");
    // ZO API
    public static final Identifier<DataProductEntity> UUID_2F28D2EC = id("2f28d2ec-8797-46fd-8149-9c70ac5f2ebe");
    public static final Identifier<DataProductEntity> UUID_0B42AFB7 = id("0b42afb7-3683-4065-9cb3-396995a5be97");
    public static final Identifier<DataProductEntity> UUID_D10B898F = id("d10b898f-9796-4993-9654-8f092b97989d");
    public static final Identifier<DataProductEntity> UUID_59115547 = id("59115547-cfd5-428a-9863-6cd1b2200013");
    public static final Identifier<DataProductEntity> UUID_88DCF0F9 = id("88dcf0f9-8502-4596-b035-45c5d548d262");
    public static final Identifier<DataProductEntity> UUID_54DECB00 = id("54decb00-cecd-4c64-b368-8ab999130ac4");
    public static final Identifier<DataProductEntity> UUID_D156F252 = id("d156f252-c8c0-49de-8541-149c35aada6c");
    public static final Identifier<DataProductEntity> UUID_720AA209 = id("720aa209-7aa8-4faf-8b1a-013a041084f2");
    public static final Identifier<DataProductEntity> UUID_B0A4FF29 = id("b0a4ff29-cac4-4413-b8fb-7ff61f4ff2ac");
    public static final Identifier<DataProductEntity> UUID_E6128E10 = id("e6128e10-5d2b-4096-8356-b6523cb30e92");
    // ZO API (consent-free)
    public static final Identifier<DataProductEntity> UUID_4176737B = id("4176737b-95b3-40b0-a73b-d03c45ebd632");
    public static final Identifier<DataProductEntity> UUID_481372C6 = id("481372c6-d4f9-4a67-9a53-8d25c3cfcbe5");
    public static final Identifier<DataProductEntity> UUID_A28B7CDE = id("a28b7cde-1d56-43a9-802c-aad6adbfdca3");
    public static final Identifier<DataProductEntity> UUID_9C9D82E8 = id("9c9d82e8-90f2-42ba-b388-ff5a3171ddd3");
    public static final Identifier<DataProductEntity> UUID_0DDA0D97 = id("0dda0d97-bd48-4a3d-b66e-417ac31ee4f5");
    // Acontrol BLV
    public static final Identifier<DataProductEntity> UUID_96787125 = id("96787125-3de0-4b5f-b9c7-8f1e5b3db516");
    public static final Identifier<DataProductEntity> UUID_DF72EB69 = id("df72eb69-fa78-4b52-8649-7068940019fe");
    public static final Identifier<DataProductEntity> UUID_905170B2 = id("905170b2-1866-41f2-a8dd-57ba67a1f7bc");
    // Acontrol BLW
    public static final Identifier<DataProductEntity> UUID_30229210 = id("30229210-155a-4910-861a-b8e359975142");
    public static final Identifier<DataProductEntity> UUID_3D3CB41C = id("3d3cb41c-6d79-4781-9e48-637692d91427");
    public static final Identifier<DataProductEntity> UUID_75DB774F = id("75db774f-8c06-4bd5-a7d3-316cc3814206");
    public static final Identifier<DataProductEntity> UUID_1CA1904A = id("1ca1904a-4d0d-471a-b411-f4b5f2329c3b");
    public static final Identifier<DataProductEntity> UUID_1F05FEF2 = id("1f05fef2-e4a9-42cf-9dd6-c0ee73c9b0e8");
    public static final Identifier<DataProductEntity> UUID_B993F539 = id("b993f539-4036-4b43-b61e-c029e79c866b");
    public static final Identifier<DataProductEntity> UUID_C009A1F9 = id("c009a1f9-7c16-4a47-b79a-9c9224ac55d2");
    public static final Identifier<DataProductEntity> UUID_9F3A2E49 = id("9f3a2e49-7196-41b7-a3da-0a83b3f5e386");
    public static final Identifier<DataProductEntity> UUID_AF225782 = id("af225782-bd52-4470-a093-2c387dd47ea0");
    public static final Identifier<DataProductEntity> UUID_54019A06 = id("54019a06-59ac-4421-8d1f-84d4255f3a94");
    public static final Identifier<DataProductEntity> UUID_8791159F = id("8791159f-f3fa-4c4b-8583-d5207081c262");
    public static final Identifier<DataProductEntity> UUID_340D517D = id("340d517d-a5d4-418f-9396-6225f418afb2");
    public static final Identifier<DataProductEntity> UUID_168AEC4A = id("168aec4a-8aa8-4a36-b255-59f33e9147f6");
    public static final Identifier<DataProductEntity> UUID_91682CE4 = id("91682ce4-33a4-463b-9f85-2e6991100d6f");
  }

  public static class DataProvider {
    public static final Identifier<DataProviderEntity> UUID_61404B83 = id("61404b83-078e-4b4f-a6d6-2aa3990f429c");
    public static final Identifier<DataProviderEntity> UUID_E37B148B = id("e37b148b-9a0f-4c2e-80c5-fe9c9416b640");
  }

  public static class DataSourceSystem {
    public static final Identifier<DataSourceSystemEntity> UUID_5335D715 = id("5335d715-e95c-4777-a424-ab73f2ff5618");
    public static final Identifier<DataSourceSystemEntity> UUID_4CCBfA06 = id("4ccbfa06-a547-4a76-9dfc-61c22a4ea8ce");
    public static final Identifier<DataSourceSystemEntity> UUID_E93F1023 = id("e93f1023-850d-4188-bf40-50e5eedaaa57");
    public static final Identifier<DataSourceSystemEntity> UUID_810AF188 = id("810af188-8800-48f8-9b12-0276bb4b4e0e");
  }

  @Getter
  @RequiredArgsConstructor
  public enum Uid {
    // Producer
    CHE101000001("Erika Musterfrau", NATUERLICHE_PERSON),
    CHE102000001("Jonas Testmann", NATUERLICHE_PERSON),
    CHE102000002("Testpartner GmbH", EINFACHE_GESELLSCHAFT),
    CHE103000001("Max Mustermann", NATUERLICHE_PERSON),
    CHE103000002("Testfirma GmbH", EINFACHE_GESELLSCHAFT),
    CHE104000002("Testbetrieb AG", AKTIENGESELLSCHAFT),
    CHE105000001("Testgemeinschaft Fiktiv & Platzhalter", EINFACHE_GESELLSCHAFT),
    ZZZ199984051("Lara Beispiel", EQUIDENEIGENTUEMER),
    ZZZ199984068("Nico Demomann", EQUIDENEIGENTUEMER),

    // Consumer
    CHE101708094("Bio Suisse", VEREIN),
    CHE110013660("IP-Suisse", VEREIN),
    CHE403244345("BLV", OEFF_RECHT_KOERPERSCHAFT_VERWALTUNG),

    // Provider
    CHE113614519("Provider", AKTIENGESELLSCHAFT),
    CHE105031830("Identitas", AKTIENGESELLSCHAFT);

    private final String uidName;
    private final LegalFormEnum legalForm;
  }

  @Getter
  public enum Bur {
    CODE_99910002("A99910002"),
    CODE_99910003("A99910003"),
    CODE_99910004("A99910004"),
    CODE_99910005("A99910005"),
    CODE_99910006("A99910006"),
    CODE_99920004("A99920004"),
    CODE_99920005("A99920005"),
    CODE_99920006("A99920006"),
    CODE_99930004("A99930004"),
    CODE_99930005("A99930005"),
    CODE_99940003("A99940003"),
    CODE_99940004("A99940004"),
    CODE_99950001("A99950001"),
    CODE_99950002("A99950002"),
    CODE_99950003("A99950003");

    private final String code;

    Bur(String code) {
      this.code = code;
    }
  }

  public static class RestClient {
    public static final Identifier<RestClient> UUID_1C438FA1 = id("1c438fa1-1112-4ee9-b1af-2d96acf385f0");
    public static final Identifier<RestClient> UUID_CADF12A3 = id("cadf12a3-af55-4919-8d30-6849ab6c13ba");
    public static final Identifier<RestClient> UUID_B1398C9D = id("b1398c9d-c28d-4e7e-b5f0-f5d615a6471c");
    public static final Identifier<RestClient> UUID_5D3A4A87 = id("5d3a4a87-63fc-4428-8044-313d222efe1d");
  }
}
