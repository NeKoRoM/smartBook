package com.yandex.metrica.impl.p356ob;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.MetricaService;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1 */
/* JADX INFO: loaded from: classes.dex */
public class C21172z1 implements InterfaceC21145y1 {

    /* JADX INFO: renamed from: a */
    private InterfaceExecutorC21005sn f149313a;

    /* JADX INFO: renamed from: b */
    private InterfaceC21145y1 f149314b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final C20875o1 f149315c;

    /* JADX INFO: renamed from: d */
    private boolean f149316d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f149317a;

        a(Bundle bundle) {
            this.f149317a = bundle;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws Exception {
            C21172z1.this.f149314b.mo130079b(this.f149317a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$b */
    /* JADX INFO: loaded from: classes12.dex */
    class b extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f149319a;

        b(Bundle bundle) {
            this.f149319a = bundle;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws Exception {
            C21172z1.this.f149314b.mo130073a(this.f149319a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$c */
    /* JADX INFO: loaded from: classes3.dex */
    class c extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Configuration f149321a;

        c(Configuration configuration) {
            this.f149321a = configuration;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws Exception {
            C21172z1.this.f149314b.onConfigurationChanged(this.f149321a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$d */
    class d extends AbstractRunnableC20116Km {
        d() {
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() {
            synchronized (C21172z1.this) {
                try {
                    if (C21172z1.this.f149316d) {
                        C21172z1.this.f149315c.m132695e();
                        C21172z1.this.f149314b.mo130068a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$e */
    /* JADX INFO: loaded from: classes4.dex */
    class e extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Intent f149324a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f149325b;

        e(Intent intent, int i3) {
            this.f149324a = intent;
            this.f149325b = i3;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() {
            C21172z1.this.f149314b.mo130071a(this.f149324a, this.f149325b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$f */
    /* JADX INFO: loaded from: classes5.dex */
    class f extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Intent f149327a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f149328b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f149329c;

        f(Intent intent, int i3, int i4) {
            this.f149327a = intent;
            this.f149328b = i3;
            this.f149329c = i4;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() {
            C21172z1.this.f149314b.mo130072a(this.f149327a, this.f149328b, this.f149329c);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$g */
    /* JADX INFO: loaded from: classes11.dex */
    class g extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Intent f149331a;

        g(Intent intent) {
            this.f149331a = intent;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() {
            C21172z1.this.f149314b.mo130070a(this.f149331a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$h */
    /* JADX INFO: loaded from: classes12.dex */
    class h extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Intent f149333a;

        h(Intent intent) {
            this.f149333a = intent;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() {
            C21172z1.this.f149314b.mo130080c(this.f149333a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$i */
    /* JADX INFO: loaded from: classes13.dex */
    class i extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Intent f149335a;

        i(Intent intent) {
            this.f149335a = intent;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() {
            C21172z1.this.f149314b.mo130078b(this.f149335a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$j */
    /* JADX INFO: loaded from: classes3.dex */
    class j extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f149337a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f149338b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f149339c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Bundle f149340d;

        j(String str, int i3, String str2, Bundle bundle) {
            this.f149337a = str;
            this.f149338b = i3;
            this.f149339c = str2;
            this.f149340d = bundle;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws RemoteException {
            C21172z1.this.f149314b.mo130076a(this.f149337a, this.f149338b, this.f149339c, this.f149340d);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$k */
    /* JADX INFO: loaded from: classes4.dex */
    class k extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f149342a;

        k(Bundle bundle) {
            this.f149342a = bundle;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws Exception {
            C21172z1.this.f149314b.reportData(this.f149342a);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z1$l */
    /* JADX INFO: loaded from: classes5.dex */
    class l extends AbstractRunnableC20116Km {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f149344a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Bundle f149345b;

        l(int i3, Bundle bundle) {
            this.f149344a = i3;
            this.f149345b = bundle;
        }

        @Override // com.yandex.metrica.impl.p356ob.AbstractRunnableC20116Km
        /* JADX INFO: renamed from: a */
        public void mo130669a() throws Exception {
            C21172z1.this.f149314b.mo130069a(this.f149344a, this.f149345b);
        }
    }

    @VisibleForTesting
    C21172z1(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceC21145y1 interfaceC21145y1, @NonNull C20875o1 c20875o1) {
        this.f149316d = false;
        this.f149313a = interfaceExecutorC21005sn;
        this.f149314b = interfaceC21145y1;
        this.f149315c = c20875o1;
    }

    public C21172z1(@NonNull InterfaceC21145y1 interfaceC21145y1) {
        this(C20219P0.m130902i().m130922s().m133552d(), interfaceC21145y1, C20219P0.m130902i().m130913j());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    /* JADX INFO: renamed from: a */
    public synchronized void mo130068a() {
        this.f149316d = true;
        ((C20978rn) this.f149313a).execute(new d());
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21145y1
    /* JADX INFO: renamed from: a */
    public void mo130069a(int i3, Bundle bundle) {
        ((C20978rn) this.f149313a).execute(new l(i3, bundle));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    /* JADX INFO: renamed from: a */
    public void mo130070a(Intent intent) {
        ((C20978rn) this.f149313a).execute(new g(intent));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    /* JADX INFO: renamed from: a */
    public void mo130071a(Intent intent, int i3) {
        ((C20978rn) this.f149313a).execute(new e(intent, i3));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    /* JADX INFO: renamed from: a */
    public void mo130072a(Intent intent, int i3, int i4) {
        ((C20978rn) this.f149313a).execute(new f(intent, i3, i4));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21145y1
    /* JADX INFO: renamed from: a */
    public void mo130073a(@NonNull Bundle bundle) {
        ((C20978rn) this.f149313a).execute(new b(bundle));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21145y1
    /* JADX INFO: renamed from: a */
    public void mo130074a(@NonNull MetricaService.InterfaceC19773e interfaceC19773e) {
        this.f149314b.mo130074a(interfaceC19773e);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21145y1
    /* JADX INFO: renamed from: a */
    public void mo130076a(String str, int i3, String str2, Bundle bundle) {
        ((C20978rn) this.f149313a).execute(new j(str, i3, str2, bundle));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    /* JADX INFO: renamed from: b */
    public void mo130077b() {
        ((C20978rn) this.f149313a).m132902d();
        synchronized (this) {
            this.f149315c.m132696f();
            this.f149316d = false;
        }
        this.f149314b.mo130077b();
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    /* JADX INFO: renamed from: b */
    public void mo130078b(Intent intent) {
        ((C20978rn) this.f149313a).execute(new i(intent));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21145y1
    /* JADX INFO: renamed from: b */
    public void mo130079b(@NonNull Bundle bundle) {
        ((C20978rn) this.f149313a).execute(new a(bundle));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    /* JADX INFO: renamed from: c */
    public void mo130080c(Intent intent) {
        ((C20978rn) this.f149313a).execute(new h(intent));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20195O1
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        ((C20978rn) this.f149313a).execute(new c(configuration));
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21145y1
    public void reportData(Bundle bundle) {
        ((C20978rn) this.f149313a).execute(new k(bundle));
    }
}
