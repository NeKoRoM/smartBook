package io.ktor.client.plugins;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/client/plugins/UserAgent$Config;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/plugins/UserAgent$Config;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class UserAgentKt$BrowserUserAgent$1 extends Lambda implements Function1<UserAgent.Config, Unit> {

    /* JADX INFO: renamed from: g */
    public static final UserAgentKt$BrowserUserAgent$1 f166953g = new UserAgentKt$BrowserUserAgent$1();

    UserAgentKt$BrowserUserAgent$1() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m146447b(UserAgent.Config install) {
        Intrinsics.m151744j(install, "$this$install");
        install.m146443b("Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Ubuntu Chromium/70.0.3538.77 Chrome/70.0.3538.77 Safari/537.36");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146447b((UserAgent.Config) obj);
        return Unit.f175455a;
    }
}
