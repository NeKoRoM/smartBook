package com.miui.referrer.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.miui.referrer.IGetAppsReferrerService;
import com.miui.referrer.commons.LogUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0002\u000b\fR\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\r"}, m150671d2 = {"Lcom/miui/referrer/api/GetAppsReferrerClientImpl;", "Lcom/miui/referrer/api/GetAppsReferrerClient;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "clientState", "Lcom/miui/referrer/IGetAppsReferrerService;", "c", "Lcom/miui/referrer/IGetAppsReferrerService;", NotificationCompat.CATEGORY_SERVICE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "GetAppsReferrerServiceConnection", "referrer_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
public final class GetAppsReferrerClientImpl extends GetAppsReferrerClient {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int clientState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private IGetAppsReferrerService service;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/miui/referrer/api/GetAppsReferrerClientImpl$GetAppsReferrerServiceConnection;", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "componentName", "Landroid/os/IBinder;", "iBinder", "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "Lcom/miui/referrer/api/GetAppsReferrerStateListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/miui/referrer/api/GetAppsReferrerStateListener;", "mListener", "referrer_release"}, m150672k = 1, m150673mv = {1, 6, 0}, m150675xi = 48)
    private final class GetAppsReferrerServiceConnection implements ServiceConnection {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private GetAppsReferrerStateListener mListener;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ GetAppsReferrerClientImpl f127296c;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Intrinsics.m151744j(componentName, "componentName");
            Intrinsics.m151744j(iBinder, "iBinder");
            LogUtils.m116039a("InstallReferrerClient", "GetApps Referrer service connected.");
            this.f127296c.service = IGetAppsReferrerService.Stub.m116034h0(iBinder);
            this.f127296c.clientState = 2;
            this.mListener.m116037a(0);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.m151744j(componentName, "componentName");
            LogUtils.m116040b("InstallReferrerClient", "GetApps Referrer service disconnected.");
            this.f127296c.service = null;
            this.f127296c.clientState = 0;
            this.mListener.m116038b();
        }
    }
}
