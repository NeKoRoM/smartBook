package com.yandex.mobile.ads.impl;

import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class cs0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final os0 f151127a = new os0();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cs0$a */
    /* JADX INFO: loaded from: classes12.dex */
    static final class C21428a extends Lambda implements Function1<fz0, Set<? extends ms0>> {
        C21428a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            fz0 nativeAd = (fz0) obj;
            Intrinsics.m151744j(nativeAd, "nativeAd");
            cs0.this.f151127a.getClass();
            return os0.m139533a(nativeAd);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cs0$b */
    /* JADX INFO: loaded from: classes10.dex */
    static final class C21429b extends Lambda implements Function1<ms0, fq0> {

        /* JADX INFO: renamed from: b */
        public static final C21429b f151129b = new C21429b();

        C21429b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ms0 mediaValue = (ms0) obj;
            Intrinsics.m151744j(mediaValue, "mediaValue");
            return mediaValue.m138962b();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Set<fq0> m135059a(@NotNull rz0 nativeAdBlock) {
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        return SequencesKt.m157809Q(SequencesKt.m157817t(SequencesKt.m157796D(SequencesKt.m157821x(CollectionsKt.m151120g0(nativeAdBlock.m140588c().m140599e()), new C21428a()), C21429b.f151129b)));
    }
}
