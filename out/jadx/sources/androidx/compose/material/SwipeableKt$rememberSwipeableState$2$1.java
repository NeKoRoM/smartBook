package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/material/SwipeableState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/material/SwipeableState;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class SwipeableKt$rememberSwipeableState$2$1 extends Lambda implements Function0<SwipeableState<Object>> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Object f14607g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ AnimationSpec f14608h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function1 f14609i;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final SwipeableState invoke() {
        return new SwipeableState(this.f14607g, this.f14608h, this.f14609i);
    }
}
