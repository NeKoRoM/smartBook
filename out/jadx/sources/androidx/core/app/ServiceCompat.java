package androidx.core.app;

import android.app.Notification;
import android.app.Service;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public final class ServiceCompat {

    /* JADX INFO: loaded from: classes11.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m26859a(Service service, int i3) {
            service.stopForeground(i3);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m26860a(Service service, int i3, Notification notification, int i4) {
            if (i4 == 0 || i4 == -1) {
                service.startForeground(i3, notification, i4);
            } else {
                service.startForeground(i3, notification, i4 & 255);
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m26861a(Service service, int i3, Notification notification, int i4) {
            if (i4 == 0 || i4 == -1) {
                service.startForeground(i3, notification, i4);
            } else {
                service.startForeground(i3, notification, i4 & 1073745919);
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface StopForegroundFlags {
    }
}
