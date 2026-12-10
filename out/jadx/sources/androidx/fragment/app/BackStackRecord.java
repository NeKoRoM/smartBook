package androidx.fragment.app;

import android.util.Log;
import androidx.p504lifecycle.Lifecycle;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes11.dex */
final class BackStackRecord extends FragmentTransaction implements FragmentManager.BackStackEntry, FragmentManager.OpGenerator {

    /* JADX INFO: renamed from: t */
    final FragmentManager f37606t;

    /* JADX INFO: renamed from: u */
    boolean f37607u;

    /* JADX INFO: renamed from: v */
    int f37608v;

    /* JADX INFO: renamed from: w */
    boolean f37609w;

    BackStackRecord(BackStackRecord backStackRecord) {
        super(backStackRecord.f37606t.m31040z0(), backStackRecord.f37606t.m30946C0() != null ? backStackRecord.f37606t.m30946C0().m30869f().getClassLoader() : null, backStackRecord);
        this.f37608v = -1;
        this.f37609w = false;
        this.f37606t = backStackRecord.f37606t;
        this.f37607u = backStackRecord.f37607u;
        this.f37608v = backStackRecord.f37608v;
        this.f37609w = backStackRecord.f37609w;
    }

    BackStackRecord(FragmentManager fragmentManager) {
        super(fragmentManager.m31040z0(), fragmentManager.m30946C0() != null ? fragmentManager.m30946C0().m30869f().getClassLoader() : null);
        this.f37608v = -1;
        this.f37609w = false;
        this.f37606t = fragmentManager;
    }

    /* JADX INFO: renamed from: A */
    int m30748A(boolean z2) {
        if (this.f37607u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new LogWriter("FragmentManager"));
            m30749B("  ", printWriter);
            printWriter.close();
        }
        this.f37607u = true;
        if (this.f37866i) {
            this.f37608v = this.f37606t.m31018n();
        } else {
            this.f37608v = -1;
        }
        this.f37606t.m30995c0(this, z2);
        return this.f37608v;
    }

    /* JADX INFO: renamed from: B */
    public void m30749B(String str, PrintWriter printWriter) {
        m30750C(str, printWriter, true);
    }

    /* JADX INFO: renamed from: C */
    public void m30750C(String str, PrintWriter printWriter, boolean z2) {
        String str2;
        if (z2) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f37868k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f37608v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f37607u);
            if (this.f37865h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f37865h));
            }
            if (this.f37861d != 0 || this.f37862e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f37861d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f37862e));
            }
            if (this.f37863f != 0 || this.f37864g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f37863f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f37864g));
            }
            if (this.f37869l != 0 || this.f37870m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f37869l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f37870m);
            }
            if (this.f37871n != 0 || this.f37872o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f37871n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f37872o);
            }
        }
        if (this.f37860c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f37860c.size();
        for (int i3 = 0; i3 < size; i3++) {
            FragmentTransaction.C2330Op c2330Op = (FragmentTransaction.C2330Op) this.f37860c.get(i3);
            switch (c2330Op.f37877a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + c2330Op.f37877a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i3);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(c2330Op.f37878b);
            if (z2) {
                if (c2330Op.f37880d != 0 || c2330Op.f37881e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(c2330Op.f37880d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(c2330Op.f37881e));
                }
                if (c2330Op.f37882f != 0 || c2330Op.f37883g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(c2330Op.f37882f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(c2330Op.f37883g));
                }
            }
        }
    }

    /* JADX INFO: renamed from: D */
    void m30751D() {
        int size = this.f37860c.size();
        for (int i3 = 0; i3 < size; i3++) {
            FragmentTransaction.C2330Op c2330Op = (FragmentTransaction.C2330Op) this.f37860c.get(i3);
            Fragment fragment = c2330Op.f37878b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f37609w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f37865h);
                fragment.setSharedElementNames(this.f37873p, this.f37874q);
            }
            switch (c2330Op.f37877a) {
                case 1:
                    fragment.setAnimations(c2330Op.f37880d, c2330Op.f37881e, c2330Op.f37882f, c2330Op.f37883g);
                    this.f37606t.m30956F1(fragment, false);
                    this.f37606t.m31007j(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + c2330Op.f37877a);
                case 3:
                    fragment.setAnimations(c2330Op.f37880d, c2330Op.f37881e, c2330Op.f37882f, c2330Op.f37883g);
                    this.f37606t.m31028s1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(c2330Op.f37880d, c2330Op.f37881e, c2330Op.f37882f, c2330Op.f37883g);
                    this.f37606t.m30974M0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(c2330Op.f37880d, c2330Op.f37881e, c2330Op.f37882f, c2330Op.f37883g);
                    this.f37606t.m30956F1(fragment, false);
                    this.f37606t.m30975M1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(c2330Op.f37880d, c2330Op.f37881e, c2330Op.f37882f, c2330Op.f37883g);
                    this.f37606t.m30939A(fragment);
                    break;
                case 7:
                    fragment.setAnimations(c2330Op.f37880d, c2330Op.f37881e, c2330Op.f37882f, c2330Op.f37883g);
                    this.f37606t.m30956F1(fragment, false);
                    this.f37606t.m31022p(fragment);
                    break;
                case 8:
                    this.f37606t.m30970K1(fragment);
                    break;
                case 9:
                    this.f37606t.m30970K1(null);
                    break;
                case 10:
                    this.f37606t.m30967J1(fragment, c2330Op.f37885i);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: E */
    void m30752E() {
        for (int size = this.f37860c.size() - 1; size >= 0; size--) {
            FragmentTransaction.C2330Op c2330Op = (FragmentTransaction.C2330Op) this.f37860c.get(size);
            Fragment fragment = c2330Op.f37878b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f37609w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.m30938z1(this.f37865h));
                fragment.setSharedElementNames(this.f37874q, this.f37873p);
            }
            switch (c2330Op.f37877a) {
                case 1:
                    fragment.setAnimations(c2330Op.f37880d, c2330Op.f37881e, c2330Op.f37882f, c2330Op.f37883g);
                    this.f37606t.m30956F1(fragment, true);
                    this.f37606t.m31028s1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + c2330Op.f37877a);
                case 3:
                    fragment.setAnimations(c2330Op.f37880d, c2330Op.f37881e, c2330Op.f37882f, c2330Op.f37883g);
                    this.f37606t.m31007j(fragment);
                    break;
                case 4:
                    fragment.setAnimations(c2330Op.f37880d, c2330Op.f37881e, c2330Op.f37882f, c2330Op.f37883g);
                    this.f37606t.m30975M1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(c2330Op.f37880d, c2330Op.f37881e, c2330Op.f37882f, c2330Op.f37883g);
                    this.f37606t.m30956F1(fragment, true);
                    this.f37606t.m30974M0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(c2330Op.f37880d, c2330Op.f37881e, c2330Op.f37882f, c2330Op.f37883g);
                    this.f37606t.m31022p(fragment);
                    break;
                case 7:
                    fragment.setAnimations(c2330Op.f37880d, c2330Op.f37881e, c2330Op.f37882f, c2330Op.f37883g);
                    this.f37606t.m30956F1(fragment, true);
                    this.f37606t.m30939A(fragment);
                    break;
                case 8:
                    this.f37606t.m30970K1(null);
                    break;
                case 9:
                    this.f37606t.m30970K1(fragment);
                    break;
                case 10:
                    this.f37606t.m30967J1(fragment, c2330Op.f37884h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX INFO: renamed from: F */
    Fragment m30753F(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i3 = 0;
        while (i3 < this.f37860c.size()) {
            FragmentTransaction.C2330Op c2330Op = (FragmentTransaction.C2330Op) this.f37860c.get(i3);
            int i4 = c2330Op.f37877a;
            if (i4 == 1) {
                arrayList.add(c2330Op.f37878b);
            } else if (i4 == 2) {
                Fragment fragment3 = c2330Op.f37878b;
                int i5 = fragment3.mContainerId;
                boolean z2 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = (Fragment) arrayList.get(size);
                    if (fragment4.mContainerId == i5) {
                        if (fragment4 == fragment3) {
                            z2 = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f37860c.add(i3, new FragmentTransaction.C2330Op(9, fragment4, true));
                                i3++;
                                fragment2 = null;
                            }
                            FragmentTransaction.C2330Op c2330Op2 = new FragmentTransaction.C2330Op(3, fragment4, true);
                            c2330Op2.f37880d = c2330Op.f37880d;
                            c2330Op2.f37882f = c2330Op.f37882f;
                            c2330Op2.f37881e = c2330Op.f37881e;
                            c2330Op2.f37883g = c2330Op.f37883g;
                            this.f37860c.add(i3, c2330Op2);
                            arrayList.remove(fragment4);
                            i3++;
                        }
                    }
                }
                if (z2) {
                    this.f37860c.remove(i3);
                    i3--;
                } else {
                    c2330Op.f37877a = 1;
                    c2330Op.f37879c = true;
                    arrayList.add(fragment3);
                }
            } else if (i4 == 3 || i4 == 6) {
                arrayList.remove(c2330Op.f37878b);
                Fragment fragment5 = c2330Op.f37878b;
                if (fragment5 == fragment2) {
                    this.f37860c.add(i3, new FragmentTransaction.C2330Op(9, fragment5));
                    i3++;
                    fragment2 = null;
                }
            } else if (i4 == 7) {
                arrayList.add(c2330Op.f37878b);
            } else if (i4 == 8) {
                this.f37860c.add(i3, new FragmentTransaction.C2330Op(9, fragment2, true));
                c2330Op.f37879c = true;
                i3++;
                fragment2 = c2330Op.f37878b;
            }
            i3++;
        }
        return fragment2;
    }

    /* JADX INFO: renamed from: G */
    public String m30754G() {
        return this.f37868k;
    }

    /* JADX INFO: renamed from: H */
    public void m30755H() {
        if (this.f37876s != null) {
            for (int i3 = 0; i3 < this.f37876s.size(); i3++) {
                ((Runnable) this.f37876s.get(i3)).run();
            }
            this.f37876s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX INFO: renamed from: I */
    Fragment m30756I(ArrayList arrayList, Fragment fragment) {
        for (int size = this.f37860c.size() - 1; size >= 0; size--) {
            FragmentTransaction.C2330Op c2330Op = (FragmentTransaction.C2330Op) this.f37860c.get(size);
            int i3 = c2330Op.f37877a;
            if (i3 == 1) {
                arrayList.remove(c2330Op.f37878b);
            } else if (i3 != 3) {
                switch (i3) {
                    case 6:
                        arrayList.add(c2330Op.f37878b);
                        break;
                    case 7:
                        arrayList.remove(c2330Op.f37878b);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = c2330Op.f37878b;
                        break;
                    case 10:
                        c2330Op.f37885i = c2330Op.f37884h;
                        break;
                }
            } else {
                arrayList.add(c2330Op.f37878b);
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager.OpGenerator
    /* JADX INFO: renamed from: a */
    public boolean mo30757a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f37866i) {
            return true;
        }
        this.f37606t.m31004i(this);
        return true;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: j */
    public int mo30758j() {
        return m30748A(false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: k */
    public int mo30759k() {
        return m30748A(true);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: l */
    public void mo30760l() {
        m31140o();
        this.f37606t.m31000f0(this, false);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: m */
    public void mo30761m() {
        m31140o();
        this.f37606t.m31000f0(this, true);
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: n */
    public FragmentTransaction mo30762n(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f37606t) {
            return super.mo30762n(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: p */
    void mo30763p(int i3, Fragment fragment, String str, int i4) {
        super.mo30763p(i3, fragment, str, i4);
        fragment.mFragmentManager = this.f37606t;
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: q */
    public boolean mo30764q() {
        return this.f37860c.isEmpty();
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: r */
    public FragmentTransaction mo30765r(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f37606t) {
            return super.mo30765r(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f37608v >= 0) {
            sb.append(" #");
            sb.append(this.f37608v);
        }
        if (this.f37868k != null) {
            sb.append(" ");
            sb.append(this.f37868k);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: v */
    public FragmentTransaction mo30766v(Fragment fragment, Lifecycle.State state) {
        if (fragment.mFragmentManager != this.f37606t) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.f37606t);
        }
        if (state == Lifecycle.State.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + " after the Fragment has been created");
        }
        if (state != Lifecycle.State.DESTROYED) {
            return super.mo30766v(fragment, state);
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    @Override // androidx.fragment.app.FragmentTransaction
    /* JADX INFO: renamed from: w */
    public FragmentTransaction mo30767w(Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.mFragmentManager) == null || fragmentManager == this.f37606t) {
            return super.mo30767w(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: renamed from: y */
    void m30768y(int i3) {
        if (this.f37866i) {
            if (FragmentManager.m30899P0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i3);
            }
            int size = this.f37860c.size();
            for (int i4 = 0; i4 < size; i4++) {
                FragmentTransaction.C2330Op c2330Op = (FragmentTransaction.C2330Op) this.f37860c.get(i4);
                Fragment fragment = c2330Op.f37878b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i3;
                    if (FragmentManager.m30899P0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + c2330Op.f37878b + " to " + c2330Op.f37878b.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: z */
    void m30769z() {
        int size = this.f37860c.size() - 1;
        while (size >= 0) {
            FragmentTransaction.C2330Op c2330Op = (FragmentTransaction.C2330Op) this.f37860c.get(size);
            if (c2330Op.f37879c) {
                if (c2330Op.f37877a == 8) {
                    c2330Op.f37879c = false;
                    this.f37860c.remove(size - 1);
                    size--;
                } else {
                    int i3 = c2330Op.f37878b.mContainerId;
                    c2330Op.f37877a = 2;
                    c2330Op.f37879c = false;
                    for (int i4 = size - 1; i4 >= 0; i4--) {
                        FragmentTransaction.C2330Op c2330Op2 = (FragmentTransaction.C2330Op) this.f37860c.get(i4);
                        if (c2330Op2.f37879c && c2330Op2.f37878b.mContainerId == i3) {
                            this.f37860c.remove(i4);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }
}
