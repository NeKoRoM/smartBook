package com.kursx.smartbook.offline;

import android.content.Context;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.server.api.TranslationApi;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import retrofit2.Response;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/db/table/BookEntity;", "it", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$3$1", m151441f = "OfflineLoaderDialog.kt", m151442l = {498}, m151443m = "invokeSuspend")
final class OfflineLoaderDialog$initButton$3$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super BookEntity>, Object> {

    /* JADX INFO: renamed from: l */
    int f111627l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OfflineLoaderDialog f111628m;

    /* JADX INFO: renamed from: com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$3$1$1 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.offline.OfflineLoaderDialog$initButton$3$1$1", m151441f = "OfflineLoaderDialog.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C149911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f111629l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ OfflineLoaderDialog f111630m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ IOException f111631n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C149911(OfflineLoaderDialog offlineLoaderDialog, IOException iOException, Continuation continuation) {
            super(2, continuation);
            this.f111630m = offlineLoaderDialog;
            this.f111631n = iOException;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C149911(this.f111630m, this.f111631n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C149911) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f111629l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            Context contextRequireContext = this.f111630m.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            ContextExtensionsKt.m101034f(contextRequireContext, IOExtensionsKt.m106298u(this.f111631n, this.f111630m.m104299R0(), this.f111630m.m104289H0(), this.f111630m.m104294M0()), 0, 2, null);
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OfflineLoaderDialog$initButton$3$1(OfflineLoaderDialog offlineLoaderDialog, Continuation continuation) {
        super(2, continuation);
        this.f111628m = offlineLoaderDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OfflineLoaderDialog$initButton$3$1(this.f111628m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((OfflineLoaderDialog$initButton$3$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111627l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            try {
                Response responseExecute = TranslationApi.DefaultImpls.m106242a(TranslatorApiProvider.m106249j(this.f111628m.m104301T0(), null, 1, null), this.f111628m.m104282y0().m101713r(), null, 2, null).execute();
                BookEntity bookEntity = (BookEntity) responseExecute.m165518a();
                if (responseExecute.m165521e() && bookEntity != null) {
                    return bookEntity;
                }
            } catch (IOException e3) {
                MainCoroutineDispatcher mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
                C149911 c149911 = new C149911(this.f111628m, e3, null);
                this.f111627l = 1;
                if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, c149911, this) == objF) {
                    return objF;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return null;
    }
}
