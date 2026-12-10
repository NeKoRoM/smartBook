package com.github.lzyzsd.circleprogress;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.applovin.sdk.AppLovinMediationProvider;

/* JADX INFO: loaded from: classes10.dex */
public class ArcProgress extends View {

    /* JADX INFO: renamed from: b */
    private Paint f72628b;

    /* JADX INFO: renamed from: c */
    protected Paint f72629c;

    /* JADX INFO: renamed from: d */
    private RectF f72630d;

    /* JADX INFO: renamed from: f */
    private float f72631f;

    /* JADX INFO: renamed from: g */
    private float f72632g;

    /* JADX INFO: renamed from: h */
    private float f72633h;

    /* JADX INFO: renamed from: i */
    private String f72634i;

    /* JADX INFO: renamed from: j */
    private float f72635j;

    /* JADX INFO: renamed from: k */
    private int f72636k;

    /* JADX INFO: renamed from: l */
    private int f72637l;

    /* JADX INFO: renamed from: m */
    private int f72638m;

    /* JADX INFO: renamed from: n */
    private int f72639n;

    /* JADX INFO: renamed from: o */
    private int f72640o;

    /* JADX INFO: renamed from: p */
    private float f72641p;

    /* JADX INFO: renamed from: q */
    private String f72642q;

    /* JADX INFO: renamed from: r */
    private float f72643r;

    /* JADX INFO: renamed from: s */
    private float f72644s;

    /* JADX INFO: renamed from: t */
    private final int f72645t;

    /* JADX INFO: renamed from: u */
    private final int f72646u;

    /* JADX INFO: renamed from: a */
    protected void m66563a() {
        TextPaint textPaint = new TextPaint();
        this.f72629c = textPaint;
        textPaint.setColor(this.f72636k);
        this.f72629c.setTextSize(this.f72635j);
        this.f72629c.setAntiAlias(true);
        Paint paint = new Paint();
        this.f72628b = paint;
        paint.setColor(this.f72645t);
        this.f72628b.setAntiAlias(true);
        this.f72628b.setStrokeWidth(this.f72631f);
        this.f72628b.setStyle(Paint.Style.STROKE);
        this.f72628b.setStrokeCap(Paint.Cap.ROUND);
    }

    public float getArcAngle() {
        return this.f72641p;
    }

    public String getBottomText() {
        return this.f72634i;
    }

    public float getBottomTextSize() {
        return this.f72633h;
    }

    public int getFinishedStrokeColor() {
        return this.f72639n;
    }

    public int getMax() {
        return this.f72638m;
    }

    public int getProgress() {
        return this.f72637l;
    }

    public float getStrokeWidth() {
        return this.f72631f;
    }

    public String getSuffixText() {
        return this.f72642q;
    }

    public float getSuffixTextPadding() {
        return this.f72643r;
    }

    public float getSuffixTextSize() {
        return this.f72632g;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return this.f72646u;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return this.f72646u;
    }

    public int getTextColor() {
        return this.f72636k;
    }

    public float getTextSize() {
        return this.f72635j;
    }

    public int getUnfinishedStrokeColor() {
        return this.f72640o;
    }

    @Override // android.view.View
    public void invalidate() {
        m66563a();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f3 = 270.0f - (this.f72641p / 2.0f);
        float max = (this.f72637l / getMax()) * this.f72641p;
        float f4 = this.f72637l == 0 ? 0.01f : f3;
        this.f72628b.setColor(this.f72640o);
        canvas.drawArc(this.f72630d, f3, this.f72641p, false, this.f72628b);
        this.f72628b.setColor(this.f72639n);
        canvas.drawArc(this.f72630d, f4, max, false, this.f72628b);
        String strValueOf = String.valueOf(getProgress());
        if (!TextUtils.isEmpty(strValueOf)) {
            this.f72629c.setColor(this.f72636k);
            this.f72629c.setTextSize(this.f72635j);
            float fDescent = this.f72629c.descent() + this.f72629c.ascent();
            float height = (getHeight() - fDescent) / 2.0f;
            canvas.drawText(strValueOf, (getWidth() - this.f72629c.measureText(strValueOf)) / 2.0f, height, this.f72629c);
            this.f72629c.setTextSize(this.f72632g);
            canvas.drawText(this.f72642q, (getWidth() / 2.0f) + this.f72629c.measureText(strValueOf) + this.f72643r, (height + fDescent) - (this.f72629c.descent() + this.f72629c.ascent()), this.f72629c);
        }
        if (this.f72644s == 0.0f) {
            this.f72644s = (getWidth() / 2.0f) * ((float) (1.0d - Math.cos(((double) (((360.0f - this.f72641p) / 2.0f) / 180.0f)) * 3.141592653589793d)));
        }
        if (TextUtils.isEmpty(getBottomText())) {
            return;
        }
        this.f72629c.setTextSize(this.f72633h);
        canvas.drawText(getBottomText(), (getWidth() - this.f72629c.measureText(getBottomText())) / 2.0f, (getHeight() - this.f72644s) - ((this.f72629c.descent() + this.f72629c.ascent()) / 2.0f), this.f72629c);
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        setMeasuredDimension(i3, i4);
        int size = View.MeasureSpec.getSize(i3);
        RectF rectF = this.f72630d;
        float f3 = this.f72631f;
        float f4 = size;
        rectF.set(f3 / 2.0f, f3 / 2.0f, f4 - (f3 / 2.0f), View.MeasureSpec.getSize(i4) - (this.f72631f / 2.0f));
        this.f72644s = (f4 / 2.0f) * ((float) (1.0d - Math.cos(((double) (((360.0f - this.f72641p) / 2.0f) / 180.0f)) * 3.141592653589793d)));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f72631f = bundle.getFloat("stroke_width");
        this.f72632g = bundle.getFloat("suffix_text_size");
        this.f72643r = bundle.getFloat("suffix_text_padding");
        this.f72633h = bundle.getFloat("bottom_text_size");
        this.f72634i = bundle.getString("bottom_text");
        this.f72635j = bundle.getFloat("text_size");
        this.f72636k = bundle.getInt("text_color");
        setMax(bundle.getInt(AppLovinMediationProvider.MAX));
        setProgress(bundle.getInt(NotificationCompat.CATEGORY_PROGRESS));
        this.f72639n = bundle.getInt("finished_stroke_color");
        this.f72640o = bundle.getInt("unfinished_stroke_color");
        this.f72642q = bundle.getString("suffix");
        m66563a();
        super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putFloat("stroke_width", getStrokeWidth());
        bundle.putFloat("suffix_text_size", getSuffixTextSize());
        bundle.putFloat("suffix_text_padding", getSuffixTextPadding());
        bundle.putFloat("bottom_text_size", getBottomTextSize());
        bundle.putString("bottom_text", getBottomText());
        bundle.putFloat("text_size", getTextSize());
        bundle.putInt("text_color", getTextColor());
        bundle.putInt(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putInt(AppLovinMediationProvider.MAX, getMax());
        bundle.putInt("finished_stroke_color", getFinishedStrokeColor());
        bundle.putInt("unfinished_stroke_color", getUnfinishedStrokeColor());
        bundle.putFloat("arc_angle", getArcAngle());
        bundle.putString("suffix", getSuffixText());
        return bundle;
    }

    public void setArcAngle(float f3) {
        this.f72641p = f3;
        invalidate();
    }

    public void setBottomText(String str) {
        this.f72634i = str;
        invalidate();
    }

    public void setBottomTextSize(float f3) {
        this.f72633h = f3;
        invalidate();
    }

    public void setFinishedStrokeColor(int i3) {
        this.f72639n = i3;
        invalidate();
    }

    public void setMax(int i3) {
        if (i3 > 0) {
            this.f72638m = i3;
            invalidate();
        }
    }

    public void setProgress(int i3) {
        this.f72637l = i3;
        if (i3 > getMax()) {
            this.f72637l %= getMax();
        }
        invalidate();
    }

    public void setStrokeWidth(float f3) {
        this.f72631f = f3;
        invalidate();
    }

    public void setSuffixText(String str) {
        this.f72642q = str;
        invalidate();
    }

    public void setSuffixTextPadding(float f3) {
        this.f72643r = f3;
        invalidate();
    }

    public void setSuffixTextSize(float f3) {
        this.f72632g = f3;
        invalidate();
    }

    public void setTextColor(int i3) {
        this.f72636k = i3;
        invalidate();
    }

    public void setTextSize(float f3) {
        this.f72635j = f3;
        invalidate();
    }

    public void setUnfinishedStrokeColor(int i3) {
        this.f72640o = i3;
        invalidate();
    }
}
