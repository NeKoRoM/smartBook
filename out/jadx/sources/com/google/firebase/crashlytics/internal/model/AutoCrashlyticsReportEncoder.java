package com.google.firebase.crashlytics.internal.model;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.json.C12918ad;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import io.appmetrica.analytics.impl.C23480G2;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: loaded from: classes13.dex */
public final class AutoCrashlyticsReportEncoder implements Configurator {

    /* JADX INFO: renamed from: a */
    public static final Configurator f89399a = new AutoCrashlyticsReportEncoder();

    private static final class CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder implements ObjectEncoder<CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder f89400a = new CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89401b = FieldDescriptor.m84955d("arch");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89402c = FieldDescriptor.m84955d("libraryName");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89403d = FieldDescriptor.m84955d("buildId");

        private CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch buildIdMappingForArch, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89401b, buildIdMappingForArch.mo83210b());
            objectEncoderContext.add(f89402c, buildIdMappingForArch.mo83212d());
            objectEncoderContext.add(f89403d, buildIdMappingForArch.mo83211c());
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class CrashlyticsReportApplicationExitInfoEncoder implements ObjectEncoder<CrashlyticsReport.ApplicationExitInfo> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportApplicationExitInfoEncoder f89404a = new CrashlyticsReportApplicationExitInfoEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89405b = FieldDescriptor.m84955d("pid");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89406c = FieldDescriptor.m84955d("processName");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89407d = FieldDescriptor.m84955d("reasonCode");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89408e = FieldDescriptor.m84955d("importance");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89409f = FieldDescriptor.m84955d("pss");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f89410g = FieldDescriptor.m84955d("rss");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f89411h = FieldDescriptor.m84955d("timestamp");

        /* JADX INFO: renamed from: i */
        private static final FieldDescriptor f89412i = FieldDescriptor.m84955d("traceFile");

        /* JADX INFO: renamed from: j */
        private static final FieldDescriptor f89413j = FieldDescriptor.m84955d("buildIdMappingForArch");

        private CrashlyticsReportApplicationExitInfoEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.ApplicationExitInfo applicationExitInfo, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89405b, applicationExitInfo.mo83193d());
            objectEncoderContext.add(f89406c, applicationExitInfo.mo83194e());
            objectEncoderContext.add(f89407d, applicationExitInfo.mo83196g());
            objectEncoderContext.add(f89408e, applicationExitInfo.mo83192c());
            objectEncoderContext.add(f89409f, applicationExitInfo.mo83195f());
            objectEncoderContext.add(f89410g, applicationExitInfo.mo83197h());
            objectEncoderContext.add(f89411h, applicationExitInfo.mo83198i());
            objectEncoderContext.add(f89412i, applicationExitInfo.mo83199j());
            objectEncoderContext.add(f89413j, applicationExitInfo.mo83191b());
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class CrashlyticsReportCustomAttributeEncoder implements ObjectEncoder<CrashlyticsReport.CustomAttribute> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportCustomAttributeEncoder f89414a = new CrashlyticsReportCustomAttributeEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89415b = FieldDescriptor.m84955d(C14170v8.h.f104159W);

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89416c = FieldDescriptor.m84955d("value");

        private CrashlyticsReportCustomAttributeEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.CustomAttribute customAttribute, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89415b, customAttribute.mo83217b());
            objectEncoderContext.add(f89416c, customAttribute.mo83218c());
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class CrashlyticsReportEncoder implements ObjectEncoder<CrashlyticsReport> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportEncoder f89417a = new CrashlyticsReportEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89418b = FieldDescriptor.m84955d("sdkVersion");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89419c = FieldDescriptor.m84955d("gmpAppId");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89420d = FieldDescriptor.m84955d(C12918ad.f95385A);

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89421e = FieldDescriptor.m84955d("installationUuid");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89422f = FieldDescriptor.m84955d("firebaseInstallationId");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f89423g = FieldDescriptor.m84955d("firebaseAuthenticationToken");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f89424h = FieldDescriptor.m84955d("appQualitySessionId");

        /* JADX INFO: renamed from: i */
        private static final FieldDescriptor f89425i = FieldDescriptor.m84955d("buildVersion");

        /* JADX INFO: renamed from: j */
        private static final FieldDescriptor f89426j = FieldDescriptor.m84955d("displayVersion");

        /* JADX INFO: renamed from: k */
        private static final FieldDescriptor f89427k = FieldDescriptor.m84955d("session");

        /* JADX INFO: renamed from: l */
        private static final FieldDescriptor f89428l = FieldDescriptor.m84955d("ndkPayload");

        /* JADX INFO: renamed from: m */
        private static final FieldDescriptor f89429m = FieldDescriptor.m84955d("appExitInfo");

        private CrashlyticsReportEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport crashlyticsReport, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89418b, crashlyticsReport.mo83175m());
            objectEncoderContext.add(f89419c, crashlyticsReport.mo83171i());
            objectEncoderContext.add(f89420d, crashlyticsReport.mo83174l());
            objectEncoderContext.add(f89421e, crashlyticsReport.mo83172j());
            objectEncoderContext.add(f89422f, crashlyticsReport.mo83170h());
            objectEncoderContext.add(f89423g, crashlyticsReport.mo83169g());
            objectEncoderContext.add(f89424h, crashlyticsReport.mo83166d());
            objectEncoderContext.add(f89425i, crashlyticsReport.mo83167e());
            objectEncoderContext.add(f89426j, crashlyticsReport.mo83168f());
            objectEncoderContext.add(f89427k, crashlyticsReport.mo83176n());
            objectEncoderContext.add(f89428l, crashlyticsReport.mo83173k());
            objectEncoderContext.add(f89429m, crashlyticsReport.mo83165c());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class CrashlyticsReportFilesPayloadEncoder implements ObjectEncoder<CrashlyticsReport.FilesPayload> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportFilesPayloadEncoder f89430a = new CrashlyticsReportFilesPayloadEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89431b = FieldDescriptor.m84955d("files");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89432c = FieldDescriptor.m84955d("orgId");

        private CrashlyticsReportFilesPayloadEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.FilesPayload filesPayload, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89431b, filesPayload.mo83222b());
            objectEncoderContext.add(f89432c, filesPayload.mo83223c());
        }
    }

    private static final class CrashlyticsReportFilesPayloadFileEncoder implements ObjectEncoder<CrashlyticsReport.FilesPayload.File> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportFilesPayloadFileEncoder f89433a = new CrashlyticsReportFilesPayloadFileEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89434b = FieldDescriptor.m84955d("filename");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89435c = FieldDescriptor.m84955d("contents");

        private CrashlyticsReportFilesPayloadFileEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.FilesPayload.File file, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89434b, file.mo83228c());
            objectEncoderContext.add(f89435c, file.mo83227b());
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class CrashlyticsReportSessionApplicationEncoder implements ObjectEncoder<CrashlyticsReport.Session.Application> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionApplicationEncoder f89436a = new CrashlyticsReportSessionApplicationEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89437b = FieldDescriptor.m84955d("identifier");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89438c = FieldDescriptor.m84955d("version");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89439d = FieldDescriptor.m84955d("displayVersion");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89440e = FieldDescriptor.m84955d("organization");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89441f = FieldDescriptor.m84955d("installationUuid");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f89442g = FieldDescriptor.m84955d("developmentPlatform");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f89443h = FieldDescriptor.m84955d("developmentPlatformVersion");

        private CrashlyticsReportSessionApplicationEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Application application, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89437b, application.mo83261e());
            objectEncoderContext.add(f89438c, application.mo83264h());
            objectEncoderContext.add(f89439d, application.mo83260d());
            objectEncoderContext.add(f89440e, application.mo83263g());
            objectEncoderContext.add(f89441f, application.mo83262f());
            objectEncoderContext.add(f89442g, application.mo83258b());
            objectEncoderContext.add(f89443h, application.mo83259c());
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class CrashlyticsReportSessionApplicationOrganizationEncoder implements ObjectEncoder<CrashlyticsReport.Session.Application.Organization> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionApplicationOrganizationEncoder f89444a = new CrashlyticsReportSessionApplicationOrganizationEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89445b = FieldDescriptor.m84955d("clsId");

        private CrashlyticsReportSessionApplicationOrganizationEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Application.Organization organization, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89445b, organization.mo83272a());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class CrashlyticsReportSessionDeviceEncoder implements ObjectEncoder<CrashlyticsReport.Session.Device> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionDeviceEncoder f89446a = new CrashlyticsReportSessionDeviceEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89447b = FieldDescriptor.m84955d("arch");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89448c = FieldDescriptor.m84955d("model");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89449d = FieldDescriptor.m84955d("cores");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89450e = FieldDescriptor.m84955d("ram");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89451f = FieldDescriptor.m84955d("diskSpace");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f89452g = FieldDescriptor.m84955d("simulator");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f89453h = FieldDescriptor.m84955d("state");

        /* JADX INFO: renamed from: i */
        private static final FieldDescriptor f89454i = FieldDescriptor.m84955d(CommonUrlParts.MANUFACTURER);

        /* JADX INFO: renamed from: j */
        private static final FieldDescriptor f89455j = FieldDescriptor.m84955d("modelClass");

        private CrashlyticsReportSessionDeviceEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Device device, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89447b, device.mo83273b());
            objectEncoderContext.add(f89448c, device.mo83277f());
            objectEncoderContext.add(f89449d, device.mo83274c());
            objectEncoderContext.add(f89450e, device.mo83279h());
            objectEncoderContext.add(f89451f, device.mo83275d());
            objectEncoderContext.add(f89452g, device.mo83281j());
            objectEncoderContext.add(f89453h, device.mo83280i());
            objectEncoderContext.add(f89454i, device.mo83276e());
            objectEncoderContext.add(f89455j, device.mo83278g());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionEncoder implements ObjectEncoder<CrashlyticsReport.Session> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionEncoder f89456a = new CrashlyticsReportSessionEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89457b = FieldDescriptor.m84955d("generator");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89458c = FieldDescriptor.m84955d("identifier");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89459d = FieldDescriptor.m84955d("appQualitySessionId");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89460e = FieldDescriptor.m84955d("startedAt");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89461f = FieldDescriptor.m84955d("endedAt");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f89462g = FieldDescriptor.m84955d("crashed");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f89463h = FieldDescriptor.m84955d(MBridgeConstans.DYNAMIC_VIEW_WX_APP);

        /* JADX INFO: renamed from: i */
        private static final FieldDescriptor f89464i = FieldDescriptor.m84955d("user");

        /* JADX INFO: renamed from: j */
        private static final FieldDescriptor f89465j = FieldDescriptor.m84955d(C12918ad.f95495y);

        /* JADX INFO: renamed from: k */
        private static final FieldDescriptor f89466k = FieldDescriptor.m84955d(C14170v8.h.f104137G);

        /* JADX INFO: renamed from: l */
        private static final FieldDescriptor f89467l = FieldDescriptor.m84955d("events");

        /* JADX INFO: renamed from: m */
        private static final FieldDescriptor f89468m = FieldDescriptor.m84955d("generatorType");

        private CrashlyticsReportSessionEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session session, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89457b, session.mo83237g());
            objectEncoderContext.add(f89458c, session.m83468j());
            objectEncoderContext.add(f89459d, session.mo83233c());
            objectEncoderContext.add(f89460e, session.mo83241l());
            objectEncoderContext.add(f89461f, session.mo83235e());
            objectEncoderContext.add(f89462g, session.mo83243n());
            objectEncoderContext.add(f89463h, session.mo83232b());
            objectEncoderContext.add(f89464i, session.mo83242m());
            objectEncoderContext.add(f89465j, session.mo83240k());
            objectEncoderContext.add(f89466k, session.mo83234d());
            objectEncoderContext.add(f89467l, session.mo83236f());
            objectEncoderContext.add(f89468m, session.mo83238h());
        }
    }

    private static final class CrashlyticsReportSessionEventApplicationEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionEventApplicationEncoder f89469a = new CrashlyticsReportSessionEventApplicationEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89470b = FieldDescriptor.m84955d("execution");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89471c = FieldDescriptor.m84955d("customAttributes");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89472d = FieldDescriptor.m84955d("internalKeys");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89473e = FieldDescriptor.m84955d(C23480G2.f163257g);

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89474f = FieldDescriptor.m84955d("currentProcessDetails");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f89475g = FieldDescriptor.m84955d("appProcessDetails");

        /* JADX INFO: renamed from: h */
        private static final FieldDescriptor f89476h = FieldDescriptor.m84955d("uiOrientation");

        private CrashlyticsReportSessionEventApplicationEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.Application application, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89470b, application.mo83310f());
            objectEncoderContext.add(f89471c, application.mo83309e());
            objectEncoderContext.add(f89472d, application.mo83311g());
            objectEncoderContext.add(f89473e, application.mo83307c());
            objectEncoderContext.add(f89474f, application.mo83308d());
            objectEncoderContext.add(f89475g, application.mo83306b());
            objectEncoderContext.add(f89476h, application.mo83312h());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder$CrashlyticsReportSessionEventApplicationExecutionBinaryImageEncoder */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class C11821x99c932db implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.BinaryImage> {

        /* JADX INFO: renamed from: a */
        static final C11821x99c932db f89477a = new C11821x99c932db();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89478b = FieldDescriptor.m84955d("baseAddress");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89479c = FieldDescriptor.m84955d("size");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89480d = FieldDescriptor.m84955d("name");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89481e = FieldDescriptor.m84955d(CommonUrlParts.UUID);

        private C11821x99c932db() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage binaryImage, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89478b, binaryImage.mo83333b());
            objectEncoderContext.add(f89479c, binaryImage.mo83335d());
            objectEncoderContext.add(f89480d, binaryImage.mo83334c());
            objectEncoderContext.add(f89481e, binaryImage.m83479f());
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class CrashlyticsReportSessionEventApplicationExecutionEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionEventApplicationExecutionEncoder f89482a = new CrashlyticsReportSessionEventApplicationExecutionEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89483b = FieldDescriptor.m84955d("threads");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89484c = FieldDescriptor.m84955d("exception");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89485d = FieldDescriptor.m84955d("appExitInfo");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89486e = FieldDescriptor.m84955d("signal");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89487f = FieldDescriptor.m84955d("binaries");

        private CrashlyticsReportSessionEventApplicationExecutionEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.Application.Execution execution, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89483b, execution.mo83326f());
            objectEncoderContext.add(f89484c, execution.mo83324d());
            objectEncoderContext.add(f89485d, execution.mo83322b());
            objectEncoderContext.add(f89486e, execution.mo83325e());
            objectEncoderContext.add(f89487f, execution.mo83323c());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder$CrashlyticsReportSessionEventApplicationExecutionExceptionEncoder */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class C11822x55689506 implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.Exception> {

        /* JADX INFO: renamed from: a */
        static final C11822x55689506 f89488a = new C11822x55689506();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89489b = FieldDescriptor.m84955d("type");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89490c = FieldDescriptor.m84955d("reason");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89491d = FieldDescriptor.m84955d(AbstractC16378b.JSON_KEY_FRAME_ADS);

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89492e = FieldDescriptor.m84955d("causedBy");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89493f = FieldDescriptor.m84955d("overflowCount");

        private C11822x55689506() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Exception exception, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89489b, exception.mo83346f());
            objectEncoderContext.add(f89490c, exception.mo83345e());
            objectEncoderContext.add(f89491d, exception.mo83343c());
            objectEncoderContext.add(f89492e, exception.mo83342b());
            objectEncoderContext.add(f89493f, exception.mo83344d());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class CrashlyticsReportSessionEventApplicationExecutionSignalEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.Signal> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionEventApplicationExecutionSignalEncoder f89494a = new CrashlyticsReportSessionEventApplicationExecutionSignalEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89495b = FieldDescriptor.m84955d("name");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89496c = FieldDescriptor.m84955d("code");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89497d = FieldDescriptor.m84955d("address");

        private CrashlyticsReportSessionEventApplicationExecutionSignalEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Signal signal, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89495b, signal.mo83355d());
            objectEncoderContext.add(f89496c, signal.mo83354c());
            objectEncoderContext.add(f89497d, signal.mo83353b());
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class CrashlyticsReportSessionEventApplicationExecutionThreadEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.Thread> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionEventApplicationExecutionThreadEncoder f89498a = new CrashlyticsReportSessionEventApplicationExecutionThreadEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89499b = FieldDescriptor.m84955d("name");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89500c = FieldDescriptor.m84955d("importance");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89501d = FieldDescriptor.m84955d(AbstractC16378b.JSON_KEY_FRAME_ADS);

        private CrashlyticsReportSessionEventApplicationExecutionThreadEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Thread thread, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89499b, thread.mo83362d());
            objectEncoderContext.add(f89500c, thread.mo83361c());
            objectEncoderContext.add(f89501d, thread.mo83360b());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder$CrashlyticsReportSessionEventApplicationExecutionThreadFrameEncoder */
    /* JADX INFO: loaded from: classes5.dex */
    private static final class C11823xc3999712 implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame> {

        /* JADX INFO: renamed from: a */
        static final C11823xc3999712 f89502a = new C11823xc3999712();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89503b = FieldDescriptor.m84955d("pc");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89504c = FieldDescriptor.m84955d("symbol");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89505d = FieldDescriptor.m84955d(C14170v8.h.f104164b);

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89506e = FieldDescriptor.m84955d("offset");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89507f = FieldDescriptor.m84955d("importance");

        private C11823xc3999712() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame frame, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89503b, frame.mo83370e());
            objectEncoderContext.add(f89504c, frame.mo83371f());
            objectEncoderContext.add(f89505d, frame.mo83367b());
            objectEncoderContext.add(f89506e, frame.mo83369d());
            objectEncoderContext.add(f89507f, frame.mo83368c());
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class CrashlyticsReportSessionEventApplicationProcessDetailsEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Application.ProcessDetails> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionEventApplicationProcessDetailsEncoder f89508a = new CrashlyticsReportSessionEventApplicationProcessDetailsEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89509b = FieldDescriptor.m84955d("processName");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89510c = FieldDescriptor.m84955d("pid");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89511d = FieldDescriptor.m84955d("importance");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89512e = FieldDescriptor.m84955d("defaultProcess");

        private CrashlyticsReportSessionEventApplicationProcessDetailsEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.Application.ProcessDetails processDetails, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89509b, processDetails.mo83380d());
            objectEncoderContext.add(f89510c, processDetails.mo83379c());
            objectEncoderContext.add(f89511d, processDetails.mo83378b());
            objectEncoderContext.add(f89512e, processDetails.mo83381e());
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class CrashlyticsReportSessionEventDeviceEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Device> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionEventDeviceEncoder f89513a = new CrashlyticsReportSessionEventDeviceEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89514b = FieldDescriptor.m84955d(C14170v8.i.f104239Y);

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89515c = FieldDescriptor.m84955d("batteryVelocity");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89516d = FieldDescriptor.m84955d("proximityOn");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89517e = FieldDescriptor.m84955d("orientation");

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89518f = FieldDescriptor.m84955d("ramUsed");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f89519g = FieldDescriptor.m84955d("diskUsed");

        private CrashlyticsReportSessionEventDeviceEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.Device device, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89514b, device.mo83387b());
            objectEncoderContext.add(f89515c, device.mo83388c());
            objectEncoderContext.add(f89516d, device.mo83392g());
            objectEncoderContext.add(f89517e, device.mo83390e());
            objectEncoderContext.add(f89518f, device.mo83391f());
            objectEncoderContext.add(f89519g, device.mo83389d());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class CrashlyticsReportSessionEventEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionEventEncoder f89520a = new CrashlyticsReportSessionEventEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89521b = FieldDescriptor.m84955d("timestamp");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89522c = FieldDescriptor.m84955d("type");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89523d = FieldDescriptor.m84955d(MBridgeConstans.DYNAMIC_VIEW_WX_APP);

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89524e = FieldDescriptor.m84955d(C14170v8.h.f104137G);

        /* JADX INFO: renamed from: f */
        private static final FieldDescriptor f89525f = FieldDescriptor.m84955d("log");

        /* JADX INFO: renamed from: g */
        private static final FieldDescriptor f89526g = FieldDescriptor.m84955d("rollouts");

        private CrashlyticsReportSessionEventEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event event, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89521b, event.mo83296f());
            objectEncoderContext.add(f89522c, event.mo83297g());
            objectEncoderContext.add(f89523d, event.mo83292b());
            objectEncoderContext.add(f89524e, event.mo83293c());
            objectEncoderContext.add(f89525f, event.mo83294d());
            objectEncoderContext.add(f89526g, event.mo83295e());
        }
    }

    private static final class CrashlyticsReportSessionEventLogEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.Log> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionEventLogEncoder f89527a = new CrashlyticsReportSessionEventLogEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89528b = FieldDescriptor.m84955d("content");

        private CrashlyticsReportSessionEventLogEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.Log log, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89528b, log.mo83400b());
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class CrashlyticsReportSessionEventRolloutAssignmentEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.RolloutAssignment> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionEventRolloutAssignmentEncoder f89529a = new CrashlyticsReportSessionEventRolloutAssignmentEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89530b = FieldDescriptor.m84955d("rolloutVariant");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89531c = FieldDescriptor.m84955d("parameterKey");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89532d = FieldDescriptor.m84955d("parameterValue");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89533e = FieldDescriptor.m84955d("templateVersion");

        private CrashlyticsReportSessionEventRolloutAssignmentEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.RolloutAssignment rolloutAssignment, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89530b, rolloutAssignment.mo83405d());
            objectEncoderContext.add(f89531c, rolloutAssignment.mo83403b());
            objectEncoderContext.add(f89532d, rolloutAssignment.mo83404c());
            objectEncoderContext.add(f89533e, rolloutAssignment.mo83406e());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.AutoCrashlyticsReportEncoder$CrashlyticsReportSessionEventRolloutAssignmentRolloutVariantEncoder */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class C11824x319e1f5b implements ObjectEncoder<CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant> {

        /* JADX INFO: renamed from: a */
        static final C11824x319e1f5b f89534a = new C11824x319e1f5b();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89535b = FieldDescriptor.m84955d("rolloutId");

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89536c = FieldDescriptor.m84955d("variantId");

        private C11824x319e1f5b() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant rolloutVariant, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89535b, rolloutVariant.mo83412b());
            objectEncoderContext.add(f89536c, rolloutVariant.mo83413c());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class CrashlyticsReportSessionEventRolloutsStateEncoder implements ObjectEncoder<CrashlyticsReport.Session.Event.RolloutsState> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionEventRolloutsStateEncoder f89537a = new CrashlyticsReportSessionEventRolloutsStateEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89538b = FieldDescriptor.m84955d("assignments");

        private CrashlyticsReportSessionEventRolloutsStateEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.Event.RolloutsState rolloutsState, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89538b, rolloutsState.mo83417b());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class CrashlyticsReportSessionOperatingSystemEncoder implements ObjectEncoder<CrashlyticsReport.Session.OperatingSystem> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionOperatingSystemEncoder f89539a = new CrashlyticsReportSessionOperatingSystemEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89540b = FieldDescriptor.m84955d(C12918ad.f95385A);

        /* JADX INFO: renamed from: c */
        private static final FieldDescriptor f89541c = FieldDescriptor.m84955d("version");

        /* JADX INFO: renamed from: d */
        private static final FieldDescriptor f89542d = FieldDescriptor.m84955d("buildVersion");

        /* JADX INFO: renamed from: e */
        private static final FieldDescriptor f89543e = FieldDescriptor.m84955d("jailbroken");

        private CrashlyticsReportSessionOperatingSystemEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.OperatingSystem operatingSystem, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89540b, operatingSystem.mo83421c());
            objectEncoderContext.add(f89541c, operatingSystem.mo83422d());
            objectEncoderContext.add(f89542d, operatingSystem.mo83420b());
            objectEncoderContext.add(f89543e, operatingSystem.mo83423e());
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class CrashlyticsReportSessionUserEncoder implements ObjectEncoder<CrashlyticsReport.Session.User> {

        /* JADX INFO: renamed from: a */
        static final CrashlyticsReportSessionUserEncoder f89544a = new CrashlyticsReportSessionUserEncoder();

        /* JADX INFO: renamed from: b */
        private static final FieldDescriptor f89545b = FieldDescriptor.m84955d("identifier");

        private CrashlyticsReportSessionUserEncoder() {
        }

        @Override // com.google.firebase.encoders.ObjectEncoder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(CrashlyticsReport.Session.User user, ObjectEncoderContext objectEncoderContext) {
            objectEncoderContext.add(f89545b, user.mo83429b());
        }
    }

    private AutoCrashlyticsReportEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig encoderConfig) {
        CrashlyticsReportEncoder crashlyticsReportEncoder = CrashlyticsReportEncoder.f89417a;
        encoderConfig.registerEncoder(CrashlyticsReport.class, crashlyticsReportEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport.class, crashlyticsReportEncoder);
        CrashlyticsReportSessionEncoder crashlyticsReportSessionEncoder = CrashlyticsReportSessionEncoder.f89456a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.class, crashlyticsReportSessionEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session.class, crashlyticsReportSessionEncoder);
        CrashlyticsReportSessionApplicationEncoder crashlyticsReportSessionApplicationEncoder = CrashlyticsReportSessionApplicationEncoder.f89436a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Application.class, crashlyticsReportSessionApplicationEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Application.class, crashlyticsReportSessionApplicationEncoder);
        CrashlyticsReportSessionApplicationOrganizationEncoder crashlyticsReportSessionApplicationOrganizationEncoder = CrashlyticsReportSessionApplicationOrganizationEncoder.f89444a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Application.Organization.class, crashlyticsReportSessionApplicationOrganizationEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Application_Organization.class, crashlyticsReportSessionApplicationOrganizationEncoder);
        CrashlyticsReportSessionUserEncoder crashlyticsReportSessionUserEncoder = CrashlyticsReportSessionUserEncoder.f89544a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.User.class, crashlyticsReportSessionUserEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_User.class, crashlyticsReportSessionUserEncoder);
        CrashlyticsReportSessionOperatingSystemEncoder crashlyticsReportSessionOperatingSystemEncoder = CrashlyticsReportSessionOperatingSystemEncoder.f89539a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.OperatingSystem.class, crashlyticsReportSessionOperatingSystemEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_OperatingSystem.class, crashlyticsReportSessionOperatingSystemEncoder);
        CrashlyticsReportSessionDeviceEncoder crashlyticsReportSessionDeviceEncoder = CrashlyticsReportSessionDeviceEncoder.f89446a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Device.class, crashlyticsReportSessionDeviceEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Device.class, crashlyticsReportSessionDeviceEncoder);
        CrashlyticsReportSessionEventEncoder crashlyticsReportSessionEventEncoder = CrashlyticsReportSessionEventEncoder.f89520a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.class, crashlyticsReportSessionEventEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event.class, crashlyticsReportSessionEventEncoder);
        CrashlyticsReportSessionEventApplicationEncoder crashlyticsReportSessionEventApplicationEncoder = CrashlyticsReportSessionEventApplicationEncoder.f89469a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.class, crashlyticsReportSessionEventApplicationEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application.class, crashlyticsReportSessionEventApplicationEncoder);
        CrashlyticsReportSessionEventApplicationExecutionEncoder crashlyticsReportSessionEventApplicationExecutionEncoder = CrashlyticsReportSessionEventApplicationExecutionEncoder.f89482a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.class, crashlyticsReportSessionEventApplicationExecutionEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Application_Execution.class, crashlyticsReportSessionEventApplicationExecutionEncoder);
        CrashlyticsReportSessionEventApplicationExecutionThreadEncoder crashlyticsReportSessionEventApplicationExecutionThreadEncoder = CrashlyticsReportSessionEventApplicationExecutionThreadEncoder.f89498a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.Thread.class, crashlyticsReportSessionEventApplicationExecutionThreadEncoder);
        encoderConfig.registerEncoder(C11841x7e3e3ebd.class, crashlyticsReportSessionEventApplicationExecutionThreadEncoder);
        C11823xc3999712 c11823xc3999712 = C11823xc3999712.f89502a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.Thread.Frame.class, c11823xc3999712);
        encoderConfig.registerEncoder(C11842xce3d994b.class, c11823xc3999712);
        C11822x55689506 c11822x55689506 = C11822x55689506.f89488a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.Exception.class, c11822x55689506);
        encoderConfig.registerEncoder(C11839xc2f5febc.class, c11822x55689506);
        CrashlyticsReportApplicationExitInfoEncoder crashlyticsReportApplicationExitInfoEncoder = CrashlyticsReportApplicationExitInfoEncoder.f89404a;
        encoderConfig.registerEncoder(CrashlyticsReport.ApplicationExitInfo.class, crashlyticsReportApplicationExitInfoEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_ApplicationExitInfo.class, crashlyticsReportApplicationExitInfoEncoder);
        CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder crashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder = CrashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder.f89400a;
        encoderConfig.registerEncoder(CrashlyticsReport.ApplicationExitInfo.BuildIdMappingForArch.class, crashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder);
        encoderConfig.registerEncoder(C11827xb26d2aa8.class, crashlyticsReportApplicationExitInfoBuildIdMappingForArchEncoder);
        CrashlyticsReportSessionEventApplicationExecutionSignalEncoder crashlyticsReportSessionEventApplicationExecutionSignalEncoder = CrashlyticsReportSessionEventApplicationExecutionSignalEncoder.f89494a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.Signal.class, crashlyticsReportSessionEventApplicationExecutionSignalEncoder);
        encoderConfig.registerEncoder(C11840x7c929f5b.class, crashlyticsReportSessionEventApplicationExecutionSignalEncoder);
        C11821x99c932db c11821x99c932db = C11821x99c932db.f89477a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.Execution.BinaryImage.class, c11821x99c932db);
        encoderConfig.registerEncoder(C11838xfe724d07.class, c11821x99c932db);
        CrashlyticsReportCustomAttributeEncoder crashlyticsReportCustomAttributeEncoder = CrashlyticsReportCustomAttributeEncoder.f89414a;
        encoderConfig.registerEncoder(CrashlyticsReport.CustomAttribute.class, crashlyticsReportCustomAttributeEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_CustomAttribute.class, crashlyticsReportCustomAttributeEncoder);
        CrashlyticsReportSessionEventApplicationProcessDetailsEncoder crashlyticsReportSessionEventApplicationProcessDetailsEncoder = CrashlyticsReportSessionEventApplicationProcessDetailsEncoder.f89508a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Application.ProcessDetails.class, crashlyticsReportSessionEventApplicationProcessDetailsEncoder);
        encoderConfig.registerEncoder(C11843x94fa915f.class, crashlyticsReportSessionEventApplicationProcessDetailsEncoder);
        CrashlyticsReportSessionEventDeviceEncoder crashlyticsReportSessionEventDeviceEncoder = CrashlyticsReportSessionEventDeviceEncoder.f89513a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Device.class, crashlyticsReportSessionEventDeviceEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Device.class, crashlyticsReportSessionEventDeviceEncoder);
        CrashlyticsReportSessionEventLogEncoder crashlyticsReportSessionEventLogEncoder = CrashlyticsReportSessionEventLogEncoder.f89527a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.Log.class, crashlyticsReportSessionEventLogEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_Log.class, crashlyticsReportSessionEventLogEncoder);
        CrashlyticsReportSessionEventRolloutsStateEncoder crashlyticsReportSessionEventRolloutsStateEncoder = CrashlyticsReportSessionEventRolloutsStateEncoder.f89537a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.RolloutsState.class, crashlyticsReportSessionEventRolloutsStateEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_RolloutsState.class, crashlyticsReportSessionEventRolloutsStateEncoder);
        CrashlyticsReportSessionEventRolloutAssignmentEncoder crashlyticsReportSessionEventRolloutAssignmentEncoder = CrashlyticsReportSessionEventRolloutAssignmentEncoder.f89529a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.RolloutAssignment.class, crashlyticsReportSessionEventRolloutAssignmentEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.class, crashlyticsReportSessionEventRolloutAssignmentEncoder);
        C11824x319e1f5b c11824x319e1f5b = C11824x319e1f5b.f89534a;
        encoderConfig.registerEncoder(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.class, c11824x319e1f5b);
        encoderConfig.registerEncoder(C11847x87204092.class, c11824x319e1f5b);
        CrashlyticsReportFilesPayloadEncoder crashlyticsReportFilesPayloadEncoder = CrashlyticsReportFilesPayloadEncoder.f89430a;
        encoderConfig.registerEncoder(CrashlyticsReport.FilesPayload.class, crashlyticsReportFilesPayloadEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_FilesPayload.class, crashlyticsReportFilesPayloadEncoder);
        CrashlyticsReportFilesPayloadFileEncoder crashlyticsReportFilesPayloadFileEncoder = CrashlyticsReportFilesPayloadFileEncoder.f89433a;
        encoderConfig.registerEncoder(CrashlyticsReport.FilesPayload.File.class, crashlyticsReportFilesPayloadFileEncoder);
        encoderConfig.registerEncoder(AutoValue_CrashlyticsReport_FilesPayload_File.class, crashlyticsReportFilesPayloadFileEncoder);
    }
}
