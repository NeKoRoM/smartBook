package org.jose4j.jws;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Security;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import org.jose4j.jwx.KeyValidationSupport;
import org.jose4j.lang.InvalidKeyException;

/* JADX INFO: loaded from: classes2.dex */
public class RsaUsingShaAlgorithm extends BaseSignatureAlgorithm implements JsonWebSignatureAlgorithm {

    /* JADX INFO: loaded from: classes3.dex */
    public static class RsaPssSha256 extends RsaUsingShaAlgorithm {
        public RsaPssSha256() {
            super("PS256", RsaUsingShaAlgorithm.m164002t("SHA256withRSAandMGF1"));
            if (m163903g().equals("RSASSA-PSS")) {
                MGF1ParameterSpec mGF1ParameterSpec = MGF1ParameterSpec.SHA256;
                m163975q(new PSSParameterSpec(mGF1ParameterSpec.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec, 32, 1));
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class RsaPssSha384 extends RsaUsingShaAlgorithm {
        public RsaPssSha384() {
            super("PS384", RsaUsingShaAlgorithm.m164002t("SHA384withRSAandMGF1"));
            if (m163903g().equals("RSASSA-PSS")) {
                MGF1ParameterSpec mGF1ParameterSpec = MGF1ParameterSpec.SHA384;
                m163975q(new PSSParameterSpec(mGF1ParameterSpec.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec, 48, 1));
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class RsaPssSha512 extends RsaUsingShaAlgorithm {
        public RsaPssSha512() {
            super("PS512", RsaUsingShaAlgorithm.m164002t("SHA512withRSAandMGF1"));
            if (m163903g().equals("RSASSA-PSS")) {
                MGF1ParameterSpec mGF1ParameterSpec = MGF1ParameterSpec.SHA512;
                m163975q(new PSSParameterSpec(mGF1ParameterSpec.getDigestAlgorithm(), "MGF1", mGF1ParameterSpec, 64, 1));
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class RsaSha256 extends RsaUsingShaAlgorithm {
        public RsaSha256() {
            super("RS256", "SHA256withRSA");
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class RsaSha384 extends RsaUsingShaAlgorithm {
        public RsaSha384() {
            super("RS384", "SHA384withRSA");
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class RsaSha512 extends RsaUsingShaAlgorithm {
        public RsaSha512() {
            super("RS512", "SHA512withRSA");
        }
    }

    public RsaUsingShaAlgorithm(String str, String str2) {
        super(str, str2, "RSA");
    }

    /* JADX INFO: renamed from: t */
    static String m164002t(String str) {
        return (!Security.getAlgorithms("Signature").contains("RSASSA-PSS") || Boolean.getBoolean("org.jose4j.jws.use-legacy-rsapss-alg-names")) ? str : "RSASSA-PSS";
    }

    @Override // org.jose4j.jws.BaseSignatureAlgorithm
    /* JADX INFO: renamed from: r */
    public void mo163976r(PrivateKey privateKey) throws InvalidKeyException {
        KeyValidationSupport.m164038a(privateKey);
    }

    @Override // org.jose4j.jws.BaseSignatureAlgorithm
    /* JADX INFO: renamed from: s */
    public void mo163977s(PublicKey publicKey) throws InvalidKeyException {
        KeyValidationSupport.m164038a(publicKey);
    }
}
