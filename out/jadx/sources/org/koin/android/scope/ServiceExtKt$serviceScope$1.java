package org.koin.android.scope;

import android.app.Service;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lorg/koin/core/scope/Scope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lorg/koin/core/scope/Scope;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class ServiceExtKt$serviceScope$1 extends Lambda implements Function0<Scope> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Service f187040g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Scope invoke() {
        return ServiceExtKt.m164818a(this.f187040g);
    }
}
