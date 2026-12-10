package ru.yoomoney.sdk.kassa.payments.paymentOptionInfo;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionInfo.b */
/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class C27617b {

    /* JADX INFO: renamed from: a */
    public static final IntRange f193450a = new IntRange(0, 9);

    /* JADX INFO: renamed from: b */
    public static final IntRange f193451b = new IntRange(13, 19);

    /* JADX INFO: renamed from: a */
    public static final boolean m167109a(String str) {
        Intrinsics.m151744j(str, "<this>");
        ArrayList arrayList = new ArrayList(str.length());
        for (int i3 = 0; i3 < str.length(); i3++) {
            arrayList.add(Integer.valueOf(Character.getNumericValue(str.charAt(i3))));
        }
        IntRange intRange = f193451b;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int size = arrayList.size();
        if (first > size || size > last) {
            return false;
        }
        IntRange intRange2 = f193450a;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!intRange2.m151882m(((Number) it.next()).intValue())) {
                    return false;
                }
            }
        }
        return SequencesKt.m157803K(SequencesKt.m157797E(CollectionsKt.m151120g0(CollectionsKt.m151078W(arrayList)), C27616a.f193449g)) % 10 == 0;
    }
}
