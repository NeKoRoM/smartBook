package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.browser.trusted.AbstractC0509g;
import androidx.media3.common.util.AbstractC2528i;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes10.dex */
@SuppressLint({"InlinedApi"})
@Deprecated
public final class NotificationUtil {

    /* JADX INFO: loaded from: classes3.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Importance {
    }

    /* JADX INFO: renamed from: a */
    public static void m73809a(Context context, String str, int i3, int i4, int i5) {
        if (Util.f80617a >= 26) {
            NotificationManager notificationManager = (NotificationManager) Assertions.m73586e((NotificationManager) context.getSystemService("notification"));
            AbstractC2528i.m33054a();
            NotificationChannel notificationChannelM2119a = AbstractC0509g.m2119a(str, context.getString(i3), i5);
            if (i4 != 0) {
                notificationChannelM2119a.setDescription(context.getString(i4));
            }
            notificationManager.createNotificationChannel(notificationChannelM2119a);
        }
    }
}
