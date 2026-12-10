package com.kursx.smartbook.shared.extensions;

import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.ViewModelStore;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.kursx.smartbook.shared.extensions.FragmentExtensionsKt$assistedViewModel$$inlined$viewModels$default$3 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, m150671d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$6"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class C15628x41748b59 extends Lambda implements Function0<ViewModelStore> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Lazy f118140g;

    @Override // kotlin.jvm.functions.Function0
    public final ViewModelStore invoke() {
        return FragmentViewModelLazyKt.m31184e(this.f118140g).getViewModelStore();
    }
}
