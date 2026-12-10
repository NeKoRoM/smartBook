package com.fingerprintjs.android.fingerprint.tools.parsers;

import com.fingerprintjs.android.fingerprint.info_providers.CpuInfo;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "contents", "Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", "a", "(Ljava/lang/String;)Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", "fingerprint_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CpuInfoParserKt {
    /* JADX INFO: renamed from: a */
    public static final CpuInfo m66483a(String contents) {
        Intrinsics.m151744j(contents, "contents");
        List listT0 = CollectionsKt.m151106T0(CollectionsKt.m151106T0(CollectionsKt.m151033e(""), StringsKt.m158056v0(contents)), CollectionsKt.m151033e(""));
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listT0, 10));
        int i3 = 0;
        for (Object obj : listT0) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            arrayList.add(TuplesKt.m150704a((String) obj, Integer.valueOf(i3)));
            i3 = i4;
        }
        List listR0 = CollectionsKt.m151142r0(CollectionsKt.m151153w1(arrayList, 2, 1, false, new Function1<List<? extends Pair<? extends String, ? extends Integer>>, Integer>() { // from class: com.fingerprintjs.android.fingerprint.tools.parsers.CpuInfoParserKt$parseCpuInfo$repeatedBlankLinesIndices$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(List it) {
                Intrinsics.m151744j(it, "it");
                String str = (String) ((Pair) it.get(0)).getFirst();
                Pair pair = (Pair) it.get(1);
                String str2 = (String) pair.getFirst();
                int iIntValue = ((Number) pair.getSecond()).intValue();
                if (StringsKt.m158041n0(str) && StringsKt.m158041n0(str2)) {
                    return Integer.valueOf(iIntValue);
                }
                return null;
            }
        }));
        final ArrayList arrayList2 = new ArrayList();
        int i5 = 0;
        for (Object obj2 : listT0) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt.m151052x();
            }
            if (!listR0.contains(Integer.valueOf(i5))) {
                arrayList2.add(obj2);
            }
            i5 = i6;
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
        int i7 = 0;
        for (Object obj3 : arrayList2) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                CollectionsKt.m151052x();
            }
            Integer numValueOf = Integer.valueOf(i7);
            if (!StringsKt.m158041n0((String) obj3)) {
                numValueOf = null;
            }
            arrayList3.add(numValueOf);
            i7 = i8;
        }
        List<List> listW1 = CollectionsKt.m151153w1(CollectionsKt.m151142r0(arrayList3), 2, 1, false, new Function1<List<? extends Integer>, List<? extends String>>() { // from class: com.fingerprintjs.android.fingerprint.tools.parsers.CpuInfoParserKt$parseCpuInfo$sectionsOfLines$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(List it) {
                Intrinsics.m151744j(it, "it");
                return CollectionsKt.m151114b1(arrayList2, new IntRange(((Number) it.get(0)).intValue() + 1, ((Number) it.get(1)).intValue() - 1));
            }
        });
        ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(listW1, 10));
        for (List list : listW1) {
            ArrayList arrayList5 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pairM66487e = m66487e((String) it.next());
                if (pairM66487e != null) {
                    arrayList5.add(pairM66487e);
                }
            }
            arrayList4.add(arrayList5);
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj4 : arrayList4) {
            if (!((List) obj4).isEmpty()) {
                arrayList6.add(obj4);
            }
        }
        ArrayList arrayList7 = new ArrayList(CollectionsKt.m151055y(arrayList6, 10));
        Iterator it2 = arrayList6.iterator();
        while (it2.hasNext()) {
            arrayList7.add(m66485c((List) it2.next()));
        }
        ArrayList<List> arrayList8 = new ArrayList();
        for (Object obj5 : arrayList7) {
            if (!((List) obj5).isEmpty()) {
                arrayList8.add(obj5);
            }
        }
        ArrayList arrayList9 = new ArrayList(CollectionsKt.m151055y(arrayList8, 10));
        for (List list2 : arrayList8) {
            ArrayList arrayList10 = new ArrayList();
            for (Object obj6 : list2) {
                if (!m66486d((Pair) obj6)) {
                    arrayList10.add(obj6);
                }
            }
            arrayList9.add(arrayList10);
        }
        ArrayList arrayList11 = new ArrayList(CollectionsKt.m151055y(arrayList6, 10));
        Iterator it3 = arrayList6.iterator();
        while (it3.hasNext()) {
            arrayList11.add(m66484b((List) it3.next()));
        }
        ArrayList arrayList12 = new ArrayList();
        for (Object obj7 : arrayList11) {
            if (!((List) obj7).isEmpty()) {
                arrayList12.add(obj7);
            }
        }
        return new CpuInfo(CollectionsKt.m151054A(arrayList12), arrayList9);
    }

    /* JADX INFO: renamed from: b */
    private static final List m66484b(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (m66486d((Pair) obj)) {
                break;
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private static final List m66485c(List list) {
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        for (Object obj : list) {
            if (z2) {
                arrayList.add(obj);
            } else if (m66486d((Pair) obj)) {
                arrayList.add(obj);
                z2 = true;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m66486d(Pair pair) {
        if (!Intrinsics.m151739e(pair.m150681e(), "processor")) {
            return false;
        }
        CharSequence charSequence = (CharSequence) pair.m150682f();
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            if (!Character.isDigit(charSequence.charAt(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    private static final Pair m66487e(String str) {
        String strSubstring;
        String strSubstring2;
        List listO0 = StringsKt.m157995O0(str, new String[]{StringUtils.PROCESS_POSTFIX_DELIMITER}, false, 2, 2, null);
        if (listO0.size() != 2) {
            listO0 = null;
        }
        if (listO0 == null) {
            return null;
        }
        List<String> list = listO0;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (String str2 : list) {
            int length = str2.length();
            int i3 = 0;
            while (true) {
                strSubstring = "";
                if (i3 >= length) {
                    strSubstring2 = "";
                    break;
                }
                if (!CharsKt.m157862c(str2.charAt(i3))) {
                    strSubstring2 = str2.substring(i3);
                    Intrinsics.m151743i(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    break;
                }
                i3++;
            }
            for (int iE0 = StringsKt.m158023e0(strSubstring2); -1 < iE0; iE0--) {
                if (!CharsKt.m157862c(strSubstring2.charAt(iE0))) {
                    strSubstring = strSubstring2.substring(0, iE0 + 1);
                    Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    break;
                }
            }
            arrayList.add(strSubstring);
        }
        return TuplesKt.m150704a(arrayList.get(0), arrayList.get(1));
    }
}
