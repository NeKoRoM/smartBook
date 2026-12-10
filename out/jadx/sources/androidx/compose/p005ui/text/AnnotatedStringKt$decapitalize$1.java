package androidx.compose.p005ui.text;

import androidx.compose.p005ui.text.intl.LocaleList;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"", "str", "", "start", TtmlNode.END, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;II)Ljava/lang/String;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class AnnotatedStringKt$decapitalize$1 extends Lambda implements Function3<String, Integer, Integer, String> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ LocaleList f29665g;

    /* JADX INFO: renamed from: b */
    public final String m22039b(String str, int i3, int i4) {
        if (i3 == 0) {
            String strSubstring = str.substring(i3, i4);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return StringKt.m22308d(strSubstring, this.f29665g);
        }
        String strSubstring2 = str.substring(i3, i4);
        Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m22039b((String) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
    }
}
