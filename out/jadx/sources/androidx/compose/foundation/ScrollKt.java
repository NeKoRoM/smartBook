package androidx.compose.foundation;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a9\u0010\f\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\r\u001a9\u0010\u000e\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\r\u001a=\u0010\u0011\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"", "initial", "Landroidx/compose/foundation/ScrollState;", "c", "(ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;", "Landroidx/compose/ui/Modifier;", "state", "", "enabled", "Landroidx/compose/foundation/gestures/FlingBehavior;", "flingBehavior", "reverseScrolling", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;Z)Landroidx/compose/ui/Modifier;", "a", "isScrollable", "isVertical", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZZ)Landroidx/compose/ui/Modifier;", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ScrollKt {
    /* JADX INFO: renamed from: a */
    public static final Modifier m4207a(Modifier modifier, ScrollState scrollState, boolean z2, FlingBehavior flingBehavior, boolean z3) {
        return m4210d(modifier, scrollState, z3, flingBehavior, z2, false);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Modifier m4208b(Modifier modifier, ScrollState scrollState, boolean z2, FlingBehavior flingBehavior, boolean z3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        if ((i3 & 4) != 0) {
            flingBehavior = null;
        }
        if ((i3 & 8) != 0) {
            z3 = false;
        }
        return m4207a(modifier, scrollState, z2, flingBehavior, z3);
    }

    /* JADX INFO: renamed from: c */
    public static final ScrollState m4209c(final int i3, Composer composer, int i4, int i5) {
        boolean z2 = true;
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1464256199, i4, -1, "androidx.compose.foundation.rememberScrollState (Scroll.kt:69)");
        }
        Object[] objArr = new Object[0];
        Saver saverM4242a = ScrollState.INSTANCE.m4242a();
        if ((((i4 & 14) ^ 6) <= 4 || !composer.mo14940u(i3)) && (i4 & 6) != 4) {
            z2 = false;
        }
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<ScrollState>() { // from class: androidx.compose.foundation.ScrollKt$rememberScrollState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ScrollState invoke() {
                    return new ScrollState(i3);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        ScrollState scrollState = (ScrollState) RememberSaveableKt.m16555e(objArr, saverM4242a, null, (Function0) objMo14909L, composer, 0, 4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return scrollState;
    }

    /* JADX INFO: renamed from: d */
    private static final Modifier m4210d(Modifier modifier, final ScrollState scrollState, final boolean z2, final FlingBehavior flingBehavior, final boolean z3, final boolean z4) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.ScrollKt$scroll$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m4214b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("scroll");
                inspectorInfo.getProperties().m21411c("state", scrollState);
                inspectorInfo.getProperties().m21411c("reverseScrolling", Boolean.valueOf(z2));
                inspectorInfo.getProperties().m21411c("flingBehavior", flingBehavior);
                inspectorInfo.getProperties().m21411c("isScrollable", Boolean.valueOf(z3));
                inspectorInfo.getProperties().m21411c("isVertical", Boolean.valueOf(z4));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m4214b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.ScrollKt$scroll$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final Modifier m4215b(Modifier modifier2, Composer composer, int i3) {
                composer.mo14936q(1478351300);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1478351300, i3, -1, "androidx.compose.foundation.scroll.<anonymous> (Scroll.kt:276)");
                }
                Modifier modifierMo2732j0 = Modifier.INSTANCE.mo2732j0(new ScrollSemanticsElement(scrollState, z2, flingBehavior, z3, z4));
                ScrollState scrollState2 = scrollState;
                Modifier modifierMo2732j1 = ScrollingContainerKt.m4246a(modifierMo2732j0, scrollState2, z4 ? Orientation.Vertical : Orientation.Horizontal, z3, z2, flingBehavior, scrollState2.getInternalInteractionSource(), null, composer, 0, 64).mo2732j0(new ScrollingLayoutElement(scrollState, z2, z4));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                return modifierMo2732j1;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m4215b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static final Modifier m4211e(Modifier modifier, ScrollState scrollState, boolean z2, FlingBehavior flingBehavior, boolean z3) {
        return m4210d(modifier, scrollState, z3, flingBehavior, z2, true);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Modifier m4212f(Modifier modifier, ScrollState scrollState, boolean z2, FlingBehavior flingBehavior, boolean z3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        if ((i3 & 4) != 0) {
            flingBehavior = null;
        }
        if ((i3 & 8) != 0) {
            z3 = false;
        }
        return m4211e(modifier, scrollState, z2, flingBehavior, z3);
    }
}
