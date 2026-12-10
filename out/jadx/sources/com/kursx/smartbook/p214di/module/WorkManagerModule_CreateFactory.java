package com.kursx.smartbook.p214di.module;

import android.content.Context;
import androidx.work.WorkManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class WorkManagerModule_CreateFactory implements Factory<WorkManager> {

    /* JADX INFO: renamed from: a */
    private final Provider f108446a;

    /* JADX INFO: renamed from: b */
    public static WorkManager m102031b(Context context) {
        return (WorkManager) Preconditions.m143820e(WorkManagerModule.f108445a.create(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public WorkManager get() {
        return m102031b((Context) this.f108446a.get());
    }
}
