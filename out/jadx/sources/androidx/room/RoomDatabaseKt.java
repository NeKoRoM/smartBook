package androidx.room;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.ThreadContextElementKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\b*\u00020\u0001H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m150671d2 = {"R", "Landroidx/room/RoomDatabase;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "c", "(Landroidx/room/RoomDatabase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/Executor;", "Lkotlinx/coroutines/Job;", "controlJob", "Lkotlin/coroutines/ContinuationInterceptor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/concurrent/Executor;Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "room-ktx_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
@JvmName
public final class RoomDatabaseKt {
    /* JADX INFO: renamed from: b */
    private static final Object m40564b(Executor executor, final Job job, Continuation continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        cancellableContinuationImpl.mo158298O(new Function1<Throwable, Unit>() { // from class: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                Job.DefaultImpls.m158513a(job, null, 1, null);
            }
        });
        try {
            executor.execute(new Runnable() { // from class: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2

                /* JADX INFO: renamed from: androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1 */
                /* JADX INFO: loaded from: classes14.dex */
                @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.room.RoomDatabaseKt$acquireTransactionThread$2$2$1", m151441f = "RoomDatabaseExt.kt", m151442l = {125}, m151443m = "invokeSuspend")
                static final class C33731 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: l */
                    int f47225l;

                    /* JADX INFO: renamed from: m */
                    private /* synthetic */ Object f47226m;

                    /* JADX INFO: renamed from: n */
                    final /* synthetic */ CancellableContinuation f47227n;

                    /* JADX INFO: renamed from: o */
                    final /* synthetic */ Job f47228o;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C33731(CancellableContinuation cancellableContinuation, Job job, Continuation continuation) {
                        super(2, continuation);
                        this.f47227n = cancellableContinuation;
                        this.f47228o = job;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation create(Object obj, Continuation continuation) {
                        C33731 c33731 = new C33731(this.f47227n, this.f47228o, continuation);
                        c33731.f47226m = obj;
                        return c33731;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                        return ((C33731) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objF = IntrinsicsKt.m151432f();
                        int i3 = this.f47225l;
                        if (i3 == 0) {
                            ResultKt.m150695b(obj);
                            CoroutineScope coroutineScope = (CoroutineScope) this.f47226m;
                            CancellableContinuation cancellableContinuation = this.f47227n;
                            Result.Companion companion = Result.INSTANCE;
                            CoroutineContext.Element element = coroutineScope.getCoroutineContext().get(ContinuationInterceptor.INSTANCE);
                            Intrinsics.m151741g(element);
                            cancellableContinuation.resumeWith(Result.m150685b(element));
                            Job job = this.f47228o;
                            this.f47225l = 1;
                            if (job.mo148636r0(this) == objF) {
                                return objF;
                            }
                        } else {
                            if (i3 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj);
                        }
                        return Unit.f175455a;
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    BuildersKt__BuildersKt.m158290b(null, new C33731(cancellableContinuationImpl, job, null), 1, null);
                }
            });
        } catch (RejectedExecutionException e3) {
            cancellableContinuationImpl.mo158302m(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e3));
        }
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m40565c(RoomDatabase roomDatabase, Continuation continuation) {
        RoomDatabaseKt$createTransactionContext$1 roomDatabaseKt$createTransactionContext$1;
        RoomDatabase roomDatabase2;
        CompletableJob completableJob;
        if (continuation instanceof RoomDatabaseKt$createTransactionContext$1) {
            roomDatabaseKt$createTransactionContext$1 = (RoomDatabaseKt$createTransactionContext$1) continuation;
            int i3 = roomDatabaseKt$createTransactionContext$1.f47232o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                roomDatabaseKt$createTransactionContext$1.f47232o = i3 - Integer.MIN_VALUE;
            } else {
                roomDatabaseKt$createTransactionContext$1 = new RoomDatabaseKt$createTransactionContext$1(continuation);
            }
        } else {
            roomDatabaseKt$createTransactionContext$1 = new RoomDatabaseKt$createTransactionContext$1(continuation);
        }
        Object obj = roomDatabaseKt$createTransactionContext$1.f47231n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = roomDatabaseKt$createTransactionContext$1.f47232o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            final CompletableJob completableJobM158541b = JobKt__JobKt.m158541b(null, 1, null);
            Job job = (Job) roomDatabaseKt$createTransactionContext$1.getContext().get(Job.INSTANCE);
            if (job != null) {
                job.mo148635r(new Function1<Throwable, Unit>() { // from class: androidx.room.RoomDatabaseKt$createTransactionContext$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((Throwable) obj2);
                        return Unit.f175455a;
                    }

                    public final void invoke(Throwable th) {
                        Job.DefaultImpls.m158513a(completableJobM158541b, null, 1, null);
                    }
                });
            }
            Executor executorM40534s = roomDatabase.m40534s();
            roomDatabaseKt$createTransactionContext$1.f47229l = roomDatabase;
            roomDatabaseKt$createTransactionContext$1.f47230m = completableJobM158541b;
            roomDatabaseKt$createTransactionContext$1.f47232o = 1;
            Object objM40564b = m40564b(executorM40534s, completableJobM158541b, roomDatabaseKt$createTransactionContext$1);
            if (objM40564b == objF) {
                return objF;
            }
            roomDatabase2 = roomDatabase;
            completableJob = completableJobM158541b;
            obj = objM40564b;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            completableJob = (CompletableJob) roomDatabaseKt$createTransactionContext$1.f47230m;
            roomDatabase2 = (RoomDatabase) roomDatabaseKt$createTransactionContext$1.f47229l;
            ResultKt.m150695b(obj);
        }
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) obj;
        TransactionElement transactionElement = new TransactionElement(completableJob, continuationInterceptor);
        return continuationInterceptor.plus(transactionElement).plus(ThreadContextElementKt.m158650a(roomDatabase2.getSuspendingTransactionId(), Boxing.m151437e(System.identityHashCode(completableJob))));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x007b A[PHI: r7
      0x007b: PHI (r7v11 java.lang.Object) = (r7v8 java.lang.Object), (r7v1 java.lang.Object) binds: [B:26:0x0078, B:12:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m40566d(RoomDatabase roomDatabase, Function1 function1, Continuation continuation) {
        RoomDatabaseKt$withTransaction$1 roomDatabaseKt$withTransaction$1;
        if (continuation instanceof RoomDatabaseKt$withTransaction$1) {
            roomDatabaseKt$withTransaction$1 = (RoomDatabaseKt$withTransaction$1) continuation;
            int i3 = roomDatabaseKt$withTransaction$1.f47237o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                roomDatabaseKt$withTransaction$1.f47237o = i3 - Integer.MIN_VALUE;
            } else {
                roomDatabaseKt$withTransaction$1 = new RoomDatabaseKt$withTransaction$1(continuation);
            }
        } else {
            roomDatabaseKt$withTransaction$1 = new RoomDatabaseKt$withTransaction$1(continuation);
        }
        Object objM40565c = roomDatabaseKt$withTransaction$1.f47236n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = roomDatabaseKt$withTransaction$1.f47237o;
        if (i4 != 0) {
            if (i4 == 1) {
                function1 = (Function1) roomDatabaseKt$withTransaction$1.f47235m;
                roomDatabase = (RoomDatabase) roomDatabaseKt$withTransaction$1.f47234l;
                ResultKt.m150695b(objM40565c);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM40565c);
            }
            return objM40565c;
        }
        ResultKt.m150695b(objM40565c);
        TransactionElement transactionElement = (TransactionElement) roomDatabaseKt$withTransaction$1.getContext().get(TransactionElement.INSTANCE);
        if (transactionElement == null || (transactionDispatcher = transactionElement.getTransactionDispatcher()) == null) {
            roomDatabaseKt$withTransaction$1.f47234l = roomDatabase;
            roomDatabaseKt$withTransaction$1.f47235m = function1;
            roomDatabaseKt$withTransaction$1.f47237o = 1;
            objM40565c = m40565c(roomDatabase, roomDatabaseKt$withTransaction$1);
            if (objM40565c == objF) {
                return objF;
            }
        }
        RoomDatabaseKt$withTransaction$2 roomDatabaseKt$withTransaction$2 = new RoomDatabaseKt$withTransaction$2(roomDatabase, function1, null);
        roomDatabaseKt$withTransaction$1.f47234l = null;
        roomDatabaseKt$withTransaction$1.f47235m = null;
        roomDatabaseKt$withTransaction$1.f47237o = 2;
        objM40565c = BuildersKt.m158288g(transactionDispatcher, roomDatabaseKt$withTransaction$2, roomDatabaseKt$withTransaction$1);
        if (objM40565c == objF) {
            return objF;
        }
        return objM40565c;
        CoroutineContext transactionDispatcher = (CoroutineContext) objM40565c;
        RoomDatabaseKt$withTransaction$2 roomDatabaseKt$withTransaction$3 = new RoomDatabaseKt$withTransaction$2(roomDatabase, function1, null);
        roomDatabaseKt$withTransaction$1.f47234l = null;
        roomDatabaseKt$withTransaction$1.f47235m = null;
        roomDatabaseKt$withTransaction$1.f47237o = 2;
        objM40565c = BuildersKt.m158288g(transactionDispatcher, roomDatabaseKt$withTransaction$3, roomDatabaseKt$withTransaction$1);
        if (objM40565c == objF) {
            return objF;
        }
        return objM40565c;
    }
}
