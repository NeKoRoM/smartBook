package io.appmetrica.analytics.impl;

import android.os.Debug;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.d */
/* JADX INFO: loaded from: classes7.dex */
public final class C24037d extends Thread {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f164565a = new AtomicBoolean(true);

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24063e f164566b;

    public C24037d(C24063e c24063e) {
        this.f164566b = c24063e;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (!isInterrupted() && this.f164565a.get()) {
            this.f164566b.f164624e.set(false);
            C24063e c24063e = this.f164566b;
            c24063e.f164622c.postAtFrontOfQueue(c24063e.f164625f);
            int i3 = this.f164566b.f164621b.get();
            while (i3 > 0) {
                try {
                    Thread.sleep(C24063e.f164618g);
                    if (this.f164566b.f164624e.get()) {
                        break;
                    } else {
                        i3--;
                    }
                } catch (InterruptedException unused) {
                    return;
                }
            }
            if (i3 == 0 && !Debug.isDebuggerConnected()) {
                Iterator it = this.f164566b.f164620a.iterator();
                while (it.hasNext()) {
                    ((InterfaceC24010c) it.next()).onAppNotResponding();
                }
            }
            while (!this.f164566b.f164624e.get()) {
                try {
                    Thread.sleep(C24063e.f164618g);
                } catch (InterruptedException unused2) {
                    return;
                }
            }
        }
    }
}
