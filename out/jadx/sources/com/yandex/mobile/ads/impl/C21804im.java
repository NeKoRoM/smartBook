package com.yandex.mobile.ads.impl;

import java.util.Comparator;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.im */
/* JADX INFO: loaded from: classes7.dex */
public final class C21804im {

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final b f153840b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final a f153841c = new a();

    /* JADX INFO: renamed from: d */
    @NotNull
    private static final LinkedHashMap f153842d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    @JvmField
    @NotNull
    public static final C21804im f153843e;

    /* JADX INFO: renamed from: f */
    @JvmField
    @NotNull
    public static final C21804im f153844f;

    /* JADX INFO: renamed from: g */
    @JvmField
    @NotNull
    public static final C21804im f153845g;

    /* JADX INFO: renamed from: h */
    @JvmField
    @NotNull
    public static final C21804im f153846h;

    /* JADX INFO: renamed from: i */
    @JvmField
    @NotNull
    public static final C21804im f153847i;

    /* JADX INFO: renamed from: j */
    @JvmField
    @NotNull
    public static final C21804im f153848j;

    /* JADX INFO: renamed from: k */
    @JvmField
    @NotNull
    public static final C21804im f153849k;

    /* JADX INFO: renamed from: l */
    @JvmField
    @NotNull
    public static final C21804im f153850l;

    /* JADX INFO: renamed from: m */
    @JvmField
    @NotNull
    public static final C21804im f153851m;

    /* JADX INFO: renamed from: n */
    @JvmField
    @NotNull
    public static final C21804im f153852n;

    /* JADX INFO: renamed from: o */
    @JvmField
    @NotNull
    public static final C21804im f153853o;

    /* JADX INFO: renamed from: p */
    @JvmField
    @NotNull
    public static final C21804im f153854p;

    /* JADX INFO: renamed from: q */
    @JvmField
    @NotNull
    public static final C21804im f153855q;

    /* JADX INFO: renamed from: r */
    @JvmField
    @NotNull
    public static final C21804im f153856r;

    /* JADX INFO: renamed from: s */
    @JvmField
    @NotNull
    public static final C21804im f153857s;

    /* JADX INFO: renamed from: t */
    @JvmField
    @NotNull
    public static final C21804im f153858t;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f153859a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.im$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class a implements Comparator<String> {
        a() {
        }

        /* JADX WARN: Code duplicated, block: B:13:0x003d A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:14:0x003f A[RETURN, SYNTHETIC] */
        @Override // java.util.Comparator
        public final int compare(String str, String str2) {
            String a3 = str;
            String b3 = str2;
            Intrinsics.m151744j(a3, "a");
            Intrinsics.m151744j(b3, "b");
            int iMin = Math.min(a3.length(), b3.length());
            for (int i3 = 4; i3 < iMin; i3++) {
                char cCharAt = a3.charAt(i3);
                char cCharAt2 = b3.charAt(i3);
                if (cCharAt != cCharAt2) {
                    if (Intrinsics.m151746l(cCharAt, cCharAt2) < 0) {
                        return -1;
                    }
                    return 1;
                }
            }
            int length = a3.length();
            int length2 = b3.length();
            if (length == length2) {
                return 0;
            }
            if (length < length2) {
                return -1;
            }
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.im$b */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(int i3) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private static String m137543b(String str) {
            if (StringsKt.m157971R(str, "TLS_", false, 2, null)) {
                String strSubstring = str.substring(4);
                Intrinsics.m151743i(strSubstring, "substring(...)");
                return "SSL_" + strSubstring;
            }
            if (!StringsKt.m157971R(str, "SSL_", false, 2, null)) {
                return str;
            }
            String strSubstring2 = str.substring(4);
            Intrinsics.m151743i(strSubstring2, "substring(...)");
            return "TLS_" + strSubstring2;
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public final synchronized C21804im m137544a(@NotNull String javaName) {
            C21804im c21804im;
            try {
                Intrinsics.m151744j(javaName, "javaName");
                c21804im = (C21804im) ((LinkedHashMap) C21804im.f153842d).get(javaName);
                if (c21804im == null) {
                    c21804im = (C21804im) ((LinkedHashMap) C21804im.f153842d).get(m137543b(javaName));
                    if (c21804im == null) {
                        c21804im = new C21804im(javaName, 0);
                    }
                    C21804im.f153842d.put(javaName, c21804im);
                }
            } catch (Throwable th) {
                throw th;
            }
            return c21804im;
        }
    }

    static {
        int i3 = 0;
        f153840b = new b(i3);
        C21804im c21804imM137059a = C21742hm.m137059a("SSL_RSA_WITH_DES_CBC_SHA", C21742hm.m137059a("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", C21742hm.m137059a("SSL_RSA_WITH_RC4_128_SHA", C21742hm.m137059a("SSL_RSA_WITH_RC4_128_MD5", C21742hm.m137059a("SSL_RSA_EXPORT_WITH_RC4_40_MD5", C21742hm.m137059a("SSL_RSA_WITH_NULL_SHA", C21742hm.m137059a("SSL_RSA_WITH_NULL_MD5", new C21804im("SSL_RSA_WITH_NULL_MD5", i3), "SSL_RSA_WITH_NULL_SHA", 0), "SSL_RSA_EXPORT_WITH_RC4_40_MD5", 0), "SSL_RSA_WITH_RC4_128_MD5", 0), "SSL_RSA_WITH_RC4_128_SHA", 0), "SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 0), "SSL_RSA_WITH_DES_CBC_SHA", 0), "SSL_RSA_WITH_3DES_EDE_CBC_SHA", 0);
        f153842d.put("SSL_RSA_WITH_3DES_EDE_CBC_SHA", c21804imM137059a);
        f153843e = c21804imM137059a;
        f153842d.put("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", C21742hm.m137059a("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", C21742hm.m137059a("SSL_DHE_RSA_WITH_DES_CBC_SHA", C21742hm.m137059a("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", C21742hm.m137059a("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", C21742hm.m137059a("SSL_DHE_DSS_WITH_DES_CBC_SHA", C21742hm.m137059a("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", new C21804im("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", i3), "SSL_DHE_DSS_WITH_DES_CBC_SHA", 0), "SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 0), "SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 0), "SSL_DHE_RSA_WITH_DES_CBC_SHA", 0), "SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 0), "SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 0));
        C21804im c21804imM137059a2 = C21742hm.m137059a("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", C21742hm.m137059a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", C21742hm.m137059a("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", C21742hm.m137059a("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", C21742hm.m137059a("TLS_KRB5_WITH_RC4_128_MD5", C21742hm.m137059a("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", C21742hm.m137059a("TLS_KRB5_WITH_DES_CBC_MD5", C21742hm.m137059a("TLS_KRB5_WITH_RC4_128_SHA", C21742hm.m137059a("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", C21742hm.m137059a("TLS_KRB5_WITH_DES_CBC_SHA", C21742hm.m137059a("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", C21742hm.m137059a("SSL_DH_anon_WITH_DES_CBC_SHA", C21742hm.m137059a("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", C21742hm.m137059a("SSL_DH_anon_WITH_RC4_128_MD5", new C21804im("SSL_DH_anon_WITH_RC4_128_MD5", i3), "SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 0), "SSL_DH_anon_WITH_DES_CBC_SHA", 0), "SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 0), "TLS_KRB5_WITH_DES_CBC_SHA", 0), "TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 0), "TLS_KRB5_WITH_RC4_128_SHA", 0), "TLS_KRB5_WITH_DES_CBC_MD5", 0), "TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 0), "TLS_KRB5_WITH_RC4_128_MD5", 0), "TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 0), "TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 0), "TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 0), "TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 0), "TLS_RSA_WITH_AES_128_CBC_SHA", 0);
        f153842d.put("TLS_RSA_WITH_AES_128_CBC_SHA", c21804imM137059a2);
        f153844f = c21804imM137059a2;
        f153842d.put("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", C21742hm.m137059a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", new C21804im("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", i3), "TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 0));
        C21804im c21804imM137059a3 = C21742hm.m137059a("TLS_DH_anon_WITH_AES_128_CBC_SHA", new C21804im("TLS_DH_anon_WITH_AES_128_CBC_SHA", i3), "TLS_RSA_WITH_AES_256_CBC_SHA", 0);
        f153842d.put("TLS_RSA_WITH_AES_256_CBC_SHA", c21804imM137059a3);
        f153845g = c21804imM137059a3;
        f153842d.put("TLS_DH_anon_WITH_AES_256_CBC_SHA256", C21742hm.m137059a("TLS_DH_anon_WITH_AES_128_CBC_SHA256", C21742hm.m137059a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", C21742hm.m137059a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", C21742hm.m137059a("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", C21742hm.m137059a("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", C21742hm.m137059a("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", C21742hm.m137059a("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", C21742hm.m137059a("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", C21742hm.m137059a("TLS_RSA_WITH_AES_256_CBC_SHA256", C21742hm.m137059a("TLS_RSA_WITH_AES_128_CBC_SHA256", C21742hm.m137059a("TLS_RSA_WITH_NULL_SHA256", C21742hm.m137059a("TLS_DH_anon_WITH_AES_256_CBC_SHA", C21742hm.m137059a("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", C21742hm.m137059a("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", new C21804im("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", i3), "TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 0), "TLS_DH_anon_WITH_AES_256_CBC_SHA", 0), "TLS_RSA_WITH_NULL_SHA256", 0), "TLS_RSA_WITH_AES_128_CBC_SHA256", 0), "TLS_RSA_WITH_AES_256_CBC_SHA256", 0), "TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 0), "TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 0), "TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 0), "TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 0), "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 0), "TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 0), "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 0), "TLS_DH_anon_WITH_AES_128_CBC_SHA256", 0), "TLS_DH_anon_WITH_AES_256_CBC_SHA256", 0));
        C21804im c21804imM137059a4 = C21742hm.m137059a("TLS_RSA_WITH_SEED_CBC_SHA", C21742hm.m137059a("TLS_PSK_WITH_AES_256_CBC_SHA", C21742hm.m137059a("TLS_PSK_WITH_AES_128_CBC_SHA", C21742hm.m137059a("TLS_PSK_WITH_3DES_EDE_CBC_SHA", C21742hm.m137059a("TLS_PSK_WITH_RC4_128_SHA", C21742hm.m137059a("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", C21742hm.m137059a("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", C21742hm.m137059a("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", new C21804im("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", i3), "TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 0), "TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 0), "TLS_PSK_WITH_RC4_128_SHA", 0), "TLS_PSK_WITH_3DES_EDE_CBC_SHA", 0), "TLS_PSK_WITH_AES_128_CBC_SHA", 0), "TLS_PSK_WITH_AES_256_CBC_SHA", 0), "TLS_RSA_WITH_SEED_CBC_SHA", 0), "TLS_RSA_WITH_AES_128_GCM_SHA256", 0);
        f153842d.put("TLS_RSA_WITH_AES_128_GCM_SHA256", c21804imM137059a4);
        f153846h = c21804imM137059a4;
        C21804im c21804im = new C21804im("TLS_RSA_WITH_AES_256_GCM_SHA384", i3);
        f153842d.put("TLS_RSA_WITH_AES_256_GCM_SHA384", c21804im);
        f153847i = c21804im;
        f153842d.put("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", C21742hm.m137059a("TLS_DH_anon_WITH_AES_256_GCM_SHA384", C21742hm.m137059a("TLS_DH_anon_WITH_AES_128_GCM_SHA256", C21742hm.m137059a("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", C21742hm.m137059a("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", C21742hm.m137059a("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", C21742hm.m137059a("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", new C21804im("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", i3), "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 0), "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 0), "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 0), "TLS_DH_anon_WITH_AES_128_GCM_SHA256", 0), "TLS_DH_anon_WITH_AES_256_GCM_SHA384", 0), "TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 0));
        f153842d.put("TLS_ECDHE_RSA_WITH_NULL_SHA", C21742hm.m137059a("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", C21742hm.m137059a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", C21742hm.m137059a("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", C21742hm.m137059a("TLS_ECDH_RSA_WITH_RC4_128_SHA", C21742hm.m137059a("TLS_ECDH_RSA_WITH_NULL_SHA", C21742hm.m137059a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", C21742hm.m137059a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", C21742hm.m137059a("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", C21742hm.m137059a("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", C21742hm.m137059a("TLS_ECDHE_ECDSA_WITH_NULL_SHA", C21742hm.m137059a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", C21742hm.m137059a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", C21742hm.m137059a("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", C21742hm.m137059a("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", C21742hm.m137059a("TLS_ECDH_ECDSA_WITH_NULL_SHA", C21742hm.m137059a("TLS_FALLBACK_SCSV", new C21804im("TLS_FALLBACK_SCSV", i3), "TLS_ECDH_ECDSA_WITH_NULL_SHA", 0), "TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 0), "TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 0), "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 0), "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 0), "TLS_ECDHE_ECDSA_WITH_NULL_SHA", 0), "TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 0), "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 0), "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 0), "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 0), "TLS_ECDH_RSA_WITH_NULL_SHA", 0), "TLS_ECDH_RSA_WITH_RC4_128_SHA", 0), "TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 0), "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 0), "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 0), "TLS_ECDHE_RSA_WITH_NULL_SHA", 0));
        C21804im c21804imM137059a5 = C21742hm.m137059a("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", C21742hm.m137059a("TLS_ECDHE_RSA_WITH_RC4_128_SHA", new C21804im("TLS_ECDHE_RSA_WITH_RC4_128_SHA", i3), "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 0), "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 0);
        f153842d.put("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", c21804imM137059a5);
        f153848j = c21804imM137059a5;
        C21804im c21804im2 = new C21804im("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", i3);
        f153842d.put("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", c21804im2);
        f153849k = c21804im2;
        f153842d.put("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", C21742hm.m137059a("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", C21742hm.m137059a("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", C21742hm.m137059a("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", C21742hm.m137059a("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", C21742hm.m137059a("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", C21742hm.m137059a("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", C21742hm.m137059a("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", C21742hm.m137059a("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", C21742hm.m137059a("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", C21742hm.m137059a("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", C21742hm.m137059a("TLS_ECDH_anon_WITH_RC4_128_SHA", C21742hm.m137059a("TLS_ECDH_anon_WITH_NULL_SHA", new C21804im("TLS_ECDH_anon_WITH_NULL_SHA", i3), "TLS_ECDH_anon_WITH_RC4_128_SHA", 0), "TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 0), "TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 0), "TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 0), "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 0), "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 0), "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 0), "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 0), "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 0), "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 0), "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 0), "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 0));
        C21804im c21804im3 = new C21804im("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", i3);
        f153842d.put("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", c21804im3);
        f153850l = c21804im3;
        C21804im c21804im4 = new C21804im("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", i3);
        f153842d.put("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", c21804im4);
        f153851m = c21804im4;
        C21804im c21804imM137059a6 = C21742hm.m137059a("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", C21742hm.m137059a("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", new C21804im("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", i3), "TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 0), "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 0);
        f153842d.put("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", c21804imM137059a6);
        f153852n = c21804imM137059a6;
        C21804im c21804im5 = new C21804im("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", i3);
        f153842d.put("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", c21804im5);
        f153853o = c21804im5;
        C21804im c21804imM137059a7 = C21742hm.m137059a("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", C21742hm.m137059a("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", C21742hm.m137059a("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", C21742hm.m137059a("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", new C21804im("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", i3), "TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 0), "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 0), "TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 0), "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 0);
        f153842d.put("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", c21804imM137059a7);
        f153854p = c21804imM137059a7;
        C21804im c21804im6 = new C21804im("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", i3);
        f153842d.put("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", c21804im6);
        f153855q = c21804im6;
        C21804im c21804imM137059a8 = C21742hm.m137059a("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", C21742hm.m137059a("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", new C21804im("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", i3), "TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 0), "TLS_AES_128_GCM_SHA256", 0);
        f153842d.put("TLS_AES_128_GCM_SHA256", c21804imM137059a8);
        f153856r = c21804imM137059a8;
        C21804im c21804im7 = new C21804im("TLS_AES_256_GCM_SHA384", i3);
        f153842d.put("TLS_AES_256_GCM_SHA384", c21804im7);
        f153857s = c21804im7;
        C21804im c21804im8 = new C21804im("TLS_CHACHA20_POLY1305_SHA256", i3);
        f153842d.put("TLS_CHACHA20_POLY1305_SHA256", c21804im8);
        f153858t = c21804im8;
        f153842d.put("TLS_AES_128_CCM_8_SHA256", C21742hm.m137059a("TLS_AES_128_CCM_SHA256", new C21804im("TLS_AES_128_CCM_SHA256", i3), "TLS_AES_128_CCM_8_SHA256", 0));
    }

    private C21804im(String str) {
        this.f153859a = str;
    }

    public /* synthetic */ C21804im(String str, int i3) {
        this(str);
    }

    @JvmName
    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m137542c() {
        return this.f153859a;
    }

    @NotNull
    public final String toString() {
        return this.f153859a;
    }
}
