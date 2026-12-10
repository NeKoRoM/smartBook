package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d42 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<b40> f151292a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<ez1> f151293b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.d42$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class C21451a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private List<b40> f151294a = CollectionsKt.m151042n();

        /* JADX INFO: renamed from: b */
        @NotNull
        private List<ez1> f151295b = CollectionsKt.m151042n();

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21451a m135228a(@NotNull List<b40> extensions) {
            Intrinsics.m151744j(extensions, "extensions");
            this.f151294a = extensions;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final d42 m135229a() {
            return new d42(this.f151294a, this.f151295b, 0);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C21451a m135230b(@NotNull List<ez1> trackingEvents) {
            Intrinsics.m151744j(trackingEvents, "trackingEvents");
            this.f151295b = trackingEvents;
            return this;
        }
    }

    private d42(List<b40> list, List<ez1> list2) {
        this.f151292a = list;
        this.f151293b = list2;
    }

    public /* synthetic */ d42(List list, List list2, int i3) {
        this(list, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<b40> m135226a() {
        return this.f151292a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<ez1> m135227b() {
        return this.f151293b;
    }
}
