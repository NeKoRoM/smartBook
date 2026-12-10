package io.ktor.client;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.plugins.HttpClientPluginKt;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0004*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m150671d2 = {"", "TBuilder", "TPlugin", "Lio/ktor/client/engine/HttpClientEngineConfig;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lio/ktor/client/HttpClient;", "scope", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/client/HttpClient;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class HttpClientConfig$install$3 extends Lambda implements Function1<HttpClient, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ HttpClientPlugin f166384g;

    /* JADX INFO: renamed from: b */
    public final void m146098b(HttpClient scope) {
        Intrinsics.m151744j(scope, "scope");
        Attributes attributes = (Attributes) scope.getAttributes().mo148044g(HttpClientPluginKt.m146315a(), new Function0<Attributes>() { // from class: io.ktor.client.HttpClientConfig$install$3$attributes$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Attributes invoke() {
                return AttributesJvmKt.m148047a(true);
            }
        });
        Object obj = scope.getConfig().pluginConfigurations.get(this.f166384g.getKey());
        Intrinsics.m151741g(obj);
        Object objMo146259a = this.f166384g.mo146259a((Function1) obj);
        this.f166384g.mo146260b(objMo146259a, scope);
        attributes.mo148038a(this.f166384g.getKey(), objMo146259a);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m146098b((HttpClient) obj);
        return Unit.f175455a;
    }
}
