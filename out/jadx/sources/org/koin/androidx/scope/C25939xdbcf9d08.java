package org.koin.androidx.scope;

import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.view.ComponentActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: org.koin.androidx.scope.LifecycleViewModelScopeDelegate$special$$inlined$viewModels$default$3 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, m150671d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$4"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class C25939xdbcf9d08 extends Lambda implements Function0<CreationExtras> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function0 f187112g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ComponentActivity f187113h;

    @Override // kotlin.jvm.functions.Function0
    public final CreationExtras invoke() {
        CreationExtras creationExtras;
        Function0 function0 = this.f187112g;
        if (function0 != null && (creationExtras = (CreationExtras) function0.invoke()) != null) {
            return creationExtras;
        }
        CreationExtras defaultViewModelCreationExtras = this.f187113h.getDefaultViewModelCreationExtras();
        Intrinsics.m151743i(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
        return defaultViewModelCreationExtras;
    }
}
