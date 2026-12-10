package com.dynatrace.android.agent;

import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.intf.DTXActionListener;
import com.dynatrace.android.agent.util.Utility;
import com.json.InterfaceC13347c3;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes12.dex */
public class DTXActionImpl extends CustomSegment implements DTXAction {

    /* JADX INFO: renamed from: s */
    private static final String f68454s = Global.f68522a + "DTXActionImpl";

    /* JADX INFO: renamed from: t */
    private static CopyOnWriteArrayList f68455t = null;

    /* JADX INFO: renamed from: u */
    private static ConcurrentHashMap f68456u = new ConcurrentHashMap();

    /* JADX INFO: renamed from: o */
    protected int f68457o;

    /* JADX INFO: renamed from: p */
    protected Vector f68458p;

    /* JADX INFO: renamed from: q */
    protected DTXActionImpl f68459q;

    /* JADX INFO: renamed from: r */
    int f68460r;

    /* JADX INFO: loaded from: classes.dex */
    private class ActionLeaveNotification extends Thread {

        /* JADX INFO: renamed from: b */
        private ArrayList f68461b;

        /* JADX INFO: renamed from: c */
        private DTXActionImpl f68462c;

        ActionLeaveNotification(ArrayList arrayList, DTXActionImpl dTXActionImpl) {
            this.f68461b = arrayList;
            this.f68462c = dTXActionImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m61015b() {
            Iterator it = this.f68461b.iterator();
            while (it.hasNext()) {
                ((DTXActionListener) it.next()).mo61030a(this.f68462c);
            }
            this.f68461b.clear();
            this.f68461b = null;
            this.f68462c = null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m61015b();
        }
    }

    protected DTXActionImpl(String str, EventType eventType, long j3, Session session, int i3) {
        super(str, 5, eventType, j3, session, i3);
        this.f68457o = -1;
        this.f68458p = new Vector();
        this.f68459q = null;
        this.f68460r = 0;
        if (Global.f68523b) {
            Utility.m61509r(f68454s, "New action " + str);
        }
        if (m60989v()) {
            if (Global.f68523b) {
                Utility.m61509r(f68454s, "The action name is null or empty hence this action will be deactivated");
            }
            m60974f();
        }
    }

    /* JADX INFO: renamed from: D */
    private void m60996D(String str, int i3, String... strArr) {
        CustomSegment customSegmentM60942a;
        if (mo61007L() && (customSegmentM60942a = Core.m60942a(str, i3, m60985r(), null, this.f68447h, this.f68448i, strArr)) != null) {
            m61002C(customSegmentM60942a);
        }
    }

    /* JADX INFO: renamed from: E */
    static void m60997E(CustomSegment customSegment) {
        Configuration configurationM60859c = AdkSettings.m60857e().m60859c();
        if (configurationM60859c == null || configurationM60859c.f68584d != AgentMode.SAAS) {
            Vector vector = (Vector) f68456u.get(Long.valueOf(Thread.currentThread().getId()));
            if (vector == null) {
                vector = new Vector();
                f68456u.put(Long.valueOf(Thread.currentThread().getId()), vector);
            }
            vector.add(customSegment);
        }
    }

    /* JADX INFO: renamed from: G */
    protected static DTXAction m60998G(String str, DTXAction dTXAction) {
        Session sessionM61317c;
        int i3;
        long jM60985r;
        DTXActionImpl dTXActionImpl = dTXAction instanceof DTXActionImpl ? (DTXActionImpl) dTXAction : null;
        if (dTXActionImpl == null || dTXActionImpl.m60988u()) {
            sessionM61317c = Session.m61317c(false);
            i3 = AdkSettings.m60857e().f68353c;
            jM60985r = 0;
        } else {
            jM60985r = dTXActionImpl.m60985r();
            sessionM61317c = dTXActionImpl.f68447h;
            i3 = dTXActionImpl.f68448i;
        }
        DTXActionImpl dTXActionImpl2 = new DTXActionImpl(str, EventType.f68497d, jM60985r, sessionM61317c, i3);
        if (dTXActionImpl != null && dTXActionImpl.m61010O()) {
            dTXActionImpl2.m60974f();
        }
        if (jM60985r != 0) {
            dTXActionImpl2.f68459q = dTXActionImpl;
            dTXActionImpl2.f68460r = dTXActionImpl.f68460r + 1;
            dTXActionImpl.m61002C(dTXActionImpl2);
            if (dTXActionImpl2.f68460r >= 10) {
                if (Global.f68523b) {
                    Utility.m61514w(f68454s, String.format("Maximum depth of actions reached (10). Discarding creation of '%s'", dTXActionImpl2.m60978k()));
                }
                return dTXActionImpl2;
            }
        }
        ActionThreadLocal.m60850a(dTXActionImpl2);
        Core.m60942a(str, 1, jM60985r, dTXActionImpl2, sessionM61317c, i3, new String[0]);
        return dTXActionImpl2;
    }

    /* JADX INFO: renamed from: K */
    static Vector m60999K() {
        Configuration configurationM60859c = AdkSettings.m60857e().m60859c();
        if (configurationM60859c == null || configurationM60859c.f68584d != AgentMode.SAAS) {
            return (Vector) f68456u.remove(Long.valueOf(Thread.currentThread().getId()));
        }
        return null;
    }

    /* JADX INFO: renamed from: S */
    static void m61000S(DTXActionListener dTXActionListener) {
        if (dTXActionListener == null) {
            return;
        }
        if (f68455t == null) {
            f68455t = new CopyOnWriteArrayList();
        }
        if (f68455t.indexOf(dTXActionListener) >= 0) {
            return;
        }
        f68455t.add(dTXActionListener);
    }

    /* JADX INFO: renamed from: T */
    static void m61001T(DTXActionListener dTXActionListener) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (dTXActionListener == null || (copyOnWriteArrayList = f68455t) == null) {
            return;
        }
        copyOnWriteArrayList.remove(dTXActionListener);
    }

    /* JADX INFO: renamed from: C */
    public final void m61002C(CustomSegment customSegment) {
        if (customSegment == null || !customSegment.m60987t()) {
            return;
        }
        this.f68458p.add(customSegment);
        mo61013R(customSegment);
    }

    /* JADX INFO: renamed from: F */
    protected void m61003F() {
        Vector<CustomSegment> vectorM60999K = m60999K();
        if (vectorM60999K == null) {
            return;
        }
        for (CustomSegment customSegment : vectorM60999K) {
            if (customSegment.m60984q() > m60984q() && customSegment.m60984q() < m60975h()) {
                if (Global.f68523b) {
                    Utility.m61509r(f68454s, String.format("%s adopting %s tagId=%s", m60978k(), customSegment.m60978k(), Long.valueOf(customSegment.m60985r())));
                }
                customSegment.m60992y(m60985r());
                m61002C(customSegment);
            } else if (Global.f68523b) {
                Utility.m61509r(f68454s, String.format("%s not adopting %s tagId=%s", m60978k(), customSegment.m60978k(), Long.valueOf(customSegment.m60985r())));
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public Vector m61004H() {
        Vector vector;
        synchronized (this.f68458p) {
            vector = new Vector(this.f68458p);
        }
        return vector;
    }

    /* JADX INFO: renamed from: I */
    protected WebReqTag mo61005I() {
        if (mo61007L() && this.f68447h.m61325f().m61145e(EventType.f68508p)) {
            return new WebReqTag(m60985r(), this.f68448i, this.f68447h);
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    public int m61006J() {
        return this.f68460r;
    }

    /* JADX INFO: renamed from: L */
    protected boolean mo61007L() {
        if (m60988u()) {
            return false;
        }
        if (this.f68460r < 10) {
            return Dynatrace.m61039d();
        }
        if (Global.f68523b) {
            Utility.m61514w(f68454s, String.format("Maximum depth of actions reached (10). Discarding creation of '%s'", m60978k()));
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    WebReqTag m61008M() {
        WebReqTag webReqTagMo61005I = mo61005I();
        if (webReqTagMo61005I == null) {
            return null;
        }
        m61002C(new CustomSegment(webReqTagMo61005I.toString(), InterfaceC13347c3.d.b.f99517h, EventType.f68516x, m60985r(), this.f68447h, this.f68448i));
        return webReqTagMo61005I;
    }

    /* JADX INFO: renamed from: N */
    WebReqTag m61009N(HttpURLConnection httpURLConnection) {
        WebReqTag webReqTagM61008M;
        if (httpURLConnection == null || (webReqTagM61008M = m61008M()) == null) {
            return null;
        }
        try {
            httpURLConnection.setRequestProperty(Dynatrace.m61040e(), webReqTagM61008M.toString());
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61511t(f68454s, e3.toString());
            }
        }
        return webReqTagM61008M;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m61010O() {
        return m60988u();
    }

    /* JADX INFO: renamed from: P */
    protected void mo61011P(boolean z2) {
        if (m60988u()) {
            if (Global.f68523b) {
                Utility.m61509r(f68454s, String.format("Action %s is already closed", m60978k()));
                return;
            }
            return;
        }
        if (Global.f68523b) {
            Utility.m61509r(f68454s, String.format("Action %s closing ... saving=%b", m60978k(), Boolean.valueOf(z2)));
        }
        ActionThreadLocal.m60853d(this);
        boolean zMo61007L = mo61007L();
        if (zMo61007L) {
            this.f68442c = this.f68447h.m61327h();
            m61003F();
            m61012Q(z2);
            this.f68457o = Utility.m61494c();
            if (z2) {
                Core.m60942a(m60978k(), 2, m60980m(), this, this.f68447h, this.f68448i, new String[0]);
            } else {
                m60971A();
                Core.m60953l(this);
            }
        } else {
            m61012Q(false);
            m60971A();
            Core.m60953l(this);
        }
        if (f68455t != null) {
            ActionLeaveNotification actionLeaveNotification = new ActionLeaveNotification(new ArrayList(f68455t), this);
            if (CrashReporter.m60964c()) {
                actionLeaveNotification.m61015b();
            } else {
                actionLeaveNotification.start();
            }
        }
        if (Global.f68523b) {
            String str = f68454s;
            String strM60978k = m60978k();
            Boolean boolValueOf = Boolean.valueOf(z2);
            Boolean boolValueOf2 = Boolean.valueOf(zMo61007L);
            CopyOnWriteArrayList copyOnWriteArrayList = f68455t;
            Utility.m61509r(str, String.format("Action %s closed: shouldSave=%b rc=%b listener=%d", strM60978k, boolValueOf, boolValueOf2, Integer.valueOf(copyOnWriteArrayList == null ? 0 : copyOnWriteArrayList.size())));
            if (zMo61007L) {
                return;
            }
            Utility.m61514w(str, String.format("Discard %s tagId=%d capture state=%b", m60978k(), Long.valueOf(m60985r()), Boolean.valueOf(zMo61007L)));
        }
    }

    /* JADX INFO: renamed from: Q */
    protected void m61012Q(boolean z2) {
        Vector vector = this.f68458p;
        if (vector == null) {
            return;
        }
        synchronized (vector) {
            try {
                for (int size = this.f68458p.size() - 1; size >= 0; size--) {
                    CustomSegment customSegment = (CustomSegment) this.f68458p.get(size);
                    if (customSegment.mo60986s() == 5) {
                        ((DTXActionImpl) customSegment).mo61011P(z2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: R */
    protected void mo61013R(CustomSegment customSegment) {
    }

    @Override // com.dynatrace.android.agent.DTXAction
    /* JADX INFO: renamed from: c */
    public final void mo60994c(String str, String str2) {
        m60996D(str, 8, str2);
    }

    @Override // com.dynatrace.android.agent.DTXAction
    /* JADX INFO: renamed from: d */
    public void mo60995d() {
        mo61011P(true);
    }

    @Override // com.dynatrace.android.agent.CustomSegment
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
        return sb;
    }

    @Override // com.dynatrace.android.agent.DTXAction
    public final void reportEvent(String str) {
        m60996D(str, 4, new String[0]);
    }
}
