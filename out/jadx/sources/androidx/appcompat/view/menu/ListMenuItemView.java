package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo
public class ListMenuItemView extends LinearLayout implements MenuView.ItemView, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: b */
    private MenuItemImpl f2737b;

    /* JADX INFO: renamed from: c */
    private ImageView f2738c;

    /* JADX INFO: renamed from: d */
    private RadioButton f2739d;

    /* JADX INFO: renamed from: f */
    private TextView f2740f;

    /* JADX INFO: renamed from: g */
    private CheckBox f2741g;

    /* JADX INFO: renamed from: h */
    private TextView f2742h;

    /* JADX INFO: renamed from: i */
    private ImageView f2743i;

    /* JADX INFO: renamed from: j */
    private ImageView f2744j;

    /* JADX INFO: renamed from: k */
    private LinearLayout f2745k;

    /* JADX INFO: renamed from: l */
    private Drawable f2746l;

    /* JADX INFO: renamed from: m */
    private int f2747m;

    /* JADX INFO: renamed from: n */
    private Context f2748n;

    /* JADX INFO: renamed from: o */
    private boolean f2749o;

    /* JADX INFO: renamed from: p */
    private Drawable f2750p;

    /* JADX INFO: renamed from: q */
    private boolean f2751q;

    /* JADX INFO: renamed from: r */
    private LayoutInflater f2752r;

    /* JADX INFO: renamed from: s */
    private boolean f2753s;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f1661G);
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet);
        TintTypedArray tintTypedArrayM1830v = TintTypedArray.m1830v(getContext(), attributeSet, R.styleable.f2013d2, i3, 0);
        this.f2746l = tintTypedArrayM1830v.m1837g(R.styleable.f2024f2);
        this.f2747m = tintTypedArrayM1830v.m1844n(R.styleable.f2019e2, -1);
        this.f2749o = tintTypedArrayM1830v.m1831a(R.styleable.f2029g2, false);
        this.f2748n = context;
        this.f2750p = tintTypedArrayM1830v.m1837g(R.styleable.f2034h2);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.f1658D, 0);
        this.f2751q = typedArrayObtainStyledAttributes.hasValue(0);
        tintTypedArrayM1830v.m1850w();
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    private void m1068a(View view) {
        m1069b(view, -1);
    }

    /* JADX INFO: renamed from: b */
    private void m1069b(View view, int i3) {
        LinearLayout linearLayout = this.f2745k;
        if (linearLayout != null) {
            linearLayout.addView(view, i3);
        } else {
            addView(view, i3);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m1070c() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.f1826j, (ViewGroup) this, false);
        this.f2741g = checkBox;
        m1068a(checkBox);
    }

    /* JADX INFO: renamed from: d */
    private void m1071d() {
        ImageView imageView = (ImageView) getInflater().inflate(R.layout.f1827k, (ViewGroup) this, false);
        this.f2738c = imageView;
        m1069b(imageView, 0);
    }

    /* JADX INFO: renamed from: e */
    private void m1072e() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.f1829m, (ViewGroup) this, false);
        this.f2739d = radioButton;
        m1068a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f2752r == null) {
            this.f2752r = LayoutInflater.from(getContext());
        }
        return this.f2752r;
    }

    private void setSubMenuArrowVisible(boolean z2) {
        ImageView imageView = this.f2743i;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f2744j;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f2744j.getLayoutParams();
        rect.top += this.f2744j.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: f */
    public void m1073f(boolean z2, char c3) {
        int i3 = (z2 && this.f2737b.m1148A()) ? 0 : 8;
        if (i3 == 0) {
            this.f2742h.setText(this.f2737b.m1153h());
        }
        if (this.f2742h.getVisibility() != i3) {
            this.f2742h.setVisibility(i3);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* JADX INFO: renamed from: g */
    public boolean mo1015g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f2737b;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* JADX INFO: renamed from: k */
    public void mo1016k(MenuItemImpl menuItemImpl, int i3) {
        this.f2737b = menuItemImpl;
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        setTitle(menuItemImpl.m1154i(this));
        setCheckable(menuItemImpl.isCheckable());
        m1073f(menuItemImpl.m1148A(), menuItemImpl.m1152g());
        setIcon(menuItemImpl.getIcon());
        setEnabled(menuItemImpl.isEnabled());
        setSubMenuArrowVisible(menuItemImpl.hasSubMenu());
        setContentDescription(menuItemImpl.getContentDescription());
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ViewCompat.m27861A0(this, this.f2746l);
        TextView textView = (TextView) findViewById(R.id.f1787S);
        this.f2740f = textView;
        int i3 = this.f2747m;
        if (i3 != -1) {
            textView.setTextAppearance(this.f2748n, i3);
        }
        this.f2742h = (TextView) findViewById(R.id.f1780L);
        ImageView imageView = (ImageView) findViewById(R.id.f1783O);
        this.f2743i = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f2750p);
        }
        this.f2744j = (ImageView) findViewById(R.id.f1811u);
        this.f2745k = (LinearLayout) findViewById(R.id.f1803m);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        if (this.f2738c != null && this.f2749o) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f2738c.getLayoutParams();
            int i5 = layoutParams.height;
            if (i5 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i5;
            }
        }
        super.onMeasure(i3, i4);
    }

    public void setCheckable(boolean z2) {
        CompoundButton compoundButton;
        View view;
        if (!z2 && this.f2739d == null && this.f2741g == null) {
            return;
        }
        if (this.f2737b.m1158m()) {
            if (this.f2739d == null) {
                m1072e();
            }
            compoundButton = this.f2739d;
            view = this.f2741g;
        } else {
            if (this.f2741g == null) {
                m1070c();
            }
            compoundButton = this.f2741g;
            view = this.f2739d;
        }
        if (z2) {
            compoundButton.setChecked(this.f2737b.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f2741g;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f2739d;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z2) {
        CompoundButton compoundButton;
        if (this.f2737b.m1158m()) {
            if (this.f2739d == null) {
                m1072e();
            }
            compoundButton = this.f2739d;
        } else {
            if (this.f2741g == null) {
                m1070c();
            }
            compoundButton = this.f2741g;
        }
        compoundButton.setChecked(z2);
    }

    public void setForceShowIcon(boolean z2) {
        this.f2753s = z2;
        this.f2749o = z2;
    }

    public void setGroupDividerEnabled(boolean z2) {
        ImageView imageView = this.f2744j;
        if (imageView != null) {
            imageView.setVisibility((this.f2751q || !z2) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z2 = this.f2737b.m1171z() || this.f2753s;
        if (z2 || this.f2749o) {
            ImageView imageView = this.f2738c;
            if (imageView == null && drawable == null && !this.f2749o) {
                return;
            }
            if (imageView == null) {
                m1071d();
            }
            if (drawable == null && !this.f2749o) {
                this.f2738c.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f2738c;
            if (!z2) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f2738c.getVisibility() != 0) {
                this.f2738c.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f2740f.getVisibility() != 8) {
                this.f2740f.setVisibility(8);
            }
        } else {
            this.f2740f.setText(charSequence);
            if (this.f2740f.getVisibility() != 0) {
                this.f2740f.setVisibility(0);
            }
        }
    }
}
