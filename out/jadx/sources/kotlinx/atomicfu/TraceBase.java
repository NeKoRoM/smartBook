package kotlinx.atomicfu;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\bB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"Lkotlinx/atomicfu/TraceBase;", "", "<init>", "()V", NotificationCompat.CATEGORY_EVENT, "", "a", "(Ljava/lang/Object;)V", "None", "atomicfu"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public class TraceBase {

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lkotlinx/atomicfu/TraceBase$None;", "Lkotlinx/atomicfu/TraceBase;", "()V", "atomicfu"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class None extends TraceBase {

        /* JADX INFO: renamed from: a */
        public static final None f180656a = new None();

        private None() {
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo158241a(Object event) {
        Intrinsics.m151744j(event, "event");
    }
}
