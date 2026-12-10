package com.google.firebase.installations.remote;

import com.google.firebase.installations.Utils;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
class RequestLimiter {

    /* JADX INFO: renamed from: d */
    private static final long f91095d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e */
    private static final long f91096e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a */
    private final Utils f91097a = Utils.m85121c();

    /* JADX INFO: renamed from: b */
    private long f91098b;

    /* JADX INFO: renamed from: c */
    private int f91099c;

    RequestLimiter() {
    }

    /* JADX INFO: renamed from: a */
    private synchronized long m85211a(int i3) {
        if (m85212c(i3)) {
            return (long) Math.min(Math.pow(2.0d, this.f91099c) + this.f91097a.m85127e(), f91096e);
        }
        return f91095d;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m85212c(int i3) {
        return i3 == 429 || (i3 >= 500 && i3 < 600);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m85213d(int i3) {
        return (i3 >= 200 && i3 < 300) || i3 == 401 || i3 == 404;
    }

    /* JADX INFO: renamed from: e */
    private synchronized void m85214e() {
        this.f91099c = 0;
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m85215b() {
        return this.f91099c == 0 || this.f91097a.m85125a() > this.f91098b;
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m85216f(int i3) {
        if (m85213d(i3)) {
            m85214e();
            return;
        }
        this.f91099c++;
        this.f91098b = this.f91097a.m85125a() + m85211a(i3);
    }
}
