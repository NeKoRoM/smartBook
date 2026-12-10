package androidx.compose.p005ui.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"", "", "<name for destructuring parameter 0>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)Ljava/lang/Integer;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class JvmAnnotatedString_jvmKt$transform$1 extends Lambda implements Function1<List<? extends Integer>, Integer> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Ref.ObjectRef f29692g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Function3 f29693h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ AnnotatedString f29694i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Map f29695j;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Integer invoke(List list) {
        int iIntValue = ((Number) list.get(0)).intValue();
        int iIntValue2 = ((Number) list.get(1)).intValue();
        this.f29692g.f175969b = ((String) this.f29692g.f175969b) + ((String) this.f29693h.invoke(this.f29694i.getText(), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
        return (Integer) this.f29695j.put(Integer.valueOf(iIntValue2), Integer.valueOf(((String) this.f29692g.f175969b).length()));
    }
}
