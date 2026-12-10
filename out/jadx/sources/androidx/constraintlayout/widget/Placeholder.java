package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes6.dex */
public class Placeholder extends View {

    /* JADX INFO: renamed from: b */
    private int f34242b;

    /* JADX INFO: renamed from: c */
    private View f34243c;

    /* JADX INFO: renamed from: d */
    private int f34244d;

    /* JADX INFO: renamed from: a */
    public void m26211a(ConstraintLayout constraintLayout) {
        if (this.f34243c == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f34243c.getLayoutParams();
        layoutParams2.f34060v0.m25308q1(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM25225C = layoutParams.f34060v0.m25225C();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviourM25225C != dimensionBehaviour) {
            layoutParams.f34060v0.m25310r1(layoutParams2.f34060v0.m25267a0());
        }
        if (layoutParams.f34060v0.m25261X() != dimensionBehaviour) {
            layoutParams.f34060v0.m25253S0(layoutParams2.f34060v0.m25330z());
        }
        layoutParams2.f34060v0.m25308q1(8);
    }

    /* JADX INFO: renamed from: b */
    public void m26212b(ConstraintLayout constraintLayout) {
        if (this.f34242b == -1 && !isInEditMode()) {
            setVisibility(this.f34244d);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f34242b);
        this.f34243c = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams()).f34036j0 = true;
            this.f34243c.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f34243c;
    }

    public int getEmptyVisibility() {
        return this.f34244d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i3) {
        View viewFindViewById;
        if (this.f34242b == i3) {
            return;
        }
        View view = this.f34243c;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.LayoutParams) this.f34243c.getLayoutParams()).f34036j0 = false;
            this.f34243c = null;
        }
        this.f34242b = i3;
        if (i3 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i3)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i3) {
        this.f34244d = i3;
    }
}
