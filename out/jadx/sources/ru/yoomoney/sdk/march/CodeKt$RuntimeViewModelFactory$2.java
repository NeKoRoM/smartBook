package ru.yoomoney.sdk.march;

import androidx.p504lifecycle.AbstractC2395i;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"ru/yoomoney/sdk/march/CodeKt$RuntimeViewModelFactory$2", "Landroidx/lifecycle/ViewModelProvider$Factory;", "Landroidx/lifecycle/ViewModel;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CodeKt$RuntimeViewModelFactory$2 implements ViewModelProvider.Factory {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f194164a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function1 f194165b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function1 f194166c;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class modelClass) {
        Intrinsics.m151744j(modelClass, "modelClass");
        if (Intrinsics.m151739e(modelClass, RuntimeViewModel.class)) {
            RuntimeViewModel runtimeViewModelM167209e = CodeKt.m167209e(this.f194164a, this.f194165b, this.f194166c, null, null, null, null, null, null, null, null, IronSourceError.ERROR_INIT_ALREADY_FINISHED, null);
            Intrinsics.m151742h(runtimeViewModelM167209e, "null cannot be cast to non-null type T of ru.yoomoney.sdk.march.CodeKt.RuntimeViewModelFactory.<no name provided>.create");
            return runtimeViewModelM167209e;
        }
        throw new IllegalStateException(("Can't create " + modelClass.getName() + ". Only ViewModels of type " + RuntimeViewModel.class.getName() + " can be created").toString());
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
