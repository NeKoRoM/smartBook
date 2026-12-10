package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.billing_interface.EnumC19803b;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y3 */
/* JADX INFO: loaded from: classes7.dex */
public class C21147y3 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private InterfaceC20954r f149244a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final Context f149245b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final Executor f149246c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final Executor f149247d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final EnumC19803b f149248e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC21035u f149249f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final InterfaceC21008t f149250g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C19943E f149251h;

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C21120x3 f149252i;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.y3$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements C19943E.b {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.C19943E.b
        /* JADX INFO: renamed from: a */
        public void mo130200a(@NonNull C19943E.a aVar) {
            C21147y3.m133411a(C21147y3.this, aVar);
        }
    }

    public C21147y3(@NonNull Context context, @NonNull Executor executor, @NonNull Executor executor2, @NonNull EnumC19803b enumC19803b, @NonNull InterfaceC21035u interfaceC21035u, @NonNull InterfaceC21008t interfaceC21008t, @NonNull C19943E c19943e, @NonNull C21120x3 c21120x3) {
        this.f149245b = context;
        this.f149246c = executor;
        this.f149247d = executor2;
        this.f149248e = enumC19803b;
        this.f149249f = interfaceC21035u;
        this.f149250g = interfaceC21008t;
        this.f149251h = c19943e;
        this.f149252i = c21120x3;
    }

    /* JADX INFO: renamed from: a */
    static void m133411a(C21147y3 c21147y3, C19943E.a aVar) {
        c21147y3.getClass();
        if (aVar == C19943E.a.VISIBLE) {
            try {
                InterfaceC20954r interfaceC20954r = c21147y3.f149244a;
                if (interfaceC20954r != null) {
                    interfaceC20954r.mo129943b();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m133412a(@NonNull C20262Qi c20262Qi) {
        InterfaceC20954r interfaceC20954r;
        synchronized (this) {
            interfaceC20954r = this.f149244a;
        }
        if (interfaceC20954r != null) {
            interfaceC20954r.mo129942a(c20262Qi.m131051c());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m133413a(@NonNull C20262Qi c20262Qi, @Nullable Boolean bool) {
        InterfaceC20954r interfaceC20954rM133370a;
        Boolean bool2 = Boolean.TRUE;
        if (bool == null) {
            bool = bool2;
        }
        if (bool.booleanValue()) {
            synchronized (this) {
                interfaceC20954rM133370a = this.f149252i.m133370a(this.f149245b, this.f149246c, this.f149247d, this.f149248e, this.f149249f, this.f149250g);
                this.f149244a = interfaceC20954rM133370a;
            }
            interfaceC20954rM133370a.mo129942a(c20262Qi.m131051c());
            if (this.f149251h.m130193a(new a()) == C19943E.a.VISIBLE) {
                try {
                    InterfaceC20954r interfaceC20954r = this.f149244a;
                    if (interfaceC20954r != null) {
                        interfaceC20954r.mo129943b();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }
}
