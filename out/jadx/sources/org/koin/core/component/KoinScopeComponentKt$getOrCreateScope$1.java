package org.koin.core.component;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Lorg/koin/core/component/KoinScopeComponent;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lorg/koin/core/scope/Scope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lorg/koin/core/scope/Scope;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class KoinScopeComponentKt$getOrCreateScope$1 extends Lambda implements Function0<Scope> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ KoinScopeComponent f187285g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Scope invoke() {
        Scope scopeM165002e = KoinScopeComponentKt.m165002e(this.f187285g);
        return scopeM165002e == null ? KoinScopeComponentKt.m164999b(this.f187285g, null, 1, null) : scopeM165002e;
    }
}
