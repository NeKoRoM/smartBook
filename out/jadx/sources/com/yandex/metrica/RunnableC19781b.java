package com.yandex.metrica;

import android.app.job.JobParameters;

/* JADX INFO: renamed from: com.yandex.metrica.b */
/* JADX INFO: loaded from: classes12.dex */
class RunnableC19781b implements Runnable {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ JobParameters f144544b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ ConfigurationJobService f144545c;

    RunnableC19781b(ConfigurationJobService configurationJobService, JobParameters jobParameters) {
        this.f144545c = configurationJobService;
        this.f144544b = jobParameters;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConfigurationJobService.m129820a(this.f144545c, this.f144544b);
    }
}
