package com.dynatrace.android.agent;

import android.app.Activity;
import android.app.Application;
import android.location.Location;
import android.os.Build;
import com.dynatrace.android.agent.comm.HttpConstants;
import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.InitialServerIdProvider;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.cookie.CookieHandler;
import com.dynatrace.android.agent.crash.CrashCatcher;
import com.dynatrace.android.agent.crash.CrashListener;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.events.ragetap.RageTapObserver;
import com.dynatrace.android.agent.metrics.AndroidMetrics;
import com.dynatrace.android.agent.p191db.DataAccessObject;
import com.dynatrace.android.agent.p191db.DatabaseWriteQueue;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.ActivityLifecycleMonitor;
import com.dynatrace.android.lifecycle.activitytracking.ActiveActivityMonitor;
import com.dynatrace.android.lifecycle.appstart.ApplicationStartMonitor;
import com.dynatrace.android.lifecycle.appstate.ApplicationStateMonitor;
import com.dynatrace.android.ragetap.detection.RageTapDetector;
import com.dynatrace.android.ragetap.measure.TapMonitorFactory;
import com.dynatrace.android.window.WindowCallbackMonitor;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.services.core.network.model.HttpRequest;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class Core {

    /* JADX INFO: renamed from: g */
    public static DataAccessObject f68424g;

    /* JADX INFO: renamed from: o */
    private static CookieHandler f68432o;

    /* JADX INFO: renamed from: a */
    private static final String f68418a = Global.f68522a + "Core";

    /* JADX INFO: renamed from: b */
    private static final ActivityLifecycleMonitor f68419b = new ActivityLifecycleMonitor();

    /* JADX INFO: renamed from: c */
    private static final ApplicationStartMonitor f68420c = new ApplicationStartMonitor();

    /* JADX INFO: renamed from: d */
    private static final ApplicationStateMonitor f68421d = new ApplicationStateMonitor();

    /* JADX INFO: renamed from: e */
    private static final ActiveActivityMonitor f68422e = new ActiveActivityMonitor();

    /* JADX INFO: renamed from: f */
    private static final WindowCallbackMonitor f68423f = new WindowCallbackMonitor();

    /* JADX INFO: renamed from: h */
    private static BasicSegment f68425h = null;

    /* JADX INFO: renamed from: i */
    private static long f68426i = 12;

    /* JADX INFO: renamed from: j */
    private static CalloutTable f68427j = new CalloutTable(12);

    /* JADX INFO: renamed from: k */
    static CommunicationManager f68428k = new CommunicationManager(f68427j);

    /* JADX INFO: renamed from: l */
    private static AtomicBoolean f68429l = new AtomicBoolean(true);

    /* JADX INFO: renamed from: m */
    private static AdkSettings f68430m = AdkSettings.m60857e();

    /* JADX INFO: renamed from: n */
    private static CrashReporter f68431n = new CrashReporter(f68428k);

    /* JADX INFO: renamed from: p */
    private static RageTapDetector f68433p = null;

    /* JADX INFO: renamed from: a */
    static CustomSegment m60942a(String str, int i3, long j3, DTXActionImpl dTXActionImpl, Session session, int i4, String... strArr) {
        CustomSegment customSegment;
        CustomSegment errorSegment;
        if (Global.f68523b) {
            Utility.m61509r(f68418a, String.format("Handle event name=%s type=%s", str, Integer.valueOf(i3)));
        }
        long j4 = j3 < 0 ? 0L : j3;
        switch (i3) {
            case 1:
                if (dTXActionImpl != null) {
                    f68427j.m60883a(dTXActionImpl);
                }
                customSegment = dTXActionImpl;
                m60957p(customSegment, i3);
                return customSegment;
            case 2:
                if (dTXActionImpl != null) {
                    dTXActionImpl.m60971A();
                }
                customSegment = dTXActionImpl;
                m60957p(customSegment, i3);
                return customSegment;
            case 3:
            case 5:
            default:
                if (Global.f68523b) {
                    Utility.m61509r(f68418a, String.format("addEvent invalid type: %d", Integer.valueOf(i3)));
                }
                customSegment = null;
                m60957p(customSegment, i3);
                return customSegment;
            case 4:
                if (str == null || str.isEmpty()) {
                    return null;
                }
                customSegment = new CustomSegment(str, 4, EventType.f68500h, j4, session, i4);
                f68427j.m60884b();
                m60957p(customSegment, i3);
                return customSegment;
            case 6:
                if (str == null || str.isEmpty()) {
                    return null;
                }
                customSegment = new CustomSegment(str, 6, EventType.f68502j, j4, session, i4);
                customSegment.f68440a = Utility.m61506o(strArr[0], IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
                f68427j.m60884b();
                m60957p(customSegment, i3);
                return customSegment;
            case 7:
                if (str == null || str.isEmpty()) {
                    return null;
                }
                customSegment = new CustomSegment(str, 6, EventType.f68503k, j4, session, i4);
                customSegment.f68440a = Utility.m61506o(strArr[0], IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
                f68427j.m60884b();
                m60957p(customSegment, i3);
                return customSegment;
            case 8:
                if (str == null || str.isEmpty()) {
                    return null;
                }
                customSegment = new CustomSegment(str, 6, EventType.f68501i, j4, session, i4);
                customSegment.f68440a = Utility.m61506o(strArr[0], IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
                f68427j.m60884b();
                m60957p(customSegment, i3);
                return customSegment;
            case 9:
                if (str == null || str.isEmpty()) {
                    return null;
                }
                customSegment = new CustomSegment(str, 6, EventType.f68509q, j4, session, i4);
                customSegment.f68440a = Utility.m61506o(strArr[0], IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
                f68427j.m60884b();
                m60957p(customSegment, i3);
                return customSegment;
            case 10:
                if (str == null || str.isEmpty()) {
                    return null;
                }
                errorSegment = new ErrorSegment(str, strArr[0], strArr[1], strArr[2], j4, session, i4, strArr[3]);
                f68427j.m60884b();
                customSegment = errorSegment;
                m60957p(customSegment, i3);
                return customSegment;
            case 11:
                if (str == null || str.isEmpty()) {
                    return null;
                }
                errorSegment = new CrashSegment(str, strArr[0], strArr[1], session, i4, strArr[2]);
                f68427j.m60884b();
                CrashCatcher.m61298f(strArr[2], str, strArr[0], strArr[1]);
                customSegment = errorSegment;
                m60957p(customSegment, i3);
                return customSegment;
            case 12:
                customSegment = new CustomSegment(str, 12, EventType.f68512t, j4, session, i4);
                f68427j.m60884b();
                m60957p(customSegment, i3);
                return customSegment;
        }
    }

    /* JADX INFO: renamed from: b */
    static void m60943b(ServerConfiguration serverConfiguration) {
        f68430m.m60866k(serverConfiguration);
        long jM61207v = (serverConfiguration.m61207v() + 9) / 10;
        f68426i = jM61207v;
        f68427j.m60885c(jM61207v);
        if (Global.f68523b) {
            Utility.m61509r(f68418a, String.format("Send event timeout set to: %s ticks", Long.valueOf(jM61207v)));
        }
        if (serverConfiguration.m61198E()) {
            AdkSettings.m60857e().f68353c = serverConfiguration.m61208w();
        }
    }

    /* JADX INFO: renamed from: c */
    static void m60944c() {
        if (f68424g == null) {
            return;
        }
        DatabaseWriteQueue.m61352c().m61354b();
        f68427j.m60887e();
        f68428k.m60922p();
    }

    /* JADX INFO: renamed from: d */
    public static void m60945d(String str) {
        if (Global.f68523b) {
            Utility.m61509r(f68418a, String.format("%s ... force closed actions due to %s", Thread.currentThread().getName(), str));
        }
        ActionThreadLocal.m60851b();
        DTXAutoAction.m61019Y();
    }

    /* JADX INFO: renamed from: e */
    public static CalloutTable m60946e() {
        return f68427j;
    }

    /* JADX INFO: renamed from: f */
    static boolean m60947f() {
        return f68428k.m60923w();
    }

    /* JADX INFO: renamed from: g */
    static CrashListener m60948g() {
        return f68431n;
    }

    /* JADX INFO: renamed from: h */
    static String m60949h(Session session) {
        ServerConfiguration serverConfigurationM60861f = AdkSettings.m60857e().m60861f();
        return f68425h.m60879b(session, serverConfigurationM60861f != null && serverConfigurationM60861f.m61206u().m61167h()).toString();
    }

    /* JADX INFO: renamed from: i */
    static WebReqTag m60950i() {
        Session sessionM61317c;
        WebReqTag webReqTag;
        long jM60985r;
        int i3;
        if (!f68428k.m60923w()) {
            return null;
        }
        DTXActionImpl dTXActionImplM60852c = ActionThreadLocal.m60852c();
        if (dTXActionImplM60852c == null) {
            dTXActionImplM60852c = DTXAutoAction.m61021a0();
        }
        if (dTXActionImplM60852c != null) {
            jM60985r = dTXActionImplM60852c.m60985r();
            sessionM61317c = dTXActionImplM60852c.f68447h;
            i3 = dTXActionImplM60852c.f68448i;
            webReqTag = dTXActionImplM60852c.mo61005I();
        } else {
            sessionM61317c = null;
            webReqTag = null;
            jM60985r = 0;
            i3 = 0;
        }
        if (webReqTag == null) {
            sessionM61317c = Session.m61317c(false);
            i3 = AdkSettings.m60857e().f68353c;
            webReqTag = new WebReqTag(0L, i3, sessionM61317c);
            jM60985r = 0;
        }
        Session session = sessionM61317c;
        int i4 = i3;
        if (!session.m61325f().m61145e(EventType.f68508p)) {
            return null;
        }
        CustomSegment customSegment = new CustomSegment(webReqTag.toString(), 100, EventType.f68516x, jM60985r, session, i4);
        if (jM60985r == 0) {
            DTXActionImpl.m60997E(customSegment);
        } else {
            dTXActionImplM60852c.m61002C(customSegment);
        }
        if (Global.f68523b) {
            Utility.m61509r(f68418a, String.format("Added an event %s id=%d pid=%d", customSegment.m60978k(), Long.valueOf(customSegment.m60985r()), Long.valueOf(customSegment.m60980m())));
        }
        return webReqTag;
    }

    /* JADX INFO: renamed from: j */
    static void m60951j(Session session) {
        if (AdkSettings.m60857e().f68355e) {
            f68432o.m61286c(session);
        }
    }

    /* JADX INFO: renamed from: k */
    static void m60952k(CustomSegment customSegment) {
        if (customSegment.f68447h.m61325f().m61145e(customSegment.m60976i())) {
            String string = customSegment.mo60969e().toString();
            f68425h.m60881f(false);
            String strM60949h = m60949h(customSegment.f68447h);
            if (Global.f68523b) {
                Utility.m61509r(f68418a, String.format("Store %dbytes", Integer.valueOf(strM60949h.length() + string.length())));
            }
            DatabaseWriteQueue.m61352c().m61353a(new DatabaseWriteQueue.DatabaseRecord(strM60949h, string, customSegment.f68447h, customSegment.m60976i().m61049b(), customSegment.m60984q(), customSegment.m60981n(), AdkSettings.f68347k));
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m60953l(CustomSegment customSegment) {
        f68427j.m60888f(customSegment);
    }

    /* JADX INFO: renamed from: m */
    public static void m60954m(Session session) {
        m60942a(session.m61329j(), 12, 0L, null, session, AdkSettings.m60857e().f68353c, new String[0]);
    }

    /* JADX INFO: renamed from: n */
    public static synchronized void m60955n() {
        m60945d("resetLifecycle");
        Utility.m61505n();
    }

    /* JADX INFO: renamed from: o */
    public static void m60956o(CustomSegment customSegment) {
        m60957p(customSegment, customSegment.mo60986s());
    }

    /* JADX INFO: renamed from: p */
    private static void m60957p(CustomSegment customSegment, int i3) {
        if (customSegment != null && customSegment.m60988u() && customSegment.m60987t()) {
            if (f68425h != null) {
                m60952k(customSegment);
                if (CustomSegment.f68439n.get() == 0) {
                    CustomSegment.f68439n.set(1);
                }
            } else if (Global.f68523b) {
                Utility.m61509r(f68418a, "discarded");
            }
            if (i3 == 2) {
                f68427j.m60888f(customSegment);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    static void m60958q(Location location) {
        if (Global.f68523b && location != null) {
            Utility.m61509r(f68418a, String.format("SetGpsCoord Lat:%s Lon:%s", Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude())));
        }
        f68425h.m60880e(location);
    }

    /* JADX INFO: renamed from: r */
    static synchronized void m60959r(long j3) {
        Global.f68524c.set(false);
        Application application = (Application) AdkSettings.m60857e().m60860d();
        f68421d.m61613b(application);
        f68420c.m61610a(application);
        f68419b.m61550b(application);
        f68422e.m61575d(application);
        f68423f.m61665b(application);
        f68433p = null;
        DatabaseWriteQueue.m61352c().m61355d();
        f68428k.m60917A(j3);
    }

    /* JADX INFO: renamed from: s */
    public static void m60960s(Session session, boolean z2) {
        RageTapDetector rageTapDetector;
        if (z2) {
            m60955n();
        }
        int iM61208w = AdkSettings.m60857e().m60861f().m61208w();
        AdkSettings.m60857e().f68353c = iM61208w;
        f68425h.m60881f(true);
        if (AdkSettings.m60857e().f68355e) {
            if (!z2) {
                f68432o.m61284a();
            }
            f68432o.m61285b(session, AdkSettings.f68347k);
        }
        if (AdkSettings.m60857e().m60859c().f68606z && (rageTapDetector = f68433p) != null) {
            rageTapDetector.m61629c(session);
        }
        PrivacyRules privacyRulesM61325f = session.m61325f();
        EventType eventType = EventType.f68499g;
        if (privacyRulesM61325f.m61145e(eventType)) {
            DTXAutoAction dTXAutoAction = new DTXAutoAction("Loading " + AdkSettings.f68348l, session, iM61208w);
            dTXAutoAction.m60971A();
            dTXAutoAction.f68457o = Utility.m61494c();
            dTXAutoAction.f68449j = eventType;
            m60956o(dTXAutoAction);
        }
        f68428k.m60918B(session);
        m60944c();
        AgentStateListener agentStateListenerM60858b = f68430m.m60858b();
        if (agentStateListenerM60858b != null) {
            agentStateListenerM60858b.m60871e(session, iM61208w);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m60961t(boolean z2, PrivacyRules privacyRules) {
        m60962u(z2, privacyRules, TimeLineProvider.m61057a());
    }

    /* JADX INFO: renamed from: u */
    public static void m60962u(boolean z2, PrivacyRules privacyRules, long j3) {
        long jM61347i;
        long jM61351m;
        if (Global.f68523b) {
            Utility.m61509r(f68418a, "new session with " + privacyRules.m61143c().toString());
        }
        if (privacyRules.m61144d()) {
            jM61347i = f68424g.m61348j();
            if (z2 && Session.m61316b().f68765b != jM61347i) {
                AdkSettings.m60857e().m60864i(false);
            }
            jM61351m = f68424g.m61351m();
            if (jM61351m < 0) {
                return;
            }
        } else {
            jM61347i = f68424g.m61347i();
            f68424g.m61345g();
            AdkSettings.m60857e().m60864i(true);
            m60958q(null);
            jM61351m = 1;
        }
        Session sessionM61322s = z2 ? Session.m61322s(privacyRules, j3) : Session.m61323t(privacyRules);
        sessionM61322s.f68765b = jM61347i;
        sessionM61322s.f68766c = jM61351m;
        if (!z2) {
            sessionM61322s.m61331l(privacyRules);
        }
        m60960s(sessionM61322s, z2);
    }

    /* JADX INFO: renamed from: v */
    static void m60963v(Application application, Activity activity, Configuration configuration) {
        PrivacyRules privacyRules;
        AgentStateListener agentStateListenerM61055b;
        if (configuration.f68599s) {
            Global.f68523b = true;
        }
        if (Global.f68523b) {
            String str = f68418a;
            Utility.m61509r(str, "startup configuration: " + configuration);
            Utility.m61513v(str, String.format("%s %s Target API %d Android API %d", AdkSettings.m60856a(), Version.m61062a(), Integer.valueOf(Utility.m61492a(application)), Integer.valueOf(Build.VERSION.SDK_INT)));
            if (activity != null) {
                Utility.m61509r(str, "agent started within activity '" + activity.getClass().getName() + "'");
            }
        }
        DTXAutoAction.m61026h0(configuration);
        f68430m.m60865j(configuration, application);
        m60943b(f68430m.f68354d.m61132d(new InitialServerIdProvider().m61123a(configuration)));
        if (configuration.f68602v) {
            privacyRules = new PrivacyRules(f68430m.f68354d.m61133i());
        } else {
            f68430m.f68354d.m61135k();
            privacyRules = PrivacyRules.f68653b;
        }
        AdkSettings.f68347k = configuration.f68582b;
        AndroidMetrics.m61461g();
        HttpConstants.f68553b = configuration.m61089a().startsWith(HttpRequest.DEFAULT_SCHEME);
        HttpConstants.f68554c = !configuration.f68585e;
        KeyStore keyStore = configuration.f68586f;
        HttpConstants.f68555d = keyStore;
        if (keyStore != null) {
            HttpConstants.f68556e = configuration.f68587g;
        }
        if (f68429l.get()) {
            Session.m61323t(privacyRules);
        } else {
            Utility.m61505n();
            Session.m61321r(privacyRules);
        }
        DataAccessObject dataAccessObject = new DataAccessObject(application);
        f68424g = dataAccessObject;
        dataAccessObject.m61341c(configuration.f68582b);
        SessionReplayComponentProvider sessionReplayComponentProvider = configuration.f68605y;
        boolean z2 = sessionReplayComponentProvider != null;
        if (z2) {
            agentStateListenerM61055b = sessionReplayComponentProvider.m61055b();
            if (Global.f68523b) {
                Utility.m61509r(f68418a, "set new agent state listener: " + agentStateListenerM61055b);
            }
            f68430m.m60863h(agentStateListenerM61055b);
        } else {
            agentStateListenerM61055b = null;
        }
        f68425h = new BasicSegment(z2, configuration.f68604x);
        DatabaseWriteQueue.m61352c().start();
        f68427j.m60885c(f68426i);
        f68428k.m60920D(f68424g, configuration, agentStateListenerM61055b);
        if (configuration.f68594n) {
            CrashCatcher.m61297e();
            CrashCatcher.m61300h(m60948g());
        }
        if (agentStateListenerM61055b != null) {
            agentStateListenerM61055b.m60869c(application, configuration, f68430m.m60861f(), privacyRules);
        }
        if (configuration.f68593m) {
            f68419b.m61549a(application, TimeLineProvider.f68531d);
        }
        f68422e.m61574c(application);
        if (configuration.f68592l) {
            f68420c.m61611b(application, TimeLineProvider.f68531d);
        }
        f68421d.m61612a(application);
        ArrayList arrayList = new ArrayList();
        if (z2) {
            arrayList.add(configuration.f68605y.m61054a());
        }
        if (configuration.f68606z) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new RageTapObserver());
            if (z2) {
                arrayList2.add(configuration.f68605y.m61056c());
            }
            f68433p = new RageTapDetector(arrayList2, Executors.newScheduledThreadPool(1), TimeLineProvider.f68531d);
            arrayList.add(new TapMonitorFactory(f68433p, TimeLineProvider.f68531d));
        }
        f68423f.m61664a(application, activity, arrayList);
        if (configuration.f68598r) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            String[] strArr = configuration.f68596p;
            if (strArr != null) {
                Collections.addAll(hashSet, strArr);
            }
            String[] strArr2 = configuration.f68597q;
            if (strArr2 != null) {
                Collections.addAll(hashSet2, strArr2);
            }
            if (configuration.f68584d == AgentMode.APP_MON) {
                if (configuration.m61089a().startsWith("https://")) {
                    hashSet2.add(configuration.m61089a());
                } else {
                    hashSet.add(configuration.m61089a());
                }
            }
            hashSet.add("file://");
            f68432o = new CookieHandler(hashSet, hashSet2, configuration.f68584d);
        }
        m60961t(false, privacyRules);
        f68428k.m60919C(true);
        Global.f68524c.set(true);
        f68429l.set(false);
    }
}
