package org.jose4j.jwe;

import com.json.C13327bj;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import org.jose4j.jca.ProviderContext;
import org.jose4j.jwk.JsonWebKey;
import org.jose4j.keys.KeyPersuasion;
import org.jose4j.lang.ExceptionHelp;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes9.dex */
public class RsaKeyManagementAlgorithm extends WrappingKeyManagementAlgorithm implements KeyManagementAlgorithm {

    /* JADX INFO: loaded from: classes8.dex */
    public static class Rsa1_5 extends RsaKeyManagementAlgorithm implements KeyManagementAlgorithm {
        public Rsa1_5() {
            super(C13327bj.f99408b, "RSA1_5");
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class RsaOaep extends RsaKeyManagementAlgorithm implements KeyManagementAlgorithm {
        public RsaOaep() {
            super("RSA/ECB/OAEPWithSHA-1AndMGF1Padding", "RSA-OAEP");
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class RsaOaep256 extends RsaKeyManagementAlgorithm implements KeyManagementAlgorithm {
        public RsaOaep256() {
            super("RSA/ECB/OAEPWithSHA-256AndMGF1Padding", "RSA-OAEP-256");
            m163930o(new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
        }

        @Override // org.jose4j.jwe.RsaKeyManagementAlgorithm, org.jose4j.jwa.Algorithm
        public boolean isAvailable() {
            try {
                return m163929n(JsonWebKey.Factory.m163954a("{\"kty\":\"RSA\",\"n\":\"sXchDaQebHnPiGvyDOAT4saGEUetSyo9MKLOoWFsueri23bOdgWp4Dy1WlUzewbgBHod5pcM9H95GQRV3JDXboIRROSBigeC5yjU1hGzHHyXss8UDprecbAYxknTcQkhslANGRUZmdTOQ5qTRsLAt6BTYuyvVRdhS8exSZEy_c4gs_7svlJJQ4H9_NxsiIoLwAEk7-Q3UXERGYw_75IDrGA84-lA_-Ct4eTlXHBIY2EaV7t7LjJaynVJCpkv4LKjTTAumiGUIuQhrNhZLuF_RJLqHpM2kgWFLU7-VTdL1VbC2tejvcI2BlMkEpk1BzBZI0KQB0GaDWFLN-aEAw3vRw\",\"e\":\"AQAB\"}").m163945b(), new ContentEncryptionKeyDescriptor(16, "AES"), null, null, new ProviderContext()) != null;
            } catch (JoseException e3) {
                this.f186392f.mo165240b(mo163893c() + " is not available due to " + ExceptionHelp.m164074a(e3));
                return false;
            }
        }
    }

    public RsaKeyManagementAlgorithm(String str, String str2) {
        super(str, str2);
        m163907k("RSA");
        m163906j(KeyPersuasion.ASYMMETRIC);
    }

    @Override // org.jose4j.jwa.Algorithm
    public boolean isAvailable() {
        try {
            return CipherUtil.m163915a(m163903g(), null) != null;
        } catch (JoseException unused) {
            return false;
        }
    }
}
