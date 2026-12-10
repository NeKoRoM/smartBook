package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes9.dex */
public class ReactiveGuide extends View implements SharedValues.SharedValuesListener {

    /* JADX INFO: renamed from: b */
    private int f34856b;

    /* JADX INFO: renamed from: c */
    private boolean f34857c;

    /* JADX INFO: renamed from: d */
    private int f34858d;

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    public int getApplyToConstraintSetId() {
        return this.f34858d;
    }

    public int getAttributeId() {
        return this.f34856b;
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        setMeasuredDimension(0, 0);
    }

    public void setAnimateChange(boolean z2) {
        this.f34857c = z2;
    }

    public void setApplyToConstraintSetId(int i3) {
        this.f34858d = i3;
    }

    public void setAttributeId(int i3) {
        SharedValues sharedValues = ConstraintLayout.getSharedValues();
        int i4 = this.f34856b;
        if (i4 != -1) {
            sharedValues.m26214b(i4, this);
        }
        this.f34856b = i3;
        if (i3 != -1) {
            sharedValues.m26213a(i3, this);
        }
    }

    public void setGuidelineBegin(int i3) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f34017a = i3;
        setLayoutParams(layoutParams);
    }

    public void setGuidelineEnd(int i3) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f34019b = i3;
        setLayoutParams(layoutParams);
    }

    public void setGuidelinePercent(float f3) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f34021c = f3;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
    }
}
