package com.yandex.mobile.ads.impl;

import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final os0 f151843a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e61$a */
    /* JADX INFO: loaded from: classes12.dex */
    static final class C21523a extends Lambda implements Function1<fz0, Set<? extends ms0>> {
        C21523a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            fz0 it = (fz0) obj;
            Intrinsics.m151744j(it, "it");
            e61.this.f151843a.getClass();
            return os0.m139533a(it);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e61$b */
    /* JADX INFO: loaded from: classes9.dex */
    static final class C21524b extends Lambda implements Function1<ms0, u32> {

        /* JADX INFO: renamed from: b */
        public static final C21524b f151845b = new C21524b();

        C21524b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            ms0 it = (ms0) obj;
            Intrinsics.m151744j(it, "it");
            return it.m138963c();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e61$c */
    /* JADX INFO: loaded from: classes13.dex */
    static final class C21525c extends Lambda implements Function1<u32, i42<v51>> {

        /* JADX INFO: renamed from: b */
        public static final C21525c f151846b = new C21525c();

        C21525c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            u32 it = (u32) obj;
            Intrinsics.m151744j(it, "it");
            return it.m141350a();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.e61$d */
    /* JADX INFO: loaded from: classes4.dex */
    static final class C21526d extends Lambda implements Function1<i42<v51>, Pair<? extends String, ? extends String>> {

        /* JADX INFO: renamed from: b */
        public static final C21526d f151847b = new C21526d();

        C21526d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            i42 it = (i42) obj;
            Intrinsics.m151744j(it, "it");
            return TuplesKt.m150704a(((v51) it.m137222d()).getUrl(), it.m137223e());
        }
    }

    public /* synthetic */ e61() {
        this(new os0());
    }

    public e61(@NotNull os0 mediaValuesProvider) {
        Intrinsics.m151744j(mediaValuesProvider, "mediaValuesProvider");
        this.f151843a = mediaValuesProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<Pair<String, String>> m135702a(@NotNull s11 nativeAdResponse) {
        Intrinsics.m151744j(nativeAdResponse, "nativeAdResponse");
        return SequencesKt.m157807O(SequencesKt.m157796D(SequencesKt.m157796D(SequencesKt.m157798F(SequencesKt.m157821x(CollectionsKt.m151120g0(nativeAdResponse.m140599e()), new C21523a()), C21524b.f151845b), C21525c.f151846b), C21526d.f151847b));
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final SortedSet m135703b(@NotNull s11 nativeAdResponse) {
        Intrinsics.m151744j(nativeAdResponse, "nativeAdResponse");
        return SequencesKt.m157791m(SequencesKt.m157796D(SequencesKt.m157796D(SequencesKt.m157798F(SequencesKt.m157821x(CollectionsKt.m151120g0(nativeAdResponse.m140599e()), new f61(this)), g61.f152701b), h61.f153090b), i61.f153486b));
    }
}
