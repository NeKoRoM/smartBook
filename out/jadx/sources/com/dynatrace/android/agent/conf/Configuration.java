package com.dynatrace.android.agent.conf;

import com.dynatrace.android.agent.SessionReplayComponentProvider;
import com.dynatrace.android.agent.UserActionModifier;
import com.dynatrace.android.agent.comm.CommunicationProblemListener;
import java.security.KeyStore;
import java.util.Arrays;
import javax.net.ssl.KeyManager;

/* JADX INFO: loaded from: classes11.dex */
public class Configuration {

    /* JADX INFO: renamed from: A */
    public final UserActionModifier f68580A;

    /* JADX INFO: renamed from: a */
    public final String f68581a;

    /* JADX INFO: renamed from: b */
    public final String f68582b;

    /* JADX INFO: renamed from: c */
    public final String f68583c;

    /* JADX INFO: renamed from: d */
    public final AgentMode f68584d;

    /* JADX INFO: renamed from: e */
    public final boolean f68585e;

    /* JADX INFO: renamed from: f */
    public final KeyStore f68586f;

    /* JADX INFO: renamed from: g */
    public final KeyManager[] f68587g;

    /* JADX INFO: renamed from: h */
    public final int f68588h;

    /* JADX INFO: renamed from: i */
    public final int f68589i;

    /* JADX INFO: renamed from: j */
    public final boolean f68590j;

    /* JADX INFO: renamed from: k */
    public final boolean f68591k;

    /* JADX INFO: renamed from: l */
    public final boolean f68592l;

    /* JADX INFO: renamed from: m */
    public final boolean f68593m;

    /* JADX INFO: renamed from: n */
    public final boolean f68594n;

    /* JADX INFO: renamed from: o */
    public final boolean f68595o;

    /* JADX INFO: renamed from: p */
    public final String[] f68596p;

    /* JADX INFO: renamed from: q */
    public final String[] f68597q;

    /* JADX INFO: renamed from: r */
    public final boolean f68598r;

    /* JADX INFO: renamed from: s */
    public final boolean f68599s;

    /* JADX INFO: renamed from: t */
    public final CommunicationProblemListener f68600t;

    /* JADX INFO: renamed from: u */
    public final boolean f68601u;

    /* JADX INFO: renamed from: v */
    public final boolean f68602v;

    /* JADX INFO: renamed from: w */
    public final boolean f68603w;

    /* JADX INFO: renamed from: x */
    public final InstrumentationFlavor f68604x;

    /* JADX INFO: renamed from: y */
    public final SessionReplayComponentProvider f68605y;

    /* JADX INFO: renamed from: z */
    public final boolean f68606z;

    Configuration(String str, String str2, String str3, AgentMode agentMode, boolean z2, KeyStore keyStore, KeyManager[] keyManagerArr, int i3, int i4, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String[] strArr, String[] strArr2, boolean z9, boolean z10, boolean z11, CommunicationProblemListener communicationProblemListener, boolean z12, boolean z13, InstrumentationFlavor instrumentationFlavor, SessionReplayComponentProvider sessionReplayComponentProvider, boolean z14, UserActionModifier userActionModifier) {
        this.f68581a = str;
        this.f68582b = str2;
        this.f68583c = str3;
        this.f68584d = agentMode;
        this.f68585e = z2;
        this.f68586f = keyStore;
        this.f68587g = keyManagerArr;
        this.f68588h = i3;
        this.f68589i = i4;
        this.f68590j = z3;
        this.f68591k = z4;
        this.f68592l = z5;
        this.f68593m = z6;
        this.f68594n = z7;
        this.f68595o = z8;
        this.f68596p = strArr;
        this.f68597q = strArr2;
        this.f68598r = z9;
        this.f68599s = z10;
        this.f68601u = z11;
        this.f68600t = communicationProblemListener;
        this.f68602v = z12;
        this.f68603w = z13;
        this.f68604x = instrumentationFlavor;
        this.f68605y = sessionReplayComponentProvider;
        this.f68606z = z14;
        this.f68580A = userActionModifier;
    }

    /* JADX INFO: renamed from: b */
    private static String m61088b(Object obj) {
        if (obj == null) {
            return "null";
        }
        return obj.getClass().getName() + "@" + System.identityHashCode(obj);
    }

    /* JADX INFO: renamed from: a */
    public String m61089a() {
        return this.f68583c;
    }

    public String toString() {
        return "Configuration{applicationId='" + this.f68581a + "', appIdEncoded='" + this.f68582b + "', beaconUrl='" + this.f68583c + "', mode=" + this.f68584d + ", certificateValidation=" + this.f68585e + ", keyStore=" + this.f68586f + ", keyManagers=" + Arrays.toString(this.f68587g) + ", graceTime=" + this.f68588h + ", waitTime=" + this.f68589i + ", sendEmptyAction=" + this.f68590j + ", namePrivacy=" + this.f68591k + ", applicationMonitoring=" + this.f68592l + ", activityMonitoring=" + this.f68593m + ", crashReporting=" + this.f68594n + ", webRequestTiming=" + this.f68595o + ", monitoredDomains=" + Arrays.toString(this.f68596p) + ", monitoredHttpsDomains=" + Arrays.toString(this.f68597q) + ", hybridApp=" + this.f68598r + ", debugLogLevel=" + this.f68599s + ", autoStart=" + this.f68601u + ", communicationProblemListener=" + m61088b(this.f68600t) + ", userOptIn=" + this.f68602v + ", startupLoadBalancing=" + this.f68603w + ", instrumentationFlavor=" + this.f68604x + ", sessionReplayComponentProvider=" + this.f68605y + ", isRageTapDetectionEnabled=" + this.f68606z + ", autoUserActionModifier=" + m61088b(this.f68580A) + '}';
    }
}
