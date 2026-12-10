package sberid.sdk.auth.service;

import android.os.Handler;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sberid.sdk.auth.view.NameChangeListenerImpl;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\fJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\r"}, m150671d2 = {"Lsberid/sdk/auth/service/SberIDPersonalDataHandler;", "Landroid/os/Handler;", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)V", "Lsberid/sdk/auth/view/NameChangeListenerImpl;", "a", "Lsberid/sdk/auth/view/NameChangeListenerImpl;", "nameChangeListener", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class SberIDPersonalDataHandler extends Handler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final NameChangeListenerImpl nameChangeListener;

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        Intrinsics.m151744j(msg, "msg");
        this.nameChangeListener.m167422a(msg.getData().getString("mask_name"));
    }
}
