package androidx.compose.p005ui.window;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.AlphaKt;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.LayoutCoordinates;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.p005ui.layout.OnRemeasuredModifierKt;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.p005ui.unit.IntRect;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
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
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aU\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\tH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aF\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a*\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u00020\u0011*\u00020\u001dH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001b\u0010!\u001a\u00020\u0016*\u00020\u00072\u0006\u0010 \u001a\u00020\u0011H\u0002¢\u0006\u0004\b!\u0010\"\u001a\u0013\u0010%\u001a\u00020$*\u00020#H\u0002¢\u0006\u0004\b%\u0010&\" \u0010+\u001a\b\u0012\u0004\u0012\u00020\u00190'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b)\u0010*\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-²\u0006\u0017\u0010,\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\t8\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/ui/Alignment;", "alignment", "Landroidx/compose/ui/unit/IntOffset;", "offset", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/PopupProperties;", "properties", "Landroidx/compose/runtime/Composable;", "content", "c", "(Landroidx/compose/ui/Alignment;JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/window/PopupPositionProvider;", "popupPositionProvider", "a", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/PopupProperties;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "", "focusable", "Landroidx/compose/ui/window/SecureFlagPolicy;", "securePolicy", "clippingEnabled", "", "i", "(ZLandroidx/compose/ui/window/SecureFlagPolicy;Z)I", "", "tag", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroid/view/View;", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;)Z", "isParentFlagSecureEnabled", "j", "(Landroidx/compose/ui/window/PopupProperties;Z)I", "Landroid/graphics/Rect;", "Landroidx/compose/ui/unit/IntRect;", "l", "(Landroid/graphics/Rect;)Landroidx/compose/ui/unit/IntRect;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalPopupTestTag", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "LocalPopupTestTag", "currentContent", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidPopup_androidKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f30814a = CompositionLocalKt.m15172e(null, new Function0<String>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$LocalPopupTestTag$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "DEFAULT_TEST_TAG";
        }
    }, 1, null);

    /* JADX WARN: Code duplicated, block: B:100:0x020a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0221  */
    /* JADX WARN: Code duplicated, block: B:105:0x0227  */
    /* JADX WARN: Code duplicated, block: B:108:0x0241  */
    /* JADX WARN: Code duplicated, block: B:110:0x0247  */
    /* JADX WARN: Code duplicated, block: B:113:0x0264  */
    /* JADX WARN: Code duplicated, block: B:115:0x026a  */
    /* JADX WARN: Code duplicated, block: B:118:0x028e  */
    /* JADX WARN: Code duplicated, block: B:121:0x029a  */
    /* JADX WARN: Code duplicated, block: B:122:0x029e  */
    /* JADX WARN: Code duplicated, block: B:125:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:127:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:134:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x011e  */
    /* JADX WARN: Code duplicated, block: B:65:0x015c  */
    /* JADX WARN: Code duplicated, block: B:68:0x016f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0171  */
    /* JADX WARN: Code duplicated, block: B:72:0x0179  */
    /* JADX WARN: Code duplicated, block: B:73:0x017b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0191  */
    /* JADX WARN: Code duplicated, block: B:78:0x0197  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:95:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:98:0x0204  */
    /* JADX INFO: renamed from: a */
    public static final void m23823a(final PopupPositionProvider popupPositionProvider, Function0 function0, PopupProperties popupProperties, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Function0 function1;
        int i6;
        PopupProperties popupProperties2;
        int i7;
        int i8;
        int i9;
        Function0 function3;
        PopupProperties popupProperties3;
        View view;
        Density density;
        String str;
        final LayoutDirection layoutDirection;
        CompositionContext compositionContextM14894d;
        final State stateM15832o;
        UUID uuid;
        Object objMo14909L;
        Composer.Companion companion;
        String str2;
        int i10;
        Object obj;
        final PopupLayout popupLayout;
        int i11;
        boolean z2;
        int i12;
        boolean z3;
        final String str3;
        boolean zMo14935p;
        Object objMo14909L2;
        boolean z4;
        boolean z5;
        boolean zMo14935p2;
        Object objMo14909L3;
        int i13;
        boolean z6;
        boolean z7;
        Object objMo14909L4;
        boolean zMo14911N;
        Object objMo14909L5;
        boolean zMo14911N2;
        Object objMo14909L6;
        boolean zMo14911N3;
        Object objMo14909L7;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        final Function0 function4;
        final PopupProperties popupProperties4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-830247068);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(popupPositionProvider) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i14 = i4 & 2;
        if (i14 == 0) {
            if ((i3 & 48) == 0) {
                function1 = function0;
                i5 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerMo14944y.mo14935p(popupProperties2)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                if ((i4 & 8) != 0) {
                    i5 |= 3072;
                } else if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i5 |= i8;
                }
                i9 = i5;
                if ((i9 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                    if (i14 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i6 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-830247068, i9, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:302)");
                    }
                    view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                    density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                    str = (String) composerMo14944y.mo14900C(f30814a);
                    layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                    compositionContextM14894d = ComposablesKt.m14894d(composerMo14944y, 0);
                    stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i9 >> 9) & 14);
                    uuid = (UUID) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final UUID invoke() {
                            return UUID.randomUUID();
                        }
                    }, composerMo14944y, 3072, 6);
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        str2 = str;
                        i10 = 32;
                        final PopupLayout popupLayout2 = new PopupLayout(function3, popupProperties3, str, view, density, popupPositionProvider, uuid, null, 128, null);
                        popupLayout2.m23888q(compositionContextM14894d, ComposableLambdaKt.m16514c(1302892335, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23844b(Composer composer2, int i15) {
                                if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1302892335, i15, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:321)");
                                }
                                Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m23845b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21863P(semanticsPropertyReceiver);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m23845b((SemanticsPropertyReceiver) obj2);
                                        return Unit.f175455a;
                                    }
                                }, 1, null);
                                boolean zMo14911N4 = composer2.mo14911N(popupLayout2);
                                final PopupLayout popupLayout3 = popupLayout2;
                                Object objMo14909L8 = composer2.mo14909L();
                                if (zMo14911N4 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
                                    objMo14909L8 = new Function1<IntSize, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$2$1
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m23846b(long j3) {
                                            popupLayout3.m168286setPopupContentSizefhxjrPA(IntSize.m23632b(j3));
                                            popupLayout3.m23893x();
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m23846b(((IntSize) obj2).getPackedValue());
                                            return Unit.f175455a;
                                        }
                                    };
                                    composer2.mo14902E(objMo14909L8);
                                }
                                Modifier modifierM17106a = AlphaKt.m17106a(OnRemeasuredModifierKt.m19773a(modifierM21748d, (Function1) objMo14909L8), popupLayout2.getCanCalculatePosition() ? 1.0f : 0.0f);
                                final State state = stateM15832o;
                                ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(606497925, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m23847b(Composer composer3, int i16) {
                                        if ((i16 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(606497925, i16, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:332)");
                                        }
                                        AndroidPopup_androidKt.m23824b(state).invoke(composer3, 0);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                        m23847b((Composer) obj2, ((Number) obj3).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54);
                                AndroidPopup_androidKt$SimpleStack$1 androidPopup_androidKt$SimpleStack$1 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1
                                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                    /* JADX INFO: renamed from: a */
                                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                        int i16;
                                        int i17;
                                        int size = list.size();
                                        if (size == 0) {
                                            return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.1
                                                /* JADX INFO: renamed from: b */
                                                public final void m23849b(Placeable.PlacementScope placementScope) {
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                    m23849b((Placeable.PlacementScope) obj2);
                                                    return Unit.f175455a;
                                                }
                                            }, 4, null);
                                        }
                                        int i18 = 0;
                                        if (size == 1) {
                                            final Placeable placeableMo19637f0 = ((Measurable) list.get(0)).mo19637f0(j3);
                                            return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.2
                                                {
                                                    super(1);
                                                }

                                                /* JADX INFO: renamed from: b */
                                                public final void m23850b(Placeable.PlacementScope placementScope) {
                                                    Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                    m23850b((Placeable.PlacementScope) obj2);
                                                    return Unit.f175455a;
                                                }
                                            }, 4, null);
                                        }
                                        final ArrayList arrayList = new ArrayList(list.size());
                                        int size2 = list.size();
                                        for (int i19 = 0; i19 < size2; i19++) {
                                            arrayList.add(((Measurable) list.get(i19)).mo19637f0(j3));
                                        }
                                        int iP = CollectionsKt.m151044p(arrayList);
                                        if (iP >= 0) {
                                            int iMax = 0;
                                            int iMax2 = 0;
                                            while (true) {
                                                Placeable placeable = (Placeable) arrayList.get(i18);
                                                iMax = Math.max(iMax, placeable.getWidth());
                                                iMax2 = Math.max(iMax2, placeable.getHeight());
                                                if (i18 == iP) {
                                                    break;
                                                }
                                                i18++;
                                            }
                                            i16 = iMax;
                                            i17 = iMax2;
                                        } else {
                                            i16 = 0;
                                            i17 = 0;
                                        }
                                        return AbstractC1627e.m19872b(measureScope, i16, i17, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.3
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m23851b(Placeable.PlacementScope placementScope) {
                                                int iP2 = CollectionsKt.m151044p(arrayList);
                                                if (iP2 < 0) {
                                                    return;
                                                }
                                                int i20 = 0;
                                                while (true) {
                                                    Placeable.PlacementScope.m19800m(placementScope, (Placeable) arrayList.get(i20), 0, 0, 0.0f, 4, null);
                                                    if (i20 == iP2) {
                                                        return;
                                                    } else {
                                                        i20++;
                                                    }
                                                }
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                m23851b((Placeable.PlacementScope) obj2);
                                                return Unit.f175455a;
                                            }
                                        }, 4, null);
                                    }

                                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                    /* JADX INFO: renamed from: b */
                                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i16);
                                    }

                                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                    /* JADX INFO: renamed from: c */
                                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i16);
                                    }

                                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                    /* JADX INFO: renamed from: d */
                                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i16);
                                    }

                                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                    /* JADX INFO: renamed from: g */
                                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i16);
                                    }
                                };
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM17106a);
                                ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion2.m19969a();
                                if (!(composer2.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer2.mo14928i();
                                if (composer2.getInserting()) {
                                    composer2.mo14915R(function0M19969a2);
                                } else {
                                    composer2.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer2);
                                Updater.m15877e(composerM15873a2, androidPopup_androidKt$SimpleStack$1, companion2.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d, companion2.m19973e());
                                Function2 function2M19970b2 = companion2.m19970b();
                                if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e, companion2.m19972d());
                                composableLambdaM16516e.invoke(composer2, 6);
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m23844b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }));
                        composerMo14944y.mo14902E(popupLayout2);
                        obj = popupLayout2;
                    } else {
                        str2 = str;
                        i10 = 32;
                        obj = objMo14909L;
                    }
                    popupLayout = (PopupLayout) obj;
                    boolean zMo14911N4 = composerMo14944y.mo14911N(popupLayout);
                    i11 = i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                    if (i11 == i10) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z8 = zMo14911N4 | z2;
                    i12 = i9 & 896;
                    if (i12 == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z9 = z8 | z3;
                    str3 = str2;
                    zMo14935p = z9 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (zMo14935p || objMo14909L2 == companion.m14946a()) {
                        final Function0 function5 = function3;
                        final PopupProperties popupProperties5 = popupProperties3;
                        objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                popupLayout.m23889r();
                                popupLayout.m23890t(function5, popupProperties5, str3, layoutDirection);
                                final PopupLayout popupLayout3 = popupLayout;
                                return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                        popupLayout3.m20774e();
                                        popupLayout3.m23886m();
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    EffectsKt.m15217b(popupLayout, (Function1) objMo14909L2, composerMo14944y, 0);
                    boolean zMo14911N5 = composerMo14944y.mo14911N(popupLayout);
                    if (i11 == i10) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z10 = z4 | zMo14911N5;
                    if (i12 == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    zMo14935p2 = z10 | z5 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p2 || objMo14909L3 == companion.m14946a()) {
                        final Function0 function6 = function3;
                        final PopupProperties popupProperties6 = popupProperties3;
                        objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168284invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168284invoke() {
                                popupLayout.m23890t(function6, popupProperties6, str3, layoutDirection);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    EffectsKt.m15222g((Function0) objMo14909L3, composerMo14944y, 0);
                    boolean zMo14911N6 = composerMo14944y.mo14911N(popupLayout);
                    i13 = i9 & 14;
                    if (i13 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zMo14911N6 | z6;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z7 || objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                                popupLayout.setPositionProvider(popupPositionProvider);
                                popupLayout.m23893x();
                                return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                                    @Override // androidx.compose.runtime.DisposableEffectResult
                                    public void dispose() {
                                    }
                                };
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    EffectsKt.m15217b(popupPositionProvider, (Function1) objMo14909L4, composerMo14944y, i13);
                    zMo14911N = composerMo14944y.mo14911N(popupLayout);
                    objMo14909L5 = composerMo14944y.mo14909L();
                    if (zMo14911N || objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                        composerMo14944y.mo14902E(objMo14909L5);
                    }
                    EffectsKt.m15220e(popupLayout, (Function2) objMo14909L5, composerMo14944y, 0);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    zMo14911N2 = composerMo14944y.mo14911N(popupLayout);
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (zMo14911N2 || objMo14909L6 == companion.m14946a()) {
                        objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23840b(LayoutCoordinates layoutCoordinates) {
                                LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                                Intrinsics.m151741g(layoutCoordinatesMo19643B);
                                popupLayout.m23892v(layoutCoordinatesMo19643B);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m23840b((LayoutCoordinates) obj2);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    Modifier modifierM19765a = OnGloballyPositionedModifierKt.m19765a(companion2, (Function1) objMo14909L6);
                    zMo14911N3 = composerMo14944y.mo14911N(popupLayout) | composerMo14944y.mo14935p(layoutDirection);
                    objMo14909L7 = composerMo14944y.mo14909L();
                    if (zMo14911N3 || objMo14909L7 == companion.m14946a()) {
                        objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: a */
                            public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                popupLayout.setParentLayoutDirection(layoutDirection);
                                return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                                    /* JADX INFO: renamed from: b */
                                    public final void m23841b(Placeable.PlacementScope placementScope) {
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m23841b((Placeable.PlacementScope) obj2);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: b */
                            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: c */
                            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: d */
                            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: g */
                            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L7);
                    }
                    MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L7;
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    function0M19969a = companion3.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a, measurePolicy, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    function2M19970b = companion3.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                    composerMo14944y.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                } else {
                    composerMo14944y.mo14930k();
                    function4 = function1;
                    popupProperties4 = popupProperties2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23842b(Composer composer2, int i15) {
                            AndroidPopup_androidKt.m23823a(popupPositionProvider, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m23842b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            popupProperties2 = popupProperties;
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i5 |= i8;
            }
            i9 = i5;
            if ((i9 & 1171) == 1170) {
                if (i14 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i6 != 0) {
                    popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-830247068, i9, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:302)");
                }
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                str = (String) composerMo14944y.mo14900C(f30814a);
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionContextM14894d = ComposablesKt.m14894d(composerMo14944y, 0);
                stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i9 >> 9) & 14);
                uuid = (UUID) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final UUID invoke() {
                        return UUID.randomUUID();
                    }
                }, composerMo14944y, 3072, 6);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    str2 = str;
                    i10 = 32;
                    final PopupLayout popupLayout3 = new PopupLayout(function3, popupProperties3, str, view, density, popupPositionProvider, uuid, null, 128, null);
                    popupLayout3.m23888q(compositionContextM14894d, ComposableLambdaKt.m16514c(1302892335, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23844b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1302892335, i15, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:321)");
                            }
                            Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23845b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21863P(semanticsPropertyReceiver);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23845b((SemanticsPropertyReceiver) obj2);
                                    return Unit.f175455a;
                                }
                            }, 1, null);
                            boolean zMo14911N7 = composer2.mo14911N(popupLayout3);
                            final PopupLayout popupLayout4 = popupLayout3;
                            Object objMo14909L8 = composer2.mo14909L();
                            if (zMo14911N7 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
                                objMo14909L8 = new Function1<IntSize, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m23846b(long j3) {
                                        popupLayout4.m168286setPopupContentSizefhxjrPA(IntSize.m23632b(j3));
                                        popupLayout4.m23893x();
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m23846b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L8);
                            }
                            Modifier modifierM17106a = AlphaKt.m17106a(OnRemeasuredModifierKt.m19773a(modifierM21748d, (Function1) objMo14909L8), popupLayout3.getCanCalculatePosition() ? 1.0f : 0.0f);
                            final State state = stateM15832o;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(606497925, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m23847b(Composer composer3, int i16) {
                                    if ((i16 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(606497925, i16, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:332)");
                                    }
                                    AndroidPopup_androidKt.m23824b(state).invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m23847b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            AndroidPopup_androidKt$SimpleStack$1 androidPopup_androidKt$SimpleStack$1 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1
                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: a */
                                public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                    int i16;
                                    int i17;
                                    int size = list.size();
                                    if (size == 0) {
                                        return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m23849b(Placeable.PlacementScope placementScope) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                m23849b((Placeable.PlacementScope) obj2);
                                                return Unit.f175455a;
                                            }
                                        }, 4, null);
                                    }
                                    int i18 = 0;
                                    if (size == 1) {
                                        final Placeable placeableMo19637f0 = ((Measurable) list.get(0)).mo19637f0(j3);
                                        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.2
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m23850b(Placeable.PlacementScope placementScope) {
                                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                m23850b((Placeable.PlacementScope) obj2);
                                                return Unit.f175455a;
                                            }
                                        }, 4, null);
                                    }
                                    final List arrayList = new ArrayList(list.size());
                                    int size2 = list.size();
                                    for (int i19 = 0; i19 < size2; i19++) {
                                        arrayList.add(((Measurable) list.get(i19)).mo19637f0(j3));
                                    }
                                    int iP = CollectionsKt.m151044p(arrayList);
                                    if (iP >= 0) {
                                        int iMax = 0;
                                        int iMax2 = 0;
                                        while (true) {
                                            Placeable placeable = (Placeable) arrayList.get(i18);
                                            iMax = Math.max(iMax, placeable.getWidth());
                                            iMax2 = Math.max(iMax2, placeable.getHeight());
                                            if (i18 == iP) {
                                                break;
                                            }
                                            i18++;
                                        }
                                        i16 = iMax;
                                        i17 = iMax2;
                                    } else {
                                        i16 = 0;
                                        i17 = 0;
                                    }
                                    return AbstractC1627e.m19872b(measureScope, i16, i17, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m23851b(Placeable.PlacementScope placementScope) {
                                            int iP2 = CollectionsKt.m151044p(arrayList);
                                            if (iP2 < 0) {
                                                return;
                                            }
                                            int i20 = 0;
                                            while (true) {
                                                Placeable.PlacementScope.m19800m(placementScope, (Placeable) arrayList.get(i20), 0, 0, 0.0f, 4, null);
                                                if (i20 == iP2) {
                                                    return;
                                                } else {
                                                    i20++;
                                                }
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m23851b((Placeable.PlacementScope) obj2);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: b */
                                public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i16);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: c */
                                public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i16);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: d */
                                public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i16);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: g */
                                public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i16);
                                }
                            };
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierM17106a);
                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion4.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, androidPopup_androidKt$SimpleStack$1, companion4.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                            Function2 function2M19970b2 = companion4.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                            composableLambdaM16516e.invoke(composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m23844b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    composerMo14944y.mo14902E(popupLayout3);
                    obj = popupLayout3;
                } else {
                    str2 = str;
                    i10 = 32;
                    obj = objMo14909L;
                }
                popupLayout = (PopupLayout) obj;
                boolean zMo14911N7 = composerMo14944y.mo14911N(popupLayout);
                i11 = i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                if (i11 == i10) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z11 = zMo14911N7 | z2;
                i12 = i9 & 896;
                if (i12 == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z12 = z11 | z3;
                str3 = str2;
                zMo14935p = z12 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    final Function0 function7 = function3;
                    final PopupProperties popupProperties7 = popupProperties3;
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.m23889r();
                            popupLayout.m23890t(function7, popupProperties7, str3, layoutDirection);
                            final PopupLayout popupLayout4 = popupLayout;
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    popupLayout4.m20774e();
                                    popupLayout4.m23886m();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final Function0 function8 = function3;
                    final PopupProperties popupProperties8 = popupProperties3;
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.m23889r();
                            popupLayout.m23890t(function8, popupProperties8, str3, layoutDirection);
                            final PopupLayout popupLayout4 = popupLayout;
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    popupLayout4.m20774e();
                                    popupLayout4.m23886m();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15217b(popupLayout, (Function1) objMo14909L2, composerMo14944y, 0);
                boolean zMo14911N8 = composerMo14944y.mo14911N(popupLayout);
                if (i11 == i10) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z13 = z4 | zMo14911N8;
                if (i12 == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14935p2 = z13 | z5 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    final Function0 function9 = function3;
                    final PopupProperties popupProperties9 = popupProperties3;
                    objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168284invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168284invoke() {
                            popupLayout.m23890t(function9, popupProperties9, str3, layoutDirection);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    final Function0 function10 = function3;
                    final PopupProperties popupProperties10 = popupProperties3;
                    objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168284invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168284invoke() {
                            popupLayout.m23890t(function10, popupProperties10, str3, layoutDirection);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15222g((Function0) objMo14909L3, composerMo14944y, 0);
                boolean zMo14911N9 = composerMo14944y.mo14911N(popupLayout);
                i13 = i9 & 14;
                if (i13 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zMo14911N9 | z6;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.setPositionProvider(popupPositionProvider);
                            popupLayout.m23893x();
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.setPositionProvider(popupPositionProvider);
                            popupLayout.m23893x();
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                EffectsKt.m15217b(popupPositionProvider, (Function1) objMo14909L4, composerMo14944y, i13);
                zMo14911N = composerMo14944y.mo14911N(popupLayout);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                    composerMo14944y.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                EffectsKt.m15220e(popupLayout, (Function2) objMo14909L5, composerMo14944y, 0);
                Modifier.Companion companion4 = Modifier.INSTANCE;
                zMo14911N2 = composerMo14944y.mo14911N(popupLayout);
                objMo14909L6 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23840b(LayoutCoordinates layoutCoordinates) {
                            LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                            Intrinsics.m151741g(layoutCoordinatesMo19643B);
                            popupLayout.m23892v(layoutCoordinatesMo19643B);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m23840b((LayoutCoordinates) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                } else {
                    objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23840b(LayoutCoordinates layoutCoordinates) {
                            LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                            Intrinsics.m151741g(layoutCoordinatesMo19643B);
                            popupLayout.m23892v(layoutCoordinatesMo19643B);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m23840b((LayoutCoordinates) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                Modifier modifierM19765a2 = OnGloballyPositionedModifierKt.m19765a(companion4, (Function1) objMo14909L6);
                zMo14911N3 = composerMo14944y.mo14911N(popupLayout) | composerMo14944y.mo14935p(layoutDirection);
                objMo14909L7 = composerMo14944y.mo14909L();
                if (zMo14911N3) {
                    objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            popupLayout.setParentLayoutDirection(layoutDirection);
                            return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23841b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23841b((Placeable.PlacementScope) obj2);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L7);
                } else {
                    objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            popupLayout.setParentLayoutDirection(layoutDirection);
                            return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23841b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23841b((Placeable.PlacementScope) obj2);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L7);
                }
                MeasurePolicy measurePolicy2 = (MeasurePolicy) objMo14909L7;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a2);
                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                function0M19969a = companion5.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy2, companion5.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion5.m19973e());
                function2M19970b = companion5.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e2, companion5.m19972d());
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function4 = function3;
                popupProperties4 = popupProperties3;
            } else {
                if (i14 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i6 != 0) {
                    popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-830247068, i9, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:302)");
                }
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                str = (String) composerMo14944y.mo14900C(f30814a);
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionContextM14894d = ComposablesKt.m14894d(composerMo14944y, 0);
                stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i9 >> 9) & 14);
                uuid = (UUID) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final UUID invoke() {
                        return UUID.randomUUID();
                    }
                }, composerMo14944y, 3072, 6);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    str2 = str;
                    i10 = 32;
                    final PopupLayout popupLayout4 = new PopupLayout(function3, popupProperties3, str, view, density, popupPositionProvider, uuid, null, 128, null);
                    popupLayout4.m23888q(compositionContextM14894d, ComposableLambdaKt.m16514c(1302892335, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23844b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1302892335, i15, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:321)");
                            }
                            Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23845b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21863P(semanticsPropertyReceiver);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23845b((SemanticsPropertyReceiver) obj2);
                                    return Unit.f175455a;
                                }
                            }, 1, null);
                            boolean zMo14911N10 = composer2.mo14911N(popupLayout4);
                            final PopupLayout popupLayout5 = popupLayout4;
                            Object objMo14909L8 = composer2.mo14909L();
                            if (zMo14911N10 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
                                objMo14909L8 = new Function1<IntSize, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m23846b(long j3) {
                                        popupLayout5.m168286setPopupContentSizefhxjrPA(IntSize.m23632b(j3));
                                        popupLayout5.m23893x();
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m23846b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L8);
                            }
                            Modifier modifierM17106a = AlphaKt.m17106a(OnRemeasuredModifierKt.m19773a(modifierM21748d, (Function1) objMo14909L8), popupLayout4.getCanCalculatePosition() ? 1.0f : 0.0f);
                            final State state = stateM15832o;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(606497925, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m23847b(Composer composer3, int i16) {
                                    if ((i16 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(606497925, i16, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:332)");
                                    }
                                    AndroidPopup_androidKt.m23824b(state).invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m23847b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            AndroidPopup_androidKt$SimpleStack$1 androidPopup_androidKt$SimpleStack$1 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1
                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: a */
                                public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                    int i16;
                                    int i17;
                                    int size = list.size();
                                    if (size == 0) {
                                        return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m23849b(Placeable.PlacementScope placementScope) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                m23849b((Placeable.PlacementScope) obj2);
                                                return Unit.f175455a;
                                            }
                                        }, 4, null);
                                    }
                                    int i18 = 0;
                                    if (size == 1) {
                                        final Placeable placeableMo19637f0 = ((Measurable) list.get(0)).mo19637f0(j3);
                                        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.2
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m23850b(Placeable.PlacementScope placementScope) {
                                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                m23850b((Placeable.PlacementScope) obj2);
                                                return Unit.f175455a;
                                            }
                                        }, 4, null);
                                    }
                                    final List arrayList = new ArrayList(list.size());
                                    int size2 = list.size();
                                    for (int i19 = 0; i19 < size2; i19++) {
                                        arrayList.add(((Measurable) list.get(i19)).mo19637f0(j3));
                                    }
                                    int iP = CollectionsKt.m151044p(arrayList);
                                    if (iP >= 0) {
                                        int iMax = 0;
                                        int iMax2 = 0;
                                        while (true) {
                                            Placeable placeable = (Placeable) arrayList.get(i18);
                                            iMax = Math.max(iMax, placeable.getWidth());
                                            iMax2 = Math.max(iMax2, placeable.getHeight());
                                            if (i18 == iP) {
                                                break;
                                            }
                                            i18++;
                                        }
                                        i16 = iMax;
                                        i17 = iMax2;
                                    } else {
                                        i16 = 0;
                                        i17 = 0;
                                    }
                                    return AbstractC1627e.m19872b(measureScope, i16, i17, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m23851b(Placeable.PlacementScope placementScope) {
                                            int iP2 = CollectionsKt.m151044p(arrayList);
                                            if (iP2 < 0) {
                                                return;
                                            }
                                            int i20 = 0;
                                            while (true) {
                                                Placeable.PlacementScope.m19800m(placementScope, (Placeable) arrayList.get(i20), 0, 0, 0.0f, 4, null);
                                                if (i20 == iP2) {
                                                    return;
                                                } else {
                                                    i20++;
                                                }
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m23851b((Placeable.PlacementScope) obj2);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: b */
                                public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i16);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: c */
                                public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i16);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: d */
                                public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i16);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: g */
                                public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i16);
                                }
                            };
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d3 = composer2.mo14923d();
                            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composer2, modifierM17106a);
                            ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion6.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, androidPopup_androidKt$SimpleStack$1, companion6.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d3, companion6.m19973e());
                            Function2 function2M19970b2 = companion6.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e3, companion6.m19972d());
                            composableLambdaM16516e.invoke(composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m23844b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    composerMo14944y.mo14902E(popupLayout4);
                    obj = popupLayout4;
                } else {
                    str2 = str;
                    i10 = 32;
                    obj = objMo14909L;
                }
                popupLayout = (PopupLayout) obj;
                boolean zMo14911N10 = composerMo14944y.mo14911N(popupLayout);
                i11 = i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                if (i11 == i10) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z14 = zMo14911N10 | z2;
                i12 = i9 & 896;
                if (i12 == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z15 = z14 | z3;
                str3 = str2;
                zMo14935p = z15 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    final Function0 function11 = function3;
                    final PopupProperties popupProperties11 = popupProperties3;
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.m23889r();
                            popupLayout.m23890t(function11, popupProperties11, str3, layoutDirection);
                            final PopupLayout popupLayout5 = popupLayout;
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    popupLayout5.m20774e();
                                    popupLayout5.m23886m();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final Function0 function12 = function3;
                    final PopupProperties popupProperties12 = popupProperties3;
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.m23889r();
                            popupLayout.m23890t(function12, popupProperties12, str3, layoutDirection);
                            final PopupLayout popupLayout5 = popupLayout;
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    popupLayout5.m20774e();
                                    popupLayout5.m23886m();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15217b(popupLayout, (Function1) objMo14909L2, composerMo14944y, 0);
                boolean zMo14911N11 = composerMo14944y.mo14911N(popupLayout);
                if (i11 == i10) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z16 = z4 | zMo14911N11;
                if (i12 == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14935p2 = z16 | z5 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    final Function0 function13 = function3;
                    final PopupProperties popupProperties13 = popupProperties3;
                    objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168284invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168284invoke() {
                            popupLayout.m23890t(function13, popupProperties13, str3, layoutDirection);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    final Function0 function14 = function3;
                    final PopupProperties popupProperties14 = popupProperties3;
                    objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168284invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168284invoke() {
                            popupLayout.m23890t(function14, popupProperties14, str3, layoutDirection);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15222g((Function0) objMo14909L3, composerMo14944y, 0);
                boolean zMo14911N12 = composerMo14944y.mo14911N(popupLayout);
                i13 = i9 & 14;
                if (i13 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zMo14911N12 | z6;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.setPositionProvider(popupPositionProvider);
                            popupLayout.m23893x();
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.setPositionProvider(popupPositionProvider);
                            popupLayout.m23893x();
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                EffectsKt.m15217b(popupPositionProvider, (Function1) objMo14909L4, composerMo14944y, i13);
                zMo14911N = composerMo14944y.mo14911N(popupLayout);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                    composerMo14944y.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                EffectsKt.m15220e(popupLayout, (Function2) objMo14909L5, composerMo14944y, 0);
                Modifier.Companion companion6 = Modifier.INSTANCE;
                zMo14911N2 = composerMo14944y.mo14911N(popupLayout);
                objMo14909L6 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23840b(LayoutCoordinates layoutCoordinates) {
                            LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                            Intrinsics.m151741g(layoutCoordinatesMo19643B);
                            popupLayout.m23892v(layoutCoordinatesMo19643B);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m23840b((LayoutCoordinates) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                } else {
                    objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23840b(LayoutCoordinates layoutCoordinates) {
                            LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                            Intrinsics.m151741g(layoutCoordinatesMo19643B);
                            popupLayout.m23892v(layoutCoordinatesMo19643B);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m23840b((LayoutCoordinates) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                Modifier modifierM19765a3 = OnGloballyPositionedModifierKt.m19765a(companion6, (Function1) objMo14909L6);
                zMo14911N3 = composerMo14944y.mo14911N(popupLayout) | composerMo14944y.mo14935p(layoutDirection);
                objMo14909L7 = composerMo14944y.mo14909L();
                if (zMo14911N3) {
                    objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            popupLayout.setParentLayoutDirection(layoutDirection);
                            return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23841b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23841b((Placeable.PlacementScope) obj2);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L7);
                } else {
                    objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            popupLayout.setParentLayoutDirection(layoutDirection);
                            return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23841b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23841b((Placeable.PlacementScope) obj2);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L7);
                }
                MeasurePolicy measurePolicy3 = (MeasurePolicy) objMo14909L7;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a3);
                ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                function0M19969a = companion7.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy3, companion7.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion7.m19973e());
                function2M19970b = companion7.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e3, companion7.m19972d());
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function4 = function3;
                popupProperties4 = popupProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23842b(Composer composer2, int i15) {
                        AndroidPopup_androidKt.m23823a(popupPositionProvider, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m23842b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        function1 = function0;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                popupProperties2 = popupProperties;
                if (composerMo14944y.mo14935p(popupProperties2)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i5 |= i8;
            }
            i9 = i5;
            if ((i9 & 1171) == 1170) {
                if (i14 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i6 != 0) {
                    popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-830247068, i9, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:302)");
                }
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                str = (String) composerMo14944y.mo14900C(f30814a);
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionContextM14894d = ComposablesKt.m14894d(composerMo14944y, 0);
                stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i9 >> 9) & 14);
                uuid = (UUID) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final UUID invoke() {
                        return UUID.randomUUID();
                    }
                }, composerMo14944y, 3072, 6);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    str2 = str;
                    i10 = 32;
                    final PopupLayout popupLayout5 = new PopupLayout(function3, popupProperties3, str, view, density, popupPositionProvider, uuid, null, 128, null);
                    popupLayout5.m23888q(compositionContextM14894d, ComposableLambdaKt.m16514c(1302892335, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23844b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1302892335, i15, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:321)");
                            }
                            Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23845b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21863P(semanticsPropertyReceiver);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23845b((SemanticsPropertyReceiver) obj2);
                                    return Unit.f175455a;
                                }
                            }, 1, null);
                            boolean zMo14911N13 = composer2.mo14911N(popupLayout5);
                            final PopupLayout popupLayout6 = popupLayout5;
                            Object objMo14909L8 = composer2.mo14909L();
                            if (zMo14911N13 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
                                objMo14909L8 = new Function1<IntSize, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m23846b(long j3) {
                                        popupLayout6.m168286setPopupContentSizefhxjrPA(IntSize.m23632b(j3));
                                        popupLayout6.m23893x();
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m23846b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L8);
                            }
                            Modifier modifierM17106a = AlphaKt.m17106a(OnRemeasuredModifierKt.m19773a(modifierM21748d, (Function1) objMo14909L8), popupLayout5.getCanCalculatePosition() ? 1.0f : 0.0f);
                            final State state = stateM15832o;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(606497925, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m23847b(Composer composer3, int i16) {
                                    if ((i16 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(606497925, i16, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:332)");
                                    }
                                    AndroidPopup_androidKt.m23824b(state).invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m23847b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            AndroidPopup_androidKt$SimpleStack$1 androidPopup_androidKt$SimpleStack$1 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1
                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: a */
                                public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                    int i16;
                                    int i17;
                                    int size = list.size();
                                    if (size == 0) {
                                        return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m23849b(Placeable.PlacementScope placementScope) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                m23849b((Placeable.PlacementScope) obj2);
                                                return Unit.f175455a;
                                            }
                                        }, 4, null);
                                    }
                                    int i18 = 0;
                                    if (size == 1) {
                                        final Placeable placeableMo19637f0 = ((Measurable) list.get(0)).mo19637f0(j3);
                                        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.2
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m23850b(Placeable.PlacementScope placementScope) {
                                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                m23850b((Placeable.PlacementScope) obj2);
                                                return Unit.f175455a;
                                            }
                                        }, 4, null);
                                    }
                                    final List arrayList = new ArrayList(list.size());
                                    int size2 = list.size();
                                    for (int i19 = 0; i19 < size2; i19++) {
                                        arrayList.add(((Measurable) list.get(i19)).mo19637f0(j3));
                                    }
                                    int iP = CollectionsKt.m151044p(arrayList);
                                    if (iP >= 0) {
                                        int iMax = 0;
                                        int iMax2 = 0;
                                        while (true) {
                                            Placeable placeable = (Placeable) arrayList.get(i18);
                                            iMax = Math.max(iMax, placeable.getWidth());
                                            iMax2 = Math.max(iMax2, placeable.getHeight());
                                            if (i18 == iP) {
                                                break;
                                            }
                                            i18++;
                                        }
                                        i16 = iMax;
                                        i17 = iMax2;
                                    } else {
                                        i16 = 0;
                                        i17 = 0;
                                    }
                                    return AbstractC1627e.m19872b(measureScope, i16, i17, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m23851b(Placeable.PlacementScope placementScope) {
                                            int iP2 = CollectionsKt.m151044p(arrayList);
                                            if (iP2 < 0) {
                                                return;
                                            }
                                            int i20 = 0;
                                            while (true) {
                                                Placeable.PlacementScope.m19800m(placementScope, (Placeable) arrayList.get(i20), 0, 0, 0.0f, 4, null);
                                                if (i20 == iP2) {
                                                    return;
                                                } else {
                                                    i20++;
                                                }
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m23851b((Placeable.PlacementScope) obj2);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: b */
                                public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i16);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: c */
                                public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i16);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: d */
                                public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i16);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: g */
                                public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i16);
                                }
                            };
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d4 = composer2.mo14923d();
                            Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composer2, modifierM17106a);
                            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion8.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, androidPopup_androidKt$SimpleStack$1, companion8.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion8.m19973e());
                            Function2 function2M19970b2 = companion8.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e4, companion8.m19972d());
                            composableLambdaM16516e.invoke(composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m23844b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    composerMo14944y.mo14902E(popupLayout5);
                    obj = popupLayout5;
                } else {
                    str2 = str;
                    i10 = 32;
                    obj = objMo14909L;
                }
                popupLayout = (PopupLayout) obj;
                boolean zMo14911N13 = composerMo14944y.mo14911N(popupLayout);
                i11 = i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                if (i11 == i10) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z17 = zMo14911N13 | z2;
                i12 = i9 & 896;
                if (i12 == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z18 = z17 | z3;
                str3 = str2;
                zMo14935p = z18 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    final Function0 function15 = function3;
                    final PopupProperties popupProperties15 = popupProperties3;
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.m23889r();
                            popupLayout.m23890t(function15, popupProperties15, str3, layoutDirection);
                            final PopupLayout popupLayout6 = popupLayout;
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    popupLayout6.m20774e();
                                    popupLayout6.m23886m();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final Function0 function16 = function3;
                    final PopupProperties popupProperties16 = popupProperties3;
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.m23889r();
                            popupLayout.m23890t(function16, popupProperties16, str3, layoutDirection);
                            final PopupLayout popupLayout6 = popupLayout;
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    popupLayout6.m20774e();
                                    popupLayout6.m23886m();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15217b(popupLayout, (Function1) objMo14909L2, composerMo14944y, 0);
                boolean zMo14911N14 = composerMo14944y.mo14911N(popupLayout);
                if (i11 == i10) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z19 = z4 | zMo14911N14;
                if (i12 == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14935p2 = z19 | z5 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    final Function0 function17 = function3;
                    final PopupProperties popupProperties17 = popupProperties3;
                    objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168284invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168284invoke() {
                            popupLayout.m23890t(function17, popupProperties17, str3, layoutDirection);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    final Function0 function18 = function3;
                    final PopupProperties popupProperties18 = popupProperties3;
                    objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168284invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168284invoke() {
                            popupLayout.m23890t(function18, popupProperties18, str3, layoutDirection);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15222g((Function0) objMo14909L3, composerMo14944y, 0);
                boolean zMo14911N15 = composerMo14944y.mo14911N(popupLayout);
                i13 = i9 & 14;
                if (i13 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zMo14911N15 | z6;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.setPositionProvider(popupPositionProvider);
                            popupLayout.m23893x();
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.setPositionProvider(popupPositionProvider);
                            popupLayout.m23893x();
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                EffectsKt.m15217b(popupPositionProvider, (Function1) objMo14909L4, composerMo14944y, i13);
                zMo14911N = composerMo14944y.mo14911N(popupLayout);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                    composerMo14944y.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                EffectsKt.m15220e(popupLayout, (Function2) objMo14909L5, composerMo14944y, 0);
                Modifier.Companion companion8 = Modifier.INSTANCE;
                zMo14911N2 = composerMo14944y.mo14911N(popupLayout);
                objMo14909L6 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23840b(LayoutCoordinates layoutCoordinates) {
                            LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                            Intrinsics.m151741g(layoutCoordinatesMo19643B);
                            popupLayout.m23892v(layoutCoordinatesMo19643B);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m23840b((LayoutCoordinates) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                } else {
                    objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23840b(LayoutCoordinates layoutCoordinates) {
                            LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                            Intrinsics.m151741g(layoutCoordinatesMo19643B);
                            popupLayout.m23892v(layoutCoordinatesMo19643B);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m23840b((LayoutCoordinates) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                Modifier modifierM19765a4 = OnGloballyPositionedModifierKt.m19765a(companion8, (Function1) objMo14909L6);
                zMo14911N3 = composerMo14944y.mo14911N(popupLayout) | composerMo14944y.mo14935p(layoutDirection);
                objMo14909L7 = composerMo14944y.mo14909L();
                if (zMo14911N3) {
                    objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            popupLayout.setParentLayoutDirection(layoutDirection);
                            return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23841b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23841b((Placeable.PlacementScope) obj2);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L7);
                } else {
                    objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            popupLayout.setParentLayoutDirection(layoutDirection);
                            return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23841b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23841b((Placeable.PlacementScope) obj2);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L7);
                }
                MeasurePolicy measurePolicy4 = (MeasurePolicy) objMo14909L7;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a4);
                ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                function0M19969a = companion9.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy4, companion9.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d4, companion9.m19973e());
                function2M19970b = companion9.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e4, companion9.m19972d());
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function4 = function3;
                popupProperties4 = popupProperties3;
            } else {
                if (i14 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i6 != 0) {
                    popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-830247068, i9, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:302)");
                }
                view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
                density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
                str = (String) composerMo14944y.mo14900C(f30814a);
                layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
                compositionContextM14894d = ComposablesKt.m14894d(composerMo14944y, 0);
                stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i9 >> 9) & 14);
                uuid = (UUID) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final UUID invoke() {
                        return UUID.randomUUID();
                    }
                }, composerMo14944y, 3072, 6);
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    str2 = str;
                    i10 = 32;
                    final PopupLayout popupLayout6 = new PopupLayout(function3, popupProperties3, str, view, density, popupPositionProvider, uuid, null, 128, null);
                    popupLayout6.m23888q(compositionContextM14894d, ComposableLambdaKt.m16514c(1302892335, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23844b(Composer composer2, int i15) {
                            if ((i15 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1302892335, i15, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:321)");
                            }
                            Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23845b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21863P(semanticsPropertyReceiver);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23845b((SemanticsPropertyReceiver) obj2);
                                    return Unit.f175455a;
                                }
                            }, 1, null);
                            boolean zMo14911N16 = composer2.mo14911N(popupLayout6);
                            final PopupLayout popupLayout7 = popupLayout6;
                            Object objMo14909L8 = composer2.mo14909L();
                            if (zMo14911N16 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
                                objMo14909L8 = new Function1<IntSize, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$2$1
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m23846b(long j3) {
                                        popupLayout7.m168286setPopupContentSizefhxjrPA(IntSize.m23632b(j3));
                                        popupLayout7.m23893x();
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m23846b(((IntSize) obj2).getPackedValue());
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L8);
                            }
                            Modifier modifierM17106a = AlphaKt.m17106a(OnRemeasuredModifierKt.m19773a(modifierM21748d, (Function1) objMo14909L8), popupLayout6.getCanCalculatePosition() ? 1.0f : 0.0f);
                            final State state = stateM15832o;
                            ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(606497925, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m23847b(Composer composer3, int i16) {
                                    if ((i16 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(606497925, i16, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:332)");
                                    }
                                    AndroidPopup_androidKt.m23824b(state).invoke(composer3, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                    m23847b((Composer) obj2, ((Number) obj3).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54);
                            AndroidPopup_androidKt$SimpleStack$1 androidPopup_androidKt$SimpleStack$1 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1
                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: a */
                                public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                    int i16;
                                    int i17;
                                    int size = list.size();
                                    if (size == 0) {
                                        return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.1
                                            /* JADX INFO: renamed from: b */
                                            public final void m23849b(Placeable.PlacementScope placementScope) {
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                m23849b((Placeable.PlacementScope) obj2);
                                                return Unit.f175455a;
                                            }
                                        }, 4, null);
                                    }
                                    int i18 = 0;
                                    if (size == 1) {
                                        final Placeable placeableMo19637f0 = ((Measurable) list.get(0)).mo19637f0(j3);
                                        return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.2
                                            {
                                                super(1);
                                            }

                                            /* JADX INFO: renamed from: b */
                                            public final void m23850b(Placeable.PlacementScope placementScope) {
                                                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                            }

                                            @Override // kotlin.jvm.functions.Function1
                                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                                m23850b((Placeable.PlacementScope) obj2);
                                                return Unit.f175455a;
                                            }
                                        }, 4, null);
                                    }
                                    final List arrayList = new ArrayList(list.size());
                                    int size2 = list.size();
                                    for (int i19 = 0; i19 < size2; i19++) {
                                        arrayList.add(((Measurable) list.get(i19)).mo19637f0(j3));
                                    }
                                    int iP = CollectionsKt.m151044p(arrayList);
                                    if (iP >= 0) {
                                        int iMax = 0;
                                        int iMax2 = 0;
                                        while (true) {
                                            Placeable placeable = (Placeable) arrayList.get(i18);
                                            iMax = Math.max(iMax, placeable.getWidth());
                                            iMax2 = Math.max(iMax2, placeable.getHeight());
                                            if (i18 == iP) {
                                                break;
                                            }
                                            i18++;
                                        }
                                        i16 = iMax;
                                        i17 = iMax2;
                                    } else {
                                        i16 = 0;
                                        i17 = 0;
                                    }
                                    return AbstractC1627e.m19872b(measureScope, i16, i17, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.3
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m23851b(Placeable.PlacementScope placementScope) {
                                            int iP2 = CollectionsKt.m151044p(arrayList);
                                            if (iP2 < 0) {
                                                return;
                                            }
                                            int i20 = 0;
                                            while (true) {
                                                Placeable.PlacementScope.m19800m(placementScope, (Placeable) arrayList.get(i20), 0, 0, 0.0f, 4, null);
                                                if (i20 == iP2) {
                                                    return;
                                                } else {
                                                    i20++;
                                                }
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m23851b((Placeable.PlacementScope) obj2);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: b */
                                public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i16);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: c */
                                public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i16);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: d */
                                public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i16);
                                }

                                @Override // androidx.compose.p005ui.layout.MeasurePolicy
                                /* JADX INFO: renamed from: g */
                                public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                    return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i16);
                                }
                            };
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d5 = composer2.mo14923d();
                            Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composer2, modifierM17106a);
                            ComposeUiNode.Companion companion10 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a2 = companion10.m19969a();
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer2.mo14928i();
                            if (composer2.getInserting()) {
                                composer2.mo14915R(function0M19969a2);
                            } else {
                                composer2.mo14924e();
                            }
                            Composer composerM15873a2 = Updater.m15873a(composer2);
                            Updater.m15877e(composerM15873a2, androidPopup_androidKt$SimpleStack$1, companion10.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d5, companion10.m19973e());
                            Function2 function2M19970b2 = companion10.m19970b();
                            if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e5, companion10.m19972d());
                            composableLambdaM16516e.invoke(composer2, 6);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                            m23844b((Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }));
                    composerMo14944y.mo14902E(popupLayout6);
                    obj = popupLayout6;
                } else {
                    str2 = str;
                    i10 = 32;
                    obj = objMo14909L;
                }
                popupLayout = (PopupLayout) obj;
                boolean zMo14911N16 = composerMo14944y.mo14911N(popupLayout);
                i11 = i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
                if (i11 == i10) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z110 = zMo14911N16 | z2;
                i12 = i9 & 896;
                if (i12 == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z111 = z110 | z3;
                str3 = str2;
                zMo14935p = z111 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
                objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    final Function0 function19 = function3;
                    final PopupProperties popupProperties19 = popupProperties3;
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.m23889r();
                            popupLayout.m23890t(function19, popupProperties19, str3, layoutDirection);
                            final PopupLayout popupLayout7 = popupLayout;
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    popupLayout7.m20774e();
                                    popupLayout7.m23886m();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    final Function0 function110 = function3;
                    final PopupProperties popupProperties110 = popupProperties3;
                    objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.m23889r();
                            popupLayout.m23890t(function110, popupProperties110, str3, layoutDirection);
                            final PopupLayout popupLayout7 = popupLayout;
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                    popupLayout7.m20774e();
                                    popupLayout7.m23886m();
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                EffectsKt.m15217b(popupLayout, (Function1) objMo14909L2, composerMo14944y, 0);
                boolean zMo14911N17 = composerMo14944y.mo14911N(popupLayout);
                if (i11 == i10) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z112 = z4 | zMo14911N17;
                if (i12 == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                zMo14935p2 = z112 | z5 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p2) {
                    final Function0 function111 = function3;
                    final PopupProperties popupProperties111 = popupProperties3;
                    objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168284invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168284invoke() {
                            popupLayout.m23890t(function111, popupProperties111, str3, layoutDirection);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    final Function0 function112 = function3;
                    final PopupProperties popupProperties112 = popupProperties3;
                    objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168284invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168284invoke() {
                            popupLayout.m23890t(function112, popupProperties112, str3, layoutDirection);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                EffectsKt.m15222g((Function0) objMo14909L3, composerMo14944y, 0);
                boolean zMo14911N18 = composerMo14944y.mo14911N(popupLayout);
                i13 = i9 & 14;
                if (i13 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zMo14911N18 | z6;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z7) {
                    objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.setPositionProvider(popupPositionProvider);
                            popupLayout.m23893x();
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                            popupLayout.setPositionProvider(popupPositionProvider);
                            popupLayout.m23893x();
                            return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                                @Override // androidx.compose.runtime.DisposableEffectResult
                                public void dispose() {
                                }
                            };
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                EffectsKt.m15217b(popupPositionProvider, (Function1) objMo14909L4, composerMo14944y, i13);
                zMo14911N = composerMo14944y.mo14911N(popupLayout);
                objMo14909L5 = composerMo14944y.mo14909L();
                if (zMo14911N) {
                    objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                    composerMo14944y.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                    composerMo14944y.mo14902E(objMo14909L5);
                }
                EffectsKt.m15220e(popupLayout, (Function2) objMo14909L5, composerMo14944y, 0);
                Modifier.Companion companion10 = Modifier.INSTANCE;
                zMo14911N2 = composerMo14944y.mo14911N(popupLayout);
                objMo14909L6 = composerMo14944y.mo14909L();
                if (zMo14911N2) {
                    objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23840b(LayoutCoordinates layoutCoordinates) {
                            LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                            Intrinsics.m151741g(layoutCoordinatesMo19643B);
                            popupLayout.m23892v(layoutCoordinatesMo19643B);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m23840b((LayoutCoordinates) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                } else {
                    objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23840b(LayoutCoordinates layoutCoordinates) {
                            LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                            Intrinsics.m151741g(layoutCoordinatesMo19643B);
                            popupLayout.m23892v(layoutCoordinatesMo19643B);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m23840b((LayoutCoordinates) obj2);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                Modifier modifierM19765a5 = OnGloballyPositionedModifierKt.m19765a(companion10, (Function1) objMo14909L6);
                zMo14911N3 = composerMo14944y.mo14911N(popupLayout) | composerMo14944y.mo14935p(layoutDirection);
                objMo14909L7 = composerMo14944y.mo14909L();
                if (zMo14911N3) {
                    objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            popupLayout.setParentLayoutDirection(layoutDirection);
                            return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23841b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23841b((Placeable.PlacementScope) obj2);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L7);
                } else {
                    objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: a */
                        public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                            popupLayout.setParentLayoutDirection(layoutDirection);
                            return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                                /* JADX INFO: renamed from: b */
                                public final void m23841b(Placeable.PlacementScope placementScope) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23841b((Placeable.PlacementScope) obj2);
                                    return Unit.f175455a;
                                }
                            }, 4, null);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: b */
                        public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: c */
                        public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: d */
                        public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                        }

                        @Override // androidx.compose.p005ui.layout.MeasurePolicy
                        /* JADX INFO: renamed from: g */
                        public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                            return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L7);
                }
                MeasurePolicy measurePolicy5 = (MeasurePolicy) objMo14909L7;
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a5);
                ComposeUiNode.Companion companion11 = ComposeUiNode.INSTANCE;
                function0M19969a = companion11.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a, measurePolicy5, companion11.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion11.m19973e());
                function2M19970b = companion11.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e5, companion11.m19972d());
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function4 = function3;
                popupProperties4 = popupProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23842b(Composer composer2, int i15) {
                        AndroidPopup_androidKt.m23823a(popupPositionProvider, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m23842b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        popupProperties2 = popupProperties;
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14911N(function2)) {
                i8 = C13781a.f101803n;
            } else {
                i8 = 1024;
            }
            i5 |= i8;
        }
        i9 = i5;
        if ((i9 & 1171) == 1170) {
            if (i14 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            if (i6 != 0) {
                popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
            } else {
                popupProperties3 = popupProperties2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-830247068, i9, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:302)");
            }
            view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            str = (String) composerMo14944y.mo14900C(f30814a);
            layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
            compositionContextM14894d = ComposablesKt.m14894d(composerMo14944y, 0);
            stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i9 >> 9) & 14);
            uuid = (UUID) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, composerMo14944y, 3072, 6);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                str2 = str;
                i10 = 32;
                final PopupLayout popupLayout7 = new PopupLayout(function3, popupProperties3, str, view, density, popupPositionProvider, uuid, null, 128, null);
                popupLayout7.m23888q(compositionContextM14894d, ComposableLambdaKt.m16514c(1302892335, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23844b(Composer composer2, int i15) {
                        if ((i15 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1302892335, i15, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:321)");
                        }
                        Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m23845b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21863P(semanticsPropertyReceiver);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m23845b((SemanticsPropertyReceiver) obj2);
                                return Unit.f175455a;
                            }
                        }, 1, null);
                        boolean zMo14911N19 = composer2.mo14911N(popupLayout7);
                        final PopupLayout popupLayout8 = popupLayout7;
                        Object objMo14909L8 = composer2.mo14909L();
                        if (zMo14911N19 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
                            objMo14909L8 = new Function1<IntSize, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m23846b(long j3) {
                                    popupLayout8.m168286setPopupContentSizefhxjrPA(IntSize.m23632b(j3));
                                    popupLayout8.m23893x();
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23846b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L8);
                        }
                        Modifier modifierM17106a = AlphaKt.m17106a(OnRemeasuredModifierKt.m19773a(modifierM21748d, (Function1) objMo14909L8), popupLayout7.getCanCalculatePosition() ? 1.0f : 0.0f);
                        final State state = stateM15832o;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(606497925, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23847b(Composer composer3, int i16) {
                                if ((i16 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(606497925, i16, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:332)");
                                }
                                AndroidPopup_androidKt.m23824b(state).invoke(composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m23847b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        AndroidPopup_androidKt$SimpleStack$1 androidPopup_androidKt$SimpleStack$1 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1
                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: a */
                            public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                int i16;
                                int i17;
                                int size = list.size();
                                if (size == 0) {
                                    return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m23849b(Placeable.PlacementScope placementScope) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m23849b((Placeable.PlacementScope) obj2);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }
                                int i18 = 0;
                                if (size == 1) {
                                    final Placeable placeableMo19637f0 = ((Measurable) list.get(0)).mo19637f0(j3);
                                    return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.2
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m23850b(Placeable.PlacementScope placementScope) {
                                            Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m23850b((Placeable.PlacementScope) obj2);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }
                                final List arrayList = new ArrayList(list.size());
                                int size2 = list.size();
                                for (int i19 = 0; i19 < size2; i19++) {
                                    arrayList.add(((Measurable) list.get(i19)).mo19637f0(j3));
                                }
                                int iP = CollectionsKt.m151044p(arrayList);
                                if (iP >= 0) {
                                    int iMax = 0;
                                    int iMax2 = 0;
                                    while (true) {
                                        Placeable placeable = (Placeable) arrayList.get(i18);
                                        iMax = Math.max(iMax, placeable.getWidth());
                                        iMax2 = Math.max(iMax2, placeable.getHeight());
                                        if (i18 == iP) {
                                            break;
                                        }
                                        i18++;
                                    }
                                    i16 = iMax;
                                    i17 = iMax2;
                                } else {
                                    i16 = 0;
                                    i17 = 0;
                                }
                                return AbstractC1627e.m19872b(measureScope, i16, i17, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m23851b(Placeable.PlacementScope placementScope) {
                                        int iP2 = CollectionsKt.m151044p(arrayList);
                                        if (iP2 < 0) {
                                            return;
                                        }
                                        int i20 = 0;
                                        while (true) {
                                            Placeable.PlacementScope.m19800m(placementScope, (Placeable) arrayList.get(i20), 0, 0, 0.0f, 4, null);
                                            if (i20 == iP2) {
                                                return;
                                            } else {
                                                i20++;
                                            }
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m23851b((Placeable.PlacementScope) obj2);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: b */
                            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i16);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: c */
                            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i16);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: d */
                            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i16);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: g */
                            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i16);
                            }
                        };
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d6 = composer2.mo14923d();
                        Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composer2, modifierM17106a);
                        ComposeUiNode.Companion companion12 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion12.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, androidPopup_androidKt$SimpleStack$1, companion12.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion12.m19973e());
                        Function2 function2M19970b2 = companion12.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e6, companion12.m19972d());
                        composableLambdaM16516e.invoke(composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m23844b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }));
                composerMo14944y.mo14902E(popupLayout7);
                obj = popupLayout7;
            } else {
                str2 = str;
                i10 = 32;
                obj = objMo14909L;
            }
            popupLayout = (PopupLayout) obj;
            boolean zMo14911N19 = composerMo14944y.mo14911N(popupLayout);
            i11 = i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            if (i11 == i10) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z113 = zMo14911N19 | z2;
            i12 = i9 & 896;
            if (i12 == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z114 = z113 | z3;
            str3 = str2;
            zMo14935p = z114 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                final Function0 function113 = function3;
                final PopupProperties popupProperties113 = popupProperties3;
                objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        popupLayout.m23889r();
                        popupLayout.m23890t(function113, popupProperties113, str3, layoutDirection);
                        final PopupLayout popupLayout8 = popupLayout;
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                popupLayout8.m20774e();
                                popupLayout8.m23886m();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                final Function0 function114 = function3;
                final PopupProperties popupProperties114 = popupProperties3;
                objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        popupLayout.m23889r();
                        popupLayout.m23890t(function114, popupProperties114, str3, layoutDirection);
                        final PopupLayout popupLayout8 = popupLayout;
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                popupLayout8.m20774e();
                                popupLayout8.m23886m();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            EffectsKt.m15217b(popupLayout, (Function1) objMo14909L2, composerMo14944y, 0);
            boolean zMo14911N110 = composerMo14944y.mo14911N(popupLayout);
            if (i11 == i10) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z115 = z4 | zMo14911N110;
            if (i12 == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            zMo14935p2 = z115 | z5 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                final Function0 function115 = function3;
                final PopupProperties popupProperties115 = popupProperties3;
                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168284invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168284invoke() {
                        popupLayout.m23890t(function115, popupProperties115, str3, layoutDirection);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                final Function0 function116 = function3;
                final PopupProperties popupProperties116 = popupProperties3;
                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168284invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168284invoke() {
                        popupLayout.m23890t(function116, popupProperties116, str3, layoutDirection);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            EffectsKt.m15222g((Function0) objMo14909L3, composerMo14944y, 0);
            boolean zMo14911N111 = composerMo14944y.mo14911N(popupLayout);
            i13 = i9 & 14;
            if (i13 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = zMo14911N111 | z6;
            objMo14909L4 = composerMo14944y.mo14909L();
            if (z7) {
                objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        popupLayout.setPositionProvider(popupPositionProvider);
                        popupLayout.m23893x();
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        popupLayout.setPositionProvider(popupPositionProvider);
                        popupLayout.m23893x();
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            EffectsKt.m15217b(popupPositionProvider, (Function1) objMo14909L4, composerMo14944y, i13);
            zMo14911N = composerMo14944y.mo14911N(popupLayout);
            objMo14909L5 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                composerMo14944y.mo14902E(objMo14909L5);
            } else {
                objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                composerMo14944y.mo14902E(objMo14909L5);
            }
            EffectsKt.m15220e(popupLayout, (Function2) objMo14909L5, composerMo14944y, 0);
            Modifier.Companion companion12 = Modifier.INSTANCE;
            zMo14911N2 = composerMo14944y.mo14911N(popupLayout);
            objMo14909L6 = composerMo14944y.mo14909L();
            if (zMo14911N2) {
                objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23840b(LayoutCoordinates layoutCoordinates) {
                        LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                        Intrinsics.m151741g(layoutCoordinatesMo19643B);
                        popupLayout.m23892v(layoutCoordinatesMo19643B);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m23840b((LayoutCoordinates) obj2);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            } else {
                objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23840b(LayoutCoordinates layoutCoordinates) {
                        LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                        Intrinsics.m151741g(layoutCoordinatesMo19643B);
                        popupLayout.m23892v(layoutCoordinatesMo19643B);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m23840b((LayoutCoordinates) obj2);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            }
            Modifier modifierM19765a6 = OnGloballyPositionedModifierKt.m19765a(companion12, (Function1) objMo14909L6);
            zMo14911N3 = composerMo14944y.mo14911N(popupLayout) | composerMo14944y.mo14935p(layoutDirection);
            objMo14909L7 = composerMo14944y.mo14909L();
            if (zMo14911N3) {
                objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        popupLayout.setParentLayoutDirection(layoutDirection);
                        return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m23841b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m23841b((Placeable.PlacementScope) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            } else {
                objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        popupLayout.setParentLayoutDirection(layoutDirection);
                        return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m23841b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m23841b((Placeable.PlacementScope) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            }
            MeasurePolicy measurePolicy6 = (MeasurePolicy) objMo14909L7;
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
            Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a6);
            ComposeUiNode.Companion companion13 = ComposeUiNode.INSTANCE;
            function0M19969a = companion13.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicy6, companion13.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d6, companion13.m19973e());
            function2M19970b = companion13.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e6, companion13.m19972d());
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function4 = function3;
            popupProperties4 = popupProperties3;
        } else {
            if (i14 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            if (i6 != 0) {
                popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
            } else {
                popupProperties3 = popupProperties2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-830247068, i9, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:302)");
            }
            view = (View) composerMo14944y.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
            density = (Density) composerMo14944y.mo14900C(CompositionLocalsKt.m21159e());
            str = (String) composerMo14944y.mo14900C(f30814a);
            layoutDirection = (LayoutDirection) composerMo14944y.mo14900C(CompositionLocalsKt.m21165k());
            compositionContextM14894d = ComposablesKt.m14894d(composerMo14944y, 0);
            stateM15832o = SnapshotStateKt.m15832o(function2, composerMo14944y, (i9 >> 9) & 14);
            uuid = (UUID) RememberSaveableKt.m16555e(new Object[0], null, null, new Function0<UUID>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupId$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final UUID invoke() {
                    return UUID.randomUUID();
                }
            }, composerMo14944y, 3072, 6);
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                str2 = str;
                i10 = 32;
                final PopupLayout popupLayout8 = new PopupLayout(function3, popupProperties3, str, view, density, popupPositionProvider, uuid, null, 128, null);
                popupLayout8.m23888q(compositionContextM14894d, ComposableLambdaKt.m16514c(1302892335, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23844b(Composer composer2, int i15) {
                        if ((i15 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1302892335, i15, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:321)");
                        }
                        Modifier modifierM21748d = SemanticsModifierKt.m21748d(Modifier.INSTANCE, false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m23845b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21863P(semanticsPropertyReceiver);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m23845b((SemanticsPropertyReceiver) obj2);
                                return Unit.f175455a;
                            }
                        }, 1, null);
                        boolean zMo14911N112 = composer2.mo14911N(popupLayout8);
                        final PopupLayout popupLayout9 = popupLayout8;
                        Object objMo14909L8 = composer2.mo14909L();
                        if (zMo14911N112 || objMo14909L8 == Composer.INSTANCE.m14946a()) {
                            objMo14909L8 = new Function1<IntSize, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1$2$1
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m23846b(long j3) {
                                    popupLayout9.m168286setPopupContentSizefhxjrPA(IntSize.m23632b(j3));
                                    popupLayout9.m23893x();
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    m23846b(((IntSize) obj2).getPackedValue());
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L8);
                        }
                        Modifier modifierM17106a = AlphaKt.m17106a(OnRemeasuredModifierKt.m19773a(modifierM21748d, (Function1) objMo14909L8), popupLayout8.getCanCalculatePosition() ? 1.0f : 0.0f);
                        final State state = stateM15832o;
                        ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(606497925, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$popupLayout$1$1$1.3
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23847b(Composer composer3, int i16) {
                                if ((i16 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(606497925, i16, -1, "androidx.compose.ui.window.Popup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AndroidPopup.android.kt:332)");
                                }
                                AndroidPopup_androidKt.m23824b(state).invoke(composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                                m23847b((Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54);
                        AndroidPopup_androidKt$SimpleStack$1 androidPopup_androidKt$SimpleStack$1 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1
                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: a */
                            public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                                int i16;
                                int i17;
                                int size = list.size();
                                if (size == 0) {
                                    return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.1
                                        /* JADX INFO: renamed from: b */
                                        public final void m23849b(Placeable.PlacementScope placementScope) {
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m23849b((Placeable.PlacementScope) obj2);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }
                                int i18 = 0;
                                if (size == 1) {
                                    final Placeable placeableMo19637f0 = ((Measurable) list.get(0)).mo19637f0(j3);
                                    return AbstractC1627e.m19872b(measureScope, placeableMo19637f0.getWidth(), placeableMo19637f0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.2
                                        {
                                            super(1);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m23850b(Placeable.PlacementScope placementScope) {
                                            Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, 0, 0, 0.0f, 4, null);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                            m23850b((Placeable.PlacementScope) obj2);
                                            return Unit.f175455a;
                                        }
                                    }, 4, null);
                                }
                                final List arrayList = new ArrayList(list.size());
                                int size2 = list.size();
                                for (int i19 = 0; i19 < size2; i19++) {
                                    arrayList.add(((Measurable) list.get(i19)).mo19637f0(j3));
                                }
                                int iP = CollectionsKt.m151044p(arrayList);
                                if (iP >= 0) {
                                    int iMax = 0;
                                    int iMax2 = 0;
                                    while (true) {
                                        Placeable placeable = (Placeable) arrayList.get(i18);
                                        iMax = Math.max(iMax, placeable.getWidth());
                                        iMax2 = Math.max(iMax2, placeable.getHeight());
                                        if (i18 == iP) {
                                            break;
                                        }
                                        i18++;
                                    }
                                    i16 = iMax;
                                    i17 = iMax2;
                                } else {
                                    i16 = 0;
                                    i17 = 0;
                                }
                                return AbstractC1627e.m19872b(measureScope, i16, i17, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$SimpleStack$1.3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m23851b(Placeable.PlacementScope placementScope) {
                                        int iP2 = CollectionsKt.m151044p(arrayList);
                                        if (iP2 < 0) {
                                            return;
                                        }
                                        int i20 = 0;
                                        while (true) {
                                            Placeable.PlacementScope.m19800m(placementScope, (Placeable) arrayList.get(i20), 0, 0, 0.0f, 4, null);
                                            if (i20 == iP2) {
                                                return;
                                            } else {
                                                i20++;
                                            }
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                        m23851b((Placeable.PlacementScope) obj2);
                                        return Unit.f175455a;
                                    }
                                }, 4, null);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: b */
                            public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i16);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: c */
                            public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i16);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: d */
                            public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i16);
                            }

                            @Override // androidx.compose.p005ui.layout.MeasurePolicy
                            /* JADX INFO: renamed from: g */
                            public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i16) {
                                return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i16);
                            }
                        };
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d7 = composer2.mo14923d();
                        Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composer2, modifierM17106a);
                        ComposeUiNode.Companion companion14 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a2 = companion14.m19969a();
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composer2.mo14928i();
                        if (composer2.getInserting()) {
                            composer2.mo14915R(function0M19969a2);
                        } else {
                            composer2.mo14924e();
                        }
                        Composer composerM15873a2 = Updater.m15873a(composer2);
                        Updater.m15877e(composerM15873a2, androidPopup_androidKt$SimpleStack$1, companion14.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d7, companion14.m19973e());
                        Function2 function2M19970b2 = companion14.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e7, companion14.m19972d());
                        composableLambdaM16516e.invoke(composer2, 6);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                        m23844b((Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }));
                composerMo14944y.mo14902E(popupLayout8);
                obj = popupLayout8;
            } else {
                str2 = str;
                i10 = 32;
                obj = objMo14909L;
            }
            popupLayout = (PopupLayout) obj;
            boolean zMo14911N112 = composerMo14944y.mo14911N(popupLayout);
            i11 = i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED;
            if (i11 == i10) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z116 = zMo14911N112 | z2;
            i12 = i9 & 896;
            if (i12 == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z117 = z116 | z3;
            str3 = str2;
            zMo14935p = z117 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
            objMo14909L2 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                final Function0 function117 = function3;
                final PopupProperties popupProperties117 = popupProperties3;
                objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        popupLayout.m23889r();
                        popupLayout.m23890t(function117, popupProperties117, str3, layoutDirection);
                        final PopupLayout popupLayout9 = popupLayout;
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                popupLayout9.m20774e();
                                popupLayout9.m23886m();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                final Function0 function118 = function3;
                final PopupProperties popupProperties118 = popupProperties3;
                objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        popupLayout.m23889r();
                        popupLayout.m23890t(function118, popupProperties118, str3, layoutDirection);
                        final PopupLayout popupLayout9 = popupLayout;
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                popupLayout9.m20774e();
                                popupLayout9.m23886m();
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            EffectsKt.m15217b(popupLayout, (Function1) objMo14909L2, composerMo14944y, 0);
            boolean zMo14911N113 = composerMo14944y.mo14911N(popupLayout);
            if (i11 == i10) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z118 = z4 | zMo14911N113;
            if (i12 == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            zMo14935p2 = z118 | z5 | composerMo14944y.mo14935p(str3) | composerMo14944y.mo14935p(layoutDirection);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p2) {
                final Function0 function119 = function3;
                final PopupProperties popupProperties119 = popupProperties3;
                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168284invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168284invoke() {
                        popupLayout.m23890t(function119, popupProperties119, str3, layoutDirection);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                final Function0 function1110 = function3;
                final PopupProperties popupProperties1110 = popupProperties3;
                objMo14909L3 = new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168284invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168284invoke() {
                        popupLayout.m23890t(function1110, popupProperties1110, str3, layoutDirection);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            EffectsKt.m15222g((Function0) objMo14909L3, composerMo14944y, 0);
            boolean zMo14911N114 = composerMo14944y.mo14911N(popupLayout);
            i13 = i9 & 14;
            if (i13 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = zMo14911N114 | z6;
            objMo14909L4 = composerMo14944y.mo14909L();
            if (z7) {
                objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        popupLayout.setPositionProvider(popupPositionProvider);
                        popupLayout.m23893x();
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        popupLayout.setPositionProvider(popupPositionProvider);
                        popupLayout.m23893x();
                        return new DisposableEffectResult() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$4$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            EffectsKt.m15217b(popupPositionProvider, (Function1) objMo14909L4, composerMo14944y, i13);
            zMo14911N = composerMo14944y.mo14911N(popupLayout);
            objMo14909L5 = composerMo14944y.mo14909L();
            if (zMo14911N) {
                objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                composerMo14944y.mo14902E(objMo14909L5);
            } else {
                objMo14909L5 = new AndroidPopup_androidKt$Popup$5$1(popupLayout, null);
                composerMo14944y.mo14902E(objMo14909L5);
            }
            EffectsKt.m15220e(popupLayout, (Function2) objMo14909L5, composerMo14944y, 0);
            Modifier.Companion companion14 = Modifier.INSTANCE;
            zMo14911N2 = composerMo14944y.mo14911N(popupLayout);
            objMo14909L6 = composerMo14944y.mo14909L();
            if (zMo14911N2) {
                objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23840b(LayoutCoordinates layoutCoordinates) {
                        LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                        Intrinsics.m151741g(layoutCoordinatesMo19643B);
                        popupLayout.m23892v(layoutCoordinatesMo19643B);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m23840b((LayoutCoordinates) obj2);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            } else {
                objMo14909L6 = new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$7$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23840b(LayoutCoordinates layoutCoordinates) {
                        LayoutCoordinates layoutCoordinatesMo19643B = layoutCoordinates.mo19643B();
                        Intrinsics.m151741g(layoutCoordinatesMo19643B);
                        popupLayout.m23892v(layoutCoordinatesMo19643B);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m23840b((LayoutCoordinates) obj2);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L6);
            }
            Modifier modifierM19765a7 = OnGloballyPositionedModifierKt.m19765a(companion14, (Function1) objMo14909L6);
            zMo14911N3 = composerMo14944y.mo14911N(popupLayout) | composerMo14944y.mo14935p(layoutDirection);
            objMo14909L7 = composerMo14944y.mo14909L();
            if (zMo14911N3) {
                objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        popupLayout.setParentLayoutDirection(layoutDirection);
                        return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m23841b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m23841b((Placeable.PlacementScope) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            } else {
                objMo14909L7 = new MeasurePolicy() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1
                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(MeasureScope measureScope, List list, long j3) {
                        popupLayout.setParentLayoutDirection(layoutDirection);
                        return AbstractC1627e.m19872b(measureScope, 0, 0, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8$1.1
                            /* JADX INFO: renamed from: b */
                            public final void m23841b(Placeable.PlacementScope placementScope) {
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m23841b((Placeable.PlacementScope) obj2);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i15);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i15) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i15);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L7);
            }
            MeasurePolicy measurePolicy7 = (MeasurePolicy) objMo14909L7;
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
            Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM19765a7);
            ComposeUiNode.Companion companion15 = ComposeUiNode.INSTANCE;
            function0M19969a = companion15.m19969a();
            if (!(composerMo14944y.getApplier() instanceof Applier)) {
                ComposablesKt.m14893c();
            }
            composerMo14944y.mo14928i();
            if (composerMo14944y.getInserting()) {
                composerMo14944y.mo14915R(function0M19969a);
            } else {
                composerMo14944y.mo14924e();
            }
            composerM15873a = Updater.m15873a(composerMo14944y);
            Updater.m15877e(composerM15873a, measurePolicy7, companion15.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion15.m19973e());
            function2M19970b = companion15.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e7, companion15.m19972d());
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function4 = function3;
            popupProperties4 = popupProperties3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m23842b(Composer composer2, int i15) {
                    AndroidPopup_androidKt.m23823a(popupPositionProvider, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m23842b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Function2 m23824b(State state) {
        return (Function2) state.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0106  */
    /* JADX WARN: Code duplicated, block: B:93:0x0126  */
    /* JADX WARN: Code duplicated, block: B:97:0x0133  */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m23825c(Alignment alignment, long j3, Function0 function0, PopupProperties popupProperties, final Function2 function2, Composer composer, final int i3, final int i4) {
        Alignment alignment2;
        int i5;
        long jM23610a;
        int i6;
        Function0 function1;
        int i7;
        int i8;
        PopupProperties popupProperties2;
        int i9;
        int i10;
        Alignment alignmentM16923o;
        DefaultConstructorMarker defaultConstructorMarker;
        Function0 function3;
        PopupProperties popupProperties3;
        boolean z2;
        boolean z3;
        Object objMo14909L;
        final Function0 function4;
        final PopupProperties popupProperties4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(295309329);
        int i11 = i4 & 1;
        if (i11 != 0) {
            i5 = i3 | 6;
            alignment2 = alignment;
        } else if ((i3 & 6) == 0) {
            alignment2 = alignment;
            i5 = (composerMo14944y.mo14935p(alignment2) ? 4 : 2) | i3;
        } else {
            alignment2 = alignment;
            i5 = i3;
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                jM23610a = j3;
                i5 |= composerMo14944y.mo14941v(jM23610a) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    function1 = function0;
                    if (composerMo14944y.mo14911N(function1)) {
                        i7 = 256;
                    } else {
                        i7 = 128;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 8;
                if (i8 != 0) {
                    if ((i3 & 3072) == 0) {
                        popupProperties2 = popupProperties;
                        if (composerMo14944y.mo14935p(popupProperties2)) {
                            i9 = C13781a.f101803n;
                        } else {
                            i9 = 1024;
                        }
                        i5 |= i9;
                    }
                    if ((i4 & 16) != 0) {
                        if ((i3 & 24576) == 0) {
                            if (composerMo14944y.mo14911N(function2)) {
                                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                            } else {
                                i10 = Segment.SIZE;
                            }
                            i5 |= i10;
                        }
                        if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                            if (i11 != 0) {
                                alignmentM16923o = Alignment.INSTANCE.m16923o();
                            } else {
                                alignmentM16923o = alignment2;
                            }
                            if (i12 != 0) {
                                jM23610a = IntOffsetKt.m23610a(0, 0);
                            }
                            defaultConstructorMarker = null;
                            if (i6 != 0) {
                                function3 = null;
                            } else {
                                function3 = function1;
                            }
                            if (i8 != 0) {
                                popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                            } else {
                                popupProperties3 = popupProperties2;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                            }
                            if ((i5 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                            objMo14909L = composerMo14944y.mo14909L();
                            if (z3 || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                                composerMo14944y.mo14902E(objMo14909L);
                            }
                            long j4 = jM23610a;
                            m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            jM23610a = j4;
                            function4 = function3;
                            popupProperties4 = popupProperties3;
                        } else {
                            composerMo14944y.mo14930k();
                            alignmentM16923o = alignment2;
                            function4 = function1;
                            popupProperties4 = popupProperties2;
                        }
                        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Alignment alignment3 = alignmentM16923o;
                            final long j5 = jM23610a;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m23836b(Composer composer2, int i13) {
                                    AndroidPopup_androidKt.m23825c(alignment3, j5, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m23836b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i5 |= 24576;
                    if ((i5 & 9363) == 9362) {
                        if (i11 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        } else {
                            alignmentM16923o = alignment2;
                        }
                        if (i12 != 0) {
                            jM23610a = IntOffsetKt.m23610a(0, 0);
                        }
                        defaultConstructorMarker = null;
                        if (i6 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        long j6 = jM23610a;
                        m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        jM23610a = j6;
                        function4 = function3;
                        popupProperties4 = popupProperties3;
                    } else {
                        if (i11 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        } else {
                            alignmentM16923o = alignment2;
                        }
                        if (i12 != 0) {
                            jM23610a = IntOffsetKt.m23610a(0, 0);
                        }
                        defaultConstructorMarker = null;
                        if (i6 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        long j7 = jM23610a;
                        m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        jM23610a = j7;
                        function4 = function3;
                        popupProperties4 = popupProperties3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Alignment alignment4 = alignmentM16923o;
                        final long j8 = jM23610a;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23836b(Composer composer2, int i13) {
                                AndroidPopup_androidKt.m23825c(alignment4, j8, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23836b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 3072;
                popupProperties2 = popupProperties;
                if ((i4 & 16) != 0) {
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 9363) == 9362) {
                        if (i11 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        } else {
                            alignmentM16923o = alignment2;
                        }
                        if (i12 != 0) {
                            jM23610a = IntOffsetKt.m23610a(0, 0);
                        }
                        defaultConstructorMarker = null;
                        if (i6 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        long j9 = jM23610a;
                        m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        jM23610a = j9;
                        function4 = function3;
                        popupProperties4 = popupProperties3;
                    } else {
                        if (i11 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        } else {
                            alignmentM16923o = alignment2;
                        }
                        if (i12 != 0) {
                            jM23610a = IntOffsetKt.m23610a(0, 0);
                        }
                        defaultConstructorMarker = null;
                        if (i6 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        long j10 = jM23610a;
                        m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        jM23610a = j10;
                        function4 = function3;
                        popupProperties4 = popupProperties3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Alignment alignment5 = alignmentM16923o;
                        final long j11 = jM23610a;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23836b(Composer composer2, int i13) {
                                AndroidPopup_androidKt.m23825c(alignment5, j11, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23836b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                if ((i5 & 9363) == 9362) {
                    if (i11 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    } else {
                        alignmentM16923o = alignment2;
                    }
                    if (i12 != 0) {
                        jM23610a = IntOffsetKt.m23610a(0, 0);
                    }
                    defaultConstructorMarker = null;
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    long j12 = jM23610a;
                    m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM23610a = j12;
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                } else {
                    if (i11 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    } else {
                        alignmentM16923o = alignment2;
                    }
                    if (i12 != 0) {
                        jM23610a = IntOffsetKt.m23610a(0, 0);
                    }
                    defaultConstructorMarker = null;
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    long j13 = jM23610a;
                    m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM23610a = j13;
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Alignment alignment6 = alignmentM16923o;
                    final long j14 = jM23610a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23836b(Composer composer2, int i13) {
                            AndroidPopup_androidKt.m23825c(alignment6, j14, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23836b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            function1 = function0;
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerMo14944y.mo14935p(popupProperties2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i4 & 16) != 0) {
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 9363) == 9362) {
                        if (i11 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        } else {
                            alignmentM16923o = alignment2;
                        }
                        if (i12 != 0) {
                            jM23610a = IntOffsetKt.m23610a(0, 0);
                        }
                        defaultConstructorMarker = null;
                        if (i6 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        long j15 = jM23610a;
                        m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        jM23610a = j15;
                        function4 = function3;
                        popupProperties4 = popupProperties3;
                    } else {
                        if (i11 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        } else {
                            alignmentM16923o = alignment2;
                        }
                        if (i12 != 0) {
                            jM23610a = IntOffsetKt.m23610a(0, 0);
                        }
                        defaultConstructorMarker = null;
                        if (i6 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        long j16 = jM23610a;
                        m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        jM23610a = j16;
                        function4 = function3;
                        popupProperties4 = popupProperties3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Alignment alignment7 = alignmentM16923o;
                        final long j17 = jM23610a;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23836b(Composer composer2, int i13) {
                                AndroidPopup_androidKt.m23825c(alignment7, j17, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23836b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                if ((i5 & 9363) == 9362) {
                    if (i11 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    } else {
                        alignmentM16923o = alignment2;
                    }
                    if (i12 != 0) {
                        jM23610a = IntOffsetKt.m23610a(0, 0);
                    }
                    defaultConstructorMarker = null;
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    long j18 = jM23610a;
                    m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM23610a = j18;
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                } else {
                    if (i11 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    } else {
                        alignmentM16923o = alignment2;
                    }
                    if (i12 != 0) {
                        jM23610a = IntOffsetKt.m23610a(0, 0);
                    }
                    defaultConstructorMarker = null;
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    long j19 = jM23610a;
                    m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM23610a = j19;
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Alignment alignment8 = alignmentM16923o;
                    final long j110 = jM23610a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23836b(Composer composer2, int i13) {
                            AndroidPopup_androidKt.m23825c(alignment8, j110, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23836b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            popupProperties2 = popupProperties;
            if ((i4 & 16) != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                if ((i5 & 9363) == 9362) {
                    if (i11 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    } else {
                        alignmentM16923o = alignment2;
                    }
                    if (i12 != 0) {
                        jM23610a = IntOffsetKt.m23610a(0, 0);
                    }
                    defaultConstructorMarker = null;
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    long j111 = jM23610a;
                    m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM23610a = j111;
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                } else {
                    if (i11 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    } else {
                        alignmentM16923o = alignment2;
                    }
                    if (i12 != 0) {
                        jM23610a = IntOffsetKt.m23610a(0, 0);
                    }
                    defaultConstructorMarker = null;
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    long j112 = jM23610a;
                    m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM23610a = j112;
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Alignment alignment9 = alignmentM16923o;
                    final long j113 = jM23610a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23836b(Composer composer2, int i13) {
                            AndroidPopup_androidKt.m23825c(alignment9, j113, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23836b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            if ((i5 & 9363) == 9362) {
                if (i11 != 0) {
                    alignmentM16923o = Alignment.INSTANCE.m16923o();
                } else {
                    alignmentM16923o = alignment2;
                }
                if (i12 != 0) {
                    jM23610a = IntOffsetKt.m23610a(0, 0);
                }
                defaultConstructorMarker = null;
                if (i6 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i8 != 0) {
                    popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                long j114 = jM23610a;
                m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM23610a = j114;
                function4 = function3;
                popupProperties4 = popupProperties3;
            } else {
                if (i11 != 0) {
                    alignmentM16923o = Alignment.INSTANCE.m16923o();
                } else {
                    alignmentM16923o = alignment2;
                }
                if (i12 != 0) {
                    jM23610a = IntOffsetKt.m23610a(0, 0);
                }
                defaultConstructorMarker = null;
                if (i6 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i8 != 0) {
                    popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                long j115 = jM23610a;
                m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM23610a = j115;
                function4 = function3;
                popupProperties4 = popupProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Alignment alignment10 = alignmentM16923o;
                final long j116 = jM23610a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23836b(Composer composer2, int i13) {
                        AndroidPopup_androidKt.m23825c(alignment10, j116, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23836b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        jM23610a = j3;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                function1 = function0;
                if (composerMo14944y.mo14911N(function1)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i5 |= i7;
            }
            i8 = i4 & 8;
            if (i8 != 0) {
                if ((i3 & 3072) == 0) {
                    popupProperties2 = popupProperties;
                    if (composerMo14944y.mo14935p(popupProperties2)) {
                        i9 = C13781a.f101803n;
                    } else {
                        i9 = 1024;
                    }
                    i5 |= i9;
                }
                if ((i4 & 16) != 0) {
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14911N(function2)) {
                            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i10 = Segment.SIZE;
                        }
                        i5 |= i10;
                    }
                    if ((i5 & 9363) == 9362) {
                        if (i11 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        } else {
                            alignmentM16923o = alignment2;
                        }
                        if (i12 != 0) {
                            jM23610a = IntOffsetKt.m23610a(0, 0);
                        }
                        defaultConstructorMarker = null;
                        if (i6 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        long j117 = jM23610a;
                        m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        jM23610a = j117;
                        function4 = function3;
                        popupProperties4 = popupProperties3;
                    } else {
                        if (i11 != 0) {
                            alignmentM16923o = Alignment.INSTANCE.m16923o();
                        } else {
                            alignmentM16923o = alignment2;
                        }
                        if (i12 != 0) {
                            jM23610a = IntOffsetKt.m23610a(0, 0);
                        }
                        defaultConstructorMarker = null;
                        if (i6 != 0) {
                            function3 = null;
                        } else {
                            function3 = function1;
                        }
                        if (i8 != 0) {
                            popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                        } else {
                            popupProperties3 = popupProperties2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                        }
                        if ((i5 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                        objMo14909L = composerMo14944y.mo14909L();
                        if (z3) {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        } else {
                            objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                            composerMo14944y.mo14902E(objMo14909L);
                        }
                        long j118 = jM23610a;
                        m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        jM23610a = j118;
                        function4 = function3;
                        popupProperties4 = popupProperties3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Alignment alignment11 = alignmentM16923o;
                        final long j119 = jM23610a;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m23836b(Composer composer2, int i13) {
                                AndroidPopup_androidKt.m23825c(alignment11, j119, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m23836b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i5 |= 24576;
                if ((i5 & 9363) == 9362) {
                    if (i11 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    } else {
                        alignmentM16923o = alignment2;
                    }
                    if (i12 != 0) {
                        jM23610a = IntOffsetKt.m23610a(0, 0);
                    }
                    defaultConstructorMarker = null;
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    long j1110 = jM23610a;
                    m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM23610a = j1110;
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                } else {
                    if (i11 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    } else {
                        alignmentM16923o = alignment2;
                    }
                    if (i12 != 0) {
                        jM23610a = IntOffsetKt.m23610a(0, 0);
                    }
                    defaultConstructorMarker = null;
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    long j1111 = jM23610a;
                    m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM23610a = j1111;
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Alignment alignment12 = alignmentM16923o;
                    final long j1112 = jM23610a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23836b(Composer composer2, int i13) {
                            AndroidPopup_androidKt.m23825c(alignment12, j1112, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23836b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 3072;
            popupProperties2 = popupProperties;
            if ((i4 & 16) != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                if ((i5 & 9363) == 9362) {
                    if (i11 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    } else {
                        alignmentM16923o = alignment2;
                    }
                    if (i12 != 0) {
                        jM23610a = IntOffsetKt.m23610a(0, 0);
                    }
                    defaultConstructorMarker = null;
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    long j1113 = jM23610a;
                    m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM23610a = j1113;
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                } else {
                    if (i11 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    } else {
                        alignmentM16923o = alignment2;
                    }
                    if (i12 != 0) {
                        jM23610a = IntOffsetKt.m23610a(0, 0);
                    }
                    defaultConstructorMarker = null;
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    long j1114 = jM23610a;
                    m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM23610a = j1114;
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Alignment alignment13 = alignmentM16923o;
                    final long j1115 = jM23610a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23836b(Composer composer2, int i13) {
                            AndroidPopup_androidKt.m23825c(alignment13, j1115, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23836b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            if ((i5 & 9363) == 9362) {
                if (i11 != 0) {
                    alignmentM16923o = Alignment.INSTANCE.m16923o();
                } else {
                    alignmentM16923o = alignment2;
                }
                if (i12 != 0) {
                    jM23610a = IntOffsetKt.m23610a(0, 0);
                }
                defaultConstructorMarker = null;
                if (i6 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i8 != 0) {
                    popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                long j1116 = jM23610a;
                m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM23610a = j1116;
                function4 = function3;
                popupProperties4 = popupProperties3;
            } else {
                if (i11 != 0) {
                    alignmentM16923o = Alignment.INSTANCE.m16923o();
                } else {
                    alignmentM16923o = alignment2;
                }
                if (i12 != 0) {
                    jM23610a = IntOffsetKt.m23610a(0, 0);
                }
                defaultConstructorMarker = null;
                if (i6 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i8 != 0) {
                    popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                long j1117 = jM23610a;
                m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM23610a = j1117;
                function4 = function3;
                popupProperties4 = popupProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Alignment alignment14 = alignmentM16923o;
                final long j1118 = jM23610a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23836b(Composer composer2, int i13) {
                        AndroidPopup_androidKt.m23825c(alignment14, j1118, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23836b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        function1 = function0;
        i8 = i4 & 8;
        if (i8 != 0) {
            if ((i3 & 3072) == 0) {
                popupProperties2 = popupProperties;
                if (composerMo14944y.mo14935p(popupProperties2)) {
                    i9 = C13781a.f101803n;
                } else {
                    i9 = 1024;
                }
                i5 |= i9;
            }
            if ((i4 & 16) != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14911N(function2)) {
                        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i10 = Segment.SIZE;
                    }
                    i5 |= i10;
                }
                if ((i5 & 9363) == 9362) {
                    if (i11 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    } else {
                        alignmentM16923o = alignment2;
                    }
                    if (i12 != 0) {
                        jM23610a = IntOffsetKt.m23610a(0, 0);
                    }
                    defaultConstructorMarker = null;
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    long j1119 = jM23610a;
                    m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM23610a = j1119;
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                } else {
                    if (i11 != 0) {
                        alignmentM16923o = Alignment.INSTANCE.m16923o();
                    } else {
                        alignmentM16923o = alignment2;
                    }
                    if (i12 != 0) {
                        jM23610a = IntOffsetKt.m23610a(0, 0);
                    }
                    defaultConstructorMarker = null;
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i8 != 0) {
                        popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                    } else {
                        popupProperties3 = popupProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                    }
                    if ((i5 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z3) {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    } else {
                        objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    long j11110 = jM23610a;
                    m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    jM23610a = j11110;
                    function4 = function3;
                    popupProperties4 = popupProperties3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Alignment alignment15 = alignmentM16923o;
                    final long j11111 = jM23610a;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m23836b(Composer composer2, int i13) {
                            AndroidPopup_androidKt.m23825c(alignment15, j11111, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m23836b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            if ((i5 & 9363) == 9362) {
                if (i11 != 0) {
                    alignmentM16923o = Alignment.INSTANCE.m16923o();
                } else {
                    alignmentM16923o = alignment2;
                }
                if (i12 != 0) {
                    jM23610a = IntOffsetKt.m23610a(0, 0);
                }
                defaultConstructorMarker = null;
                if (i6 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i8 != 0) {
                    popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                long j11112 = jM23610a;
                m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM23610a = j11112;
                function4 = function3;
                popupProperties4 = popupProperties3;
            } else {
                if (i11 != 0) {
                    alignmentM16923o = Alignment.INSTANCE.m16923o();
                } else {
                    alignmentM16923o = alignment2;
                }
                if (i12 != 0) {
                    jM23610a = IntOffsetKt.m23610a(0, 0);
                }
                defaultConstructorMarker = null;
                if (i6 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i8 != 0) {
                    popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                long j11113 = jM23610a;
                m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM23610a = j11113;
                function4 = function3;
                popupProperties4 = popupProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Alignment alignment16 = alignmentM16923o;
                final long j11114 = jM23610a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23836b(Composer composer2, int i13) {
                        AndroidPopup_androidKt.m23825c(alignment16, j11114, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23836b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        popupProperties2 = popupProperties;
        if ((i4 & 16) != 0) {
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function2)) {
                    i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i10 = Segment.SIZE;
                }
                i5 |= i10;
            }
            if ((i5 & 9363) == 9362) {
                if (i11 != 0) {
                    alignmentM16923o = Alignment.INSTANCE.m16923o();
                } else {
                    alignmentM16923o = alignment2;
                }
                if (i12 != 0) {
                    jM23610a = IntOffsetKt.m23610a(0, 0);
                }
                defaultConstructorMarker = null;
                if (i6 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i8 != 0) {
                    popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                long j11115 = jM23610a;
                m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM23610a = j11115;
                function4 = function3;
                popupProperties4 = popupProperties3;
            } else {
                if (i11 != 0) {
                    alignmentM16923o = Alignment.INSTANCE.m16923o();
                } else {
                    alignmentM16923o = alignment2;
                }
                if (i12 != 0) {
                    jM23610a = IntOffsetKt.m23610a(0, 0);
                }
                defaultConstructorMarker = null;
                if (i6 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i8 != 0) {
                    popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
                } else {
                    popupProperties3 = popupProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
                }
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
                objMo14909L = composerMo14944y.mo14909L();
                if (z3) {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                    composerMo14944y.mo14902E(objMo14909L);
                }
                long j11116 = jM23610a;
                m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                jM23610a = j11116;
                function4 = function3;
                popupProperties4 = popupProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Alignment alignment17 = alignmentM16923o;
                final long j11117 = jM23610a;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m23836b(Composer composer2, int i13) {
                        AndroidPopup_androidKt.m23825c(alignment17, j11117, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m23836b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        if ((i5 & 9363) == 9362) {
            if (i11 != 0) {
                alignmentM16923o = Alignment.INSTANCE.m16923o();
            } else {
                alignmentM16923o = alignment2;
            }
            if (i12 != 0) {
                jM23610a = IntOffsetKt.m23610a(0, 0);
            }
            defaultConstructorMarker = null;
            if (i6 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            if (i8 != 0) {
                popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
            } else {
                popupProperties3 = popupProperties2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
            }
            if ((i5 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
            objMo14909L = composerMo14944y.mo14909L();
            if (z3) {
                objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                composerMo14944y.mo14902E(objMo14909L);
            }
            long j11118 = jM23610a;
            m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM23610a = j11118;
            function4 = function3;
            popupProperties4 = popupProperties3;
        } else {
            if (i11 != 0) {
                alignmentM16923o = Alignment.INSTANCE.m16923o();
            } else {
                alignmentM16923o = alignment2;
            }
            if (i12 != 0) {
                jM23610a = IntOffsetKt.m23610a(0, 0);
            }
            defaultConstructorMarker = null;
            if (i6 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            if (i8 != 0) {
                popupProperties3 = new PopupProperties(false, false, false, false, 15, (DefaultConstructorMarker) null);
            } else {
                popupProperties3 = popupProperties2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(295309329, i5, -1, "androidx.compose.ui.window.Popup (AndroidPopup.android.kt:268)");
            }
            if ((i5 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | ((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
            objMo14909L = composerMo14944y.mo14909L();
            if (z3) {
                objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new AlignmentOffsetPositionProvider(alignmentM16923o, jM23610a, defaultConstructorMarker);
                composerMo14944y.mo14902E(objMo14909L);
            }
            long j11119 = jM23610a;
            m23823a((AlignmentOffsetPositionProvider) objMo14909L, function3, popupProperties3, function2, composerMo14944y, (i5 >> 3) & 8176, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            jM23610a = j11119;
            function4 = function3;
            popupProperties4 = popupProperties3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Alignment alignment18 = alignmentM16923o;
            final long j111110 = jM23610a;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m23836b(Composer composer2, int i13) {
                    AndroidPopup_androidKt.m23825c(alignment18, j111110, function4, popupProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m23836b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m23826d(final String str, final Function2 function2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(-498879600);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14935p(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-498879600, i4, -1, "androidx.compose.ui.window.PopupTestTag (AndroidPopup.android.kt:428)");
            }
            CompositionLocalKt.m15169b(f30814a.m15383d(str), function2, composerMo14944y, (i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ProvidedValue.f24868i);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$PopupTestTag$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m23848b(Composer composer2, int i5) {
                    AndroidPopup_androidKt.m23826d(str, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m23848b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final int m23831i(boolean z2, SecureFlagPolicy secureFlagPolicy, boolean z3) {
        int i3 = !z2 ? 262152 : 262144;
        if (secureFlagPolicy == SecureFlagPolicy.SecureOn) {
            i3 |= Segment.SIZE;
        }
        return !z3 ? i3 | 512 : i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final int m23832j(PopupProperties popupProperties, boolean z2) {
        if (popupProperties.getInheritSecurePolicy() && z2) {
            return popupProperties.getFlags() | Segment.SIZE;
        }
        return (!popupProperties.getInheritSecurePolicy() || z2) ? popupProperties.getFlags() : popupProperties.getFlags() & (-8193);
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m23833k(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & Segment.SIZE) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final IntRect m23834l(Rect rect) {
        return new IntRect(rect.left, rect.top, rect.right, rect.bottom);
    }
}
