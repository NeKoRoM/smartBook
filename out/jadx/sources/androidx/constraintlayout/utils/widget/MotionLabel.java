package androidx.constraintlayout.utils.widget;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.TextPaint;
import android.util.Log;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.FloatLayout;
import com.json.InterfaceC13347c3;

/* JADX INFO: loaded from: classes10.dex */
public class MotionLabel extends View implements FloatLayout {

    /* JADX INFO: renamed from: S */
    static String f33909S = "MotionLabel";

    /* JADX INFO: renamed from: A */
    private float f33910A;

    /* JADX INFO: renamed from: B */
    private float f33911B;

    /* JADX INFO: renamed from: C */
    Matrix f33912C;

    /* JADX INFO: renamed from: D */
    private Bitmap f33913D;

    /* JADX INFO: renamed from: E */
    private BitmapShader f33914E;

    /* JADX INFO: renamed from: F */
    private Matrix f33915F;

    /* JADX INFO: renamed from: G */
    private float f33916G;

    /* JADX INFO: renamed from: H */
    private float f33917H;

    /* JADX INFO: renamed from: I */
    private float f33918I;

    /* JADX INFO: renamed from: J */
    private float f33919J;

    /* JADX INFO: renamed from: K */
    Paint f33920K;

    /* JADX INFO: renamed from: L */
    Rect f33921L;

    /* JADX INFO: renamed from: M */
    Paint f33922M;

    /* JADX INFO: renamed from: N */
    float f33923N;

    /* JADX INFO: renamed from: O */
    float f33924O;

    /* JADX INFO: renamed from: P */
    float f33925P;

    /* JADX INFO: renamed from: Q */
    float f33926Q;

    /* JADX INFO: renamed from: R */
    float f33927R;

    /* JADX INFO: renamed from: b */
    TextPaint f33928b;

    /* JADX INFO: renamed from: c */
    Path f33929c;

    /* JADX INFO: renamed from: d */
    private int f33930d;

    /* JADX INFO: renamed from: f */
    private int f33931f;

    /* JADX INFO: renamed from: g */
    private boolean f33932g;

    /* JADX INFO: renamed from: h */
    private float f33933h;

    /* JADX INFO: renamed from: i */
    private float f33934i;

    /* JADX INFO: renamed from: j */
    ViewOutlineProvider f33935j;

    /* JADX INFO: renamed from: k */
    RectF f33936k;

    /* JADX INFO: renamed from: l */
    private float f33937l;

    /* JADX INFO: renamed from: m */
    private float f33938m;

    /* JADX INFO: renamed from: n */
    private float f33939n;

    /* JADX INFO: renamed from: o */
    private String f33940o;

    /* JADX INFO: renamed from: p */
    boolean f33941p;

    /* JADX INFO: renamed from: q */
    private Rect f33942q;

    /* JADX INFO: renamed from: r */
    private int f33943r;

    /* JADX INFO: renamed from: s */
    private int f33944s;

    /* JADX INFO: renamed from: t */
    private int f33945t;

    /* JADX INFO: renamed from: u */
    private int f33946u;

    /* JADX INFO: renamed from: v */
    private Layout f33947v;

    /* JADX INFO: renamed from: w */
    private int f33948w;

    /* JADX INFO: renamed from: x */
    private int f33949x;

    /* JADX INFO: renamed from: y */
    private boolean f33950y;

    /* JADX INFO: renamed from: z */
    private float f33951z;

    /* JADX INFO: renamed from: d */
    private void m26091d(float f3, float f4, float f5, float f6) {
        if (this.f33915F == null) {
            return;
        }
        this.f33910A = f5 - f3;
        this.f33911B = f6 - f4;
        m26092f();
    }

    /* JADX INFO: renamed from: f */
    private void m26092f() {
        float f3 = Float.isNaN(this.f33924O) ? 0.0f : this.f33924O;
        float f4 = Float.isNaN(this.f33925P) ? 0.0f : this.f33925P;
        float f5 = Float.isNaN(this.f33926Q) ? 1.0f : this.f33926Q;
        float f6 = Float.isNaN(this.f33927R) ? 0.0f : this.f33927R;
        this.f33915F.reset();
        float width = this.f33913D.getWidth();
        float height = this.f33913D.getHeight();
        float f7 = Float.isNaN(this.f33917H) ? this.f33910A : this.f33917H;
        float f8 = Float.isNaN(this.f33916G) ? this.f33911B : this.f33916G;
        float f9 = f5 * (width * f8 < height * f7 ? f7 / width : f8 / height);
        this.f33915F.postScale(f9, f9);
        float f10 = width * f9;
        float f11 = f7 - f10;
        float f12 = f9 * height;
        float f13 = f8 - f12;
        if (!Float.isNaN(this.f33916G)) {
            f13 = this.f33916G / 2.0f;
        }
        if (!Float.isNaN(this.f33917H)) {
            f11 = this.f33917H / 2.0f;
        }
        this.f33915F.postTranslate((((f3 * f11) + f7) - f10) * 0.5f, (((f4 * f13) + f8) - f12) * 0.5f);
        this.f33915F.postRotate(f6, f7 / 2.0f, f8 / 2.0f);
        this.f33914E.setLocalMatrix(this.f33915F);
    }

    private float getHorizontalOffset() {
        float f3 = Float.isNaN(this.f33938m) ? 1.0f : this.f33937l / this.f33938m;
        TextPaint textPaint = this.f33928b;
        String str = this.f33940o;
        return (((((Float.isNaN(this.f33910A) ? getMeasuredWidth() : this.f33910A) - getPaddingLeft()) - getPaddingRight()) - (f3 * textPaint.measureText(str, 0, str.length()))) * (this.f33918I + 1.0f)) / 2.0f;
    }

    private float getVerticalOffset() {
        float f3 = Float.isNaN(this.f33938m) ? 1.0f : this.f33937l / this.f33938m;
        Paint.FontMetrics fontMetrics = this.f33928b.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.f33911B) ? getMeasuredHeight() : this.f33911B) - getPaddingTop()) - getPaddingBottom();
        float f4 = fontMetrics.descent;
        float f5 = fontMetrics.ascent;
        return (((measuredHeight - ((f4 - f5) * f3)) * (1.0f - this.f33919J)) / 2.0f) - (f3 * f5);
    }

    @Override // androidx.constraintlayout.motion.widget.FloatLayout
    /* JADX INFO: renamed from: a */
    public void mo25605a(float f3, float f4, float f5, float f6) {
        int i3 = (int) (f3 + 0.5f);
        this.f33951z = f3 - i3;
        int i4 = (int) (f5 + 0.5f);
        int i5 = i4 - i3;
        int i6 = (int) (f6 + 0.5f);
        int i7 = (int) (0.5f + f4);
        int i8 = i6 - i7;
        float f7 = f5 - f3;
        this.f33910A = f7;
        float f8 = f6 - f4;
        this.f33911B = f8;
        m26091d(f3, f4, f5, f6);
        if (getMeasuredHeight() == i8 && getMeasuredWidth() == i5) {
            super.layout(i3, i7, i4, i6);
        } else {
            measure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), View.MeasureSpec.makeMeasureSpec(i8, 1073741824));
            super.layout(i3, i7, i4, i6);
        }
        if (this.f33950y) {
            if (this.f33921L == null) {
                this.f33922M = new Paint();
                this.f33921L = new Rect();
                this.f33922M.set(this.f33928b);
                this.f33923N = this.f33922M.getTextSize();
            }
            this.f33910A = f7;
            this.f33911B = f8;
            Paint paint = this.f33922M;
            String str = this.f33940o;
            paint.getTextBounds(str, 0, str.length(), this.f33921L);
            int iWidth = this.f33921L.width();
            float fHeight = this.f33921L.height() * 1.3f;
            float f9 = (f7 - this.f33944s) - this.f33943r;
            float f10 = (f8 - this.f33946u) - this.f33945t;
            float f11 = iWidth;
            if (f11 * f10 > fHeight * f9) {
                this.f33928b.setTextSize((this.f33923N * f9) / f11);
            } else {
                this.f33928b.setTextSize((this.f33923N * f10) / fHeight);
            }
            if (this.f33932g || !Float.isNaN(this.f33938m)) {
                m26093e(Float.isNaN(this.f33938m) ? 1.0f : this.f33937l / this.f33938m);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m26093e(float f3) {
        if (this.f33932g || f3 != 1.0f) {
            this.f33929c.reset();
            String str = this.f33940o;
            int length = str.length();
            this.f33928b.getTextBounds(str, 0, length, this.f33942q);
            this.f33928b.getTextPath(str, 0, length, 0.0f, 0.0f, this.f33929c);
            if (f3 != 1.0f) {
                Log.v(f33909S, Debug.m25598a() + " scale " + f3);
                Matrix matrix = new Matrix();
                matrix.postScale(f3, f3);
                this.f33929c.transform(matrix);
            }
            Rect rect = this.f33942q;
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.f33941p = false;
        }
    }

    public float getRound() {
        return this.f33934i;
    }

    public float getRoundPercent() {
        return this.f33933h;
    }

    public float getScaleFromTextSize() {
        return this.f33938m;
    }

    public float getTextBackgroundPanX() {
        return this.f33924O;
    }

    public float getTextBackgroundPanY() {
        return this.f33925P;
    }

    public float getTextBackgroundRotate() {
        return this.f33927R;
    }

    public float getTextBackgroundZoom() {
        return this.f33926Q;
    }

    public int getTextOutlineColor() {
        return this.f33931f;
    }

    public float getTextPanX() {
        return this.f33918I;
    }

    public float getTextPanY() {
        return this.f33919J;
    }

    public float getTextureHeight() {
        return this.f33916G;
    }

    public float getTextureWidth() {
        return this.f33917H;
    }

    public Typeface getTypeface() {
        return this.f33928b.getTypeface();
    }

    @Override // android.view.View
    public void layout(int i3, int i4, int i5, int i6) {
        super.layout(i3, i4, i5, i6);
        boolean zIsNaN = Float.isNaN(this.f33938m);
        float f3 = zIsNaN ? 1.0f : this.f33937l / this.f33938m;
        this.f33910A = i5 - i3;
        this.f33911B = i6 - i4;
        if (this.f33950y) {
            if (this.f33921L == null) {
                this.f33922M = new Paint();
                this.f33921L = new Rect();
                this.f33922M.set(this.f33928b);
                this.f33923N = this.f33922M.getTextSize();
            }
            Paint paint = this.f33922M;
            String str = this.f33940o;
            paint.getTextBounds(str, 0, str.length(), this.f33921L);
            int iWidth = this.f33921L.width();
            int iHeight = (int) (this.f33921L.height() * 1.3f);
            float f4 = (this.f33910A - this.f33944s) - this.f33943r;
            float f5 = (this.f33911B - this.f33946u) - this.f33945t;
            if (zIsNaN) {
                float f6 = iWidth;
                float f7 = iHeight;
                if (f6 * f5 > f7 * f4) {
                    this.f33928b.setTextSize((this.f33923N * f4) / f6);
                } else {
                    this.f33928b.setTextSize((this.f33923N * f5) / f7);
                }
            } else {
                float f8 = iWidth;
                float f9 = iHeight;
                f3 = f8 * f5 > f9 * f4 ? f4 / f8 : f5 / f9;
            }
        }
        if (this.f33932g || !zIsNaN) {
            m26091d(i3, i4, i5, i6);
            m26093e(f3);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float f3 = Float.isNaN(this.f33938m) ? 1.0f : this.f33937l / this.f33938m;
        super.onDraw(canvas);
        if (!this.f33932g && f3 == 1.0f) {
            canvas.drawText(this.f33940o, this.f33951z + this.f33943r + getHorizontalOffset(), this.f33945t + getVerticalOffset(), this.f33928b);
            return;
        }
        if (this.f33941p) {
            m26093e(f3);
        }
        if (this.f33912C == null) {
            this.f33912C = new Matrix();
        }
        if (!this.f33932g) {
            float horizontalOffset = this.f33943r + getHorizontalOffset();
            float verticalOffset = this.f33945t + getVerticalOffset();
            this.f33912C.reset();
            this.f33912C.preTranslate(horizontalOffset, verticalOffset);
            this.f33929c.transform(this.f33912C);
            this.f33928b.setColor(this.f33930d);
            this.f33928b.setStyle(Paint.Style.FILL_AND_STROKE);
            this.f33928b.setStrokeWidth(this.f33939n);
            canvas.drawPath(this.f33929c, this.f33928b);
            this.f33912C.reset();
            this.f33912C.preTranslate(-horizontalOffset, -verticalOffset);
            this.f33929c.transform(this.f33912C);
            return;
        }
        this.f33920K.set(this.f33928b);
        this.f33912C.reset();
        float horizontalOffset2 = this.f33943r + getHorizontalOffset();
        float verticalOffset2 = this.f33945t + getVerticalOffset();
        this.f33912C.postTranslate(horizontalOffset2, verticalOffset2);
        this.f33912C.preScale(f3, f3);
        this.f33929c.transform(this.f33912C);
        if (this.f33914E != null) {
            this.f33928b.setFilterBitmap(true);
            this.f33928b.setShader(this.f33914E);
        } else {
            this.f33928b.setColor(this.f33930d);
        }
        this.f33928b.setStyle(Paint.Style.FILL);
        this.f33928b.setStrokeWidth(this.f33939n);
        canvas.drawPath(this.f33929c, this.f33928b);
        if (this.f33914E != null) {
            this.f33928b.setShader(null);
        }
        this.f33928b.setColor(this.f33931f);
        this.f33928b.setStyle(Paint.Style.STROKE);
        this.f33928b.setStrokeWidth(this.f33939n);
        canvas.drawPath(this.f33929c, this.f33928b);
        this.f33912C.reset();
        this.f33912C.postTranslate(-horizontalOffset2, -verticalOffset2);
        this.f33929c.transform(this.f33912C);
        this.f33928b.set(this.f33920K);
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        this.f33950y = false;
        this.f33943r = getPaddingLeft();
        this.f33944s = getPaddingRight();
        this.f33945t = getPaddingTop();
        this.f33946u = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            TextPaint textPaint = this.f33928b;
            String str = this.f33940o;
            textPaint.getTextBounds(str, 0, str.length(), this.f33942q);
            if (mode != 1073741824) {
                size = (int) (this.f33942q.width() + 0.99999f);
            }
            size += this.f33943r + this.f33944s;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (this.f33928b.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.f33945t + this.f33946u + fontMetricsInt;
            }
        } else if (this.f33949x != 0) {
            this.f33950y = true;
        }
        setMeasuredDimension(size, size2);
    }

    @SuppressLint({"RtlHardcoded"})
    public void setGravity(int i3) {
        if ((i3 & 8388615) == 0) {
            i3 |= 8388611;
        }
        if ((i3 & InterfaceC13347c3.d.b.f99519j) == 0) {
            i3 |= 48;
        }
        if (i3 != this.f33948w) {
            invalidate();
        }
        this.f33948w = i3;
        int i4 = i3 & InterfaceC13347c3.d.b.f99519j;
        if (i4 == 48) {
            this.f33919J = -1.0f;
        } else if (i4 != 80) {
            this.f33919J = 0.0f;
        } else {
            this.f33919J = 1.0f;
        }
        int i5 = i3 & 8388615;
        if (i5 != 3) {
            if (i5 != 5) {
                if (i5 != 8388611) {
                    if (i5 != 8388613) {
                        this.f33918I = 0.0f;
                        return;
                    }
                }
            }
            this.f33918I = 1.0f;
            return;
        }
        this.f33918I = -1.0f;
    }

    @RequiresApi
    public void setRound(float f3) {
        if (Float.isNaN(f3)) {
            this.f33934i = f3;
            float f4 = this.f33933h;
            this.f33933h = -1.0f;
            setRoundPercent(f4);
            return;
        }
        boolean z2 = this.f33934i != f3;
        this.f33934i = f3;
        if (f3 != 0.0f) {
            if (this.f33929c == null) {
                this.f33929c = new Path();
            }
            if (this.f33936k == null) {
                this.f33936k = new RectF();
            }
            if (this.f33935j == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.MotionLabel.2
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), MotionLabel.this.f33934i);
                    }
                };
                this.f33935j = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            this.f33936k.set(0.0f, 0.0f, getWidth(), getHeight());
            this.f33929c.reset();
            Path path = this.f33929c;
            RectF rectF = this.f33936k;
            float f5 = this.f33934i;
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
        boolean z2 = this.f33933h != f3;
        this.f33933h = f3;
        if (f3 != 0.0f) {
            if (this.f33929c == null) {
                this.f33929c = new Path();
            }
            if (this.f33936k == null) {
                this.f33936k = new RectF();
            }
            if (this.f33935j == null) {
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: androidx.constraintlayout.utils.widget.MotionLabel.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        int width = MotionLabel.this.getWidth();
                        int height = MotionLabel.this.getHeight();
                        outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * MotionLabel.this.f33933h) / 2.0f);
                    }
                };
                this.f33935j = viewOutlineProvider;
                setOutlineProvider(viewOutlineProvider);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f33933h) / 2.0f;
            this.f33936k.set(0.0f, 0.0f, width, height);
            this.f33929c.reset();
            this.f33929c.addRoundRect(this.f33936k, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z2) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float f3) {
        this.f33938m = f3;
    }

    public void setText(CharSequence charSequence) {
        this.f33940o = charSequence.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float f3) {
        this.f33924O = f3;
        m26092f();
        invalidate();
    }

    public void setTextBackgroundPanY(float f3) {
        this.f33925P = f3;
        m26092f();
        invalidate();
    }

    public void setTextBackgroundRotate(float f3) {
        this.f33927R = f3;
        m26092f();
        invalidate();
    }

    public void setTextBackgroundZoom(float f3) {
        this.f33926Q = f3;
        m26092f();
        invalidate();
    }

    public void setTextFillColor(int i3) {
        this.f33930d = i3;
        invalidate();
    }

    public void setTextOutlineColor(int i3) {
        this.f33931f = i3;
        this.f33932g = true;
        invalidate();
    }

    public void setTextOutlineThickness(float f3) {
        this.f33939n = f3;
        this.f33932g = true;
        if (Float.isNaN(f3)) {
            this.f33939n = 1.0f;
            this.f33932g = false;
        }
        invalidate();
    }

    public void setTextPanX(float f3) {
        this.f33918I = f3;
        invalidate();
    }

    public void setTextPanY(float f3) {
        this.f33919J = f3;
        invalidate();
    }

    public void setTextSize(float f3) {
        this.f33937l = f3;
        Log.v(f33909S, Debug.m25598a() + "  " + f3 + " / " + this.f33938m);
        TextPaint textPaint = this.f33928b;
        if (!Float.isNaN(this.f33938m)) {
            f3 = this.f33938m;
        }
        textPaint.setTextSize(f3);
        m26093e(Float.isNaN(this.f33938m) ? 1.0f : this.f33937l / this.f33938m);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float f3) {
        this.f33916G = f3;
        m26092f();
        invalidate();
    }

    public void setTextureWidth(float f3) {
        this.f33917H = f3;
        m26092f();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        if (this.f33928b.getTypeface() != typeface) {
            this.f33928b.setTypeface(typeface);
            if (this.f33947v != null) {
                this.f33947v = null;
                requestLayout();
                invalidate();
            }
        }
    }
}
