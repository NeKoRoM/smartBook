package org.jose4j.keys;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import org.jose4j.base64url.Base64;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes6.dex */
public class X509Util {

    /* JADX INFO: renamed from: a */
    private CertificateFactory f186480a;

    public X509Util() {
        try {
            this.f186480a = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
        } catch (CertificateException e3) {
            throw new IllegalStateException("Couldn't find X.509 CertificateFactory!?!", e3);
        }
    }

    public X509Util(String str) {
        try {
            this.f186480a = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509, str);
        } catch (CertificateException e3) {
            throw new IllegalStateException("Couldn't find X.509 CertificateFactory!?!", e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static X509Util m164057b(String str) throws JoseException {
        if (str == null) {
            return new X509Util();
        }
        try {
            return new X509Util(str);
        } catch (NoSuchProviderException e3) {
            throw new JoseException("Provider " + str + " not found when creating X509Util.", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public X509Certificate m164058a(String str) throws JoseException {
        try {
            return (X509Certificate) this.f186480a.generateCertificate(new ByteArrayInputStream(Base64.m163808a(str)));
        } catch (CertificateException e3) {
            throw new JoseException("Unable to convert " + str + " value to X509Certificate: " + e3, e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public String m164059c(X509Certificate x509Certificate) {
        try {
            return Base64.m163809b(x509Certificate.getEncoded());
        } catch (CertificateEncodingException e3) {
            throw new IllegalStateException("Unexpected problem getting encoded certificate.", e3);
        }
    }
}
