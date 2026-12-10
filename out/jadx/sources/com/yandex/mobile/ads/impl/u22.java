package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class u22 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21764i2 f159101a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Map<String, String> f159102b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u22$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C22539a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C21764i2 f159103a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private Map<String, String> f159104b;

        public C22539a(@NotNull C21764i2 adBreak) {
            Intrinsics.m151744j(adBreak, "adBreak");
            this.f159103a = adBreak;
            e62.m135706a(adBreak);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21764i2 m141340a() {
            return this.f159103a;
        }

        @Nullable
        /* JADX INFO: renamed from: b */
        public final Map<String, String> m141341b() {
            return this.f159104b;
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C22539a m141342c() {
            this.f159104b = null;
            return this;
        }
    }

    private u22(C22539a c22539a) {
        this.f159101a = c22539a.m141340a();
        this.f159102b = c22539a.m141341b();
    }

    public /* synthetic */ u22(C22539a c22539a, int i3) {
        this(c22539a);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21764i2 m141338a() {
        return this.f159101a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Map<String, String> m141339b() {
        return this.f159102b;
    }
}
