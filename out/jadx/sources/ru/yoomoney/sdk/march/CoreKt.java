package ru.yoomoney.sdk.march;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000x\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001aJ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aJ\u0010\n\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003ø\u0001\u0000¢\u0006\u0004\b\n\u0010\t\u001aq\u0010\u0014\u001aD\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f0\u000e\"\b\b\u0000\u0010\u0001*\u00020\u0005*\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015\u001aø\u0001\u0010#\u001a\u00020\u0010\"\b\b\u0000\u0010\u0000*\u00020\u0005\"\b\b\u0001\u0010\u0001*\u00020\u0005*\u00020\u000b2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001624\u0010\u001a\u001a0\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00160\u0018j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u00192\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001b2w\b\u0002\u0010\"\u001aq\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u001f\u0012\u001d\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00120\u0011¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b( \u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0013¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f0\u000e¢\u0006\u0004\b#\u0010$\u001a\u0013\u0010&\u001a\u00020%H\u0086@ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001aj\u0010-\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0018\"\b\b\u0000\u0010\u0000*\u00020\u0005\"\b\b\u0001\u0010\u0001*\u00020\u00052\u0006\u0010)\u001a\u00020(2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00032\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00010+ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001aD\u00100\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0018\"\b\b\u0000\u0010/*\u00020\u00052\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0013ø\u0001\u0000¢\u0006\u0004\b0\u00101*R\u00102\u001a\u0004\b\u0000\u0010\u0000\u001a\u0004\b\u0001\u0010\u0001\" \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00160\u00182 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00160\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, m150671d2 = {"STATE", "INPUT", "Lru/yoomoney/sdk/march/Out$Builder;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "func", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lru/yoomoney/sdk/march/Out$Builder;Lkotlin/jvm/functions/Function1;)V", "g", "Lkotlinx/coroutines/CoroutineScope;", "noKeysScope", "withKeysScope", "Lkotlin/Function3;", "", "Lkotlinx/coroutines/Job;", "", "Lru/yoomoney/sdk/march/Effect;", "Lkotlinx/coroutines/channels/SendChannel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineScope;)Lkotlin/jvm/functions/Function3;", "Lru/yoomoney/sdk/march/Out;", "initial", "Lkotlin/Function2;", "Lru/yoomoney/sdk/march/Logic;", "logic", "Lkotlinx/coroutines/channels/Channel;", "inputChannel", "Lkotlin/ParameterName;", "name", "running", "effects", "inputs", "listenSources", "e", "(Lkotlinx/coroutines/CoroutineScope;Lru/yoomoney/sdk/march/Out;Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/channels/Channel;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/Job;", "", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/MainCoroutineDispatcher;", C14170v8.h.f104162Z, "showState", "Lkotlinx/coroutines/channels/ReceiveChannel;", "actions", "a", "(Lkotlinx/coroutines/MainCoroutineDispatcher;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/channels/ReceiveChannel;)Lkotlin/jvm/functions/Function2;", "EFFECT", "h", "(Lkotlinx/coroutines/channels/SendChannel;)Lkotlin/jvm/functions/Function2;", "Logic", "march_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CoreKt {
    /* JADX INFO: renamed from: a */
    public static final Function2 m167220a(MainCoroutineDispatcher main, Function1 showState, ReceiveChannel actions) {
        Intrinsics.m151744j(main, "main");
        Intrinsics.m151744j(showState, "showState");
        Intrinsics.m151744j(actions, "actions");
        return new CoreKt$androidShowState$1(main, actions, showState, null);
    }

    /* JADX INFO: renamed from: b */
    public static final Function3 m167221b(final CoroutineScope coroutineScope, final CoroutineScope noKeysScope, final CoroutineScope withKeysScope) {
        Intrinsics.m151744j(coroutineScope, "<this>");
        Intrinsics.m151744j(noKeysScope, "noKeysScope");
        Intrinsics.m151744j(withKeysScope, "withKeysScope");
        return new Function3<Map<Object, ? extends Job>, List<? extends Effect<Object>>, SendChannel<Object>, Map<Object, ? extends Job>>() { // from class: ru.yoomoney.sdk.march.CoreKt$createSourcesListener$1

            /* JADX INFO: renamed from: ru.yoomoney.sdk.march.CoreKt$createSourcesListener$1$1 */
            /* JADX INFO: loaded from: classes14.dex */
            @Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", "INPUT", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            @DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CoreKt$createSourcesListener$1$1", m151441f = "Core.kt", m151442l = {121}, m151443m = "invokeSuspend")
            static final class C278851 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: l */
                Object f194207l;

                /* JADX INFO: renamed from: m */
                int f194208m;

                /* JADX INFO: renamed from: n */
                final /* synthetic */ List f194209n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C278851(List list, Continuation continuation) {
                    super(2, continuation);
                    this.f194209n = list;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C278851(this.f194209n, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((C278851) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Iterator it;
                    Object objF = IntrinsicsKt.m151432f();
                    int i3 = this.f194208m;
                    if (i3 == 0) {
                        ResultKt.m150695b(obj);
                        List list = this.f194209n;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            if (obj2 instanceof Effect.Output) {
                                arrayList.add(obj2);
                            }
                        }
                        it = arrayList.iterator();
                    } else {
                        if (i3 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        it = (Iterator) this.f194207l;
                        ResultKt.m150695b(obj);
                    }
                    while (it.hasNext()) {
                        Function1 func = ((Effect.Output) it.next()).getFunc();
                        this.f194207l = it;
                        this.f194208m = 1;
                        if (func.invoke(this) == objF) {
                            return objF;
                        }
                    }
                    return Unit.f175455a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Map invoke(Map running, List effects, SendChannel inputs) {
                Object obj;
                Intrinsics.m151744j(running, "running");
                Intrinsics.m151744j(effects, "effects");
                Intrinsics.m151744j(inputs, "inputs");
                BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C278851(effects, null), 3, null);
                JobKt.m158529h(noKeysScope.getCoroutineContext(), new CancellationException("New jobs arrived"));
                List<Effect> list = effects;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof Effect.Input.Fun) {
                        arrayList.add(obj2);
                    }
                }
                CoroutineScope coroutineScope2 = noKeysScope;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    BuildersKt__Builders_commonKt.m158294d(coroutineScope2, null, null, new CoreKt$createSourcesListener$1$2$1(inputs, (Effect.Input.Fun) it.next(), null), 3, null);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Effect effect : list) {
                    if (effect instanceof Effect.Input.Sub) {
                        Effect.Input.Sub sub = (Effect.Input.Sub) effect;
                        Job job = (Job) running.get(sub.getCom.ironsource.v8.h.W java.lang.String());
                        if (job != null) {
                            job.mo148631c(new CancellationException("New func with same key " + sub.getCom.ironsource.v8.h.W java.lang.String()));
                            obj = sub.getCom.ironsource.v8.h.W java.lang.String();
                        } else {
                            obj = null;
                        }
                    } else {
                        if (effect instanceof Effect.Cancel) {
                            Effect.Cancel cancel = (Effect.Cancel) effect;
                            Job job2 = (Job) running.get(cancel.getCom.ironsource.v8.h.W java.lang.String());
                            if (job2 != null) {
                                job2.mo148631c(new CancellationException("Cancelled by key " + cancel.getCom.ironsource.v8.h.W java.lang.String()));
                                obj = cancel.getCom.ironsource.v8.h.W java.lang.String();
                            }
                        } else if (!(effect instanceof Effect.Input.Fun) && !(effect instanceof Effect.Output)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        obj = null;
                    }
                    if (obj != null) {
                        arrayList2.add(obj);
                    }
                }
                Map mapP = MapsKt.m151211p(running, arrayList2);
                ArrayList<Effect.Input.Sub> arrayList3 = new ArrayList();
                for (Object obj3 : list) {
                    if (obj3 instanceof Effect.Input.Sub) {
                        arrayList3.add(obj3);
                    }
                }
                CoroutineScope coroutineScope3 = withKeysScope;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.m151055y(arrayList3, 10));
                for (Effect.Input.Sub sub2 : arrayList3) {
                    arrayList4.add(TuplesKt.m150704a(sub2.getCom.ironsource.v8.h.W java.lang.String(), BuildersKt__Builders_commonKt.m158294d(coroutineScope3, null, null, new CoreKt$createSourcesListener$1$3$1(sub2, inputs, null), 3, null)));
                }
                return MapsKt.m151215t(mapP, arrayList4);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Function3 m167222c(CoroutineScope coroutineScope, CoroutineScope coroutineScope2, CoroutineScope coroutineScope3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            coroutineScope2 = CoroutineScopeKt.m158416j(coroutineScope, SupervisorKt.m158646a((Job) coroutineScope.getCoroutineContext().get(Job.INSTANCE)));
        }
        if ((i3 & 2) != 0) {
            coroutineScope3 = CoroutineScopeKt.m158416j(coroutineScope, SupervisorKt.m158646a((Job) coroutineScope.getCoroutineContext().get(Job.INSTANCE)));
        }
        return m167221b(coroutineScope, coroutineScope2, coroutineScope3);
    }

    /* JADX INFO: renamed from: d */
    public static final void m167223d(Out.Builder builder, Function1 func) {
        Intrinsics.m151744j(builder, "<this>");
        Intrinsics.m151744j(func, "func");
        builder.getSources().add(new Effect.Input.Fun(func));
    }

    /* JADX INFO: renamed from: e */
    public static final Job m167224e(CoroutineScope coroutineScope, Out initial, Function2 logic, Channel inputChannel, Function3 listenSources) {
        Intrinsics.m151744j(coroutineScope, "<this>");
        Intrinsics.m151744j(initial, "initial");
        Intrinsics.m151744j(logic, "logic");
        Intrinsics.m151744j(inputChannel, "inputChannel");
        Intrinsics.m151744j(listenSources, "listenSources");
        return BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new CoreKt$launchRuntime$1(initial, listenSources, inputChannel, logic, null), 3, null);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Job m167225f(CoroutineScope coroutineScope, Out out, Function2 function2, Channel channel, Function3 function3, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            channel = ChannelKt.m158891b(-1, null, null, 6, null);
        }
        if ((i3 & 8) != 0) {
            function3 = m167222c(coroutineScope, null, null, 3, null);
        }
        return m167224e(coroutineScope, out, function2, channel, function3);
    }

    /* JADX INFO: renamed from: g */
    public static final void m167226g(Out.Builder builder, Function1 func) {
        Intrinsics.m151744j(builder, "<this>");
        Intrinsics.m151744j(func, "func");
        builder.getSources().add(new Effect.Output(func));
    }

    /* JADX INFO: renamed from: h */
    public static final Function2 m167227h(SendChannel effects) {
        Intrinsics.m151744j(effects, "effects");
        return new CoreKt$showEffect$1(effects, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public static final Object m167228i(Continuation continuation) {
        CoreKt$suspendUntilCancelled$1 coreKt$suspendUntilCancelled$1;
        if (continuation instanceof CoreKt$suspendUntilCancelled$1) {
            coreKt$suspendUntilCancelled$1 = (CoreKt$suspendUntilCancelled$1) continuation;
            int i3 = coreKt$suspendUntilCancelled$1.f194230m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                coreKt$suspendUntilCancelled$1.f194230m = i3 - Integer.MIN_VALUE;
            } else {
                coreKt$suspendUntilCancelled$1 = new CoreKt$suspendUntilCancelled$1(continuation);
            }
        } else {
            coreKt$suspendUntilCancelled$1 = new CoreKt$suspendUntilCancelled$1(continuation);
        }
        Object obj = coreKt$suspendUntilCancelled$1.f194229l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = coreKt$suspendUntilCancelled$1.f194230m;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            coreKt$suspendUntilCancelled$1.f194230m = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(coreKt$suspendUntilCancelled$1), 1);
            cancellableContinuationImpl.m158328C();
            Object objM158345v = cancellableContinuationImpl.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(coreKt$suspendUntilCancelled$1);
            }
            if (objM158345v == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        throw new KotlinNothingValueException();
    }
}
