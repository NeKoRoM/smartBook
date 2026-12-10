package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ec */
/* JADX INFO: loaded from: classes4.dex */
public class C20616ec implements InterfaceC20805lc {

    /* JADX INFO: renamed from: a */
    private final Object f147297a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private C20262Qi f147298b;

    /* JADX INFO: renamed from: c */
    private volatile FutureTask<Void> f147299c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final g f147300d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final g f147301e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final g f147302f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final InterfaceC20561cc f147303g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final InterfaceC20561cc f147304h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final InterfaceC20561cc f147305i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private Context f147306j;

    /* JADX INFO: renamed from: k */
    @NonNull
    private InterfaceExecutorC21005sn f147307k;

    /* JADX INFO: renamed from: l */
    @NonNull
    private volatile C20670gc f147308l;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ec$a */
    class a implements Callable<Void> {
        a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            C20616ec c20616ec = C20616ec.this;
            C20533bc c20533bcM132010a = C20616ec.m132010a(c20616ec, c20616ec.f147306j);
            C20616ec c20616ec2 = C20616ec.this;
            C20533bc c20533bcM132016b = C20616ec.m132016b(c20616ec2, c20616ec2.f147306j);
            C20616ec c20616ec3 = C20616ec.this;
            c20616ec.f147308l = new C20670gc(c20533bcM132010a, c20533bcM132016b, C20616ec.m132011a(c20616ec3, c20616ec3.f147306j, new C20832mc()));
            return null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ec$b */
    /* JADX INFO: loaded from: classes6.dex */
    class b implements Callable<Void> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f147310a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC20859nc f147311b;

        b(Context context, InterfaceC20859nc interfaceC20859nc) {
            this.f147310a = context;
            this.f147311b = interfaceC20859nc;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            C20670gc c20670gc = C20616ec.this.f147308l;
            C20616ec c20616ec = C20616ec.this;
            C20533bc c20533bcM132012a = C20616ec.m132012a(c20616ec, C20616ec.m132010a(c20616ec, this.f147310a), c20670gc.m132173a());
            C20616ec c20616ec2 = C20616ec.this;
            C20533bc c20533bcM132012a2 = C20616ec.m132012a(c20616ec2, C20616ec.m132016b(c20616ec2, this.f147310a), c20670gc.m132174b());
            C20616ec c20616ec3 = C20616ec.this;
            c20616ec.f147308l = new C20670gc(c20533bcM132012a, c20533bcM132012a2, C20616ec.m132012a(c20616ec3, C20616ec.m132011a(c20616ec3, this.f147310a, this.f147311b), c20670gc.m132175c()));
            return null;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ec$c */
    /* JADX INFO: loaded from: classes8.dex */
    public static class c implements g {
        @Override // com.yandex.metrica.impl.p356ob.C20616ec.g
        /* JADX INFO: renamed from: a */
        public boolean mo132026a(@Nullable C20262Qi c20262Qi) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ec$d */
    /* JADX INFO: loaded from: classes10.dex */
    public static class d implements g {
        @Override // com.yandex.metrica.impl.p356ob.C20616ec.g
        /* JADX INFO: renamed from: a */
        public boolean mo132026a(@Nullable C20262Qi c20262Qi) {
            return c20262Qi != null && (c20262Qi.m131054f().f148688w || !c20262Qi.m131066r());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ec$e */
    /* JADX INFO: loaded from: classes11.dex */
    public static class e implements g {
        @Override // com.yandex.metrica.impl.p356ob.C20616ec.g
        /* JADX INFO: renamed from: a */
        public boolean mo132026a(@Nullable C20262Qi c20262Qi) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ec$f */
    /* JADX INFO: loaded from: classes2.dex */
    public static class f implements g {
        @Override // com.yandex.metrica.impl.p356ob.C20616ec.g
        /* JADX INFO: renamed from: a */
        public boolean mo132026a(@Nullable C20262Qi c20262Qi) {
            return c20262Qi != null && c20262Qi.m131054f().f148688w;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ec$g */
    /* JADX INFO: loaded from: classes10.dex */
    interface g {
        /* JADX INFO: renamed from: a */
        boolean mo132026a(@Nullable C20262Qi c20262Qi);
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ec$h */
    /* JADX INFO: loaded from: classes14.dex */
    public static class h implements g {
        @Override // com.yandex.metrica.impl.p356ob.C20616ec.g
        /* JADX INFO: renamed from: a */
        public boolean mo132026a(@Nullable C20262Qi c20262Qi) {
            return c20262Qi != null && (c20262Qi.m131054f().f148680o || !c20262Qi.m131066r());
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ec$i */
    /* JADX INFO: loaded from: classes8.dex */
    public static class i implements g {
        @Override // com.yandex.metrica.impl.p356ob.C20616ec.g
        /* JADX INFO: renamed from: a */
        public boolean mo132026a(@Nullable C20262Qi c20262Qi) {
            return c20262Qi != null && c20262Qi.m131054f().f148680o;
        }
    }

    @VisibleForTesting
    C20616ec(@NonNull g gVar, @NonNull g gVar2, @NonNull g gVar3, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceC20561cc interfaceC20561cc, @NonNull InterfaceC20561cc interfaceC20561cc2, @NonNull InterfaceC20561cc interfaceC20561cc3, String str) {
        this.f147297a = new Object();
        this.f147300d = gVar;
        this.f147301e = gVar2;
        this.f147302f = gVar3;
        this.f147303g = interfaceC20561cc;
        this.f147304h = interfaceC20561cc2;
        this.f147305i = interfaceC20561cc3;
        this.f147307k = interfaceExecutorC21005sn;
        this.f147308l = new C20670gc();
    }

    public C20616ec(@NonNull g gVar, @NonNull g gVar2, @NonNull g gVar3, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, String str) {
        this(gVar, gVar2, gVar3, interfaceExecutorC21005sn, new C20589dc(new C20967rc(AndroidStaticDeviceInfoDataSource.STORE_GOOGLE)), new C20589dc(new C20967rc("huawei")), new C20589dc(new C20967rc("yandex")), str);
    }

    /* JADX INFO: renamed from: a */
    static C20533bc m132010a(C20616ec c20616ec, Context context) {
        if (c20616ec.f147300d.mo132026a(c20616ec.f147298b)) {
            return c20616ec.f147303g.mo131884a(context);
        }
        C20262Qi c20262Qi = c20616ec.f147298b;
        if (c20262Qi == null || !c20262Qi.m131066r()) {
            return new C20533bc(null, EnumC20605e1.NO_STARTUP, "startup has not been received yet");
        }
        return !c20616ec.f147298b.m131054f().f148680o ? new C20533bc(null, EnumC20605e1.FEATURE_DISABLED, "startup forbade ads identifiers collecting") : new C20533bc(null, EnumC20605e1.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
    }

    /* JADX INFO: renamed from: a */
    static C20533bc m132011a(C20616ec c20616ec, Context context, InterfaceC20859nc interfaceC20859nc) {
        return c20616ec.f147302f.mo132026a(c20616ec.f147298b) ? c20616ec.f147305i.mo131885a(context, interfaceC20859nc) : new C20533bc(null, EnumC20605e1.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
    }

    /* JADX INFO: renamed from: a */
    static C20533bc m132012a(C20616ec c20616ec, C20533bc c20533bc, C20533bc c20533bc2) {
        c20616ec.getClass();
        EnumC20605e1 enumC20605e1 = c20533bc.f147088b;
        return enumC20605e1 != EnumC20605e1.OK ? new C20533bc(c20533bc2.f147087a, enumC20605e1, c20533bc.f147089c) : c20533bc;
    }

    /* JADX INFO: renamed from: b */
    static C20533bc m132016b(C20616ec c20616ec, Context context) {
        if (c20616ec.f147301e.mo132026a(c20616ec.f147298b)) {
            return c20616ec.f147304h.mo131884a(context);
        }
        C20262Qi c20262Qi = c20616ec.f147298b;
        if (c20262Qi == null || !c20262Qi.m131066r()) {
            return new C20533bc(null, EnumC20605e1.NO_STARTUP, "startup has not been received yet");
        }
        return !c20616ec.f147298b.m131054f().f148688w ? new C20533bc(null, EnumC20605e1.FEATURE_DISABLED, "startup forbade ads identifiers collecting") : new C20533bc(null, EnumC20605e1.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
    }

    /* JADX INFO: renamed from: c */
    private void m132017c() {
        boolean z2;
        if (this.f147306j != null) {
            synchronized (this) {
                EnumC20605e1 enumC20605e1 = this.f147308l.m132173a().f147088b;
                EnumC20605e1 enumC20605e2 = EnumC20605e1.UNKNOWN;
                z2 = (enumC20605e1 == enumC20605e2 || this.f147308l.m132174b().f147088b == enumC20605e2) ? false : true;
            }
            if (z2) {
                return;
            }
            m132018a(this.f147306j);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20670gc m132018a(@NonNull Context context) {
        m132024b(context);
        try {
            this.f147299c.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        return this.f147308l;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20670gc m132019a(@NonNull Context context, @NonNull InterfaceC20859nc interfaceC20859nc) {
        FutureTask futureTask = new FutureTask(new b(context.getApplicationContext(), interfaceC20859nc));
        ((C20978rn) this.f147307k).execute(futureTask);
        try {
            futureTask.get();
        } catch (InterruptedException | ExecutionException unused) {
        }
        return this.f147308l;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20805lc
    @Nullable
    @Deprecated
    /* JADX INFO: renamed from: a */
    public String mo132020a() {
        m132017c();
        C20505ac c20505ac = this.f147308l.m132173a().f147087a;
        if (c20505ac == null) {
            return null;
        }
        return c20505ac.f146999b;
    }

    /* JADX INFO: renamed from: a */
    public void m132021a(@NonNull Context context, @Nullable C20262Qi c20262Qi) {
        this.f147298b = c20262Qi;
        m132024b(context);
    }

    /* JADX INFO: renamed from: a */
    public void m132022a(@NonNull C20262Qi c20262Qi) {
        this.f147298b = c20262Qi;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20805lc
    @Nullable
    @Deprecated
    /* JADX INFO: renamed from: b */
    public Boolean mo132023b() {
        m132017c();
        C20505ac c20505ac = this.f147308l.m132173a().f147087a;
        if (c20505ac == null) {
            return null;
        }
        return c20505ac.f147000c;
    }

    /* JADX INFO: renamed from: b */
    public void m132024b(@NonNull Context context) {
        this.f147306j = context.getApplicationContext();
        if (this.f147299c == null) {
            synchronized (this.f147297a) {
                try {
                    if (this.f147299c == null) {
                        this.f147299c = new FutureTask<>(new a());
                        ((C20978rn) this.f147307k).execute(this.f147299c);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m132025c(@NonNull Context context) {
        this.f147306j = context.getApplicationContext();
    }
}
