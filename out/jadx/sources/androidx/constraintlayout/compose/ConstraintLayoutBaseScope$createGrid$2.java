package androidx.constraintlayout.compose;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"Landroidx/constraintlayout/compose/Skip;", "it", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/CharSequence;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class ConstraintLayoutBaseScope$createGrid$2 extends Lambda implements Function1<Skip, CharSequence> {

    /* JADX INFO: renamed from: g */
    public static final ConstraintLayoutBaseScope$createGrid$2 f31078g = new ConstraintLayoutBaseScope$createGrid$2();

    ConstraintLayoutBaseScope$createGrid$2() {
        super(1);
    }

    /* JADX INFO: renamed from: b */
    public final CharSequence m23988b(String str) {
        return str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m23988b(((Skip) obj).getDescription());
    }
}
