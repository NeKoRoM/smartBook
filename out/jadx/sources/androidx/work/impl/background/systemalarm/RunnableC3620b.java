package androidx.work.impl.background.systemalarm;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.b */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class RunnableC3620b implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ DelayMetCommandHandler f49022b;

    public /* synthetic */ RunnableC3620b(DelayMetCommandHandler delayMetCommandHandler) {
        this.f49022b = delayMetCommandHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f49022b.m42158h();
    }
}
