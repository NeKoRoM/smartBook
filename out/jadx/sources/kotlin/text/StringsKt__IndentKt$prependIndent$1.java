package kotlin.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"", "it", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/lang/String;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class StringsKt__IndentKt$prependIndent$1 extends Lambda implements Function1<String, String> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ String f180566g;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String invoke(String it) {
        Intrinsics.m151744j(it, "it");
        if (StringsKt.m158041n0(it)) {
            return it.length() < this.f180566g.length() ? this.f180566g : it;
        }
        return this.f180566g + it;
    }
}
