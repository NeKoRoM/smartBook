package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.ForwardingListener;
import androidx.appcompat.widget.TooltipCompat;

/* JADX INFO: loaded from: classes5.dex */
@RestrictTo
public class ActionMenuItemView extends AppCompatTextView implements MenuView.ItemView, View.OnClickListener, ActionMenuView.ActionMenuChildView {

    /* JADX INFO: renamed from: j */
    MenuItemImpl f2672j;

    /* JADX INFO: renamed from: k */
    private CharSequence f2673k;

    /* JADX INFO: renamed from: l */
    private Drawable f2674l;

    /* JADX INFO: renamed from: m */
    MenuBuilder.ItemInvoker f2675m;

    /* JADX INFO: renamed from: n */
    private ForwardingListener f2676n;

    /* JADX INFO: renamed from: o */
    PopupCallback f2677o;

    /* JADX INFO: renamed from: p */
    private boolean f2678p;

    /* JADX INFO: renamed from: q */
    private boolean f2679q;

    /* JADX INFO: renamed from: r */
    private int f2680r;

    /* JADX INFO: renamed from: s */
    private int f2681s;

    /* JADX INFO: renamed from: t */
    private int f2682t;

    /* JADX INFO: loaded from: classes.dex */
    private class ActionMenuItemForwardingListener extends ForwardingListener {
        public ActionMenuItemForwardingListener() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        /* JADX INFO: renamed from: b */
        public ShowableListMenu mo1018b() {
            PopupCallback popupCallback = ActionMenuItemView.this.f2677o;
            if (popupCallback != null) {
                return popupCallback.mo1020a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.ForwardingListener
        /* JADX INFO: renamed from: c */
        protected boolean mo1019c() {
            ShowableListMenu showableListMenuMo1018b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            MenuBuilder.ItemInvoker itemInvoker = actionMenuItemView.f2675m;
            return itemInvoker != null && itemInvoker.mo1067e(actionMenuItemView.f2672j) && (showableListMenuMo1018b = mo1018b()) != null && showableListMenuMo1018b.mo1050a();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static abstract class PopupCallback {
        /* JADX INFO: renamed from: a */
        public abstract ShowableListMenu mo1020a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Resources resources = context.getResources();
        this.f2678p = m1012z();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f2101v, i3, 0);
        this.f2680r = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f2106w, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f2682t = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f2681s = -1;
        setSaveEnabled(false);
    }

    /* JADX INFO: renamed from: A */
    private void m1011A() {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.f2673k);
        if (this.f2674l != null && (!this.f2672j.m1149B() || (!this.f2678p && !this.f2679q))) {
            z2 = false;
        }
        boolean z4 = z3 & z2;
        setText(z4 ? this.f2673k : null);
        CharSequence contentDescription = this.f2672j.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z4 ? null : this.f2672j.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f2672j.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            TooltipCompat.m1915a(this, z4 ? null : this.f2672j.getTitle());
        } else {
            TooltipCompat.m1915a(this, tooltipText);
        }
    }

    /* JADX INFO: renamed from: z */
    private boolean m1012z() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        return i3 >= 480 || (i3 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
    /* JADX INFO: renamed from: a */
    public boolean mo1013a() {
        return m1017y();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
    /* JADX INFO: renamed from: d */
    public boolean mo1014d() {
        return m1017y() && this.f2672j.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* JADX INFO: renamed from: g */
    public boolean mo1015g() {
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f2672j;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* JADX INFO: renamed from: k */
    public void mo1016k(MenuItemImpl menuItemImpl, int i3) {
        this.f2672j = menuItemImpl;
        setIcon(menuItemImpl.getIcon());
        setTitle(menuItemImpl.m1154i(this));
        setId(menuItemImpl.getItemId());
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        setEnabled(menuItemImpl.isEnabled());
        if (menuItemImpl.hasSubMenu() && this.f2676n == null) {
            this.f2676n = new ActionMenuItemForwardingListener();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MenuBuilder.ItemInvoker itemInvoker = this.f2675m;
        if (itemInvoker != null) {
            itemInvoker.mo1067e(this.f2672j);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2678p = m1012z();
        m1011A();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int i3, int i4) {
        int i5;
        boolean zM1017y = m1017y();
        if (zM1017y && (i5 = this.f2681s) >= 0) {
            super.setPadding(i5, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i3, i4);
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f2680r) : this.f2680r;
        if (mode != 1073741824 && this.f2680r > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i4);
        }
        if (zM1017y || this.f2674l == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f2674l.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ForwardingListener forwardingListener;
        if (this.f2672j.hasSubMenu() && (forwardingListener = this.f2676n) != null && forwardingListener.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z2) {
    }

    public void setChecked(boolean z2) {
    }

    public void setExpandedFormat(boolean z2) {
        if (this.f2679q != z2) {
            this.f2679q = z2;
            MenuItemImpl menuItemImpl = this.f2672j;
            if (menuItemImpl != null) {
                menuItemImpl.m1150c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f2674l = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i3 = this.f2682t;
            if (intrinsicWidth > i3) {
                intrinsicHeight = (int) (intrinsicHeight * (i3 / intrinsicWidth));
                intrinsicWidth = i3;
            }
            if (intrinsicHeight > i3) {
                intrinsicWidth = (int) (intrinsicWidth * (i3 / intrinsicHeight));
            } else {
                i3 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i3);
        }
        setCompoundDrawables(drawable, null, null, null);
        m1011A();
    }

    public void setItemInvoker(MenuBuilder.ItemInvoker itemInvoker) {
        this.f2675m = itemInvoker;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i3, int i4, int i5, int i6) {
        this.f2681s = i3;
        super.setPadding(i3, i4, i5, i6);
    }

    public void setPopupCallback(PopupCallback popupCallback) {
        this.f2677o = popupCallback;
    }

    public void setTitle(CharSequence charSequence) {
        this.f2673k = charSequence;
        m1011A();
    }

    /* JADX INFO: renamed from: y */
    public boolean m1017y() {
        return !TextUtils.isEmpty(getText());
    }
}
