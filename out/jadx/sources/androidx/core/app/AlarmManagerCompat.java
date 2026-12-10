package androidx.core.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes7.dex */
public final class AlarmManagerCompat {

    /* JADX INFO: loaded from: classes9.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static AlarmManager.AlarmClockInfo m26393a(long j3, PendingIntent pendingIntent) {
            return new AlarmManager.AlarmClockInfo(j3, pendingIntent);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m26394b(AlarmManager alarmManager, Object obj, PendingIntent pendingIntent) {
            alarmManager.setAlarmClock((AlarmManager.AlarmClockInfo) obj, pendingIntent);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m26395a(AlarmManager alarmManager, int i3, long j3, PendingIntent pendingIntent) {
            alarmManager.setAndAllowWhileIdle(i3, j3, pendingIntent);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m26396b(AlarmManager alarmManager, int i3, long j3, PendingIntent pendingIntent) {
            alarmManager.setExactAndAllowWhileIdle(i3, j3, pendingIntent);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    static class Api31Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m26397a(AlarmManager alarmManager) {
            return alarmManager.canScheduleExactAlarms();
        }
    }
}
