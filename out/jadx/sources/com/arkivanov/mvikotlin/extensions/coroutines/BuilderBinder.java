package com.arkivanov.mvikotlin.extensions.coroutines;

import com.arkivanov.mvikotlin.core.binder.Binder;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002J'\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0003*\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR,\u0010\u0015\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0011j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0017¨\u0006\u0019"}, m150671d2 = {"Lcom/arkivanov/mvikotlin/extensions/coroutines/BuilderBinder;", "Lcom/arkivanov/mvikotlin/extensions/coroutines/BindingsBuilder;", "Lcom/arkivanov/mvikotlin/core/binder/Binder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;", "Lcom/arkivanov/mvikotlin/extensions/coroutines/Binding;", "binding", "", "c", "(Lkotlinx/coroutines/CoroutineScope;Lcom/arkivanov/mvikotlin/extensions/coroutines/Binding;)V", "start", "()V", "stop", "Lkotlin/coroutines/CoroutineContext;", "a", "Lkotlin/coroutines/CoroutineContext;", "mainContext", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/ArrayList;", "bindings", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "job", "mvikotlin-extensions-coroutines_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class BuilderBinder implements BindingsBuilder, Binder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineContext mainContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ArrayList bindings;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Job job;

    /* JADX INFO: renamed from: com.arkivanov.mvikotlin.extensions.coroutines.BuilderBinder$start$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.arkivanov.mvikotlin.extensions.coroutines.BuilderBinder$start$1", m151441f = "Binder.kt", m151442l = {}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C54221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f61908l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f61909m;

        C54221(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C54221 c54221 = BuilderBinder.this.new C54221(continuation);
            c54221.f61909m = obj;
            return c54221;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C54221) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f61908l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f61909m;
            ArrayList arrayList = BuilderBinder.this.bindings;
            BuilderBinder builderBinder = BuilderBinder.this;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                builderBinder.m55280c(coroutineScope, (Binding) it.next());
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.arkivanov.mvikotlin.extensions.coroutines.BuilderBinder$start$2 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.arkivanov.mvikotlin.extensions.coroutines.BuilderBinder$start$2", m151441f = "Binder.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_DESTROYED}, m151443m = "invokeSuspend")
    static final class C54232 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f61911l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f61912m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Binding f61913n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C54232(Binding binding, Continuation continuation) {
            super(2, continuation);
            this.f61913n = binding;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C54232 c54232 = new C54232(this.f61913n, continuation);
            c54232.f61912m = obj;
            return c54232;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C54232) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f61911l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.f61912m;
                Flow source = this.f61913n.getSource();
                final Binding binding = this.f61913n;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.arkivanov.mvikotlin.extensions.coroutines.BuilderBinder.start.2.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Object objInvoke;
                        return (CoroutineScopeKt.m158415i(coroutineScope) && (objInvoke = binding.getConsumer().invoke(obj2, continuation)) == IntrinsicsKt.m151432f()) ? objInvoke : Unit.f175455a;
                    }
                };
                this.f61911l = 1;
                if (source.collect(flowCollector, this) == objF) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m55280c(CoroutineScope coroutineScope, Binding binding) {
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C54232(binding, null), 3, null);
    }

    @Override // com.arkivanov.mvikotlin.core.binder.Binder
    public void start() {
        this.job = BuildersKt__Builders_commonKt.m158294d(GlobalScope.f180758b, this.mainContext, null, new C54221(null), 2, null);
    }

    @Override // com.arkivanov.mvikotlin.core.binder.Binder
    public void stop() {
        Job job = this.job;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.job = null;
    }
}
