package com.yandex.mobile.ads.impl;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okio.Utf8;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class j81 implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final j81 f154099a = new j81();

    private j81() {
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static List m137703a(@NotNull X509Certificate certificate) {
        Intrinsics.m151744j(certificate, "certificate");
        return CollectionsKt.m151106T0(m137704a(certificate, 7), m137704a(certificate, 2));
    }

    /* JADX INFO: renamed from: a */
    private static List m137704a(X509Certificate x509Certificate, int i3) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return CollectionsKt.m151042n();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && Intrinsics.m151739e(list.get(0), Integer.valueOf(i3)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return CollectionsKt.m151042n();
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m137705a(String str, String str2) {
        if (str != null && str.length() != 0 && !StringsKt.m157971R(str, ".", false, 2, null) && !StringsKt.m157980z(str, "..", false, 2, null) && str2 != null && str2.length() != 0 && !StringsKt.m157971R(str2, ".", false, 2, null) && !StringsKt.m157980z(str2, "..", false, 2, null)) {
            if (!StringsKt.m157980z(str, ".", false, 2, null)) {
                str = str + ".";
            }
            String str3 = str;
            if (!StringsKt.m157980z(str2, ".", false, 2, null)) {
                str2 = str2 + ".";
            }
            if (str2.length() == ((int) Utf8.size$default(str2, 0, 0, 3, null))) {
                Locale US = Locale.US;
                Intrinsics.m151743i(US, "US");
                str2 = str2.toLowerCase(US);
                Intrinsics.m151743i(str2, "toLowerCase(...)");
            }
            if (!StringsKt.m158007W(str2, "*", false, 2, null)) {
                return Intrinsics.m151739e(str3, str2);
            }
            if (!StringsKt.m157971R(str2, "*.", false, 2, null) || StringsKt.m158033j0(str2, '*', 1, false, 4, null) != -1 || str3.length() < str2.length() || Intrinsics.m151739e("*.", str2)) {
                return false;
            }
            String strSubstring = str2.substring(1);
            Intrinsics.m151743i(strSubstring, "substring(...)");
            if (!StringsKt.m157980z(str3, strSubstring, false, 2, null)) {
                return false;
            }
            int length = str3.length() - strSubstring.length();
            return length <= 0 || StringsKt.m158049r0(str3, '.', length + (-1), false, 4, null) == -1;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m137706a(@NotNull String host, @NotNull X509Certificate certificate) {
        Intrinsics.m151744j(host, "host");
        Intrinsics.m151744j(certificate, "certificate");
        if (v12.m141847a(host)) {
            String strM136639a = gc0.m136639a(host);
            List listM137704a = m137704a(certificate, 7);
            if ((listM137704a instanceof Collection) && listM137704a.isEmpty()) {
                return false;
            }
            Iterator it = listM137704a.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m151739e(strM136639a, gc0.m136639a((String) it.next()))) {
                }
            }
            return false;
        }
        if (host.length() == ((int) Utf8.size$default(host, 0, 0, 3, null))) {
            Locale US = Locale.US;
            Intrinsics.m151743i(US, "US");
            host = host.toLowerCase(US);
            Intrinsics.m151743i(host, "toLowerCase(...)");
        }
        List listM137704a2 = m137704a(certificate, 2);
        if ((listM137704a2 instanceof Collection) && listM137704a2.isEmpty()) {
            return false;
        }
        Iterator it2 = listM137704a2.iterator();
        while (it2.hasNext()) {
            if (m137705a(host, (String) it2.next())) {
            }
        }
        return false;
        return true;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(@NotNull String host, @NotNull SSLSession session) {
        Intrinsics.m151744j(host, "host");
        Intrinsics.m151744j(session, "session");
        if (host.length() != ((int) Utf8.size$default(host, 0, 0, 3, null))) {
            return false;
        }
        try {
            Certificate certificate = session.getPeerCertificates()[0];
            Intrinsics.m151742h(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            return m137706a(host, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
