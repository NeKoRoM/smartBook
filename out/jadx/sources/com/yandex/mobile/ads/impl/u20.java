package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public interface u20 extends gc1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u20$a */
    public interface InterfaceC22536a {
        /* JADX INFO: renamed from: a */
        void mo141328a();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.u20$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C22537b {

        /* JADX INFO: renamed from: a */
        final Context f159083a;

        /* JADX INFO: renamed from: b */
        vw1 f159084b;

        /* JADX INFO: renamed from: c */
        qw1<qi1> f159085c;

        /* JADX INFO: renamed from: d */
        qw1<ds0.InterfaceC21497a> f159086d;

        /* JADX INFO: renamed from: e */
        qw1<yy1> f159087e;

        /* JADX INFO: renamed from: f */
        qw1<mn0> f159088f;

        /* JADX INFO: renamed from: g */
        qw1<InterfaceC22835yg> f159089g;

        /* JADX INFO: renamed from: h */
        ea0<InterfaceC22899zm, InterfaceC22431sb> f159090h;

        /* JADX INFO: renamed from: i */
        Looper f159091i;

        /* JADX INFO: renamed from: j */
        C22443sf f159092j;

        /* JADX INFO: renamed from: k */
        int f159093k;

        /* JADX INFO: renamed from: l */
        boolean f159094l;

        /* JADX INFO: renamed from: m */
        mq1 f159095m;

        /* JADX INFO: renamed from: n */
        C21755hx f159096n;

        /* JADX INFO: renamed from: o */
        long f159097o;

        /* JADX INFO: renamed from: p */
        long f159098p;

        /* JADX INFO: renamed from: q */
        boolean f159099q;

        /* JADX INFO: renamed from: r */
        boolean f159100r;

        public C22537b(final Context context) {
            this(context, new qw1() { // from class: com.yandex.mobile.ads.impl.du2
                @Override // com.yandex.mobile.ads.impl.qw1
                public final Object get() {
                    return u20.C22537b.m141329a(context);
                }
            }, new qw1() { // from class: com.yandex.mobile.ads.impl.eu2
                @Override // com.yandex.mobile.ads.impl.qw1
                public final Object get() {
                    return u20.C22537b.m141330b(context);
                }
            });
        }

        private C22537b(final Context context, qw1<qi1> qw1Var, qw1<ds0.InterfaceC21497a> qw1Var2) {
            this(context, qw1Var, qw1Var2, new qw1() { // from class: com.yandex.mobile.ads.impl.fu2
                @Override // com.yandex.mobile.ads.impl.qw1
                public final Object get() {
                    return u20.C22537b.m141331c(context);
                }
            }, new qw1() { // from class: com.yandex.mobile.ads.impl.gu2
                @Override // com.yandex.mobile.ads.impl.qw1
                public final Object get() {
                    return new C21818ix();
                }
            }, new qw1() { // from class: com.yandex.mobile.ads.impl.hu2
                @Override // com.yandex.mobile.ads.impl.qw1
                public final Object get() {
                    return C22527tw.m141233a(context);
                }
            }, new ea0() { // from class: com.yandex.mobile.ads.impl.iu2
                @Override // com.yandex.mobile.ads.impl.ea0
                public final Object apply(Object obj) {
                    return new C22212ow((InterfaceC22899zm) obj);
                }
            });
        }

        private C22537b(Context context, qw1<qi1> qw1Var, qw1<ds0.InterfaceC21497a> qw1Var2, qw1<yy1> qw1Var3, qw1<mn0> qw1Var4, qw1<InterfaceC22835yg> qw1Var5, ea0<InterfaceC22899zm, InterfaceC22431sb> ea0Var) {
            this.f159083a = context;
            this.f159085c = qw1Var;
            this.f159086d = qw1Var2;
            this.f159087e = qw1Var3;
            this.f159088f = qw1Var4;
            this.f159089g = qw1Var5;
            this.f159090h = ea0Var;
            this.f159091i = u12.m141317c();
            this.f159092j = C22443sf.f158333h;
            this.f159093k = 1;
            this.f159094l = true;
            this.f159095m = mq1.f155620c;
            this.f159096n = new C21755hx.a().m137105a();
            this.f159084b = InterfaceC22899zm.f161956a;
            this.f159097o = 500L;
            this.f159098p = 2000L;
            this.f159099q = true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ qi1 m141329a(Context context) {
            return new C22411rx(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static ds0.InterfaceC21497a m141330b(Context context) {
            return new C22096mx(new C22861yw.a(context, new C21572ex.a()), new C21505dx());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static yy1 m141331c(Context context) {
            return new C22863yx(context, C22863yx.c.m143392a(context), new C22547u9.b(0));
        }

        /* JADX INFO: renamed from: a */
        public final u20 m141337a() {
            if (this.f159100r) {
                throw new IllegalStateException();
            }
            this.f159100r = true;
            return new y20(this);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo141327a(zf1 zf1Var);
}
