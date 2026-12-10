package com.google.android.material.search;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.view.BackEventCompat;
import com.google.android.material.R;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.ContextUtils;
import com.google.android.material.internal.FadeThroughDrawable;
import com.google.android.material.internal.ToolbarUtils;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MaterialBackHandler;
import com.google.android.material.motion.MaterialBackOrchestrator;
import com.google.android.material.motion.MaterialMainContainerBackHelper;
import com.google.android.material.shape.MaterialShapeUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.AttachedBehavior, MaterialBackHandler {

    /* JADX INFO: renamed from: B */
    private static final int f84162B = R.style.f81610z;

    /* JADX INFO: renamed from: A */
    private Map f84163A;

    /* JADX INFO: renamed from: b */
    final ClippableRoundedCornerLayout f84164b;

    /* JADX INFO: renamed from: c */
    final View f84165c;

    /* JADX INFO: renamed from: d */
    final View f84166d;

    /* JADX INFO: renamed from: f */
    final FrameLayout f84167f;

    /* JADX INFO: renamed from: g */
    final MaterialToolbar f84168g;

    /* JADX INFO: renamed from: h */
    final TextView f84169h;

    /* JADX INFO: renamed from: i */
    final EditText f84170i;

    /* JADX INFO: renamed from: j */
    final ImageButton f84171j;

    /* JADX INFO: renamed from: k */
    final TouchObserverFrameLayout f84172k;

    /* JADX INFO: renamed from: l */
    private final boolean f84173l;

    /* JADX INFO: renamed from: m */
    private final SearchViewAnimationHelper f84174m;

    /* JADX INFO: renamed from: n */
    private final MaterialBackOrchestrator f84175n;

    /* JADX INFO: renamed from: o */
    private final boolean f84176o;

    /* JADX INFO: renamed from: p */
    private final ElevationOverlayProvider f84177p;

    /* JADX INFO: renamed from: q */
    private final Set f84178q;

    /* JADX INFO: renamed from: r */
    private SearchBar f84179r;

    /* JADX INFO: renamed from: s */
    private int f84180s;

    /* JADX INFO: renamed from: t */
    private boolean f84181t;

    /* JADX INFO: renamed from: u */
    private boolean f84182u;

    /* JADX INFO: renamed from: v */
    private boolean f84183v;

    /* JADX INFO: renamed from: w */
    private final int f84184w;

    /* JADX INFO: renamed from: x */
    private boolean f84185x;

    /* JADX INFO: renamed from: y */
    private boolean f84186y;

    /* JADX INFO: renamed from: z */
    private TransitionState f84187z;

    /* JADX INFO: renamed from: com.google.android.material.search.SearchView$1 */
    /* JADX INFO: loaded from: classes12.dex */
    class C107621 implements TextWatcher {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ SearchView f84188b;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
            this.f84188b.f84171j.setVisibility(charSequence.length() > 0 ? 0 : 8);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class Behavior extends CoordinatorLayout.Behavior<SearchView> {
        public Behavior() {
        }

        public Behavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public boolean mo26283n(CoordinatorLayout coordinatorLayout, SearchView searchView, View view) {
            if (searchView.m77426r() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.search.SearchView.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: d */
        String f84189d;

        /* JADX INFO: renamed from: f */
        int f84190f;

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f84189d = parcel.readString();
            this.f84190f = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeString(this.f84189d);
            parcel.writeInt(this.f84190f);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public interface TransitionListener {
        /* JADX INFO: renamed from: a */
        void m77434a(SearchView searchView, TransitionState transitionState, TransitionState transitionState2);
    }

    /* JADX INFO: loaded from: classes11.dex */
    public enum TransitionState {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    /* JADX INFO: renamed from: A */
    private void m77405A(ViewGroup viewGroup, boolean z2) {
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt != this) {
                if (childAt.findViewById(this.f84164b.getId()) != null) {
                    m77405A((ViewGroup) childAt, z2);
                } else if (z2) {
                    this.f84163A.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    ViewCompat.m27873G0(childAt, 4);
                } else {
                    Map map = this.f84163A;
                    if (map != null && map.containsKey(childAt)) {
                        ViewCompat.m27873G0(childAt, ((Integer) this.f84163A.get(childAt)).intValue());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: B */
    private void m77406B(TransitionState transitionState) {
        if (this.f84179r == null || !this.f84176o) {
            return;
        }
        if (transitionState.equals(TransitionState.SHOWN)) {
            this.f84175n.m77080c();
        } else if (transitionState.equals(TransitionState.HIDDEN)) {
            this.f84175n.m77082f();
        }
    }

    /* JADX INFO: renamed from: C */
    private void m77407C() {
        MaterialToolbar materialToolbar = this.f84168g;
        if (materialToolbar == null || m77413q(materialToolbar)) {
            return;
        }
        int defaultNavigationIconResource = getDefaultNavigationIconResource();
        if (this.f84179r == null) {
            this.f84168g.setNavigationIcon(defaultNavigationIconResource);
            return;
        }
        Drawable drawableM27199r = DrawableCompat.m27199r(AppCompatResources.m875b(getContext(), defaultNavigationIconResource).mutate());
        if (this.f84168g.getNavigationIconTint() != null) {
            DrawableCompat.m27195n(drawableM27199r, this.f84168g.getNavigationIconTint().intValue());
        }
        this.f84168g.setNavigationIcon(new FadeThroughDrawable(this.f84179r.getNavigationIcon(), drawableM27199r));
        m77408D();
    }

    /* JADX INFO: renamed from: D */
    private void m77408D() {
        ImageButton imageButtonM77024e = ToolbarUtils.m77024e(this.f84168g);
        if (imageButtonM77024e == null) {
            return;
        }
        int i3 = this.f84164b.getVisibility() == 0 ? 1 : 0;
        Drawable drawableM27198q = DrawableCompat.m27198q(imageButtonM77024e.getDrawable());
        if (drawableM27198q instanceof DrawerArrowDrawable) {
            ((DrawerArrowDrawable) drawableM27198q).setProgress(i3);
        }
        if (drawableM27198q instanceof FadeThroughDrawable) {
            ((FadeThroughDrawable) drawableM27198q).m76888a(i3);
        }
    }

    @Nullable
    private Window getActivityWindow() {
        Activity activityM76877a = ContextUtils.m76877a(getContext());
        if (activityM76877a == null) {
            return null;
        }
        return activityM76877a.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f84179r;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(R.dimen.f81319I);
    }

    @Px
    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: o */
    private boolean m77412o() {
        return this.f84187z.equals(TransitionState.HIDDEN) || this.f84187z.equals(TransitionState.HIDING);
    }

    /* JADX INFO: renamed from: q */
    private boolean m77413q(Toolbar toolbar) {
        return DrawableCompat.m27198q(toolbar.getNavigationIcon()) instanceof DrawerArrowDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public /* synthetic */ void m77414s() {
        this.f84170i.clearFocus();
        SearchBar searchBar = this.f84179r;
        if (searchBar != null) {
            searchBar.requestFocus();
        }
        ViewUtils.m77049n(this.f84170i, this.f84185x);
    }

    private void setStatusBarSpacerEnabledInternal(boolean z2) {
        this.f84166d.setVisibility(z2 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f3) {
        ElevationOverlayProvider elevationOverlayProvider = this.f84177p;
        if (elevationOverlayProvider == null || this.f84165c == null) {
            return;
        }
        this.f84165c.setBackgroundColor(elevationOverlayProvider.m76571c(this.f84184w, f3));
    }

    private void setUpHeaderLayout(int i3) {
        if (i3 != -1) {
            m77420j(LayoutInflater.from(getContext()).inflate(i3, (ViewGroup) this.f84167f, false));
        }
    }

    private void setUpStatusBarSpacer(@Px int i3) {
        if (this.f84166d.getLayoutParams().height != i3) {
            this.f84166d.getLayoutParams().height = i3;
            this.f84166d.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void m77415t() {
        if (this.f84170i.requestFocus()) {
            this.f84170i.sendAccessibilityEvent(8);
        }
        ViewUtils.m77057v(this.f84170i, this.f84185x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public /* synthetic */ void m77416u(View view) {
        m77429z();
    }

    /* JADX INFO: renamed from: x */
    private void m77417x(TransitionState transitionState, boolean z2) {
        if (this.f84187z.equals(transitionState)) {
            return;
        }
        if (z2) {
            if (transitionState == TransitionState.SHOWN) {
                setModalForAccessibility(true);
            } else if (transitionState == TransitionState.HIDDEN) {
                setModalForAccessibility(false);
            }
        }
        TransitionState transitionState2 = this.f84187z;
        this.f84187z = transitionState;
        Iterator it = new LinkedHashSet(this.f84178q).iterator();
        while (it.hasNext()) {
            ((TransitionListener) it.next()).m77434a(this, transitionState2, transitionState);
        }
        m77406B(transitionState);
    }

    /* JADX INFO: renamed from: y */
    private void m77418y() {
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
    }

    /* JADX INFO: renamed from: E */
    public void m77419E() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f84180s = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (this.f84173l) {
            this.f84172k.addView(view, i3, layoutParams);
        } else {
            super.addView(view, i3, layoutParams);
        }
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: b */
    public void mo75244b(BackEventCompat backEventCompat) {
        if (m77412o() || this.f84179r == null) {
            return;
        }
        this.f84174m.m77488a0(backEventCompat);
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: c */
    public void mo75245c(BackEventCompat backEventCompat) {
        if (m77412o() || this.f84179r == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.f84174m.m77489f0(backEventCompat);
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: d */
    public void mo75247d() {
        if (m77412o()) {
            return;
        }
        BackEventCompat backEventCompatM77485S = this.f84174m.m77485S();
        if (Build.VERSION.SDK_INT < 34 || this.f84179r == null || backEventCompatM77485S == null) {
            m77422l();
        } else {
            this.f84174m.m77491p();
        }
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: e */
    public void mo75248e() {
        if (m77412o() || this.f84179r == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.f84174m.m77490o();
    }

    @VisibleForTesting
    MaterialMainContainerBackHelper getBackHelper() {
        return this.f84174m.m77492r();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public CoordinatorLayout.Behavior<SearchView> getBehavior() {
        return new Behavior();
    }

    @NonNull
    public TransitionState getCurrentTransitionState() {
        return this.f84187z;
    }

    @DrawableRes
    @RestrictTo
    protected int getDefaultNavigationIconResource() {
        return R.drawable.ic_arrow_back_black_24;
    }

    @NonNull
    public EditText getEditText() {
        return this.f84170i;
    }

    @Nullable
    public CharSequence getHint() {
        return this.f84170i.getHint();
    }

    @NonNull
    public TextView getSearchPrefix() {
        return this.f84169h;
    }

    @Nullable
    public CharSequence getSearchPrefixText() {
        return this.f84169h.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f84180s;
    }

    @NonNull
    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f84170i.getText();
    }

    @NonNull
    public Toolbar getToolbar() {
        return this.f84168g;
    }

    /* JADX INFO: renamed from: j */
    public void m77420j(View view) {
        this.f84167f.addView(view);
        this.f84167f.setVisibility(0);
    }

    /* JADX INFO: renamed from: k */
    public void m77421k() {
        this.f84170i.post(new Runnable() { // from class: com.google.android.material.search.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f84220b.m77414s();
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public void m77422l() {
        if (this.f84187z.equals(TransitionState.HIDDEN) || this.f84187z.equals(TransitionState.HIDING)) {
            return;
        }
        this.f84174m.m77484M();
    }

    /* JADX INFO: renamed from: m */
    boolean m77423m() {
        return this.f84180s == 48;
    }

    /* JADX INFO: renamed from: n */
    public boolean m77424n() {
        return this.f84181t;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m77590e(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        m77419E();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        setText(savedState.f84189d);
        setVisible(savedState.f84190f == 0);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable text = getText();
        savedState.f84189d = text == null ? null : text.toString();
        savedState.f84190f = this.f84164b.getVisibility();
        return savedState;
    }

    /* JADX INFO: renamed from: p */
    public boolean m77425p() {
        return this.f84182u;
    }

    /* JADX INFO: renamed from: r */
    public boolean m77426r() {
        return this.f84179r != null;
    }

    public void setAnimatedNavigationIcon(boolean z2) {
        this.f84181t = z2;
    }

    public void setAutoShowKeyboard(boolean z2) {
        this.f84183v = z2;
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f3) {
        super.setElevation(f3);
        setUpBackgroundViewElevationOverlay(f3);
    }

    public void setHint(@StringRes int i3) {
        this.f84170i.setHint(i3);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        this.f84170i.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z2) {
        this.f84182u = z2;
    }

    public void setModalForAccessibility(boolean z2) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z2) {
            this.f84163A = new HashMap(viewGroup.getChildCount());
        }
        m77405A(viewGroup, z2);
        if (z2) {
            return;
        }
        this.f84163A = null;
    }

    public void setOnMenuItemClickListener(@Nullable Toolbar.OnMenuItemClickListener onMenuItemClickListener) {
        this.f84168g.setOnMenuItemClickListener(onMenuItemClickListener);
    }

    public void setSearchPrefixText(@Nullable CharSequence charSequence) {
        this.f84169h.setText(charSequence);
        this.f84169h.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @RestrictTo
    public void setStatusBarSpacerEnabled(boolean z2) {
        this.f84186y = true;
        setStatusBarSpacerEnabledInternal(z2);
    }

    public void setText(@StringRes int i3) {
        this.f84170i.setText(i3);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(@Nullable CharSequence charSequence) {
        this.f84170i.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z2) {
        this.f84168g.setTouchscreenBlocksFocus(z2);
    }

    void setTransitionState(@NonNull TransitionState transitionState) {
        m77417x(transitionState, true);
    }

    @RestrictTo
    public void setUseWindowInsetsController(boolean z2) {
        this.f84185x = z2;
    }

    public void setVisible(boolean z2) {
        boolean z3 = this.f84164b.getVisibility() == 0;
        this.f84164b.setVisibility(z2 ? 0 : 8);
        m77408D();
        m77417x(z2 ? TransitionState.SHOWN : TransitionState.HIDDEN, z3 != z2);
    }

    public void setupWithSearchBar(@Nullable SearchBar searchBar) {
        this.f84179r = searchBar;
        this.f84174m.m77486X(searchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.search.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f84218b.m77416u(view);
                }
            });
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new Runnable() { // from class: com.google.android.material.search.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f84219b.m77429z();
                        }
                    });
                    this.f84170i.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        m77407C();
        m77418y();
        m77406B(getCurrentTransitionState());
    }

    /* JADX INFO: renamed from: v */
    public void m77427v() {
        this.f84170i.postDelayed(new Runnable() { // from class: com.google.android.material.search.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f84217b.m77415t();
            }
        }, 100L);
    }

    /* JADX INFO: renamed from: w */
    void m77428w() {
        if (this.f84183v) {
            m77427v();
        }
    }

    /* JADX INFO: renamed from: z */
    public void m77429z() {
        if (this.f84187z.equals(TransitionState.SHOWN) || this.f84187z.equals(TransitionState.SHOWING)) {
            return;
        }
        this.f84174m.m77487Z();
    }
}
