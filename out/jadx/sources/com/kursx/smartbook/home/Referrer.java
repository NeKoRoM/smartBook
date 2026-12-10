package com.kursx.smartbook.home;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.Gson;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.dto.ReferrerDto;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000S\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004*\u0001-\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0019\u0010(\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010,\u001a\n **\u0004\u0018\u00010)0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010.¨\u00060"}, m150671d2 = {"Lcom/kursx/smartbook/home/Referrer;", "", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/server/api/Api;", "api", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "deviceIds", "Lcom/kursx/smartbook/common/InstalledFrom;", "installedFrom", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Landroid/content/Context;Lcom/kursx/smartbook/server/api/Api;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/interfaces/DeviceIds;Lcom/kursx/smartbook/common/InstalledFrom;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "", "j", "()V", "a", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/content/Context;", "c", "Lcom/kursx/smartbook/server/api/Api;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/prefs/Preferences;", "e", "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "f", "Lcom/kursx/smartbook/common/InstalledFrom;", "g", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "", "h", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "androidId", "Lcom/android/installreferrer/api/InstallReferrerClient;", "kotlin.jvm.PlatformType", "Lcom/android/installreferrer/api/InstallReferrerClient;", "mReferrerClient", "com/kursx/smartbook/home/Referrer$listener$1", "Lcom/kursx/smartbook/home/Referrer$listener$1;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Referrer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Api api;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final DeviceIds deviceIds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final InstalledFrom installedFrom;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final String androidId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final InstallReferrerClient mReferrerClient;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Referrer$listener$1 listener;

    /* JADX WARN: Type inference failed for: r2v4, types: [com.kursx.smartbook.home.Referrer$listener$1] */
    public Referrer(CoroutineScope applicationScope, Context context, Api api, Preferences prefs, DeviceIds deviceIds, InstalledFrom installedFrom, AnalyticsImpl analytics) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(api, "api");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(deviceIds, "deviceIds");
        Intrinsics.m151744j(installedFrom, "installedFrom");
        Intrinsics.m151744j(analytics, "analytics");
        this.applicationScope = applicationScope;
        this.context = context;
        this.api = api;
        this.prefs = prefs;
        this.deviceIds = deviceIds;
        this.installedFrom = installedFrom;
        this.analytics = analytics;
        this.androidId = deviceIds.getAndroidId();
        this.mReferrerClient = InstallReferrerClient.newBuilder(context).build();
        this.listener = new InstallReferrerStateListener() { // from class: com.kursx.smartbook.home.Referrer$listener$1
            @Override // com.android.installreferrer.api.InstallReferrerStateListener
            public void onInstallReferrerServiceDisconnected() {
                this.f109800a.m103073j();
            }

            @Override // com.android.installreferrer.api.InstallReferrerStateListener
            public void onInstallReferrerSetupFinished(int responseCode) {
                BuildersKt__Builders_commonKt.m158294d(this.f109800a.applicationScope, null, null, new Referrer$listener$1$onInstallReferrerSetupFinished$1(this.f109800a, responseCode, null), 3, null);
            }
        };
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getAndroidId() {
        return this.androidId;
    }

    /* JADX INFO: renamed from: j */
    public final void m103073j() {
        ReferrerDto referrerDto = (ReferrerDto) new Gson().m87082m(this.prefs.m104958u(SBKey.NOT_SENT_REFERRER.f112636c), ReferrerDto.class);
        if (referrerDto != null) {
            BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new Referrer$startReferrer$1(this, referrerDto, null), 3, null);
        } else {
            if (this.prefs.mo104940a(SBKey.REFERRER.f112657c)) {
                return;
            }
            try {
                this.mReferrerClient.startConnection(this.listener);
            } catch (IllegalStateException e3) {
                e3.printStackTrace();
            }
        }
    }
}
