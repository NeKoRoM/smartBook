package com.yandex.mobile.ads.impl;

import com.unity3d.services.UnityAdsConstants;
import java.util.logging.Logger;
import kotlin.jvm.internal.StringCompanionObject;
import okhttp3.internal.http2.Http2Connection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class fx1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final String m136482a(long j3) {
        String str;
        if (j3 <= -999500000) {
            str = ((j3 - ((long) 500000000)) / ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS)) + " s ";
        } else if (j3 <= -999500) {
            str = ((j3 - ((long) 500000)) / ((long) 1000000)) + " ms";
        } else if (j3 <= 0) {
            str = ((j3 - ((long) UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE)) / ((long) 1000)) + " µs";
        } else if (j3 < 999500) {
            str = ((j3 + ((long) UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE)) / ((long) 1000)) + " µs";
        } else if (j3 < 999500000) {
            str = ((j3 + ((long) 500000)) / ((long) 1000000)) + " ms";
        } else {
            str = ((j3 + ((long) 500000000)) / ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS)) + " s ";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        return C22666w0.m142272a(new Object[]{str}, 1, "%6s", "format(...)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m136484b(ex1 ex1Var, hx1 hx1Var, String str) {
        ix1 ix1Var = ix1.f153966h;
        Logger loggerM137629a = ix1.C21821b.m137629a();
        String strM137116f = hx1Var.m137116f();
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        loggerM137629a.fine(strM137116f + " " + C22666w0.m142272a(new Object[]{str}, 1, "%-22s", "format(...)") + ": " + ex1Var.m136027b());
    }
}
