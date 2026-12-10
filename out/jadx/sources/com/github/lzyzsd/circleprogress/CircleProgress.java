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

/* JADX INFO: loaded from: classes5.dex */
public class CircleProgress extends View {

    /* JADX INFO: renamed from: b */
    private Paint f72647b;

    /* JADX INFO: renamed from: c */
    private RectF f72648c;

    /* JADX INFO: renamed from: d */
    private float f72649d;

    /* JADX INFO: renamed from: f */
    private int f72650f;

    /* JADX INFO: renamed from: g */
    private int f72651g;

    /* JADX INFO: renamed from: h */
    private int f72652h;

    /* JADX INFO: renamed from: i */
    private int f72653i;

    /* JADX INFO: renamed from: j */
    private int f72654j;

    /* JADX INFO: renamed from: k */
    private String f72655k;

    /* JADX INFO: renamed from: l */
    private String f72656l;

    /* JADX INFO: renamed from: m */
    private final int f72657m;

    /* JADX INFO: renamed from: n */
    private Paint f72658n;

    /* JADX INFO: renamed from: a */
    protected void m66564a() {
        TextPaint textPaint = new TextPaint();
        this.f72647b = textPaint;
        textPaint.setColor(this.f72650f);
        this.f72647b.setTextSize(this.f72649d);
        this.f72647b.setAntiAlias(true);
        this.f72658n.setAntiAlias(true);
    }

    public String getDrawText() {
        return getPrefixText() + getProgress() + getSuffixText();
    }

    public int getFinishedColor() {
        return this.f72653i;
    }

    public int getMax() {
        return this.f72652h;
    }

    public String getPrefixText() {
        return this.f72655k;
    }

    public int getProgress() {
        return this.f72651g;
    }

    public float getProgressPercentage() {
        return getProgress() / getMax();
    }

    public String getSuffixText() {
        return this.f72656l;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        return this.f72657m;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        return this.f72657m;
    }

    public int getTextColor() {
        return this.f72650f;
    }

    public float getTextSize() {
        return this.f72649d;
    }

    public int getUnfinishedColor() {
        return this.f72654j;
    }

    @Override // android.view.View
    public void invalidate() {
        m66564a();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float progress = (getProgress() / getMax()) * getHeight();
        float width = getWidth() / 2.0f;
        float fAcos = (float) ((Math.acos((width - progress) / width) * 180.0d) / 3.141592653589793d);
        float f3 = fAcos * 2.0f;
        this.f72658n.setColor(getUnfinishedColor());
        canvas.drawArc(this.f72648c, fAcos + 90.0f, 360.0f - f3, false, this.f72658n);
        canvas.save();
        canvas.rotate(180.0f, getWidth() / 2, getHeight() / 2);
        this.f72658n.setColor(getFinishedColor());
        canvas.drawArc(this.f72648c, 270.0f - fAcos, f3, false, this.f72658n);
        canvas.restore();
        String drawText = getDrawText();
        if (TextUtils.isEmpty(drawText)) {
            return;
        }
        canvas.drawText(drawText, (getWidth() - this.f72647b.measureText(drawText)) / 2.0f, (getWidth() - (this.f72647b.descent() + this.f72647b.ascent())) / 2.0f, this.f72647b);
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        this.f72648c.set(0.0f, 0.0f, View.MeasureSpec.getSize(i3), View.MeasureSpec.getSize(i4));
        setMeasuredDimension(i3, i4);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        this.f72650f = bundle.getInt("text_color");
        this.f72649d = bundle.getFloat("text_size");
        this.f72653i = bundle.getInt("finished_stroke_color");
        this.f72654j = bundle.getInt("unfinished_stroke_color");
        m66564a();
        setMax(bundle.getInt(AppLovinMediationProvider.MAX));
        setProgress(bundle.getInt(NotificationCompat.CATEGORY_PROGRESS));
        this.f72655k = bundle.getString("prefix");
        this.f72656l = bundle.getString("suffix");
        super.onRestoreInstanceState(bundle.getParcelable("saved_instance"));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("saved_instance", super.onSaveInstanceState());
        bundle.putInt("text_color", getTextColor());
        bundle.putFloat("text_size", getTextSize());
        bundle.putInt("finished_stroke_color", getFinishedColor());
        bundle.putInt("unfinished_stroke_color", getUnfinishedColor());
        bundle.putInt(AppLovinMediationProvider.MAX, getMax());
        bundle.putInt(NotificationCompat.CATEGORY_PROGRESS, getProgress());
        bundle.putString("suffix", getSuffixText());
        bundle.putString("prefix", getPrefixText());
        return bundle;
    }

    public void setFinishedColor(int i3) {
        this.f72653i = i3;
        invalidate();
    }

    public void setMax(int i3) {
        if (i3 > 0) {
            this.f72652h = i3;
            invalidate();
        }
    }

    public void setPrefixText(String str) {
        this.f72655k = str;
        invalidate();
    }

    public void setProgress(int i3) {
        this.f72651g = i3;
        if (i3 > getMax()) {
            this.f72651g %= getMax();
        }
        invalidate();
    }

    public void setSuffixText(String str) {
        this.f72656l = str;
        invalidate();
    }

    public void setTextColor(int i3) {
        this.f72650f = i3;
        invalidate();
    }

    public void setTextSize(float f3) {
        this.f72649d = f3;
        invalidate();
    }

    public void setUnfinishedColor(int i3) {
        this.f72654j = i3;
        invalidate();
    }
}
