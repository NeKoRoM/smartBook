package com.yandex.metrica;

import com.yandex.metrica.impl.p356ob.C20442Y;
import com.yandex.metrica.impl.p356ob.C20978rn;
import com.yandex.metrica.impl.p356ob.InterfaceExecutorC21005sn;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.yandex.metrica.a */
/* JADX INFO: loaded from: classes6.dex */
public class C19776a {

    /* JADX INFO: renamed from: a */
    private final InterfaceExecutorC21005sn f144527a;

    /* JADX INFO: renamed from: b */
    private final Set f144528b;

    /* JADX INFO: renamed from: com.yandex.metrica.a$a */
    /* JADX INFO: loaded from: classes9.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo129903a();

        /* JADX INFO: renamed from: b */
        void mo129904b();
    }

    /* JADX INFO: renamed from: com.yandex.metrica.a$b */
    /* JADX INFO: loaded from: classes5.dex */
    private class b {

        /* JADX INFO: renamed from: a */
        final InterfaceExecutorC21005sn f144529a;

        /* JADX INFO: renamed from: b */
        final a f144530b;

        /* JADX INFO: renamed from: c */
        private final long f144531c;

        /* JADX INFO: renamed from: d */
        private boolean f144532d = true;

        /* JADX INFO: renamed from: e */
        private final Runnable f144533e = new a();

        /* JADX INFO: renamed from: com.yandex.metrica.a$b$a */
        /* JADX INFO: loaded from: classes12.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.f144530b.mo129903a();
            }
        }

        b(C19776a c19776a, a aVar, InterfaceExecutorC21005sn interfaceExecutorC21005sn, long j3) {
            this.f144530b = aVar;
            this.f144529a = interfaceExecutorC21005sn;
            this.f144531c = j3;
        }

        /* JADX INFO: renamed from: a */
        void m129905a() {
            if (this.f144532d) {
                return;
            }
            this.f144532d = true;
            ((C20978rn) this.f144529a).m132898a(this.f144533e, this.f144531c);
        }

        /* JADX INFO: renamed from: b */
        void m129906b() {
            if (this.f144532d) {
                this.f144532d = false;
                ((C20978rn) this.f144529a).m132897a(this.f144533e);
                this.f144530b.mo129904b();
            }
        }
    }

    public C19776a(long j3) {
        this(j3, C20442Y.m131616g().m131620d().m132831b());
    }

    C19776a(long j3, InterfaceExecutorC21005sn interfaceExecutorC21005sn) {
        this.f144528b = new HashSet();
        this.f144527a = interfaceExecutorC21005sn;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m129900a() {
        Iterator it = this.f144528b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).m129905a();
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m129901b(a aVar, long j3) {
        this.f144528b.add(new b(this, aVar, this.f144527a, j3));
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m129902c() {
        Iterator it = this.f144528b.iterator();
        while (it.hasNext()) {
            ((b) it.next()).m129906b();
        }
    }
}
