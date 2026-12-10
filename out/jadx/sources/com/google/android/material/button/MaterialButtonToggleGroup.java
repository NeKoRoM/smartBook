package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.annotation.BoolRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: m */
    private static final int f82609m = R.style.f81575N;

    /* JADX INFO: renamed from: b */
    private final List f82610b;

    /* JADX INFO: renamed from: c */
    private final PressedStateTracker f82611c;

    /* JADX INFO: renamed from: d */
    private final LinkedHashSet f82612d;

    /* JADX INFO: renamed from: f */
    private final Comparator f82613f;

    /* JADX INFO: renamed from: g */
    private Integer[] f82614g;

    /* JADX INFO: renamed from: h */
    private boolean f82615h;

    /* JADX INFO: renamed from: i */
    private boolean f82616i;

    /* JADX INFO: renamed from: j */
    private boolean f82617j;

    /* JADX INFO: renamed from: k */
    private final int f82618k;

    /* JADX INFO: renamed from: l */
    private Set f82619l;

    /* JADX INFO: loaded from: classes8.dex */
    private static class CornerData {

        /* JADX INFO: renamed from: e */
        private static final CornerSize f82622e = new AbsoluteCornerSize(0.0f);

        /* JADX INFO: renamed from: a */
        CornerSize f82623a;

        /* JADX INFO: renamed from: b */
        CornerSize f82624b;

        /* JADX INFO: renamed from: c */
        CornerSize f82625c;

        /* JADX INFO: renamed from: d */
        CornerSize f82626d;

        CornerData(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
            this.f82623a = cornerSize;
            this.f82624b = cornerSize3;
            this.f82625c = cornerSize4;
            this.f82626d = cornerSize2;
        }

        /* JADX INFO: renamed from: a */
        public static CornerData m75361a(CornerData cornerData) {
            CornerSize cornerSize = f82622e;
            return new CornerData(cornerSize, cornerData.f82626d, cornerSize, cornerData.f82625c);
        }

        /* JADX INFO: renamed from: b */
        public static CornerData m75362b(CornerData cornerData, View view) {
            return ViewUtils.m77050o(view) ? m75363c(cornerData) : m75364d(cornerData);
        }

        /* JADX INFO: renamed from: c */
        public static CornerData m75363c(CornerData cornerData) {
            CornerSize cornerSize = cornerData.f82623a;
            CornerSize cornerSize2 = cornerData.f82626d;
            CornerSize cornerSize3 = f82622e;
            return new CornerData(cornerSize, cornerSize2, cornerSize3, cornerSize3);
        }

        /* JADX INFO: renamed from: d */
        public static CornerData m75364d(CornerData cornerData) {
            CornerSize cornerSize = f82622e;
            return new CornerData(cornerSize, cornerSize, cornerData.f82624b, cornerData.f82625c);
        }

        /* JADX INFO: renamed from: e */
        public static CornerData m75365e(CornerData cornerData, View view) {
            return ViewUtils.m77050o(view) ? m75364d(cornerData) : m75363c(cornerData);
        }

        /* JADX INFO: renamed from: f */
        public static CornerData m75366f(CornerData cornerData) {
            CornerSize cornerSize = cornerData.f82623a;
            CornerSize cornerSize2 = f82622e;
            return new CornerData(cornerSize, cornerSize2, cornerData.f82624b, cornerSize2);
        }
    }

    public interface OnButtonCheckedListener {
        /* JADX INFO: renamed from: a */
        void mo75367a(MaterialButtonToggleGroup materialButtonToggleGroup, int i3, boolean z2);
    }

    private class PressedStateTracker implements MaterialButton.OnPressedChangeListener {
        private PressedStateTracker() {
        }

        @Override // com.google.android.material.button.MaterialButton.OnPressedChangeListener
        /* JADX INFO: renamed from: a */
        public void mo75296a(MaterialButton materialButton, boolean z2) {
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    public MaterialButtonToggleGroup(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81182K);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f82609m;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        this.f82610b = new ArrayList();
        this.f82611c = new PressedStateTracker();
        this.f82612d = new LinkedHashSet();
        this.f82613f = new Comparator<MaterialButton>() { // from class: com.google.android.material.button.MaterialButtonToggleGroup.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
                int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
            }
        };
        this.f82615h = false;
        this.f82619l = new HashSet();
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(getContext(), attributeSet, R.styleable.f81725K3, i3, i4, new int[0]);
        setSingleSelection(typedArrayM77018i.getBoolean(R.styleable.f81769O3, false));
        this.f82618k = typedArrayM77018i.getResourceId(R.styleable.f81747M3, -1);
        this.f82617j = typedArrayM77018i.getBoolean(R.styleable.f81758N3, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayM77018i.getBoolean(R.styleable.f81736L3, true));
        typedArrayM77018i.recycle();
        ViewCompat.m27873G0(this, 1);
    }

    /* JADX INFO: renamed from: c */
    private void m75340c() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i3 = firstVisibleChildIndex + 1; i3 < getChildCount(); i3++) {
            MaterialButton materialButtonM75344i = m75344i(i3);
            int iMin = Math.min(materialButtonM75344i.getStrokeWidth(), m75344i(i3 - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsM75341d = m75341d(materialButtonM75344i);
            if (getOrientation() == 0) {
                MarginLayoutParamsCompat.m27762c(layoutParamsM75341d, 0);
                MarginLayoutParamsCompat.m27763d(layoutParamsM75341d, -iMin);
                layoutParamsM75341d.topMargin = 0;
            } else {
                layoutParamsM75341d.bottomMargin = 0;
                layoutParamsM75341d.topMargin = -iMin;
                MarginLayoutParamsCompat.m27763d(layoutParamsM75341d, 0);
            }
            materialButtonM75344i.setLayoutParams(layoutParamsM75341d);
        }
        m75348o(firstVisibleChildIndex);
    }

    /* JADX INFO: renamed from: d */
    private LinearLayout.LayoutParams m75341d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    /* JADX INFO: renamed from: f */
    private void m75342f(int i3, boolean z2) {
        if (i3 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i3);
            return;
        }
        HashSet hashSet = new HashSet(this.f82619l);
        if (z2 && !hashSet.contains(Integer.valueOf(i3))) {
            if (this.f82616i && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i3));
        } else {
            if (z2 || !hashSet.contains(Integer.valueOf(i3))) {
                return;
            }
            if (!this.f82617j || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i3));
            }
        }
        m75351r(hashSet);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (m75347l(i3)) {
                return i3;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m75347l(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i3 = 0;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if ((getChildAt(i4) instanceof MaterialButton) && m75347l(i4)) {
                i3++;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: h */
    private void m75343h(int i3, boolean z2) {
        Iterator it = this.f82612d.iterator();
        while (it.hasNext()) {
            ((OnButtonCheckedListener) it.next()).mo75367a(this, i3, z2);
        }
    }

    /* JADX INFO: renamed from: i */
    private MaterialButton m75344i(int i3) {
        return (MaterialButton) getChildAt(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public int m75345j(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4) == view) {
                return i3;
            }
            if ((getChildAt(i4) instanceof MaterialButton) && m75347l(i4)) {
                i3++;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    private CornerData m75346k(int i3, int i4, int i5) {
        CornerData cornerData = (CornerData) this.f82610b.get(i3);
        if (i4 == i5) {
            return cornerData;
        }
        boolean z2 = getOrientation() == 0;
        if (i3 == i4) {
            return z2 ? CornerData.m75365e(cornerData, this) : CornerData.m75366f(cornerData);
        }
        if (i3 == i5) {
            return z2 ? CornerData.m75362b(cornerData, this) : CornerData.m75361a(cornerData);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private boolean m75347l(int i3) {
        return getChildAt(i3).getVisibility() != 8;
    }

    /* JADX INFO: renamed from: o */
    private void m75348o(int i3) {
        if (getChildCount() == 0 || i3 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m75344i(i3).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            MarginLayoutParamsCompat.m27762c(layoutParams, 0);
            MarginLayoutParamsCompat.m27763d(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    /* JADX INFO: renamed from: p */
    private void m75349p(int i3, boolean z2) {
        View viewFindViewById = findViewById(i3);
        if (viewFindViewById instanceof MaterialButton) {
            this.f82615h = true;
            ((MaterialButton) viewFindViewById).setChecked(z2);
            this.f82615h = false;
        }
    }

    /* JADX INFO: renamed from: q */
    private static void m75350q(ShapeAppearanceModel.Builder builder, CornerData cornerData) {
        if (cornerData == null) {
            builder.m77642o(0.0f);
        } else {
            builder.m77636E(cornerData.f82623a).m77650w(cornerData.f82626d).m77640I(cornerData.f82624b).m77632A(cornerData.f82625c);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m75351r(Set set) {
        Set set2 = this.f82619l;
        this.f82619l = new HashSet(set);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            int id = m75344i(i3).getId();
            m75349p(id, set.contains(Integer.valueOf(id)));
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                m75343h(id, set.contains(Integer.valueOf(id)));
            }
        }
        invalidate();
    }

    /* JADX INFO: renamed from: s */
    private void m75352s() {
        TreeMap treeMap = new TreeMap(this.f82613f);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            treeMap.put(m75344i(i3), Integer.valueOf(i3));
        }
        this.f82614g = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(ViewCompat.m27943p());
        }
    }

    private void setupButtonChild(@NonNull MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f82611c);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    /* JADX INFO: renamed from: u */
    private void m75353u() {
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            m75344i(i3).setA11yClassName((this.f82616i ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i3, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        m75342f(materialButton.getId(), materialButton.isChecked());
        ShapeAppearanceModel shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f82610b.add(new CornerData(shapeAppearanceModel.m77611r(), shapeAppearanceModel.m77604j(), shapeAppearanceModel.m77613t(), shapeAppearanceModel.m77606l()));
        materialButton.setEnabled(isEnabled());
        ViewCompat.m27958w0(materialButton, new AccessibilityDelegateCompat() { // from class: com.google.android.material.button.MaterialButtonToggleGroup.2
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m28388s0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m28434a(0, 1, MaterialButtonToggleGroup.this.m75345j(view2), 1, false, ((MaterialButton) view2).isChecked()));
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m75354b(OnButtonCheckedListener onButtonCheckedListener) {
        this.f82612d.add(onButtonCheckedListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m75352s();
        super.dispatchDraw(canvas);
    }

    /* JADX INFO: renamed from: e */
    public void m75355e(int i3) {
        m75342f(i3, true);
    }

    /* JADX INFO: renamed from: g */
    public void m75356g() {
        m75351r(new HashSet());
    }

    @IdRes
    public int getCheckedButtonId() {
        if (!this.f82616i || this.f82619l.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f82619l.iterator().next()).intValue();
    }

    @NonNull
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            int id = m75344i(i3).getId();
            if (this.f82619l.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i3, int i4) {
        Integer[] numArr = this.f82614g;
        if (numArr != null && i4 < numArr.length) {
            return numArr[i4].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i4;
    }

    /* JADX INFO: renamed from: m */
    public boolean m75357m() {
        return this.f82616i;
    }

    /* JADX INFO: renamed from: n */
    void m75358n(MaterialButton materialButton, boolean z2) {
        if (this.f82615h) {
            return;
        }
        m75342f(materialButton.getId(), z2);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i3 = this.f82618k;
        if (i3 != -1) {
            m75351r(Collections.singleton(Integer.valueOf(i3)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.m28299g1(accessibilityNodeInfo).m28386r0(AccessibilityNodeInfoCompat.CollectionInfoCompat.m28433b(1, getVisibleButtonCount(), false, m75357m() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        m75359t();
        m75340c();
        super.onMeasure(i3, i4);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f82610b.remove(iIndexOfChild);
        }
        m75359t();
        m75340c();
    }

    @Override // android.view.View
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            m75344i(i3).setEnabled(z2);
        }
    }

    public void setSelectionRequired(boolean z2) {
        this.f82617j = z2;
    }

    public void setSingleSelection(@BoolRes int i3) {
        setSingleSelection(getResources().getBoolean(i3));
    }

    public void setSingleSelection(boolean z2) {
        if (this.f82616i != z2) {
            this.f82616i = z2;
            m75356g();
        }
        m75353u();
    }

    /* JADX INFO: renamed from: t */
    void m75359t() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i3 = 0; i3 < childCount; i3++) {
            MaterialButton materialButtonM75344i = m75344i(i3);
            if (materialButtonM75344i.getVisibility() != 8) {
                ShapeAppearanceModel.Builder builderM77615v = materialButtonM75344i.getShapeAppearanceModel().m77615v();
                m75350q(builderM77615v, m75346k(i3, firstVisibleChildIndex, lastVisibleChildIndex));
                materialButtonM75344i.setShapeAppearanceModel(builderM77615v.m77641m());
            }
        }
    }
}
