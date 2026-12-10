package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class qc0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22428s8 f157248a;

    public /* synthetic */ qc0(Context context, C21645g3 c21645g3) {
        this(context, c21645g3, new C22428s8(context, c21645g3));
    }

    @JvmOverloads
    public qc0(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C22428s8 adTracker) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adTracker, "adTracker");
        this.f157248a = adTracker;
    }

    /* JADX INFO: renamed from: a */
    public final void m140030a(@NotNull String url, @NotNull C21976l7 adResponse, @NotNull C22103n1 handler) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(handler, "handler");
        List<String> listM138431t = adResponse.m138431t();
        if (listM138431t != null) {
            Iterator<T> it = listM138431t.iterator();
            while (it.hasNext()) {
                this.f157248a.m140665a((String) it.next());
            }
        }
        this.f157248a.m140667a(url, adResponse, handler);
    }
}
