package androidx.compose.p005ui.tooling.preview.datasource;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class LoremIpsum$generateLoremIpsum$1 extends Lambda implements Function0<String> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Ref.IntRef f30619g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ int f30620h;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        List list = LoremIpsum_androidKt.f30621a;
        Ref.IntRef intRef = this.f30619g;
        int i3 = intRef.f175967b;
        intRef.f175967b = i3 + 1;
        return (String) list.get(i3 % this.f30620h);
    }
}
