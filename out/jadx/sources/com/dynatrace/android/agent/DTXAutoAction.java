package com.dynatrace.android.agent;

import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.ConfigurationPreset;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.intf.DTXActionListener;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.useraction.AppStartPlaceholderSegment;
import com.dynatrace.android.useraction.LifecyclePlaceholderSegment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class DTXAutoAction extends DTXActionImpl implements DTXActionListener {

    /* JADX INFO: renamed from: L */
    private static volatile DTXAutoAction f68469L;

    /* JADX INFO: renamed from: A */
    private volatile boolean f68471A;

    /* JADX INFO: renamed from: B */
    private volatile boolean f68472B;

    /* JADX INFO: renamed from: C */
    private volatile boolean f68473C;

    /* JADX INFO: renamed from: D */
    private boolean f68474D;

    /* JADX INFO: renamed from: E */
    private volatile Timer f68475E;

    /* JADX INFO: renamed from: F */
    private boolean f68476F;

    /* JADX INFO: renamed from: v */
    private volatile long f68477v;

    /* JADX INFO: renamed from: w */
    private volatile int f68478w;

    /* JADX INFO: renamed from: x */
    private volatile int f68479x;

    /* JADX INFO: renamed from: y */
    private volatile boolean f68480y;

    /* JADX INFO: renamed from: z */
    private volatile boolean f68481z;

    /* JADX INFO: renamed from: G */
    private static final String f68464G = Global.f68522a + "DTXAutoAction";

    /* JADX INFO: renamed from: H */
    static int f68465H = ConfigurationPreset.m61101a().f68588h;

    /* JADX INFO: renamed from: I */
    static int f68466I = ConfigurationPreset.m61101a().f68589i;

    /* JADX INFO: renamed from: J */
    static boolean f68467J = true;

    /* JADX INFO: renamed from: K */
    static UserActionModifier f68468K = null;

    /* JADX INFO: renamed from: M */
    private static List f68470M = Collections.synchronizedList(new ArrayList(5));

    /* JADX INFO: renamed from: com.dynatrace.android.agent.DTXAutoAction$3 */
    /* JADX INFO: loaded from: classes8.dex */
    static /* synthetic */ class C70153 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f68487a;

        static {
            int[] iArr = new int[EventType.values().length];
            f68487a = iArr;
            try {
                iArr[EventType.f68502j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68487a[EventType.f68503k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68487a[EventType.f68501i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f68487a[EventType.f68509q.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f68487a[EventType.f68510r.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f68487a[EventType.f68500h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    protected DTXAutoAction(String str, Session session, int i3) {
        super(str, EventType.f68498f, 0L, session, i3);
        this.f68477v = 0L;
        this.f68478w = 0;
        this.f68479x = 0;
        this.f68480y = false;
        this.f68481z = false;
        this.f68471A = false;
        this.f68472B = false;
        this.f68474D = false;
        this.f68475E = null;
        this.f68476F = false;
        Core.m60942a(str, 1, m60980m(), this, session, i3, new String[0]);
    }

    /* JADX INFO: renamed from: V */
    private synchronized void m61017V(DTXAutoAction dTXAutoAction, boolean z2) {
        if (f68469L == dTXAutoAction) {
            f68469L = null;
            if (z2 && dTXAutoAction != null) {
                f68470M.add(dTXAutoAction);
            }
        }
    }

    /* JADX INFO: renamed from: X */
    private void m61018X(Timer timer) {
        this.f68473C = this.f68472B;
        if (Global.f68523b) {
            Utility.m61509r(f68464G, "onUA: cancel timer=" + timer + " graceTimeOver=" + this.f68473C);
        }
        if (timer != null) {
            timer.cancel();
            timer.purge();
        }
    }

    /* JADX INFO: renamed from: Y */
    public static void m61019Y() {
        ArrayList arrayList;
        m61028m0(null);
        synchronized (f68470M) {
            arrayList = new ArrayList(f68470M);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((DTXAutoAction) it.next()).mo60995d();
            } catch (Exception e3) {
                if (Global.f68523b) {
                    Utility.m61512u(f68464G, "GAUA close all internal errors", e3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public static DTXAutoAction m61020Z(String str, Session session, int i3) {
        DTXAutoAction dTXAutoAction = new DTXAutoAction(str, session, i3);
        m61028m0(dTXAutoAction);
        if (Global.f68523b) {
            Utility.m61509r(f68464G, String.format("onUA: new GAUA %s @ %d", str, Long.valueOf(dTXAutoAction.m60984q())));
        }
        if (f68468K != null) {
            if (Global.f68523b) {
                Utility.m61509r(f68464G, "invoking the AUA modifier on the current auto action");
            }
            f68468K.m61061a(new ExposedUserAction(dTXAutoAction));
        }
        return dTXAutoAction;
    }

    /* JADX INFO: renamed from: a0 */
    public static DTXAutoAction m61021a0() {
        return f68469L;
    }

    /* JADX INFO: renamed from: b0 */
    private synchronized Timer m61022b0(boolean z2) {
        Timer timer;
        try {
            if (z2) {
                if (this.f68475E != null) {
                    m61018X(this.f68475E);
                }
                timer = new Timer(f68464G);
                this.f68475E = timer;
            } else {
                timer = this.f68475E;
                this.f68475E = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return timer;
    }

    /* JADX INFO: renamed from: c0 */
    private boolean m61023c0(Vector vector) {
        Iterator it = vector.iterator();
        while (it.hasNext()) {
            if (((CustomSegment) it.next()) instanceof LifecyclePlaceholderSegment) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d0 */
    private boolean m61024d0(CustomSegment customSegment) {
        switch (C70153.f68487a[customSegment.m60976i().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public void m61025f0(int i3) {
        int i4;
        this.f68473C = true;
        if (Global.f68523b) {
            Utility.m61509r(f68464G, String.format("onUA: onTimerPop for %s intv=%d WR=%d action=%d", m60978k(), Integer.valueOf(i3), Integer.valueOf(this.f68478w), Integer.valueOf(this.f68479x)));
        }
        if (!this.f68472B) {
            m61017V(this, true);
        }
        if (this.f68478w > 0 || this.f68479x > 0) {
            if (!this.f68472B) {
                this.f68472B = true;
                if (Global.f68523b) {
                    Utility.m61509r(f68464G, String.format("onUA: starting waiting period for %s", m60978k()));
                }
                long jM60983p = ((long) f68466I) - (m60983p() - m60984q());
                if (jM60983p > 1000) {
                    i4 = 1000;
                } else {
                    i4 = 100;
                    if (jM60983p < 0) {
                        jM60983p = 0;
                    }
                }
                long j3 = i4;
                m61027k0(j3, j3, Math.round(jM60983p / i4) - 1, true);
                return;
            }
            if (i3 > 0) {
                return;
            }
        }
        m61029W();
        if (Global.f68523b) {
            Utility.m61509r(f68464G, String.format("onUA: closing %s", m60978k()));
        }
        mo60995d();
    }

    /* JADX INFO: renamed from: h0 */
    public static void m61026h0(Configuration configuration) {
        f68465H = configuration.f68588h;
        f68466I = configuration.f68589i;
        f68467J = configuration.f68590j;
        f68468K = configuration.f68580A;
    }

    /* JADX INFO: renamed from: k0 */
    private void m61027k0(long j3, long j4, int i3, boolean z2) {
        if (Global.f68523b) {
            Utility.m61509r(f68464G, String.format("onUA: startTimer for %s delay=%dms period=%dms #period=%d", m60978k(), Long.valueOf(j3), Long.valueOf(j4), Integer.valueOf(i3)));
        }
        TimerTask timerTask = new TimerTask(i3, z2) { // from class: com.dynatrace.android.agent.DTXAutoAction.2

            /* JADX INFO: renamed from: b */
            int f68483b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ int f68484c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ boolean f68485d;

            {
                this.f68484c = i3;
                this.f68485d = z2;
                this.f68483b = i3;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                int i4 = this.f68483b;
                if (i4 > 0) {
                    this.f68483b = i4 - 1;
                    if (!this.f68485d) {
                        return;
                    }
                } else {
                    DTXAutoAction.this.m61029W();
                }
                DTXAutoAction.this.m61025f0(this.f68483b);
            }
        };
        for (int i4 = 3; i4 > 0; i4--) {
            try {
                m61022b0(true).schedule(timerTask, j3, j4);
                return;
            } catch (IllegalArgumentException unused) {
                return;
            } catch (IllegalStateException unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    private static synchronized DTXAutoAction m61028m0(DTXAutoAction dTXAutoAction) {
        DTXAutoAction dTXAutoAction2;
        dTXAutoAction2 = f68469L;
        f68469L = dTXAutoAction;
        if (dTXAutoAction2 != null) {
            f68470M.add(dTXAutoAction2);
        }
        return dTXAutoAction2;
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    /* JADX INFO: renamed from: I */
    protected WebReqTag mo61005I() {
        if (this.f68473C) {
            return null;
        }
        return super.mo61005I();
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    /* JADX INFO: renamed from: L */
    protected boolean mo61007L() {
        return super.mo61007L();
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl
    /* JADX INFO: renamed from: R */
    protected void mo61013R(CustomSegment customSegment) {
        if (customSegment == null) {
            return;
        }
        if (Global.f68523b) {
            Utility.m61509r(f68464G, String.format("onUA: add child %s to %s", customSegment.m60978k(), m60978k()));
        }
        int iMo60986s = customSegment.mo60986s();
        if (iMo60986s == 5) {
            this.f68479x++;
            this.f68481z = true;
            DTXActionImpl.m61000S(this);
        } else if (iMo60986s != 100 && iMo60986s != 110) {
            this.f68471A = m61024d0(customSegment);
        } else {
            this.f68478w++;
            this.f68480y = true;
        }
    }

    /* JADX INFO: renamed from: W */
    public void m61029W() {
        m61018X(m61022b0(false));
    }

    @Override // com.dynatrace.android.agent.intf.DTXActionListener
    /* JADX INFO: renamed from: a */
    public void mo61030a(DTXActionImpl dTXActionImpl) {
        if (m61004H().contains(dTXActionImpl)) {
            if (Global.f68523b) {
                Utility.m61509r(f68464G, String.format("onUA: child %s of %s done", dTXActionImpl.m60978k(), m60978k()));
            }
            m61031e0();
            this.f68479x--;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.DTXAction
    /* JADX INFO: renamed from: d */
    public void mo60995d() {
        m61029W();
        boolean z2 = true;
        this.f68472B = true;
        this.f68473C = true;
        boolean z3 = false;
        m61017V(this, false);
        f68470M.remove(this);
        if (Global.f68523b) {
            Utility.m61509r(f68464G, String.format("onUA: leave %s - abandon=%b WR=%b action=%b modified=%b eT=%d", m60978k(), Boolean.valueOf(this.f68474D), Boolean.valueOf(this.f68480y), Boolean.valueOf(this.f68481z), Boolean.valueOf(this.f68471A), Long.valueOf(this.f68477v)));
        }
        DTXActionImpl.m61001T(this);
        if (this.f68474D) {
            super.mo61011P(false);
            return;
        }
        if (((!this.f68480y && !this.f68481z) || this.f68477v <= 0) && !f68467J && !this.f68471A) {
            z2 = false;
        }
        if (!z2 || this.f68479x <= 0) {
            z3 = z2;
        } else {
            if (m60978k().equals("Loading " + AdkSettings.f68348l)) {
                Vector vectorM61004H = m61004H();
                if (vectorM61004H.size() <= 0 || m61023c0(vectorM61004H) || !(vectorM61004H.get(0) instanceof AppStartPlaceholderSegment)) {
                    z3 = z2;
                } else {
                    ((AppStartPlaceholderSegment) vectorM61004H.get(0)).m61646U();
                }
            } else {
                z3 = z2;
            }
        }
        super.mo61011P(z3);
    }

    @Override // com.dynatrace.android.agent.DTXActionImpl, com.dynatrace.android.agent.CustomSegment
    /* JADX INFO: renamed from: e */
    public StringBuilder mo60969e() {
        StringBuilder sb = new StringBuilder();
        sb.append("et=");
        sb.append(this.f68449j.m61049b());
        sb.append("&na=");
        sb.append(Utility.m61508q(m60978k()));
        sb.append("&it=");
        sb.append(Thread.currentThread().getId());
        sb.append("&ca=");
        sb.append(m60985r());
        sb.append("&pa=");
        sb.append(m60980m());
        sb.append("&s0=");
        sb.append(m60977j());
        sb.append("&t0=");
        sb.append(m60984q());
        sb.append("&s1=");
        sb.append(this.f68457o);
        sb.append("&t1=");
        sb.append(m60975h() - m60984q());
        sb.append("&mo=");
        sb.append(this.f68476F ? "1" : "0");
        return sb;
    }

    /* JADX INFO: renamed from: e0 */
    public synchronized void m61031e0() {
        if (m60988u()) {
            return;
        }
        this.f68477v = m60983p();
        if (Global.f68523b) {
            Utility.m61509r(f68464G, String.format("onUA: new eT=%d dur=%d", Long.valueOf(this.f68477v), Long.valueOf(this.f68477v - m60984q())));
        }
    }

    /* JADX INFO: renamed from: g0 */
    public int m61032g0(long j3) {
        if (m60988u()) {
            return this.f68478w;
        }
        if (this.f68478w > 0 && j3 == m60985r()) {
            m61031e0();
            this.f68478w--;
        }
        return this.f68478w;
    }

    /* JADX INFO: renamed from: i0 */
    public void m61033i0() {
        m61034j0(f68465H);
        m61031e0();
    }

    /* JADX INFO: renamed from: j0 */
    public void m61034j0(int i3) {
        m61029W();
        if (i3 <= 0) {
            new Thread() { // from class: com.dynatrace.android.agent.DTXAutoAction.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    DTXAutoAction.this.m61025f0(0);
                }
            }.start();
            return;
        }
        if (Global.f68523b) {
            Utility.m61509r(f68464G, String.format("onUA: start grace period for %s", m60978k()));
        }
        long j3 = i3;
        m61027k0(j3, j3, 0, false);
    }

    @Override // com.dynatrace.android.agent.CustomSegment
    /* JADX INFO: renamed from: l */
    protected long mo60979l() {
        if (this.f68480y || this.f68481z) {
            if (Global.f68523b) {
                Utility.m61509r(f68464G, String.format("onUA: use adjusted eT=%d dur=%d", Long.valueOf(this.f68477v), Long.valueOf(this.f68477v - m60984q())));
            }
            return this.f68477v;
        }
        if (this.f68477v <= 0) {
            return super.mo60979l();
        }
        if (Global.f68523b) {
            Utility.m61509r(f68464G, String.format("onUA (empty): use adjusted eT=%d dur=%d", Long.valueOf(this.f68477v), Long.valueOf(this.f68477v - m60984q())));
        }
        return this.f68477v;
    }

    /* JADX INFO: renamed from: l0 */
    public void m61035l0() {
        if (this.f68475E == null) {
            m61034j0(f68465H);
        }
    }
}
