package com.kursx.smartbook.shared.extensions;

import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.view.ComponentActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.kursx.smartbook.shared.extensions.ActivityExtensionsKt$assistedViewModel$$inlined$viewModels$default$3 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, m150671d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$4"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class C15624x2d685b98 extends Lambda implements Function0<CreationExtras> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function0 f118111g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ComponentActivity f118112h;

    @Override // kotlin.jvm.functions.Function0
    public final CreationExtras invoke() {
        CreationExtras creationExtras;
        Function0 function0 = this.f118111g;
        return (function0 == null || (creationExtras = (CreationExtras) function0.invoke()) == null) ? this.f118112h.getDefaultViewModelCreationExtras() : creationExtras;
    }
}
