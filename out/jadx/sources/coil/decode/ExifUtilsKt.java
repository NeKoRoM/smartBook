package coil.decode;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0018\u0010\r\u001a\u00020\u0003*\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0018\u0010\u000e\u001a\u00020\u0003*\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\f¨\u0006\u000f"}, m150671d2 = {"Lcoil/decode/ExifOrientationPolicy;", "", "mimeType", "", "c", "(Lcoil/decode/ExifOrientationPolicy;Ljava/lang/String;)Z", "", "a", "Ljava/util/Set;", "RESPECT_PERFORMANCE_MIME_TYPES", "Lcoil/decode/ExifData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcoil/decode/ExifData;)Z", "isSwapped", "isRotated", "coil-base_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ExifUtilsKt {

    /* JADX INFO: renamed from: a */
    private static final Set f49952a = SetsKt.m151246i("image/jpeg", "image/webp", "image/heic", "image/heif");

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f49953a;

        static {
            int[] iArr = new int[ExifOrientationPolicy.values().length];
            try {
                iArr[ExifOrientationPolicy.RESPECT_PERFORMANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExifOrientationPolicy.IGNORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExifOrientationPolicy.RESPECT_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f49953a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m42887a(ExifData exifData) {
        return exifData.getRotationDegrees() > 0;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m42888b(ExifData exifData) {
        return exifData.getRotationDegrees() == 90 || exifData.getRotationDegrees() == 270;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m42889c(ExifOrientationPolicy exifOrientationPolicy, String str) {
        int i3 = WhenMappings.f49953a[exifOrientationPolicy.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                return false;
            }
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else if (str == null || !f49952a.contains(str)) {
            return false;
        }
        return true;
    }
}
