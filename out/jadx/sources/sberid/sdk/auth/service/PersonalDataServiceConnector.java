package sberid.sdk.auth.service;

import android.content.ComponentName;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0013"}, m150671d2 = {"Lsberid/sdk/auth/service/PersonalDataServiceConnector;", "Lsberid/sdk/auth/service/ServiceConnectionWrapper;", "Landroid/content/ComponentName;", "name", "", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "Landroid/os/IBinder;", NotificationCompat.CATEGORY_SERVICE, "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "Landroid/os/Messenger;", "c", "Landroid/os/Messenger;", "mService", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "mMessenger", "f", "Companion", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class PersonalDataServiceConnector extends ServiceConnectionWrapper {

    /* JADX INFO: renamed from: f */
    private static final Companion f194650f = new Companion(null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Messenger mService;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Messenger mMessenger;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Lsberid/sdk/auth/service/PersonalDataServiceConnector$Companion;", "", "()V", "TAG", "", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        m167410b(true);
        this.mService = new Messenger(service);
        Message messageObtain = Message.obtain();
        messageObtain.replyTo = this.mMessenger;
        try {
            Messenger messenger = this.mService;
            if (messenger != null) {
                messenger.send(messageObtain);
            }
        } catch (Exception e3) {
            Log.e("PersonalDataService", "onServiceConnected: ", e3);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        m167410b(false);
        this.mService = null;
    }
}
