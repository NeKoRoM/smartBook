package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.ColorInt;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.view.GravityCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.MenuProvider;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class Toolbar extends ViewGroup implements MenuHost {

    /* JADX INFO: renamed from: A */
    private CharSequence f3501A;

    /* JADX INFO: renamed from: B */
    private ColorStateList f3502B;

    /* JADX INFO: renamed from: C */
    private ColorStateList f3503C;

    /* JADX INFO: renamed from: D */
    private boolean f3504D;

    /* JADX INFO: renamed from: E */
    private boolean f3505E;

    /* JADX INFO: renamed from: F */
    private final ArrayList f3506F;

    /* JADX INFO: renamed from: G */
    private final ArrayList f3507G;

    /* JADX INFO: renamed from: H */
    private final int[] f3508H;

    /* JADX INFO: renamed from: I */
    final MenuHostHelper f3509I;

    /* JADX INFO: renamed from: J */
    private ArrayList f3510J;

    /* JADX INFO: renamed from: K */
    OnMenuItemClickListener f3511K;

    /* JADX INFO: renamed from: L */
    private final ActionMenuView.OnMenuItemClickListener f3512L;

    /* JADX INFO: renamed from: M */
    private ToolbarWidgetWrapper f3513M;

    /* JADX INFO: renamed from: N */
    private ActionMenuPresenter f3514N;

    /* JADX INFO: renamed from: O */
    private ExpandedActionViewMenuPresenter f3515O;

    /* JADX INFO: renamed from: P */
    private MenuPresenter.Callback f3516P;

    /* JADX INFO: renamed from: Q */
    MenuBuilder.Callback f3517Q;

    /* JADX INFO: renamed from: R */
    private boolean f3518R;

    /* JADX INFO: renamed from: S */
    private OnBackInvokedCallback f3519S;

    /* JADX INFO: renamed from: T */
    private OnBackInvokedDispatcher f3520T;

    /* JADX INFO: renamed from: U */
    private boolean f3521U;

    /* JADX INFO: renamed from: V */
    private final Runnable f3522V;

    /* JADX INFO: renamed from: b */
    ActionMenuView f3523b;

    /* JADX INFO: renamed from: c */
    private TextView f3524c;

    /* JADX INFO: renamed from: d */
    private TextView f3525d;

    /* JADX INFO: renamed from: f */
    private ImageButton f3526f;

    /* JADX INFO: renamed from: g */
    private ImageView f3527g;

    /* JADX INFO: renamed from: h */
    private Drawable f3528h;

    /* JADX INFO: renamed from: i */
    private CharSequence f3529i;

    /* JADX INFO: renamed from: j */
    ImageButton f3530j;

    /* JADX INFO: renamed from: k */
    View f3531k;

    /* JADX INFO: renamed from: l */
    private Context f3532l;

    /* JADX INFO: renamed from: m */
    private int f3533m;

    /* JADX INFO: renamed from: n */
    private int f3534n;

    /* JADX INFO: renamed from: o */
    private int f3535o;

    /* JADX INFO: renamed from: p */
    int f3536p;

    /* JADX INFO: renamed from: q */
    private int f3537q;

    /* JADX INFO: renamed from: r */
    private int f3538r;

    /* JADX INFO: renamed from: s */
    private int f3539s;

    /* JADX INFO: renamed from: t */
    private int f3540t;

    /* JADX INFO: renamed from: u */
    private int f3541u;

    /* JADX INFO: renamed from: v */
    private RtlSpacingHelper f3542v;

    /* JADX INFO: renamed from: w */
    private int f3543w;

    /* JADX INFO: renamed from: x */
    private int f3544x;

    /* JADX INFO: renamed from: y */
    private int f3545y;

    /* JADX INFO: renamed from: z */
    private CharSequence f3546z;

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    static class Api33Impl {
        @Nullable
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static OnBackInvokedDispatcher m1897a(@NonNull View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @NonNull
        @DoNotInline
        /* JADX INFO: renamed from: b */
        static OnBackInvokedCallback m1898b(@NonNull final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.l
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static void m1899c(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m1900d(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    private class ExpandedActionViewMenuPresenter implements MenuPresenter {

        /* JADX INFO: renamed from: b */
        MenuBuilder f3551b;

        /* JADX INFO: renamed from: c */
        MenuItemImpl f3552c;

        ExpandedActionViewMenuPresenter() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: b */
        public void mo1021b(MenuBuilder menuBuilder, boolean z2) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: c */
        public boolean mo1022c(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
            Toolbar.this.m1889g();
            ViewParent parent = Toolbar.this.f3530j.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f3530j);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f3530j);
            }
            Toolbar.this.f3531k = menuItemImpl.getActionView();
            this.f3552c = menuItemImpl;
            ViewParent parent2 = Toolbar.this.f3531k.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f3531k);
                }
                LayoutParams layoutParamsGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                layoutParamsGenerateDefaultLayoutParams.f2126a = (toolbar4.f3536p & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 8388611;
                layoutParamsGenerateDefaultLayoutParams.f3554b = 2;
                toolbar4.f3531k.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f3531k);
            }
            Toolbar.this.m1877I();
            Toolbar.this.requestLayout();
            menuItemImpl.m1163r(true);
            KeyEvent.Callback callback = Toolbar.this.f3531k;
            if (callback instanceof CollapsibleActionView) {
                ((CollapsibleActionView) callback).mo969b();
            }
            Toolbar.this.m1884R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: d */
        public Parcelable mo1051d() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: e */
        public void mo1023e(boolean z2) {
            if (this.f3552c != null) {
                MenuBuilder menuBuilder = this.f3551b;
                if (menuBuilder != null) {
                    int size = menuBuilder.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        if (this.f3551b.getItem(i3) == this.f3552c) {
                            return;
                        }
                    }
                }
                mo1025g(this.f3551b, this.f3552c);
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: f */
        public boolean mo1024f() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: g */
        public boolean mo1025g(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
            KeyEvent.Callback callback = Toolbar.this.f3531k;
            if (callback instanceof CollapsibleActionView) {
                ((CollapsibleActionView) callback).mo968a();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f3531k);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f3530j);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f3531k = null;
            toolbar3.m1885a();
            this.f3552c = null;
            Toolbar.this.requestLayout();
            menuItemImpl.m1163r(false);
            Toolbar.this.m1884R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: h */
        public void mo1026h(Context context, MenuBuilder menuBuilder) {
            MenuItemImpl menuItemImpl;
            MenuBuilder menuBuilder2 = this.f3551b;
            if (menuBuilder2 != null && (menuItemImpl = this.f3552c) != null) {
                menuBuilder2.mo1127f(menuItemImpl);
            }
            this.f3551b = menuBuilder;
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: k */
        public void mo1053k(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter
        /* JADX INFO: renamed from: l */
        public boolean mo1029l(SubMenuBuilder subMenuBuilder) {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static class LayoutParams extends ActionBar.LayoutParams {

        /* JADX INFO: renamed from: b */
        int f3554b;

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
            this.f3554b = 0;
            this.f2126a = 8388627;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3554b = 0;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3554b = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f3554b = 0;
            m1901a(marginLayoutParams);
        }

        public LayoutParams(ActionBar.LayoutParams layoutParams) {
            super(layoutParams);
            this.f3554b = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ActionBar.LayoutParams) layoutParams);
            this.f3554b = 0;
            this.f3554b = layoutParams.f3554b;
        }

        /* JADX INFO: renamed from: a */
        void m1901a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.appcompat.widget.Toolbar.SavedState.1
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
        int f3555d;

        /* JADX INFO: renamed from: f */
        boolean f3556f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3555d = parcel.readInt();
            this.f3556f = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f3555d);
            parcel.writeInt(this.f3556f ? 1 : 0);
        }
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f1673S);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f3545y = 8388627;
        this.f3506F = new ArrayList();
        this.f3507G = new ArrayList();
        this.f3508H = new int[2];
        this.f3509I = new MenuHostHelper(new Runnable() { // from class: androidx.appcompat.widget.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f3608b.m1896y();
            }
        });
        this.f3510J = new ArrayList();
        this.f3512L = new ActionMenuView.OnMenuItemClickListener() { // from class: androidx.appcompat.widget.Toolbar.1
            @Override // androidx.appcompat.widget.ActionMenuView.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (Toolbar.this.f3509I.m27774j(menuItem)) {
                    return true;
                }
                OnMenuItemClickListener onMenuItemClickListener = Toolbar.this.f3511K;
                if (onMenuItemClickListener != null) {
                    return onMenuItemClickListener.onMenuItemClick(menuItem);
                }
                return false;
            }
        };
        this.f3522V = new Runnable() { // from class: androidx.appcompat.widget.Toolbar.2
            @Override // java.lang.Runnable
            public void run() {
                Toolbar.this.m1883Q();
            }
        };
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(getContext(), attributeSet, R.styleable.f2075p3, i3, 0);
        ViewCompat.m27954u0(this, context, R.styleable.f2075p3, attributeSet, tintTypedArrayM1830v.m1848r(), i3, 0);
        this.f3534n = tintTypedArrayM1830v.m1844n(R.styleable.f1951R3, 0);
        this.f3535o = tintTypedArrayM1830v.m1844n(R.styleable.f1906I3, 0);
        this.f3545y = tintTypedArrayM1830v.m1842l(R.styleable.f2080q3, this.f3545y);
        this.f3536p = tintTypedArrayM1830v.m1842l(R.styleable.f2085r3, 48);
        int iM1835e = tintTypedArrayM1830v.m1835e(R.styleable.f1921L3, 0);
        iM1835e = tintTypedArrayM1830v.m1849s(R.styleable.f1946Q3) ? tintTypedArrayM1830v.m1835e(R.styleable.f1946Q3, iM1835e) : iM1835e;
        this.f3541u = iM1835e;
        this.f3540t = iM1835e;
        this.f3539s = iM1835e;
        this.f3538r = iM1835e;
        int iM1835e2 = tintTypedArrayM1830v.m1835e(R.styleable.f1936O3, -1);
        if (iM1835e2 >= 0) {
            this.f3538r = iM1835e2;
        }
        int iM1835e3 = tintTypedArrayM1830v.m1835e(R.styleable.f1931N3, -1);
        if (iM1835e3 >= 0) {
            this.f3539s = iM1835e3;
        }
        int iM1835e4 = tintTypedArrayM1830v.m1835e(R.styleable.f1941P3, -1);
        if (iM1835e4 >= 0) {
            this.f3540t = iM1835e4;
        }
        int iM1835e5 = tintTypedArrayM1830v.m1835e(R.styleable.f1926M3, -1);
        if (iM1835e5 >= 0) {
            this.f3541u = iM1835e5;
        }
        this.f3537q = tintTypedArrayM1830v.m1836f(R.styleable.f1876C3, -1);
        int iM1835e6 = tintTypedArrayM1830v.m1835e(R.styleable.f2120y3, Integer.MIN_VALUE);
        int iM1835e7 = tintTypedArrayM1830v.m1835e(R.styleable.f2100u3, Integer.MIN_VALUE);
        int iM1836f = tintTypedArrayM1830v.m1836f(R.styleable.f2110w3, 0);
        int iM1836f2 = tintTypedArrayM1830v.m1836f(R.styleable.f2115x3, 0);
        m1863h();
        this.f3542v.m1708e(iM1836f, iM1836f2);
        if (iM1835e6 != Integer.MIN_VALUE || iM1835e7 != Integer.MIN_VALUE) {
            this.f3542v.m1710g(iM1835e6, iM1835e7);
        }
        this.f3543w = tintTypedArrayM1830v.m1835e(R.styleable.f2125z3, Integer.MIN_VALUE);
        this.f3544x = tintTypedArrayM1830v.m1835e(R.styleable.f2105v3, Integer.MIN_VALUE);
        this.f3528h = tintTypedArrayM1830v.m1837g(R.styleable.f2095t3);
        this.f3529i = tintTypedArrayM1830v.m1846p(R.styleable.f2090s3);
        CharSequence charSequenceM1846p = tintTypedArrayM1830v.m1846p(R.styleable.f1916K3);
        if (!TextUtils.isEmpty(charSequenceM1846p)) {
            setTitle(charSequenceM1846p);
        }
        CharSequence charSequenceM1846p2 = tintTypedArrayM1830v.m1846p(R.styleable.f1901H3);
        if (!TextUtils.isEmpty(charSequenceM1846p2)) {
            setSubtitle(charSequenceM1846p2);
        }
        this.f3532l = getContext();
        setPopupTheme(tintTypedArrayM1830v.m1844n(R.styleable.f1896G3, 0));
        Drawable drawableM1837g = tintTypedArrayM1830v.m1837g(R.styleable.f1891F3);
        if (drawableM1837g != null) {
            setNavigationIcon(drawableM1837g);
        }
        CharSequence charSequenceM1846p3 = tintTypedArrayM1830v.m1846p(R.styleable.f1886E3);
        if (!TextUtils.isEmpty(charSequenceM1846p3)) {
            setNavigationContentDescription(charSequenceM1846p3);
        }
        Drawable drawableM1837g2 = tintTypedArrayM1830v.m1837g(R.styleable.f1866A3);
        if (drawableM1837g2 != null) {
            setLogo(drawableM1837g2);
        }
        CharSequence charSequenceM1846p4 = tintTypedArrayM1830v.m1846p(R.styleable.f1871B3);
        if (!TextUtils.isEmpty(charSequenceM1846p4)) {
            setLogoDescription(charSequenceM1846p4);
        }
        if (tintTypedArrayM1830v.m1849s(R.styleable.f1956S3)) {
            setTitleTextColor(tintTypedArrayM1830v.m1833c(R.styleable.f1956S3));
        }
        if (tintTypedArrayM1830v.m1849s(R.styleable.f1911J3)) {
            setSubtitleTextColor(tintTypedArrayM1830v.m1833c(R.styleable.f1911J3));
        }
        if (tintTypedArrayM1830v.m1849s(R.styleable.f1881D3)) {
            mo1895x(tintTypedArrayM1830v.m1844n(R.styleable.f1881D3, 0));
        }
        tintTypedArrayM1830v.m1850w();
    }

    /* JADX INFO: renamed from: C */
    private int m1853C(View view, int i3, int[] iArr, int i4) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - iArr[0];
        int iMax = i3 + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        int iM1869q = m1869q(view, i4);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM1869q, iMax + measuredWidth, view.getMeasuredHeight() + iM1869q);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    /* JADX INFO: renamed from: D */
    private int m1854D(View view, int i3, int[] iArr, int i4) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - iArr[1];
        int iMax = i3 - Math.max(0, i5);
        iArr[1] = Math.max(0, -i5);
        int iM1869q = m1869q(view, i4);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM1869q, iMax, view.getMeasuredHeight() + iM1869q);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
    }

    /* JADX INFO: renamed from: E */
    private int m1855E(View view, int i3, int i4, int i5, int i6, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i7 = marginLayoutParams.leftMargin - iArr[0];
        int i8 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i7) + Math.max(0, i8);
        iArr[0] = Math.max(0, -i7);
        iArr[1] = Math.max(0, -i8);
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingLeft() + getPaddingRight() + iMax + i4, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i5, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i6, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* JADX INFO: renamed from: F */
    private void m1856F(View view, int i3, int i4, int i5, int i6, int i7) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i4, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i5, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i6, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i7 >= 0) {
            if (mode != 0) {
                i7 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i7);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* JADX INFO: renamed from: G */
    private void m1857G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f3509I.m27772h(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f3510J = currentMenuItems2;
    }

    /* JADX INFO: renamed from: H */
    private void m1858H() {
        removeCallbacks(this.f3522V);
        post(this.f3522V);
    }

    /* JADX INFO: renamed from: O */
    private boolean m1859O() {
        if (!this.f3518R) {
            return false;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (m1860P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: P */
    private boolean m1860P(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private void m1861b(List list, int i3) {
        boolean z2 = ViewCompat.m27870F(this) == 1;
        int childCount = getChildCount();
        int iM27752b = GravityCompat.m27752b(i3, ViewCompat.m27870F(this));
        list.clear();
        if (!z2) {
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f3554b == 0 && m1860P(childAt) && m1868p(layoutParams.f2126a) == iM27752b) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            View childAt2 = getChildAt(i5);
            LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
            if (layoutParams2.f3554b == 0 && m1860P(childAt2) && m1868p(layoutParams2.f2126a) == iM27752b) {
                list.add(childAt2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m1862c(View view, boolean z2) {
        LayoutParams layoutParamsGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParamsGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            layoutParamsGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (LayoutParams) layoutParams;
        }
        layoutParamsGenerateLayoutParams.f3554b = 1;
        if (!z2 || this.f3531k == null) {
            addView(view, layoutParamsGenerateLayoutParams);
        } else {
            view.setLayoutParams(layoutParamsGenerateLayoutParams);
            this.f3507G.add(view);
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i3 = 0; i3 < menu.size(); i3++) {
            arrayList.add(menu.getItem(i3));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new SupportMenuInflater(getContext());
    }

    /* JADX INFO: renamed from: h */
    private void m1863h() {
        if (this.f3542v == null) {
            this.f3542v = new RtlSpacingHelper();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m1864i() {
        if (this.f3527g == null) {
            this.f3527g = new AppCompatImageView(getContext());
        }
    }

    /* JADX INFO: renamed from: j */
    private void m1865j() {
        m1866k();
        if (this.f3523b.m1286v() == null) {
            MenuBuilder menuBuilder = (MenuBuilder) this.f3523b.getMenu();
            if (this.f3515O == null) {
                this.f3515O = new ExpandedActionViewMenuPresenter();
            }
            this.f3523b.setExpandedActionViewsExclusive(true);
            menuBuilder.m1121c(this.f3515O, this.f3532l);
            m1884R();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m1866k() {
        if (this.f3523b == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f3523b = actionMenuView;
            actionMenuView.setPopupTheme(this.f3533m);
            this.f3523b.setOnMenuItemClickListener(this.f3512L);
            this.f3523b.m1287w(this.f3516P, new MenuBuilder.Callback() { // from class: androidx.appcompat.widget.Toolbar.3
                @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
                /* JADX INFO: renamed from: a */
                public boolean mo699a(MenuBuilder menuBuilder, MenuItem menuItem) {
                    MenuBuilder.Callback callback = Toolbar.this.f3517Q;
                    return callback != null && callback.mo699a(menuBuilder, menuItem);
                }

                @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
                /* JADX INFO: renamed from: b */
                public void mo700b(MenuBuilder menuBuilder) {
                    if (!Toolbar.this.f3523b.m1284r()) {
                        Toolbar.this.f3509I.m27775k(menuBuilder);
                    }
                    MenuBuilder.Callback callback = Toolbar.this.f3517Q;
                    if (callback != null) {
                        callback.mo700b(menuBuilder);
                    }
                }
            });
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.f2126a = (this.f3536p & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 8388613;
            this.f3523b.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            m1862c(this.f3523b, false);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m1867l() {
        if (this.f3526f == null) {
            this.f3526f = new AppCompatImageButton(getContext(), null, R.attr.f1672R);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.f2126a = (this.f3536p & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 8388611;
            this.f3526f.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
        }
    }

    /* JADX INFO: renamed from: p */
    private int m1868p(int i3) {
        int iM27870F = ViewCompat.m27870F(this);
        int iM27752b = GravityCompat.m27752b(i3, iM27870F) & 7;
        if (iM27752b == 1 || iM27752b == 3 || iM27752b == 5) {
            return iM27752b;
        }
        return iM27870F == 1 ? 5 : 3;
    }

    /* JADX INFO: renamed from: q */
    private int m1869q(View view, int i3) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i3 > 0 ? (measuredHeight - i3) / 2 : 0;
        int iM1870r = m1870r(layoutParams.f2126a);
        if (iM1870r == 48) {
            return getPaddingTop() - i4;
        }
        if (iM1870r == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - i4;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (iMax < i5) {
            iMax = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            if (i6 < i7) {
                iMax = Math.max(0, iMax - (i7 - i6));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX INFO: renamed from: r */
    private int m1870r(int i3) {
        int i4 = i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
        return (i4 == 16 || i4 == 48 || i4 == 80) ? i4 : this.f3545y & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
    }

    /* JADX INFO: renamed from: s */
    private int m1871s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return MarginLayoutParamsCompat.m27761b(marginLayoutParams) + MarginLayoutParamsCompat.m27760a(marginLayoutParams);
    }

    /* JADX INFO: renamed from: t */
    private int m1872t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: u */
    private int m1873u(List list, int[] iArr) {
        int i3 = iArr[0];
        int i4 = iArr[1];
        int size = list.size();
        int i5 = 0;
        int measuredWidth = 0;
        while (i5 < size) {
            View view = (View) list.get(i5);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            int i6 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin - i3;
            int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin - i4;
            int iMax = Math.max(0, i6);
            int iMax2 = Math.max(0, i7);
            int iMax3 = Math.max(0, -i6);
            int iMax4 = Math.max(0, -i7);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i5++;
            i4 = iMax4;
            i3 = iMax3;
        }
        return measuredWidth;
    }

    /* JADX INFO: renamed from: z */
    private boolean m1874z(View view) {
        return view.getParent() == this || this.f3507G.contains(view);
    }

    /* JADX INFO: renamed from: A */
    public boolean m1875A() {
        ActionMenuView actionMenuView = this.f3523b;
        return actionMenuView != null && actionMenuView.m1283q();
    }

    /* JADX INFO: renamed from: B */
    public boolean m1876B() {
        ActionMenuView actionMenuView = this.f3523b;
        return actionMenuView != null && actionMenuView.m1284r();
    }

    /* JADX INFO: renamed from: I */
    void m1877I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((LayoutParams) childAt.getLayoutParams()).f3554b != 2 && childAt != this.f3523b) {
                removeViewAt(childCount);
                this.f3507G.add(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public void m1878J(int i3, int i4) {
        m1863h();
        this.f3542v.m1710g(i3, i4);
    }

    /* JADX INFO: renamed from: K */
    public void m1879K(MenuBuilder menuBuilder, ActionMenuPresenter actionMenuPresenter) {
        if (menuBuilder == null && this.f3523b == null) {
            return;
        }
        m1866k();
        MenuBuilder menuBuilderM1286v = this.f3523b.m1286v();
        if (menuBuilderM1286v == menuBuilder) {
            return;
        }
        if (menuBuilderM1286v != null) {
            menuBuilderM1286v.m1108Q(this.f3514N);
            menuBuilderM1286v.m1108Q(this.f3515O);
        }
        if (this.f3515O == null) {
            this.f3515O = new ExpandedActionViewMenuPresenter();
        }
        actionMenuPresenter.m1265J(true);
        if (menuBuilder != null) {
            menuBuilder.m1121c(actionMenuPresenter, this.f3532l);
            menuBuilder.m1121c(this.f3515O, this.f3532l);
        } else {
            actionMenuPresenter.mo1026h(this.f3532l, null);
            this.f3515O.mo1026h(this.f3532l, null);
            actionMenuPresenter.mo1023e(true);
            this.f3515O.mo1023e(true);
        }
        this.f3523b.setPopupTheme(this.f3533m);
        this.f3523b.setPresenter(actionMenuPresenter);
        this.f3514N = actionMenuPresenter;
        m1884R();
    }

    /* JADX INFO: renamed from: L */
    public void m1880L(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.f3516P = callback;
        this.f3517Q = callback2;
        ActionMenuView actionMenuView = this.f3523b;
        if (actionMenuView != null) {
            actionMenuView.m1287w(callback, callback2);
        }
    }

    /* JADX INFO: renamed from: M */
    public void m1881M(Context context, int i3) {
        this.f3535o = i3;
        TextView textView = this.f3525d;
        if (textView != null) {
            textView.setTextAppearance(context, i3);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m1882N(Context context, int i3) {
        this.f3534n = i3;
        TextView textView = this.f3524c;
        if (textView != null) {
            textView.setTextAppearance(context, i3);
        }
    }

    /* JADX INFO: renamed from: Q */
    public boolean m1883Q() {
        ActionMenuView actionMenuView = this.f3523b;
        return actionMenuView != null && actionMenuView.m1288x();
    }

    /* JADX INFO: renamed from: R */
    void m1884R() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM1897a = Api33Impl.m1897a(this);
            boolean z2 = m1893v() && onBackInvokedDispatcherM1897a != null && ViewCompat.m27908Y(this) && this.f3521U;
            if (z2 && this.f3520T == null) {
                if (this.f3519S == null) {
                    this.f3519S = Api33Impl.m1898b(new Runnable() { // from class: androidx.appcompat.widget.j
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f3607b.m1887e();
                        }
                    });
                }
                Api33Impl.m1899c(onBackInvokedDispatcherM1897a, this.f3519S);
                this.f3520T = onBackInvokedDispatcherM1897a;
                return;
            }
            if (z2 || (onBackInvokedDispatcher = this.f3520T) == null) {
                return;
            }
            Api33Impl.m1900d(onBackInvokedDispatcher, this.f3519S);
            this.f3520T = null;
        }
    }

    /* JADX INFO: renamed from: a */
    void m1885a() {
        for (int size = this.f3507G.size() - 1; size >= 0; size--) {
            addView((View) this.f3507G.get(size));
        }
        this.f3507G.clear();
    }

    @Override // androidx.core.view.MenuHost
    public void addMenuProvider(MenuProvider menuProvider) {
        this.f3509I.m27769c(menuProvider);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    /* JADX INFO: renamed from: d */
    public boolean m1886d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f3523b) != null && actionMenuView.m1285s();
    }

    /* JADX INFO: renamed from: e */
    public void m1887e() {
        ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = this.f3515O;
        MenuItemImpl menuItemImpl = expandedActionViewMenuPresenter == null ? null : expandedActionViewMenuPresenter.f3552c;
        if (menuItemImpl != null) {
            menuItemImpl.collapseActionView();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m1888f() {
        ActionMenuView actionMenuView = this.f3523b;
        if (actionMenuView != null) {
            actionMenuView.m1276i();
        }
    }

    /* JADX INFO: renamed from: g */
    void m1889g() {
        if (this.f3530j == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, R.attr.f1672R);
            this.f3530j = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f3528h);
            this.f3530j.setContentDescription(this.f3529i);
            LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.f2126a = (this.f3536p & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 8388611;
            layoutParamsGenerateDefaultLayoutParams.f3554b = 2;
            this.f3530j.setLayoutParams(layoutParamsGenerateDefaultLayoutParams);
            this.f3530j.setOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.Toolbar.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    Toolbar.this.m1887e();
                }
            });
        }
    }

    @Nullable
    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f3530j;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Nullable
    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f3530j;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        RtlSpacingHelper rtlSpacingHelper = this.f3542v;
        if (rtlSpacingHelper != null) {
            return rtlSpacingHelper.m1704a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i3 = this.f3544x;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        RtlSpacingHelper rtlSpacingHelper = this.f3542v;
        if (rtlSpacingHelper != null) {
            return rtlSpacingHelper.m1705b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        RtlSpacingHelper rtlSpacingHelper = this.f3542v;
        if (rtlSpacingHelper != null) {
            return rtlSpacingHelper.m1706c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        RtlSpacingHelper rtlSpacingHelper = this.f3542v;
        if (rtlSpacingHelper != null) {
            return rtlSpacingHelper.m1707d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i3 = this.f3543w;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuBuilder menuBuilderM1286v;
        ActionMenuView actionMenuView = this.f3523b;
        return (actionMenuView == null || (menuBuilderM1286v = actionMenuView.m1286v()) == null || !menuBuilderM1286v.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f3544x, 0));
    }

    public int getCurrentContentInsetLeft() {
        return ViewCompat.m27870F(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return ViewCompat.m27870F(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f3543w, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f3527g;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f3527g;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m1865j();
        return this.f3523b.getMenu();
    }

    @Nullable
    @RestrictTo
    View getNavButtonView() {
        return this.f3526f;
    }

    @Nullable
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f3526f;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Nullable
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f3526f;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.f3514N;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        m1865j();
        return this.f3523b.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f3532l;
    }

    @StyleRes
    public int getPopupTheme() {
        return this.f3533m;
    }

    public CharSequence getSubtitle() {
        return this.f3501A;
    }

    @Nullable
    @RestrictTo
    final TextView getSubtitleTextView() {
        return this.f3525d;
    }

    public CharSequence getTitle() {
        return this.f3546z;
    }

    public int getTitleMarginBottom() {
        return this.f3541u;
    }

    public int getTitleMarginEnd() {
        return this.f3539s;
    }

    public int getTitleMarginStart() {
        return this.f3538r;
    }

    public int getTitleMarginTop() {
        return this.f3540t;
    }

    @Nullable
    @RestrictTo
    final TextView getTitleTextView() {
        return this.f3524c;
    }

    @RestrictTo
    public DecorToolbar getWrapper() {
        if (this.f3513M == null) {
            this.f3513M = new ToolbarWidgetWrapper(this, true);
        }
        return this.f3513M;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ActionBar.LayoutParams) {
            return new LayoutParams((ActionBar.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m1884R();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f3522V);
        m1884R();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f3505E = false;
        }
        if (!this.f3505E) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f3505E = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f3505E = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0268  */
    /* JADX WARN: Code duplicated, block: B:102:0x028a  */
    /* JADX WARN: Code duplicated, block: B:104:0x028d  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a1 A[LOOP:0: B:106:0x029f->B:107:0x02a1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x02c3 A[LOOP:1: B:109:0x02c1->B:110:0x02c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x02ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:116:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:119:0x02fc A[LOOP:2: B:118:0x02fa->B:119:0x02fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    /* JADX WARN: Code duplicated, block: B:49:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:51:0x012f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:54:0x0136  */
    /* JADX WARN: Code duplicated, block: B:57:0x0146  */
    /* JADX WARN: Code duplicated, block: B:59:0x014e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x0167  */
    /* JADX WARN: Code duplicated, block: B:68:0x016b  */
    /* JADX WARN: Code duplicated, block: B:70:0x017d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0180  */
    /* JADX WARN: Code duplicated, block: B:73:0x018b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0197  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:88:0x021b  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0229  */
    /* JADX WARN: Code duplicated, block: B:95:0x022e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0242  */
    /* JADX WARN: Code duplicated, block: B:99:0x0265  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int iM1853C;
        int iM1854D;
        int iMax;
        int iMin;
        boolean zM1860P;
        boolean zM1860P2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        boolean z3;
        int i7;
        int i8;
        int paddingTop;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int iMax2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int size;
        int iM1853C2;
        int i21;
        int i22;
        int size2;
        int i23;
        int i24;
        int i25;
        int size3;
        boolean z4 = ViewCompat.m27870F(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.f3508H;
        iArr[1] = 0;
        iArr[0] = 0;
        int iM27872G = ViewCompat.m27872G(this);
        int iMin2 = iM27872G >= 0 ? Math.min(iM27872G, i6 - i4) : 0;
        if (m1860P(this.f3526f)) {
            if (z4) {
                iM1854D = m1854D(this.f3526f, i26, iArr, iMin2);
                iM1853C = paddingLeft;
            } else {
                iM1853C = m1853C(this.f3526f, paddingLeft, iArr, iMin2);
            }
            if (m1860P(this.f3530j)) {
                if (z4) {
                    iM1854D = m1854D(this.f3530j, iM1854D, iArr, iMin2);
                } else {
                    iM1853C = m1853C(this.f3530j, iM1853C, iArr, iMin2);
                }
            }
            if (m1860P(this.f3523b)) {
                if (z4) {
                    iM1853C = m1853C(this.f3523b, iM1853C, iArr, iMin2);
                } else {
                    iM1854D = m1854D(this.f3523b, iM1854D, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iM1853C);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iM1854D));
            iMax = Math.max(iM1853C, currentContentInsetLeft);
            iMin = Math.min(iM1854D, i26 - currentContentInsetRight);
            if (m1860P(this.f3531k)) {
                if (z4) {
                    iMin = m1854D(this.f3531k, iMin, iArr, iMin2);
                } else {
                    iMax = m1853C(this.f3531k, iMax, iArr, iMin2);
                }
            }
            if (m1860P(this.f3527g)) {
                if (z4) {
                    iMin = m1854D(this.f3527g, iMin, iArr, iMin2);
                } else {
                    iMax = m1853C(this.f3527g, iMax, iArr, iMin2);
                }
            }
            zM1860P = m1860P(this.f3524c);
            zM1860P2 = m1860P(this.f3525d);
            if (zM1860P) {
                LayoutParams layoutParams3 = (LayoutParams) this.f3524c.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin + this.f3524c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zM1860P2) {
                LayoutParams layoutParams4 = (LayoutParams) this.f3525d.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin + this.f3525d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
            }
            if (!zM1860P || zM1860P2) {
                if (zM1860P) {
                    textView = this.f3524c;
                } else {
                    textView = this.f3525d;
                }
                if (zM1860P2) {
                    textView2 = this.f3525d;
                } else {
                    textView2 = this.f3524c;
                }
                layoutParams = (LayoutParams) textView.getLayoutParams();
                layoutParams2 = (LayoutParams) textView2.getLayoutParams();
                z3 = (!zM1860P && this.f3524c.getMeasuredWidth() > 0) || (zM1860P2 && this.f3525d.getMeasuredWidth() > 0);
                i7 = this.f3545y & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                i8 = paddingLeft;
                if (i7 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + this.f3540t;
                } else if (i7 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i16 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    i17 = this.f3540t;
                    if (iMax2 < i16 + i17) {
                        iMax2 = i16 + i17;
                    } else {
                        i18 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                        i19 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        i20 = this.f3541u;
                        if (i18 < i19 + i20) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i20) - i18));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - this.f3541u) - measuredHeight;
                }
                if (z4) {
                    if (z3) {
                        i13 = this.f3538r;
                    } else {
                        i13 = 0;
                    }
                    int i27 = i13 - iArr[1];
                    iMin -= Math.max(0, i27);
                    iArr[1] = Math.max(0, -i27);
                    if (zM1860P) {
                        LayoutParams layoutParams5 = (LayoutParams) this.f3524c.getLayoutParams();
                        int measuredWidth = iMin - this.f3524c.getMeasuredWidth();
                        int measuredHeight2 = this.f3524c.getMeasuredHeight() + paddingTop;
                        this.f3524c.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i14 = measuredWidth - this.f3539s;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin;
                    } else {
                        i14 = iMin;
                    }
                    if (zM1860P2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f3525d.getLayoutParams())).topMargin;
                        this.f3525d.layout(iMin - this.f3525d.getMeasuredWidth(), i28, iMin, this.f3525d.getMeasuredHeight() + i28);
                        i15 = iMin - this.f3539s;
                    } else {
                        i15 = iMin;
                    }
                    if (z3) {
                        iMin = Math.min(i14, i15);
                    }
                    iMax = iMax;
                } else {
                    if (z3) {
                        i9 = this.f3538r;
                    } else {
                        i9 = 0;
                    }
                    i10 = 0;
                    int i29 = i9 - iArr[0];
                    iMax += Math.max(0, i29);
                    iArr[0] = Math.max(0, -i29);
                    if (zM1860P) {
                        LayoutParams layoutParams6 = (LayoutParams) this.f3524c.getLayoutParams();
                        int measuredWidth2 = this.f3524c.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f3524c.getMeasuredHeight() + paddingTop;
                        this.f3524c.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i11 = measuredWidth2 + this.f3539s;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin;
                    } else {
                        i11 = iMax;
                    }
                    if (zM1860P2) {
                        int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f3525d.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f3525d.getMeasuredWidth() + iMax;
                        this.f3525d.layout(iMax, i30, measuredWidth3, this.f3525d.getMeasuredHeight() + i30);
                        i12 = measuredWidth3 + this.f3539s;
                    } else {
                        i12 = iMax;
                    }
                    if (z3) {
                        iMax = Math.max(i11, i12);
                    }
                }
                m1861b(this.f3506F, 3);
                size = this.f3506F.size();
                iM1853C2 = iMax;
                for (i21 = 0; i21 < size; i21++) {
                    iM1853C2 = m1853C((View) this.f3506F.get(i21), iM1853C2, iArr, iMin2);
                }
                i22 = iMin2;
                m1861b(this.f3506F, 5);
                size2 = this.f3506F.size();
                for (i23 = 0; i23 < size2; i23++) {
                    iMin = m1854D((View) this.f3506F.get(i23), iMin, iArr, i22);
                }
                m1861b(this.f3506F, 1);
                int iM1873u = m1873u(this.f3506F, iArr);
                i24 = (i8 + (((width - i8) - paddingRight) / 2)) - (iM1873u / 2);
                i25 = iM1873u + i24;
                if (i24 >= iM1853C2) {
                    if (i25 > iMin) {
                        iM1853C2 = i24 - (i25 - iMin);
                    } else {
                        iM1853C2 = i24;
                    }
                }
                size3 = this.f3506F.size();
                while (i10 < size3) {
                    iM1853C2 = m1853C((View) this.f3506F.get(i10), iM1853C2, iArr, i22);
                    i10++;
                }
                this.f3506F.clear();
            }
            i8 = paddingLeft;
            iMin2 = iMin2;
            i10 = 0;
            m1861b(this.f3506F, 3);
            size = this.f3506F.size();
            iM1853C2 = iMax;
            while (i21 < size) {
                iM1853C2 = m1853C((View) this.f3506F.get(i21), iM1853C2, iArr, iMin2);
            }
            i22 = iMin2;
            m1861b(this.f3506F, 5);
            size2 = this.f3506F.size();
            while (i23 < size2) {
                iMin = m1854D((View) this.f3506F.get(i23), iMin, iArr, i22);
            }
            m1861b(this.f3506F, 1);
            int iM1873u2 = m1873u(this.f3506F, iArr);
            i24 = (i8 + (((width - i8) - paddingRight) / 2)) - (iM1873u2 / 2);
            i25 = iM1873u2 + i24;
            if (i24 >= iM1853C2) {
                if (i25 > iMin) {
                    iM1853C2 = i24 - (i25 - iMin);
                } else {
                    iM1853C2 = i24;
                }
            }
            size3 = this.f3506F.size();
            while (i10 < size3) {
                iM1853C2 = m1853C((View) this.f3506F.get(i10), iM1853C2, iArr, i22);
                i10++;
            }
            this.f3506F.clear();
        }
        iM1853C = paddingLeft;
        iM1854D = i26;
        if (m1860P(this.f3530j)) {
            if (z4) {
                iM1854D = m1854D(this.f3530j, iM1854D, iArr, iMin2);
            } else {
                iM1853C = m1853C(this.f3530j, iM1853C, iArr, iMin2);
            }
        }
        if (m1860P(this.f3523b)) {
            if (z4) {
                iM1853C = m1853C(this.f3523b, iM1853C, iArr, iMin2);
            } else {
                iM1854D = m1854D(this.f3523b, iM1854D, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM1853C);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iM1854D));
        iMax = Math.max(iM1853C, currentContentInsetLeft2);
        iMin = Math.min(iM1854D, i26 - currentContentInsetRight2);
        if (m1860P(this.f3531k)) {
            if (z4) {
                iMin = m1854D(this.f3531k, iMin, iArr, iMin2);
            } else {
                iMax = m1853C(this.f3531k, iMax, iArr, iMin2);
            }
        }
        if (m1860P(this.f3527g)) {
            if (z4) {
                iMin = m1854D(this.f3527g, iMin, iArr, iMin2);
            } else {
                iMax = m1853C(this.f3527g, iMax, iArr, iMin2);
            }
        }
        zM1860P = m1860P(this.f3524c);
        zM1860P2 = m1860P(this.f3525d);
        if (zM1860P) {
            LayoutParams layoutParams7 = (LayoutParams) this.f3524c.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) layoutParams7).topMargin + this.f3524c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams7).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zM1860P2) {
            LayoutParams layoutParams8 = (LayoutParams) this.f3525d.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) layoutParams8).topMargin + this.f3525d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams8).bottomMargin;
        }
        if (zM1860P) {
            if (zM1860P) {
                textView = this.f3524c;
            } else {
                textView = this.f3525d;
            }
            if (zM1860P2) {
                textView2 = this.f3525d;
            } else {
                textView2 = this.f3524c;
            }
            layoutParams = (LayoutParams) textView.getLayoutParams();
            layoutParams2 = (LayoutParams) textView2.getLayoutParams();
            if (zM1860P) {
            }
            i7 = this.f3545y & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            i8 = paddingLeft;
            if (i7 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + this.f3540t;
            } else if (i7 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i16 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                i17 = this.f3540t;
                if (iMax2 < i16 + i17) {
                    iMax2 = i16 + i17;
                } else {
                    i18 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i19 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    i20 = this.f3541u;
                    if (i18 < i19 + i20) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i20) - i18));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - this.f3541u) - measuredHeight;
            }
            if (z4) {
                if (z3) {
                    i13 = this.f3538r;
                } else {
                    i13 = 0;
                }
                int i210 = i13 - iArr[1];
                iMin -= Math.max(0, i210);
                iArr[1] = Math.max(0, -i210);
                if (zM1860P) {
                    LayoutParams layoutParams9 = (LayoutParams) this.f3524c.getLayoutParams();
                    int measuredWidth4 = iMin - this.f3524c.getMeasuredWidth();
                    int measuredHeight4 = this.f3524c.getMeasuredHeight() + paddingTop;
                    this.f3524c.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i14 = measuredWidth4 - this.f3539s;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) layoutParams9).bottomMargin;
                } else {
                    i14 = iMin;
                }
                if (zM1860P2) {
                    int i211 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f3525d.getLayoutParams())).topMargin;
                    this.f3525d.layout(iMin - this.f3525d.getMeasuredWidth(), i211, iMin, this.f3525d.getMeasuredHeight() + i211);
                    i15 = iMin - this.f3539s;
                } else {
                    i15 = iMin;
                }
                if (z3) {
                    iMin = Math.min(i14, i15);
                }
                iMax = iMax;
                i10 = 0;
            } else {
                if (z3) {
                    i9 = this.f3538r;
                } else {
                    i9 = 0;
                }
                i10 = 0;
                int i212 = i9 - iArr[0];
                iMax += Math.max(0, i212);
                iArr[0] = Math.max(0, -i212);
                if (zM1860P) {
                    LayoutParams layoutParams10 = (LayoutParams) this.f3524c.getLayoutParams();
                    int measuredWidth5 = this.f3524c.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f3524c.getMeasuredHeight() + paddingTop;
                    this.f3524c.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i11 = measuredWidth5 + this.f3539s;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) layoutParams10).bottomMargin;
                } else {
                    i11 = iMax;
                }
                if (zM1860P2) {
                    int i31 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f3525d.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f3525d.getMeasuredWidth() + iMax;
                    this.f3525d.layout(iMax, i31, measuredWidth6, this.f3525d.getMeasuredHeight() + i31);
                    i12 = measuredWidth6 + this.f3539s;
                } else {
                    i12 = iMax;
                }
                if (z3) {
                    iMax = Math.max(i11, i12);
                }
            }
        } else {
            if (zM1860P) {
                textView = this.f3524c;
            } else {
                textView = this.f3525d;
            }
            if (zM1860P2) {
                textView2 = this.f3525d;
            } else {
                textView2 = this.f3524c;
            }
            layoutParams = (LayoutParams) textView.getLayoutParams();
            layoutParams2 = (LayoutParams) textView2.getLayoutParams();
            if (zM1860P) {
            }
            i7 = this.f3545y & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            i8 = paddingLeft;
            if (i7 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + this.f3540t;
            } else if (i7 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i16 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                i17 = this.f3540t;
                if (iMax2 < i16 + i17) {
                    iMax2 = i16 + i17;
                } else {
                    i18 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i19 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                    i20 = this.f3541u;
                    if (i18 < i19 + i20) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + i20) - i18));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) - this.f3541u) - measuredHeight;
            }
            if (z4) {
                if (z3) {
                    i13 = this.f3538r;
                } else {
                    i13 = 0;
                }
                int i213 = i13 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zM1860P) {
                    LayoutParams layoutParams11 = (LayoutParams) this.f3524c.getLayoutParams();
                    int measuredWidth7 = iMin - this.f3524c.getMeasuredWidth();
                    int measuredHeight6 = this.f3524c.getMeasuredHeight() + paddingTop;
                    this.f3524c.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i14 = measuredWidth7 - this.f3539s;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) layoutParams11).bottomMargin;
                } else {
                    i14 = iMin;
                }
                if (zM1860P2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f3525d.getLayoutParams())).topMargin;
                    this.f3525d.layout(iMin - this.f3525d.getMeasuredWidth(), i214, iMin, this.f3525d.getMeasuredHeight() + i214);
                    i15 = iMin - this.f3539s;
                } else {
                    i15 = iMin;
                }
                if (z3) {
                    iMin = Math.min(i14, i15);
                }
                iMax = iMax;
                i10 = 0;
            } else {
                if (z3) {
                    i9 = this.f3538r;
                } else {
                    i9 = 0;
                }
                i10 = 0;
                int i215 = i9 - iArr[0];
                iMax += Math.max(0, i215);
                iArr[0] = Math.max(0, -i215);
                if (zM1860P) {
                    LayoutParams layoutParams12 = (LayoutParams) this.f3524c.getLayoutParams();
                    int measuredWidth8 = this.f3524c.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f3524c.getMeasuredHeight() + paddingTop;
                    this.f3524c.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i11 = measuredWidth8 + this.f3539s;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) layoutParams12).bottomMargin;
                } else {
                    i11 = iMax;
                }
                if (zM1860P2) {
                    int i32 = paddingTop + ((ViewGroup.MarginLayoutParams) ((LayoutParams) this.f3525d.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f3525d.getMeasuredWidth() + iMax;
                    this.f3525d.layout(iMax, i32, measuredWidth9, this.f3525d.getMeasuredHeight() + i32);
                    i12 = measuredWidth9 + this.f3539s;
                } else {
                    i12 = iMax;
                }
                if (z3) {
                    iMax = Math.max(i11, i12);
                }
            }
        }
        m1861b(this.f3506F, 3);
        size = this.f3506F.size();
        iM1853C2 = iMax;
        while (i21 < size) {
            iM1853C2 = m1853C((View) this.f3506F.get(i21), iM1853C2, iArr, iMin2);
        }
        i22 = iMin2;
        m1861b(this.f3506F, 5);
        size2 = this.f3506F.size();
        while (i23 < size2) {
            iMin = m1854D((View) this.f3506F.get(i23), iMin, iArr, i22);
        }
        m1861b(this.f3506F, 1);
        int iM1873u3 = m1873u(this.f3506F, iArr);
        i24 = (i8 + (((width - i8) - paddingRight) / 2)) - (iM1873u3 / 2);
        i25 = iM1873u3 + i24;
        if (i24 >= iM1853C2) {
            if (i25 > iMin) {
                iM1853C2 = i24 - (i25 - iMin);
            } else {
                iM1853C2 = i24;
            }
        }
        size3 = this.f3506F.size();
        while (i10 < size3) {
            iM1853C2 = m1853C((View) this.f3506F.get(i10), iM1853C2, iArr, i22);
            i10++;
        }
        this.f3506F.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int iCombineMeasuredStates2;
        int iMax2;
        int measuredHeight;
        int[] iArr = this.f3508H;
        boolean zM1938b = ViewUtils.m1938b(this);
        int i5 = !zM1938b ? 1 : 0;
        if (m1860P(this.f3526f)) {
            m1856F(this.f3526f, i3, 0, i4, 0, this.f3537q);
            measuredWidth = this.f3526f.getMeasuredWidth() + m1871s(this.f3526f);
            iMax = Math.max(0, this.f3526f.getMeasuredHeight() + m1872t(this.f3526f));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f3526f.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m1860P(this.f3530j)) {
            m1856F(this.f3530j, i3, 0, i4, 0, this.f3537q);
            measuredWidth = this.f3530j.getMeasuredWidth() + m1871s(this.f3530j);
            iMax = Math.max(iMax, this.f3530j.getMeasuredHeight() + m1872t(this.f3530j));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f3530j.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr[zM1938b ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (m1860P(this.f3523b)) {
            m1856F(this.f3523b, i3, iMax3, i4, 0, this.f3537q);
            measuredWidth2 = this.f3523b.getMeasuredWidth() + m1871s(this.f3523b);
            iMax = Math.max(iMax, this.f3523b.getMeasuredHeight() + m1872t(this.f3523b));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f3523b.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr[i5] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (m1860P(this.f3531k)) {
            iMax4 += m1855E(this.f3531k, i3, iMax4, i4, 0, iArr);
            iMax = Math.max(iMax, this.f3531k.getMeasuredHeight() + m1872t(this.f3531k));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f3531k.getMeasuredState());
        }
        if (m1860P(this.f3527g)) {
            iMax4 += m1855E(this.f3527g, i3, iMax4, i4, 0, iArr);
            iMax = Math.max(iMax, this.f3527g.getMeasuredHeight() + m1872t(this.f3527g));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f3527g.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (((LayoutParams) childAt.getLayoutParams()).f3554b == 0 && m1860P(childAt)) {
                iMax4 += m1855E(childAt, i3, iMax4, i4, 0, iArr);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + m1872t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i7 = this.f3540t + this.f3541u;
        int i8 = this.f3538r + this.f3539s;
        if (m1860P(this.f3524c)) {
            m1855E(this.f3524c, i3, iMax4 + i8, i4, i7, iArr);
            int measuredWidth3 = this.f3524c.getMeasuredWidth() + m1871s(this.f3524c);
            measuredHeight = this.f3524c.getMeasuredHeight() + m1872t(this.f3524c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f3524c.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            measuredHeight = 0;
        }
        if (m1860P(this.f3525d)) {
            iMax2 = Math.max(iMax2, m1855E(this.f3525d, i3, iMax4 + i8, i4, measuredHeight + i7, iArr));
            measuredHeight += this.f3525d.getMeasuredHeight() + m1872t(this.f3525d);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f3525d.getMeasuredState());
        }
        int iMax5 = Math.max(iMax, measuredHeight);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax4 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i3, (-16777216) & iCombineMeasuredStates2), m1859O() ? 0 : View.resolveSizeAndState(Math.max(iMax5 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i4, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m28827c());
        ActionMenuView actionMenuView = this.f3523b;
        MenuBuilder menuBuilderM1286v = actionMenuView != null ? actionMenuView.m1286v() : null;
        int i3 = savedState.f3555d;
        if (i3 != 0 && this.f3515O != null && menuBuilderM1286v != null && (menuItemFindItem = menuBuilderM1286v.findItem(i3)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.f3556f) {
            m1858H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        m1863h();
        this.f3542v.m1709f(i3 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        MenuItemImpl menuItemImpl;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = this.f3515O;
        if (expandedActionViewMenuPresenter != null && (menuItemImpl = expandedActionViewMenuPresenter.f3552c) != null) {
            savedState.f3555d = menuItemImpl.getItemId();
        }
        savedState.f3556f = m1876B();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3504D = false;
        }
        if (!this.f3504D) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f3504D = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f3504D = false;
        }
        return true;
    }

    @Override // androidx.core.view.MenuHost
    public void removeMenuProvider(MenuProvider menuProvider) {
        this.f3509I.m27776l(menuProvider);
    }

    public void setBackInvokedCallbackEnabled(boolean z2) {
        if (this.f3521U != z2) {
            this.f3521U = z2;
            m1884R();
        }
    }

    public void setCollapseContentDescription(@StringRes int i3) {
        setCollapseContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setCollapseContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1889g();
        }
        ImageButton imageButton = this.f3530j;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(@DrawableRes int i3) {
        setCollapseIcon(AppCompatResources.m875b(getContext(), i3));
    }

    public void setCollapseIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            m1889g();
            this.f3530j.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f3530j;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f3528h);
            }
        }
    }

    @RestrictTo
    public void setCollapsible(boolean z2) {
        this.f3518R = z2;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f3544x) {
            this.f3544x = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f3543w) {
            this.f3543w = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(@DrawableRes int i3) {
        setLogo(AppCompatResources.m875b(getContext(), i3));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m1864i();
            if (!m1874z(this.f3527g)) {
                m1862c(this.f3527g, true);
            }
        } else {
            ImageView imageView = this.f3527g;
            if (imageView != null && m1874z(imageView)) {
                removeView(this.f3527g);
                this.f3507G.remove(this.f3527g);
            }
        }
        ImageView imageView2 = this.f3527g;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(@StringRes int i3) {
        setLogoDescription(getContext().getText(i3));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1864i();
        }
        ImageView imageView = this.f3527g;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(@StringRes int i3) {
        setNavigationContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setNavigationContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1867l();
        }
        ImageButton imageButton = this.f3526f;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            TooltipCompat.m1915a(this.f3526f, charSequence);
        }
    }

    public void setNavigationIcon(@DrawableRes int i3) {
        setNavigationIcon(AppCompatResources.m875b(getContext(), i3));
    }

    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            m1867l();
            if (!m1874z(this.f3526f)) {
                m1862c(this.f3526f, true);
            }
        } else {
            ImageButton imageButton = this.f3526f;
            if (imageButton != null && m1874z(imageButton)) {
                removeView(this.f3526f);
                this.f3507G.remove(this.f3526f);
            }
        }
        ImageButton imageButton2 = this.f3526f;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m1867l();
        this.f3526f.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener onMenuItemClickListener) {
        this.f3511K = onMenuItemClickListener;
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        m1865j();
        this.f3523b.setOverflowIcon(drawable);
    }

    public void setPopupTheme(@StyleRes int i3) {
        if (this.f3533m != i3) {
            this.f3533m = i3;
            if (i3 == 0) {
                this.f3532l = getContext();
            } else {
                this.f3532l = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    public void setSubtitle(@StringRes int i3) {
        setSubtitle(getContext().getText(i3));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f3525d;
            if (textView != null && m1874z(textView)) {
                removeView(this.f3525d);
                this.f3507G.remove(this.f3525d);
            }
        } else {
            if (this.f3525d == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f3525d = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f3525d.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f3535o;
                if (i3 != 0) {
                    this.f3525d.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.f3503C;
                if (colorStateList != null) {
                    this.f3525d.setTextColor(colorStateList);
                }
            }
            if (!m1874z(this.f3525d)) {
                m1862c(this.f3525d, true);
            }
        }
        TextView textView2 = this.f3525d;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f3501A = charSequence;
    }

    public void setSubtitleTextColor(@ColorInt int i3) {
        setSubtitleTextColor(ColorStateList.valueOf(i3));
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f3503C = colorStateList;
        TextView textView = this.f3525d;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(@StringRes int i3) {
        setTitle(getContext().getText(i3));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f3524c;
            if (textView != null && m1874z(textView)) {
                removeView(this.f3524c);
                this.f3507G.remove(this.f3524c);
            }
        } else {
            if (this.f3524c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f3524c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f3524c.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f3534n;
                if (i3 != 0) {
                    this.f3524c.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.f3502B;
                if (colorStateList != null) {
                    this.f3524c.setTextColor(colorStateList);
                }
            }
            if (!m1874z(this.f3524c)) {
                m1862c(this.f3524c, true);
            }
        }
        TextView textView2 = this.f3524c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f3546z = charSequence;
    }

    public void setTitleMarginBottom(int i3) {
        this.f3541u = i3;
        requestLayout();
    }

    public void setTitleMarginEnd(int i3) {
        this.f3539s = i3;
        requestLayout();
    }

    public void setTitleMarginStart(int i3) {
        this.f3538r = i3;
        requestLayout();
    }

    public void setTitleMarginTop(int i3) {
        this.f3540t = i3;
        requestLayout();
    }

    public void setTitleTextColor(@ColorInt int i3) {
        setTitleTextColor(ColorStateList.valueOf(i3));
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f3502B = colorStateList;
        TextView textView = this.f3524c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: v */
    public boolean m1893v() {
        ExpandedActionViewMenuPresenter expandedActionViewMenuPresenter = this.f3515O;
        return (expandedActionViewMenuPresenter == null || expandedActionViewMenuPresenter.f3552c == null) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public boolean m1894w() {
        ActionMenuView actionMenuView = this.f3523b;
        return actionMenuView != null && actionMenuView.m1282p();
    }

    /* JADX INFO: renamed from: x */
    public void mo1895x(int i3) {
        getMenuInflater().inflate(i3, getMenu());
    }

    /* JADX INFO: renamed from: y */
    public void m1896y() {
        Iterator it = this.f3510J.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        m1857G();
    }
}
