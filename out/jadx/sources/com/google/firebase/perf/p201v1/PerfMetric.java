package com.google.firebase.perf.p201v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;

/* JADX INFO: loaded from: classes13.dex */
public final class PerfMetric extends GeneratedMessageLite<PerfMetric, Builder> implements PerfMetricOrBuilder {
    public static final int APPLICATION_INFO_FIELD_NUMBER = 1;
    private static final PerfMetric DEFAULT_INSTANCE;
    public static final int GAUGE_METRIC_FIELD_NUMBER = 4;
    public static final int NETWORK_REQUEST_METRIC_FIELD_NUMBER = 3;
    private static volatile Parser<PerfMetric> PARSER = null;
    public static final int TRACE_METRIC_FIELD_NUMBER = 2;
    public static final int TRANSPORT_INFO_FIELD_NUMBER = 5;
    private ApplicationInfo applicationInfo_;
    private int bitField0_;
    private GaugeMetric gaugeMetric_;
    private NetworkRequestMetric networkRequestMetric_;
    private TraceMetric traceMetric_;
    private TransportInfo transportInfo_;

    /* JADX INFO: renamed from: com.google.firebase.perf.v1.PerfMetric$1 */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class C121761 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f91812a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f91812a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91812a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f91812a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f91812a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f91812a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f91812a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f91812a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<PerfMetric, Builder> implements PerfMetricOrBuilder {
        private Builder() {
            super(PerfMetric.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(C121761 c121761) {
            this();
        }

        @Override // com.google.firebase.perf.p201v1.PerfMetricOrBuilder
        /* JADX INFO: renamed from: a */
        public NetworkRequestMetric mo86289a() {
            return ((PerfMetric) this.instance).mo86289a();
        }

        @Override // com.google.firebase.perf.p201v1.PerfMetricOrBuilder
        /* JADX INFO: renamed from: b */
        public GaugeMetric mo86290b() {
            return ((PerfMetric) this.instance).mo86290b();
        }

        @Override // com.google.firebase.perf.p201v1.PerfMetricOrBuilder
        /* JADX INFO: renamed from: c */
        public boolean mo86291c() {
            return ((PerfMetric) this.instance).mo86291c();
        }

        @Override // com.google.firebase.perf.p201v1.PerfMetricOrBuilder
        /* JADX INFO: renamed from: d */
        public boolean mo86292d() {
            return ((PerfMetric) this.instance).mo86292d();
        }

        @Override // com.google.firebase.perf.p201v1.PerfMetricOrBuilder
        /* JADX INFO: renamed from: e */
        public boolean mo86293e() {
            return ((PerfMetric) this.instance).mo86293e();
        }

        @Override // com.google.firebase.perf.p201v1.PerfMetricOrBuilder
        /* JADX INFO: renamed from: f */
        public TraceMetric mo86294f() {
            return ((PerfMetric) this.instance).mo86294f();
        }

        /* JADX INFO: renamed from: h */
        public Builder m86297h(ApplicationInfo.Builder builder) {
            copyOnWrite();
            ((PerfMetric) this.instance).m86285o(builder.build());
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m86298i(GaugeMetric gaugeMetric) {
            copyOnWrite();
            ((PerfMetric) this.instance).m86286p(gaugeMetric);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public Builder m86299l(NetworkRequestMetric networkRequestMetric) {
            copyOnWrite();
            ((PerfMetric) this.instance).m86287q(networkRequestMetric);
            return this;
        }

        /* JADX INFO: renamed from: m */
        public Builder m86300m(TraceMetric traceMetric) {
            copyOnWrite();
            ((PerfMetric) this.instance).m86288r(traceMetric);
            return this;
        }
    }

    static {
        PerfMetric perfMetric = new PerfMetric();
        DEFAULT_INSTANCE = perfMetric;
        GeneratedMessageLite.registerDefaultInstance(PerfMetric.class, perfMetric);
    }

    private PerfMetric() {
    }

    /* JADX INFO: renamed from: n */
    public static Builder m86284n() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m86285o(ApplicationInfo applicationInfo) {
        applicationInfo.getClass();
        this.applicationInfo_ = applicationInfo;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m86286p(GaugeMetric gaugeMetric) {
        gaugeMetric.getClass();
        this.gaugeMetric_ = gaugeMetric;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m86287q(NetworkRequestMetric networkRequestMetric) {
        networkRequestMetric.getClass();
        this.networkRequestMetric_ = networkRequestMetric;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public void m86288r(TraceMetric traceMetric) {
        traceMetric.getClass();
        this.traceMetric_ = traceMetric;
        this.bitField0_ |= 2;
    }

    @Override // com.google.firebase.perf.p201v1.PerfMetricOrBuilder
    /* JADX INFO: renamed from: a */
    public NetworkRequestMetric mo86289a() {
        NetworkRequestMetric networkRequestMetric = this.networkRequestMetric_;
        return networkRequestMetric == null ? NetworkRequestMetric.m86234y() : networkRequestMetric;
    }

    @Override // com.google.firebase.perf.p201v1.PerfMetricOrBuilder
    /* JADX INFO: renamed from: b */
    public GaugeMetric mo86290b() {
        GaugeMetric gaugeMetric = this.gaugeMetric_;
        return gaugeMetric == null ? GaugeMetric.m86184r() : gaugeMetric;
    }

    @Override // com.google.firebase.perf.p201v1.PerfMetricOrBuilder
    /* JADX INFO: renamed from: c */
    public boolean mo86291c() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.firebase.perf.p201v1.PerfMetricOrBuilder
    /* JADX INFO: renamed from: d */
    public boolean mo86292d() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        C121761 c121761 = null;
        switch (C121761.f91812a[methodToInvoke.ordinal()]) {
            case 1:
                return new PerfMetric();
            case 2:
                return new Builder(c121761);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "applicationInfo_", "traceMetric_", "networkRequestMetric_", "gaugeMetric_", "transportInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<PerfMetric> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (PerfMetric.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.firebase.perf.p201v1.PerfMetricOrBuilder
    /* JADX INFO: renamed from: e */
    public boolean mo86293e() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.firebase.perf.p201v1.PerfMetricOrBuilder
    /* JADX INFO: renamed from: f */
    public TraceMetric mo86294f() {
        TraceMetric traceMetric = this.traceMetric_;
        return traceMetric == null ? TraceMetric.m86317A() : traceMetric;
    }

    /* JADX INFO: renamed from: l */
    public ApplicationInfo m86295l() {
        ApplicationInfo applicationInfo = this.applicationInfo_;
        return applicationInfo == null ? ApplicationInfo.m86128n() : applicationInfo;
    }

    /* JADX INFO: renamed from: m */
    public boolean m86296m() {
        return (this.bitField0_ & 1) != 0;
    }
}
