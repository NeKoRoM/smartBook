package io.ktor.network.tls;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.security.SecureRandom;
import java.util.List;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lio/ktor/network/tls/TLSConfigBuilder;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/network/tls/TLSConfigBuilder;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class TLSKt$tls$3 extends Lambda implements Function1<TLSConfigBuilder, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ X509TrustManager f168895g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ String f168896h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ List f168897i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ String f168898j;

    /* JADX INFO: renamed from: b */
    public final void m147936b(TLSConfigBuilder tls) {
        Intrinsics.m151744j(tls, "$this$tls");
        tls.m147923j(this.f168895g);
        tls.m147921h(SecureRandom.getInstance(this.f168896h));
        tls.m147920g(this.f168897i);
        tls.m147922i(this.f168898j);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m147936b((TLSConfigBuilder) obj);
        return Unit.f175455a;
    }
}
