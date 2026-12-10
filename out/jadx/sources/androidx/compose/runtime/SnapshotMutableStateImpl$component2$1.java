package androidx.compose.runtime;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class SnapshotMutableStateImpl$component2$1 extends Lambda implements Function1<Object, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MutableState f25088g;

    /* JADX INFO: renamed from: b */
    public final void m15817b(Object obj) {
        this.f25088g.setValue(obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m15817b(obj);
        return Unit.f175455a;
    }
}
