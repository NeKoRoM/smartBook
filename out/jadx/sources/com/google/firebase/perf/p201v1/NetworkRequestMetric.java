package com.google.firebase.perf.p201v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class NetworkRequestMetric extends GeneratedMessageLite<NetworkRequestMetric, Builder> implements NetworkRequestMetricOrBuilder {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 7;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 12;
    private static final NetworkRequestMetric DEFAULT_INSTANCE;
    public static final int HTTP_METHOD_FIELD_NUMBER = 2;
    public static final int HTTP_RESPONSE_CODE_FIELD_NUMBER = 5;
    public static final int NETWORK_CLIENT_ERROR_REASON_FIELD_NUMBER = 11;
    private static volatile Parser<NetworkRequestMetric> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 13;
    public static final int REQUEST_PAYLOAD_BYTES_FIELD_NUMBER = 3;
    public static final int RESPONSE_CONTENT_TYPE_FIELD_NUMBER = 6;
    public static final int RESPONSE_PAYLOAD_BYTES_FIELD_NUMBER = 4;
    public static final int TIME_TO_REQUEST_COMPLETED_US_FIELD_NUMBER = 8;
    public static final int TIME_TO_RESPONSE_COMPLETED_US_FIELD_NUMBER = 10;
    public static final int TIME_TO_RESPONSE_INITIATED_US_FIELD_NUMBER = 9;
    public static final int URL_FIELD_NUMBER = 1;
    private int bitField0_;
    private long clientStartTimeUs_;
    private int httpMethod_;
    private int httpResponseCode_;
    private int networkClientErrorReason_;
    private long requestPayloadBytes_;
    private long responsePayloadBytes_;
    private long timeToRequestCompletedUs_;
    private long timeToResponseCompletedUs_;
    private long timeToResponseInitiatedUs_;
    private MapFieldLite<String, String> customAttributes_ = MapFieldLite.emptyMapField();
    private String url_ = "";
    private String responseContentType_ = "";
    private Internal.ProtobufList<PerfSession> perfSessions_ = GeneratedMessageLite.emptyProtobufList();

    /* JADX INFO: renamed from: com.google.firebase.perf.v1.NetworkRequestMetric$1 */
    static /* synthetic */ class C121731 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f91790a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f91790a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91790a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f91790a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f91790a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f91790a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f91790a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f91790a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<NetworkRequestMetric, Builder> implements NetworkRequestMetricOrBuilder {
        private Builder() {
            super(NetworkRequestMetric.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(C121731 c121731) {
            this();
        }

        /* JADX INFO: renamed from: h */
        public Builder m86254h(Iterable iterable) {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86231u(iterable);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m86255i() {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86232v();
            return this;
        }

        /* JADX INFO: renamed from: l */
        public long m86256l() {
            return ((NetworkRequestMetric) this.instance).m86242H();
        }

        /* JADX INFO: renamed from: m */
        public boolean m86257m() {
            return ((NetworkRequestMetric) this.instance).m86244J();
        }

        /* JADX INFO: renamed from: n */
        public boolean m86258n() {
            return ((NetworkRequestMetric) this.instance).m86246L();
        }

        /* JADX INFO: renamed from: o */
        public boolean m86259o() {
            return ((NetworkRequestMetric) this.instance).m86250P();
        }

        /* JADX INFO: renamed from: p */
        public Builder m86260p(long j3) {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86206S(j3);
            return this;
        }

        /* JADX INFO: renamed from: q */
        public Builder m86261q(HttpMethod httpMethod) {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86207T(httpMethod);
            return this;
        }

        /* JADX INFO: renamed from: r */
        public Builder m86262r(int i3) {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86208U(i3);
            return this;
        }

        /* JADX INFO: renamed from: s */
        public Builder m86263s(NetworkClientErrorReason networkClientErrorReason) {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86209V(networkClientErrorReason);
            return this;
        }

        /* JADX INFO: renamed from: t */
        public Builder m86264t(long j3) {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86210W(j3);
            return this;
        }

        /* JADX INFO: renamed from: u */
        public Builder m86265u(String str) {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86211X(str);
            return this;
        }

        /* JADX INFO: renamed from: v */
        public Builder m86266v(long j3) {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86212Y(j3);
            return this;
        }

        /* JADX INFO: renamed from: w */
        public Builder m86267w(long j3) {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86213Z(j3);
            return this;
        }

        /* JADX INFO: renamed from: x */
        public Builder m86268x(long j3) {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86214a0(j3);
            return this;
        }

        /* JADX INFO: renamed from: y */
        public Builder m86269y(long j3) {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86215b0(j3);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public Builder m86270z(String str) {
            copyOnWrite();
            ((NetworkRequestMetric) this.instance).m86216c0(str);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class CustomAttributesDefaultEntryHolder {

        /* JADX INFO: renamed from: a */
        static final MapEntryLite f91791a;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            f91791a = MapEntryLite.newDefaultInstance(fieldType, "", fieldType, "");
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public enum HttpMethod implements Internal.EnumLite {
        HTTP_METHOD_UNKNOWN(0),
        GET(1),
        PUT(2),
        POST(3),
        DELETE(4),
        HEAD(5),
        PATCH(6),
        OPTIONS(7),
        TRACE(8),
        CONNECT(9);


        /* JADX INFO: renamed from: n */
        private static final Internal.EnumLiteMap f91802n = new Internal.EnumLiteMap<HttpMethod>() { // from class: com.google.firebase.perf.v1.NetworkRequestMetric.HttpMethod.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public HttpMethod findValueByNumber(int i3) {
                return HttpMethod.m86272b(i3);
            }
        };

        /* JADX INFO: renamed from: b */
        private final int f91804b;

        /* JADX INFO: loaded from: classes12.dex */
        private static final class HttpMethodVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a */
            static final Internal.EnumVerifier f91805a = new HttpMethodVerifier();

            private HttpMethodVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i3) {
                return HttpMethod.m86272b(i3) != null;
            }
        }

        HttpMethod(int i3) {
            this.f91804b = i3;
        }

        /* JADX INFO: renamed from: b */
        public static HttpMethod m86272b(int i3) {
            switch (i3) {
                case 0:
                    return HTTP_METHOD_UNKNOWN;
                case 1:
                    return GET;
                case 2:
                    return PUT;
                case 3:
                    return POST;
                case 4:
                    return DELETE;
                case 5:
                    return HEAD;
                case 6:
                    return PATCH;
                case 7:
                    return OPTIONS;
                case 8:
                    return TRACE;
                case 9:
                    return CONNECT;
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: c */
        public static Internal.EnumVerifier m86273c() {
            return HttpMethodVerifier.f91805a;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.f91804b;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum NetworkClientErrorReason implements Internal.EnumLite {
        NETWORK_CLIENT_ERROR_REASON_UNKNOWN(0),
        GENERIC_CLIENT_ERROR(1);


        /* JADX INFO: renamed from: f */
        private static final Internal.EnumLiteMap f91808f = new Internal.EnumLiteMap<NetworkClientErrorReason>() { // from class: com.google.firebase.perf.v1.NetworkRequestMetric.NetworkClientErrorReason.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public NetworkClientErrorReason findValueByNumber(int i3) {
                return NetworkClientErrorReason.m86276b(i3);
            }
        };

        /* JADX INFO: renamed from: b */
        private final int f91810b;

        /* JADX INFO: loaded from: classes6.dex */
        private static final class NetworkClientErrorReasonVerifier implements Internal.EnumVerifier {

            /* JADX INFO: renamed from: a */
            static final Internal.EnumVerifier f91811a = new NetworkClientErrorReasonVerifier();

            private NetworkClientErrorReasonVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int i3) {
                return NetworkClientErrorReason.m86276b(i3) != null;
            }
        }

        NetworkClientErrorReason(int i3) {
            this.f91810b = i3;
        }

        /* JADX INFO: renamed from: b */
        public static NetworkClientErrorReason m86276b(int i3) {
            if (i3 == 0) {
                return NETWORK_CLIENT_ERROR_REASON_UNKNOWN;
            }
            if (i3 != 1) {
                return null;
            }
            return GENERIC_CLIENT_ERROR;
        }

        /* JADX INFO: renamed from: c */
        public static Internal.EnumVerifier m86277c() {
            return NetworkClientErrorReasonVerifier.f91811a;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.f91810b;
        }
    }

    static {
        NetworkRequestMetric networkRequestMetric = new NetworkRequestMetric();
        DEFAULT_INSTANCE = networkRequestMetric;
        GeneratedMessageLite.registerDefaultInstance(NetworkRequestMetric.class, networkRequestMetric);
    }

    private NetworkRequestMetric() {
    }

    /* JADX INFO: renamed from: R */
    public static Builder m86205R() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m86206S(long j3) {
        this.bitField0_ |= 128;
        this.clientStartTimeUs_ = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public void m86207T(HttpMethod httpMethod) {
        this.httpMethod_ = httpMethod.getNumber();
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m86208U(int i3) {
        this.bitField0_ |= 32;
        this.httpResponseCode_ = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public void m86209V(NetworkClientErrorReason networkClientErrorReason) {
        this.networkClientErrorReason_ = networkClientErrorReason.getNumber();
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public void m86210W(long j3) {
        this.bitField0_ |= 4;
        this.requestPayloadBytes_ = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public void m86211X(String str) {
        str.getClass();
        this.bitField0_ |= 64;
        this.responseContentType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public void m86212Y(long j3) {
        this.bitField0_ |= 8;
        this.responsePayloadBytes_ = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public void m86213Z(long j3) {
        this.bitField0_ |= 256;
        this.timeToRequestCompletedUs_ = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public void m86214a0(long j3) {
        this.bitField0_ |= 1024;
        this.timeToResponseCompletedUs_ = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public void m86215b0(long j3) {
        this.bitField0_ |= 512;
        this.timeToResponseInitiatedUs_ = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public void m86216c0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.url_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m86231u(Iterable iterable) {
        m86233w();
        AbstractMessageLite.addAll(iterable, (List) this.perfSessions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public void m86232v() {
        this.bitField0_ &= -65;
        this.responseContentType_ = m86234y().m86238D();
    }

    /* JADX INFO: renamed from: w */
    private void m86233w() {
        Internal.ProtobufList<PerfSession> protobufList = this.perfSessions_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.perfSessions_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    /* JADX INFO: renamed from: y */
    public static NetworkRequestMetric m86234y() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: A */
    public int m86235A() {
        return this.httpResponseCode_;
    }

    /* JADX INFO: renamed from: B */
    public List m86236B() {
        return this.perfSessions_;
    }

    /* JADX INFO: renamed from: C */
    public long m86237C() {
        return this.requestPayloadBytes_;
    }

    /* JADX INFO: renamed from: D */
    public String m86238D() {
        return this.responseContentType_;
    }

    /* JADX INFO: renamed from: E */
    public long m86239E() {
        return this.responsePayloadBytes_;
    }

    /* JADX INFO: renamed from: F */
    public long m86240F() {
        return this.timeToRequestCompletedUs_;
    }

    /* JADX INFO: renamed from: G */
    public long m86241G() {
        return this.timeToResponseCompletedUs_;
    }

    /* JADX INFO: renamed from: H */
    public long m86242H() {
        return this.timeToResponseInitiatedUs_;
    }

    /* JADX INFO: renamed from: I */
    public String m86243I() {
        return this.url_;
    }

    /* JADX INFO: renamed from: J */
    public boolean m86244J() {
        return (this.bitField0_ & 128) != 0;
    }

    /* JADX INFO: renamed from: K */
    public boolean m86245K() {
        return (this.bitField0_ & 2) != 0;
    }

    /* JADX INFO: renamed from: L */
    public boolean m86246L() {
        return (this.bitField0_ & 32) != 0;
    }

    /* JADX INFO: renamed from: M */
    public boolean m86247M() {
        return (this.bitField0_ & 4) != 0;
    }

    /* JADX INFO: renamed from: N */
    public boolean m86248N() {
        return (this.bitField0_ & 8) != 0;
    }

    /* JADX INFO: renamed from: O */
    public boolean m86249O() {
        return (this.bitField0_ & 256) != 0;
    }

    /* JADX INFO: renamed from: P */
    public boolean m86250P() {
        return (this.bitField0_ & 1024) != 0;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m86251Q() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        C121731 c121731 = null;
        switch (C121731.f91790a[methodToInvoke.ordinal()]) {
            case 1:
                return new NetworkRequestMetric();
            case 2:
                return new Builder(c121731);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0001\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0005\u0006ဈ\u0006\u0007ဂ\u0007\bဂ\b\tဂ\t\nဂ\n\u000b᠌\u0004\f2\r\u001b", new Object[]{"bitField0_", "url_", "httpMethod_", HttpMethod.m86273c(), "requestPayloadBytes_", "responsePayloadBytes_", "httpResponseCode_", "responseContentType_", "clientStartTimeUs_", "timeToRequestCompletedUs_", "timeToResponseInitiatedUs_", "timeToResponseCompletedUs_", "networkClientErrorReason_", NetworkClientErrorReason.m86277c(), "customAttributes_", CustomAttributesDefaultEntryHolder.f91791a, "perfSessions_", PerfSession.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<NetworkRequestMetric> defaultInstanceBasedParser = PARSER;
                if (defaultInstanceBasedParser == null) {
                    synchronized (NetworkRequestMetric.class) {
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

    /* JADX INFO: renamed from: x */
    public long m86252x() {
        return this.clientStartTimeUs_;
    }

    /* JADX INFO: renamed from: z */
    public HttpMethod m86253z() {
        HttpMethod httpMethodM86272b = HttpMethod.m86272b(this.httpMethod_);
        return httpMethodM86272b == null ? HttpMethod.HTTP_METHOD_UNKNOWN : httpMethodM86272b;
    }
}
