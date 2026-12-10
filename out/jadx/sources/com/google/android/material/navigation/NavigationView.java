package com.google.android.material.navigation;

import android.R;
import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.view.BackEventCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.canvas.CanvasCompat;
import com.google.android.material.internal.ContextUtils;
import com.google.android.material.internal.NavigationMenu;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.WindowUtils;
import com.google.android.material.motion.MaterialBackHandler;
import com.google.android.material.motion.MaterialBackOrchestrator;
import com.google.android.material.motion.MaterialSideContainerBackHelper;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeableDelegate;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public class NavigationView extends ScrimInsetsFrameLayout implements MaterialBackHandler {

    /* JADX INFO: renamed from: j */
    private final NavigationMenu f83937j;

    /* JADX INFO: renamed from: k */
    private final NavigationMenuPresenter f83938k;

    /* JADX INFO: renamed from: l */
    OnNavigationItemSelectedListener f83939l;

    /* JADX INFO: renamed from: m */
    private final int f83940m;

    /* JADX INFO: renamed from: n */
    private final int[] f83941n;

    /* JADX INFO: renamed from: o */
    private MenuInflater f83942o;

    /* JADX INFO: renamed from: p */
    private ViewTreeObserver.OnGlobalLayoutListener f83943p;

    /* JADX INFO: renamed from: q */
    private boolean f83944q;

    /* JADX INFO: renamed from: r */
    private boolean f83945r;

    /* JADX INFO: renamed from: s */
    private int f83946s;

    /* JADX INFO: renamed from: t */
    private final boolean f83947t;

    /* JADX INFO: renamed from: u */
    private final int f83948u;

    /* JADX INFO: renamed from: v */
    private final ShapeableDelegate f83949v;

    /* JADX INFO: renamed from: w */
    private final MaterialSideContainerBackHelper f83950w;

    /* JADX INFO: renamed from: x */
    private final MaterialBackOrchestrator f83951x;

    /* JADX INFO: renamed from: y */
    private final DrawerLayout.DrawerListener f83952y;

    /* JADX INFO: renamed from: z */
    private static final int[] f83936z = {R.attr.state_checked};

    /* JADX INFO: renamed from: A */
    private static final int[] f83934A = {-16842910};

    /* JADX INFO: renamed from: B */
    private static final int f83935B = com.google.android.material.R.style.f81603s;

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class C107231 extends DrawerLayout.SimpleDrawerListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ NavigationView f83953a;

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* JADX INFO: renamed from: a */
        public void mo540a(View view) {
            NavigationView navigationView = this.f83953a;
            if (view == navigationView) {
                final MaterialBackOrchestrator materialBackOrchestrator = navigationView.f83951x;
                Objects.requireNonNull(materialBackOrchestrator);
                view.post(new Runnable() { // from class: com.google.android.material.navigation.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        materialBackOrchestrator.m77081e();
                    }
                });
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        /* JADX INFO: renamed from: b */
        public void mo541b(View view) {
            NavigationView navigationView = this.f83953a;
            if (view == navigationView) {
                navigationView.f83951x.m77082f();
                this.f83953a.m77189p();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$2 */
    /* JADX INFO: loaded from: classes8.dex */
    class C107242 implements MenuBuilder.Callback {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ NavigationView f83954b;

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* JADX INFO: renamed from: a */
        public boolean mo699a(MenuBuilder menuBuilder, MenuItem menuItem) {
            OnNavigationItemSelectedListener onNavigationItemSelectedListener = this.f83954b.f83939l;
            return onNavigationItemSelectedListener != null && onNavigationItemSelectedListener.m77194a(menuItem);
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* JADX INFO: renamed from: b */
        public void mo700b(MenuBuilder menuBuilder) {
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.navigation.NavigationView$3 */
    /* JADX INFO: loaded from: classes4.dex */
    class ViewTreeObserverOnGlobalLayoutListenerC107253 implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ NavigationView f83955b;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = this.f83955b;
            navigationView.getLocationOnScreen(navigationView.f83941n);
            boolean z2 = true;
            boolean z3 = this.f83955b.f83941n[1] == 0;
            this.f83955b.f83938k.m76918A(z3);
            NavigationView navigationView2 = this.f83955b;
            navigationView2.setDrawTopInsetForeground(z3 && navigationView2.m77193n());
            this.f83955b.setDrawLeftInsetForeground(this.f83955b.f83941n[0] == 0 || this.f83955b.f83941n[0] + this.f83955b.getWidth() == 0);
            Activity activityM76877a = ContextUtils.m76877a(this.f83955b.getContext());
            if (activityM76877a != null) {
                Rect rectM77060a = WindowUtils.m77060a(activityM76877a);
                boolean z4 = rectM77060a.height() - this.f83955b.getHeight() == this.f83955b.f83941n[1];
                boolean z5 = Color.alpha(activityM76877a.getWindow().getNavigationBarColor()) != 0;
                NavigationView navigationView3 = this.f83955b;
                navigationView3.setDrawBottomInsetForeground(z4 && z5 && navigationView3.m77192m());
                if (rectM77060a.width() != this.f83955b.f83941n[0] && rectM77060a.width() - this.f83955b.getWidth() != this.f83955b.f83941n[0]) {
                    z2 = false;
                }
                this.f83955b.setDrawRightInsetForeground(z2);
            }
        }
    }

    public interface OnNavigationItemSelectedListener {
        /* JADX INFO: renamed from: a */
        boolean m77194a(MenuItem menuItem);
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.navigation.NavigationView.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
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
        public Bundle f83956d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f83956d = parcel.readBundle(classLoader);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeBundle(this.f83956d);
        }
    }

    private MenuInflater getMenuInflater() {
        if (this.f83942o == null) {
            this.f83942o = new SupportMenuInflater(getContext());
        }
        return this.f83942o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public /* synthetic */ void m77188o(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m77189p() {
        if (!this.f83947t || this.f83946s == 0) {
            return;
        }
        this.f83946s = 0;
        m77190q(getWidth(), getHeight());
    }

    /* JADX INFO: renamed from: q */
    private void m77190q(int i3, int i4) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof DrawerLayout.LayoutParams)) {
            if ((this.f83946s > 0 || this.f83947t) && (getBackground() instanceof MaterialShapeDrawable)) {
                boolean z2 = GravityCompat.m27752b(((DrawerLayout.LayoutParams) getLayoutParams()).f37233a, ViewCompat.m27870F(this)) == 3;
                MaterialShapeDrawable materialShapeDrawable = (MaterialShapeDrawable) getBackground();
                ShapeAppearanceModel.Builder builderM77642o = materialShapeDrawable.getShapeAppearanceModel().m77615v().m77642o(this.f83946s);
                if (z2) {
                    builderM77642o.m77635D(0.0f);
                    builderM77642o.m77649v(0.0f);
                } else {
                    builderM77642o.m77639H(0.0f);
                    builderM77642o.m77653z(0.0f);
                }
                ShapeAppearanceModel shapeAppearanceModelM77641m = builderM77642o.m77641m();
                materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModelM77641m);
                this.f83949v.m77731f(this, shapeAppearanceModelM77641m);
                this.f83949v.m77730e(this, new RectF(0.0f, 0.0f, i3, i4));
                this.f83949v.m77733h(this, true);
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private Pair m77191r() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof DrawerLayout.LayoutParams)) {
            return new Pair((DrawerLayout) parent, (DrawerLayout.LayoutParams) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: b */
    public void mo75244b(BackEventCompat backEventCompat) {
        m77191r();
        this.f83950w.m77115j(backEventCompat);
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: c */
    public void mo75245c(BackEventCompat backEventCompat) {
        this.f83950w.m77117l(backEventCompat, ((DrawerLayout.LayoutParams) m77191r().second).f37233a);
        if (this.f83947t) {
            this.f83946s = AnimationUtils.m74723c(0, this.f83948u, this.f83950w.m77072a(backEventCompat.getProgress()));
            m77190q(getWidth(), getHeight());
        }
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: d */
    public void mo75247d() {
        Pair pairM77191r = m77191r();
        DrawerLayout drawerLayout = (DrawerLayout) pairM77191r.first;
        BackEventCompat backEventCompatM77074c = this.f83950w.m77074c();
        if (backEventCompatM77074c == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.m30300f(this);
            return;
        }
        this.f83950w.m77114h(backEventCompatM77074c, ((DrawerLayout.LayoutParams) pairM77191r.second).f37233a, DrawerLayoutUtils.m77127b(drawerLayout, this), DrawerLayoutUtils.m77128c(drawerLayout));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        this.f83949v.m77729d(canvas, new CanvasCompat.CanvasOperation() { // from class: com.google.android.material.navigation.c
            @Override // com.google.android.material.canvas.CanvasCompat.CanvasOperation
            /* JADX INFO: renamed from: a */
            public final void mo75372a(Canvas canvas2) {
                this.f83958a.m77188o(canvas2);
            }
        });
    }

    @Override // com.google.android.material.motion.MaterialBackHandler
    /* JADX INFO: renamed from: e */
    public void mo75248e() {
        m77191r();
        this.f83950w.m77113f();
        m77189p();
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    /* JADX INFO: renamed from: g */
    protected void mo76977g(WindowInsetsCompat windowInsetsCompat) {
        this.f83938k.m76936j(windowInsetsCompat);
    }

    @VisibleForTesting
    MaterialSideContainerBackHelper getBackHelper() {
        return this.f83950w;
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.f83938k.m76937m();
    }

    @Px
    public int getDividerInsetEnd() {
        return this.f83938k.m76938n();
    }

    @Px
    public int getDividerInsetStart() {
        return this.f83938k.m76939o();
    }

    public int getHeaderCount() {
        return this.f83938k.m76940p();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f83938k.m76941q();
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.f83938k.m76942r();
    }

    @Dimension
    public int getItemIconPadding() {
        return this.f83938k.m76943s();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f83938k.m76946v();
    }

    public int getItemMaxLines() {
        return this.f83938k.m76944t();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f83938k.m76945u();
    }

    @Px
    public int getItemVerticalPadding() {
        return this.f83938k.m76947w();
    }

    @NonNull
    public Menu getMenu() {
        return this.f83937j;
    }

    @Px
    public int getSubheaderInsetEnd() {
        return this.f83938k.m76948x();
    }

    @Px
    public int getSubheaderInsetStart() {
        return this.f83938k.m76949y();
    }

    /* JADX INFO: renamed from: m */
    public boolean m77192m() {
        return this.f83945r;
    }

    /* JADX INFO: renamed from: n */
    public boolean m77193n() {
        return this.f83944q;
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m77590e(this);
        ViewParent parent = getParent();
        if ((parent instanceof DrawerLayout) && this.f83951x.m77079b()) {
            DrawerLayout drawerLayout = (DrawerLayout) parent;
            drawerLayout.m30290N(this.f83952y);
            drawerLayout.m30295a(this.f83952y);
            if (drawerLayout.m30281C(this)) {
                this.f83951x.m77081e();
            }
        }
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f83943p);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            ((DrawerLayout) parent).m30290N(this.f83952y);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        if (mode == Integer.MIN_VALUE) {
            i3 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i3), this.f83940m), 1073741824);
        } else if (mode == 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(this.f83940m, 1073741824);
        }
        super.onMeasure(i3, i4);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        this.f83937j.m1110S(savedState.f83956d);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f83956d = bundle;
        this.f83937j.m1112U(bundle);
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        m77190q(i3, i4);
    }

    public void setBottomInsetScrimEnabled(boolean z2) {
        this.f83945r = z2;
    }

    public void setCheckedItem(@IdRes int i3) {
        MenuItem menuItemFindItem = this.f83937j.findItem(i3);
        if (menuItemFindItem != null) {
            this.f83938k.m76919B((MenuItemImpl) menuItemFindItem);
        }
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f83937j.findItem(menuItem.getItemId());
        if (menuItemFindItem == null) {
            throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
        }
        this.f83938k.m76919B((MenuItemImpl) menuItemFindItem);
    }

    public void setDividerInsetEnd(@Px int i3) {
        this.f83938k.m76920C(i3);
    }

    public void setDividerInsetStart(@Px int i3) {
        this.f83938k.m76921D(i3);
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        MaterialShapeUtils.m77589d(this, f3);
    }

    @RestrictTo
    @VisibleForTesting
    public void setForceCompatClippingEnabled(boolean z2) {
        this.f83949v.m77732g(this, z2);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f83938k.m76922E(drawable);
    }

    public void setItemBackgroundResource(@DrawableRes int i3) {
        setItemBackground(ContextCompat.getDrawable(getContext(), i3));
    }

    public void setItemHorizontalPadding(@Dimension int i3) {
        this.f83938k.m76923F(i3);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i3) {
        this.f83938k.m76923F(getResources().getDimensionPixelSize(i3));
    }

    public void setItemIconPadding(@Dimension int i3) {
        this.f83938k.m76924G(i3);
    }

    public void setItemIconPaddingResource(int i3) {
        this.f83938k.m76924G(getResources().getDimensionPixelSize(i3));
    }

    public void setItemIconSize(@Dimension int i3) {
        this.f83938k.m76925H(i3);
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f83938k.m76926I(colorStateList);
    }

    public void setItemMaxLines(int i3) {
        this.f83938k.m76927J(i3);
    }

    public void setItemTextAppearance(@StyleRes int i3) {
        this.f83938k.m76928K(i3);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z2) {
        this.f83938k.m76929L(z2);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f83938k.m76930M(colorStateList);
    }

    public void setItemVerticalPadding(@Px int i3) {
        this.f83938k.m76931N(i3);
    }

    public void setItemVerticalPaddingResource(@DimenRes int i3) {
        this.f83938k.m76931N(getResources().getDimensionPixelSize(i3));
    }

    public void setNavigationItemSelectedListener(@Nullable OnNavigationItemSelectedListener onNavigationItemSelectedListener) {
        this.f83939l = onNavigationItemSelectedListener;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i3) {
        super.setOverScrollMode(i3);
        NavigationMenuPresenter navigationMenuPresenter = this.f83938k;
        if (navigationMenuPresenter != null) {
            navigationMenuPresenter.m76932O(i3);
        }
    }

    public void setSubheaderInsetEnd(@Px int i3) {
        this.f83938k.m76933P(i3);
    }

    public void setSubheaderInsetStart(@Px int i3) {
        this.f83938k.m76934Q(i3);
    }

    public void setTopInsetScrimEnabled(boolean z2) {
        this.f83944q = z2;
    }
}
