package io.ktor.client.plugins;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"Lio/ktor/client/plugins/HttpRequestRetry$DelayContext;", "", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/plugins/HttpRequestRetry$DelayContext;I)Ljava/lang/Long;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class HttpRequestRetry$Configuration$constantDelay$1 extends Lambda implements Function2<HttpRequestRetry.DelayContext, Integer, Long> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ long f166857g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ HttpRequestRetry.Configuration f166858h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ long f166859i;

    /* JADX INFO: renamed from: b */
    public final Long m146387b(HttpRequestRetry.DelayContext delayMillis, int i3) {
        Intrinsics.m151744j(delayMillis, "$this$delayMillis");
        return Long.valueOf(this.f166857g + this.f166858h.m146369k(this.f166859i));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m146387b((HttpRequestRetry.DelayContext) obj, ((Number) obj2).intValue());
    }
}
