package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.L6 */
/* JADX INFO: loaded from: classes7.dex */
public class C20125L6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceExecutorC21005sn f145575a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20025H6 f145576b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.L6$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ b f145577a;

        a(C20125L6 c20125l6, b bVar) {
            this.f145577a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C20175N6.a aVar = (C20175N6.a) this.f145577a;
                C20175N6.this.f145723c.m130777a();
                C20175N6 c20175n6 = C20175N6.this;
                InterfaceC20200O6 interfaceC20200O6 = aVar.f145726a;
                c20175n6.getClass();
                if (interfaceC20200O6 != null) {
                    interfaceC20200O6.mo129977a();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.L6$b */
    public interface b {
    }

    public C20125L6(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceC20025H6 interfaceC20025H6) {
        this.f145575a = interfaceExecutorC21005sn;
        this.f145576b = interfaceC20025H6;
    }

    /* JADX INFO: renamed from: a */
    public void m130682a() {
        this.f145576b.mo130157a();
    }

    /* JADX INFO: renamed from: a */
    public void m130683a(long j3, @NonNull b bVar) {
        ((C20978rn) this.f145575a).m132898a(new a(this, bVar), j3);
    }

    /* JADX INFO: renamed from: a */
    public void m130684a(long j3, boolean z2) {
        this.f145576b.mo130158a(j3, z2);
    }
}
