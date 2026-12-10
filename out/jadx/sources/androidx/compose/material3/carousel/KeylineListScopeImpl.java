package androidx.compose.material3.carousel;

import androidx.compose.animation.AbstractC0536a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J[\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010!\u001a\u00020 2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J(\u0010%\u001a\u00020 2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010$\u001a\u00020#ø\u0001\u0000¢\u0006\u0004\b%\u0010&R\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010'R\u0016\u0010)\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010(R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010'R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010(R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m150671d2 = {"Landroidx/compose/material3/carousel/KeylineListScopeImpl;", "Landroidx/compose/material3/carousel/KeylineListScope;", "<init>", "()V", "", "e", "()I", "pivotIndex", "", "pivotOffset", "firstFocalIndex", "lastFocalIndex", "itemMainAxisSize", "carouselMainAxisSize", "itemSpacing", "", "Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;", "tmpKeylines", "Landroidx/compose/material3/carousel/Keyline;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IFIIFFFLjava/util/List;)Ljava/util/List;", "size", "offset", "", "f", "(FF)Z", "g", "(FFF)Z", "isAnchor", "", "a", "(FZ)V", "Landroidx/compose/material3/carousel/KeylineList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FFIF)Landroidx/compose/material3/carousel/KeylineList;", "Landroidx/compose/material3/carousel/CarouselAlignment;", "carouselAlignment", "c", "(FFI)Landroidx/compose/material3/carousel/KeylineList;", "I", "F", "focalItemSize", "", "Ljava/util/List;", "TmpKeyline", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class KeylineListScopeImpl implements KeylineListScope {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private float focalItemSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private float pivotOffset;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int firstFocalIndex = -1;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int pivotIndex = -1;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List tmpKeylines = new ArrayList();

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;", "", "", "size", "", "isAnchor", "<init>", "(FZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "F", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final /* data */ class TmpKeyline {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final float size;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final boolean isAnchor;

        public TmpKeyline(float f3, boolean z2) {
            this.size = f3;
            this.isAnchor = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final float getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsAnchor() {
            return this.isAnchor;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TmpKeyline)) {
                return false;
            }
            TmpKeyline tmpKeyline = (TmpKeyline) other;
            return Float.compare(this.size, tmpKeyline.size) == 0 && this.isAnchor == tmpKeyline.isAnchor;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.size) * 31) + AbstractC0536a.m3176a(this.isAnchor);
        }

        public String toString() {
            return "TmpKeyline(size=" + this.size + ", isAnchor=" + this.isAnchor + ')';
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0055  */
    /* JADX WARN: Code duplicated, block: B:18:0x0089  */
    /* JADX WARN: Code duplicated, block: B:20:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:31:0x0102  */
    /* JADX WARN: Code duplicated, block: B:33:0x0124  */
    /* JADX WARN: Code duplicated, block: B:34:0x012e  */
    /* JADX WARN: Code duplicated, block: B:39:0x013d  */
    /* JADX INFO: renamed from: b */
    private final List m13572b(int pivotIndex, float pivotOffset, int firstFocalIndex, int lastFocalIndex, float itemMainAxisSize, float carouselMainAxisSize, float itemSpacing, List tmpKeylines) {
        float f3;
        float size;
        boolean z2;
        float f4;
        float f5;
        float size2;
        Iterator<Integer> it;
        float f6;
        float size3;
        Iterator<Integer> it2;
        float f7;
        int iMo2657a;
        TmpKeyline tmpKeyline;
        float size4;
        float size5;
        boolean z3;
        int iMo2657a2;
        TmpKeyline tmpKeyline2;
        float size6;
        float fAbs;
        boolean z4;
        TmpKeyline tmpKeyline3 = (TmpKeyline) tmpKeylines.get(pivotIndex);
        ArrayList arrayList = new ArrayList();
        if (!m13574f(tmpKeyline3.getSize(), pivotOffset)) {
            if (m13575g(tmpKeyline3.getSize(), pivotOffset, carouselMainAxisSize)) {
                size = ((tmpKeyline3.getSize() / 2) + pivotOffset) - carouselMainAxisSize;
            } else {
                f3 = 0.0f;
            }
            float size7 = tmpKeyline3.getSize();
            if (firstFocalIndex <= pivotIndex || pivotIndex > lastFocalIndex) {
                z2 = false;
            } else {
                z2 = true;
            }
            arrayList.add(new Keyline(size7, pivotOffset, pivotOffset, z2, tmpKeyline3.getIsAnchor(), true, f3));
            f4 = 2;
            f5 = itemMainAxisSize / f4;
            size2 = (pivotOffset - f5) - itemSpacing;
            it = RangesKt.m151917r(pivotIndex - 1, 0).iterator();
            f6 = size2;
            while (it.hasNext()) {
                iMo2657a2 = ((IntIterator) it).mo2657a();
                tmpKeyline2 = (TmpKeyline) tmpKeylines.get(iMo2657a2);
                size6 = size2 - (tmpKeyline2.getSize() / f4);
                float f8 = f6 - f5;
                if (m13574f(tmpKeyline2.getSize(), size6)) {
                    fAbs = Math.abs(size6 - (tmpKeyline2.getSize() / f4));
                } else {
                    fAbs = 0.0f;
                }
                float size8 = tmpKeyline2.getSize();
                if (firstFocalIndex <= iMo2657a2 || iMo2657a2 > lastFocalIndex) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                arrayList.add(0, new Keyline(size8, size6, f8, z4, tmpKeyline2.getIsAnchor(), false, fAbs));
                size2 -= tmpKeyline2.getSize() + itemSpacing;
                f6 -= itemMainAxisSize + itemSpacing;
            }
            size3 = pivotOffset + f5 + itemSpacing;
            it2 = RangesKt.m151920u(pivotIndex + 1, tmpKeylines.size()).iterator();
            f7 = size3;
            while (it2.hasNext()) {
                iMo2657a = ((IntIterator) it2).mo2657a();
                tmpKeyline = (TmpKeyline) tmpKeylines.get(iMo2657a);
                size4 = (tmpKeyline.getSize() / f4) + size3;
                float f9 = f7 + f5;
                if (m13575g(tmpKeyline.getSize(), size4, carouselMainAxisSize)) {
                    size5 = ((tmpKeyline.getSize() / f4) + size4) - carouselMainAxisSize;
                } else {
                    size5 = 0.0f;
                }
                float size9 = tmpKeyline.getSize();
                if (firstFocalIndex <= iMo2657a || iMo2657a > lastFocalIndex) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                arrayList.add(new Keyline(size9, size4, f9, z3, tmpKeyline.getIsAnchor(), false, size5));
                size3 += tmpKeyline.getSize() + itemSpacing;
                f7 += itemMainAxisSize + itemSpacing;
            }
            return arrayList;
        }
        size = pivotOffset - (tmpKeyline3.getSize() / 2);
        f3 = size;
        float size10 = tmpKeyline3.getSize();
        if (firstFocalIndex <= pivotIndex) {
            z2 = false;
        } else {
            z2 = false;
        }
        arrayList.add(new Keyline(size10, pivotOffset, pivotOffset, z2, tmpKeyline3.getIsAnchor(), true, f3));
        f4 = 2;
        f5 = itemMainAxisSize / f4;
        size2 = (pivotOffset - f5) - itemSpacing;
        it = RangesKt.m151917r(pivotIndex - 1, 0).iterator();
        f6 = size2;
        while (it.hasNext()) {
            iMo2657a2 = ((IntIterator) it).mo2657a();
            tmpKeyline2 = (TmpKeyline) tmpKeylines.get(iMo2657a2);
            size6 = size2 - (tmpKeyline2.getSize() / f4);
            float f10 = f6 - f5;
            if (m13574f(tmpKeyline2.getSize(), size6)) {
                fAbs = Math.abs(size6 - (tmpKeyline2.getSize() / f4));
            } else {
                fAbs = 0.0f;
            }
            float size11 = tmpKeyline2.getSize();
            if (firstFocalIndex <= iMo2657a2) {
                z4 = false;
            } else {
                z4 = false;
            }
            arrayList.add(0, new Keyline(size11, size6, f10, z4, tmpKeyline2.getIsAnchor(), false, fAbs));
            size2 -= tmpKeyline2.getSize() + itemSpacing;
            f6 -= itemMainAxisSize + itemSpacing;
        }
        size3 = pivotOffset + f5 + itemSpacing;
        it2 = RangesKt.m151920u(pivotIndex + 1, tmpKeylines.size()).iterator();
        f7 = size3;
        while (it2.hasNext()) {
            iMo2657a = ((IntIterator) it2).mo2657a();
            tmpKeyline = (TmpKeyline) tmpKeylines.get(iMo2657a);
            size4 = (tmpKeyline.getSize() / f4) + size3;
            float f11 = f7 + f5;
            if (m13575g(tmpKeyline.getSize(), size4, carouselMainAxisSize)) {
                size5 = ((tmpKeyline.getSize() / f4) + size4) - carouselMainAxisSize;
            } else {
                size5 = 0.0f;
            }
            float size12 = tmpKeyline.getSize();
            if (firstFocalIndex <= iMo2657a) {
                z3 = false;
            } else {
                z3 = false;
            }
            arrayList.add(new Keyline(size12, size4, f11, z3, tmpKeyline.getIsAnchor(), false, size5));
            size3 += tmpKeyline.getSize() + itemSpacing;
            f7 += itemMainAxisSize + itemSpacing;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    private final int m13573e() {
        int i3 = this.firstFocalIndex;
        while (i3 < CollectionsKt.m151044p(this.tmpKeylines)) {
            int i4 = i3 + 1;
            if (((TmpKeyline) this.tmpKeylines.get(i4)).getSize() != this.focalItemSize) {
                break;
            }
            i3 = i4;
        }
        return i3;
    }

    /* JADX INFO: renamed from: f */
    private final boolean m13574f(float size, float offset) {
        float f3 = size / 2;
        return offset - f3 < 0.0f && offset + f3 > 0.0f;
    }

    /* JADX INFO: renamed from: g */
    private final boolean m13575g(float size, float offset, float carouselMainAxisSize) {
        float f3 = size / 2;
        return offset - f3 < carouselMainAxisSize && offset + f3 > carouselMainAxisSize;
    }

    @Override // androidx.compose.material3.carousel.KeylineListScope
    /* JADX INFO: renamed from: a */
    public void mo13571a(float size, boolean isAnchor) {
        this.tmpKeylines.add(new TmpKeyline(size, isAnchor));
        if (size > this.focalItemSize) {
            this.firstFocalIndex = CollectionsKt.m151044p(this.tmpKeylines);
            this.focalItemSize = size;
        }
    }

    /* JADX INFO: renamed from: c */
    public final KeylineList m13576c(float carouselMainAxisSize, float itemSpacing, int carouselAlignment) {
        float f3;
        int iM13573e = m13573e();
        int i3 = this.firstFocalIndex;
        int i4 = iM13573e - i3;
        this.pivotIndex = i3;
        CarouselAlignment.Companion companion = CarouselAlignment.INSTANCE;
        if (CarouselAlignment.m13482f(carouselAlignment, companion.m13486a())) {
            float f4 = 0.0f;
            if (itemSpacing != 0.0f) {
                int i5 = i4 % 2;
                if (i5 + ((((i5 ^ 2) & ((-i5) | i5)) >> 31) & 2) != 0) {
                    f4 = itemSpacing / 2.0f;
                }
            }
            float f5 = 2;
            f3 = ((carouselMainAxisSize / f5) - ((this.focalItemSize / f5) * i4)) - f4;
        } else {
            f3 = CarouselAlignment.m13482f(carouselAlignment, companion.m13487b()) ? carouselMainAxisSize - (this.focalItemSize / 2) : this.focalItemSize / 2;
        }
        this.pivotOffset = f3;
        return new KeylineList(m13572b(this.pivotIndex, f3, this.firstFocalIndex, iM13573e, this.focalItemSize, carouselMainAxisSize, itemSpacing, this.tmpKeylines));
    }

    /* JADX INFO: renamed from: d */
    public final KeylineList m13577d(float carouselMainAxisSize, float itemSpacing, int pivotIndex, float pivotOffset) {
        return new KeylineList(m13572b(pivotIndex, pivotOffset, this.firstFocalIndex, m13573e(), this.focalItemSize, carouselMainAxisSize, itemSpacing, this.tmpKeylines));
    }
}
