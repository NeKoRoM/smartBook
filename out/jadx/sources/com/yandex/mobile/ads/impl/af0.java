package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class af0 {

    /* JADX INFO: renamed from: a */
    private final float f149926a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.af0$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C21269a extends af0 {
        public C21269a(float f3) {
            super(f3);
        }

        @Override // com.yandex.mobile.ads.impl.af0
        /* JADX INFO: renamed from: a */
        protected final float mo133936a(float f3) {
            return RangesKt.m151902c(f3, 10.0f);
        }

        @Override // com.yandex.mobile.ads.impl.af0
        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21272d mo133937a(@NotNull Context context, int i3, int i4, int i5) {
            Intrinsics.m151744j(context, "context");
            int iH = RangesKt.m151907h(w92.m142364a(context, m133935a()), i3);
            return new C21272d(iH, MathKt.m151831d(i5 * (iH / i4)));
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.af0$b */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C21270b extends af0 {
        public C21270b(float f3) {
            super(f3);
        }

        @Override // com.yandex.mobile.ads.impl.af0
        /* JADX INFO: renamed from: a */
        protected final float mo133936a(float f3) {
            return RangesKt.m151911l(f3, 0.01f, 1.0f);
        }

        @Override // com.yandex.mobile.ads.impl.af0
        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21272d mo133937a(@NotNull Context context, int i3, int i4, int i5) {
            Intrinsics.m151744j(context, "context");
            int iD = MathKt.m151831d(i3 * m133935a());
            return new C21272d(iD, MathKt.m151831d(i5 * (iD / i4)));
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.af0$c */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C21271c extends af0 {
        public C21271c(float f3) {
            super(f3);
        }

        @Override // com.yandex.mobile.ads.impl.af0
        /* JADX INFO: renamed from: a */
        protected final float mo133936a(float f3) {
            return RangesKt.m151911l(f3, 0.01f, 1.0f);
        }

        @Override // com.yandex.mobile.ads.impl.af0
        @NotNull
        /* JADX INFO: renamed from: a */
        public final C21272d mo133937a(@NotNull Context context, int i3, int i4, int i5) {
            Intrinsics.m151744j(context, "context");
            int iM142364a = w92.m142364a(context, IronSourceConstants.USING_CACHE_FOR_INIT_EVENT);
            int iD = MathKt.m151831d(i3 * m133935a());
            if (i4 > iD) {
                i5 = MathKt.m151831d(i5 / (i4 / iD));
                i4 = iD;
            }
            if (i5 > iM142364a) {
                i4 = MathKt.m151831d(i4 / (i5 / iM142364a));
            } else {
                iM142364a = i5;
            }
            return new C21272d(i4, iM142364a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.af0$d */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C21272d {

        /* JADX INFO: renamed from: a */
        private final int f149927a;

        /* JADX INFO: renamed from: b */
        private final int f149928b;

        public C21272d(int i3, int i4) {
            this.f149927a = i3;
            this.f149928b = i4;
        }

        /* JADX INFO: renamed from: a */
        public final int m133938a() {
            return this.f149928b;
        }

        /* JADX INFO: renamed from: b */
        public final int m133939b() {
            return this.f149927a;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C21272d)) {
                return false;
            }
            C21272d c21272d = (C21272d) obj;
            return this.f149927a == c21272d.f149927a && this.f149928b == c21272d.f149928b;
        }

        public final int hashCode() {
            return this.f149928b + (this.f149927a * 31);
        }

        @NotNull
        public final String toString() {
            return "Size(width=" + this.f149927a + ", height=" + this.f149928b + ")";
        }
    }

    public af0(float f3) {
        this.f149926a = mo133936a(f3);
    }

    /* JADX INFO: renamed from: a */
    protected final float m133935a() {
        return this.f149926a;
    }

    /* JADX INFO: renamed from: a */
    protected abstract float mo133936a(float f3);

    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract C21272d mo133937a(@NotNull Context context, int i3, int i4, int i5);
}
