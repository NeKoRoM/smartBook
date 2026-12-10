package com.google.firebase.perf.config;

import android.content.Context;
import com.google.firebase.perf.BuildConfig;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.perf.util.ImmutableBundle;
import com.google.firebase.perf.util.Optional;
import com.google.firebase.perf.util.Utils;
import com.kursx.smartbook.p211db.model.Word;

/* JADX INFO: loaded from: classes5.dex */
public class ConfigResolver {

    /* JADX INFO: renamed from: d */
    private static final AndroidLogger f91424d = AndroidLogger.m85770e();

    /* JADX INFO: renamed from: e */
    private static volatile ConfigResolver f91425e;

    /* JADX INFO: renamed from: a */
    private final RemoteConfigManager f91426a;

    /* JADX INFO: renamed from: b */
    private ImmutableBundle f91427b;

    /* JADX INFO: renamed from: c */
    private DeviceCacheManager f91428c;

    public ConfigResolver(RemoteConfigManager remoteConfigManager, ImmutableBundle immutableBundle, DeviceCacheManager deviceCacheManager) {
        this.f91426a = remoteConfigManager == null ? RemoteConfigManager.getInstance() : remoteConfigManager;
        this.f91427b = immutableBundle == null ? new ImmutableBundle() : immutableBundle;
        this.f91428c = deviceCacheManager == null ? DeviceCacheManager.m85722e() : deviceCacheManager;
    }

    /* JADX INFO: renamed from: H */
    private boolean m85629H(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: renamed from: I */
    private boolean m85630I(String str) {
        if (str.trim().isEmpty()) {
            return false;
        }
        for (String str2 : str.split(Word.TAGS_SPLITTER)) {
            if (str2.trim().equals(BuildConfig.f91375b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    private boolean m85631J(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: renamed from: L */
    private boolean m85632L(double d3) {
        return 0.0d <= d3 && d3 <= 1.0d;
    }

    /* JADX INFO: renamed from: M */
    private boolean m85633M(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: renamed from: N */
    private boolean m85634N(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: renamed from: b */
    private Optional m85635b(ConfigurationFlag configurationFlag) {
        return this.f91428c.m85724b(configurationFlag.mo85675a());
    }

    /* JADX INFO: renamed from: c */
    private Optional m85636c(ConfigurationFlag configurationFlag) {
        return this.f91428c.m85725c(configurationFlag.mo85675a());
    }

    /* JADX INFO: renamed from: d */
    private Optional m85637d(ConfigurationFlag configurationFlag) {
        return this.f91428c.m85726f(configurationFlag.mo85675a());
    }

    /* JADX INFO: renamed from: e */
    private Optional m85638e(ConfigurationFlag configurationFlag) {
        return this.f91428c.m85727g(configurationFlag.mo85675a());
    }

    /* JADX INFO: renamed from: g */
    public static synchronized ConfigResolver m85639g() {
        try {
            if (f91425e == null) {
                f91425e = new ConfigResolver(null, null, null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f91425e;
    }

    /* JADX INFO: renamed from: k */
    private boolean m85640k() {
        ConfigurationConstants.SdkEnabled sdkEnabledM85696e = ConfigurationConstants.SdkEnabled.m85696e();
        Optional optionalM85645u = m85645u(sdkEnabledM85696e);
        if (!optionalM85645u.m86077d()) {
            Optional optionalM85635b = m85635b(sdkEnabledM85696e);
            return optionalM85635b.m86077d() ? ((Boolean) optionalM85635b.m86076c()).booleanValue() : sdkEnabledM85696e.m85697d().booleanValue();
        }
        if (this.f91426a.isLastFetchFailed()) {
            return false;
        }
        this.f91428c.m85732m(sdkEnabledM85696e.mo85675a(), ((Boolean) optionalM85645u.m86076c()).booleanValue());
        return ((Boolean) optionalM85645u.m86076c()).booleanValue();
    }

    /* JADX INFO: renamed from: l */
    private boolean m85641l() {
        ConfigurationConstants.SdkDisabledVersions sdkDisabledVersionsM85694e = ConfigurationConstants.SdkDisabledVersions.m85694e();
        Optional optionalM85648x = m85648x(sdkDisabledVersionsM85694e);
        if (optionalM85648x.m86077d()) {
            this.f91428c.m85731l(sdkDisabledVersionsM85694e.mo85675a(), (String) optionalM85648x.m86076c());
            return m85630I((String) optionalM85648x.m86076c());
        }
        Optional optionalM85638e = m85638e(sdkDisabledVersionsM85694e);
        return optionalM85638e.m86077d() ? m85630I((String) optionalM85638e.m86076c()) : m85630I(sdkDisabledVersionsM85694e.m85695d());
    }

    /* JADX INFO: renamed from: n */
    private Optional m85642n(ConfigurationFlag configurationFlag) {
        return this.f91427b.m86070b(configurationFlag.mo85672b());
    }

    /* JADX INFO: renamed from: o */
    private Optional m85643o(ConfigurationFlag configurationFlag) {
        return this.f91427b.m86071c(configurationFlag.mo85672b());
    }

    /* JADX INFO: renamed from: p */
    private Optional m85644p(ConfigurationFlag configurationFlag) {
        return this.f91427b.m86072e(configurationFlag.mo85672b());
    }

    /* JADX INFO: renamed from: u */
    private Optional m85645u(ConfigurationFlag configurationFlag) {
        return this.f91426a.getBoolean(configurationFlag.mo85677c());
    }

    /* JADX INFO: renamed from: v */
    private Optional m85646v(ConfigurationFlag configurationFlag) {
        return this.f91426a.getDouble(configurationFlag.mo85677c());
    }

    /* JADX INFO: renamed from: w */
    private Optional m85647w(ConfigurationFlag configurationFlag) {
        return this.f91426a.getLong(configurationFlag.mo85677c());
    }

    /* JADX INFO: renamed from: x */
    private Optional m85648x(ConfigurationFlag configurationFlag) {
        return this.f91426a.getString(configurationFlag.mo85677c());
    }

    /* JADX INFO: renamed from: A */
    public long m85649A() {
        ConfigurationConstants.SessionsMaxDurationMinutes sessionsMaxDurationMinutesM85703e = ConfigurationConstants.SessionsMaxDurationMinutes.m85703e();
        Optional optionalM85644p = m85644p(sessionsMaxDurationMinutesM85703e);
        if (optionalM85644p.m86077d() && m85633M(((Long) optionalM85644p.m86076c()).longValue())) {
            return ((Long) optionalM85644p.m86076c()).longValue();
        }
        Optional optionalM85647w = m85647w(sessionsMaxDurationMinutesM85703e);
        if (optionalM85647w.m86077d() && m85633M(((Long) optionalM85647w.m86076c()).longValue())) {
            this.f91428c.m85730k(sessionsMaxDurationMinutesM85703e.mo85675a(), ((Long) optionalM85647w.m86076c()).longValue());
            return ((Long) optionalM85647w.m86076c()).longValue();
        }
        Optional optionalM85637d = m85637d(sessionsMaxDurationMinutesM85703e);
        return (optionalM85637d.m86077d() && m85633M(((Long) optionalM85637d.m86076c()).longValue())) ? ((Long) optionalM85637d.m86076c()).longValue() : sessionsMaxDurationMinutesM85703e.m85704d().longValue();
    }

    /* JADX INFO: renamed from: B */
    public long m85650B() {
        ConfigurationConstants.SessionsMemoryCaptureFrequencyBackgroundMs sessionsMemoryCaptureFrequencyBackgroundMsM85705e = ConfigurationConstants.SessionsMemoryCaptureFrequencyBackgroundMs.m85705e();
        Optional optionalM85644p = m85644p(sessionsMemoryCaptureFrequencyBackgroundMsM85705e);
        if (optionalM85644p.m86077d() && m85631J(((Long) optionalM85644p.m86076c()).longValue())) {
            return ((Long) optionalM85644p.m86076c()).longValue();
        }
        Optional optionalM85647w = m85647w(sessionsMemoryCaptureFrequencyBackgroundMsM85705e);
        if (optionalM85647w.m86077d() && m85631J(((Long) optionalM85647w.m86076c()).longValue())) {
            this.f91428c.m85730k(sessionsMemoryCaptureFrequencyBackgroundMsM85705e.mo85675a(), ((Long) optionalM85647w.m86076c()).longValue());
            return ((Long) optionalM85647w.m86076c()).longValue();
        }
        Optional optionalM85637d = m85637d(sessionsMemoryCaptureFrequencyBackgroundMsM85705e);
        return (optionalM85637d.m86077d() && m85631J(((Long) optionalM85637d.m86076c()).longValue())) ? ((Long) optionalM85637d.m86076c()).longValue() : sessionsMemoryCaptureFrequencyBackgroundMsM85705e.m85706d().longValue();
    }

    /* JADX INFO: renamed from: C */
    public long m85651C() {
        ConfigurationConstants.SessionsMemoryCaptureFrequencyForegroundMs sessionsMemoryCaptureFrequencyForegroundMsM85707f = ConfigurationConstants.SessionsMemoryCaptureFrequencyForegroundMs.m85707f();
        Optional optionalM85644p = m85644p(sessionsMemoryCaptureFrequencyForegroundMsM85707f);
        if (optionalM85644p.m86077d() && m85631J(((Long) optionalM85644p.m86076c()).longValue())) {
            return ((Long) optionalM85644p.m86076c()).longValue();
        }
        Optional optionalM85647w = m85647w(sessionsMemoryCaptureFrequencyForegroundMsM85707f);
        if (optionalM85647w.m86077d() && m85631J(((Long) optionalM85647w.m86076c()).longValue())) {
            this.f91428c.m85730k(sessionsMemoryCaptureFrequencyForegroundMsM85707f.mo85675a(), ((Long) optionalM85647w.m86076c()).longValue());
            return ((Long) optionalM85647w.m86076c()).longValue();
        }
        Optional optionalM85637d = m85637d(sessionsMemoryCaptureFrequencyForegroundMsM85707f);
        if (optionalM85637d.m86077d() && m85631J(((Long) optionalM85637d.m86076c()).longValue())) {
            return ((Long) optionalM85637d.m86076c()).longValue();
        }
        return this.f91426a.isLastFetchFailed() ? sessionsMemoryCaptureFrequencyForegroundMsM85707f.m85709e().longValue() : sessionsMemoryCaptureFrequencyForegroundMsM85707f.m85708d().longValue();
    }

    /* JADX INFO: renamed from: D */
    public double m85652D() {
        ConfigurationConstants.SessionsSamplingRate sessionsSamplingRateM85710f = ConfigurationConstants.SessionsSamplingRate.m85710f();
        Optional optionalM85643o = m85643o(sessionsSamplingRateM85710f);
        if (optionalM85643o.m86077d()) {
            double dDoubleValue = ((Double) optionalM85643o.m86076c()).doubleValue() / 100.0d;
            if (m85632L(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Optional optionalM85646v = m85646v(sessionsSamplingRateM85710f);
        if (optionalM85646v.m86077d() && m85632L(((Double) optionalM85646v.m86076c()).doubleValue())) {
            this.f91428c.m85729j(sessionsSamplingRateM85710f.mo85675a(), ((Double) optionalM85646v.m86076c()).doubleValue());
            return ((Double) optionalM85646v.m86076c()).doubleValue();
        }
        Optional optionalM85636c = m85636c(sessionsSamplingRateM85710f);
        if (optionalM85636c.m86077d() && m85632L(((Double) optionalM85636c.m86076c()).doubleValue())) {
            return ((Double) optionalM85636c.m86076c()).doubleValue();
        }
        return this.f91426a.isLastFetchFailed() ? sessionsSamplingRateM85710f.m85712e().doubleValue() : sessionsSamplingRateM85710f.m85711d().doubleValue();
    }

    /* JADX INFO: renamed from: E */
    public long m85653E() {
        ConfigurationConstants.TraceEventCountBackground traceEventCountBackgroundM85713e = ConfigurationConstants.TraceEventCountBackground.m85713e();
        Optional optionalM85647w = m85647w(traceEventCountBackgroundM85713e);
        if (optionalM85647w.m86077d() && m85629H(((Long) optionalM85647w.m86076c()).longValue())) {
            this.f91428c.m85730k(traceEventCountBackgroundM85713e.mo85675a(), ((Long) optionalM85647w.m86076c()).longValue());
            return ((Long) optionalM85647w.m86076c()).longValue();
        }
        Optional optionalM85637d = m85637d(traceEventCountBackgroundM85713e);
        return (optionalM85637d.m86077d() && m85629H(((Long) optionalM85637d.m86076c()).longValue())) ? ((Long) optionalM85637d.m86076c()).longValue() : traceEventCountBackgroundM85713e.m85714d().longValue();
    }

    /* JADX INFO: renamed from: F */
    public long m85654F() {
        ConfigurationConstants.TraceEventCountForeground traceEventCountForegroundM85715e = ConfigurationConstants.TraceEventCountForeground.m85715e();
        Optional optionalM85647w = m85647w(traceEventCountForegroundM85715e);
        if (optionalM85647w.m86077d() && m85629H(((Long) optionalM85647w.m86076c()).longValue())) {
            this.f91428c.m85730k(traceEventCountForegroundM85715e.mo85675a(), ((Long) optionalM85647w.m86076c()).longValue());
            return ((Long) optionalM85647w.m86076c()).longValue();
        }
        Optional optionalM85637d = m85637d(traceEventCountForegroundM85715e);
        return (optionalM85637d.m86077d() && m85629H(((Long) optionalM85637d.m86076c()).longValue())) ? ((Long) optionalM85637d.m86076c()).longValue() : traceEventCountForegroundM85715e.m85716d().longValue();
    }

    /* JADX INFO: renamed from: G */
    public double m85655G() {
        ConfigurationConstants.TraceSamplingRate traceSamplingRateM85717f = ConfigurationConstants.TraceSamplingRate.m85717f();
        Optional optionalM85646v = m85646v(traceSamplingRateM85717f);
        if (optionalM85646v.m86077d() && m85632L(((Double) optionalM85646v.m86076c()).doubleValue())) {
            this.f91428c.m85729j(traceSamplingRateM85717f.mo85675a(), ((Double) optionalM85646v.m86076c()).doubleValue());
            return ((Double) optionalM85646v.m86076c()).doubleValue();
        }
        Optional optionalM85636c = m85636c(traceSamplingRateM85717f);
        if (optionalM85636c.m86077d() && m85632L(((Double) optionalM85636c.m86076c()).doubleValue())) {
            return ((Double) optionalM85636c.m86076c()).doubleValue();
        }
        return this.f91426a.isLastFetchFailed() ? traceSamplingRateM85717f.m85719e().doubleValue() : traceSamplingRateM85717f.m85718d().doubleValue();
    }

    /* JADX INFO: renamed from: K */
    public boolean m85656K() {
        Boolean boolM85663j = m85663j();
        return (boolM85663j == null || boolM85663j.booleanValue()) && m85664m();
    }

    /* JADX INFO: renamed from: O */
    public void m85657O(Context context) {
        f91424d.m85778i(Utils.m86096b(context));
        this.f91428c.m85728i(context);
    }

    /* JADX INFO: renamed from: P */
    public void m85658P(ImmutableBundle immutableBundle) {
        this.f91427b = immutableBundle;
    }

    /* JADX INFO: renamed from: a */
    public String m85659a() {
        String strM85682f;
        ConfigurationConstants.LogSourceName logSourceNameM85681e = ConfigurationConstants.LogSourceName.m85681e();
        if (BuildConfig.f91374a.booleanValue()) {
            return logSourceNameM85681e.m85684d();
        }
        String strMo85677c = logSourceNameM85681e.mo85677c();
        long jLongValue = strMo85677c != null ? ((Long) this.f91426a.getRemoteConfigValueOrDefault(strMo85677c, -1L)).longValue() : -1L;
        String strMo85675a = logSourceNameM85681e.mo85675a();
        if (!ConfigurationConstants.LogSourceName.m85683g(jLongValue) || (strM85682f = ConfigurationConstants.LogSourceName.m85682f(jLongValue)) == null) {
            Optional optionalM85638e = m85638e(logSourceNameM85681e);
            return optionalM85638e.m86077d() ? (String) optionalM85638e.m86076c() : logSourceNameM85681e.m85684d();
        }
        this.f91428c.m85731l(strMo85675a, strM85682f);
        return strM85682f;
    }

    /* JADX INFO: renamed from: f */
    public double m85660f() {
        ConfigurationConstants.FragmentSamplingRate fragmentSamplingRateM85679e = ConfigurationConstants.FragmentSamplingRate.m85679e();
        Optional optionalM85643o = m85643o(fragmentSamplingRateM85679e);
        if (optionalM85643o.m86077d()) {
            double dDoubleValue = ((Double) optionalM85643o.m86076c()).doubleValue() / 100.0d;
            if (m85632L(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Optional optionalM85646v = m85646v(fragmentSamplingRateM85679e);
        if (optionalM85646v.m86077d() && m85632L(((Double) optionalM85646v.m86076c()).doubleValue())) {
            this.f91428c.m85729j(fragmentSamplingRateM85679e.mo85675a(), ((Double) optionalM85646v.m86076c()).doubleValue());
            return ((Double) optionalM85646v.m86076c()).doubleValue();
        }
        Optional optionalM85636c = m85636c(fragmentSamplingRateM85679e);
        return (optionalM85636c.m86077d() && m85632L(((Double) optionalM85636c.m86076c()).doubleValue())) ? ((Double) optionalM85636c.m86076c()).doubleValue() : fragmentSamplingRateM85679e.m85680d().doubleValue();
    }

    /* JADX INFO: renamed from: h */
    public boolean m85661h() {
        ConfigurationConstants.ExperimentTTID experimentTTIDM85676e = ConfigurationConstants.ExperimentTTID.m85676e();
        Optional optionalM85642n = m85642n(experimentTTIDM85676e);
        if (optionalM85642n.m86077d()) {
            return ((Boolean) optionalM85642n.m86076c()).booleanValue();
        }
        Optional optionalM85645u = m85645u(experimentTTIDM85676e);
        if (optionalM85645u.m86077d()) {
            this.f91428c.m85732m(experimentTTIDM85676e.mo85675a(), ((Boolean) optionalM85645u.m86076c()).booleanValue());
            return ((Boolean) optionalM85645u.m86076c()).booleanValue();
        }
        Optional optionalM85635b = m85635b(experimentTTIDM85676e);
        return optionalM85635b.m86077d() ? ((Boolean) optionalM85635b.m86076c()).booleanValue() : experimentTTIDM85676e.m85678d().booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public Boolean m85662i() {
        ConfigurationConstants.CollectionDeactivated collectionDeactivatedM85671e = ConfigurationConstants.CollectionDeactivated.m85671e();
        Optional optionalM85642n = m85642n(collectionDeactivatedM85671e);
        return optionalM85642n.m86077d() ? (Boolean) optionalM85642n.m86076c() : collectionDeactivatedM85671e.m85673d();
    }

    /* JADX INFO: renamed from: j */
    public Boolean m85663j() {
        if (m85662i().booleanValue()) {
            return Boolean.FALSE;
        }
        ConfigurationConstants.CollectionEnabled collectionEnabledM85674d = ConfigurationConstants.CollectionEnabled.m85674d();
        Optional optionalM85635b = m85635b(collectionEnabledM85674d);
        if (optionalM85635b.m86077d()) {
            return (Boolean) optionalM85635b.m86076c();
        }
        Optional optionalM85642n = m85642n(collectionEnabledM85674d);
        if (optionalM85642n.m86077d()) {
            return (Boolean) optionalM85642n.m86076c();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public boolean m85664m() {
        return m85640k() && !m85641l();
    }

    /* JADX INFO: renamed from: q */
    public long m85665q() {
        ConfigurationConstants.NetworkEventCountBackground networkEventCountBackgroundM85685e = ConfigurationConstants.NetworkEventCountBackground.m85685e();
        Optional optionalM85647w = m85647w(networkEventCountBackgroundM85685e);
        if (optionalM85647w.m86077d() && m85629H(((Long) optionalM85647w.m86076c()).longValue())) {
            this.f91428c.m85730k(networkEventCountBackgroundM85685e.mo85675a(), ((Long) optionalM85647w.m86076c()).longValue());
            return ((Long) optionalM85647w.m86076c()).longValue();
        }
        Optional optionalM85637d = m85637d(networkEventCountBackgroundM85685e);
        return (optionalM85637d.m86077d() && m85629H(((Long) optionalM85637d.m86076c()).longValue())) ? ((Long) optionalM85637d.m86076c()).longValue() : networkEventCountBackgroundM85685e.m85686d().longValue();
    }

    /* JADX INFO: renamed from: r */
    public long m85666r() {
        ConfigurationConstants.NetworkEventCountForeground networkEventCountForegroundM85687e = ConfigurationConstants.NetworkEventCountForeground.m85687e();
        Optional optionalM85647w = m85647w(networkEventCountForegroundM85687e);
        if (optionalM85647w.m86077d() && m85629H(((Long) optionalM85647w.m86076c()).longValue())) {
            this.f91428c.m85730k(networkEventCountForegroundM85687e.mo85675a(), ((Long) optionalM85647w.m86076c()).longValue());
            return ((Long) optionalM85647w.m86076c()).longValue();
        }
        Optional optionalM85637d = m85637d(networkEventCountForegroundM85687e);
        return (optionalM85637d.m86077d() && m85629H(((Long) optionalM85637d.m86076c()).longValue())) ? ((Long) optionalM85637d.m86076c()).longValue() : networkEventCountForegroundM85687e.m85688d().longValue();
    }

    /* JADX INFO: renamed from: s */
    public double m85667s() {
        ConfigurationConstants.NetworkRequestSamplingRate networkRequestSamplingRateM85689f = ConfigurationConstants.NetworkRequestSamplingRate.m85689f();
        Optional optionalM85646v = m85646v(networkRequestSamplingRateM85689f);
        if (optionalM85646v.m86077d() && m85632L(((Double) optionalM85646v.m86076c()).doubleValue())) {
            this.f91428c.m85729j(networkRequestSamplingRateM85689f.mo85675a(), ((Double) optionalM85646v.m86076c()).doubleValue());
            return ((Double) optionalM85646v.m86076c()).doubleValue();
        }
        Optional optionalM85636c = m85636c(networkRequestSamplingRateM85689f);
        if (optionalM85636c.m86077d() && m85632L(((Double) optionalM85636c.m86076c()).doubleValue())) {
            return ((Double) optionalM85636c.m86076c()).doubleValue();
        }
        return this.f91426a.isLastFetchFailed() ? networkRequestSamplingRateM85689f.m85691e().doubleValue() : networkRequestSamplingRateM85689f.m85690d().doubleValue();
    }

    /* JADX INFO: renamed from: t */
    public long m85668t() {
        ConfigurationConstants.RateLimitSec rateLimitSecM85692e = ConfigurationConstants.RateLimitSec.m85692e();
        Optional optionalM85647w = m85647w(rateLimitSecM85692e);
        if (optionalM85647w.m86077d() && m85634N(((Long) optionalM85647w.m86076c()).longValue())) {
            this.f91428c.m85730k(rateLimitSecM85692e.mo85675a(), ((Long) optionalM85647w.m86076c()).longValue());
            return ((Long) optionalM85647w.m86076c()).longValue();
        }
        Optional optionalM85637d = m85637d(rateLimitSecM85692e);
        return (optionalM85637d.m86077d() && m85634N(((Long) optionalM85637d.m86076c()).longValue())) ? ((Long) optionalM85637d.m86076c()).longValue() : rateLimitSecM85692e.m85693d().longValue();
    }

    /* JADX INFO: renamed from: y */
    public long m85669y() {
        ConfigurationConstants.SessionsCpuCaptureFrequencyBackgroundMs sessionsCpuCaptureFrequencyBackgroundMsM85698e = ConfigurationConstants.SessionsCpuCaptureFrequencyBackgroundMs.m85698e();
        Optional optionalM85644p = m85644p(sessionsCpuCaptureFrequencyBackgroundMsM85698e);
        if (optionalM85644p.m86077d() && m85631J(((Long) optionalM85644p.m86076c()).longValue())) {
            return ((Long) optionalM85644p.m86076c()).longValue();
        }
        Optional optionalM85647w = m85647w(sessionsCpuCaptureFrequencyBackgroundMsM85698e);
        if (optionalM85647w.m86077d() && m85631J(((Long) optionalM85647w.m86076c()).longValue())) {
            this.f91428c.m85730k(sessionsCpuCaptureFrequencyBackgroundMsM85698e.mo85675a(), ((Long) optionalM85647w.m86076c()).longValue());
            return ((Long) optionalM85647w.m86076c()).longValue();
        }
        Optional optionalM85637d = m85637d(sessionsCpuCaptureFrequencyBackgroundMsM85698e);
        return (optionalM85637d.m86077d() && m85631J(((Long) optionalM85637d.m86076c()).longValue())) ? ((Long) optionalM85637d.m86076c()).longValue() : sessionsCpuCaptureFrequencyBackgroundMsM85698e.m85699d().longValue();
    }

    /* JADX INFO: renamed from: z */
    public long m85670z() {
        ConfigurationConstants.SessionsCpuCaptureFrequencyForegroundMs sessionsCpuCaptureFrequencyForegroundMsM85700f = ConfigurationConstants.SessionsCpuCaptureFrequencyForegroundMs.m85700f();
        Optional optionalM85644p = m85644p(sessionsCpuCaptureFrequencyForegroundMsM85700f);
        if (optionalM85644p.m86077d() && m85631J(((Long) optionalM85644p.m86076c()).longValue())) {
            return ((Long) optionalM85644p.m86076c()).longValue();
        }
        Optional optionalM85647w = m85647w(sessionsCpuCaptureFrequencyForegroundMsM85700f);
        if (optionalM85647w.m86077d() && m85631J(((Long) optionalM85647w.m86076c()).longValue())) {
            this.f91428c.m85730k(sessionsCpuCaptureFrequencyForegroundMsM85700f.mo85675a(), ((Long) optionalM85647w.m86076c()).longValue());
            return ((Long) optionalM85647w.m86076c()).longValue();
        }
        Optional optionalM85637d = m85637d(sessionsCpuCaptureFrequencyForegroundMsM85700f);
        if (optionalM85637d.m86077d() && m85631J(((Long) optionalM85637d.m86076c()).longValue())) {
            return ((Long) optionalM85637d.m86076c()).longValue();
        }
        return this.f91426a.isLastFetchFailed() ? sessionsCpuCaptureFrequencyForegroundMsM85700f.m85702e().longValue() : sessionsCpuCaptureFrequencyForegroundMsM85700f.m85701d().longValue();
    }
}
