package com.dynatrace.android.agent.conf;

import android.content.Context;
import android.content.SharedPreferences;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class PreferencesManager {

    /* JADX INFO: renamed from: c */
    private static final String f68650c = Global.f68522a + "PreferencesManager";

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f68651a;

    /* JADX INFO: renamed from: b */
    private final ServerConfigurationManager f68652b;

    PreferencesManager(SharedPreferences sharedPreferences, ServerConfigurationManager serverConfigurationManager) {
        this.f68651a = sharedPreferences;
        this.f68652b = serverConfigurationManager;
    }

    /* JADX INFO: renamed from: a */
    public static PreferencesManager m61125a(Context context, ServerConfigurationManager serverConfigurationManager) {
        return new PreferencesManager(context.getSharedPreferences("com.dynatrace.android.dtxPref", 0), serverConfigurationManager);
    }

    /* JADX INFO: renamed from: e */
    private String m61126e(String str, String str2) {
        try {
            return this.f68651a.getString(str, str2);
        } catch (ClassCastException unused) {
            this.f68651a.edit().remove(str).apply();
            return str2;
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m61127f(String str, boolean z2) {
        try {
            return this.f68651a.getBoolean(str, z2);
        } catch (ClassCastException unused) {
            this.f68651a.edit().remove(str).apply();
            return z2;
        }
    }

    /* JADX INFO: renamed from: g */
    private ServerConfiguration m61128g(ServerConfiguration serverConfiguration, int i3) {
        return (serverConfiguration != null ? serverConfiguration.m61200G() : new ServerConfiguration.Builder().m61240y(i3)).m61228C(0L).m61231p(1).m61235t(1).m61227B(false).m61229D(-1).m61230o();
    }

    /* JADX INFO: renamed from: h */
    private ServerConfiguration m61129h() {
        if (!this.f68651a.contains("ServerConfig")) {
            return null;
        }
        String strM61126e = m61126e("ServerConfig", null);
        if (Global.f68523b) {
            Utility.m61509r(f68650c, "stored configuration: " + strM61126e);
        }
        try {
            return this.f68652b.m61253f(strM61126e);
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61510s(f68650c, "can't parse stored configuration", e3);
            }
            m61136l();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m61130b() {
        return m61126e("DTX_BeaconSignal", "dynaTraceMonitor");
    }

    /* JADX INFO: renamed from: c */
    public boolean m61131c() {
        return m61127f("DTXNewVisitorSent", true);
    }

    /* JADX INFO: renamed from: d */
    public ServerConfiguration m61132d(int i3) {
        return m61128g(m61129h(), i3);
    }

    /* JADX INFO: renamed from: i */
    public UserPrivacyOptions m61133i() {
        UserPrivacyOptions userPrivacyOptions = PrivacyRules.f68654c;
        try {
            boolean z2 = this.f68651a.getBoolean("DTXOptInCrashes", userPrivacyOptions.m61275h());
            DataCollectionLevel dataCollectionLevelValueOf = DataCollectionLevel.valueOf(this.f68651a.getString("DTXDataCollectionLevel", userPrivacyOptions.m61273f().name()));
            boolean z3 = this.f68651a.getBoolean("DTXCrashReplayOptedIn", userPrivacyOptions.m61275h());
            if (!z2 && z3) {
                this.f68651a.edit().putBoolean("DTXCrashReplayOptedIn", false).apply();
                if (Global.f68523b) {
                    Utility.m61511t(f68650c, "CrashReplayOptedIn cannot be true when CrashReportOptIn is false");
                }
                z3 = false;
            }
            return new UserPrivacyOptions.Builder().m61283g(dataCollectionLevelValueOf).m61282f(z2).m61281e(z3).m61280d();
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61510s(f68650c, "could not read privacy settings", e3);
            }
            m61135k();
            return userPrivacyOptions;
        }
    }

    /* JADX INFO: renamed from: j */
    public void m61134j() {
        this.f68651a.edit().remove("DTX_BeaconSignal").apply();
    }

    /* JADX INFO: renamed from: k */
    public void m61135k() {
        this.f68651a.edit().remove("DTXOptInCrashes").remove("DTXDataCollectionLevel").remove("DTXCrashReplayOptedIn").apply();
    }

    /* JADX INFO: renamed from: l */
    public void m61136l() {
        this.f68651a.edit().remove("ServerConfig").apply();
    }

    /* JADX INFO: renamed from: m */
    public void m61137m(String str) {
        if ("dynaTraceMonitor".equals(str)) {
            m61134j();
        } else {
            this.f68651a.edit().putString("DTX_BeaconSignal", str).apply();
        }
    }

    /* JADX INFO: renamed from: n */
    public void m61138n(boolean z2) {
        this.f68651a.edit().putBoolean("DTXNewVisitorSent", z2).apply();
    }

    /* JADX INFO: renamed from: o */
    public void m61139o(ServerConfiguration serverConfiguration) {
        SharedPreferences.Editor editorEdit = this.f68651a.edit();
        try {
            editorEdit.putString("ServerConfig", this.f68652b.m61254m(serverConfiguration));
        } catch (JSONException e3) {
            if (Global.f68523b) {
                Utility.m61510s(f68650c, "unable to generate configuration", e3);
            }
            editorEdit.remove("ServerConfig");
        }
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: p */
    public void m61140p(UserPrivacyOptions userPrivacyOptions) {
        this.f68651a.edit().putBoolean("DTXOptInCrashes", userPrivacyOptions.m61275h()).putString("DTXDataCollectionLevel", userPrivacyOptions.m61273f().name()).putBoolean("DTXCrashReplayOptedIn", userPrivacyOptions.m61274g()).apply();
    }
}
