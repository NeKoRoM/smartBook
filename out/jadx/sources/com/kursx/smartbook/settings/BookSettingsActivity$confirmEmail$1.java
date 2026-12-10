package com.kursx.smartbook.settings;

import android.net.Uri;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.auth.usecase.ConfirmEmailUseCase;
import com.kursx.smartbook.shared.dto.UserResponse;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.BookSettingsActivity$confirmEmail$1", m151441f = "BookSettingsActivity.kt", m151442l = {IronSourceConstants.RETRY_LIMIT}, m151443m = "invokeSuspend")
final class BookSettingsActivity$confirmEmail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115205l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f115206m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Uri f115207n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ BookSettingsActivity f115208o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookSettingsActivity$confirmEmail$1(Uri uri, BookSettingsActivity bookSettingsActivity, Continuation continuation) {
        super(2, continuation);
        this.f115207n = uri;
        this.f115208o = bookSettingsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BookSettingsActivity$confirmEmail$1 bookSettingsActivity$confirmEmail$1 = new BookSettingsActivity$confirmEmail$1(this.f115207n, this.f115208o, continuation);
        bookSettingsActivity$confirmEmail$1.f115206m = obj;
        return bookSettingsActivity$confirmEmail$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BookSettingsActivity$confirmEmail$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115205l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                String string = this.f115207n.toString();
                Intrinsics.m151743i(string, "toString(...)");
                if (StringsKt.m158007W(string, "user/confirmation", false, 2, null)) {
                    BookSettingsActivity bookSettingsActivity = this.f115208o;
                    Uri uri = this.f115207n;
                    Result.Companion companion = Result.INSTANCE;
                    ConfirmEmailUseCase confirmEmailUseCaseM106608u0 = bookSettingsActivity.m106608u0();
                    String queryParameter = uri.getQueryParameter("token");
                    Intrinsics.m151741g(queryParameter);
                    this.f115205l = 1;
                    obj = confirmEmailUseCaseM106608u0.invoke(queryParameter, this);
                    if (obj == objF) {
                        return objF;
                    }
                }
                return Unit.f175455a;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            Result.m150685b((UserResponse) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m150685b(ResultKt.m150694a(th));
        }
        return Unit.f175455a;
    }
}
