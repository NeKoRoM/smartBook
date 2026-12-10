package androidx.compose.p005ui.window;

import android.view.View;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.json.InterfaceC13347c3;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a:\u0010\u0007\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a,\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\t2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e²\u0006\u0017\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00058\nX\u008a\u0084\u0002"}, m150671d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/DialogProperties;", "properties", "Landroidx/compose/runtime/Composable;", "content", "a", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/DialogProperties;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "c", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "currentContent", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidDialog_androidKt {
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0137  */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:60:0x014f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0158  */
    /* JADX WARN: Code duplicated, block: B:67:0x0167  */
    /* JADX WARN: Code duplicated, block: B:71:0x0173  */
    /* JADX WARN: Code duplicated, block: B:74:0x0188  */
    /* JADX WARN: Code duplicated, block: B:78:0x0192  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m23810a(final Function0 function0, DialogProperties dialogProperties, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        DialogProperties dialogProperties2;
        int i6;
        View view;
        Density density;
        final LayoutDirection layoutDirection;
        CompositionContext compositionContextM14894d;
        final State stateM15832o;
        UUID uuid;
        boolean zMo14935p;
        char c3;
        Object obj;
        Composer composer2;
        final DialogWrapper dialogWrapper;
        boolean zMo14911N;
        Object objMo14909L;
        boolean z2;
        boolean zMo14935p2;
        Object objMo14909L2;
        final DialogProperties dialogProperties3;
        final DialogProperties dialogProperties4;
        Composer composer3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-2032877254);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 == 0) {
            if ((i3 & 48) == 0) {
                dialogProperties2 = dialogProperties;
                i5 |= composerMo14944y.mo14935p(dialogProperties2) ? 32 : 16;
            }
            if ((i4 & 4) != 0) {
                i5 |= 384;
            } else if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i5 |= i6;
            }
            if ((i5 & 147) == 146 || !composerMo14944y.mo14921b()) {
                if (i7 != 0) {
                    dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-2032877254, i5, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:166)");
                }
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionContextM14894d = ComposablesKt.m14894d(composerMo14944y, 0);
                stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i5 >> 6) & 14);
                uuid = (UUID) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialogId$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final UUID invoke() {
                        return UUID.randomUUID();
                    }
                }, composerMo14944y, 3072, 6);
                zMo14935p = composerMo14944y.mo14935p(view) | composerMo14944y.mo14935p(density);
                Object objMo14909L3 = composerMo14944y.mo14909L();
                if (!zMo14935p || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                    c3 = 4;
                    Composer composer4 = composerMo14944y;
                    DialogWrapper dialogWrapper2 = new DialogWrapper(function0, dialogProperties2, view, layoutDirection, density, uuid);
                    dialogWrapper2.m23877h(compositionContextM14894d, ComposableLambdaKt.m16514c(488261145, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23817b(Composer composer5, int i8) {
                            if ((i8 & 3) == 2 && composer5.mo14921b()) {
                                composer5.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(488261145, i8, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:185)");
                            }
                            Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23818b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21894k(semanticsPropertyReceiver);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23818b((SemanticsPropertyReceiver) obj2);
                                    return Unit.f175455a;
                                }
                            }, 1, null);
                            final State state = stateM15832o;
                            AndroidDialog_androidKt.m23812c(modifierM21748d, ComposableLambdaKt.m16516e(-533674951, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.2
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m23819b(Composer composer6, int i9) {
                                    if ((i9 & 3) == 2 && composer6.mo14921b()) {
                                        composer6.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-533674951, i9, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:188)");
                                    }
                                    AndroidDialog_androidKt.m23811b(state).invoke(composer6, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m23819b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer5, 54), composer5, 48, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m23817b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    composer4.mo14902E(dialogWrapper2);
                    composer2 = composer4;
                    obj = dialogWrapper2;
                } else {
                    composer2 = composerMo14944y;
                    c3 = 4;
                    obj = objMo14909L3;
                }
                dialogWrapper = (DialogWrapper) obj;
                zMo14911N = composer2.mo14911N(dialogWrapper);
                objMo14909L = composer2.mo14909L();
                if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            dialogWrapper.show();
                            final DialogWrapper dialogWrapper3 = dialogWrapper;
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    dialogWrapper3.dismiss();
                                    dialogWrapper3.m23876g();
                                }
                            };
                        }
                    };
                    composer2.mo14902E(objMo14909L);
                }
                EffectsKt.m15217b(dialogWrapper, (Function1) objMo14909L, composer2, 0);
                boolean zMo14911N2 = composer2.mo14911N(dialogWrapper);
                if ((i5 & 14) == c3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zMo14935p2 = zMo14911N2 | z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | composer2.mo14935p(layoutDirection);
                objMo14909L2 = composer2.mo14909L();
                if (!zMo14935p2 || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                    dialogProperties3 = dialogProperties2;
                    objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168283invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168283invoke() {
                            dialogWrapper.m23878k(function0, dialogProperties3, layoutDirection);
                        }
                    };
                    composer2.mo14902E(objMo14909L2);
                } else {
                    dialogProperties3 = dialogProperties2;
                }
                EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                dialogProperties4 = dialogProperties3;
                composer3 = composer2;
            } else {
                composerMo14944y.mo14930k();
                dialogProperties4 = dialogProperties2;
                composer3 = composerMo14944y;
            }
            scopeUpdateScopeMo14898A = composer3.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23816b(Composer composer5, int i8) {
                        AndroidDialog_androidKt.m23810a(function0, dialogProperties4, function2, composer5, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m23816b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        dialogProperties2 = dialogProperties;
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i5 |= i6;
        }
        if ((i5 & 147) == 146) {
            if (i7 != 0) {
                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2032877254, i5, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:166)");
            }
            view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
            compositionContextM14894d = ComposablesKt.m14894d(composerMo14944y, 0);
            stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i5 >> 6) & 14);
            uuid = (UUID) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialogId$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, composerMo14944y, 3072, 6);
            zMo14935p = composerMo14944y.mo14935p(view) | composerMo14944y.mo14935p(density);
            Object objMo14909L4 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                c3 = 4;
                Composer composer5 = composerMo14944y;
                DialogWrapper dialogWrapper3 = new DialogWrapper(function0, dialogProperties2, view, layoutDirection, density, uuid);
                dialogWrapper3.m23877h(compositionContextM14894d, ComposableLambdaKt.m16514c(488261145, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23817b(Composer composer6, int i8) {
                        if ((i8 & 3) == 2 && composer6.mo14921b()) {
                            composer6.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(488261145, i8, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:185)");
                        }
                        Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m23818b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21894k(semanticsPropertyReceiver);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m23818b((SemanticsPropertyReceiver) obj2);
                                return Unit.f175455a;
                            }
                        }, 1, null);
                        final State state = stateM15832o;
                        AndroidDialog_androidKt.m23812c(modifierM21748d, ComposableLambdaKt.m16516e(-533674951, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23819b(Composer composer7, int i9) {
                                if ((i9 & 3) == 2 && composer7.mo14921b()) {
                                    composer7.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-533674951, i9, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:188)");
                                }
                                AndroidDialog_androidKt.m23811b(state).invoke(composer7, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m23819b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer6, 54), composer6, 48, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m23817b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }));
                composer5.mo14902E(dialogWrapper3);
                composer2 = composer5;
                obj = dialogWrapper3;
            } else {
                c3 = 4;
                Composer composer6 = composerMo14944y;
                DialogWrapper dialogWrapper4 = new DialogWrapper(function0, dialogProperties2, view, layoutDirection, density, uuid);
                dialogWrapper4.m23877h(compositionContextM14894d, ComposableLambdaKt.m16514c(488261145, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23817b(Composer composer7, int i8) {
                        if ((i8 & 3) == 2 && composer7.mo14921b()) {
                            composer7.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(488261145, i8, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:185)");
                        }
                        Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m23818b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21894k(semanticsPropertyReceiver);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m23818b((SemanticsPropertyReceiver) obj2);
                                return Unit.f175455a;
                            }
                        }, 1, null);
                        final State state = stateM15832o;
                        AndroidDialog_androidKt.m23812c(modifierM21748d, ComposableLambdaKt.m16516e(-533674951, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23819b(Composer composer8, int i9) {
                                if ((i9 & 3) == 2 && composer8.mo14921b()) {
                                    composer8.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-533674951, i9, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:188)");
                                }
                                AndroidDialog_androidKt.m23811b(state).invoke(composer8, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m23819b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer7, 54), composer7, 48, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m23817b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }));
                composer6.mo14902E(dialogWrapper4);
                composer2 = composer6;
                obj = dialogWrapper4;
            }
            dialogWrapper = (DialogWrapper) obj;
            zMo14911N = composer2.mo14911N(dialogWrapper);
            objMo14909L = composer2.mo14909L();
            if (zMo14911N) {
                objMo14909L = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        dialogWrapper.show();
                        final DialogWrapper dialogWrapper5 = dialogWrapper;
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                dialogWrapper5.dismiss();
                                dialogWrapper5.m23876g();
                            }
                        };
                    }
                };
                composer2.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        dialogWrapper.show();
                        final DialogWrapper dialogWrapper5 = dialogWrapper;
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                dialogWrapper5.dismiss();
                                dialogWrapper5.m23876g();
                            }
                        };
                    }
                };
                composer2.mo14902E(objMo14909L);
            }
            EffectsKt.m15217b(dialogWrapper, (Function1) objMo14909L, composer2, 0);
            boolean zMo14911N3 = composer2.mo14911N(dialogWrapper);
            if ((i5 & 14) == c3) {
                z2 = true;
            } else {
                z2 = false;
            }
            zMo14935p2 = zMo14911N3 | z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | composer2.mo14935p(layoutDirection);
            objMo14909L2 = composer2.mo14909L();
            if (zMo14935p2) {
                dialogProperties3 = dialogProperties2;
                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168283invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168283invoke() {
                        dialogWrapper.m23878k(function0, dialogProperties3, layoutDirection);
                    }
                };
                composer2.mo14902E(objMo14909L2);
            } else {
                dialogProperties3 = dialogProperties2;
                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168283invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168283invoke() {
                        dialogWrapper.m23878k(function0, dialogProperties3, layoutDirection);
                    }
                };
                composer2.mo14902E(objMo14909L2);
            }
            EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            dialogProperties4 = dialogProperties3;
            composer3 = composer2;
        } else {
            if (i7 != 0) {
                dialogProperties2 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2032877254, i5, -1, "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:166)");
            }
            view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
            compositionContextM14894d = ComposablesKt.m14894d(composerMo14944y, 0);
            stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i5 >> 6) & 14);
            uuid = (UUID) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialogId$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, composerMo14944y, 3072, 6);
            zMo14935p = composerMo14944y.mo14935p(view) | composerMo14944y.mo14935p(density);
            Object objMo14909L5 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                c3 = 4;
                Composer composer7 = composerMo14944y;
                DialogWrapper dialogWrapper5 = new DialogWrapper(function0, dialogProperties2, view, layoutDirection, density, uuid);
                dialogWrapper5.m23877h(compositionContextM14894d, ComposableLambdaKt.m16514c(488261145, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23817b(Composer composer8, int i8) {
                        if ((i8 & 3) == 2 && composer8.mo14921b()) {
                            composer8.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(488261145, i8, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:185)");
                        }
                        Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m23818b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21894k(semanticsPropertyReceiver);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m23818b((SemanticsPropertyReceiver) obj2);
                                return Unit.f175455a;
                            }
                        }, 1, null);
                        final State state = stateM15832o;
                        AndroidDialog_androidKt.m23812c(modifierM21748d, ComposableLambdaKt.m16516e(-533674951, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23819b(Composer composer9, int i9) {
                                if ((i9 & 3) == 2 && composer9.mo14921b()) {
                                    composer9.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-533674951, i9, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:188)");
                                }
                                AndroidDialog_androidKt.m23811b(state).invoke(composer9, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m23819b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer8, 54), composer8, 48, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m23817b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }));
                composer7.mo14902E(dialogWrapper5);
                composer2 = composer7;
                obj = dialogWrapper5;
            } else {
                c3 = 4;
                Composer composer8 = composerMo14944y;
                DialogWrapper dialogWrapper6 = new DialogWrapper(function0, dialogProperties2, view, layoutDirection, density, uuid);
                dialogWrapper6.m23877h(compositionContextM14894d, ComposableLambdaKt.m16514c(488261145, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23817b(Composer composer9, int i8) {
                        if ((i8 & 3) == 2 && composer9.mo14921b()) {
                            composer9.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(488261145, i8, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:185)");
                        }
                        Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m23818b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21894k(semanticsPropertyReceiver);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m23818b((SemanticsPropertyReceiver) obj2);
                                return Unit.f175455a;
                            }
                        }, 1, null);
                        final State state = stateM15832o;
                        AndroidDialog_androidKt.m23812c(modifierM21748d, ComposableLambdaKt.m16516e(-533674951, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1.2
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23819b(Composer composer10, int i9) {
                                if ((i9 & 3) == 2 && composer10.mo14921b()) {
                                    composer10.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-533674951, i9, -1, "androidx.compose.ui.window.Dialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidDialog.android.kt:188)");
                                }
                                AndroidDialog_androidKt.m23811b(state).invoke(composer10, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m23819b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer9, 54), composer9, 48, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m23817b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }));
                composer8.mo14902E(dialogWrapper6);
                composer2 = composer8;
                obj = dialogWrapper6;
            }
            dialogWrapper = (DialogWrapper) obj;
            zMo14911N = composer2.mo14911N(dialogWrapper);
            objMo14909L = composer2.mo14909L();
            if (zMo14911N) {
                objMo14909L = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        dialogWrapper.show();
                        final DialogWrapper dialogWrapper7 = dialogWrapper;
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                dialogWrapper7.dismiss();
                                dialogWrapper7.m23876g();
                            }
                        };
                    }
                };
                composer2.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        dialogWrapper.show();
                        final DialogWrapper dialogWrapper7 = dialogWrapper;
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                dialogWrapper7.dismiss();
                                dialogWrapper7.m23876g();
                            }
                        };
                    }
                };
                composer2.mo14902E(objMo14909L);
            }
            EffectsKt.m15217b(dialogWrapper, (Function1) objMo14909L, composer2, 0);
            boolean zMo14911N4 = composer2.mo14911N(dialogWrapper);
            if ((i5 & 14) == c3) {
                z2 = true;
            } else {
                z2 = false;
            }
            zMo14935p2 = zMo14911N4 | z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | composer2.mo14935p(layoutDirection);
            objMo14909L2 = composer2.mo14909L();
            if (zMo14935p2) {
                dialogProperties3 = dialogProperties2;
                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168283invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168283invoke() {
                        dialogWrapper.m23878k(function0, dialogProperties3, layoutDirection);
                    }
                };
                composer2.mo14902E(objMo14909L2);
            } else {
                dialogProperties3 = dialogProperties2;
                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168283invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168283invoke() {
                        dialogWrapper.m23878k(function0, dialogProperties3, layoutDirection);
                    }
                };
                composer2.mo14902E(objMo14909L2);
            }
            EffectsKt.m15222g((Function0) objMo14909L2, composer2, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            dialogProperties4 = dialogProperties3;
            composer3 = composer2;
        }
        scopeUpdateScopeMo14898A = composer3.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m23816b(Composer composer9, int i8) {
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties4, function2, composer9, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m23816b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Function2 m23811b(State state) {
        return (Function2) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m23812c(final Modifier modifier, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(-1177876616);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(modifier) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1177876616, i5, -1, "androidx.compose.ui.window.DialogLayout (AndroidDialog.android.kt:464)");
            }
            AndroidDialog_androidKt$DialogLayout$1 androidDialog_androidKt$DialogLayout$1 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$1
                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: a */
                public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                    Object obj;
                    final ArrayList arrayList = new ArrayList(list.size());
                    int size = list.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        arrayList.add(((Measurable) list.get(i7)).mo19637f0(j3));
                    }
                    Object obj2 = null;
                    int i8 = 1;
                    if (!arrayList.isEmpty()) {
                        obj = arrayList.get(0);
                        int width = ((Placeable) obj).getWidth();
                        int iP = CollectionsKt.m151044p(arrayList);
                        if (1 <= iP) {
                            int i9 = 1;
                            while (true) {
                                Object obj3 = arrayList.get(i9);
                                int width2 = ((Placeable) obj3).getWidth();
                                if (width < width2) {
                                    obj = obj3;
                                    width = width2;
                                }
                                if (i9 == iP) {
                                    break;
                                }
                                i9++;
                            }
                        }
                    } else {
                        obj = null;
                    }
                    Placeable placeable = (Placeable) obj;
                    int width3 = placeable != null ? placeable.getWidth() : Constraints.m23520n(j3);
                    if (!arrayList.isEmpty()) {
                        Object obj4 = arrayList.get(0);
                        int height = ((Placeable) obj4).getHeight();
                        int iP2 = CollectionsKt.m151044p(arrayList);
                        if (1 <= iP2) {
                            while (true) {
                                Object obj5 = arrayList.get(i8);
                                int height2 = ((Placeable) obj5).getHeight();
                                if (height < height2) {
                                    obj4 = obj5;
                                    height = height2;
                                }
                                if (i8 == iP2) {
                                    break;
                                }
                                i8++;
                            }
                        }
                        obj2 = obj4;
                    }
                    Placeable placeable2 = (Placeable) obj2;
                    return AbstractC1627e.m19872b(measureScope, width3, placeable2 != null ? placeable2.getHeight() : Constraints.m23519m(j3), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23821b(Placeable.PlacementScope placementScope) {
                            List list2 = arrayList;
                            int size2 = list2.size();
                            for (int i10 = 0; i10 < size2; i10++) {
                                Placeable.PlacementScope.m19800m(placementScope, (Placeable) list2.get(i10), 0, 0, 0.0f, 4, null);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj6) {
                            m23821b((Placeable.PlacementScope) obj6);
                            return Unit.f175455a;
                        }
                    }, 4, null);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: b */
                public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                    return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i7);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: c */
                public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                    return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i7);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: d */
                public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                    return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i7);
                }

                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                /* JADX INFO: renamed from: g */
                public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i7) {
                    return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i7);
                }
            };
            int i7 = ((i5 >> 3) & 14) | 384 | ((i5 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion.m19969a();
            int i8 = ((i7 << 6) & 896) | 6;
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            Composer composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, androidDialog_androidKt$DialogLayout$1, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
            Function2 function2M19970b = companion.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
            function2.invoke(composerMo14944y, Integer.valueOf((i8 >> 6) & 14));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m23822b(Composer composer2, int i9) {
                    AndroidDialog_androidKt.m23812c(modifier, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m23822b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
