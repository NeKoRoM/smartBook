package p000a;

import androidx.appcompat.app.AppCompatActivity;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.RepeatOnLifecycleKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import spay.sdk.RedirectActivity;

/* JADX INFO: renamed from: a.t2 */
/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(m151440c = "spay.sdk.RedirectActivity$observeViewModel$$inlined$observeEvent$default$1", m151441f = "RedirectActivity.kt", m151442l = {40}, m151443m = "invokeSuspend")
@SourceDebugExtension
public final class C0198t2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f1046l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ AppCompatActivity f1047m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Lifecycle.State f1048n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Flow f1049o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ RedirectActivity f1050p;

    /* JADX INFO: renamed from: a.t2$a */
    /* JADX INFO: loaded from: classes10.dex */
    @DebugMetadata(m151440c = "spay.sdk.RedirectActivity$observeViewModel$$inlined$observeEvent$default$1$1", m151441f = "RedirectActivity.kt", m151442l = {41}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        public int f1051l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Flow f1052m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ RedirectActivity f1053n;

        /* JADX INFO: renamed from: a.t2$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes6.dex */
        @SourceDebugExtension
        public static final class C28211a<T> implements FlowCollector {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ RedirectActivity f1054b;

            public C28211a(RedirectActivity redirectActivity) {
                this.f1054b = redirectActivity;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                C0002a0 c0002a0 = (C0002a0) obj;
                C0128m2 block = new C0128m2(this.f1054b);
                c0002a0.getClass();
                Intrinsics.m151744j(block, "block");
                if (!c0002a0.f49b) {
                    c0002a0.f49b = true;
                    block.invoke(c0002a0.f48a);
                }
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Flow flow, Continuation continuation, RedirectActivity redirectActivity) {
            super(2, continuation);
            this.f1052m = flow;
            this.f1053n = redirectActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new a(this.f1052m, continuation, this.f1053n);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f1051l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Flow flow = this.f1052m;
                C28211a c28211a = new C28211a(this.f1053n);
                this.f1051l = 1;
                if (flow.collect(c28211a, this) == objF) {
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
    public C0198t2(AppCompatActivity appCompatActivity, Lifecycle.State state, Flow flow, Continuation continuation, RedirectActivity redirectActivity) {
        super(2, continuation);
        this.f1047m = appCompatActivity;
        this.f1048n = state;
        this.f1049o = flow;
        this.f1050p = redirectActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C0198t2(this.f1047m, this.f1048n, this.f1049o, continuation, this.f1050p);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0198t2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f1046l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            AppCompatActivity appCompatActivity = this.f1047m;
            Lifecycle.State state = this.f1048n;
            a aVar = new a(this.f1049o, null, this.f1050p);
            this.f1046l = 1;
            if (RepeatOnLifecycleKt.m31416b(appCompatActivity, state, aVar, this) == objF) {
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
