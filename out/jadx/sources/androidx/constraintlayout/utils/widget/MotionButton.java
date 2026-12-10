package androidx.constraintlayout.utils.widget;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.AppCompatButton;

/* JADX INFO: loaded from: classes10.dex */
public class MotionButton extends AppCompatButton {

    /* JADX INFO: renamed from: f */
    private float f33902f;

    /* JADX INFO: renamed from: g */
    private float f33903g;

    /* JADX INFO: renamed from: h */
    private Path f33904h;

    /* JADX INFO: renamed from: i */
    ViewOutlineProvider f33905i;

    /* JADX INFO: renamed from: j */
    RectF f33906j;

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getRound() {
        return this.f33903g;
    }

    public float getRoundPercent() {
        return this.f33902f;
    }

    @RequiresApi
    public void setRound(float f3) {
        if (Float.isNaN(f3)) {
            this.f33903g = f3;
            float f4 = this.f33902f;
            this.f33902f = -1.0f;
            setRoundPercent(f4);
            return;
        }
        boolean z2 = this.f33903g != f3;
        this.f33903g = f3;
        if (f3 != 0.0f) {
            if (this.f33904h == null) {
                this.f33904h = new Path();
            }
            if (this.f33906j == null) {
                this.f33906j = new RectF();
            }
            if (this.f33905i == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.MotionButton.2
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, MotionButton.this.getWidth(), MotionButton.this.getHeight(), MotionButton.this.f33903g);
                    }
                };
                this.f33905i = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            this.f33906j.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f33904h.reset();
            Path path = this.f33904h;
            RectF rectF = this.f33906j;
            float f5 = this.f33903g;
            path.addRoundRect(rectF, f5, f5, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z2) {
            invalidateOutline();
        }
    }

    @RequiresApi
    public void setRoundPercent(float f3) {
        boolean z2 = this.f33902f != f3;
        this.f33902f = f3;
        if (f3 != 0.0f) {
            if (this.f33904h == null) {
                this.f33904h = new Path();
            }
            if (this.f33906j == null) {
                this.f33906j = new RectF();
            }
            if (this.f33905i == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.MotionButton.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        int width = MotionButton.this.getWidth();
                        int height = MotionButton.this.getHeight();
                        outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * MotionButton.this.f33902f) / 2.0f);
                    }
                };
                this.f33905i = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f33902f) / 2.0f;
            this.f33906j.set(0.0f, 0.0f, width, height);
            this.f33904h.reset();
            this.f33904h.addRoundRect(this.f33906j, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z2) {
            invalidateOutline();
        }
    }
}
