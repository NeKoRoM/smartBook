package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
class FragmentStore {

    /* JADX INFO: renamed from: a */
    private final ArrayList f37841a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final HashMap f37842b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final HashMap f37843c = new HashMap();

    /* JADX INFO: renamed from: d */
    private FragmentManagerViewModel f37844d;

    FragmentStore() {
    }

    /* JADX INFO: renamed from: A */
    void m31100A(FragmentManagerViewModel fragmentManagerViewModel) {
        this.f37844d = fragmentManagerViewModel;
    }

    /* JADX INFO: renamed from: B */
    Bundle m31101B(String str, Bundle bundle) {
        return bundle != null ? (Bundle) this.f37843c.put(str, bundle) : (Bundle) this.f37843c.remove(str);
    }

    /* JADX INFO: renamed from: a */
    void m31102a(Fragment fragment) {
        if (this.f37841a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f37841a) {
            this.f37841a.add(fragment);
        }
        fragment.mAdded = true;
    }

    /* JADX INFO: renamed from: b */
    void m31103b() {
        this.f37842b.values().removeAll(Collections.singleton(null));
    }

    /* JADX INFO: renamed from: c */
    boolean m31104c(String str) {
        return this.f37842b.get(str) != null;
    }

    /* JADX INFO: renamed from: d */
    void m31105d(int i3) {
        for (FragmentStateManager fragmentStateManager : this.f37842b.values()) {
            if (fragmentStateManager != null) {
                fragmentStateManager.m31096t(i3);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m31106e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f37842b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (FragmentStateManager fragmentStateManager : this.f37842b.values()) {
                printWriter.print(str);
                if (fragmentStateManager != null) {
                    Fragment fragmentM31088k = fragmentStateManager.m31088k();
                    printWriter.println(fragmentM31088k);
                    fragmentM31088k.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f37841a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i3 = 0; i3 < size; i3++) {
                Fragment fragment = (Fragment) this.f37841a.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    /* JADX INFO: renamed from: f */
    Fragment m31107f(String str) {
        FragmentStateManager fragmentStateManager = (FragmentStateManager) this.f37842b.get(str);
        if (fragmentStateManager != null) {
            return fragmentStateManager.m31088k();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    Fragment m31108g(int i3) {
        for (int size = this.f37841a.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.f37841a.get(size);
            if (fragment != null && fragment.mFragmentId == i3) {
                return fragment;
            }
        }
        for (FragmentStateManager fragmentStateManager : this.f37842b.values()) {
            if (fragmentStateManager != null) {
                Fragment fragmentM31088k = fragmentStateManager.m31088k();
                if (fragmentM31088k.mFragmentId == i3) {
                    return fragmentM31088k;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    Fragment m31109h(String str) {
        if (str != null) {
            for (int size = this.f37841a.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.f37841a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (FragmentStateManager fragmentStateManager : this.f37842b.values()) {
            if (fragmentStateManager != null) {
                Fragment fragmentM31088k = fragmentStateManager.m31088k();
                if (str.equals(fragmentM31088k.mTag)) {
                    return fragmentM31088k;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    Fragment m31110i(String str) {
        Fragment fragmentFindFragmentByWho;
        for (FragmentStateManager fragmentStateManager : this.f37842b.values()) {
            if (fragmentStateManager != null && (fragmentFindFragmentByWho = fragmentStateManager.m31088k().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    int m31111j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f37841a.indexOf(fragment);
        for (int i3 = iIndexOf - 1; i3 >= 0; i3--) {
            Fragment fragment2 = (Fragment) this.f37841a.get(i3);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f37841a.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.f37841a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    List m31112k() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager fragmentStateManager : this.f37842b.values()) {
            if (fragmentStateManager != null) {
                arrayList.add(fragmentStateManager);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    List m31113l() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager fragmentStateManager : this.f37842b.values()) {
            if (fragmentStateManager != null) {
                arrayList.add(fragmentStateManager.m31088k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    HashMap m31114m() {
        return this.f37843c;
    }

    /* JADX INFO: renamed from: n */
    FragmentStateManager m31115n(String str) {
        return (FragmentStateManager) this.f37842b.get(str);
    }

    /* JADX INFO: renamed from: o */
    List m31116o() {
        ArrayList arrayList;
        if (this.f37841a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f37841a) {
            arrayList = new ArrayList(this.f37841a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    FragmentManagerViewModel m31117p() {
        return this.f37844d;
    }

    /* JADX INFO: renamed from: q */
    Bundle m31118q(String str) {
        return (Bundle) this.f37843c.get(str);
    }

    /* JADX INFO: renamed from: r */
    void m31119r(FragmentStateManager fragmentStateManager) {
        Fragment fragmentM31088k = fragmentStateManager.m31088k();
        if (m31104c(fragmentM31088k.mWho)) {
            return;
        }
        this.f37842b.put(fragmentM31088k.mWho, fragmentStateManager);
        if (fragmentM31088k.mRetainInstanceChangedWhileDetached) {
            if (fragmentM31088k.mRetainInstance) {
                this.f37844d.m31060g(fragmentM31088k);
            } else {
                this.f37844d.m31068r(fragmentM31088k);
            }
            fragmentM31088k.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentM31088k);
        }
    }

    /* JADX INFO: renamed from: s */
    void m31120s(FragmentStateManager fragmentStateManager) {
        Fragment fragmentM31088k = fragmentStateManager.m31088k();
        if (fragmentM31088k.mRetainInstance) {
            this.f37844d.m31068r(fragmentM31088k);
        }
        if (this.f37842b.get(fragmentM31088k.mWho) == fragmentStateManager && ((FragmentStateManager) this.f37842b.put(fragmentM31088k.mWho, null)) != null && FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentM31088k);
        }
    }

    /* JADX INFO: renamed from: t */
    void m31121t() {
        Iterator it = this.f37841a.iterator();
        while (it.hasNext()) {
            FragmentStateManager fragmentStateManager = (FragmentStateManager) this.f37842b.get(((Fragment) it.next()).mWho);
            if (fragmentStateManager != null) {
                fragmentStateManager.m31089m();
            }
        }
        for (FragmentStateManager fragmentStateManager2 : this.f37842b.values()) {
            if (fragmentStateManager2 != null) {
                fragmentStateManager2.m31089m();
                Fragment fragmentM31088k = fragmentStateManager2.m31088k();
                if (fragmentM31088k.mRemoving && !fragmentM31088k.isInBackStack()) {
                    if (fragmentM31088k.mBeingSaved && !this.f37843c.containsKey(fragmentM31088k.mWho)) {
                        m31101B(fragmentM31088k.mWho, fragmentStateManager2.m31094r());
                    }
                    m31120s(fragmentStateManager2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    void m31122u(Fragment fragment) {
        synchronized (this.f37841a) {
            this.f37841a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    /* JADX INFO: renamed from: v */
    void m31123v() {
        this.f37842b.clear();
    }

    /* JADX INFO: renamed from: w */
    void m31124w(List list) {
        this.f37841a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment fragmentM31107f = m31107f(str);
                if (fragmentM31107f == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (FragmentManager.m30899P0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentM31107f);
                }
                m31102a(fragmentM31107f);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    void m31125x(HashMap map) {
        this.f37843c.clear();
        this.f37843c.putAll(map);
    }

    /* JADX INFO: renamed from: y */
    ArrayList m31126y() {
        ArrayList arrayList = new ArrayList(this.f37842b.size());
        for (FragmentStateManager fragmentStateManager : this.f37842b.values()) {
            if (fragmentStateManager != null) {
                Fragment fragmentM31088k = fragmentStateManager.m31088k();
                m31101B(fragmentM31088k.mWho, fragmentStateManager.m31094r());
                arrayList.add(fragmentM31088k.mWho);
                if (FragmentManager.m30899P0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentM31088k + ": " + fragmentM31088k.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: z */
    ArrayList m31127z() {
        synchronized (this.f37841a) {
            try {
                if (this.f37841a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f37841a.size());
                for (Fragment fragment : this.f37841a) {
                    arrayList.add(fragment.mWho);
                    if (FragmentManager.m30899P0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.mWho + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
