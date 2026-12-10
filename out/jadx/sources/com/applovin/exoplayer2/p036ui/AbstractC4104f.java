package com.applovin.exoplayer2.p036ui;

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
import com.applovin.impl.AbstractC4198b1;
import com.applovin.impl.AbstractC4357fb;
import com.applovin.impl.AbstractC5288xp;
import com.applovin.impl.C4789oa;
import com.applovin.impl.C5323yn;
import com.applovin.impl.C5355zi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.exoplayer2.ui.f */
/* JADX INFO: loaded from: classes11.dex */
abstract class AbstractC4104f {

    /* JADX INFO: renamed from: a */
    private static final Pattern f52731a = Pattern.compile("(&#13;)?&#10;");

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final String f52732a;

        /* JADX INFO: renamed from: b */
        public final Map f52733b;

        private b(String str, Map map) {
            this.f52732a = str;
            this.f52733b = map;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.f$c */
    /* JADX INFO: loaded from: classes12.dex */
    static final class c {

        /* JADX INFO: renamed from: e */
        private static final Comparator f52734e = new Comparator() { // from class: com.applovin.exoplayer2.ui.p
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC4104f.c.m45684a((AbstractC4104f.c) obj, (AbstractC4104f.c) obj2);
            }
        };

        /* JADX INFO: renamed from: f */
        private static final Comparator f52735f = new Comparator() { // from class: com.applovin.exoplayer2.ui.q
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC4104f.c.m45686b((AbstractC4104f.c) obj, (AbstractC4104f.c) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        public final int f52736a;

        /* JADX INFO: renamed from: b */
        public final int f52737b;

        /* JADX INFO: renamed from: c */
        public final String f52738c;

        /* JADX INFO: renamed from: d */
        public final String f52739d;

        private c(int i3, int i4, String str, String str2) {
            this.f52736a = i3;
            this.f52737b = i4;
            this.f52738c = str;
            this.f52739d = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m45684a(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f52737b, cVar.f52737b);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar.f52738c.compareTo(cVar2.f52738c);
            return iCompareTo != 0 ? iCompareTo : cVar.f52739d.compareTo(cVar2.f52739d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ int m45686b(c cVar, c cVar2) {
            int iCompare = Integer.compare(cVar2.f52736a, cVar.f52736a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompareTo = cVar2.f52738c.compareTo(cVar.f52738c);
            return iCompareTo != 0 ? iCompareTo : cVar2.f52739d.compareTo(cVar.f52739d);
        }
    }

    /* JADX INFO: renamed from: com.applovin.exoplayer2.ui.f$d */
    private static final class d {

        /* JADX INFO: renamed from: a */
        private final List f52740a = new ArrayList();

        /* JADX INFO: renamed from: b */
        private final List f52741b = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    private static SparseArray m45676a(Spanned spanned, float f3) {
        SparseArray sparseArray = new SparseArray();
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            String strM45683a = m45683a(obj, f3);
            String strM45682a = m45682a(obj);
            int spanStart = spanned.getSpanStart(obj);
            int spanEnd = spanned.getSpanEnd(obj);
            if (strM45683a != null) {
                AbstractC4198b1.m46363a((Object) strM45682a);
                c cVar = new c(spanStart, spanEnd, strM45683a, strM45682a);
                m45678a(sparseArray, spanStart).f52740a.add(cVar);
                m45678a(sparseArray, spanEnd).f52741b.add(cVar);
            }
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: a */
    public static b m45677a(CharSequence charSequence, float f3) {
        int i3 = 0;
        if (charSequence == null) {
            return new b("", AbstractC4357fb.m47805h());
        }
        if (!(charSequence instanceof Spanned)) {
            return new b(m45681a(charSequence), AbstractC4357fb.m47805h());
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
            map.put(AbstractC4101c.m45579a("bg_" + iIntValue), AbstractC5288xp.m53934a("background-color:%s;", AbstractC4101c.m45578a(iIntValue)));
        }
        SparseArray sparseArrayM45676a = m45676a(spanned, f3);
        StringBuilder sb = new StringBuilder(spanned.length());
        int i4 = 0;
        while (i3 < sparseArrayM45676a.size()) {
            int iKeyAt = sparseArrayM45676a.keyAt(i3);
            sb.append(m45681a(spanned.subSequence(i4, iKeyAt)));
            d dVar = (d) sparseArrayM45676a.get(iKeyAt);
            Collections.sort(dVar.f52741b, c.f52735f);
            Iterator it2 = dVar.f52741b.iterator();
            while (it2.hasNext()) {
                sb.append(((c) it2.next()).f52739d);
            }
            Collections.sort(dVar.f52740a, c.f52734e);
            Iterator it3 = dVar.f52740a.iterator();
            while (it3.hasNext()) {
                sb.append(((c) it3.next()).f52738c);
            }
            i3++;
            i4 = iKeyAt;
        }
        sb.append(m45681a(spanned.subSequence(i4, spanned.length())));
        return new b(sb.toString(), map);
    }

    /* JADX INFO: renamed from: a */
    private static d m45678a(SparseArray sparseArray, int i3) {
        d dVar = (d) sparseArray.get(i3);
        if (dVar != null) {
            return dVar;
        }
        d dVar2 = new d();
        sparseArray.put(i3, dVar2);
        return dVar2;
    }

    /* JADX INFO: renamed from: a */
    private static String m45679a(int i3) {
        return i3 != 2 ? "over right" : "under left";
    }

    /* JADX INFO: renamed from: a */
    private static String m45680a(int i3, int i4) {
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

    /* JADX INFO: renamed from: a */
    private static String m45681a(CharSequence charSequence) {
        return f52731a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }

    /* JADX INFO: renamed from: a */
    private static String m45682a(Object obj) {
        if ((obj instanceof StrikethroughSpan) || (obj instanceof ForegroundColorSpan) || (obj instanceof BackgroundColorSpan) || (obj instanceof C4789oa) || (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan) || (obj instanceof C5323yn)) {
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
            if (obj instanceof C5355zi) {
                return "<rt>" + m45681a((CharSequence) ((C5355zi) obj).f60907a) + "</rt></ruby>";
            }
            if (obj instanceof UnderlineSpan) {
                return "</u>";
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static String m45683a(Object obj, float f3) {
        if (obj instanceof StrikethroughSpan) {
            return "<span style='text-decoration:line-through;'>";
        }
        if (obj instanceof ForegroundColorSpan) {
            return AbstractC5288xp.m53934a("<span style='color:%s;'>", AbstractC4101c.m45578a(((ForegroundColorSpan) obj).getForegroundColor()));
        }
        if (obj instanceof BackgroundColorSpan) {
            return AbstractC5288xp.m53934a("<span class='bg_%s'>", Integer.valueOf(((BackgroundColorSpan) obj).getBackgroundColor()));
        }
        if (obj instanceof C4789oa) {
            return "<span style='text-combine-upright:all;'>";
        }
        if (obj instanceof AbsoluteSizeSpan) {
            AbsoluteSizeSpan absoluteSizeSpan = (AbsoluteSizeSpan) obj;
            return AbstractC5288xp.m53934a("<span style='font-size:%.2fpx;'>", Float.valueOf(absoluteSizeSpan.getDip() ? absoluteSizeSpan.getSize() : absoluteSizeSpan.getSize() / f3));
        }
        if (obj instanceof RelativeSizeSpan) {
            return AbstractC5288xp.m53934a("<span style='font-size:%.2f%%;'>", Float.valueOf(((RelativeSizeSpan) obj).getSizeChange() * 100.0f));
        }
        if (obj instanceof TypefaceSpan) {
            String family = ((TypefaceSpan) obj).getFamily();
            if (family != null) {
                return AbstractC5288xp.m53934a("<span style='font-family:\"%s\";'>", family);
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
        if (!(obj instanceof C5355zi)) {
            if (obj instanceof UnderlineSpan) {
                return "<u>";
            }
            if (!(obj instanceof C5323yn)) {
                return null;
            }
            C5323yn c5323yn = (C5323yn) obj;
            return AbstractC5288xp.m53934a("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", m45680a(c5323yn.f60704a, c5323yn.f60705b), m45679a(c5323yn.f60706c));
        }
        int i3 = ((C5355zi) obj).f60908b;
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
}
