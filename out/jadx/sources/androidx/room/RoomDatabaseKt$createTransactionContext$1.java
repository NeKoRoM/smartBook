package androidx.room;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.room.RoomDatabaseKt", m151441f = "RoomDatabaseExt.kt", m151442l = {100}, m151443m = "createTransactionContext")
final class RoomDatabaseKt$createTransactionContext$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f47229l;

    /* JADX INFO: renamed from: m */
    Object f47230m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f47231n;

    /* JADX INFO: renamed from: o */
    int f47232o;

    RoomDatabaseKt$createTransactionContext$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f47231n = obj;
        this.f47232o |= Integer.MIN_VALUE;
        return RoomDatabaseKt.m40565c(null, this);
    }
}
