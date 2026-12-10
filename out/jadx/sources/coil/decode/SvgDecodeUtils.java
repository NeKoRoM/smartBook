package coil.decode;

import coil.p513util.SvgUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007\"\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\u000b"}, m150671d2 = {"Lcoil/decode/DecodeUtils;", "Lokio/BufferedSource;", "source", "", "a", "(Lcoil/decode/DecodeUtils;Lokio/BufferedSource;)Z", "Lokio/ByteString;", "Lokio/ByteString;", "SVG_TAG", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "LEFT_ANGLE_BRACKET", "coil-svg_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmName
public final class SvgDecodeUtils {

    /* JADX INFO: renamed from: a */
    private static final ByteString f49973a;

    /* JADX INFO: renamed from: b */
    private static final ByteString f49974b;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        f49973a = companion.encodeUtf8("<svg");
        f49974b = companion.encodeUtf8("<");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m42902a(DecodeUtils decodeUtils, BufferedSource bufferedSource) {
        return bufferedSource.rangeEquals(0L, f49974b) && SvgUtils.m43335a(bufferedSource, f49973a, 0L, 1024L) != -1;
    }
}
