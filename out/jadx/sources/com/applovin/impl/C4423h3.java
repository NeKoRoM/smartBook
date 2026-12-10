package com.applovin.impl;

import android.content.Context;
import android.content.res.Resources;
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

/* JADX INFO: renamed from: com.applovin.impl.h3 */
/* JADX INFO: loaded from: classes10.dex */
public class C4423h3 extends View {

    /* JADX INFO: renamed from: x */
    private static final int f54840x = Color.rgb(66, 145, 241);

    /* JADX INFO: renamed from: y */
    private static final int f54841y = Color.rgb(66, 145, 241);

    /* JADX INFO: renamed from: z */
    private static final int f54842z = Color.rgb(66, 145, 241);

    /* JADX INFO: renamed from: a */
    private Paint f54843a;

    /* JADX INFO: renamed from: b */
    private Paint f54844b;

    /* JADX INFO: renamed from: c */
    protected Paint f54845c;

    /* JADX INFO: renamed from: d */
    protected Paint f54846d;

    /* JADX INFO: renamed from: f */
    private RectF f54847f;

    /* JADX INFO: renamed from: g */
    private float f54848g;

    /* JADX INFO: renamed from: h */
    private int f54849h;

    /* JADX INFO: renamed from: i */
    private int f54850i;

    /* JADX INFO: renamed from: j */
    private int f54851j;

    /* JADX INFO: renamed from: k */
    private int f54852k;

    /* JADX INFO: renamed from: l */
    private int f54853l;

    /* JADX INFO: renamed from: m */
    private float f54854m;

    /* JADX INFO: renamed from: n */
    private int f54855n;

    /* JADX INFO: renamed from: o */
    private String f54856o;

    /* JADX INFO: renamed from: p */
    private String f54857p;

    /* JADX INFO: renamed from: q */
    private float f54858q;

    /* JADX INFO: renamed from: r */
    private String f54859r;

    /* JADX INFO: renamed from: s */
    private float f54860s;

    /* JADX INFO: renamed from: t */
    private final float f54861t;

    /* JADX INFO: renamed from: u */
    private final float f54862u;

    /* JADX INFO: renamed from: v */
    private final float f54863v;

    /* JADX INFO: renamed from: w */
    private final int f54864w;

    /* JADX INFO: renamed from: com.applovin.impl.h3$a */
    private static class a {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static float m48410c(Resources resources, float f3) {
            return (f3 * resources.getDisplayMetrics().density) + 0.5f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static float m48411d(Resources resources, float f3) {
            return f3 * resources.getDisplayMetrics().scaledDensity;
        }
    }

    public C4423h3(Context context) {
        this(context, null);
    }

    public C4423h3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C4423h3(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f54847f = new RectF();
        this.f54851j = 0;
        this.f54856o = "";
        this.f54857p = "";
        this.f54859r = "";
        this.f54862u = a.m48411d(getResources(), 14.0f);
        this.f54864w = (int) a.m48410c(getResources(), 100.0f);
        this.f54861t = a.m48410c(getResources(), 4.0f);
        this.f54863v = a.m48411d(getResources(), 18.0f);
        m48406a();
        m48407b();
    }

    /* JADX INFO: renamed from: a */
    private int m48405a(int i3) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode == 1073741824) {
            return size;
        }
        int i4 = this.f54864w;
        return mode == Integer.MIN_VALUE ? Math.min(i4, size) : i4;
    }

    private float getProgressAngle() {
        return (getProgress() / this.f54852k) * 360.0f;
    }

    /* JADX INFO: renamed from: a */
    protected void m48406a() {
        this.f54853l = f54840x;
        this.f54849h = f54841y;
        this.f54848g = this.f54862u;
        setMax(100);
        setProgress(0);
        this.f54854m = this.f54861t;
        this.f54855n = 0;
        this.f54858q = this.f54863v;
        this.f54850i = f54842z;
    }

    /* JADX INFO: renamed from: b */
    protected void m48407b() {
        TextPaint textPaint = new TextPaint();
        this.f54845c = textPaint;
        textPaint.setColor(this.f54849h);
        this.f54845c.setTextSize(this.f54848g);
        this.f54845c.setAntiAlias(true);
        TextPaint textPaint2 = new TextPaint();
        this.f54846d = textPaint2;
        textPaint2.setColor(this.f54850i);
        this.f54846d.setTextSize(this.f54858q);
        this.f54846d.setAntiAlias(true);
        Paint paint = new Paint();
        this.f54843a = paint;
        paint.setColor(this.f54853l);
        this.f54843a.setStyle(Paint.Style.STROKE);
        this.f54843a.setAntiAlias(true);
        this.f54843a.setStrokeWidth(this.f54854m);
        Paint paint2 = new Paint();
        this.f54844b = paint2;
        paint2.setColor(this.f54855n);
        this.f54844b.setAntiAlias(true);
    }

    public int getFinishedStrokeColor() {
        return this.f54853l;
    }

    public float getFinishedStrokeWidth() {
        return this.f54854m;
    }

    public int getInnerBackgroundColor() {
        return this.f54855n;
    }

    public String getInnerBottomText() {
        return this.f54859r;
    }

    public int getInnerBottomTextColor() {
        return this.f54850i;
    }

    public float getInnerBottomTextSize() {
        return this.f54858q;
    }

    public int getMax() {
        return this.f54852k;
    }

    public String getPrefixText() {
        return this.f54856o;
    }

    public int getProgress() {
        return this.f54851j;
    }

    public String getSuffixText() {
        return this.f54857p;
    }

    public int getTextColor() {
        return this.f54849h;
    }

    public float getTextSize() {
        return this.f54848g;
    }

    @Override // android.view.View
    public void invalidate() {
        m48407b();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f3 = this.f54854m;
        this.f54847f.set(f3, f3, getWidth() - f3, getHeight() - f3);
        float width = getWidth();
        float f4 = this.f54854m;
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, ((width - f4) + f4) / 2.0f, this.f54844b);
        canvas.drawArc(this.f54847f, 270.0f, -getProgressAngle(), false, this.f54843a);
        String str = this.f54856o + this.f54851j + this.f54857p;
        if (!TextUtils.isEmpty(str)) {
            canvas.drawText(str, (getWidth() - this.f54845c.measureText(str)) / 2.0f, (getWidth() - (this.f54845c.descent() + this.f54845c.ascent())) / 2.0f, this.f54845c);
        }
        if (TextUtils.isEmpty(getInnerBottomText())) {
            return;
        }
        this.f54846d.setTextSize(this.f54858q);
        canvas.drawText(getInnerBottomText(), (getWidth() - this.f54846d.measureText(getInnerBottomText())) / 2.0f, (getHeight() - this.f54860s) - ((this.f54845c.descent() + this.f54845c.ascent()) / 2.0f), this.f54846d);
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        setMeasuredDimension(m48405a(i3), m48405a(i4));
        this.f54860s = getHeight() - ((getHeight() * 3) / 4);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f54849h = bundle.getInt("text_color");
        this.f54848g = bundle.getFloat("text_size");
        this.f54858q = bundle.getFloat("inner_bottom_text_size");
        this.f54859r = bundle.getString("inner_bottom_text");
        this.f54850i = bundle.getInt("inner_bottom_text_color");
        this.f54853l = bundle.getInt("finished_stroke_color");
        this.f54854m = bundle.getFloat("finished_stroke_width");
        this.f54855n = bundle.getInt("inner_background_color");
        m48407b();
        setMax(bundle.getInt(AppLovinMediationProvider.MAX));
        setProgress(bundle.getInt(NotificationCompat.CATEGORY_PROGRESS));
        this.f54856o = bundle.getString("prefix");
        this.f54857p = bundle.getString("suffix");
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
        bundle.putInt(AppLovinMediationProvider.MAX, getMax());
        bundle.putInt(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putString("suffix", getSuffixText());
        bundle.putString("prefix", getPrefixText());
        bundle.putFloat("finished_stroke_width", getFinishedStrokeWidth());
        bundle.putInt("inner_background_color", getInnerBackgroundColor());
        return bundle;
    }

    public void setFinishedStrokeColor(int i3) {
        this.f54853l = i3;
        invalidate();
    }

    public void setFinishedStrokeWidth(float f3) {
        this.f54854m = f3;
        invalidate();
    }

    public void setInnerBackgroundColor(int i3) {
        this.f54855n = i3;
        invalidate();
    }

    public void setInnerBottomText(String str) {
        this.f54859r = str;
        invalidate();
    }

    public void setInnerBottomTextColor(int i3) {
        this.f54850i = i3;
        invalidate();
    }

    public void setInnerBottomTextSize(float f3) {
        this.f54858q = f3;
        invalidate();
    }

    public void setMax(int i3) {
        if (i3 > 0) {
            this.f54852k = i3;
            invalidate();
        }
    }

    public void setPrefixText(String str) {
        this.f54856o = str;
        invalidate();
    }

    public void setProgress(int i3) {
        this.f54851j = i3;
        if (i3 > getMax()) {
            this.f54851j %= getMax();
        }
        invalidate();
    }

    public void setSuffixText(String str) {
        this.f54857p = str;
        invalidate();
    }

    public void setTextColor(int i3) {
        this.f54849h = i3;
        invalidate();
    }

    public void setTextSize(float f3) {
        this.f54848g = f3;
        invalidate();
    }
}
