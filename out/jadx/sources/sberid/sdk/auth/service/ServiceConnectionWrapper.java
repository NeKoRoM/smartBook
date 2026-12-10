package sberid.sdk.auth.service;

import android.content.ServiceConnection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0003\u0010\u0007¨\u0006\t"}, m150671d2 = {"Lsberid/sdk/auth/service/ServiceConnectionWrapper;", "Landroid/content/ServiceConnection;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "a", "()Z", "(Z)V", "isBound", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public abstract class ServiceConnectionWrapper implements ServiceConnection {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isBound;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIsBound() {
        return this.isBound;
    }

    /* JADX INFO: renamed from: b */
    public final void m167410b(boolean z2) {
        this.isBound = z2;
    }
}
