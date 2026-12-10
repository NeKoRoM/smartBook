package kotlinx.atomicfu;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"kotlinx/atomicfu/TraceFormatKt$TraceFormat$1", "Lkotlinx/atomicfu/TraceFormat;", "", "index", "", NotificationCompat.CATEGORY_EVENT, "", "a", "(ILjava/lang/Object;)Ljava/lang/String;", "atomicfu"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 176)
@SourceDebugExtension
public final class TraceFormatKt$TraceFormat$1 extends TraceFormat {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Function2 f180657a;

    @Override // kotlinx.atomicfu.TraceFormat
    /* JADX INFO: renamed from: a */
    public String mo158242a(int index, Object event) {
        Intrinsics.m151744j(event, "event");
        return (String) this.f180657a.invoke(Integer.valueOf(index), event);
    }
}
