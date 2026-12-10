package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
public abstract class EmojiSpan extends ReplacementSpan {

    /* JADX INFO: renamed from: c */
    private final TypefaceEmojiRasterizer f37380c;

    /* JADX INFO: renamed from: b */
    private final Paint.FontMetricsInt f37379b = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: d */
    private short f37381d = -1;

    /* JADX INFO: renamed from: f */
    private short f37382f = -1;

    /* JADX INFO: renamed from: g */
    private float f37383g = 1.0f;

    EmojiSpan(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        Preconditions.m27671i(typefaceEmojiRasterizer, "rasterizer cannot be null");
        this.f37380c = typefaceEmojiRasterizer;
    }

    /* JADX INFO: renamed from: a */
    public final TypefaceEmojiRasterizer m30485a() {
        return this.f37380c;
    }

    /* JADX INFO: renamed from: b */
    final int m30486b() {
        return this.f37381d;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f37379b);
        Paint.FontMetricsInt fontMetricsInt2 = this.f37379b;
        this.f37383g = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f37380c.m30535e();
        this.f37382f = (short) (this.f37380c.m30535e() * this.f37383g);
        short sM30538i = (short) (this.f37380c.m30538i() * this.f37383g);
        this.f37381d = sM30538i;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f37379b;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sM30538i;
    }
}
