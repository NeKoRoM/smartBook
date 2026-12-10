package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.AccessibilityManager;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.LiveRegionMode;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.util.ListUtilsKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a<\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a<\u0010\u0015\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a;\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00180\u001d2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\f2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a+\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00180\u001d2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\fH\u0003¢\u0006\u0004\b \u0010!*b\b\u0002\u0010$\"-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b\u0007¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00072-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b¢\u0006\u0002\b\u0007¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¨\u0006%"}, m150671d2 = {"Landroidx/compose/material3/SnackbarHostState;", "hostState", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/material3/SnackbarData;", "", "Landroidx/compose/runtime/Composable;", "snackbar", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/SnackbarHostState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/material3/SnackbarDuration;", "", "hasAction", "Landroidx/compose/ui/platform/AccessibilityManager;", "accessibilityManager", "", "h", "(Landroidx/compose/material3/SnackbarDuration;ZLandroidx/compose/ui/platform/AccessibilityManager;)J", "current", "content", "a", "(Landroidx/compose/material3/SnackbarData;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/animation/core/AnimationSpec;", "", "animation", "visible", "Lkotlin/Function0;", "onAnimationFinish", "Landroidx/compose/runtime/State;", "f", "(Landroidx/compose/animation/core/AnimationSpec;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "g", "(Landroidx/compose/animation/core/AnimationSpec;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "Lkotlin/ParameterName;", "name", "FadeInFadeOutTransition", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SnackbarHostKt {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20562a;

        static {
            int[] iArr = new int[SnackbarDuration.values().length];
            try {
                iArr[SnackbarDuration.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SnackbarDuration.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SnackbarDuration.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20562a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf A[LOOP:0: B:52:0x00bd->B:53:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5 A[LOOP:1: B:58:0x00f3->B:59:0x00f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x013e  */
    /* JADX WARN: Code duplicated, block: B:66:0x014a  */
    /* JADX WARN: Code duplicated, block: B:67:0x014e  */
    /* JADX WARN: Code duplicated, block: B:70:0x016d  */
    /* JADX WARN: Code duplicated, block: B:72:0x017b  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ab A[LOOP:2: B:74:0x01a9->B:75:0x01ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:78:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m12890a(final SnackbarData snackbarData, Modifier modifier, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Object objMo14909L;
        final FadeInFadeOutState fadeInFadeOutState;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        List items;
        int size;
        int i7;
        List items2;
        ArrayList arrayList;
        int size2;
        int i8;
        final List listR1;
        List listM23726b;
        List items3;
        int size3;
        int i9;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        final SnackbarData snackbarData2 = snackbarData;
        Composer composerMo14944y = composer.mo14944y(-1316639904);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(snackbarData2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i10 = i4 & 2;
        if (i10 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i4 & 4) != 0) {
                i5 |= 384;
            } else if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i5 |= i6;
            }
            if ((i5 & 147) == 146 || !composerMo14944y.mo14921b()) {
                if (i10 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1316639904, i5, -1, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:327)");
                }
                objMo14909L = composerMo14944y.mo14909L();
                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                    objMo14909L = new FadeInFadeOutState();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                fadeInFadeOutState = (FadeInFadeOutState) objMo14909L;
                composerMo14944y.mo14936q(-1256811491);
                if (!Intrinsics.m151739e(snackbarData2, fadeInFadeOutState.getCurrent())) {
                    fadeInFadeOutState.m11781d(snackbarData2);
                    items2 = fadeInFadeOutState.getItems();
                    arrayList = new ArrayList(items2.size());
                    size2 = items2.size();
                    for (i8 = 0; i8 < size2; i8++) {
                        arrayList.add((SnackbarData) ((FadeInFadeOutAnimationItem) items2.get(i8)).m11777c());
                    }
                    listR1 = CollectionsKt.m151143r1(arrayList);
                    if (!listR1.contains(snackbarData2)) {
                        listR1.add(snackbarData2);
                    }
                    fadeInFadeOutState.getItems().clear();
                    listM23726b = ListUtilsKt.m23726b(listR1);
                    items3 = fadeInFadeOutState.getItems();
                    size3 = listM23726b.size();
                    i9 = 0;
                    while (i9 < size3) {
                        final SnackbarData snackbarData3 = (SnackbarData) listM23726b.get(i9);
                        items3.add(new FadeInFadeOutAnimationItem(snackbarData3, ComposableLambdaKt.m16516e(-1654683077, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12898b(Function2 function2, Composer composer2, int i11) {
                                int i12;
                                if ((i11 & 6) == 0) {
                                    i12 = i11 | (composer2.mo14911N(function2) ? 4 : 2);
                                } else {
                                    i12 = i11;
                                }
                                if ((i12 & 19) == 18 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1654683077, i12, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:338)");
                                }
                                boolean zM151739e = Intrinsics.m151739e(snackbarData3, snackbarData2);
                                int i13 = zM151739e ? IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED : 75;
                                int i14 = (!zM151739e || ListUtilsKt.m23726b(listR1).size() == 1) ? 0 : 75;
                                TweenSpec tweenSpecM3257m = AnimationSpecKt.m3257m(i13, i14, EasingKt.m3363e());
                                boolean zMo14935p = composer2.mo14935p(snackbarData3) | composer2.mo14911N(fadeInFadeOutState);
                                final SnackbarData snackbarData4 = snackbarData3;
                                final FadeInFadeOutState fadeInFadeOutState2 = fadeInFadeOutState;
                                Object objMo14909L2 = composer2.mo14909L();
                                if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(0);
                                        }

                                        @Override // kotlin.jvm.functions.Function0
                                        public /* bridge */ /* synthetic */ Object invoke() {
                                            m168220invoke();
                                            return Unit.f175455a;
                                        }

                                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                        public final void m168220invoke() {
                                            if (Intrinsics.m151739e(snackbarData4, fadeInFadeOutState2.getCurrent())) {
                                                return;
                                            }
                                            List items4 = fadeInFadeOutState2.getItems();
                                            final SnackbarData snackbarData5 = snackbarData4;
                                            CollectionsKt.m151068M(items4, new Function1<FadeInFadeOutAnimationItem<SnackbarData>, Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1.1
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                                public final Boolean invoke(FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem) {
                                                    return Boolean.valueOf(Intrinsics.m151739e(fadeInFadeOutAnimationItem.m11777c(), snackbarData5));
                                                }
                                            });
                                            RecomposeScope scope = fadeInFadeOutState2.getScope();
                                            if (scope != null) {
                                                scope.invalidate();
                                            }
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L2);
                                }
                                State stateM12895f = SnackbarHostKt.m12895f(tweenSpecM3257m, zM151739e, (Function0) objMo14909L2, composer2, 0, 0);
                                State stateM12896g = SnackbarHostKt.m12896g(AnimationSpecKt.m3257m(i13, i14, EasingKt.m3362d()), zM151739e, composer2, 0);
                                Modifier modifierM17911c = GraphicsLayerModifierKt.m17911c(Modifier.INSTANCE, ((Number) stateM12896g.getValue()).floatValue(), ((Number) stateM12896g.getValue()).floatValue(), ((Number) stateM12895f.getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
                                boolean zMo14935p2 = composer2.mo14935p(snackbarData3);
                                final SnackbarData snackbarData5 = snackbarData3;
                                Object objMo14909L3 = composer2.mo14909L();
                                if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m12899b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                            SemanticsPropertiesKt.m21887g0(semanticsPropertyReceiver, LiveRegionMode.INSTANCE.m21674b());
                                            final SnackbarData snackbarData6 = snackbarData5;
                                            SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1.1
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public final Boolean invoke() {
                                                    snackbarData6.dismiss();
                                                    return Boolean.TRUE;
                                                }
                                            }, 1, null);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                            m12899b((SemanticsPropertyReceiver) obj);
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L3);
                                }
                                Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifierM17911c, false, (Function1) objMo14909L3, 1, null);
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM21748d);
                                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion.m19969a();
                                if (!(composer2.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.mo14943x()) {
                                    composer2.mo14915R(function0M19969a2);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d, companion.m19973e());
                                Function2 function2M19970b2 = companion.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e, companion.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function2.invoke(composer2, Integer.valueOf(i12 & 14));
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m12898b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54)));
                        i9++;
                        snackbarData2 = snackbarData;
                    }
                }
                composerMo14944y.mo14933n();
                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                function0M19969a = companion.m19969a();
                if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.mo14943x()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                function2M19970b = companion.m19970b();
                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                fadeInFadeOutState.m11782e(ComposablesKt.m14892b(composerMo14944y, 0));
                composerMo14944y.mo14936q(1748085441);
                items = fadeInFadeOutState.getItems();
                size = items.size();
                for (i7 = 0; i7 < size; i7++) {
                    FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem = (FadeInFadeOutAnimationItem) items.get(i7);
                    final SnackbarData snackbarData4 = (SnackbarData) fadeInFadeOutAnimationItem.getKey();
                    Function3 transition = fadeInFadeOutAnimationItem.getTransition();
                    composerMo14944y.mo14913P(1201076541, snackbarData4);
                    transition.invoke(ComposableLambdaKt.m16516e(-1135367807, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$2$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12901b(Composer composer2, int i11) {
                            if ((i11 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1135367807, i11, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:395)");
                            }
                            Function3 function4 = function3;
                            SnackbarData snackbarData5 = snackbarData4;
                            Intrinsics.m151741g(snackbarData5);
                            function4.invoke(snackbarData5, composer2, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12901b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, 6);
                    composerMo14944y.mo14918U();
                }
                composerMo14944y.mo14933n();
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
            }
            modifier3 = modifier2;
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12902b(Composer composer2, int i11) {
                        SnackbarHostKt.m12890a(snackbarData, modifier3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12902b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i5 |= i6;
        }
        if ((i5 & 147) == 146) {
            if (i10 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1316639904, i5, -1, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:327)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new FadeInFadeOutState();
                composerMo14944y.mo14902E(objMo14909L);
            }
            fadeInFadeOutState = (FadeInFadeOutState) objMo14909L;
            composerMo14944y.mo14936q(-1256811491);
            if (!Intrinsics.m151739e(snackbarData2, fadeInFadeOutState.getCurrent())) {
                fadeInFadeOutState.m11781d(snackbarData2);
                items2 = fadeInFadeOutState.getItems();
                arrayList = new ArrayList(items2.size());
                size2 = items2.size();
                while (i8 < size2) {
                    arrayList.add((SnackbarData) ((FadeInFadeOutAnimationItem) items2.get(i8)).m11777c());
                }
                listR1 = CollectionsKt.m151143r1(arrayList);
                if (!listR1.contains(snackbarData2)) {
                    listR1.add(snackbarData2);
                }
                fadeInFadeOutState.getItems().clear();
                listM23726b = ListUtilsKt.m23726b(listR1);
                items3 = fadeInFadeOutState.getItems();
                size3 = listM23726b.size();
                i9 = 0;
                while (i9 < size3) {
                    final SnackbarData snackbarData5 = (SnackbarData) listM23726b.get(i9);
                    items3.add(new FadeInFadeOutAnimationItem(snackbarData5, ComposableLambdaKt.m16516e(-1654683077, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12898b(Function2 function2, Composer composer2, int i11) {
                            int i12;
                            if ((i11 & 6) == 0) {
                                i12 = i11 | (composer2.mo14911N(function2) ? 4 : 2);
                            } else {
                                i12 = i11;
                            }
                            if ((i12 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1654683077, i12, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:338)");
                            }
                            boolean zM151739e = Intrinsics.m151739e(snackbarData5, snackbarData2);
                            int i13 = zM151739e ? IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED : 75;
                            int i14 = (!zM151739e || ListUtilsKt.m23726b(listR1).size() == 1) ? 0 : 75;
                            TweenSpec tweenSpecM3257m = AnimationSpecKt.m3257m(i13, i14, EasingKt.m3363e());
                            boolean zMo14935p = composer2.mo14935p(snackbarData5) | composer2.mo14911N(fadeInFadeOutState);
                            final SnackbarData snackbarData6 = snackbarData5;
                            final FadeInFadeOutState fadeInFadeOutState2 = fadeInFadeOutState;
                            Object objMo14909L2 = composer2.mo14909L();
                            if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168220invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168220invoke() {
                                        if (Intrinsics.m151739e(snackbarData6, fadeInFadeOutState2.getCurrent())) {
                                            return;
                                        }
                                        List items4 = fadeInFadeOutState2.getItems();
                                        final SnackbarData snackbarData7 = snackbarData6;
                                        CollectionsKt.m151068M(items4, new Function1<FadeInFadeOutAnimationItem<SnackbarData>, Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1.1
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem2) {
                                                return Boolean.valueOf(Intrinsics.m151739e(fadeInFadeOutAnimationItem2.m11777c(), snackbarData7));
                                            }
                                        });
                                        RecomposeScope scope = fadeInFadeOutState2.getScope();
                                        if (scope != null) {
                                            scope.invalidate();
                                        }
                                    }
                                };
                                composer2.mo14902E(objMo14909L2);
                            }
                            State stateM12895f = SnackbarHostKt.m12895f(tweenSpecM3257m, zM151739e, (Function0) objMo14909L2, composer2, 0, 0);
                            State stateM12896g = SnackbarHostKt.m12896g(AnimationSpecKt.m3257m(i13, i14, EasingKt.m3362d()), zM151739e, composer2, 0);
                            Modifier modifierM17911c = GraphicsLayerModifierKt.m17911c(Modifier.INSTANCE, ((Number) stateM12896g.getValue()).floatValue(), ((Number) stateM12896g.getValue()).floatValue(), ((Number) stateM12895f.getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
                            boolean zMo14935p2 = composer2.mo14935p(snackbarData5);
                            final SnackbarData snackbarData7 = snackbarData5;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12899b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21887g0(semanticsPropertyReceiver, LiveRegionMode.INSTANCE.m21674b());
                                        final SnackbarData snackbarData8 = snackbarData7;
                                        SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1.1
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final Boolean invoke() {
                                                snackbarData8.dismiss();
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12899b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifierM17911c, false, (Function1) objMo14909L3, 1, null);
                            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM21748d);
                            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion2.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion2.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion2.m19973e());
                            Function2 function2M19970b2 = companion2.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion2.m19972d());
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                            function2.invoke(composer2, Integer.valueOf(i12 & 14));
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12898b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54)));
                    i9++;
                    snackbarData2 = snackbarData;
                }
            }
            composerMo14944y.mo14933n();
            MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            function0M19969a = companion2.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h2, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
            function2M19970b = companion2.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
            fadeInFadeOutState.m11782e(ComposablesKt.m14892b(composerMo14944y, 0));
            composerMo14944y.mo14936q(1748085441);
            items = fadeInFadeOutState.getItems();
            size = items.size();
            while (i7 < size) {
                FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem2 = (FadeInFadeOutAnimationItem) items.get(i7);
                final SnackbarData snackbarData6 = (SnackbarData) fadeInFadeOutAnimationItem2.getKey();
                Function3 transition2 = fadeInFadeOutAnimationItem2.getTransition();
                composerMo14944y.mo14913P(1201076541, snackbarData6);
                transition2.invoke(ComposableLambdaKt.m16516e(-1135367807, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12901b(Composer composer2, int i11) {
                        if ((i11 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1135367807, i11, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:395)");
                        }
                        Function3 function4 = function3;
                        SnackbarData snackbarData7 = snackbarData6;
                        Intrinsics.m151741g(snackbarData7);
                        function4.invoke(snackbarData7, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12901b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 6);
                composerMo14944y.mo14918U();
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i10 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1316639904, i5, -1, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:327)");
            }
            objMo14909L = composerMo14944y.mo14909L();
            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new FadeInFadeOutState();
                composerMo14944y.mo14902E(objMo14909L);
            }
            fadeInFadeOutState = (FadeInFadeOutState) objMo14909L;
            composerMo14944y.mo14936q(-1256811491);
            if (!Intrinsics.m151739e(snackbarData2, fadeInFadeOutState.getCurrent())) {
                fadeInFadeOutState.m11781d(snackbarData2);
                items2 = fadeInFadeOutState.getItems();
                arrayList = new ArrayList(items2.size());
                size2 = items2.size();
                while (i8 < size2) {
                    arrayList.add((SnackbarData) ((FadeInFadeOutAnimationItem) items2.get(i8)).m11777c());
                }
                listR1 = CollectionsKt.m151143r1(arrayList);
                if (!listR1.contains(snackbarData2)) {
                    listR1.add(snackbarData2);
                }
                fadeInFadeOutState.getItems().clear();
                listM23726b = ListUtilsKt.m23726b(listR1);
                items3 = fadeInFadeOutState.getItems();
                size3 = listM23726b.size();
                i9 = 0;
                while (i9 < size3) {
                    final SnackbarData snackbarData7 = (SnackbarData) listM23726b.get(i9);
                    items3.add(new FadeInFadeOutAnimationItem(snackbarData7, ComposableLambdaKt.m16516e(-1654683077, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12898b(Function2 function2, Composer composer2, int i11) {
                            int i12;
                            if ((i11 & 6) == 0) {
                                i12 = i11 | (composer2.mo14911N(function2) ? 4 : 2);
                            } else {
                                i12 = i11;
                            }
                            if ((i12 & 19) == 18 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1654683077, i12, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:338)");
                            }
                            boolean zM151739e = Intrinsics.m151739e(snackbarData7, snackbarData2);
                            int i13 = zM151739e ? IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED : 75;
                            int i14 = (!zM151739e || ListUtilsKt.m23726b(listR1).size() == 1) ? 0 : 75;
                            TweenSpec tweenSpecM3257m = AnimationSpecKt.m3257m(i13, i14, EasingKt.m3363e());
                            boolean zMo14935p = composer2.mo14935p(snackbarData7) | composer2.mo14911N(fadeInFadeOutState);
                            final SnackbarData snackbarData8 = snackbarData7;
                            final FadeInFadeOutState fadeInFadeOutState2 = fadeInFadeOutState;
                            Object objMo14909L2 = composer2.mo14909L();
                            if (zMo14935p || objMo14909L2 == Composer.INSTANCE.m14946a()) {
                                objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168220invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168220invoke() {
                                        if (Intrinsics.m151739e(snackbarData8, fadeInFadeOutState2.getCurrent())) {
                                            return;
                                        }
                                        List items4 = fadeInFadeOutState2.getItems();
                                        final SnackbarData snackbarData9 = snackbarData8;
                                        CollectionsKt.m151068M(items4, new Function1<FadeInFadeOutAnimationItem<SnackbarData>, Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1$1.1
                                            {
                                                super(1);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem3) {
                                                return Boolean.valueOf(Intrinsics.m151739e(fadeInFadeOutAnimationItem3.m11777c(), snackbarData9));
                                            }
                                        });
                                        RecomposeScope scope = fadeInFadeOutState2.getScope();
                                        if (scope != null) {
                                            scope.invalidate();
                                        }
                                    }
                                };
                                composer2.mo14902E(objMo14909L2);
                            }
                            State stateM12895f = SnackbarHostKt.m12895f(tweenSpecM3257m, zM151739e, (Function0) objMo14909L2, composer2, 0, 0);
                            State stateM12896g = SnackbarHostKt.m12896g(AnimationSpecKt.m3257m(i13, i14, EasingKt.m3362d()), zM151739e, composer2, 0);
                            Modifier modifierM17911c = GraphicsLayerModifierKt.m17911c(Modifier.INSTANCE, ((Number) stateM12896g.getValue()).floatValue(), ((Number) stateM12896g.getValue()).floatValue(), ((Number) stateM12895f.getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
                            boolean zMo14935p2 = composer2.mo14935p(snackbarData7);
                            final SnackbarData snackbarData9 = snackbarData7;
                            Object objMo14909L3 = composer2.mo14909L();
                            if (zMo14935p2 || objMo14909L3 == Composer.INSTANCE.m14946a()) {
                                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m12899b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21887g0(semanticsPropertyReceiver, LiveRegionMode.INSTANCE.m21674b());
                                        final SnackbarData snackbarData10 = snackbarData9;
                                        SemanticsPropertiesKt.m21900n(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1$1$1.1
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final Boolean invoke() {
                                                snackbarData10.dismiss();
                                                return Boolean.TRUE;
                                            }
                                        }, 1, null);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m12899b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L3);
                            }
                            Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifierM17911c, false, (Function1) objMo14909L3, 1, null);
                            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM21748d);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion3.m19969a();
                            if (!(composer2.mo14945z() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.mo14943x()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h3, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d3, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e3, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                            function2.invoke(composer2, Integer.valueOf(i12 & 14));
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12898b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54)));
                    i9++;
                    snackbarData2 = snackbarData;
                }
            }
            composerMo14944y.mo14933n();
            MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifier2);
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            function0M19969a = companion3.m19969a();
            if (!(composerMo14944y.mo14945z() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.mo14943x()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicyM5080h3, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
            function2M19970b = companion3.m19970b();
            if (composerM15873a.mo14943x()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
            fadeInFadeOutState.m11782e(ComposablesKt.m14892b(composerMo14944y, 0));
            composerMo14944y.mo14936q(1748085441);
            items = fadeInFadeOutState.getItems();
            size = items.size();
            while (i7 < size) {
                FadeInFadeOutAnimationItem fadeInFadeOutAnimationItem3 = (FadeInFadeOutAnimationItem) items.get(i7);
                final SnackbarData snackbarData8 = (SnackbarData) fadeInFadeOutAnimationItem3.getKey();
                Function3 transition3 = fadeInFadeOutAnimationItem3.getTransition();
                composerMo14944y.mo14913P(1201076541, snackbarData8);
                transition3.invoke(ComposableLambdaKt.m16516e(-1135367807, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12901b(Composer composer2, int i11) {
                        if ((i11 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-1135367807, i11, -1, "androidx.compose.material3.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:395)");
                        }
                        Function3 function4 = function3;
                        SnackbarData snackbarData9 = snackbarData8;
                        Intrinsics.m151741g(snackbarData9);
                        function4.invoke(snackbarData9, composer2, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12901b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, 6);
                composerMo14944y.mo14918U();
            }
            composerMo14944y.mo14933n();
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        modifier3 = modifier2;
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12902b(Composer composer2, int i11) {
                    SnackbarHostKt.m12890a(snackbarData, modifier3, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12902b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12891b(final SnackbarHostState snackbarHostState, Modifier modifier, Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(464178177);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(snackbarHostState) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i6 = i4 & 2;
        if (i6 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 32 : 16;
        }
        int i7 = i4 & 4;
        if (i7 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i7 != 0) {
                function3 = ComposableSingletons$SnackbarHostKt.f17071a.m11338a();
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(464178177, i5, -1, "androidx.compose.material3.SnackbarHost (SnackbarHost.kt:221)");
            }
            SnackbarData snackbarDataM12906b = snackbarHostState.m12906b();
            AccessibilityManager accessibilityManager = (AccessibilityManager) composerMo14944y.mo14900C(CompositionLocalsKt.m21157c());
            boolean zMo14935p = composerMo14944y.mo14935p(snackbarDataM12906b) | composerMo14944y.mo14911N(accessibilityManager);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new SnackbarHostKt$SnackbarHost$1$1(snackbarDataM12906b, accessibilityManager, null);
                composerMo14944y.mo14902E(objMo14909L);
            }
            EffectsKt.m15220e(snackbarDataM12906b, (Function2) objMo14909L, composerMo14944y, 0);
            m12890a(snackbarHostState.m12906b(), modifier, function3, composerMo14944y, i5 & 1008, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        final Function3 function4 = function3;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$SnackbarHost$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12903b(Composer composer2, int i8) {
                    SnackbarHostKt.m12891b(snackbarHostState, modifier2, function4, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12903b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final State m12895f(AnimationSpec animationSpec, boolean z2, Function0 function0, Composer composer, int i3, int i4) {
        if ((i4 & 4) != 0) {
            function0 = new Function0<Unit>() { // from class: androidx.compose.material3.SnackbarHostKt$animatedOpacity$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168221invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168221invoke() {
                }
            };
        }
        Function0 function1 = function0;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1431889134, i3, -1, "androidx.compose.material3.animatedOpacity (SnackbarHost.kt:418)");
        }
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = AnimatableKt.m3200b(!z2 ? 1.0f : 0.0f, 0.0f, 2, null);
            composer.mo14902E(objMo14909L);
        }
        Animatable animatable = (Animatable) objMo14909L;
        Boolean boolValueOf = Boolean.valueOf(z2);
        boolean zMo14911N = composer.mo14911N(animatable) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14938s(z2)) || (i3 & 48) == 32) | composer.mo14911N(animationSpec) | ((((i3 & 896) ^ 384) > 256 && composer.mo14935p(function1)) || (i3 & 384) == 256);
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14911N || objMo14909L2 == companion.m14946a()) {
            Object snackbarHostKt$animatedOpacity$2$1 = new SnackbarHostKt$animatedOpacity$2$1(animatable, z2, animationSpec, function1, null);
            composer.mo14902E(snackbarHostKt$animatedOpacity$2$1);
            objMo14909L2 = snackbarHostKt$animatedOpacity$2$1;
        }
        EffectsKt.m15220e(boolValueOf, (Function2) objMo14909L2, composer, (i3 >> 3) & 14);
        State stateM3188g = animatable.m3188g();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM3188g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final State m12896g(AnimationSpec animationSpec, boolean z2, Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1966809761, i3, -1, "androidx.compose.material3.animatedScale (SnackbarHost.kt:428)");
        }
        Object objMo14909L = composer.mo14909L();
        Composer.Companion companion = Composer.INSTANCE;
        if (objMo14909L == companion.m14946a()) {
            objMo14909L = AnimatableKt.m3200b(!z2 ? 1.0f : 0.8f, 0.0f, 2, null);
            composer.mo14902E(objMo14909L);
        }
        Animatable animatable = (Animatable) objMo14909L;
        Boolean boolValueOf = Boolean.valueOf(z2);
        boolean zMo14911N = composer.mo14911N(animatable) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14938s(z2)) || (i3 & 48) == 32) | composer.mo14911N(animationSpec);
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14911N || objMo14909L2 == companion.m14946a()) {
            objMo14909L2 = new SnackbarHostKt$animatedScale$1$1(animatable, z2, animationSpec, null);
            composer.mo14902E(objMo14909L2);
        }
        EffectsKt.m15220e(boolValueOf, (Function2) objMo14909L2, composer, (i3 >> 3) & 14);
        State stateM3188g = animatable.m3188g();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return stateM3188g;
    }

    /* JADX INFO: renamed from: h */
    public static final long m12897h(SnackbarDuration snackbarDuration, boolean z2, AccessibilityManager accessibilityManager) {
        long j3;
        int i3 = WhenMappings.f20562a[snackbarDuration.ordinal()];
        if (i3 == 1) {
            j3 = Long.MAX_VALUE;
        } else if (i3 == 2) {
            j3 = 10000;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            j3 = 4000;
        }
        long j4 = j3;
        return accessibilityManager == null ? j4 : accessibilityManager.mo20810a(j4, true, true, z2);
    }
}
