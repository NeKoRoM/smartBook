package com.google.android.exoplayer2.util;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class ListenerSet<T> {

    /* JADX INFO: renamed from: a */
    private final HandlerWrapper f80491a;

    /* JADX INFO: renamed from: b */
    private final IterationFinishedEvent f80492b;

    /* JADX INFO: renamed from: c */
    private final CopyOnWriteArraySet f80493c;

    /* JADX INFO: renamed from: d */
    private final ArrayDeque f80494d;

    /* JADX INFO: renamed from: e */
    private final ArrayDeque f80495e;

    /* JADX INFO: renamed from: f */
    private final Object f80496f;

    /* JADX INFO: renamed from: g */
    private boolean f80497g;

    /* JADX INFO: renamed from: h */
    private boolean f80498h;

    /* JADX INFO: loaded from: classes7.dex */
    public interface Event<T> {
        void invoke(Object obj);
    }

    public interface IterationFinishedEvent<T> {
        /* JADX INFO: renamed from: a */
        void m73731a(Object obj, FlagSet flagSet);
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class ListenerHolder<T> {

        /* JADX INFO: renamed from: a */
        public final Object f80499a;

        /* JADX INFO: renamed from: b */
        private FlagSet.Builder f80500b = new FlagSet.Builder();

        /* JADX INFO: renamed from: c */
        private boolean f80501c;

        /* JADX INFO: renamed from: d */
        private boolean f80502d;

        public ListenerHolder(Object obj) {
            this.f80499a = obj;
        }

        /* JADX INFO: renamed from: a */
        public void m73732a(int i3, Event event) {
            if (this.f80502d) {
                return;
            }
            if (i3 != -1) {
                this.f80500b.m73680a(i3);
            }
            this.f80501c = true;
            event.invoke(this.f80499a);
        }

        /* JADX INFO: renamed from: b */
        public void m73733b(IterationFinishedEvent iterationFinishedEvent) {
            this.f80502d = true;
            if (this.f80501c) {
                this.f80501c = false;
                iterationFinishedEvent.m73731a(this.f80499a, this.f80500b.m73683d());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ListenerHolder.class != obj.getClass()) {
                return false;
            }
            return this.f80499a.equals(((ListenerHolder) obj).f80499a);
        }

        public int hashCode() {
            return this.f80499a.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m73724d(CopyOnWriteArraySet copyOnWriteArraySet, int i3, Event event) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((ListenerHolder) it.next()).m73732a(i3, event);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m73725h() {
        if (this.f80498h) {
            Assertions.m73588g(Thread.currentThread() == this.f80491a.getLooper().getThread());
        }
    }

    /* JADX INFO: renamed from: b */
    public void m73726b(Object obj) {
        Assertions.m73586e(obj);
        synchronized (this.f80496f) {
            try {
                if (this.f80497g) {
                    return;
                }
                this.f80493c.add(new ListenerHolder(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m73727c() {
        m73725h();
        if (this.f80495e.isEmpty()) {
            return;
        }
        if (!this.f80491a.mo73720b(0)) {
            HandlerWrapper handlerWrapper = this.f80491a;
            handlerWrapper.mo73721c(handlerWrapper.obtainMessage(0));
        }
        boolean zIsEmpty = this.f80494d.isEmpty();
        this.f80494d.addAll(this.f80495e);
        this.f80495e.clear();
        if (zIsEmpty) {
            while (!this.f80494d.isEmpty()) {
                ((Runnable) this.f80494d.peekFirst()).run();
                this.f80494d.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m73728e(final int i3, final Event event) {
        m73725h();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f80493c);
        this.f80495e.add(new Runnable() { // from class: com.google.android.exoplayer2.util.b
            @Override // java.lang.Runnable
            public final void run() {
                ListenerSet.m73724d(copyOnWriteArraySet, i3, event);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public void m73729f(Object obj) {
        m73725h();
        for (ListenerHolder listenerHolder : this.f80493c) {
            if (listenerHolder.f80499a.equals(obj)) {
                listenerHolder.m73733b(this.f80492b);
                this.f80493c.remove(listenerHolder);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m73730g(int i3, Event event) {
        m73728e(i3, event);
        m73727c();
    }
}
