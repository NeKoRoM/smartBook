package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.C14170v8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i12 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wp1 f153427a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Context f153428b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i12(Context context) {
        this(context, wp1.C22708a.m142505a());
        int i3 = wp1.f160607l;
    }

    public i12(@NotNull Context context, @NotNull wp1 sdkSettings) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        this.f153427a = sdkSettings;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f153428b = applicationContext;
    }

    /* JADX INFO: renamed from: a */
    private static String m137181a(String str, String str2, char c3) {
        return str + (str.length() == 0 ? "" : Character.valueOf(c3)) + "ctime" + C14170v8.i.f104242b + str2;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m137182a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        un1 un1VarM142488a = this.f153427a.m142488a(this.f153428b);
        if (un1VarM142488a == null || un1VarM142488a.m141502G()) {
            return m137181a(url, String.valueOf(System.currentTimeMillis()), StringsKt.m158033j0(url, '?', 0, false, 6, null) == -1 ? '?' : '&');
        }
        return url;
    }
}
