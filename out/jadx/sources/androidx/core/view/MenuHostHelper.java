package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MenuHostHelper {

    /* JADX INFO: renamed from: a */
    private final Runnable f35944a;

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f35945b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    private final Map f35946c = new HashMap();

    private static class LifecycleContainer {

        /* JADX INFO: renamed from: a */
        final Lifecycle f35947a;

        /* JADX INFO: renamed from: b */
        private LifecycleEventObserver f35948b;

        LifecycleContainer(Lifecycle lifecycle, LifecycleEventObserver lifecycleEventObserver) {
            this.f35947a = lifecycle;
            this.f35948b = lifecycleEventObserver;
            lifecycle.mo31327a(lifecycleEventObserver);
        }

        /* JADX INFO: renamed from: a */
        void m27777a() {
            this.f35947a.mo31330d(this.f35948b);
            this.f35948b = null;
        }
    }

    public MenuHostHelper(Runnable runnable) {
        this.f35944a = runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public /* synthetic */ void m27767f(MenuProvider menuProvider, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            m27776l(menuProvider);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m27768g(Lifecycle.State state, MenuProvider menuProvider, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.m31333d(state)) {
            m27769c(menuProvider);
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            m27776l(menuProvider);
        } else if (event == Lifecycle.Event.m31332b(state)) {
            this.f35945b.remove(menuProvider);
            this.f35944a.run();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m27769c(MenuProvider menuProvider) {
        this.f35945b.add(menuProvider);
        this.f35944a.run();
    }

    /* JADX INFO: renamed from: d */
    public void m27770d(final MenuProvider menuProvider, LifecycleOwner lifecycleOwner) {
        m27769c(menuProvider);
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        LifecycleContainer lifecycleContainer = (LifecycleContainer) this.f35946c.remove(menuProvider);
        if (lifecycleContainer != null) {
            lifecycleContainer.m27777a();
        }
        this.f35946c.put(menuProvider, new LifecycleContainer(lifecycle, new LifecycleEventObserver() { // from class: androidx.core.view.o
            @Override // androidx.p504lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                this.f36183b.m27767f(menuProvider, lifecycleOwner2, event);
            }
        }));
    }

    /* JADX INFO: renamed from: e */
    public void m27771e(final MenuProvider menuProvider, LifecycleOwner lifecycleOwner, final Lifecycle.State state) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        LifecycleContainer lifecycleContainer = (LifecycleContainer) this.f35946c.remove(menuProvider);
        if (lifecycleContainer != null) {
            lifecycleContainer.m27777a();
        }
        this.f35946c.put(menuProvider, new LifecycleContainer(lifecycle, new LifecycleEventObserver() { // from class: androidx.core.view.n
            @Override // androidx.p504lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                this.f36180b.m27768g(state, menuProvider, lifecycleOwner2, event);
            }
        }));
    }

    /* JADX INFO: renamed from: h */
    public void m27772h(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f35945b.iterator();
        while (it.hasNext()) {
            ((MenuProvider) it.next()).mo27800a(menu, menuInflater);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m27773i(Menu menu) {
        Iterator it = this.f35945b.iterator();
        while (it.hasNext()) {
            ((MenuProvider) it.next()).mo27801b(menu);
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m27774j(MenuItem menuItem) {
        Iterator it = this.f35945b.iterator();
        while (it.hasNext()) {
            if (((MenuProvider) it.next()).mo27803d(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public void m27775k(Menu menu) {
        Iterator it = this.f35945b.iterator();
        while (it.hasNext()) {
            ((MenuProvider) it.next()).mo27802c(menu);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m27776l(MenuProvider menuProvider) {
        this.f35945b.remove(menuProvider);
        LifecycleContainer lifecycleContainer = (LifecycleContainer) this.f35946c.remove(menuProvider);
        if (lifecycleContainer != null) {
            lifecycleContainer.m27777a();
        }
        this.f35944a.run();
    }
}
