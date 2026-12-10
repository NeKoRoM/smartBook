package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.core.util.Preconditions;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
final class StaticLayoutBuilderCompat {

    /* JADX INFO: renamed from: o */
    static final int f83742o;

    /* JADX INFO: renamed from: p */
    private static boolean f83743p;

    /* JADX INFO: renamed from: q */
    private static Constructor f83744q;

    /* JADX INFO: renamed from: r */
    private static Object f83745r;

    /* JADX INFO: renamed from: a */
    private CharSequence f83746a;

    /* JADX INFO: renamed from: b */
    private final TextPaint f83747b;

    /* JADX INFO: renamed from: c */
    private final int f83748c;

    /* JADX INFO: renamed from: e */
    private int f83750e;

    /* JADX INFO: renamed from: l */
    private boolean f83757l;

    /* JADX INFO: renamed from: n */
    private StaticLayoutBuilderConfigurer f83759n;

    /* JADX INFO: renamed from: d */
    private int f83749d = 0;

    /* JADX INFO: renamed from: f */
    private Layout.Alignment f83751f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g */
    private int f83752g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h */
    private float f83753h = 0.0f;

    /* JADX INFO: renamed from: i */
    private float f83754i = 1.0f;

    /* JADX INFO: renamed from: j */
    private int f83755j = f83742o;

    /* JADX INFO: renamed from: k */
    private boolean f83756k = true;

    /* JADX INFO: renamed from: m */
    private TextUtils.TruncateAt f83758m = null;

    /* JADX INFO: loaded from: classes14.dex */
    static class StaticLayoutBuilderCompatException extends Exception {
        StaticLayoutBuilderCompatException(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    static {
        f83742o = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    private StaticLayoutBuilderCompat(CharSequence charSequence, TextPaint textPaint, int i3) {
        this.f83746a = charSequence;
        this.f83747b = textPaint;
        this.f83748c = i3;
        this.f83750e = charSequence.length();
    }

    /* JADX INFO: renamed from: b */
    private void m76983b() throws StaticLayoutBuilderCompatException {
        if (f83743p) {
            return;
        }
        try {
            f83745r = this.f83757l && Build.VERSION.SDK_INT >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Constructor declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            f83744q = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f83743p = true;
        } catch (Exception e3) {
            throw new StaticLayoutBuilderCompatException(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static StaticLayoutBuilderCompat m76984c(CharSequence charSequence, TextPaint textPaint, int i3) {
        return new StaticLayoutBuilderCompat(charSequence, textPaint, i3);
    }

    /* JADX INFO: renamed from: a */
    public StaticLayout m76985a() throws StaticLayoutBuilderCompatException {
        if (this.f83746a == null) {
            this.f83746a = "";
        }
        int iMax = Math.max(0, this.f83748c);
        CharSequence charSequenceEllipsize = this.f83746a;
        if (this.f83752g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f83747b, iMax, this.f83758m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f83750e);
        this.f83750e = iMin;
        if (Build.VERSION.SDK_INT < 23) {
            m76983b();
            try {
                return (StaticLayout) ((Constructor) Preconditions.m27670h(f83744q)).newInstance(charSequenceEllipsize, Integer.valueOf(this.f83749d), Integer.valueOf(this.f83750e), this.f83747b, Integer.valueOf(iMax), this.f83751f, Preconditions.m27670h(f83745r), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f83756k), null, Integer.valueOf(iMax), Integer.valueOf(this.f83752g));
            } catch (Exception e3) {
                throw new StaticLayoutBuilderCompatException(e3);
            }
        }
        if (this.f83757l && this.f83752g == 1) {
            this.f83751f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f83749d, iMin, this.f83747b, iMax);
        builderObtain.setAlignment(this.f83751f);
        builderObtain.setIncludePad(this.f83756k);
        builderObtain.setTextDirection(this.f83757l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f83758m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f83752g);
        float f3 = this.f83753h;
        if (f3 != 0.0f || this.f83754i != 1.0f) {
            builderObtain.setLineSpacing(f3, this.f83754i);
        }
        if (this.f83752g > 1) {
            builderObtain.setHyphenationFrequency(this.f83755j);
        }
        StaticLayoutBuilderConfigurer staticLayoutBuilderConfigurer = this.f83759n;
        if (staticLayoutBuilderConfigurer != null) {
            staticLayoutBuilderConfigurer.m76994a(builderObtain);
        }
        return builderObtain.build();
    }

    /* JADX INFO: renamed from: d */
    public StaticLayoutBuilderCompat m76986d(Layout.Alignment alignment) {
        this.f83751f = alignment;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public StaticLayoutBuilderCompat m76987e(TextUtils.TruncateAt truncateAt) {
        this.f83758m = truncateAt;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public StaticLayoutBuilderCompat m76988f(int i3) {
        this.f83755j = i3;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public StaticLayoutBuilderCompat m76989g(boolean z2) {
        this.f83756k = z2;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public StaticLayoutBuilderCompat m76990h(boolean z2) {
        this.f83757l = z2;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public StaticLayoutBuilderCompat m76991i(float f3, float f4) {
        this.f83753h = f3;
        this.f83754i = f4;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public StaticLayoutBuilderCompat m76992j(int i3) {
        this.f83752g = i3;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public StaticLayoutBuilderCompat m76993k(StaticLayoutBuilderConfigurer staticLayoutBuilderConfigurer) {
        this.f83759n = staticLayoutBuilderConfigurer;
        return this;
    }
}
