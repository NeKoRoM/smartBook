package com.json;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.sdk.SegmentListener;
import java.util.Date;

/* JADX INFO: renamed from: com.ironsource.rk */
/* JADX INFO: loaded from: classes10.dex */
public class C13989rk implements SegmentListener {

    /* JADX INFO: renamed from: a */
    private SegmentListener f102871a;

    /* JADX INFO: renamed from: b */
    private final b f102872b;

    /* JADX INFO: renamed from: c */
    protected long f102873c;

    /* JADX INFO: renamed from: com.ironsource.rk$b */
    /* JADX INFO: loaded from: classes5.dex */
    private class b extends Thread {

        /* JADX INFO: renamed from: a */
        private Handler f102874a;

        private b() {
        }

        /* JADX INFO: renamed from: a */
        public Handler m97756a() {
            return this.f102874a;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            this.f102874a = new Handler();
            Looper.loop();
        }
    }

    public C13989rk() {
        b bVar = new b();
        this.f102872b = bVar;
        bVar.start();
        this.f102873c = new Date().getTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m97752a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f102871a.onSegmentReceived(str);
    }

    /* JADX INFO: renamed from: a */
    public void m97753a(SegmentListener segmentListener) {
        this.f102871a = segmentListener;
    }

    /* JADX INFO: renamed from: a */
    protected void m97754a(Runnable runnable) {
        Handler handlerM97756a;
        b bVar = this.f102872b;
        if (bVar == null || (handlerM97756a = bVar.m97756a()) == null) {
            return;
        }
        handlerM97756a.post(runnable);
    }

    /* JADX INFO: renamed from: a */
    protected boolean m97755a(Object obj) {
        return (obj == null || this.f102872b == null) ? false : true;
    }

    @Override // com.json.mediationsdk.sdk.SegmentListener
    public void onSegmentReceived(final String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, "onSegmentReceived(" + str + ")", 1);
        if (m97755a((Object) this.f102871a)) {
            m97754a(new Runnable() { // from class: com.ironsource.n00
                @Override // java.lang.Runnable
                public final void run() {
                    this.f102209b.m97752a(str);
                }
            });
        }
    }
}
