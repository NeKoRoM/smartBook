package androidx.media3.common.util;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.browser.trusted.AbstractC0509g;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"InlinedApi"})
@UnstableApi
public final class NotificationUtil {

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Importance {
    }

    /* JADX INFO: renamed from: a */
    public static void m32808a(Context context, String str, int i3, int i4, int i5) {
        if (Util.f39943a >= 26) {
            NotificationManager notificationManager = (NotificationManager) Assertions.m32644e((NotificationManager) context.getSystemService("notification"));
            AbstractC2528i.m33054a();
            NotificationChannel notificationChannelM2119a = AbstractC0509g.m2119a(str, context.getString(i3), i5);
            if (i4 != 0) {
                notificationChannelM2119a.setDescription(context.getString(i4));
            }
            notificationManager.createNotificationChannel(notificationChannelM2119a);
        }
    }
}
