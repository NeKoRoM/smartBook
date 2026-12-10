package io.github.mytargetsdk;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes4.dex */
final class CertLoader {

    /* JADX INFO: renamed from: a */
    private final Context f166347a;

    /* JADX INFO: renamed from: b */
    private final CertificateFactory f166348b;

    public CertLoader(Context context, CertificateFactory certificateFactory) {
        this.f166347a = context;
        this.f166348b = certificateFactory;
    }

    /* JADX INFO: renamed from: a */
    private final InputStream m146066a(String str) {
        return new ByteArrayInputStream(Base64.decode(str, 2));
    }

    /* JADX INFO: renamed from: b */
    private InputStream m146067b(String str) {
        return m146066a(m146069f(str));
    }

    /* JADX INFO: renamed from: c */
    private final String m146068c(int i3) {
        try {
            InputStream inputStreamOpenRawResource = this.f166347a.getResources().openRawResource(i3);
            StringBuilder sb = new StringBuilder();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, StandardCharsets.UTF_8));
                while (true) {
                    try {
                        int i4 = bufferedReader.read();
                        if (i4 == -1) {
                            break;
                        }
                        sb.append((char) i4);
                        return sb.toString();
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                    Log.e("CertLoader", "", e);
                }
                bufferedReader.close();
            } catch (IOException e3) {
                Log.e("CertLoader", "", e3);
            }
            return sb.toString();
        } catch (Resources.NotFoundException e4) {
            Log.e("CertLoader", "resource not found, certResId=" + i3, e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private final String m146069f(String str) {
        return str.replace("\\s+", "").replace("\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "").replace("-----BEGIN CERTIFICATE-----", "").replace("-----END CERTIFICATE-----", "");
    }

    /* JADX INFO: renamed from: g */
    private final InputStream m146070g(int i3) {
        try {
            String strM146068c = m146068c(i3);
            if (TextUtils.isEmpty(strM146068c)) {
                return null;
            }
            return m146067b(strM146068c);
        } catch (Exception e3) {
            Log.e("CertLoader", "unexpected error, certResId=" + i3, e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    final Certificate m146071d(int i3) {
        try {
            InputStream inputStreamM146070g = m146070g(i3);
            if (inputStreamM146070g != null) {
                return this.f166348b.generateCertificate(inputStreamM146070g);
            }
            return null;
        } catch (CertificateException e3) {
            Log.e("CertLoader", "", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    final ArrayList m146072e() {
        ArrayList arrayList = new ArrayList();
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            if (keyStore != null) {
                keyStore.load(null, null);
                Enumeration<String> enumerationAliases = keyStore.aliases();
                while (enumerationAliases.hasMoreElements()) {
                    try {
                        X509Certificate x509Certificate = (X509Certificate) keyStore.getCertificate(enumerationAliases.nextElement());
                        if (x509Certificate != null) {
                            arrayList.add(x509Certificate);
                        }
                    } catch (Throwable th) {
                        Log.e("CertLoader", "", th);
                    }
                }
            }
        } catch (Throwable th2) {
            Log.e("CertLoader", "", th2);
        }
        return arrayList;
    }
}
