package androidx.fragment.app;

import android.util.Log;
import androidx.p504lifecycle.AbstractC2395i;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes7.dex */
final class FragmentManagerViewModel extends ViewModel {

    /* JADX INFO: renamed from: k */
    private static final ViewModelProvider.Factory f37799k = new ViewModelProvider.Factory() { // from class: androidx.fragment.app.FragmentManagerViewModel.1
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public ViewModel create(Class cls) {
            return new FragmentManagerViewModel(true);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return AbstractC2395i.m31551b(this, cls, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return AbstractC2395i.m31552c(this, kClass, creationExtras);
        }
    };

    /* JADX INFO: renamed from: g */
    private final boolean f37803g;

    /* JADX INFO: renamed from: c */
    private final HashMap f37800c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final HashMap f37801d = new HashMap();

    /* JADX INFO: renamed from: f */
    private final HashMap f37802f = new HashMap();

    /* JADX INFO: renamed from: h */
    private boolean f37804h = false;

    /* JADX INFO: renamed from: i */
    private boolean f37805i = false;

    /* JADX INFO: renamed from: j */
    private boolean f37806j = false;

    FragmentManagerViewModel(boolean z2) {
        this.f37803g = z2;
    }

    /* JADX INFO: renamed from: j */
    private void m31057j(String str, boolean z2) {
        FragmentManagerViewModel fragmentManagerViewModel = (FragmentManagerViewModel) this.f37801d.get(str);
        if (fragmentManagerViewModel != null) {
            if (z2) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(fragmentManagerViewModel.f37801d.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    fragmentManagerViewModel.m31062i((String) it.next(), true);
                }
            }
            fragmentManagerViewModel.mo31059f();
            this.f37801d.remove(str);
        }
        ViewModelStore viewModelStore = (ViewModelStore) this.f37802f.get(str);
        if (viewModelStore != null) {
            viewModelStore.m31487a();
            this.f37802f.remove(str);
        }
    }

    /* JADX INFO: renamed from: n */
    static FragmentManagerViewModel m31058n(ViewModelStore viewModelStore) {
        return (FragmentManagerViewModel) new ViewModelProvider(viewModelStore, f37799k).get(FragmentManagerViewModel.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || FragmentManagerViewModel.class != obj.getClass()) {
            return false;
        }
        FragmentManagerViewModel fragmentManagerViewModel = (FragmentManagerViewModel) obj;
        return this.f37800c.equals(fragmentManagerViewModel.f37800c) && this.f37801d.equals(fragmentManagerViewModel.f37801d) && this.f37802f.equals(fragmentManagerViewModel.f37802f);
    }

    @Override // androidx.p504lifecycle.ViewModel
    /* JADX INFO: renamed from: f */
    protected void mo31059f() {
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f37804h = true;
    }

    /* JADX INFO: renamed from: g */
    void m31060g(Fragment fragment) {
        if (this.f37806j) {
            if (FragmentManager.m30899P0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f37800c.containsKey(fragment.mWho)) {
                return;
            }
            this.f37800c.put(fragment.mWho, fragment);
            if (FragmentManager.m30899P0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    void m31061h(Fragment fragment, boolean z2) {
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        m31057j(fragment.mWho, z2);
    }

    public int hashCode() {
        return (((this.f37800c.hashCode() * 31) + this.f37801d.hashCode()) * 31) + this.f37802f.hashCode();
    }

    /* JADX INFO: renamed from: i */
    void m31062i(String str, boolean z2) {
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        m31057j(str, z2);
    }

    /* JADX INFO: renamed from: k */
    Fragment m31063k(String str) {
        return (Fragment) this.f37800c.get(str);
    }

    /* JADX INFO: renamed from: l */
    FragmentManagerViewModel m31064l(Fragment fragment) {
        FragmentManagerViewModel fragmentManagerViewModel = (FragmentManagerViewModel) this.f37801d.get(fragment.mWho);
        if (fragmentManagerViewModel != null) {
            return fragmentManagerViewModel;
        }
        FragmentManagerViewModel fragmentManagerViewModel2 = new FragmentManagerViewModel(this.f37803g);
        this.f37801d.put(fragment.mWho, fragmentManagerViewModel2);
        return fragmentManagerViewModel2;
    }

    /* JADX INFO: renamed from: o */
    Collection m31065o() {
        return new ArrayList(this.f37800c.values());
    }

    /* JADX INFO: renamed from: p */
    ViewModelStore m31066p(Fragment fragment) {
        ViewModelStore viewModelStore = (ViewModelStore) this.f37802f.get(fragment.mWho);
        if (viewModelStore != null) {
            return viewModelStore;
        }
        ViewModelStore viewModelStore2 = new ViewModelStore();
        this.f37802f.put(fragment.mWho, viewModelStore2);
        return viewModelStore2;
    }

    /* JADX INFO: renamed from: q */
    boolean m31067q() {
        return this.f37804h;
    }

    /* JADX INFO: renamed from: r */
    void m31068r(Fragment fragment) {
        if (this.f37806j) {
            if (FragmentManager.m30899P0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f37800c.remove(fragment.mWho) == null || !FragmentManager.m30899P0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* JADX INFO: renamed from: s */
    void m31069s(boolean z2) {
        this.f37806j = z2;
    }

    /* JADX INFO: renamed from: t */
    boolean m31070t(Fragment fragment) {
        if (this.f37800c.containsKey(fragment.mWho)) {
            return this.f37803g ? this.f37804h : !this.f37805i;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f37800c.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f37801d.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f37802f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
