package com.arkivanov.decompose.instancekeeper;

import com.arkivanov.essenty.instancekeeper.InstanceKeeper;
import com.arkivanov.essenty.lifecycle.Lifecycle;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, m150671d2 = {"com/arkivanov/essenty/lifecycle/LifecycleExtKt$doOnDestroy$1", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "onDestroy", "", "lifecycle_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChildInstanceKeeperKt$child$$inlined$doOnDestroy$1 implements Lifecycle.Callbacks {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ InstanceKeeper f61496a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ String f61497b;

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onCreate() {
        Lifecycle.Callbacks.DefaultImpls.m55124a(this);
    }

    @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
    public void onDestroy() {
        InstanceKeeper.Instance instanceRemove = this.f61496a.remove(this.f61497b);
        if (instanceRemove != null) {
            instanceRemove.onDestroy();
        }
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
}
