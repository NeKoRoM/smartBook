package com.json;

import android.os.OutcomeReceiver;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.m3 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¨\u0006\u0007"}, m150671d2 = {"Lkotlin/coroutines/Continuation;", "", "Landroid/os/OutcomeReceiver;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "a", "mediationsdk_release"}, m150672k = 2, m150673mv = {1, 8, 0})
public final class C13730m3 {

    /* JADX INFO: renamed from: com.ironsource.m3$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003j\u0002`\u00040\u0001J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\u0014\u0010\t\u001a\u00020\u00062\n\u0010\b\u001a\u00060\u0003j\u0002`\u0004H\u0016¨\u0006\n"}, m150671d2 = {"com/ironsource/m3$a", "Landroid/os/OutcomeReceiver;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "result", "", "onResult", "error", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements OutcomeReceiver<Object, Exception> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Continuation<Unit> f101204a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Continuation<? super Unit> continuation) {
            this.f101204a = continuation;
        }

        @Override // android.os.OutcomeReceiver
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(@NotNull Exception error) {
            Intrinsics.m151744j(error, "error");
            Continuation<Unit> continuation = this.f101204a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m150685b(ResultKt.m150694a(error)));
        }

        @Override // android.os.OutcomeReceiver
        public void onResult(@Nullable Object result) {
            Continuation<Unit> continuation = this.f101204a;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m150685b(Unit.f175455a));
        }
    }

    @RequiresApi
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final OutcomeReceiver<Object, Exception> m96004a(@NotNull Continuation<? super Unit> continuation) {
        Intrinsics.m151744j(continuation, "<this>");
        return new a(continuation);
    }
}
