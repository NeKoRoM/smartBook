package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class an0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C22061me<?>> f150006a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.an0$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C21286a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private List<? extends C22061me<?>> f150007a = CollectionsKt.m151042n();

        @NotNull
        /* JADX INFO: renamed from: a */
        public final an0 m134032a() {
            return new an0(this.f150007a, 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m134033a(@NotNull fn0 link) {
            Intrinsics.m151744j(link, "link");
        }

        /* JADX INFO: renamed from: a */
        public final void m134034a(@NotNull List<? extends C22061me<?>> assets) {
            Intrinsics.m151744j(assets, "assets");
            this.f150007a = assets;
        }
    }

    private an0(List list) {
        this.f150006a = list;
    }

    public /* synthetic */ an0(List list, int i3) {
        this(list);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<C22061me<?>> m134031a() {
        return this.f150006a;
    }
}
