package androidx.compose.material3.carousel;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes13.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u001fB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0014¨\u0006 "}, m150671d2 = {"Landroidx/compose/material3/carousel/Arrangement;", "", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "smallSize", "smallCount", "mediumSize", "mediumCount", "largeSize", "largeCount", "<init>", "(IFIFIFI)V", "", "i", "()Z", "targetLargeSize", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)F", "j", "()I", "a", "I", "F", "h", "()F", "c", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "e", "Companion", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Arrangement {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int priority;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float smallSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int smallCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float mediumSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int mediumCount;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float largeSize;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int largeCount;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jg\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J_\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"Landroidx/compose/material3/carousel/Arrangement$Companion;", "", "<init>", "()V", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "availableSpace", "itemSpacing", "smallCount", "smallSize", "minSmallSize", "maxSmallSize", "mediumCount", "mediumSize", "largeCount", "largeSize", "Landroidx/compose/material3/carousel/Arrangement;", "c", "(IFFIFFFIFIF)Landroidx/compose/material3/carousel/Arrangement;", "a", "(FIFII)F", "targetSmallSize", "", "smallCounts", "targetMediumSize", "mediumCounts", "targetLargeSize", "largeCounts", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FFFFF[IF[IF[I)Landroidx/compose/material3/carousel/Arrangement;", "MediumItemFlexPercentage", "F", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final float m13474a(float availableSpace, int smallCount, float smallSize, int mediumCount, int largeCount) {
            float f3 = mediumCount / 2.0f;
            return (availableSpace - ((smallCount + f3) * smallSize)) / (largeCount + f3);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0041  */
        /* JADX WARN: Code duplicated, block: B:14:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x0073  */
        /* JADX WARN: Code duplicated, block: B:24:0x007b  */
        /* JADX INFO: renamed from: c */
        private final Arrangement m13475c(int priority, float availableSpace, float itemSpacing, int smallCount, float smallSize, float minSmallSize, float maxSmallSize, int mediumCount, float mediumSize, int largeCount, float largeSize) {
            float fMax;
            float f3;
            float fM13474a;
            float f4;
            float f5;
            float fMin;
            float f6 = availableSpace - ((((largeCount + mediumCount) + smallCount) - 1) * itemSpacing);
            float fL = RangesKt.m151911l(smallSize, minSmallSize, maxSmallSize);
            float f7 = largeCount;
            float f8 = mediumCount;
            float f9 = smallCount;
            float f10 = f6 - (((largeSize * f7) + (mediumSize * f8)) + (fL * f9));
            if (smallCount <= 0 || f10 <= 0.0f) {
                if (smallCount > 0 && f10 < 0.0f) {
                    fMax = Math.max(f10 / f9, minSmallSize - fL);
                }
                if (smallCount > 0) {
                    f3 = fL;
                } else {
                    f3 = 0.0f;
                }
                fM13474a = m13474a(f6, smallCount, f3, mediumCount, largeCount);
                f4 = (fM13474a + f3) / 2.0f;
                if (mediumCount > 0 && fM13474a != largeSize) {
                    f5 = (largeSize - fM13474a) * f7;
                    fMin = Math.min(Math.abs(f5), 0.1f * f4 * f8);
                    if (f5 > 0.0f) {
                        f4 -= fMin / f8;
                        fM13474a += fMin / f7;
                    } else {
                        f4 += fMin / f8;
                        fM13474a -= fMin / f7;
                    }
                }
                return new Arrangement(priority, f3, smallCount, f4, mediumCount, fM13474a, largeCount);
            }
            fMax = Math.min(f10 / f9, maxSmallSize - fL);
            fL += fMax;
            if (smallCount > 0) {
                f3 = fL;
            } else {
                f3 = 0.0f;
            }
            fM13474a = m13474a(f6, smallCount, f3, mediumCount, largeCount);
            f4 = (fM13474a + f3) / 2.0f;
            if (mediumCount > 0) {
                f5 = (largeSize - fM13474a) * f7;
                fMin = Math.min(Math.abs(f5), 0.1f * f4 * f8);
                if (f5 > 0.0f) {
                    f4 -= fMin / f8;
                    fM13474a += fMin / f7;
                } else {
                    f4 += fMin / f8;
                    fM13474a -= fMin / f7;
                }
            }
            return new Arrangement(priority, f3, smallCount, f4, mediumCount, fM13474a, largeCount);
        }

        /* JADX INFO: renamed from: b */
        public final Arrangement m13476b(float availableSpace, float itemSpacing, float targetSmallSize, float minSmallSize, float maxSmallSize, int[] smallCounts, float targetMediumSize, int[] mediumCounts, float targetLargeSize, int[] largeCounts) {
            int length = largeCounts.length;
            Arrangement arrangement = null;
            int i3 = 1;
            int i4 = 0;
            while (i4 < length) {
                int i5 = largeCounts[i4];
                int length2 = mediumCounts.length;
                int i6 = 0;
                while (i6 < length2) {
                    int i7 = mediumCounts[i6];
                    int length3 = smallCounts.length;
                    Arrangement arrangement2 = arrangement;
                    int i8 = i3;
                    int i9 = 0;
                    while (i9 < length3) {
                        int i10 = smallCounts[i9];
                        int i11 = i9;
                        Arrangement arrangement3 = arrangement2;
                        int i12 = length3;
                        int i13 = i6;
                        int i14 = length2;
                        int i15 = i4;
                        int i16 = length;
                        Arrangement arrangementM13475c = m13475c(i8, availableSpace, itemSpacing, i10, targetSmallSize, minSmallSize, maxSmallSize, i7, targetMediumSize, i5, targetLargeSize);
                        if (arrangement3 != null && arrangementM13475c.m13465b(targetLargeSize) >= arrangement3.m13465b(targetLargeSize)) {
                            arrangement2 = arrangement3;
                        } else {
                            if (arrangementM13475c.m13465b(targetLargeSize) == 0.0f) {
                                return arrangementM13475c;
                            }
                            arrangement2 = arrangementM13475c;
                        }
                        i8++;
                        i9 = i11 + 1;
                        smallCounts = smallCounts;
                        length3 = i12;
                        i6 = i13;
                        length2 = i14;
                        i4 = i15;
                        length = i16;
                    }
                    i6++;
                    arrangement = arrangement2;
                    i3 = i8;
                    smallCounts = smallCounts;
                }
                i4++;
            }
            return arrangement;
        }
    }

    public Arrangement(int i3, float f3, int i4, float f4, int i5, float f5, int i6) {
        this.priority = i3;
        this.smallSize = f3;
        this.smallCount = i4;
        this.mediumSize = f4;
        this.mediumCount = i5;
        this.largeSize = f5;
        this.largeCount = i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final float m13465b(float targetLargeSize) {
        if (m13466i()) {
            return Math.abs(targetLargeSize - this.largeSize) * this.priority;
        }
        return Float.MAX_VALUE;
    }

    /* JADX INFO: renamed from: i */
    private final boolean m13466i() {
        int i3 = this.largeCount;
        if (i3 <= 0 || this.smallCount <= 0 || this.mediumCount <= 0) {
            return i3 <= 0 || this.smallCount <= 0 || this.largeSize > this.smallSize;
        }
        float f3 = this.largeSize;
        float f4 = this.mediumSize;
        return f3 > f4 && f4 > this.smallSize;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getLargeCount() {
        return this.largeCount;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getLargeSize() {
        return this.largeSize;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getMediumCount() {
        return this.mediumCount;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final float getMediumSize() {
        return this.mediumSize;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getSmallCount() {
        return this.smallCount;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final float getSmallSize() {
        return this.smallSize;
    }

    /* JADX INFO: renamed from: j */
    public final int m13473j() {
        return this.largeCount + this.mediumCount + this.smallCount;
    }
}
