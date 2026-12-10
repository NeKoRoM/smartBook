package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.p504lifecycle.Lifecycle;
import androidx.viewpager.widget.PagerAdapter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class FragmentPagerAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: a */
    private final FragmentManager f37807a;

    /* JADX INFO: renamed from: b */
    private final int f37808b;

    /* JADX INFO: renamed from: c */
    private FragmentTransaction f37809c;

    /* JADX INFO: renamed from: d */
    private Fragment f37810d;

    /* JADX INFO: renamed from: e */
    private boolean f37811e;

    /* JADX INFO: renamed from: c */
    private static String m31071c(int i3, long j3) {
        return "android:switcher:" + i3 + StringUtils.PROCESS_POSTFIX_DELIMITER + j3;
    }

    /* JADX INFO: renamed from: a */
    public abstract Fragment m31072a(int i3);

    /* JADX INFO: renamed from: b */
    public long m31073b(int i3) {
        return i3;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i3, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f37809c == null) {
            this.f37809c = this.f37807a.m31024q();
        }
        this.f37809c.mo30762n(fragment);
        if (fragment.equals(this.f37810d)) {
            this.f37810d = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void finishUpdate(ViewGroup viewGroup) {
        FragmentTransaction fragmentTransaction = this.f37809c;
        if (fragmentTransaction != null) {
            if (!this.f37811e) {
                try {
                    this.f37811e = true;
                    fragmentTransaction.mo30761m();
                    this.f37811e = false;
                } catch (Throwable th) {
                    this.f37811e = false;
                    throw th;
                }
            }
            this.f37809c = null;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i3) {
        if (this.f37809c == null) {
            this.f37809c = this.f37807a.m31024q();
        }
        long jM31073b = m31073b(i3);
        Fragment fragmentM31016m0 = this.f37807a.m31016m0(m31071c(viewGroup.getId(), jM31073b));
        if (fragmentM31016m0 != null) {
            this.f37809c.m31139i(fragmentM31016m0);
        } else {
            fragmentM31016m0 = m31072a(i3);
            this.f37809c.m31133c(viewGroup.getId(), fragmentM31016m0, m31071c(viewGroup.getId(), jM31073b));
        }
        if (fragmentM31016m0 != this.f37810d) {
            fragmentM31016m0.setMenuVisibility(false);
            if (this.f37808b == 1) {
                this.f37809c.mo30766v(fragmentM31016m0, Lifecycle.State.STARTED);
            } else {
                fragmentM31016m0.setUserVisibleHint(false);
            }
        }
        return fragmentM31016m0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Parcelable saveState() {
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i3, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f37810d;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f37808b == 1) {
                    if (this.f37809c == null) {
                        this.f37809c = this.f37807a.m31024q();
                    }
                    this.f37809c.mo30766v(this.f37810d, Lifecycle.State.STARTED);
                } else {
                    this.f37810d.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f37808b == 1) {
                if (this.f37809c == null) {
                    this.f37809c = this.f37807a.m31024q();
                }
                this.f37809c.mo30766v(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f37810d = fragment;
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
