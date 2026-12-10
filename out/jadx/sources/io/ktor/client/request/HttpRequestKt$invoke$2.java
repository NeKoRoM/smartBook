package io.ktor.client.request;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.URLBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/http/URLBuilder;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/URLBuilder;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class HttpRequestKt$invoke$2 extends Lambda implements Function1<URLBuilder, Unit> {

    /* JADX INFO: renamed from: g */
    public static final HttpRequestKt$invoke$2 f167457g = new HttpRequestKt$invoke$2();

    HttpRequestKt$invoke$2() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m146748b(URLBuilder uRLBuilder) {
        Intrinsics.m151744j(uRLBuilder, "$this$null");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146748b((URLBuilder) obj);
        return Unit.f175455a;
    }
}
