package androidx.core.text;

import android.os.Build;
import android.os.Trace;
import android.text.Layout;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes3.dex */
public class PrecomputedTextCompat implements Spannable {

    /* JADX INFO: renamed from: g */
    private static final Object f35791g = new Object();

    /* JADX INFO: renamed from: b */
    private final Spannable f35792b;

    /* JADX INFO: renamed from: c */
    private final Params f35793c;

    /* JADX INFO: renamed from: d */
    private final int[] f35794d;

    /* JADX INFO: renamed from: f */
    private final PrecomputedText f35795f;

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    static class Api28Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Spannable m27588a(PrecomputedText precomputedText) {
            return precomputedText;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Params {

        /* JADX INFO: renamed from: a */
        private final TextPaint f35796a;

        /* JADX INFO: renamed from: b */
        private final TextDirectionHeuristic f35797b;

        /* JADX INFO: renamed from: c */
        private final int f35798c;

        /* JADX INFO: renamed from: d */
        private final int f35799d;

        /* JADX INFO: renamed from: e */
        final PrecomputedText.Params f35800e;

        /* JADX INFO: loaded from: classes14.dex */
        public static class Builder {

            /* JADX INFO: renamed from: a */
            private final TextPaint f35801a;

            /* JADX INFO: renamed from: b */
            private TextDirectionHeuristic f35802b;

            /* JADX INFO: renamed from: c */
            private int f35803c;

            /* JADX INFO: renamed from: d */
            private int f35804d;

            public Builder(TextPaint textPaint) {
                this.f35801a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f35803c = 1;
                    this.f35804d = 1;
                } else {
                    this.f35804d = 0;
                    this.f35803c = 0;
                }
                this.f35802b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            }

            /* JADX INFO: renamed from: a */
            public Params m27594a() {
                return new Params(this.f35801a, this.f35802b, this.f35803c, this.f35804d);
            }

            /* JADX INFO: renamed from: b */
            public Builder m27595b(int i3) {
                this.f35803c = i3;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public Builder m27596c(int i3) {
                this.f35804d = i3;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public Builder m27597d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f35802b = textDirectionHeuristic;
                return this;
            }
        }

        public Params(PrecomputedText.Params params) {
            this.f35796a = params.getTextPaint();
            this.f35797b = params.getTextDirection();
            this.f35798c = params.getBreakStrategy();
            this.f35799d = params.getHyphenationFrequency();
            this.f35800e = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        Params(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i3, int i4) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f35800e = AbstractC2016h.m27613a(textPaint).setBreakStrategy(i3).setHyphenationFrequency(i4).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f35800e = null;
            }
            this.f35796a = textPaint;
            this.f35797b = textDirectionHeuristic;
            this.f35798c = i3;
            this.f35799d = i4;
        }

        /* JADX INFO: renamed from: a */
        public boolean m27589a(Params params) {
            int i3 = Build.VERSION.SDK_INT;
            if ((i3 >= 23 && (this.f35798c != params.m27590b() || this.f35799d != params.m27591c())) || this.f35796a.getTextSize() != params.m27593e().getTextSize() || this.f35796a.getTextScaleX() != params.m27593e().getTextScaleX() || this.f35796a.getTextSkewX() != params.m27593e().getTextSkewX() || this.f35796a.getLetterSpacing() != params.m27593e().getLetterSpacing() || !TextUtils.equals(this.f35796a.getFontFeatureSettings(), params.m27593e().getFontFeatureSettings()) || this.f35796a.getFlags() != params.m27593e().getFlags()) {
                return false;
            }
            if (i3 >= 24) {
                if (!this.f35796a.getTextLocales().equals(params.m27593e().getTextLocales())) {
                    return false;
                }
            } else if (!this.f35796a.getTextLocale().equals(params.m27593e().getTextLocale())) {
                return false;
            }
            if (this.f35796a.getTypeface() == null) {
                return params.m27593e().getTypeface() == null;
            }
            return this.f35796a.getTypeface().equals(params.m27593e().getTypeface());
        }

        /* JADX INFO: renamed from: b */
        public int m27590b() {
            return this.f35798c;
        }

        /* JADX INFO: renamed from: c */
        public int m27591c() {
            return this.f35799d;
        }

        /* JADX INFO: renamed from: d */
        public TextDirectionHeuristic m27592d() {
            return this.f35797b;
        }

        /* JADX INFO: renamed from: e */
        public TextPaint m27593e() {
            return this.f35796a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return m27589a(params) && this.f35797b == params.m27592d();
        }

        public int hashCode() {
            return Build.VERSION.SDK_INT >= 24 ? ObjectsCompat.m27655b(Float.valueOf(this.f35796a.getTextSize()), Float.valueOf(this.f35796a.getTextScaleX()), Float.valueOf(this.f35796a.getTextSkewX()), Float.valueOf(this.f35796a.getLetterSpacing()), Integer.valueOf(this.f35796a.getFlags()), this.f35796a.getTextLocales(), this.f35796a.getTypeface(), Boolean.valueOf(this.f35796a.isElegantTextHeight()), this.f35797b, Integer.valueOf(this.f35798c), Integer.valueOf(this.f35799d)) : ObjectsCompat.m27655b(Float.valueOf(this.f35796a.getTextSize()), Float.valueOf(this.f35796a.getTextScaleX()), Float.valueOf(this.f35796a.getTextSkewX()), Float.valueOf(this.f35796a.getLetterSpacing()), Integer.valueOf(this.f35796a.getFlags()), this.f35796a.getTextLocale(), this.f35796a.getTypeface(), Boolean.valueOf(this.f35796a.isElegantTextHeight()), this.f35797b, Integer.valueOf(this.f35798c), Integer.valueOf(this.f35799d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f35796a.getTextSize());
            sb.append(", textScaleX=" + this.f35796a.getTextScaleX());
            sb.append(", textSkewX=" + this.f35796a.getTextSkewX());
            int i3 = Build.VERSION.SDK_INT;
            sb.append(", letterSpacing=" + this.f35796a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f35796a.isElegantTextHeight());
            if (i3 >= 24) {
                sb.append(", textLocale=" + this.f35796a.getTextLocales());
            } else {
                sb.append(", textLocale=" + this.f35796a.getTextLocale());
            }
            sb.append(", typeface=" + this.f35796a.getTypeface());
            if (i3 >= 26) {
                sb.append(", variationSettings=" + this.f35796a.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f35797b);
            sb.append(", breakStrategy=" + this.f35798c);
            sb.append(", hyphenationFrequency=" + this.f35799d);
            sb.append("}");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class PrecomputedTextFutureTask extends FutureTask<PrecomputedTextCompat> {

        /* JADX INFO: loaded from: classes3.dex */
        private static class PrecomputedTextCallback implements Callable<PrecomputedTextCompat> {

            /* JADX INFO: renamed from: b */
            private Params f35805b;

            /* JADX INFO: renamed from: c */
            private CharSequence f35806c;

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public PrecomputedTextCompat call() {
                return PrecomputedTextCompat.m27585a(this.f35806c, this.f35805b);
            }
        }
    }

    private PrecomputedTextCompat(PrecomputedText precomputedText, Params params) {
        this.f35792b = Api28Impl.m27588a(precomputedText);
        this.f35793c = params;
        this.f35794d = null;
        this.f35795f = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    private PrecomputedTextCompat(CharSequence charSequence, Params params, int[] iArr) {
        this.f35792b = new SpannableString(charSequence);
        this.f35793c = params;
        this.f35794d = iArr;
        this.f35795f = null;
    }

    /* JADX INFO: renamed from: a */
    public static PrecomputedTextCompat m27585a(CharSequence charSequence, Params params) {
        PrecomputedText.Params params2;
        Preconditions.m27670h(charSequence);
        Preconditions.m27670h(params);
        try {
            Trace.beginSection("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 29 && (params2 = params.f35800e) != null) {
                return new PrecomputedTextCompat(PrecomputedText.create(charSequence, params2), params);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i3 = 0;
            while (i3 < length) {
                int iIndexOf = TextUtils.indexOf(charSequence, '\n', i3, length);
                i3 = iIndexOf < 0 ? length : iIndexOf + 1;
                arrayList.add(Integer.valueOf(i3));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                iArr[i4] = ((Integer) arrayList.get(i4)).intValue();
            }
            if (Build.VERSION.SDK_INT >= 23) {
                StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), params.m27593e(), Integer.MAX_VALUE).setBreakStrategy(params.m27590b()).setHyphenationFrequency(params.m27591c()).setTextDirection(params.m27592d()).build();
            } else {
                new StaticLayout(charSequence, params.m27593e(), Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            return new PrecomputedTextCompat(charSequence, params, iArr);
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: b */
    public Params m27586b() {
        return this.f35793c;
    }

    /* JADX INFO: renamed from: c */
    public PrecomputedText m27587c() {
        if (AbstractC2010b.m27607a(this.f35792b)) {
            return AbstractC2011c.m27608a(this.f35792b);
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i3) {
        return this.f35792b.charAt(i3);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f35792b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f35792b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f35792b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public Object[] getSpans(int i3, int i4, Class cls) {
        return Build.VERSION.SDK_INT >= 29 ? this.f35795f.getSpans(i3, i4, cls) : this.f35792b.getSpans(i3, i4, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f35792b.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i3, int i4, Class cls) {
        return this.f35792b.nextSpanTransition(i3, i4, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f35795f.removeSpan(obj);
        } else {
            this.f35792b.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i3, int i4, int i5) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f35795f.setSpan(obj, i3, i4, i5);
        } else {
            this.f35792b.setSpan(obj, i3, i4, i5);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i3, int i4) {
        return this.f35792b.subSequence(i3, i4);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f35792b.toString();
    }
}
