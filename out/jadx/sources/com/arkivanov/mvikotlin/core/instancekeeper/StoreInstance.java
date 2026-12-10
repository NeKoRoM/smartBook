package com.arkivanov.mvikotlin.core.instancekeeper;

import com.arkivanov.essenty.instancekeeper.InstanceKeeper;
import com.arkivanov.mvikotlin.core.store.Store;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0016\b\u0000\u0010\u0002 \u0001*\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/core/instancekeeper/StoreInstance;", "Lcom/arkivanov/mvikotlin/core/store/Store;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;", "store", "<init>", "(Lcom/arkivanov/mvikotlin/core/store/Store;)V", "", "onDestroy", "()V", "a", "Lcom/arkivanov/mvikotlin/core/store/Store;", "()Lcom/arkivanov/mvikotlin/core/store/Store;", "mvikotlin_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class StoreInstance<T extends Store<?, ?, ?>> implements InstanceKeeper.Instance {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Store store;

    public StoreInstance(Store store) {
        Intrinsics.m151744j(store, "store");
        this.store = store;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Store getStore() {
        return this.store;
    }

    @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeper.Instance
    public void onDestroy() {
        this.store.dispose();
    }
}
