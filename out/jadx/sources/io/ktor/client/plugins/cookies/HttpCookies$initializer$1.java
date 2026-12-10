package io.ktor.client.plugins.cookies;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cookies.HttpCookies$initializer$1", m151441f = "HttpCookies.kt", m151442l = {29}, m151443m = "invokeSuspend")
final class HttpCookies$initializer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f167254l;

    /* JADX INFO: renamed from: m */
    Object f167255m;

    /* JADX INFO: renamed from: n */
    int f167256n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HttpCookies f167257o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HttpCookies$initializer$1(HttpCookies httpCookies, Continuation continuation) {
        super(2, continuation);
        this.f167257o = httpCookies;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HttpCookies$initializer$1(this.f167257o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HttpCookies$initializer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HttpCookies httpCookies;
        Iterator it;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f167256n;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            List list = this.f167257o.defaults;
            httpCookies = this.f167257o;
            it = list.iterator();
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.f167255m;
            httpCookies = (HttpCookies) this.f167254l;
            ResultKt.m150695b(obj);
        }
        while (it.hasNext()) {
            Function2 function2 = (Function2) it.next();
            CookiesStorage cookiesStorage = httpCookies.storage;
            this.f167254l = httpCookies;
            this.f167255m = it;
            this.f167256n = 1;
            if (function2.invoke(cookiesStorage, this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
