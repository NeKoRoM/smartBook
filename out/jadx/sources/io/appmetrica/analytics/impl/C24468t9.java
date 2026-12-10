package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.t9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C24468t9 {

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f165763a;

    /* JADX INFO: renamed from: b */
    public final C23846V9 f165764b;

    public C24468t9(Context context, String str) {
        this(new ReentrantLock(), new C23846V9(context, str));
    }

    public C24468t9(ReentrantLock reentrantLock, C23846V9 c23846v9) {
        this.f165763a = reentrantLock;
        this.f165764b = c23846v9;
    }

    /* JADX INFO: renamed from: a */
    public final void m145830a() {
        this.f165763a.lock();
        this.f165764b.m144666a();
    }

    /* JADX INFO: renamed from: b */
    public final void m145831b() {
        this.f165764b.m144667b();
        this.f165763a.unlock();
    }

    /* JADX INFO: renamed from: c */
    public final void m145832c() {
        C23846V9 c23846v9 = this.f165764b;
        synchronized (c23846v9) {
            c23846v9.m144667b();
            c23846v9.f163948a.delete();
        }
        this.f165763a.unlock();
    }
}
