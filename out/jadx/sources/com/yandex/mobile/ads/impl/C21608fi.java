package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fi */
/* JADX INFO: loaded from: classes5.dex */
@MainThread
public final class C21608fi implements InterfaceC21332be {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f152402a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vo0 f152403b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ro0 f152404c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21474de f152405d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final CopyOnWriteArrayList<C21264ae> f152406e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private InterfaceC21950kq f152407f;

    @JvmOverloads
    public C21608fi(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull vo0 mainThreadUsageValidator, @NotNull ro0 mainThreadExecutor, @NotNull C21474de adLoadControllerFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        Intrinsics.m151744j(adLoadControllerFactory, "adLoadControllerFactory");
        this.f152402a = context;
        this.f152403b = mainThreadUsageValidator;
        this.f152404c = mainThreadExecutor;
        this.f152405d = adLoadControllerFactory;
        this.f152406e = new CopyOnWriteArrayList<>();
        mainThreadUsageValidator.m142103a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m136182a(C21608fi this$0, C22422s6 adRequestData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        C21264ae c21264aeM135435a = this$0.f152405d.m135435a(this$0.f152402a, this$0, adRequestData, null);
        this$0.f152406e.add(c21264aeM135435a);
        c21264aeM135435a.mo134461a(adRequestData.m140623a());
        c21264aeM135435a.m133930a(this$0.f152407f);
        c21264aeM135435a.mo133682b(adRequestData);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21332be
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo134357a() {
        this.f152403b.m142103a();
        this.f152404c.m140429a();
        for (C21264ae c21264ae : this.f152406e) {
            c21264ae.m133930a((InterfaceC21950kq) null);
            c21264ae.mo134468d();
        }
        this.f152406e.clear();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22541u4
    /* JADX INFO: renamed from: a */
    public final void mo135491a(i90 i90Var) {
        C21264ae loadController = (C21264ae) i90Var;
        Intrinsics.m151744j(loadController, "loadController");
        this.f152403b.m142103a();
        loadController.m133930a((InterfaceC21950kq) null);
        this.f152406e.remove(loadController);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21332be
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo134358a(@Nullable nd2 nd2Var) {
        this.f152403b.m142103a();
        this.f152407f = nd2Var;
        Iterator<C21264ae> it = this.f152406e.iterator();
        while (it.hasNext()) {
            it.next().m133930a((InterfaceC21950kq) nd2Var);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21332be
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo134359a(@NotNull final C22422s6 adRequestData) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        this.f152403b.m142103a();
        this.f152404c.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.jk2
            @Override // java.lang.Runnable
            public final void run() {
                C21608fi.m136182a(this.f154237b, adRequestData);
            }
        });
    }
}
