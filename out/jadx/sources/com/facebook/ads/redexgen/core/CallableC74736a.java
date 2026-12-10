package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6a */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class CallableC74736a implements Callable<Boolean> {
    public final BlockingQueue<Boolean> A00 = new LinkedBlockingQueue();
    public final /* synthetic */ C74786f A01;

    public CallableC74736a(C74786f c74786f, C74746b c74746b) {
        this.A01 = c74786f;
        new Handler(Looper.getMainLooper()).post(new C9240Zv(this, c74786f, c74746b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final Boolean call() throws Exception {
        return this.A00.take();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03(C74746b c74746b) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C8724RW c8724rwA05 = C8724RW.A05(this.A01.A04.A01());
        Uri uriA00 = AbstractC8325L5.A00(c74746b.A08);
        long jA0Q = c74746b.A00;
        if (jA0Q == -1) {
            jA0Q = C8187Im.A0Q(this.A01.A04);
        }
        c8724rwA05.A0G(uriA00, new C9239Zu(this, c74746b, jA0Q, jCurrentTimeMillis), jA0Q);
    }
}
