package com.yandex.metrica.impl.p356ob;

import com.yandex.metrica.EnumC19811e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w2 */
/* JADX INFO: loaded from: classes13.dex */
public final class C21092w2 {

    /* JADX INFO: renamed from: a */
    private final int f149109a;

    /* JADX INFO: renamed from: b */
    private final int f149110b;

    /* JADX INFO: renamed from: c */
    private final int f149111c;

    /* JADX INFO: renamed from: d */
    private final float f149112d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final EnumC19811e f149113e;

    public C21092w2(int i3, int i4, int i5, float f3, @Nullable EnumC19811e enumC19811e) {
        this.f149109a = i3;
        this.f149110b = i4;
        this.f149111c = i5;
        this.f149112d = f3;
        this.f149113e = enumC19811e;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final EnumC19811e m133305a() {
        return this.f149113e;
    }

    /* JADX INFO: renamed from: b */
    public final int m133306b() {
        return this.f149111c;
    }

    /* JADX INFO: renamed from: c */
    public final int m133307c() {
        return this.f149110b;
    }

    /* JADX INFO: renamed from: d */
    public final float m133308d() {
        return this.f149112d;
    }

    /* JADX INFO: renamed from: e */
    public final int m133309e() {
        return this.f149109a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21092w2)) {
            return false;
        }
        C21092w2 c21092w2 = (C21092w2) obj;
        return this.f149109a == c21092w2.f149109a && this.f149110b == c21092w2.f149110b && this.f149111c == c21092w2.f149111c && Float.compare(this.f149112d, c21092w2.f149112d) == 0 && Intrinsics.m151739e(this.f149113e, c21092w2.f149113e);
    }

    public int hashCode() {
        int iFloatToIntBits = ((((((this.f149109a * 31) + this.f149110b) * 31) + this.f149111c) * 31) + Float.floatToIntBits(this.f149112d)) * 31;
        EnumC19811e enumC19811e = this.f149113e;
        return iFloatToIntBits + (enumC19811e != null ? enumC19811e.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ScreenInfo(width=" + this.f149109a + ", height=" + this.f149110b + ", dpi=" + this.f149111c + ", scaleFactor=" + this.f149112d + ", deviceType=" + this.f149113e + ")";
    }
}
