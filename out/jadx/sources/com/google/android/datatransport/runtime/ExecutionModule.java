package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.dagger.Module;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
@Module
abstract class ExecutionModule {
    /* JADX INFO: renamed from: a */
    static Executor m66801a() {
        return new SafeLoggingExecutor(Executors.newSingleThreadExecutor());
    }
}
