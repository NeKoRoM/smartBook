package androidx.compose.material3.carousel;

import androidx.collection.FloatList;
import androidx.collection.FloatListKt;
import androidx.collection.MutableFloatList;
import androidx.compose.p005ui.util.MathHelpersKt;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\n\u001a%\u0010\u0005\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\u0006\u001a5\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a5\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u001a?\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a7\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"\u001a'\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020\u0003H\u0002¢\u0006\u0004\b'\u0010(\u001a/\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120)*\b\u0012\u0004\u0012\u00020\u00120)2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010+\u001a7\u00101\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0003H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, m150671d2 = {"", "Landroidx/compose/material3/carousel/KeylineList;", "startKeylineSteps", "", "beforeContentPadding", C13832nb.f102296q, "(Ljava/util/List;F)F", "endKeylineSteps", "afterContentPadding", CampaignEx.JSON_KEY_AD_K, "defaultKeylines", "carouselMainAxisSize", "itemSpacing", "m", "(Landroidx/compose/material3/carousel/KeylineList;FFF)Ljava/util/List;", "j", "from", "contentPadding", "Landroidx/compose/material3/carousel/Keyline;", "pivot", "", "pivotIndex", "i", "(Landroidx/compose/material3/carousel/KeylineList;FFFLandroidx/compose/material3/carousel/Keyline;I)Landroidx/compose/material3/carousel/KeylineList;", "srcIndex", "dstIndex", "r", "(Landroidx/compose/material3/carousel/KeylineList;IIFF)Landroidx/compose/material3/carousel/KeylineList;", "totalShiftDistance", "steps", "", "isShiftingLeft", "Landroidx/collection/FloatList;", "o", "(FLjava/util/List;Z)Landroidx/collection/FloatList;", "stepsCount", "shiftPoint", "interpolation", "Landroidx/compose/material3/carousel/ShiftPointRange;", "l", "(ILandroidx/collection/FloatList;F)Landroidx/compose/material3/carousel/ShiftPointRange;", "", CampaignEx.JSON_KEY_AD_Q, "(Ljava/util/List;II)Ljava/util/List;", "outputMin", "outputMax", "inputMin", "inputMax", "value", TtmlNode.TAG_P, "(FFFFF)F", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StrategyKt {
    /* JADX INFO: renamed from: i */
    private static final KeylineList m13609i(final KeylineList keylineList, float f3, float f4, float f5, Keyline keyline, int i3) {
        ArrayList arrayList = new ArrayList(keylineList.size());
        int size = keylineList.size();
        for (int i4 = 0; i4 < size; i4++) {
            Keyline keyline2 = keylineList.get(i4);
            if (!keyline2.getIsAnchor()) {
                arrayList.add(keyline2);
            }
        }
        final float size2 = f5 / arrayList.size();
        KeylineList keylineListM13567b = KeylineListKt.m13567b(f3, f4, i3, (keyline.getOffset() - (size2 / 2.0f)) + f5, new Function1<KeylineListScope, Unit>() { // from class: androidx.compose.material3.carousel.StrategyKt$createShiftedKeylineListForContentPadding$newKeylines$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m13619b(KeylineListScope keylineListScope) {
                KeylineList keylineList2 = keylineList;
                float f6 = size2;
                int size3 = keylineList2.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    Keyline keyline3 = keylineList2.get(i5);
                    keylineListScope.mo13571a(keyline3.getSize() - Math.abs(f6), keyline3.getIsAnchor());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13619b((KeylineListScope) obj);
                return Unit.f175455a;
            }
        });
        ArrayList arrayList2 = new ArrayList(keylineListM13567b.size());
        int size3 = keylineListM13567b.size();
        for (int i5 = 0; i5 < size3; i5++) {
            arrayList2.add(Keyline.m13534b(keylineListM13567b.get(i5), 0.0f, 0.0f, keylineList.get(i5).getUnadjustedOffset(), false, false, false, 0.0f, 123, null));
        }
        return new KeylineList(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final List m13610j(KeylineList keylineList, float f3, float f4, float f5) {
        if (keylineList.isEmpty()) {
            return CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(keylineList);
        if (keylineList.m13546C(f3)) {
            if (f5 != 0.0f) {
                arrayList.add(m13609i(keylineList, f3, f4, -f5, keylineList.m13558o(), keylineList.getLastFocalIndex()));
            }
            return arrayList;
        }
        int lastFocalIndex = keylineList.getLastFocalIndex();
        int lastNonAnchorIndex = keylineList.getLastNonAnchorIndex();
        int i3 = lastNonAnchorIndex - lastFocalIndex;
        if (i3 <= 0 && keylineList.m13558o().getCutoff() > 0.0f) {
            arrayList.add(m13618r(keylineList, 0, 0, f3, f4));
            return arrayList;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            KeylineList keylineList2 = (KeylineList) CollectionsKt.m151093G0(arrayList);
            int i5 = lastNonAnchorIndex - i4;
            arrayList.add(m13618r(keylineList2, keylineList.getLastNonAnchorIndex(), i5 < CollectionsKt.m151044p(keylineList) ? keylineList2.m13547D(keylineList.get(i5 + 1).getSize()) + 1 : 0, f3, f4));
        }
        if (f5 != 0.0f) {
            arrayList.set(CollectionsKt.m151044p(arrayList), m13609i((KeylineList) CollectionsKt.m151093G0(arrayList), f3, f4, -f5, ((KeylineList) CollectionsKt.m151093G0(arrayList)).m13558o(), ((KeylineList) CollectionsKt.m151093G0(arrayList)).getLastFocalIndex()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final float m13611k(List list, float f3) {
        if (list.isEmpty()) {
            return 0.0f;
        }
        return Math.max(((Keyline) CollectionsKt.m151093G0((List) CollectionsKt.m151148u0(list))).getUnadjustedOffset() - ((Keyline) CollectionsKt.m151093G0((List) CollectionsKt.m151093G0(list))).getUnadjustedOffset(), f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final ShiftPointRange m13612l(int i3, FloatList floatList, float f3) {
        float fM2223a = floatList.m2223a(0);
        Iterator<Integer> it = RangesKt.m151920u(1, i3).iterator();
        while (it.hasNext()) {
            int iMo2657a = ((IntIterator) it).mo2657a();
            float fM2223a2 = floatList.m2223a(iMo2657a);
            if (f3 <= fM2223a2) {
                return new ShiftPointRange(iMo2657a - 1, iMo2657a, m13616p(0.0f, 1.0f, fM2223a, fM2223a2, f3));
            }
            fM2223a = fM2223a2;
        }
        return new ShiftPointRange(0, 0, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final List m13613m(KeylineList keylineList, float f3, float f4, float f5) {
        if (keylineList.isEmpty()) {
            return CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(keylineList);
        if (keylineList.m13545B()) {
            if (f5 != 0.0f) {
                arrayList.add(m13609i(keylineList, f3, f4, f5, keylineList.m13552h(), keylineList.getFirstFocalIndex()));
            }
            return arrayList;
        }
        int firstNonAnchorIndex = keylineList.getFirstNonAnchorIndex();
        int firstFocalIndex = keylineList.getFirstFocalIndex() - firstNonAnchorIndex;
        if (firstFocalIndex <= 0 && keylineList.m13552h().getCutoff() > 0.0f) {
            arrayList.add(m13618r(keylineList, 0, 0, f3, f4));
            return arrayList;
        }
        for (int i3 = 0; i3 < firstFocalIndex; i3++) {
            KeylineList keylineList2 = (KeylineList) CollectionsKt.m151093G0(arrayList);
            int i4 = firstNonAnchorIndex + i3;
            int iP = CollectionsKt.m151044p(keylineList);
            if (i4 > 0) {
                iP = keylineList2.m13550f(keylineList.get(i4 - 1).getSize()) - 1;
            }
            arrayList.add(m13618r(keylineList2, keylineList.getFirstNonAnchorIndex(), iP, f3, f4));
        }
        if (f5 != 0.0f) {
            arrayList.set(CollectionsKt.m151044p(arrayList), m13609i((KeylineList) CollectionsKt.m151093G0(arrayList), f3, f4, f5, ((KeylineList) CollectionsKt.m151093G0(arrayList)).m13552h(), ((KeylineList) CollectionsKt.m151093G0(arrayList)).getFirstFocalIndex()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final float m13614n(List list, float f3) {
        if (list.isEmpty()) {
            return 0.0f;
        }
        return Math.max(((Keyline) CollectionsKt.m151148u0((List) CollectionsKt.m151093G0(list))).getUnadjustedOffset() - ((Keyline) CollectionsKt.m151148u0((List) CollectionsKt.m151148u0(list))).getUnadjustedOffset(), f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final FloatList m13615o(float f3, List list, boolean z2) {
        MutableFloatList mutableFloatListM2225a = FloatListKt.m2225a(0.0f);
        if (f3 == 0.0f || list.isEmpty()) {
            return mutableFloatListM2225a;
        }
        IntRange intRangeU = RangesKt.m151920u(1, list.size());
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(intRangeU, 10));
        Iterator<Integer> it = intRangeU.iterator();
        while (it.hasNext()) {
            int iMo2657a = ((IntIterator) it).mo2657a();
            int i3 = iMo2657a - 1;
            KeylineList keylineList = (KeylineList) list.get(i3);
            KeylineList keylineList2 = (KeylineList) list.get(iMo2657a);
            arrayList.add(Boolean.valueOf(mutableFloatListM2225a.m2353d(iMo2657a == CollectionsKt.m151044p(list) ? 1.0f : mutableFloatListM2225a.m2223a(i3) + ((z2 ? ((Keyline) CollectionsKt.m151148u0(keylineList2)).getUnadjustedOffset() - ((Keyline) CollectionsKt.m151148u0(keylineList)).getUnadjustedOffset() : ((Keyline) CollectionsKt.m151093G0(keylineList)).getUnadjustedOffset() - ((Keyline) CollectionsKt.m151093G0(keylineList2)).getUnadjustedOffset()) / f3))));
        }
        return mutableFloatListM2225a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final float m13616p(float f3, float f4, float f5, float f6, float f7) {
        if (f7 <= f5) {
            return f3;
        }
        return f7 >= f6 ? f4 : MathHelpersKt.m23731b(f3, f4, (f7 - f5) / (f6 - f5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final List m13617q(List list, int i3, int i4) {
        Keyline keyline = (Keyline) list.get(i3);
        list.remove(i3);
        list.add(i4, keyline);
        return list;
    }

    /* JADX INFO: renamed from: r */
    private static final KeylineList m13618r(final KeylineList keylineList, final int i3, final int i4, float f3, float f4) {
        int i5 = i3 > i4 ? 1 : -1;
        return KeylineListKt.m13567b(f3, f4, keylineList.getPivotIndex() + i5, keylineList.m13562x().getOffset() + (((keylineList.get(i3).getSize() - keylineList.get(i3).getCutoff()) + f4) * i5), new Function1<KeylineListScope, Unit>() { // from class: androidx.compose.material3.carousel.StrategyKt$moveKeylineAndCreateShiftedKeylineList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m13620b(KeylineListScope keylineListScope) {
                List listM13617q = StrategyKt.m13617q(CollectionsKt.m151143r1(keylineList), i3, i4);
                int size = listM13617q.size();
                for (int i6 = 0; i6 < size; i6++) {
                    Keyline keyline = (Keyline) listM13617q.get(i6);
                    keylineListScope.mo13571a(keyline.getSize(), keyline.getIsAnchor());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13620b((KeylineListScope) obj);
                return Unit.f175455a;
            }
        });
    }
}
