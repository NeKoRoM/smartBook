package sberid.sdk.auth.p478di;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import sberid.sdk.auth.analytics.SberIDAnalyticsPlugin;
import sberid.sdk.auth.repo.DataSaver;
import sberid.sdk.auth.repo.config.ConfigRepository;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0016R\u0016\u0010\u0005\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0011\u0010\u0010\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m150671d2 = {"Lsberid/sdk/auth/di/ComponentHolder;", "", "Lsberid/sdk/auth/repo/DataSaver;", "a", "Lsberid/sdk/auth/repo/DataSaver;", "_dataSaver", "Lsberid/sdk/auth/analytics/SberIDAnalyticsPlugin;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lsberid/sdk/auth/analytics/SberIDAnalyticsPlugin;", "_analyticsPlugin", "Lsberid/sdk/auth/repo/config/ConfigRepository;", "c", "Lsberid/sdk/auth/repo/config/ConfigRepository;", "_configRepository", "e", "()Lsberid/sdk/auth/repo/DataSaver;", "dataSaver", "()Lsberid/sdk/auth/analytics/SberIDAnalyticsPlugin;", "analyticsPlugin", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lsberid/sdk/auth/repo/config/ConfigRepository;", "configRepository", "Companion", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class ComponentHolder {

    /* JADX INFO: renamed from: d */
    private static ComponentHolder f194546d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private DataSaver _dataSaver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private SberIDAnalyticsPlugin _analyticsPlugin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ConfigRepository _configRepository;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lsberid/sdk/auth/di/ComponentHolder$Companion;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lsberid/sdk/auth/di/ComponentHolder;", "a", "()Lsberid/sdk/auth/di/ComponentHolder;", "componentHolder", "", "CONFIG_ENDPOINT", "Ljava/lang/String;", "SHARED_PREFERENCE_KEY", "_componentHolder", "Lsberid/sdk/auth/di/ComponentHolder;", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ComponentHolder m167326a() {
            return ComponentHolder.f194546d;
        }

        /* JADX INFO: renamed from: b */
        public final void m167327b() {
            ComponentHolder.f194546d = null;
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SberIDAnalyticsPlugin get_analyticsPlugin() {
        return this._analyticsPlugin;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ConfigRepository get_configRepository() {
        return this._configRepository;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final DataSaver get_dataSaver() {
        return this._dataSaver;
    }
}
