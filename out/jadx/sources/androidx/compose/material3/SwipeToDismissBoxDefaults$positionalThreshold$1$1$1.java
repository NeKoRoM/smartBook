package androidx.compose.material3;

import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"", "it", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(F)Ljava/lang/Float;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class SwipeToDismissBoxDefaults$positionalThreshold$1$1$1 extends Lambda implements Function1<Float, Float> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Density f20719g;

    /* JADX INFO: renamed from: b */
    public final Float m12956b(float f3) {
        return Float.valueOf(this.f20719g.mo4383D1(C1840Dp.m23553h(56)));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m12956b(((Number) obj).floatValue());
    }
}
