package com.kursx.smartbook.offline;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;

/* JADX INFO: loaded from: classes6.dex */
@DaggerGenerated
public final class TextTranslationWorker_AssistedFactory_Impl implements TextTranslationWorker_AssistedFactory {

    /* JADX INFO: renamed from: a */
    private final TextTranslationWorker_Factory f111819a;

    @Override // androidx.hilt.work.WorkerAssistedFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TextTranslationWorker mo31278a(Context context, WorkerParameters workerParameters) {
        return this.f111819a.m104444a(context, workerParameters);
    }
}
