package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.r4 */
/* JADX INFO: loaded from: classes9.dex */
public class C20959r4 implements InterfaceC20137Li, InterfaceC20797l4 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f148534a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20553c4 f148535b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceC20048I4<InterfaceC20824m4> f148536c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20311Si f148537d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C21094w4 f148538e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private InterfaceC20824m4 f148539f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private InterfaceC20770k4 f148540g;

    /* JADX INFO: renamed from: h */
    private List<InterfaceC20137Li> f148541h = new ArrayList();

    /* JADX INFO: renamed from: i */
    @NonNull
    private final C20581d4 f148542i;

    public C20959r4(@NonNull Context context, @NonNull C20553c4 c20553c4, @NonNull C20421X3 c20421x3, @NonNull C21094w4 c21094w4, @NonNull InterfaceC20048I4 interfaceC20048I4, @NonNull C20581d4 c20581d4, @NonNull C19987Fi c19987Fi) {
        this.f148534a = context;
        this.f148535b = c20553c4;
        this.f148538e = c21094w4;
        this.f148536c = interfaceC20048I4;
        this.f148542i = c20581d4;
        this.f148537d = c19987Fi.m130314a(context, c20553c4, c20421x3.f146706a);
        c19987Fi.m130315a(c20553c4, this);
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC20770k4 m132842a() {
        if (this.f148540g == null) {
            synchronized (this) {
                InterfaceC20770k4 interfaceC20770k4Mo130095b = this.f148536c.mo130095b(this.f148534a, this.f148535b, this.f148538e.m133313a(), this.f148537d);
                this.f148540g = interfaceC20770k4Mo130095b;
                this.f148541h.add(interfaceC20770k4Mo130095b);
            }
        }
        return this.f148540g;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m132843a(@NonNull InterfaceC19948E4 interfaceC19948E4) {
        this.f148542i.m131918a(interfaceC19948E4);
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20137Li
    /* JADX INFO: renamed from: a */
    public synchronized void mo130718a(@NonNull EnumC20037Hi enumC20037Hi, @Nullable C20262Qi c20262Qi) {
        Iterator<InterfaceC20137Li> it = this.f148541h.iterator();
        while (it.hasNext()) {
            it.next().mo130718a(enumC20037Hi, c20262Qi);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20137Li
    /* JADX INFO: renamed from: a */
    public synchronized void mo130719a(@NonNull C20262Qi c20262Qi) {
        Iterator<InterfaceC20137Li> it = this.f148541h.iterator();
        while (it.hasNext()) {
            it.next().mo130719a(c20262Qi);
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20797l4
    /* JADX INFO: renamed from: a */
    public void mo131705a(@NonNull C20421X3 c20421x3) {
        this.f148537d.m131305a(c20421x3.f146706a);
        C20421X3.a aVar = c20421x3.f146707b;
        synchronized (this) {
            try {
                this.f148538e.m133314a(aVar);
                InterfaceC20770k4 interfaceC20770k4 = this.f148540g;
                if (interfaceC20770k4 != null) {
                    ((C20322T4) interfaceC20770k4).mo131344a(aVar);
                }
                InterfaceC20824m4 interfaceC20824m4 = this.f148539f;
                if (interfaceC20824m4 != null) {
                    interfaceC20824m4.mo131344a(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m132844a(@NonNull C20766k0 c20766k0, @NonNull C20421X3 c20421x3) {
        InterfaceC20824m4 interfaceC20824m4M132842a;
        ((C20322T4) m132842a()).m131346b();
        if (C20069J0.m130573a(c20766k0.m132431n())) {
            interfaceC20824m4M132842a = m132842a();
        } else {
            if (this.f148539f == null) {
                synchronized (this) {
                    InterfaceC20824m4 interfaceC20824m4Mo130094a = this.f148536c.mo130094a(this.f148534a, this.f148535b, this.f148538e.m133313a(), this.f148537d);
                    this.f148539f = interfaceC20824m4Mo130094a;
                    this.f148541h.add(interfaceC20824m4Mo130094a);
                }
            }
            interfaceC20824m4M132842a = this.f148539f;
        }
        if (!C20069J0.m130576b(c20766k0.m132431n())) {
            C20421X3.a aVar = c20421x3.f146707b;
            synchronized (this) {
                try {
                    this.f148538e.m133314a(aVar);
                    InterfaceC20770k4 interfaceC20770k4 = this.f148540g;
                    if (interfaceC20770k4 != null) {
                        ((C20322T4) interfaceC20770k4).mo131344a(aVar);
                    }
                    InterfaceC20824m4 interfaceC20824m4 = this.f148539f;
                    if (interfaceC20824m4 != null) {
                        interfaceC20824m4.mo131344a(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        interfaceC20824m4M132842a.mo131345a(c20766k0);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m132845b(@NonNull InterfaceC19948E4 interfaceC19948E4) {
        this.f148542i.m131919b(interfaceC19948E4);
    }
}
