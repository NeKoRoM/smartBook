package com.applovin.impl;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.xk */
/* JADX INFO: loaded from: classes14.dex */
public final class C5283xk extends AbstractC4329ek {

    /* JADX INFO: renamed from: t */
    private static final Pattern f60456t = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: o */
    private final boolean f60457o;

    /* JADX INFO: renamed from: p */
    private final C5320yk f60458p;

    /* JADX INFO: renamed from: q */
    private Map f60459q;

    /* JADX INFO: renamed from: r */
    private float f60460r;

    /* JADX INFO: renamed from: s */
    private float f60461s;

    public C5283xk(List list) {
        super("SsaDecoder");
        this.f60460r = -3.4028235E38f;
        this.f60461s = -3.4028235E38f;
        if (list == null || list.isEmpty()) {
            this.f60457o = false;
            this.f60458p = null;
            return;
        }
        this.f60457o = true;
        String strM53937a = AbstractC5288xp.m53937a((byte[]) list.get(0));
        AbstractC4198b1.m46366a(strM53937a.startsWith("Format:"));
        this.f60458p = (C5320yk) AbstractC4198b1.m46363a(C5320yk.m54180a(strM53937a));
        m53868a(new C4177ah((byte[]) list.get(1)));
    }

    /* JADX INFO: renamed from: a */
    private static int m53865a(long j3, List list, List list2) {
        int i3;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i3 = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j3) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j3) {
                i3 = size + 1;
                break;
            }
            size--;
        }
        list.add(i3, Long.valueOf(j3));
        list2.add(i3, i3 == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i3 - 1)));
        return i3;
    }

    /* JADX INFO: renamed from: a */
    private static long m53866a(String str) {
        Matcher matcher = f60456t.matcher(str.trim());
        return !matcher.matches() ? C16907C.TIME_UNSET : (Long.parseLong((String) AbstractC5288xp.m53932a((Object) matcher.group(1))) * 3600000000L) + (Long.parseLong((String) AbstractC5288xp.m53932a((Object) matcher.group(2))) * 60000000) + (Long.parseLong((String) AbstractC5288xp.m53932a((Object) matcher.group(3))) * 1000000) + (Long.parseLong((String) AbstractC5288xp.m53932a((Object) matcher.group(4))) * 10000);
    }

    /* JADX INFO: renamed from: a */
    private static C4124a5 m53867a(String str, C5357zk c5357zk, C5357zk.b bVar, float f3, float f4) {
        SpannableString spannableString = new SpannableString(str);
        C4124a5.b bVarM45780a = new C4124a5.b().m45780a(spannableString);
        if (c5357zk != null) {
            if (c5357zk.f60911c != null) {
                spannableString.setSpan(new ForegroundColorSpan(c5357zk.f60911c.intValue()), 0, spannableString.length(), 33);
            }
            float f5 = c5357zk.f60912d;
            if (f5 != -3.4028235E38f && f4 != -3.4028235E38f) {
                bVarM45780a.m45784b(f5 / f4, 1);
            }
            boolean z2 = c5357zk.f60913e;
            if (z2 && c5357zk.f60914f) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z2) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (c5357zk.f60914f) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (c5357zk.f60915g) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (c5357zk.f60916h) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i3 = bVar.f60930a;
        if (i3 == -1) {
            i3 = c5357zk != null ? c5357zk.f60910b : -1;
        }
        bVarM45780a.m45786b(m53876e(i3)).m45785b(m53875d(i3)).m45777a(m53873c(i3));
        PointF pointF = bVar.f60931b;
        if (pointF == null || f4 == -3.4028235E38f || f3 == -3.4028235E38f) {
            bVarM45780a.m45783b(m53871b(bVarM45780a.m45790d()));
            bVarM45780a.m45776a(m53871b(bVarM45780a.m45787c()), 0);
        } else {
            bVarM45780a.m45783b(pointF.x / f3);
            bVarM45780a.m45776a(bVar.f60931b.y / f4, 0);
        }
        return bVarM45780a.m45781a();
    }

    /* JADX INFO: renamed from: a */
    private void m53868a(C4177ah c4177ah) {
        while (true) {
            String strM46100l = c4177ah.m46100l();
            if (strM46100l == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strM46100l)) {
                m53872b(c4177ah);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strM46100l)) {
                this.f60459q = m53874c(c4177ah);
            } else if ("[V4 Styles]".equalsIgnoreCase(strM46100l)) {
                AbstractC4791oc.m50450c("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strM46100l)) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53869a(C4177ah c4177ah, List list, List list2) {
        C5320yk c5320ykM54180a = this.f60457o ? this.f60458p : null;
        while (true) {
            String strM46100l = c4177ah.m46100l();
            if (strM46100l == null) {
                return;
            }
            if (strM46100l.startsWith("Format:")) {
                c5320ykM54180a = C5320yk.m54180a(strM46100l);
            } else if (strM46100l.startsWith("Dialogue:")) {
                if (c5320ykM54180a == null) {
                    AbstractC4791oc.m50452d("SsaDecoder", "Skipping dialogue line before complete format: " + strM46100l);
                } else {
                    m53870a(strM46100l, c5320ykM54180a, list, list2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53870a(String str, C5320yk c5320yk, List list, List list2) {
        int i3;
        AbstractC4198b1.m46366a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(StringUtils.COMMA, c5320yk.f60695e);
        if (strArrSplit.length != c5320yk.f60695e) {
            AbstractC4791oc.m50452d("SsaDecoder", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long jM53866a = m53866a(strArrSplit[c5320yk.f60691a]);
        if (jM53866a == C16907C.TIME_UNSET) {
            AbstractC4791oc.m50452d("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        long jM53866a2 = m53866a(strArrSplit[c5320yk.f60692b]);
        if (jM53866a2 == C16907C.TIME_UNSET) {
            AbstractC4791oc.m50452d("SsaDecoder", "Skipping invalid timing: " + str);
            return;
        }
        Map map = this.f60459q;
        C5357zk c5357zk = (map == null || (i3 = c5320yk.f60693c) == -1) ? null : (C5357zk) map.get(strArrSplit[i3].trim());
        String str2 = strArrSplit[c5320yk.f60694d];
        C4124a5 c4124a5M53867a = m53867a(C5357zk.b.m54506d(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), c5357zk, C5357zk.b.m54504b(str2), this.f60460r, this.f60461s);
        int iM53865a = m53865a(jM53866a2, list2, list);
        for (int iM53865a2 = m53865a(jM53866a, list2, list); iM53865a2 < iM53865a; iM53865a2++) {
            ((List) list.get(iM53865a2)).add(c4124a5M53867a);
        }
    }

    /* JADX INFO: renamed from: b */
    private static float m53871b(int i3) {
        if (i3 == 0) {
            return 0.05f;
        }
        if (i3 != 1) {
            return i3 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* JADX INFO: renamed from: b */
    private void m53872b(C4177ah c4177ah) {
        while (true) {
            String strM46100l = c4177ah.m46100l();
            if (strM46100l == null) {
                return;
            }
            if (c4177ah.m46076a() != 0 && c4177ah.m46094g() == 91) {
                return;
            }
            String[] strArrSplit = strM46100l.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
            if (strArrSplit.length == 2) {
                String lowerCase = Ascii.toLowerCase(strArrSplit[0].trim());
                lowerCase.hashCode();
                if (lowerCase.equals("playresx")) {
                    this.f60460r = Float.parseFloat(strArrSplit[1].trim());
                } else if (lowerCase.equals("playresy")) {
                    try {
                        this.f60461s = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static int m53873c(int i3) {
        switch (i3) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                AbstractC4791oc.m50452d("SsaDecoder", "Unknown alignment: " + i3);
                return Integer.MIN_VALUE;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    private static Map m53874c(C4177ah c4177ah) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C5357zk.a aVarM54502a = null;
        while (true) {
            String strM46100l = c4177ah.m46100l();
            if (strM46100l == null || (c4177ah.m46076a() != 0 && c4177ah.m46094g() == 91)) {
                break;
            }
            if (strM46100l.startsWith("Format:")) {
                aVarM54502a = C5357zk.a.m54502a(strM46100l);
            } else if (strM46100l.startsWith("Style:")) {
                if (aVarM54502a == null) {
                    AbstractC4791oc.m50452d("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: " + strM46100l);
                } else {
                    C5357zk c5357zkM54496a = C5357zk.m54496a(strM46100l, aVarM54502a);
                    if (c5357zkM54496a != null) {
                        linkedHashMap.put(c5357zkM54496a.f60909a, c5357zkM54496a);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: d */
    private static int m53875d(int i3) {
        switch (i3) {
            case -1:
                return Integer.MIN_VALUE;
            case 0:
            default:
                AbstractC4791oc.m50452d("SsaDecoder", "Unknown alignment: " + i3);
                return Integer.MIN_VALUE;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    /* JADX INFO: renamed from: e */
    private static Layout.Alignment m53876e(int i3) {
        switch (i3) {
            case -1:
                return null;
            case 0:
            default:
                AbstractC4791oc.m50452d("SsaDecoder", "Unknown alignment: " + i3);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // com.applovin.impl.AbstractC4329ek
    /* JADX INFO: renamed from: a */
    protected InterfaceC4763nl mo47658a(byte[] bArr, int i3, boolean z2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C4177ah c4177ah = new C4177ah(bArr, i3);
        if (!this.f60457o) {
            m53868a(c4177ah);
        }
        m53869a(c4177ah, arrayList, arrayList2);
        return new C4181al(arrayList, arrayList2);
    }
}
