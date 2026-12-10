package com.google.mlkit.p202nl.translate.internal;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.p202nl.translate.TranslateRemoteModel;

/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class zzah implements Continuation {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zzam f93570a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TranslateRemoteModel f93571b;

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return this.f93570a.m87921c(this.f93571b, task);
    }
}
