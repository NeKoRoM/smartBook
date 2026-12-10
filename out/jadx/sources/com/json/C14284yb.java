package com.json;

import com.json.mediationsdk.logger.IronLog;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ironsource.yb */
/* JADX INFO: loaded from: classes5.dex */
public class C14284yb {

    /* JADX INFO: renamed from: e */
    public static final int f104678e = -1;

    /* JADX INFO: renamed from: a */
    private Runnable f104679a = new a();

    /* JADX INFO: renamed from: b */
    private int f104680b;

    /* JADX INFO: renamed from: c */
    private InterfaceC13857o f104681c;

    /* JADX INFO: renamed from: d */
    private C13952qk f104682d;

    /* JADX INFO: renamed from: com.ironsource.yb$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("loaded ads are expired");
            if (C14284yb.this.f104681c != null) {
                C14284yb.this.f104681c.mo95064b();
            }
        }
    }

    public C14284yb(int i3, InterfaceC13857o interfaceC13857o) {
        this.f104681c = interfaceC13857o;
        this.f104680b = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m99039a() {
        if (!m99041b() || this.f104682d == null) {
            return;
        }
        IronLog.INTERNAL.verbose("canceling expiration timer");
        this.f104682d.m97640e();
        this.f104682d = null;
    }

    /* JADX INFO: renamed from: a */
    public void m99040a(long j3) {
        if (m99041b()) {
            long millis = TimeUnit.MINUTES.toMillis(this.f104680b) - Math.max(j3, 0L);
            if (millis <= 0) {
                IronLog.INTERNAL.verbose("no delay - onAdExpired called");
                this.f104681c.mo95064b();
                return;
            }
            m99039a();
            this.f104682d = new C13952qk(millis, this.f104679a, true);
            Calendar calendar = Calendar.getInstance();
            calendar.add(14, (int) millis);
            IronLog.INTERNAL.verbose("loaded ads will expire on: " + calendar.getTime() + " in " + String.format(Locale.getDefault(), "%.2f", Double.valueOf((millis / 1000.0d) / 60.0d)) + " minutes");
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m99041b() {
        return this.f104680b > 0;
    }
}
