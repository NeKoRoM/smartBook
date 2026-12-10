package com.facebook.ads.redexgen.core;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8t */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC76028t {
    public static String A00;
    public static byte[] A01;
    public static String[] A02 = {"qZcb6NmBns1n3v1", "rTLETUx3xNnjwSb02Sx6jVZM5Fuzg7Of", "ujF8Yx1ooHYTWOANWsLoHgp9GHsWq5OG", "emoc9RIZRY17k1iV3jHEmbNdIKvpuqWe", "9dj0hHqqeHaqkXambHAPXjsskYxWzSoy", "H6Wp9lsP8ocDK9Bk7hE2Cfl7XjXVKK5i", "baRwZ59Bd0PN8tFBdjuxnLHZSOlJTNRT", "2xLvEFwTfIQTf34sGOrn6donSx3FaGAc"};
    public static final AtomicBoolean A03;
    public static final AtomicReference<String> A04;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A01 = new byte[]{-56, 3, -18, -22, -23, -10, -41, -23, Ascii.f52484GS, Ascii.f52482FF, 17, Ascii.f52480CR, Ascii.SYN, Ascii.f52493VT, Ascii.f52480CR, -10, Ascii.f52480CR, Ascii.f52483FS, Ascii.f52492US, Ascii.ETB, Ascii.SUB, 19, -18, Ascii.ETB, Ascii.SUB, -23, Ascii.SYN, Ascii.f52482FF, Ascii.SUB, Ascii.ETB, 17, Ascii.f52482FF, -29, -18, -22, -5, -10, -41, 6, -18, -7, -11, -12, 9, -30, -18, -7, -11, -11, 9, -30, -71, -60, -64, -54, -63, -83, -53, -42, -46, -29, -26, -65, -63, -67, -68, -67, -86, -55, -59, -39, -42, -78, 64, 57, 79, 62, 69, 60, 60, 54, 79, 76, 79, 80, 88, 79, -9, 57, 69, 67, 4, 60, 55, 57, 59, 56, 69, 69, 65, 4, 55, 58, 73, 4, Utf8.REPLACEMENT_BYTE, 68, 74, 59, 72, 68, 55, 66, 4, 75, 55, 52, 50, 59, 50, Utf8.REPLACEMENT_BYTE, 54, 48, Ascii.f52481EM, 37, 37, 33, -33, Ascii.DC2, Ascii.CAN, Ascii.SYN, Ascii.f52492US, 37, Ascii.f52492US, Ascii.f52484GS, Ascii.f52489SI, Ascii.f52483FS, 9, Ascii.f52493VT, 17, Ascii.f52489SI, Ascii.CAN, Ascii.f52488RS, -20, -22, -36, -23, -42, -40, -34, -36, -27, -21, -42, -29, -40, -22, -21, -42, -23, -36, -35, -23, -36, -22, -33, 59, 41, 38, 35, 58, 45, 41, 59};
    }

    static {
        A08();
        A00 = A00(80, 7, 107);
        A03 = new AtomicBoolean();
        A04 = new AtomicReference<>();
    }

    public static String A01(C75317j c75317j) {
        return WebSettings.getDefaultUserAgent(c75317j);
    }

    public static String A02(final C75317j c75317j) {
        FutureTask futureTask = new FutureTask(new Callable<String>() { // from class: com.facebook.ads.redexgen.X.8s
            /* JADX INFO: Access modifiers changed from: private */
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
            public final String call() {
                String browserUserAgent = (String) AbstractC76028t.A04.get();
                if (browserUserAgent != null) {
                    return browserUserAgent;
                }
                WebView webView = new WebView(c75317j.getApplicationContext());
                webView.setWebViewClient(new WebViewClient() { // from class: com.facebook.ads.redexgen.X.8r
                    @Override // android.webkit.WebViewClient
                    public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                        AbstractC8504Ny.A02(AbstractC75628E.A2j);
                        return true;
                    }
                });
                String userAgentString = webView.getSettings().getUserAgentString();
                webView.destroy();
                if (userAgentString != null) {
                    AbstractC76028t.A04.set(userAgentString);
                }
                return userAgentString;
            }
        });
        for (int i3 = 0; i3 < 3; i3++) {
            ExecutorC8379Lx.A00(futureTask);
            try {
                return (String) futureTask.get();
            } catch (Throwable th) {
                A09(c75317j, th);
                SystemClock.sleep(500L);
            }
        }
        return null;
    }

    public static String A03(C75317j c75317j, C75728O c75728o) {
        String strA07 = c75728o.A07();
        if (TextUtils.isEmpty(strA07) && !A03.getAndSet(true)) {
            InterfaceC75618D interfaceC75618DA07 = c75317j.A07();
            int i3 = AbstractC75628E.A1Z;
            String bundle = A00(73, 7, 122);
            C75638F c75638f = new C75638F(bundle);
            String bundle2 = A00(116, 7, 87);
            interfaceC75618DA07.AA0(bundle2, i3, c75638f);
        }
        return strA07;
    }

    public static String A04(C75317j c75317j, boolean z2) {
        if (c75317j == null) {
            return A00;
        }
        if (z2) {
            return System.getProperty(A00(123, 10, 59));
        }
        String str = A04.get();
        if (str != null) {
            return str;
        }
        long jA01 = AbstractC8186Il.A01(c75317j);
        String strA00 = A00(143, 23, 1);
        String strA01 = A00(133, 10, 52);
        String strA02 = A00(88, 28, 96);
        if (jA01 > 0) {
            SharedPreferences sharedPreferences = c75317j.getSharedPreferences(ProcessUtils.getProcessSpecificName(strA02, c75317j), 0);
            String string = sharedPreferences.getString(strA01, null);
            long j3 = sharedPreferences.getLong(strA00, 0L);
            if (!TextUtils.isEmpty(string) && System.currentTimeMillis() - j3 < jA01) {
                A04.set(string);
                String[] strArr = A02;
                String str2 = strArr[6];
                String browserUserAgent = strArr[3];
                if (str2.charAt(17) != browserUserAgent.charAt(17)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A02;
                strArr2[6] = "raDju45r7vWAWvtCMjs7ezmbeHuUzRMZ";
                strArr2[3] = "IEXEfOXuBGyf1jRfSjx88B0PyUJh9Pa6";
                return string;
            }
        }
        String strA03 = null;
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                strA03 = A01(c75317j);
                A04.set(strA03);
            } catch (Throwable t2) {
                A09(c75317j, t2);
            }
        }
        if (strA03 == null) {
            strA03 = A02(c75317j);
        }
        if (strA03 == null) {
            return A00;
        }
        if (jA01 > 0) {
            SharedPreferences sharedPreferences2 = c75317j.getSharedPreferences(ProcessUtils.getProcessSpecificName(strA02, c75317j), 0);
            sharedPreferences2.edit().putString(strA01, A04.get()).apply();
            sharedPreferences2.edit().putLong(strA00, System.currentTimeMillis()).apply();
        }
        return strA03;
    }

    public static String A05(C75728O c75728o, C75317j c75317j) {
        if (AbstractC8186Il.A04(c75317j)) {
            return A00(63, 5, 5) + A03(c75317j, c75728o) + A00(39, 6, 61) + c75728o.A06() + A00(45, 6, 61) + c75728o.A04() + A00(38, 1, 85);
        }
        return A00(0, 0, 76);
    }

    public static String A06(C75728O c75728o, C75317j c75317j, boolean z2) {
        return A04(c75317j, z2) + A00(0, 38, 50) + c75317j.A04().A8f() + A00(57, 6, 26) + C75728O.A04 + A00(38, 1, 85) + A05(c75728o, c75317j) + A00(68, 5, 13) + c75317j.A04().A8g() + A00(51, 6, 8) + Locale.getDefault().toString() + A00(87, 1, 36);
    }

    public static void A09(C75317j c75317j, Throwable th) {
        c75317j.A07().AA0(A00(166, 8, 78), AbstractC75628E.A2i, new C75638F(th));
    }
}
