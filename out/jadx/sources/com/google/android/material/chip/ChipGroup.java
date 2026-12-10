package com.google.android.material.chip;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.BoolRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.internal.CheckableGroup;
import com.google.android.material.internal.FlowLayout;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public class ChipGroup extends FlowLayout {

    /* JADX INFO: renamed from: m */
    private static final int f82867m = R.style.f81567F;

    /* JADX INFO: renamed from: g */
    private int f82868g;

    /* JADX INFO: renamed from: h */
    private int f82869h;

    /* JADX INFO: renamed from: i */
    private OnCheckedStateChangeListener f82870i;

    /* JADX INFO: renamed from: j */
    private final CheckableGroup f82871j;

    /* JADX INFO: renamed from: k */
    private final int f82872k;

    /* JADX INFO: renamed from: l */
    private final PassThroughHierarchyChangeListener f82873l;

    /* JADX INFO: renamed from: com.google.android.material.chip.ChipGroup$1 */
    class C104811 implements CheckableGroup.OnCheckedStateChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ChipGroup f82874a;

        @Override // com.google.android.material.internal.CheckableGroup.OnCheckedStateChangeListener
        /* JADX INFO: renamed from: a */
        public void mo75806a(Set set) {
            if (this.f82874a.f82870i != null) {
                OnCheckedStateChangeListener onCheckedStateChangeListener = this.f82874a.f82870i;
                ChipGroup chipGroup = this.f82874a;
                onCheckedStateChangeListener.mo75807a(chipGroup, chipGroup.f82871j.m76765j(this.f82874a));
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(int i3, int i4) {
            super(i3, i4);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @Deprecated
    public interface OnCheckedChangeListener {
        /* JADX INFO: renamed from: a */
        void m75808a(ChipGroup chipGroup, int i3);
    }

    public interface OnCheckedStateChangeListener {
        /* JADX INFO: renamed from: a */
        void mo75807a(ChipGroup chipGroup, List list);
    }

    private class PassThroughHierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {

        /* JADX INFO: renamed from: b */
        private ViewGroup.OnHierarchyChangeListener f82877b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ChipGroup f82878c;

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == this.f82878c && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    view2.setId(ViewCompat.m27943p());
                }
                this.f82878c.f82871j.m76761e((Chip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f82877b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            ChipGroup chipGroup = this.f82878c;
            if (view == chipGroup && (view2 instanceof Chip)) {
                chipGroup.f82871j.m76768n((Chip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f82877b;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m75802g(int i3) {
        return getChildAt(i3).getVisibility() == 0;
    }

    private int getVisibleChipCount() {
        int i3 = 0;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if ((getChildAt(i4) instanceof Chip) && m75802g(i4)) {
                i3++;
            }
        }
        return i3;
    }

    @Override // com.google.android.material.internal.FlowLayout
    /* JADX INFO: renamed from: c */
    public boolean mo75803c() {
        return super.mo75803c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    /* JADX INFO: renamed from: f */
    int m75804f(View view) {
        if (!(view instanceof Chip)) {
            return -1;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            if ((childAt instanceof Chip) && m75802g(i4)) {
                if (((Chip) childAt) == view) {
                    return i3;
                }
                i3++;
            }
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @IdRes
    public int getCheckedChipId() {
        return this.f82871j.m76766k();
    }

    @NonNull
    public List<Integer> getCheckedChipIds() {
        return this.f82871j.m76765j(this);
    }

    @Dimension
    public int getChipSpacingHorizontal() {
        return this.f82868g;
    }

    @Dimension
    public int getChipSpacingVertical() {
        return this.f82869h;
    }

    /* JADX INFO: renamed from: h */
    public boolean m75805h() {
        return this.f82871j.m76767l();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i3 = this.f82872k;
        if (i3 != -1) {
            this.f82871j.m76762f(i3);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.m28299g1(accessibilityNodeInfo).m28386r0(AccessibilityNodeInfoCompat.CollectionInfoCompat.m28433b(getRowCount(), mo75803c() ? getVisibleChipCount() : -1, false, m75805h() ? 1 : 2));
    }

    public void setChipSpacing(@Dimension int i3) {
        setChipSpacingHorizontal(i3);
        setChipSpacingVertical(i3);
    }

    public void setChipSpacingHorizontal(@Dimension int i3) {
        if (this.f82868g != i3) {
            this.f82868g = i3;
            setItemSpacing(i3);
            requestLayout();
        }
    }

    public void setChipSpacingHorizontalResource(@DimenRes int i3) {
        setChipSpacingHorizontal(getResources().getDimensionPixelOffset(i3));
    }

    public void setChipSpacingResource(@DimenRes int i3) {
        setChipSpacing(getResources().getDimensionPixelOffset(i3));
    }

    public void setChipSpacingVertical(@Dimension int i3) {
        if (this.f82869h != i3) {
            this.f82869h = i3;
            setLineSpacing(i3);
            requestLayout();
        }
    }

    public void setChipSpacingVerticalResource(@DimenRes int i3) {
        setChipSpacingVertical(getResources().getDimensionPixelOffset(i3));
    }

    @Deprecated
    public void setDividerDrawableHorizontal(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setFlexWrap(int i3) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void setOnCheckedChangeListener(@Nullable final OnCheckedChangeListener onCheckedChangeListener) {
        if (onCheckedChangeListener == null) {
            setOnCheckedStateChangeListener(null);
        } else {
            setOnCheckedStateChangeListener(new OnCheckedStateChangeListener() { // from class: com.google.android.material.chip.ChipGroup.2
                @Override // com.google.android.material.chip.ChipGroup.OnCheckedStateChangeListener
                /* JADX INFO: renamed from: a */
                public void mo75807a(ChipGroup chipGroup, List list) {
                    if (ChipGroup.this.f82871j.m76767l()) {
                        onCheckedChangeListener.m75808a(chipGroup, ChipGroup.this.getCheckedChipId());
                    }
                }
            });
        }
    }

    public void setOnCheckedStateChangeListener(@Nullable OnCheckedStateChangeListener onCheckedStateChangeListener) {
        this.f82870i = onCheckedStateChangeListener;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f82873l.f82877b = onHierarchyChangeListener;
    }

    public void setSelectionRequired(boolean z2) {
        this.f82871j.m76769o(z2);
    }

    @Deprecated
    public void setShowDividerHorizontal(int i3) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void setShowDividerVertical(int i3) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    public void setSingleLine(@BoolRes int i3) {
        setSingleLine(getResources().getBoolean(i3));
    }

    @Override // com.google.android.material.internal.FlowLayout
    public void setSingleLine(boolean z2) {
        super.setSingleLine(z2);
    }

    public void setSingleSelection(@BoolRes int i3) {
        setSingleSelection(getResources().getBoolean(i3));
    }

    public void setSingleSelection(boolean z2) {
        this.f82871j.m76770p(z2);
    }
}
