package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.p504lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public abstract class FragmentStatePagerAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: a */
    private final FragmentManager f37834a;

    /* JADX INFO: renamed from: b */
    private final int f37835b;

    /* JADX INFO: renamed from: c */
    private FragmentTransaction f37836c;

    /* JADX INFO: renamed from: d */
    private ArrayList f37837d;

    /* JADX INFO: renamed from: e */
    private ArrayList f37838e;

    /* JADX INFO: renamed from: f */
    private Fragment f37839f;

    /* JADX INFO: renamed from: g */
    private boolean f37840g;

    /* JADX INFO: renamed from: a */
    public abstract Fragment m31099a(int i3);

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i3, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f37836c == null) {
            this.f37836c = this.f37834a.m31024q();
        }
        while (this.f37837d.size() <= i3) {
            this.f37837d.add(null);
        }
        this.f37837d.set(i3, fragment.isAdded() ? this.f37834a.m30950D1(fragment) : null);
        this.f37838e.set(i3, null);
        this.f37836c.mo30765r(fragment);
        if (fragment.equals(this.f37839f)) {
            this.f37839f = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.f37836c;
        if (fragmentTransaction != null) {
            if (!this.f37840g) {
                try {
                    this.f37840g = true;
                    fragmentTransaction.mo30761m();
                    this.f37840g = false;
                } catch (Throwable th) {
                    this.f37840g = false;
                    throw th;
                }
            }
            this.f37836c = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i3) {
        Fragment.SavedState savedState;
        Fragment fragment;
        if (this.f37838e.size() > i3 && (fragment = (Fragment) this.f37838e.get(i3)) != null) {
            return fragment;
        }
        if (this.f37836c == null) {
            this.f37836c = this.f37834a.m31024q();
        }
        Fragment fragmentM31099a = m31099a(i3);
        if (this.f37837d.size() > i3 && (savedState = (Fragment.SavedState) this.f37837d.get(i3)) != null) {
            fragmentM31099a.setInitialSavedState(savedState);
        }
        while (this.f37838e.size() <= i3) {
            this.f37838e.add(null);
        }
        fragmentM31099a.setMenuVisibility(false);
        if (this.f37835b == 0) {
            fragmentM31099a.setUserVisibleHint(false);
        }
        this.f37838e.set(i3, fragmentM31099a);
        this.f37836c.m31132b(viewGroup.getId(), fragmentM31099a);
        if (this.f37835b == 1) {
            this.f37836c.mo30766v(fragmentM31099a, Lifecycle.State.STARTED);
        }
        return fragmentM31099a;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f37837d.clear();
            this.f37838e.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f37837d.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i3 = Integer.parseInt(str.substring(1));
                    Fragment fragmentM31036x0 = this.f37834a.m31036x0(bundle, str);
                    if (fragmentM31036x0 != null) {
                        while (this.f37838e.size() <= i3) {
                            this.f37838e.add(null);
                        }
                        fragmentM31036x0.setMenuVisibility(false);
                        this.f37838e.set(i3, fragmentM31036x0);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Parcelable saveState() {
        Bundle bundle;
        if (this.f37837d.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[this.f37837d.size()];
            this.f37837d.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        for (int i3 = 0; i3 < this.f37838e.size(); i3++) {
            Fragment fragment = (Fragment) this.f37838e.get(i3);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f37834a.m31025q1(bundle, "f" + i3, fragment);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i3, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f37839f;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f37835b == 1) {
                    if (this.f37836c == null) {
                        this.f37836c = this.f37834a.m31024q();
                    }
                    this.f37836c.mo30766v(this.f37839f, Lifecycle.State.STARTED);
                } else {
                    this.f37839f.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f37835b == 1) {
                if (this.f37836c == null) {
                    this.f37836c = this.f37834a.m31024q();
                }
                this.f37836c.mo30766v(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f37839f = fragment;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void startUpdate(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
