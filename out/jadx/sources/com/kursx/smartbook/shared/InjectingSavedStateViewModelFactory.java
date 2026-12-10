package com.kursx.smartbook.shared;

import android.os.Bundle;
import androidx.p504lifecycle.AbstractSavedStateViewModelFactory;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p504lifecycle.ViewModel;
import androidx.p509savedstate.SavedStateRegistryOwner;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.Reusable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Reusable
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B[\b\u0007\u0012'\u0010\u0007\u001a#\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0011\u0012\u000f\u0012\u0006\b\u0001\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u0002\u0012'\u0010\t\u001a#\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0011\u0012\u000f\u0012\u0006\b\u0001\u0012\u00020\u00040\b¢\u0006\u0002\b\u00060\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R5\u0010\u0007\u001a#\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0011\u0012\u000f\u0012\u0006\b\u0001\u0012\u00020\u00040\u0005¢\u0006\u0002\b\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R5\u0010\t\u001a#\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0011\u0012\u000f\u0012\u0006\b\u0001\u0012\u00020\u00040\b¢\u0006\u0002\b\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/shared/InjectingSavedStateViewModelFactory;", "", "", "Ljava/lang/Class;", "Landroidx/lifecycle/ViewModel;", "Lcom/kursx/smartbook/shared/AssistedSavedStateViewModelFactory;", "Lkotlin/jvm/JvmSuppressWildcards;", "assistedFactories", "Lcom/kursx/smartbook/shared/ViewModelFactory;", "factories", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "Landroidx/savedstate/SavedStateRegistryOwner;", "owner", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/AbstractSavedStateViewModelFactory;", "c", "(Landroidx/savedstate/SavedStateRegistryOwner;Landroid/os/Bundle;)Landroidx/lifecycle/AbstractSavedStateViewModelFactory;", "a", "Ljava/util/Map;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class InjectingSavedStateViewModelFactory {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Map assistedFactories;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map factories;

    public InjectingSavedStateViewModelFactory(Map assistedFactories, Map factories) {
        Intrinsics.m151744j(assistedFactories, "assistedFactories");
        Intrinsics.m151744j(factories, "factories");
        this.assistedFactories = assistedFactories;
        this.factories = factories;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractSavedStateViewModelFactory m108307c(final SavedStateRegistryOwner owner, final Bundle defaultArgs) {
        Intrinsics.m151744j(owner, "owner");
        return new AbstractSavedStateViewModelFactory(owner, defaultArgs) { // from class: com.kursx.smartbook.shared.InjectingSavedStateViewModelFactory$create$1
            @Override // androidx.p504lifecycle.AbstractSavedStateViewModelFactory
            /* JADX INFO: renamed from: a */
            protected ViewModel mo31282a(String key, Class modelClass, SavedStateHandle handle) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(modelClass, "modelClass");
                Intrinsics.m151744j(handle, "handle");
                ViewModelFactory viewModelFactory = (ViewModelFactory) this.factories.get(modelClass);
                if (viewModelFactory != null) {
                    ViewModel viewModelMo99542a = viewModelFactory.mo99542a();
                    Intrinsics.m151742h(viewModelMo99542a, "null cannot be cast to non-null type T of com.kursx.smartbook.shared.InjectingSavedStateViewModelFactory.create.<no name provided>.create");
                    return viewModelMo99542a;
                }
                AssistedSavedStateViewModelFactory assistedSavedStateViewModelFactory = (AssistedSavedStateViewModelFactory) this.assistedFactories.get(modelClass);
                if (assistedSavedStateViewModelFactory != null) {
                    ViewModel viewModelMo99540a = assistedSavedStateViewModelFactory.mo99540a(handle);
                    Intrinsics.m151742h(viewModelMo99540a, "null cannot be cast to non-null type T of com.kursx.smartbook.shared.InjectingSavedStateViewModelFactory.create.<no name provided>.create");
                    return viewModelMo99540a;
                }
                throw new IllegalArgumentException("Unknown model class " + modelClass);
            }
        };
    }
}
