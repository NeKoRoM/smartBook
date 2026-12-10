package dagger.hilt.android.internal.builders;

import dagger.hilt.DefineComponent;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;

/* JADX INFO: loaded from: classes2.dex */
@DefineComponent.Builder
public interface ActivityRetainedComponentBuilder {
    /* JADX INFO: renamed from: a */
    ActivityRetainedComponentBuilder mo99558a(SavedStateHandleHolder savedStateHandleHolder);

    ActivityRetainedComponent build();
}
