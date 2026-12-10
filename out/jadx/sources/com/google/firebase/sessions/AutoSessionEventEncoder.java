package com.google.firebase.sessions;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.json.C14170v8;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;

/* JADX INFO: loaded from: classes10.dex */
public final class AutoSessionEventEncoder implements Configurator {

    /* JADX INFO: renamed from: a */
    public static final Configurator f92095a = new AutoSessionEventEncoder();

    /* JADX INFO: loaded from: classes12.dex */
    private static final class AndroidApplicationInfoEncoder implements ObjectEncoder<AndroidApplicationInfo> {

        /* JADX INFO: renamed from: a */
        static final AndroidApplicationInfoEncoder f92096a = new AndroidApplicationInfoEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f92097b = FieldDescriptor.m84955d(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME);

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f92098c = FieldDescriptor.m84955d("versionName");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f92099d = FieldDescriptor.m84955d("appBuildVersion");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f92100e = FieldDescriptor.m84955d("deviceManufacturer");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f92101f = FieldDescriptor.m84955d("currentProcessDetails");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f92102g = FieldDescriptor.m84955d("appProcessDetails");

        private AndroidApplicationInfoEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(AndroidApplicationInfo androidApplicationInfo, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f92097b, androidApplicationInfo.getPackageName());
            objectEncoderContext.add(f92098c, androidApplicationInfo.getVersionName());
            objectEncoderContext.add(f92099d, androidApplicationInfo.getAppBuildVersion());
            objectEncoderContext.add(f92100e, androidApplicationInfo.getDeviceManufacturer());
            objectEncoderContext.add(f92101f, androidApplicationInfo.getCurrentProcessDetails());
            objectEncoderContext.add(f92102g, androidApplicationInfo.getAppProcessDetails());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class ApplicationInfoEncoder implements ObjectEncoder<ApplicationInfo> {

        /* JADX INFO: renamed from: a */
        static final ApplicationInfoEncoder f92103a = new ApplicationInfoEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f92104b = FieldDescriptor.m84955d("appId");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f92105c = FieldDescriptor.m84955d(C14170v8.i.f104262l);

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f92106d = FieldDescriptor.m84955d("sessionSdkVersion");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f92107e = FieldDescriptor.m84955d("osVersion");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f92108f = FieldDescriptor.m84955d("logEnvironment");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f92109g = FieldDescriptor.m84955d("androidAppInfo");

        private ApplicationInfoEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ApplicationInfo applicationInfo, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f92104b, applicationInfo.getAppId());
            objectEncoderContext.add(f92105c, applicationInfo.getDeviceModel());
            objectEncoderContext.add(f92106d, applicationInfo.getSessionSdkVersion());
            objectEncoderContext.add(f92107e, applicationInfo.getOsVersion());
            objectEncoderContext.add(f92108f, applicationInfo.getLogEnvironment());
            objectEncoderContext.add(f92109g, applicationInfo.getAndroidAppInfo());
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class DataCollectionStatusEncoder implements ObjectEncoder<DataCollectionStatus> {

        /* JADX INFO: renamed from: a */
        static final DataCollectionStatusEncoder f92110a = new DataCollectionStatusEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f92111b = FieldDescriptor.m84955d("performance");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f92112c = FieldDescriptor.m84955d("crashlytics");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f92113d = FieldDescriptor.m84955d("sessionSamplingRate");

        private DataCollectionStatusEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(DataCollectionStatus dataCollectionStatus, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f92111b, dataCollectionStatus.getPerformance());
            objectEncoderContext.add(f92112c, dataCollectionStatus.getCrashlytics());
            objectEncoderContext.add(f92113d, dataCollectionStatus.getSessionSamplingRate());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class ProcessDetailsEncoder implements ObjectEncoder<ProcessDetails> {

        /* JADX INFO: renamed from: a */
        static final ProcessDetailsEncoder f92114a = new ProcessDetailsEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f92115b = FieldDescriptor.m84955d("processName");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f92116c = FieldDescriptor.m84955d("pid");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f92117d = FieldDescriptor.m84955d("importance");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f92118e = FieldDescriptor.m84955d("defaultProcess");

        private ProcessDetailsEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(ProcessDetails processDetails, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f92115b, processDetails.getProcessName());
            objectEncoderContext.add(f92116c, processDetails.getPid());
            objectEncoderContext.add(f92117d, processDetails.getImportance());
            objectEncoderContext.add(f92118e, processDetails.getIsDefaultProcess());
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class SessionEventEncoder implements ObjectEncoder<SessionEvent> {

        /* JADX INFO: renamed from: a */
        static final SessionEventEncoder f92119a = new SessionEventEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f92120b = FieldDescriptor.m84955d("eventType");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f92121c = FieldDescriptor.m84955d("sessionData");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f92122d = FieldDescriptor.m84955d("applicationInfo");

        private SessionEventEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(SessionEvent sessionEvent, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f92120b, sessionEvent.getEventType());
            objectEncoderContext.add(f92121c, sessionEvent.getSessionData());
            objectEncoderContext.add(f92122d, sessionEvent.getApplicationInfo());
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class SessionInfoEncoder implements ObjectEncoder<SessionInfo> {

        /* JADX INFO: renamed from: a */
        static final SessionInfoEncoder f92123a = new SessionInfoEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f92124b = FieldDescriptor.m84955d(JsonStorageKeyNames.SESSION_ID_KEY);

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f92125c = FieldDescriptor.m84955d("firstSessionId");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f92126d = FieldDescriptor.m84955d("sessionIndex");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f92127e = FieldDescriptor.m84955d("eventTimestampUs");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f92128f = FieldDescriptor.m84955d("dataCollectionStatus");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f92129g = FieldDescriptor.m84955d("firebaseInstallationId");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f92130h = FieldDescriptor.m84955d("firebaseAuthenticationToken");

        private SessionInfoEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(SessionInfo sessionInfo, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f92124b, sessionInfo.getSessionId());
            objectEncoderContext.add(f92125c, sessionInfo.getFirstSessionId());
            objectEncoderContext.add(f92126d, sessionInfo.getSessionIndex());
            objectEncoderContext.add(f92127e, sessionInfo.getEventTimestampUs());
            objectEncoderContext.add(f92128f, sessionInfo.getDataCollectionStatus());
            objectEncoderContext.add(f92129g, sessionInfo.getFirebaseInstallationId());
            objectEncoderContext.add(f92130h, sessionInfo.getFirebaseAuthenticationToken());
        }
    }

    private AutoSessionEventEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        encoderConfig.registerEncoder(SessionEvent.class, SessionEventEncoder.f92119a);
        encoderConfig.registerEncoder(SessionInfo.class, SessionInfoEncoder.f92123a);
        encoderConfig.registerEncoder(DataCollectionStatus.class, DataCollectionStatusEncoder.f92110a);
        encoderConfig.registerEncoder(ApplicationInfo.class, ApplicationInfoEncoder.f92103a);
        encoderConfig.registerEncoder(AndroidApplicationInfo.class, AndroidApplicationInfoEncoder.f92096a);
        encoderConfig.registerEncoder(ProcessDetails.class, ProcessDetailsEncoder.f92114a);
    }
}
