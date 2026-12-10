package com.arkivanov.decompose.extensions.compose.stack.animation;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.LayoutKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MovableContentKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.arkivanov.decompose.Child;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004Je\u0010\u0011\u001a\u00020\b2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u000722\u0010\u0010\u001a.\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\b\u000fH\u0015¢\u0006\u0004\b\u0011\u0010\u0012Rs\u0010\u0019\u001aa\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/MovableStackAnimation;", "", "C", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/extensions/compose/stack/animation/AbstractStackAnimation;", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/AbstractStackAnimation$AnimationItem;", "item", "Lkotlin/Function0;", "", "onFinished", "Lkotlin/Function1;", "Lcom/arkivanov/decompose/Child$Created;", "Lkotlin/ParameterName;", "name", "child", "Landroidx/compose/runtime/Composable;", "content", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/extensions/compose/stack/animation/AbstractStackAnimation$AnimationItem;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Lkotlin/Function3;", "otherChild", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/Direction;", "direction", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/StackAnimator;", "Lkotlin/jvm/functions/Function3;", "selector", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class MovableStackAnimation<C, T> extends AbstractStackAnimation<C, T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function3 selector;

    @Override // com.arkivanov.decompose.extensions.compose.stack.animation.AbstractStackAnimation
    /* JADX INFO: renamed from: b */
    protected void mo54703b(final AbstractStackAnimation.AnimationItem item, final Function0 onFinished, final Function3 content, Composer composer, final int i3) {
        Object obj;
        Intrinsics.m151744j(item, "item");
        Intrinsics.m151744j(onFinished, "onFinished");
        Intrinsics.m151744j(content, "content");
        Composer composerMo14944y = composer.mo14944y(1241136167);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1241136167, i3, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.MovableStackAnimation.Child (MovableStackAnimation.kt:18)");
        }
        Object configuration = item.getChild().getConfiguration();
        Child.Created otherChild = item.getOtherChild();
        Object configuration2 = otherChild != null ? otherChild.getConfiguration() : null;
        Direction direction = item.getDirection();
        composerMo14944y.mo14908K(849945449);
        boolean zMo14935p = composerMo14944y.mo14935p(configuration) | composerMo14944y.mo14935p(configuration2) | composerMo14944y.mo14935p(direction);
        Object objMo14909L = composerMo14944y.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            if (item.getOtherChild() == null || (obj = (StackAnimator) this.selector.invoke(item.getChild(), item.getOtherChild(), item.getDirection())) == null) {
                obj = EmptyStackAnimator.f61282a;
            }
            objMo14909L = obj;
            composerMo14944y.mo14902E(objMo14909L);
        }
        StackAnimator stackAnimator = (StackAnimator) objMo14909L;
        composerMo14944y.mo14919V();
        composerMo14944y.mo14908K(849945803);
        Object objMo14909L2 = composerMo14944y.mo14909L();
        if (objMo14909L2 == Composer.INSTANCE.m14946a()) {
            objMo14909L2 = MovableContentKt.m15294a(content);
            composerMo14944y.mo14902E(objMo14909L2);
        }
        final Function3 function3 = (Function3) objMo14909L2;
        composerMo14944y.mo14919V();
        stackAnimator.mo54715a(item.getDirection(), item.getIsInitial(), onFinished, ComposableLambdaKt.m16513b(composerMo14944y, 1810162552, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.MovableStackAnimation$Child$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final void m54726b(Modifier modifier, Composer composer2, int i4) {
                Intrinsics.m151744j(modifier, "modifier");
                if ((i4 & 14) == 0) {
                    i4 |= composer2.mo14935p(modifier) ? 4 : 2;
                }
                if ((i4 & 91) == 18 && composer2.mo14921b()) {
                    composer2.mo14930k();
                    return;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1810162552, i4, -1, "com.arkivanov.decompose.extensions.compose.stack.animation.MovableStackAnimation.Child.<anonymous> (MovableStackAnimation.kt:35)");
                }
                Function3 function4 = function3;
                AbstractStackAnimation.AnimationItem animationItem = item;
                composer2.mo14908K(733328855);
                MeasurePolicy measurePolicyM5082j = BoxKt.m5082j(Alignment.INSTANCE.m16923o(), false, composer2, 0);
                composer2.mo14908K(-1323940314);
                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                Function0 function0M19969a = companion.m19969a();
                Function3 function3M19674c = LayoutKt.m19674c(modifier);
                if (!(composer2.mo14945z() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composer2.mo14928i();
                if (composer2.mo14943x()) {
                    composer2.mo14915R(function0M19969a);
                } else {
                    composer2.mo14924e();
                }
                Composer composerM15873a = Updater.m15873a(composer2);
                Updater.m15877e(composerM15873a, measurePolicyM5082j, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                Function2 function2M19970b = companion.m19970b();
                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                function3M19674c.invoke(SkippableUpdater.m15529a(SkippableUpdater.m15530b(composer2)), composer2, 0);
                composer2.mo14908K(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                function4.invoke(animationItem.getChild(), composer2, 56);
                composer2.mo14919V();
                composer2.mo14926g();
                composer2.mo14919V();
                composer2.mo14919V();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                m54726b((Modifier) obj2, (Composer) obj3, ((Number) obj4).intValue());
                return Unit.f175455a;
            }
        }), composerMo14944y, ((i3 << 3) & 896) | 3072);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.stack.animation.MovableStackAnimation$Child$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m54727b(Composer composer2, int i4) {
                    this.f61294g.mo54703b(item, onFinished, content, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m54727b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }
}
