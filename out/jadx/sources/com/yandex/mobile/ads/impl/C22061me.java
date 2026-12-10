package com.yandex.mobile.ads.impl;

import androidx.compose.animation.AbstractC0536a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.me */
/* JADX INFO: loaded from: classes3.dex */
public final class C22061me<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f155465a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f155466b;

    /* JADX INFO: renamed from: c */
    private final T f155467c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final fn0 f155468d;

    /* JADX INFO: renamed from: e */
    private final boolean f155469e;

    /* JADX INFO: renamed from: f */
    private final boolean f155470f;

    public C22061me(@NotNull String name, @NotNull String type, T t2, @Nullable fn0 fn0Var, boolean z2, boolean z3) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(type, "type");
        this.f155465a = name;
        this.f155466b = type;
        this.f155467c = t2;
        this.f155468d = fn0Var;
        this.f155469e = z2;
        this.f155470f = z3;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final fn0 m138844a() {
        return this.f155468d;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m138845b() {
        return this.f155465a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m138846c() {
        return this.f155466b;
    }

    /* JADX INFO: renamed from: d */
    public final T m138847d() {
        return this.f155467c;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m138848e() {
        return this.f155469e;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22061me)) {
            return false;
        }
        C22061me c22061me = (C22061me) obj;
        return Intrinsics.m151739e(this.f155465a, c22061me.f155465a) && Intrinsics.m151739e(this.f155466b, c22061me.f155466b) && Intrinsics.m151739e(this.f155467c, c22061me.f155467c) && Intrinsics.m151739e(this.f155468d, c22061me.f155468d) && this.f155469e == c22061me.f155469e && this.f155470f == c22061me.f155470f;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m138849f() {
        return this.f155470f;
    }

    public final int hashCode() {
        int iM139341a = C22159o3.m139341a(this.f155466b, this.f155465a.hashCode() * 31, 31);
        T t2 = this.f155467c;
        int iHashCode = (iM139341a + (t2 == null ? 0 : t2.hashCode())) * 31;
        fn0 fn0Var = this.f155468d;
        return AbstractC0536a.m3176a(this.f155470f) + C22357r6.m140254a(this.f155469e, (iHashCode + (fn0Var != null ? fn0Var.hashCode() : 0)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "Asset(name=" + this.f155465a + ", type=" + this.f155466b + ", value=" + this.f155467c + ", link=" + this.f155468d + ", isClickable=" + this.f155469e + ", isRequired=" + this.f155470f + ")";
    }
}
