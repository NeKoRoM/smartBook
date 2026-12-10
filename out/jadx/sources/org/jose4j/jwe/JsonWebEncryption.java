package org.jose4j.jwe;

import org.jose4j.base64url.Base64Url;
import org.jose4j.jwx.JsonWebStructure;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes14.dex */
public class JsonWebEncryption extends JsonWebStructure {

    /* JADX INFO: renamed from: k */
    private Base64Url f186378k;

    /* JADX INFO: renamed from: l */
    byte[] f186379l;

    /* JADX INFO: renamed from: m */
    byte[] f186380m;

    /* JADX INFO: renamed from: n */
    byte[] f186381n;

    @Override // org.jose4j.jwx.JsonWebStructure
    /* JADX INFO: renamed from: r */
    protected void mo163918r(String[] strArr) throws JoseException {
        if (strArr.length != 5) {
            throw new JoseException("A JWE Compact Serialization must have exactly 5 parts separated by period ('.') characters");
        }
        m164034s(strArr[0]);
        this.f186379l = this.f186378k.m163814a(strArr[1]);
        m163919w(strArr[2]);
        String str = strArr[3];
        m164020b(str, "Encoded JWE Ciphertext");
        this.f186381n = this.f186378k.m163814a(str);
        String str2 = strArr[4];
        m164020b(str2, "Encoded JWE Authentication Tag");
        m164036u(this.f186378k.m163814a(str2));
    }

    /* JADX INFO: renamed from: w */
    public void m163919w(String str) {
        m163920x(this.f186378k.m163814a(str));
    }

    /* JADX INFO: renamed from: x */
    public void m163920x(byte[] bArr) {
        this.f186380m = bArr;
    }
}
