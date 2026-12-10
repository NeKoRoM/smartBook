package androidx.p507navigation;

import androidx.p504lifecycle.viewmodel.CreationExtras;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m150671d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
public final class NavGraphViewModelLazyKt$navGraphViewModels$3 extends Lambda implements Function0<CreationExtras> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function0 f45853g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Lazy f45854h;

    @Override // kotlin.jvm.functions.Function0
    public final CreationExtras invoke() {
        CreationExtras creationExtras;
        Function0 function0 = this.f45853g;
        return (function0 == null || (creationExtras = (CreationExtras) function0.invoke()) == null) ? NavGraphViewModelLazyKt.m38804f(this.f45854h).getDefaultViewModelCreationExtras() : creationExtras;
    }
}
