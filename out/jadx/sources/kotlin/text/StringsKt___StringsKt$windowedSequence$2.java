package kotlin.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"R", "", "index", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 9, 0})
final class StringsKt___StringsKt$windowedSequence$2 extends Lambda implements Function1<Integer, Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ int f180582g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ CharSequence f180583h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ Function1 f180584i;

    /* JADX INFO: renamed from: b */
    public final Object m158086b(int i3) {
        int length = this.f180582g + i3;
        if (length < 0 || length > this.f180583h.length()) {
            length = this.f180583h.length();
        }
        return this.f180584i.invoke(this.f180583h.subSequence(i3, length));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m158086b(((Number) obj).intValue());
    }
}
