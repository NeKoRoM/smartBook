package com.kursx.smartbook.shared.extensions;

import androidx.p504lifecycle.ViewModelProvider;
import androidx.view.ComponentActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.kursx.smartbook.shared.extensions.ActivityExtensionsKt$assistedViewModel$$inlined$viewModels$default$1 */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, m150671d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class C15622x2d685b96 extends Lambda implements Function0<ViewModelProvider.Factory> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ ComponentActivity f118109g;

    @Override // kotlin.jvm.functions.Function0
    public final ViewModelProvider.Factory invoke() {
        return this.f118109g.getDefaultViewModelProviderFactory();
    }
}
