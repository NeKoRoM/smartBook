package com.yandex.mobile.ads.impl;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
public final class ev1 extends as1 {

    /* JADX INFO: renamed from: r */
    private static final Pattern f152148r = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: m */
    private final boolean f152149m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private final fv1 f152150n;

    /* JADX INFO: renamed from: o */
    private LinkedHashMap f152151o;

    /* JADX INFO: renamed from: p */
    private float f152152p = -3.4028235E38f;

    /* JADX INFO: renamed from: q */
    private float f152153q = -3.4028235E38f;

    public ev1(@Nullable List<byte[]> list) {
        if (list == null || list.isEmpty()) {
            this.f152149m = false;
            this.f152150n = null;
            return;
        }
        this.f152149m = true;
        String strM141293a = u12.m141293a(list.get(0));
        C21988le.m138531a(strM141293a.startsWith("Format:"));
        this.f152150n = (fv1) C21988le.m138527a(fv1.m136468a(strM141293a));
        m135996a(new ca1(list.get(1)));
    }

    /* JADX INFO: renamed from: a */
    private static int m135994a(long j3, ArrayList arrayList, ArrayList arrayList2) {
        int i3;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i3 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j3) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j3) {
                i3 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i3, Long.valueOf(j3));
        arrayList2.add(i3, i3 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i3 - 1)));
        return i3;
    }

    /* JADX INFO: renamed from: a */
    private static long m135995a(String str) {
        Matcher matcher = f152148r.matcher(str.trim());
        if (!matcher.matches()) {
            return C16907C.TIME_UNSET;
        }
        String strGroup = matcher.group(1);
        int i3 = u12.f159069a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    /* JADX INFO: renamed from: a */
    private void m135996a(ca1 ca1Var) {
        while (true) {
            String strM134772j = ca1Var.m134772j();
            if (strM134772j == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strM134772j)) {
                while (true) {
                    String strM134772j2 = ca1Var.m134772j();
                    if (strM134772j2 == null || (ca1Var.m134753a() != 0 && ca1Var.m134769g() == 91)) {
                        break;
                    }
                    String[] strArrSplit = strM134772j2.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
                    if (strArrSplit.length == 2) {
                        String strM137755b = C21863je.m137755b(strArrSplit[0].trim());
                        strM137755b.getClass();
                        if (strM137755b.equals("playresx")) {
                            this.f152152p = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strM137755b.equals("playresy")) {
                            try {
                                this.f152153q = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strM134772j)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                gv1.C21697a c21697aM136835a = null;
                while (true) {
                    String strM134772j3 = ca1Var.m134772j();
                    if (strM134772j3 == null || (ca1Var.m134753a() != 0 && ca1Var.m134769g() == 91)) {
                        break;
                    }
                    if (strM134772j3.startsWith("Format:")) {
                        c21697aM136835a = gv1.C21697a.m136835a(strM134772j3);
                    } else if (strM134772j3.startsWith("Style:")) {
                        if (c21697aM136835a == null) {
                            oo0.m139506d("SsaDecoder", "Skipping 'Style:' line before 'Format:' line: ".concat(strM134772j3));
                        } else {
                            gv1 gv1VarM136832a = gv1.m136832a(strM134772j3, c21697aM136835a);
                            if (gv1VarM136832a != null) {
                                linkedHashMap.put(gv1VarM136832a.f152970a, gv1VarM136832a);
                            }
                        }
                    }
                }
                this.f152151o = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strM134772j)) {
                oo0.m139505c("SsaDecoder", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strM134772j)) {
                return;
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.as1
    /* JADX INFO: renamed from: a */
    protected final kw1 mo134083a(byte[] bArr, int i3, boolean z2) {
        ca1 ca1Var;
        Layout.Alignment alignment;
        int i4;
        float f3;
        int i5;
        int i6;
        int i7;
        int i8;
        ev1 ev1Var = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ca1 ca1Var2 = new ca1(i3, bArr);
        if (!ev1Var.f152149m) {
            ev1Var.m135996a(ca1Var2);
        }
        fv1 fv1VarM136468a = ev1Var.f152149m ? ev1Var.f152150n : null;
        while (true) {
            String strM134772j = ca1Var2.m134772j();
            if (strM134772j == null) {
                return new hv1(arrayList, arrayList2);
            }
            if (strM134772j.startsWith("Format:")) {
                fv1VarM136468a = fv1.m136468a(strM134772j);
            } else {
                if (strM134772j.startsWith("Dialogue:")) {
                    if (fv1VarM136468a == null) {
                        oo0.m139506d("SsaDecoder", "Skipping dialogue line before complete format: ".concat(strM134772j));
                    } else {
                        if (!strM134772j.startsWith("Dialogue:")) {
                            throw new IllegalArgumentException();
                        }
                        String[] strArrSplit = strM134772j.substring(9).split(StringUtils.COMMA, fv1VarM136468a.f152551e);
                        if (strArrSplit.length != fv1VarM136468a.f152551e) {
                            oo0.m139506d("SsaDecoder", "Skipping dialogue line with fewer columns than format: ".concat(strM134772j));
                        } else {
                            if (m135995a(strArrSplit[fv1VarM136468a.f152547a]) == C16907C.TIME_UNSET) {
                                oo0.m139506d("SsaDecoder", "Skipping invalid timing: ".concat(strM134772j));
                            } else {
                                long jM135995a = m135995a(strArrSplit[fv1VarM136468a.f152548b]);
                                if (jM135995a == C16907C.TIME_UNSET) {
                                    oo0.m139506d("SsaDecoder", "Skipping invalid timing: ".concat(strM134772j));
                                } else {
                                    LinkedHashMap linkedHashMap = ev1Var.f152151o;
                                    gv1 gv1Var = (linkedHashMap == null || (i8 = fv1VarM136468a.f152549c) == -1) ? null : (gv1) linkedHashMap.get(strArrSplit[i8].trim());
                                    String str = strArrSplit[fv1VarM136468a.f152550d];
                                    gv1.C21698b c21698bM136836a = gv1.C21698b.m136836a(str);
                                    String strReplace = gv1.C21698b.m136838c(str).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f4 = ev1Var.f152152p;
                                    float f5 = ev1Var.f152153q;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    C22460ss.a aVarM140851a = new C22460ss.a().m140851a(spannableString);
                                    if (gv1Var != null) {
                                        ca1Var = ca1Var2;
                                        if (gv1Var.f152972c != null) {
                                            spannableString.setSpan(new ForegroundColorSpan(gv1Var.f152972c.intValue()), 0, spannableString.length(), 33);
                                        }
                                        if (gv1Var.f152979j == 3 && gv1Var.f152973d != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(gv1Var.f152973d.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f6 = gv1Var.f152974e;
                                        if (f6 != -3.4028235E38f && f5 != -3.4028235E38f) {
                                            aVarM140851a.m140858b(1, f6 / f5);
                                        }
                                        boolean z3 = gv1Var.f152975f;
                                        if (z3 && gv1Var.f152976g) {
                                            i6 = 0;
                                            i7 = 33;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            i6 = 0;
                                            i7 = 33;
                                            if (z3) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (gv1Var.f152976g) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (gv1Var.f152977h) {
                                            spannableString.setSpan(new UnderlineSpan(), i6, spannableString.length(), i7);
                                        }
                                        if (gv1Var.f152978i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i6, spannableString.length(), i7);
                                        }
                                    } else {
                                        ca1Var = ca1Var2;
                                        fv1VarM136468a = fv1VarM136468a;
                                        jM135995a = jM135995a;
                                    }
                                    int i9 = c21698bM136836a.f152995a;
                                    int i10 = i9 != -1 ? i9 : gv1Var != null ? gv1Var.f152971b : -1;
                                    switch (i10) {
                                        case 0:
                                        default:
                                            hn0.m137068a("Unknown alignment: ", i10, "SsaDecoder");
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    C22460ss.a aVarM140857b = aVarM140851a.m140857b(alignment);
                                    int i11 = Integer.MIN_VALUE;
                                    switch (i10) {
                                        case 0:
                                        default:
                                            hn0.m137068a("Unknown alignment: ", i10, "SsaDecoder");
                                        case -1:
                                            i4 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i4 = 0;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i4 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i4 = 2;
                                            break;
                                    }
                                    C22460ss.a aVarM140856b = aVarM140857b.m140856b(i4);
                                    switch (i10) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            hn0.m137068a("Unknown alignment: ", i10, "SsaDecoder");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i11 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i11 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i11 = 0;
                                            break;
                                    }
                                    aVarM140856b.m140848a(i11);
                                    PointF pointF = c21698bM136836a.f152996b;
                                    if (pointF == null || f5 == -3.4028235E38f || f4 == -3.4028235E38f) {
                                        int iM140859c = aVarM140851a.m140859c();
                                        float f7 = 0.05f;
                                        if (iM140859c == 0) {
                                            f3 = 0.05f;
                                        } else if (iM140859c != 1) {
                                            f3 = iM140859c != 2 ? -3.4028235E38f : 0.95f;
                                        } else {
                                            f3 = 0.5f;
                                        }
                                        aVarM140851a.m140855b(f3);
                                        int iM140854b = aVarM140851a.m140854b();
                                        if (iM140854b == 0) {
                                            i5 = 0;
                                        } else if (iM140854b == 1) {
                                            i5 = 0;
                                            f7 = 0.5f;
                                        } else if (iM140854b != 2) {
                                            i5 = 0;
                                            f7 = -3.4028235E38f;
                                        } else {
                                            i5 = 0;
                                            f7 = 0.95f;
                                        }
                                        aVarM140851a.m140849a(i5, f7);
                                    } else {
                                        aVarM140851a.m140855b(pointF.x / f4);
                                        aVarM140851a.m140849a(0, c21698bM136836a.f152996b.y / f5);
                                    }
                                    C22460ss c22460ssM140852a = aVarM140851a.m140852a();
                                    int iM135994a = m135994a(jM135995a, arrayList2, arrayList);
                                    for (int iM135994a2 = m135994a(r9, arrayList2, arrayList); iM135994a2 < iM135994a; iM135994a2++) {
                                        ((List) arrayList.get(iM135994a2)).add(c22460ssM140852a);
                                    }
                                }
                            }
                        }
                    }
                    ca1Var = ca1Var2;
                    fv1VarM136468a = fv1VarM136468a;
                } else {
                    ca1Var = ca1Var2;
                    fv1VarM136468a = fv1VarM136468a;
                }
                ev1Var = this;
                ca1Var2 = ca1Var;
                fv1VarM136468a = fv1VarM136468a;
            }
        }
    }
}
