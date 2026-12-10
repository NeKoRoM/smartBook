package com.google.android.material.textfield;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.ArrayRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.ListPopupWindow;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ManufacturerUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class MaterialAutoCompleteTextView extends AppCompatAutoCompleteTextView {

    /* JADX INFO: renamed from: g */
    private final ListPopupWindow f84876g;

    /* JADX INFO: renamed from: h */
    private final AccessibilityManager f84877h;

    /* JADX INFO: renamed from: i */
    private final Rect f84878i;

    /* JADX INFO: renamed from: j */
    private final int f84879j;

    /* JADX INFO: renamed from: k */
    private final float f84880k;

    /* JADX INFO: renamed from: l */
    private ColorStateList f84881l;

    /* JADX INFO: renamed from: m */
    private int f84882m;

    /* JADX INFO: renamed from: n */
    private ColorStateList f84883n;

    /* JADX INFO: loaded from: classes8.dex */
    private class MaterialArrayAdapter<T> extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: b */
        private ColorStateList f84885b;

        /* JADX INFO: renamed from: c */
        private ColorStateList f84886c;

        MaterialArrayAdapter(Context context, int i3, String[] strArr) {
            super(context, i3, strArr);
            m78398f();
        }

        /* JADX INFO: renamed from: a */
        private ColorStateList m78393a() {
            if (!m78395c() || !m78396d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{MaterialColors.m75908k(MaterialAutoCompleteTextView.this.f84882m, MaterialAutoCompleteTextView.this.f84883n.getColorForState(iArr2, 0)), MaterialColors.m75908k(MaterialAutoCompleteTextView.this.f84882m, MaterialAutoCompleteTextView.this.f84883n.getColorForState(iArr, 0)), MaterialAutoCompleteTextView.this.f84882m});
        }

        /* JADX INFO: renamed from: b */
        private Drawable m78394b() {
            if (!m78395c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(MaterialAutoCompleteTextView.this.f84882m);
            if (this.f84886c == null) {
                return colorDrawable;
            }
            DrawableCompat.m27196o(colorDrawable, this.f84885b);
            return new RippleDrawable(this.f84886c, colorDrawable, null);
        }

        /* JADX INFO: renamed from: c */
        private boolean m78395c() {
            return MaterialAutoCompleteTextView.this.f84882m != 0;
        }

        /* JADX INFO: renamed from: d */
        private boolean m78396d() {
            return MaterialAutoCompleteTextView.this.f84883n != null;
        }

        /* JADX INFO: renamed from: e */
        private ColorStateList m78397e() {
            if (!m78396d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{MaterialAutoCompleteTextView.this.f84883n.getColorForState(iArr, 0), 0});
        }

        /* JADX INFO: renamed from: f */
        void m78398f() {
            this.f84886c = m78397e();
            this.f84885b = m78393a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i3, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i3, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                ViewCompat.m27861A0(textView, MaterialAutoCompleteTextView.this.getText().toString().contentEquals(textView.getText()) ? m78394b() : null);
            }
            return view2;
        }
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.material.R.attr.f81202c);
    }

    public MaterialAutoCompleteTextView(Context context, AttributeSet attributeSet, int i3) {
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, 0), attributeSet, i3);
        this.f84878i = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context2, attributeSet, com.google.android.material.R.styleable.f81966h3, i3, com.google.android.material.R.style.f81597m, new int[0]);
        if (typedArrayM77018i.hasValue(com.google.android.material.R.styleable.f81977i3) && typedArrayM77018i.getInt(com.google.android.material.R.styleable.f81977i3, 0) == 0) {
            setKeyListener(null);
        }
        this.f84879j = typedArrayM77018i.getResourceId(com.google.android.material.R.styleable.f82010l3, com.google.android.material.R.layout.f81498u);
        this.f84880k = typedArrayM77018i.getDimensionPixelOffset(com.google.android.material.R.styleable.f81988j3, com.google.android.material.R.dimen.f81392y0);
        if (typedArrayM77018i.hasValue(com.google.android.material.R.styleable.f81999k3)) {
            this.f84881l = ColorStateList.valueOf(typedArrayM77018i.getColor(com.google.android.material.R.styleable.f81999k3, 0));
        }
        this.f84882m = typedArrayM77018i.getColor(com.google.android.material.R.styleable.f82021m3, 0);
        this.f84883n = MaterialResources.m77339a(context2, typedArrayM77018i, com.google.android.material.R.styleable.f82032n3);
        this.f84877h = (AccessibilityManager) context2.getSystemService("accessibility");
        ListPopupWindow listPopupWindow = new ListPopupWindow(context2);
        this.f84876g = listPopupWindow;
        listPopupWindow.m1636I(true);
        listPopupWindow.m1630C(this);
        listPopupWindow.m1635H(2);
        listPopupWindow.mo1446o(getAdapter());
        listPopupWindow.m1638K(new AdapterView.OnItemClickListener() { // from class: com.google.android.material.textfield.MaterialAutoCompleteTextView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i4, long j3) {
                MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
                MaterialAutoCompleteTextView.this.m78392l(i4 < 0 ? materialAutoCompleteTextView.f84876g.m1653u() : materialAutoCompleteTextView.getAdapter().getItem(i4));
                AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i4 < 0) {
                        view = MaterialAutoCompleteTextView.this.f84876g.m1656x();
                        i4 = MaterialAutoCompleteTextView.this.f84876g.m1655w();
                        j3 = MaterialAutoCompleteTextView.this.f84876g.m1654v();
                    }
                    onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f84876g.mo1052j(), view, i4, j3);
                }
                MaterialAutoCompleteTextView.this.f84876g.dismiss();
            }
        });
        if (typedArrayM77018i.hasValue(com.google.android.material.R.styleable.f82043o3)) {
            setSimpleItems(typedArrayM77018i.getResourceId(com.google.android.material.R.styleable.f82043o3, 0));
        }
        typedArrayM77018i.recycle();
    }

    /* JADX INFO: renamed from: f */
    private TextInputLayout m78386f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private boolean m78387g() {
        return m78389i() || m78388h();
    }

    /* JADX INFO: renamed from: h */
    private boolean m78388h() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f84877h;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f84877h.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    private boolean m78389i() {
        AccessibilityManager accessibilityManager = this.f84877h;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    /* JADX INFO: renamed from: j */
    private int m78390j() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutM78386f = m78386f();
        int i3 = 0;
        if (adapter == null || textInputLayoutM78386f == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f84876g.m1655w()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutM78386f);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableM1644b = this.f84876g.m1644b();
        if (drawableM1644b != null) {
            drawableM1644b.getPadding(this.f84878i);
            Rect rect = this.f84878i;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutM78386f.getEndIconView().getMeasuredWidth();
    }

    /* JADX INFO: renamed from: k */
    private void m78391k() {
        TextInputLayout textInputLayoutM78386f = m78386f();
        if (textInputLayoutM78386f != null) {
            textInputLayoutM78386f.m78511r0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m78392l(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (m78387g()) {
            this.f84876g.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    @Nullable
    public ColorStateList getDropDownBackgroundTintList() {
        return this.f84881l;
    }

    @Override // android.widget.TextView
    @Nullable
    public CharSequence getHint() {
        TextInputLayout textInputLayoutM78386f = m78386f();
        return (textInputLayoutM78386f == null || !textInputLayoutM78386f.m78502R()) ? super.getHint() : textInputLayoutM78386f.getHint();
    }

    public float getPopupElevation() {
        return this.f84880k;
    }

    public int getSimpleItemSelectedColor() {
        return this.f84882m;
    }

    @Nullable
    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f84883n;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutM78386f = m78386f();
        if (textInputLayoutM78386f != null && textInputLayoutM78386f.m78502R() && super.getHint() == null && ManufacturerUtils.m76895d()) {
            setHint("");
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f84876g.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (View.MeasureSpec.getMode(i3) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m78390j()), View.MeasureSpec.getSize(i3)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z2) {
        if (m78387g()) {
            return;
        }
        super.onWindowFocusChanged(z2);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(@Nullable T t2) {
        super.setAdapter(t2);
        this.f84876g.mo1446o(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        ListPopupWindow listPopupWindow = this.f84876g;
        if (listPopupWindow != null) {
            listPopupWindow.m1645c(drawable);
        }
    }

    public void setDropDownBackgroundTint(@ColorInt int i3) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i3));
    }

    public void setDropDownBackgroundTintList(@Nullable ColorStateList colorStateList) {
        this.f84881l = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof MaterialShapeDrawable) {
            ((MaterialShapeDrawable) dropDownBackground).m77560a0(this.f84881l);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(@Nullable AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f84876g.m1639L(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i3) {
        super.setRawInputType(i3);
        m78391k();
    }

    public void setSimpleItemSelectedColor(int i3) {
        this.f84882m = i3;
        if (getAdapter() instanceof MaterialArrayAdapter) {
            ((MaterialArrayAdapter) getAdapter()).m78398f();
        }
    }

    public void setSimpleItemSelectedRippleColor(@Nullable ColorStateList colorStateList) {
        this.f84883n = colorStateList;
        if (getAdapter() instanceof MaterialArrayAdapter) {
            ((MaterialArrayAdapter) getAdapter()).m78398f();
        }
    }

    public void setSimpleItems(@ArrayRes int i3) {
        setSimpleItems(getResources().getStringArray(i3));
    }

    public void setSimpleItems(@NonNull String[] strArr) {
        setAdapter(new MaterialArrayAdapter(getContext(), this.f84879j, strArr));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (m78387g()) {
            this.f84876g.show();
        } else {
            super.showDropDown();
        }
    }
}
