package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.dagger.internal.DaggerGenerated;
import com.google.android.datatransport.runtime.dagger.internal.Factory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.dagger.internal.QualifierMetadata;
import com.google.android.datatransport.runtime.dagger.internal.ScopeMetadata;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@QualifierMetadata
@ScopeMetadata
@DaggerGenerated
public final class ExecutionModule_ExecutorFactory implements Factory<Executor> {

    /* JADX INFO: loaded from: classes2.dex */
    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final ExecutionModule_ExecutorFactory f73031a = new ExecutionModule_ExecutorFactory();
    }

    /* JADX INFO: renamed from: a */
    public static ExecutionModule_ExecutorFactory m66802a() {
        return InstanceHolder.f73031a;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m66803b() {
        return (Executor) Preconditions.m66861d(ExecutionModule.m66801a());
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return m66803b();
    }
}
