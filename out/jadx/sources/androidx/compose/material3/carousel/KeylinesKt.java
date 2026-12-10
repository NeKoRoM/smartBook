package androidx.compose.material3.carousel;

import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u001aK\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a/\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Landroidx/compose/ui/unit/Density;", "density", "", "carouselMainAxisSize", "preferredItemSize", "itemSpacing", "", "itemCount", "minSmallItemSize", "maxSmallItemSize", "Landroidx/compose/material3/carousel/KeylineList;", "c", "(Landroidx/compose/ui/unit/Density;FFFIFF)Landroidx/compose/material3/carousel/KeylineList;", "leftAnchorSize", "rightAnchorSize", "Landroidx/compose/material3/carousel/Arrangement;", "arrangement", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FFFFLandroidx/compose/material3/carousel/Arrangement;)Landroidx/compose/material3/carousel/KeylineList;", "itemSize", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/unit/Density;FFF)Landroidx/compose/material3/carousel/KeylineList;", "minimumMediumSize", "largeItemSize", "remainingSpace", "a", "(FFF)F", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KeylinesKt {
    /* JADX INFO: renamed from: a */
    private static final float m13582a(float f3, float f4, float f5) {
        float fMax = Math.max(1.5f * f5, f3);
        float f6 = f4 * 0.85f;
        return fMax > f6 ? Math.max(f6, f5 * 1.2f) : fMax;
    }

    /* JADX INFO: renamed from: b */
    public static final KeylineList m13583b(float f3, float f4, final float f5, final float f6, final Arrangement arrangement) {
        return KeylineListKt.m13568c(f3, f4, CarouselAlignment.INSTANCE.m13488c(), new Function1<KeylineListScope, Unit>() { // from class: androidx.compose.material3.carousel.KeylinesKt$createLeftAlignedKeylineList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m13586b(KeylineListScope keylineListScope) {
                keylineListScope.mo13571a(f5, true);
                int largeCount = arrangement.getLargeCount();
                Arrangement arrangement2 = arrangement;
                for (int i3 = 0; i3 < largeCount; i3++) {
                    AbstractC1312a.m13621a(keylineListScope, arrangement2.getLargeSize(), false, 2, null);
                }
                int mediumCount = arrangement.getMediumCount();
                Arrangement arrangement3 = arrangement;
                for (int i4 = 0; i4 < mediumCount; i4++) {
                    AbstractC1312a.m13621a(keylineListScope, arrangement3.getMediumSize(), false, 2, null);
                }
                int smallCount = arrangement.getSmallCount();
                Arrangement arrangement4 = arrangement;
                for (int i5 = 0; i5 < smallCount; i5++) {
                    AbstractC1312a.m13621a(keylineListScope, arrangement4.getSmallSize(), false, 2, null);
                }
                keylineListScope.mo13571a(f6, true);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m13586b((KeylineListScope) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static final KeylineList m13584c(Density density, float f3, float f4, float f5, int i3, float f6, float f7) {
        if (f3 == 0.0f || f4 == 0.0f) {
            return KeylineListKt.m13566a();
        }
        int[] iArr = {1};
        int[] iArr2 = {1, 0};
        float fMin = Math.min(f4, f3);
        float fL = RangesKt.m151911l(fMin / 3.0f, f6, f7);
        float f8 = (fMin + fL) / 2.0f;
        int[] iArr3 = f3 < ((float) 2) * f6 ? new int[]{0} : iArr;
        int iMax = Math.max(1, (int) Math.floor(((f3 - (ArraysKt.m150963Z0(iArr2) * f8)) - (ArraysKt.m150963Z0(iArr3) * f7)) / fMin));
        int iCeil = (int) Math.ceil(f3 / fMin);
        int i4 = (iCeil - iMax) + 1;
        int[] iArr4 = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            iArr4[i5] = iCeil - i5;
        }
        float fMo4383D1 = density.mo4383D1(CarouselDefaults.f21983a.m13489a());
        Arrangement arrangementM13476b = Arrangement.INSTANCE.m13476b(f3, f5, fL, f6, f7, iArr3, f8, iArr2, fMin, iArr4);
        if (arrangementM13476b != null && arrangementM13476b.m13473j() > i3) {
            int smallCount = arrangementM13476b.getSmallCount();
            int mediumCount = arrangementM13476b.getMediumCount();
            for (int iM13473j = arrangementM13476b.m13473j() - i3; iM13473j > 0; iM13473j--) {
                if (smallCount > 0) {
                    smallCount--;
                } else if (mediumCount > 1) {
                    mediumCount--;
                }
            }
            arrangementM13476b = Arrangement.INSTANCE.m13476b(f3, f5, fL, f6, f7, new int[]{smallCount}, f8, new int[]{mediumCount}, fMin, iArr4);
        }
        return arrangementM13476b == null ? KeylineListKt.m13566a() : m13583b(f3, f5, fMo4383D1, fMo4383D1, arrangementM13476b);
    }

    /* JADX INFO: renamed from: d */
    public static final KeylineList m13585d(Density density, float f3, float f4, float f5) {
        if (f3 == 0.0f || f4 == 0.0f) {
            return KeylineListKt.m13566a();
        }
        float fMin = Math.min(f4 + f5, f3);
        int iMax = Math.max(1, (int) Math.floor(f3 / fMin));
        float f6 = f3 - (iMax * fMin);
        int i3 = f6 > 0.0f ? 1 : 0;
        float fMo4383D1 = density.mo4383D1(CarouselDefaults.f21983a.m13489a());
        float fM13582a = m13582a(fMo4383D1, fMin, f6);
        return m13583b(f3, f5, Math.max(Math.min(fMo4383D1, f4), fM13582a * 0.5f), fMo4383D1, new Arrangement(0, 0.0f, 0, fM13582a, i3, fMin, iMax));
    }
}
