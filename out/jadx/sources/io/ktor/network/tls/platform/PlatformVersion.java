package io.ktor.network.tls.platform;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/network/tls/platform/PlatformVersion;", "", "", "major", "", "minor", "<init>", "(Ljava/lang/String;I)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "I", "c", "()I", "Companion", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PlatformVersion {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final PlatformVersion f169053d = new PlatformVersion("1.6.0", 0);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String major;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int minor;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lio/ktor/network/tls/platform/PlatformVersion$Companion;", "", "<init>", "()V", "", "rawVersion", "Lio/ktor/network/tls/platform/PlatformVersion;", "a", "(Ljava/lang/String;)Lio/ktor/network/tls/platform/PlatformVersion;", "MINIMAL_SUPPORTED", "Lio/ktor/network/tls/platform/PlatformVersion;", "ktor-network-tls"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final PlatformVersion m148013a(String rawVersion) {
            Intrinsics.m151744j(rawVersion, "rawVersion");
            try {
                List listN0 = StringsKt.m157994N0(rawVersion, new char[]{'-', '_'}, false, 0, 6, null);
                return listN0.size() == 2 ? new PlatformVersion((String) listN0.get(0), Integer.parseInt((String) listN0.get(1))) : new PlatformVersion(rawVersion, -1);
            } catch (Throwable unused) {
                return PlatformVersion.f169053d;
            }
        }
    }

    public PlatformVersion(String major, int i3) {
        Intrinsics.m151744j(major, "major");
        this.major = major;
        this.minor = i3;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMajor() {
        return this.major;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMinor() {
        return this.minor;
    }
}
