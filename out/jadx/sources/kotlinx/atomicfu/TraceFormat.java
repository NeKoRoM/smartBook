package kotlinx.atomicfu;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001H\u0017¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lkotlinx/atomicfu/TraceFormat;", "", "<init>", "()V", "", "index", NotificationCompat.CATEGORY_EVENT, "", "a", "(ILjava/lang/Object;)Ljava/lang/String;", "atomicfu"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public class TraceFormat {
    /* JADX INFO: renamed from: a */
    public String mo158242a(int index, Object event) {
        Intrinsics.m151744j(event, "event");
        return index + ": " + event;
    }
}
