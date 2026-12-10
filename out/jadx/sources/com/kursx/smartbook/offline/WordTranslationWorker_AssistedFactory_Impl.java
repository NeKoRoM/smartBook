package com.kursx.smartbook.offline;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;

/* JADX INFO: loaded from: classes11.dex */
@DaggerGenerated
public final class WordTranslationWorker_AssistedFactory_Impl implements WordTranslationWorker_AssistedFactory {

    /* JADX INFO: renamed from: a */
    private final WordTranslationWorker_Factory f111884a;

    @Override // androidx.hilt.work.WorkerAssistedFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public WordTranslationWorker mo31278a(Context context, WorkerParameters workerParameters) {
        return this.f111884a.m104488a(context, workerParameters);
    }
}
