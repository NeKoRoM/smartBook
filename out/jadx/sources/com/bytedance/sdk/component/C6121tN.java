package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.GuardedBy;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.bytedance.sdk.component.tN */
/* JADX INFO: loaded from: classes12.dex */
public class C6121tN {

    /* JADX INFO: renamed from: Sg */
    @GuardedBy
    private static volatile Handler f64616Sg;
    private static final Object YFl = new Object();

    /* JADX INFO: renamed from: tN */
    @GuardedBy
    private static final LinkedList<Runnable> f64617tN = new LinkedList<>();
    private static Object AlY = new Object();

    /* JADX INFO: renamed from: com.bytedance.sdk.component.tN$YFl */
    private static class YFl extends Handler {
        YFl(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    C6121tN.m57459tN();
                } catch (OutOfMemoryError unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    private static Handler m57458Sg() {
        Handler handler;
        if (f64616Sg != null) {
            return f64616Sg;
        }
        synchronized (YFl) {
            try {
                if (f64616Sg == null) {
                    HandlerThread handlerThread = new HandlerThread("queued-work-looper", -2);
                    handlerThread.start();
                    f64616Sg = new YFl(handlerThread.getLooper());
                }
                handler = f64616Sg;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static void YFl(Runnable runnable, boolean z2) {
        try {
            Handler handlerM57458Sg = m57458Sg();
            synchronized (YFl) {
                try {
                    f64617tN.add(runnable);
                    if (z2) {
                        handlerM57458Sg.sendEmptyMessageDelayed(1, 100L);
                    } else {
                        handlerM57458Sg.sendEmptyMessage(1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (OutOfMemoryError unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public static void m57459tN() {
        LinkedList linkedList;
        synchronized (AlY) {
            try {
                synchronized (YFl) {
                    LinkedList<Runnable> linkedList2 = f64617tN;
                    linkedList = (LinkedList) linkedList2.clone();
                    linkedList2.clear();
                    m57458Sg().removeMessages(1);
                }
                if (linkedList.size() > 0) {
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
