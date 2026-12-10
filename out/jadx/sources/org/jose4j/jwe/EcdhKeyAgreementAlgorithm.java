package org.jose4j.jwe;

import org.jose4j.jwa.AlgorithmAvailability;
import org.jose4j.jwa.AlgorithmInfo;
import org.jose4j.keys.EcKeyUtil;
import org.jose4j.keys.KeyPersuasion;

/* JADX INFO: loaded from: classes13.dex */
public class EcdhKeyAgreementAlgorithm extends AlgorithmInfo implements KeyManagementAlgorithm {

    /* JADX INFO: renamed from: f */
    String f186374f;

    public EcdhKeyAgreementAlgorithm() {
        this.f186374f = "enc";
        m163904h("ECDH-ES");
        m163905i("ECDH");
        m163907k("EC");
        m163906j(KeyPersuasion.ASYMMETRIC);
    }

    public EcdhKeyAgreementAlgorithm(String str) {
        this();
        this.f186374f = str;
    }

    @Override // org.jose4j.jwa.Algorithm
    public boolean isAvailable() {
        return new EcKeyUtil().mo164046c() && AlgorithmAvailability.m163894a("KeyAgreement", m163903g());
    }
}
