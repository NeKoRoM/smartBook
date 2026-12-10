package com.group_ib.sdk;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.j0 */
/* JADX INFO: loaded from: classes11.dex */
public final class C12553j0 {

    /* JADX INFO: renamed from: a */
    public final String f94290a;

    /* JADX INFO: renamed from: b */
    public final String f94291b;

    /* JADX INFO: renamed from: c */
    public final String f94292c;

    /* JADX INFO: renamed from: d */
    public final String f94293d;

    /* JADX INFO: renamed from: e */
    public final boolean f94294e;

    /* JADX INFO: renamed from: f */
    public HashSet f94295f = null;

    public C12553j0(C12553j0 c12553j0) {
        this.f94290a = c12553j0.f94290a;
        this.f94291b = c12553j0.f94291b;
        this.f94292c = c12553j0.f94292c;
        this.f94293d = c12553j0.f94293d;
        this.f94294e = c12553j0.f94294e;
    }

    public C12553j0(byte[] bArr, String str) throws CertificateException {
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X509");
        this.f94293d = str == null ? m89054a(bArr) : str;
        X509Certificate x509Certificate = (X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArr));
        this.f94290a = x509Certificate.getIssuerDN().getName();
        String name = x509Certificate.getSubjectDN().getName();
        this.f94291b = name;
        this.f94292c = x509Certificate.getSerialNumber().toString();
        this.f94294e = name.toLowerCase().contains("debug");
    }

    /* JADX INFO: renamed from: a */
    public static String m89054a(byte[] bArr) {
        return Base64.encodeToString(C12548i0.m89051h(bArr), 2);
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m89055b() {
        String str = this.f94291b;
        return new JSONObject().put("sn", this.f94292c).put("subject", (str == null || !str.equals(this.f94290a)) ? this.f94291b : "").put("issuer", this.f94290a).put("fingerprint", this.f94293d);
    }
}
