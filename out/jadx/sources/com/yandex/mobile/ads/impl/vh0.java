package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@MainThread
@SourceDebugExtension
public final class vh0 implements xh0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f159873a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lo1 f159874b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vo0 f159875c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ro0 f159876d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final CopyOnWriteArrayList<wh0> f159877e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private InterfaceC22709wq f159878f;

    public /* synthetic */ vh0(Context context, lo1 lo1Var) {
        this(context, lo1Var, new vo0(context), new ro0());
    }

    @JvmOverloads
    public vh0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull vo0 mainThreadUsageValidator, @NotNull ro0 mainThreadExecutor) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        this.f159873a = context;
        this.f159874b = sdkEnvironmentModule;
        this.f159875c = mainThreadUsageValidator;
        this.f159876d = mainThreadExecutor;
        this.f159877e = new CopyOnWriteArrayList<>();
        mainThreadUsageValidator.m142103a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m142003a(vh0 this$0, oa2 requestConfig) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(requestConfig, "$requestConfig");
        Context context = this$0.f159873a;
        lo1 lo1Var = this$0.f159874b;
        int i3 = gw1.f153014d;
        wh0 wh0Var = new wh0(context, lo1Var, this$0, gw1.C21703a.m136856a());
        this$0.f159877e.add(wh0Var);
        wh0Var.m142436a(this$0.f159878f);
        wh0Var.m142435a(requestConfig);
    }

    /* JADX INFO: renamed from: a */
    public final void m142005a(@NotNull final oa2 requestConfig) {
        Intrinsics.m151744j(requestConfig, "requestConfig");
        this.f159875c.m142103a();
        this.f159876d.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.kv2
            @Override // java.lang.Runnable
            public final void run() {
                vh0.m142003a(this.f154806b, requestConfig);
            }
        });
    }

    @Override // com.yandex.mobile.ads.impl.xh0
    /* JADX INFO: renamed from: a */
    public final void mo142006a(@NotNull wh0 nativeAdLoadingItem) {
        Intrinsics.m151744j(nativeAdLoadingItem, "nativeAdLoadingItem");
        this.f159875c.m142103a();
        this.f159877e.remove(nativeAdLoadingItem);
    }

    /* JADX INFO: renamed from: a */
    public final void m142007a(@Nullable InterfaceC22709wq interfaceC22709wq) {
        this.f159875c.m142103a();
        this.f159878f = interfaceC22709wq;
        Iterator<T> it = this.f159877e.iterator();
        while (it.hasNext()) {
            ((wh0) it.next()).m142436a(interfaceC22709wq);
        }
    }
}
