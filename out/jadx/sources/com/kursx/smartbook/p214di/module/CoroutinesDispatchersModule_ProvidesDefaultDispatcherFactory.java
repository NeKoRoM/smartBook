package com.kursx.smartbook.p214di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class CoroutinesDispatchersModule_ProvidesDefaultDispatcherFactory implements Factory<CoroutineDispatcher> {

    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final CoroutinesDispatchersModule_ProvidesDefaultDispatcherFactory f108384a = new CoroutinesDispatchersModule_ProvidesDefaultDispatcherFactory();
    }

    /* JADX INFO: renamed from: b */
    public static CoroutineDispatcher m101903b() {
        return (CoroutineDispatcher) Preconditions.m143820e(CoroutinesDispatchersModule.f108382a.m101898b());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public CoroutineDispatcher get() {
        return m101903b();
    }
}
