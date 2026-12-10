package com.kursx.smartbook.p214di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class CoroutinesDispatchersModule_ProvidesCoroutineScopeFactory implements Factory<CoroutineScope> {

    /* JADX INFO: renamed from: a */
    private final Provider f108383a;

    /* JADX INFO: renamed from: b */
    public static CoroutineScope m101901b(CoroutineDispatcher coroutineDispatcher) {
        return (CoroutineScope) Preconditions.m143820e(CoroutinesDispatchersModule.f108382a.m101897a(coroutineDispatcher));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public CoroutineScope get() {
        return m101901b((CoroutineDispatcher) this.f108383a.get());
    }
}
