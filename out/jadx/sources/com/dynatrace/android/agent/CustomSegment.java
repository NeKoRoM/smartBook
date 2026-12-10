package com.dynatrace.android.agent;

import com.dynatrace.android.agent.crash.PlatformType;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes13.dex */
public class CustomSegment implements Segment {

    /* JADX INFO: renamed from: n */
    static AtomicInteger f68439n = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    protected String f68440a;

    /* JADX INFO: renamed from: b */
    protected long f68441b;

    /* JADX INFO: renamed from: c */
    protected long f68442c;

    /* JADX INFO: renamed from: d */
    protected long f68443d;

    /* JADX INFO: renamed from: e */
    protected boolean f68444e;

    /* JADX INFO: renamed from: f */
    protected boolean f68445f;

    /* JADX INFO: renamed from: g */
    protected int f68446g;

    /* JADX INFO: renamed from: h */
    protected Session f68447h;

    /* JADX INFO: renamed from: i */
    protected int f68448i;

    /* JADX INFO: renamed from: j */
    protected EventType f68449j;

    /* JADX INFO: renamed from: k */
    private String f68450k;

    /* JADX INFO: renamed from: l */
    private int f68451l;

    /* JADX INFO: renamed from: m */
    private long f68452m;

    /* JADX INFO: renamed from: com.dynatrace.android.agent.CustomSegment$1 */
    /* JADX INFO: loaded from: classes8.dex */
    static /* synthetic */ class C70121 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f68453a;

        static {
            int[] iArr = new int[EventType.values().length];
            f68453a = iArr;
            try {
                iArr[EventType.f68503k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68453a[EventType.f68501i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68453a[EventType.f68502j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f68453a[EventType.f68500h.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f68453a[EventType.f68512t.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f68453a[EventType.f68509q.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f68453a[EventType.f68513u.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public CustomSegment(String str, int i3, EventType eventType, long j3, Session session, int i4) {
        this.f68441b = -1L;
        this.f68442c = -1L;
        this.f68443d = 0L;
        this.f68444e = false;
        this.f68445f = true;
        this.f68450k = "";
        this.f68452m = 0L;
        this.f68447h = session;
        this.f68451l = i3;
        this.f68449j = eventType;
        long jM61327h = session.m61327h();
        this.f68441b = jM61327h;
        this.f68442c = jM61327h;
        this.f68443d = j3;
        this.f68452m = Utility.m61495d();
        this.f68446g = Utility.m61494c();
        this.f68448i = i4;
        this.f68444e = i3 != 5;
        m60991x(str);
        if (j3 == 0) {
            session.m61336u(TimeLineProvider.m61057a());
        }
    }

    public CustomSegment(String str, int i3, Session session, int i4) {
        this.f68441b = -1L;
        this.f68442c = -1L;
        this.f68443d = 0L;
        this.f68444e = false;
        this.f68445f = true;
        this.f68450k = "";
        this.f68452m = 0L;
        this.f68451l = i3;
        this.f68452m = Utility.m61495d();
        this.f68447h = session;
        this.f68448i = i4;
        m60991x(str);
    }

    /* JADX INFO: renamed from: g */
    private void m60970g(StringBuilder sb) {
        sb.append("&na=");
        sb.append(Utility.m61508q(m60978k()));
        sb.append("&it=");
        sb.append(Thread.currentThread().getId());
        sb.append("&pa=");
        sb.append(m60980m());
        sb.append("&s0=");
        sb.append(m60977j());
        sb.append("&t0=");
        sb.append(m60984q());
    }

    /* JADX INFO: renamed from: A */
    protected void m60971A() {
        long jMo60979l = mo60979l();
        if (jMo60979l > 0) {
            m60972B(jMo60979l);
        } else {
            m60972B(m60983p());
        }
    }

    /* JADX INFO: renamed from: B */
    protected void m60972B(long j3) {
        if (this.f68444e) {
            return;
        }
        this.f68442c = j3;
        this.f68444e = true;
        if (this.f68443d == 0) {
            this.f68447h.m61336u(TimeLineProvider.m61057a());
        }
    }

    /* JADX INFO: renamed from: b */
    protected void m60973b(StringBuilder sb, String str, String str2) {
        if (str2 != null) {
            sb.append(str);
            if (str2.isEmpty()) {
                return;
            }
            sb.append(str2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: e */
    public StringBuilder mo60969e() {
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(this.f68449j.m61049b());
        switch (C70121.f68453a[this.f68449j.ordinal()]) {
            case 1:
                m60970g(sb);
                sb.append("&vl=");
                sb.append(Utility.m61508q(this.f68440a));
                return sb;
            case 2:
                m60970g(sb);
                m60973b(sb, "&vl=", Utility.m61508q(this.f68440a));
                return sb;
            case 3:
                m60970g(sb);
                sb.append("&vl=");
                sb.append(Utility.m61508q(this.f68440a));
                return sb;
            case 4:
                m60970g(sb);
                return sb;
            case 5:
                m60970g(sb);
                return sb;
            case 6:
                m60970g(sb);
                sb.append("&ev=");
                sb.append(Utility.m61508q(this.f68440a));
                sb.append("&tt=");
                sb.append(PlatformType.CUSTOM.m61305a());
                return sb;
            case 7:
                sb.append("&na=");
                sb.append(Utility.m61508q(m60978k()));
                m60973b(sb, "&pl=", Utility.m61508q(this.f68440a));
                sb.append("&t0=");
                sb.append(m60984q());
                return sb;
            default:
                return sb;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m60974f() {
        this.f68445f = false;
        this.f68444e = true;
    }

    /* JADX INFO: renamed from: h */
    protected long m60975h() {
        return this.f68442c;
    }

    /* JADX INFO: renamed from: i */
    public EventType m60976i() {
        return this.f68449j;
    }

    /* JADX INFO: renamed from: j */
    public int m60977j() {
        return this.f68446g;
    }

    /* JADX INFO: renamed from: k */
    public String m60978k() {
        return this.f68450k;
    }

    /* JADX INFO: renamed from: l */
    protected long mo60979l() {
        return 0L;
    }

    /* JADX INFO: renamed from: m */
    public long m60980m() {
        return this.f68443d;
    }

    /* JADX INFO: renamed from: n */
    public int m60981n() {
        return this.f68448i;
    }

    /* JADX INFO: renamed from: o */
    public Session m60982o() {
        return this.f68447h;
    }

    /* JADX INFO: renamed from: p */
    protected long m60983p() {
        return this.f68447h.m61327h();
    }

    /* JADX INFO: renamed from: q */
    public long m60984q() {
        return this.f68441b;
    }

    /* JADX INFO: renamed from: r */
    public long m60985r() {
        return this.f68452m;
    }

    /* JADX INFO: renamed from: s */
    protected int mo60986s() {
        return this.f68451l;
    }

    /* JADX INFO: renamed from: t */
    public boolean m60987t() {
        return this.f68445f;
    }

    /* JADX INFO: renamed from: u */
    public boolean m60988u() {
        return this.f68444e;
    }

    /* JADX INFO: renamed from: v */
    protected boolean m60989v() {
        String str = this.f68450k;
        return str == null || str.isEmpty();
    }

    /* JADX INFO: renamed from: w */
    public void m60990w(int i3) {
        this.f68446g = i3;
    }

    /* JADX INFO: renamed from: x */
    protected void m60991x(String str) {
        if (str == null) {
            this.f68450k = "";
        } else {
            this.f68450k = Utility.m61506o(str, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
        }
    }

    /* JADX INFO: renamed from: y */
    protected void m60992y(long j3) {
        this.f68443d = j3;
    }

    /* JADX INFO: renamed from: z */
    public void m60993z(long j3) {
        this.f68441b = j3;
    }
}
