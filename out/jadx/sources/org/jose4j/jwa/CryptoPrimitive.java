package org.jose4j.jwa;

import java.security.Key;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes2.dex */
public class CryptoPrimitive {

    /* JADX INFO: renamed from: a */
    private final Signature f186356a;

    /* JADX INFO: renamed from: b */
    private final Cipher f186357b;

    /* JADX INFO: renamed from: c */
    private final Mac f186358c;

    /* JADX INFO: renamed from: d */
    private final Key f186359d;

    /* JADX INFO: renamed from: e */
    private final KeyAgreement f186360e;

    public CryptoPrimitive(Signature signature) {
        this(signature, null, null, null, null);
    }

    private CryptoPrimitive(Signature signature, Cipher cipher, Mac mac, Key key, KeyAgreement keyAgreement) {
        this.f186356a = signature;
        this.f186357b = cipher;
        this.f186358c = mac;
        this.f186359d = key;
        this.f186360e = keyAgreement;
    }

    public CryptoPrimitive(Mac mac) {
        this(null, null, mac, null, null);
    }

    /* JADX INFO: renamed from: a */
    public Mac m163908a() {
        return this.f186358c;
    }

    /* JADX INFO: renamed from: b */
    public Signature m163909b() {
        return this.f186356a;
    }
}
