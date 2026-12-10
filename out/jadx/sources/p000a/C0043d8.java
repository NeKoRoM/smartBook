package p000a;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import ru.yoomoney.sdk.kassa.payments.R;
import spay.sdk.C27904a;
import spay.sdk.SPaySdkApp;
import spay.sdk.domain.model.response.ContentResponse;

/* JADX INFO: renamed from: a.d8 */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetSessionStatusUseCase$invoke$2", m151441f = "GetSessionStatusUseCase.kt", m151442l = {47, IronSourceConstants.SET_WATERFALL_CONFIGURATION}, m151443m = "invokeSuspend")
public final class C0043d8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f312l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0144n8 f313m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C0203t7 f314n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ CoroutineDispatcher f315o;

    /* JADX INFO: renamed from: a.d8$a */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetSessionStatusUseCase$invoke$2$handledData$1", m151441f = "GetSessionStatusUseCase.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function1<Continuation<? super ContentResponse<Unit>>, Object> {

        /* JADX INFO: renamed from: l */
        public int f316l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0144n8 f317m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0203t7 f318n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0144n8 c0144n8, C0203t7 c0203t7, Continuation continuation) {
            super(1, continuation);
            this.f317m = c0144n8;
            this.f318n = c0203t7;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new a(this.f317m, this.f318n, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((a) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f316l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                InterfaceC0208u2 interfaceC0208u2 = this.f317m.f821a;
                String str = this.f318n.f1069a;
                this.f316l = 1;
                obj = interfaceC0208u2.mo42a(str, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: a.d8$b */
    @DebugMetadata(m151440c = "spay.sdk.domain.useCase.GetSessionStatusUseCase$invoke$2$handledData$2", m151441f = "GetSessionStatusUseCase.kt", m151442l = {61}, m151443m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f319l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ C0144n8 f320m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ C0203t7 f321n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ CoroutineDispatcher f322o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0144n8 c0144n8, C0203t7 c0203t7, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
            super(1, continuation);
            this.f320m = c0144n8;
            this.f321n = c0203t7;
            this.f322o = coroutineDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new b(this.f320m, this.f321n, this.f322o, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f319l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                C0144n8 c0144n8 = this.f320m;
                C0203t7 c0203t7 = this.f321n;
                CoroutineDispatcher coroutineDispatcher = this.f322o;
                this.f319l = 1;
                if (AbstractC0120l4.m112a(c0144n8, c0203t7, coroutineDispatcher, this) == objF) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0043d8(C0144n8 c0144n8, C0203t7 c0203t7, CoroutineDispatcher coroutineDispatcher, Continuation continuation) {
        super(2, continuation);
        this.f313m = c0144n8;
        this.f314n = c0203t7;
        this.f315o = coroutineDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0043d8(this.f313m, this.f314n, this.f315o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0043d8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0129m3 c0129m3;
        C27904a.c cVarM167463c;
        C0096j0.a aVar;
        ContentResponse contentResponse;
        AbstractC0172q6 abstractC0172q6M16a;
        List listMo87g;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f312l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C0144n8 c0144n8 = this.f313m;
            if (c0144n8.f823c.mo92i() && c0144n8.f823c.mo80c()) {
                c0129m3 = new C0129m3(C0253y7.m156a(R.string.f191530q), "CommonLoading");
            } else {
                C27904a config = SPaySdkApp.INSTANCE.getInstance().getConfig();
                String text = (config == null || (cVarM167463c = config.m167463c()) == null) ? null : cVarM167463c.m167470a();
                if (text == null) {
                    text = "";
                }
                Intrinsics.m151744j(text, "text");
                c0129m3 = new C0129m3(new InterfaceC0153o7.b(text), "TransitionToBankLoading");
            }
            this.f313m.f822b.mo31a(new AbstractC0172q6.g(c0129m3));
            if (this.f313m.f823c.mo92i() && this.f313m.f823c.mo80c()) {
                C0144n8 c0144n9 = this.f313m;
                C0096j0 c0096j0 = c0144n9.f824d;
                a aVar2 = new a(c0144n9, this.f314n, null);
                b bVar = new b(this.f313m, this.f314n, this.f315o, null);
                this.f312l = 2;
                obj = c0096j0.m105a(aVar2, bVar, this);
                if (obj == objF) {
                    return objF;
                }
                aVar = (C0096j0.a) obj;
                C0144n8 c0144n10 = this.f313m;
                contentResponse = aVar.f552a;
                if (contentResponse != null) {
                    abstractC0172q6M16a = aVar.f553b;
                    if (abstractC0172q6M16a == null) {
                        abstractC0172q6M16a = C0020b7.m16a();
                    }
                } else if (contentResponse.isSuccess()) {
                    abstractC0172q6M16a = new AbstractC0172q6.n(AbstractC0185s.a.f998a);
                } else {
                    abstractC0172q6M16a = new AbstractC0172q6.n(AbstractC0185s.a.f998a);
                }
                c0144n10.f822b.mo31a(abstractC0172q6M16a);
            } else {
                this.f312l = 1;
                if (DelayKt.m158438b(500L, this) == objF) {
                    return objF;
                }
                this.f313m.f822b.mo31a(new AbstractC0172q6.n(AbstractC0185s.a.f998a));
                this.f313m.f823c.mo73a(InterfaceC0087i1.a.ALL_RESPONSES);
            }
        } else if (i3 == 1) {
            ResultKt.m150695b(obj);
            this.f313m.f822b.mo31a(new AbstractC0172q6.n(AbstractC0185s.a.f998a));
            this.f313m.f823c.mo73a(InterfaceC0087i1.a.ALL_RESPONSES);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            aVar = (C0096j0.a) obj;
            C0144n8 c0144n11 = this.f313m;
            contentResponse = aVar.f552a;
            if (contentResponse != null) {
                abstractC0172q6M16a = aVar.f553b;
                if (abstractC0172q6M16a == null) {
                    abstractC0172q6M16a = C0020b7.m16a();
                }
            } else if (contentResponse.isSuccess() || (listMo87g = c0144n11.f823c.mo87g()) == null || listMo87g.isEmpty()) {
                abstractC0172q6M16a = new AbstractC0172q6.n(AbstractC0185s.a.f998a);
            } else {
                abstractC0172q6M16a = new AbstractC0172q6.n(AbstractC0185s.b.f999a);
            }
            c0144n11.f822b.mo31a(abstractC0172q6M16a);
        }
        return Unit.f175455a;
    }
}
