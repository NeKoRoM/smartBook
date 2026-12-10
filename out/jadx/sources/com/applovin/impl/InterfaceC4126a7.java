package com.applovin.impl;

import android.os.Looper;

/* JADX INFO: renamed from: com.applovin.impl.a7 */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC4126a7 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4126a7 f52870a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4126a7 f52871b;

    /* JADX INFO: renamed from: com.applovin.impl.a7$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a implements InterfaceC4126a7 {
        a() {
        }

        @Override // com.applovin.impl.InterfaceC4126a7
        /* JADX INFO: renamed from: a */
        public int mo45815a(C4318e9 c4318e9) {
            return c4318e9.f54149p != null ? 1 : 0;
        }

        @Override // com.applovin.impl.InterfaceC4126a7
        /* JADX INFO: renamed from: a */
        public InterfaceC5306y6 mo45816a(Looper looper, InterfaceC5343z6.a aVar, C4318e9 c4318e9) {
            if (c4318e9.f54149p == null) {
                return null;
            }
            return new C5122t7(new InterfaceC5306y6.a(new C5103sp(1), 6001));
        }

        @Override // com.applovin.impl.InterfaceC4126a7
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo45817a() {
            AbstractC4558ks.m49338a(this);
        }

        @Override // com.applovin.impl.InterfaceC4126a7
        /* JADX INFO: renamed from: b */
        public /* synthetic */ b mo45818b(Looper looper, InterfaceC5343z6.a aVar, C4318e9 c4318e9) {
            return AbstractC4558ks.m49339b(this, looper, aVar, c4318e9);
        }

        @Override // com.applovin.impl.InterfaceC4126a7
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo45819b() {
            AbstractC4558ks.m49340c(this);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.a7$b */
    /* JADX INFO: loaded from: classes10.dex */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final b f52872a = new b() { // from class: com.applovin.impl.ls
            @Override // com.applovin.impl.InterfaceC4126a7.b
            /* JADX INFO: renamed from: a */
            public final void mo45820a() {
                AbstractC4733ms.m50183a();
            }
        };

        /* JADX INFO: renamed from: a */
        void mo45820a();
    }

    static {
        a aVar = new a();
        f52870a = aVar;
        f52871b = aVar;
    }

    /* JADX INFO: renamed from: a */
    int mo45815a(C4318e9 c4318e9);

    /* JADX INFO: renamed from: a */
    InterfaceC5306y6 mo45816a(Looper looper, InterfaceC5343z6.a aVar, C4318e9 c4318e9);

    /* JADX INFO: renamed from: a */
    void mo45817a();

    /* JADX INFO: renamed from: b */
    b mo45818b(Looper looper, InterfaceC5343z6.a aVar, C4318e9 c4318e9);

    /* JADX INFO: renamed from: b */
    void mo45819b();
}
