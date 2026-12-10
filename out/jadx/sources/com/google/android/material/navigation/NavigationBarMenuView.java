package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.util.Pools;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.TextScale;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.util.HashSet;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public abstract class NavigationBarMenuView extends ViewGroup implements MenuView {

    /* JADX INFO: renamed from: H */
    private static final int[] f83886H = {R.attr.state_checked};

    /* JADX INFO: renamed from: I */
    private static final int[] f83887I = {-16842910};

    /* JADX INFO: renamed from: A */
    private int f83888A;

    /* JADX INFO: renamed from: B */
    private int f83889B;

    /* JADX INFO: renamed from: C */
    private ShapeAppearanceModel f83890C;

    /* JADX INFO: renamed from: D */
    private boolean f83891D;

    /* JADX INFO: renamed from: E */
    private ColorStateList f83892E;

    /* JADX INFO: renamed from: F */
    private NavigationBarPresenter f83893F;

    /* JADX INFO: renamed from: G */
    private MenuBuilder f83894G;

    /* JADX INFO: renamed from: b */
    private final TransitionSet f83895b;

    /* JADX INFO: renamed from: c */
    private final View.OnClickListener f83896c;

    /* JADX INFO: renamed from: d */
    private final Pools.Pool f83897d;

    /* JADX INFO: renamed from: f */
    private final SparseArray f83898f;

    /* JADX INFO: renamed from: g */
    private int f83899g;

    /* JADX INFO: renamed from: h */
    private NavigationBarItemView[] f83900h;

    /* JADX INFO: renamed from: i */
    private int f83901i;

    /* JADX INFO: renamed from: j */
    private int f83902j;

    /* JADX INFO: renamed from: k */
    private ColorStateList f83903k;

    /* JADX INFO: renamed from: l */
    private int f83904l;

    /* JADX INFO: renamed from: m */
    private ColorStateList f83905m;

    /* JADX INFO: renamed from: n */
    private final ColorStateList f83906n;

    /* JADX INFO: renamed from: o */
    private int f83907o;

    /* JADX INFO: renamed from: p */
    private int f83908p;

    /* JADX INFO: renamed from: q */
    private boolean f83909q;

    /* JADX INFO: renamed from: r */
    private Drawable f83910r;

    /* JADX INFO: renamed from: s */
    private ColorStateList f83911s;

    /* JADX INFO: renamed from: t */
    private int f83912t;

    /* JADX INFO: renamed from: u */
    private final SparseArray f83913u;

    /* JADX INFO: renamed from: v */
    private int f83914v;

    /* JADX INFO: renamed from: w */
    private int f83915w;

    /* JADX INFO: renamed from: x */
    private int f83916x;

    /* JADX INFO: renamed from: y */
    private boolean f83917y;

    /* JADX INFO: renamed from: z */
    private int f83918z;

    public NavigationBarMenuView(Context context) {
        super(context);
        this.f83897d = new Pools.SynchronizedPool(5);
        this.f83898f = new SparseArray(5);
        this.f83901i = 0;
        this.f83902j = 0;
        this.f83913u = new SparseArray(5);
        this.f83914v = -1;
        this.f83915w = -1;
        this.f83916x = -1;
        this.f83891D = false;
        this.f83906n = m77164e(R.attr.textColorSecondary);
        if (isInEditMode()) {
            this.f83895b = null;
        } else {
            AutoTransition autoTransition = new AutoTransition();
            this.f83895b = autoTransition;
            autoTransition.m41058E0(0);
            autoTransition.mo41011k0(MotionUtils.m77123f(getContext(), com.google.android.material.R.attr.f81196Y, getResources().getInteger(com.google.android.material.R.integer.f81468b)));
            autoTransition.mo41014m0(MotionUtils.m77124g(getContext(), com.google.android.material.R.attr.f81213h0, AnimationUtils.f82172b));
            autoTransition.m41063v0(new TextScale());
        }
        this.f83896c = new View.OnClickListener() { // from class: com.google.android.material.navigation.NavigationBarMenuView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MenuItemImpl itemData = ((NavigationBarItemView) view).getItemData();
                if (NavigationBarMenuView.this.f83894G.m1107O(itemData, NavigationBarMenuView.this.f83893F, 0)) {
                    return;
                }
                itemData.setChecked(true);
            }
        };
        ViewCompat.m27873G0(this, 1);
    }

    /* JADX INFO: renamed from: f */
    private Drawable m77160f() {
        if (this.f83890C == null || this.f83892E == null) {
            return null;
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f83890C);
        materialShapeDrawable.m77560a0(this.f83892E);
        return materialShapeDrawable;
    }

    private NavigationBarItemView getNewItem() {
        NavigationBarItemView navigationBarItemView = (NavigationBarItemView) this.f83897d.mo27660a();
        return navigationBarItemView == null ? mo75166g(getContext()) : navigationBarItemView;
    }

    /* JADX INFO: renamed from: i */
    private boolean m77161i(int i3) {
        return i3 != -1;
    }

    /* JADX INFO: renamed from: j */
    private void m77162j() {
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < this.f83894G.size(); i3++) {
            hashSet.add(Integer.valueOf(this.f83894G.getItem(i3).getItemId()));
        }
        for (int i4 = 0; i4 < this.f83913u.size(); i4++) {
            int iKeyAt = this.f83913u.keyAt(i4);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.f83913u.delete(iKeyAt);
            }
        }
    }

    private void setBadgeIfNeeded(@NonNull NavigationBarItemView navigationBarItemView) {
        BadgeDrawable badgeDrawable;
        int id = navigationBarItemView.getId();
        if (m77161i(id) && (badgeDrawable = (BadgeDrawable) this.f83913u.get(id)) != null) {
            navigationBarItemView.setBadge(badgeDrawable);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m77163c() {
        removeAllViews();
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView != null) {
                    this.f83897d.mo27661b(navigationBarItemView);
                    navigationBarItemView.m77152f();
                }
            }
        }
        if (this.f83894G.size() == 0) {
            this.f83901i = 0;
            this.f83902j = 0;
            this.f83900h = null;
            return;
        }
        m77162j();
        this.f83900h = new NavigationBarItemView[this.f83894G.size()];
        boolean zM77165h = m77165h(this.f83899g, this.f83894G.m1099G().size());
        for (int i3 = 0; i3 < this.f83894G.size(); i3++) {
            this.f83893F.m77171m(true);
            this.f83894G.getItem(i3).setCheckable(true);
            this.f83893F.m77171m(false);
            NavigationBarItemView newItem = getNewItem();
            this.f83900h[i3] = newItem;
            newItem.setIconTintList(this.f83903k);
            newItem.setIconSize(this.f83904l);
            newItem.setTextColor(this.f83906n);
            newItem.setTextAppearanceInactive(this.f83907o);
            newItem.setTextAppearanceActive(this.f83908p);
            newItem.setTextAppearanceActiveBoldEnabled(this.f83909q);
            newItem.setTextColor(this.f83905m);
            int i4 = this.f83914v;
            if (i4 != -1) {
                newItem.setItemPaddingTop(i4);
            }
            int i5 = this.f83915w;
            if (i5 != -1) {
                newItem.setItemPaddingBottom(i5);
            }
            int i6 = this.f83916x;
            if (i6 != -1) {
                newItem.setActiveIndicatorLabelPadding(i6);
            }
            newItem.setActiveIndicatorWidth(this.f83918z);
            newItem.setActiveIndicatorHeight(this.f83888A);
            newItem.setActiveIndicatorMarginHorizontal(this.f83889B);
            newItem.setActiveIndicatorDrawable(m77160f());
            newItem.setActiveIndicatorResizeable(this.f83891D);
            newItem.setActiveIndicatorEnabled(this.f83917y);
            Drawable drawable = this.f83910r;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f83912t);
            }
            newItem.setItemRippleColor(this.f83911s);
            newItem.setShifting(zM77165h);
            newItem.setLabelVisibilityMode(this.f83899g);
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f83894G.getItem(i3);
            newItem.mo1016k(menuItemImpl, 0);
            newItem.setItemPosition(i3);
            int itemId = menuItemImpl.getItemId();
            newItem.setOnTouchListener((View.OnTouchListener) this.f83898f.get(itemId));
            newItem.setOnClickListener(this.f83896c);
            int i7 = this.f83901i;
            if (i7 != 0 && itemId == i7) {
                this.f83902j = i3;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.f83894G.size() - 1, this.f83902j);
        this.f83902j = iMin;
        this.f83894G.getItem(iMin).setChecked(true);
    }

    @Override // androidx.appcompat.view.menu.MenuView
    /* JADX INFO: renamed from: d */
    public void mo1066d(MenuBuilder menuBuilder) {
        this.f83894G = menuBuilder;
    }

    /* JADX INFO: renamed from: e */
    public ColorStateList m77164e(int i3) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i3, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListM874a = AppCompatResources.m874a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.f1699z, typedValue, true)) {
            return null;
        }
        int i4 = typedValue.data;
        int defaultColor = colorStateListM874a.getDefaultColor();
        int[] iArr = f83887I;
        return new ColorStateList(new int[][]{iArr, f83886H, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListM874a.getColorForState(iArr, defaultColor), i4, defaultColor});
    }

    /* JADX INFO: renamed from: g */
    protected abstract NavigationBarItemView mo75166g(Context context);

    @Px
    public int getActiveIndicatorLabelPadding() {
        return this.f83916x;
    }

    SparseArray<BadgeDrawable> getBadgeDrawables() {
        return this.f83913u;
    }

    @Nullable
    public ColorStateList getIconTintList() {
        return this.f83903k;
    }

    @Nullable
    public ColorStateList getItemActiveIndicatorColor() {
        return this.f83892E;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f83917y;
    }

    @Px
    public int getItemActiveIndicatorHeight() {
        return this.f83888A;
    }

    @Px
    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f83889B;
    }

    @Nullable
    public ShapeAppearanceModel getItemActiveIndicatorShapeAppearance() {
        return this.f83890C;
    }

    @Px
    public int getItemActiveIndicatorWidth() {
        return this.f83918z;
    }

    @Nullable
    public Drawable getItemBackground() {
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        return (navigationBarItemViewArr == null || navigationBarItemViewArr.length <= 0) ? this.f83910r : navigationBarItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f83912t;
    }

    @Dimension
    public int getItemIconSize() {
        return this.f83904l;
    }

    @Px
    public int getItemPaddingBottom() {
        return this.f83915w;
    }

    @Px
    public int getItemPaddingTop() {
        return this.f83914v;
    }

    @Nullable
    public ColorStateList getItemRippleColor() {
        return this.f83911s;
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f83908p;
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f83907o;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f83905m;
    }

    public int getLabelVisibilityMode() {
        return this.f83899g;
    }

    @Nullable
    protected MenuBuilder getMenu() {
        return this.f83894G;
    }

    public int getSelectedItemId() {
        return this.f83901i;
    }

    protected int getSelectedItemPosition() {
        return this.f83902j;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* JADX INFO: renamed from: h */
    protected boolean m77165h(int i3, int i4) {
        if (i3 == -1) {
            if (i4 <= 3) {
                return false;
            }
        } else if (i3 != 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    void m77166k(SparseArray sparseArray) {
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            int iKeyAt = sparseArray.keyAt(i3);
            if (this.f83913u.indexOfKey(iKeyAt) < 0) {
                this.f83913u.append(iKeyAt, (BadgeDrawable) sparseArray.get(iKeyAt));
            }
        }
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                BadgeDrawable badgeDrawable = (BadgeDrawable) this.f83913u.get(navigationBarItemView.getId());
                if (badgeDrawable != null) {
                    navigationBarItemView.setBadge(badgeDrawable);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    void m77167l(int i3) {
        int size = this.f83894G.size();
        for (int i4 = 0; i4 < size; i4++) {
            MenuItem item = this.f83894G.getItem(i4);
            if (i3 == item.getItemId()) {
                this.f83901i = i3;
                this.f83902j = i4;
                item.setChecked(true);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void m77168m() {
        TransitionSet transitionSet;
        MenuBuilder menuBuilder = this.f83894G;
        if (menuBuilder == null || this.f83900h == null) {
            return;
        }
        int size = menuBuilder.size();
        if (size != this.f83900h.length) {
            m77163c();
            return;
        }
        int i3 = this.f83901i;
        for (int i4 = 0; i4 < size; i4++) {
            MenuItem item = this.f83894G.getItem(i4);
            if (item.isChecked()) {
                this.f83901i = item.getItemId();
                this.f83902j = i4;
            }
        }
        if (i3 != this.f83901i && (transitionSet = this.f83895b) != null) {
            TransitionManager.m41041b(this, transitionSet);
        }
        boolean zM77165h = m77165h(this.f83899g, this.f83894G.m1099G().size());
        for (int i5 = 0; i5 < size; i5++) {
            this.f83893F.m77171m(true);
            this.f83900h[i5].setLabelVisibilityMode(this.f83899g);
            this.f83900h[i5].setShifting(zM77165h);
            this.f83900h[i5].mo1016k((MenuItemImpl) this.f83894G.getItem(i5), 0);
            this.f83893F.m77171m(false);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.m28299g1(accessibilityNodeInfo).m28386r0(AccessibilityNodeInfoCompat.CollectionInfoCompat.m28433b(1, this.f83894G.m1099G().size(), false, 1));
    }

    public void setActiveIndicatorLabelPadding(@Px int i3) {
        this.f83916x = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorLabelPadding(i3);
            }
        }
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f83903k = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(@Nullable ColorStateList colorStateList) {
        this.f83892E = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(m77160f());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z2) {
        this.f83917y = z2;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorEnabled(z2);
            }
        }
    }

    public void setItemActiveIndicatorHeight(@Px int i3) {
        this.f83888A = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorHeight(i3);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(@Px int i3) {
        this.f83889B = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorMarginHorizontal(i3);
            }
        }
    }

    protected void setItemActiveIndicatorResizeable(boolean z2) {
        this.f83891D = z2;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorResizeable(z2);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(@Nullable ShapeAppearanceModel shapeAppearanceModel) {
        this.f83890C = shapeAppearanceModel;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorDrawable(m77160f());
            }
        }
    }

    public void setItemActiveIndicatorWidth(@Px int i3) {
        this.f83918z = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setActiveIndicatorWidth(i3);
            }
        }
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f83910r = drawable;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i3) {
        this.f83912t = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(i3);
            }
        }
    }

    public void setItemIconSize(@Dimension int i3) {
        this.f83904l = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconSize(i3);
            }
        }
    }

    public void setItemPaddingBottom(@Px int i3) {
        this.f83915w = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingBottom(i3);
            }
        }
    }

    public void setItemPaddingTop(@Px int i3) {
        this.f83914v = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemPaddingTop(i3);
            }
        }
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.f83911s = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(@StyleRes int i3) {
        this.f83908p = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActive(i3);
                ColorStateList colorStateList = this.f83905m;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z2) {
        this.f83909q = z2;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActiveBoldEnabled(z2);
            }
        }
    }

    public void setItemTextAppearanceInactive(@StyleRes int i3) {
        this.f83907o = i3;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceInactive(i3);
                ColorStateList colorStateList = this.f83905m;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f83905m = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f83900h;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i3) {
        this.f83899g = i3;
    }

    public void setPresenter(@NonNull NavigationBarPresenter navigationBarPresenter) {
        this.f83893F = navigationBarPresenter;
    }
}
