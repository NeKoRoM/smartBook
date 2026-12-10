package kotlin.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.Grouping;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0010(\n\u0002\b\u0006\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"kotlin/text/StringsKt___StringsKt$groupingBy$1", "Lkotlin/collections/Grouping;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Iterator;", "element", "c", "(C)Ljava/lang/Object;", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 176)
public final class StringsKt___StringsKt$groupingBy$1 implements Grouping<Character, Object> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ CharSequence f180578a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function1 f180579b;

    @Override // kotlin.collections.Grouping
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ Object mo151016a(Object obj) {
        return m158083c(((Character) obj).charValue());
    }

    @Override // kotlin.collections.Grouping
    /* JADX INFO: renamed from: b */
    public Iterator mo151017b() {
        return StringsKt__StringsKt.m158043o0(this.f180578a);
    }

    /* JADX INFO: renamed from: c */
    public Object m158083c(char element) {
        return this.f180579b.invoke(Character.valueOf(element));
    }
}
