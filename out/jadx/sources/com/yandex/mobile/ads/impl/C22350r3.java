package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C22350r3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final uj1 f157543a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final WeakReference<AbstractC21342bi<?>> f157544b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r3$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static C22224p3 m140228a(@Nullable C21645g3 c21645g3, @NotNull EnumC22288q3 adFetchStatus) {
            Intrinsics.m151744j(adFetchStatus, "adFetchStatus");
            switch (adFetchStatus.ordinal()) {
                case 0:
                case 5:
                    int i3 = C22485t6.f158671y;
                    return C22485t6.m140992a(c21645g3 != null ? c21645g3.m136556c() : null);
                case 1:
                    return C22485t6.m141001i();
                case 2:
                    return C22485t6.m141007o();
                case 3:
                    return C22485t6.m141000h();
                case 4:
                    return C22485t6.m141012t();
                case 6:
                    return C22485t6.m140998f();
                case 7:
                    return C22485t6.m141011s();
                case 8:
                    return C22485t6.m141006n();
                case 9:
                    return C22485t6.m141013u();
                case 10:
                    return C22485t6.m140989a();
                case 11:
                    return C22485t6.m140995c();
                case 12:
                    return C22485t6.m141008p();
                case 13:
                    return C22485t6.m141004l();
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    public C22350r3(@NotNull AbstractC21342bi<?> loadController, @NotNull uj1 requestManager, @NotNull WeakReference<AbstractC21342bi<?>> loadControllerRef) {
        Intrinsics.m151744j(loadController, "loadController");
        Intrinsics.m151744j(requestManager, "requestManager");
        Intrinsics.m151744j(loadControllerRef, "loadControllerRef");
        this.f157543a = requestManager;
        this.f157544b = loadControllerRef;
    }

    /* JADX INFO: renamed from: a */
    public final void m140225a() {
        AbstractC21342bi<?> abstractC21342bi = this.f157544b.get();
        if (abstractC21342bi != null) {
            uj1 uj1Var = this.f157543a;
            Context contextM134474j = abstractC21342bi.m134474j();
            String strM137711a = C21850j9.m137711a(abstractC21342bi);
            uj1Var.getClass();
            uj1.m141443a(contextM134474j, strM137711a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m140226a(@NotNull AbstractC22839yh<?> request) {
        Intrinsics.m151744j(request, "request");
        AbstractC21342bi<?> abstractC21342bi = this.f157544b.get();
        if (abstractC21342bi != null) {
            uj1 uj1Var = this.f157543a;
            Context context = abstractC21342bi.m134474j();
            synchronized (uj1Var) {
                Intrinsics.m151744j(context, "context");
                Intrinsics.m151744j(request, "request");
                n71.m139058a(context).m142443a(request);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m140227b() {
        m140225a();
        this.f157544b.clear();
    }
}
