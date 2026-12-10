package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.I2 */
/* JADX INFO: loaded from: classes8.dex */
public class C20046I2 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceC20393W0 f145347a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C21143y f145348b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20950qm<C20983s1> f145349c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C21143y.b f145350d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C21143y.b f145351e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final C21170z f145352f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final C21116x f145353g;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.I2$a */
    /* JADX INFO: loaded from: classes14.dex */
    class a implements C21143y.b {

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.I2$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes8.dex */
        class C28379a implements InterfaceC20444Y1<C20983s1> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Activity f145355a;

            C28379a(Activity activity) {
                this.f145355a = activity;
            }

            @Override // com.yandex.metrica.impl.p356ob.InterfaceC20444Y1
            /* JADX INFO: renamed from: b */
            public void mo130120b(@NonNull C20983s1 c20983s1) {
                C20046I2.m130450a(C20046I2.this, this.f145355a, c20983s1);
            }
        }

        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.C21143y.b
        @MainThread
        /* JADX INFO: renamed from: a */
        public void mo130118a(@NonNull Activity activity, @NonNull C21143y.a aVar) {
            C20046I2.this.f145349c.m132828a((InterfaceC20444Y1) new C28379a(activity));
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.I2$b */
    /* JADX INFO: loaded from: classes13.dex */
    class b implements C21143y.b {

        /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.I2$b$a */
        /* JADX INFO: loaded from: classes6.dex */
        class a implements InterfaceC20444Y1<C20983s1> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Activity f145358a;

            a(Activity activity) {
                this.f145358a = activity;
            }

            @Override // com.yandex.metrica.impl.p356ob.InterfaceC20444Y1
            /* JADX INFO: renamed from: b */
            public void mo130120b(@NonNull C20983s1 c20983s1) {
                C20046I2.m130451b(C20046I2.this, this.f145358a, c20983s1);
            }
        }

        b() {
        }

        @Override // com.yandex.metrica.impl.p356ob.C21143y.b
        @MainThread
        /* JADX INFO: renamed from: a */
        public void mo130118a(@NonNull Activity activity, @NonNull C21143y.a aVar) {
            C20046I2.this.f145349c.m132828a((InterfaceC20444Y1) new a(activity));
        }
    }

    @VisibleForTesting
    C20046I2(@NonNull InterfaceC20393W0 interfaceC20393W0, @NonNull C21143y c21143y, @NonNull C21116x c21116x, @NonNull C20950qm<C20983s1> c20950qm, @NonNull C21170z c21170z) {
        this.f145348b = c21143y;
        this.f145347a = interfaceC20393W0;
        this.f145353g = c21116x;
        this.f145349c = c20950qm;
        this.f145352f = c21170z;
        this.f145350d = new a();
        this.f145351e = new b();
    }

    public C20046I2(@NonNull C21143y c21143y, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C21116x c21116x) {
        this(C20211Oh.m130885a(), c21143y, c21116x, new C20950qm(interfaceExecutorC21005sn), new C21170z());
    }

    /* JADX INFO: renamed from: a */
    static void m130450a(C20046I2 c20046i2, Activity activity, InterfaceC20343U0 interfaceC20343U0) {
        if (c20046i2.f145352f.m133512a(activity, C21170z.a.RESUMED)) {
            ((C20983s1) interfaceC20343U0).mo130657a(activity);
        }
    }

    /* JADX INFO: renamed from: b */
    static void m130451b(C20046I2 c20046i2, Activity activity, InterfaceC20343U0 interfaceC20343U0) {
        if (c20046i2.f145352f.m133512a(activity, C21170z.a.PAUSED)) {
            ((C20983s1) interfaceC20343U0).mo130666b(activity);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C21143y.c m130452a(boolean z2) {
        this.f145348b.m133402a(this.f145350d, C21143y.a.RESUMED);
        this.f145348b.m133402a(this.f145351e, C21143y.a.PAUSED);
        C21143y.c cVarM133399a = this.f145348b.m133399a();
        if (cVarM133399a == C21143y.c.WATCHING) {
            this.f145347a.reportEvent(z2 ? "session_auto_tracking_listener_registered_auto" : "session_auto_tracking_listener_registered_manual");
        }
        return cVarM133399a;
    }

    /* JADX INFO: renamed from: a */
    public void m130453a(@Nullable Activity activity, @NonNull InterfaceC20343U0 interfaceC20343U0) {
        if (activity != null) {
            this.f145353g.m133353a(activity);
        }
        if (this.f145352f.m133512a(activity, C21170z.a.PAUSED)) {
            interfaceC20343U0.mo130666b(activity);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m130454a(@NonNull C20983s1 c20983s1) {
        this.f145349c.m132829a(c20983s1);
    }

    /* JADX INFO: renamed from: b */
    public void m130455b(@Nullable Activity activity, @NonNull InterfaceC20343U0 interfaceC20343U0) {
        if (activity != null) {
            this.f145353g.m133353a(activity);
        }
        if (this.f145352f.m133512a(activity, C21170z.a.RESUMED)) {
            interfaceC20343U0.mo130657a(activity);
        }
    }
}
