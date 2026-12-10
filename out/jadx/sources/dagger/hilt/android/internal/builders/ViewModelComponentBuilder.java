package dagger.hilt.android.internal.builders;

import androidx.p504lifecycle.SavedStateHandle;
import dagger.hilt.DefineComponent;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.components.ViewModelComponent;

/* JADX INFO: loaded from: classes12.dex */
@DefineComponent.Builder
public interface ViewModelComponentBuilder {
    /* JADX INFO: renamed from: a */
    ViewModelComponentBuilder mo99898a(SavedStateHandle savedStateHandle);

    /* JADX INFO: renamed from: b */
    ViewModelComponentBuilder mo99899b(ViewModelLifecycle viewModelLifecycle);

    ViewModelComponent build();
}
