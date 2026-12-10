package androidx.compose.foundation.contextmenu;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ShadowKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.window.AndroidPopup_androidKt;
import androidx.compose.p005ui.window.PopupPositionProvider;
import androidx.compose.p005ui.window.PopupProperties;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001aH\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aP\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a?\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\b\u0012¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001ak\u0010 \u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0006\u001a\u00020\u00052*\b\u0002\u0010\u001e\u001a$\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\u0002\b\u00122\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b \u0010!\u001a#\u0010%\u001a\u00020\r2\b\b\u0003\u0010#\u001a\u00020\"2\b\b\u0003\u0010$\u001a\u00020\"H\u0001¢\u0006\u0004\b%\u0010&\u001a2\u0010+\u001a\u00020\u001a*\u00020'2\b\b\u0001\u0010(\u001a\u00020\"2\b\b\u0001\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a)\u0010.\u001a\u0004\u0018\u00010-*\u00020'2\b\b\u0001\u0010(\u001a\u00020\"2\b\b\u0001\u0010)\u001a\u00020\"H\u0002¢\u0006\u0004\b.\u0010/\u001a \u00100\u001a\u00020\u001a*\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a \u00102\u001a\u00020\u001a*\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020\u001aH\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00101\"\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00104\" \u0010;\u001a\u00020\r8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b \u00106\u0012\u0004\b9\u0010:\u001a\u0004\b7\u00108\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006<"}, m150671d2 = {"Landroidx/compose/ui/window/PopupPositionProvider;", "popupPositionProvider", "Lkotlin/Function0;", "", "onDismiss", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/ContextMenuScope;", "Lkotlin/ExtensionFunctionType;", "contextMenuBuilderBlock", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/contextmenu/ContextMenuColors;", "colors", "c", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/contextmenu/ContextMenuColors;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "content", "a", "(Landroidx/compose/foundation/contextmenu/ContextMenuColors;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "", "label", "", "enabled", "Landroidx/compose/ui/graphics/Color;", "Lkotlin/ParameterName;", "name", "iconColor", "leadingIcon", "onClick", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/ContextMenuColors;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "", "backgroundStyleId", "foregroundStyleId", "e", "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/contextmenu/ContextMenuColors;", "Landroid/content/Context;", "resId", "attrId", "defaultColor", "h", "(Landroid/content/Context;IIJ)J", "Landroid/content/res/ColorStateList;", "i", "(Landroid/content/Context;II)Landroid/content/res/ColorStateList;", "g", "(Landroid/content/res/ColorStateList;J)J", "f", "Landroidx/compose/ui/window/PopupProperties;", "Landroidx/compose/ui/window/PopupProperties;", "DefaultPopupProperties", "Landroidx/compose/foundation/contextmenu/ContextMenuColors;", "getDefaultContextMenuColors", "()Landroidx/compose/foundation/contextmenu/ContextMenuColors;", "getDefaultContextMenuColors$annotations", "()V", "DefaultContextMenuColors", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ContextMenuUi_androidKt {

    /* JADX INFO: renamed from: a */
    private static final PopupProperties f6138a = new PopupProperties(true, false, false, false, 14, (DefaultConstructorMarker) null);

    /* JADX INFO: renamed from: b */
    private static final ContextMenuColors f6139b;

    static {
        Color.Companion companion = Color.INSTANCE;
        f6139b = new ContextMenuColors(companion.m17843g(), companion.m17837a(), companion.m17837a(), Color.m17826l(companion.m17837a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), Color.m17826l(companion.m17837a(), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:51:0x0107  */
    /* JADX WARN: Code duplicated, block: B:52:0x010b  */
    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0138  */
    /* JADX WARN: Code duplicated, block: B:60:0x0165  */
    /* JADX WARN: Code duplicated, block: B:63:0x016e  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m4355a(final ContextMenuColors contextMenuColors, Modifier modifier, final Function3 function3, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Modifier modifier3;
        int iM14891a;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-921259293);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(contextMenuColors) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i7 = i4 & 2;
        if (i7 == 0) {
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
                if (i7 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-921259293, i5, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:144)");
                }
                ContextMenuSpec contextMenuSpec = ContextMenuSpec.f6120a;
                Modifier modifierM4212f = ScrollKt.m4212f(PaddingKt.m5393k(IntrinsicKt.m5322b(BackgroundKt.m3852b(ShadowKt.m17183b(modifier3, contextMenuSpec.m4348h(), RoundedCornerShapeKt.m6878c(contextMenuSpec.m4343c()), false, 0L, 0L, 28, null), contextMenuColors.getBackgroundColor(), null, 2, null), IntrinsicSize.Max), 0.0f, contextMenuSpec.m4349i(), 1, null), ScrollKt.m4209c(0, composerMo14944y, 0, 1), false, null, false, 14, null);
                int i8 = (i5 << 3) & 7168;
                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composerMo14944y, 0);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM4212f);
                ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
                function0M19969a = companion.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5098a, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                function2M19970b = companion.m19970b();
                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                function3.invoke(ColumnScopeInstance.f7322a, composerMo14944y, Integer.valueOf(((i8 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
                composerMo14944y.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
            } else {
                composerMo14944y.mo14930k();
                modifier3 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier4 = modifier3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m4364b(Composer composer2, int i9) {
                        ContextMenuUi_androidKt.m4355a(contextMenuColors, modifier4, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m4364b((Composer) obj, ((Number) obj2).intValue());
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
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-921259293, i5, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:144)");
            }
            ContextMenuSpec contextMenuSpec2 = ContextMenuSpec.f6120a;
            Modifier modifierM4212f2 = ScrollKt.m4212f(PaddingKt.m5393k(IntrinsicKt.m5322b(BackgroundKt.m3852b(ShadowKt.m17183b(modifier3, contextMenuSpec2.m4348h(), RoundedCornerShapeKt.m6878c(contextMenuSpec2.m4343c()), false, 0L, 0L, 28, null), contextMenuColors.getBackgroundColor(), null, 2, null), IntrinsicSize.Max), 0.0f, contextMenuSpec2.m4349i(), 1, null), ScrollKt.m4209c(0, composerMo14944y, 0, 1), false, null, false, 14, null);
            int i9 = (i5 << 3) & 7168;
            MeasurePolicy measurePolicyM5098a2 = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composerMo14944y, 0);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM4212f2);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            function0M19969a = companion2.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a2, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d2, companion2.m19973e());
            function2M19970b = companion2.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e2, companion2.m19972d());
            function3.invoke(ColumnScopeInstance.f7322a, composerMo14944y, Integer.valueOf(((i9 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        } else {
            if (i7 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-921259293, i5, -1, "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:144)");
            }
            ContextMenuSpec contextMenuSpec3 = ContextMenuSpec.f6120a;
            Modifier modifierM4212f3 = ScrollKt.m4212f(PaddingKt.m5393k(IntrinsicKt.m5322b(BackgroundKt.m3852b(ShadowKt.m17183b(modifier3, contextMenuSpec3.m4348h(), RoundedCornerShapeKt.m6878c(contextMenuSpec3.m4343c()), false, 0L, 0L, 28, null), contextMenuColors.getBackgroundColor(), null, 2, null), IntrinsicSize.Max), 0.0f, contextMenuSpec3.m4349i(), 1, null), ScrollKt.m4209c(0, composerMo14944y, 0, 1), false, null, false, 14, null);
            int i10 = (i5 << 3) & 7168;
            MeasurePolicy measurePolicyM5098a3 = ColumnKt.m5098a(Arrangement.f7231a.m5027h(), Alignment.INSTANCE.m16919k(), composerMo14944y, 0);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
            Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM4212f3);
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
            Updater.m15877e(composerM15873a, measurePolicyM5098a3, companion3.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion3.m19973e());
            function2M19970b = companion3.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e3, companion3.m19972d());
            function3.invoke(ColumnScopeInstance.f7322a, composerMo14944y, Integer.valueOf(((i10 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuColumn$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m4364b(Composer composer2, int i11) {
                    ContextMenuUi_androidKt.m4355a(contextMenuColors, modifier5, function3, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m4364b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0196  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:112:0x0227  */
    /* JADX WARN: Code duplicated, block: B:115:0x0233  */
    /* JADX WARN: Code duplicated, block: B:116:0x0237  */
    /* JADX WARN: Code duplicated, block: B:119:0x0256  */
    /* JADX WARN: Code duplicated, block: B:121:0x0264  */
    /* JADX WARN: Code duplicated, block: B:124:0x027d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0282  */
    /* JADX WARN: Code duplicated, block: B:128:0x0299  */
    /* JADX WARN: Code duplicated, block: B:129:0x029e  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:136:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:87:0x0104  */
    /* JADX WARN: Code duplicated, block: B:88:0x0106  */
    /* JADX WARN: Code duplicated, block: B:91:0x010e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0116  */
    /* JADX WARN: Code duplicated, block: B:96:0x0186  */
    /* JADX WARN: Code duplicated, block: B:99:0x0192  */
    /* JADX INFO: renamed from: b */
    public static final void m4356b(final String str, final boolean z2, final ContextMenuColors contextMenuColors, Modifier modifier, Function3 function3, final Function0 function0, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        Function3 function4;
        int i7;
        int i8;
        int i9;
        Modifier modifier3;
        ContextMenuSpec contextMenuSpec;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objMo14909L;
        Function3 function5;
        int iM14891a;
        ComposeUiNode.Companion companion;
        Function0 function0M19969a;
        Composer composerM15873a;
        Function2 function2M19970b;
        int iM14891a2;
        Function0 function0M19969a2;
        Composer composerM15873a2;
        Function2 function2M19970b2;
        long disabledIconColor;
        long disabledTextColor;
        Composer composer2;
        final Function3 function6;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(791018367);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14938s(z2) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(contextMenuColors) ? 256 : 128;
        }
        int i10 = i4 & 8;
        if (i10 == 0) {
            if ((i3 & 3072) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? C13781a.f101803n : 1024;
            }
            i6 = i4 & 16;
            if (i6 != 0) {
                if ((i3 & 24576) == 0) {
                    function4 = function3;
                    if (composerMo14944y.mo14911N(function4)) {
                        i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i7 = Segment.SIZE;
                    }
                    i5 |= i7;
                }
                if ((i4 & 32) != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14911N(function0)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i5 |= i8;
                }
                i9 = i5;
                if ((74899 & i9) == 74898 || !composerMo14944y.mo14921b()) {
                    if (i10 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        function4 = null;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(791018367, i9, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                    }
                    contextMenuSpec = ContextMenuSpec.f6120a;
                    Alignment.Vertical verticalM4346f = contextMenuSpec.m4346f();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o = Arrangement.f7231a.m5034o(contextMenuSpec.m4344d());
                    if ((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((458752 & i9) == 131072) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z3 | z4;
                    objMo14909L = composerMo14944y.mo14909L();
                    if (z5 || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m168114invoke();
                                return Unit.f175455a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m168114invoke() {
                                if (z2) {
                                    function0.invoke();
                                }
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    function5 = function4;
                    Modifier modifierM5393k = PaddingKt.m5393k(SizeKt.m5477w(SizeKt.m5462h(ClickableKt.m3948d(modifier3, z2, str, null, (Function0) objMo14909L, 4, null), 0.0f, 1, null), contextMenuSpec.m4342b(), contextMenuSpec.m4347g(), contextMenuSpec.m4341a(), contextMenuSpec.m4347g()), contextMenuSpec.m4344d(), 0.0f, 2, null);
                    MeasurePolicy measurePolicyM5432b = RowKt.m5432b(horizontalOrVerticalM5034o, verticalM4346f, composerMo14944y, 54);
                    iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k);
                    companion = ComposeUiNode.INSTANCE;
                    function0M19969a = companion.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5432b, companion.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion.m19973e());
                    function2M19970b = companion.m19970b();
                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion.m19972d());
                    RowScopeInstance rowScopeInstance = RowScopeInstance.f7721a;
                    if (function5 == null) {
                        composerMo14944y.mo14936q(554568909);
                    } else {
                        composerMo14944y.mo14936q(554568910);
                        Modifier modifierM5472r = SizeKt.m5472r(Modifier.INSTANCE, contextMenuSpec.m4345e(), 0.0f, contextMenuSpec.m4345e(), contextMenuSpec.m4345e(), 2, null);
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                        iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composerMo14944y.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5472r);
                        function0M19969a2 = companion.m19969a();
                        if (!(composerMo14944y.getApplier() instanceof Applier)) {
                            ComposablesKt.m14893c();
                        }
                        composerMo14944y.mo14928i();
                        if (composerMo14944y.getInserting()) {
                            composerMo14944y.mo14915R(function0M19969a2);
                        } else {
                            composerMo14944y.mo14924e();
                        }
                        composerM15873a2 = Updater.m15873a(composerMo14944y);
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion.m19973e());
                        function2M19970b2 = companion.m19970b();
                        if (composerM15873a2.getInserting() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        if (z2) {
                            disabledIconColor = contextMenuColors.getIconColor();
                        } else {
                            disabledIconColor = contextMenuColors.getDisabledIconColor();
                        }
                        function5.invoke(Color.m17822h(disabledIconColor), composerMo14944y, 0);
                        composerMo14944y.mo14926g();
                    }
                    composerMo14944y.mo14933n();
                    if (z2) {
                        disabledTextColor = contextMenuColors.getTextColor();
                    } else {
                        disabledTextColor = contextMenuColors.getDisabledTextColor();
                    }
                    composer2 = composerMo14944y;
                    BasicTextKt.m6965f(str, rowScopeInstance.mo5139a(Modifier.INSTANCE, 1.0f, true), contextMenuSpec.m4350j(disabledTextColor), null, 0, false, 1, 0, null, composer2, (i9 & 14) | 1572864, 440);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    function6 = function5;
                    modifier4 = modifier3;
                } else {
                    composerMo14944y.mo14930k();
                    modifier4 = modifier2;
                    function6 = function4;
                    composer2 = composerMo14944y;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4365b(Composer composer3, int i11) {
                            ContextMenuUi_androidKt.m4356b(str, z2, contextMenuColors, modifier4, function6, function0, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m4365b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 24576;
            function4 = function3;
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function0)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i5 |= i8;
            }
            i9 = i5;
            if ((74899 & i9) == 74898) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function4 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(791018367, i9, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                }
                contextMenuSpec = ContextMenuSpec.f6120a;
                Alignment.Vertical verticalM4346f2 = contextMenuSpec.m4346f();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o2 = Arrangement.f7231a.m5034o(contextMenuSpec.m4344d());
                if ((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((458752 & i9) == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z3 | z4;
                objMo14909L = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168114invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168114invoke() {
                            if (z2) {
                                function0.invoke();
                            }
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168114invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168114invoke() {
                            if (z2) {
                                function0.invoke();
                            }
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                function5 = function4;
                Modifier modifierM5393k2 = PaddingKt.m5393k(SizeKt.m5477w(SizeKt.m5462h(ClickableKt.m3948d(modifier3, z2, str, null, (Function0) objMo14909L, 4, null), 0.0f, 1, null), contextMenuSpec.m4342b(), contextMenuSpec.m4347g(), contextMenuSpec.m4341a(), contextMenuSpec.m4347g()), contextMenuSpec.m4344d(), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5432b2 = RowKt.m5432b(horizontalOrVerticalM5034o2, verticalM4346f2, composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d3 = composerMo14944y.mo14923d();
                Modifier modifierM16934e3 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k2);
                companion = ComposeUiNode.INSTANCE;
                function0M19969a = companion.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b2, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d3, companion.m19973e());
                function2M19970b = companion.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e3, companion.m19972d());
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.f7721a;
                if (function5 == null) {
                    composerMo14944y.mo14936q(554568909);
                } else {
                    composerMo14944y.mo14936q(554568910);
                    Modifier modifierM5472r2 = SizeKt.m5472r(Modifier.INSTANCE, contextMenuSpec.m4345e(), 0.0f, contextMenuSpec.m4345e(), contextMenuSpec.m4345e(), 2, null);
                    MeasurePolicy measurePolicyM5080h2 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d4 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e4 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5472r2);
                    function0M19969a2 = companion.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a2 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h2, companion.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d4, companion.m19973e());
                    function2M19970b2 = companion.m19970b();
                    if (composerM15873a2.getInserting()) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    } else {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e4, companion.m19972d());
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.f7298a;
                    if (z2) {
                        disabledIconColor = contextMenuColors.getIconColor();
                    } else {
                        disabledIconColor = contextMenuColors.getDisabledIconColor();
                    }
                    function5.invoke(Color.m17822h(disabledIconColor), composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                }
                composerMo14944y.mo14933n();
                if (z2) {
                    disabledTextColor = contextMenuColors.getTextColor();
                } else {
                    disabledTextColor = contextMenuColors.getDisabledTextColor();
                }
                composer2 = composerMo14944y;
                BasicTextKt.m6965f(str, rowScopeInstance2.mo5139a(Modifier.INSTANCE, 1.0f, true), contextMenuSpec.m4350j(disabledTextColor), null, 0, false, 1, 0, null, composer2, (i9 & 14) | 1572864, 440);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function6 = function5;
                modifier4 = modifier3;
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function4 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(791018367, i9, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                }
                contextMenuSpec = ContextMenuSpec.f6120a;
                Alignment.Vertical verticalM4346f3 = contextMenuSpec.m4346f();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o3 = Arrangement.f7231a.m5034o(contextMenuSpec.m4344d());
                if ((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((458752 & i9) == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z3 | z4;
                objMo14909L = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168114invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168114invoke() {
                            if (z2) {
                                function0.invoke();
                            }
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168114invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168114invoke() {
                            if (z2) {
                                function0.invoke();
                            }
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                function5 = function4;
                Modifier modifierM5393k3 = PaddingKt.m5393k(SizeKt.m5477w(SizeKt.m5462h(ClickableKt.m3948d(modifier3, z2, str, null, (Function0) objMo14909L, 4, null), 0.0f, 1, null), contextMenuSpec.m4342b(), contextMenuSpec.m4347g(), contextMenuSpec.m4341a(), contextMenuSpec.m4347g()), contextMenuSpec.m4344d(), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5432b3 = RowKt.m5432b(horizontalOrVerticalM5034o3, verticalM4346f3, composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d5 = composerMo14944y.mo14923d();
                Modifier modifierM16934e5 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k3);
                companion = ComposeUiNode.INSTANCE;
                function0M19969a = companion.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b3, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d5, companion.m19973e());
                function2M19970b = companion.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e5, companion.m19972d());
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.f7721a;
                if (function5 == null) {
                    composerMo14944y.mo14936q(554568909);
                } else {
                    composerMo14944y.mo14936q(554568910);
                    Modifier modifierM5472r3 = SizeKt.m5472r(Modifier.INSTANCE, contextMenuSpec.m4345e(), 0.0f, contextMenuSpec.m4345e(), contextMenuSpec.m4345e(), 2, null);
                    MeasurePolicy measurePolicyM5080h3 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d6 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e6 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5472r3);
                    function0M19969a2 = companion.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a2 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h3, companion.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d6, companion.m19973e());
                    function2M19970b2 = companion.m19970b();
                    if (composerM15873a2.getInserting()) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    } else {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e6, companion.m19972d());
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.f7298a;
                    if (z2) {
                        disabledIconColor = contextMenuColors.getIconColor();
                    } else {
                        disabledIconColor = contextMenuColors.getDisabledIconColor();
                    }
                    function5.invoke(Color.m17822h(disabledIconColor), composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                }
                composerMo14944y.mo14933n();
                if (z2) {
                    disabledTextColor = contextMenuColors.getTextColor();
                } else {
                    disabledTextColor = contextMenuColors.getDisabledTextColor();
                }
                composer2 = composerMo14944y;
                BasicTextKt.m6965f(str, rowScopeInstance3.mo5139a(Modifier.INSTANCE, 1.0f, true), contextMenuSpec.m4350j(disabledTextColor), null, 0, false, 1, 0, null, composer2, (i9 & 14) | 1572864, 440);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function6 = function5;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m4365b(Composer composer3, int i11) {
                        ContextMenuUi_androidKt.m4356b(str, z2, contextMenuColors, modifier4, function6, function0, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m4365b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 3072;
        modifier2 = modifier;
        i6 = i4 & 16;
        if (i6 != 0) {
            if ((i3 & 24576) == 0) {
                function4 = function3;
                if (composerMo14944y.mo14911N(function4)) {
                    i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i7 = Segment.SIZE;
                }
                i5 |= i7;
            }
            if ((i4 & 32) != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14911N(function0)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i5 |= i8;
            }
            i9 = i5;
            if ((74899 & i9) == 74898) {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function4 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(791018367, i9, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                }
                contextMenuSpec = ContextMenuSpec.f6120a;
                Alignment.Vertical verticalM4346f4 = contextMenuSpec.m4346f();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o4 = Arrangement.f7231a.m5034o(contextMenuSpec.m4344d());
                if ((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((458752 & i9) == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z3 | z4;
                objMo14909L = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168114invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168114invoke() {
                            if (z2) {
                                function0.invoke();
                            }
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168114invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168114invoke() {
                            if (z2) {
                                function0.invoke();
                            }
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                function5 = function4;
                Modifier modifierM5393k4 = PaddingKt.m5393k(SizeKt.m5477w(SizeKt.m5462h(ClickableKt.m3948d(modifier3, z2, str, null, (Function0) objMo14909L, 4, null), 0.0f, 1, null), contextMenuSpec.m4342b(), contextMenuSpec.m4347g(), contextMenuSpec.m4341a(), contextMenuSpec.m4347g()), contextMenuSpec.m4344d(), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5432b4 = RowKt.m5432b(horizontalOrVerticalM5034o4, verticalM4346f4, composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d7 = composerMo14944y.mo14923d();
                Modifier modifierM16934e7 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k4);
                companion = ComposeUiNode.INSTANCE;
                function0M19969a = companion.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b4, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d7, companion.m19973e());
                function2M19970b = companion.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e7, companion.m19972d());
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.f7721a;
                if (function5 == null) {
                    composerMo14944y.mo14936q(554568909);
                } else {
                    composerMo14944y.mo14936q(554568910);
                    Modifier modifierM5472r4 = SizeKt.m5472r(Modifier.INSTANCE, contextMenuSpec.m4345e(), 0.0f, contextMenuSpec.m4345e(), contextMenuSpec.m4345e(), 2, null);
                    MeasurePolicy measurePolicyM5080h4 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d8 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e8 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5472r4);
                    function0M19969a2 = companion.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a2 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h4, companion.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d8, companion.m19973e());
                    function2M19970b2 = companion.m19970b();
                    if (composerM15873a2.getInserting()) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    } else {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e8, companion.m19972d());
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.f7298a;
                    if (z2) {
                        disabledIconColor = contextMenuColors.getIconColor();
                    } else {
                        disabledIconColor = contextMenuColors.getDisabledIconColor();
                    }
                    function5.invoke(Color.m17822h(disabledIconColor), composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                }
                composerMo14944y.mo14933n();
                if (z2) {
                    disabledTextColor = contextMenuColors.getTextColor();
                } else {
                    disabledTextColor = contextMenuColors.getDisabledTextColor();
                }
                composer2 = composerMo14944y;
                BasicTextKt.m6965f(str, rowScopeInstance4.mo5139a(Modifier.INSTANCE, 1.0f, true), contextMenuSpec.m4350j(disabledTextColor), null, 0, false, 1, 0, null, composer2, (i9 & 14) | 1572864, 440);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function6 = function5;
                modifier4 = modifier3;
            } else {
                if (i10 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    function4 = null;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(791018367, i9, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
                }
                contextMenuSpec = ContextMenuSpec.f6120a;
                Alignment.Vertical verticalM4346f5 = contextMenuSpec.m4346f();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o5 = Arrangement.f7231a.m5034o(contextMenuSpec.m4344d());
                if ((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((458752 & i9) == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z3 | z4;
                objMo14909L = composerMo14944y.mo14909L();
                if (z5) {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168114invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168114invoke() {
                            if (z2) {
                                function0.invoke();
                            }
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                } else {
                    objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168114invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168114invoke() {
                            if (z2) {
                                function0.invoke();
                            }
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L);
                }
                function5 = function4;
                Modifier modifierM5393k5 = PaddingKt.m5393k(SizeKt.m5477w(SizeKt.m5462h(ClickableKt.m3948d(modifier3, z2, str, null, (Function0) objMo14909L, 4, null), 0.0f, 1, null), contextMenuSpec.m4342b(), contextMenuSpec.m4347g(), contextMenuSpec.m4341a(), contextMenuSpec.m4347g()), contextMenuSpec.m4344d(), 0.0f, 2, null);
                MeasurePolicy measurePolicyM5432b5 = RowKt.m5432b(horizontalOrVerticalM5034o5, verticalM4346f5, composerMo14944y, 54);
                iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d9 = composerMo14944y.mo14923d();
                Modifier modifierM16934e9 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k5);
                companion = ComposeUiNode.INSTANCE;
                function0M19969a = companion.m19969a();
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
                Updater.m15877e(composerM15873a, measurePolicyM5432b5, companion.m19971c());
                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d9, companion.m19973e());
                function2M19970b = companion.m19970b();
                if (composerM15873a.getInserting()) {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                } else {
                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                }
                Updater.m15877e(composerM15873a, modifierM16934e9, companion.m19972d());
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.f7721a;
                if (function5 == null) {
                    composerMo14944y.mo14936q(554568909);
                } else {
                    composerMo14944y.mo14936q(554568910);
                    Modifier modifierM5472r5 = SizeKt.m5472r(Modifier.INSTANCE, contextMenuSpec.m4345e(), 0.0f, contextMenuSpec.m4345e(), contextMenuSpec.m4345e(), 2, null);
                    MeasurePolicy measurePolicyM5080h5 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                    iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                    CompositionLocalMap compositionLocalMapMo14923d10 = composerMo14944y.mo14923d();
                    Modifier modifierM16934e10 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5472r5);
                    function0M19969a2 = companion.m19969a();
                    if (!(composerMo14944y.getApplier() instanceof Applier)) {
                        ComposablesKt.m14893c();
                    }
                    composerMo14944y.mo14928i();
                    if (composerMo14944y.getInserting()) {
                        composerMo14944y.mo14915R(function0M19969a2);
                    } else {
                        composerMo14944y.mo14924e();
                    }
                    composerM15873a2 = Updater.m15873a(composerMo14944y);
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h5, companion.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d10, companion.m19973e());
                    function2M19970b2 = companion.m19970b();
                    if (composerM15873a2.getInserting()) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    } else {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e10, companion.m19972d());
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.f7298a;
                    if (z2) {
                        disabledIconColor = contextMenuColors.getIconColor();
                    } else {
                        disabledIconColor = contextMenuColors.getDisabledIconColor();
                    }
                    function5.invoke(Color.m17822h(disabledIconColor), composerMo14944y, 0);
                    composerMo14944y.mo14926g();
                }
                composerMo14944y.mo14933n();
                if (z2) {
                    disabledTextColor = contextMenuColors.getTextColor();
                } else {
                    disabledTextColor = contextMenuColors.getDisabledTextColor();
                }
                composer2 = composerMo14944y;
                BasicTextKt.m6965f(str, rowScopeInstance5.mo5139a(Modifier.INSTANCE, 1.0f, true), contextMenuSpec.m4350j(disabledTextColor), null, 0, false, 1, 0, null, composer2, (i9 & 14) | 1572864, 440);
                composer2.mo14926g();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                function6 = function5;
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m4365b(Composer composer3, int i11) {
                        ContextMenuUi_androidKt.m4356b(str, z2, contextMenuColors, modifier4, function6, function0, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m4365b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 24576;
        function4 = function3;
        if ((i4 & 32) != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14911N(function0)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            i5 |= i8;
        }
        i9 = i5;
        if ((74899 & i9) == 74898) {
            if (i10 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                function4 = null;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(791018367, i9, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
            }
            contextMenuSpec = ContextMenuSpec.f6120a;
            Alignment.Vertical verticalM4346f6 = contextMenuSpec.m4346f();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o6 = Arrangement.f7231a.m5034o(contextMenuSpec.m4344d());
            if ((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((458752 & i9) == 131072) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z3 | z4;
            objMo14909L = composerMo14944y.mo14909L();
            if (z5) {
                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168114invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168114invoke() {
                        if (z2) {
                            function0.invoke();
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168114invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168114invoke() {
                        if (z2) {
                            function0.invoke();
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            function5 = function4;
            Modifier modifierM5393k6 = PaddingKt.m5393k(SizeKt.m5477w(SizeKt.m5462h(ClickableKt.m3948d(modifier3, z2, str, null, (Function0) objMo14909L, 4, null), 0.0f, 1, null), contextMenuSpec.m4342b(), contextMenuSpec.m4347g(), contextMenuSpec.m4341a(), contextMenuSpec.m4347g()), contextMenuSpec.m4344d(), 0.0f, 2, null);
            MeasurePolicy measurePolicyM5432b6 = RowKt.m5432b(horizontalOrVerticalM5034o6, verticalM4346f6, composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d11 = composerMo14944y.mo14923d();
            Modifier modifierM16934e11 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k6);
            companion = ComposeUiNode.INSTANCE;
            function0M19969a = companion.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b6, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d11, companion.m19973e());
            function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e11, companion.m19972d());
            RowScopeInstance rowScopeInstance6 = RowScopeInstance.f7721a;
            if (function5 == null) {
                composerMo14944y.mo14936q(554568909);
            } else {
                composerMo14944y.mo14936q(554568910);
                Modifier modifierM5472r6 = SizeKt.m5472r(Modifier.INSTANCE, contextMenuSpec.m4345e(), 0.0f, contextMenuSpec.m4345e(), contextMenuSpec.m4345e(), 2, null);
                MeasurePolicy measurePolicyM5080h6 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d12 = composerMo14944y.mo14923d();
                Modifier modifierM16934e12 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5472r6);
                function0M19969a2 = companion.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h6, companion.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d12, companion.m19973e());
                function2M19970b2 = companion.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e12, companion.m19972d());
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.f7298a;
                if (z2) {
                    disabledIconColor = contextMenuColors.getIconColor();
                } else {
                    disabledIconColor = contextMenuColors.getDisabledIconColor();
                }
                function5.invoke(Color.m17822h(disabledIconColor), composerMo14944y, 0);
                composerMo14944y.mo14926g();
            }
            composerMo14944y.mo14933n();
            if (z2) {
                disabledTextColor = contextMenuColors.getTextColor();
            } else {
                disabledTextColor = contextMenuColors.getDisabledTextColor();
            }
            composer2 = composerMo14944y;
            BasicTextKt.m6965f(str, rowScopeInstance6.mo5139a(Modifier.INSTANCE, 1.0f, true), contextMenuSpec.m4350j(disabledTextColor), null, 0, false, 1, 0, null, composer2, (i9 & 14) | 1572864, 440);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function6 = function5;
            modifier4 = modifier3;
        } else {
            if (i10 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                function4 = null;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(791018367, i9, -1, "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)");
            }
            contextMenuSpec = ContextMenuSpec.f6120a;
            Alignment.Vertical verticalM4346f7 = contextMenuSpec.m4346f();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM5034o7 = Arrangement.f7231a.m5034o(contextMenuSpec.m4344d());
            if ((i9 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((458752 & i9) == 131072) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z3 | z4;
            objMo14909L = composerMo14944y.mo14909L();
            if (z5) {
                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168114invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168114invoke() {
                        if (z2) {
                            function0.invoke();
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            } else {
                objMo14909L = new Function0<Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m168114invoke();
                        return Unit.f175455a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m168114invoke() {
                        if (z2) {
                            function0.invoke();
                        }
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            function5 = function4;
            Modifier modifierM5393k7 = PaddingKt.m5393k(SizeKt.m5477w(SizeKt.m5462h(ClickableKt.m3948d(modifier3, z2, str, null, (Function0) objMo14909L, 4, null), 0.0f, 1, null), contextMenuSpec.m4342b(), contextMenuSpec.m4347g(), contextMenuSpec.m4341a(), contextMenuSpec.m4347g()), contextMenuSpec.m4344d(), 0.0f, 2, null);
            MeasurePolicy measurePolicyM5432b7 = RowKt.m5432b(horizontalOrVerticalM5034o7, verticalM4346f7, composerMo14944y, 54);
            iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d13 = composerMo14944y.mo14923d();
            Modifier modifierM16934e13 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5393k7);
            companion = ComposeUiNode.INSTANCE;
            function0M19969a = companion.m19969a();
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
            Updater.m15877e(composerM15873a, measurePolicyM5432b7, companion.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d13, companion.m19973e());
            function2M19970b = companion.m19970b();
            if (composerM15873a.getInserting()) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            } else {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e13, companion.m19972d());
            RowScopeInstance rowScopeInstance7 = RowScopeInstance.f7721a;
            if (function5 == null) {
                composerMo14944y.mo14936q(554568909);
            } else {
                composerMo14944y.mo14936q(554568910);
                Modifier modifierM5472r7 = SizeKt.m5472r(Modifier.INSTANCE, contextMenuSpec.m4345e(), 0.0f, contextMenuSpec.m4345e(), contextMenuSpec.m4345e(), 2, null);
                MeasurePolicy measurePolicyM5080h7 = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                iM14891a2 = ComposablesKt.m14891a(composerMo14944y, 0);
                CompositionLocalMap compositionLocalMapMo14923d14 = composerMo14944y.mo14923d();
                Modifier modifierM16934e14 = ComposedModifierKt.m16934e(composerMo14944y, modifierM5472r7);
                function0M19969a2 = companion.m19969a();
                if (!(composerMo14944y.getApplier() instanceof Applier)) {
                    ComposablesKt.m14893c();
                }
                composerMo14944y.mo14928i();
                if (composerMo14944y.getInserting()) {
                    composerMo14944y.mo14915R(function0M19969a2);
                } else {
                    composerMo14944y.mo14924e();
                }
                composerM15873a2 = Updater.m15873a(composerMo14944y);
                Updater.m15877e(composerM15873a2, measurePolicyM5080h7, companion.m19971c());
                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d14, companion.m19973e());
                function2M19970b2 = companion.m19970b();
                if (composerM15873a2.getInserting()) {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                } else {
                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                }
                Updater.m15877e(composerM15873a2, modifierM16934e14, companion.m19972d());
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.f7298a;
                if (z2) {
                    disabledIconColor = contextMenuColors.getIconColor();
                } else {
                    disabledIconColor = contextMenuColors.getDisabledIconColor();
                }
                function5.invoke(Color.m17822h(disabledIconColor), composerMo14944y, 0);
                composerMo14944y.mo14926g();
            }
            composerMo14944y.mo14933n();
            if (z2) {
                disabledTextColor = contextMenuColors.getTextColor();
            } else {
                disabledTextColor = contextMenuColors.getDisabledTextColor();
            }
            composer2 = composerMo14944y;
            BasicTextKt.m6965f(str, rowScopeInstance7.mo5139a(Modifier.INSTANCE, 1.0f, true), contextMenuSpec.m4350j(disabledTextColor), null, 0, false, 1, 0, null, composer2, (i9 & 14) | 1572864, 440);
            composer2.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            function6 = function5;
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m4365b(Composer composer3, int i11) {
                    ContextMenuUi_androidKt.m4356b(str, z2, contextMenuColors, modifier4, function6, function0, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m4365b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00de  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m4357c(final PopupPositionProvider popupPositionProvider, final Function0 function0, Modifier modifier, final ContextMenuColors contextMenuColors, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        int i7;
        final Modifier modifier3;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1447189339);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(popupPositionProvider) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        int i8 = i4 & 4;
        if (i8 == 0) {
            if ((i3 & 384) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 256 : 128;
            }
            if ((i4 & 8) != 0) {
                i5 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14935p(contextMenuColors)) {
                    i6 = C13781a.f101803n;
                } else {
                    i6 = 1024;
                }
                i5 |= i6;
            }
            if ((i4 & 16) != 0) {
                i5 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function1)) {
                    i7 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i7 = Segment.SIZE;
                }
                i5 |= i7;
            }
            if ((i5 & 9363) == 9362 || !composerMo14944y.mo14921b()) {
                if (i8 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1447189339, i5, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:121)");
                }
                AndroidPopup_androidKt.m23823a(popupPositionProvider, function0, f6138a, ComposableLambdaKt.m16516e(795909757, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m4367b(Composer composer2, int i9) {
                        if ((i9 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(795909757, i9, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous> (ContextMenuUi.android.kt:127)");
                        }
                        final ContextMenuColors contextMenuColors2 = contextMenuColors;
                        Modifier modifier5 = modifier3;
                        final Function1 function2 = function1;
                        ContextMenuUi_androidKt.m4355a(contextMenuColors2, modifier5, ComposableLambdaKt.m16516e(1156688164, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$2.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(3);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m4368b(ColumnScope columnScope, Composer composer3, int i10) {
                                if ((i10 & 17) == 16 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1156688164, i10, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous>.<anonymous> (ContextMenuUi.android.kt:128)");
                                }
                                Object objMo14909L = composer3.mo14909L();
                                if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                    objMo14909L = new ContextMenuScope();
                                    composer3.mo14902E(objMo14909L);
                                }
                                ContextMenuScope contextMenuScope = (ContextMenuScope) objMo14909L;
                                Function1 function3 = function2;
                                ContextMenuColors contextMenuColors3 = contextMenuColors2;
                                contextMenuScope.m4337b();
                                function3.invoke(contextMenuScope);
                                contextMenuScope.m4336a(contextMenuColors3, composer3, 0);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                                m4368b((ColumnScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 384, 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m4367b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 3456 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                composerMo14944y.mo14930k();
                modifier4 = modifier2;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m4369b(Composer composer2, int i9) {
                        ContextMenuUi_androidKt.m4357c(popupPositionProvider, function0, modifier4, contextMenuColors, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m4369b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        modifier2 = modifier;
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14935p(contextMenuColors)) {
                i6 = C13781a.f101803n;
            } else {
                i6 = 1024;
            }
            i5 |= i6;
        }
        if ((i4 & 16) != 0) {
            i5 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function1)) {
                i7 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i7 = Segment.SIZE;
            }
            i5 |= i7;
        }
        if ((i5 & 9363) == 9362) {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1447189339, i5, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:121)");
            }
            AndroidPopup_androidKt.m23823a(popupPositionProvider, function0, f6138a, ComposableLambdaKt.m16516e(795909757, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m4367b(Composer composer2, int i9) {
                    if ((i9 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(795909757, i9, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous> (ContextMenuUi.android.kt:127)");
                    }
                    final ContextMenuColors contextMenuColors2 = contextMenuColors;
                    Modifier modifier5 = modifier3;
                    final Function1 function2 = function1;
                    ContextMenuUi_androidKt.m4355a(contextMenuColors2, modifier5, ComposableLambdaKt.m16516e(1156688164, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4368b(ColumnScope columnScope, Composer composer3, int i10) {
                            if ((i10 & 17) == 16 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1156688164, i10, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous>.<anonymous> (ContextMenuUi.android.kt:128)");
                            }
                            Object objMo14909L = composer3.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new ContextMenuScope();
                                composer3.mo14902E(objMo14909L);
                            }
                            ContextMenuScope contextMenuScope = (ContextMenuScope) objMo14909L;
                            Function1 function3 = function2;
                            ContextMenuColors contextMenuColors3 = contextMenuColors2;
                            contextMenuScope.m4337b();
                            function3.invoke(contextMenuScope);
                            contextMenuScope.m4336a(contextMenuColors3, composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m4368b((ColumnScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m4367b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 3456 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        } else {
            if (i8 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1447189339, i5, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:121)");
            }
            AndroidPopup_androidKt.m23823a(popupPositionProvider, function0, f6138a, ComposableLambdaKt.m16516e(795909757, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m4367b(Composer composer2, int i9) {
                    if ((i9 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(795909757, i9, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous> (ContextMenuUi.android.kt:127)");
                    }
                    final ContextMenuColors contextMenuColors2 = contextMenuColors;
                    Modifier modifier5 = modifier3;
                    final Function1 function2 = function1;
                    ContextMenuUi_androidKt.m4355a(contextMenuColors2, modifier5, ComposableLambdaKt.m16516e(1156688164, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m4368b(ColumnScope columnScope, Composer composer3, int i10) {
                            if ((i10 & 17) == 16 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1156688164, i10, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup.<anonymous>.<anonymous> (ContextMenuUi.android.kt:128)");
                            }
                            Object objMo14909L = composer3.mo14909L();
                            if (objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new ContextMenuScope();
                                composer3.mo14902E(objMo14909L);
                            }
                            ContextMenuScope contextMenuScope = (ContextMenuScope) objMo14909L;
                            Function1 function3 = function2;
                            ContextMenuColors contextMenuColors3 = contextMenuColors2;
                            contextMenuScope.m4337b();
                            function3.invoke(contextMenuScope);
                            contextMenuScope.m4336a(contextMenuColors3, composer3, 0);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m4368b((ColumnScope) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), composer2, 384, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m4367b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 3456 | (i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m4369b(Composer composer2, int i9) {
                    ContextMenuUi_androidKt.m4357c(popupPositionProvider, function0, modifier4, contextMenuColors, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m4369b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m4358d(final PopupPositionProvider popupPositionProvider, final Function0 function0, Modifier modifier, final Function1 function1, Composer composer, final int i3, final int i4) {
        int i5;
        Composer composerMo14944y = composer.mo14944y(712057293);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14935p(popupPositionProvider) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function0) ? 32 : 16;
        }
        int i6 = i4 & 4;
        if (i6 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14911N(function1) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (i6 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(712057293, i5, -1, "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:103)");
            }
            m4357c(popupPositionProvider, function0, modifier, m4359e(0, 0, composerMo14944y, 0, 3), function1, composerMo14944y, (i5 & 1022) | ((i5 << 3) & 57344), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m4366b(Composer composer2, int i7) {
                    ContextMenuUi_androidKt.m4358d(popupPositionProvider, function0, modifier2, function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m4366b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public static final ContextMenuColors m4359e(int i3, int i4, Composer composer, int i5, int i6) {
        int i7 = (i6 & 1) != 0 ? R.style.Widget.PopupMenu : i3;
        int i8 = (i6 & 2) != 0 ? R.style.TextAppearance.Widget.PopupMenu.Large : i4;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1689505294, i5, -1, "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:354)");
        }
        Context context = (Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g());
        boolean zMo14935p = composer.mo14935p((Configuration) composer.mo14900C(AndroidCompositionLocals_androidKt.m21075f())) | composer.mo14935p(context);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            ContextMenuColors contextMenuColors = f6139b;
            long jM4362h = m4362h(context, i7, R.attr.colorBackground, contextMenuColors.getBackgroundColor());
            ColorStateList colorStateListM4363i = m4363i(context, i8, R.attr.textColorPrimary);
            long jM4361g = m4361g(colorStateListM4363i, contextMenuColors.getTextColor());
            long jM4360f = m4360f(colorStateListM4363i, contextMenuColors.getDisabledTextColor());
            objMo14909L = new ContextMenuColors(jM4362h, jM4361g, jM4361g, jM4360f, jM4360f, null);
            composer.mo14902E(objMo14909L);
        }
        ContextMenuColors contextMenuColors2 = (ContextMenuColors) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return contextMenuColors2;
    }

    /* JADX INFO: renamed from: f */
    private static final long m4360f(ColorStateList colorStateList, long j3) {
        int iM17856j = ColorKt.m17856j(j3);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, iM17856j)) : null;
        return (numValueOf == null || numValueOf.intValue() == iM17856j) ? j3 : ColorKt.m17848b(numValueOf.intValue());
    }

    /* JADX INFO: renamed from: g */
    private static final long m4361g(ColorStateList colorStateList, long j3) {
        int iM17856j = ColorKt.m17856j(j3);
        Integer numValueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, iM17856j)) : null;
        return (numValueOf == null || numValueOf.intValue() == iM17856j) ? j3 : ColorKt.m17848b(numValueOf.intValue());
    }

    /* JADX INFO: renamed from: h */
    private static final long m4362h(Context context, int i3, int i4, long j3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, new int[]{i4});
        int iM17856j = ColorKt.m17856j(j3);
        int color = typedArrayObtainStyledAttributes.getColor(0, iM17856j);
        typedArrayObtainStyledAttributes.recycle();
        return color == iM17856j ? j3 : ColorKt.m17848b(color);
    }

    /* JADX INFO: renamed from: i */
    private static final ColorStateList m4363i(Context context, int i3, int i4) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, new int[]{i4});
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
        typedArrayObtainStyledAttributes.recycle();
        return colorStateList;
    }
}
