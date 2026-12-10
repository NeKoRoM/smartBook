package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.yandex.metrica.ConfigurationJobService;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.D6 */
/* JADX INFO: loaded from: classes8.dex */
@TargetApi(26)
public class C19925D6 implements InterfaceC20025H6, InterfaceC19950E6 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f144964a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final JobScheduler f144965b;

    public C19925D6(@NonNull Context context) {
        this(context, (JobScheduler) context.getSystemService("jobscheduler"));
    }

    @VisibleForTesting
    C19925D6(@NonNull Context context, @Nullable JobScheduler jobScheduler) {
        this.f144964a = context;
        this.f144965b = jobScheduler;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20025H6
    /* JADX INFO: renamed from: a */
    public void mo130157a() {
        JobScheduler jobScheduler = this.f144965b;
        if (jobScheduler != null) {
            try {
                jobScheduler.cancel(1512302345);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20025H6
    /* JADX INFO: renamed from: a */
    public void mo130158a(long j3, boolean z2) {
        JobInfo.Builder minimumLatency = new JobInfo.Builder(1512302345, new ComponentName(this.f144964a.getPackageName(), ConfigurationJobService.class.getName())).setMinimumLatency(j3);
        if (z2) {
            minimumLatency.setOverrideDeadline(j3);
        }
        JobScheduler jobScheduler = this.f144965b;
        if (jobScheduler != null) {
            try {
                jobScheduler.schedule(minimumLatency.build());
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC19950E6
    /* JADX INFO: renamed from: a */
    public void mo130159a(@NonNull Bundle bundle) {
        JobInfo jobInfoBuild = new JobInfo.Builder(1512302346, new ComponentName(this.f144964a.getPackageName(), ConfigurationJobService.class.getName())).setTransientExtras(bundle).setOverrideDeadline(10L).build();
        JobScheduler jobScheduler = this.f144965b;
        if (jobScheduler != null) {
            try {
                jobScheduler.schedule(jobInfoBuild);
            } catch (Throwable unused) {
            }
        }
    }
}
