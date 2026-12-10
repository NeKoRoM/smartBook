package app.cash.sqldelight.coroutines;

import app.cash.sqldelight.Query;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001a/\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a;\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lapp/cash/sqldelight/Query;", "Lkotlinx/coroutines/flow/Flow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lapp/cash/sqldelight/Query;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "a", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/flow/Flow;", "sqldelight-coroutines-extensions"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class FlowQuery {
    /* JADX INFO: renamed from: a */
    public static final Flow m42622a(final Flow flow, final CoroutineContext context) {
        Intrinsics.m151744j(flow, "<this>");
        Intrinsics.m151744j(context, "context");
        return new Flow<List<Object>>() { // from class: app.cash.sqldelight.coroutines.FlowQuery$mapToList$$inlined$map$1

            /* JADX INFO: renamed from: app.cash.sqldelight.coroutines.FlowQuery$mapToList$$inlined$map$1$2 */
            /* JADX INFO: loaded from: classes9.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C37192<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f49529b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ CoroutineContext f49530c;

                /* JADX INFO: renamed from: app.cash.sqldelight.coroutines.FlowQuery$mapToList$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes4.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "app.cash.sqldelight.coroutines.FlowQuery$mapToList$$inlined$map$1$2", m151441f = "FlowExtensions.kt", m151442l = {220, 219}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f49531l;

                    /* JADX INFO: renamed from: m */
                    int f49532m;

                    /* JADX INFO: renamed from: n */
                    Object f49533n;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f49531l = obj;
                        this.f49532m |= Integer.MIN_VALUE;
                        return C37192.this.emit(null, this);
                    }
                }

                public C37192(FlowCollector flowCollector, CoroutineContext coroutineContext) {
                    this.f49529b = flowCollector;
                    this.f49530c = coroutineContext;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    FlowCollector flowCollector;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f49532m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f49532m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f49531l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f49532m;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            flowCollector = (FlowCollector) anonymousClass1.f49533n;
                            ResultKt.m150695b(obj2);
                        } else {
                            if (i4 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m150695b(obj2);
                        }
                        return Unit.f175455a;
                    }
                    ResultKt.m150695b(obj2);
                    FlowCollector flowCollector2 = this.f49529b;
                    CoroutineContext coroutineContext = this.f49530c;
                    FlowQuery$mapToList$1$1 flowQuery$mapToList$1$1 = new FlowQuery$mapToList$1$1((Query) obj, null);
                    anonymousClass1.f49533n = flowCollector2;
                    anonymousClass1.f49532m = 1;
                    Object objM158288g = BuildersKt.m158288g(coroutineContext, flowQuery$mapToList$1$1, anonymousClass1);
                    if (objM158288g == objF) {
                        return objF;
                    }
                    obj2 = objM158288g;
                    flowCollector = flowCollector2;
                    anonymousClass1.f49533n = null;
                    anonymousClass1.f49532m = 2;
                    if (flowCollector.emit(obj2, anonymousClass1) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = flow.collect(new C37192(flowCollector, context), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static final Flow m42623b(Query query) {
        Intrinsics.m151744j(query, "<this>");
        return FlowKt.m159074F(new FlowQuery$asFlow$1(query, null));
    }
}
