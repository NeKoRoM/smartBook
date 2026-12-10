package io.ktor.client;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.plugins.DefaultTransformKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/client/HttpClient;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/HttpClient;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class HttpClient$3$1 extends Lambda implements Function1<HttpClient, Unit> {

    /* JADX INFO: renamed from: g */
    public static final HttpClient$3$1 f166369g = new HttpClient$3$1();

    HttpClient$3$1() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m146090b(HttpClient install) {
        Intrinsics.m151744j(install, "$this$install");
        DefaultTransformKt.m146286a(install);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146090b((HttpClient) obj);
        return Unit.f175455a;
    }
}
