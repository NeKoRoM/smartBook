package coil.decode;

import coil.p512size.Scale;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000b\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0005\u001a\u00020\u00102\b\b\u0001\u0010\u0006\u001a\u00020\u00102\b\b\u0001\u0010\u0007\u001a\u00020\u00102\b\b\u0001\u0010\b\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u0013\u001a\u00020\r2\b\b\u0001\u0010\u0005\u001a\u00020\r2\b\b\u0001\u0010\u0006\u001a\u00020\r2\b\b\u0001\u0010\u0007\u001a\u00020\r2\b\b\u0001\u0010\b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcoil/decode/DecodeUtils;", "", "<init>", "()V", "", "srcWidth", "srcHeight", "dstWidth", "dstHeight", "Lcoil/size/Scale;", "scale", "a", "(IIIILcoil/size/Scale;)I", "", "c", "(IIIILcoil/size/Scale;)D", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(FFFFLcoil/size/Scale;)F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(DDDDLcoil/size/Scale;)D", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class DecodeUtils {

    /* JADX INFO: renamed from: a */
    public static final DecodeUtils f49937a = new DecodeUtils();

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f49938a;

        static {
            int[] iArr = new int[Scale.values().length];
            try {
                iArr[Scale.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Scale.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f49938a = iArr;
        }
    }

    private DecodeUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static final int m42877a(int srcWidth, int srcHeight, int dstWidth, int dstHeight, Scale scale) {
        int iMin;
        int iHighestOneBit = Integer.highestOneBit(srcWidth / dstWidth);
        int iHighestOneBit2 = Integer.highestOneBit(srcHeight / dstHeight);
        int i3 = WhenMappings.f49938a[scale.ordinal()];
        if (i3 == 1) {
            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
        }
        return RangesKt.m151903d(iMin, 1);
    }

    /* JADX INFO: renamed from: b */
    public static final double m42878b(double srcWidth, double srcHeight, double dstWidth, double dstHeight, Scale scale) {
        double d3 = dstWidth / srcWidth;
        double d4 = dstHeight / srcHeight;
        int i3 = WhenMappings.f49938a[scale.ordinal()];
        if (i3 == 1) {
            return Math.max(d3, d4);
        }
        if (i3 == 2) {
            return Math.min(d3, d4);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: c */
    public static final double m42879c(int srcWidth, int srcHeight, int dstWidth, int dstHeight, Scale scale) {
        double d3 = ((double) dstWidth) / ((double) srcWidth);
        double d4 = ((double) dstHeight) / ((double) srcHeight);
        int i3 = WhenMappings.f49938a[scale.ordinal()];
        if (i3 == 1) {
            return Math.max(d3, d4);
        }
        if (i3 == 2) {
            return Math.min(d3, d4);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public static final float m42880d(float srcWidth, float srcHeight, float dstWidth, float dstHeight, Scale scale) {
        float f3 = dstWidth / srcWidth;
        float f4 = dstHeight / srcHeight;
        int i3 = WhenMappings.f49938a[scale.ordinal()];
        if (i3 == 1) {
            return Math.max(f3, f4);
        }
        if (i3 == 2) {
            return Math.min(f3, f4);
        }
        throw new NoWhenBranchMatchedException();
    }
}
