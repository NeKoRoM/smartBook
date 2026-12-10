package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public abstract class j60 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j60$a */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class C21841a extends j60 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C22224p3 f154072a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21841a(@NotNull C22224p3 adFetchRequestError) {
            super(0);
            Intrinsics.m151744j(adFetchRequestError, "adFetchRequestError");
            this.f154072a = adFetchRequestError;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C22224p3 m137685a() {
            return this.f154072a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C21841a) && Intrinsics.m151739e(this.f154072a, ((C21841a) obj).f154072a);
        }

        public final int hashCode() {
            return this.f154072a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Failed(adFetchRequestError=" + this.f154072a + ")";
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j60$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C21842b extends j60 {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C21842b f154073a = new C21842b();

        private C21842b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j60$c */
    public static final class C21843c extends j60 {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C21843c f154074a = new C21843c();

        private C21843c() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.j60$d */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C21844d extends j60 {

        /* JADX INFO: renamed from: a */
        @NotNull
        public static final C21844d f154075a = new C21844d();

        private C21844d() {
            super(0);
        }
    }

    private j60() {
    }

    public /* synthetic */ j60(int i3) {
        this();
    }
}
