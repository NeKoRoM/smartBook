package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes6.dex */
final class ag1 {

    /* JADX INFO: renamed from: a */
    public final C21275a f149935a;

    /* JADX INFO: renamed from: b */
    public final C21275a f149936b;

    /* JADX INFO: renamed from: c */
    public final int f149937c;

    /* JADX INFO: renamed from: d */
    public final boolean f149938d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ag1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C21275a {

        /* JADX INFO: renamed from: a */
        private final C21276b[] f149939a;

        public C21275a(C21276b... c21276bArr) {
            this.f149939a = c21276bArr;
        }

        /* JADX INFO: renamed from: a */
        public final C21276b m133950a() {
            return this.f149939a[0];
        }

        /* JADX INFO: renamed from: b */
        public final int m133951b() {
            return this.f149939a.length;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ag1$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C21276b {

        /* JADX INFO: renamed from: a */
        public final int f149940a;

        /* JADX INFO: renamed from: b */
        public final int f149941b;

        /* JADX INFO: renamed from: c */
        public final float[] f149942c;

        /* JADX INFO: renamed from: d */
        public final float[] f149943d;

        public C21276b(int i3, float[] fArr, float[] fArr2, int i4) {
            this.f149940a = i3;
            C21988le.m138531a(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.f149942c = fArr;
            this.f149943d = fArr2;
            this.f149941b = i4;
        }

        /* JADX INFO: renamed from: a */
        public final int m133952a() {
            return this.f149942c.length / 3;
        }
    }

    public ag1(C21275a c21275a, C21275a c21275a2, int i3) {
        this.f149935a = c21275a;
        this.f149936b = c21275a2;
        this.f149937c = i3;
        this.f149938d = c21275a == c21275a2;
    }
}
