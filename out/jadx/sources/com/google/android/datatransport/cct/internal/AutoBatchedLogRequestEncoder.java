package com.google.android.datatransport.cct.internal;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.json.C14170v8;
import com.json.mediationsdk.impressionData.ImpressionData;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: loaded from: classes9.dex */
public final class AutoBatchedLogRequestEncoder implements Configurator {

    /* JADX INFO: renamed from: a */
    public static final Configurator f72764a = new AutoBatchedLogRequestEncoder();

    /* JADX INFO: loaded from: classes12.dex */
    private static final class AndroidClientInfoEncoder implements ObjectEncoder<AndroidClientInfo> {

        /* JADX INFO: renamed from: a */
        static final AndroidClientInfoEncoder f72765a = new AndroidClientInfoEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72766b = FieldDescriptor.m84955d("sdkVersion");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f72767c = FieldDescriptor.m84955d("model");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f72768d = FieldDescriptor.m84955d("hardware");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f72769e = FieldDescriptor.m84955d(C14170v8.h.f104137G);

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f72770f = FieldDescriptor.m84955d(AppLovinEventTypes.USER_VIEWED_PRODUCT);

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f72771g = FieldDescriptor.m84955d("osBuild");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f72772h = FieldDescriptor.m84955d(CommonUrlParts.MANUFACTURER);

        /* JADX INFO: renamed from: i */
        private static final FieldDescriptor f72773i = FieldDescriptor.m84955d("fingerprint");

        /* JADX INFO: renamed from: j */
        private static final FieldDescriptor f72774j = FieldDescriptor.m84955d(CommonUrlParts.LOCALE);

        /* JADX INFO: renamed from: k */
        private static final FieldDescriptor f72775k = FieldDescriptor.m84955d(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY);

        /* JADX INFO: renamed from: l */
        private static final FieldDescriptor f72776l = FieldDescriptor.m84955d("mccMnc");

        /* JADX INFO: renamed from: m */
        private static final FieldDescriptor f72777m = FieldDescriptor.m84955d("applicationBuild");

        private AndroidClientInfoEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AndroidClientInfo androidClientInfo, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72766b, androidClientInfo.mo66631m());
            objectEncoderContext.add(f72767c, androidClientInfo.mo66628j());
            objectEncoderContext.add(f72768d, androidClientInfo.mo66624f());
            objectEncoderContext.add(f72769e, androidClientInfo.mo66622d());
            objectEncoderContext.add(f72770f, androidClientInfo.mo66630l());
            objectEncoderContext.add(f72771g, androidClientInfo.mo66629k());
            objectEncoderContext.add(f72772h, androidClientInfo.mo66626h());
            objectEncoderContext.add(f72773i, androidClientInfo.mo66623e());
            objectEncoderContext.add(f72774j, androidClientInfo.mo66625g());
            objectEncoderContext.add(f72775k, androidClientInfo.mo66621c());
            objectEncoderContext.add(f72776l, androidClientInfo.mo66627i());
            objectEncoderContext.add(f72777m, androidClientInfo.mo66620b());
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class BatchedLogRequestEncoder implements ObjectEncoder<BatchedLogRequest> {

        /* JADX INFO: renamed from: a */
        static final BatchedLogRequestEncoder f72778a = new BatchedLogRequestEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72779b = FieldDescriptor.m84955d("logRequest");

        private BatchedLogRequestEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(BatchedLogRequest batchedLogRequest, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72779b, batchedLogRequest.mo66655c());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class ClientInfoEncoder implements ObjectEncoder<ClientInfo> {

        /* JADX INFO: renamed from: a */
        static final ClientInfoEncoder f72780a = new ClientInfoEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72781b = FieldDescriptor.m84955d("clientType");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f72782c = FieldDescriptor.m84955d("androidClientInfo");

        private ClientInfoEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ClientInfo clientInfo, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72781b, clientInfo.mo66657c());
            objectEncoderContext.add(f72782c, clientInfo.mo66656b());
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class ComplianceDataEncoder implements ObjectEncoder<ComplianceData> {

        /* JADX INFO: renamed from: a */
        static final ComplianceDataEncoder f72783a = new ComplianceDataEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72784b = FieldDescriptor.m84955d("privacyContext");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f72785c = FieldDescriptor.m84955d("productIdOrigin");

        private ComplianceDataEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ComplianceData complianceData, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72784b, complianceData.mo66661b());
            objectEncoderContext.add(f72785c, complianceData.mo66662c());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class ExperimentIdsEncoder implements ObjectEncoder<ExperimentIds> {

        /* JADX INFO: renamed from: a */
        static final ExperimentIdsEncoder f72786a = new ExperimentIdsEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72787b = FieldDescriptor.m84955d("clearBlob");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f72788c = FieldDescriptor.m84955d("encryptedBlob");

        private ExperimentIdsEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ExperimentIds experimentIds, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72787b, experimentIds.mo66666b());
            objectEncoderContext.add(f72788c, experimentIds.mo66667c());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class ExternalPRequestContextEncoder implements ObjectEncoder<ExternalPRequestContext> {

        /* JADX INFO: renamed from: a */
        static final ExternalPRequestContextEncoder f72789a = new ExternalPRequestContextEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72790b = FieldDescriptor.m84955d("originAssociatedProductId");

        private ExternalPRequestContextEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ExternalPRequestContext externalPRequestContext, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72790b, externalPRequestContext.mo66671b());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class ExternalPrivacyContextEncoder implements ObjectEncoder<ExternalPrivacyContext> {

        /* JADX INFO: renamed from: a */
        static final ExternalPrivacyContextEncoder f72791a = new ExternalPrivacyContextEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72792b = FieldDescriptor.m84955d("prequest");

        private ExternalPrivacyContextEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ExternalPrivacyContext externalPrivacyContext, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72792b, externalPrivacyContext.mo66674b());
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class LogEventEncoder implements ObjectEncoder<LogEvent> {

        /* JADX INFO: renamed from: a */
        static final LogEventEncoder f72793a = new LogEventEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72794b = FieldDescriptor.m84955d("eventTimeMs");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f72795c = FieldDescriptor.m84955d("eventCode");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f72796d = FieldDescriptor.m84955d("complianceData");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f72797e = FieldDescriptor.m84955d("eventUptimeMs");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f72798f = FieldDescriptor.m84955d("sourceExtension");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f72799g = FieldDescriptor.m84955d("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f72800h = FieldDescriptor.m84955d("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: i */
        private static final FieldDescriptor f72801i = FieldDescriptor.m84955d("networkConnectionInfo");

        /* JADX INFO: renamed from: j */
        private static final FieldDescriptor f72802j = FieldDescriptor.m84955d("experimentIds");

        private LogEventEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(LogEvent logEvent, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72794b, logEvent.mo66679d());
            objectEncoderContext.add(f72795c, logEvent.mo66678c());
            objectEncoderContext.add(f72796d, logEvent.mo66677b());
            objectEncoderContext.add(f72797e, logEvent.mo66680e());
            objectEncoderContext.add(f72798f, logEvent.mo66683h());
            objectEncoderContext.add(f72799g, logEvent.mo66684i());
            objectEncoderContext.add(f72800h, logEvent.mo66685j());
            objectEncoderContext.add(f72801i, logEvent.mo66682g());
            objectEncoderContext.add(f72802j, logEvent.mo66681f());
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class LogRequestEncoder implements ObjectEncoder<LogRequest> {

        /* JADX INFO: renamed from: a */
        static final LogRequestEncoder f72803a = new LogRequestEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72804b = FieldDescriptor.m84955d("requestTimeMs");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f72805c = FieldDescriptor.m84955d("requestUptimeMs");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f72806d = FieldDescriptor.m84955d("clientInfo");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f72807e = FieldDescriptor.m84955d("logSource");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f72808f = FieldDescriptor.m84955d("logSourceName");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f72809g = FieldDescriptor.m84955d("logEvent");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f72810h = FieldDescriptor.m84955d("qosTier");

        private LogRequestEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(LogRequest logRequest, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72804b, logRequest.mo66701g());
            objectEncoderContext.add(f72805c, logRequest.mo66702h());
            objectEncoderContext.add(f72806d, logRequest.mo66696b());
            objectEncoderContext.add(f72807e, logRequest.mo66698d());
            objectEncoderContext.add(f72808f, logRequest.mo66699e());
            objectEncoderContext.add(f72809g, logRequest.mo66697c());
            objectEncoderContext.add(f72810h, logRequest.mo66700f());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class NetworkConnectionInfoEncoder implements ObjectEncoder<NetworkConnectionInfo> {

        /* JADX INFO: renamed from: a */
        static final NetworkConnectionInfoEncoder f72811a = new NetworkConnectionInfoEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f72812b = FieldDescriptor.m84955d("networkType");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f72813c = FieldDescriptor.m84955d("mobileSubtype");

        private NetworkConnectionInfoEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(NetworkConnectionInfo networkConnectionInfo, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f72812b, networkConnectionInfo.mo66713c());
            objectEncoderContext.add(f72813c, networkConnectionInfo.mo66712b());
        }
    }

    private AutoBatchedLogRequestEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        BatchedLogRequestEncoder batchedLogRequestEncoder = BatchedLogRequestEncoder.f72778a;
        encoderConfig.registerEncoder(BatchedLogRequest.class, batchedLogRequestEncoder);
        encoderConfig.registerEncoder(AutoValue_BatchedLogRequest.class, batchedLogRequestEncoder);
        LogRequestEncoder logRequestEncoder = LogRequestEncoder.f72803a;
        encoderConfig.registerEncoder(LogRequest.class, logRequestEncoder);
        encoderConfig.registerEncoder(AutoValue_LogRequest.class, logRequestEncoder);
        ClientInfoEncoder clientInfoEncoder = ClientInfoEncoder.f72780a;
        encoderConfig.registerEncoder(ClientInfo.class, clientInfoEncoder);
        encoderConfig.registerEncoder(AutoValue_ClientInfo.class, clientInfoEncoder);
        AndroidClientInfoEncoder androidClientInfoEncoder = AndroidClientInfoEncoder.f72765a;
        encoderConfig.registerEncoder(AndroidClientInfo.class, androidClientInfoEncoder);
        encoderConfig.registerEncoder(AutoValue_AndroidClientInfo.class, androidClientInfoEncoder);
        LogEventEncoder logEventEncoder = LogEventEncoder.f72793a;
        encoderConfig.registerEncoder(LogEvent.class, logEventEncoder);
        encoderConfig.registerEncoder(AutoValue_LogEvent.class, logEventEncoder);
        ComplianceDataEncoder complianceDataEncoder = ComplianceDataEncoder.f72783a;
        encoderConfig.registerEncoder(ComplianceData.class, complianceDataEncoder);
        encoderConfig.registerEncoder(AutoValue_ComplianceData.class, complianceDataEncoder);
        ExternalPrivacyContextEncoder externalPrivacyContextEncoder = ExternalPrivacyContextEncoder.f72791a;
        encoderConfig.registerEncoder(ExternalPrivacyContext.class, externalPrivacyContextEncoder);
        encoderConfig.registerEncoder(AutoValue_ExternalPrivacyContext.class, externalPrivacyContextEncoder);
        ExternalPRequestContextEncoder externalPRequestContextEncoder = ExternalPRequestContextEncoder.f72789a;
        encoderConfig.registerEncoder(ExternalPRequestContext.class, externalPRequestContextEncoder);
        encoderConfig.registerEncoder(AutoValue_ExternalPRequestContext.class, externalPRequestContextEncoder);
        NetworkConnectionInfoEncoder networkConnectionInfoEncoder = NetworkConnectionInfoEncoder.f72811a;
        encoderConfig.registerEncoder(NetworkConnectionInfo.class, networkConnectionInfoEncoder);
        encoderConfig.registerEncoder(AutoValue_NetworkConnectionInfo.class, networkConnectionInfoEncoder);
        ExperimentIdsEncoder experimentIdsEncoder = ExperimentIdsEncoder.f72786a;
        encoderConfig.registerEncoder(ExperimentIds.class, experimentIdsEncoder);
        encoderConfig.registerEncoder(AutoValue_ExperimentIds.class, experimentIdsEncoder);
    }
}
