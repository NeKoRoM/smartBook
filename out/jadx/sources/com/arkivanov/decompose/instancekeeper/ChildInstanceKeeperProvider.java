package com.arkivanov.decompose.instancekeeper;

import com.arkivanov.essenty.instancekeeper.InstanceKeeper;
import com.arkivanov.essenty.instancekeeper.InstanceKeeperDispatcher;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/arkivanov/decompose/instancekeeper/ChildInstanceKeeperProvider;", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper$Instance;", "", "onDestroy", "()V", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "a", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "getInstanceKeeperRegistry", "()Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "instanceKeeperRegistry", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class ChildInstanceKeeperProvider implements InstanceKeeper.Instance {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final InstanceKeeperDispatcher instanceKeeperRegistry;

    @Override // com.arkivanov.essenty.instancekeeper.InstanceKeeper.Instance
    public void onDestroy() {
        this.instanceKeeperRegistry.destroy();
    }
}
