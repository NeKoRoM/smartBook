package com.applovin.exoplayer2.p036ui;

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
import com.applovin.impl.AbstractC4198b1;
import com.applovin.impl.AbstractC4791oc;
import com.applovin.impl.AbstractC5288xp;
import com.applovin.impl.C4124a5;
import com.applovin.impl.C5265x2;

/* JADX INFO: renamed from: com.applovin.exoplayer2.ui.g */
/* JADX INFO: loaded from: classes3.dex */
final class C4105g {

    /* JADX INFO: renamed from: A */
    private int f52742A;

    /* JADX INFO: renamed from: B */
    private int f52743B;

    /* JADX INFO: renamed from: C */
    private int f52744C;

    /* JADX INFO: renamed from: D */
    private int f52745D;

    /* JADX INFO: renamed from: E */
    private StaticLayout f52746E;

    /* JADX INFO: renamed from: F */
    private StaticLayout f52747F;

    /* JADX INFO: renamed from: G */
    private int f52748G;

    /* JADX INFO: renamed from: H */
    private int f52749H;

    /* JADX INFO: renamed from: I */
    private int f52750I;

    /* JADX INFO: renamed from: J */
    private Rect f52751J;

    /* JADX INFO: renamed from: a */
    private final float f52752a;

    /* JADX INFO: renamed from: b */
    private final float f52753b;

    /* JADX INFO: renamed from: c */
    private final float f52754c;

    /* JADX INFO: renamed from: d */
    private final float f52755d;

    /* JADX INFO: renamed from: e */
    private final float f52756e;

    /* JADX INFO: renamed from: f */
    private final TextPaint f52757f;

    /* JADX INFO: renamed from: g */
    private final Paint f52758g;

    /* JADX INFO: renamed from: h */
    private final Paint f52759h;

    /* JADX INFO: renamed from: i */
    private CharSequence f52760i;

    /* JADX INFO: renamed from: j */
    private Layout.Alignment f52761j;

    /* JADX INFO: renamed from: k */
    private Bitmap f52762k;

    /* JADX INFO: renamed from: l */
    private float f52763l;

    /* JADX INFO: renamed from: m */
    private int f52764m;

    /* JADX INFO: renamed from: n */
    private int f52765n;

    /* JADX INFO: renamed from: o */
    private float f52766o;

    /* JADX INFO: renamed from: p */
    private int f52767p;

    /* JADX INFO: renamed from: q */
    private float f52768q;

    /* JADX INFO: renamed from: r */
    private float f52769r;

    /* JADX INFO: renamed from: s */
    private int f52770s;

    /* JADX INFO: renamed from: t */
    private int f52771t;

    /* JADX INFO: renamed from: u */
    private int f52772u;

    /* JADX INFO: renamed from: v */
    private int f52773v;

    /* JADX INFO: renamed from: w */
    private int f52774w;

    /* JADX INFO: renamed from: x */
    private float f52775x;

    /* JADX INFO: renamed from: y */
    private float f52776y;

    /* JADX INFO: renamed from: z */
    private float f52777z;

    public C4105g(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f52756e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f52755d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f52752a = fRound;
        this.f52753b = fRound;
        this.f52754c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f52757f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f52758g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f52759h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005b  */
    /* JADX WARN: Code duplicated, block: B:16:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    /* JADX INFO: renamed from: a */
    private void m45692a() {
        float f3;
        int i3;
        float f4;
        Bitmap bitmap = this.f52762k;
        int i4 = this.f52744C;
        int i5 = this.f52742A;
        int i6 = this.f52745D;
        int i7 = this.f52743B;
        float f5 = i4 - i5;
        float f6 = i5 + (this.f52766o * f5);
        float f7 = i6 - i7;
        float f8 = i7 + (this.f52763l * f7);
        int iRound = Math.round(f5 * this.f52768q);
        float f9 = this.f52769r;
        int iRound2 = f9 != -3.4028235E38f ? Math.round(f7 * f9) : Math.round(iRound * (bitmap.getHeight() / bitmap.getWidth()));
        int i8 = this.f52767p;
        if (i8 != 2) {
            if (i8 == 1) {
                f3 = iRound / 2;
            }
            int iRound3 = Math.round(f6);
            i3 = this.f52765n;
            if (i3 == 2) {
                if (i3 == 1) {
                    f4 = iRound2 / 2;
                }
                int iRound4 = Math.round(f8);
                this.f52751J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f4 = iRound2;
            f8 -= f4;
            int iRound5 = Math.round(f8);
            this.f52751J = new Rect(iRound3, iRound5, iRound + iRound3, iRound2 + iRound5);
        }
        f3 = iRound;
        f6 -= f3;
        int iRound6 = Math.round(f6);
        i3 = this.f52765n;
        if (i3 == 2) {
            if (i3 == 1) {
                f4 = iRound2 / 2;
            }
            int iRound7 = Math.round(f8);
            this.f52751J = new Rect(iRound6, iRound7, iRound + iRound6, iRound2 + iRound7);
        }
        f4 = iRound2;
        f8 -= f4;
        int iRound8 = Math.round(f8);
        this.f52751J = new Rect(iRound6, iRound8, iRound + iRound6, iRound2 + iRound8);
    }

    /* JADX INFO: renamed from: a */
    private void m45693a(Canvas canvas) {
        canvas.drawBitmap(this.f52762k, (Rect) null, this.f52751J, this.f52759h);
    }

    /* JADX INFO: renamed from: a */
    private void m45694a(Canvas canvas, boolean z2) {
        if (z2) {
            m45697b(canvas);
            return;
        }
        AbstractC4198b1.m46363a(this.f52751J);
        AbstractC4198b1.m46363a(this.f52762k);
        m45693a(canvas);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m45695a(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == charSequence2 || (charSequence != null && charSequence.equals(charSequence2));
    }

    /* JADX INFO: renamed from: b */
    private void m45696b() {
        int i3;
        int i4;
        int iMax;
        int iMin;
        int iRound;
        int i5;
        CharSequence charSequence = this.f52760i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f52760i);
        int i6 = this.f52744C - this.f52742A;
        int i7 = this.f52745D - this.f52743B;
        this.f52757f.setTextSize(this.f52775x);
        int i8 = (int) ((this.f52775x * 0.125f) + 0.5f);
        int i9 = i8 * 2;
        int i10 = i6 - i9;
        float f3 = this.f52768q;
        if (f3 != -3.4028235E38f) {
            i10 = (int) (i10 * f3);
        }
        int i11 = i10;
        if (i11 <= 0) {
            AbstractC4791oc.m50452d("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f52776y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f52776y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f52774w == 1) {
            for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class)) {
                spannableStringBuilder2.removeSpan(foregroundColorSpan);
            }
        }
        if (Color.alpha(this.f52771t) > 0) {
            int i12 = this.f52774w;
            if (i12 == 0 || i12 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f52771t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f52771t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f52761j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f52757f, i11, alignment2, this.f52755d, this.f52756e, true);
        this.f52746E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.f52746E.getLineCount();
        int iMax2 = 0;
        for (int i13 = 0; i13 < lineCount; i13++) {
            iMax2 = Math.max((int) Math.ceil(this.f52746E.getLineWidth(i13)), iMax2);
        }
        if (this.f52768q == -3.4028235E38f || iMax2 >= i11) {
            i11 = iMax2;
        }
        int i14 = i11 + i9;
        float f4 = this.f52766o;
        if (f4 != -3.4028235E38f) {
            int iRound2 = Math.round(i6 * f4);
            int i15 = this.f52742A;
            int i16 = iRound2 + i15;
            int i17 = this.f52767p;
            i3 = 1;
            i4 = 2;
            if (i17 == 1) {
                i16 = ((i16 * 2) - i14) / 2;
            } else if (i17 == 2) {
                i16 -= i14;
            }
            iMax = Math.max(i16, i15);
            iMin = Math.min(i14 + iMax, this.f52744C);
        } else {
            i3 = 1;
            i4 = 2;
            iMax = ((i6 - i14) / 2) + this.f52742A;
            iMin = iMax + i14;
        }
        int i18 = iMin - iMax;
        if (i18 <= 0) {
            AbstractC4791oc.m50452d("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f5 = this.f52763l;
        if (f5 != -3.4028235E38f) {
            if (this.f52764m == 0) {
                iRound = Math.round(i7 * f5) + this.f52743B;
                int i19 = this.f52765n;
                if (i19 == i4) {
                    iRound -= height;
                } else if (i19 == i3) {
                    iRound = ((iRound * 2) - height) / i4;
                }
            } else {
                int lineBottom = this.f52746E.getLineBottom(0) - this.f52746E.getLineTop(0);
                float f6 = this.f52763l;
                if (f6 >= 0.0f) {
                    iRound = Math.round(f6 * lineBottom) + this.f52743B;
                } else {
                    iRound = Math.round((f6 + 1.0f) * lineBottom) + this.f52745D;
                    iRound -= height;
                }
            }
            int i20 = iRound + height;
            int i21 = this.f52745D;
            if (i20 <= i21) {
                int i22 = this.f52743B;
                if (iRound < i22) {
                    i5 = i22;
                }
                this.f52746E = new StaticLayout(spannableStringBuilder, this.f52757f, i18, alignment2, this.f52755d, this.f52756e, true);
                this.f52747F = new StaticLayout(spannableStringBuilder2, this.f52757f, i18, alignment2, this.f52755d, this.f52756e, true);
                this.f52748G = iMax;
                this.f52749H = i5;
                this.f52750I = i8;
            }
            iRound = i21 - height;
        } else {
            iRound = (this.f52745D - height) - ((int) (i7 * this.f52777z));
        }
        i5 = iRound;
        this.f52746E = new StaticLayout(spannableStringBuilder, this.f52757f, i18, alignment2, this.f52755d, this.f52756e, true);
        this.f52747F = new StaticLayout(spannableStringBuilder2, this.f52757f, i18, alignment2, this.f52755d, this.f52756e, true);
        this.f52748G = iMax;
        this.f52749H = i5;
        this.f52750I = i8;
    }

    /* JADX INFO: renamed from: b */
    private void m45697b(Canvas canvas) {
        StaticLayout staticLayout = this.f52746E;
        StaticLayout staticLayout2 = this.f52747F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f52748G, this.f52749H);
        if (Color.alpha(this.f52772u) > 0) {
            this.f52758g.setColor(this.f52772u);
            canvas.drawRect(-this.f52750I, 0.0f, staticLayout.getWidth() + this.f52750I, staticLayout.getHeight(), this.f52758g);
        }
        int i3 = this.f52774w;
        if (i3 == 1) {
            this.f52757f.setStrokeJoin(Paint.Join.ROUND);
            this.f52757f.setStrokeWidth(this.f52752a);
            this.f52757f.setColor(this.f52773v);
            this.f52757f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas);
        } else if (i3 == 2) {
            TextPaint textPaint = this.f52757f;
            float f3 = this.f52753b;
            float f4 = this.f52754c;
            textPaint.setShadowLayer(f3, f4, f4, this.f52773v);
        } else if (i3 == 3 || i3 == 4) {
            boolean z2 = i3 == 3;
            int i4 = z2 ? -1 : this.f52773v;
            int i5 = z2 ? this.f52773v : -1;
            float f5 = this.f52753b / 2.0f;
            this.f52757f.setColor(this.f52770s);
            this.f52757f.setStyle(Paint.Style.FILL);
            float f6 = -f5;
            this.f52757f.setShadowLayer(this.f52753b, f6, f6, i4);
            staticLayout2.draw(canvas);
            this.f52757f.setShadowLayer(this.f52753b, f5, f5, i5);
        }
        this.f52757f.setColor(this.f52770s);
        this.f52757f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas);
        this.f52757f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: a */
    public void m45698a(C4124a5 c4124a5, C5265x2 c5265x2, float f3, float f4, float f5, Canvas canvas, int i3, int i4, int i5, int i6) {
        int i7;
        boolean z2 = c4124a5.f52829d == null;
        if (!z2) {
            i7 = -16777216;
        } else if (TextUtils.isEmpty(c4124a5.f52826a)) {
            return;
        } else {
            i7 = c4124a5.f52837m ? c4124a5.f52838n : c5265x2.f60207c;
        }
        if (m45695a(this.f52760i, c4124a5.f52826a) && AbstractC5288xp.m53949a(this.f52761j, c4124a5.f52827b) && this.f52762k == c4124a5.f52829d && this.f52763l == c4124a5.f52830f && this.f52764m == c4124a5.f52831g && AbstractC5288xp.m53949a(Integer.valueOf(this.f52765n), Integer.valueOf(c4124a5.f52832h)) && this.f52766o == c4124a5.f52833i && AbstractC5288xp.m53949a(Integer.valueOf(this.f52767p), Integer.valueOf(c4124a5.f52834j)) && this.f52768q == c4124a5.f52835k && this.f52769r == c4124a5.f52836l && this.f52770s == c5265x2.f60205a && this.f52771t == c5265x2.f60206b && this.f52772u == i7 && this.f52774w == c5265x2.f60208d && this.f52773v == c5265x2.f60209e && AbstractC5288xp.m53949a(this.f52757f.getTypeface(), c5265x2.f60210f) && this.f52775x == f3 && this.f52776y == f4 && this.f52777z == f5 && this.f52742A == i3 && this.f52743B == i4 && this.f52744C == i5 && this.f52745D == i6) {
            m45694a(canvas, z2);
            return;
        }
        this.f52760i = c4124a5.f52826a;
        this.f52761j = c4124a5.f52827b;
        this.f52762k = c4124a5.f52829d;
        this.f52763l = c4124a5.f52830f;
        this.f52764m = c4124a5.f52831g;
        this.f52765n = c4124a5.f52832h;
        this.f52766o = c4124a5.f52833i;
        this.f52767p = c4124a5.f52834j;
        this.f52768q = c4124a5.f52835k;
        this.f52769r = c4124a5.f52836l;
        this.f52770s = c5265x2.f60205a;
        this.f52771t = c5265x2.f60206b;
        this.f52772u = i7;
        this.f52774w = c5265x2.f60208d;
        this.f52773v = c5265x2.f60209e;
        this.f52757f.setTypeface(c5265x2.f60210f);
        this.f52775x = f3;
        this.f52776y = f4;
        this.f52777z = f5;
        this.f52742A = i3;
        this.f52743B = i4;
        this.f52744C = i5;
        this.f52745D = i6;
        if (z2) {
            AbstractC4198b1.m46363a(this.f52760i);
            m45696b();
        } else {
            AbstractC4198b1.m46363a(this.f52762k);
            m45692a();
        }
        m45694a(canvas, z2);
    }
}
