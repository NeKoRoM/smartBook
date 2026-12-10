package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.BaseMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ActionProvider;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
class ActionMenuPresenter extends BaseMenuPresenter implements ActionProvider.SubUiVisibilityListener {

    /* JADX INFO: renamed from: A */
    OverflowPopup f2959A;

    /* JADX INFO: renamed from: B */
    ActionButtonSubmenu f2960B;

    /* JADX INFO: renamed from: C */
    OpenOverflowRunnable f2961C;

    /* JADX INFO: renamed from: D */
    private ActionMenuPopupCallback f2962D;

    /* JADX INFO: renamed from: E */
    final PopupPresenterCallback f2963E;

    /* JADX INFO: renamed from: F */
    int f2964F;

    /* JADX INFO: renamed from: m */
    OverflowMenuButton f2965m;

    /* JADX INFO: renamed from: n */
    private Drawable f2966n;

    /* JADX INFO: renamed from: o */
    private boolean f2967o;

    /* JADX INFO: renamed from: p */
    private boolean f2968p;

    /* JADX INFO: renamed from: q */
    private boolean f2969q;

    /* JADX INFO: renamed from: r */
    private int f2970r;

    /* JADX INFO: renamed from: s */
    private int f2971s;

    /* JADX INFO: renamed from: t */
    private int f2972t;

    /* JADX INFO: renamed from: u */
    private boolean f2973u;

    /* JADX INFO: renamed from: v */
    private boolean f2974v;

    /* JADX INFO: renamed from: w */
    private boolean f2975w;

    /* JADX INFO: renamed from: x */
    private boolean f2976x;

    /* JADX INFO: renamed from: y */
    private int f2977y;

    /* JADX INFO: renamed from: z */
    private final SparseBooleanArray f2978z;

    /* JADX INFO: loaded from: classes14.dex */
    private class ActionButtonSubmenu extends MenuPopupHelper {
        public ActionButtonSubmenu(Context context, SubMenuBuilder subMenuBuilder, View view) {
            super(context, subMenuBuilder, view, false, R.attr.f1686m);
            if (!((MenuItemImpl) subMenuBuilder.getItem()).m1157l()) {
                View view2 = ActionMenuPresenter.this.f2965m;
                m1193f(view2 == null ? (View) ((BaseMenuPresenter) ActionMenuPresenter.this).f2692k : view2);
            }
            m1197j(ActionMenuPresenter.this.f2963E);
        }

        @Override // androidx.appcompat.view.menu.MenuPopupHelper
        /* JADX INFO: renamed from: e */
        protected void mo1192e() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f2960B = null;
            actionMenuPresenter.f2964F = 0;
            super.mo1192e();
        }
    }

    private class ActionMenuPopupCallback extends ActionMenuItemView.PopupCallback {
        ActionMenuPopupCallback() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.PopupCallback
        /* JADX INFO: renamed from: a */
        public ShowableListMenu mo1020a() {
            ActionButtonSubmenu actionButtonSubmenu = ActionMenuPresenter.this.f2960B;
            if (actionButtonSubmenu != null) {
                return actionButtonSubmenu.m1190c();
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private class OpenOverflowRunnable implements Runnable {

        /* JADX INFO: renamed from: b */
        private OverflowPopup f2981b;

        public OpenOverflowRunnable(OverflowPopup overflowPopup) {
            this.f2981b = overflowPopup;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((BaseMenuPresenter) ActionMenuPresenter.this).f2686d != null) {
                ((BaseMenuPresenter) ActionMenuPresenter.this).f2686d.m1123d();
            }
            View view = (View) ((BaseMenuPresenter) ActionMenuPresenter.this).f2692k;
            if (view != null && view.getWindowToken() != null && this.f2981b.m1199m()) {
                ActionMenuPresenter.this.f2959A = this.f2981b;
            }
            ActionMenuPresenter.this.f2961C = null;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class OverflowMenuButton extends AppCompatImageView implements ActionMenuView.ActionMenuChildView {
        public OverflowMenuButton(Context context) {
            super(context, null, R.attr.f1685l);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            TooltipCompat.m1915a(this, getContentDescription());
            setOnTouchListener(new ForwardingListener(this) { // from class: androidx.appcompat.widget.ActionMenuPresenter.OverflowMenuButton.1
                @Override // androidx.appcompat.widget.ForwardingListener
                /* JADX INFO: renamed from: b */
                public ShowableListMenu mo1018b() {
                    OverflowPopup overflowPopup = ActionMenuPresenter.this.f2959A;
                    if (overflowPopup == null) {
                        return null;
                    }
                    return overflowPopup.m1190c();
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* JADX INFO: renamed from: c */
                public boolean mo1019c() {
                    ActionMenuPresenter.this.m1269N();
                    return true;
                }

                @Override // androidx.appcompat.widget.ForwardingListener
                /* JADX INFO: renamed from: d */
                public boolean mo1271d() {
                    ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                    if (actionMenuPresenter.f2961C != null) {
                        return false;
                    }
                    actionMenuPresenter.m1260E();
                    return true;
                }
            });
        }

        @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
        /* JADX INFO: renamed from: a */
        public boolean mo1013a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
        /* JADX INFO: renamed from: d */
        public boolean mo1014d() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.m1269N();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i3, int i4, int i5, int i6) {
            boolean frame = super.setFrame(i3, i4, i5, i6);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                DrawableCompat.m27193l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private class OverflowPopup extends MenuPopupHelper {
        public OverflowPopup(Context context, MenuBuilder menuBuilder, View view, boolean z2) {
            super(context, menuBuilder, view, z2, R.attr.f1686m);
            m1195h(8388613);
            m1197j(ActionMenuPresenter.this.f2963E);
        }

        @Override // androidx.appcompat.view.menu.MenuPopupHelper
        /* JADX INFO: renamed from: e */
        protected void mo1192e() {
            if (((BaseMenuPresenter) ActionMenuPresenter.this).f2686d != null) {
                ((BaseMenuPresenter) ActionMenuPresenter.this).f2686d.close();
            }
            ActionMenuPresenter.this.f2959A = null;
            super.mo1192e();
        }
    }

    private class PopupPresenterCallback implements MenuPresenter.Callback {
        PopupPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: b */
        public void mo727b(MenuBuilder menuBuilder, boolean z2) {
            if (menuBuilder instanceof SubMenuBuilder) {
                menuBuilder.mo1098F().m1125e(false);
            }
            MenuPresenter.Callback callbackM1033p = ActionMenuPresenter.this.m1033p();
            if (callbackM1033p != null) {
                callbackM1033p.mo727b(menuBuilder, z2);
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: c */
        public boolean mo728c(MenuBuilder menuBuilder) {
            if (menuBuilder == ((BaseMenuPresenter) ActionMenuPresenter.this).f2686d) {
                return false;
            }
            ActionMenuPresenter.this.f2964F = ((SubMenuBuilder) menuBuilder).getItem().getItemId();
            MenuPresenter.Callback callbackM1033p = ActionMenuPresenter.this.m1033p();
            if (callbackM1033p != null) {
                return callbackM1033p.mo728c(menuBuilder);
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @SuppressLint({"BanParcelableUsage"})
    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: androidx.appcompat.widget.ActionMenuPresenter.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i3) {
                return new SavedState[i3];
            }
        };

        /* JADX INFO: renamed from: b */
        public int f2988b;

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f2988b = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f2988b);
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, R.layout.f1819c, R.layout.f1818b);
        this.f2978z = new SparseBooleanArray();
        this.f2963E = new PopupPresenterCallback();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C */
    private View m1251C(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f2692k;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if ((childAt instanceof MenuView.ItemView) && ((MenuView.ItemView) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public boolean m1258B() {
        return m1260E() | m1261F();
    }

    /* JADX INFO: renamed from: D */
    public Drawable m1259D() {
        OverflowMenuButton overflowMenuButton = this.f2965m;
        if (overflowMenuButton != null) {
            return overflowMenuButton.getDrawable();
        }
        if (this.f2967o) {
            return this.f2966n;
        }
        return null;
    }

    /* JADX INFO: renamed from: E */
    public boolean m1260E() {
        Object obj;
        OpenOverflowRunnable openOverflowRunnable = this.f2961C;
        if (openOverflowRunnable != null && (obj = this.f2692k) != null) {
            ((View) obj).removeCallbacks(openOverflowRunnable);
            this.f2961C = null;
            return true;
        }
        OverflowPopup overflowPopup = this.f2959A;
        if (overflowPopup == null) {
            return false;
        }
        overflowPopup.m1189b();
        return true;
    }

    /* JADX INFO: renamed from: F */
    public boolean m1261F() {
        ActionButtonSubmenu actionButtonSubmenu = this.f2960B;
        if (actionButtonSubmenu == null) {
            return false;
        }
        actionButtonSubmenu.m1189b();
        return true;
    }

    /* JADX INFO: renamed from: G */
    public boolean m1262G() {
        return this.f2961C != null || m1263H();
    }

    /* JADX INFO: renamed from: H */
    public boolean m1263H() {
        OverflowPopup overflowPopup = this.f2959A;
        return overflowPopup != null && overflowPopup.m1191d();
    }

    /* JADX INFO: renamed from: I */
    public void m1264I(Configuration configuration) {
        if (!this.f2973u) {
            this.f2972t = ActionBarPolicy.m957b(this.f2685c).m960d();
        }
        MenuBuilder menuBuilder = this.f2686d;
        if (menuBuilder != null) {
            menuBuilder.mo1105M(true);
        }
    }

    /* JADX INFO: renamed from: J */
    public void m1265J(boolean z2) {
        this.f2976x = z2;
    }

    /* JADX INFO: renamed from: K */
    public void m1266K(ActionMenuView actionMenuView) {
        this.f2692k = actionMenuView;
        actionMenuView.mo1066d(this.f2686d);
    }

    /* JADX INFO: renamed from: L */
    public void m1267L(Drawable drawable) {
        OverflowMenuButton overflowMenuButton = this.f2965m;
        if (overflowMenuButton != null) {
            overflowMenuButton.setImageDrawable(drawable);
        } else {
            this.f2967o = true;
            this.f2966n = drawable;
        }
    }

    /* JADX INFO: renamed from: M */
    public void m1268M(boolean z2) {
        this.f2968p = z2;
        this.f2969q = true;
    }

    /* JADX INFO: renamed from: N */
    public boolean m1269N() {
        MenuBuilder menuBuilder;
        if (!this.f2968p || m1263H() || (menuBuilder = this.f2686d) == null || this.f2692k == null || this.f2961C != null || menuBuilder.m1095B().isEmpty()) {
            return false;
        }
        OpenOverflowRunnable openOverflowRunnable = new OpenOverflowRunnable(new OverflowPopup(this.f2685c, this.f2686d, this.f2965m, true));
        this.f2961C = openOverflowRunnable;
        ((View) this.f2692k).post(openOverflowRunnable);
        return true;
    }

    @Override // androidx.core.view.ActionProvider.SubUiVisibilityListener
    /* JADX INFO: renamed from: a */
    public void mo1270a(boolean z2) {
        if (z2) {
            super.mo1029l(null);
            return;
        }
        MenuBuilder menuBuilder = this.f2686d;
        if (menuBuilder != null) {
            menuBuilder.m1125e(false);
        }
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: b */
    public void mo1021b(MenuBuilder menuBuilder, boolean z2) {
        m1258B();
        super.mo1021b(menuBuilder, z2);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: d */
    public Parcelable mo1051d() {
        SavedState savedState = new SavedState();
        savedState.f2988b = this.f2964F;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: e */
    public void mo1023e(boolean z2) {
        super.mo1023e(z2);
        ((View) this.f2692k).requestLayout();
        MenuBuilder menuBuilder = this.f2686d;
        boolean z3 = false;
        if (menuBuilder != null) {
            ArrayList arrayListM1138u = menuBuilder.m1138u();
            int size = arrayListM1138u.size();
            for (int i3 = 0; i3 < size; i3++) {
                ActionProvider actionProviderMo1006a = ((MenuItemImpl) arrayListM1138u.get(i3)).mo1006a();
                if (actionProviderMo1006a != null) {
                    actionProviderMo1006a.m27698i(this);
                }
            }
        }
        MenuBuilder menuBuilder2 = this.f2686d;
        ArrayList arrayListM1095B = menuBuilder2 != null ? menuBuilder2.m1095B() : null;
        if (this.f2968p && arrayListM1095B != null) {
            int size2 = arrayListM1095B.size();
            if (size2 == 1) {
                z3 = !((MenuItemImpl) arrayListM1095B.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if (this.f2965m == null) {
                this.f2965m = new OverflowMenuButton(this.f2684b);
            }
            ViewGroup viewGroup = (ViewGroup) this.f2965m.getParent();
            if (viewGroup != this.f2692k) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f2965m);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f2692k;
                actionMenuView.addView(this.f2965m, actionMenuView.m1280n());
            }
        } else {
            OverflowMenuButton overflowMenuButton = this.f2965m;
            if (overflowMenuButton != null) {
                Object parent = overflowMenuButton.getParent();
                Object obj = this.f2692k;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f2965m);
                }
            }
        }
        ((ActionMenuView) this.f2692k).setOverflowReserved(this.f2968p);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: f */
    public boolean mo1024f() {
        ArrayList arrayListM1099G;
        int size;
        int i3;
        int iM1274t;
        ActionMenuPresenter actionMenuPresenter = this;
        MenuBuilder menuBuilder = actionMenuPresenter.f2686d;
        View view = null;
        int i4 = 0;
        if (menuBuilder != null) {
            arrayListM1099G = menuBuilder.m1099G();
            size = arrayListM1099G.size();
        } else {
            arrayListM1099G = null;
            size = 0;
        }
        int i5 = actionMenuPresenter.f2972t;
        int i6 = actionMenuPresenter.f2971s;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f2692k;
        boolean z2 = false;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            MenuItemImpl menuItemImpl = (MenuItemImpl) arrayListM1099G.get(i9);
            if (menuItemImpl.m1160o()) {
                i7++;
            } else if (menuItemImpl.m1159n()) {
                i8++;
            } else {
                z2 = true;
            }
            if (actionMenuPresenter.f2976x && menuItemImpl.isActionViewExpanded()) {
                i5 = 0;
            }
        }
        if (actionMenuPresenter.f2968p && (z2 || i8 + i7 > i5)) {
            i5--;
        }
        int i10 = i5 - i7;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f2978z;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f2974v) {
            int i11 = actionMenuPresenter.f2977y;
            iM1274t = i6 / i11;
            i3 = i11 + ((i6 % i11) / iM1274t);
        } else {
            i3 = 0;
            iM1274t = 0;
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < size) {
            MenuItemImpl menuItemImpl2 = (MenuItemImpl) arrayListM1099G.get(i12);
            if (menuItemImpl2.m1160o()) {
                View viewMo1034q = actionMenuPresenter.mo1034q(menuItemImpl2, view, viewGroup);
                if (actionMenuPresenter.f2974v) {
                    iM1274t -= ActionMenuView.m1274t(viewMo1034q, i3, iM1274t, iMakeMeasureSpec, i4);
                } else {
                    viewMo1034q.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewMo1034q.getMeasuredWidth();
                i6 -= measuredWidth;
                if (i13 == 0) {
                    i13 = measuredWidth;
                }
                int groupId = menuItemImpl2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                menuItemImpl2.m1166u(true);
            } else {
                if (menuItemImpl2.m1159n()) {
                    int groupId2 = menuItemImpl2.getGroupId();
                    boolean z3 = sparseBooleanArray.get(groupId2);
                    boolean z4 = (i10 > 0 || z3) && i6 > 0 && (!actionMenuPresenter.f2974v || iM1274t > 0);
                    boolean z5 = z4;
                    if (z4) {
                        View viewMo1034q2 = actionMenuPresenter.mo1034q(menuItemImpl2, null, viewGroup);
                        if (actionMenuPresenter.f2974v) {
                            int iM1274t2 = ActionMenuView.m1274t(viewMo1034q2, i3, iM1274t, iMakeMeasureSpec, 0);
                            iM1274t -= iM1274t2;
                            if (iM1274t2 == 0) {
                                z5 = false;
                            }
                        } else {
                            viewMo1034q2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        }
                        boolean z6 = z5;
                        int measuredWidth2 = viewMo1034q2.getMeasuredWidth();
                        i6 -= measuredWidth2;
                        if (i13 == 0) {
                            i13 = measuredWidth2;
                        }
                        z4 = z6 & (!actionMenuPresenter.f2974v ? i6 + i13 <= 0 : i6 < 0);
                    }
                    if (z4 && groupId2 != 0) {
                        sparseBooleanArray.put(groupId2, true);
                    } else if (z3) {
                        sparseBooleanArray.put(groupId2, false);
                        for (int i14 = 0; i14 < i12; i14++) {
                            MenuItemImpl menuItemImpl3 = (MenuItemImpl) arrayListM1099G.get(i14);
                            if (menuItemImpl3.getGroupId() == groupId2) {
                                if (menuItemImpl3.m1157l()) {
                                    i10++;
                                }
                                menuItemImpl3.m1166u(false);
                            }
                        }
                    }
                    if (z4) {
                        i10--;
                    }
                    menuItemImpl2.m1166u(z4);
                } else {
                    size = size;
                    menuItemImpl2.m1166u(false);
                }
                i12++;
                view = null;
                actionMenuPresenter = this;
                size = size;
                i4 = 0;
            }
            i12++;
            view = null;
            actionMenuPresenter = this;
            size = size;
            i4 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: h */
    public void mo1026h(Context context, MenuBuilder menuBuilder) {
        super.mo1026h(context, menuBuilder);
        Resources resources = context.getResources();
        ActionBarPolicy actionBarPolicyM957b = ActionBarPolicy.m957b(context);
        if (!this.f2969q) {
            this.f2968p = actionBarPolicyM957b.m964h();
        }
        if (!this.f2975w) {
            this.f2970r = actionBarPolicyM957b.m959c();
        }
        if (!this.f2973u) {
            this.f2972t = actionBarPolicyM957b.m960d();
        }
        int measuredWidth = this.f2970r;
        if (this.f2968p) {
            if (this.f2965m == null) {
                OverflowMenuButton overflowMenuButton = new OverflowMenuButton(this.f2684b);
                this.f2965m = overflowMenuButton;
                if (this.f2967o) {
                    overflowMenuButton.setImageDrawable(this.f2966n);
                    this.f2966n = null;
                    this.f2967o = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f2965m.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f2965m.getMeasuredWidth();
        } else {
            this.f2965m = null;
        }
        this.f2971s = measuredWidth;
        this.f2977y = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: k */
    public void mo1053k(Parcelable parcelable) {
        int i3;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof SavedState) && (i3 = ((SavedState) parcelable).f2988b) > 0 && (menuItemFindItem = this.f2686d.findItem(i3)) != null) {
            mo1029l((SubMenuBuilder) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter, androidx.appcompat.view.menu.MenuPresenter
    /* JADX INFO: renamed from: l */
    public boolean mo1029l(SubMenuBuilder subMenuBuilder) {
        boolean z2 = false;
        if (!subMenuBuilder.hasVisibleItems()) {
            return false;
        }
        SubMenuBuilder subMenuBuilder2 = subMenuBuilder;
        while (subMenuBuilder2.m1203i0() != this.f2686d) {
            subMenuBuilder2 = (SubMenuBuilder) subMenuBuilder2.m1203i0();
        }
        View viewM1251C = m1251C(subMenuBuilder2.getItem());
        if (viewM1251C == null) {
            return false;
        }
        this.f2964F = subMenuBuilder.getItem().getItemId();
        int size = subMenuBuilder.size();
        for (int i3 = 0; i3 < size; i3++) {
            MenuItem item = subMenuBuilder.getItem(i3);
            if (item.isVisible() && item.getIcon() != null) {
                z2 = true;
                break;
            }
        }
        ActionButtonSubmenu actionButtonSubmenu = new ActionButtonSubmenu(this.f2685c, subMenuBuilder, viewM1251C);
        this.f2960B = actionButtonSubmenu;
        actionButtonSubmenu.m1194g(z2);
        this.f2960B.m1198k();
        super.mo1029l(subMenuBuilder);
        return true;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* JADX INFO: renamed from: m */
    public void mo1030m(MenuItemImpl menuItemImpl, MenuView.ItemView itemView) {
        itemView.mo1016k(menuItemImpl, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) itemView;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f2692k);
        if (this.f2962D == null) {
            this.f2962D = new ActionMenuPopupCallback();
        }
        actionMenuItemView.setPopupCallback(this.f2962D);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* JADX INFO: renamed from: o */
    public boolean mo1032o(ViewGroup viewGroup, int i3) {
        if (viewGroup.getChildAt(i3) == this.f2965m) {
            return false;
        }
        return super.mo1032o(viewGroup, i3);
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* JADX INFO: renamed from: q */
    public View mo1034q(MenuItemImpl menuItemImpl, View view, ViewGroup viewGroup) {
        View actionView = menuItemImpl.getActionView();
        if (actionView == null || menuItemImpl.m1155j()) {
            actionView = super.mo1034q(menuItemImpl, view, viewGroup);
        }
        actionView.setVisibility(menuItemImpl.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* JADX INFO: renamed from: r */
    public MenuView mo1035r(ViewGroup viewGroup) {
        MenuView menuView = this.f2692k;
        MenuView menuViewMo1035r = super.mo1035r(viewGroup);
        if (menuView != menuViewMo1035r) {
            ((ActionMenuView) menuViewMo1035r).setPresenter(this);
        }
        return menuViewMo1035r;
    }

    @Override // androidx.appcompat.view.menu.BaseMenuPresenter
    /* JADX INFO: renamed from: t */
    public boolean mo1037t(int i3, MenuItemImpl menuItemImpl) {
        return menuItemImpl.m1157l();
    }
}
