package io.ktor.network.util;

import io.ktor.util.date.DateJvmKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aV\u0010\r\u001a\u00020\f*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m150671d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "name", "", "timeoutMs", "Lkotlin/Function0;", "clock", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "onTimeout", "Lio/ktor/network/util/Timeout;", "a", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Lio/ktor/network/util/Timeout;", "ktor-network"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class UtilsKt {
    /* JADX INFO: renamed from: a */
    public static final Timeout m148031a(CoroutineScope coroutineScope, String name, long j3, Function0 clock, Function1 onTimeout) {
        Intrinsics.m151744j(coroutineScope, "<this>");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(clock, "clock");
        Intrinsics.m151744j(onTimeout, "onTimeout");
        return new Timeout(name, j3, clock, coroutineScope, onTimeout);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Timeout m148032b(CoroutineScope coroutineScope, String str, long j3, Function0 function0, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i3 & 4) != 0) {
            function0 = new Function0<Long>() { // from class: io.ktor.network.util.UtilsKt$createTimeout$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Long invoke() {
                    return Long.valueOf(DateJvmKt.m148201d());
                }
            };
        }
        return m148031a(coroutineScope, str2, j3, function0, function1);
    }
}
