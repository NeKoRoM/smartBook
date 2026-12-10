package net.lingala.zip4j.crypto.PBKDF2;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
public class MacBasedPRF implements PRF {

    /* JADX INFO: renamed from: a */
    protected Mac f183557a;

    /* JADX INFO: renamed from: b */
    protected int f183558b;

    /* JADX INFO: renamed from: c */
    protected String f183559c;

    public MacBasedPRF(String str) {
        this.f183559c = str;
        try {
            Mac mac = Mac.getInstance(str);
            this.f183557a = mac;
            this.f183558b = mac.getMacLength();
        } catch (NoSuchAlgorithmException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // net.lingala.zip4j.crypto.PBKDF2.PRF
    /* JADX INFO: renamed from: a */
    public int mo161218a() {
        return this.f183558b;
    }

    @Override // net.lingala.zip4j.crypto.PBKDF2.PRF
    /* JADX INFO: renamed from: b */
    public void mo161219b(byte[] bArr) {
        try {
            this.f183557a.init(new SecretKeySpec(bArr, this.f183559c));
        } catch (InvalidKeyException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // net.lingala.zip4j.crypto.PBKDF2.PRF
    /* JADX INFO: renamed from: c */
    public byte[] mo161220c(byte[] bArr) {
        return this.f183557a.doFinal(bArr);
    }

    /* JADX INFO: renamed from: d */
    public byte[] m161221d() {
        return this.f183557a.doFinal();
    }

    /* JADX INFO: renamed from: e */
    public void m161222e(byte[] bArr) {
        try {
            this.f183557a.update(bArr);
        } catch (IllegalStateException e3) {
            throw new RuntimeException(e3);
        }
    }
}
