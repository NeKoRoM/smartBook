package ru.yoomoney.sdk.kassa.payments.secure;

import android.content.Context;
import java.security.KeyStore;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27341r;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.secure.a */
/* JADX INFO: loaded from: classes13.dex */
public final class C27720a {

    /* JADX INFO: renamed from: a */
    public final Context f193767a;

    /* JADX INFO: renamed from: b */
    public final String f193768b;

    /* JADX INFO: renamed from: c */
    public final char[] f193769c;

    /* JADX INFO: renamed from: d */
    public final KeyStore f193770d;

    public C27720a(Context context, String password, InterfaceC27341r errorReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j("bc.keystore", "path");
        Intrinsics.m151744j(password, "password");
        Intrinsics.m151744j(errorReporter, "errorReporter");
        this.f193767a = context;
        this.f193768b = "bc.keystore";
        char[] charArray = password.toCharArray();
        Intrinsics.m151743i(charArray, "this as java.lang.String).toCharArray()");
        this.f193769c = charArray;
        this.f193770d = C27721b.m167141a(context, charArray, errorReporter);
    }
}
