package com.dynatrace.android.agent;

import android.content.Context;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.PreferencesManager;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.ServerConfigurationManager;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.dynatrace.android.agent.util.Utility;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class AdkSettings {

    /* JADX INFO: renamed from: j */
    private static final String f68346j = Global.f68522a + "AdkSettings";

    /* JADX INFO: renamed from: k */
    public static String f68347k = "";

    /* JADX INFO: renamed from: l */
    public static String f68348l = "";

    /* JADX INFO: renamed from: m */
    public static String f68349m = "";

    /* JADX INFO: renamed from: n */
    private static AdkSettings f68350n = new AdkSettings();

    /* JADX INFO: renamed from: a */
    public AtomicBoolean f68351a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public AtomicBoolean f68352b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c */
    public int f68353c = 1;

    /* JADX INFO: renamed from: d */
    public PreferencesManager f68354d = null;

    /* JADX INFO: renamed from: e */
    boolean f68355e = false;

    /* JADX INFO: renamed from: f */
    private Context f68356f;

    /* JADX INFO: renamed from: g */
    private Configuration f68357g;

    /* JADX INFO: renamed from: h */
    private AgentStateListener f68358h;

    /* JADX INFO: renamed from: i */
    private volatile ServerConfiguration f68359i;

    private AdkSettings() {
        m60866k(new ServerConfiguration.Builder().m61240y(1).m61230o());
    }

    /* JADX INFO: renamed from: a */
    static String m60856a() {
        return "Dynatrace OneAgent (Android)";
    }

    /* JADX INFO: renamed from: e */
    public static AdkSettings m60857e() {
        return f68350n;
    }

    /* JADX INFO: renamed from: b */
    public AgentStateListener m60858b() {
        return this.f68358h;
    }

    /* JADX INFO: renamed from: c */
    public Configuration m60859c() {
        return this.f68357g;
    }

    /* JADX INFO: renamed from: d */
    public Context m60860d() {
        return this.f68356f;
    }

    /* JADX INFO: renamed from: f */
    public ServerConfiguration m60861f() {
        return this.f68359i;
    }

    /* JADX INFO: renamed from: g */
    public SessionSplitConfiguration m60862g() {
        return this.f68359i.m61209x();
    }

    /* JADX INFO: renamed from: h */
    public void m60863h(AgentStateListener agentStateListener) {
        this.f68358h = agentStateListener;
    }

    /* JADX INFO: renamed from: i */
    public void m60864i(boolean z2) {
        this.f68352b.set(z2);
        this.f68354d.m61138n(z2);
    }

    /* JADX INFO: renamed from: j */
    public void m60865j(Configuration configuration, Context context) {
        this.f68357g = configuration;
        this.f68355e = configuration.f68598r;
        if (context == null || this.f68356f == context.getApplicationContext()) {
            return;
        }
        this.f68356f = context;
        String string = context.getApplicationInfo().loadLabel(this.f68356f.getPackageManager()).toString();
        f68348l = string;
        f68348l = Utility.m61506o(string, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
        f68349m = this.f68356f.getPackageName();
        PreferencesManager preferencesManagerM61125a = PreferencesManager.m61125a(this.f68356f, new ServerConfigurationManager(configuration.f68582b));
        this.f68354d = preferencesManagerM61125a;
        this.f68352b.set(preferencesManagerM61125a.m61131c());
    }

    /* JADX INFO: renamed from: k */
    public void m60866k(ServerConfiguration serverConfiguration) {
        if (Global.f68523b) {
            Utility.m61509r(f68346j, "switching settings: " + serverConfiguration);
        }
        this.f68359i = serverConfiguration;
    }
}
