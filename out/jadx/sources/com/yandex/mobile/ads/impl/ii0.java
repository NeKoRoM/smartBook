package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ii0 implements sj1<ka2>, mh0.InterfaceC22070a {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21799a f153783a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final mh0 f153784b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final g10 f153785c;

    /* JADX INFO: renamed from: d */
    private final Context f153786d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ii0$a */
    public interface InterfaceC21799a {
        /* JADX INFO: renamed from: a */
        void mo137488a(@NotNull C22458sq c22458sq);

        /* JADX INFO: renamed from: a */
        void mo137489a(@NotNull String str);
    }

    public /* synthetic */ ii0(Context context, lo1 lo1Var, o42 o42Var, ki0 ki0Var) {
        this(context, lo1Var, o42Var, ki0Var, new mh0(lo1Var, o42Var), new g10());
    }

    public ii0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull o42 videoAdLoader, @NotNull ki0 instreamAdLoadListener, @NotNull mh0 adBreaksLoadingManager, @NotNull g10 duplicatedInstreamAdBreaksFilter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(videoAdLoader, "videoAdLoader");
        Intrinsics.m151744j(instreamAdLoadListener, "instreamAdLoadListener");
        Intrinsics.m151744j(adBreaksLoadingManager, "adBreaksLoadingManager");
        Intrinsics.m151744j(duplicatedInstreamAdBreaksFilter, "duplicatedInstreamAdBreaksFilter");
        this.f153783a = instreamAdLoadListener;
        this.f153784b = adBreaksLoadingManager;
        this.f153785c = duplicatedInstreamAdBreaksFilter;
        this.f153786d = context.getApplicationContext();
    }

    @Override // com.yandex.mobile.ads.impl.sj1
    /* JADX INFO: renamed from: a */
    public final void mo135243a(@NotNull b42 error) {
        Intrinsics.m151744j(error, "error");
        this.f153783a.mo137489a(error.m134207a());
    }

    @Override // com.yandex.mobile.ads.impl.sj1
    /* JADX INFO: renamed from: a */
    public final void mo135244a(ka2 ka2Var) {
        ka2 vmap = ka2Var;
        Intrinsics.m151744j(vmap, "vmap");
        List<C21764i2> listM138110a = vmap.m138110a();
        ArrayList arrayList = new ArrayList();
        for (C21764i2 c21764i2 : listM138110a) {
            if (c21764i2.m137186d().contains("linear")) {
                arrayList.add(c21764i2);
            }
        }
        if (arrayList.isEmpty()) {
            this.f153783a.mo137489a("Received response with no ad breaks");
            return;
        }
        mh0 mh0Var = this.f153784b;
        Context context = this.f153786d;
        Intrinsics.m151743i(context, "context");
        mh0Var.m138893a(context, arrayList, this);
    }

    @Override // com.yandex.mobile.ads.impl.mh0.InterfaceC22070a
    /* JADX INFO: renamed from: a */
    public final void mo137487a(@NotNull ArrayList adBreaks) {
        Intrinsics.m151744j(adBreaks, "adBreaks");
        this.f153785c.getClass();
        ArrayList arrayListM136518a = g10.m136518a(adBreaks);
        if (arrayListM136518a.isEmpty()) {
            this.f153783a.mo137489a("Received response with no ad breaks");
        } else {
            this.f153783a.mo137488a(new C22458sq(arrayListM136518a));
        }
    }
}
