package com.kursx.smartbook.shared.extensions;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.AbstractSavedStateViewModelFactory;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 176)
public final class ActivityExtensionsKt$assistedViewModel$1 implements Function0<ViewModelProvider.Factory> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ FragmentActivity f118113b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function1 f118114c;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ViewModelProvider.Factory invoke() {
        FragmentActivity fragmentActivity = this.f118113b;
        Bundle extras = fragmentActivity.getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        FragmentActivity fragmentActivity2 = this.f118113b;
        extras.putString("ACTION", fragmentActivity2.getIntent().getAction());
        extras.putString("data", fragmentActivity2.getIntent().getDataString());
        final Function1 function1 = this.f118114c;
        return new AbstractSavedStateViewModelFactory(fragmentActivity, extras) { // from class: com.kursx.smartbook.shared.extensions.ActivityExtensionsKt$assistedViewModel$1.1
            @Override // androidx.p504lifecycle.AbstractSavedStateViewModelFactory
            /* JADX INFO: renamed from: a */
            protected ViewModel mo31282a(String key, Class modelClass, SavedStateHandle handle) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(modelClass, "modelClass");
                Intrinsics.m151744j(handle, "handle");
                Object objInvoke = function1.invoke(handle);
                Intrinsics.m151742h(objInvoke, "null cannot be cast to non-null type T of com.kursx.smartbook.shared.extensions.ActivityExtensionsKt.assistedViewModel.<no name provided>.invoke.<no name provided>.create");
                return (ViewModel) objInvoke;
            }
        };
    }
}
