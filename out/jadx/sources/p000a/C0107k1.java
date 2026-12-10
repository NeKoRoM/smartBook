package p000a;

import androidx.p504lifecycle.AbstractC2395i;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import java.util.Map;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: renamed from: a.k1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C0107k1<T> implements ViewModelProvider.Factory {

    /* JADX INFO: renamed from: a */
    public final Map f582a;

    public C0107k1(Map viewModels) {
        Intrinsics.m151744j(viewModels, "viewModels");
        this.f582a = viewModels;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final ViewModel create(Class modelClass) {
        Intrinsics.m151744j(modelClass, "modelClass");
        Provider provider = (Provider) this.f582a.get(modelClass);
        ViewModel viewModel = provider != null ? (ViewModel) provider.get() : null;
        Intrinsics.m151742h(viewModel, "null cannot be cast to non-null type T of spay.sdk.di.viewModel.ViewModelFactory.create");
        return viewModel;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return AbstractC2395i.m31551b(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return AbstractC2395i.m31552c(this, kClass, creationExtras);
    }
}
