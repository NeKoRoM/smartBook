package androidx.compose.animation;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"", "it", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/Integer;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class EnterExitTransitionKt$slideOutHorizontally$1 extends Lambda implements Function1<Integer, Integer> {

    /* JADX INFO: renamed from: g */
    public static final EnterExitTransitionKt$slideOutHorizontally$1 f4530g = new EnterExitTransitionKt$slideOutHorizontally$1();

    EnterExitTransitionKt$slideOutHorizontally$1() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final Integer m2903b(int i3) {
        return Integer.valueOf((-i3) / 2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m2903b(((Number) obj).intValue());
    }
}
