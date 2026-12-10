package androidx.compose.material3.internal;

import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/material3/internal/MappedInteractionSource;", "Landroidx/compose/foundation/interaction/InteractionSource;", "underlyingInteractionSource", "Landroidx/compose/ui/geometry/Offset;", "delta", "<init>", "(Landroidx/compose/foundation/interaction/InteractionSource;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "press", "f", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;)Landroidx/compose/foundation/interaction/PressInteraction$Press;", "a", "J", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "mappedPresses", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/compose/foundation/interaction/Interaction;", "c", "Lkotlinx/coroutines/flow/Flow;", "()Lkotlinx/coroutines/flow/Flow;", "interactions", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MappedInteractionSource implements InteractionSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long delta;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map mappedPresses;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Flow interactions;

    private MappedInteractionSource(InteractionSource interactionSource, long j3) {
        this.delta = j3;
        this.mappedPresses = new LinkedHashMap();
        final Flow interactions = interactionSource.getInteractions();
        this.interactions = new Flow<Interaction>() { // from class: androidx.compose.material3.internal.MappedInteractionSource$special$$inlined$map$1

            /* JADX INFO: renamed from: androidx.compose.material3.internal.MappedInteractionSource$special$$inlined$map$1$2 */
            /* JADX INFO: loaded from: classes2.dex */
            @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C13412<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f22456b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ MappedInteractionSource f22457c;

                /* JADX INFO: renamed from: androidx.compose.material3.internal.MappedInteractionSource$special$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes3.dex */
                @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "androidx.compose.material3.internal.MappedInteractionSource$special$$inlined$map$1$2", m151441f = "MappedInteractionSource.kt", m151442l = {223}, m151443m = "emit")
                @SourceDebugExtension
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f22458l;

                    /* JADX INFO: renamed from: m */
                    int f22459m;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f22458l = obj;
                        this.f22459m |= Integer.MIN_VALUE;
                        return C13412.this.emit(null, this);
                    }
                }

                public C13412(FlowCollector flowCollector, MappedInteractionSource mappedInteractionSource) {
                    this.f22456b = flowCollector;
                    this.f22457c = mappedInteractionSource;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    Object release;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f22459m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f22459m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f22458l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f22459m;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.f22456b;
                        Interaction interaction = (Interaction) obj;
                        if (interaction instanceof PressInteraction.Press) {
                            PressInteraction.Press pressM13828f = this.f22457c.m13828f((PressInteraction.Press) interaction);
                            this.f22457c.mappedPresses.put(interaction, pressM13828f);
                            release = pressM13828f;
                        } else if (interaction instanceof PressInteraction.Cancel) {
                            PressInteraction.Cancel cancel = (PressInteraction.Cancel) interaction;
                            PressInteraction.Press press = (PressInteraction.Press) this.f22457c.mappedPresses.remove(cancel.getPress());
                            release = cancel;
                            if (press != null) {
                                release = new PressInteraction.Cancel(press);
                            }
                        } else {
                            boolean z2 = interaction instanceof PressInteraction.Release;
                            release = interaction;
                            if (z2) {
                                PressInteraction.Release release2 = (PressInteraction.Release) interaction;
                                PressInteraction.Press press2 = (PressInteraction.Press) this.f22457c.mappedPresses.remove(release2.getPress());
                                release = release2;
                                if (press2 != null) {
                                    release = new PressInteraction.Release(press2);
                                }
                            }
                        }
                        anonymousClass1.f22459m = 1;
                        if (flowCollector.emit(release, anonymousClass1) == objF) {
                            return objF;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = interactions.collect(new C13412(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
    }

    public /* synthetic */ MappedInteractionSource(InteractionSource interactionSource, long j3, DefaultConstructorMarker defaultConstructorMarker) {
        this(interactionSource, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final PressInteraction.Press m13828f(PressInteraction.Press press) {
        return new PressInteraction.Press(Offset.m17466q(press.getPressPosition(), this.delta), null);
    }

    @Override // androidx.compose.foundation.interaction.InteractionSource
    /* JADX INFO: renamed from: c, reason: from getter */
    public Flow getInteractions() {
        return this.interactions;
    }
}
