package com.google.firebase.database.connection;

import com.google.firebase.database.logging.Logger;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectionContext {

    /* JADX INFO: renamed from: a */
    private final ScheduledExecutorService f90138a;

    /* JADX INFO: renamed from: b */
    private final ConnectionTokenProvider f90139b;

    /* JADX INFO: renamed from: c */
    private final ConnectionTokenProvider f90140c;

    /* JADX INFO: renamed from: d */
    private final Logger f90141d;

    /* JADX INFO: renamed from: e */
    private final boolean f90142e;

    /* JADX INFO: renamed from: f */
    private final String f90143f;

    /* JADX INFO: renamed from: g */
    private final String f90144g;

    /* JADX INFO: renamed from: h */
    private final String f90145h;

    /* JADX INFO: renamed from: i */
    private final String f90146i;

    public ConnectionContext(Logger logger, ConnectionTokenProvider connectionTokenProvider, ConnectionTokenProvider connectionTokenProvider2, ScheduledExecutorService scheduledExecutorService, boolean z2, String str, String str2, String str3, String str4) {
        this.f90141d = logger;
        this.f90139b = connectionTokenProvider;
        this.f90140c = connectionTokenProvider2;
        this.f90138a = scheduledExecutorService;
        this.f90142e = z2;
        this.f90143f = str;
        this.f90144g = str2;
        this.f90145h = str3;
        this.f90146i = str4;
    }

    /* JADX INFO: renamed from: a */
    public ConnectionTokenProvider m83917a() {
        return this.f90140c;
    }

    /* JADX INFO: renamed from: b */
    public String m83918b() {
        return this.f90145h;
    }

    /* JADX INFO: renamed from: c */
    public ConnectionTokenProvider m83919c() {
        return this.f90139b;
    }

    /* JADX INFO: renamed from: d */
    public String m83920d() {
        return this.f90143f;
    }

    /* JADX INFO: renamed from: e */
    public ScheduledExecutorService m83921e() {
        return this.f90138a;
    }

    /* JADX INFO: renamed from: f */
    public Logger m83922f() {
        return this.f90141d;
    }

    /* JADX INFO: renamed from: g */
    public String m83923g() {
        return this.f90146i;
    }

    /* JADX INFO: renamed from: h */
    public String m83924h() {
        return this.f90144g;
    }

    /* JADX INFO: renamed from: i */
    public boolean m83925i() {
        return this.f90142e;
    }
}
