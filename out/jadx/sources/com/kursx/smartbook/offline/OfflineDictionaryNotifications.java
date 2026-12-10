package com.kursx.smartbook.offline;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.DeadObjectException;
import androidx.browser.trusted.AbstractC0509g;
import androidx.media3.common.util.AbstractC2528i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/offline/OfflineDictionaryNotifications;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/app/NotificationChannel;", "a", "(Landroid/content/Context;)Landroid/app/NotificationChannel;", "offline_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OfflineDictionaryNotifications {

    /* JADX INFO: renamed from: a */
    public static final OfflineDictionaryNotifications f111578a = new OfflineDictionaryNotifications();

    private OfflineDictionaryNotifications() {
    }

    /* JADX INFO: renamed from: a */
    public final NotificationChannel m104233a(Context context) {
        Intrinsics.m151744j(context, "context");
        Object systemService = context.getSystemService("notification");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        AbstractC2528i.m33054a();
        NotificationChannel notificationChannelM2119a = AbstractC0509g.m2119a("offline_downloading", "Offline downloading", 2);
        notificationChannelM2119a.setDescription("Offline downloading");
        try {
            notificationManager.createNotificationChannel(notificationChannelM2119a);
        } catch (DeadObjectException e3) {
            e3.printStackTrace();
        }
        return notificationChannelM2119a;
    }
}
