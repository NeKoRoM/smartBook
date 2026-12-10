package com.yandex.metrica;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.app.job.JobWorkItem;
import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.AbstractC20225P6;
import com.yandex.metrica.impl.p356ob.C19925D6;
import com.yandex.metrica.impl.p356ob.C20075J6;
import com.yandex.metrica.impl.p356ob.C20175N6;
import com.yandex.metrica.impl.p356ob.C20219P0;
import com.yandex.metrica.impl.p356ob.C20250Q6;
import com.yandex.metrica.impl.p356ob.C20274R6;
import com.yandex.metrica.impl.p356ob.C20978rn;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(26)
public class ConfigurationJobService extends JobService {

    /* JADX INFO: renamed from: b */
    private C20075J6 f144464b;

    /* JADX INFO: renamed from: c */
    SparseArray f144465c = new SparseArray();

    /* JADX INFO: renamed from: d */
    Map f144466d = new HashMap();

    /* JADX INFO: renamed from: a */
    static void m129820a(ConfigurationJobService configurationJobService, JobParameters jobParameters) {
        configurationJobService.getClass();
        while (true) {
            try {
                JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                if (jobWorkItemDequeueWork == null) {
                    return;
                }
                Intent intent = jobWorkItemDequeueWork.getIntent();
                if (intent != null) {
                    AbstractC20225P6 abstractC20225P6 = (AbstractC20225P6) configurationJobService.f144466d.get(intent.getAction());
                    if (abstractC20225P6 != null) {
                        configurationJobService.f144464b.m130595a(abstractC20225P6, intent.getExtras(), new C19810d(configurationJobService, jobParameters, jobWorkItemDequeueWork));
                    } else {
                        jobParameters.completeWork(jobWorkItemDequeueWork);
                    }
                } else {
                    jobParameters.completeWork(jobWorkItemDequeueWork);
                }
            } catch (Throwable unused) {
                configurationJobService.jobFinished(jobParameters, true);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    static void m129821b(ConfigurationJobService configurationJobService, JobParameters jobParameters) {
        ((C20978rn) configurationJobService.f144464b.m130593a()).execute(new RunnableC19781b(configurationJobService, jobParameters));
    }

    public boolean complexJob(int i3) {
        return i3 == 1512302347;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C20219P0.m130901a(getApplicationContext());
        Context applicationContext = getApplicationContext();
        String.format(Locale.US, "[ConfigurationJobService:%s]", applicationContext.getPackageName());
        this.f144464b = new C20075J6();
        C20175N6 c20175n6 = new C20175N6(getApplicationContext(), this.f144464b.m130593a(), new C19925D6(applicationContext));
        this.f144465c.append(1512302345, new C20250Q6(getApplicationContext(), c20175n6));
        this.f144465c.append(1512302346, new C20274R6(getApplicationContext(), c20175n6));
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@Nullable JobParameters jobParameters) {
        if (jobParameters == null) {
            return false;
        }
        try {
            try {
                if (complexJob(jobParameters.getJobId())) {
                    ((C20978rn) this.f144464b.m130593a()).execute(new RunnableC19781b(this, jobParameters));
                } else {
                    AbstractC20225P6 abstractC20225P6 = (AbstractC20225P6) this.f144465c.get(jobParameters.getJobId());
                    if (abstractC20225P6 == null) {
                        return false;
                    }
                    this.f144464b.m130595a(abstractC20225P6, jobParameters.getTransientExtras(), new C19809c(this, jobParameters));
                }
                return true;
            } catch (Throwable unused) {
                jobFinished(jobParameters, false);
                return false;
            }
        } catch (Throwable unused2) {
            return false;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@Nullable JobParameters jobParameters) {
        return jobParameters != null && complexJob(jobParameters.getJobId());
    }
}
