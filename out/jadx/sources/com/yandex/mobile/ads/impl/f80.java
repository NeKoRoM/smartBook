package com.yandex.mobile.ads.impl;

import android.graphics.Typeface;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class f80 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final Typeface f152313a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final Typeface f152314b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final Typeface f152315c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final Typeface f152316d;

    public f80(@Nullable Typeface typeface, @Nullable Typeface typeface2, @Nullable Typeface typeface3, @Nullable Typeface typeface4) {
        this.f152313a = typeface;
        this.f152314b = typeface2;
        this.f152315c = typeface3;
        this.f152316d = typeface4;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Typeface m136110a() {
        return this.f152316d;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Typeface m136111b() {
        return this.f152313a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final Typeface m136112c() {
        return this.f152315c;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final Typeface m136113d() {
        return this.f152314b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f80)) {
            return false;
        }
        f80 f80Var = (f80) obj;
        return Intrinsics.m151739e(this.f152313a, f80Var.f152313a) && Intrinsics.m151739e(this.f152314b, f80Var.f152314b) && Intrinsics.m151739e(this.f152315c, f80Var.f152315c) && Intrinsics.m151739e(this.f152316d, f80Var.f152316d);
    }

    public final int hashCode() {
        Typeface typeface = this.f152313a;
        int iHashCode = (typeface == null ? 0 : typeface.hashCode()) * 31;
        Typeface typeface2 = this.f152314b;
        int iHashCode2 = (iHashCode + (typeface2 == null ? 0 : typeface2.hashCode())) * 31;
        Typeface typeface3 = this.f152315c;
        int iHashCode3 = (iHashCode2 + (typeface3 == null ? 0 : typeface3.hashCode())) * 31;
        Typeface typeface4 = this.f152316d;
        return iHashCode3 + (typeface4 != null ? typeface4.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "FontTypefaceData(light=" + this.f152313a + ", regular=" + this.f152314b + ", medium=" + this.f152315c + ", bold=" + this.f152316d + ")";
    }
}
