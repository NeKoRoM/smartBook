package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.unity3d.services.UnityAdsConstants;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.um */
/* JADX INFO: loaded from: classes2.dex */
public final class C21058um {

    /* JADX INFO: renamed from: a */
    private final Context f148926a;

    /* JADX INFO: renamed from: b */
    private final C20616ec f148927b;

    /* JADX INFO: renamed from: c */
    private final C20724ic f148928c;

    /* JADX WARN: Illegal instructions before constructor call */
    public C21058um(@NotNull Context context) {
        C20219P0 c20219p0M130902i = C20219P0.m130902i();
        Intrinsics.m151743i(c20219p0M130902i, "GlobalServiceLocator.getInstance()");
        C20616ec c20616ecM130923t = c20219p0M130902i.m130923t();
        Intrinsics.m151743i(c20616ecM130923t, "GlobalServiceLocator.get…ternalAdvertisingIdGetter");
        C20219P0 c20219p0M130902i2 = C20219P0.m130902i();
        Intrinsics.m151743i(c20219p0M130902i2, "GlobalServiceLocator.getInstance()");
        C20724ic c20724icM130906b = c20219p0M130902i2.m130906b();
        Intrinsics.m151743i(c20724icM130906b, "GlobalServiceLocator.getInstance().appSetIdGetter");
        this(context, c20616ecM130923t, c20724icM130906b);
    }

    @VisibleForTesting
    public C21058um(@NotNull Context context, @NotNull C20616ec c20616ec, @NotNull C20724ic c20724ic) {
        this.f148926a = context;
        this.f148927b = c20616ec;
        this.f148928c = c20724ic;
    }

    /* JADX INFO: renamed from: b */
    private final String m133133b() {
        String string = UUID.randomUUID().toString();
        Intrinsics.m151743i(string, "UUID.randomUUID().toString()");
        String strJ = StringsKt.m157963J(string, "-", "", false, 4, null);
        Locale locale = Locale.US;
        Intrinsics.m151743i(locale, "Locale.US");
        if (strJ == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = strJ.toLowerCase(locale);
        Intrinsics.m151743i(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m133134a() {
        byte[] bArrDigest;
        C20670gc c20670gcM132019a = this.f148927b.m132019a(this.f148926a, new C20886oc(5, UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE));
        Intrinsics.m151743i(c20670gcM132019a, "advertisingIdGetter.getI…sedRetryStrategy(5, 500))");
        C20533bc c20533bcM132175c = c20670gcM132019a.m132175c();
        Intrinsics.m151743i(c20533bcM132175c, "advertisingIdGetter.getI…yStrategy(5, 500)).yandex");
        if (!c20533bcM132175c.m131858a()) {
            String strM132226a = this.f148928c.m132272a().m132226a();
            if (strM132226a != null && strM132226a.length() != 0) {
                try {
                    UUID.fromString(strM132226a);
                    if (!Intrinsics.m151739e(strM132226a, "00000000-0000-0000-0000-000000000000")) {
                        return StringsKt.m157963J(strM132226a, "-", "", false, 4, null);
                    }
                } catch (Throwable unused) {
                }
            }
            return m133133b();
        }
        C20505ac c20505ac = c20533bcM132175c.f147087a;
        Intrinsics.m151741g(c20505ac);
        String str = c20505ac.f146999b;
        Intrinsics.m151741g(str);
        Intrinsics.m151743i(str, "yandexAdvId.mAdTrackingInfo!!.advId!!");
        Charset charset = Charsets.UTF_8;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = str.getBytes(charset);
        Intrinsics.m151743i(bytes, "(this as java.lang.String).getBytes(charset)");
        try {
            bArrDigest = MessageDigest.getInstance(SameMD5.TAG).digest(bytes);
        } catch (NoSuchAlgorithmException unused2) {
            bArrDigest = new byte[0];
        }
        String strM130862a = C20196O2.m130862a(bArrDigest);
        Intrinsics.m151743i(strM130862a, "StringUtils.toHexString(…!.advId!!.toByteArray()))");
        return strM130862a;
    }
}
