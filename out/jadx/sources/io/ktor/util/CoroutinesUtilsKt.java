package io.ktor.util;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lkotlinx/coroutines/Job;", "parent", "Lkotlin/coroutines/CoroutineContext;", "a", "(Lkotlinx/coroutines/Job;)Lkotlin/coroutines/CoroutineContext;", "ktor-utils"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CoroutinesUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final CoroutineContext m148081a(Job job) {
        return SupervisorKt.m158646a(job).plus(new C24749xf907d825(CoroutineExceptionHandler.INSTANCE));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CoroutineContext m148082b(Job job, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            job = null;
        }
        return m148081a(job);
    }
}
