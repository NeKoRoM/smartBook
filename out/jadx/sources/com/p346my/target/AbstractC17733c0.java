package com.p346my.target;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.my.target.c0 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC17733c0 {

    /* JADX INFO: renamed from: a */
    public static final Executor f127922a = Executors.newFixedThreadPool(6);

    /* JADX INFO: renamed from: b */
    public static final Executor f127923b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c */
    public static final Executor f127924c = Executors.newFixedThreadPool(6);

    /* JADX INFO: renamed from: d */
    public static final Executor f127925d = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: e */
    public static final List f127926e = new ArrayList();

    /* JADX INFO: renamed from: f */
    public static final Handler f127927f = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: g */
    public static final Executor f127928g = new a();

    /* JADX INFO: renamed from: h */
    public static final AtomicBoolean f127929h = new AtomicBoolean();

    /* JADX INFO: renamed from: com.my.target.c0$a */
    /* JADX INFO: loaded from: classes10.dex */
    public class a implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            AbstractC17733c0.f127927f.post(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m116546a(Runnable runnable) {
        AtomicBoolean atomicBoolean = f127929h;
        if (!atomicBoolean.get()) {
            List list = f127926e;
            synchronized (list) {
                try {
                    if (!atomicBoolean.get()) {
                        list.add(runnable);
                        AbstractC17864ja.m117089b("AsyncCommand", "Can't use onAdLoadExecutor - sdk initialize not finished");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        f127924c.execute(runnable);
    }

    /* JADX INFO: renamed from: a */
    public static void m116547a(Runnable runnable, int i3) {
        f127927f.postDelayed(runnable, i3);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m116548a() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: b */
    public static void m116549b() {
        List list = f127926e;
        synchronized (list) {
            try {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    f127924c.execute((Runnable) it.next());
                }
                f127926e.clear();
                f127929h.set(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m116550b(Runnable runnable) {
        f127923b.execute(runnable);
    }

    /* JADX INFO: renamed from: c */
    public static void m116551c(Runnable runnable) {
        f127922a.execute(runnable);
    }

    /* JADX INFO: renamed from: d */
    public static void m116552d(Runnable runnable) {
        f127925d.execute(runnable);
    }

    /* JADX INFO: renamed from: e */
    public static void m116553e(Runnable runnable) {
        f127928g.execute(runnable);
    }
}
