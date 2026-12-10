package com.kursx.smartbook.p214di.module;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ActivityModule_ProvidesCoroutineScopeFactory implements Factory<CoroutineScope> {

    /* JADX INFO: renamed from: a */
    private final Provider f108369a;

    /* JADX INFO: renamed from: b */
    public static CoroutineScope m101866b(Context context) {
        return (CoroutineScope) Preconditions.m143820e(ActivityModule.f108364a.m101861c(context));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public CoroutineScope get() {
        return m101866b((Context) this.f108369a.get());
    }
}
