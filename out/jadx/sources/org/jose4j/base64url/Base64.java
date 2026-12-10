package org.jose4j.base64url;

/* JADX INFO: loaded from: classes12.dex */
public class Base64 {
    /* JADX INFO: renamed from: a */
    public static byte[] m163808a(String str) {
        return m163810c().m163826d(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m163809b(byte[] bArr) {
        return m163810c().m163829h(bArr);
    }

    /* JADX INFO: renamed from: c */
    private static org.jose4j.base64url.internal.apache.commons.codec.binary.Base64 m163810c() {
        return new org.jose4j.base64url.internal.apache.commons.codec.binary.Base64();
    }
}
