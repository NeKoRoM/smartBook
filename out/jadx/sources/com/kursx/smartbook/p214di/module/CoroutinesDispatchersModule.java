package com.kursx.smartbook.p214di.module;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.Module;
import dagger.hilt.InstallIn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/di/module/CoroutinesDispatchersModule;", "", "<init>", "()V", "Lkotlinx/coroutines/CoroutineDispatcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlinx/coroutines/CoroutineDispatcher;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "defaultDispatcher", "Lkotlinx/coroutines/CoroutineScope;", "a", "(Lkotlinx/coroutines/CoroutineDispatcher;)Lkotlinx/coroutines/CoroutineScope;", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Module
@InstallIn
public final class CoroutinesDispatchersModule {

    /* JADX INFO: renamed from: a */
    public static final CoroutinesDispatchersModule f108382a = new CoroutinesDispatchersModule();

    private CoroutinesDispatchersModule() {
    }

    /* JADX INFO: renamed from: a */
    public final CoroutineScope m101897a(CoroutineDispatcher defaultDispatcher) {
        Intrinsics.m151744j(defaultDispatcher, "defaultDispatcher");
        return CoroutineScopeKt.m158407a(SupervisorKt.m158647b(null, 1, null).plus(defaultDispatcher));
    }

    /* JADX INFO: renamed from: b */
    public final CoroutineDispatcher m101898b() {
        return Dispatchers.m158453a();
    }

    /* JADX INFO: renamed from: c */
    public final CoroutineDispatcher m101899c() {
        return Dispatchers.m158454b();
    }

    /* JADX INFO: renamed from: d */
    public final CoroutineDispatcher m101900d() {
        return Dispatchers.m158455c();
    }
}
