package io.ktor.client.engine;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.CoroutinesUtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineName;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lkotlin/coroutines/CoroutineContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/coroutines/CoroutineContext;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class HttpClientEngineBase$coroutineContext$2 extends Lambda implements Function0<CoroutineContext> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ HttpClientEngineBase f166454g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final CoroutineContext invoke() {
        return CoroutinesUtilsKt.m148082b(null, 1, null).plus(this.f166454g.mo146135g2()).plus(new CoroutineName(this.f166454g.engineName + "-context"));
    }
}
