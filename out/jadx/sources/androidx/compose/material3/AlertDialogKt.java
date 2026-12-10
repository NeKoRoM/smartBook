package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.DialogTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.layout.AbstractC1625c;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.IntrinsicMeasureScope;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.window.AndroidDialog_androidKt;
import androidx.compose.p005ui.window.DialogProperties;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\u001aD\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001aD\u0010\u000b\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\n\u001aÇ\u0001\u0010\u001a\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0013\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0013\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0005H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a¦\u0001\u0010\u001e\u001a\u00020\u00012\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0013\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0013\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a5\u0010\"\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00182\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0007H\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\"\u001a\u0010'\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&\"\u001a\u0010)\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b(\u0010&\"\u0014\u0010*\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010$\"\u0014\u0010+\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010$\"\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-\"\u0014\u00100\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-\"\u0014\u00102\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010-\"\u0014\u00104\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010-\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, m150671d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/window/DialogProperties;", "properties", "Landroidx/compose/runtime/Composable;", "content", "e", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/window/DialogProperties;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "a", "confirmButton", "dismissButton", "icon", "title", "text", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/ui/graphics/Color;", "containerColor", "iconContentColor", "titleContentColor", "textContentColor", "Landroidx/compose/ui/unit/Dp;", "tonalElevation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JJJJFLandroidx/compose/ui/window/DialogProperties;Landroidx/compose/runtime/Composer;II)V", "buttons", "buttonContentColor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;JFJJJJLandroidx/compose/runtime/Composer;III)V", "mainAxisSpacing", "crossAxisSpacing", "c", "(FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "F", "m", "()F", "DialogMinWidth", "l", "DialogMaxWidth", "ButtonsMainAxisSpacing", "ButtonsCrossAxisSpacing", "Landroidx/compose/foundation/layout/PaddingValues;", "Landroidx/compose/foundation/layout/PaddingValues;", "DialogPadding", "f", "IconPadding", "g", "TitlePadding", "h", "TextPadding", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AlertDialogKt {

    /* JADX INFO: renamed from: a */
    private static final float f15731a = C1840Dp.m23553h(280);

    /* JADX INFO: renamed from: b */
    private static final float f15732b = C1840Dp.m23553h(560);

    /* JADX INFO: renamed from: c */
    private static final float f15733c = C1840Dp.m23553h(8);

    /* JADX INFO: renamed from: d */
    private static final float f15734d = C1840Dp.m23553h(12);

    /* JADX INFO: renamed from: e */
    private static final PaddingValues f15735e;

    /* JADX INFO: renamed from: f */
    private static final PaddingValues f15736f;

    /* JADX INFO: renamed from: g */
    private static final PaddingValues f15737g;

    /* JADX INFO: renamed from: h */
    private static final PaddingValues f15738h;

    static {
        float f3 = 24;
        f15735e = PaddingKt.m5383a(C1840Dp.m23553h(f3));
        float f4 = 16;
        f15736f = PaddingKt.m5387e(0.0f, 0.0f, 0.0f, C1840Dp.m23553h(f4), 7, null);
        f15737g = PaddingKt.m5387e(0.0f, 0.0f, 0.0f, C1840Dp.m23553h(f4), 7, null);
        f15738h = PaddingKt.m5387e(0.0f, 0.0f, 0.0f, C1840Dp.m23553h(f3), 7, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m10698a(final Function0 function0, Modifier modifier, DialogProperties dialogProperties, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        DialogProperties dialogProperties2;
        int i7;
        int i8;
        Modifier modifier3;
        DialogProperties dialogProperties3;
        final DialogProperties dialogProperties4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(325249497);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i9 = i4 & 2;
        if (i9 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    dialogProperties2 = dialogProperties;
                    if (composerMo14944y.mo14935p(dialogProperties2)) {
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
                if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(325249497, i5, -1, "androidx.compose.material3.AlertDialog (AlertDialog.kt:201)");
                    }
                    m10702e(function0, modifier3, dialogProperties3, function2, composerMo14944y, i5 & 8190, 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    dialogProperties4 = dialogProperties3;
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier2;
                    dialogProperties4 = dialogProperties2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10711b(Composer composer2, int i10) {
                            AlertDialogKt.m10698a(function0, modifier4, dialogProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10711b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            dialogProperties2 = dialogProperties;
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
            if ((i5 & 1171) == 1170) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties3 = dialogProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(325249497, i5, -1, "androidx.compose.material3.AlertDialog (AlertDialog.kt:201)");
                }
                m10702e(function0, modifier3, dialogProperties3, function2, composerMo14944y, i5 & 8190, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                dialogProperties4 = dialogProperties3;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties3 = dialogProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(325249497, i5, -1, "androidx.compose.material3.AlertDialog (AlertDialog.kt:201)");
                }
                m10702e(function0, modifier3, dialogProperties3, function2, composerMo14944y, i5 & 8190, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                dialogProperties4 = dialogProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10711b(Composer composer2, int i10) {
                        AlertDialogKt.m10698a(function0, modifier5, dialogProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10711b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                dialogProperties2 = dialogProperties;
                if (composerMo14944y.mo14935p(dialogProperties2)) {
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
            if ((i5 & 1171) == 1170) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties3 = dialogProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(325249497, i5, -1, "androidx.compose.material3.AlertDialog (AlertDialog.kt:201)");
                }
                m10702e(function0, modifier3, dialogProperties3, function2, composerMo14944y, i5 & 8190, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                dialogProperties4 = dialogProperties3;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties3 = dialogProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(325249497, i5, -1, "androidx.compose.material3.AlertDialog (AlertDialog.kt:201)");
                }
                m10702e(function0, modifier3, dialogProperties3, function2, composerMo14944y, i5 & 8190, 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                dialogProperties4 = dialogProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10711b(Composer composer2, int i10) {
                        AlertDialogKt.m10698a(function0, modifier6, dialogProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10711b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        dialogProperties2 = dialogProperties;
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
        if ((i5 & 1171) == 1170) {
            if (i9 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
            } else {
                dialogProperties3 = dialogProperties2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(325249497, i5, -1, "androidx.compose.material3.AlertDialog (AlertDialog.kt:201)");
            }
            m10702e(function0, modifier3, dialogProperties3, function2, composerMo14944y, i5 & 8190, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            dialogProperties4 = dialogProperties3;
        } else {
            if (i9 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
            } else {
                dialogProperties3 = dialogProperties2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(325249497, i5, -1, "androidx.compose.material3.AlertDialog (AlertDialog.kt:201)");
            }
            m10702e(function0, modifier3, dialogProperties3, function2, composerMo14944y, i5 & 8190, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            dialogProperties4 = dialogProperties3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier7 = modifier3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10711b(Composer composer2, int i10) {
                    AlertDialogKt.m10698a(function0, modifier7, dialogProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10711b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0124  */
    /* JADX WARN: Code duplicated, block: B:104:0x0127  */
    /* JADX WARN: Code duplicated, block: B:108:0x012e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0133  */
    /* JADX WARN: Code duplicated, block: B:111:0x0139  */
    /* JADX WARN: Code duplicated, block: B:113:0x013f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0142  */
    /* JADX WARN: Code duplicated, block: B:116:0x0147  */
    /* JADX WARN: Code duplicated, block: B:119:0x014d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0152  */
    /* JADX WARN: Code duplicated, block: B:122:0x0158  */
    /* JADX WARN: Code duplicated, block: B:124:0x015e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0161  */
    /* JADX WARN: Code duplicated, block: B:129:0x016d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0181 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x0183  */
    /* JADX WARN: Code duplicated, block: B:137:0x0188  */
    /* JADX WARN: Code duplicated, block: B:140:0x0190  */
    /* JADX WARN: Code duplicated, block: B:143:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:147:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:91:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x0107  */
    /* JADX WARN: Code duplicated, block: B:94:0x010a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0113  */
    /* JADX WARN: Code duplicated, block: B:99:0x0118  */
    /* JADX INFO: renamed from: b */
    public static final void m10699b(final Function2 function2, Modifier modifier, final Function2 function3, final Function2 function4, final Function2 function5, final Shape shape, final long j3, final float f3, final long j4, final long j5, final long j6, final long j7, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        Modifier modifier2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Modifier modifier3;
        final Modifier modifier4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1522575799);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14911N(function2) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        int i18 = i5 & 2;
        if (i18 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i6 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            if ((i5 & 4) != 0) {
                i6 |= 384;
            } else if ((i3 & 384) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i7 = 256;
                } else {
                    i7 = 128;
                }
                i6 |= i7;
            }
            if ((i5 & 8) != 0) {
                i6 |= 3072;
            } else if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            if ((i5 & 16) != 0) {
                i6 |= 24576;
            } else if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i6 |= i9;
            }
            if ((i5 & 32) != 0) {
                if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(shape)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i6 |= i10;
                }
                if ((i5 & 64) != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14941v(j3)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i6 |= i11;
                }
                if ((i5 & 128) != 0) {
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14939t(f3)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i6 |= i12;
                    }
                    if ((i5 & 256) != 0) {
                        i6 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14941v(j4)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i6 |= i13;
                    }
                    if ((i5 & 512) != 0) {
                        i6 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14941v(j5)) {
                            i14 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i14 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i14;
                    }
                    if ((i5 & 1024) != 0) {
                        i15 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14941v(j6)) {
                            i16 = 4;
                        } else {
                            i16 = 2;
                        }
                        i15 = i4 | i16;
                    } else {
                        i15 = i4;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i15 |= 48;
                    } else if ((i4 & 48) == 0) {
                        if (composerMo14944y.mo14941v(j7)) {
                            i17 = 32;
                        } else {
                            i17 = 16;
                        }
                        i15 |= i17;
                    }
                    if ((306783379 & i6) != 306783378 && (i15 & 19) == 18 && composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14930k();
                        modifier4 = modifier2;
                    } else {
                        if (i18 != 0) {
                            modifier3 = Modifier.INSTANCE;
                        } else {
                            modifier3 = modifier2;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                        }
                        int i19 = i6 >> 12;
                        SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10712b(Composer composer2, int i20) {
                                if ((i20 & 3) == 2 && composer2.mo14921b()) {
                                    composer2.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                                }
                                Modifier.Companion companion = Modifier.INSTANCE;
                                Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                                final Function2 function6 = function3;
                                final Function2 function7 = function4;
                                final Function2 function8 = function5;
                                long j8 = j5;
                                long j9 = j6;
                                long j10 = j7;
                                long j11 = j4;
                                Function2 function9 = function2;
                                Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                                Alignment.Companion companion2 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                                int iM14891a = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                                ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion3.m19969a();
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
                                Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                Function2 function2M19970b = companion3.m19970b();
                                if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                final ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.f7322a;
                                composer2.mo14936q(-1924971291);
                                if (function6 != null) {
                                    CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m10713b(Composer composer3, int i21) {
                                            if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                            }
                                            ColumnScope columnScope = columnScopeInstance;
                                            Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                            Alignment.Companion companion4 = Alignment.INSTANCE;
                                            Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                            Function2 function10 = function6;
                                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                            int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                            CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                            Function0 function0M19969a2 = companion5.m19969a();
                                            if (!(composer3.mo14945z() instanceof Applier)) {
                                                ComposablesKt.m14893c();
                                            }
                                            composer3.mo14928i();
                                            if (composer3.mo14943x()) {
                                                composer3.mo14915R(function0M19969a2);
                                            } else {
                                                composer3.mo14924e();
                                            }
                                            Composer composerM15873a2 = Updater.m15873a(composer3);
                                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                            Function2 function2M19970b2 = companion5.m19970b();
                                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                            }
                                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                            function10.invoke(composer3, 0);
                                            composer3.mo14926g();
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m10713b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                                }
                                composer2.mo14933n();
                                composer2.mo14936q(-1924961479);
                                if (function7 != null) {
                                    ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m10714b(Composer composer3, int i21) {
                                            if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                            }
                                            Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                            Function2 function10 = function7;
                                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                            int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                            CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                            Function0 function0M19969a2 = companion4.m19969a();
                                            if (!(composer3.mo14945z() instanceof Applier)) {
                                                ComposablesKt.m14893c();
                                            }
                                            composer3.mo14928i();
                                            if (composer3.mo14943x()) {
                                                composer3.mo14915R(function0M19969a2);
                                            } else {
                                                composer3.mo14924e();
                                            }
                                            Composer composerM15873a2 = Updater.m15873a(composer3);
                                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                            Function2 function2M19970b2 = companion4.m19970b();
                                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                            }
                                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                            function10.invoke(composer3, 0);
                                            composer3.mo14926g();
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m10714b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54), composer2, 384);
                                }
                                composer2.mo14933n();
                                composer2.mo14936q(-1924936431);
                                if (function8 != null) {
                                    ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m10715b(Composer composer3, int i21) {
                                            if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                                composer3.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                            }
                                            ColumnScope columnScope = columnScopeInstance;
                                            Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                            Alignment.Companion companion4 = Alignment.INSTANCE;
                                            Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                            Function2 function10 = function8;
                                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                            int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                            CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                            ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                            Function0 function0M19969a2 = companion5.m19969a();
                                            if (!(composer3.mo14945z() instanceof Applier)) {
                                                ComposablesKt.m14893c();
                                            }
                                            composer3.mo14928i();
                                            if (composer3.mo14943x()) {
                                                composer3.mo14915R(function0M19969a2);
                                            } else {
                                                composer3.mo14924e();
                                            }
                                            Composer composerM15873a2 = Updater.m15873a(composer3);
                                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                            Function2 function2M19970b2 = companion5.m19970b();
                                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                            }
                                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                            function10.invoke(composer3, 0);
                                            composer3.mo14926g();
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m10715b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer2, 54), composer2, 384);
                                }
                                composer2.mo14933n();
                                Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                                Function2 function2M19970b2 = companion3.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                                composer2.mo14926g();
                                composer2.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10712b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i19 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i19 & 896) | ((i6 >> 9) & 57344), 104);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        modifier4 = modifier3;
                    }
                    scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10716b(Composer composer2, int i20) {
                                AlertDialogKt.m10699b(function2, modifier4, function3, function4, function5, shape, j3, f3, j4, j5, j6, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10716b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 12582912;
                if ((i5 & 256) != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14941v(j4)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i6 |= i13;
                }
                if ((i5 & 512) != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14941v(j5)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i14;
                }
                if ((i5 & 1024) != 0) {
                    i15 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14941v(j6)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i4 | i16;
                } else {
                    i15 = i4;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i15 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerMo14944y.mo14941v(j7)) {
                        i17 = 32;
                    } else {
                        i17 = 16;
                    }
                    i15 |= i17;
                }
                if ((306783379 & i6) != 306783378) {
                    if (i18 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                    }
                    int i110 = i6 >> 12;
                    SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10712b(Composer composer2, int i20) {
                            if ((i20 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                            final Function2 function6 = function3;
                            final Function2 function7 = function4;
                            final Function2 function8 = function5;
                            long j8 = j5;
                            long j9 = j6;
                            long j10 = j7;
                            long j11 = j4;
                            Function2 function9 = function2;
                            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(-1924971291);
                            if (function6 != null) {
                                CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10713b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                        }
                                        ColumnScope columnScope = columnScopeInstance;
                                        Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                        Function2 function10 = function6;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion5.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                        Function2 function2M19970b2 = companion5.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10713b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            }
                            composer2.mo14933n();
                            composer2.mo14936q(-1924961479);
                            if (function7 != null) {
                                ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10714b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                        }
                                        Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                        Function2 function10 = function7;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion4.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                        Function2 function2M19970b2 = companion4.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10714b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 384);
                            }
                            composer2.mo14933n();
                            composer2.mo14936q(-1924936431);
                            if (function8 != null) {
                                ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10715b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                        }
                                        ColumnScope columnScope = columnScopeInstance;
                                        Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                        Function2 function10 = function8;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion5.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                        Function2 function2M19970b2 = companion5.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10715b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 384);
                            }
                            composer2.mo14933n();
                            Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                            composer2.mo14926g();
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10712b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i110 & 896) | ((i6 >> 9) & 57344), 104);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                } else {
                    if (i18 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                    }
                    int i111 = i6 >> 12;
                    SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10712b(Composer composer2, int i20) {
                            if ((i20 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                            final Function2 function6 = function3;
                            final Function2 function7 = function4;
                            final Function2 function8 = function5;
                            long j8 = j5;
                            long j9 = j6;
                            long j10 = j7;
                            long j11 = j4;
                            Function2 function9 = function2;
                            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(-1924971291);
                            if (function6 != null) {
                                CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10713b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                        }
                                        ColumnScope columnScope = columnScopeInstance;
                                        Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                        Function2 function10 = function6;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion5.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                        Function2 function2M19970b2 = companion5.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10713b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            }
                            composer2.mo14933n();
                            composer2.mo14936q(-1924961479);
                            if (function7 != null) {
                                ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10714b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                        }
                                        Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                        Function2 function10 = function7;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion4.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                        Function2 function2M19970b2 = companion4.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10714b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 384);
                            }
                            composer2.mo14933n();
                            composer2.mo14936q(-1924936431);
                            if (function8 != null) {
                                ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10715b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                        }
                                        ColumnScope columnScope = columnScopeInstance;
                                        Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                        Function2 function10 = function8;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion5.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                        Function2 function2M19970b2 = companion5.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10715b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 384);
                            }
                            composer2.mo14933n();
                            Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                            composer2.mo14926g();
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10712b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i111 & 896) | ((i6 >> 9) & 57344), 104);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10716b(Composer composer2, int i20) {
                            AlertDialogKt.m10699b(function2, modifier4, function3, function4, function5, shape, j3, f3, j4, j5, j6, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10716b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 196608;
            if ((i5 & 64) != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14941v(j3)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i6 |= i11;
            }
            if ((i5 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i6 |= i12;
                }
                if ((i5 & 256) != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14941v(j4)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i6 |= i13;
                }
                if ((i5 & 512) != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14941v(j5)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i14;
                }
                if ((i5 & 1024) != 0) {
                    i15 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14941v(j6)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i4 | i16;
                } else {
                    i15 = i4;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i15 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerMo14944y.mo14941v(j7)) {
                        i17 = 32;
                    } else {
                        i17 = 16;
                    }
                    i15 |= i17;
                }
                if ((306783379 & i6) != 306783378) {
                    if (i18 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                    }
                    int i112 = i6 >> 12;
                    SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10712b(Composer composer2, int i20) {
                            if ((i20 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                            final Function2 function6 = function3;
                            final Function2 function7 = function4;
                            final Function2 function8 = function5;
                            long j8 = j5;
                            long j9 = j6;
                            long j10 = j7;
                            long j11 = j4;
                            Function2 function9 = function2;
                            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(-1924971291);
                            if (function6 != null) {
                                CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10713b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                        }
                                        ColumnScope columnScope = columnScopeInstance;
                                        Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                        Function2 function10 = function6;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion5.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                        Function2 function2M19970b2 = companion5.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10713b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            }
                            composer2.mo14933n();
                            composer2.mo14936q(-1924961479);
                            if (function7 != null) {
                                ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10714b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                        }
                                        Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                        Function2 function10 = function7;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion4.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                        Function2 function2M19970b2 = companion4.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10714b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 384);
                            }
                            composer2.mo14933n();
                            composer2.mo14936q(-1924936431);
                            if (function8 != null) {
                                ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10715b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                        }
                                        ColumnScope columnScope = columnScopeInstance;
                                        Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                        Function2 function10 = function8;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion5.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                        Function2 function2M19970b2 = companion5.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10715b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 384);
                            }
                            composer2.mo14933n();
                            Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                            composer2.mo14926g();
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10712b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i112 & 896) | ((i6 >> 9) & 57344), 104);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                } else {
                    if (i18 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                    }
                    int i113 = i6 >> 12;
                    SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10712b(Composer composer2, int i20) {
                            if ((i20 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                            final Function2 function6 = function3;
                            final Function2 function7 = function4;
                            final Function2 function8 = function5;
                            long j8 = j5;
                            long j9 = j6;
                            long j10 = j7;
                            long j11 = j4;
                            Function2 function9 = function2;
                            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(-1924971291);
                            if (function6 != null) {
                                CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10713b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                        }
                                        ColumnScope columnScope = columnScopeInstance;
                                        Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                        Function2 function10 = function6;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion5.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                        Function2 function2M19970b2 = companion5.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10713b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            }
                            composer2.mo14933n();
                            composer2.mo14936q(-1924961479);
                            if (function7 != null) {
                                ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10714b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                        }
                                        Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                        Function2 function10 = function7;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion4.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                        Function2 function2M19970b2 = companion4.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10714b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 384);
                            }
                            composer2.mo14933n();
                            composer2.mo14936q(-1924936431);
                            if (function8 != null) {
                                ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10715b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                        }
                                        ColumnScope columnScope = columnScopeInstance;
                                        Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                        Function2 function10 = function8;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion5.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                        Function2 function2M19970b2 = companion5.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10715b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 384);
                            }
                            composer2.mo14933n();
                            Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                            composer2.mo14926g();
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10712b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i113 & 896) | ((i6 >> 9) & 57344), 104);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10716b(Composer composer2, int i20) {
                            AlertDialogKt.m10699b(function2, modifier4, function3, function4, function5, shape, j3, f3, j4, j5, j6, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10716b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 12582912;
            if ((i5 & 256) != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14941v(j4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i6 |= i13;
            }
            if ((i5 & 512) != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14941v(j5)) {
                    i14 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i14 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i14;
            }
            if ((i5 & 1024) != 0) {
                i15 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14941v(j6)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i4 | i16;
            } else {
                i15 = i4;
            }
            if ((i5 & C13781a.f101803n) != 0) {
                i15 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerMo14944y.mo14941v(j7)) {
                    i17 = 32;
                } else {
                    i17 = 16;
                }
                i15 |= i17;
            }
            if ((306783379 & i6) != 306783378) {
                if (i18 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                }
                int i114 = i6 >> 12;
                SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10712b(Composer composer2, int i20) {
                        if ((i20 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                        final Function2 function6 = function3;
                        final Function2 function7 = function4;
                        final Function2 function8 = function5;
                        long j8 = j5;
                        long j9 = j6;
                        long j10 = j7;
                        long j11 = j4;
                        Function2 function9 = function2;
                        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(-1924971291);
                        if (function6 != null) {
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10713b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                    }
                                    ColumnScope columnScope = columnScopeInstance;
                                    Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                    Alignment.Companion companion4 = Alignment.INSTANCE;
                                    Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                    Function2 function10 = function6;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion5.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                    Function2 function2M19970b2 = companion5.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10713b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        }
                        composer2.mo14933n();
                        composer2.mo14936q(-1924961479);
                        if (function7 != null) {
                            ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10714b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                    }
                                    Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                    Function2 function10 = function7;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion4.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                    Function2 function2M19970b2 = companion4.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10714b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 384);
                        }
                        composer2.mo14933n();
                        composer2.mo14936q(-1924936431);
                        if (function8 != null) {
                            ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10715b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                    }
                                    ColumnScope columnScope = columnScopeInstance;
                                    Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                    Alignment.Companion companion4 = Alignment.INSTANCE;
                                    Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                    Function2 function10 = function8;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion5.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                    Function2 function2M19970b2 = companion5.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10715b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 384);
                        }
                        composer2.mo14933n();
                        Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                        composer2.mo14926g();
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10712b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i114 & 896) | ((i6 >> 9) & 57344), 104);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                if (i18 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                }
                int i115 = i6 >> 12;
                SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10712b(Composer composer2, int i20) {
                        if ((i20 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                        final Function2 function6 = function3;
                        final Function2 function7 = function4;
                        final Function2 function8 = function5;
                        long j8 = j5;
                        long j9 = j6;
                        long j10 = j7;
                        long j11 = j4;
                        Function2 function9 = function2;
                        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(-1924971291);
                        if (function6 != null) {
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10713b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                    }
                                    ColumnScope columnScope = columnScopeInstance;
                                    Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                    Alignment.Companion companion4 = Alignment.INSTANCE;
                                    Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                    Function2 function10 = function6;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion5.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                    Function2 function2M19970b2 = companion5.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10713b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        }
                        composer2.mo14933n();
                        composer2.mo14936q(-1924961479);
                        if (function7 != null) {
                            ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10714b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                    }
                                    Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                    Function2 function10 = function7;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion4.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                    Function2 function2M19970b2 = companion4.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10714b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 384);
                        }
                        composer2.mo14933n();
                        composer2.mo14936q(-1924936431);
                        if (function8 != null) {
                            ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10715b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                    }
                                    ColumnScope columnScope = columnScopeInstance;
                                    Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                    Alignment.Companion companion4 = Alignment.INSTANCE;
                                    Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                    Function2 function10 = function8;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion5.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                    Function2 function2M19970b2 = companion5.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10715b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 384);
                        }
                        composer2.mo14933n();
                        Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                        composer2.mo14926g();
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10712b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i115 & 896) | ((i6 >> 9) & 57344), 104);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10716b(Composer composer2, int i20) {
                        AlertDialogKt.m10699b(function2, modifier4, function3, function4, function5, shape, j3, f3, j4, j5, j6, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10716b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 48;
        modifier2 = modifier;
        if ((i5 & 4) != 0) {
            i6 |= 384;
        } else if ((i3 & 384) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i7 = 256;
            } else {
                i7 = 128;
            }
            i6 |= i7;
        }
        if ((i5 & 8) != 0) {
            i6 |= 3072;
        } else if ((i3 & 3072) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i8 = C13781a.f101803n;
            } else {
                i8 = 1024;
            }
            i6 |= i8;
        }
        if ((i5 & 16) != 0) {
            i6 |= 24576;
        } else if ((i3 & 24576) == 0) {
            if (composerMo14944y.mo14911N(function5)) {
                i9 = Http2.INITIAL_MAX_FRAME_SIZE;
            } else {
                i9 = Segment.SIZE;
            }
            i6 |= i9;
        }
        if ((i5 & 32) != 0) {
            if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(shape)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i6 |= i10;
            }
            if ((i5 & 64) != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14941v(j3)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i6 |= i11;
            }
            if ((i5 & 128) != 0) {
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14939t(f3)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i6 |= i12;
                }
                if ((i5 & 256) != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14941v(j4)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i6 |= i13;
                }
                if ((i5 & 512) != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14941v(j5)) {
                        i14 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i14 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i14;
                }
                if ((i5 & 1024) != 0) {
                    i15 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14941v(j6)) {
                        i16 = 4;
                    } else {
                        i16 = 2;
                    }
                    i15 = i4 | i16;
                } else {
                    i15 = i4;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i15 |= 48;
                } else if ((i4 & 48) == 0) {
                    if (composerMo14944y.mo14941v(j7)) {
                        i17 = 32;
                    } else {
                        i17 = 16;
                    }
                    i15 |= i17;
                }
                if ((306783379 & i6) != 306783378) {
                    if (i18 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                    }
                    int i116 = i6 >> 12;
                    SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10712b(Composer composer2, int i20) {
                            if ((i20 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                            final Function2 function6 = function3;
                            final Function2 function7 = function4;
                            final Function2 function8 = function5;
                            long j8 = j5;
                            long j9 = j6;
                            long j10 = j7;
                            long j11 = j4;
                            Function2 function9 = function2;
                            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(-1924971291);
                            if (function6 != null) {
                                CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10713b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                        }
                                        ColumnScope columnScope = columnScopeInstance;
                                        Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                        Function2 function10 = function6;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion5.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                        Function2 function2M19970b2 = companion5.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10713b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            }
                            composer2.mo14933n();
                            composer2.mo14936q(-1924961479);
                            if (function7 != null) {
                                ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10714b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                        }
                                        Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                        Function2 function10 = function7;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion4.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                        Function2 function2M19970b2 = companion4.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10714b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 384);
                            }
                            composer2.mo14933n();
                            composer2.mo14936q(-1924936431);
                            if (function8 != null) {
                                ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10715b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                        }
                                        ColumnScope columnScope = columnScopeInstance;
                                        Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                        Function2 function10 = function8;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion5.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                        Function2 function2M19970b2 = companion5.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10715b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 384);
                            }
                            composer2.mo14933n();
                            Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                            composer2.mo14926g();
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10712b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i116 & 896) | ((i6 >> 9) & 57344), 104);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                } else {
                    if (i18 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                    }
                    int i117 = i6 >> 12;
                    SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10712b(Composer composer2, int i20) {
                            if ((i20 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                            }
                            Modifier.Companion companion = Modifier.INSTANCE;
                            Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                            final Function2 function6 = function3;
                            final Function2 function7 = function4;
                            final Function2 function8 = function5;
                            long j8 = j5;
                            long j9 = j6;
                            long j10 = j7;
                            long j11 = j4;
                            Function2 function9 = function2;
                            Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                            Alignment.Companion companion2 = Alignment.INSTANCE;
                            MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                            composer2.mo14936q(-1924971291);
                            if (function6 != null) {
                                CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10713b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                        }
                                        ColumnScope columnScope = columnScopeInstance;
                                        Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                        Function2 function10 = function6;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion5.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                        Function2 function2M19970b2 = companion5.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10713b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                            }
                            composer2.mo14933n();
                            composer2.mo14936q(-1924961479);
                            if (function7 != null) {
                                ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10714b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                        }
                                        Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                        Function2 function10 = function7;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion4.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                        Function2 function2M19970b2 = companion4.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10714b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 384);
                            }
                            composer2.mo14933n();
                            composer2.mo14936q(-1924936431);
                            if (function8 != null) {
                                ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10715b(Composer composer3, int i21) {
                                        if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                            composer3.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                        }
                                        ColumnScope columnScope = columnScopeInstance;
                                        Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                        Alignment.Companion companion4 = Alignment.INSTANCE;
                                        Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                        Function2 function10 = function8;
                                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                        int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                        CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                        ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                        Function0 function0M19969a2 = companion5.m19969a();
                                        if (!(composer3.mo14945z() instanceof Applier)) {
                                            ComposablesKt.m14893c();
                                        }
                                        composer3.mo14928i();
                                        if (composer3.mo14943x()) {
                                            composer3.mo14915R(function0M19969a2);
                                        } else {
                                            composer3.mo14924e();
                                        }
                                        Composer composerM15873a2 = Updater.m15873a(composer3);
                                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                        Function2 function2M19970b2 = companion5.m19970b();
                                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                        }
                                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                        function10.invoke(composer3, 0);
                                        composer3.mo14926g();
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10715b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer2, 54), composer2, 384);
                            }
                            composer2.mo14933n();
                            Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                            int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                            Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                            Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                            Function2 function2M19970b2 = companion3.m19970b();
                            if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                            }
                            Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                            composer2.mo14926g();
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10712b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i117 & 896) | ((i6 >> 9) & 57344), 104);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10716b(Composer composer2, int i20) {
                            AlertDialogKt.m10699b(function2, modifier4, function3, function4, function5, shape, j3, f3, j4, j5, j6, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10716b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 12582912;
            if ((i5 & 256) != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14941v(j4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i6 |= i13;
            }
            if ((i5 & 512) != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14941v(j5)) {
                    i14 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i14 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i14;
            }
            if ((i5 & 1024) != 0) {
                i15 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14941v(j6)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i4 | i16;
            } else {
                i15 = i4;
            }
            if ((i5 & C13781a.f101803n) != 0) {
                i15 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerMo14944y.mo14941v(j7)) {
                    i17 = 32;
                } else {
                    i17 = 16;
                }
                i15 |= i17;
            }
            if ((306783379 & i6) != 306783378) {
                if (i18 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                }
                int i118 = i6 >> 12;
                SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10712b(Composer composer2, int i20) {
                        if ((i20 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                        final Function2 function6 = function3;
                        final Function2 function7 = function4;
                        final Function2 function8 = function5;
                        long j8 = j5;
                        long j9 = j6;
                        long j10 = j7;
                        long j11 = j4;
                        Function2 function9 = function2;
                        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(-1924971291);
                        if (function6 != null) {
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10713b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                    }
                                    ColumnScope columnScope = columnScopeInstance;
                                    Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                    Alignment.Companion companion4 = Alignment.INSTANCE;
                                    Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                    Function2 function10 = function6;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion5.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                    Function2 function2M19970b2 = companion5.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10713b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        }
                        composer2.mo14933n();
                        composer2.mo14936q(-1924961479);
                        if (function7 != null) {
                            ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10714b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                    }
                                    Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                    Function2 function10 = function7;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion4.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                    Function2 function2M19970b2 = companion4.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10714b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 384);
                        }
                        composer2.mo14933n();
                        composer2.mo14936q(-1924936431);
                        if (function8 != null) {
                            ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10715b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                    }
                                    ColumnScope columnScope = columnScopeInstance;
                                    Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                    Alignment.Companion companion4 = Alignment.INSTANCE;
                                    Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                    Function2 function10 = function8;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion5.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                    Function2 function2M19970b2 = companion5.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10715b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 384);
                        }
                        composer2.mo14933n();
                        Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                        composer2.mo14926g();
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10712b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i118 & 896) | ((i6 >> 9) & 57344), 104);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                if (i18 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                }
                int i119 = i6 >> 12;
                SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10712b(Composer composer2, int i20) {
                        if ((i20 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                        final Function2 function6 = function3;
                        final Function2 function7 = function4;
                        final Function2 function8 = function5;
                        long j8 = j5;
                        long j9 = j6;
                        long j10 = j7;
                        long j11 = j4;
                        Function2 function9 = function2;
                        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(-1924971291);
                        if (function6 != null) {
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10713b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                    }
                                    ColumnScope columnScope = columnScopeInstance;
                                    Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                    Alignment.Companion companion4 = Alignment.INSTANCE;
                                    Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                    Function2 function10 = function6;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion5.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                    Function2 function2M19970b2 = companion5.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10713b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        }
                        composer2.mo14933n();
                        composer2.mo14936q(-1924961479);
                        if (function7 != null) {
                            ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10714b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                    }
                                    Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                    Function2 function10 = function7;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion4.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                    Function2 function2M19970b2 = companion4.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10714b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 384);
                        }
                        composer2.mo14933n();
                        composer2.mo14936q(-1924936431);
                        if (function8 != null) {
                            ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10715b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                    }
                                    ColumnScope columnScope = columnScopeInstance;
                                    Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                    Alignment.Companion companion4 = Alignment.INSTANCE;
                                    Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                    Function2 function10 = function8;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion5.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                    Function2 function2M19970b2 = companion5.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10715b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 384);
                        }
                        composer2.mo14933n();
                        Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                        composer2.mo14926g();
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10712b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i119 & 896) | ((i6 >> 9) & 57344), 104);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10716b(Composer composer2, int i20) {
                        AlertDialogKt.m10699b(function2, modifier4, function3, function4, function5, shape, j3, f3, j4, j5, j6, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10716b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 196608;
        if ((i5 & 64) != 0) {
            i6 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14941v(j3)) {
                i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i11 = 524288;
            }
            i6 |= i11;
        }
        if ((i5 & 128) != 0) {
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14939t(f3)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i6 |= i12;
            }
            if ((i5 & 256) != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14941v(j4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i6 |= i13;
            }
            if ((i5 & 512) != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14941v(j5)) {
                    i14 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i14 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i14;
            }
            if ((i5 & 1024) != 0) {
                i15 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14941v(j6)) {
                    i16 = 4;
                } else {
                    i16 = 2;
                }
                i15 = i4 | i16;
            } else {
                i15 = i4;
            }
            if ((i5 & C13781a.f101803n) != 0) {
                i15 |= 48;
            } else if ((i4 & 48) == 0) {
                if (composerMo14944y.mo14941v(j7)) {
                    i17 = 32;
                } else {
                    i17 = 16;
                }
                i15 |= i17;
            }
            if ((306783379 & i6) != 306783378) {
                if (i18 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                }
                int i1110 = i6 >> 12;
                SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10712b(Composer composer2, int i20) {
                        if ((i20 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                        final Function2 function6 = function3;
                        final Function2 function7 = function4;
                        final Function2 function8 = function5;
                        long j8 = j5;
                        long j9 = j6;
                        long j10 = j7;
                        long j11 = j4;
                        Function2 function9 = function2;
                        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(-1924971291);
                        if (function6 != null) {
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10713b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                    }
                                    ColumnScope columnScope = columnScopeInstance;
                                    Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                    Alignment.Companion companion4 = Alignment.INSTANCE;
                                    Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                    Function2 function10 = function6;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion5.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                    Function2 function2M19970b2 = companion5.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10713b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        }
                        composer2.mo14933n();
                        composer2.mo14936q(-1924961479);
                        if (function7 != null) {
                            ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10714b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                    }
                                    Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                    Function2 function10 = function7;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion4.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                    Function2 function2M19970b2 = companion4.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10714b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 384);
                        }
                        composer2.mo14933n();
                        composer2.mo14936q(-1924936431);
                        if (function8 != null) {
                            ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10715b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                    }
                                    ColumnScope columnScope = columnScopeInstance;
                                    Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                    Alignment.Companion companion4 = Alignment.INSTANCE;
                                    Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                    Function2 function10 = function8;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion5.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                    Function2 function2M19970b2 = companion5.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10715b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 384);
                        }
                        composer2.mo14933n();
                        Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                        composer2.mo14926g();
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10712b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i1110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1110 & 896) | ((i6 >> 9) & 57344), 104);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            } else {
                if (i18 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
                }
                int i1111 = i6 >> 12;
                SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10712b(Composer composer2, int i20) {
                        if ((i20 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                        }
                        Modifier.Companion companion = Modifier.INSTANCE;
                        Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                        final Function2 function6 = function3;
                        final Function2 function7 = function4;
                        final Function2 function8 = function5;
                        long j8 = j5;
                        long j9 = j6;
                        long j10 = j7;
                        long j11 = j4;
                        Function2 function9 = function2;
                        Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                        Alignment.Companion companion2 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                        composer2.mo14936q(-1924971291);
                        if (function6 != null) {
                            CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10713b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                    }
                                    ColumnScope columnScope = columnScopeInstance;
                                    Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                    Alignment.Companion companion4 = Alignment.INSTANCE;
                                    Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                    Function2 function10 = function6;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion5.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                    Function2 function2M19970b2 = companion5.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10713b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                        }
                        composer2.mo14933n();
                        composer2.mo14936q(-1924961479);
                        if (function7 != null) {
                            ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10714b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                    }
                                    Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                    Function2 function10 = function7;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion4.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                    Function2 function2M19970b2 = companion4.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10714b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 384);
                        }
                        composer2.mo14933n();
                        composer2.mo14936q(-1924936431);
                        if (function8 != null) {
                            ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10715b(Composer composer3, int i21) {
                                    if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                        composer3.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                    }
                                    ColumnScope columnScope = columnScopeInstance;
                                    Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                    Alignment.Companion companion4 = Alignment.INSTANCE;
                                    Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                    Function2 function10 = function8;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                    int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                    ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a2 = companion5.m19969a();
                                    if (!(composer3.mo14945z() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer3.mo14928i();
                                    if (composer3.mo14943x()) {
                                        composer3.mo14915R(function0M19969a2);
                                    } else {
                                        composer3.mo14924e();
                                    }
                                    Composer composerM15873a2 = Updater.m15873a(composer3);
                                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                    Function2 function2M19970b2 = companion5.m19970b();
                                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                    }
                                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function10.invoke(composer3, 0);
                                    composer3.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10715b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer2, 54), composer2, 384);
                        }
                        composer2.mo14933n();
                        Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                        int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                        Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                        Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                        Function2 function2M19970b2 = companion3.m19970b();
                        if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                            composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                            composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                        }
                        Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                        composer2.mo14926g();
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10712b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i1111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1111 & 896) | ((i6 >> 9) & 57344), 104);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10716b(Composer composer2, int i20) {
                        AlertDialogKt.m10699b(function2, modifier4, function3, function4, function5, shape, j3, f3, j4, j5, j6, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10716b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 12582912;
        if ((i5 & 256) != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14941v(j4)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i6 |= i13;
        }
        if ((i5 & 512) != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14941v(j5)) {
                i14 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i14 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i14;
        }
        if ((i5 & 1024) != 0) {
            i15 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14941v(j6)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i15 = i4 | i16;
        } else {
            i15 = i4;
        }
        if ((i5 & C13781a.f101803n) != 0) {
            i15 |= 48;
        } else if ((i4 & 48) == 0) {
            if (composerMo14944y.mo14941v(j7)) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            i15 |= i17;
        }
        if ((306783379 & i6) != 306783378) {
            if (i18 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
            }
            int i1112 = i6 >> 12;
            SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10712b(Composer composer2, int i20) {
                    if ((i20 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                    final Function2 function6 = function3;
                    final Function2 function7 = function4;
                    final Function2 function8 = function5;
                    long j8 = j5;
                    long j9 = j6;
                    long j10 = j7;
                    long j11 = j4;
                    Function2 function9 = function2;
                    Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion3.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    Function2 function2M19970b = companion3.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                    final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                    composer2.mo14936q(-1924971291);
                    if (function6 != null) {
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10713b(Composer composer3, int i21) {
                                if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                }
                                ColumnScope columnScope = columnScopeInstance;
                                Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                Alignment.Companion companion4 = Alignment.INSTANCE;
                                Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                Function2 function10 = function6;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion5.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                Function2 function2M19970b2 = companion5.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function10.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10713b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    }
                    composer2.mo14933n();
                    composer2.mo14936q(-1924961479);
                    if (function7 != null) {
                        ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10714b(Composer composer3, int i21) {
                                if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                }
                                Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                Function2 function10 = function7;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion4.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                Function2 function2M19970b2 = companion4.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function10.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10714b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 384);
                    }
                    composer2.mo14933n();
                    composer2.mo14936q(-1924936431);
                    if (function8 != null) {
                        ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10715b(Composer composer3, int i21) {
                                if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                }
                                ColumnScope columnScope = columnScopeInstance;
                                Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                Alignment.Companion companion4 = Alignment.INSTANCE;
                                Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                Function2 function10 = function8;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion5.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                Function2 function2M19970b2 = companion5.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function10.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10715b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 384);
                    }
                    composer2.mo14933n();
                    Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                    Function2 function2M19970b2 = companion3.m19970b();
                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                    composer2.mo14926g();
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10712b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i1112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1112 & 896) | ((i6 >> 9) & 57344), 104);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        } else {
            if (i18 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1522575799, i6, i15, "androidx.compose.material3.AlertDialogContent (AlertDialog.kt:293)");
            }
            int i1113 = i6 >> 12;
            SurfaceKt.m12940a(modifier3, shape, j3, 0L, f3, 0.0f, null, ComposableLambdaKt.m16516e(-2126308228, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10712b(Composer composer2, int i20) {
                    if ((i20 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2126308228, i20, -1, "androidx.compose.material3.AlertDialogContent.<anonymous> (AlertDialog.kt:300)");
                    }
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM5390h = PaddingKt.m5390h(companion, AlertDialogKt.f15735e);
                    final Function2 function6 = function3;
                    final Function2 function7 = function4;
                    final Function2 function8 = function5;
                    long j8 = j5;
                    long j9 = j6;
                    long j10 = j7;
                    long j11 = j4;
                    Function2 function9 = function2;
                    Arrangement.Vertical verticalM5027h = Arrangement.f7231a.m5027h();
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyM5098a = ColumnKt.m5098a(verticalM5027h, companion2.m16919k(), composer2, 0);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierM5390h);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion3.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5098a, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    Function2 function2M19970b = companion3.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                    final ColumnScope columnScopeInstance = ColumnScopeInstance.f7322a;
                    composer2.mo14936q(-1924971291);
                    if (function6 != null) {
                        CompositionLocalKt.m15169b(ContentColorKt.m11360a().m15383d(Color.m17822h(j8)), ComposableLambdaKt.m16516e(934657765, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10713b(Composer composer3, int i21) {
                                if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(934657765, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:303)");
                                }
                                ColumnScope columnScope = columnScopeInstance;
                                Modifier modifierM5390h2 = PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15736f);
                                Alignment.Companion companion4 = Alignment.INSTANCE;
                                Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16915g());
                                Function2 function10 = function6;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion5.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                Function2 function2M19970b2 = companion5.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function10.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10713b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, ProvidedValue.f24868i | 48);
                    }
                    composer2.mo14933n();
                    composer2.mo14936q(-1924961479);
                    if (function7 != null) {
                        ProvideContentColorTextStyleKt.m13848a(j9, TypographyKt.m13460c(DialogTokens.f22966a.m14136f(), composer2, 6), ComposableLambdaKt.m16516e(434448772, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10714b(Composer composer3, int i21) {
                                if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(434448772, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:313)");
                                }
                                Modifier modifierMo5109b = columnScopeInstance.mo5109b(PaddingKt.m5390h(Modifier.INSTANCE, AlertDialogKt.f15737g), function6 == null ? Alignment.INSTANCE.m16919k() : Alignment.INSTANCE.m16915g());
                                Function2 function10 = function7;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion4.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion4.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion4.m19973e());
                                Function2 function2M19970b2 = companion4.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion4.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function10.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10714b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 384);
                    }
                    composer2.mo14933n();
                    composer2.mo14936q(-1924936431);
                    if (function8 != null) {
                        ProvideContentColorTextStyleKt.m13848a(j10, TypographyKt.m13460c(DialogTokens.f22966a.m14139i(), composer2, 6), ComposableLambdaKt.m16516e(-796843771, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$1$1$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10715b(Composer composer3, int i21) {
                                if ((i21 & 3) == 2 && composer3.mo14921b()) {
                                    composer3.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-796843771, i21, -1, "androidx.compose.material3.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:334)");
                                }
                                ColumnScope columnScope = columnScopeInstance;
                                Modifier modifierM5390h2 = PaddingKt.m5390h(columnScope.mo5108a(Modifier.INSTANCE, 1.0f, false), AlertDialogKt.f15738h);
                                Alignment.Companion companion4 = Alignment.INSTANCE;
                                Modifier modifierMo5109b = columnScope.mo5109b(modifierM5390h2, companion4.m16919k());
                                Function2 function10 = function8;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion4.m16923o(), false);
                                int iM14891a2 = ComposablesKt.m14891a(composer3, 0);
                                CompositionLocalMap compositionLocalMapMo14923d2 = composer3.mo14923d();
                                Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer3, modifierMo5109b);
                                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a2 = companion5.m19969a();
                                if (!(composer3.mo14945z() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer3.mo14928i();
                                if (composer3.mo14943x()) {
                                    composer3.mo14915R(function0M19969a2);
                                } else {
                                    composer3.mo14924e();
                                }
                                Composer composerM15873a2 = Updater.m15873a(composer3);
                                Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion5.m19971c());
                                Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion5.m19973e());
                                Function2 function2M19970b2 = companion5.m19970b();
                                if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                                    composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                                    composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                                }
                                Updater.m15877e(composerM15873a2, modifierM16934e2, companion5.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function10.invoke(composer3, 0);
                                composer3.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10715b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer2, 54), composer2, 384);
                    }
                    composer2.mo14933n();
                    Modifier modifierMo5109b = columnScopeInstance.mo5109b(companion, companion2.m16918j());
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(companion2.m16923o(), false);
                    int iM14891a2 = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d2 = composer2.mo14923d();
                    Modifier modifierM16934e2 = ComposedModifierKt.m16934e(composer2, modifierMo5109b);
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
                    Updater.m15877e(composerM15873a2, measurePolicyM5080h, companion3.m19971c());
                    Updater.m15877e(composerM15873a2, compositionLocalMapMo14923d2, companion3.m19973e());
                    Function2 function2M19970b2 = companion3.m19970b();
                    if (composerM15873a2.mo14943x() || !Intrinsics.m151739e(composerM15873a2.mo14909L(), Integer.valueOf(iM14891a2))) {
                        composerM15873a2.mo14902E(Integer.valueOf(iM14891a2));
                        composerM15873a2.mo14922c(Integer.valueOf(iM14891a2), function2M19970b2);
                    }
                    Updater.m15877e(composerM15873a2, modifierM16934e2, companion3.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    ProvideContentColorTextStyleKt.m13848a(j11, TypographyKt.m13460c(DialogTokens.f22966a.m14132b(), composer2, 6), function9, composer2, 0);
                    composer2.mo14926g();
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10712b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i6 >> 3) & 14) | 12582912 | (i1113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i1113 & 896) | ((i6 >> 9) & 57344), 104);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogContent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10716b(Composer composer2, int i20) {
                    AlertDialogKt.m10699b(function2, modifier4, function3, function4, function5, shape, j3, f3, j4, j5, j6, j7, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10716b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m10700c(final float f3, final float f4, final Function2 function2, Composer composer, final int i3) {
        int i4;
        Composer composerMo14944y = composer.mo14944y(586821353);
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14939t(f3) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerMo14944y.mo14939t(f4) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(586821353, i4, -1, "androidx.compose.material3.AlertDialogFlowRow (AlertDialog.kt:364)");
            }
            boolean z2 = ((i4 & 14) == 4) | ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new MeasurePolicy() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogFlowRow$1$1
                    /* JADX INFO: renamed from: e */
                    private static final boolean m10717e(List list, Ref.IntRef intRef, MeasureScope measureScope, float f5, long j3, Placeable placeable) {
                        return list.isEmpty() || (intRef.f175967b + measureScope.mo4391b1(f5)) + placeable.getWidth() <= Constraints.m23518l(j3);
                    }

                    /* JADX INFO: renamed from: f */
                    private static final void m10718f(List list, Ref.IntRef intRef, MeasureScope measureScope, float f5, List list2, List list3, Ref.IntRef intRef2, List list4, Ref.IntRef intRef3, Ref.IntRef intRef4) {
                        if (!list.isEmpty()) {
                            intRef.f175967b += measureScope.mo4391b1(f5);
                        }
                        list.add(0, CollectionsKt.m151137o1(list2));
                        list3.add(Integer.valueOf(intRef2.f175967b));
                        list4.add(Integer.valueOf(intRef.f175967b));
                        intRef.f175967b += intRef2.f175967b;
                        intRef3.f175967b = Math.max(intRef3.f175967b, intRef4.f175967b);
                        list2.clear();
                        intRef4.f175967b = 0;
                        intRef2.f175967b = 0;
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: a */
                    public final MeasureResult mo2693a(final MeasureScope measureScope, List list, long j3) {
                        Ref.IntRef intRef;
                        Ref.IntRef intRef2;
                        final ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        Ref.IntRef intRef3 = new Ref.IntRef();
                        Ref.IntRef intRef4 = new Ref.IntRef();
                        ArrayList arrayList4 = new ArrayList();
                        Ref.IntRef intRef5 = new Ref.IntRef();
                        Ref.IntRef intRef6 = new Ref.IntRef();
                        float f5 = f3;
                        float f6 = f4;
                        int size = list.size();
                        int i5 = 0;
                        while (i5 < size) {
                            ArrayList arrayList5 = arrayList3;
                            Ref.IntRef intRef7 = intRef3;
                            Placeable placeableMo19637f0 = ((Measurable) list.get(i5)).mo19637f0(j3);
                            int i6 = i5;
                            float f7 = f6;
                            int i7 = size;
                            float f8 = f5;
                            if (m10717e(arrayList4, intRef5, measureScope, f5, j3, placeableMo19637f0)) {
                                intRef = intRef5;
                            } else {
                                intRef = intRef5;
                                m10718f(arrayList, intRef4, measureScope, f7, arrayList4, arrayList2, intRef6, arrayList5, intRef7, intRef);
                            }
                            if (arrayList4.isEmpty()) {
                                intRef2 = intRef;
                            } else {
                                intRef2 = intRef;
                                intRef2.f175967b += measureScope.mo4391b1(f8);
                            }
                            ArrayList arrayList6 = arrayList4;
                            arrayList6.add(placeableMo19637f0);
                            intRef2.f175967b += placeableMo19637f0.getWidth();
                            intRef6.f175967b = Math.max(intRef6.f175967b, placeableMo19637f0.getHeight());
                            i5 = i6 + 1;
                            intRef5 = intRef2;
                            f5 = f8;
                            intRef6 = intRef6;
                            arrayList3 = arrayList5;
                            intRef3 = intRef7;
                            size = i7;
                            arrayList4 = arrayList6;
                            f6 = f7;
                        }
                        ArrayList arrayList7 = arrayList4;
                        final ArrayList arrayList8 = arrayList3;
                        Ref.IntRef intRef8 = intRef3;
                        Ref.IntRef intRef9 = intRef6;
                        Ref.IntRef intRef10 = intRef5;
                        if (!arrayList7.isEmpty()) {
                            m10718f(arrayList, intRef4, measureScope, f4, arrayList7, arrayList2, intRef9, arrayList8, intRef8, intRef10);
                        }
                        final int iMax = Math.max(intRef8.f175967b, Constraints.m23520n(j3));
                        int iMax2 = Math.max(intRef4.f175967b, Constraints.m23519m(j3));
                        final float f9 = f3;
                        return AbstractC1627e.m19872b(measureScope, iMax, iMax2, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogFlowRow$1$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10719b(Placeable.PlacementScope placementScope) {
                                List list2 = arrayList;
                                MeasureScope measureScope2 = measureScope;
                                float f10 = f9;
                                int i8 = iMax;
                                List list3 = arrayList8;
                                int size2 = list2.size();
                                for (int i9 = 0; i9 < size2; i9++) {
                                    List list4 = (List) list2.get(i9);
                                    int size3 = list4.size();
                                    int[] iArr = new int[size3];
                                    int i10 = 0;
                                    while (i10 < size3) {
                                        iArr[i10] = ((Placeable) list4.get(i10)).getWidth() + (i10 < CollectionsKt.m151044p(list4) ? measureScope2.mo4391b1(f10) : 0);
                                        i10++;
                                    }
                                    Arrangement.Horizontal horizontalM5022c = Arrangement.f7231a.m5022c();
                                    int[] iArr2 = new int[size3];
                                    for (int i11 = 0; i11 < size3; i11++) {
                                        iArr2[i11] = 0;
                                    }
                                    horizontalM5022c.mo5040b(measureScope2, i8, iArr, measureScope2.getLayoutDirection(), iArr2);
                                    int size4 = list4.size();
                                    for (int i12 = 0; i12 < size4; i12++) {
                                        Placeable.PlacementScope.m19798i(placementScope, (Placeable) list4.get(i12), iArr2[i12], ((Number) list3.get(i9)).intValue(), 0.0f, 4, null);
                                    }
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10719b((Placeable.PlacementScope) obj);
                                return Unit.f175455a;
                            }
                        }, 4, null);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: b */
                    public /* synthetic */ int mo2694b(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19868c(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: c */
                    public /* synthetic */ int mo2695c(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19869d(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: d */
                    public /* synthetic */ int mo2696d(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19866a(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.p005ui.layout.MeasurePolicy
                    /* JADX INFO: renamed from: g */
                    public /* synthetic */ int mo2698g(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return AbstractC1625c.m19867b(this, intrinsicMeasureScope, list, i5);
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objMo14909L;
            int i5 = (i4 >> 6) & 14;
            Modifier.Companion companion = Modifier.INSTANCE;
            int iM14891a = ComposablesKt.m14891a(composerMo14944y, 0);
            CompositionLocalMap compositionLocalMapMo14923d = composerMo14944y.mo14923d();
            Modifier modifierM16934e = ComposedModifierKt.m16934e(composerMo14944y, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0 function0M19969a = companion2.m19969a();
            int i6 = ((i5 << 6) & 896) | 6;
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
            Updater.m15877e(composerM15873a, measurePolicy, companion2.m19971c());
            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion2.m19973e());
            Function2 function2M19970b = companion2.m19970b();
            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
            }
            Updater.m15877e(composerM15873a, modifierM16934e, companion2.m19972d());
            function2.invoke(composerMo14944y, Integer.valueOf((i6 >> 6) & 14));
            composerMo14944y.mo14926g();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogFlowRow$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10720b(Composer composer2, int i7) {
                    AlertDialogKt.m10700c(f3, f4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10720b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m10701d(final Function0 function0, final Function2 function2, final Modifier modifier, final Function2 function3, final Function2 function4, final Function2 function5, final Function2 function6, final Shape shape, final long j3, final long j4, final long j5, final long j6, final float f3, final DialogProperties dialogProperties, Composer composer, final int i3, final int i4) {
        int i5;
        int i6;
        Composer composerMo14944y = composer.mo14944y(-919826268);
        if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(modifier) ? 256 : 128;
        }
        int i7 = i3 & 3072;
        int i8 = C13781a.f101803n;
        if (i7 == 0) {
            i5 |= composerMo14944y.mo14911N(function3) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= composerMo14944y.mo14911N(function4) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i3 & 196608) == 0) {
            i5 |= composerMo14944y.mo14911N(function5) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= composerMo14944y.mo14911N(function6) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= composerMo14944y.mo14935p(shape) ? 8388608 : 4194304;
        }
        int i9 = i5;
        if ((i3 & 100663296) == 0) {
            i9 |= composerMo14944y.mo14941v(j3) ? 67108864 : 33554432;
        }
        if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            i9 |= composerMo14944y.mo14941v(j4) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        int i10 = i9;
        if ((i4 & 6) == 0) {
            i6 = i4 | (composerMo14944y.mo14941v(j5) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= composerMo14944y.mo14941v(j6) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= composerMo14944y.mo14939t(f3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            if (!composerMo14944y.mo14935p(dialogProperties)) {
                i8 = 1024;
            }
            i6 |= i8;
        }
        int i11 = i6;
        if ((306783379 & i10) == 306783378 && (i11 & 1171) == 1170 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-919826268, i10, i11, "androidx.compose.material3.AlertDialogImpl (AlertDialog.kt:247)");
            }
            m10702e(function0, modifier, dialogProperties, ComposableLambdaKt.m16516e(-1852840226, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogImpl$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10721b(Composer composer2, int i12) {
                    if ((i12 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1852840226, i12, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous> (AlertDialog.kt:252)");
                    }
                    final Function2 function7 = function3;
                    final Function2 function8 = function2;
                    AlertDialogKt.m10699b(ComposableLambdaKt.m16516e(1163543932, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogImpl$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10722b(Composer composer3, int i13) {
                            if ((i13 & 3) == 2 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1163543932, i13, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous>.<anonymous> (AlertDialog.kt:254)");
                            }
                            float f4 = AlertDialogKt.f15733c;
                            float f5 = AlertDialogKt.f15734d;
                            final Function2 function9 = function7;
                            final Function2 function10 = function8;
                            AlertDialogKt.m10700c(f4, f5, ComposableLambdaKt.m16516e(1887135077, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt.AlertDialogImpl.1.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10723b(Composer composer4, int i14) {
                                    if ((i14 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1887135077, i14, -1, "androidx.compose.material3.AlertDialogImpl.<anonymous>.<anonymous>.<anonymous> (AlertDialog.kt:258)");
                                    }
                                    Function2 function11 = function9;
                                    composer4.mo14936q(1497073862);
                                    if (function11 != null) {
                                        function11.invoke(composer4, 0);
                                        Unit unit = Unit.f175455a;
                                    }
                                    composer4.mo14933n();
                                    function10.invoke(composer4, 0);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10723b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54), composer3, 438);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10722b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer2, 54), null, function4, function5, function6, shape, j3, f3, ColorSchemeKt.m11251g(DialogTokens.f22966a.m14131a(), composer2, 6), j4, j5, j6, composer2, 6, 0, 2);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10721b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, ((i11 >> 3) & 896) | (i10 & 14) | 3072 | ((i10 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$AlertDialogImpl$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10724b(Composer composer2, int i12) {
                    AlertDialogKt.m10701d(function0, function2, modifier, function3, function4, function5, function6, shape, j3, j4, j5, j6, f3, dialogProperties, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10724b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: e */
    public static final void m10702e(final Function0 function0, Modifier modifier, DialogProperties dialogProperties, final Function2 function2, Composer composer, final int i3, final int i4) {
        int i5;
        Modifier modifier2;
        int i6;
        DialogProperties dialogProperties2;
        int i7;
        int i8;
        final Modifier modifier3;
        DialogProperties dialogProperties3;
        final DialogProperties dialogProperties4;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1922902937);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14911N(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i9 = i4 & 2;
        if (i9 == 0) {
            if ((i3 & 48) == 0) {
                modifier2 = modifier;
                i5 |= composerMo14944y.mo14935p(modifier2) ? 32 : 16;
            }
            i6 = i4 & 4;
            if (i6 != 0) {
                if ((i3 & 384) == 0) {
                    dialogProperties2 = dialogProperties;
                    if (composerMo14944y.mo14935p(dialogProperties2)) {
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
                if ((i5 & 1171) == 1170 || !composerMo14944y.mo14921b()) {
                    if (i9 != 0) {
                        modifier3 = Modifier.INSTANCE;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i6 != 0) {
                        dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                    } else {
                        dialogProperties3 = dialogProperties2;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-1922902937, i5, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:145)");
                    }
                    AndroidDialog_androidKt.m23810a(function0, dialogProperties3, ComposableLambdaKt.m16516e(905289008, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10725b(Composer composer2, int i10) {
                            if ((i10 & 3) == 2 && composer2.mo14921b()) {
                                composer2.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(905289008, i10, -1, "androidx.compose.material3.BasicAlertDialog.<anonymous> (AlertDialog.kt:150)");
                            }
                            Strings.Companion companion = Strings.INSTANCE;
                            final String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19607K), composer2, 0);
                            Modifier modifierM5478x = SizeKt.m5478x(modifier3, AlertDialogKt.m10710m(), 0.0f, AlertDialogKt.m10709l(), 0.0f, 10, null);
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            boolean zMo14935p = composer2.mo14935p(strM13855a);
                            Object objMo14909L = composer2.mo14909L();
                            if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                                objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10726b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                        SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM13855a);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m10726b((SemanticsPropertyReceiver) obj);
                                        return Unit.f175455a;
                                    }
                                };
                                composer2.mo14902E(objMo14909L);
                            }
                            Modifier modifierMo2732j0 = modifierM5478x.mo2732j0(SemanticsModifierKt.m21748d(companion2, false, (Function1) objMo14909L, 1, null));
                            Function2 function3 = function2;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                            int iM14891a = ComposablesKt.m14891a(composer2, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierMo2732j0);
                            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion3.m19969a();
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
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                            Function2 function2M19970b = companion3.m19970b();
                            if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function3.invoke(composer2, 0);
                            composer2.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10725b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 384 | ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    dialogProperties4 = dialogProperties3;
                } else {
                    composerMo14944y.mo14930k();
                    modifier3 = modifier2;
                    dialogProperties4 = dialogProperties2;
                }
                scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Modifier modifier4 = modifier3;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10727b(Composer composer2, int i10) {
                            AlertDialogKt.m10702e(function0, modifier4, dialogProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10727b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i5 |= 384;
            dialogProperties2 = dialogProperties;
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
            if ((i5 & 1171) == 1170) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties3 = dialogProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1922902937, i5, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:145)");
                }
                AndroidDialog_androidKt.m23810a(function0, dialogProperties3, ComposableLambdaKt.m16516e(905289008, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10725b(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(905289008, i10, -1, "androidx.compose.material3.BasicAlertDialog.<anonymous> (AlertDialog.kt:150)");
                        }
                        Strings.Companion companion = Strings.INSTANCE;
                        final String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19607K), composer2, 0);
                        Modifier modifierM5478x = SizeKt.m5478x(modifier3, AlertDialogKt.m10710m(), 0.0f, AlertDialogKt.m10709l(), 0.0f, 10, null);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        boolean zMo14935p = composer2.mo14935p(strM13855a);
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10726b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM13855a);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m10726b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        Modifier modifierMo2732j0 = modifierM5478x.mo2732j0(SemanticsModifierKt.m21748d(companion2, false, (Function1) objMo14909L, 1, null));
                        Function2 function3 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierMo2732j0);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function3.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10725b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 384 | ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                dialogProperties4 = dialogProperties3;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties3 = dialogProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1922902937, i5, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:145)");
                }
                AndroidDialog_androidKt.m23810a(function0, dialogProperties3, ComposableLambdaKt.m16516e(905289008, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10725b(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(905289008, i10, -1, "androidx.compose.material3.BasicAlertDialog.<anonymous> (AlertDialog.kt:150)");
                        }
                        Strings.Companion companion = Strings.INSTANCE;
                        final String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19607K), composer2, 0);
                        Modifier modifierM5478x = SizeKt.m5478x(modifier3, AlertDialogKt.m10710m(), 0.0f, AlertDialogKt.m10709l(), 0.0f, 10, null);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        boolean zMo14935p = composer2.mo14935p(strM13855a);
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10726b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM13855a);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m10726b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        Modifier modifierMo2732j0 = modifierM5478x.mo2732j0(SemanticsModifierKt.m21748d(companion2, false, (Function1) objMo14909L, 1, null));
                        Function2 function3 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierMo2732j0);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function3.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10725b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 384 | ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                dialogProperties4 = dialogProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier5 = modifier3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10727b(Composer composer2, int i10) {
                        AlertDialogKt.m10702e(function0, modifier5, dialogProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10727b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 48;
        modifier2 = modifier;
        i6 = i4 & 4;
        if (i6 != 0) {
            if ((i3 & 384) == 0) {
                dialogProperties2 = dialogProperties;
                if (composerMo14944y.mo14935p(dialogProperties2)) {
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
            if ((i5 & 1171) == 1170) {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties3 = dialogProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1922902937, i5, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:145)");
                }
                AndroidDialog_androidKt.m23810a(function0, dialogProperties3, ComposableLambdaKt.m16516e(905289008, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10725b(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(905289008, i10, -1, "androidx.compose.material3.BasicAlertDialog.<anonymous> (AlertDialog.kt:150)");
                        }
                        Strings.Companion companion = Strings.INSTANCE;
                        final String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19607K), composer2, 0);
                        Modifier modifierM5478x = SizeKt.m5478x(modifier3, AlertDialogKt.m10710m(), 0.0f, AlertDialogKt.m10709l(), 0.0f, 10, null);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        boolean zMo14935p = composer2.mo14935p(strM13855a);
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10726b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM13855a);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m10726b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        Modifier modifierMo2732j0 = modifierM5478x.mo2732j0(SemanticsModifierKt.m21748d(companion2, false, (Function1) objMo14909L, 1, null));
                        Function2 function3 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierMo2732j0);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function3.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10725b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 384 | ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                dialogProperties4 = dialogProperties3;
            } else {
                if (i9 != 0) {
                    modifier3 = Modifier.INSTANCE;
                } else {
                    modifier3 = modifier2;
                }
                if (i6 != 0) {
                    dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
                } else {
                    dialogProperties3 = dialogProperties2;
                }
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(-1922902937, i5, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:145)");
                }
                AndroidDialog_androidKt.m23810a(function0, dialogProperties3, ComposableLambdaKt.m16516e(905289008, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10725b(Composer composer2, int i10) {
                        if ((i10 & 3) == 2 && composer2.mo14921b()) {
                            composer2.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(905289008, i10, -1, "androidx.compose.material3.BasicAlertDialog.<anonymous> (AlertDialog.kt:150)");
                        }
                        Strings.Companion companion = Strings.INSTANCE;
                        final String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19607K), composer2, 0);
                        Modifier modifierM5478x = SizeKt.m5478x(modifier3, AlertDialogKt.m10710m(), 0.0f, AlertDialogKt.m10709l(), 0.0f, 10, null);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        boolean zMo14935p = composer2.mo14935p(strM13855a);
                        Object objMo14909L = composer2.mo14909L();
                        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                            objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10726b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM13855a);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    m10726b((SemanticsPropertyReceiver) obj);
                                    return Unit.f175455a;
                                }
                            };
                            composer2.mo14902E(objMo14909L);
                        }
                        Modifier modifierMo2732j0 = modifierM5478x.mo2732j0(SemanticsModifierKt.m21748d(companion2, false, (Function1) objMo14909L, 1, null));
                        Function2 function3 = function2;
                        MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                        int iM14891a = ComposablesKt.m14891a(composer2, 0);
                        CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                        Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierMo2732j0);
                        ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                        Function0 function0M19969a = companion3.m19969a();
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
                        Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                        Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                        Function2 function2M19970b = companion3.m19970b();
                        if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                            composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                            composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                        }
                        Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                        function3.invoke(composer2, 0);
                        composer2.mo14926g();
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10725b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 384 | ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                dialogProperties4 = dialogProperties3;
            }
            scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Modifier modifier6 = modifier3;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10727b(Composer composer2, int i10) {
                        AlertDialogKt.m10702e(function0, modifier6, dialogProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10727b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i5 |= 384;
        dialogProperties2 = dialogProperties;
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
        if ((i5 & 1171) == 1170) {
            if (i9 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
            } else {
                dialogProperties3 = dialogProperties2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1922902937, i5, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:145)");
            }
            AndroidDialog_androidKt.m23810a(function0, dialogProperties3, ComposableLambdaKt.m16516e(905289008, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10725b(Composer composer2, int i10) {
                    if ((i10 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(905289008, i10, -1, "androidx.compose.material3.BasicAlertDialog.<anonymous> (AlertDialog.kt:150)");
                    }
                    Strings.Companion companion = Strings.INSTANCE;
                    final String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19607K), composer2, 0);
                    Modifier modifierM5478x = SizeKt.m5478x(modifier3, AlertDialogKt.m10710m(), 0.0f, AlertDialogKt.m10709l(), 0.0f, 10, null);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    boolean zMo14935p = composer2.mo14935p(strM13855a);
                    Object objMo14909L = composer2.mo14909L();
                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10726b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM13855a);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10726b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    }
                    Modifier modifierMo2732j0 = modifierM5478x.mo2732j0(SemanticsModifierKt.m21748d(companion2, false, (Function1) objMo14909L, 1, null));
                    Function2 function3 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierMo2732j0);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion3.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    Function2 function2M19970b = companion3.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    function3.invoke(composer2, 0);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10725b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 384 | ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            dialogProperties4 = dialogProperties3;
        } else {
            if (i9 != 0) {
                modifier3 = Modifier.INSTANCE;
            } else {
                modifier3 = modifier2;
            }
            if (i6 != 0) {
                dialogProperties3 = new DialogProperties(false, false, false, 7, (DefaultConstructorMarker) null);
            } else {
                dialogProperties3 = dialogProperties2;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1922902937, i5, -1, "androidx.compose.material3.BasicAlertDialog (AlertDialog.kt:145)");
            }
            AndroidDialog_androidKt.m23810a(function0, dialogProperties3, ComposableLambdaKt.m16516e(905289008, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10725b(Composer composer2, int i10) {
                    if ((i10 & 3) == 2 && composer2.mo14921b()) {
                        composer2.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(905289008, i10, -1, "androidx.compose.material3.BasicAlertDialog.<anonymous> (AlertDialog.kt:150)");
                    }
                    Strings.Companion companion = Strings.INSTANCE;
                    final String strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19607K), composer2, 0);
                    Modifier modifierM5478x = SizeKt.m5478x(modifier3, AlertDialogKt.m10710m(), 0.0f, AlertDialogKt.m10709l(), 0.0f, 10, null);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    boolean zMo14935p = composer2.mo14935p(strM13855a);
                    Object objMo14909L = composer2.mo14909L();
                    if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
                        objMo14909L = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10726b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21891i0(semanticsPropertyReceiver, strM13855a);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m10726b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composer2.mo14902E(objMo14909L);
                    }
                    Modifier modifierMo2732j0 = modifierM5478x.mo2732j0(SemanticsModifierKt.m21748d(companion2, false, (Function1) objMo14909L, 1, null));
                    Function2 function3 = function2;
                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), true);
                    int iM14891a = ComposablesKt.m14891a(composer2, 0);
                    CompositionLocalMap compositionLocalMapMo14923d = composer2.mo14923d();
                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer2, modifierMo2732j0);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                    Function0 function0M19969a = companion3.m19969a();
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
                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                    Function2 function2M19970b = companion3.m19970b();
                    if (composerM15873a.mo14943x() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                    }
                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                    function3.invoke(composer2, 0);
                    composer2.mo14926g();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10725b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54), composerMo14944y, (i5 & 14) | 384 | ((i5 >> 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            dialogProperties4 = dialogProperties3;
        }
        scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Modifier modifier7 = modifier3;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.AlertDialogKt$BasicAlertDialog$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10727b(Composer composer2, int i10) {
                    AlertDialogKt.m10702e(function0, modifier7, dialogProperties4, function2, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10727b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: l */
    public static final float m10709l() {
        return f15732b;
    }

    /* JADX INFO: renamed from: m */
    public static final float m10710m() {
        return f15731a;
    }
}
