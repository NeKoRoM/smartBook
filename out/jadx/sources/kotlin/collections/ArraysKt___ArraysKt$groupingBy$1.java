package kotlin.collections;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0006\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0015\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"kotlin/collections/ArraysKt___ArraysKt$groupingBy$1", "Lkotlin/collections/Grouping;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Iterator;", "element", "a", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 176)
public final class ArraysKt___ArraysKt$groupingBy$1 implements Grouping<Object, Object> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Object[] f175532a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function1 f175533b;

    @Override // kotlin.collections.Grouping
    /* JADX INFO: renamed from: a */
    public Object mo151016a(Object element) {
        return this.f175533b.invoke(element);
    }

    @Override // kotlin.collections.Grouping
    /* JADX INFO: renamed from: b */
    public Iterator mo151017b() {
        return ArrayIteratorKt.m151696a(this.f175532a);
    }
}
