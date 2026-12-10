package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Publisher;
import com.google.firebase.events.Subscriber;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes12.dex */
class EventBus implements Subscriber, Publisher {

    /* JADX INFO: renamed from: a */
    private final Map f88963a = new HashMap();

    /* JADX INFO: renamed from: b */
    private Queue f88964b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    private final Executor f88965c;

    EventBus(Executor executor) {
        this.f88965c = executor;
    }

    /* JADX INFO: renamed from: e */
    private synchronized Set m82538e(Event event) {
        Map map;
        try {
            map = (Map) this.f88963a.get(event.m85029b());
        } catch (Throwable th) {
            throw th;
        }
        return map == null ? Collections.emptySet() : map.entrySet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m82539f(Map.Entry entry, Event event) {
        ((EventHandler) entry.getKey()).mo82373a(event);
    }

    @Override // com.google.firebase.events.Subscriber
    /* JADX INFO: renamed from: a */
    public void mo82540a(Class cls, EventHandler eventHandler) {
        mo82541b(cls, this.f88965c, eventHandler);
    }

    @Override // com.google.firebase.events.Subscriber
    /* JADX INFO: renamed from: b */
    public synchronized void mo82541b(Class cls, Executor executor, EventHandler eventHandler) {
        try {
            Preconditions.m82559b(cls);
            Preconditions.m82559b(eventHandler);
            Preconditions.m82559b(executor);
            if (!this.f88963a.containsKey(cls)) {
                this.f88963a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f88963a.get(cls)).put(eventHandler, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    void m82542d() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.f88964b;
                if (queue != null) {
                    this.f88964b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                m82543g((Event) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m82543g(final Event event) {
        Preconditions.m82559b(event);
        synchronized (this) {
            try {
                Queue queue = this.f88964b;
                if (queue != null) {
                    queue.add(event);
                    return;
                }
                for (final Map.Entry entry : m82538e(event)) {
                    ((Executor) entry.getValue()).execute(new Runnable() { // from class: com.google.firebase.components.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            EventBus.m82539f(entry, event);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
