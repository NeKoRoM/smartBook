package dagger.hilt.android.internal.managers;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.Contexts;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.internal.GeneratedComponentManager;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: loaded from: classes13.dex */
public final class ViewComponentManager implements GeneratedComponentManager<Object> {

    /* JADX INFO: renamed from: b */
    private volatile Object f162368b;

    /* JADX INFO: renamed from: c */
    private final Object f162369c;

    /* JADX INFO: renamed from: d */
    private final boolean f162370d;

    /* JADX INFO: renamed from: f */
    private final View f162371f;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class FragmentContextWrapper extends ContextWrapper {

        /* JADX INFO: renamed from: a */
        private Fragment f162372a;

        /* JADX INFO: renamed from: b */
        private LayoutInflater f162373b;

        /* JADX INFO: renamed from: c */
        private LayoutInflater f162374c;

        /* JADX INFO: renamed from: d */
        private final LifecycleEventObserver f162375d;

        FragmentContextWrapper(Context context, Fragment fragment) {
            super((Context) Preconditions.m143786a(context));
            LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: dagger.hilt.android.internal.managers.ViewComponentManager.FragmentContextWrapper.1
                @Override // androidx.p504lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        FragmentContextWrapper.this.f162372a = null;
                        FragmentContextWrapper.this.f162373b = null;
                        FragmentContextWrapper.this.f162374c = null;
                    }
                }
            };
            this.f162375d = lifecycleEventObserver;
            this.f162373b = null;
            Fragment fragment2 = (Fragment) Preconditions.m143786a(fragment);
            this.f162372a = fragment2;
            fragment2.getLifecycle().mo31327a(lifecycleEventObserver);
        }

        FragmentContextWrapper(LayoutInflater layoutInflater, Fragment fragment) {
            super((Context) Preconditions.m143786a(((LayoutInflater) Preconditions.m143786a(layoutInflater)).getContext()));
            LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: dagger.hilt.android.internal.managers.ViewComponentManager.FragmentContextWrapper.1
                @Override // androidx.p504lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        FragmentContextWrapper.this.f162372a = null;
                        FragmentContextWrapper.this.f162373b = null;
                        FragmentContextWrapper.this.f162374c = null;
                    }
                }
            };
            this.f162375d = lifecycleEventObserver;
            this.f162373b = layoutInflater;
            Fragment fragment2 = (Fragment) Preconditions.m143786a(fragment);
            this.f162372a = fragment2;
            fragment2.getLifecycle().mo31327a(lifecycleEventObserver);
        }

        /* JADX INFO: renamed from: d */
        Fragment m143774d() {
            Preconditions.m143787b(this.f162372a, "The fragment has already been destroyed.");
            return this.f162372a;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            if (!"layout_inflater".equals(str)) {
                return getBaseContext().getSystemService(str);
            }
            if (this.f162374c == null) {
                if (this.f162373b == null) {
                    this.f162373b = (LayoutInflater) getBaseContext().getSystemService("layout_inflater");
                }
                this.f162374c = this.f162373b.cloneInContext(this);
            }
            return this.f162374c;
        }
    }

    @EntryPoint
    @InstallIn
    public interface ViewComponentBuilderEntryPoint {
        /* JADX INFO: renamed from: c */
        ViewComponentBuilder mo99519c();
    }

    /* JADX INFO: loaded from: classes7.dex */
    @EntryPoint
    @InstallIn
    public interface ViewWithFragmentComponentBuilderEntryPoint {
        /* JADX INFO: renamed from: q */
        ViewWithFragmentComponentBuilder mo99700q();
    }

    /* JADX INFO: renamed from: a */
    private Object m143767a() {
        GeneratedComponentManager generatedComponentManagerM143768b = m143768b(false);
        return this.f162370d ? ((ViewWithFragmentComponentBuilderEntryPoint) EntryPoints.m143727a(generatedComponentManagerM143768b, ViewWithFragmentComponentBuilderEntryPoint.class)).mo99700q().mo99909a(this.f162371f).build() : ((ViewComponentBuilderEntryPoint) EntryPoints.m143727a(generatedComponentManagerM143768b, ViewComponentBuilderEntryPoint.class)).mo99519c().mo99895a(this.f162371f).build();
    }

    /* JADX INFO: renamed from: b */
    private GeneratedComponentManager m143768b(boolean z2) {
        if (this.f162370d) {
            Context contextM143769c = m143769c(FragmentContextWrapper.class, z2);
            if (contextM143769c instanceof FragmentContextWrapper) {
                return (GeneratedComponentManager) ((FragmentContextWrapper) contextM143769c).m143774d();
            }
            if (z2) {
                return null;
            }
            Context contextM143769c2 = m143769c(GeneratedComponentManager.class, z2);
            Preconditions.m143788c(!(contextM143769c2 instanceof GeneratedComponentManager), "%s, @WithFragmentBindings Hilt view must be attached to an @AndroidEntryPoint Fragment. Was attached to context %s", this.f162371f.getClass(), contextM143769c2.getClass().getName());
        } else {
            Object objM143769c = m143769c(GeneratedComponentManager.class, z2);
            if (objM143769c instanceof GeneratedComponentManager) {
                return (GeneratedComponentManager) objM143769c;
            }
            if (z2) {
                return null;
            }
        }
        throw new IllegalStateException(String.format("%s, Hilt view must be attached to an @AndroidEntryPoint Fragment or Activity.", this.f162371f.getClass()));
    }

    /* JADX INFO: renamed from: c */
    private Context m143769c(Class cls, boolean z2) {
        Context contextM143770d = m143770d(this.f162371f.getContext(), cls);
        if (contextM143770d != Contexts.m143731a(contextM143770d.getApplicationContext())) {
            return contextM143770d;
        }
        Preconditions.m143788c(z2, "%s, Hilt view cannot be created using the application context. Use a Hilt Fragment or Activity context.", this.f162371f.getClass());
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static Context m143770d(Context context, Class cls) {
        while ((context instanceof ContextWrapper) && !cls.isInstance(context)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public Object mo99920C() {
        if (this.f162368b == null) {
            synchronized (this.f162369c) {
                try {
                    if (this.f162368b == null) {
                        this.f162368b = m143767a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f162368b;
    }
}
