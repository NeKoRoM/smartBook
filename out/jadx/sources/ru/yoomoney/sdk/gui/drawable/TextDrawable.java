package ru.yoomoney.sdk.gui.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, m150671d2 = {"Lru/yoomoney/sdk/gui/drawable/TextDrawable;", "Landroid/graphics/drawable/ShapeDrawable;", "", "value", "", "size", "", "valueColor", "Landroid/graphics/Typeface;", "typeFace", "<init>", "(Ljava/lang/CharSequence;FLjava/lang/Integer;Landroid/graphics/Typeface;)V", "Landroid/graphics/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "getIntrinsicWidth", "()I", "getIntrinsicHeight", "a", "Ljava/lang/CharSequence;", "getValue", "()Ljava/lang/CharSequence;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "getSize", "()F", "c", "Ljava/lang/Integer;", "getValueColor", "()Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/graphics/Typeface;", "getTypeFace", "()Landroid/graphics/Typeface;", "Landroid/text/TextPaint;", "e", "Landroid/text/TextPaint;", "textPaint", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TextDrawable extends ShapeDrawable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CharSequence value;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float size;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Integer valueColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Typeface typeFace;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final TextPaint textPaint;

    public TextDrawable(CharSequence charSequence, float f3, Integer num, Typeface typeface) {
        this.value = charSequence;
        this.size = f3;
        this.valueColor = num;
        this.typeFace = typeface;
        TextPaint textPaint = new TextPaint();
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setAntiAlias(true);
        textPaint.setColor(num != null ? num.intValue() : -16777216);
        textPaint.setTextSize(f3);
        textPaint.setTypeface(typeface);
        this.textPaint = textPaint;
        getPaint().setColor(0);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        super.draw(canvas);
        CharSequence charSequence = this.value;
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getBounds().left, getBounds().top);
        float fWidth = getBounds().width();
        float fHeight = (getBounds().height() / 2.0f) - ((this.textPaint.descent() + this.textPaint.ascent()) / 2.0f);
        CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.value, this.textPaint, fWidth, TextUtils.TruncateAt.END);
        canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), fWidth / 2.0f, fHeight, this.textPaint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return -1;
    }

    @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return -1;
    }
}
