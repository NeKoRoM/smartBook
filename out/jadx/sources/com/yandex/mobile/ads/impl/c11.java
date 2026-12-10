package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@MainThread
public final class c11 implements f11 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f150722a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lo1 f150723b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<e11> f150724c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final vo0 f150725d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ro0 f150726e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private InterfaceC21812ir f150727f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private InterfaceC22206or f150728g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private InterfaceC22777xr f150729h;

    public /* synthetic */ c11(Context context, ze2 ze2Var) {
        this(context, ze2Var, new CopyOnWriteArrayList(), new vo0(context), new ro0(), null, null, null);
    }

    public c11(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull List nativeAdLoadingItems, @NotNull vo0 mainThreadUsageValidator, @NotNull ro0 mainThreadExecutor, @Nullable InterfaceC21812ir interfaceC21812ir, @Nullable InterfaceC22206or interfaceC22206or, @Nullable InterfaceC22777xr interfaceC22777xr) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(nativeAdLoadingItems, "nativeAdLoadingItems");
        Intrinsics.m151744j(mainThreadUsageValidator, "mainThreadUsageValidator");
        Intrinsics.m151744j(mainThreadExecutor, "mainThreadExecutor");
        this.f150722a = context;
        this.f150723b = sdkEnvironmentModule;
        this.f150724c = nativeAdLoadingItems;
        this.f150725d = mainThreadUsageValidator;
        this.f150726e = mainThreadExecutor;
        this.f150727f = interfaceC21812ir;
        this.f150728g = interfaceC22206or;
        this.f150729h = interfaceC22777xr;
        mainThreadUsageValidator.m142103a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134668a(C22422s6 adRequestData, p41 nativeResponseType, s41 sourceType, vj1 requestPolicy, int i3, c11 this$0) {
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        Intrinsics.m151744j(nativeResponseType, "$nativeResponseType");
        Intrinsics.m151744j(sourceType, "$sourceType");
        Intrinsics.m151744j(requestPolicy, "$requestPolicy");
        Intrinsics.m151744j(this$0, "this$0");
        e11 e11Var = new e11(this$0.f150722a, this$0.f150723b, new o11(adRequestData, nativeResponseType, sourceType, requestPolicy, i3), this$0);
        this$0.f150724c.add(e11Var);
        e11Var.m135631a(this$0.f150728g);
        e11Var.m135634c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m134669a(C22422s6 adRequestData, p41 nativeResponseType, s41 sourceType, vj1 requestPolicy, c11 this$0) {
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        Intrinsics.m151744j(nativeResponseType, "$nativeResponseType");
        Intrinsics.m151744j(sourceType, "$sourceType");
        Intrinsics.m151744j(requestPolicy, "$requestPolicy");
        Intrinsics.m151744j(this$0, "this$0");
        e11 e11Var = new e11(this$0.f150722a, this$0.f150723b, new o11(adRequestData, nativeResponseType, sourceType, requestPolicy, 1), this$0);
        this$0.f150724c.add(e11Var);
        e11Var.m135630a(this$0.f150727f);
        e11Var.m135634c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m134670b(C22422s6 adRequestData, p41 nativeResponseType, s41 sourceType, vj1 requestPolicy, c11 this$0) {
        Intrinsics.m151744j(adRequestData, "$adRequestData");
        Intrinsics.m151744j(nativeResponseType, "$nativeResponseType");
        Intrinsics.m151744j(sourceType, "$sourceType");
        Intrinsics.m151744j(requestPolicy, "$requestPolicy");
        Intrinsics.m151744j(this$0, "this$0");
        e11 e11Var = new e11(this$0.f150722a, this$0.f150723b, new o11(adRequestData, nativeResponseType, sourceType, requestPolicy, 1), this$0);
        this$0.f150724c.add(e11Var);
        e11Var.m135632a(this$0.f150729h);
        e11Var.m135634c();
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m134674a() {
        this.f150725d.m142103a();
        this.f150726e.m140429a();
        Iterator<e11> it = this.f150724c.iterator();
        while (it.hasNext()) {
            it.next().m135633b();
        }
        this.f150724c.clear();
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m134675a(@Nullable cf2 cf2Var) {
        this.f150725d.m142103a();
        this.f150729h = cf2Var;
        Iterator<e11> it = this.f150724c.iterator();
        while (it.hasNext()) {
            it.next().m135632a(cf2Var);
        }
    }

    @Override // com.yandex.mobile.ads.impl.f11
    @MainThread
    /* JADX INFO: renamed from: a */
    public final void mo134676a(@NotNull e11 nativeAdLoadingItem) {
        Intrinsics.m151744j(nativeAdLoadingItem, "nativeAdLoadingItem");
        this.f150725d.m142103a();
        this.f150724c.remove(nativeAdLoadingItem);
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m134677a(@Nullable InterfaceC21812ir interfaceC21812ir) {
        this.f150725d.m142103a();
        this.f150727f = interfaceC21812ir;
        Iterator<e11> it = this.f150724c.iterator();
        while (it.hasNext()) {
            it.next().m135630a(interfaceC21812ir);
        }
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m134678a(@NotNull final C22422s6 adRequestData, @NotNull final p11 requestPolicy) {
        final p41 nativeResponseType = p41.f156587c;
        final s41 sourceType = s41.f158193c;
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(nativeResponseType, "nativeResponseType");
        Intrinsics.m151744j(sourceType, "sourceType");
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        this.f150725d.m142103a();
        this.f150726e.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.wi2
            @Override // java.lang.Runnable
            public final void run() {
                c11.m134669a(adRequestData, nativeResponseType, sourceType, requestPolicy, this);
            }
        });
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m134679a(@NotNull final C22422s6 adRequestData, @NotNull final p11 requestPolicy, final int i3) {
        final p41 nativeResponseType = p41.f156588d;
        final s41 sourceType = s41.f158193c;
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(nativeResponseType, "nativeResponseType");
        Intrinsics.m151744j(sourceType, "sourceType");
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        this.f150725d.m142103a();
        this.f150726e.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.yi2
            @Override // java.lang.Runnable
            public final void run() {
                c11.m134668a(adRequestData, nativeResponseType, sourceType, requestPolicy, i3, this);
            }
        });
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m134680a(@Nullable te2 te2Var) {
        this.f150725d.m142103a();
        this.f150728g = te2Var;
        Iterator<e11> it = this.f150724c.iterator();
        while (it.hasNext()) {
            it.next().m135631a(te2Var);
        }
    }

    @MainThread
    /* JADX INFO: renamed from: b */
    public final void m134681b(@NotNull final C22422s6 adRequestData, @NotNull final p11 requestPolicy) {
        final p41 nativeResponseType = p41.f156589e;
        final s41 sourceType = s41.f158193c;
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(nativeResponseType, "nativeResponseType");
        Intrinsics.m151744j(sourceType, "sourceType");
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        this.f150725d.m142103a();
        this.f150726e.m140430a(new Runnable() { // from class: com.yandex.mobile.ads.impl.xi2
            @Override // java.lang.Runnable
            public final void run() {
                c11.m134670b(adRequestData, nativeResponseType, sourceType, requestPolicy, this);
            }
        });
    }
}
