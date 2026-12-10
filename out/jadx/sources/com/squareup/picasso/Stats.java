package com.squareup.picasso;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
class Stats {

    /* JADX INFO: renamed from: a */
    final HandlerThread f131136a;

    /* JADX INFO: renamed from: b */
    final Cache f131137b;

    /* JADX INFO: renamed from: c */
    final Handler f131138c;

    /* JADX INFO: renamed from: d */
    long f131139d;

    /* JADX INFO: renamed from: e */
    long f131140e;

    /* JADX INFO: renamed from: f */
    long f131141f;

    /* JADX INFO: renamed from: g */
    long f131142g;

    /* JADX INFO: renamed from: h */
    long f131143h;

    /* JADX INFO: renamed from: i */
    long f131144i;

    /* JADX INFO: renamed from: j */
    long f131145j;

    /* JADX INFO: renamed from: k */
    long f131146k;

    /* JADX INFO: renamed from: l */
    int f131147l;

    /* JADX INFO: renamed from: m */
    int f131148m;

    /* JADX INFO: renamed from: n */
    int f131149n;

    private static class StatsHandler extends Handler {

        /* JADX INFO: renamed from: a */
        private final Stats f131150a;

        StatsHandler(Looper looper, Stats stats) {
            super(looper);
            this.f131150a = stats;
        }

        @Override // android.os.Handler
        public void handleMessage(final Message message) {
            int i3 = message.what;
            if (i3 == 0) {
                this.f131150a.m119660j();
                return;
            }
            if (i3 == 1) {
                this.f131150a.m119661k();
                return;
            }
            if (i3 == 2) {
                this.f131150a.m119658h(message.arg1);
                return;
            }
            if (i3 == 3) {
                this.f131150a.m119659i(message.arg1);
            } else if (i3 != 4) {
                Picasso.f131019p.post(new Runnable() { // from class: com.squareup.picasso.Stats.StatsHandler.1
                    @Override // java.lang.Runnable
                    public void run() {
                        throw new AssertionError("Unhandled stats message." + message.what);
                    }
                });
            } else {
                this.f131150a.m119662l((Long) message.obj);
            }
        }
    }

    Stats(Cache cache) {
        this.f131137b = cache;
        HandlerThread handlerThread = new HandlerThread("Picasso-Stats", 10);
        this.f131136a = handlerThread;
        handlerThread.start();
        Utils.m119671h(handlerThread.getLooper());
        this.f131138c = new StatsHandler(handlerThread.getLooper(), this);
    }

    /* JADX INFO: renamed from: g */
    private static long m119650g(int i3, long j3) {
        return j3 / ((long) i3);
    }

    /* JADX INFO: renamed from: m */
    private void m119651m(Bitmap bitmap, int i3) {
        int iM119672i = Utils.m119672i(bitmap);
        Handler handler = this.f131138c;
        handler.sendMessage(handler.obtainMessage(i3, iM119672i, 0));
    }

    /* JADX INFO: renamed from: a */
    StatsSnapshot m119652a() {
        return new StatsSnapshot(this.f131137b.mo119541a(), this.f131137b.size(), this.f131139d, this.f131140e, this.f131141f, this.f131142g, this.f131143h, this.f131144i, this.f131145j, this.f131146k, this.f131147l, this.f131148m, this.f131149n, System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: b */
    void m119653b(Bitmap bitmap) {
        m119651m(bitmap, 2);
    }

    /* JADX INFO: renamed from: c */
    void m119654c(Bitmap bitmap) {
        m119651m(bitmap, 3);
    }

    /* JADX INFO: renamed from: d */
    void m119655d() {
        this.f131138c.sendEmptyMessage(0);
    }

    /* JADX INFO: renamed from: e */
    void m119656e() {
        this.f131138c.sendEmptyMessage(1);
    }

    /* JADX INFO: renamed from: f */
    void m119657f(long j3) {
        Handler handler = this.f131138c;
        handler.sendMessage(handler.obtainMessage(4, Long.valueOf(j3)));
    }

    /* JADX INFO: renamed from: h */
    void m119658h(long j3) {
        int i3 = this.f131148m + 1;
        this.f131148m = i3;
        long j4 = this.f131142g + j3;
        this.f131142g = j4;
        this.f131145j = m119650g(i3, j4);
    }

    /* JADX INFO: renamed from: i */
    void m119659i(long j3) {
        this.f131149n++;
        long j4 = this.f131143h + j3;
        this.f131143h = j4;
        this.f131146k = m119650g(this.f131148m, j4);
    }

    /* JADX INFO: renamed from: j */
    void m119660j() {
        this.f131139d++;
    }

    /* JADX INFO: renamed from: k */
    void m119661k() {
        this.f131140e++;
    }

    /* JADX INFO: renamed from: l */
    void m119662l(Long l2) {
        this.f131147l++;
        long jLongValue = this.f131141f + l2.longValue();
        this.f131141f = jLongValue;
        this.f131144i = m119650g(this.f131147l, jLongValue);
    }
}
