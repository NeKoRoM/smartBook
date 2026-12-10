package com.arkivanov.decompose;

import com.arkivanov.essenty.instancekeeper.InstanceKeeper;
import com.arkivanov.essenty.instancekeeper.InstanceKeeperDispatcher;
import com.arkivanov.essenty.lifecycle.LifecycleRegistry;
import com.arkivanov.essenty.statekeeper.StateKeeperDispatcher;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Lcom/arkivanov/decompose/RetainedComponentHolder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;", "", "onDestroy", "()V", "Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "a", "Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "()Lcom/arkivanov/essenty/lifecycle/LifecycleRegistry;", "lifecycle", "Lcom/arkivanov/essenty/statekeeper/StateKeeperDispatcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/essenty/statekeeper/StateKeeperDispatcher;", "()Lcom/arkivanov/essenty/statekeeper/StateKeeperDispatcher;", "stateKeeper", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "c", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "instanceKeeper", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class RetainedComponentHolder<T> implements InstanceKeeper.Instance {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LifecycleRegistry lifecycle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StateKeeperDispatcher stateKeeper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final InstanceKeeperDispatcher instanceKeeper;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final LifecycleRegistry getLifecycle() {
        return this.lifecycle;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final StateKeeperDispatcher getStateKeeper() {
        return this.stateKeeper;
    }

    @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeper.Instance
    public void onDestroy() {
        this.instanceKeeper.destroy();
    }
}
