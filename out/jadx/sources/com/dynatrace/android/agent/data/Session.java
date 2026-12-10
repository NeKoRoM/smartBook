package com.dynatrace.android.agent.data;

import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.AgentStateListener;
import com.dynatrace.android.agent.Core;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.RageTapConfiguration;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.dynatrace.android.agent.util.Utility;
import java.util.Random;

/* JADX INFO: loaded from: classes12.dex */
public class Session {

    /* JADX INFO: renamed from: m */
    private static final String f68761m = Global.f68522a + "Session";

    /* JADX INFO: renamed from: n */
    static RandomFactory f68762n = new RandomFactory();

    /* JADX INFO: renamed from: o */
    private static volatile Session f68763o = null;

    /* JADX INFO: renamed from: a */
    public final long f68764a;

    /* JADX INFO: renamed from: b */
    public long f68765b;

    /* JADX INFO: renamed from: c */
    public long f68766c;

    /* JADX INFO: renamed from: f */
    public String f68769f;

    /* JADX INFO: renamed from: i */
    private Random f68772i;

    /* JADX INFO: renamed from: j */
    private volatile long f68773j;

    /* JADX INFO: renamed from: k */
    private PrivacyRules f68774k;

    /* JADX INFO: renamed from: l */
    private final RageTapConfiguration f68775l;

    /* JADX INFO: renamed from: d */
    public int f68767d = 0;

    /* JADX INFO: renamed from: e */
    public int f68768e = -1;

    /* JADX INFO: renamed from: g */
    private SessionState f68770g = SessionState.CREATED;

    /* JADX INFO: renamed from: h */
    private volatile int f68771h = 0;

    public Session(long j3, Random random, PrivacyRules privacyRules, RageTapConfiguration rageTapConfiguration) {
        this.f68764a = j3;
        this.f68773j = j3;
        this.f68772i = random;
        this.f68774k = privacyRules;
        this.f68775l = rageTapConfiguration;
    }

    /* JADX INFO: renamed from: b */
    public static Session m61316b() {
        return f68763o != null ? f68763o : m61323t(PrivacyRules.f68653b);
    }

    /* JADX INFO: renamed from: c */
    public static Session m61317c(boolean z2) {
        return m61318d(z2, TimeLineProvider.m61057a());
    }

    /* JADX INFO: renamed from: d */
    public static Session m61318d(boolean z2, long j3) {
        Session sessionM61316b = m61316b();
        if (!z2) {
            SessionSplitConfiguration sessionSplitConfigurationM60862g = AdkSettings.m60857e().m60862g();
            if (sessionM61316b.f68773j + sessionSplitConfigurationM60862g.m61259b() < j3 || sessionM61316b.f68764a + sessionSplitConfigurationM60862g.m61262e() < j3) {
                Core.m60962u(true, sessionM61316b.m61325f(), j3);
                if (sessionM61316b.m61329j() != null) {
                    f68763o.m61335q(sessionM61316b.f68769f);
                    Core.m60954m(f68763o);
                }
                sessionM61316b = f68763o;
            }
        }
        sessionM61316b.f68773j = j3;
        return sessionM61316b;
    }

    /* JADX INFO: renamed from: e */
    public static Session m61319e() {
        return f68763o;
    }

    /* JADX INFO: renamed from: p */
    private boolean m61320p(int i3, int i4) {
        return this.f68772i.nextInt(i3) < i4;
    }

    /* JADX INFO: renamed from: r */
    public static Session m61321r(PrivacyRules privacyRules) {
        return m61322s(privacyRules, TimeLineProvider.m61057a());
    }

    /* JADX INFO: renamed from: s */
    public static Session m61322s(PrivacyRules privacyRules, long j3) {
        f68763o = new Session(j3, f68762n.m61315a(), privacyRules, AdkSettings.m60857e().m60861f().m61205t());
        return f68763o;
    }

    /* JADX INFO: renamed from: t */
    public static Session m61323t(PrivacyRules privacyRules) {
        if (f68763o == null) {
            synchronized (Session.class) {
                try {
                    if (f68763o == null) {
                        return m61321r(privacyRules);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f68763o;
    }

    /* JADX INFO: renamed from: a */
    public void m61324a() {
        this.f68771h++;
    }

    /* JADX INFO: renamed from: f */
    public PrivacyRules m61325f() {
        return this.f68774k;
    }

    /* JADX INFO: renamed from: g */
    public RageTapConfiguration m61326g() {
        return this.f68775l;
    }

    /* JADX INFO: renamed from: h */
    public long m61327h() {
        return TimeLineProvider.m61057a() - this.f68764a;
    }

    /* JADX INFO: renamed from: i */
    public long m61328i() {
        return this.f68764a;
    }

    /* JADX INFO: renamed from: j */
    public String m61329j() {
        return this.f68769f;
    }

    /* JADX INFO: renamed from: k */
    public void m61330k(ServerConfiguration serverConfiguration, AgentStateListener agentStateListener) {
        if (this.f68770g != SessionState.CREATED) {
            return;
        }
        int iM61204s = serverConfiguration.m61204s();
        this.f68768e = iM61204s;
        boolean zM61320p = iM61204s > 0;
        if (!zM61320p && Global.f68523b) {
            Utility.m61509r(f68761m, "Session disabled by overload prevention (mp=0)");
        }
        if (zM61320p && !(zM61320p = m61320p(100, serverConfiguration.m61194A())) && Global.f68523b) {
            Utility.m61509r(f68761m, "Session disabled by traffic control: tc=" + serverConfiguration.m61194A());
        }
        this.f68770g = zM61320p ? SessionState.ENABLED : SessionState.DISABLED;
        if (agentStateListener != null) {
            agentStateListener.m60870d(this, serverConfiguration);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m61331l(PrivacyRules privacyRules) {
        this.f68774k = privacyRules;
    }

    /* JADX INFO: renamed from: m */
    public boolean m61332m() {
        return this.f68770g.m61337a();
    }

    /* JADX INFO: renamed from: n */
    public boolean m61333n() {
        return this.f68770g.m61338b();
    }

    /* JADX INFO: renamed from: o */
    public boolean m61334o() {
        return this.f68771h >= 20;
    }

    /* JADX INFO: renamed from: q */
    public void m61335q(String str) {
        this.f68769f = str;
    }

    /* JADX INFO: renamed from: u */
    public synchronized void m61336u(long j3) {
        if (j3 > this.f68773j) {
            this.f68773j = j3;
        }
    }
}
