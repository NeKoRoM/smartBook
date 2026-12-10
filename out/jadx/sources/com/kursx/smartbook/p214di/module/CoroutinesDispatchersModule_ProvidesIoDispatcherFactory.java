package com.kursx.smartbook.p214di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class CoroutinesDispatchersModule_ProvidesIoDispatcherFactory implements Factory<CoroutineDispatcher> {

    /* JADX INFO: loaded from: classes14.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final CoroutinesDispatchersModule_ProvidesIoDispatcherFactory f108385a = new CoroutinesDispatchersModule_ProvidesIoDispatcherFactory();
    }

    /* JADX INFO: renamed from: b */
    public static CoroutineDispatcher m101905b() {
        return (CoroutineDispatcher) Preconditions.m143820e(CoroutinesDispatchersModule.f108382a.m101899c());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public CoroutineDispatcher get() {
        return m101905b();
    }
}
