package com.arkivanov.essenty.instancekeeper;

import androidx.p504lifecycle.AbstractC2395i;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\b\u001a\u00020\u0004*\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/lifecycle/ViewModelStore;", "viewModelStore", "", "discardRetainedInstances", "Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "a", "(Landroidx/lifecycle/ViewModelStore;Z)Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "Landroidx/lifecycle/ViewModelStoreOwner;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/lifecycle/ViewModelStoreOwner;Z)Lcom/arkivanov/essenty/instancekeeper/InstanceKeeper;", "instance-keeper_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidExtKt {
    /* JADX INFO: renamed from: a */
    public static final InstanceKeeper m55113a(ViewModelStore viewModelStore, boolean z2) {
        Intrinsics.m151744j(viewModelStore, "viewModelStore");
        InstanceKeeperViewModel instanceKeeperViewModel = (InstanceKeeperViewModel) new ViewModelProvider(viewModelStore, new ViewModelProvider.Factory() { // from class: com.arkivanov.essenty.instancekeeper.AndroidExtKt$InstanceKeeper$1
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public ViewModel create(Class modelClass) {
                Intrinsics.m151744j(modelClass, "modelClass");
                return new InstanceKeeperViewModel();
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return AbstractC2395i.m31551b(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return AbstractC2395i.m31552c(this, kClass, creationExtras);
            }
        }, null, 4, null).get(InstanceKeeperViewModel.class);
        if (z2) {
            instanceKeeperViewModel.m55119h();
        }
        return instanceKeeperViewModel.getInstanceKeeperDispatcher();
    }

    /* JADX INFO: renamed from: b */
    public static final InstanceKeeper m55114b(ViewModelStoreOwner viewModelStoreOwner, boolean z2) {
        Intrinsics.m151744j(viewModelStoreOwner, "<this>");
        return m55113a(viewModelStoreOwner.getViewModelStore(), z2);
    }
}
