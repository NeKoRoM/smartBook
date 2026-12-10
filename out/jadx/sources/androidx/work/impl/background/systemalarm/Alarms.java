package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.work.Logger;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.SystemIdInfoKt;
import androidx.work.impl.model.WorkGenerationalId;
import androidx.work.impl.utils.IdGenerator;
import com.google.android.gms.drive.DriveFile;

/* JADX INFO: loaded from: classes9.dex */
@RestrictTo
class Alarms {

    /* JADX INFO: renamed from: a */
    private static final String f48964a = Logger.m41906i("Alarms");

    @RequiresApi
    static class Api19Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m42133a(AlarmManager alarmManager, int i3, long j3, PendingIntent pendingIntent) {
            alarmManager.setExact(i3, j3, pendingIntent);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42129a(Context context, WorkDatabase workDatabase, WorkGenerationalId workGenerationalId) {
        SystemIdInfoDao systemIdInfoDaoMo42040I = workDatabase.mo42040I();
        SystemIdInfo systemIdInfoMo42316d = systemIdInfoDaoMo42040I.mo42316d(workGenerationalId);
        if (systemIdInfoMo42316d != null) {
            m42130b(context, workGenerationalId, systemIdInfoMo42316d.systemId);
            Logger.m41904e().mo41907a(f48964a, "Removing SystemIdInfo for workSpecId (" + workGenerationalId + ")");
            systemIdInfoDaoMo42040I.mo42314b(workGenerationalId);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m42130b(Context context, WorkGenerationalId workGenerationalId, int i3) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent service = PendingIntent.getService(context, i3, CommandHandler.m42135b(context, workGenerationalId), Build.VERSION.SDK_INT >= 23 ? 603979776 : DriveFile.MODE_WRITE_ONLY);
        if (service == null || alarmManager == null) {
            return;
        }
        Logger.m41904e().mo41907a(f48964a, "Cancelling existing alarm with (workSpecId, systemId) (" + workGenerationalId + ", " + i3 + ")");
        alarmManager.cancel(service);
    }

    /* JADX INFO: renamed from: c */
    public static void m42131c(Context context, WorkDatabase workDatabase, WorkGenerationalId workGenerationalId, long j3) {
        SystemIdInfoDao systemIdInfoDaoMo42040I = workDatabase.mo42040I();
        SystemIdInfo systemIdInfoMo42316d = systemIdInfoDaoMo42040I.mo42316d(workGenerationalId);
        if (systemIdInfoMo42316d != null) {
            m42130b(context, workGenerationalId, systemIdInfoMo42316d.systemId);
            m42132d(context, workGenerationalId, systemIdInfoMo42316d.systemId, j3);
        } else {
            int iM42466c = new IdGenerator(workDatabase).m42466c();
            systemIdInfoDaoMo42040I.mo42315c(SystemIdInfoKt.m42324a(workGenerationalId, iM42466c));
            m42132d(context, workGenerationalId, iM42466c, j3);
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m42132d(Context context, WorkGenerationalId workGenerationalId, int i3, long j3) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent service = PendingIntent.getService(context, i3, CommandHandler.m42135b(context, workGenerationalId), Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
        if (alarmManager != null) {
            Api19Impl.m42133a(alarmManager, 0, j3, service);
        }
    }
}
