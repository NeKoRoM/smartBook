package io.ktor.client.plugins.observer;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/client/plugins/observer/ResponseObserver$Config;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/plugins/observer/ResponseObserver$Config;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class ResponseObserverKt$ResponseObserver$1 extends Lambda implements Function1<ResponseObserver.Config, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function2 f167296g;

    /* JADX INFO: renamed from: b */
    public final void m146618b(ResponseObserver.Config install) {
        Intrinsics.m151744j(install, "$this$install");
        install.m146612c(this.f167296g);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146618b((ResponseObserver.Config) obj);
        return Unit.f175455a;
    }
}
