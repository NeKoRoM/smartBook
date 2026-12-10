package com.google.android.exoplayer2.p198ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
final class SubtitlePainter {

    /* JADX INFO: renamed from: A */
    private int f79870A;

    /* JADX INFO: renamed from: B */
    private int f79871B;

    /* JADX INFO: renamed from: C */
    private int f79872C;

    /* JADX INFO: renamed from: D */
    private int f79873D;

    /* JADX INFO: renamed from: E */
    private StaticLayout f79874E;

    /* JADX INFO: renamed from: F */
    private StaticLayout f79875F;

    /* JADX INFO: renamed from: G */
    private int f79876G;

    /* JADX INFO: renamed from: H */
    private int f79877H;

    /* JADX INFO: renamed from: I */
    private int f79878I;

    /* JADX INFO: renamed from: J */
    private Rect f79879J;

    /* JADX INFO: renamed from: a */
    private final float f79880a;

    /* JADX INFO: renamed from: b */
    private final float f79881b;

    /* JADX INFO: renamed from: c */
    private final float f79882c;

    /* JADX INFO: renamed from: d */
    private final float f79883d;

    /* JADX INFO: renamed from: e */
    private final float f79884e;

    /* JADX INFO: renamed from: f */
    private final TextPaint f79885f;

    /* JADX INFO: renamed from: g */
    private final Paint f79886g;

    /* JADX INFO: renamed from: h */
    private final Paint f79887h;

    /* JADX INFO: renamed from: i */
    private CharSequence f79888i;

    /* JADX INFO: renamed from: j */
    private Layout.Alignment f79889j;

    /* JADX INFO: renamed from: k */
    private Bitmap f79890k;

    /* JADX INFO: renamed from: l */
    private float f79891l;

    /* JADX INFO: renamed from: m */
    private int f79892m;

    /* JADX INFO: renamed from: n */
    private int f79893n;

    /* JADX INFO: renamed from: o */
    private float f79894o;

    /* JADX INFO: renamed from: p */
    private int f79895p;

    /* JADX INFO: renamed from: q */
    private float f79896q;

    /* JADX INFO: renamed from: r */
    private float f79897r;

    /* JADX INFO: renamed from: s */
    private int f79898s;

    /* JADX INFO: renamed from: t */
    private int f79899t;

    /* JADX INFO: renamed from: u */
    private int f79900u;

    /* JADX INFO: renamed from: v */
    private int f79901v;

    /* JADX INFO: renamed from: w */
    private int f79902w;

    /* JADX INFO: renamed from: x */
    private float f79903x;

    /* JADX INFO: renamed from: y */
    private float f79904y;

    /* JADX INFO: renamed from: z */
    private float f79905z;

    public SubtitlePainter(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f79884e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f79883d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f79880a = fRound;
        this.f79881b = fRound;
        this.f79882c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f79885f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f79886g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f79887h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m73165a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    /* JADX INFO: renamed from: c */
    private void m73166c(Canvas canvas) {
        canvas.drawBitmap(this.f79890k, (Rect) null, this.f79879J, this.f79887h);
    }

    /* JADX INFO: renamed from: d */
    private void m73167d(Canvas canvas, boolean z2) {
        if (z2) {
            m73168e(canvas);
            return;
        }
        Assertions.m73586e(this.f79879J);
        Assertions.m73586e(this.f79890k);
        m73166c(canvas);
    }

    /* JADX INFO: renamed from: e */
    private void m73168e(Canvas canvas) {
        StaticLayout staticLayout = this.f79874E;
        StaticLayout staticLayout2 = this.f79875F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f79876G, this.f79877H);
        if (Color.alpha(this.f79900u) > 0) {
            this.f79886g.setColor(this.f79900u);
            canvas.drawRect(-this.f79878I, 0.0f, staticLayout.getWidth() + this.f79878I, staticLayout.getHeight(), this.f79886g);
        }
        int i3 = this.f79902w;
        if (i3 == 1) {
            this.f79885f.setStrokeJoin(Paint.Join.ROUND);
            this.f79885f.setStrokeWidth(this.f79880a);
            this.f79885f.setColor(this.f79901v);
            this.f79885f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas);
        } else if (i3 == 2) {
            TextPaint textPaint = this.f79885f;
            float f3 = this.f79881b;
            float f4 = this.f79882c;
            textPaint.setShadowLayer(f3, f4, f4, this.f79901v);
        } else if (i3 == 3 || i3 == 4) {
            boolean z2 = i3 == 3;
            int i4 = z2 ? -1 : this.f79901v;
            int i5 = z2 ? this.f79901v : -1;
            float f5 = this.f79881b / 2.0f;
            this.f79885f.setColor(this.f79898s);
            this.f79885f.setStyle(Paint.Style.FILL);
            float f6 = -f5;
            this.f79885f.setShadowLayer(this.f79881b, f6, f6, i4);
            staticLayout2.draw(canvas);
            this.f79885f.setShadowLayer(this.f79881b, f5, f5, i5);
        }
        this.f79885f.setColor(this.f79898s);
        this.f79885f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f79885f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005b  */
    /* JADX WARN: Code duplicated, block: B:16:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    /* JADX INFO: renamed from: f */
    private void m73169f() {
        float f3;
        int i3;
        float f4;
        Bitmap bitmap = this.f79890k;
        int i4 = this.f79872C;
        int i5 = this.f79870A;
        int i6 = this.f79873D;
        int i7 = this.f79871B;
        float f5 = i4 - i5;
        float f6 = i5 + (this.f79894o * f5);
        float f7 = i6 - i7;
        float f8 = i7 + (this.f79891l * f7);
        int iRound = Math.round(f5 * this.f79896q);
        float f9 = this.f79897r;
        int iRound2 = f9 != -3.4028235E38f ? Math.round(f7 * f9) : Math.round(iRound * (bitmap.getHeight() / bitmap.getWidth()));
        int i8 = this.f79895p;
        if (i8 != 2) {
            if (i8 == 1) {
                f3 = iRound / 2;
            }
            int iRound3 = Math.round(f6);
            i3 = this.f79893n;
            if (i3 == 2) {
                if (i3 == 1) {
                    f4 = iRound2 / 2;
                }
                int iRound4 = Math.round(f8);
                this.f79879J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f4 = iRound2;
            f8 -= f4;
            int iRound5 = Math.round(f8);
            this.f79879J = new Rect(iRound3, iRound5, iRound + iRound3, iRound2 + iRound5);
        }
        f3 = iRound;
        f6 -= f3;
        int iRound6 = Math.round(f6);
        i3 = this.f79893n;
        if (i3 == 2) {
            if (i3 == 1) {
                f4 = iRound2 / 2;
            }
            int iRound7 = Math.round(f8);
            this.f79879J = new Rect(iRound6, iRound7, iRound + iRound6, iRound2 + iRound7);
        }
        f4 = iRound2;
        f8 -= f4;
        int iRound8 = Math.round(f8);
        this.f79879J = new Rect(iRound6, iRound8, iRound + iRound6, iRound2 + iRound8);
    }

    /* JADX INFO: renamed from: g */
    private void m73170g() {
        int i3;
        int i4;
        int iMax;
        int iMin;
        int iRound;
        int i5;
        CharSequence charSequence = this.f79888i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f79888i);
        int i6 = this.f79872C - this.f79870A;
        int i7 = this.f79873D - this.f79871B;
        this.f79885f.setTextSize(this.f79903x);
        int i8 = (int) ((this.f79903x * 0.125f) + 0.5f);
        int i9 = i8 * 2;
        int i10 = i6 - i9;
        float f3 = this.f79896q;
        if (f3 != -3.4028235E38f) {
            i10 = (int) (i10 * f3);
        }
        int i11 = i10;
        if (i11 <= 0) {
            Log.m73742i("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f79904y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f79904y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f79902w == 1) {
            for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class)) {
                spannableStringBuilder2.removeSpan(foregroundColorSpan);
            }
        }
        if (Color.alpha(this.f79899t) > 0) {
            int i12 = this.f79902w;
            if (i12 == 0 || i12 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f79899t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f79899t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f79889j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f79885f, i11, alignment2, this.f79883d, this.f79884e, true);
        this.f79874E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.f79874E.getLineCount();
        int iMax2 = 0;
        for (int i13 = 0; i13 < lineCount; i13++) {
            iMax2 = Math.max((int) Math.ceil(this.f79874E.getLineWidth(i13)), iMax2);
        }
        if (this.f79896q == -3.4028235E38f || iMax2 >= i11) {
            i11 = iMax2;
        }
        int i14 = i11 + i9;
        float f4 = this.f79894o;
        if (f4 != -3.4028235E38f) {
            int iRound2 = Math.round(i6 * f4);
            int i15 = this.f79870A;
            int i16 = iRound2 + i15;
            int i17 = this.f79895p;
            i3 = 1;
            if (i17 != 1) {
                i4 = 2;
                if (i17 == 2) {
                    i16 -= i14;
                }
            } else {
                i4 = 2;
                i16 = ((i16 * 2) - i14) / 2;
            }
            iMax = Math.max(i16, i15);
            iMin = Math.min(i14 + iMax, this.f79872C);
        } else {
            i3 = 1;
            i4 = 2;
            iMax = ((i6 - i14) / 2) + this.f79870A;
            iMin = iMax + i14;
        }
        int i18 = iMin - iMax;
        if (i18 <= 0) {
            Log.m73742i("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f5 = this.f79891l;
        if (f5 != -3.4028235E38f) {
            if (this.f79892m == 0) {
                iRound = Math.round(i7 * f5) + this.f79871B;
                int i19 = this.f79893n;
                if (i19 == i4) {
                    iRound -= height;
                } else if (i19 == i3) {
                    iRound = ((iRound * 2) - height) / i4;
                }
            } else {
                int lineBottom = this.f79874E.getLineBottom(0) - this.f79874E.getLineTop(0);
                float f6 = this.f79891l;
                if (f6 >= 0.0f) {
                    iRound = Math.round(f6 * lineBottom) + this.f79871B;
                } else {
                    iRound = Math.round((f6 + 1.0f) * lineBottom) + this.f79873D;
                    iRound -= height;
                }
            }
            int i20 = iRound + height;
            int i21 = this.f79873D;
            if (i20 <= i21) {
                int i22 = this.f79871B;
                if (iRound < i22) {
                    i5 = i22;
                }
                this.f79874E = new StaticLayout(spannableStringBuilder, this.f79885f, i18, alignment2, this.f79883d, this.f79884e, true);
                this.f79875F = new StaticLayout(spannableStringBuilder2, this.f79885f, i18, alignment2, this.f79883d, this.f79884e, true);
                this.f79876G = iMax;
                this.f79877H = i5;
                this.f79878I = i8;
            }
            iRound = i21 - height;
        } else {
            iRound = (this.f79873D - height) - ((int) (i7 * this.f79905z));
        }
        i5 = iRound;
        this.f79874E = new StaticLayout(spannableStringBuilder, this.f79885f, i18, alignment2, this.f79883d, this.f79884e, true);
        this.f79875F = new StaticLayout(spannableStringBuilder2, this.f79885f, i18, alignment2, this.f79883d, this.f79884e, true);
        this.f79876G = iMax;
        this.f79877H = i5;
        this.f79878I = i8;
    }

    /* JADX INFO: renamed from: b */
    public void m73171b(Cue cue, CaptionStyleCompat captionStyleCompat, float f3, float f4, float f5, Canvas canvas, int i3, int i4, int i5, int i6) {
        int i7;
        boolean z2 = cue.f78770f == null;
        if (!z2) {
            i7 = -16777216;
        } else if (TextUtils.isEmpty(cue.f78767b)) {
            return;
        } else {
            i7 = cue.f78778n ? cue.f78779o : captionStyleCompat.f79509c;
        }
        if (m73165a(this.f79888i, cue.f78767b) && Util.m74015c(this.f79889j, cue.f78768c) && this.f79890k == cue.f78770f && this.f79891l == cue.f78771g && this.f79892m == cue.f78772h && Util.m74015c(Integer.valueOf(this.f79893n), Integer.valueOf(cue.f78773i)) && this.f79894o == cue.f78774j && Util.m74015c(Integer.valueOf(this.f79895p), Integer.valueOf(cue.f78775k)) && this.f79896q == cue.f78776l && this.f79897r == cue.f78777m && this.f79898s == captionStyleCompat.f79507a && this.f79899t == captionStyleCompat.f79508b && this.f79900u == i7 && this.f79902w == captionStyleCompat.f79510d && this.f79901v == captionStyleCompat.f79511e && Util.m74015c(this.f79885f.getTypeface(), captionStyleCompat.f79512f) && this.f79903x == f3 && this.f79904y == f4 && this.f79905z == f5 && this.f79870A == i3 && this.f79871B == i4 && this.f79872C == i5 && this.f79873D == i6) {
            m73167d(canvas, z2);
            return;
        }
        this.f79888i = cue.f78767b;
        this.f79889j = cue.f78768c;
        this.f79890k = cue.f78770f;
        this.f79891l = cue.f78771g;
        this.f79892m = cue.f78772h;
        this.f79893n = cue.f78773i;
        this.f79894o = cue.f78774j;
        this.f79895p = cue.f78775k;
        this.f79896q = cue.f78776l;
        this.f79897r = cue.f78777m;
        this.f79898s = captionStyleCompat.f79507a;
        this.f79899t = captionStyleCompat.f79508b;
        this.f79900u = i7;
        this.f79902w = captionStyleCompat.f79510d;
        this.f79901v = captionStyleCompat.f79511e;
        this.f79885f.setTypeface(captionStyleCompat.f79512f);
        this.f79903x = f3;
        this.f79904y = f4;
        this.f79905z = f5;
        this.f79870A = i3;
        this.f79871B = i4;
        this.f79872C = i5;
        this.f79873D = i6;
        if (z2) {
            Assertions.m73586e(this.f79888i);
            m73170g();
        } else {
            Assertions.m73586e(this.f79890k);
            m73169f();
        }
        m73167d(canvas, z2);
    }
}
