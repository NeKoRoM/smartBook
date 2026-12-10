package com.google.mlkit.p202nl.translate.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.p202nl.translate.TranslateRemoteModel;

/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class zzag implements Continuation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zzam f93567a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TranslateRemoteModel f93568b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ DownloadConditions f93569c;

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return this.f93567a.m87920b(this.f93568b, this.f93569c, task);
    }
}
