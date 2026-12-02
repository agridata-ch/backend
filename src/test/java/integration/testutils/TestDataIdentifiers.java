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
    public static final Identifier<DataRequestEntity> BIO_SUISSE_01 = id("3da3a459-d3c2-48af-b8d0-02bc95146468");
    public static final Identifier<DataRequestEntity> BIO_SUISSE_02 = id("81ae8571-9497-413a-99c5-237e72621ca7");
    public static final Identifier<DataRequestEntity> BIO_SUISSE_DRAFT = id("dbc991ef-b717-48d7-94da-e475e607e8bc");
    public static final Identifier<DataRequestEntity> IP_SUISSE_01 = id("98a35e61-0162-4986-9e9e-ee5c65f86316");
    public static final Identifier<DataRequestEntity> IP_SUISSE_02 = id("341f558a-781c-4eb5-bab7-c2f39216b9f2");
    public static final Identifier<DataRequestEntity> BLV_1 = id("218bca06-e792-4855-bcd9-e3559cea3d18");
    /**
     * BLV ZO API data request, contains consent-free products only.
     */
    public static final Identifier<DataRequestEntity> BLV_ZO_CONSENT_FREE = id("67c6d36b-f4a9-43f8-becb-a040ccd41996");
    /**
     * BLV ZO API data request with consent-required products.
     */
    public static final Identifier<DataRequestEntity> BLV_ZO = id("dc7dbc72-084c-451f-aaf9-7db7561d157d");
    /**
     * Acontrol data request of Bio Suisse, contains BUR based data products only.
     */
    public static final Identifier<DataRequestEntity> ACONTROL_BIO_SUISSE = id("9b013372-a0cc-4193-928f-129c9402f415");
  }

  public static class ConsentRequest {
    public static final Identifier<ConsentRequestEntity> BIO_SUISSE_01_CHE101000001 = id("07813a3a-7b8d-4b68-847b-f34ce7037397");
    public static final Identifier<ConsentRequestEntity> BIO_SUISSE_01_CHE101000001_99910003 = id("1d2025b5-424b-489d-a3c1-30464661f723");
    public static final Identifier<ConsentRequestEntity> BIO_SUISSE_01_CHE101000001_99910006_TERMINATED =
        id("fe8254e1-57d5-4781-8508-748fbbb4ad08");
    public static final Identifier<ConsentRequestEntity> BIO_SUISSE_01_CHE102000001 = id("94e4f8e3-70b1-43ae-bdfa-78b27f86958e");
    public static final Identifier<ConsentRequestEntity> BIO_SUISSE_01_CHE102000002 = id("f789e5ca-3b26-4ced-bcce-77df72ac06ac");

    public static final Identifier<ConsentRequestEntity> BIO_SUISSE_02_CHE102000001 = id("2643cbd7-8077-4378-8c47-27d2b31dd554");
    public static final Identifier<ConsentRequestEntity> BIO_SUISSE_02_CHE102000002 = id("1272346f-7983-4845-b038-329116d67e08");
    public static final Identifier<ConsentRequestEntity> BIO_SUISSE_02_CHE103000001 = id("235aed61-7da2-41ac-94c4-bcca91328ad6");
    public static final Identifier<ConsentRequestEntity> BIO_SUISSE_02_CHE103000002 = id("584c3587-517b-49ef-aaec-cb6e0179f78c");

    public static final Identifier<ConsentRequestEntity> BLV_1_CHE101000001 = id("1f954fad-f355-46b6-973a-e98813206e7c");
    public static final Identifier<ConsentRequestEntity> BLV_1_CHE101000001_99910002 = id("cf212412-b1e5-4e9c-a963-b50e26b00632");
    public static final Identifier<ConsentRequestEntity> BLV_1_CHE101000001_99910003 = id("3d30f8b7-6be3-487f-ba13-4ad52ca1ef05");

    public static final Identifier<ConsentRequestEntity> IP_SUISSE_01_CHE101000001 = id("ef35df35-2051-416a-98ad-47ab35c8a77c");
    public static final Identifier<ConsentRequestEntity> IP_SUISSE_01_CHE102000002 = id("2f8ec662-9fce-417e-9b82-3ed042adb482");
    public static final Identifier<ConsentRequestEntity> IP_SUISSE_01_CHE103000001 = id("5e439777-8564-4954-9d01-7ebeabf4fc39");
    public static final Identifier<ConsentRequestEntity> IP_SUISSE_01_CHE103000002 = id("adbc6d5a-331d-4dd9-b80c-ee1945716293");

    public static final Identifier<ConsentRequestEntity> IP_SUISSE_02_CHE101000001 = id("5542ff84-ab93-417a-925a-9c7711a20fff");
    public static final Identifier<ConsentRequestEntity> IP_SUISSE_02_CHE102000001 = id("68c0e430-00b8-44ca-a2f7-be6197ff64a9");
    public static final Identifier<ConsentRequestEntity> IP_SUISSE_02_CHE102000002 = id("fea87d49-857a-45e4-8274-fec6885697c4");
    public static final Identifier<ConsentRequestEntity> IP_SUISSE_02_CHE103000001 = id("0dd93ea9-5a14-40a4-a36e-eafb2585ece3");
    public static final Identifier<ConsentRequestEntity> IP_SUISSE_02_CHE103000002 = id("629322ea-19ea-42a2-8bb9-1d1d2e47dda0");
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
    CHE113614519("Provider", AKTIENGESELLSCHAFT);

    private final String uidName;
    private final LegalFormEnum legalForm;
  }

  @Getter
  public enum Bur {
    CODE_99910002("A99910002"),
    CODE_99910003("A99910003"),
    CODE_99910004("A99910004"),
    CODE_99910005("A99910005"),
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
