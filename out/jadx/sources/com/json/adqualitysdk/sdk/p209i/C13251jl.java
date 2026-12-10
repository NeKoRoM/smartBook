package com.json.adqualitysdk.sdk.p209i;

import android.webkit.WebView;
import java.io.UnsupportedEncodingException;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jl */
/* JADX INFO: loaded from: classes6.dex */
public final class C13251jl {

    /* JADX INFO: renamed from: ﺙ */
    private static int f98911 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static C13091dn f98912;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f98913 = {'T', 174, 181, 176, 182, 194, 195, 189, 182, 185, 190, 173, 176, 176, 178, 192, 185, '?', 139, 182, 204, 197, 189, 186, 193, 204, 169, 165, 207, 168, 167, 204, 163, 161, 200, 201, 204, 201, 194, 197, 202, 201, 162, 167, 206, 206, 208, 185, 'T', 168, 168, 168, 156, 149, 147, 147, 162, 164, 149, 151, 166, 165, 151, 144, 147, 152, 151, 158, 167, 167, 167, '\'', 'V', 'T', 'N', 'W', '\\', '\\', '\\', '\\', '[', '[', '[', 'O', 'I', 'N', 'M', 'N', '%', 'N', 'W', '\\', '\\', '\\', '\\', '[', '[', '[', 'P', 'N', 'V', 'S', 'I', 'P', ')', 'N', 'T', 'X', 'P', 'Q', 'K', 'D', 'I', 'N', 'N', 'I', 'O', '[', '[', '[', '\\', '\\', '\\', '\\'};

    /* JADX INFO: renamed from: ﾒ */
    private static int f98914;

    /* JADX INFO: renamed from: ﻛ */
    private final boolean f98915;

    /* JADX INFO: renamed from: ｋ */
    private final String f98916;

    public C13251jl(String str, boolean z2) {
        this.f98916 = str;
        this.f98915 = z2;
    }

    /* JADX INFO: renamed from: ｋ */
    static /* synthetic */ String m93112(C13251jl c13251jl) {
        int i3 = f98914 + 37;
        f98911 = i3 % 128;
        int i4 = i3 % 2;
        String strM93115 = c13251jl.m93115();
        if (i4 == 0) {
            int i5 = 18 / 0;
        }
        return strM93115;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m93113(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (C13158g.f98230) {
            try {
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = iArr[2];
                int i6 = iArr[3];
                char[] cArr = new char[i4];
                System.arraycopy(f98913, i3, cArr, 0, i4);
                if (bArr != null) {
                    char[] cArr2 = new char[i4];
                    C13158g.f98229 = 0;
                    char c3 = 0;
                    while (true) {
                        int i7 = C13158g.f98229;
                        if (i7 >= i4) {
                            break;
                        }
                        if (bArr[i7] == 1) {
                            cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                        } else {
                            cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                        }
                        c3 = cArr2[i7];
                        C13158g.f98229 = i7 + 1;
                    }
                    cArr = cArr2;
                }
                if (i6 > 0) {
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr, 0, cArr3, 0, i4);
                    int i8 = i4 - i6;
                    System.arraycopy(cArr3, 0, cArr, i8, i6);
                    System.arraycopy(cArr3, i6, cArr, 0, i8);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C13158g.f98229 = 0;
                    while (true) {
                        int i9 = C13158g.f98229;
                        if (i9 >= i4) {
                            break;
                        }
                        cArr4[i9] = cArr[(i4 - i9) - 1];
                        C13158g.f98229 = i9 + 1;
                    }
                    cArr = cArr4;
                }
                if (i5 > 0) {
                    C13158g.f98229 = 0;
                    while (true) {
                        int i10 = C13158g.f98229;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr[i10] = (char) (cArr[i10] - iArr[2]);
                        C13158g.f98229 = i10 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m93114() {
        f98914 = (f98911 + 29) % 128;
        String strM91047 = AbstractC13011ao.m90959().mo90970().m91047();
        f98911 = (f98914 + 17) % 128;
        return strM91047;
    }

    /* JADX INFO: renamed from: ﾒ */
    private String m93115() {
        String strReplaceAll;
        String strReplaceAll2 = f98912.m92491().replaceAll(m93113("\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001", true, new int[]{48, 23, 76, 0}).intern(), Matcher.quoteReplacement(m93114())).replaceAll(m93113("\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0000", false, new int[]{71, 17, 0, 8}).intern(), Matcher.quoteReplacement(f98912.m92489()));
        if (this.f98915) {
            f98911 = (f98914 + 27) % 128;
            strReplaceAll = strReplaceAll2.replaceAll(m93113("\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000", false, new int[]{88, 16, 0, 6}).intern(), Matcher.quoteReplacement(f98912.m92490()));
        } else {
            strReplaceAll = strReplaceAll2.replaceAll(m93113("\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000", false, new int[]{88, 16, 0, 6}).intern(), "");
            f98911 = (f98914 + 25) % 128;
        }
        return strReplaceAll.replaceAll(m93113("\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001", true, new int[]{104, 20, 0, 16}).intern(), Matcher.quoteReplacement(this.f98916));
    }

    /* JADX INFO: renamed from: ﾒ */
    public static void m93116(C13091dn c13091dn) {
        int i3 = f98914 + 67;
        f98911 = i3 % 128;
        int i4 = i3 % 2;
        f98912 = c13091dn;
        if (i4 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final void m93117(final WebView webView) {
        try {
            C13278t.m93387(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jl.5
                @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                /* JADX INFO: renamed from: ｋ */
                public final void mo90808() {
                    final String strM93112 = C13251jl.m93112(C13251jl.this);
                    C13278t.m93389(new AbstractRunnableC13227io() { // from class: com.ironsource.adqualitysdk.sdk.i.jl.5.3
                        @Override // com.json.adqualitysdk.sdk.p209i.AbstractRunnableC13227io
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo90808() {
                            C13268kc.m93261(webView, strM93112);
                        }
                    });
                }
            });
            int i3 = f98914 + 47;
            f98911 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        } catch (Exception e3) {
            String strIntern = m93113("\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000", true, new int[]{0, 17, 82, 4}).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m93113("\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001", true, new int[]{17, 31, 94, 0}).intern());
            sb.append(e3.getLocalizedMessage());
            C13270l.m93301(strIntern, sb.toString());
        }
    }
}
