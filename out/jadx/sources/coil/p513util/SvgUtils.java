package coil.p513util;

import android.graphics.Bitmap;
import android.os.Build;
import coil.p512size.Dimension;
import coil.p512size.Scale;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: renamed from: coil.util.-SvgUtils, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lokio/BufferedSource;", "Lokio/ByteString;", "bytes", "", "fromIndex", "toIndex", "a", "(Lokio/BufferedSource;Lokio/ByteString;JJ)J", "Landroid/graphics/Bitmap$Config;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap$Config;", "Lcoil/size/Dimension;", "Lcoil/size/Scale;", "scale", "", "c", "(Lcoil/size/Dimension;Lcoil/size/Scale;)F", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Bitmap$Config;)Z", "isHardware", "coil-svg_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class SvgUtils {

    /* JADX INFO: renamed from: coil.util.-SvgUtils$WhenMappings */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50478a;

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
            f50478a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final long m43335a(BufferedSource bufferedSource, ByteString byteString, long j3, long j4) throws IOException {
        if (byteString.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        byte b3 = byteString.getByte(0);
        long size = j4 - ((long) byteString.size());
        long j5 = j3;
        while (j5 < size) {
            long jIndexOf = bufferedSource.indexOf(b3, j5, size);
            if (jIndexOf == -1 || bufferedSource.rangeEquals(jIndexOf, byteString)) {
                return jIndexOf;
            }
            j5 = jIndexOf + 1;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m43336b(Bitmap.Config config) {
        return Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE;
    }

    /* JADX INFO: renamed from: c */
    public static final float m43337c(Dimension dimension, Scale scale) {
        if (dimension instanceof Dimension.Pixels) {
            return ((Dimension.Pixels) dimension).px;
        }
        int i3 = WhenMappings.f50478a[scale.ordinal()];
        if (i3 == 1) {
            return Float.MIN_VALUE;
        }
        if (i3 == 2) {
            return Float.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public static final Bitmap.Config m43338d(Bitmap.Config config) {
        return (config == null || m43336b(config)) ? Bitmap.Config.ARGB_8888 : config;
    }
}
