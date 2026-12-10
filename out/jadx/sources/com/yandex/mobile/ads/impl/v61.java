package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class v61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22874z4 f159766a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final cs0 f159767b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final by0 f159768c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v61$a */
    /* JADX INFO: loaded from: classes.dex */
    public interface InterfaceC22608a {
        /* JADX INFO: renamed from: c */
        void mo135690c();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v61$b */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class C22609b implements by0.InterfaceC21376a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22874z4 f159769a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final InterfaceC22608a f159770b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final AtomicInteger f159771c;

        public C22609b(@NotNull C22874z4 adLoadingPhasesManager, @NotNull InterfaceC22608a listener, int i3) {
            Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
            Intrinsics.m151744j(listener, "listener");
            this.f159769a = adLoadingPhasesManager;
            this.f159770b = listener;
            this.f159771c = new AtomicInteger(i3);
        }

        @Override // com.yandex.mobile.ads.impl.by0.InterfaceC21376a
        /* JADX INFO: renamed from: a */
        public final void mo134643a() {
            if (this.f159771c.decrementAndGet() == 0) {
                this.f159769a.m143497a(EnumC22809y4.f161269p);
                this.f159770b.mo135690c();
            }
        }
    }

    public v61(@NotNull C22874z4 adLoadingPhasesManager) {
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        this.f159766a = adLoadingPhasesManager;
        this.f159767b = new cs0();
        this.f159768c = new by0();
    }

    /* JADX INFO: renamed from: a */
    public final void m141917a(@NotNull Context context, @NotNull rz0 nativeAdBlock, @NotNull InterfaceC22608a listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(listener, "listener");
        Set<fq0> setM135059a = this.f159767b.m135059a(nativeAdBlock);
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(context);
        int iM141564z = un1VarM142488a != null ? un1VarM142488a.m141564z() : 0;
        if (!C21850j9.m137714a(context) || iM141564z == 0 || setM135059a.isEmpty()) {
            ((e41.C21520b) listener).mo135690c();
            return;
        }
        C22609b c22609b = new C22609b(this.f159766a, listener, setM135059a.size());
        C22874z4 c22874z4 = this.f159766a;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161269p;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        Iterator<fq0> it = setM135059a.iterator();
        while (it.hasNext()) {
            this.f159768c.m134642a(context, it.next(), c22609b);
        }
    }
}
