package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gr */
/* JADX INFO: loaded from: classes6.dex */
public final class C21685gr {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final Bitmap f152899a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f152900b;

    /* JADX INFO: renamed from: c */
    private final int f152901c;

    /* JADX INFO: renamed from: d */
    private final int f152902d;

    public C21685gr(@Nullable Bitmap bitmap, @Nullable String str, int i3, int i4) {
        this.f152899a = bitmap;
        this.f152900b = str;
        this.f152901c = i3;
        this.f152902d = i4;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Bitmap m136789a() {
        return this.f152899a;
    }

    /* JADX INFO: renamed from: b */
    public final int m136790b() {
        return this.f152902d;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m136791c() {
        return this.f152900b;
    }

    /* JADX INFO: renamed from: d */
    public final int m136792d() {
        return this.f152901c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21685gr)) {
            return false;
        }
        C21685gr c21685gr = (C21685gr) obj;
        return Intrinsics.m151739e(this.f152899a, c21685gr.f152899a) && Intrinsics.m151739e(this.f152900b, c21685gr.f152900b) && this.f152901c == c21685gr.f152901c && this.f152902d == c21685gr.f152902d;
    }

    public final int hashCode() {
        Bitmap bitmap = this.f152899a;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        String str = this.f152900b;
        return this.f152902d + jr1.m137827a(this.f152901c, (iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "CoreNativeAdImage(bitmap=" + this.f152899a + ", sizeType=" + this.f152900b + ", width=" + this.f152901c + ", height=" + this.f152902d + ")";
    }
}
