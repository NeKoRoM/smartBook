package com.google.common.util.concurrent;

import androidx.core.app.NotificationCompat;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes9.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
final class ListenerCallQueue<L> {

    /* JADX INFO: renamed from: b */
    private static final Logger f88515b = Logger.getLogger(ListenerCallQueue.class.getName());

    /* JADX INFO: renamed from: a */
    private final List f88516a;

    interface Event<L> {
        /* JADX INFO: renamed from: a */
        void mo81996a(Object obj);
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class PerListenerQueue<L> implements Runnable {

        /* JADX INFO: renamed from: b */
        final Object f88517b;

        /* JADX INFO: renamed from: c */
        final Executor f88518c;

        /* JADX INFO: renamed from: d */
        final Queue f88519d;

        /* JADX INFO: renamed from: f */
        final Queue f88520f;

        /* JADX INFO: renamed from: g */
        boolean f88521g;

        /* JADX INFO: renamed from: a */
        synchronized void m82155a(Event event, Object obj) {
            this.f88519d.add(event);
            this.f88520f.add(obj);
        }

        /* JADX INFO: renamed from: b */
        void m82156b() {
            boolean z2;
            synchronized (this) {
                try {
                    if (this.f88521g) {
                        z2 = false;
                    } else {
                        z2 = true;
                        this.f88521g = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z2) {
                try {
                    this.f88518c.execute(this);
                } catch (RuntimeException e3) {
                    synchronized (this) {
                        this.f88521g = false;
                        Logger logger = ListenerCallQueue.f88515b;
                        Level level = Level.SEVERE;
                        String strValueOf = String.valueOf(this.f88517b);
                        String strValueOf2 = String.valueOf(this.f88518c);
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 42 + strValueOf2.length());
                        sb.append("Exception while running callbacks for ");
                        sb.append(strValueOf);
                        sb.append(" on ");
                        sb.append(strValueOf2);
                        logger.log(level, sb.toString(), (Throwable) e3);
                        throw e3;
                    }
                }
            }
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x006c */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
        
            r2.mo81996a(r10.f88517b);
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x002c, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x002d, code lost:
        
            r4 = com.google.common.util.concurrent.ListenerCallQueue.f88515b;
            r5 = java.util.logging.Level.SEVERE;
            r6 = java.lang.String.valueOf(r10.f88517b);
            r3 = java.lang.String.valueOf(r3);
            r8 = new java.lang.StringBuilder((r6.length() + 37) + r3.length());
            r8.append("Exception while executing callback: ");
            r8.append(r6);
            r8.append(" ");
            r8.append(r3);
            r4.log(r5, r8.toString(), (java.lang.Throwable) r2);
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            Throwable th;
            boolean z2;
            while (true) {
                boolean z3 = true;
                try {
                    synchronized (this) {
                        try {
                            Preconditions.m79309w(this.f88521g);
                            Event event = (Event) this.f88519d.poll();
                            Object objPoll = this.f88520f.poll();
                            if (event == null) {
                                this.f88521g = false;
                                try {
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    z2 = false;
                                    while (true) {
                                        throw th;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            z2 = true;
                        }
                    }
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        boolean z4 = z2;
                        th = th4;
                        z3 = z4;
                        if (z3) {
                            synchronized (this) {
                                this.f88521g = false;
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m82152d(Event event, Object obj) {
        Preconditions.m79304r(event, NotificationCompat.CATEGORY_EVENT);
        Preconditions.m79304r(obj, "label");
        synchronized (this.f88516a) {
            try {
                Iterator it = this.f88516a.iterator();
                while (it.hasNext()) {
                    ((PerListenerQueue) it.next()).m82155a(event, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m82153b() {
        for (int i3 = 0; i3 < this.f88516a.size(); i3++) {
            ((PerListenerQueue) this.f88516a.get(i3)).m82156b();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m82154c(Event event) {
        m82152d(event, event);
    }
}
