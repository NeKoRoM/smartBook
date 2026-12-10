package com.yandex.metrica;

import android.app.job.JobParameters;
import com.yandex.metrica.impl.p356ob.InterfaceC20200O6;

/* JADX INFO: renamed from: com.yandex.metrica.c */
/* JADX INFO: loaded from: classes12.dex */
class C19809c implements InterfaceC20200O6 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ JobParameters f144693a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ConfigurationJobService f144694b;

    C19809c(ConfigurationJobService configurationJobService, JobParameters jobParameters) {
        this.f144694b = configurationJobService;
        this.f144693a = jobParameters;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20200O6
    /* JADX INFO: renamed from: a */
    public void mo129977a() {
        try {
            this.f144694b.jobFinished(this.f144693a, false);
        } catch (Throwable unused) {
        }
    }
}
