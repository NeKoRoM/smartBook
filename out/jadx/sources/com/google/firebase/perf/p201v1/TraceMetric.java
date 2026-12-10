package com.google.firebase.perf.p201v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class TraceMetric extends GeneratedMessageLite<TraceMetric, Builder> implements TraceMetricOrBuilder {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final TraceMetric DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Parser<TraceMetric> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private long durationUs_;
    private boolean isAuto_;
    private MapFieldLite<String, Long> counters_ = MapFieldLite.emptyMapField();
    private MapFieldLite<String, String> customAttributes_ = MapFieldLite.emptyMapField();
    private String name_ = "";
    private Internal.ProtobufList<TraceMetric> subtraces_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<PerfSession> perfSessions_ = GeneratedMessageLite.emptyProtobufList();

    /* JADX INFO: renamed from: com.google.firebase.perf.v1.TraceMetric$1 */
    static /* synthetic */ class C121801 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f91820a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f91820a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91820a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f91820a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f91820a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f91820a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f91820a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f91820a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<TraceMetric, Builder> implements TraceMetricOrBuilder {
        private Builder() {
            super(TraceMetric.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(C121801 c121801) {
            this();
        }

        /* JADX INFO: renamed from: h */
        public Builder m86351h(Iterable iterable) {
            copyOnWrite();
            ((TraceMetric) this.instance).m86337q(iterable);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m86352i(Iterable iterable) {
            copyOnWrite();
            ((TraceMetric) this.instance).m86338r(iterable);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public Builder m86353l(PerfSession perfSession) {
            copyOnWrite();
            ((TraceMetric) this.instance).m86339s(perfSession);
            return this;
        }

        /* JADX INFO: renamed from: m */
        public Builder m86354m(TraceMetric traceMetric) {
            copyOnWrite();
            ((TraceMetric) this.instance).m86340t(traceMetric);
            return this;
        }

        /* JADX INFO: renamed from: n */
        public Builder m86355n(Map map) {
            copyOnWrite();
            ((TraceMetric) this.instance).m86318C().putAll(map);
            return this;
        }

        /* JADX INFO: renamed from: o */
        public Builder m86356o(Map map) {
            copyOnWrite();
            ((TraceMetric) this.instance).m86319D().putAll(map);
            return this;
        }

        /* JADX INFO: renamed from: p */
        public Builder m86357p(String str, long j3) {
            str.getClass();
            copyOnWrite();
            ((TraceMetric) this.instance).m86318C().put(str, Long.valueOf(j3));
            return this;
        }

        /* JADX INFO: renamed from: q */
        public Builder m86358q(String str, String str2) {
            str.getClass();
            str2.getClass();
            copyOnWrite();
            ((TraceMetric) this.instance).m86319D().put(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: r */
        public Builder m86359r(long j3) {
            copyOnWrite();
            ((TraceMetric) this.instance).m86325M(j3);
            return this;
        }

        /* JADX INFO: renamed from: s */
        public Builder m86360s(long j3) {
            copyOnWrite();
            ((TraceMetric) this.instance).m86326N(j3);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public Builder m86361t(String str) {
            copyOnWrite();
            ((TraceMetric) this.instance).setName(str);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class CountersDefaultEntryHolder {

        /* JADX INFO: renamed from: a */
        static final MapEntryLite f91821a = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.INT64, 0L);
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class CustomAttributesDefaultEntryHolder {

        /* JADX INFO: renamed from: a */
        static final MapEntryLite f91822a;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            f91822a = MapEntryLite.newDefaultInstance(fieldType, "", fieldType, "");
        }
    }

    static {
        TraceMetric traceMetric = new TraceMetric();
        DEFAULT_INSTANCE = traceMetric;
        GeneratedMessageLite.registerDefaultInstance(TraceMetric.class, traceMetric);
    }

    private TraceMetric() {
    }

    /* JADX INFO: renamed from: A */
    public static TraceMetric m86317A() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public Map m86318C() {
        return m86322J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public Map m86319D() {
        return m86323K();
    }

    /* JADX INFO: renamed from: H */
    private MapFieldLite m86320H() {
        return this.counters_;
    }

    /* JADX INFO: renamed from: I */
    private MapFieldLite m86321I() {
        return this.customAttributes_;
    }

    /* JADX INFO: renamed from: J */
    private MapFieldLite m86322J() {
        if (!this.counters_.isMutable()) {
            this.counters_ = this.counters_.mutableCopy();
        }
        return this.counters_;
    }

    /* JADX INFO: renamed from: K */
    private MapFieldLite m86323K() {
        if (!this.customAttributes_.isMutable()) {
            this.customAttributes_ = this.customAttributes_.mutableCopy();
        }
        return this.customAttributes_;
    }

    /* JADX INFO: renamed from: L */
    public static Builder m86324L() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public void m86325M(long j3) {
        this.bitField0_ |= 4;
        this.clientStartTimeUs_ = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public void m86326N(long j3) {
        this.bitField0_ |= 8;
        this.durationUs_ = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m86337q(Iterable iterable) {
        m86341v();
        AbstractMessageLite.addAll(iterable, (List) this.perfSessions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public void m86338r(Iterable iterable) {
        m86342w();
        AbstractMessageLite.addAll(iterable, (List) this.subtraces_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public void m86339s(PerfSession perfSession) {
        perfSession.getClass();
        m86341v();
        this.perfSessions_.add(perfSession);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m86340t(TraceMetric traceMetric) {
        traceMetric.getClass();
        m86342w();
        this.subtraces_.add(traceMetric);
    }

    /* JADX INFO: renamed from: v */
    private void m86341v() {
        Internal.ProtobufList<PerfSession> protobufList = this.perfSessions_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.perfSessions_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: renamed from: w */
    private void m86342w() {
        Internal.ProtobufList<TraceMetric> protobufList = this.subtraces_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.subtraces_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: renamed from: B */
    public long m86343B() {
        return this.durationUs_;
    }

    /* JADX INFO: renamed from: E */
    public List m86344E() {
        return this.perfSessions_;
    }

    /* JADX INFO: renamed from: F */
    public List m86345F() {
        return this.subtraces_;
    }

    /* JADX INFO: renamed from: G */
    public boolean m86346G() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        C121801 c121801 = null;
        switch (C121801.f91820a[methodToInvoke.ordinal()]) {
            case 1:
                return new TraceMetric();
            case 2:
                return new Builder(c121801);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", CountersDefaultEntryHolder.f91821a, "subtraces_", TraceMetric.class, "customAttributes_", CustomAttributesDefaultEntryHolder.f91822a, "perfSessions_", PerfSession.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<TraceMetric> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (TraceMetric.class) {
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

    public String getName() {
        return this.name_;
    }

    /* JADX INFO: renamed from: u */
    public boolean m86347u(String str) {
        str.getClass();
        return m86321I().containsKey(str);
    }

    /* JADX INFO: renamed from: x */
    public int m86348x() {
        return m86320H().size();
    }

    /* JADX INFO: renamed from: y */
    public Map m86349y() {
        return Collections.unmodifiableMap(m86320H());
    }

    /* JADX INFO: renamed from: z */
    public Map m86350z() {
        return Collections.unmodifiableMap(m86321I());
    }
}
