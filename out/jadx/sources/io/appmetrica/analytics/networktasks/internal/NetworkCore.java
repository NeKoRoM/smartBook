package io.appmetrica.analytics.networktasks.internal;

import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import io.appmetrica.analytics.networktasks.impl.C24686d;
import io.appmetrica.analytics.networktasks.impl.C24688f;
import io.appmetrica.analytics.networktasks.impl.C24689g;
import io.appmetrica.analytics.networktasks.impl.RunnableC24690h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes10.dex */
public class NetworkCore extends InterruptionSafeThread {

    /* JADX INFO: renamed from: a */
    private final LinkedBlockingQueue f166262a;

    /* JADX INFO: renamed from: b */
    private final Object f166263b;

    /* JADX INFO: renamed from: c */
    private final Object f166264c;

    /* JADX INFO: renamed from: d */
    private volatile C24686d f166265d;

    /* JADX INFO: renamed from: e */
    private final C24689g f166266e;

    public NetworkCore() {
        this(new C24689g());
    }

    NetworkCore(C24689g c24689g) {
        this.f166262a = new LinkedBlockingQueue();
        this.f166263b = new Object();
        this.f166264c = new Object();
        this.f166266e = c24689g;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        NetworkTask networkTask = null;
        while (isRunning()) {
            try {
                synchronized (this.f166264c) {
                    try {
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f166265d = (C24686d) this.f166262a.take();
                networkTask = this.f166265d.f166233a;
                Executor executor = networkTask.getExecutor();
                this.f166266e.getClass();
                executor.execute(new RunnableC24690h(networkTask, this, new C24688f()));
                synchronized (this.f166264c) {
                    this.f166265d = null;
                    networkTask.onTaskFinished();
                    networkTask.onTaskRemoved();
                }
            } catch (InterruptedException unused) {
                synchronized (this.f166264c) {
                    try {
                        this.f166265d = null;
                        if (networkTask != null) {
                            networkTask.onTaskFinished();
                            networkTask.onTaskRemoved();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                synchronized (this.f166264c) {
                    try {
                        this.f166265d = null;
                        if (networkTask != null) {
                            networkTask.onTaskFinished();
                            networkTask.onTaskRemoved();
                        }
                        throw th3;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
    }

    public void startTask(NetworkTask networkTask) {
        synchronized (this.f166263b) {
            try {
                C24686d c24686d = new C24686d(networkTask);
                if (isRunning() && !this.f166262a.contains(c24686d) && !c24686d.equals(this.f166265d) && networkTask.onTaskAdded()) {
                    this.f166262a.offer(c24686d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void stopTasks() {
        synchronized (this.f166264c) {
            try {
                C24686d c24686d = this.f166265d;
                if (c24686d != null) {
                    c24686d.f166233a.onTaskRemoved();
                }
                ArrayList arrayList = new ArrayList(this.f166262a.size());
                this.f166262a.drainTo(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C24686d) it.next()).f166233a.onTaskRemoved();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
