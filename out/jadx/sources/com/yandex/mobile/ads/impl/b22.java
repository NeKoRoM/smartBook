package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class b22 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final String f150186c = "The Yandex Mobile Ads SDK needs to be updated to the latest version. Details in the logs";

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Handler f150187a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Context f150188b;

    public /* synthetic */ b22(Context context) {
        this(context, new Handler(Looper.getMainLooper()));
    }

    public b22(@NotNull Context context, @NotNull Handler handler) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(handler, "handler");
        this.f150187a = handler;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f150188b = applicationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134174a(b22 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        Toast.makeText(this$0.f150188b, f150186c, 1).show();
    }

    /* JADX INFO: renamed from: a */
    public final void m134176a() {
        this.f150187a.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.zh2
            @Override // java.lang.Runnable
            public final void run() {
                b22.m134174a(this.f161924b);
            }
        });
    }
}
