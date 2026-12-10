package io.ktor.client.plugins;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\n\b\u0000\u0010\u0001 \u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", "TConfig", "TPlugin", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class HttpClientPlugin$prepare$1 extends Lambda implements Function1<Object, Unit> {

    /* JADX INFO: renamed from: g */
    public static final HttpClientPlugin$prepare$1 f166791g = new HttpClientPlugin$prepare$1();

    HttpClientPlugin$prepare$1() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final void m146314b(Object obj) {
        Intrinsics.m151744j(obj, "$this$null");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146314b(obj);
        return Unit.f175455a;
    }
}
