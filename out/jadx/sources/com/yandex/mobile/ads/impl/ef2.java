package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ef2 implements g22 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final ef2 f151931a = new ef2();

    /* JADX INFO: renamed from: b */
    @NotNull
    private static final Object f151932b = new Object();

    /* JADX INFO: renamed from: c */
    @Nullable
    private static volatile df2 f151933c;

    private ef2() {
    }

    @Override // com.yandex.mobile.ads.impl.g22
    @NotNull
    /* JADX INFO: renamed from: a */
    public final e22 mo135785a(@NotNull Context context) {
        df2 df2Var;
        Intrinsics.m151744j(context, "context");
        df2 df2Var2 = f151933c;
        if (df2Var2 != null) {
            return df2Var2;
        }
        synchronized (f151932b) {
            try {
                df2Var = f151933c;
                if (df2Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
                    String str = C21915k9.m138104a(applicationContext) ? "322a737a-a0ca-44e0-bc85-649b1c7c1db6" : "478cb909-6ad1-4e12-84cc-b3629a789f93";
                    C21325bd c21325bd = new C21325bd(applicationContext);
                    c21325bd.m134319a(str);
                    int i3 = wp1.f160607l;
                    df2Var = new df2(c21325bd, applicationContext, wp1.C22708a.m142505a().m142488a(applicationContext));
                    f151933c = df2Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return df2Var;
    }
}
