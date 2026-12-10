package com.kursx.smartbook.shared.extensions;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.AbstractSavedStateViewModelFactory;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class FragmentExtensionsKt$assistedViewModel$1 implements Function0<ViewModelProvider.Factory> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Fragment f118145b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function1 f118146c;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewModelProvider.Factory invoke() {
        Fragment fragment = this.f118145b;
        Bundle arguments = fragment.getArguments();
        final Function1 function1 = this.f118146c;
        return new AbstractSavedStateViewModelFactory(fragment, arguments) { // from class: com.kursx.smartbook.shared.extensions.FragmentExtensionsKt$assistedViewModel$1.1
            @Override // androidx.p504lifecycle.AbstractSavedStateViewModelFactory
            /* JADX INFO: renamed from: a */
            protected ViewModel mo31282a(String key, Class modelClass, SavedStateHandle handle) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(modelClass, "modelClass");
                Intrinsics.m151744j(handle, "handle");
                Object objInvoke = function1.invoke(handle);
                Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type T of com.kursx.smartbook.shared.extensions.FragmentExtensionsKt.assistedViewModel.<no name provided>.invoke.<no name provided>.create");
                return (ViewModel) objInvoke;
            }
        };
    }
}
