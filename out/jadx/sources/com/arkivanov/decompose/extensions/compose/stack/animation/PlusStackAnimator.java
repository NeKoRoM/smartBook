package com.arkivanov.decompose.extensions.compose.stack.animation;

import androidx.compose.p005ui.Modifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001JG\u0010\r\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\b\u000bH\u0097\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/PlusStackAnimator;", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimator;", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;", "direction", "", "isInitial", "Lkotlin/Function0;", "", "onFinished", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "content", "a", "(Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimator;", "first", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "second", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
final class PlusStackAnimator implements StackAnimator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final StackAnimator first;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StackAnimator second;

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.StackAnimator
    /* JADX INFO: renamed from: a */
    public void mo54715a(final Direction direction, final boolean z2, final Function0 onFinished, final Function3 content, Composer composer, final int i3) {
        int i4;
        Intrinsics.m151744j(direction, "direction");
        Intrinsics.m151744j(onFinished, "onFinished");
        Intrinsics.m151744j(content, "content");
        Composer composerMo14944y = composer.mo14944y(-2045217517);
        if ((i3 & 14) == 0) {
            i4 = (composerMo14944y.mo14935p(direction) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 0) {
            i4 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i4 |= composerMo14944y.mo14911N(onFinished) ? 256 : 128;
        }
        if ((i3 & 7168) == 0) {
            i4 |= composerMo14944y.mo14911N(content) ? C13781a.f101803n : 1024;
        }
        if ((57344 & i3) == 0) {
            i4 |= composerMo14944y.mo14935p(this) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i5 = i4;
        if ((46811 & i5) == 9362 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2045217517, i5, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.PlusStackAnimator.invoke (StackAnimator.kt:72)");
            }
            composerMo14944y.mo14908K(-395199713);
            int i6 = i5 & 14;
            boolean z3 = i6 == 4;
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new boolean[2];
                composerMo14944y.mo14902E(objMo14909L);
            }
            final boolean[] zArr = (boolean[]) objMo14909L;
            composerMo14944y.mo14919V();
            this.first.mo54715a(direction, z2, new Function0<Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.PlusStackAnimator$invoke$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168329invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168329invoke() {
                    boolean[] zArr2 = zArr;
                    zArr2[0] = true;
                    for (boolean z4 : zArr2) {
                        if (!z4) {
                            return;
                        }
                    }
                    onFinished.invoke();
                }
            }, ComposableLambdaKt.m16513b(composerMo14944y, 926807778, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.PlusStackAnimator$invoke$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m54729b(final Modifier thisModifier, Composer composer2, int i7) {
                    Intrinsics.m151744j(thisModifier, "thisModifier");
                    if ((i7 & 14) == 0) {
                        i7 |= composer2.mo14935p(thisModifier) ? 4 : 2;
                    }
                    if ((i7 & 91) == 18 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(926807778, i7, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.PlusStackAnimator.invoke.<anonymous> (StackAnimator.kt:85)");
                    }
                    StackAnimator stackAnimator = this.f61303g.second;
                    Direction direction2 = direction;
                    boolean z4 = z2;
                    final boolean[] zArr2 = zArr;
                    final Function0 function0 = onFinished;
                    Function0<Unit> function1 = new Function0<Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.PlusStackAnimator$invoke$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168330invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168330invoke() {
                            boolean[] zArr3 = zArr2;
                            zArr3[1] = true;
                            for (boolean z5 : zArr3) {
                                if (!z5) {
                                    return;
                                }
                            }
                            function0.invoke();
                        }
                    };
                    final Function3 function3 = content;
                    stackAnimator.mo54715a(direction2, z4, function1, ComposableLambdaKt.m16513b(composer2, 557907633, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.PlusStackAnimator$invoke$2.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m54730b(Modifier otherModifier, Composer composer3, int i8) {
                            Intrinsics.m151744j(otherModifier, "otherModifier");
                            if ((i8 & 14) == 0) {
                                i8 |= composer3.mo14935p(otherModifier) ? 4 : 2;
                            }
                            if ((i8 & 91) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(557907633, i8, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.PlusStackAnimator.invoke.<anonymous>.<anonymous> (StackAnimator.kt:95)");
                            }
                            function3.invoke(thisModifier.mo2732j0(otherModifier), composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m54730b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }), composer2, 3072);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m54729b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }), composerMo14944y, i6 | 3072 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.PlusStackAnimator$invoke$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54731b(Composer composer2, int i7) {
                    this.f61313g.mo54715a(direction, z2, onFinished, content, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m54731b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
