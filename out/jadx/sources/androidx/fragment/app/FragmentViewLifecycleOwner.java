package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.p504lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleRegistry;
import androidx.p504lifecycle.SavedStateHandleSupport;
import androidx.p504lifecycle.SavedStateViewModelFactory;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.ViewModelStoreOwner;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p504lifecycle.viewmodel.MutableCreationExtras;
import androidx.p509savedstate.SavedStateRegistry;
import androidx.p509savedstate.SavedStateRegistryController;
import androidx.p509savedstate.SavedStateRegistryOwner;

/* JADX INFO: loaded from: classes3.dex */
class FragmentViewLifecycleOwner implements HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, ViewModelStoreOwner {

    /* JADX INFO: renamed from: b */
    private final Fragment f37911b;

    /* JADX INFO: renamed from: c */
    private final ViewModelStore f37912c;

    /* JADX INFO: renamed from: d */
    private final Runnable f37913d;

    /* JADX INFO: renamed from: f */
    private ViewModelProvider.Factory f37914f;

    /* JADX INFO: renamed from: g */
    private LifecycleRegistry f37915g = null;

    /* JADX INFO: renamed from: h */
    private SavedStateRegistryController f37916h = null;

    FragmentViewLifecycleOwner(Fragment fragment, ViewModelStore viewModelStore, Runnable runnable) {
        this.f37911b = fragment;
        this.f37912c = viewModelStore;
        this.f37913d = runnable;
    }

    /* JADX INFO: renamed from: a */
    void m31174a(Lifecycle.Event event) {
        this.f37915g.m31360i(event);
    }

    /* JADX INFO: renamed from: b */
    void m31175b() {
        if (this.f37915g == null) {
            this.f37915g = new LifecycleRegistry(this);
            SavedStateRegistryController savedStateRegistryControllerM40659a = SavedStateRegistryController.m40659a(this);
            this.f37916h = savedStateRegistryControllerM40659a;
            savedStateRegistryControllerM40659a.m40661c();
            this.f37913d.run();
        }
    }

    /* JADX INFO: renamed from: c */
    boolean m31176c() {
        return this.f37915g != null;
    }

    /* JADX INFO: renamed from: d */
    void m31177d(Bundle bundle) {
        this.f37916h.m40662d(bundle);
    }

    /* JADX INFO: renamed from: e */
    void m31178e(Bundle bundle) {
        this.f37916h.m40663e(bundle);
    }

    /* JADX INFO: renamed from: f */
    void m31179f(Lifecycle.State state) {
        this.f37915g.m31361n(state);
    }

    @Override // androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public CreationExtras getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f37911b.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras();
        if (application != null) {
            mutableCreationExtras.m31557c(ViewModelProvider.AndroidViewModelFactory.f38378g, application);
        }
        mutableCreationExtras.m31557c(SavedStateHandleSupport.f38326a, this.f37911b);
        mutableCreationExtras.m31557c(SavedStateHandleSupport.f38327b, this);
        if (this.f37911b.getArguments() != null) {
            mutableCreationExtras.m31557c(SavedStateHandleSupport.f38328c, this.f37911b.getArguments());
        }
        return mutableCreationExtras;
    }

    @Override // androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        Application application;
        ViewModelProvider.Factory defaultViewModelProviderFactory = this.f37911b.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f37911b.mDefaultFactory)) {
            this.f37914f = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f37914f == null) {
            Context applicationContext = this.f37911b.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            Fragment fragment = this.f37911b;
            this.f37914f = new SavedStateViewModelFactory(application, fragment, fragment.getArguments());
        }
        return this.f37914f;
    }

    @Override // androidx.p504lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        m31175b();
        return this.f37915g;
    }

    @Override // androidx.p509savedstate.SavedStateRegistryOwner
    public SavedStateRegistry getSavedStateRegistry() {
        m31175b();
        return this.f37916h.getSavedStateRegistry();
    }

    @Override // androidx.p504lifecycle.ViewModelStoreOwner
    public ViewModelStore getViewModelStore() {
        m31175b();
        return this.f37912c;
    }
}
