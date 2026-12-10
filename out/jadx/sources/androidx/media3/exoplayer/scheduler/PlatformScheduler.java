package androidx.media3.exoplayer.scheduler;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Intent;
import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@UnstableApi
public final class PlatformScheduler implements Scheduler {

    /* JADX INFO: renamed from: d */
    private static final int f42458d;

    /* JADX INFO: renamed from: a */
    private final int f42459a;

    /* JADX INFO: renamed from: b */
    private final ComponentName f42460b;

    /* JADX INFO: renamed from: c */
    private final JobScheduler f42461c;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PersistableBundle extras = jobParameters.getExtras();
            int iM35823c = new Requirements(extras.getInt("requirements")).m35823c(this);
            if (iM35823c == 0) {
                Util.m32986d1(this, new Intent((String) Assertions.m32644e(extras.getString("service_action"))).setPackage((String) Assertions.m32644e(extras.getString("service_package"))));
                return false;
            }
            Log.m32767i("PlatformScheduler", "Requirements not met: " + iM35823c);
            jobFinished(jobParameters, true);
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }
    }

    static {
        f42458d = (Util.f39943a >= 26 ? 16 : 0) | 15;
    }

    /* JADX INFO: renamed from: c */
    private static JobInfo m35814c(int i3, ComponentName componentName, Requirements requirements, String str, String str2) {
        Requirements requirementsM35822a = requirements.m35822a(f42458d);
        if (!requirementsM35822a.equals(requirements)) {
            Log.m32767i("PlatformScheduler", "Ignoring unsupported requirements: " + (requirementsM35822a.m35824d() ^ requirements.m35824d()));
        }
        JobInfo.Builder builder = new JobInfo.Builder(i3, componentName);
        if (requirements.m35829o()) {
            builder.setRequiredNetworkType(2);
        } else if (requirements.m35827j()) {
            builder.setRequiredNetworkType(1);
        }
        builder.setRequiresDeviceIdle(requirements.m35826h());
        builder.setRequiresCharging(requirements.m35825e());
        if (Util.f39943a >= 26 && requirements.m35828l()) {
            builder.setRequiresStorageNotLow(true);
        }
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("service_action", str);
        persistableBundle.putString("service_package", str2);
        persistableBundle.putInt("requirements", requirements.m35824d());
        builder.setExtras(persistableBundle);
        return builder.build();
    }

    @Override // androidx.media3.exoplayer.scheduler.Scheduler
    /* JADX INFO: renamed from: a */
    public boolean mo35815a(Requirements requirements, String str, String str2) {
        return this.f42461c.schedule(m35814c(this.f42459a, this.f42460b, requirements, str2, str)) == 1;
    }

    @Override // androidx.media3.exoplayer.scheduler.Scheduler
    /* JADX INFO: renamed from: b */
    public Requirements mo35816b(Requirements requirements) {
        return requirements.m35822a(f42458d);
    }

    @Override // androidx.media3.exoplayer.scheduler.Scheduler
    public boolean cancel() {
        this.f42461c.cancel(this.f42459a);
        return true;
    }
}
