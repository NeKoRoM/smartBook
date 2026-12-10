package p000a;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import zone.bi.mobile.fingerprint.api.ParameterGroup;
import zone.bi.mobile.fingerprint.api.ParameterType;

/* JADX INFO: renamed from: a.m6 */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetDeviceInfoUseCase$invoke$2", m151441f = "GetDeviceInfoUseCase.kt", m151442l = {}, m151443m = "invokeSuspend")
public final class C0132m6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0142n6 f723l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0132m6(C0142n6 c0142n6, Continuation continuation) {
        super(2, continuation);
        this.f723l = c0142n6;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0132m6(this.f723l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0132m6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        ResultKt.m150695b(obj);
        InterfaceC0084h8 interfaceC0084h8 = this.f723l.f820a;
        ParameterType[] parameterTypes = ParameterGroup.MIX_BASIC_WITH_COORD.getParameterTypes();
        Intrinsics.m151743i(parameterTypes, "MIX_BASIC_WITH_COORD.parameterTypes");
        String str = (String) interfaceC0084h8.mo69a(new C0150o4(ArraysKt.m150870g(parameterTypes)));
        Intrinsics.m151744j(str, "<this>");
        return StringsKt.m157963J(str, "\n", "", false, 4, null);
    }
}
