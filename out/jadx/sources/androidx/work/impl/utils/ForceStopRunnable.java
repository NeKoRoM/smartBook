package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.core.os.UserManagerCompat;
import androidx.core.util.Consumer;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabasePathHelper;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import com.google.android.gms.drive.DriveFile;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: g */
    private static final String f49321g = Logger.m41906i("ForceStopRunnable");

    /* JADX INFO: renamed from: h */
    private static final long f49322h = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: b */
    private final Context f49323b;

    /* JADX INFO: renamed from: c */
    private final WorkManagerImpl f49324c;

    /* JADX INFO: renamed from: d */
    private final PreferenceUtils f49325d;

    /* JADX INFO: renamed from: f */
    private int f49326f = 0;

    /* JADX INFO: loaded from: classes6.dex */
    @RestrictTo
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a */
        private static final String f49327a = Logger.m41906i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            Logger.m41904e().mo41913j(f49327a, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.m42455g(context);
        }
    }

    public ForceStopRunnable(Context context, WorkManagerImpl workManagerImpl) {
        this.f49323b = context.getApplicationContext();
        this.f49324c = workManagerImpl;
        this.f49325d = workManagerImpl.m42076m();
    }

    /* JADX INFO: renamed from: c */
    static Intent m42453c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    /* JADX INFO: renamed from: d */
    private static PendingIntent m42454d(Context context, int i3) {
        return PendingIntent.getBroadcast(context, -1, m42453c(context), i3);
    }

    /* JADX INFO: renamed from: g */
    static void m42455g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        PendingIntent pendingIntentM42454d = m42454d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f49322h;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentM42454d);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m42456a() {
        boolean zM42187i = Build.VERSION.SDK_INT >= 23 ? SystemJobScheduler.m42187i(this.f49323b, this.f49324c.m42080q()) : false;
        WorkDatabase workDatabaseM42080q = this.f49324c.m42080q();
        WorkSpecDao workSpecDaoMo42043L = workDatabaseM42080q.mo42043L();
        WorkProgressDao workProgressDaoMo42042K = workDatabaseM42080q.mo42042K();
        workDatabaseM42080q.m40520e();
        try {
            List<WorkSpec> listMo42363E = workSpecDaoMo42043L.mo42363E();
            boolean z2 = (listMo42363E == null || listMo42363E.isEmpty()) ? false : true;
            if (z2) {
                for (WorkSpec workSpec : listMo42363E) {
                    workSpecDaoMo42043L.mo42378l(WorkInfo.State.ENQUEUED, workSpec.id);
                    workSpecDaoMo42043L.mo42367a(workSpec.id, -512);
                    workSpecDaoMo42043L.mo42359A(workSpec.id, -1L);
                }
            }
            workProgressDaoMo42042K.mo42336c();
            workDatabaseM42080q.m40517D();
            workDatabaseM42080q.m40524i();
            return z2 || zM42187i;
        } catch (Throwable th) {
            workDatabaseM42080q.m40524i();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m42457b() {
        boolean zM42456a = m42456a();
        if (m42460h()) {
            Logger.m41904e().mo41907a(f49321g, "Rescheduling Workers.");
            this.f49324c.m42083t();
            this.f49324c.m42076m().m42488g(false);
        } else if (m42458e()) {
            Logger.m41904e().mo41907a(f49321g, "Application was force-stopped, rescheduling.");
            this.f49324c.m42083t();
            this.f49325d.m42487f(this.f49324c.m42075j().getClock().currentTimeMillis());
        } else if (zM42456a) {
            Logger.m41904e().mo41907a(f49321g, "Found unfinished work, scheduling it.");
            Schedulers.m42017h(this.f49324c.m42075j(), this.f49324c.m42080q(), this.f49324c.m42078o());
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m42458e() {
        try {
            int i3 = Build.VERSION.SDK_INT;
            PendingIntent pendingIntentM42454d = m42454d(this.f49323b, i3 >= 31 ? 570425344 : DriveFile.MODE_WRITE_ONLY);
            if (i3 >= 30) {
                if (pendingIntentM42454d != null) {
                    pendingIntentM42454d.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.f49323b.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long jM42484b = this.f49325d.m42484b();
                    for (int i4 = 0; i4 < historicalProcessExitReasons.size(); i4++) {
                        ApplicationExitInfo applicationExitInfoM42510a = AbstractC3706b.m42510a(historicalProcessExitReasons.get(i4));
                        if (applicationExitInfoM42510a.getReason() == 10 && applicationExitInfoM42510a.getTimestamp() >= jM42484b) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentM42454d == null) {
                m42455g(this.f49323b);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e3) {
            e = e3;
            Logger.m41904e().mo41915l(f49321g, "Ignoring exception", e);
            return true;
        } catch (SecurityException e4) {
            e = e4;
            Logger.m41904e().mo41915l(f49321g, "Ignoring exception", e);
            return true;
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m42459f() {
        Configuration configurationM42075j = this.f49324c.m42075j();
        if (TextUtils.isEmpty(configurationM42075j.getDefaultProcessName())) {
            Logger.m41904e().mo41907a(f49321g, "The default process name was not specified.");
            return true;
        }
        boolean zM42490b = ProcessUtils.m42490b(this.f49323b, configurationM42075j);
        Logger.m41904e().mo41907a(f49321g, "Is default app process = " + zM42490b);
        return zM42490b;
    }

    /* JADX INFO: renamed from: h */
    public boolean m42460h() {
        return this.f49324c.m42076m().m42485c();
    }

    /* JADX INFO: renamed from: i */
    public void m42461i(long j3) {
        try {
            Thread.sleep(j3);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i3;
        try {
            if (!m42459f()) {
                this.f49324c.m42082s();
                return;
            }
            while (true) {
                try {
                    WorkDatabasePathHelper.m42049d(this.f49323b);
                    Logger.m41904e().mo41907a(f49321g, "Performing cleanup operations.");
                    try {
                        m42457b();
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e3) {
                        i3 = this.f49326f + 1;
                        this.f49326f = i3;
                        if (i3 >= 3) {
                            String str = UserManagerCompat.m27482a(this.f49323b) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            Logger loggerM41904e = Logger.m41904e();
                            String str2 = f49321g;
                            loggerM41904e.mo41910d(str2, str, e3);
                            IllegalStateException illegalStateException = new IllegalStateException(str, e3);
                            Consumer initializationExceptionHandler = this.f49324c.m42075j().getInitializationExceptionHandler();
                            if (initializationExceptionHandler == null) {
                                throw illegalStateException;
                            }
                            Logger.m41904e().mo41908b(str2, "Routing exception to the specified exception handler", illegalStateException);
                            initializationExceptionHandler.accept(illegalStateException);
                            break;
                        }
                        Logger.m41904e().mo41908b(f49321g, "Retrying after " + (((long) i3) * 300), e3);
                        m42461i(((long) this.f49326f) * 300);
                    }
                    Logger.m41904e().mo41908b(f49321g, "Retrying after " + (((long) i3) * 300), e3);
                    m42461i(((long) this.f49326f) * 300);
                } catch (SQLiteException e4) {
                    Logger.m41904e().mo41909c(f49321g, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e4);
                    Consumer initializationExceptionHandler2 = this.f49324c.m42075j().getInitializationExceptionHandler();
                    if (initializationExceptionHandler2 == null) {
                        throw illegalStateException2;
                    }
                    initializationExceptionHandler2.accept(illegalStateException2);
                }
            }
            this.f49324c.m42082s();
        } catch (Throwable th) {
            this.f49324c.m42082s();
            throw th;
        }
    }
}
