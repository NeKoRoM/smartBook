package com.dynatrace.android.agent;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.UserPrivacyOptions;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.p191db.DataAccessObject;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.internal.api.ProcessAnalyzer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class Dynatrace {

    /* JADX INFO: renamed from: a */
    static final String f68488a = AdkSettings.m60856a() + " not running";

    /* JADX INFO: renamed from: b */
    private static final String f68489b = Global.f68522a + "Dynatrace";

    /* JADX INFO: renamed from: c */
    private static final Object f68490c = new Object();

    /* JADX INFO: renamed from: d */
    private static AtomicBoolean f68491d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.dynatrace.android.agent.Dynatrace$1 */
    /* JADX INFO: loaded from: classes5.dex */
    class C70161 extends Thread {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ long f68492b;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (Dynatrace.f68490c) {
                Core.m60959r(this.f68492b);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m61037b(UserPrivacyOptions userPrivacyOptions) {
        if (Global.f68524c.get() && AdkSettings.m60857e().m60859c().f68602v) {
            if (!userPrivacyOptions.m61275h() && userPrivacyOptions.m61274g()) {
                userPrivacyOptions = userPrivacyOptions.m61276i().m61281e(false).m61280d();
                if (Global.f68523b) {
                    Utility.m61511t(f68489b, "CrashReplayOptedIn cannot be true when CrashReportOptIn is false");
                }
            }
            if (userPrivacyOptions.equals(m61041f())) {
                return;
            }
            AdkSettings.m60857e().f68354d.m61140p(userPrivacyOptions);
            Core.m60961t(true, new PrivacyRules(userPrivacyOptions));
        }
    }

    /* JADX INFO: renamed from: c */
    public static DTXAction m61038c(String str) {
        return !Global.f68524c.get() ? NullAction.f68526a : DTXActionImpl.m60998G(str, null);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m61039d() {
        if (Global.f68524c.get()) {
            return Core.m60947f();
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static String m61040e() {
        return "x-dynatrace";
    }

    /* JADX INFO: renamed from: f */
    public static UserPrivacyOptions m61041f() {
        return !Global.f68524c.get() ? PrivacyRules.f68653b.m61143c() : Session.m61316b().m61325f().m61143c();
    }

    /* JADX INFO: renamed from: g */
    protected static void m61042g() {
        if (Global.f68524c.get()) {
            Core.m60944c();
        }
    }

    /* JADX INFO: renamed from: h */
    protected static void m61043h() {
        if (Global.f68524c.get()) {
            DataAccessObject dataAccessObject = Core.f68424g;
            if (dataAccessObject != null) {
                dataAccessObject.m61343e(TimeLineProvider.m61057a(), AdkSettings.m60857e().m60861f().m61195B());
            }
            Core.f68428k.m60919C(false);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m61044i(Activity activity, Configuration configuration) {
        m61045j((Application) activity.getApplicationContext(), activity, configuration);
    }

    /* JADX INFO: renamed from: j */
    private static void m61045j(Application application, Activity activity, Configuration configuration) {
        if (application == null || configuration == null) {
            return;
        }
        if (Utility.m61497f()) {
            if (configuration.f68599s) {
                Utility.m61509r(f68489b, "Isolated service detected. Monitoring deactivated for this process");
            }
        } else {
            if (new ProcessAnalyzer().m61545b()) {
                return;
            }
            synchronized (f68490c) {
                if (f68491d.get()) {
                    return;
                }
                try {
                    Core.m60963v(application, activity, configuration);
                    f68491d.set(true);
                } catch (Exception e3) {
                    if (Global.f68523b) {
                        Utility.m61510s(f68489b, "unable to start agent", e3);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m61046k(Application application, Configuration configuration) {
        m61045j(application, null, configuration);
    }

    /* JADX INFO: renamed from: l */
    public static void m61047l(Context context, Configuration configuration) {
        if (context instanceof Application) {
            m61046k((Application) context, configuration);
        } else if (context instanceof Activity) {
            m61044i((Activity) context, configuration);
        } else {
            m61046k((Application) context.getApplicationContext(), configuration);
        }
    }
}
