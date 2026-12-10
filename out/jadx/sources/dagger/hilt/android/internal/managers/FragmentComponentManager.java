package dagger.hilt.android.internal.managers;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import dagger.hilt.EntryPoint;
import dagger.hilt.EntryPoints;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.internal.GeneratedComponentManager;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentComponentManager implements GeneratedComponentManager<Object> {

    /* JADX INFO: renamed from: b */
    private volatile Object f162359b;

    /* JADX INFO: renamed from: c */
    private final Object f162360c = new Object();

    /* JADX INFO: renamed from: d */
    private final Fragment f162361d;

    @EntryPoint
    @InstallIn
    public interface FragmentComponentBuilderEntryPoint {
        /* JADX INFO: renamed from: j */
        FragmentComponentBuilder mo99526j();
    }

    public FragmentComponentManager(Fragment fragment) {
        this.f162361d = fragment;
    }

    /* JADX INFO: renamed from: a */
    private Object m143754a() {
        Preconditions.m143787b(this.f162361d.getHost(), "Hilt Fragments must be attached before creating the component.");
        Preconditions.m143788c(this.f162361d.getHost() instanceof GeneratedComponentManager, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", this.f162361d.getHost().getClass());
        m143758e(this.f162361d);
        return ((FragmentComponentBuilderEntryPoint) EntryPoints.m143727a(this.f162361d.getHost(), FragmentComponentBuilderEntryPoint.class)).mo99526j().mo99566a(this.f162361d).build();
    }

    /* JADX INFO: renamed from: b */
    public static ContextWrapper m143755b(Context context, Fragment fragment) {
        return new ViewComponentManager.FragmentContextWrapper(context, fragment);
    }

    /* JADX INFO: renamed from: c */
    public static ContextWrapper m143756c(LayoutInflater layoutInflater, Fragment fragment) {
        return new ViewComponentManager.FragmentContextWrapper(layoutInflater, fragment);
    }

    /* JADX INFO: renamed from: d */
    public static final Context m143757d(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    /* JADX INFO: renamed from: C */
    public Object mo99920C() {
        if (this.f162359b == null) {
            synchronized (this.f162360c) {
                try {
                    if (this.f162359b == null) {
                        this.f162359b = m143754a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f162359b;
    }

    /* JADX INFO: renamed from: e */
    protected void m143758e(Fragment fragment) {
    }
}
