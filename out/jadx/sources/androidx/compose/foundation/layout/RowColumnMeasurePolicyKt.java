package androidx.compose.foundation.layout;

import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0087\u0001\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "arrangementSpacingInt", "Landroidx/compose/ui/layout/MeasureScope;", "measureScope", "", "Landroidx/compose/ui/layout/Measurable;", "measurables", "", "Landroidx/compose/ui/layout/Placeable;", "placeables", "startIndex", "endIndex", "", "crossAxisOffset", "currentLineIndex", "Landroidx/compose/ui/layout/MeasureResult;", "a", "(Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;IIIIILandroidx/compose/ui/layout/MeasureScope;Ljava/util/List;[Landroidx/compose/ui/layout/Placeable;II[II)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RowColumnMeasurePolicyKt {
    /* JADX INFO: renamed from: a */
    public static final MeasureResult m5421a(RowColumnMeasurePolicy rowColumnMeasurePolicy, int i3, int i4, int i5, int i6, int i7, MeasureScope measureScope, List list, Placeable[] placeableArr, int i8, int i9, int[] iArr, int i10) {
        int[] iArr2;
        int[] iArr3;
        float f3;
        String str;
        long j3;
        String str2;
        String str3;
        long j4;
        String str4;
        String str5;
        int i11;
        RowColumnMeasurePolicy rowColumnMeasurePolicy2;
        int i12;
        int iM;
        int i13;
        float f4;
        String str6;
        String str7;
        int i14;
        String str8;
        String str9;
        int i15;
        String str10;
        String str11;
        long j5;
        FlowLayoutData flowLayoutData;
        String str12;
        String str13;
        String str14;
        long j6;
        String str15;
        int i16;
        float f5;
        String str16;
        int iMax;
        int i17;
        int[] iArr4;
        FlowLayoutData flowLayoutData2;
        List list2 = list;
        int i18 = i9;
        int i19 = i18 - i8;
        int[] iArr5 = new int[i19];
        int i20 = i8;
        long j7 = i7;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        float f6 = 0.0f;
        boolean z2 = false;
        while (true) {
            Integer numValueOf = null;
            iArr2 = iArr5;
            if (i20 >= i18) {
                break;
            }
            int i25 = i24;
            Measurable measurable = (Measurable) list2.get(i20);
            RowColumnParentData rowColumnParentDataM5417c = RowColumnImplKt.m5417c(measurable);
            float fM5419e = RowColumnImplKt.m5419e(rowColumnParentDataM5417c);
            z2 = z2 || RowColumnImplKt.m5420f(rowColumnParentDataM5417c);
            if (fM5419e > 0.0f) {
                float f7 = f6 + fM5419e;
                i23++;
                i20 = i20;
                j7 = j7;
                iArr4 = iArr2;
                i19 = i19;
                f6 = f7;
            } else {
                if (i6 != Integer.MAX_VALUE && rowColumnParentDataM5417c != null && (flowLayoutData2 = rowColumnParentDataM5417c.getFlowLayoutData()) != null) {
                    numValueOf = Integer.valueOf(Math.round(flowLayoutData2.getFillCrossAxisFraction() * i6));
                }
                int i26 = i5 - i22;
                Placeable placeableMo19637f0 = placeableArr[i20];
                if (placeableMo19637f0 == null) {
                    placeableMo19637f0 = measurable.mo19637f0(AbstractC0723d.m5682a(rowColumnMeasurePolicy, 0, numValueOf != null ? numValueOf.intValue() : 0, i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : RangesKt.m151903d(i26, 0), numValueOf != null ? numValueOf.intValue() : i6, false, 16, null));
                }
                int iMo5103h = rowColumnMeasurePolicy.mo5103h(placeableMo19637f0);
                int iMo5102e = rowColumnMeasurePolicy.mo5102e(placeableMo19637f0);
                iArr4 = iArr2;
                iArr4[i20 - i8] = iMo5103h;
                int iMin = Math.min(i7, RangesKt.m151903d(i26 - iMo5103h, 0));
                i22 = iMo5103h + iMin + i22;
                int iMax2 = Math.max(i25, iMo5102e);
                placeableArr[i20] = placeableMo19637f0;
                i25 = iMax2;
                i21 = iMin;
                i23 = i23;
            }
            i20++;
            iArr5 = iArr4;
            f6 = f6;
            i19 = i19;
            i24 = i25;
            j7 = j7;
        }
        int i27 = i22;
        int i28 = i23;
        int i29 = i24;
        long j8 = j7;
        int i30 = i19;
        float f8 = f6;
        if (i28 == 0) {
            i12 = i27 - i21;
            iArr3 = iArr2;
            i11 = i3;
            i13 = i29;
            iM = 0;
            rowColumnMeasurePolicy2 = rowColumnMeasurePolicy;
        } else {
            int i31 = i5 != Integer.MAX_VALUE ? i5 : i3;
            iArr3 = iArr2;
            long j9 = j8 * ((long) (i28 - 1));
            long jE = RangesKt.m151904e(((long) (i31 - i27)) - j9, 0L);
            float f9 = jE / f8;
            int i32 = i8;
            long jRound = jE;
            while (true) {
                f3 = f8;
                str = "arrangementSpacingTotal ";
                j3 = jE;
                str2 = "fixedSpace ";
                str3 = "weightChildrenCount ";
                j4 = j9;
                str4 = "targetSpace ";
                str5 = "mainAxisMin ";
                if (i32 >= i18) {
                    break;
                }
                float fM5419e2 = RowColumnImplKt.m5419e(RowColumnImplKt.m5417c((Measurable) list2.get(i32)));
                float f10 = f9 * fM5419e2;
                try {
                    jRound -= (long) Math.round(f10);
                    i32++;
                    list2 = list;
                    i18 = i9;
                    f8 = f3;
                    jE = j3;
                    j9 = j4;
                } catch (IllegalArgumentException e3) {
                    throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax " + i5 + "mainAxisMin " + i3 + "targetSpace " + i31 + "arrangementSpacingPx " + j8 + "weightChildrenCount " + i28 + "fixedSpace " + i27 + "arrangementSpacingTotal " + j4 + "remainingToTarget " + j3 + "totalWeight " + f3 + "weightUnitSpace " + f9 + "itemWeight " + fM5419e2 + "weightedSize " + f10).initCause(e3);
                }
            }
            i11 = i3;
            String str17 = "weightedSize ";
            String str18 = "weightUnitSpace ";
            float f11 = f3;
            String str19 = "totalWeight ";
            long j10 = j3;
            String str20 = "remainingToTarget ";
            long j11 = j4;
            long j12 = j8;
            int i33 = i29;
            int i34 = 0;
            int i35 = i8;
            while (i35 < i9) {
                if (placeableArr[i35] == null) {
                    Measurable measurable2 = (Measurable) list.get(i35);
                    RowColumnParentData rowColumnParentDataM5417c2 = RowColumnImplKt.m5417c(measurable2);
                    float fM5419e3 = RowColumnImplKt.m5419e(rowColumnParentDataM5417c2);
                    String str21 = str4;
                    String str22 = str17;
                    Integer numValueOf2 = (i6 == Integer.MAX_VALUE || rowColumnParentDataM5417c2 == null || (flowLayoutData = rowColumnParentDataM5417c2.getFlowLayoutData()) == null) ? null : Integer.valueOf(Math.round(flowLayoutData.getFillCrossAxisFraction() * i6));
                    if (fM5419e3 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables");
                    }
                    int iB = MathKt.m151829b(jRound);
                    int i36 = i28;
                    int i37 = i27;
                    jRound -= (long) iB;
                    float f12 = f9 * fM5419e3;
                    float f13 = f9;
                    int iMax3 = Math.max(0, Math.round(f12) + iB);
                    try {
                        int i38 = (!RowColumnImplKt.m5416b(rowColumnParentDataM5417c2) || iMax3 == Integer.MAX_VALUE) ? 0 : iMax3;
                        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : 0;
                        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : i6;
                        f5 = f13;
                        str14 = str21;
                        j6 = j11;
                        str15 = str5;
                        int i39 = iIntValue;
                        i16 = i36;
                        i14 = i37;
                        str13 = str3;
                        str16 = str;
                        str12 = str2;
                        j5 = j12;
                        try {
                            Placeable placeableMo19637f1 = measurable2.mo19637f0(rowColumnMeasurePolicy.mo5104j(i38, i39, iMax3, iIntValue2, true));
                            int iMo5103h2 = rowColumnMeasurePolicy.mo5103h(placeableMo19637f1);
                            int iMo5102e2 = rowColumnMeasurePolicy.mo5102e(placeableMo19637f1);
                            iArr3[i35 - i8] = iMo5103h2;
                            i34 += iMo5103h2;
                            int iMax4 = Math.max(i33, iMo5102e2);
                            placeableArr[i35] = placeableMo19637f1;
                            str10 = str12;
                            i33 = iMax4;
                            str6 = str13;
                            str11 = str16;
                            str7 = str22;
                            f4 = f5;
                            j11 = j6;
                            str8 = str14;
                            str9 = str15;
                            i15 = i16;
                        } catch (IllegalArgumentException e4) {
                            e = e4;
                            throw new IllegalArgumentException("This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax " + i5 + str15 + i11 + str14 + i31 + "arrangementSpacingPx " + j5 + str13 + i16 + str12 + i14 + str16 + j6 + str20 + j10 + str19 + f11 + str18 + f5 + "weight " + fM5419e3 + str22 + f12 + "crossAxisDesiredSize " + numValueOf2 + "remainderUnit " + iB + "childMainAxisSize " + iMax3).initCause(e);
                        }
                    } catch (IllegalArgumentException e5) {
                        e = e5;
                        str12 = str2;
                        str13 = str3;
                        str14 = str21;
                        j6 = j11;
                        str15 = str5;
                        i14 = i37;
                        i16 = i36;
                        f5 = f13;
                        j5 = j12;
                        str16 = str;
                    }
                } else {
                    f4 = f9;
                    str6 = str3;
                    str7 = str17;
                    i14 = i27;
                    str8 = str4;
                    int i40 = i28;
                    str9 = str5;
                    String str23 = str;
                    i15 = i40;
                    long j13 = j12;
                    str10 = str2;
                    str11 = str23;
                    j5 = j13;
                }
                i35++;
                f11 = f11;
                str5 = str9;
                str4 = str8;
                i28 = i15;
                i27 = i14;
                f9 = f4;
                str17 = str7;
                j10 = j10;
                str18 = str18;
                str19 = str19;
                str20 = str20;
                str = str11;
                long j14 = j5;
                str3 = str6;
                str2 = str10;
                j12 = j14;
            }
            rowColumnMeasurePolicy2 = rowColumnMeasurePolicy;
            i12 = i27;
            iM = RangesKt.m151912m((int) (((long) i34) + j11), 0, i5 - i12);
            i13 = i33;
        }
        if (z2) {
            int iMax5 = 0;
            iMax = 0;
            for (int i41 = i8; i41 < i9; i41++) {
                Placeable placeable = placeableArr[i41];
                Intrinsics.m151741g(placeable);
                CrossAxisAlignment crossAxisAlignmentM5415a = RowColumnImplKt.m5415a(RowColumnImplKt.m5418d(placeable));
                Integer numMo5142b = crossAxisAlignmentM5415a != null ? crossAxisAlignmentM5415a.mo5142b(placeable) : null;
                if (numMo5142b != null) {
                    int iIntValue3 = numMo5142b.intValue();
                    int iMo5102e3 = rowColumnMeasurePolicy2.mo5102e(placeable);
                    iMax5 = Math.max(iMax5, iIntValue3 != Integer.MIN_VALUE ? numMo5142b.intValue() : 0);
                    if (iIntValue3 == Integer.MIN_VALUE) {
                        iIntValue3 = iMo5102e3;
                    }
                    iMax = Math.max(iMax, iMo5102e3 - iIntValue3);
                }
            }
            i17 = iMax5;
        } else {
            iMax = 0;
            i17 = 0;
        }
        int iMax6 = Math.max(RangesKt.m151903d(i12 + iM, 0), i11);
        int iMax7 = Math.max(i13, Math.max(i4, iMax + i17));
        int[] iArr6 = new int[i30];
        for (int i42 = 0; i42 < i30; i42++) {
            iArr6[i42] = 0;
        }
        rowColumnMeasurePolicy2.mo5105k(iMax6, iArr3, iArr6, measureScope);
        return rowColumnMeasurePolicy.mo5106m(placeableArr, measureScope, i17, iArr6, iMax6, iMax7, iArr, i10, i8, i9);
    }
}
