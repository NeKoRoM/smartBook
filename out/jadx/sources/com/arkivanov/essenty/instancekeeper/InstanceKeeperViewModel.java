package com.arkivanov.essenty.instancekeeper;

import androidx.p504lifecycle.ViewModel;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003R$\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "f", "h", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "<set-?>", "c", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "g", "()Lcom/arkivanov/essenty/instancekeeper/InstanceKeeperDispatcher;", "instanceKeeperDispatcher", "instance-keeper_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class InstanceKeeperViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private InstanceKeeperDispatcher instanceKeeperDispatcher = InstanceKeeperDispatcherKt.m55117a();

    @Override // androidx.p504lifecycle.ViewModel
    /* JADX INFO: renamed from: f */
    protected void mo31059f() {
        this.instanceKeeperDispatcher.destroy();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final InstanceKeeperDispatcher getInstanceKeeperDispatcher() {
        return this.instanceKeeperDispatcher;
    }

    /* JADX INFO: renamed from: h */
    public final void m55119h() {
        this.instanceKeeperDispatcher.destroy();
        this.instanceKeeperDispatcher = InstanceKeeperDispatcherKt.m55117a();
    }
}
