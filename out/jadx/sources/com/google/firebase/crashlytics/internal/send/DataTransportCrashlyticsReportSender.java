package com.google.firebase.crashlytics.internal.send;

import android.content.Context;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.CrashlyticsReportWithSessionId;
import com.google.firebase.crashlytics.internal.common.OnDemandCounter;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public class DataTransportCrashlyticsReportSender {

    /* JADX INFO: renamed from: c */
    private static final CrashlyticsReportJsonTransform f89848c = new CrashlyticsReportJsonTransform();

    /* JADX INFO: renamed from: d */
    private static final String f89849d = m83607e("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* JADX INFO: renamed from: e */
    private static final String f89850e = m83607e("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* JADX INFO: renamed from: f */
    private static final Transformer f89851f = new Transformer() { // from class: com.google.firebase.crashlytics.internal.send.a
        @Override // com.google.android.datatransport.Transformer
        public final Object apply(Object obj) {
            return DataTransportCrashlyticsReportSender.m83606d((CrashlyticsReport) obj);
        }
    };

    /* JADX INFO: renamed from: a */
    private final ReportQueue f89852a;

    /* JADX INFO: renamed from: b */
    private final Transformer f89853b;

    DataTransportCrashlyticsReportSender(ReportQueue reportQueue, Transformer transformer) {
        this.f89852a = reportQueue;
        this.f89853b = transformer;
    }

    /* JADX INFO: renamed from: b */
    public static DataTransportCrashlyticsReportSender m83605b(Context context, SettingsProvider settingsProvider, OnDemandCounter onDemandCounter) {
        TransportRuntime.m66821f(context);
        TransportFactory transportFactoryM66823g = TransportRuntime.m66819c().m66823g(new CCTDestination(f89849d, f89850e));
        Encoding encodingM66585b = Encoding.m66585b("json");
        Transformer transformer = f89851f;
        return new DataTransportCrashlyticsReportSender(new ReportQueue(transportFactoryM66823g.mo66594a("FIREBASE_CRASHLYTICS_REPORT", CrashlyticsReport.class, encodingM66585b, transformer), settingsProvider.mo83654a(), onDemandCounter), transformer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ byte[] m83606d(CrashlyticsReport crashlyticsReport) {
        return f89848c.m83534M(crashlyticsReport).getBytes(Charset.forName(C16907C.UTF8_NAME));
    }

    /* JADX INFO: renamed from: e */
    private static String m83607e(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i3 = 0; i3 < str.length(); i3++) {
            sb.append(str.charAt(i3));
            if (str2.length() > i3) {
                sb.append(str2.charAt(i3));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public Task m83608c(CrashlyticsReportWithSessionId crashlyticsReportWithSessionId, boolean z2) {
        return this.f89852a.m83624i(crashlyticsReportWithSessionId, z2).getTask();
    }
}
