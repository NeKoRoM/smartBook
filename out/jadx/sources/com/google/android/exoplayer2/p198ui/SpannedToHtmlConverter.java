package com.google.android.exoplayer2.p198ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.TextEmphasisSpan;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
final class SpannedToHtmlConverter {

    /* JADX INFO: renamed from: a */
    private static final Pattern f79703a = Pattern.compile("(&#13;)?&#10;");

    /* JADX INFO: loaded from: classes.dex */
    public static class HtmlAndCss {

        /* JADX INFO: renamed from: a */
        public final String f79704a;

        /* JADX INFO: renamed from: b */
        public final Map f79705b;

        private HtmlAndCss(String str, Map map) {
            this.f79704a = str;
            this.f79705b = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    static final class SpanInfo {

        /* JADX INFO: renamed from: e */
        private static final Comparator f79706e = new Comparator() { // from class: com.google.android.exoplayer2.ui.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SpannedToHtmlConverter.SpanInfo.m72996e((SpannedToHtmlConverter.SpanInfo) obj, (SpannedToHtmlConverter.SpanInfo) obj2);
            }
        };

        /* JADX INFO: renamed from: f */
        private static final Comparator f79707f = new Comparator() { // from class: com.google.android.exoplayer2.ui.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return SpannedToHtmlConverter.SpanInfo.m72997f((SpannedToHtmlConverter.SpanInfo) obj, (SpannedToHtmlConverter.SpanInfo) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        public final int f79708a;

        /* JADX INFO: renamed from: b */
        public final int f79709b;

        /* JADX INFO: renamed from: c */
        public final String f79710c;

        /* JADX INFO: renamed from: d */
        public final String f79711d;

        private SpanInfo(int i3, int i4, String str, String str2) {
            this.f79708a = i3;
            this.f79709b = i4;
            this.f79710c = str;
            this.f79711d = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static /* synthetic */ int m72996e(SpanInfo spanInfo, SpanInfo spanInfo2) {
            int iCompare = Integer.compare(spanInfo2.f79709b, spanInfo.f79709b);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = spanInfo.f79710c.compareTo(spanInfo2.f79710c);
            return iCompareTo != 0 ? iCompareTo : spanInfo.f79711d.compareTo(spanInfo2.f79711d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static /* synthetic */ int m72997f(SpanInfo spanInfo, SpanInfo spanInfo2) {
            int iCompare = Integer.compare(spanInfo2.f79708a, spanInfo.f79708a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = spanInfo2.f79710c.compareTo(spanInfo.f79710c);
            return iCompareTo != 0 ? iCompareTo : spanInfo2.f79711d.compareTo(spanInfo.f79711d);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class Transition {

        /* JADX INFO: renamed from: a */
        private final List f79712a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final List f79713b = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static HtmlAndCss m72984a(CharSequence charSequence, float f3) {
        int i3 = 0;
        if (charSequence == null) {
            return new HtmlAndCss("", ImmutableMap.m80234p());
        }
        if (!(charSequence instanceof Spanned)) {
            return new HtmlAndCss(m72985b(charSequence), ImmutableMap.m80234p());
        }
        Spanned spanned = (Spanned) charSequence;
        HashSet hashSet = new HashSet();
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class)) {
            hashSet.add(Integer.valueOf(backgroundColorSpan.getBackgroundColor()));
        }
        HashMap map = new HashMap();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            map.put(HtmlUtils.m72894a("bg_" + iIntValue), Util.m73963D("background-color:%s;", HtmlUtils.m72895b(iIntValue)));
        }
        SparseArray sparseArrayM72986c = m72986c(spanned, f3);
        StringBuilder sb = new StringBuilder(spanned.length());
        int i4 = 0;
        while (i3 < sparseArrayM72986c.size()) {
            int iKeyAt = sparseArrayM72986c.keyAt(i3);
            sb.append(m72985b(spanned.subSequence(i4, iKeyAt)));
            Transition transition = (Transition) sparseArrayM72986c.get(iKeyAt);
            Collections.sort(transition.f79713b, SpanInfo.f79707f);
            Iterator it2 = transition.f79713b.iterator();
            while (it2.hasNext()) {
                sb.append(((SpanInfo) it2.next()).f79711d);
            }
            Collections.sort(transition.f79712a, SpanInfo.f79706e);
            Iterator it3 = transition.f79712a.iterator();
            while (it3.hasNext()) {
                sb.append(((SpanInfo) it3.next()).f79710c);
            }
            i3++;
            i4 = iKeyAt;
        }
        sb.append(m72985b(spanned.subSequence(i4, spanned.length())));
        return new HtmlAndCss(sb.toString(), map);
    }

    /* JADX INFO: renamed from: b */
    private static String m72985b(CharSequence charSequence) {
        return f79703a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    /* JADX INFO: renamed from: c */
    private static SparseArray m72986c(Spanned spanned, float f3) {
        SparseArray sparseArray = new SparseArray();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strM72988e = m72988e(obj, f3);
            String strM72987d = m72987d(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strM72988e != null) {
                Assertions.m73586e(strM72987d);
                SpanInfo spanInfo = new SpanInfo(spanStart, spanEnd, strM72988e, strM72987d);
                m72989f(sparseArray, spanStart).f79712a.add(spanInfo);
                m72989f(sparseArray, spanEnd).f79713b.add(spanInfo);
            }
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: d */
    private static String m72987d(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof HorizontalTextInVerticalContextSpan) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof TextEmphasisSpan)) {
            return "</span>";
        }
        if (obj instanceof TypefaceSpan) {
            if (((TypefaceSpan) obj).getFamily() != null) {
                return "</span>";
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "</b>";
            }
            if (style == 2) {
                return "</i>";
            }
            if (style == 3) {
                return "</i></b>";
            }
        } else {
            if (obj instanceof RubySpan) {
                return "<rt>" + m72985b(((RubySpan) obj).f79019a) + "</rt></ruby>";
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static String m72988e(Object obj, float f3) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return Util.m73963D("<span style='color:%s;'>", HtmlUtils.m72895b(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return Util.m73963D("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof HorizontalTextInVerticalContextSpan) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            return Util.m73963D("<span style='font-size:%.2fpx;'>", Float.valueOf(absoluteSizeSpan.getDip() ? absoluteSizeSpan.getSize() : absoluteSizeSpan.getSize() / f3));
        }
        if (obj instanceof RelativeSizeSpan) {
            return Util.m73963D("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return Util.m73963D("<span style='font-family:\"%s\";'>", family);
            }
            return null;
        }
        if (obj instanceof StyleSpan) {
            int style = ((StyleSpan) obj).getStyle();
            if (style == 1) {
                return "<b>";
            }
            if (style == 2) {
                return "<i>";
            }
            if (style != 3) {
                return null;
            }
            return "<b><i>";
        }
        if (!(obj instanceof RubySpan)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(obj instanceof TextEmphasisSpan)) {
                return null;
            }
            TextEmphasisSpan textEmphasisSpan = (TextEmphasisSpan) obj;
            return Util.m73963D("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", m72991h(textEmphasisSpan.f79021a, textEmphasisSpan.f79022b), m72990g(textEmphasisSpan.f79023c));
        }
        int i3 = ((RubySpan) obj).f79020b;
        if (i3 == -1) {
            return "<ruby style='ruby-position:unset;'>";
        }
        if (i3 == 1) {
            return "<ruby style='ruby-position:over;'>";
        }
        if (i3 != 2) {
            return null;
        }
        return "<ruby style='ruby-position:under;'>";
    }

    /* JADX INFO: renamed from: f */
    private static Transition m72989f(SparseArray sparseArray, int i3) {
        Transition transition = (Transition) sparseArray.get(i3);
        if (transition != null) {
            return transition;
        }
        Transition transition2 = new Transition();
        sparseArray.put(i3, transition2);
        return transition2;
    }

    /* JADX INFO: renamed from: g */
    private static String m72990g(int i3) {
        return i3 != 2 ? "over right" : "under left";
    }

    /* JADX INFO: renamed from: h */
    private static String m72991h(int i3, int i4) {
        StringBuilder sb = new StringBuilder();
        if (i4 == 1) {
            sb.append("filled ");
        } else if (i4 == 2) {
            sb.append("open ");
        }
        if (i3 == 0) {
            sb.append("none");
        } else if (i3 == 1) {
            sb.append("circle");
        } else if (i3 == 2) {
            sb.append("dot");
        } else if (i3 != 3) {
            sb.append("unset");
        } else {
            sb.append("sesame");
        }
        return sb.toString();
    }
}
