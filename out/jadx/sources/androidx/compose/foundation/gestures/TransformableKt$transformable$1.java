package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroidx/compose/ui/geometry/Offset;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)Ljava/lang/Boolean;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class TransformableKt$transformable$1 extends Lambda implements Function1<Offset, Boolean> {

    /* JADX INFO: renamed from: g */
    public static final TransformableKt$transformable$1 f7019g = new TransformableKt$transformable$1();

    TransformableKt$transformable$1() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final Boolean m4837b(long j3) {
        return Boolean.TRUE;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m4837b(((Offset) obj).getPackedValue());
    }
}
