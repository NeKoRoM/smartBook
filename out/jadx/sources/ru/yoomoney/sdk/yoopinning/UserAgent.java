package ru.yoomoney.sdk.yoopinning;

import android.os.Build;
import com.json.C12918ad;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\n\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/yoopinning/UserAgent;", "", "", "isTablet", "", "application", C12918ad.f95385A, "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "deviceType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getName", "()Ljava/lang/String;", "name", "yoopinning_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class UserAgent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String deviceType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String name;

    public UserAgent(boolean z2, @NotNull String application, @NotNull String platform) {
        Intrinsics.m151744j(application, "application");
        Intrinsics.m151744j(platform, "platform");
        String str = z2 ? "Tablet" : "Phone";
        this.deviceType = str;
        String str2 = application + " " + platform + " " + str;
        if (UserAgentKt.f194340a.m157911i(str2)) {
            Unit unit = Unit.f175455a;
            this.name = str2;
        } else {
            throw new IllegalStateException(("Agent name must match the pattern: <application name>.<target platform>/<application version> <running platform>/<OS version> <device class>. For example: PinningSdk.Android/4.17.0200 Android/8.0 Phone but this look - " + str2).toString());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UserAgent(boolean z2, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i3 & 2) != 0 ? "PinningSdk.Android/1.0.4" : str;
        if ((i3 & 4) != 0) {
            str2 = "Android/" + Build.VERSION.RELEASE;
        }
        this(z2, str, str2);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }
}
