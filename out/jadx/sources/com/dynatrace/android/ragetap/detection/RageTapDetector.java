package com.dynatrace.android.ragetap.detection;

import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class RageTapDetector {

    /* JADX INFO: renamed from: m */
    private static final String f69095m = Global.f68522a + "RageTapDetector";

    /* JADX INFO: renamed from: a */
    private final List f69096a;

    /* JADX INFO: renamed from: b */
    private final ScheduledExecutorService f69097b;

    /* JADX INFO: renamed from: d */
    private final TimeLineProvider f69099d;

    /* JADX INFO: renamed from: e */
    private Session f69100e;

    /* JADX INFO: renamed from: f */
    private RageTapRules f69101f;

    /* JADX INFO: renamed from: j */
    private ScheduledFuture f69105j;

    /* JADX INFO: renamed from: k */
    private long f69106k;

    /* JADX INFO: renamed from: g */
    private TapData f69102g = null;

    /* JADX INFO: renamed from: h */
    private TapData f69103h = null;

    /* JADX INFO: renamed from: i */
    private int f69104i = 0;

    /* JADX INFO: renamed from: l */
    private boolean f69107l = false;

    /* JADX INFO: renamed from: c */
    private final Runnable f69098c = new Runnable() { // from class: com.dynatrace.android.ragetap.detection.RageTapDetector.1
        @Override // java.lang.Runnable
        public void run() {
            RageTapDetector.this.m61631e();
        }
    };

    public RageTapDetector(List list, ScheduledExecutorService scheduledExecutorService, TimeLineProvider timeLineProvider) {
        this.f69096a = Collections.unmodifiableList(list);
        this.f69097b = scheduledExecutorService;
        this.f69099d = timeLineProvider;
    }

    /* JADX INFO: renamed from: b */
    private void m61624b(boolean z2) {
        if (this.f69107l) {
            if (this.f69101f.m61636e(this.f69104i)) {
                RageTap rageTap = new RageTap(this.f69102g, this.f69103h, this.f69104i);
                if (Global.f68523b) {
                    Utility.m61509r(f69095m, "rage tap detected: " + rageTap);
                }
                Iterator it = this.f69096a.iterator();
                while (it.hasNext()) {
                    ((RageTapListener) it.next()).mo61435a(this.f69100e, rageTap, z2);
                }
            }
            m61626g();
        }
    }

    /* JADX INFO: renamed from: f */
    private void m61625f(TapData tapData) {
        if (this.f69100e.m61328i() > tapData.m61637a().m61639a()) {
            if (Global.f68523b) {
                Utility.m61509r(f69095m, "discard tap because it partially occurred outside of the session");
            }
            m61626g();
        } else {
            this.f69102g = tapData;
            this.f69103h = tapData;
            this.f69104i = 1;
        }
    }

    /* JADX INFO: renamed from: g */
    private void m61626g() {
        ScheduledFuture scheduledFuture = this.f69105j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f69105j = null;
        }
        this.f69102g = null;
        this.f69103h = null;
        this.f69104i = 0;
    }

    /* JADX INFO: renamed from: h */
    private ScheduledFuture m61627h() {
        return this.f69097b.schedule(this.f69098c, this.f69106k, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m61628a() {
        m61624b(true);
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m61629c(Session session) {
        try {
            if (this.f69107l) {
                m61624b(false);
            }
            this.f69100e = session;
            this.f69101f = new RageTapRules(session.m61326g());
            this.f69106k = session.m61326g().m61150e();
            this.f69107l = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m61630d(TapData tapData) {
        try {
            if (this.f69107l) {
                if (Global.f68523b) {
                    Utility.m61509r(f69095m, "register tap: " + tapData);
                }
                if (this.f69101f.m61633b(tapData)) {
                    if (Global.f68523b) {
                        Utility.m61509r(f69095m, "tap exceeds click duration");
                    }
                    m61628a();
                    return;
                }
                if (this.f69102g == null) {
                    m61625f(tapData);
                    return;
                }
                if (this.f69101f.m61635d(this.f69103h, tapData)) {
                    if (Global.f68523b) {
                        Utility.m61509r(f69095m, "tap exceeds timespan difference");
                    }
                    m61628a();
                    m61625f(tapData);
                    return;
                }
                if (this.f69101f.m61632a(this.f69103h, tapData)) {
                    if (Global.f68523b) {
                        Utility.m61509r(f69095m, "tap exceeds dispersion radius");
                    }
                    m61628a();
                    m61625f(tapData);
                    return;
                }
                this.f69103h = tapData;
                int i3 = this.f69104i + 1;
                this.f69104i = i3;
                if (this.f69101f.m61636e(i3)) {
                    ScheduledFuture scheduledFuture = this.f69105j;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f69105j = m61627h();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m61631e() {
        try {
            if (this.f69102g == null) {
                return;
            }
            if (this.f69101f.m61634c(this.f69103h, this.f69099d.m61059c())) {
                if (Global.f68523b) {
                    Utility.m61509r(f69095m, "timespan difference exceeded");
                }
                m61628a();
            } else {
                ScheduledFuture scheduledFuture = this.f69105j;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.f69105j = m61627h();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
