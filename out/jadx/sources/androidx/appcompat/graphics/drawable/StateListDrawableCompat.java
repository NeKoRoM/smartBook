package androidx.appcompat.graphics.drawable;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;

/* JADX INFO: loaded from: classes14.dex */
public class StateListDrawableCompat extends DrawableContainerCompat {

    /* JADX INFO: renamed from: o */
    private StateListState f2557o;

    /* JADX INFO: renamed from: p */
    private boolean f2558p;

    /* JADX INFO: loaded from: classes12.dex */
    static class StateListState extends DrawableContainerCompat.DrawableContainerState {

        /* JADX INFO: renamed from: J */
        int[][] f2559J;

        StateListState(StateListState stateListState, StateListDrawableCompat stateListDrawableCompat, Resources resources) {
            super(stateListState, stateListDrawableCompat, resources);
            if (stateListState != null) {
                this.f2559J = stateListState.f2559J;
            } else {
                this.f2559J = new int[m921f()][];
            }
        }

        /* JADX INFO: renamed from: A */
        int m950A(int[] iArr, Drawable drawable) {
            int iM917a = m917a(drawable);
            this.f2559J[iM917a] = iArr;
            return iM917a;
        }

        /* JADX INFO: renamed from: B */
        int m951B(int[] iArr) {
            int[][] iArr2 = this.f2559J;
            int iM923h = m923h();
            for (int i3 = 0; i3 < iM923h; i3++) {
                if (StateSet.stateSetMatches(iArr2[i3], iArr)) {
                    return i3;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new StateListDrawableCompat(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new StateListDrawableCompat(this, resources);
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat.DrawableContainerState
        /* JADX INFO: renamed from: o */
        public void mo930o(int i3, int i4) {
            super.mo930o(i3, i4);
            int[][] iArr = new int[i4][];
            System.arraycopy(this.f2559J, 0, iArr, 0, i3);
            this.f2559J = iArr;
        }

        @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat.DrawableContainerState
        /* JADX INFO: renamed from: s */
        void mo898s() {
            int[][] iArr = this.f2559J;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.f2559J[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.f2559J = iArr2;
        }
    }

    StateListDrawableCompat(StateListState stateListState) {
        if (stateListState != null) {
            mo884h(stateListState);
        }
    }

    StateListDrawableCompat(StateListState stateListState, Resources resources) {
        mo884h(new StateListState(stateListState, this, resources));
        onStateChange(getState());
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat
    /* JADX INFO: renamed from: h */
    void mo884h(DrawableContainerCompat.DrawableContainerState drawableContainerState) {
        super.mo884h(drawableContainerState);
        if (drawableContainerState instanceof StateListState) {
            this.f2557o = (StateListState) drawableContainerState;
        }
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public StateListState mo883b() {
        return new StateListState(this.f2557o, this, null);
    }

    /* JADX INFO: renamed from: k */
    int[] m949k(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i3 = 0;
        for (int i4 = 0; i4 < attributeCount; i4++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i4);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i5 = i3 + 1;
                if (!attributeSet.getAttributeBooleanValue(i4, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i3] = attributeNameResource;
                i3 = i5;
            }
        }
        return StateSet.trimStateSet(iArr, i3);
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f2558p && super.mutate() == this) {
            this.f2557o.mo898s();
            this.f2558p = true;
        }
        return this;
    }

    @Override // androidx.appcompat.graphics.drawable.DrawableContainerCompat, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int iM951B = this.f2557o.m951B(iArr);
        if (iM951B < 0) {
            iM951B = this.f2557o.m951B(StateSet.WILD_CARD);
        }
        return m908g(iM951B) || zOnStateChange;
    }
}
