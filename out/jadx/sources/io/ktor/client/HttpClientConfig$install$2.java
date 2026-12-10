package io.ktor.client;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0004*\u00020\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"", "TBuilder", "TPlugin", "Lio/ktor/client/engine/HttpClientEngineConfig;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class HttpClientConfig$install$2 extends Lambda implements Function1<Object, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f166382g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function1 f166383h;

    /* JADX INFO: renamed from: b */
    public final void m146097b(Object obj) {
        Intrinsics.m151744j(obj, "$this$null");
        Function1 function1 = this.f166382g;
        if (function1 != null) {
            function1.invoke(obj);
        }
        this.f166383h.invoke(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146097b(obj);
        return Unit.f175455a;
    }
}
