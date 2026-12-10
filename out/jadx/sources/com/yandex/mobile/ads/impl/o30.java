package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes9.dex */
public interface o30 extends vy1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o30$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C22160a {

        /* JADX INFO: renamed from: a */
        public final ry1 f156154a;

        /* JADX INFO: renamed from: b */
        public final int[] f156155b;

        /* JADX INFO: renamed from: c */
        public final int f156156c;

        public C22160a(int i3, ry1 ry1Var, int[] iArr) {
            if (iArr.length == 0) {
                oo0.m139502a("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f156154a = ry1Var;
            this.f156155b = iArr;
            this.f156156c = i3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.o30$b */
    /* JADX INFO: loaded from: classes3.dex */
    public interface InterfaceC22161b {
    }

    /* JADX INFO: renamed from: a */
    void mo139342a(float f3);

    /* JADX INFO: renamed from: a */
    void mo139343a(boolean z2);

    /* JADX INFO: renamed from: c */
    void mo139344c();

    /* JADX INFO: renamed from: d */
    void mo139345d();

    /* JADX INFO: renamed from: e */
    k80 mo139346e();

    /* JADX INFO: renamed from: f */
    void mo139347f();

    /* JADX INFO: renamed from: g */
    void mo139348g();
}
