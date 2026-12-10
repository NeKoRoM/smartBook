package com.mbridge.msdk.foundation.same.p258e;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.e.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC16412a implements Runnable {

    /* JADX INFO: renamed from: id */
    public static long f123173id;
    public a mListener;
    public b mState = b.READY;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.e.a$a */
    /* JADX INFO: loaded from: classes8.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo111689a(b bVar);
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.e.a$b */
    /* JADX INFO: loaded from: classes7.dex */
    public enum b {
        READY,
        RUNNING,
        PAUSE,
        CANCEL,
        FINISH
    }

    public AbstractRunnableC16412a() {
        f123173id++;
    }

    private void setState(b bVar) {
        this.mState = bVar;
        a aVar = this.mListener;
        if (aVar != null) {
            aVar.mo111689a(bVar);
        }
    }

    public final void cancel() {
        b bVar = this.mState;
        b bVar2 = b.CANCEL;
        if (bVar != bVar2) {
            setState(bVar2);
            cancelTask();
        }
    }

    public abstract void cancelTask();

    public final long getId() {
        return f123173id;
    }

    public b getState() {
        return this.mState;
    }

    public abstract void pauseTask(boolean z2);

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.mState == b.READY) {
                setState(b.RUNNING);
                runTask();
                setState(b.FINISH);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public abstract void runTask();

    public void setOnStateChangeListener(a aVar) {
        this.mListener = aVar;
    }

    public final void setPause(boolean z2) {
        b bVar = this.mState;
        b bVar2 = b.PAUSE;
        if (bVar == bVar2 || bVar == b.CANCEL || bVar == b.FINISH) {
            return;
        }
        if (z2) {
            setState(bVar2);
        } else {
            setState(b.RUNNING);
        }
        pauseTask(z2);
    }
}
