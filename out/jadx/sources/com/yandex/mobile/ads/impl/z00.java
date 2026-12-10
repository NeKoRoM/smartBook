package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class z00 implements InterfaceC22191oj<Drawable> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final xm1 f161737a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22375rj f161738b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.z00$a */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class C22869a {

        /* JADX INFO: renamed from: a */
        private final int f161739a;

        /* JADX INFO: renamed from: b */
        private final int f161740b;

        /* JADX INFO: renamed from: c */
        private final int f161741c;

        /* JADX INFO: renamed from: d */
        private final int f161742d;

        /* JADX INFO: renamed from: e */
        private final int f161743e;

        public /* synthetic */ C22869a(int i3) {
            this(i3, Color.alpha(i3), Color.red(i3), Color.green(i3), Color.blue(i3));
        }

        public C22869a(int i3, int i4, int i5, int i6, int i7) {
            this.f161739a = i3;
            this.f161740b = i4;
            this.f161741c = i5;
            this.f161742d = i6;
            this.f161743e = i7;
        }

        /* JADX INFO: renamed from: a */
        public final int m143478a() {
            return this.f161740b;
        }

        /* JADX INFO: renamed from: b */
        public final int m143479b() {
            return this.f161743e;
        }

        /* JADX INFO: renamed from: c */
        public final int m143480c() {
            return this.f161742d;
        }

        /* JADX INFO: renamed from: d */
        public final int m143481d() {
            return this.f161741c;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C22869a)) {
                return false;
            }
            C22869a c22869a = (C22869a) obj;
            return this.f161739a == c22869a.f161739a && this.f161740b == c22869a.f161740b && this.f161741c == c22869a.f161741c && this.f161742d == c22869a.f161742d && this.f161743e == c22869a.f161743e;
        }

        public final int hashCode() {
            return this.f161743e + jr1.m137827a(this.f161742d, jr1.m137827a(this.f161741c, jr1.m137827a(this.f161740b, this.f161739a * 31, 31), 31), 31);
        }

        @NotNull
        public final String toString() {
            return "BitmapPixel(color=" + this.f161739a + ", alpha=" + this.f161740b + ", red=" + this.f161741c + ", green=" + this.f161742d + ", blue=" + this.f161743e + ")";
        }
    }

    public z00(@NotNull xm1 scaledDrawableBitmapProvider, @NotNull C22375rj bitmapProvider) {
        Intrinsics.m151744j(scaledDrawableBitmapProvider, "scaledDrawableBitmapProvider");
        Intrinsics.m151744j(bitmapProvider, "bitmapProvider");
        this.f161737a = scaledDrawableBitmapProvider;
        this.f161738b = bitmapProvider;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    @Override // com.yandex.mobile.ads.impl.InterfaceC22191oj
    /* JADX INFO: renamed from: a */
    public final boolean mo139475a(@NotNull Drawable drawable, @NotNull Bitmap src) {
        Bitmap src2;
        Intrinsics.m151744j(drawable, "drawable");
        Intrinsics.m151744j(src, "bitmap");
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                src2 = bitmapDrawable.getBitmap();
                Intrinsics.m151743i(src2, "getBitmap(...)");
            } else {
                src2 = this.f161737a.m142799a(drawable);
            }
        } else {
            src2 = this.f161737a.m142799a(drawable);
        }
        this.f161738b.getClass();
        Intrinsics.m151744j(src2, "src");
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(src2, 1, 1, true);
        Intrinsics.m151743i(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        this.f161738b.getClass();
        Intrinsics.m151744j(src, "src");
        Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(src, 1, 1, true);
        Intrinsics.m151743i(bitmapCreateScaledBitmap2, "createScaledBitmap(...)");
        C22869a c22869a = new C22869a(bitmapCreateScaledBitmap.getPixel(0, 0));
        C22869a c22869a2 = new C22869a(bitmapCreateScaledBitmap2.getPixel(0, 0));
        return Math.abs(c22869a.m143478a() - c22869a2.m143478a()) <= 20 && Math.abs(c22869a.m143481d() - c22869a2.m143481d()) <= 20 && Math.abs(c22869a.m143480c() - c22869a2.m143480c()) <= 20 && Math.abs(c22869a.m143479b() - c22869a2.m143479b()) <= 20;
    }
}
