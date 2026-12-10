package io.ktor.client.engine.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.network.selector.SelectorManager;
import io.ktor.network.selector.SelectorManagerKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lio/ktor/network/selector/SelectorManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/network/selector/SelectorManager;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class CIOEngine$selectorManager$2 extends Lambda implements Function0<SelectorManager> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ CIOEngine f166518g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final SelectorManager invoke() {
        return SelectorManagerKt.m147581a(this.f166518g.mo146135g2());
    }
}
