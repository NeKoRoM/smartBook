package com.json.mediationsdk.logger;

import com.json.environment.thread.IronSourceThreadManager;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.logger.b */
/* JADX INFO: loaded from: classes13.dex */
public class C13777b extends IronSourceLogger {

    /* JADX INFO: renamed from: e */
    private static final String f101771e = "publisher";

    /* JADX INFO: renamed from: c */
    private LogListener f101772c;

    /* JADX INFO: renamed from: d */
    private boolean f101773d;

    /* JADX INFO: renamed from: com.ironsource.mediationsdk.logger.b$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f101774a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ IronSourceLogger.IronSourceTag f101775b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f101776c;

        a(String str, IronSourceLogger.IronSourceTag ironSourceTag, int i3) {
            this.f101774a = str;
            this.f101775b = ironSourceTag;
            this.f101776c = i3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C13777b.this.f101772c == null || this.f101774a == null) {
                return;
            }
            C13777b.this.f101772c.onLog(this.f101775b, this.f101774a, this.f101776c);
        }
    }

    private C13777b() {
        super("publisher");
    }

    public C13777b(LogListener logListener, int i3) {
        super("publisher", i3);
        this.f101772c = logListener;
        this.f101773d = false;
    }

    /* JADX INFO: renamed from: a */
    public void m96493a(LogListener logListener) {
        this.f101772c = logListener;
    }

    /* JADX INFO: renamed from: a */
    public void m96494a(boolean z2) {
        this.f101773d = z2;
    }

    @Override // com.json.mediationsdk.logger.IronSourceLogger
    public void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i3) {
        a aVar = new a(str, ironSourceTag, i3);
        if (this.f101773d) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(aVar);
        } else {
            IronSourceThreadManager.INSTANCE.postPublisherCallback(aVar);
        }
    }

    @Override // com.json.mediationsdk.logger.IronSourceLogger
    public void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        if (th != null) {
            log(ironSourceTag, th.getMessage(), 3);
        }
    }
}
