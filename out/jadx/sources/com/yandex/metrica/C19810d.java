package com.yandex.metrica;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import com.yandex.metrica.impl.p356ob.InterfaceC20200O6;

/* JADX INFO: renamed from: com.yandex.metrica.d */
/* JADX INFO: loaded from: classes9.dex */
class C19810d implements InterfaceC20200O6 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ JobParameters f144695a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ JobWorkItem f144696b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ ConfigurationJobService f144697c;

    C19810d(ConfigurationJobService configurationJobService, JobParameters jobParameters, JobWorkItem jobWorkItem) {
        this.f144697c = configurationJobService;
        this.f144695a = jobParameters;
        this.f144696b = jobWorkItem;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20200O6
    /* JADX INFO: renamed from: a */
    public void mo129977a() {
        try {
            this.f144695a.completeWork(this.f144696b);
            ConfigurationJobService.m129821b(this.f144697c, this.f144695a);
        } catch (Throwable unused) {
        }
    }
}
