package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.fragment.R;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.ViewModelStoreOwner;
import com.json.C14170v8;

/* JADX INFO: loaded from: classes14.dex */
class FragmentStateManager {

    /* JADX INFO: renamed from: a */
    private final FragmentLifecycleCallbacksDispatcher f37826a;

    /* JADX INFO: renamed from: b */
    private final FragmentStore f37827b;

    /* JADX INFO: renamed from: c */
    private final Fragment f37828c;

    /* JADX INFO: renamed from: d */
    private boolean f37829d = false;

    /* JADX INFO: renamed from: e */
    private int f37830e = -1;

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentStateManager$2 */
    /* JADX INFO: loaded from: classes12.dex */
    static /* synthetic */ class C23282 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f37833a;

        static {
            int[] iArr = new int[Lifecycle.State.values().length];
            f37833a = iArr;
            try {
                iArr[Lifecycle.State.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37833a[Lifecycle.State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37833a[Lifecycle.State.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37833a[Lifecycle.State.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, Fragment fragment) {
        this.f37826a = fragmentLifecycleCallbacksDispatcher;
        this.f37827b = fragmentStore;
        this.f37828c = fragment;
    }

    FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, Fragment fragment, Bundle bundle) {
        this.f37826a = fragmentLifecycleCallbacksDispatcher;
        this.f37827b = fragmentStore;
        this.f37828c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }

    FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, ClassLoader classLoader, FragmentFactory fragmentFactory, Bundle bundle) {
        this.f37826a = fragmentLifecycleCallbacksDispatcher;
        this.f37827b = fragmentStore;
        Fragment fragmentM31074a = ((FragmentState) bundle.getParcelable("state")).m31074a(fragmentFactory, classLoader);
        this.f37828c = fragmentM31074a;
        fragmentM31074a.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        fragmentM31074a.setArguments(bundle2);
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentM31074a);
        }
    }

    /* JADX INFO: renamed from: l */
    private boolean m31077l(View view) {
        if (view == this.f37828c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f37828c.mView) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    void m31078a() {
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f37828c);
        }
        Bundle bundle = this.f37828c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f37828c.performActivityCreated(bundle2);
        this.f37826a.m30878a(this.f37828c, bundle2, false);
    }

    /* JADX INFO: renamed from: b */
    void m31079b() {
        Fragment fragmentM30925p0 = FragmentManager.m30925p0(this.f37828c.mContainer);
        Fragment parentFragment = this.f37828c.getParentFragment();
        if (fragmentM30925p0 != null && !fragmentM30925p0.equals(parentFragment)) {
            Fragment fragment = this.f37828c;
            FragmentStrictMode.m31249q(fragment, fragmentM30925p0, fragment.mContainerId);
        }
        int iM31111j = this.f37827b.m31111j(this.f37828c);
        Fragment fragment2 = this.f37828c;
        fragment2.mContainer.addView(fragment2.mView, iM31111j);
    }

    /* JADX INFO: renamed from: c */
    void m31080c() {
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f37828c);
        }
        Fragment fragment = this.f37828c;
        Fragment fragment2 = fragment.mTarget;
        FragmentStateManager fragmentStateManagerM31115n = null;
        if (fragment2 != null) {
            FragmentStateManager fragmentStateManagerM31115n2 = this.f37827b.m31115n(fragment2.mWho);
            if (fragmentStateManagerM31115n2 == null) {
                throw new IllegalStateException("Fragment " + this.f37828c + " declared target fragment " + this.f37828c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f37828c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            fragmentStateManagerM31115n = fragmentStateManagerM31115n2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (fragmentStateManagerM31115n = this.f37827b.m31115n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f37828c + " declared target fragment " + this.f37828c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (fragmentStateManagerM31115n != null) {
            fragmentStateManagerM31115n.m31089m();
        }
        Fragment fragment4 = this.f37828c;
        fragment4.mHost = fragment4.mFragmentManager.m30946C0();
        Fragment fragment5 = this.f37828c;
        fragment5.mParentFragment = fragment5.mFragmentManager.m30955F0();
        this.f37826a.m30884g(this.f37828c, false);
        this.f37828c.performAttach();
        this.f37826a.m30879b(this.f37828c, false);
    }

    /* JADX INFO: renamed from: d */
    int m31081d() {
        Fragment fragment = this.f37828c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f37830e;
        int i3 = C23282.f37833a[fragment.mMaxState.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i3 != 3) {
                iMin = i3 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment2 = this.f37828c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.f37830e, 2);
                View view = this.f37828c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f37830e < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        if (!this.f37828c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment3 = this.f37828c;
        ViewGroup viewGroup = fragment3.mContainer;
        SpecialEffectsController.Operation.LifecycleImpact lifecycleImpactM31207p = viewGroup != null ? SpecialEffectsController.m31197r(viewGroup, fragment3.getParentFragmentManager()).m31207p(this) : null;
        if (lifecycleImpactM31207p == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (lifecycleImpactM31207p == SpecialEffectsController.Operation.LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment4 = this.f37828c;
            if (fragment4.mRemoving) {
                iMin = fragment4.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment5 = this.f37828c;
        if (fragment5.mDeferStart && fragment5.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f37828c);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: e */
    void m31082e() {
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f37828c);
        }
        Bundle bundle = this.f37828c.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.f37828c;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
        } else {
            this.f37826a.m30885h(fragment, bundle2, false);
            this.f37828c.performCreate(bundle2);
            this.f37826a.m30880c(this.f37828c, bundle2, false);
        }
    }

    /* JADX INFO: renamed from: f */
    void m31083f() {
        String resourceName;
        if (this.f37828c.mFromLayout) {
            return;
        }
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f37828c);
        }
        Bundle bundle = this.f37828c.mSavedFragmentState;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = this.f37828c.performGetLayoutInflater(bundle2);
        Fragment fragment = this.f37828c;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i3 = fragment.mContainerId;
            if (i3 != 0) {
                if (i3 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f37828c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.m31034w0().mo30818c(this.f37828c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f37828c;
                    if (!fragment2.mRestored) {
                        try {
                            resourceName = fragment2.getResources().getResourceName(this.f37828c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f37828c.mContainerId) + " (" + resourceName + ") for fragment " + this.f37828c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    FragmentStrictMode.m31248p(this.f37828c, viewGroup);
                }
            }
        }
        Fragment fragment3 = this.f37828c;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, bundle2);
        if (this.f37828c.mView != null) {
            if (FragmentManager.m30899P0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f37828c);
            }
            this.f37828c.mView.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f37828c;
            fragment4.mView.setTag(R.id.f37596a, fragment4);
            if (viewGroup != null) {
                m31079b();
            }
            Fragment fragment5 = this.f37828c;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            if (ViewCompat.m27908Y(this.f37828c.mView)) {
                ViewCompat.m27950s0(this.f37828c.mView);
            } else {
                final View view = this.f37828c.mView;
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.fragment.app.FragmentStateManager.1
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View view2) {
                        view.removeOnAttachStateChangeListener(this);
                        ViewCompat.m27950s0(view);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View view2) {
                    }
                });
            }
            this.f37828c.performViewCreated();
            FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.f37826a;
            Fragment fragment6 = this.f37828c;
            fragmentLifecycleCallbacksDispatcher.m30890m(fragment6, fragment6.mView, bundle2, false);
            int visibility = this.f37828c.mView.getVisibility();
            this.f37828c.setPostOnViewCreatedAlpha(this.f37828c.mView.getAlpha());
            Fragment fragment7 = this.f37828c;
            if (fragment7.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment7.mView.findFocus();
                if (viewFindFocus != null) {
                    this.f37828c.setFocusedView(viewFindFocus);
                    if (FragmentManager.m30899P0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f37828c);
                    }
                }
                this.f37828c.mView.setAlpha(0.0f);
            }
        }
        this.f37828c.mState = 2;
    }

    /* JADX INFO: renamed from: g */
    void m31084g() {
        Fragment fragmentM31107f;
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f37828c);
        }
        Fragment fragment = this.f37828c;
        boolean zIsChangingConfigurations = true;
        boolean z2 = fragment.mRemoving && !fragment.isInBackStack();
        if (z2) {
            Fragment fragment2 = this.f37828c;
            if (!fragment2.mBeingSaved) {
                this.f37827b.m31101B(fragment2.mWho, null);
            }
        }
        if (!z2 && !this.f37827b.m31117p().m31070t(this.f37828c)) {
            String str = this.f37828c.mTargetWho;
            if (str != null && (fragmentM31107f = this.f37827b.m31107f(str)) != null && fragmentM31107f.mRetainInstance) {
                this.f37828c.mTarget = fragmentM31107f;
            }
            this.f37828c.mState = 0;
            return;
        }
        FragmentHostCallback<?> fragmentHostCallback = this.f37828c.mHost;
        if (fragmentHostCallback instanceof ViewModelStoreOwner) {
            zIsChangingConfigurations = this.f37827b.m31117p().m31067q();
        } else if (fragmentHostCallback.m30869f() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) fragmentHostCallback.m30869f()).isChangingConfigurations();
        }
        if ((z2 && !this.f37828c.mBeingSaved) || zIsChangingConfigurations) {
            this.f37827b.m31117p().m31061h(this.f37828c, false);
        }
        this.f37828c.performDestroy();
        this.f37826a.m30881d(this.f37828c, false);
        for (FragmentStateManager fragmentStateManager : this.f37827b.m31112k()) {
            if (fragmentStateManager != null) {
                Fragment fragmentM31088k = fragmentStateManager.m31088k();
                if (this.f37828c.mWho.equals(fragmentM31088k.mTargetWho)) {
                    fragmentM31088k.mTarget = this.f37828c;
                    fragmentM31088k.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f37828c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f37827b.m31107f(str2);
        }
        this.f37827b.m31120s(this);
    }

    /* JADX INFO: renamed from: h */
    void m31085h() {
        View view;
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f37828c);
        }
        Fragment fragment = this.f37828c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f37828c.performDestroyView();
        this.f37826a.m30891n(this.f37828c, false);
        Fragment fragment2 = this.f37828c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.mo31384o(null);
        this.f37828c.mInLayout = false;
    }

    /* JADX INFO: renamed from: i */
    void m31086i() {
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f37828c);
        }
        this.f37828c.performDetach();
        this.f37826a.m30882e(this.f37828c, false);
        Fragment fragment = this.f37828c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f37827b.m31117p().m31070t(this.f37828c)) {
            return;
        }
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f37828c);
        }
        this.f37828c.initState();
    }

    /* JADX INFO: renamed from: j */
    void m31087j() {
        Fragment fragment = this.f37828c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManager.m30899P0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f37828c);
            }
            Bundle bundle = this.f37828c.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.f37828c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle2), null, bundle2);
            View view = this.f37828c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f37828c;
                fragment3.mView.setTag(R.id.f37596a, fragment3);
                Fragment fragment4 = this.f37828c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f37828c.performViewCreated();
                FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.f37826a;
                Fragment fragment5 = this.f37828c;
                fragmentLifecycleCallbacksDispatcher.m30890m(fragment5, fragment5.mView, bundle2, false);
                this.f37828c.mState = 2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    Fragment m31088k() {
        return this.f37828c;
    }

    /* JADX INFO: renamed from: m */
    void m31089m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f37829d) {
            if (FragmentManager.m30899P0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + m31088k());
                return;
            }
            return;
        }
        try {
            this.f37829d = true;
            boolean z2 = false;
            while (true) {
                int iM31081d = m31081d();
                Fragment fragment = this.f37828c;
                int i3 = fragment.mState;
                if (iM31081d == i3) {
                    if (!z2 && i3 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f37828c.mBeingSaved) {
                        if (FragmentManager.m30899P0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f37828c);
                        }
                        this.f37827b.m31117p().m31061h(this.f37828c, true);
                        this.f37827b.m31120s(this);
                        if (FragmentManager.m30899P0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f37828c);
                        }
                        this.f37828c.initState();
                    }
                    Fragment fragment2 = this.f37828c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            SpecialEffectsController specialEffectsControllerM31197r = SpecialEffectsController.m31197r(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f37828c.mHidden) {
                                specialEffectsControllerM31197r.m31201g(this);
                            } else {
                                specialEffectsControllerM31197r.m31203i(this);
                            }
                        }
                        Fragment fragment3 = this.f37828c;
                        FragmentManager fragmentManager = fragment3.mFragmentManager;
                        if (fragmentManager != null) {
                            fragmentManager.m30977N0(fragment3);
                        }
                        Fragment fragment4 = this.f37828c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f37828c.mChildFragmentManager.m30973M();
                    }
                    return;
                }
                if (iM31081d <= i3) {
                    switch (i3 - 1) {
                        case -1:
                            m31086i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f37827b.m31118q(fragment.mWho) == null) {
                                this.f37827b.m31101B(this.f37828c.mWho, m31094r());
                            }
                            m31084g();
                            break;
                        case 1:
                            m31085h();
                            this.f37828c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManager.m30899P0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f37828c);
                            }
                            Fragment fragment5 = this.f37828c;
                            if (fragment5.mBeingSaved) {
                                this.f37827b.m31101B(fragment5.mWho, m31094r());
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                m31095s();
                            }
                            Fragment fragment6 = this.f37828c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                SpecialEffectsController.m31197r(viewGroup2, fragment6.getParentFragmentManager()).m31202h(this);
                            }
                            this.f37828c.mState = 3;
                            break;
                        case 4:
                            m31098v();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            m31090n();
                            break;
                    }
                } else {
                    switch (i3 + 1) {
                        case 0:
                            m31080c();
                            break;
                        case 1:
                            m31082e();
                            break;
                        case 2:
                            m31087j();
                            m31083f();
                            break;
                        case 3:
                            m31078a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                SpecialEffectsController.m31197r(viewGroup3, fragment.getParentFragmentManager()).m31200f(SpecialEffectsController.Operation.State.m31229c(this.f37828c.mView.getVisibility()), this);
                            }
                            this.f37828c.mState = 4;
                            break;
                        case 5:
                            m31097u();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            m31092p();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.f37829d = false;
        }
    }

    /* JADX INFO: renamed from: n */
    void m31090n() {
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f37828c);
        }
        this.f37828c.performPause();
        this.f37826a.m30883f(this.f37828c, false);
    }

    /* JADX INFO: renamed from: o */
    void m31091o(ClassLoader classLoader) {
        Bundle bundle = this.f37828c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f37828c.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            this.f37828c.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        Fragment fragment = this.f37828c;
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
        Fragment fragment2 = this.f37828c;
        fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
        FragmentState fragmentState = (FragmentState) this.f37828c.mSavedFragmentState.getParcelable("state");
        if (fragmentState != null) {
            Fragment fragment3 = this.f37828c;
            fragment3.mTargetWho = fragmentState.f37823n;
            fragment3.mTargetRequestCode = fragmentState.f37824o;
            Boolean bool = fragment3.mSavedUserVisibleHint;
            if (bool != null) {
                fragment3.mUserVisibleHint = bool.booleanValue();
                this.f37828c.mSavedUserVisibleHint = null;
            } else {
                fragment3.mUserVisibleHint = fragmentState.f37825p;
            }
        }
        Fragment fragment4 = this.f37828c;
        if (fragment4.mUserVisibleHint) {
            return;
        }
        fragment4.mDeferStart = true;
    }

    /* JADX INFO: renamed from: p */
    void m31092p() {
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f37828c);
        }
        View focusedView = this.f37828c.getFocusedView();
        if (focusedView != null && m31077l(focusedView)) {
            boolean zRequestFocus = focusedView.requestFocus();
            if (FragmentManager.m30899P0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(focusedView);
                sb.append(" ");
                sb.append(zRequestFocus ? "succeeded" : C14170v8.h.f104200t);
                sb.append(" on Fragment ");
                sb.append(this.f37828c);
                sb.append(" resulting in focused view ");
                sb.append(this.f37828c.mView.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f37828c.setFocusedView(null);
        this.f37828c.performResume();
        this.f37826a.m30886i(this.f37828c, false);
        this.f37827b.m31101B(this.f37828c.mWho, null);
        Fragment fragment = this.f37828c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    /* JADX INFO: renamed from: q */
    Fragment.SavedState m31093q() {
        if (this.f37828c.mState > -1) {
            return new Fragment.SavedState(m31094r());
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    Bundle m31094r() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.f37828c;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(this.f37828c));
        if (this.f37828c.mState > -1) {
            Bundle bundle3 = new Bundle();
            this.f37828c.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f37826a.m30887j(this.f37828c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f37828c.mSavedStateRegistryController.m40663e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleM30904X0 = this.f37828c.mChildFragmentManager.m30904X0();
            if (!bundleM30904X0.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleM30904X0);
            }
            if (this.f37828c.mView != null) {
                m31095s();
            }
            SparseArray<Parcelable> sparseArray = this.f37828c.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f37828c.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f37828c.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: s */
    void m31095s() {
        if (this.f37828c.mView == null) {
            return;
        }
        if (FragmentManager.m30899P0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f37828c + " with view " + this.f37828c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f37828c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f37828c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f37828c.mViewLifecycleOwner.m31178e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f37828c.mSavedViewRegistryState = bundle;
    }

    /* JADX INFO: renamed from: t */
    void m31096t(int i3) {
        this.f37830e = i3;
    }

    /* JADX INFO: renamed from: u */
    void m31097u() {
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f37828c);
        }
        this.f37828c.performStart();
        this.f37826a.m30888k(this.f37828c, false);
    }

    /* JADX INFO: renamed from: v */
    void m31098v() {
        if (FragmentManager.m30899P0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f37828c);
        }
        this.f37828c.performStop();
        this.f37826a.m30889l(this.f37828c, false);
    }
}
