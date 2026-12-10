package com.bytedance.sdk.openadsdk.utils;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.qsH.C6119vc;
import com.bytedance.sdk.component.qsH.p127tN.AbstractRunnableC6115Sg;
import com.bytedance.sdk.component.qsH.p127tN.C6116tN;
import com.bytedance.sdk.component.qsH.p127tN.C6117vc;
import com.bytedance.sdk.component.qsH.p127tN.InterfaceC6118wN;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.mn */
/* JADX INFO: loaded from: classes6.dex */
public class C6979mn {
    private static volatile C6117vc AlY;
    private static volatile C6117vc DSW;
    private static volatile C6117vc NjR;

    /* JADX INFO: renamed from: Sg */
    private static volatile boolean f67558Sg;
    private static volatile ThreadPoolExecutor YFl;

    /* JADX INFO: renamed from: eT */
    private static volatile C6117vc f67559eT;

    /* JADX INFO: renamed from: nc */
    private static volatile C6117vc f67560nc;
    private static volatile C6117vc qsH;

    /* JADX INFO: renamed from: tN */
    private static volatile C6117vc f67561tN;

    /* JADX INFO: renamed from: vc */
    private static volatile C6117vc f67562vc;

    /* JADX INFO: renamed from: wN */
    private static volatile C6117vc f67563wN;

    static {
        C6116tN.YFl(new com.bytedance.sdk.component.qsH.p127tN.YFl() { // from class: com.bytedance.sdk.openadsdk.utils.mn.1
            @Override // com.bytedance.sdk.component.qsH.p127tN.YFl
            public void YFl(C6117vc c6117vc, AbstractRunnableC6115Sg abstractRunnableC6115Sg) {
                abstractRunnableC6115Sg.m57420Sg();
                new RuntimeException();
            }
        });
        C6116tN.YFl(new InterfaceC6118wN() { // from class: com.bytedance.sdk.openadsdk.utils.mn.3
            @Override // com.bytedance.sdk.component.qsH.p127tN.InterfaceC6118wN
            public void YFl(final C6117vc c6117vc) {
                if (Cfr.YFl || c6117vc == null) {
                    return;
                }
                try {
                    LinkedHashMap<String, com.bytedance.sdk.component.qsH.p127tN.YFl.YFl> linkedHashMapYFl = c6117vc.YFl();
                    if (linkedHashMapYFl == null || linkedHashMapYFl.size() <= 0) {
                        return;
                    }
                    Iterator<Map.Entry<String, com.bytedance.sdk.component.qsH.p127tN.YFl.YFl>> it = linkedHashMapYFl.entrySet().iterator();
                    while (it.hasNext()) {
                        final com.bytedance.sdk.component.qsH.p127tN.YFl.YFl value = it.next().getValue();
                        if (value != null) {
                            C6897tN.YFl();
                            C6897tN.YFl("pag_thread_pool_state", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.utils.mn.3.1
                                @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
                                public InterfaceC6895tN getLogStats() throws Exception {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("name", value.YFl());
                                        jSONObject.put("times", value.m57426Sg());
                                        jSONObject.put("runMaxTime", value.m57428vc());
                                        jSONObject.put("waitMaxTime", value.m57429wN());
                                        long jM57426Sg = value.m57426Sg() == 0 ? 1 : value.m57426Sg();
                                        jSONObject.put("avgRunTime", value.AlY() / jM57426Sg);
                                        jSONObject.put("avgWaitTime", value.m57427tN() / jM57426Sg);
                                        jSONObject.put("poolType", c6117vc.m57434Sg());
                                    } catch (Exception e3) {
                                        com.bytedance.sdk.component.utils.YoT.YFl("ThreadUtils", "run: ", e3);
                                    }
                                    return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("pag_thread_pool_state").m59842Sg(jSONObject.toString());
                                }
                            });
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }
        });
        YFl = null;
        f67558Sg = false;
    }

    public static ExecutorService AlY() {
        return m60177eT() ? pDU() : C6119vc.m57446Sg();
    }

    public static void AlY(final com.bytedance.sdk.component.qsH.qsH qsh) {
        if (qsh == null || Cfr.YFl) {
            return;
        }
        if (m60177eT()) {
            m60171GA().execute(new AbstractRunnableC6115Sg(qsh.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.mn.9
                @Override // java.lang.Runnable
                public void run() {
                    qsh.run();
                }
            });
        } else {
            C6119vc.m57457wN(qsh);
        }
    }

    public static ExecutorService DSW() {
        return m60177eT() ? Wwa() : C6119vc.m57451tN();
    }

    /* JADX INFO: renamed from: EH */
    private static C6117vc m60170EH() {
        C6117vc c6117vc;
        C6117vc c6117vc2 = AlY;
        if (!YFl(c6117vc2)) {
            return c6117vc2;
        }
        synchronized (C6979mn.class) {
            try {
                if (YFl(AlY)) {
                    try {
                        AlY = YFl("log", AlY);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                c6117vc = AlY;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c6117vc;
    }

    /* JADX INFO: renamed from: GA */
    private static ThreadPoolExecutor m60171GA() {
        C6117vc c6117vc;
        C6117vc c6117vc2 = f67561tN;
        if (!YFl(c6117vc2)) {
            return c6117vc2;
        }
        synchronized (C6979mn.class) {
            try {
                if (YFl(f67561tN)) {
                    try {
                        f67561tN = YFl("ad", f67561tN);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                c6117vc = f67561tN;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c6117vc;
    }

    public static C6117vc NjR() {
        C6117vc c6117vc;
        C6117vc c6117vc2 = f67559eT;
        if (!YFl(c6117vc2)) {
            return c6117vc2;
        }
        synchronized (C6979mn.class) {
            try {
                if (YFl(f67559eT)) {
                    try {
                        f67559eT = YFl("monitor", f67559eT);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                c6117vc = f67559eT;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c6117vc;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX INFO: renamed from: Sg */
    private static C6117vc.YFl m60172Sg(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        C6117vc.YFl yFl = new C6117vc.YFl();
        str.hashCode();
        switch (str) {
            case "express":
                return yFl.YFl(str).YFl(2).m57442Sg(4).m57444tN(0).YFl(10000L).YFl(true).m57445wN(-1).AlY(10).m57443Sg(false);
            case "ad":
                return yFl.YFl(str).YFl(4).m57442Sg(4).m57444tN(0).YFl(20000L).YFl(true).m57445wN(-1).AlY(10).m57443Sg(false);
            case "io":
                return yFl.YFl(str).YFl(4).m57442Sg(10).m57444tN(0).YFl(20000L).YFl(true).m57445wN(-1).AlY(10).m57443Sg(false);
            case "log":
                return yFl.YFl(str).YFl(4).m57442Sg(6).m57444tN(2).YFl(20000L).YFl(true).m57445wN(-1).AlY(10).m57443Sg(false);
            case "net":
                return yFl.YFl(str).YFl(10).m57442Sg(10).m57444tN(0).YFl(10000L).YFl(true).m57445wN(-1).AlY(10).m57443Sg(false);
            case "aidl":
                return yFl.YFl(str).YFl(2).m57442Sg(4).m57444tN(0).YFl(10000L).YFl(true).m57445wN(-1).AlY(10).m57443Sg(false);
            case "cache":
                return yFl.YFl(str).YFl(0).m57442Sg(0).m57444tN(0).YFl(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS).YFl(true).m57445wN(-1).AlY(20).m57443Sg(false);
            case "image":
                return yFl.YFl(str).YFl(3).m57442Sg(3).m57444tN(0).YFl(20000L).YFl(true).m57445wN(-1).AlY(10).m57443Sg(false);
            case "monitor":
                return yFl.YFl(str).YFl(2).m57442Sg(2).m57444tN(0).YFl(10000L).YFl(true).m57445wN(-1).AlY(10).m57443Sg(false);
            default:
                return yFl.YFl(str).YFl(8).m57442Sg(16).m57444tN(2).YFl(20000L).YFl(true).m57445wN(-1).AlY(10).m57443Sg(false);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static ExecutorService m60173Sg() {
        return m60177eT() ? m60178lG() : C6119vc.m57450nc();
    }

    /* JADX INFO: renamed from: Sg */
    public static void m60174Sg(final com.bytedance.sdk.component.qsH.qsH qsh) {
        if (Cfr.YFl) {
            return;
        }
        if (m60177eT()) {
            Wwa().execute(new AbstractRunnableC6115Sg(qsh.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.mn.5
                @Override // java.lang.Runnable
                public void run() {
                    qsh.run();
                }
            });
        } else {
            C6119vc.m57448Sg(qsh);
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m60175Sg(final com.bytedance.sdk.component.qsH.qsH qsh, int i3) {
        if (qsh == null || Cfr.YFl) {
            return;
        }
        if (!m60177eT()) {
            C6119vc.m57449Sg(qsh, i3);
            return;
        }
        AbstractRunnableC6115Sg abstractRunnableC6115Sg = new AbstractRunnableC6115Sg(qsh.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.mn.8
            @Override // java.lang.Runnable
            public void run() {
                qsh.run();
            }
        };
        abstractRunnableC6115Sg.YFl(i3);
        m60170EH().execute(abstractRunnableC6115Sg);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m60176Sg(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.pDU.m59523tN().removeCallbacks(runnable);
    }

    private static C6117vc Wwa() {
        C6117vc c6117vc;
        C6117vc c6117vc2 = DSW;
        if (!YFl(c6117vc2)) {
            return c6117vc2;
        }
        synchronized (C6979mn.class) {
            try {
                if (YFl(DSW)) {
                    try {
                        DSW = YFl("io", DSW);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                c6117vc = DSW;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c6117vc;
    }

    private static C6117vc.YFl YFl(String str) {
        C6117vc.YFl yFlM60172Sg = m60172Sg(str);
        try {
            if (com.bytedance.sdk.openadsdk.core.settings.rkt.HVP()) {
                yFlM60172Sg.m57443Sg(true);
                JSONObject jSONObjectGmi = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().Gmi();
                JSONObject jSONObjectOptJSONObject = jSONObjectGmi != null ? jSONObjectGmi.optJSONObject(str) : null;
                if (jSONObjectOptJSONObject != null) {
                    yFlM60172Sg.m57443Sg(true);
                    if (jSONObjectOptJSONObject.has("coreSize")) {
                        yFlM60172Sg.YFl(jSONObjectOptJSONObject.optInt("coreSize"));
                    }
                    if (jSONObjectOptJSONObject.has("maxSize")) {
                        yFlM60172Sg.m57442Sg(jSONObjectOptJSONObject.optInt("maxSize"));
                    }
                    if (jSONObjectOptJSONObject.has("createSize")) {
                        yFlM60172Sg.m57444tN(jSONObjectOptJSONObject.optInt("createSize"));
                    }
                    if (jSONObjectOptJSONObject.has("keepAlive")) {
                        yFlM60172Sg.YFl(jSONObjectOptJSONObject.optInt("keepAlive"));
                    }
                    if (jSONObjectOptJSONObject.has("allowCoreTimeOut")) {
                        yFlM60172Sg.YFl(jSONObjectOptJSONObject.optBoolean("allowCoreTimeOut"));
                    }
                    if (jSONObjectOptJSONObject.has("reportLogThreshold")) {
                        yFlM60172Sg.m57445wN(jSONObjectOptJSONObject.optInt("reportLogThreshold"));
                    }
                    if (jSONObjectOptJSONObject.has("logTaskCount")) {
                        yFlM60172Sg.AlY(jSONObjectOptJSONObject.optInt("logTaskCount"));
                    }
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        return yFlM60172Sg;
    }

    private static C6117vc YFl(String str, C6117vc c6117vc) {
        C6117vc.YFl YFl2 = YFl(str);
        if (c6117vc == null) {
            return YFl2.YFl();
        }
        c6117vc.YFl(YFl2);
        return c6117vc;
    }

    public static ScheduledExecutorService YFl() {
        return C6119vc.m57455vc();
    }

    public static void YFl(final com.bytedance.sdk.component.qsH.qsH qsh) {
        if (Cfr.YFl) {
            return;
        }
        if (m60177eT()) {
            pDU().execute(new AbstractRunnableC6115Sg(qsh.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.mn.4
                @Override // java.lang.Runnable
                public void run() {
                    qsh.run();
                }
            });
        } else {
            C6119vc.YFl(qsh);
        }
    }

    public static void YFl(final com.bytedance.sdk.component.qsH.qsH qsh, int i3) {
        if (qsh == null || Cfr.YFl) {
            return;
        }
        if (!m60177eT()) {
            C6119vc.YFl(qsh, 5, i3);
            return;
        }
        AbstractRunnableC6115Sg abstractRunnableC6115Sg = new AbstractRunnableC6115Sg(qsh.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.mn.6
            @Override // java.lang.Runnable
            public void run() {
                qsh.run();
            }
        };
        abstractRunnableC6115Sg.YFl(i3);
        Wwa().execute(abstractRunnableC6115Sg);
    }

    public static void YFl(AbstractRunnableC6115Sg abstractRunnableC6115Sg) {
        m60179nc().execute(abstractRunnableC6115Sg);
    }

    public static void YFl(Runnable runnable) {
        if (runnable == null || Cfr.YFl) {
            return;
        }
        if (m60185wN()) {
            runnable.run();
        } else {
            com.bytedance.sdk.openadsdk.core.pDU.m59523tN().post(runnable);
        }
    }

    private static boolean YFl(C6117vc c6117vc) {
        if (c6117vc != null) {
            return !c6117vc.m57435tN() && com.bytedance.sdk.openadsdk.core.settings.rkt.HVP();
        }
        return true;
    }

    private static ThreadPoolExecutor YoT() {
        int i3;
        if (YFl == null) {
            synchronized (C6979mn.class) {
                try {
                    if (YFl == null) {
                        if (com.bytedance.sdk.openadsdk.core.settings.rkt.HVP()) {
                            int iMo59675rE = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59675rE();
                            f67558Sg = true;
                            i3 = iMo59675rE;
                        } else {
                            i3 = 4;
                        }
                        YFl = new ThreadPoolExecutor(i3, Integer.MAX_VALUE, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    /* JADX INFO: renamed from: eT */
    public static boolean m60177eT() {
        if (com.bytedance.sdk.openadsdk.core.settings.rkt.HVP()) {
            return com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().SVa();
        }
        return true;
    }

    /* JADX INFO: renamed from: lG */
    private static C6117vc m60178lG() {
        C6117vc c6117vc;
        C6117vc c6117vc2 = qsH;
        if (!YFl(c6117vc2)) {
            return c6117vc2;
        }
        synchronized (C6979mn.class) {
            try {
                if (YFl(qsH)) {
                    try {
                        qsH = YFl("image", qsH);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                c6117vc = qsH;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c6117vc;
    }

    /* JADX INFO: renamed from: nc */
    public static C6117vc m60179nc() {
        C6117vc c6117vc;
        C6117vc c6117vc2 = f67560nc;
        if (!YFl(c6117vc2)) {
            return c6117vc2;
        }
        synchronized (C6979mn.class) {
            try {
                if (YFl(f67560nc)) {
                    try {
                        f67560nc = YFl("net", f67560nc);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                c6117vc = f67560nc;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c6117vc;
    }

    private static C6117vc pDU() {
        C6117vc c6117vc;
        C6117vc c6117vc2 = f67562vc;
        if (!YFl(c6117vc2)) {
            return c6117vc2;
        }
        synchronized (C6979mn.class) {
            try {
                if (YFl(f67562vc)) {
                    try {
                        f67562vc = YFl("cache", f67562vc);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                c6117vc = f67562vc;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c6117vc;
    }

    public static C6117vc qsH() {
        C6117vc c6117vc;
        C6117vc c6117vc2 = NjR;
        if (!YFl(c6117vc2)) {
            return c6117vc2;
        }
        synchronized (C6979mn.class) {
            try {
                if (YFl(NjR)) {
                    try {
                        NjR = YFl("express", NjR);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                c6117vc = NjR;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c6117vc;
    }

    private static C6117vc rkt() {
        C6117vc c6117vc;
        C6117vc c6117vc2 = f67563wN;
        if (!YFl(c6117vc2)) {
            return c6117vc2;
        }
        synchronized (C6979mn.class) {
            try {
                if (YFl(f67563wN)) {
                    try {
                        f67563wN = YFl("aidl", f67563wN);
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                c6117vc = f67563wN;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c6117vc;
    }

    /* JADX INFO: renamed from: tN */
    public static ExecutorService m60180tN() {
        return m60177eT() ? m60170EH() : C6119vc.AlY();
    }

    /* JADX INFO: renamed from: tN */
    public static void m60181tN(final com.bytedance.sdk.component.qsH.qsH qsh) {
        if (qsh == null || Cfr.YFl) {
            return;
        }
        if (m60177eT()) {
            m60170EH().execute(new AbstractRunnableC6115Sg(qsh.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.mn.7
                @Override // java.lang.Runnable
                public void run() {
                    qsh.run();
                }
            });
        } else {
            C6119vc.m57453tN(qsh);
        }
    }

    /* JADX INFO: renamed from: tN */
    public static void m60182tN(final com.bytedance.sdk.component.qsH.qsH qsh, int i3) {
        if (qsh == null || Cfr.YFl) {
            return;
        }
        if (m60177eT()) {
            rkt().execute(new AbstractRunnableC6115Sg(qsh.getName()) { // from class: com.bytedance.sdk.openadsdk.utils.mn.10
                @Override // java.lang.Runnable
                public void run() {
                    qsh.run();
                }
            });
        } else {
            C6119vc.m57454tN(qsh, i3);
        }
    }

    /* JADX INFO: renamed from: vc */
    public static boolean m60183vc() {
        String str = m60177eT() ? "pag_log" : "csj_log";
        String name = Thread.currentThread().getName();
        if (TextUtils.isEmpty(name)) {
            return false;
        }
        return name.startsWith(str);
    }

    /* JADX INFO: renamed from: wN */
    public static void m60184wN(final com.bytedance.sdk.component.qsH.qsH qsh) {
        if (Cfr.YFl) {
            return;
        }
        if (m60177eT()) {
            m60171GA().execute(new AbstractRunnableC6115Sg(qsh.getName(), qsh) { // from class: com.bytedance.sdk.openadsdk.utils.mn.2
                @Override // java.lang.Runnable
                public void run() {
                    qsh.run();
                }
            });
            return;
        }
        ThreadPoolExecutor threadPoolExecutorYoT = YoT();
        threadPoolExecutorYoT.execute(qsh);
        if (f67558Sg || !com.bytedance.sdk.openadsdk.core.settings.rkt.HVP()) {
            return;
        }
        f67558Sg = true;
        threadPoolExecutorYoT.setCorePoolSize(com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59675rE());
    }

    /* JADX INFO: renamed from: wN */
    public static boolean m60185wN() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
