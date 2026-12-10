package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.p504lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentTransaction {

    /* JADX INFO: renamed from: a */
    private final FragmentFactory f37858a;

    /* JADX INFO: renamed from: b */
    private final ClassLoader f37859b;

    /* JADX INFO: renamed from: c */
    ArrayList f37860c;

    /* JADX INFO: renamed from: d */
    int f37861d;

    /* JADX INFO: renamed from: e */
    int f37862e;

    /* JADX INFO: renamed from: f */
    int f37863f;

    /* JADX INFO: renamed from: g */
    int f37864g;

    /* JADX INFO: renamed from: h */
    int f37865h;

    /* JADX INFO: renamed from: i */
    boolean f37866i;

    /* JADX INFO: renamed from: j */
    boolean f37867j;

    /* JADX INFO: renamed from: k */
    String f37868k;

    /* JADX INFO: renamed from: l */
    int f37869l;

    /* JADX INFO: renamed from: m */
    CharSequence f37870m;

    /* JADX INFO: renamed from: n */
    int f37871n;

    /* JADX INFO: renamed from: o */
    CharSequence f37872o;

    /* JADX INFO: renamed from: p */
    ArrayList f37873p;

    /* JADX INFO: renamed from: q */
    ArrayList f37874q;

    /* JADX INFO: renamed from: r */
    boolean f37875r;

    /* JADX INFO: renamed from: s */
    ArrayList f37876s;

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentTransaction$Op */
    /* JADX INFO: loaded from: classes5.dex */
    static final class C2330Op {

        /* JADX INFO: renamed from: a */
        int f37877a;

        /* JADX INFO: renamed from: b */
        Fragment f37878b;

        /* JADX INFO: renamed from: c */
        boolean f37879c;

        /* JADX INFO: renamed from: d */
        int f37880d;

        /* JADX INFO: renamed from: e */
        int f37881e;

        /* JADX INFO: renamed from: f */
        int f37882f;

        /* JADX INFO: renamed from: g */
        int f37883g;

        /* JADX INFO: renamed from: h */
        Lifecycle.State f37884h;

        /* JADX INFO: renamed from: i */
        Lifecycle.State f37885i;

        C2330Op() {
        }

        C2330Op(int i3, Fragment fragment) {
            this.f37877a = i3;
            this.f37878b = fragment;
            this.f37879c = false;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f37884h = state;
            this.f37885i = state;
        }

        C2330Op(int i3, Fragment fragment, Lifecycle.State state) {
            this.f37877a = i3;
            this.f37878b = fragment;
            this.f37879c = false;
            this.f37884h = fragment.mMaxState;
            this.f37885i = state;
        }

        C2330Op(int i3, Fragment fragment, boolean z2) {
            this.f37877a = i3;
            this.f37878b = fragment;
            this.f37879c = z2;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f37884h = state;
            this.f37885i = state;
        }

        C2330Op(C2330Op c2330Op) {
            this.f37877a = c2330Op.f37877a;
            this.f37878b = c2330Op.f37878b;
            this.f37879c = c2330Op.f37879c;
            this.f37880d = c2330Op.f37880d;
            this.f37881e = c2330Op.f37881e;
            this.f37882f = c2330Op.f37882f;
            this.f37883g = c2330Op.f37883g;
            this.f37884h = c2330Op.f37884h;
            this.f37885i = c2330Op.f37885i;
        }
    }

    FragmentTransaction(FragmentFactory fragmentFactory, ClassLoader classLoader) {
        this.f37860c = new ArrayList();
        this.f37867j = true;
        this.f37875r = false;
        this.f37858a = fragmentFactory;
        this.f37859b = classLoader;
    }

    FragmentTransaction(FragmentFactory fragmentFactory, ClassLoader classLoader, FragmentTransaction fragmentTransaction) {
        this(fragmentFactory, classLoader);
        Iterator it = fragmentTransaction.f37860c.iterator();
        while (it.hasNext()) {
            this.f37860c.add(new C2330Op((C2330Op) it.next()));
        }
        this.f37861d = fragmentTransaction.f37861d;
        this.f37862e = fragmentTransaction.f37862e;
        this.f37863f = fragmentTransaction.f37863f;
        this.f37864g = fragmentTransaction.f37864g;
        this.f37865h = fragmentTransaction.f37865h;
        this.f37866i = fragmentTransaction.f37866i;
        this.f37867j = fragmentTransaction.f37867j;
        this.f37868k = fragmentTransaction.f37868k;
        this.f37871n = fragmentTransaction.f37871n;
        this.f37872o = fragmentTransaction.f37872o;
        this.f37869l = fragmentTransaction.f37869l;
        this.f37870m = fragmentTransaction.f37870m;
        if (fragmentTransaction.f37873p != null) {
            ArrayList arrayList = new ArrayList();
            this.f37873p = arrayList;
            arrayList.addAll(fragmentTransaction.f37873p);
        }
        if (fragmentTransaction.f37874q != null) {
            ArrayList arrayList2 = new ArrayList();
            this.f37874q = arrayList2;
            arrayList2.addAll(fragmentTransaction.f37874q);
        }
        this.f37875r = fragmentTransaction.f37875r;
    }

    /* JADX INFO: renamed from: b */
    public FragmentTransaction m31132b(int i3, Fragment fragment) {
        mo30763p(i3, fragment, null, 1);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public FragmentTransaction m31133c(int i3, Fragment fragment, String str) {
        mo30763p(i3, fragment, str, 1);
        return this;
    }

    /* JADX INFO: renamed from: d */
    FragmentTransaction m31134d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return m31133c(viewGroup.getId(), fragment, str);
    }

    /* JADX INFO: renamed from: e */
    public FragmentTransaction m31135e(Fragment fragment, String str) {
        mo30763p(0, fragment, str, 1);
        return this;
    }

    /* JADX INFO: renamed from: f */
    void m31136f(C2330Op c2330Op) {
        this.f37860c.add(c2330Op);
        c2330Op.f37880d = this.f37861d;
        c2330Op.f37881e = this.f37862e;
        c2330Op.f37882f = this.f37863f;
        c2330Op.f37883g = this.f37864g;
    }

    /* JADX INFO: renamed from: g */
    public FragmentTransaction m31137g(View view, String str) {
        if (FragmentTransition.m31150f()) {
            String strM27888O = ViewCompat.m27888O(view);
            if (strM27888O == null) {
                throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
            }
            if (this.f37873p == null) {
                this.f37873p = new ArrayList();
                this.f37874q = new ArrayList();
            } else {
                if (this.f37874q.contains(str)) {
                    throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
                }
                if (this.f37873p.contains(strM27888O)) {
                    throw new IllegalArgumentException("A shared element with the source name '" + strM27888O + "' has already been added to the transaction.");
                }
            }
            this.f37873p.add(strM27888O);
            this.f37874q.add(str);
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public FragmentTransaction m31138h(String str) {
        if (!this.f37867j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f37866i = true;
        this.f37868k = str;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public FragmentTransaction m31139i(Fragment fragment) {
        m31136f(new C2330Op(7, fragment));
        return this;
    }

    /* JADX INFO: renamed from: j */
    public abstract int mo30758j();

    /* JADX INFO: renamed from: k */
    public abstract int mo30759k();

    /* JADX INFO: renamed from: l */
    public abstract void mo30760l();

    /* JADX INFO: renamed from: m */
    public abstract void mo30761m();

    /* JADX INFO: renamed from: n */
    public FragmentTransaction mo30762n(Fragment fragment) {
        m31136f(new C2330Op(6, fragment));
        return this;
    }

    /* JADX INFO: renamed from: o */
    public FragmentTransaction m31140o() {
        if (this.f37866i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f37867j = false;
        return this;
    }

    /* JADX INFO: renamed from: p */
    void mo30763p(int i3, Fragment fragment, String str, int i4) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            FragmentStrictMode.m31240h(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i3 != 0) {
            if (i3 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i5 = fragment.mFragmentId;
            if (i5 != 0 && i5 != i3) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i3);
            }
            fragment.mFragmentId = i3;
            fragment.mContainerId = i3;
        }
        m31136f(new C2330Op(i4, fragment));
    }

    /* JADX INFO: renamed from: q */
    public boolean mo30764q() {
        return this.f37860c.isEmpty();
    }

    /* JADX INFO: renamed from: r */
    public FragmentTransaction mo30765r(Fragment fragment) {
        m31136f(new C2330Op(3, fragment));
        return this;
    }

    /* JADX INFO: renamed from: s */
    public FragmentTransaction m31141s(int i3, Fragment fragment) {
        return m31142t(i3, fragment, null);
    }

    /* JADX INFO: renamed from: t */
    public FragmentTransaction m31142t(int i3, Fragment fragment, String str) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        mo30763p(i3, fragment, str, 2);
        return this;
    }

    /* JADX INFO: renamed from: u */
    public FragmentTransaction m31143u(int i3, int i4, int i5, int i6) {
        this.f37861d = i3;
        this.f37862e = i4;
        this.f37863f = i5;
        this.f37864g = i6;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public FragmentTransaction mo30766v(Fragment fragment, Lifecycle.State state) {
        m31136f(new C2330Op(10, fragment, state));
        return this;
    }

    /* JADX INFO: renamed from: w */
    public FragmentTransaction mo30767w(Fragment fragment) {
        m31136f(new C2330Op(8, fragment));
        return this;
    }

    /* JADX INFO: renamed from: x */
    public FragmentTransaction m31144x(boolean z2) {
        this.f37875r = z2;
        return this;
    }
}
