package androidx.content.core;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001JF\u0010\t\u001a\u00028\u000021\u0010\b\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, m150671d2 = {"androidx/datastore/core/SingleProcessDataStore$readAndInit$api$1", "Landroidx/datastore/core/InitializerApi;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "t", "Lkotlin/coroutines/Continuation;", "", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datastore-core"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SingleProcessDataStore$readAndInit$api$1<T> implements InitializerApi<T> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Mutex f36454a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Ref.BooleanRef f36455b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Ref.ObjectRef f36456c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ SingleProcessDataStore f36457d;

    SingleProcessDataStore$readAndInit$api$1(Mutex mutex, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, SingleProcessDataStore singleProcessDataStore) {
        this.f36454a = mutex;
        this.f36455b = booleanRef;
        this.f36456c = objectRef;
        this.f36457d = singleProcessDataStore;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ba A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:21:0x0052, B:36:0x00b2, B:38:0x00ba), top: B:53:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.content.core.InitializerApi
    /* JADX INFO: renamed from: a */
    public Object mo28967a(Function2 function2, Continuation continuation) throws Throwable {
        SingleProcessDataStore$readAndInit$api$1$updateData$1 singleProcessDataStore$readAndInit$api$1$updateData$1;
        Mutex mutex;
        SingleProcessDataStore singleProcessDataStore;
        Ref.BooleanRef booleanRef;
        Ref.ObjectRef objectRef;
        Mutex mutex2;
        Mutex mutex3;
        SingleProcessDataStore singleProcessDataStore2;
        Object obj;
        Ref.ObjectRef objectRef2;
        if (continuation instanceof SingleProcessDataStore$readAndInit$api$1$updateData$1) {
            singleProcessDataStore$readAndInit$api$1$updateData$1 = (SingleProcessDataStore$readAndInit$api$1$updateData$1) continuation;
            int i3 = singleProcessDataStore$readAndInit$api$1$updateData$1.f36465s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readAndInit$api$1$updateData$1.f36465s = i3 - Integer.MIN_VALUE;
            } else {
                singleProcessDataStore$readAndInit$api$1$updateData$1 = new SingleProcessDataStore$readAndInit$api$1$updateData$1(this, continuation);
            }
        } else {
            singleProcessDataStore$readAndInit$api$1$updateData$1 = new SingleProcessDataStore$readAndInit$api$1$updateData$1(this, continuation);
        }
        Object obj2 = singleProcessDataStore$readAndInit$api$1$updateData$1.f36463q;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = singleProcessDataStore$readAndInit$api$1$updateData$1.f36465s;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj2);
                mutex = this.f36454a;
                Ref.BooleanRef booleanRef2 = this.f36455b;
                Ref.ObjectRef objectRef3 = this.f36456c;
                singleProcessDataStore = this.f36457d;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f36458l = function2;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f36459m = mutex;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f36460n = booleanRef2;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f36461o = objectRef3;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f36462p = singleProcessDataStore;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f36465s = 1;
                if (mutex.mo159705d(null, singleProcessDataStore$readAndInit$api$1$updateData$1) == objF) {
                    return objF;
                }
                booleanRef = booleanRef2;
                objectRef = objectRef3;
            } else {
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj = singleProcessDataStore$readAndInit$api$1$updateData$1.f36460n;
                        objectRef2 = (Ref.ObjectRef) singleProcessDataStore$readAndInit$api$1$updateData$1.f36459m;
                        mutex2 = (Mutex) singleProcessDataStore$readAndInit$api$1$updateData$1.f36458l;
                        try {
                            ResultKt.m150695b(obj2);
                            objectRef2.f175969b = obj;
                            objectRef = objectRef2;
                            Object obj3 = objectRef.f175969b;
                            mutex2.mo159706e(null);
                            return obj3;
                        } catch (Throwable th) {
                            th = th;
                            mutex2.mo159706e(null);
                            throw th;
                        }
                    }
                    singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$api$1$updateData$1.f36460n;
                    objectRef = (Ref.ObjectRef) singleProcessDataStore$readAndInit$api$1$updateData$1.f36459m;
                    mutex3 = (Mutex) singleProcessDataStore$readAndInit$api$1$updateData$1.f36458l;
                    try {
                        ResultKt.m150695b(obj2);
                        if (Intrinsics.m151739e(obj2, objectRef.f175969b)) {
                            mutex2 = mutex3;
                        } else {
                            singleProcessDataStore$readAndInit$api$1$updateData$1.f36458l = mutex3;
                            singleProcessDataStore$readAndInit$api$1$updateData$1.f36459m = objectRef;
                            singleProcessDataStore$readAndInit$api$1$updateData$1.f36460n = obj2;
                            singleProcessDataStore$readAndInit$api$1$updateData$1.f36465s = 3;
                            if (singleProcessDataStore2.m28998z(obj2, singleProcessDataStore$readAndInit$api$1$updateData$1) == objF) {
                                return objF;
                            }
                            obj = obj2;
                            objectRef2 = objectRef;
                            mutex2 = mutex3;
                            objectRef2.f175969b = obj;
                            objectRef = objectRef2;
                        }
                        Object obj4 = objectRef.f175969b;
                        mutex2.mo159706e(null);
                        return obj4;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2 = mutex3;
                        mutex2.mo159706e(null);
                        throw th;
                    }
                }
                SingleProcessDataStore singleProcessDataStore3 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$api$1$updateData$1.f36462p;
                objectRef = (Ref.ObjectRef) singleProcessDataStore$readAndInit$api$1$updateData$1.f36461o;
                booleanRef = (Ref.BooleanRef) singleProcessDataStore$readAndInit$api$1$updateData$1.f36460n;
                Mutex mutex4 = (Mutex) singleProcessDataStore$readAndInit$api$1$updateData$1.f36459m;
                Function2 function3 = (Function2) singleProcessDataStore$readAndInit$api$1$updateData$1.f36458l;
                ResultKt.m150695b(obj2);
                mutex = mutex4;
                singleProcessDataStore = singleProcessDataStore3;
                function2 = function3;
            }
            if (booleanRef.f175962b) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = objectRef.f175969b;
            singleProcessDataStore$readAndInit$api$1$updateData$1.f36458l = mutex;
            singleProcessDataStore$readAndInit$api$1$updateData$1.f36459m = objectRef;
            singleProcessDataStore$readAndInit$api$1$updateData$1.f36460n = singleProcessDataStore;
            singleProcessDataStore$readAndInit$api$1$updateData$1.f36461o = null;
            singleProcessDataStore$readAndInit$api$1$updateData$1.f36462p = null;
            singleProcessDataStore$readAndInit$api$1$updateData$1.f36465s = 2;
            Object objInvoke = function2.invoke(obj5, singleProcessDataStore$readAndInit$api$1$updateData$1);
            if (objInvoke == objF) {
                return objF;
            }
            mutex3 = mutex;
            obj2 = objInvoke;
            singleProcessDataStore2 = singleProcessDataStore;
            if (Intrinsics.m151739e(obj2, objectRef.f175969b)) {
                singleProcessDataStore$readAndInit$api$1$updateData$1.f36458l = mutex3;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f36459m = objectRef;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f36460n = obj2;
                singleProcessDataStore$readAndInit$api$1$updateData$1.f36465s = 3;
                if (singleProcessDataStore2.m28998z(obj2, singleProcessDataStore$readAndInit$api$1$updateData$1) == objF) {
                    return objF;
                }
                obj = obj2;
                objectRef2 = objectRef;
                mutex2 = mutex3;
                objectRef2.f175969b = obj;
                objectRef = objectRef2;
            } else {
                mutex2 = mutex3;
            }
            Object obj6 = objectRef.f175969b;
            mutex2.mo159706e(null);
            return obj6;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.mo159706e(null);
            throw th;
        }
    }
}
