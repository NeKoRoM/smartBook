package com.pgl.ssdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.pgl.ssdk.Q */
/* JADX INFO: loaded from: classes14.dex */
public class HandlerC18306Q extends Handler {

    /* JADX INFO: renamed from: a */
    protected WeakReference<a> f130471a;

    /* JADX INFO: renamed from: com.pgl.ssdk.Q$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m119240a(Message message);
    }

    public HandlerC18306Q(Looper looper, a aVar) {
        super(looper);
        if (aVar != null) {
            this.f130471a = new WeakReference<>(aVar);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar;
        WeakReference<a> weakReference = this.f130471a;
        if (weakReference == null || (aVar = weakReference.get()) == null || message == null) {
            return;
        }
        aVar.m119240a(message);
    }
}
