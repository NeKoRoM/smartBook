package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class wg1 implements h52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final n82 f160529a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<C22694a> f160530b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wg1$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class C22694a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final n82.EnumC22114a f160531a;

        /* JADX INFO: renamed from: b */
        private final float f160532b;

        public C22694a(@NotNull n82.EnumC22114a trackerQuartile, float f3) {
            Intrinsics.m151744j(trackerQuartile, "trackerQuartile");
            this.f160531a = trackerQuartile;
            this.f160532b = f3;
        }

        /* JADX INFO: renamed from: a */
        public final float m142432a() {
            return this.f160532b;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final n82.EnumC22114a m142433b() {
            return this.f160531a;
        }
    }

    public wg1(@NotNull o82 videoTracker) {
        Intrinsics.m151744j(videoTracker, "videoTracker");
        this.f160529a = videoTracker;
        this.f160530b = CollectionsKt.m151048t(new C22694a(n82.EnumC22114a.f155834b, 0.25f), new C22694a(n82.EnumC22114a.f155835c, 0.5f), new C22694a(n82.EnumC22114a.f155836d, 0.75f));
    }

    @Override // com.yandex.mobile.ads.impl.h52
    /* JADX INFO: renamed from: a */
    public final void mo134281a(long j3, long j4) {
        if (j3 != 0) {
            Iterator<C22694a> it = this.f160530b.iterator();
            while (it.hasNext()) {
                C22694a next = it.next();
                if (next.m142432a() * j3 <= j4) {
                    this.f160529a.mo137447a(next.m142433b());
                    it.remove();
                }
            }
        }
    }
}
