package com.dynatrace.android.callback;

import com.dynatrace.android.agent.AgentUtil;
import com.dynatrace.android.agent.DTXAutoAction;
import com.dynatrace.android.agent.Dynatrace;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.WebReqTag;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.ConfigurationPreset;
import com.dynatrace.android.agent.util.Utility;
import java.net.HttpURLConnection;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
final class CallbackCore {

    /* JADX INFO: renamed from: a */
    private static final String f68923a = Global.f68522a + "CallbackCore";

    /* JADX INFO: renamed from: b */
    static AtomicBoolean f68924b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    static Configuration f68925c = ConfigurationPreset.m61101a();

    /* JADX INFO: renamed from: d */
    static boolean f68926d = false;

    /* JADX INFO: renamed from: e */
    private static WeakHashMap f68927e = new WeakHashMap();

    /* JADX INFO: renamed from: f */
    private static volatile DTXAutoAction f68928f = null;

    /* JADX INFO: renamed from: g */
    private static volatile ListenerActionType f68929g = null;

    /* JADX INFO: loaded from: classes11.dex */
    private static class ConnRegistration extends Thread {

        /* JADX INFO: renamed from: c */
        private static HashSet f68930c = new HashSet();

        /* JADX INFO: renamed from: b */
        private HttpURLConnection f68931b;

        /* JADX INFO: renamed from: a */
        private CbWebReqTracker m61522a() {
            WeakHashMap weakHashMap;
            CbWebReqTracker cbWebReqTrackerM61520f = null;
            try {
                CbWebReqTracker cbWebReqTracker = (CbWebReqTracker) CallbackCore.f68927e.get(this.f68931b);
                if (cbWebReqTracker != null) {
                    return cbWebReqTracker;
                }
                String strM61063a = WebReqTag.m61063a(this.f68931b);
                if (strM61063a != null) {
                    synchronized (CallbackCore.f68927e) {
                        weakHashMap = new WeakHashMap(CallbackCore.f68927e);
                    }
                    for (Map.Entry entry : weakHashMap.entrySet()) {
                        if (((CbWebReqTracker) entry.getValue()).f68958e.m61066d(strM61063a)) {
                            if (Global.f68523b) {
                                Utility.m61509r(CallbackCore.f68923a, "replace tracking for tag " + strM61063a);
                            }
                            CallbackCore.f68927e.remove(entry.getKey());
                            CallbackCore.f68927e.put(this.f68931b, entry.getValue());
                            return (CbWebReqTracker) entry.getValue();
                        }
                    }
                    return null;
                }
                if (f68930c.contains(Integer.valueOf(this.f68931b.hashCode()))) {
                    return null;
                }
                f68930c.add(Integer.valueOf(this.f68931b.hashCode()));
                int i3 = 0;
                while (true) {
                    int i4 = i3 + 1;
                    if (i3 > 3) {
                        break;
                    }
                    try {
                        cbWebReqTrackerM61520f = CallbackCore.m61520f(this.f68931b);
                        break;
                    } catch (Exception unused) {
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException unused2) {
                        }
                        i3 = i4;
                    }
                }
                f68930c.remove(Integer.valueOf(this.f68931b.hashCode()));
                return cbWebReqTrackerM61520f;
            } catch (Exception e3) {
                if (Global.f68523b) {
                    Utility.m61510s(CallbackCore.f68923a, "can't access tracking state", e3);
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m61522a();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    enum ListenerActionType {
        Clicked,
        ItemClicked,
        ItemSelected,
        MenuItemClick,
        OptionsItemSelected,
        PageSelected,
        SwipeToRefresh
    }

    /* JADX INFO: renamed from: d */
    static String m61518d() {
        String property = System.getProperty("http.agent");
        if (property != null) {
            return property;
        }
        return "Java/" + System.getProperty("java.version");
    }

    /* JADX INFO: renamed from: e */
    private static WebReqTag m61519e(DTXAutoAction dTXAutoAction, HttpURLConnection httpURLConnection) {
        WebReqTag webReqTagM60873b;
        return (dTXAutoAction == null || (webReqTagM60873b = AgentUtil.m60873b(dTXAutoAction, httpURLConnection)) == null) ? m61521g(httpURLConnection) : webReqTagM60873b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static CbWebReqTracker m61520f(HttpURLConnection httpURLConnection) {
        DTXAutoAction dTXAutoActionM61021a0;
        WebReqTag webReqTagM61519e;
        if (Global.f68523b) {
            Utility.m61509r(f68923a, String.format("Add WR %s to %s", httpURLConnection.getClass().getSimpleName(), httpURLConnection.getURL().toString()));
        }
        if (!f68924b.get()) {
            if (Global.f68523b) {
                Utility.m61509r(f68923a, "OneAgent not correctly initialized");
            }
            return null;
        }
        if (!f68925c.f68595o || (webReqTagM61519e = m61519e((dTXAutoActionM61021a0 = DTXAutoAction.m61021a0()), httpURLConnection)) == null) {
            return null;
        }
        CbWebReqTracker cbWebReqTracker = new CbWebReqTracker(dTXAutoActionM61021a0, webReqTagM61519e.m61065c());
        synchronized (f68927e) {
            f68927e.put(httpURLConnection, cbWebReqTracker);
        }
        cbWebReqTracker.m61523a(webReqTagM61519e);
        return cbWebReqTracker;
    }

    /* JADX INFO: renamed from: g */
    private static WebReqTag m61521g(HttpURLConnection httpURLConnection) {
        WebReqTag webReqTagM60872a = AgentUtil.m60872a();
        if (webReqTagM60872a == null) {
            return webReqTagM60872a;
        }
        try {
            httpURLConnection.setRequestProperty(Dynatrace.m61040e(), webReqTagM60872a.toString());
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61511t(f68923a, e3.toString());
            }
        }
        return webReqTagM60872a;
    }
}
