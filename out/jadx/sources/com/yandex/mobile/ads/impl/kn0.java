package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
public final class kn0<T> {

    /* JADX INFO: renamed from: a */
    private final InterfaceC22899zm f154717a;

    /* JADX INFO: renamed from: b */
    private final eb0 f154718b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC21944b<T> f154719c;

    /* JADX INFO: renamed from: d */
    private final CopyOnWriteArraySet<C21945c<T>> f154720d;

    /* JADX INFO: renamed from: e */
    private final ArrayDeque<Runnable> f154721e;

    /* JADX INFO: renamed from: f */
    private final ArrayDeque<Runnable> f154722f;

    /* JADX INFO: renamed from: g */
    private boolean f154723g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kn0$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface InterfaceC21943a<T> {
        void invoke(T t2);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kn0$b */
    /* JADX INFO: loaded from: classes9.dex */
    public interface InterfaceC21944b<T> {
        /* JADX INFO: renamed from: a */
        void mo135887a(T t2, c80 c80Var);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kn0$c */
    private static final class C21945c<T> {

        /* JADX INFO: renamed from: a */
        public final T f154724a;

        /* JADX INFO: renamed from: b */
        private c80.C21394a f154725b = new c80.C21394a();

        /* JADX INFO: renamed from: c */
        private boolean f154726c;

        /* JADX INFO: renamed from: d */
        private boolean f154727d;

        public C21945c(T t2) {
            this.f154724a = t2;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C21945c.class != obj.getClass()) {
                return false;
            }
            return this.f154724a.equals(((C21945c) obj).f154724a);
        }

        public final int hashCode() {
            return this.f154724a.hashCode();
        }
    }

    public kn0(Looper looper, InterfaceC22899zm interfaceC22899zm, InterfaceC21944b<T> interfaceC21944b) {
        this(new CopyOnWriteArraySet(), looper, interfaceC22899zm, interfaceC21944b);
    }

    private kn0(CopyOnWriteArraySet<C21945c<T>> copyOnWriteArraySet, Looper looper, InterfaceC22899zm interfaceC22899zm, InterfaceC21944b<T> interfaceC21944b) {
        this.f154717a = interfaceC22899zm;
        this.f154720d = copyOnWriteArraySet;
        this.f154719c = interfaceC21944b;
        this.f154721e = new ArrayDeque<>();
        this.f154722f = new ArrayDeque<>();
        this.f154718b = interfaceC22899zm.mo142257a(looper, new Handler.Callback() { // from class: com.yandex.mobile.ads.impl.an2
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f150008b.m138276a(message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m138275a(CopyOnWriteArraySet copyOnWriteArraySet, int i3, InterfaceC21943a interfaceC21943a) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            C21945c c21945c = (C21945c) it.next();
            if (!c21945c.f154727d) {
                if (i3 != -1) {
                    c21945c.f154725b.m134742a(i3);
                }
                c21945c.f154726c = true;
                interfaceC21943a.invoke(c21945c.f154724a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m138276a(Message message) {
        for (C21945c<T> c21945c : this.f154720d) {
            InterfaceC21944b<T> interfaceC21944b = this.f154719c;
            if (!((C21945c) c21945c).f154727d && ((C21945c) c21945c).f154726c) {
                c80 c80VarM134743a = ((C21945c) c21945c).f154725b.m134743a();
                ((C21945c) c21945c).f154725b = new c80.C21394a();
                ((C21945c) c21945c).f154726c = false;
                interfaceC21944b.mo135887a(c21945c.f154724a, c80VarM134743a);
            }
            if (this.f154718b.mo135746b()) {
                return true;
            }
        }
        return true;
    }

    @CheckResult
    /* JADX INFO: renamed from: a */
    public final kn0<T> m138279a(Looper looper, InterfaceC21944b<T> interfaceC21944b) {
        return new kn0<>(this.f154720d, looper, this.f154717a, interfaceC21944b);
    }

    /* JADX INFO: renamed from: a */
    public final void m138280a() {
        if (this.f154722f.isEmpty()) {
            return;
        }
        if (!this.f154718b.mo135746b()) {
            eb0 eb0Var = this.f154718b;
            eb0Var.mo135743a(eb0Var.mo135745b(0));
        }
        boolean zIsEmpty = this.f154721e.isEmpty();
        this.f154721e.addAll(this.f154722f);
        this.f154722f.clear();
        if (zIsEmpty) {
            while (!this.f154721e.isEmpty()) {
                this.f154721e.peekFirst().run();
                this.f154721e.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138281a(final int i3, final InterfaceC21943a<T> interfaceC21943a) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f154720d);
        this.f154722f.add(new Runnable() { // from class: com.yandex.mobile.ads.impl.zm2
            @Override // java.lang.Runnable
            public final void run() {
                kn0.m138275a(copyOnWriteArraySet, i3, interfaceC21943a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m138282a(T t2) {
        if (this.f154723g) {
            return;
        }
        t2.getClass();
        this.f154720d.add(new C21945c<>(t2));
    }

    /* JADX INFO: renamed from: b */
    public final void m138283b() {
        for (C21945c<T> c21945c : this.f154720d) {
            InterfaceC21944b<T> interfaceC21944b = this.f154719c;
            ((C21945c) c21945c).f154727d = true;
            if (((C21945c) c21945c).f154726c) {
                interfaceC21944b.mo135887a(c21945c.f154724a, ((C21945c) c21945c).f154725b.m134743a());
            }
        }
        this.f154720d.clear();
        this.f154723g = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m138284b(T t2) {
        for (C21945c<T> c21945c : this.f154720d) {
            if (c21945c.f154724a.equals(t2)) {
                InterfaceC21944b<T> interfaceC21944b = this.f154719c;
                ((C21945c) c21945c).f154727d = true;
                if (((C21945c) c21945c).f154726c) {
                    interfaceC21944b.mo135887a(c21945c.f154724a, ((C21945c) c21945c).f154725b.m134743a());
                }
                this.f154720d.remove(c21945c);
            }
        }
    }
}
