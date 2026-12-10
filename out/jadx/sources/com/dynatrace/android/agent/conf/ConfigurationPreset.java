package com.dynatrace.android.agent.conf;

import com.dynatrace.android.agent.SessionReplayComponentProvider;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class ConfigurationPreset {

    /* JADX INFO: renamed from: a */
    protected static final String[] f68634a = new String[0];

    /* JADX INFO: renamed from: b */
    protected static final String[] f68635b = new String[0];

    /* JADX INFO: renamed from: c */
    protected static final InstrumentationFlavor f68636c = InstrumentationFlavor.PLAIN;

    /* JADX INFO: renamed from: a */
    public static Configuration m61101a() {
        ConfigurationPreset configurationPreset = new ConfigurationPreset();
        return new Configuration("", "", "", AgentMode.SAAS, configurationPreset.m61105e(), null, null, configurationPreset.m61108h(), configurationPreset.m61118r(), configurationPreset.m61114n(), configurationPreset.m61113m(), configurationPreset.m61103c(), configurationPreset.m61102b(), configurationPreset.m61106f(), configurationPreset.m61119s(), configurationPreset.m61111k(), configurationPreset.m61112l(), configurationPreset.m61109i(), configurationPreset.m61107g(), configurationPreset.m61104d(), null, configurationPreset.m61117q(), configurationPreset.m61116p(), configurationPreset.m61110j(), configurationPreset.m61115o(), configurationPreset.m61120t(), null);
    }

    /* JADX INFO: renamed from: b */
    public boolean m61102b() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m61103c() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public boolean m61104d() {
        return true;
    }

    /* JADX INFO: renamed from: e */
    public boolean m61105e() {
        return true;
    }

    /* JADX INFO: renamed from: f */
    public boolean m61106f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public boolean m61107g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public int m61108h() {
        return UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
    }

    /* JADX INFO: renamed from: i */
    public boolean m61109i() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public InstrumentationFlavor m61110j() {
        return f68636c;
    }

    /* JADX INFO: renamed from: k */
    public String[] m61111k() {
        return f68634a;
    }

    /* JADX INFO: renamed from: l */
    public String[] m61112l() {
        return f68635b;
    }

    /* JADX INFO: renamed from: m */
    public boolean m61113m() {
        return false;
    }

    /* JADX INFO: renamed from: n */
    public boolean m61114n() {
        return true;
    }

    /* JADX INFO: renamed from: o */
    public SessionReplayComponentProvider m61115o() {
        return null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m61116p() {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public boolean m61117q() {
        return false;
    }

    /* JADX INFO: renamed from: r */
    public int m61118r() {
        return MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
    }

    /* JADX INFO: renamed from: s */
    public boolean m61119s() {
        return true;
    }

    /* JADX INFO: renamed from: t */
    public boolean m61120t() {
        return true;
    }

    public String toString() {
        return "ConfigurationPreset{, graceTime=" + m61108h() + ", waitTime=" + m61118r() + ", applicationMonitoring=" + m61103c() + ", activityMonitoring=" + m61102b() + ", certificateValidation=" + m61105e() + ", sendEmptyActions=" + m61114n() + ", namePrivacy=" + m61113m() + ", crashReporting=" + m61106f() + ", webRequestTiming=" + m61119s() + ", monitoredDomains=" + Arrays.toString(m61111k()) + ", monitoredHttpsDomains=" + Arrays.toString(m61112l()) + ", hybridApp=" + m61109i() + ", debugLogLevel=" + m61107g() + ", autoStart=" + m61104d() + ", userOptIn=" + m61117q() + ", startupLoadBalancing=" + m61116p() + ", instrumentationFlavor=" + m61110j() + ", sessionReplayComponentProvider=" + m61115o() + ", isRageTapDetectionEnabled=" + m61120t() + '}';
    }
}
