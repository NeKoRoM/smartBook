package com.p346my.target;

import android.os.Handler;
import android.os.Looper;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.my.target.y8 */
/* JADX INFO: loaded from: classes12.dex */
public final class C18124y8 implements Closeable {

    /* JADX INFO: renamed from: d */
    public static final C18124y8 f129618d = new C18124y8(1000);

    /* JADX INFO: renamed from: e */
    public static final Handler f129619e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public final int f129620a;

    /* JADX INFO: renamed from: b */
    public final WeakHashMap f129621b = new WeakHashMap();

    /* JADX INFO: renamed from: c */
    public final Runnable f129622c = new Runnable() { // from class: com.my.target.nf
        @Override // java.lang.Runnable
        public final void run() {
            this.f128679b.m118364b();
        }
    };

    public C18124y8(int i3) {
        this.f129620a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static C18124y8 m118361a(int i3) {
        return new C18124y8(i3);
    }

    /* JADX INFO: renamed from: a */
    public final void m118362a() {
        f129619e.postDelayed(this.f129622c, this.f129620a);
    }

    /* JADX INFO: renamed from: a */
    public void m118363a(Runnable runnable) {
        synchronized (this) {
            try {
                int size = this.f129621b.size();
                if (this.f129621b.put(runnable, Boolean.TRUE) == null && size == 0) {
                    m118362a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118364b() {
        synchronized (this) {
            try {
                Iterator it = new ArrayList(this.f129621b.keySet()).iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                if (this.f129621b.keySet().size() > 0) {
                    m118362a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118365b(Runnable runnable) {
        synchronized (this) {
            try {
                this.f129621b.remove(runnable);
                if (this.f129621b.size() == 0) {
                    f129619e.removeCallbacks(this.f129622c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f129621b.clear();
        f129619e.removeCallbacks(this.f129622c);
    }
}
