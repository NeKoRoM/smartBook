package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.FlagSet;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes11.dex */
@UnstableApi
public final class ListenerSet<T> {

    /* JADX INFO: renamed from: a */
    private final Clock f39878a;

    /* JADX INFO: renamed from: b */
    private final HandlerWrapper f39879b;

    /* JADX INFO: renamed from: c */
    private final IterationFinishedEvent f39880c;

    /* JADX INFO: renamed from: d */
    private final CopyOnWriteArraySet f39881d;

    /* JADX INFO: renamed from: e */
    private final ArrayDeque f39882e;

    /* JADX INFO: renamed from: f */
    private final ArrayDeque f39883f;

    /* JADX INFO: renamed from: g */
    private final Object f39884g;

    /* JADX INFO: renamed from: h */
    private boolean f39885h;

    /* JADX INFO: renamed from: i */
    private boolean f39886i;

    /* JADX INFO: loaded from: classes8.dex */
    public interface Event<T> {
        void invoke(Object obj);
    }

    /* JADX INFO: loaded from: classes7.dex */
    public interface IterationFinishedEvent<T> {
        /* JADX INFO: renamed from: a */
        void mo32755a(Object obj, FlagSet flagSet);
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class ListenerHolder<T> {

        /* JADX INFO: renamed from: a */
        public final Object f39887a;

        /* JADX INFO: renamed from: b */
        private FlagSet.Builder f39888b = new FlagSet.Builder();

        /* JADX INFO: renamed from: c */
        private boolean f39889c;

        /* JADX INFO: renamed from: d */
        private boolean f39890d;

        public ListenerHolder(Object obj) {
            this.f39887a = obj;
        }

        /* JADX INFO: renamed from: a */
        public void m32756a(int i3, Event event) {
            if (this.f39890d) {
                return;
            }
            if (i3 != -1) {
                this.f39888b.m31833a(i3);
            }
            this.f39889c = true;
            event.invoke(this.f39887a);
        }

        /* JADX INFO: renamed from: b */
        public void m32757b(IterationFinishedEvent iterationFinishedEvent) {
            if (this.f39890d || !this.f39889c) {
                return;
            }
            FlagSet flagSetM31837e = this.f39888b.m31837e();
            this.f39888b = new FlagSet.Builder();
            this.f39889c = false;
            iterationFinishedEvent.mo32755a(this.f39887a, flagSetM31837e);
        }

        /* JADX INFO: renamed from: c */
        public void m32758c(IterationFinishedEvent iterationFinishedEvent) {
            this.f39890d = true;
            if (this.f39889c) {
                this.f39889c = false;
                iterationFinishedEvent.mo32755a(this.f39887a, this.f39888b.m31837e());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ListenerHolder.class != obj.getClass()) {
                return false;
            }
            return this.f39887a.equals(((ListenerHolder) obj).f39887a);
        }

        public int hashCode() {
            return this.f39887a.hashCode();
        }
    }

    public ListenerSet(Looper looper, Clock clock, IterationFinishedEvent iterationFinishedEvent) {
        this(new CopyOnWriteArraySet(), looper, clock, iterationFinishedEvent, true);
    }

    private ListenerSet(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Clock clock, IterationFinishedEvent iterationFinishedEvent, boolean z2) {
        this.f39878a = clock;
        this.f39881d = copyOnWriteArraySet;
        this.f39880c = iterationFinishedEvent;
        this.f39884g = new Object();
        this.f39882e = new ArrayDeque();
        this.f39883f = new ArrayDeque();
        this.f39879b = clock.createHandler(looper, new Handler.Callback() { // from class: androidx.media3.common.util.a
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f39959b.m32744g(message);
            }
        });
        this.f39886i = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public boolean m32744g(Message message) {
        Iterator it = this.f39881d.iterator();
        while (it.hasNext()) {
            ((ListenerHolder) it.next()).m32757b(this.f39880c);
            if (this.f39879b.mo32739b(0)) {
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m32745h(CopyOnWriteArraySet copyOnWriteArraySet, int i3, Event event) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((ListenerHolder) it.next()).m32756a(i3, event);
        }
    }

    /* JADX INFO: renamed from: m */
    private void m32746m() {
        if (this.f39886i) {
            Assertions.m32646g(Thread.currentThread() == this.f39879b.getLooper().getThread());
        }
    }

    /* JADX INFO: renamed from: c */
    public void m32747c(Object obj) {
        Assertions.m32644e(obj);
        synchronized (this.f39884g) {
            try {
                if (this.f39885h) {
                    return;
                }
                this.f39881d.add(new ListenerHolder(obj));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public ListenerSet m32748d(Looper looper, Clock clock, IterationFinishedEvent iterationFinishedEvent) {
        return new ListenerSet(this.f39881d, looper, clock, iterationFinishedEvent, this.f39886i);
    }

    /* JADX INFO: renamed from: e */
    public ListenerSet m32749e(Looper looper, IterationFinishedEvent iterationFinishedEvent) {
        return m32748d(looper, this.f39878a, iterationFinishedEvent);
    }

    /* JADX INFO: renamed from: f */
    public void m32750f() {
        m32746m();
        if (this.f39883f.isEmpty()) {
            return;
        }
        if (!this.f39879b.mo32739b(0)) {
            HandlerWrapper handlerWrapper = this.f39879b;
            handlerWrapper.mo32740c(handlerWrapper.obtainMessage(0));
        }
        boolean zIsEmpty = this.f39882e.isEmpty();
        this.f39882e.addAll(this.f39883f);
        this.f39883f.clear();
        if (zIsEmpty) {
            while (!this.f39882e.isEmpty()) {
                ((Runnable) this.f39882e.peekFirst()).run();
                this.f39882e.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m32751i(final int i3, final Event event) {
        m32746m();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f39881d);
        this.f39883f.add(new Runnable() { // from class: androidx.media3.common.util.b
            @Override // java.lang.Runnable
            public final void run() {
                ListenerSet.m32745h(copyOnWriteArraySet, i3, event);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public void m32752j() {
        m32746m();
        synchronized (this.f39884g) {
            this.f39885h = true;
        }
        Iterator it = this.f39881d.iterator();
        while (it.hasNext()) {
            ((ListenerHolder) it.next()).m32758c(this.f39880c);
        }
        this.f39881d.clear();
    }

    /* JADX INFO: renamed from: k */
    public void m32753k(Object obj) {
        m32746m();
        for (ListenerHolder listenerHolder : this.f39881d) {
            if (listenerHolder.f39887a.equals(obj)) {
                listenerHolder.m32758c(this.f39880c);
                this.f39881d.remove(listenerHolder);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m32754l(int i3, Event event) {
        m32751i(i3, event);
        m32750f();
    }
}
