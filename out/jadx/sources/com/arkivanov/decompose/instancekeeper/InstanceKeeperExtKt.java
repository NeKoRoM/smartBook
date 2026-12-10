package com.arkivanov.decompose.instancekeeper;

import com.arkivanov.essenty.instancekeeper.InstanceKeeperDispatcher;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "lifecycle", "a", "(Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;Lcom/arkivanov/essenty/lifecycle/Lifecycle;)Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "decompose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class InstanceKeeperExtKt {
    /* JADX INFO: renamed from: a */
    public static final InstanceKeeperDispatcher m54874a(final InstanceKeeperDispatcher instanceKeeperDispatcher, Lifecycle lifecycle) {
        Intrinsics.m151744j(instanceKeeperDispatcher, "<this>");
        Intrinsics.m151744j(lifecycle, "lifecycle");
        if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
            instanceKeeperDispatcher.destroy();
        } else {
            lifecycle.mo54882b(new Lifecycle.Callbacks() { // from class: com.arkivanov.decompose.instancekeeper.InstanceKeeperExtKt$attachTo$$inlined$doOnDestroy$1
                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onCreate() {
                    Lifecycle.Callbacks.DefaultImpls.m55124a(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onDestroy() {
                    instanceKeeperDispatcher.destroy();
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onPause() {
                    Lifecycle.Callbacks.DefaultImpls.m55126c(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onResume() {
                    Lifecycle.Callbacks.DefaultImpls.m55127d(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onStart() {
                    Lifecycle.Callbacks.DefaultImpls.m55128e(this);
                }

                @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
                public void onStop() {
                    Lifecycle.Callbacks.DefaultImpls.m55129f(this);
                }
            });
        }
        return instanceKeeperDispatcher;
    }
}
