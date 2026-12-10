package org.jose4j.base64url;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import org.jose4j.lang.StringUtil;

/* JADX INFO: loaded from: classes2.dex */
public class Base64Url {

    /* JADX INFO: renamed from: a */
    private org.jose4j.base64url.internal.apache.commons.codec.binary.Base64 f186258a = new org.jose4j.base64url.internal.apache.commons.codec.binary.Base64(-1, null, true);

    /* JADX INFO: renamed from: g */
    public static byte[] m163811g(String str) {
        return m163813i().m163814a(str);
    }

    /* JADX INFO: renamed from: h */
    public static String m163812h(byte[] bArr) {
        return m163813i().m163818e(bArr);
    }

    /* JADX INFO: renamed from: i */
    private static Base64Url m163813i() {
        return new Base64Url();
    }

    /* JADX INFO: renamed from: a */
    public byte[] m163814a(String str) {
        return this.f186258a.m163826d(str);
    }

    /* JADX INFO: renamed from: b */
    public String m163815b(String str, String str2) {
        return StringUtil.m164083e(m163814a(str), str2);
    }

    /* JADX INFO: renamed from: c */
    public String m163816c(String str) {
        return m163815b(str, C16907C.UTF8_NAME);
    }

    /* JADX INFO: renamed from: d */
    public String m163817d(String str, String str2) {
        return m163818e(StringUtil.m164080b(str, str2));
    }

    /* JADX INFO: renamed from: e */
    public String m163818e(byte[] bArr) {
        return this.f186258a.m163829h(bArr);
    }

    /* JADX INFO: renamed from: f */
    public String m163819f(String str) {
        return m163817d(str, C16907C.UTF8_NAME);
    }
}
