package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.R0 */
/* JADX INFO: loaded from: classes3.dex */
public class C20268R0 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final InterfaceExecutorC21005sn f146044a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final InterfaceC20318T0 f146045b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final d f146046c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final Runnable f146047d = new a();

    /* JADX INFO: renamed from: e */
    @NonNull
    private final Runnable f146048e = new b();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.R0$a */
    /* JADX INFO: loaded from: classes8.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C20268R0.this.f146045b.mo130367a();
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.R0$b */
    /* JADX INFO: loaded from: classes12.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractC20221P2) C20268R0.this.f146046c).mo130933b()) {
                C20268R0.this.f146047d.run();
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.R0$c */
    public static class c {
        @NonNull
        /* JADX INFO: renamed from: a */
        public C20268R0 m131139a(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceC20318T0 interfaceC20318T0, @NonNull d dVar) {
            return new C20268R0(interfaceExecutorC21005sn, interfaceC20318T0, dVar);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.R0$d */
    public interface d {
    }

    public C20268R0(@NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceC20318T0 interfaceC20318T0, @NonNull d dVar) {
        this.f146044a = interfaceExecutorC21005sn;
        this.f146045b = interfaceC20318T0;
        this.f146046c = dVar;
    }

    /* JADX INFO: renamed from: a */
    public void m131136a() {
        ((C20978rn) this.f146044a).m132897a(this.f146047d);
        ((C20978rn) this.f146044a).m132899a(this.f146047d, 90L, TimeUnit.SECONDS);
    }

    /* JADX INFO: renamed from: b */
    public void m131137b() {
        ((C20978rn) this.f146044a).execute(this.f146048e);
    }

    /* JADX INFO: renamed from: c */
    public void m131138c() {
        ((C20978rn) this.f146044a).m132897a(this.f146047d);
        ((C20978rn) this.f146044a).m132897a(this.f146048e);
    }
}
