package dagger.hilt.android.internal.lifecycle;

import androidx.p504lifecycle.AbstractC2395i;
import androidx.p504lifecycle.SavedStateHandleSupport;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import java.io.Closeable;
import java.util.Map;
import javax.inject.Provider;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes2.dex */
public final class HiltViewModelFactory implements ViewModelProvider.Factory {

    /* JADX INFO: renamed from: d */
    public static final CreationExtras.Key f162334d = new CreationExtras.Key<Function1<Object, ViewModel>>() { // from class: dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.1
    };

    /* JADX INFO: renamed from: a */
    private final Map f162335a;

    /* JADX INFO: renamed from: b */
    private final ViewModelProvider.Factory f162336b;

    /* JADX INFO: renamed from: c */
    private final ViewModelProvider.Factory f162337c;

    /* JADX INFO: loaded from: classes.dex */
    @EntryPoint
    @InstallIn
    interface ActivityCreatorEntryPoint {
    }

    /* JADX INFO: loaded from: classes.dex */
    @EntryPoint
    @InstallIn
    public interface ViewModelFactoriesEntryPoint {
        /* JADX INFO: renamed from: a */
        Map mo99907a();

        /* JADX INFO: renamed from: b */
        Map mo99908b();
    }

    @Module
    @InstallIn
    interface ViewModelModule {
    }

    public HiltViewModelFactory(Map map, ViewModelProvider.Factory factory, final ViewModelComponentBuilder viewModelComponentBuilder) {
        this.f162335a = map;
        this.f162336b = factory;
        this.f162337c = new ViewModelProvider.Factory() { // from class: dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.2
            /* JADX INFO: renamed from: a */
            private ViewModel m143741a(ViewModelComponent viewModelComponent, Class cls, CreationExtras creationExtras) {
                Provider provider = (Provider) ((ViewModelFactoriesEntryPoint) EntryPoints.m143727a(viewModelComponent, ViewModelFactoriesEntryPoint.class)).mo99907a().get(cls);
                Function1 function1 = (Function1) creationExtras.mo31553a(HiltViewModelFactory.f162334d);
                Object obj = ((ViewModelFactoriesEntryPoint) EntryPoints.m143727a(viewModelComponent, ViewModelFactoriesEntryPoint.class)).mo99908b().get(cls);
                if (obj == null) {
                    if (function1 != null) {
                        throw new IllegalStateException("Found creation callback but class " + cls.getName() + " does not have an assisted factory specified in @HiltViewModel.");
                    }
                    if (provider != null) {
                        return (ViewModel) provider.get();
                    }
                    throw new IllegalStateException("Expected the @HiltViewModel-annotated class " + cls.getName() + " to be available in the multi-binding of @HiltViewModelMap but none was found.");
                }
                if (provider != null) {
                    throw new AssertionError("Found the @HiltViewModel-annotated class " + cls.getName() + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
                }
                if (function1 != null) {
                    return (ViewModel) function1.invoke(obj);
                }
                throw new IllegalStateException("Found @HiltViewModel-annotated class " + cls.getName() + " using @AssistedInject but no creation callback was provided in CreationExtras.");
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* synthetic */ ViewModel create(Class cls) {
                return AbstractC2395i.m31550a(this, cls);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public ViewModel create(Class cls, CreationExtras creationExtras) {
                final RetainedLifecycleImpl retainedLifecycleImpl = new RetainedLifecycleImpl();
                ViewModel viewModelM143741a = m143741a(viewModelComponentBuilder.mo99898a(SavedStateHandleSupport.m31443a(creationExtras)).mo99899b(retainedLifecycleImpl).build(), cls, creationExtras);
                viewModelM143741a.m31471b(new Closeable() { // from class: dagger.hilt.android.internal.lifecycle.a
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        retainedLifecycleImpl.m143742a();
                    }
                });
                return viewModelM143741a;
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return AbstractC2395i.m31552c(this, kClass, creationExtras);
            }
        };
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        return this.f162335a.containsKey(cls) ? this.f162337c.create(cls) : this.f162336b.create(cls);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls, CreationExtras creationExtras) {
        return this.f162335a.containsKey(cls) ? this.f162337c.create(cls, creationExtras) : this.f162336b.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return AbstractC2395i.m31552c(this, kClass, creationExtras);
    }
}
