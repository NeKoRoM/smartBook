package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.IMetricaService;
import com.yandex.metrica.rtm.wrapper.InterfaceC21215k;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2 */
/* JADX INFO: loaded from: classes6.dex */
public class C20876o2 implements C21118x1.c, InterfaceC21215k {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20468Z0 f148296a;

    /* JADX INFO: renamed from: b */
    private final C21118x1 f148297b;

    /* JADX INFO: renamed from: c */
    private final Object f148298c;

    /* JADX INFO: renamed from: d */
    private final InterfaceExecutorC21005sn f148299d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C20374V6 f148300e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a extends g {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C20346U3 f148301b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C20346U3 c20346u3) {
            super(C20876o2.this, null);
            this.f148301b = c20346u3;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20876o2.g
        /* JADX INFO: renamed from: a */
        void mo132701a(@NonNull IMetricaService iMetricaService) throws RemoteException {
            InterfaceC20468Z0 interfaceC20468Z0 = C20876o2.this.f148296a;
            C20346U3 c20346u3 = this.f148301b;
            ((C20849n2) interfaceC20468Z0).getClass();
            Bundle bundle = new Bundle();
            synchronized (c20346u3) {
                bundle.putParcelable("PROCESS_CFG_OBJ", c20346u3);
            }
            iMetricaService.mo129869b(bundle);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$b */
    class b extends g {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C20346U3 f148303b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C20346U3 c20346u3) {
            super(C20876o2.this, null);
            this.f148303b = c20346u3;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20876o2.g
        /* JADX INFO: renamed from: a */
        void mo132701a(@NonNull IMetricaService iMetricaService) throws RemoteException {
            InterfaceC20468Z0 interfaceC20468Z0 = C20876o2.this.f148296a;
            C20346U3 c20346u3 = this.f148303b;
            ((C20849n2) interfaceC20468Z0).getClass();
            Bundle bundle = new Bundle();
            synchronized (c20346u3) {
                bundle.putParcelable("PROCESS_CFG_OBJ", c20346u3);
            }
            iMetricaService.mo129868a(bundle);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$c */
    /* JADX INFO: loaded from: classes13.dex */
    @VisibleForTesting
    class c extends d {

        /* JADX INFO: renamed from: d */
        private boolean f148305d;

        /* JADX INFO: renamed from: e */
        private final C19941Dm f148306e;

        @VisibleForTesting
        c(@NonNull f fVar, C19941Dm c19941Dm) {
            super(fVar);
            this.f148305d = false;
            this.f148306e = c19941Dm;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20876o2.g
        /* JADX INFO: renamed from: a */
        public synchronized Void call() {
            if (this.f148305d) {
                return null;
            }
            this.f148305d = true;
            C19941Dm c19941Dm = this.f148306e;
            c19941Dm.getClass();
            try {
                if (!TextUtils.isEmpty(c19941Dm.m130190b())) {
                    if (c19941Dm.m130190b().endsWith(StringUtils.PROCESS_POSTFIX_DELIMITER + "Metrica")) {
                        m132704a(this.f148308b);
                        return null;
                    }
                }
            } catch (Throwable unused) {
            }
            C20876o2.this.f148297b.m133367g();
            return super.call();
        }

        /* JADX INFO: renamed from: a */
        void m132704a(@NonNull f fVar) {
            C20876o2.this.f148300e.m131475a(fVar);
        }

        @Override // com.yandex.metrica.impl.p356ob.C20876o2.g
        /* JADX INFO: renamed from: b */
        boolean mo132705b() {
            f fVar = this.f148308b;
            if (fVar.m132712b().f147792h != 0) {
                C20876o2.this.f148300e.m131475a(fVar);
                return false;
            }
            Context contextM132633a = ((C20849n2) C20876o2.this.f148296a).m132633a();
            Intent intentM130392b = C20021H2.m130392b(contextM132633a);
            fVar.m132712b().f147789e = EnumC20767k1.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT.m132437b();
            intentM130392b.putExtras(fVar.m132712b().m132415b(fVar.m132708a().m132441c()));
            try {
                contextM132633a.startService(intentM130392b);
                return false;
            } catch (Throwable unused) {
                C20876o2.this.f148300e.m131475a(fVar);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$d */
    /* JADX INFO: loaded from: classes2.dex */
    @VisibleForTesting
    class d extends g {

        /* JADX INFO: renamed from: b */
        final f f148308b;

        @VisibleForTesting
        d(f fVar) {
            super(C20876o2.this, null);
            this.f148308b = fVar;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20876o2.g
        /* JADX INFO: renamed from: a */
        void mo132701a(@NonNull IMetricaService iMetricaService) throws RemoteException {
            f fVar = this.f148308b;
            ((C20849n2) C20876o2.this.f148296a).m132636a(iMetricaService, fVar.m132715e(), fVar.f148311b);
        }

        @Override // com.yandex.metrica.impl.p356ob.C20876o2.g
        /* JADX INFO: renamed from: a */
        void mo132706a(Throwable th) {
        }

        @Override // com.yandex.metrica.impl.p356ob.C20876o2.g, java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Void call() throws Exception {
            return call();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$e */
    /* JADX INFO: loaded from: classes.dex */
    public interface e {
        /* JADX INFO: renamed from: a */
        C20766k0 mo132664a(C20766k0 c20766k0);
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$f */
    /* JADX INFO: loaded from: classes9.dex */
    public static class f {

        /* JADX INFO: renamed from: a */
        private C20766k0 f148310a;

        /* JADX INFO: renamed from: b */
        private C20768k2 f148311b;

        /* JADX INFO: renamed from: c */
        private boolean f148312c = false;

        /* JADX INFO: renamed from: d */
        private e f148313d;

        /* JADX INFO: renamed from: e */
        @Nullable
        private HashMap<C20292S.a, Integer> f148314e;

        public f(C20766k0 c20766k0, C20768k2 c20768k2) {
            this.f148310a = c20766k0;
            this.f148311b = new C20768k2(new C20346U3(c20768k2.m131341a()), new CounterConfiguration(c20768k2.m131342b()), c20768k2.m132443e());
        }

        /* JADX INFO: renamed from: a */
        public C20768k2 m132708a() {
            return this.f148311b;
        }

        /* JADX INFO: renamed from: a */
        public f m132709a(e eVar) {
            this.f148313d = eVar;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public f m132710a(@NonNull HashMap<C20292S.a, Integer> map) {
            this.f148314e = map;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public f m132711a(boolean z2) {
            this.f148312c = z2;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C20766k0 m132712b() {
            return this.f148310a;
        }

        /* JADX INFO: renamed from: c */
        public HashMap<C20292S.a, Integer> m132713c() {
            return this.f148314e;
        }

        /* JADX INFO: renamed from: d */
        public boolean m132714d() {
            return this.f148312c;
        }

        /* JADX INFO: renamed from: e */
        C20766k0 m132715e() {
            e eVar = this.f148313d;
            return eVar != null ? eVar.mo132664a(this.f148310a) : this.f148310a;
        }

        public String toString() {
            return "ReportToSend{mReport=" + this.f148310a + ", mEnvironment=" + this.f148311b + ", mCrash=" + this.f148312c + ", mAction=" + this.f148313d + ", mTrimmedFields=" + this.f148314e + '}';
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$g */
    /* JADX INFO: loaded from: classes8.dex */
    private abstract class g implements Callable<Void> {
        private g() {
        }

        /* synthetic */ g(C20876o2 c20876o2, a aVar) {
            this();
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            int i3 = 0;
            do {
                try {
                    IMetricaService iMetricaServiceM133364d = C20876o2.this.f148297b.m133364d();
                    if (iMetricaServiceM133364d != null) {
                        try {
                            mo132701a(iMetricaServiceM133364d);
                            return null;
                        } catch (RemoteException unused) {
                        }
                    }
                    i3++;
                    if (!mo132705b() || C20220P1.m130930a()) {
                        break;
                    }
                } catch (Throwable th) {
                    mo132706a(th);
                    return null;
                }
            } while (i3 < 20);
            return null;
        }

        /* JADX INFO: renamed from: a */
        abstract void mo132701a(@NonNull IMetricaService iMetricaService) throws RemoteException;

        /* JADX INFO: renamed from: a */
        void mo132706a(Throwable th) {
        }

        /* JADX INFO: renamed from: b */
        boolean mo132705b() {
            C20876o2.this.f148297b.m133362b();
            synchronized (C20876o2.this.f148298c) {
                if (!C20876o2.this.f148297b.m133365e()) {
                    try {
                        C20876o2.this.f148298c.wait(500L, 0);
                    } catch (InterruptedException unused) {
                        C20876o2.this.f148298c.notifyAll();
                    }
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o2$h */
    /* JADX INFO: loaded from: classes10.dex */
    @VisibleForTesting
    class h extends g {

        /* JADX INFO: renamed from: b */
        private final int f148316b;

        /* JADX INFO: renamed from: c */
        private final Bundle f148317c;

        @VisibleForTesting
        h(C20876o2 c20876o2, @NonNull int i3, Bundle bundle) {
            super(c20876o2, null);
            this.f148316b = i3;
            this.f148317c = bundle;
        }

        @Override // com.yandex.metrica.impl.p356ob.C20876o2.g
        /* JADX INFO: renamed from: a */
        void mo132701a(@NonNull IMetricaService iMetricaService) throws RemoteException {
            iMetricaService.mo129867a(this.f148316b, this.f148317c);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C20876o2(InterfaceC20468Z0 interfaceC20468Z0) {
        C20849n2 c20849n2 = (C20849n2) interfaceC20468Z0;
        this(c20849n2, C20442Y.m131616g().m131620d().m132833d(), new C20374V6(c20849n2.m132633a()));
    }

    public C20876o2(@NonNull InterfaceC20468Z0 interfaceC20468Z0, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull C20374V6 c20374v6) {
        this.f148298c = new Object();
        this.f148296a = interfaceC20468Z0;
        this.f148299d = interfaceExecutorC21005sn;
        this.f148300e = c20374v6;
        C21118x1 c21118x1M132658c = ((C20849n2) interfaceC20468Z0).m132658c();
        this.f148297b = c21118x1M132658c;
        c21118x1M132658c.m133361a(this);
    }

    @Override // com.yandex.metrica.impl.p356ob.C21118x1.c
    public void onServiceConnected() {
        synchronized (this.f148298c) {
            this.f148298c.notifyAll();
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.C21118x1.c
    public void onServiceDisconnected() {
    }

    public Future<Void> queuePauseUserSession(@NonNull C20346U3 c20346u3) {
        return ((C20978rn) this.f148299d).m132896a(new b(c20346u3));
    }

    public Future<Void> queueReport(f fVar) {
        return ((C20978rn) this.f148299d).m132896a(fVar.m132714d() ? new c(fVar, C20442Y.m131616g().m131623h()) : new d(fVar));
    }

    public Future<Void> queueResumeUserSession(@NonNull C20346U3 c20346u3) {
        return ((C20978rn) this.f148299d).m132896a(new a(c20346u3));
    }

    public void reportData(int i3, @NonNull Bundle bundle) {
        ((C20978rn) this.f148299d).m132896a(new h(this, i3, bundle));
    }

    public void sendCrash(@NonNull f fVar) {
        c cVar = new c(fVar, C20442Y.m131616g().m131623h());
        if (this.f148297b.m133365e()) {
            try {
                ((FutureTask) ((C20978rn) this.f148299d).m132896a(cVar)).get(4L, TimeUnit.SECONDS);
            } catch (Throwable unused) {
            }
        }
        if (cVar.f148305d) {
            return;
        }
        try {
            cVar.call();
        } catch (Throwable unused2) {
        }
    }
}
