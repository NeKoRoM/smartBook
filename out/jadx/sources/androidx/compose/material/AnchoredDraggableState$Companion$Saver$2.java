package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "it", "Landroidx/compose/material/AnchoredDraggableState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;)Landroidx/compose/material/AnchoredDraggableState;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class AnchoredDraggableState$Companion$Saver$2 extends Lambda implements Function1<Object, AnchoredDraggableState<Object>> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f12010g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function0 f12011h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ AnimationSpec f12012i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Function1 f12013j;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final AnchoredDraggableState invoke(Object obj) {
        return new AnchoredDraggableState(obj, this.f12010g, this.f12011h, this.f12012i, this.f12013j);
    }
}
