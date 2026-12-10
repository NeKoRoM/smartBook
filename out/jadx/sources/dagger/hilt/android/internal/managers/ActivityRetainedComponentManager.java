package dagger.hilt.android.internal.managers;

import android.content.Context;
import androidx.p504lifecycle.AbstractC2395i;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.view.ComponentActivity;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.EntryPointAccessors;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.lifecycle.RetainedLifecycleImpl;
import dagger.hilt.internal.GeneratedComponentManager;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes9.dex */
final class ActivityRetainedComponentManager implements GeneratedComponentManager<ActivityRetainedComponent> {

    /* JADX INFO: renamed from: b */
    private final ViewModelStoreOwner f162347b;

    /* JADX INFO: renamed from: c */
    private final Context f162348c;

    /* JADX INFO: renamed from: d */
    private volatile ActivityRetainedComponent f162349d;

    /* JADX INFO: renamed from: f */
    private final Object f162350f = new Object();

    /* JADX INFO: loaded from: classes5.dex */
    @EntryPoint
    @InstallIn
    public interface ActivityRetainedComponentBuilderEntryPoint {
        /* JADX INFO: renamed from: i */
        ActivityRetainedComponentBuilder mo99891i();
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class ActivityRetainedComponentViewModel extends ViewModel {

        /* JADX INFO: renamed from: c */
        private final ActivityRetainedComponent f162353c;

        /* JADX INFO: renamed from: d */
        private final SavedStateHandleHolder f162354d;

        ActivityRetainedComponentViewModel(ActivityRetainedComponent activityRetainedComponent, SavedStateHandleHolder savedStateHandleHolder) {
            this.f162353c = activityRetainedComponent;
            this.f162354d = savedStateHandleHolder;
        }

        @Override // androidx.p504lifecycle.ViewModel
        /* JADX INFO: renamed from: f */
        protected void mo31059f() {
            super.mo31059f();
            ((RetainedLifecycleImpl) ((ActivityRetainedLifecycleEntryPoint) EntryPoints.m143727a(this.f162353c, ActivityRetainedLifecycleEntryPoint.class)).mo99563b()).m143742a();
        }

        /* JADX INFO: renamed from: g */
        ActivityRetainedComponent m143749g() {
            return this.f162353c;
        }

        /* JADX INFO: renamed from: h */
        SavedStateHandleHolder m143750h() {
            return this.f162354d;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @EntryPoint
    @InstallIn
    public interface ActivityRetainedLifecycleEntryPoint {
        /* JADX INFO: renamed from: b */
        ActivityRetainedLifecycle mo99563b();
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Module
    @InstallIn
    static abstract class LifecycleModule {
        /* JADX INFO: renamed from: a */
        static ActivityRetainedLifecycle m143751a() {
            return new RetainedLifecycleImpl();
        }
    }

    ActivityRetainedComponentManager(ComponentActivity componentActivity) {
        this.f162347b = componentActivity;
        this.f162348c = componentActivity;
    }

    /* JADX INFO: renamed from: a */
    private ActivityRetainedComponent m143745a() {
        return ((ActivityRetainedComponentViewModel) m143746d(this.f162347b, this.f162348c).get(ActivityRetainedComponentViewModel.class)).m143749g();
    }

    /* JADX INFO: renamed from: d */
    private ViewModelProvider m143746d(ViewModelStoreOwner viewModelStoreOwner, final Context context) {
        return new ViewModelProvider(viewModelStoreOwner, new ViewModelProvider.Factory() { // from class: dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.1
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* synthetic */ ViewModel create(Class cls) {
                return AbstractC2395i.m31550a(this, cls);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public ViewModel create(Class cls, CreationExtras creationExtras) {
                SavedStateHandleHolder savedStateHandleHolder = new SavedStateHandleHolder(creationExtras);
                return new ActivityRetainedComponentViewModel(((ActivityRetainedComponentBuilderEntryPoint) EntryPointAccessors.m143729a(context, ActivityRetainedComponentBuilderEntryPoint.class)).mo99891i().mo99558a(savedStateHandleHolder).build(), savedStateHandleHolder);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return AbstractC2395i.m31552c(this, kClass, creationExtras);
            }
        });
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ActivityRetainedComponent mo99920C() {
        if (this.f162349d == null) {
            synchronized (this.f162350f) {
                try {
                    if (this.f162349d == null) {
                        this.f162349d = m143745a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f162349d;
    }

    /* JADX INFO: renamed from: c */
    public SavedStateHandleHolder m143748c() {
        return ((ActivityRetainedComponentViewModel) m143746d(this.f162347b, this.f162348c).get(ActivityRetainedComponentViewModel.class)).m143750h();
    }
}
