package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Tasks;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes10.dex */
class DisplayNotification {

    /* JADX INFO: renamed from: a */
    private final ExecutorService f91154a;

    /* JADX INFO: renamed from: b */
    private final Context f91155b;

    /* JADX INFO: renamed from: c */
    private final NotificationParams f91156c;

    public DisplayNotification(Context context, NotificationParams notificationParams, ExecutorService executorService) {
        this.f91154a = executorService;
        this.f91155b = context;
        this.f91156c = notificationParams;
    }

    /* JADX INFO: renamed from: b */
    private boolean m85255b() {
        if (((KeyguardManager) this.f91155b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!PlatformVersion.isAtLeastLollipop()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f91155b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.importance == 100;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private void m85256c(CommonNotificationBuilder.DisplayNotificationInfo displayNotificationInfo) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f91155b.getSystemService("notification")).notify(displayNotificationInfo.f91151b, displayNotificationInfo.f91152c, displayNotificationInfo.f91150a.m26589b());
    }

    /* JADX INFO: renamed from: d */
    private ImageDownload m85257d() {
        ImageDownload imageDownloadM85365d = ImageDownload.m85365d(this.f91156c.m85430p("gcm.n.image"));
        if (imageDownloadM85365d != null) {
            imageDownloadM85365d.m85369h(this.f91154a);
        }
        return imageDownloadM85365d;
    }

    /* JADX INFO: renamed from: e */
    private void m85258e(NotificationCompat.Builder builder, ImageDownload imageDownload) {
        if (imageDownload == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) Tasks.await(imageDownload.m85368e(), 5L, TimeUnit.SECONDS);
            builder.m26606u(bitmap);
            builder.m26582E(new NotificationCompat.BigPictureStyle().m26547r(bitmap).m26546q(null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            imageDownload.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e3) {
            Log.w("FirebaseMessaging", "Failed to download image: " + e3.getCause());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            imageDownload.close();
        }
    }

    /* JADX INFO: renamed from: a */
    boolean m85259a() {
        if (this.f91156c.m85416a("gcm.n.noui")) {
            return true;
        }
        if (m85255b()) {
            return false;
        }
        ImageDownload imageDownloadM85257d = m85257d();
        CommonNotificationBuilder.DisplayNotificationInfo displayNotificationInfoM85242e = CommonNotificationBuilder.m85242e(this.f91155b, this.f91156c);
        m85258e(displayNotificationInfoM85242e.f91150a, imageDownloadM85257d);
        m85256c(displayNotificationInfoM85242e);
        return true;
    }
}
