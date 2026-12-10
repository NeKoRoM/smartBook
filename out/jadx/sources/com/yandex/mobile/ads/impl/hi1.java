package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class hi1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final List<String> f153222a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22428s8 f153223b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final gi1 f153224c;

    public /* synthetic */ hi1(Context context, C21976l7 c21976l7, C21645g3 c21645g3, EnumC22231p8 enumC22231p8, List list) {
        this(context, c21976l7, c21645g3, enumC22231p8, list, new C22428s8(context, c21645g3), new gi1(context, c21645g3, c21976l7, enumC22231p8));
    }

    @JvmOverloads
    public hi1(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull C21645g3 adConfiguration, @NotNull EnumC22231p8 adStructureType, @Nullable List<String> list, @NotNull C22428s8 adTracker, @NotNull gi1 renderReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adStructureType, "adStructureType");
        Intrinsics.m151744j(adTracker, "adTracker");
        Intrinsics.m151744j(renderReporter, "renderReporter");
        this.f153222a = list;
        this.f153223b = adTracker;
        this.f153224c = renderReporter;
    }

    /* JADX INFO: renamed from: a */
    public final void m137028a() {
        List<String> list = this.f153222a;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f153223b.m140665a(it.next());
            }
        }
        this.f153224c.m136712a();
    }

    /* JADX INFO: renamed from: a */
    public final void m137029a(@NotNull i41 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f153224c.m136713a(reportParameterManager);
    }
}
