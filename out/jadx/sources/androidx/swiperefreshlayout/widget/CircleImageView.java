package androidx.swiperefreshlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes13.dex */
class CircleImageView extends ImageView {

    /* JADX INFO: renamed from: b */
    private Animation.AnimationListener f47525b;

    /* JADX INFO: renamed from: c */
    private int f47526c;

    /* JADX INFO: renamed from: d */
    private int f47527d;

    /* JADX INFO: loaded from: classes10.dex */
    private static class OvalShadow extends OvalShape {

        /* JADX INFO: renamed from: b */
        private Paint f47528b;

        /* JADX INFO: renamed from: c */
        private int f47529c;

        /* JADX INFO: renamed from: d */
        private CircleImageView f47530d;

        /* JADX INFO: renamed from: a */
        private void m40772a(int i3) {
            float f3 = i3 / 2;
            this.f47528b.setShader(new RadialGradient(f3, f3, this.f47529c, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            int width = this.f47530d.getWidth() / 2;
            float f3 = width;
            float height = this.f47530d.getHeight() / 2;
            canvas.drawCircle(f3, height, f3, this.f47528b);
            canvas.drawCircle(f3, height, width - this.f47529c, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f3, float f4) {
            super.onResize(f3, f4);
            m40772a((int) f3);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m40770a() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m40771b(Animation.AnimationListener animationListener) {
        this.f47525b = animationListener;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f47525b;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f47525b;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, i4);
        if (m40770a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.f47526c * 2), getMeasuredHeight() + (this.f47526c * 2));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i3);
            this.f47527d = i3;
        }
    }
}
