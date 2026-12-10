package com.arkivanov.essenty.lifecycle;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0015\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "a", "()Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;", "initialState", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/essenty/lifecycle/Lifecycle$State;)Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "lifecycle_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class LifecycleRegistryKt {
    /* JADX INFO: renamed from: a */
    public static final LifecycleRegistry m55140a() {
        return m55141b(Lifecycle.State.INITIALIZED);
    }

    /* JADX INFO: renamed from: b */
    public static final LifecycleRegistry m55141b(Lifecycle.State initialState) {
        Intrinsics.m151744j(initialState, "initialState");
        return new LifecycleRegistryImpl(initialState);
    }
}
