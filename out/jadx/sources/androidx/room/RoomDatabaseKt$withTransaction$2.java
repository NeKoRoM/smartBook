package androidx.room;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.room.RoomDatabaseKt$withTransaction$2", m151441f = "RoomDatabaseExt.kt", m151442l = {59}, m151443m = "invokeSuspend")
final class RoomDatabaseKt$withTransaction$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: l */
    int f47238l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f47239m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RoomDatabase f47240n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function1 f47241o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RoomDatabaseKt$withTransaction$2(RoomDatabase roomDatabase, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f47240n = roomDatabase;
        this.f47241o = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RoomDatabaseKt$withTransaction$2 roomDatabaseKt$withTransaction$2 = new RoomDatabaseKt$withTransaction$2(this.f47240n, this.f47241o, continuation);
        roomDatabaseKt$withTransaction$2.f47239m = obj;
        return roomDatabaseKt$withTransaction$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((RoomDatabaseKt$withTransaction$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        TransactionElement transactionElement;
        TransactionElement transactionElementF = IntrinsicsKt.m151432f();
        int i3 = this.f47238l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineContext.Element element = ((CoroutineScope) this.f47239m).getCoroutineContext().get(TransactionElement.INSTANCE);
                Intrinsics.m151741g(element);
                TransactionElement transactionElement2 = (TransactionElement) element;
                transactionElement2.m40613f();
                try {
                    this.f47240n.m40520e();
                    try {
                        Function1 function1 = this.f47241o;
                        this.f47239m = transactionElement2;
                        this.f47238l = 1;
                        Object objInvoke = function1.invoke(this);
                        if (objInvoke == transactionElementF) {
                            return transactionElementF;
                        }
                        transactionElement = transactionElement2;
                        obj = objInvoke;
                    } catch (Throwable th2) {
                        th = th2;
                        this.f47240n.m40524i();
                        throw th;
                    }
                } catch (Throwable th3) {
                    transactionElementF = transactionElement2;
                    th = th3;
                    transactionElementF.m40615l();
                    throw th;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                transactionElement = (TransactionElement) this.f47239m;
                try {
                    ResultKt.m150695b(obj);
                } catch (Throwable th4) {
                    th = th4;
                    this.f47240n.m40524i();
                    throw th;
                }
            }
            this.f47240n.m40517D();
            this.f47240n.m40524i();
            transactionElement.m40615l();
            return obj;
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
