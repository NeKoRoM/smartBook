package com.google.android.exoplayer2.scheduler;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Intent;
import android.os.PersistableBundle;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Deprecated
public final class PlatformScheduler implements Scheduler {

    /* JADX INFO: renamed from: d */
    private static final int f76861d;

    /* JADX INFO: renamed from: a */
    private final int f76862a;

    /* JADX INFO: renamed from: b */
    private final ComponentName f76863b;

    /* JADX INFO: renamed from: c */
    private final JobScheduler f76864c;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PersistableBundle extras = jobParameters.getExtras();
            int iM70620c = new Requirements(extras.getInt("requirements")).m70620c(this);
            if (iM70620c == 0) {
                Util.m74004X0(this, new Intent((String) Assertions.m73586e(extras.getString("service_action"))).setPackage((String) Assertions.m73586e(extras.getString("service_package"))));
                return false;
            }
            Log.m73742i("PlatformScheduler", "Requirements not met: " + iM70620c);
            jobFinished(jobParameters, true);
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }
    }

    static {
        f76861d = (Util.f80617a >= 26 ? 16 : 0) | 15;
    }

    /* JADX INFO: renamed from: c */
    private static JobInfo m70611c(int i3, ComponentName componentName, Requirements requirements, String str, String str2) {
        Requirements requirementsM70619a = requirements.m70619a(f76861d);
        if (!requirementsM70619a.equals(requirements)) {
            Log.m73742i("PlatformScheduler", "Ignoring unsupported requirements: " + (requirementsM70619a.m70621d() ^ requirements.m70621d()));
        }
        JobInfo.Builder builder = new JobInfo.Builder(i3, componentName);
        if (requirements.m70626o()) {
            builder.setRequiredNetworkType(2);
        } else if (requirements.m70624j()) {
            builder.setRequiredNetworkType(1);
        }
        builder.setRequiresDeviceIdle(requirements.m70623h());
        builder.setRequiresCharging(requirements.m70622e());
        if (Util.f80617a >= 26 && requirements.m70625l()) {
            builder.setRequiresStorageNotLow(true);
        }
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("service_action", str);
        persistableBundle.putString("service_package", str2);
        persistableBundle.putInt("requirements", requirements.m70621d());
        builder.setExtras(persistableBundle);
        return builder.build();
    }

    @Override // com.google.android.exoplayer2.scheduler.Scheduler
    /* JADX INFO: renamed from: a */
    public Requirements mo70612a(Requirements requirements) {
        return requirements.m70619a(f76861d);
    }

    @Override // com.google.android.exoplayer2.scheduler.Scheduler
    /* JADX INFO: renamed from: b */
    public boolean mo70613b(Requirements requirements, String str, String str2) {
        return this.f76864c.schedule(m70611c(this.f76862a, this.f76863b, requirements, str2, str)) == 1;
    }

    @Override // com.google.android.exoplayer2.scheduler.Scheduler
    public boolean cancel() {
        this.f76864c.cancel(this.f76862a);
        return true;
    }
}
