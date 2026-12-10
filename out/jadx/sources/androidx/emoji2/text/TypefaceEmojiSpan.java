package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes12.dex */
@RequiresApi
@RestrictTo
public final class TypefaceEmojiSpan extends EmojiSpan {

    /* JADX INFO: renamed from: i */
    private static Paint f37420i;

    /* JADX INFO: renamed from: h */
    private TextPaint f37421h;

    public TypefaceEmojiSpan(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        super(typefaceEmojiRasterizer);
    }

    /* JADX INFO: renamed from: c */
    private TextPaint m30543c(CharSequence charSequence, int i3, int i4, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i3, i4, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f37421h;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f37421h = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static Paint m30544e() {
        if (f37420i == null) {
            TextPaint textPaint = new TextPaint();
            f37420i = textPaint;
            textPaint.setColor(EmojiCompat.m30416c().m30424e());
            f37420i.setStyle(Paint.Style.FILL);
        }
        return f37420i;
    }

    /* JADX INFO: renamed from: d */
    void m30545d(Canvas canvas, TextPaint textPaint, float f3, float f4, float f5, float f6) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f3, f5, f4, f6, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f3, int i5, int i6, int i7, Paint paint) {
        Paint paint2 = paint;
        TextPaint textPaintM30543c = m30543c(charSequence, i3, i4, paint2);
        if (textPaintM30543c != null && textPaintM30543c.bgColor != 0) {
            m30545d(canvas, textPaintM30543c, f3, f3 + m30486b(), i5, i7);
        }
        if (EmojiCompat.m30416c().m30427l()) {
            canvas.drawRect(f3, i5, f3 + m30486b(), i7, m30544e());
        }
        TypefaceEmojiRasterizer typefaceEmojiRasterizerM30485a = m30485a();
        float f4 = i6;
        if (textPaintM30543c != null) {
            paint2 = textPaintM30543c;
        }
        typefaceEmojiRasterizerM30485a.m30531a(canvas, f3, f4, paint2);
    }
}
