package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.applovin.impl.gc */
/* JADX INFO: loaded from: classes3.dex */
public final class C4395gc {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4570l3 f54703a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4467ia f54704b;

    /* JADX INFO: renamed from: c */
    private final b f54705c;

    /* JADX INFO: renamed from: d */
    private final CopyOnWriteArraySet f54706d;

    /* JADX INFO: renamed from: e */
    private final ArrayDeque f54707e;

    /* JADX INFO: renamed from: f */
    private final ArrayDeque f54708f;

    /* JADX INFO: renamed from: g */
    private boolean f54709g;

    /* JADX INFO: renamed from: com.applovin.impl.gc$a */
    /* JADX INFO: loaded from: classes13.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo45758a(Object obj);
    }

    /* JADX INFO: renamed from: com.applovin.impl.gc$b */
    /* JADX INFO: loaded from: classes9.dex */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo47773a(Object obj, C4128a9 c4128a9);
    }

    /* JADX INFO: renamed from: com.applovin.impl.gc$c */
    /* JADX INFO: loaded from: classes14.dex */
    private static final class c {

        /* JADX INFO: renamed from: a */
        public final Object f54710a;

        /* JADX INFO: renamed from: b */
        private C4128a9.b f54711b = new C4128a9.b();

        /* JADX INFO: renamed from: c */
        private boolean f54712c;

        /* JADX INFO: renamed from: d */
        private boolean f54713d;

        public c(Object obj) {
            this.f54710a = obj;
        }

        /* JADX INFO: renamed from: a */
        public void m48257a(int i3, a aVar) {
            if (this.f54713d) {
                return;
            }
            if (i3 != -1) {
                this.f54711b.m45827a(i3);
            }
            this.f54712c = true;
            aVar.mo45758a(this.f54710a);
        }

        /* JADX INFO: renamed from: a */
        public void m48258a(b bVar) {
            if (this.f54713d || !this.f54712c) {
                return;
            }
            C4128a9 c4128a9M45831a = this.f54711b.m45831a();
            this.f54711b = new C4128a9.b();
            this.f54712c = false;
            bVar.mo47773a(this.f54710a, c4128a9M45831a);
        }

        /* JADX INFO: renamed from: b */
        public void m48259b(b bVar) {
            this.f54713d = true;
            if (this.f54712c) {
                bVar.mo47773a(this.f54710a, this.f54711b.m45831a());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f54710a.equals(((c) obj).f54710a);
        }

        public int hashCode() {
            return this.f54710a.hashCode();
        }
    }

    public C4395gc(Looper looper, InterfaceC4570l3 interfaceC4570l3, b bVar) {
        this(new CopyOnWriteArraySet(), looper, interfaceC4570l3, bVar);
    }

    private C4395gc(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, InterfaceC4570l3 interfaceC4570l3, b bVar) {
        this.f54703a = interfaceC4570l3;
        this.f54706d = copyOnWriteArraySet;
        this.f54705c = bVar;
        this.f54707e = new ArrayDeque();
        this.f54708f = new ArrayDeque();
        this.f54704b = interfaceC4570l3.mo49374a(looper, new Handler.Callback() { // from class: com.applovin.impl.px
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f57455b.m48247a(message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m48246a(CopyOnWriteArraySet copyOnWriteArraySet, int i3, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).m48257a(i3, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m48247a(Message message) {
        Iterator it = this.f54706d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).m48258a(this.f54705c);
            if (this.f54704b.mo48759a(0)) {
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public C4395gc m48250a(Looper looper, b bVar) {
        return new C4395gc(this.f54706d, looper, this.f54703a, bVar);
    }

    /* JADX INFO: renamed from: a */
    public void m48251a() {
        if (this.f54708f.isEmpty()) {
            return;
        }
        if (!this.f54704b.mo48759a(0)) {
            InterfaceC4467ia interfaceC4467ia = this.f54704b;
            interfaceC4467ia.mo48761a(interfaceC4467ia.mo48765d(0));
        }
        boolean zIsEmpty = this.f54707e.isEmpty();
        this.f54707e.addAll(this.f54708f);
        this.f54708f.clear();
        if (zIsEmpty) {
            while (!this.f54707e.isEmpty()) {
                ((Runnable) this.f54707e.peekFirst()).run();
                this.f54707e.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m48252a(final int i3, final a aVar) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f54706d);
        this.f54708f.add(new Runnable() { // from class: com.applovin.impl.qx
            @Override // java.lang.Runnable
            public final void run() {
                C4395gc.m48246a(copyOnWriteArraySet, i3, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m48253a(Object obj) {
        if (this.f54709g) {
            return;
        }
        AbstractC4198b1.m46363a(obj);
        this.f54706d.add(new c(obj));
    }

    /* JADX INFO: renamed from: b */
    public void m48254b() {
        Iterator it = this.f54706d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).m48259b(this.f54705c);
        }
        this.f54706d.clear();
        this.f54709g = true;
    }

    /* JADX INFO: renamed from: b */
    public void m48255b(int i3, a aVar) {
        m48252a(i3, aVar);
        m48251a();
    }

    /* JADX INFO: renamed from: b */
    public void m48256b(Object obj) {
        for (c cVar : this.f54706d) {
            if (cVar.f54710a.equals(obj)) {
                cVar.m48259b(this.f54705c);
                this.f54706d.remove(cVar);
            }
        }
    }
}
