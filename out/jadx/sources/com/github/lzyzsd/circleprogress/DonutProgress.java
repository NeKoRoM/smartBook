package com.github.lzyzsd.circleprogress;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinMediationProvider;

/* JADX INFO: loaded from: classes2.dex */
public class DonutProgress extends View {

    /* JADX INFO: renamed from: A */
    private String f72659A;

    /* JADX INFO: renamed from: B */
    private float f72660B;

    /* JADX INFO: renamed from: C */
    private final float f72661C;

    /* JADX INFO: renamed from: D */
    private final int f72662D;

    /* JADX INFO: renamed from: E */
    private final int f72663E;

    /* JADX INFO: renamed from: F */
    private final int f72664F;

    /* JADX INFO: renamed from: G */
    private final int f72665G;

    /* JADX INFO: renamed from: H */
    private final int f72666H;

    /* JADX INFO: renamed from: I */
    private final int f72667I;

    /* JADX INFO: renamed from: J */
    private final int f72668J;

    /* JADX INFO: renamed from: K */
    private final float f72669K;

    /* JADX INFO: renamed from: L */
    private final float f72670L;

    /* JADX INFO: renamed from: M */
    private final int f72671M;

    /* JADX INFO: renamed from: b */
    private Paint f72672b;

    /* JADX INFO: renamed from: c */
    private Paint f72673c;

    /* JADX INFO: renamed from: d */
    private Paint f72674d;

    /* JADX INFO: renamed from: f */
    protected Paint f72675f;

    /* JADX INFO: renamed from: g */
    protected Paint f72676g;

    /* JADX INFO: renamed from: h */
    private RectF f72677h;

    /* JADX INFO: renamed from: i */
    private RectF f72678i;

    /* JADX INFO: renamed from: j */
    private int f72679j;

    /* JADX INFO: renamed from: k */
    private boolean f72680k;

    /* JADX INFO: renamed from: l */
    private float f72681l;

    /* JADX INFO: renamed from: m */
    private int f72682m;

    /* JADX INFO: renamed from: n */
    private int f72683n;

    /* JADX INFO: renamed from: o */
    private float f72684o;

    /* JADX INFO: renamed from: p */
    private int f72685p;

    /* JADX INFO: renamed from: q */
    private int f72686q;

    /* JADX INFO: renamed from: r */
    private int f72687r;

    /* JADX INFO: renamed from: s */
    private int f72688s;

    /* JADX INFO: renamed from: t */
    private float f72689t;

    /* JADX INFO: renamed from: u */
    private float f72690u;

    /* JADX INFO: renamed from: v */
    private int f72691v;

    /* JADX INFO: renamed from: w */
    private String f72692w;

    /* JADX INFO: renamed from: x */
    private String f72693x;

    /* JADX INFO: renamed from: y */
    private String f72694y;

    /* JADX INFO: renamed from: z */
    private float f72695z;

    public DonutProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DonutProgress(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f72677h = new RectF();
        this.f72678i = new RectF();
        this.f72679j = 0;
        this.f72684o = 0.0f;
        this.f72692w = "";
        this.f72693x = "%";
        this.f72694y = null;
        this.f72662D = Color.rgb(66, 145, 241);
        this.f72663E = Color.rgb(204, 204, 204);
        this.f72664F = Color.rgb(66, 145, 241);
        this.f72665G = Color.rgb(66, 145, 241);
        this.f72666H = 0;
        this.f72667I = 100;
        this.f72668J = 0;
        this.f72669K = Utils.m66569b(getResources(), 18.0f);
        this.f72671M = (int) Utils.m66568a(getResources(), 100.0f);
        this.f72661C = Utils.m66568a(getResources(), 10.0f);
        this.f72670L = Utils.m66569b(getResources(), 18.0f);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.f72698c, i3, 0);
        m66566a(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        m66567b();
    }

    /* JADX INFO: renamed from: c */
    private int m66565c(int i3) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == 1073741824) {
            return size;
        }
        int i4 = this.f72671M;
        return mode == Integer.MIN_VALUE ? Math.min(i4, size) : i4;
    }

    private float getProgressAngle() {
        return (getProgress() / this.f72685p) * 360.0f;
    }

    /* JADX INFO: renamed from: a */
    protected void m66566a(TypedArray typedArray) {
        this.f72686q = typedArray.getColor(R.styleable.f72701f, this.f72662D);
        this.f72687r = typedArray.getColor(R.styleable.f72715t, this.f72663E);
        this.f72680k = typedArray.getBoolean(R.styleable.f72710o, true);
        this.f72679j = typedArray.getResourceId(R.styleable.f72706k, 0);
        setMax(typedArray.getInt(R.styleable.f72707l, 100));
        setProgress(typedArray.getFloat(R.styleable.f72709n, 0.0f));
        this.f72689t = typedArray.getDimension(R.styleable.f72702g, this.f72661C);
        this.f72690u = typedArray.getDimension(R.styleable.f72716u, this.f72661C);
        if (this.f72680k) {
            if (typedArray.getString(R.styleable.f72708m) != null) {
                this.f72692w = typedArray.getString(R.styleable.f72708m);
            }
            if (typedArray.getString(R.styleable.f72711p) != null) {
                this.f72693x = typedArray.getString(R.styleable.f72711p);
            }
            if (typedArray.getString(R.styleable.f72712q) != null) {
                this.f72694y = typedArray.getString(R.styleable.f72712q);
            }
            this.f72682m = typedArray.getColor(R.styleable.f72713r, this.f72664F);
            this.f72681l = typedArray.getDimension(R.styleable.f72714s, this.f72669K);
            this.f72695z = typedArray.getDimension(R.styleable.f72705j, this.f72670L);
            this.f72683n = typedArray.getColor(R.styleable.f72704i, this.f72665G);
            this.f72659A = typedArray.getString(R.styleable.f72703h);
        }
        this.f72695z = typedArray.getDimension(R.styleable.f72705j, this.f72670L);
        this.f72683n = typedArray.getColor(R.styleable.f72704i, this.f72665G);
        this.f72659A = typedArray.getString(R.styleable.f72703h);
        this.f72688s = typedArray.getInt(R.styleable.f72700e, 0);
        this.f72691v = typedArray.getColor(R.styleable.f72699d, 0);
    }

    /* JADX INFO: renamed from: b */
    protected void m66567b() {
        if (this.f72680k) {
            TextPaint textPaint = new TextPaint();
            this.f72675f = textPaint;
            textPaint.setColor(this.f72682m);
            this.f72675f.setTextSize(this.f72681l);
            this.f72675f.setAntiAlias(true);
            TextPaint textPaint2 = new TextPaint();
            this.f72676g = textPaint2;
            textPaint2.setColor(this.f72683n);
            this.f72676g.setTextSize(this.f72695z);
            this.f72676g.setAntiAlias(true);
        }
        Paint paint = new Paint();
        this.f72672b = paint;
        paint.setColor(this.f72686q);
        Paint paint2 = this.f72672b;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.f72672b.setAntiAlias(true);
        this.f72672b.setStrokeWidth(this.f72689t);
        Paint paint3 = new Paint();
        this.f72673c = paint3;
        paint3.setColor(this.f72687r);
        this.f72673c.setStyle(style);
        this.f72673c.setAntiAlias(true);
        this.f72673c.setStrokeWidth(this.f72690u);
        Paint paint4 = new Paint();
        this.f72674d = paint4;
        paint4.setColor(this.f72691v);
        this.f72674d.setAntiAlias(true);
    }

    public int getAttributeResourceId() {
        return this.f72679j;
    }

    public int getFinishedStrokeColor() {
        return this.f72686q;
    }

    public float getFinishedStrokeWidth() {
        return this.f72689t;
    }

    public int getInnerBackgroundColor() {
        return this.f72691v;
    }

    public String getInnerBottomText() {
        return this.f72659A;
    }

    public int getInnerBottomTextColor() {
        return this.f72683n;
    }

    public float getInnerBottomTextSize() {
        return this.f72695z;
    }

    public int getMax() {
        return this.f72685p;
    }

    public String getPrefixText() {
        return this.f72692w;
    }

    public float getProgress() {
        return this.f72684o;
    }

    public int getStartingDegree() {
        return this.f72688s;
    }

    public String getSuffixText() {
        return this.f72693x;
    }

    public String getText() {
        return this.f72694y;
    }

    public int getTextColor() {
        return this.f72682m;
    }

    public float getTextSize() {
        return this.f72681l;
    }

    public int getUnfinishedStrokeColor() {
        return this.f72687r;
    }

    public float getUnfinishedStrokeWidth() {
        return this.f72690u;
    }

    @Override // android.view.View
    public void invalidate() {
        m66567b();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float fMax = Math.max(this.f72689t, this.f72690u);
        this.f72677h.set(fMax, fMax, getWidth() - fMax, getHeight() - fMax);
        this.f72678i.set(fMax, fMax, getWidth() - fMax, getHeight() - fMax);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((getWidth() - Math.min(this.f72689t, this.f72690u)) + Math.abs(this.f72689t - this.f72690u)) / 2.0f, this.f72674d);
        canvas.drawArc(this.f72677h, getStartingDegree(), getProgressAngle(), false, this.f72672b);
        canvas.drawArc(this.f72678i, getProgressAngle() + getStartingDegree(), 360.0f - getProgressAngle(), false, this.f72673c);
        if (this.f72680k) {
            String str = this.f72694y;
            if (str == null) {
                str = this.f72692w + this.f72684o + this.f72693x;
            }
            if (!TextUtils.isEmpty(str)) {
                canvas.drawText(str, (getWidth() - this.f72675f.measureText(str)) / 2.0f, (getWidth() - (this.f72675f.descent() + this.f72675f.ascent())) / 2.0f, this.f72675f);
            }
            if (!TextUtils.isEmpty(getInnerBottomText())) {
                this.f72676g.setTextSize(this.f72695z);
                canvas.drawText(getInnerBottomText(), (getWidth() - this.f72676g.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.f72660B) - ((this.f72675f.descent() + this.f72675f.ascent()) / 2.0f), this.f72676g);
            }
        }
        if (this.f72679j != 0) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), this.f72679j);
            canvas.drawBitmap(bitmapDecodeResource, (getWidth() - bitmapDecodeResource.getWidth()) / 2.0f, (getHeight() - bitmapDecodeResource.getHeight()) / 2.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        setMeasuredDimension(m66565c(i3), m66565c(i4));
        this.f72660B = getHeight() - ((getHeight() * 3) / 4);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f72682m = bundle.getInt("text_color");
        this.f72681l = bundle.getFloat("text_size");
        this.f72695z = bundle.getFloat("inner_bottom_text_size");
        this.f72659A = bundle.getString("inner_bottom_text");
        this.f72683n = bundle.getInt("inner_bottom_text_color");
        this.f72686q = bundle.getInt("finished_stroke_color");
        this.f72687r = bundle.getInt("unfinished_stroke_color");
        this.f72689t = bundle.getFloat("finished_stroke_width");
        this.f72690u = bundle.getFloat("unfinished_stroke_width");
        this.f72691v = bundle.getInt("inner_background_color");
        this.f72679j = bundle.getInt("inner_drawable");
        m66567b();
        setMax(bundle.getInt(AppLovinMediationProvider.MAX));
        setStartingDegree(bundle.getInt("starting_degree"));
        setProgress(bundle.getFloat(NotificationCompat.CATEGORY_PROGRESS));
        this.f72692w = bundle.getString("prefix");
        this.f72693x = bundle.getString("suffix");
        this.f72694y = bundle.getString("text");
        super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getTextSize());
        bundle.putFloat("inner_bottom_text_size", getInnerBottomTextSize());
        bundle.putFloat("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putString("inner_bottom_text", getInnerBottomText());
        bundle.putInt("inner_bottom_text_color", getInnerBottomTextColor());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putInt("unfinished_stroke_color", getUnfinishedStrokeColor());
        bundle.putInt(AppLovinMediationProvider.MAX, getMax());
        bundle.putInt("starting_degree", getStartingDegree());
        bundle.putFloat(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putString("suffix", getSuffixText());
        bundle.putString("prefix", getPrefixText());
        bundle.putString("text", getText());
        bundle.putFloat("finished_stroke_width", getFinishedStrokeWidth());
        bundle.putFloat("unfinished_stroke_width", getUnfinishedStrokeWidth());
        bundle.putInt("inner_background_color", getInnerBackgroundColor());
        bundle.putInt("inner_drawable", getAttributeResourceId());
        return bundle;
    }

    public void setAttributeResourceId(int i3) {
        this.f72679j = i3;
    }

    public void setDonut_progress(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setProgress(Integer.parseInt(str));
    }

    public void setFinishedStrokeColor(int i3) {
        this.f72686q = i3;
        invalidate();
    }

    public void setFinishedStrokeWidth(float f3) {
        this.f72689t = f3;
        invalidate();
    }

    public void setInnerBackgroundColor(int i3) {
        this.f72691v = i3;
        invalidate();
    }

    public void setInnerBottomText(String str) {
        this.f72659A = str;
        invalidate();
    }

    public void setInnerBottomTextColor(int i3) {
        this.f72683n = i3;
        invalidate();
    }

    public void setInnerBottomTextSize(float f3) {
        this.f72695z = f3;
        invalidate();
    }

    public void setMax(int i3) {
        if (i3 > 0) {
            this.f72685p = i3;
            invalidate();
        }
    }

    public void setPrefixText(String str) {
        this.f72692w = str;
        invalidate();
    }

    public void setProgress(float f3) {
        this.f72684o = f3;
        if (f3 > getMax()) {
            this.f72684o %= getMax();
        }
        invalidate();
    }

    public void setShowText(boolean z2) {
        this.f72680k = z2;
    }

    public void setStartingDegree(int i3) {
        this.f72688s = i3;
        invalidate();
    }

    public void setSuffixText(String str) {
        this.f72693x = str;
        invalidate();
    }

    public void setText(String str) {
        this.f72694y = str;
        invalidate();
    }

    public void setTextColor(int i3) {
        this.f72682m = i3;
        invalidate();
    }

    public void setTextSize(float f3) {
        this.f72681l = f3;
        invalidate();
    }

    public void setUnfinishedStrokeColor(int i3) {
        this.f72687r = i3;
        invalidate();
    }

    public void setUnfinishedStrokeWidth(float f3) {
        this.f72690u = f3;
        invalidate();
    }
}
