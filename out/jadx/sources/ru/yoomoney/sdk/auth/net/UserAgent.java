package ru.yoomoney.sdk.auth.net;

import android.os.Build;
import com.json.C12918ad;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/net/UserAgent;", "", "isTablet", "", "application", "", C12918ad.f95385A, "(ZLjava/lang/String;Ljava/lang/String;)V", "deviceType", "name", "getName", "()Ljava/lang/String;", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UserAgent {

    @NotNull
    private final String deviceType;

    @NotNull
    private final String name;

    public UserAgent(boolean z2, @NotNull String application, @NotNull String platform) {
        Intrinsics.m151744j(application, "application");
        Intrinsics.m151744j(platform, "platform");
        String str = z2 ? "Tablet" : "Phone";
        this.deviceType = str;
        String str2 = application + " " + platform + " " + str;
        if (!UserAgentKt.agentNamePattern.m157911i(str2)) {
            throw new IllegalStateException("Agent name must match the pattern: <application name>.<target platform>/<application version> <running platform>/<OS version> <device class>. For example: Yandex.Money.Android/4.17.0200 Android/8.0 Phone");
        }
        this.name = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UserAgent(boolean z2, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i3 & 2) != 0 ? "Yoomoney.Android/1.9.9" : str;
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
