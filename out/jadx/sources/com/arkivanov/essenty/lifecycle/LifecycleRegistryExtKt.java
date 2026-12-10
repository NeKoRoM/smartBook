package com.arkivanov.essenty.lifecycle;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0011\u0010\b\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003¨\u0006\t"}, m150671d2 = {"Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "", "a", "(Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;)V", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "lifecycle_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class LifecycleRegistryExtKt {
    /* JADX INFO: renamed from: a */
    public static final void m55133a(LifecycleRegistry lifecycleRegistry) {
        Intrinsics.m151744j(lifecycleRegistry, "<this>");
        if (lifecycleRegistry.getState() == Lifecycle.State.INITIALIZED) {
            lifecycleRegistry.onCreate();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m55134b(LifecycleRegistry lifecycleRegistry) {
        Intrinsics.m151744j(lifecycleRegistry, "<this>");
        m55138f(lifecycleRegistry);
        if (lifecycleRegistry.getState() == Lifecycle.State.CREATED) {
            lifecycleRegistry.onDestroy();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m55135c(LifecycleRegistry lifecycleRegistry) {
        Intrinsics.m151744j(lifecycleRegistry, "<this>");
        if (lifecycleRegistry.getState() == Lifecycle.State.RESUMED) {
            lifecycleRegistry.onPause();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m55136d(LifecycleRegistry lifecycleRegistry) {
        Intrinsics.m151744j(lifecycleRegistry, "<this>");
        m55137e(lifecycleRegistry);
        if (lifecycleRegistry.getState() == Lifecycle.State.STARTED) {
            lifecycleRegistry.onResume();
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m55137e(LifecycleRegistry lifecycleRegistry) {
        Intrinsics.m151744j(lifecycleRegistry, "<this>");
        m55133a(lifecycleRegistry);
        if (lifecycleRegistry.getState() == Lifecycle.State.CREATED) {
            lifecycleRegistry.onStart();
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m55138f(LifecycleRegistry lifecycleRegistry) {
        Intrinsics.m151744j(lifecycleRegistry, "<this>");
        m55135c(lifecycleRegistry);
        if (lifecycleRegistry.getState() == Lifecycle.State.STARTED) {
            lifecycleRegistry.onStop();
        }
    }
}
