package dagger.hilt.android.internal.managers;

import androidx.p504lifecycle.SavedStateHandle;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class SavedStateHandleModule_ProvideSavedStateHandleFactory implements Factory<SavedStateHandle> {

    /* JADX INFO: renamed from: a */
    private final Provider f162365a;

    /* JADX INFO: renamed from: b */
    public static SavedStateHandle m143764b(SavedStateHandleHolder savedStateHandleHolder) {
        return (SavedStateHandle) Preconditions.m143820e(SavedStateHandleModule.m143763a(savedStateHandleHolder));
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public SavedStateHandle get() {
        return m143764b((SavedStateHandleHolder) this.f162365a.get());
    }
}
