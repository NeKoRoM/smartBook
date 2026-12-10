package com.applovin.impl;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.ip */
/* JADX INFO: loaded from: classes14.dex */
abstract class AbstractC4482ip {
    /* JADX INFO: renamed from: a */
    private static C4408gp m48860a(C4408gp c4408gp, Map map) {
        while (c4408gp != null) {
            C4518jp c4518jpM48861a = m48861a(c4408gp.f54784f, c4408gp.m48344c(), map);
            if (c4518jpM48861a != null && c4518jpM48861a.m49131i() == 1) {
                return c4408gp;
            }
            c4408gp = c4408gp.f54788j;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C4518jp m48861a(C4518jp c4518jp, String[] strArr, Map map) {
        int i3 = 0;
        if (c4518jp == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (C4518jp) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C4518jp c4518jp2 = new C4518jp();
                int length = strArr.length;
                while (i3 < length) {
                    c4518jp2.m49109a((C4518jp) map.get(strArr[i3]));
                    i3++;
                }
                return c4518jp2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return c4518jp.m49109a((C4518jp) map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i3 < length2) {
                    c4518jp.m49109a((C4518jp) map.get(strArr[i3]));
                    i3++;
                }
            }
        }
        return c4518jp;
    }

    /* JADX INFO: renamed from: a */
    static String m48862a(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    /* JADX INFO: renamed from: a */
    public static void m48863a(Spannable spannable, int i3, int i4, C4518jp c4518jp, C4408gp c4408gp, Map map, int i5) {
        C4408gp c4408gpM48865b;
        C4518jp c4518jpM48861a;
        int i6;
        if (c4518jp.m49133k() != -1) {
            spannable.setSpan(new StyleSpan(c4518jp.m49133k()), i3, i4, 33);
        }
        if (c4518jp.m49139q()) {
            spannable.setSpan(new StrikethroughSpan(), i3, i4, 33);
        }
        if (c4518jp.m49140r()) {
            spannable.setSpan(new UnderlineSpan(), i3, i4, 33);
        }
        if (c4518jp.m49138p()) {
            AbstractC4836pk.m50699a(spannable, new ForegroundColorSpan(c4518jp.m49113b()), i3, i4, 33);
        }
        if (c4518jp.m49137o()) {
            AbstractC4836pk.m50699a(spannable, new BackgroundColorSpan(c4518jp.m49105a()), i3, i4, 33);
        }
        if (c4518jp.m49121c() != null) {
            AbstractC4836pk.m50699a(spannable, new TypefaceSpan(c4518jp.m49121c()), i3, i4, 33);
        }
        if (c4518jp.m49136n() != null) {
            C5286xn c5286xn = (C5286xn) AbstractC4198b1.m46363a(c4518jp.m49136n());
            int i7 = c5286xn.f60484a;
            if (i7 == -1) {
                i7 = (i5 == 2 || i5 == 1) ? 3 : 1;
                i6 = 1;
            } else {
                i6 = c5286xn.f60485b;
            }
            int i8 = c5286xn.f60486c;
            if (i8 == -2) {
                i8 = 1;
            }
            AbstractC4836pk.m50699a(spannable, new C5323yn(i7, i6, i8), i3, i4, 33);
        }
        int iM49131i = c4518jp.m49131i();
        if (iM49131i == 2) {
            C4408gp c4408gpM48860a = m48860a(c4408gp, map);
            if (c4408gpM48860a != null && (c4408gpM48865b = m48865b(c4408gpM48860a, map)) != null) {
                if (c4408gpM48865b.m48338a() != 1 || c4408gpM48865b.m48339a(0).f54780b == null) {
                    AbstractC4791oc.m50450c("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) AbstractC5288xp.m53932a((Object) c4408gpM48865b.m48339a(0).f54780b);
                    C4518jp c4518jpM48861a2 = m48861a(c4408gpM48865b.f54784f, c4408gpM48865b.m48344c(), map);
                    int iM49130h = c4518jpM48861a2 != null ? c4518jpM48861a2.m49130h() : -1;
                    if (iM49130h == -1 && (c4518jpM48861a = m48861a(c4408gpM48860a.f54784f, c4408gpM48860a.m48344c(), map)) != null) {
                        iM49130h = c4518jpM48861a.m49130h();
                    }
                    spannable.setSpan(new C5355zi(str, iM49130h), i3, i4, 33);
                }
            }
        } else if (iM49131i == 3 || iM49131i == 4) {
            spannable.setSpan(new C4748n6(), i3, i4, 33);
        }
        if (c4518jp.m49135m()) {
            AbstractC4836pk.m50699a(spannable, new C4789oa(), i3, i4, 33);
        }
        int iM49125e = c4518jp.m49125e();
        if (iM49125e == 1) {
            AbstractC4836pk.m50699a(spannable, new AbsoluteSizeSpan((int) c4518jp.m49122d(), true), i3, i4, 33);
        } else if (iM49125e == 2) {
            AbstractC4836pk.m50699a(spannable, new RelativeSizeSpan(c4518jp.m49122d()), i3, i4, 33);
        } else {
            if (iM49125e != 3) {
                return;
            }
            AbstractC4836pk.m50699a(spannable, new RelativeSizeSpan(c4518jp.m49122d() / 100.0f), i3, i4, 33);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m48864a(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    /* JADX INFO: renamed from: b */
    private static C4408gp m48865b(C4408gp c4408gp, Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c4408gp);
        while (!arrayDeque.isEmpty()) {
            C4408gp c4408gp2 = (C4408gp) arrayDeque.pop();
            C4518jp c4518jpM48861a = m48861a(c4408gp2.f54784f, c4408gp2.m48344c(), map);
            if (c4518jpM48861a != null && c4518jpM48861a.m49131i() == 3) {
                return c4408gp2;
            }
            for (int iM48338a = c4408gp2.m48338a() - 1; iM48338a >= 0; iM48338a--) {
                arrayDeque.push(c4408gp2.m48339a(iM48338a));
            }
        }
        return null;
    }
}
