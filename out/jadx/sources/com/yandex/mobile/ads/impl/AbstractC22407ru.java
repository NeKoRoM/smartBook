package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ru */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC22407ru {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f157987a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ru$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class a extends AbstractC22407ru {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f157988b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String unitId) {
            super("Ad Units", 0);
            Intrinsics.m151744j(unitId, "unitId");
            this.f157988b = unitId;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final String m140498b() {
            return this.f157988b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f157988b, ((a) obj).f157988b);
        }

        public final int hashCode() {
            return this.f157988b.hashCode();
        }

        @NotNull
        public final String toString() {
            return "AdUnit(unitId=" + this.f157988b + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ru$b */
    public static final class b extends AbstractC22407ru {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final AbstractC22526tv.g f157989b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull AbstractC22526tv.g adapter) {
            super(adapter.m141211f(), 0);
            Intrinsics.m151744j(adapter, "adapter");
            this.f157989b = adapter;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final AbstractC22526tv.g m140499b() {
            return this.f157989b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f157989b, ((b) obj).f157989b);
        }

        public final int hashCode() {
            return this.f157989b.hashCode();
        }

        @NotNull
        public final String toString() {
            return "AdUnitMediationAdapter(adapter=" + this.f157989b + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ru$c */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class c extends AbstractC22407ru {

        /* JADX INFO: renamed from: b */
        @NotNull
        public static final c f157990b = new c();

        private c() {
            super("Ad Units", 0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ru$d */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class d extends AbstractC22407ru {

        /* JADX INFO: renamed from: b */
        @NotNull
        public static final d f157991b = new d();

        private d() {
            super("Debug Panel", 0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ru$e */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class e extends AbstractC22407ru {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final String f157992b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(@NotNull String network) {
            super(network, 0);
            Intrinsics.m151744j(network, "network");
            this.f157992b = network;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final String m140500b() {
            return this.f157992b;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.m151739e(this.f157992b, ((e) obj).f157992b);
        }

        public final int hashCode() {
            return this.f157992b.hashCode();
        }

        @NotNull
        public final String toString() {
            return "MediationNetwork(network=" + this.f157992b + ")";
        }
    }

    private AbstractC22407ru(String str) {
        this.f157987a = str;
    }

    public /* synthetic */ AbstractC22407ru(String str, int i3) {
        this(str);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m140497a() {
        return this.f157987a;
    }
}
