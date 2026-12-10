package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes14.dex */
class FragmentLifecycleCallbacksDispatcher {

    /* JADX INFO: renamed from: a */
    private final CopyOnWriteArrayList f37713a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b */
    private final FragmentManager f37714b;

    private static final class FragmentLifecycleCallbacksHolder {

        /* JADX INFO: renamed from: a */
        final FragmentManager.FragmentLifecycleCallbacks f37715a;

        /* JADX INFO: renamed from: b */
        final boolean f37716b;

        FragmentLifecycleCallbacksHolder(FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z2) {
            this.f37715a = fragmentLifecycleCallbacks;
            this.f37716b = z2;
        }
    }

    FragmentLifecycleCallbacksDispatcher(FragmentManager fragmentManager) {
        this.f37714b = fragmentManager;
    }

    /* JADX INFO: renamed from: a */
    void m30878a(Fragment fragment, Bundle bundle, boolean z2) {
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30878a(fragment, bundle, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentActivityCreated(this.f37714b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m30879b(Fragment fragment, boolean z2) {
        Context contextM30869f = this.f37714b.m30946C0().m30869f();
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30879b(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentAttached(this.f37714b, fragment, contextM30869f);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    void m30880c(Fragment fragment, Bundle bundle, boolean z2) {
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30880c(fragment, bundle, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentCreated(this.f37714b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    void m30881d(Fragment fragment, boolean z2) {
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30881d(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentDestroyed(this.f37714b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m30882e(Fragment fragment, boolean z2) {
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30882e(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentDetached(this.f37714b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    void m30883f(Fragment fragment, boolean z2) {
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30883f(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentPaused(this.f37714b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    void m30884g(Fragment fragment, boolean z2) {
        Context contextM30869f = this.f37714b.m30946C0().m30869f();
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30884g(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentPreAttached(this.f37714b, fragment, contextM30869f);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    void m30885h(Fragment fragment, Bundle bundle, boolean z2) {
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30885h(fragment, bundle, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentPreCreated(this.f37714b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    void m30886i(Fragment fragment, boolean z2) {
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30886i(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentResumed(this.f37714b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    void m30887j(Fragment fragment, Bundle bundle, boolean z2) {
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30887j(fragment, bundle, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentSaveInstanceState(this.f37714b, fragment, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    void m30888k(Fragment fragment, boolean z2) {
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30888k(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentStarted(this.f37714b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    void m30889l(Fragment fragment, boolean z2) {
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30889l(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentStopped(this.f37714b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    void m30890m(Fragment fragment, View view, Bundle bundle, boolean z2) {
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30890m(fragment, view, bundle, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentViewCreated(this.f37714b, fragment, view, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    void m30891n(Fragment fragment, boolean z2) {
        Fragment fragmentM30955F0 = this.f37714b.m30955F0();
        if (fragmentM30955F0 != null) {
            fragmentM30955F0.getParentFragmentManager().m30952E0().m30891n(fragment, true);
        }
        for (FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder : this.f37713a) {
            if (!z2 || fragmentLifecycleCallbacksHolder.f37716b) {
                fragmentLifecycleCallbacksHolder.f37715a.onFragmentViewDestroyed(this.f37714b, fragment);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m30892o(FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks, boolean z2) {
        this.f37713a.add(new FragmentLifecycleCallbacksHolder(fragmentLifecycleCallbacks, z2));
    }

    /* JADX INFO: renamed from: p */
    public void m30893p(FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks) {
        synchronized (this.f37713a) {
            try {
                int size = this.f37713a.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (((FragmentLifecycleCallbacksHolder) this.f37713a.get(i3)).f37715a == fragmentLifecycleCallbacks) {
                        this.f37713a.remove(i3);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
