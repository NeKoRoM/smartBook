package com.google.firebase.perf.config;

import com.google.firebase.perf.BuildConfig;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
final class ConfigurationConstants {

    /* JADX INFO: loaded from: classes8.dex */
    protected static final class CollectionDeactivated extends ConfigurationFlag<Boolean> {

        /* JADX INFO: renamed from: a */
        private static CollectionDeactivated f91429a;

        private CollectionDeactivated() {
        }

        /* JADX INFO: renamed from: e */
        protected static synchronized CollectionDeactivated m85671e() {
            try {
                if (f91429a == null) {
                    f91429a = new CollectionDeactivated();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91429a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: b */
        protected String mo85672b() {
            return "firebase_performance_collection_deactivated";
        }

        /* JADX INFO: renamed from: d */
        protected Boolean m85673d() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    protected static final class CollectionEnabled extends ConfigurationFlag<Boolean> {

        /* JADX INFO: renamed from: a */
        private static CollectionEnabled f91430a;

        private CollectionEnabled() {
        }

        /* JADX INFO: renamed from: d */
        protected static synchronized CollectionEnabled m85674d() {
            try {
                if (f91430a == null) {
                    f91430a = new CollectionEnabled();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91430a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "isEnabled";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: b */
        protected String mo85672b() {
            return "firebase_performance_collection_enabled";
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    protected static final class ExperimentTTID extends ConfigurationFlag<Boolean> {

        /* JADX INFO: renamed from: a */
        private static ExperimentTTID f91431a;

        private ExperimentTTID() {
        }

        /* JADX INFO: renamed from: e */
        protected static synchronized ExperimentTTID m85676e() {
            try {
                if (f91431a == null) {
                    f91431a = new ExperimentTTID();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91431a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.ExperimentTTID";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: b */
        protected String mo85672b() {
            return "experiment_app_start_ttid";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_experiment_app_start_ttid";
        }

        /* JADX INFO: renamed from: d */
        protected Boolean m85678d() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    protected static final class FragmentSamplingRate extends ConfigurationFlag<Double> {

        /* JADX INFO: renamed from: a */
        private static FragmentSamplingRate f91432a;

        private FragmentSamplingRate() {
        }

        /* JADX INFO: renamed from: e */
        protected static synchronized FragmentSamplingRate m85679e() {
            try {
                if (f91432a == null) {
                    f91432a = new FragmentSamplingRate();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91432a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.FragmentSamplingRate";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: b */
        protected String mo85672b() {
            return "fragment_sampling_percentage";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_vc_fragment_sampling_rate";
        }

        /* JADX INFO: renamed from: d */
        protected Double m85680d() {
            return Double.valueOf(0.0d);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    protected static final class LogSourceName extends ConfigurationFlag<String> {

        /* JADX INFO: renamed from: a */
        private static LogSourceName f91433a;

        /* JADX INFO: renamed from: b */
        private static final Map f91434b = Collections.unmodifiableMap(new HashMap<Long, String>() { // from class: com.google.firebase.perf.config.ConfigurationConstants.LogSourceName.1
            {
                put(461L, "FIREPERF_AUTOPUSH");
                put(462L, "FIREPERF");
                put(675L, "FIREPERF_INTERNAL_LOW");
                put(676L, "FIREPERF_INTERNAL_HIGH");
            }
        });

        private LogSourceName() {
        }

        /* JADX INFO: renamed from: e */
        public static synchronized LogSourceName m85681e() {
            try {
                if (f91433a == null) {
                    f91433a = new LogSourceName();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91433a;
        }

        /* JADX INFO: renamed from: f */
        protected static String m85682f(long j3) {
            return (String) f91434b.get(Long.valueOf(j3));
        }

        /* JADX INFO: renamed from: g */
        protected static boolean m85683g(long j3) {
            return f91434b.containsKey(Long.valueOf(j3));
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.LogSourceName";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_log_source";
        }

        /* JADX INFO: renamed from: d */
        protected String m85684d() {
            return BuildConfig.f91376c;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    protected static final class NetworkEventCountBackground extends ConfigurationFlag<Long> {

        /* JADX INFO: renamed from: a */
        private static NetworkEventCountBackground f91435a;

        private NetworkEventCountBackground() {
        }

        /* JADX INFO: renamed from: e */
        public static synchronized NetworkEventCountBackground m85685e() {
            try {
                if (f91435a == null) {
                    f91435a = new NetworkEventCountBackground();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91435a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.NetworkEventCountBackground";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_rl_network_event_count_bg";
        }

        /* JADX INFO: renamed from: d */
        protected Long m85686d() {
            return 70L;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    protected static final class NetworkEventCountForeground extends ConfigurationFlag<Long> {

        /* JADX INFO: renamed from: a */
        private static NetworkEventCountForeground f91436a;

        private NetworkEventCountForeground() {
        }

        /* JADX INFO: renamed from: e */
        public static synchronized NetworkEventCountForeground m85687e() {
            try {
                if (f91436a == null) {
                    f91436a = new NetworkEventCountForeground();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91436a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.NetworkEventCountForeground";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_rl_network_event_count_fg";
        }

        /* JADX INFO: renamed from: d */
        protected Long m85688d() {
            return 700L;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    protected static final class NetworkRequestSamplingRate extends ConfigurationFlag<Double> {

        /* JADX INFO: renamed from: a */
        private static NetworkRequestSamplingRate f91437a;

        private NetworkRequestSamplingRate() {
        }

        /* JADX INFO: renamed from: f */
        protected static synchronized NetworkRequestSamplingRate m85689f() {
            try {
                if (f91437a == null) {
                    f91437a = new NetworkRequestSamplingRate();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91437a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.NetworkRequestSamplingRate";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_vc_network_request_sampling_rate";
        }

        /* JADX INFO: renamed from: d */
        protected Double m85690d() {
            return Double.valueOf(1.0d);
        }

        /* JADX INFO: renamed from: e */
        protected Double m85691e() {
            return Double.valueOf(m85690d().doubleValue() / 1000.0d);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    protected static final class RateLimitSec extends ConfigurationFlag<Long> {

        /* JADX INFO: renamed from: a */
        private static RateLimitSec f91438a;

        private RateLimitSec() {
        }

        /* JADX INFO: renamed from: e */
        public static synchronized RateLimitSec m85692e() {
            try {
                if (f91438a == null) {
                    f91438a = new RateLimitSec();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91438a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.TimeLimitSec";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_rl_time_limit_sec";
        }

        /* JADX INFO: renamed from: d */
        protected Long m85693d() {
            return 600L;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    protected static final class SdkDisabledVersions extends ConfigurationFlag<String> {

        /* JADX INFO: renamed from: a */
        private static SdkDisabledVersions f91439a;

        protected SdkDisabledVersions() {
        }

        /* JADX INFO: renamed from: e */
        protected static synchronized SdkDisabledVersions m85694e() {
            try {
                if (f91439a == null) {
                    f91439a = new SdkDisabledVersions();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91439a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.SdkDisabledVersions";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_disabled_android_versions";
        }

        /* JADX INFO: renamed from: d */
        protected String m85695d() {
            return "";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    protected static final class SdkEnabled extends ConfigurationFlag<Boolean> {

        /* JADX INFO: renamed from: a */
        private static SdkEnabled f91440a;

        protected SdkEnabled() {
        }

        /* JADX INFO: renamed from: e */
        protected static synchronized SdkEnabled m85696e() {
            try {
                if (f91440a == null) {
                    f91440a = new SdkEnabled();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91440a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.SdkEnabled";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_enabled";
        }

        /* JADX INFO: renamed from: d */
        protected Boolean m85697d() {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    protected static final class SessionsCpuCaptureFrequencyBackgroundMs extends ConfigurationFlag<Long> {

        /* JADX INFO: renamed from: a */
        private static SessionsCpuCaptureFrequencyBackgroundMs f91441a;

        private SessionsCpuCaptureFrequencyBackgroundMs() {
        }

        /* JADX INFO: renamed from: e */
        public static synchronized SessionsCpuCaptureFrequencyBackgroundMs m85698e() {
            try {
                if (f91441a == null) {
                    f91441a = new SessionsCpuCaptureFrequencyBackgroundMs();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91441a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: b */
        protected String mo85672b() {
            return "sessions_cpu_capture_frequency_bg_ms";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_session_gauge_cpu_capture_frequency_bg_ms";
        }

        /* JADX INFO: renamed from: d */
        protected Long m85699d() {
            return 0L;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    protected static final class SessionsCpuCaptureFrequencyForegroundMs extends ConfigurationFlag<Long> {

        /* JADX INFO: renamed from: a */
        private static SessionsCpuCaptureFrequencyForegroundMs f91442a;

        private SessionsCpuCaptureFrequencyForegroundMs() {
        }

        /* JADX INFO: renamed from: f */
        public static synchronized SessionsCpuCaptureFrequencyForegroundMs m85700f() {
            try {
                if (f91442a == null) {
                    f91442a = new SessionsCpuCaptureFrequencyForegroundMs();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91442a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.SessionsCpuCaptureFrequencyForegroundMs";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: b */
        protected String mo85672b() {
            return "sessions_cpu_capture_frequency_fg_ms";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_session_gauge_cpu_capture_frequency_fg_ms";
        }

        /* JADX INFO: renamed from: d */
        protected Long m85701d() {
            return 100L;
        }

        /* JADX INFO: renamed from: e */
        protected Long m85702e() {
            return Long.valueOf(m85701d().longValue() * 3);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    protected static final class SessionsMaxDurationMinutes extends ConfigurationFlag<Long> {

        /* JADX INFO: renamed from: a */
        private static SessionsMaxDurationMinutes f91443a;

        private SessionsMaxDurationMinutes() {
        }

        /* JADX INFO: renamed from: e */
        public static synchronized SessionsMaxDurationMinutes m85703e() {
            try {
                if (f91443a == null) {
                    f91443a = new SessionsMaxDurationMinutes();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91443a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.SessionsMaxDurationMinutes";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: b */
        protected String mo85672b() {
            return "sessions_max_length_minutes";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_session_max_duration_min";
        }

        /* JADX INFO: renamed from: d */
        protected Long m85704d() {
            return 240L;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    protected static final class SessionsMemoryCaptureFrequencyBackgroundMs extends ConfigurationFlag<Long> {

        /* JADX INFO: renamed from: a */
        private static SessionsMemoryCaptureFrequencyBackgroundMs f91444a;

        private SessionsMemoryCaptureFrequencyBackgroundMs() {
        }

        /* JADX INFO: renamed from: e */
        public static synchronized SessionsMemoryCaptureFrequencyBackgroundMs m85705e() {
            try {
                if (f91444a == null) {
                    f91444a = new SessionsMemoryCaptureFrequencyBackgroundMs();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91444a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: b */
        protected String mo85672b() {
            return "sessions_memory_capture_frequency_bg_ms";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_session_gauge_memory_capture_frequency_bg_ms";
        }

        /* JADX INFO: renamed from: d */
        protected Long m85706d() {
            return 0L;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    protected static final class SessionsMemoryCaptureFrequencyForegroundMs extends ConfigurationFlag<Long> {

        /* JADX INFO: renamed from: a */
        private static SessionsMemoryCaptureFrequencyForegroundMs f91445a;

        private SessionsMemoryCaptureFrequencyForegroundMs() {
        }

        /* JADX INFO: renamed from: f */
        public static synchronized SessionsMemoryCaptureFrequencyForegroundMs m85707f() {
            try {
                if (f91445a == null) {
                    f91445a = new SessionsMemoryCaptureFrequencyForegroundMs();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91445a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.SessionsMemoryCaptureFrequencyForegroundMs";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: b */
        protected String mo85672b() {
            return "sessions_memory_capture_frequency_fg_ms";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_session_gauge_memory_capture_frequency_fg_ms";
        }

        /* JADX INFO: renamed from: d */
        protected Long m85708d() {
            return 100L;
        }

        /* JADX INFO: renamed from: e */
        protected Long m85709e() {
            return Long.valueOf(m85708d().longValue() * 3);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    protected static final class SessionsSamplingRate extends ConfigurationFlag<Double> {

        /* JADX INFO: renamed from: a */
        private static SessionsSamplingRate f91446a;

        private SessionsSamplingRate() {
        }

        /* JADX INFO: renamed from: f */
        public static synchronized SessionsSamplingRate m85710f() {
            try {
                if (f91446a == null) {
                    f91446a = new SessionsSamplingRate();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91446a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.SessionSamplingRate";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: b */
        protected String mo85672b() {
            return "sessions_sampling_percentage";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_vc_session_sampling_rate";
        }

        /* JADX INFO: renamed from: d */
        protected Double m85711d() {
            return Double.valueOf(0.01d);
        }

        /* JADX INFO: renamed from: e */
        protected Double m85712e() {
            return Double.valueOf(m85711d().doubleValue() / 1000.0d);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    protected static final class TraceEventCountBackground extends ConfigurationFlag<Long> {

        /* JADX INFO: renamed from: a */
        private static TraceEventCountBackground f91447a;

        private TraceEventCountBackground() {
        }

        /* JADX INFO: renamed from: e */
        public static synchronized TraceEventCountBackground m85713e() {
            try {
                if (f91447a == null) {
                    f91447a = new TraceEventCountBackground();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91447a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.TraceEventCountBackground";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_rl_trace_event_count_bg";
        }

        /* JADX INFO: renamed from: d */
        protected Long m85714d() {
            return 30L;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    protected static final class TraceEventCountForeground extends ConfigurationFlag<Long> {

        /* JADX INFO: renamed from: a */
        private static TraceEventCountForeground f91448a;

        private TraceEventCountForeground() {
        }

        /* JADX INFO: renamed from: e */
        public static synchronized TraceEventCountForeground m85715e() {
            try {
                if (f91448a == null) {
                    f91448a = new TraceEventCountForeground();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91448a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.TraceEventCountForeground";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_rl_trace_event_count_fg";
        }

        /* JADX INFO: renamed from: d */
        protected Long m85716d() {
            return 300L;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    protected static final class TraceSamplingRate extends ConfigurationFlag<Double> {

        /* JADX INFO: renamed from: a */
        private static TraceSamplingRate f91449a;

        private TraceSamplingRate() {
        }

        /* JADX INFO: renamed from: f */
        protected static synchronized TraceSamplingRate m85717f() {
            try {
                if (f91449a == null) {
                    f91449a = new TraceSamplingRate();
                }
            } catch (Throwable th) {
                throw th;
            }
            return f91449a;
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: a */
        protected String mo85675a() {
            return "com.google.firebase.perf.TraceSamplingRate";
        }

        @Override // com.google.firebase.perf.config.ConfigurationFlag
        /* JADX INFO: renamed from: c */
        protected String mo85677c() {
            return "fpr_vc_trace_sampling_rate";
        }

        /* JADX INFO: renamed from: d */
        protected Double m85718d() {
            return Double.valueOf(1.0d);
        }

        /* JADX INFO: renamed from: e */
        protected Double m85719e() {
            return Double.valueOf(m85718d().doubleValue() / 1000.0d);
        }
    }
}
