package androidx.p504lifecycle;

import android.os.Bundle;
import androidx.p509savedstate.SavedStateRegistry;
import androidx.p509savedstate.SavedStateRegistryOwner;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Landroidx/lifecycle/LegacySavedStateHandleController;", "", "<init>", "()V", "Landroidx/savedstate/SavedStateRegistry;", "registry", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "", C14170v8.h.f104159W, "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/SavedStateHandleController;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/Lifecycle;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/lifecycle/SavedStateHandleController;", "Landroidx/lifecycle/ViewModel;", "viewModel", "", "a", "(Landroidx/lifecycle/ViewModel;Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/Lifecycle;)V", "c", "(Landroidx/savedstate/SavedStateRegistry;Landroidx/lifecycle/Lifecycle;)V", "OnRecreation", "lifecycle-viewmodel-savedstate_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LegacySavedStateHandleController {

    /* JADX INFO: renamed from: a */
    public static final LegacySavedStateHandleController f38174a = new LegacySavedStateHandleController();

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/lifecycle/LegacySavedStateHandleController$OnRecreation;", "Landroidx/savedstate/SavedStateRegistry$AutoRecreated;", "<init>", "()V", "Landroidx/savedstate/SavedStateRegistryOwner;", "owner", "", "a", "(Landroidx/savedstate/SavedStateRegistryOwner;)V", "lifecycle-viewmodel-savedstate_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class OnRecreation implements SavedStateRegistry.AutoRecreated {
        @Override // androidx.savedstate.SavedStateRegistry.AutoRecreated
        /* JADX INFO: renamed from: a */
        public void mo31326a(SavedStateRegistryOwner owner) {
            Intrinsics.m151744j(owner, "owner");
            if (!(owner instanceof ViewModelStoreOwner)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
            }
            ViewModelStore viewModelStore = ((ViewModelStoreOwner) owner).getViewModelStore();
            SavedStateRegistry savedStateRegistry = owner.getSavedStateRegistry();
            Iterator it = viewModelStore.m31489c().iterator();
            while (it.hasNext()) {
                ViewModel viewModelM31488b = viewModelStore.m31488b((String) it.next());
                Intrinsics.m151741g(viewModelM31488b);
                LegacySavedStateHandleController.m31323a(viewModelM31488b, savedStateRegistry, owner.getLifecycle());
            }
            if (viewModelStore.m31489c().isEmpty()) {
                return;
            }
            savedStateRegistry.m40657i(OnRecreation.class);
        }
    }

    private LegacySavedStateHandleController() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m31323a(ViewModel viewModel, SavedStateRegistry registry, Lifecycle lifecycle) {
        Intrinsics.m151744j(viewModel, "viewModel");
        Intrinsics.m151744j(registry, "registry");
        Intrinsics.m151744j(lifecycle, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) viewModel.m31474e("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.getIsAttached()) {
            return;
        }
        savedStateHandleController.m31440a(registry, lifecycle);
        f38174a.m31325c(registry, lifecycle);
    }

    /* JADX INFO: renamed from: b */
    public static final SavedStateHandleController m31324b(SavedStateRegistry registry, Lifecycle lifecycle, String key, Bundle defaultArgs) {
        Intrinsics.m151744j(registry, "registry");
        Intrinsics.m151744j(lifecycle, "lifecycle");
        Intrinsics.m151741g(key);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(key, SavedStateHandle.INSTANCE.m31437a(registry.m40651b(key), defaultArgs));
        savedStateHandleController.m31440a(registry, lifecycle);
        f38174a.m31325c(registry, lifecycle);
        return savedStateHandleController;
    }

    /* JADX INFO: renamed from: c */
    private final void m31325c(final SavedStateRegistry registry, final Lifecycle lifecycle) {
        Lifecycle.State state = lifecycle.getState();
        if (state == Lifecycle.State.INITIALIZED || state.m31339b(Lifecycle.State.STARTED)) {
            registry.m40657i(OnRecreation.class);
        } else {
            lifecycle.mo31327a(new LifecycleEventObserver() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.p504lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.m151744j(source, "source");
                    Intrinsics.m151744j(event, "event");
                    if (event == Lifecycle.Event.ON_START) {
                        lifecycle.mo31330d(this);
                        registry.m40657i(LegacySavedStateHandleController.OnRecreation.class);
                    }
                }
            });
        }
    }
}
