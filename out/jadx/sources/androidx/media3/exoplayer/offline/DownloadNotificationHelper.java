package androidx.media3.exoplayer.offline;

import android.annotation.SuppressLint;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class DownloadNotificationHelper {

    @RequiresApi
    private static final class Api31 {
        @DoNotInline
        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: a */
        public static void m35735a(NotificationCompat.Builder builder) {
            builder.m26605t(1);
        }
    }
}
