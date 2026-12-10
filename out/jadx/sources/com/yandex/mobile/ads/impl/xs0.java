package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.nativeads.CustomizableMediaView;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class xs0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f161041a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final q92 f161042b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final p92 f161043c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Executor f161044d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xs0(@NotNull Context context, @NotNull C21645g3 adConfiguration) {
        this(adConfiguration, new q92(context), new p92(context, adConfiguration));
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ xs0(C21645g3 c21645g3, q92 q92Var, p92 p92Var) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.m151743i(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this(c21645g3, q92Var, p92Var, executorServiceNewSingleThreadExecutor);
    }

    public xs0(@NotNull C21645g3 adConfiguration, @NotNull q92 viewSizeInfoStorage, @NotNull p92 viewSizeInfoReporter, @NotNull Executor executor) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(viewSizeInfoStorage, "viewSizeInfoStorage");
        Intrinsics.m151744j(viewSizeInfoReporter, "viewSizeInfoReporter");
        Intrinsics.m151744j(executor, "executor");
        this.f161041a = adConfiguration;
        this.f161042b = viewSizeInfoStorage;
        this.f161043c = viewSizeInfoReporter;
        this.f161044d = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m142818a(xs0 this$0, s92 viewSizeKey, n92 viewSizeInfo) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(viewSizeKey, "$viewSizeKey");
        Intrinsics.m151744j(viewSizeInfo, "$viewSizeInfo");
        this$0.f161042b.m140008a(viewSizeKey, viewSizeInfo);
        this$0.f161043c.m139756a(viewSizeInfo, this$0.f161041a);
    }

    /* JADX INFO: renamed from: a */
    public final void m142820a(@NotNull CustomizableMediaView view, @NotNull String mediaType) {
        Intrinsics.m151744j(view, "mediaView");
        Intrinsics.m151744j(mediaType, "mediaType");
        String strM136556c = this.f161041a.m136556c();
        if (strM136556c != null) {
            int iM136571o = this.f161041a.m136571o();
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(mediaType, "mediaType");
            final n92 n92VarM140279a = r92.m140279a(view, mediaType);
            final s92 s92Var = new s92(iM136571o, strM136556c);
            this.f161044d.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.yw2
                @Override // java.lang.Runnable
                public final void run() {
                    xs0.m142818a(this.f161606b, s92Var, n92VarM140279a);
                }
            });
        }
    }
}
