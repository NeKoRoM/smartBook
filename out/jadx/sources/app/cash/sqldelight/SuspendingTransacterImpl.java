package app.cash.sqldelight;

import app.cash.sqldelight.p011db.QueryResult;
import app.cash.sqldelight.p011db.SqlDriver;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JM\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2-\u0010\u000f\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\n¢\u0006\u0002\b\u000eH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lapp/cash/sqldelight/SuspendingTransacterImpl;", "Lapp/cash/sqldelight/BaseTransacterImpl;", "Lapp/cash/sqldelight/SuspendingTransacter;", "Lapp/cash/sqldelight/db/SqlDriver;", "driver", "<init>", "(Lapp/cash/sqldelight/db/SqlDriver;)V", "R", "", "noEnclosing", "Lkotlin/Function2;", "Lapp/cash/sqldelight/SuspendingTransactionWrapper;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "wrapperBody", CampaignEx.JSON_KEY_AD_Q, "(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class SuspendingTransacterImpl extends BaseTransacterImpl implements SuspendingTransacter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuspendingTransacterImpl(SqlDriver driver) {
        super(driver);
        Intrinsics.m151744j(driver, "driver");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x0102 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0103  */
    /* JADX WARN: Code duplicated, block: B:56:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public final Object m42594q(boolean z2, Function2 function2, Continuation continuation) {
        SuspendingTransacterImpl$transactionWithWrapper$1 suspendingTransacterImpl$transactionWithWrapper$1;
        SuspendingTransacterImpl suspendingTransacterImpl;
        Transacter.Transaction transaction;
        Transacter.Transaction transactionM42598d;
        Throwable th;
        Transacter.Transaction transaction2;
        Transacter.Transaction transaction3;
        QueryResult queryResultM42600f;
        SuspendingTransacterImpl suspendingTransacterImpl2;
        Object obj;
        Transacter.Transaction transaction4;
        Transacter.Transaction transaction5;
        Transacter.Transaction transaction6;
        QueryResult queryResultM42600f2;
        Transacter.Transaction transaction7;
        Object obj2;
        SuspendingTransacterImpl suspendingTransacterImpl3;
        if (continuation instanceof SuspendingTransacterImpl$transactionWithWrapper$1) {
            suspendingTransacterImpl$transactionWithWrapper$1 = (SuspendingTransacterImpl$transactionWithWrapper$1) continuation;
            int i3 = suspendingTransacterImpl$transactionWithWrapper$1.f49479t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                suspendingTransacterImpl$transactionWithWrapper$1.f49479t = i3 - Integer.MIN_VALUE;
            } else {
                suspendingTransacterImpl$transactionWithWrapper$1 = new SuspendingTransacterImpl$transactionWithWrapper$1(this, continuation);
            }
        } else {
            suspendingTransacterImpl$transactionWithWrapper$1 = new SuspendingTransacterImpl$transactionWithWrapper$1(this, continuation);
        }
        Object objMo42628d = suspendingTransacterImpl$transactionWithWrapper$1.f49477r;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = suspendingTransacterImpl$transactionWithWrapper$1.f49479t;
        Object obj3 = null;
        if (i4 == 0) {
            ResultKt.m150695b(objMo42628d);
            QueryResult queryResultMo42650t1 = getDriver().mo42650t1();
            suspendingTransacterImpl$transactionWithWrapper$1.f49471l = this;
            suspendingTransacterImpl$transactionWithWrapper$1.f49472m = function2;
            suspendingTransacterImpl$transactionWithWrapper$1.f49476q = z2;
            suspendingTransacterImpl$transactionWithWrapper$1.f49479t = 1;
            objMo42628d = queryResultMo42650t1.mo42628d(suspendingTransacterImpl$transactionWithWrapper$1);
            if (objMo42628d == objF) {
                return objF;
            }
            suspendingTransacterImpl = this;
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    Transacter.Transaction transaction8 = (Transacter.Transaction) suspendingTransacterImpl$transactionWithWrapper$1.f49473n;
                    Transacter.Transaction transaction9 = (Transacter.Transaction) suspendingTransacterImpl$transactionWithWrapper$1.f49472m;
                    suspendingTransacterImpl = (SuspendingTransacterImpl) suspendingTransacterImpl$transactionWithWrapper$1.f49471l;
                    try {
                        ResultKt.m150695b(objMo42628d);
                        transaction3 = transaction9;
                        transaction2 = transaction8;
                        transaction6 = transaction3;
                        try {
                            transaction6.m42609o(true);
                            queryResultM42600f2 = transaction6.m42600f();
                            suspendingTransacterImpl$transactionWithWrapper$1.f49471l = suspendingTransacterImpl;
                            suspendingTransacterImpl$transactionWithWrapper$1.f49472m = transaction6;
                            suspendingTransacterImpl$transactionWithWrapper$1.f49473n = transaction2;
                            suspendingTransacterImpl$transactionWithWrapper$1.f49474o = objMo42628d;
                            suspendingTransacterImpl$transactionWithWrapper$1.f49479t = 3;
                            if (queryResultM42600f2.mo42628d(suspendingTransacterImpl$transactionWithWrapper$1) == objF) {
                                return objF;
                            }
                            transaction7 = transaction6;
                            obj2 = objMo42628d;
                            suspendingTransacterImpl3 = suspendingTransacterImpl;
                        } catch (Throwable th2) {
                            transactionM42598d = transaction2;
                            obj3 = objMo42628d;
                            th = th2;
                            transaction = transaction6;
                            queryResultM42600f = transaction.m42600f();
                            suspendingTransacterImpl$transactionWithWrapper$1.f49471l = suspendingTransacterImpl;
                            suspendingTransacterImpl$transactionWithWrapper$1.f49472m = transaction;
                            suspendingTransacterImpl$transactionWithWrapper$1.f49473n = transactionM42598d;
                            suspendingTransacterImpl$transactionWithWrapper$1.f49474o = th;
                            suspendingTransacterImpl$transactionWithWrapper$1.f49475p = obj3;
                            suspendingTransacterImpl$transactionWithWrapper$1.f49479t = 4;
                            if (queryResultM42600f.mo42628d(suspendingTransacterImpl$transactionWithWrapper$1) == objF) {
                                return objF;
                            }
                            suspendingTransacterImpl2 = suspendingTransacterImpl;
                            obj = obj3;
                            transaction4 = transactionM42598d;
                            transaction5 = transaction;
                            return suspendingTransacterImpl2.m42579o(transaction5, transaction4, th, obj);
                        }
                    } catch (Throwable th3) {
                        transactionM42598d = transaction8;
                        transaction = transaction9;
                        th = th3;
                        queryResultM42600f = transaction.m42600f();
                        suspendingTransacterImpl$transactionWithWrapper$1.f49471l = suspendingTransacterImpl;
                        suspendingTransacterImpl$transactionWithWrapper$1.f49472m = transaction;
                        suspendingTransacterImpl$transactionWithWrapper$1.f49473n = transactionM42598d;
                        suspendingTransacterImpl$transactionWithWrapper$1.f49474o = th;
                        suspendingTransacterImpl$transactionWithWrapper$1.f49475p = obj3;
                        suspendingTransacterImpl$transactionWithWrapper$1.f49479t = 4;
                        if (queryResultM42600f.mo42628d(suspendingTransacterImpl$transactionWithWrapper$1) == objF) {
                            return objF;
                        }
                        suspendingTransacterImpl2 = suspendingTransacterImpl;
                        obj = obj3;
                        transaction4 = transactionM42598d;
                        transaction5 = transaction;
                        return suspendingTransacterImpl2.m42579o(transaction5, transaction4, th, obj);
                    }
                } else {
                    if (i4 != 3) {
                        if (i4 == 4) {
                            obj = suspendingTransacterImpl$transactionWithWrapper$1.f49475p;
                            th = (Throwable) suspendingTransacterImpl$transactionWithWrapper$1.f49474o;
                            transaction4 = (Transacter.Transaction) suspendingTransacterImpl$transactionWithWrapper$1.f49473n;
                            transaction5 = (Transacter.Transaction) suspendingTransacterImpl$transactionWithWrapper$1.f49472m;
                            suspendingTransacterImpl2 = (SuspendingTransacterImpl) suspendingTransacterImpl$transactionWithWrapper$1.f49471l;
                            ResultKt.m150695b(objMo42628d);
                            return suspendingTransacterImpl2.m42579o(transaction5, transaction4, th, obj);
                        }
                        if (i4 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Object obj4 = suspendingTransacterImpl$transactionWithWrapper$1.f49474o;
                        Transacter.Transaction transaction10 = (Transacter.Transaction) suspendingTransacterImpl$transactionWithWrapper$1.f49473n;
                        Transacter.Transaction transaction11 = (Transacter.Transaction) suspendingTransacterImpl$transactionWithWrapper$1.f49472m;
                        SuspendingTransacterImpl suspendingTransacterImpl4 = (SuspendingTransacterImpl) suspendingTransacterImpl$transactionWithWrapper$1.f49471l;
                        ResultKt.m150695b(objMo42628d);
                        return suspendingTransacterImpl4.m42579o(transaction11, transaction10, null, obj4);
                    }
                    obj2 = suspendingTransacterImpl$transactionWithWrapper$1.f49474o;
                    transaction2 = (Transacter.Transaction) suspendingTransacterImpl$transactionWithWrapper$1.f49473n;
                    transaction7 = (Transacter.Transaction) suspendingTransacterImpl$transactionWithWrapper$1.f49472m;
                    suspendingTransacterImpl3 = (SuspendingTransacterImpl) suspendingTransacterImpl$transactionWithWrapper$1.f49471l;
                    ResultKt.m150695b(objMo42628d);
                }
                return suspendingTransacterImpl3.m42579o(transaction7, transaction2, null, obj2);
            }
            z2 = suspendingTransacterImpl$transactionWithWrapper$1.f49476q;
            function2 = (Function2) suspendingTransacterImpl$transactionWithWrapper$1.f49472m;
            suspendingTransacterImpl = (SuspendingTransacterImpl) suspendingTransacterImpl$transactionWithWrapper$1.f49471l;
            ResultKt.m150695b(objMo42628d);
        }
        transaction = (Transacter.Transaction) objMo42628d;
        transactionM42598d = transaction.m42598d();
        if (transactionM42598d != null && z2) {
            throw new IllegalStateException("Already in a transaction");
        }
        try {
            transaction.m42610p(suspendingTransacterImpl);
            SuspendingTransactionWrapper suspendingTransactionWrapper = new SuspendingTransactionWrapper(transaction);
            suspendingTransacterImpl$transactionWithWrapper$1.f49471l = suspendingTransacterImpl;
            suspendingTransacterImpl$transactionWithWrapper$1.f49472m = transaction;
            suspendingTransacterImpl$transactionWithWrapper$1.f49473n = transactionM42598d;
            suspendingTransacterImpl$transactionWithWrapper$1.f49479t = 2;
            Object objInvoke = function2.invoke(suspendingTransactionWrapper, suspendingTransacterImpl$transactionWithWrapper$1);
            if (objInvoke == objF) {
                return objF;
            }
            transaction2 = transactionM42598d;
            transaction3 = transaction;
            objMo42628d = objInvoke;
            transaction6 = transaction3;
            transaction6.m42609o(true);
            queryResultM42600f2 = transaction6.m42600f();
            suspendingTransacterImpl$transactionWithWrapper$1.f49471l = suspendingTransacterImpl;
            suspendingTransacterImpl$transactionWithWrapper$1.f49472m = transaction6;
            suspendingTransacterImpl$transactionWithWrapper$1.f49473n = transaction2;
            suspendingTransacterImpl$transactionWithWrapper$1.f49474o = objMo42628d;
            suspendingTransacterImpl$transactionWithWrapper$1.f49479t = 3;
            if (queryResultM42600f2.mo42628d(suspendingTransacterImpl$transactionWithWrapper$1) == objF) {
                return objF;
            }
            transaction7 = transaction6;
            obj2 = objMo42628d;
            suspendingTransacterImpl3 = suspendingTransacterImpl;
            return suspendingTransacterImpl3.m42579o(transaction7, transaction2, null, obj2);
        } catch (Throwable th4) {
            th = th4;
            queryResultM42600f = transaction.m42600f();
            suspendingTransacterImpl$transactionWithWrapper$1.f49471l = suspendingTransacterImpl;
            suspendingTransacterImpl$transactionWithWrapper$1.f49472m = transaction;
            suspendingTransacterImpl$transactionWithWrapper$1.f49473n = transactionM42598d;
            suspendingTransacterImpl$transactionWithWrapper$1.f49474o = th;
            suspendingTransacterImpl$transactionWithWrapper$1.f49475p = obj3;
            suspendingTransacterImpl$transactionWithWrapper$1.f49479t = 4;
            if (queryResultM42600f.mo42628d(suspendingTransacterImpl$transactionWithWrapper$1) == objF) {
                return objF;
            }
            suspendingTransacterImpl2 = suspendingTransacterImpl;
            obj = obj3;
            transaction4 = transactionM42598d;
            transaction5 = transaction;
            return suspendingTransacterImpl2.m42579o(transaction5, transaction4, th, obj);
        }
    }
}
