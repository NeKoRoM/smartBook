package androidx.compose.material3;

import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.SelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.material3.tokens.ElevationTokens;
import androidx.compose.material3.tokens.FilledTextFieldTokens;
import androidx.compose.material3.tokens.SearchBarTokens;
import androidx.compose.material3.tokens.SearchViewTokens;
import androidx.compose.p005ui.Alignment;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.focus.FocusChangedModifierKt;
import androidx.compose.p005ui.focus.FocusManager;
import androidx.compose.p005ui.focus.FocusRequester;
import androidx.compose.p005ui.focus.FocusRequesterModifierKt;
import androidx.compose.p005ui.focus.FocusState;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.layout.MeasurePolicy;
import androidx.compose.p005ui.node.ComposeUiNode;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.semantics.SemanticsModifierKt;
import androidx.compose.p005ui.semantics.SemanticsPropertiesKt;
import androidx.compose.p005ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.p005ui.text.TextStyle;
import androidx.compose.p005ui.text.input.ImeAction;
import androidx.compose.p005ui.text.input.VisualTransformation;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@ExperimentalMaterial3Api
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u009e\u0001\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0012\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJÊ\u0001\u00100\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001f0\u001e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010#\u001a\u00020\"2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001f0\u001e2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020\"2\u0015\b\u0002\u0010*\u001a\u000f\u0012\u0004\u0012\u00020\u001f\u0018\u00010(¢\u0006\u0002\b)2\u0015\b\u0002\u0010+\u001a\u000f\u0012\u0004\u0012\u00020\u001f\u0018\u00010(¢\u0006\u0002\b)2\u0015\b\u0002\u0010,\u001a\u000f\u0012\u0004\u0012\u00020\u001f\u0018\u00010(¢\u0006\u0002\b)2\b\b\u0002\u0010-\u001a\u00020\u00192\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.H\u0007¢\u0006\u0004\b0\u00101R\u001d\u00106\u001a\u0002028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b4\u00105R\u001d\u00109\u001a\u0002028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105R&\u0010=\u001a\u0002028\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b:\u00103\u0012\u0004\b<\u0010\u0003\u001a\u0004\b;\u00105R\u001d\u0010?\u001a\u0002028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b>\u00103\u001a\u0004\b>\u00105R\u0011\u0010C\u001a\u00020@8G¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0011\u0010D\u001a\u00020@8G¢\u0006\u0006\u001a\u0004\b:\u0010BR\u0011\u0010E\u001a\u00020@8G¢\u0006\u0006\u001a\u0004\b7\u0010BR\u0011\u0010I\u001a\u00020F8G¢\u0006\u0006\u001a\u0004\bG\u0010H\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006J"}, m150671d2 = {"Landroidx/compose/material3/SearchBarDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "containerColor", "dividerColor", "Landroidx/compose/material3/SearchBarColors;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SearchBarColors;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "cursorColor", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "selectionColors", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "Landroidx/compose/material3/TextFieldColors;", "j", "(JJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/TextFieldColors;", "", "query", "Lkotlin/Function1;", "", "onQueryChange", "onSearch", "", MRAIDCommunicatorUtil.STATES_EXPANDED, "onExpandedChange", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "placeholder", "leadingIcon", "trailingIcon", "colors", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/ui/unit/Dp;", "F", "h", "()F", "TonalElevation", "c", "g", "ShadowElevation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getElevation-D9Ej5fM", "getElevation-D9Ej5fM$annotations", "Elevation", "e", "InputFieldHeight", "Landroidx/compose/ui/graphics/Shape;", "f", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "inputFieldShape", "fullScreenShape", "dockedShape", "Landroidx/compose/foundation/layout/WindowInsets;", "i", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "windowInsets", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SearchBarDefaults {

    /* JADX INFO: renamed from: a */
    public static final SearchBarDefaults f19794a = new SearchBarDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float TonalElevation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float ShadowElevation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float Elevation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float InputFieldHeight;

    static {
        ElevationTokens elevationTokens = ElevationTokens.f23024a;
        float fM14164a = elevationTokens.m14164a();
        TonalElevation = fM14164a;
        ShadowElevation = elevationTokens.m14164a();
        Elevation = fM14164a;
        InputFieldHeight = SearchBarTokens.f24048a.m14577b();
    }

    private SearchBarDefaults() {
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0175  */
    /* JADX WARN: Code duplicated, block: B:129:0x017a  */
    /* JADX WARN: Code duplicated, block: B:131:0x017e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0186  */
    /* JADX WARN: Code duplicated, block: B:134:0x0189  */
    /* JADX WARN: Code duplicated, block: B:138:0x0197  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:153:0x01e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:155:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:157:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:161:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:164:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:166:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:167:0x0200  */
    /* JADX WARN: Code duplicated, block: B:170:0x0207  */
    /* JADX WARN: Code duplicated, block: B:171:0x0239  */
    /* JADX WARN: Code duplicated, block: B:173:0x023d  */
    /* JADX WARN: Code duplicated, block: B:174:0x024a  */
    /* JADX WARN: Code duplicated, block: B:177:0x025f  */
    /* JADX WARN: Code duplicated, block: B:180:0x026f  */
    /* JADX WARN: Code duplicated, block: B:182:0x027b  */
    /* JADX WARN: Code duplicated, block: B:184:0x0286  */
    /* JADX WARN: Code duplicated, block: B:187:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:191:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:194:0x031f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0321  */
    /* JADX WARN: Code duplicated, block: B:198:0x0328  */
    /* JADX WARN: Code duplicated, block: B:200:0x032e  */
    /* JADX WARN: Code duplicated, block: B:203:0x0346  */
    /* JADX WARN: Code duplicated, block: B:204:0x0348  */
    /* JADX WARN: Code duplicated, block: B:207:0x0355  */
    /* JADX WARN: Code duplicated, block: B:209:0x035b  */
    /* JADX WARN: Code duplicated, block: B:212:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:213:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:216:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:217:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:220:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:222:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:225:0x0481 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:227:0x0485  */
    /* JADX WARN: Code duplicated, block: B:230:0x049d  */
    /* JADX WARN: Code duplicated, block: B:232:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:235:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:239:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final void m12554a(final String str, final Function1 function1, final Function1 function2, final boolean z2, final Function1 function3, Modifier modifier, boolean z3, Function2 function4, Function2 function5, Function2 function6, TextFieldColors textFieldColors, MutableInteractionSource mutableInteractionSource, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        Modifier modifier2;
        boolean z4;
        Function2 function7;
        Function2 function8;
        Function2 function9;
        int i9;
        TextFieldColors textFieldColorsM12563j;
        MutableInteractionSource mutableInteractionSource2;
        TextFieldColors textFieldColors2;
        Function2 function10;
        Function2 function11;
        Function2 function12;
        Modifier modifier3;
        boolean z5;
        MutableInteractionSource mutableInteractionSource3;
        boolean zBooleanValue;
        Object objMo14909L;
        Composer.Companion companion;
        final FocusRequester focusRequester;
        FocusManager focusManager;
        final String strM13855a;
        final String strM13855a2;
        long jM22427h;
        boolean z6;
        Object objMo14909L2;
        boolean z7;
        boolean zMo14935p;
        Object objMo14909L3;
        boolean z8;
        int i10;
        boolean z9;
        boolean z10;
        Object objMo14909L4;
        boolean z11;
        Composer composer2;
        boolean zMo14938s;
        Object objMo14909L5;
        final Modifier modifier4;
        final Function2 function13;
        final Function2 function14;
        final Function2 function15;
        final MutableInteractionSource mutableInteractionSource4;
        final boolean z12;
        final TextFieldColors textFieldColors3;
        Object objMo14909L6;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1451366815);
        int i11 = 2;
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = i3 | (composerMo14944y.mo14935p(str) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14911N(function1) ? 32 : 16;
        }
        int i12 = i6;
        if ((i5 & 4) != 0) {
            i12 |= 384;
        } else if ((i3 & 384) == 0) {
            i12 |= composerMo14944y.mo14911N(function2) ? 256 : 128;
        }
        if ((i5 & 8) != 0) {
            i12 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i12 |= composerMo14944y.mo14938s(z2) ? C13781a.f101803n : 1024;
        }
        if ((i5 & 16) != 0) {
            i12 |= 24576;
        } else if ((i3 & 24576) == 0) {
            i12 |= composerMo14944y.mo14911N(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i13 = i5 & 32;
        if (i13 != 0) {
            i12 |= 196608;
        } else if ((i3 & 196608) == 0) {
            i12 |= composerMo14944y.mo14935p(modifier) ? 131072 : 65536;
        }
        int i14 = i5 & 64;
        if (i14 != 0) {
            i12 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            i12 |= composerMo14944y.mo14938s(z3) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        int i15 = i5 & 128;
        if (i15 != 0) {
            i12 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            i12 |= composerMo14944y.mo14911N(function4) ? 8388608 : 4194304;
        }
        int i16 = i5 & 256;
        if (i16 != 0) {
            i12 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            i12 |= composerMo14944y.mo14911N(function5) ? 67108864 : 33554432;
        }
        int i17 = i5 & 512;
        if (i17 != 0) {
            i12 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            i12 |= composerMo14944y.mo14911N(function6) ? DriveFile.MODE_WRITE_ONLY : DriveFile.MODE_READ_ONLY;
        }
        if ((i4 & 6) == 0) {
            if ((i5 & 1024) == 0 && composerMo14944y.mo14935p(textFieldColors)) {
                i11 = 4;
            }
            i7 = i4 | i11;
        } else {
            i7 = i4;
        }
        int i18 = i5 & C13781a.f101803n;
        if (i18 == 0) {
            if ((i4 & 48) == 0) {
                i7 |= composerMo14944y.mo14935p(mutableInteractionSource) ? 32 : 16;
            }
            if ((i5 & 4096) != 0) {
                if ((i4 & 384) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i8 = 256;
                    } else {
                        i8 = 128;
                    }
                    i7 |= i8;
                }
                if ((i12 & 306783379) != 306783378 && (i7 & 147) == 146 && composerMo14944y.mo14921b()) {
                    composerMo14944y.mo14930k();
                    modifier4 = modifier;
                    z12 = z3;
                    function13 = function4;
                    function14 = function5;
                    function15 = function6;
                    textFieldColors3 = textFieldColors;
                    mutableInteractionSource4 = mutableInteractionSource;
                    composer2 = composerMo14944y;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                        if (i13 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        } else {
                            modifier2 = modifier;
                        }
                        if (i14 != 0) {
                            z4 = true;
                        } else {
                            z4 = z3;
                        }
                        if (i15 != 0) {
                            function7 = null;
                        } else {
                            function7 = function4;
                        }
                        if (i16 != 0) {
                            function8 = null;
                        } else {
                            function8 = function5;
                        }
                        if (i17 != 0) {
                            i9 = 1024;
                            function9 = null;
                        } else {
                            function9 = function6;
                            i9 = 1024;
                        }
                        if ((i9 & i5) != 0) {
                            textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                            i7 &= -15;
                        } else {
                            textFieldColorsM12563j = textFieldColors;
                        }
                        if (i18 != 0) {
                            textFieldColors2 = textFieldColorsM12563j;
                            function10 = function7;
                            function11 = function8;
                            function12 = function9;
                            modifier3 = modifier2;
                            z5 = z4;
                            mutableInteractionSource2 = null;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                            textFieldColors2 = textFieldColorsM12563j;
                            function10 = function7;
                            function11 = function8;
                            function12 = function9;
                            modifier3 = modifier2;
                            z5 = z4;
                        }
                    } else {
                        composerMo14944y.mo14930k();
                        if ((1024 & i5) != 0) {
                            i7 &= -15;
                        }
                        modifier3 = modifier;
                        z5 = z3;
                        function10 = function4;
                        function11 = function5;
                        function12 = function6;
                        textFieldColors2 = textFieldColors;
                        mutableInteractionSource2 = mutableInteractionSource;
                    }
                    composerMo14944y.mo14903F();
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(1451366815, i12, i7, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.android.kt:494)");
                    }
                    composerMo14944y.mo14936q(-320443616);
                    if (mutableInteractionSource2 == null) {
                        objMo14909L6 = composerMo14944y.mo14909L();
                        if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                            objMo14909L6 = InteractionSourceKt.m4968a();
                            composerMo14944y.mo14902E(objMo14909L6);
                        }
                        mutableInteractionSource3 = (MutableInteractionSource) objMo14909L6;
                    } else {
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    composerMo14944y.mo14933n();
                    zBooleanValue = ((Boolean) FocusInteractionKt.m4962a(mutableInteractionSource3, composerMo14944y, 0).getValue()).booleanValue();
                    objMo14909L = composerMo14944y.mo14909L();
                    companion = Composer.INSTANCE;
                    if (objMo14909L == companion.m14946a()) {
                        objMo14909L = new FocusRequester();
                        composerMo14944y.mo14902E(objMo14909L);
                    }
                    focusRequester = (FocusRequester) objMo14909L;
                    focusManager = (FocusManager) composerMo14944y.mo14900C(CompositionLocalsKt.m21160f());
                    Strings.Companion companion2 = Strings.INSTANCE;
                    strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19611O), composerMo14944y, 0);
                    strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19613Q), composerMo14944y, 0);
                    jM22427h = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22427h();
                    if (jM22427h == 16) {
                        jM22427h = textFieldColors2.m13116m(z5, false, zBooleanValue);
                    }
                    long j3 = jM22427h;
                    Modifier modifierM17314a = FocusRequesterModifierKt.m17314a(SizeKt.m5478x(modifier3, SearchBar_androidKt.m12571A(), InputFieldHeight, SearchBar_androidKt.f19839e, 0.0f, 8, null), focusRequester);
                    if ((i12 & 57344) == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objMo14909L2 = composerMo14944y.mo14909L();
                    if (z6 || objMo14909L2 == companion.m14946a()) {
                        objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12564b(FocusState focusState) {
                                if (focusState.mo17333a()) {
                                    function3.invoke(Boolean.TRUE);
                                }
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12564b((FocusState) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L2);
                    }
                    Modifier modifierM17188a = FocusChangedModifierKt.m17188a(modifierM17314a, (Function1) objMo14909L2);
                    boolean zMo14935p2 = composerMo14944y.mo14935p(strM13855a);
                    if ((i12 & 7168) == 2048) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zMo14935p = z7 | zMo14935p2 | composerMo14944y.mo14935p(strM13855a2);
                    objMo14909L3 = composerMo14944y.mo14909L();
                    if (zMo14935p || objMo14909L3 == companion.m14946a()) {
                        objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                                if (z2) {
                                    SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                                }
                                final FocusRequester focusRequester2 = focusRequester;
                                SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public final Boolean invoke() {
                                        focusRequester2.m17307f();
                                        return Boolean.TRUE;
                                    }
                                }, 1, null);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12565b((SemanticsPropertyReceiver) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L3);
                    }
                    Modifier modifierM21748d = SemanticsModifierKt.m21748d(modifierM17188a, false, (Function1) objMo14909L3, 1, null);
                    TextStyle textStyleM22418J = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22418J(new TextStyle(j3, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                    SolidColor solidColor = new SolidColor(textFieldColors2.m13106c(false), null);
                    KeyboardOptions keyboardOptions = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
                    if ((i12 & 896) == 256) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    i10 = i12 & 14;
                    if (i10 == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | z8;
                    objMo14909L4 = composerMo14944y.mo14909L();
                    if (z10 || objMo14909L4 == companion.m14946a()) {
                        objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12566b(KeyboardActionScope keyboardActionScope) {
                                function2.invoke(str);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m12566b((KeyboardActionScope) obj);
                                return Unit.f175455a;
                            }
                        };
                        composerMo14944y.mo14902E(objMo14909L4);
                    }
                    KeyboardActions keyboardActions = new KeyboardActions(null, null, null, null, (Function1) objMo14909L4, null, 47, null);
                    final boolean z13 = z5;
                    final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
                    final Function2 function16 = function10;
                    final Function2 function17 = function11;
                    final Function2 function18 = function12;
                    final TextFieldColors textFieldColors4 = textFieldColors2;
                    boolean z14 = z5;
                    ComposableLambda composableLambdaM16516e = ComposableLambdaKt.m16516e(-2029278807, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12567b(Function2 function19, Composer composer3, int i19) {
                            int i20;
                            if ((i19 & 6) == 0) {
                                i20 = i19 | (composer3.mo14911N(function19) ? 4 : 2);
                            } else {
                                i20 = i19;
                            }
                            if ((i20 & 19) == 18 && composer3.mo14921b()) {
                                composer3.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-2029278807, i20, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.android.kt:541)");
                            }
                            TextFieldDefaults textFieldDefaults = TextFieldDefaults.f21155a;
                            String str2 = str;
                            boolean z15 = z13;
                            VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                            MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource5;
                            Function2 function20 = function16;
                            final Function2 function21 = function17;
                            composer3.mo14936q(-1102017390);
                            ComposableLambda composableLambdaM16516e2 = function21 == null ? null : ComposableLambdaKt.m16516e(-1401341985, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$1$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12568b(Composer composer4, int i21) {
                                    if ((i21 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(-1401341985, i21, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:551)");
                                    }
                                    Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, SearchBar_androidKt.f19841g, 0.0f, 2, null);
                                    Function2 function22 = function21;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a = companion3.m19969a();
                                    if (!(composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer4.mo14928i();
                                    if (composer4.getInserting()) {
                                        composer4.mo14915R(function0M19969a);
                                    } else {
                                        composer4.mo14924e();
                                    }
                                    Composer composerM15873a = Updater.m15873a(composer4);
                                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                    Function2 function2M19970b = companion3.m19970b();
                                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                    }
                                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function22.invoke(composer4, 0);
                                    composer4.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12568b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                            composer3.mo14933n();
                            final Function2 function22 = function18;
                            composer3.mo14936q(-1102010155);
                            ComposableLambda composableLambdaM16516e3 = function22 == null ? null : ComposableLambdaKt.m16516e(907752083, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$2$1
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m12569b(Composer composer4, int i21) {
                                    if ((i21 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(907752083, i21, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:555)");
                                    }
                                    Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, C1840Dp.m23553h(-SearchBar_androidKt.f19841g), 0.0f, 2, null);
                                    Function2 function23 = function22;
                                    MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                    int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                    CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                    Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                                    ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
                                    Function0 function0M19969a = companion3.m19969a();
                                    if (!(composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.m14893c();
                                    }
                                    composer4.mo14928i();
                                    if (composer4.getInserting()) {
                                        composer4.mo14915R(function0M19969a);
                                    } else {
                                        composer4.mo14924e();
                                    }
                                    Composer composerM15873a = Updater.m15873a(composer4);
                                    Updater.m15877e(composerM15873a, measurePolicyM5080h, companion3.m19971c());
                                    Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion3.m19973e());
                                    Function2 function2M19970b = companion3.m19970b();
                                    if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                        composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                        composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                    }
                                    Updater.m15877e(composerM15873a, modifierM16934e, companion3.m19972d());
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                    function23.invoke(composer4, 0);
                                    composer4.mo14926g();
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m12569b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                            composer3.mo14933n();
                            textFieldDefaults.m13124c(str2, function19, z15, true, visualTransformationM23168c, mutableInteractionSource6, false, null, function20, composableLambdaM16516e2, composableLambdaM16516e3, null, null, null, SearchBarDefaults.f19794a.m12559f(composer3, 6), textFieldColors4, TextFieldDefaults.m13120i(textFieldDefaults, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), ComposableSingletons$SearchBar_androidKt.f17063a.m11332a(), composer3, ((i20 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 27648, 113246208, 14528);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                            m12567b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                            return Unit.f175455a;
                        }
                    }, composerMo14944y, 54);
                    int i19 = 102236160 | i10 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                    int i20 = i12 >> 9;
                    TextFieldColors textFieldColors5 = textFieldColors2;
                    BasicTextFieldKt.m6918e(str, function1, modifierM21748d, z14, false, textStyleM22418J, keyboardOptions, keyboardActions, true, 0, 0, null, null, mutableInteractionSource3, solidColor, composableLambdaM16516e, composerMo14944y, i19 | (i20 & 7168), 196608, 7696);
                    if (z2 && zBooleanValue) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    composer2 = composerMo14944y;
                    zMo14938s = composer2.mo14938s(z11) | composer2.mo14911N(focusManager);
                    objMo14909L5 = composer2.mo14909L();
                    if (zMo14938s || objMo14909L5 == companion.m14946a()) {
                        objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                        composer2.mo14902E(objMo14909L5);
                    }
                    EffectsKt.m15220e(boolValueOf, (Function2) objMo14909L5, composer2, i20 & 14);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    modifier4 = modifier3;
                    function13 = function10;
                    function14 = function11;
                    function15 = function12;
                    mutableInteractionSource4 = mutableInteractionSource2;
                    z12 = z14;
                    textFieldColors3 = textFieldColors5;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12570b(Composer composer3, int i21) {
                            this.f19819g.m12554a(str, function1, function2, z2, function3, modifier4, z12, function13, function14, function15, textFieldColors3, mutableInteractionSource4, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12570b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i7 |= 384;
            if ((i12 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i15 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i17 != 0) {
                        i9 = 1024;
                        function9 = null;
                    } else {
                        function9 = function6;
                        i9 = 1024;
                    }
                    if ((i9 & i5) != 0) {
                        textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                        i7 &= -15;
                    } else {
                        textFieldColorsM12563j = textFieldColors;
                    }
                    if (i18 != 0) {
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i15 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i17 != 0) {
                        i9 = 1024;
                        function9 = null;
                    } else {
                        function9 = function6;
                        i9 = 1024;
                    }
                    if ((i9 & i5) != 0) {
                        textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                        i7 &= -15;
                    } else {
                        textFieldColorsM12563j = textFieldColors;
                    }
                    if (i18 != 0) {
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1451366815, i12, i7, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.android.kt:494)");
                }
                composerMo14944y.mo14936q(-320443616);
                if (mutableInteractionSource2 == null) {
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L6;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                zBooleanValue = ((Boolean) FocusInteractionKt.m4962a(mutableInteractionSource3, composerMo14944y, 0).getValue()).booleanValue();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new FocusRequester();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                focusRequester = (FocusRequester) objMo14909L;
                focusManager = (FocusManager) composerMo14944y.mo14900C(CompositionLocalsKt.m21160f());
                Strings.Companion companion3 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19611O), composerMo14944y, 0);
                strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19613Q), composerMo14944y, 0);
                jM22427h = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22427h();
                if (jM22427h == 16) {
                    jM22427h = textFieldColors2.m13116m(z5, false, zBooleanValue);
                }
                long j4 = jM22427h;
                Modifier modifierM17314a2 = FocusRequesterModifierKt.m17314a(SizeKt.m5478x(modifier3, SearchBar_androidKt.m12571A(), InputFieldHeight, SearchBar_androidKt.f19839e, 0.0f, 8, null), focusRequester);
                if ((i12 & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12564b(FocusState focusState) {
                            if (focusState.mo17333a()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12564b((FocusState) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12564b(FocusState focusState) {
                            if (focusState.mo17333a()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12564b((FocusState) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM17188a2 = FocusChangedModifierKt.m17188a(modifierM17314a2, (Function1) objMo14909L2);
                boolean zMo14935p3 = composerMo14944y.mo14935p(strM13855a);
                if ((i12 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zMo14935p = z7 | zMo14935p3 | composerMo14944y.mo14935p(strM13855a2);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                            if (z2) {
                                SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                            }
                            final FocusRequester focusRequester2 = focusRequester;
                            SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    focusRequester2.m17307f();
                                    return Boolean.TRUE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12565b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                            if (z2) {
                                SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                            }
                            final FocusRequester focusRequester2 = focusRequester;
                            SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    focusRequester2.m17307f();
                                    return Boolean.TRUE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12565b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierM21748d2 = SemanticsModifierKt.m21748d(modifierM17188a2, false, (Function1) objMo14909L3, 1, null);
                TextStyle textStyleM22418J2 = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22418J(new TextStyle(j4, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                SolidColor solidColor2 = new SolidColor(textFieldColors2.m13106c(false), null);
                KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
                if ((i12 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                i10 = i12 & 14;
                if (i10 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | z8;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z10) {
                    objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12566b(KeyboardActionScope keyboardActionScope) {
                            function2.invoke(str);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12566b((KeyboardActionScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12566b(KeyboardActionScope keyboardActionScope) {
                            function2.invoke(str);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12566b((KeyboardActionScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                KeyboardActions keyboardActions2 = new KeyboardActions(null, null, null, null, (Function1) objMo14909L4, null, 47, null);
                final boolean z15 = z5;
                final MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource3;
                final Function2 function19 = function10;
                final Function2 function110 = function11;
                final Function2 function111 = function12;
                final TextFieldColors textFieldColors6 = textFieldColors2;
                boolean z16 = z5;
                ComposableLambda composableLambdaM16516e2 = ComposableLambdaKt.m16516e(-2029278807, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12567b(Function2 function112, Composer composer3, int i110) {
                        int i21;
                        if ((i110 & 6) == 0) {
                            i21 = i110 | (composer3.mo14911N(function112) ? 4 : 2);
                        } else {
                            i21 = i110;
                        }
                        if ((i21 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2029278807, i21, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.android.kt:541)");
                        }
                        TextFieldDefaults textFieldDefaults = TextFieldDefaults.f21155a;
                        String str2 = str;
                        boolean z17 = z15;
                        VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                        MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource6;
                        Function2 function20 = function19;
                        final Function2 function21 = function110;
                        composer3.mo14936q(-1102017390);
                        ComposableLambda composableLambdaM16516e3 = function21 == null ? null : ComposableLambdaKt.m16516e(-1401341985, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12568b(Composer composer4, int i22) {
                                if ((i22 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1401341985, i22, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:551)");
                                }
                                Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, SearchBar_androidKt.f19841g, 0.0f, 2, null);
                                Function2 function22 = function21;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion4.m19969a();
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer4.mo14928i();
                                if (composer4.getInserting()) {
                                    composer4.mo14915R(function0M19969a);
                                } else {
                                    composer4.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer4);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion4.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
                                Function2 function2M19970b = companion4.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function22.invoke(composer4, 0);
                                composer4.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12568b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        composer3.mo14933n();
                        final Function2 function22 = function111;
                        composer3.mo14936q(-1102010155);
                        ComposableLambda composableLambdaM16516e4 = function22 == null ? null : ComposableLambdaKt.m16516e(907752083, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$2$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12569b(Composer composer4, int i22) {
                                if ((i22 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(907752083, i22, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:555)");
                                }
                                Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, C1840Dp.m23553h(-SearchBar_androidKt.f19841g), 0.0f, 2, null);
                                Function2 function23 = function22;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                                ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion4.m19969a();
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer4.mo14928i();
                                if (composer4.getInserting()) {
                                    composer4.mo14915R(function0M19969a);
                                } else {
                                    composer4.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer4);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion4.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion4.m19973e());
                                Function2 function2M19970b = companion4.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion4.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function23.invoke(composer4, 0);
                                composer4.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12569b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        composer3.mo14933n();
                        textFieldDefaults.m13124c(str2, function112, z17, true, visualTransformationM23168c, mutableInteractionSource7, false, null, function20, composableLambdaM16516e3, composableLambdaM16516e4, null, null, null, SearchBarDefaults.f19794a.m12559f(composer3, 6), textFieldColors6, TextFieldDefaults.m13120i(textFieldDefaults, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), ComposableSingletons$SearchBar_androidKt.f17063a.m11332a(), composer3, ((i21 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 27648, 113246208, 14528);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m12567b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i110 = 102236160 | i10 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                int i21 = i12 >> 9;
                TextFieldColors textFieldColors7 = textFieldColors2;
                BasicTextFieldKt.m6918e(str, function1, modifierM21748d2, z16, false, textStyleM22418J2, keyboardOptions2, keyboardActions2, true, 0, 0, null, null, mutableInteractionSource3, solidColor2, composableLambdaM16516e2, composerMo14944y, i110 | (i21 & 7168), 196608, 7696);
                if (z2) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z2);
                composer2 = composerMo14944y;
                zMo14938s = composer2.mo14938s(z11) | composer2.mo14911N(focusManager);
                objMo14909L5 = composer2.mo14909L();
                if (zMo14938s) {
                    objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                    composer2.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                    composer2.mo14902E(objMo14909L5);
                }
                EffectsKt.m15220e(boolValueOf2, (Function2) objMo14909L5, composer2, i21 & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                function13 = function10;
                function14 = function11;
                function15 = function12;
                mutableInteractionSource4 = mutableInteractionSource2;
                z12 = z16;
                textFieldColors3 = textFieldColors7;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i15 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i17 != 0) {
                        i9 = 1024;
                        function9 = null;
                    } else {
                        function9 = function6;
                        i9 = 1024;
                    }
                    if ((i9 & i5) != 0) {
                        textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                        i7 &= -15;
                    } else {
                        textFieldColorsM12563j = textFieldColors;
                    }
                    if (i18 != 0) {
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i15 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i17 != 0) {
                        i9 = 1024;
                        function9 = null;
                    } else {
                        function9 = function6;
                        i9 = 1024;
                    }
                    if ((i9 & i5) != 0) {
                        textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                        i7 &= -15;
                    } else {
                        textFieldColorsM12563j = textFieldColors;
                    }
                    if (i18 != 0) {
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1451366815, i12, i7, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.android.kt:494)");
                }
                composerMo14944y.mo14936q(-320443616);
                if (mutableInteractionSource2 == null) {
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L6;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                zBooleanValue = ((Boolean) FocusInteractionKt.m4962a(mutableInteractionSource3, composerMo14944y, 0).getValue()).booleanValue();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new FocusRequester();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                focusRequester = (FocusRequester) objMo14909L;
                focusManager = (FocusManager) composerMo14944y.mo14900C(CompositionLocalsKt.m21160f());
                Strings.Companion companion4 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19611O), composerMo14944y, 0);
                strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19613Q), composerMo14944y, 0);
                jM22427h = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22427h();
                if (jM22427h == 16) {
                    jM22427h = textFieldColors2.m13116m(z5, false, zBooleanValue);
                }
                long j5 = jM22427h;
                Modifier modifierM17314a3 = FocusRequesterModifierKt.m17314a(SizeKt.m5478x(modifier3, SearchBar_androidKt.m12571A(), InputFieldHeight, SearchBar_androidKt.f19839e, 0.0f, 8, null), focusRequester);
                if ((i12 & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12564b(FocusState focusState) {
                            if (focusState.mo17333a()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12564b((FocusState) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12564b(FocusState focusState) {
                            if (focusState.mo17333a()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12564b((FocusState) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM17188a3 = FocusChangedModifierKt.m17188a(modifierM17314a3, (Function1) objMo14909L2);
                boolean zMo14935p4 = composerMo14944y.mo14935p(strM13855a);
                if ((i12 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zMo14935p = z7 | zMo14935p4 | composerMo14944y.mo14935p(strM13855a2);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                            if (z2) {
                                SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                            }
                            final FocusRequester focusRequester2 = focusRequester;
                            SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    focusRequester2.m17307f();
                                    return Boolean.TRUE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12565b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                            if (z2) {
                                SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                            }
                            final FocusRequester focusRequester2 = focusRequester;
                            SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    focusRequester2.m17307f();
                                    return Boolean.TRUE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12565b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierM21748d3 = SemanticsModifierKt.m21748d(modifierM17188a3, false, (Function1) objMo14909L3, 1, null);
                TextStyle textStyleM22418J3 = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22418J(new TextStyle(j5, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                SolidColor solidColor3 = new SolidColor(textFieldColors2.m13106c(false), null);
                KeyboardOptions keyboardOptions3 = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
                if ((i12 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                i10 = i12 & 14;
                if (i10 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | z8;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z10) {
                    objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12566b(KeyboardActionScope keyboardActionScope) {
                            function2.invoke(str);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12566b((KeyboardActionScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12566b(KeyboardActionScope keyboardActionScope) {
                            function2.invoke(str);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12566b((KeyboardActionScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                KeyboardActions keyboardActions3 = new KeyboardActions(null, null, null, null, (Function1) objMo14909L4, null, 47, null);
                final boolean z17 = z5;
                final MutableInteractionSource mutableInteractionSource7 = mutableInteractionSource3;
                final Function2 function112 = function10;
                final Function2 function113 = function11;
                final Function2 function114 = function12;
                final TextFieldColors textFieldColors8 = textFieldColors2;
                boolean z18 = z5;
                ComposableLambda composableLambdaM16516e3 = ComposableLambdaKt.m16516e(-2029278807, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12567b(Function2 function115, Composer composer3, int i111) {
                        int i22;
                        if ((i111 & 6) == 0) {
                            i22 = i111 | (composer3.mo14911N(function115) ? 4 : 2);
                        } else {
                            i22 = i111;
                        }
                        if ((i22 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2029278807, i22, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.android.kt:541)");
                        }
                        TextFieldDefaults textFieldDefaults = TextFieldDefaults.f21155a;
                        String str2 = str;
                        boolean z19 = z17;
                        VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                        MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource7;
                        Function2 function20 = function112;
                        final Function2 function21 = function113;
                        composer3.mo14936q(-1102017390);
                        ComposableLambda composableLambdaM16516e4 = function21 == null ? null : ComposableLambdaKt.m16516e(-1401341985, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12568b(Composer composer4, int i23) {
                                if ((i23 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1401341985, i23, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:551)");
                                }
                                Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, SearchBar_androidKt.f19841g, 0.0f, 2, null);
                                Function2 function22 = function21;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion5.m19969a();
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer4.mo14928i();
                                if (composer4.getInserting()) {
                                    composer4.mo14915R(function0M19969a);
                                } else {
                                    composer4.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer4);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion5.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion5.m19973e());
                                Function2 function2M19970b = companion5.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion5.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function22.invoke(composer4, 0);
                                composer4.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12568b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        composer3.mo14933n();
                        final Function2 function22 = function114;
                        composer3.mo14936q(-1102010155);
                        ComposableLambda composableLambdaM16516e5 = function22 == null ? null : ComposableLambdaKt.m16516e(907752083, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$2$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12569b(Composer composer4, int i23) {
                                if ((i23 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(907752083, i23, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:555)");
                                }
                                Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, C1840Dp.m23553h(-SearchBar_androidKt.f19841g), 0.0f, 2, null);
                                Function2 function23 = function22;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                                ComposeUiNode.Companion companion5 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion5.m19969a();
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer4.mo14928i();
                                if (composer4.getInserting()) {
                                    composer4.mo14915R(function0M19969a);
                                } else {
                                    composer4.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer4);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion5.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion5.m19973e());
                                Function2 function2M19970b = companion5.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion5.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function23.invoke(composer4, 0);
                                composer4.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12569b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        composer3.mo14933n();
                        textFieldDefaults.m13124c(str2, function115, z19, true, visualTransformationM23168c, mutableInteractionSource8, false, null, function20, composableLambdaM16516e4, composableLambdaM16516e5, null, null, null, SearchBarDefaults.f19794a.m12559f(composer3, 6), textFieldColors8, TextFieldDefaults.m13120i(textFieldDefaults, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), ComposableSingletons$SearchBar_androidKt.f17063a.m11332a(), composer3, ((i22 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 27648, 113246208, 14528);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m12567b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i111 = 102236160 | i10 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                int i22 = i12 >> 9;
                TextFieldColors textFieldColors9 = textFieldColors2;
                BasicTextFieldKt.m6918e(str, function1, modifierM21748d3, z18, false, textStyleM22418J3, keyboardOptions3, keyboardActions3, true, 0, 0, null, null, mutableInteractionSource3, solidColor3, composableLambdaM16516e3, composerMo14944y, i111 | (i22 & 7168), 196608, 7696);
                if (z2) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                Boolean boolValueOf3 = Boolean.valueOf(z2);
                composer2 = composerMo14944y;
                zMo14938s = composer2.mo14938s(z11) | composer2.mo14911N(focusManager);
                objMo14909L5 = composer2.mo14909L();
                if (zMo14938s) {
                    objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                    composer2.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                    composer2.mo14902E(objMo14909L5);
                }
                EffectsKt.m15220e(boolValueOf3, (Function2) objMo14909L5, composer2, i22 & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                function13 = function10;
                function14 = function11;
                function15 = function12;
                mutableInteractionSource4 = mutableInteractionSource2;
                z12 = z18;
                textFieldColors3 = textFieldColors9;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12570b(Composer composer3, int i23) {
                        this.f19819g.m12554a(str, function1, function2, z2, function3, modifier4, z12, function13, function14, function15, textFieldColors3, mutableInteractionSource4, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12570b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 48;
        if ((i5 & 4096) != 0) {
            if ((i4 & 384) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i7 |= i8;
            }
            if ((i12 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i15 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i17 != 0) {
                        i9 = 1024;
                        function9 = null;
                    } else {
                        function9 = function6;
                        i9 = 1024;
                    }
                    if ((i9 & i5) != 0) {
                        textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                        i7 &= -15;
                    } else {
                        textFieldColorsM12563j = textFieldColors;
                    }
                    if (i18 != 0) {
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i15 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i17 != 0) {
                        i9 = 1024;
                        function9 = null;
                    } else {
                        function9 = function6;
                        i9 = 1024;
                    }
                    if ((i9 & i5) != 0) {
                        textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                        i7 &= -15;
                    } else {
                        textFieldColorsM12563j = textFieldColors;
                    }
                    if (i18 != 0) {
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1451366815, i12, i7, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.android.kt:494)");
                }
                composerMo14944y.mo14936q(-320443616);
                if (mutableInteractionSource2 == null) {
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L6;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                zBooleanValue = ((Boolean) FocusInteractionKt.m4962a(mutableInteractionSource3, composerMo14944y, 0).getValue()).booleanValue();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new FocusRequester();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                focusRequester = (FocusRequester) objMo14909L;
                focusManager = (FocusManager) composerMo14944y.mo14900C(CompositionLocalsKt.m21160f());
                Strings.Companion companion5 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19611O), composerMo14944y, 0);
                strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19613Q), composerMo14944y, 0);
                jM22427h = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22427h();
                if (jM22427h == 16) {
                    jM22427h = textFieldColors2.m13116m(z5, false, zBooleanValue);
                }
                long j6 = jM22427h;
                Modifier modifierM17314a4 = FocusRequesterModifierKt.m17314a(SizeKt.m5478x(modifier3, SearchBar_androidKt.m12571A(), InputFieldHeight, SearchBar_androidKt.f19839e, 0.0f, 8, null), focusRequester);
                if ((i12 & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12564b(FocusState focusState) {
                            if (focusState.mo17333a()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12564b((FocusState) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12564b(FocusState focusState) {
                            if (focusState.mo17333a()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12564b((FocusState) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM17188a4 = FocusChangedModifierKt.m17188a(modifierM17314a4, (Function1) objMo14909L2);
                boolean zMo14935p5 = composerMo14944y.mo14935p(strM13855a);
                if ((i12 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zMo14935p = z7 | zMo14935p5 | composerMo14944y.mo14935p(strM13855a2);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                            if (z2) {
                                SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                            }
                            final FocusRequester focusRequester2 = focusRequester;
                            SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    focusRequester2.m17307f();
                                    return Boolean.TRUE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12565b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                            if (z2) {
                                SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                            }
                            final FocusRequester focusRequester2 = focusRequester;
                            SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    focusRequester2.m17307f();
                                    return Boolean.TRUE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12565b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierM21748d4 = SemanticsModifierKt.m21748d(modifierM17188a4, false, (Function1) objMo14909L3, 1, null);
                TextStyle textStyleM22418J4 = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22418J(new TextStyle(j6, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                SolidColor solidColor4 = new SolidColor(textFieldColors2.m13106c(false), null);
                KeyboardOptions keyboardOptions4 = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
                if ((i12 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                i10 = i12 & 14;
                if (i10 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | z8;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z10) {
                    objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12566b(KeyboardActionScope keyboardActionScope) {
                            function2.invoke(str);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12566b((KeyboardActionScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12566b(KeyboardActionScope keyboardActionScope) {
                            function2.invoke(str);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12566b((KeyboardActionScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                KeyboardActions keyboardActions4 = new KeyboardActions(null, null, null, null, (Function1) objMo14909L4, null, 47, null);
                final boolean z19 = z5;
                final MutableInteractionSource mutableInteractionSource8 = mutableInteractionSource3;
                final Function2 function115 = function10;
                final Function2 function116 = function11;
                final Function2 function117 = function12;
                final TextFieldColors textFieldColors10 = textFieldColors2;
                boolean z110 = z5;
                ComposableLambda composableLambdaM16516e4 = ComposableLambdaKt.m16516e(-2029278807, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12567b(Function2 function118, Composer composer3, int i112) {
                        int i23;
                        if ((i112 & 6) == 0) {
                            i23 = i112 | (composer3.mo14911N(function118) ? 4 : 2);
                        } else {
                            i23 = i112;
                        }
                        if ((i23 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2029278807, i23, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.android.kt:541)");
                        }
                        TextFieldDefaults textFieldDefaults = TextFieldDefaults.f21155a;
                        String str2 = str;
                        boolean z111 = z19;
                        VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                        MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource8;
                        Function2 function20 = function115;
                        final Function2 function21 = function116;
                        composer3.mo14936q(-1102017390);
                        ComposableLambda composableLambdaM16516e5 = function21 == null ? null : ComposableLambdaKt.m16516e(-1401341985, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12568b(Composer composer4, int i24) {
                                if ((i24 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1401341985, i24, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:551)");
                                }
                                Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, SearchBar_androidKt.f19841g, 0.0f, 2, null);
                                Function2 function22 = function21;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                                ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion6.m19969a();
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer4.mo14928i();
                                if (composer4.getInserting()) {
                                    composer4.mo14915R(function0M19969a);
                                } else {
                                    composer4.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer4);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion6.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion6.m19973e());
                                Function2 function2M19970b = companion6.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion6.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function22.invoke(composer4, 0);
                                composer4.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12568b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        composer3.mo14933n();
                        final Function2 function22 = function117;
                        composer3.mo14936q(-1102010155);
                        ComposableLambda composableLambdaM16516e6 = function22 == null ? null : ComposableLambdaKt.m16516e(907752083, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$2$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12569b(Composer composer4, int i24) {
                                if ((i24 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(907752083, i24, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:555)");
                                }
                                Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, C1840Dp.m23553h(-SearchBar_androidKt.f19841g), 0.0f, 2, null);
                                Function2 function23 = function22;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                                ComposeUiNode.Companion companion6 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion6.m19969a();
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer4.mo14928i();
                                if (composer4.getInserting()) {
                                    composer4.mo14915R(function0M19969a);
                                } else {
                                    composer4.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer4);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion6.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion6.m19973e());
                                Function2 function2M19970b = companion6.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion6.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function23.invoke(composer4, 0);
                                composer4.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12569b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        composer3.mo14933n();
                        textFieldDefaults.m13124c(str2, function118, z111, true, visualTransformationM23168c, mutableInteractionSource9, false, null, function20, composableLambdaM16516e5, composableLambdaM16516e6, null, null, null, SearchBarDefaults.f19794a.m12559f(composer3, 6), textFieldColors10, TextFieldDefaults.m13120i(textFieldDefaults, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), ComposableSingletons$SearchBar_androidKt.f17063a.m11332a(), composer3, ((i23 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 27648, 113246208, 14528);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m12567b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i112 = 102236160 | i10 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                int i23 = i12 >> 9;
                TextFieldColors textFieldColors11 = textFieldColors2;
                BasicTextFieldKt.m6918e(str, function1, modifierM21748d4, z110, false, textStyleM22418J4, keyboardOptions4, keyboardActions4, true, 0, 0, null, null, mutableInteractionSource3, solidColor4, composableLambdaM16516e4, composerMo14944y, i112 | (i23 & 7168), 196608, 7696);
                if (z2) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                Boolean boolValueOf4 = Boolean.valueOf(z2);
                composer2 = composerMo14944y;
                zMo14938s = composer2.mo14938s(z11) | composer2.mo14911N(focusManager);
                objMo14909L5 = composer2.mo14909L();
                if (zMo14938s) {
                    objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                    composer2.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                    composer2.mo14902E(objMo14909L5);
                }
                EffectsKt.m15220e(boolValueOf4, (Function2) objMo14909L5, composer2, i23 & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                function13 = function10;
                function14 = function11;
                function15 = function12;
                mutableInteractionSource4 = mutableInteractionSource2;
                z12 = z110;
                textFieldColors3 = textFieldColors11;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i15 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i17 != 0) {
                        i9 = 1024;
                        function9 = null;
                    } else {
                        function9 = function6;
                        i9 = 1024;
                    }
                    if ((i9 & i5) != 0) {
                        textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                        i7 &= -15;
                    } else {
                        textFieldColorsM12563j = textFieldColors;
                    }
                    if (i18 != 0) {
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                    }
                } else {
                    if (i13 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    } else {
                        modifier2 = modifier;
                    }
                    if (i14 != 0) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    if (i15 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (i16 != 0) {
                        function8 = null;
                    } else {
                        function8 = function5;
                    }
                    if (i17 != 0) {
                        i9 = 1024;
                        function9 = null;
                    } else {
                        function9 = function6;
                        i9 = 1024;
                    }
                    if ((i9 & i5) != 0) {
                        textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                        i7 &= -15;
                    } else {
                        textFieldColorsM12563j = textFieldColors;
                    }
                    if (i18 != 0) {
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                        mutableInteractionSource2 = null;
                    } else {
                        mutableInteractionSource2 = mutableInteractionSource;
                        textFieldColors2 = textFieldColorsM12563j;
                        function10 = function7;
                        function11 = function8;
                        function12 = function9;
                        modifier3 = modifier2;
                        z5 = z4;
                    }
                }
                composerMo14944y.mo14903F();
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1451366815, i12, i7, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.android.kt:494)");
                }
                composerMo14944y.mo14936q(-320443616);
                if (mutableInteractionSource2 == null) {
                    objMo14909L6 = composerMo14944y.mo14909L();
                    if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                        objMo14909L6 = InteractionSourceKt.m4968a();
                        composerMo14944y.mo14902E(objMo14909L6);
                    }
                    mutableInteractionSource3 = (MutableInteractionSource) objMo14909L6;
                } else {
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                composerMo14944y.mo14933n();
                zBooleanValue = ((Boolean) FocusInteractionKt.m4962a(mutableInteractionSource3, composerMo14944y, 0).getValue()).booleanValue();
                objMo14909L = composerMo14944y.mo14909L();
                companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = new FocusRequester();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                focusRequester = (FocusRequester) objMo14909L;
                focusManager = (FocusManager) composerMo14944y.mo14900C(CompositionLocalsKt.m21160f());
                Strings.Companion companion6 = Strings.INSTANCE;
                strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19611O), composerMo14944y, 0);
                strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19613Q), composerMo14944y, 0);
                jM22427h = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22427h();
                if (jM22427h == 16) {
                    jM22427h = textFieldColors2.m13116m(z5, false, zBooleanValue);
                }
                long j7 = jM22427h;
                Modifier modifierM17314a5 = FocusRequesterModifierKt.m17314a(SizeKt.m5478x(modifier3, SearchBar_androidKt.m12571A(), InputFieldHeight, SearchBar_androidKt.f19839e, 0.0f, 8, null), focusRequester);
                if ((i12 & 57344) == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objMo14909L2 = composerMo14944y.mo14909L();
                if (z6) {
                    objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12564b(FocusState focusState) {
                            if (focusState.mo17333a()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12564b((FocusState) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                } else {
                    objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12564b(FocusState focusState) {
                            if (focusState.mo17333a()) {
                                function3.invoke(Boolean.TRUE);
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12564b((FocusState) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                Modifier modifierM17188a5 = FocusChangedModifierKt.m17188a(modifierM17314a5, (Function1) objMo14909L2);
                boolean zMo14935p6 = composerMo14944y.mo14935p(strM13855a);
                if ((i12 & 7168) == 2048) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zMo14935p = z7 | zMo14935p6 | composerMo14944y.mo14935p(strM13855a2);
                objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14935p) {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                            if (z2) {
                                SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                            }
                            final FocusRequester focusRequester2 = focusRequester;
                            SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    focusRequester2.m17307f();
                                    return Boolean.TRUE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12565b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                } else {
                    objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                            if (z2) {
                                SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                            }
                            final FocusRequester focusRequester2 = focusRequester;
                            SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Boolean invoke() {
                                    focusRequester2.m17307f();
                                    return Boolean.TRUE;
                                }
                            }, 1, null);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12565b((SemanticsPropertyReceiver) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                Modifier modifierM21748d5 = SemanticsModifierKt.m21748d(modifierM17188a5, false, (Function1) objMo14909L3, 1, null);
                TextStyle textStyleM22418J5 = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22418J(new TextStyle(j7, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
                SolidColor solidColor5 = new SolidColor(textFieldColors2.m13106c(false), null);
                KeyboardOptions keyboardOptions5 = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
                if ((i12 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                i10 = i12 & 14;
                if (i10 == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | z8;
                objMo14909L4 = composerMo14944y.mo14909L();
                if (z10) {
                    objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12566b(KeyboardActionScope keyboardActionScope) {
                            function2.invoke(str);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12566b((KeyboardActionScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                } else {
                    objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12566b(KeyboardActionScope keyboardActionScope) {
                            function2.invoke(str);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m12566b((KeyboardActionScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L4);
                }
                KeyboardActions keyboardActions5 = new KeyboardActions(null, null, null, null, (Function1) objMo14909L4, null, 47, null);
                final boolean z111 = z5;
                final MutableInteractionSource mutableInteractionSource9 = mutableInteractionSource3;
                final Function2 function118 = function10;
                final Function2 function119 = function11;
                final Function2 function1110 = function12;
                final TextFieldColors textFieldColors12 = textFieldColors2;
                boolean z112 = z5;
                ComposableLambda composableLambdaM16516e5 = ComposableLambdaKt.m16516e(-2029278807, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12567b(Function2 function1111, Composer composer3, int i113) {
                        int i24;
                        if ((i113 & 6) == 0) {
                            i24 = i113 | (composer3.mo14911N(function1111) ? 4 : 2);
                        } else {
                            i24 = i113;
                        }
                        if ((i24 & 19) == 18 && composer3.mo14921b()) {
                            composer3.mo14930k();
                            return;
                        }
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15078S(-2029278807, i24, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.android.kt:541)");
                        }
                        TextFieldDefaults textFieldDefaults = TextFieldDefaults.f21155a;
                        String str2 = str;
                        boolean z113 = z111;
                        VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                        MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource9;
                        Function2 function20 = function118;
                        final Function2 function21 = function119;
                        composer3.mo14936q(-1102017390);
                        ComposableLambda composableLambdaM16516e6 = function21 == null ? null : ComposableLambdaKt.m16516e(-1401341985, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$1$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12568b(Composer composer4, int i25) {
                                if ((i25 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(-1401341985, i25, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:551)");
                                }
                                Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, SearchBar_androidKt.f19841g, 0.0f, 2, null);
                                Function2 function22 = function21;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                                ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion7.m19969a();
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer4.mo14928i();
                                if (composer4.getInserting()) {
                                    composer4.mo14915R(function0M19969a);
                                } else {
                                    composer4.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer4);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion7.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion7.m19973e());
                                Function2 function2M19970b = companion7.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion7.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function22.invoke(composer4, 0);
                                composer4.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12568b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        composer3.mo14933n();
                        final Function2 function22 = function1110;
                        composer3.mo14936q(-1102010155);
                        ComposableLambda composableLambdaM16516e7 = function22 == null ? null : ComposableLambdaKt.m16516e(907752083, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$2$1
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m12569b(Composer composer4, int i25) {
                                if ((i25 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(907752083, i25, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:555)");
                                }
                                Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, C1840Dp.m23553h(-SearchBar_androidKt.f19841g), 0.0f, 2, null);
                                Function2 function23 = function22;
                                MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                                int iM14891a = ComposablesKt.m14891a(composer4, 0);
                                CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                                Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                                ComposeUiNode.Companion companion7 = ComposeUiNode.INSTANCE;
                                Function0 function0M19969a = companion7.m19969a();
                                if (!(composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.m14893c();
                                }
                                composer4.mo14928i();
                                if (composer4.getInserting()) {
                                    composer4.mo14915R(function0M19969a);
                                } else {
                                    composer4.mo14924e();
                                }
                                Composer composerM15873a = Updater.m15873a(composer4);
                                Updater.m15877e(composerM15873a, measurePolicyM5080h, companion7.m19971c());
                                Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion7.m19973e());
                                Function2 function2M19970b = companion7.m19970b();
                                if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                    composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                    composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                                }
                                Updater.m15877e(composerM15873a, modifierM16934e, companion7.m19972d());
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                                function23.invoke(composer4, 0);
                                composer4.mo14926g();
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m12569b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                        composer3.mo14933n();
                        textFieldDefaults.m13124c(str2, function1111, z113, true, visualTransformationM23168c, mutableInteractionSource10, false, null, function20, composableLambdaM16516e6, composableLambdaM16516e7, null, null, null, SearchBarDefaults.f19794a.m12559f(composer3, 6), textFieldColors12, TextFieldDefaults.m13120i(textFieldDefaults, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), ComposableSingletons$SearchBar_androidKt.f17063a.m11332a(), composer3, ((i24 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 27648, 113246208, 14528);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                        m12567b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                        return Unit.f175455a;
                    }
                }, composerMo14944y, 54);
                int i113 = 102236160 | i10 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                int i24 = i12 >> 9;
                TextFieldColors textFieldColors13 = textFieldColors2;
                BasicTextFieldKt.m6918e(str, function1, modifierM21748d5, z112, false, textStyleM22418J5, keyboardOptions5, keyboardActions5, true, 0, 0, null, null, mutableInteractionSource3, solidColor5, composableLambdaM16516e5, composerMo14944y, i113 | (i24 & 7168), 196608, 7696);
                if (z2) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                Boolean boolValueOf5 = Boolean.valueOf(z2);
                composer2 = composerMo14944y;
                zMo14938s = composer2.mo14938s(z11) | composer2.mo14911N(focusManager);
                objMo14909L5 = composer2.mo14909L();
                if (zMo14938s) {
                    objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                    composer2.mo14902E(objMo14909L5);
                } else {
                    objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                    composer2.mo14902E(objMo14909L5);
                }
                EffectsKt.m15220e(boolValueOf5, (Function2) objMo14909L5, composer2, i24 & 14);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                modifier4 = modifier3;
                function13 = function10;
                function14 = function11;
                function15 = function12;
                mutableInteractionSource4 = mutableInteractionSource2;
                z12 = z112;
                textFieldColors3 = textFieldColors13;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$6
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12570b(Composer composer3, int i25) {
                        this.f19819g.m12554a(str, function1, function2, z2, function3, modifier4, z12, function13, function14, function15, textFieldColors3, mutableInteractionSource4, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m12570b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i7 |= 384;
        if ((i12 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i14 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i15 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i16 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (i17 != 0) {
                    i9 = 1024;
                    function9 = null;
                } else {
                    function9 = function6;
                    i9 = 1024;
                }
                if ((i9 & i5) != 0) {
                    textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                    i7 &= -15;
                } else {
                    textFieldColorsM12563j = textFieldColors;
                }
                if (i18 != 0) {
                    textFieldColors2 = textFieldColorsM12563j;
                    function10 = function7;
                    function11 = function8;
                    function12 = function9;
                    modifier3 = modifier2;
                    z5 = z4;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    textFieldColors2 = textFieldColorsM12563j;
                    function10 = function7;
                    function11 = function8;
                    function12 = function9;
                    modifier3 = modifier2;
                    z5 = z4;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i14 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i15 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i16 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (i17 != 0) {
                    i9 = 1024;
                    function9 = null;
                } else {
                    function9 = function6;
                    i9 = 1024;
                }
                if ((i9 & i5) != 0) {
                    textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                    i7 &= -15;
                } else {
                    textFieldColorsM12563j = textFieldColors;
                }
                if (i18 != 0) {
                    textFieldColors2 = textFieldColorsM12563j;
                    function10 = function7;
                    function11 = function8;
                    function12 = function9;
                    modifier3 = modifier2;
                    z5 = z4;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    textFieldColors2 = textFieldColorsM12563j;
                    function10 = function7;
                    function11 = function8;
                    function12 = function9;
                    modifier3 = modifier2;
                    z5 = z4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1451366815, i12, i7, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.android.kt:494)");
            }
            composerMo14944y.mo14936q(-320443616);
            if (mutableInteractionSource2 == null) {
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                    objMo14909L6 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L6;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            composerMo14944y.mo14933n();
            zBooleanValue = ((Boolean) FocusInteractionKt.m4962a(mutableInteractionSource3, composerMo14944y, 0).getValue()).booleanValue();
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new FocusRequester();
                composerMo14944y.mo14902E(objMo14909L);
            }
            focusRequester = (FocusRequester) objMo14909L;
            focusManager = (FocusManager) composerMo14944y.mo14900C(CompositionLocalsKt.m21160f());
            Strings.Companion companion7 = Strings.INSTANCE;
            strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19611O), composerMo14944y, 0);
            strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19613Q), composerMo14944y, 0);
            jM22427h = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22427h();
            if (jM22427h == 16) {
                jM22427h = textFieldColors2.m13116m(z5, false, zBooleanValue);
            }
            long j8 = jM22427h;
            Modifier modifierM17314a6 = FocusRequesterModifierKt.m17314a(SizeKt.m5478x(modifier3, SearchBar_androidKt.m12571A(), InputFieldHeight, SearchBar_androidKt.f19839e, 0.0f, 8, null), focusRequester);
            if ((i12 & 57344) == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z6) {
                objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12564b(FocusState focusState) {
                        if (focusState.mo17333a()) {
                            function3.invoke(Boolean.TRUE);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12564b((FocusState) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12564b(FocusState focusState) {
                        if (focusState.mo17333a()) {
                            function3.invoke(Boolean.TRUE);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12564b((FocusState) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Modifier modifierM17188a6 = FocusChangedModifierKt.m17188a(modifierM17314a6, (Function1) objMo14909L2);
            boolean zMo14935p7 = composerMo14944y.mo14935p(strM13855a);
            if ((i12 & 7168) == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            zMo14935p = z7 | zMo14935p7 | composerMo14944y.mo14935p(strM13855a2);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        if (z2) {
                            SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                        }
                        final FocusRequester focusRequester2 = focusRequester;
                        SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                focusRequester2.m17307f();
                                return Boolean.TRUE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12565b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        if (z2) {
                            SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                        }
                        final FocusRequester focusRequester2 = focusRequester;
                        SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                focusRequester2.m17307f();
                                return Boolean.TRUE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12565b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Modifier modifierM21748d6 = SemanticsModifierKt.m21748d(modifierM17188a6, false, (Function1) objMo14909L3, 1, null);
            TextStyle textStyleM22418J6 = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22418J(new TextStyle(j8, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
            SolidColor solidColor6 = new SolidColor(textFieldColors2.m13106c(false), null);
            KeyboardOptions keyboardOptions6 = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
            if ((i12 & 896) == 256) {
                z8 = true;
            } else {
                z8 = false;
            }
            i10 = i12 & 14;
            if (i10 == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z9 | z8;
            objMo14909L4 = composerMo14944y.mo14909L();
            if (z10) {
                objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12566b(KeyboardActionScope keyboardActionScope) {
                        function2.invoke(str);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12566b((KeyboardActionScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12566b(KeyboardActionScope keyboardActionScope) {
                        function2.invoke(str);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12566b((KeyboardActionScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            KeyboardActions keyboardActions6 = new KeyboardActions(null, null, null, null, (Function1) objMo14909L4, null, 47, null);
            final boolean z113 = z5;
            final MutableInteractionSource mutableInteractionSource10 = mutableInteractionSource3;
            final Function2 function1111 = function10;
            final Function2 function1112 = function11;
            final Function2 function1113 = function12;
            final TextFieldColors textFieldColors14 = textFieldColors2;
            boolean z114 = z5;
            ComposableLambda composableLambdaM16516e6 = ComposableLambdaKt.m16516e(-2029278807, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m12567b(Function2 function1114, Composer composer3, int i114) {
                    int i25;
                    if ((i114 & 6) == 0) {
                        i25 = i114 | (composer3.mo14911N(function1114) ? 4 : 2);
                    } else {
                        i25 = i114;
                    }
                    if ((i25 & 19) == 18 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2029278807, i25, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.android.kt:541)");
                    }
                    TextFieldDefaults textFieldDefaults = TextFieldDefaults.f21155a;
                    String str2 = str;
                    boolean z115 = z113;
                    VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                    MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource10;
                    Function2 function20 = function1111;
                    final Function2 function21 = function1112;
                    composer3.mo14936q(-1102017390);
                    ComposableLambda composableLambdaM16516e7 = function21 == null ? null : ComposableLambdaKt.m16516e(-1401341985, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12568b(Composer composer4, int i26) {
                            if ((i26 & 3) == 2 && composer4.mo14921b()) {
                                composer4.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1401341985, i26, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:551)");
                            }
                            Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, SearchBar_androidKt.f19841g, 0.0f, 2, null);
                            Function2 function22 = function21;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer4, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion8.m19969a();
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer4.mo14928i();
                            if (composer4.getInserting()) {
                                composer4.mo14915R(function0M19969a);
                            } else {
                                composer4.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer4);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion8.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion8.m19973e());
                            Function2 function2M19970b = companion8.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion8.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function22.invoke(composer4, 0);
                            composer4.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12568b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54);
                    composer3.mo14933n();
                    final Function2 function22 = function1113;
                    composer3.mo14936q(-1102010155);
                    ComposableLambda composableLambdaM16516e8 = function22 == null ? null : ComposableLambdaKt.m16516e(907752083, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$2$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12569b(Composer composer4, int i26) {
                            if ((i26 & 3) == 2 && composer4.mo14921b()) {
                                composer4.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(907752083, i26, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:555)");
                            }
                            Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, C1840Dp.m23553h(-SearchBar_androidKt.f19841g), 0.0f, 2, null);
                            Function2 function23 = function22;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer4, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                            ComposeUiNode.Companion companion8 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion8.m19969a();
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer4.mo14928i();
                            if (composer4.getInserting()) {
                                composer4.mo14915R(function0M19969a);
                            } else {
                                composer4.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer4);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion8.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion8.m19973e());
                            Function2 function2M19970b = companion8.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion8.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function23.invoke(composer4, 0);
                            composer4.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12569b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54);
                    composer3.mo14933n();
                    textFieldDefaults.m13124c(str2, function1114, z115, true, visualTransformationM23168c, mutableInteractionSource11, false, null, function20, composableLambdaM16516e7, composableLambdaM16516e8, null, null, null, SearchBarDefaults.f19794a.m12559f(composer3, 6), textFieldColors14, TextFieldDefaults.m13120i(textFieldDefaults, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), ComposableSingletons$SearchBar_androidKt.f17063a.m11332a(), composer3, ((i25 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 27648, 113246208, 14528);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m12567b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            int i114 = 102236160 | i10 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            int i25 = i12 >> 9;
            TextFieldColors textFieldColors15 = textFieldColors2;
            BasicTextFieldKt.m6918e(str, function1, modifierM21748d6, z114, false, textStyleM22418J6, keyboardOptions6, keyboardActions6, true, 0, 0, null, null, mutableInteractionSource3, solidColor6, composableLambdaM16516e6, composerMo14944y, i114 | (i25 & 7168), 196608, 7696);
            if (z2) {
                z11 = false;
            } else {
                z11 = false;
            }
            Boolean boolValueOf6 = Boolean.valueOf(z2);
            composer2 = composerMo14944y;
            zMo14938s = composer2.mo14938s(z11) | composer2.mo14911N(focusManager);
            objMo14909L5 = composer2.mo14909L();
            if (zMo14938s) {
                objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                composer2.mo14902E(objMo14909L5);
            } else {
                objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                composer2.mo14902E(objMo14909L5);
            }
            EffectsKt.m15220e(boolValueOf6, (Function2) objMo14909L5, composer2, i25 & 14);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            function13 = function10;
            function14 = function11;
            function15 = function12;
            mutableInteractionSource4 = mutableInteractionSource2;
            z12 = z114;
            textFieldColors3 = textFieldColors15;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i14 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i15 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i16 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (i17 != 0) {
                    i9 = 1024;
                    function9 = null;
                } else {
                    function9 = function6;
                    i9 = 1024;
                }
                if ((i9 & i5) != 0) {
                    textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                    i7 &= -15;
                } else {
                    textFieldColorsM12563j = textFieldColors;
                }
                if (i18 != 0) {
                    textFieldColors2 = textFieldColorsM12563j;
                    function10 = function7;
                    function11 = function8;
                    function12 = function9;
                    modifier3 = modifier2;
                    z5 = z4;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    textFieldColors2 = textFieldColorsM12563j;
                    function10 = function7;
                    function11 = function8;
                    function12 = function9;
                    modifier3 = modifier2;
                    z5 = z4;
                }
            } else {
                if (i13 != 0) {
                    modifier2 = Modifier.INSTANCE;
                } else {
                    modifier2 = modifier;
                }
                if (i14 != 0) {
                    z4 = true;
                } else {
                    z4 = z3;
                }
                if (i15 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (i16 != 0) {
                    function8 = null;
                } else {
                    function8 = function5;
                }
                if (i17 != 0) {
                    i9 = 1024;
                    function9 = null;
                } else {
                    function9 = function6;
                    i9 = 1024;
                }
                if ((i9 & i5) != 0) {
                    textFieldColorsM12563j = m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerMo14944y, 0, (i7 << 6) & 57344, 16383);
                    i7 &= -15;
                } else {
                    textFieldColorsM12563j = textFieldColors;
                }
                if (i18 != 0) {
                    textFieldColors2 = textFieldColorsM12563j;
                    function10 = function7;
                    function11 = function8;
                    function12 = function9;
                    modifier3 = modifier2;
                    z5 = z4;
                    mutableInteractionSource2 = null;
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                    textFieldColors2 = textFieldColorsM12563j;
                    function10 = function7;
                    function11 = function8;
                    function12 = function9;
                    modifier3 = modifier2;
                    z5 = z4;
                }
            }
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1451366815, i12, i7, "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.android.kt:494)");
            }
            composerMo14944y.mo14936q(-320443616);
            if (mutableInteractionSource2 == null) {
                objMo14909L6 = composerMo14944y.mo14909L();
                if (objMo14909L6 == Composer.INSTANCE.m14946a()) {
                    objMo14909L6 = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L6);
                }
                mutableInteractionSource3 = (MutableInteractionSource) objMo14909L6;
            } else {
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            composerMo14944y.mo14933n();
            zBooleanValue = ((Boolean) FocusInteractionKt.m4962a(mutableInteractionSource3, composerMo14944y, 0).getValue()).booleanValue();
            objMo14909L = composerMo14944y.mo14909L();
            companion = Composer.INSTANCE;
            if (objMo14909L == companion.m14946a()) {
                objMo14909L = new FocusRequester();
                composerMo14944y.mo14902E(objMo14909L);
            }
            focusRequester = (FocusRequester) objMo14909L;
            focusManager = (FocusManager) composerMo14944y.mo14900C(CompositionLocalsKt.m21160f());
            Strings.Companion companion8 = Strings.INSTANCE;
            strM13855a = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19611O), composerMo14944y, 0);
            strM13855a2 = Strings_androidKt.m13855a(Strings.m13850a(R.string.f19613Q), composerMo14944y, 0);
            jM22427h = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22427h();
            if (jM22427h == 16) {
                jM22427h = textFieldColors2.m13116m(z5, false, zBooleanValue);
            }
            long j9 = jM22427h;
            Modifier modifierM17314a7 = FocusRequesterModifierKt.m17314a(SizeKt.m5478x(modifier3, SearchBar_androidKt.m12571A(), InputFieldHeight, SearchBar_androidKt.f19839e, 0.0f, 8, null), focusRequester);
            if ((i12 & 57344) == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            objMo14909L2 = composerMo14944y.mo14909L();
            if (z6) {
                objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12564b(FocusState focusState) {
                        if (focusState.mo17333a()) {
                            function3.invoke(Boolean.TRUE);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12564b((FocusState) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            } else {
                objMo14909L2 = new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$1$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12564b(FocusState focusState) {
                        if (focusState.mo17333a()) {
                            function3.invoke(Boolean.TRUE);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12564b((FocusState) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L2);
            }
            Modifier modifierM17188a7 = FocusChangedModifierKt.m17188a(modifierM17314a7, (Function1) objMo14909L2);
            boolean zMo14935p8 = composerMo14944y.mo14935p(strM13855a);
            if ((i12 & 7168) == 2048) {
                z7 = true;
            } else {
                z7 = false;
            }
            zMo14935p = z7 | zMo14935p8 | composerMo14944y.mo14935p(strM13855a2);
            objMo14909L3 = composerMo14944y.mo14909L();
            if (zMo14935p) {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        if (z2) {
                            SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                        }
                        final FocusRequester focusRequester2 = focusRequester;
                        SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                focusRequester2.m17307f();
                                return Boolean.TRUE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12565b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            } else {
                objMo14909L3 = new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12565b(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.m21875a0(semanticsPropertyReceiver, strM13855a);
                        if (z2) {
                            SemanticsPropertiesKt.m21909r0(semanticsPropertyReceiver, strM13855a2);
                        }
                        final FocusRequester focusRequester2 = focusRequester;
                        SemanticsPropertiesKt.m21924z(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$2$1.1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Boolean invoke() {
                                focusRequester2.m17307f();
                                return Boolean.TRUE;
                            }
                        }, 1, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12565b((SemanticsPropertyReceiver) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L3);
            }
            Modifier modifierM21748d7 = SemanticsModifierKt.m21748d(modifierM17188a7, false, (Function1) objMo14909L3, 1, null);
            TextStyle textStyleM22418J7 = ((TextStyle) composerMo14944y.mo14900C(TextKt.m13182f())).m22418J(new TextStyle(j9, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
            SolidColor solidColor7 = new SolidColor(textFieldColors2.m13106c(false), null);
            KeyboardOptions keyboardOptions7 = new KeyboardOptions(0, null, 0, ImeAction.INSTANCE.m23018g(), null, null, null, 119, null);
            if ((i12 & 896) == 256) {
                z8 = true;
            } else {
                z8 = false;
            }
            i10 = i12 & 14;
            if (i10 == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z9 | z8;
            objMo14909L4 = composerMo14944y.mo14909L();
            if (z10) {
                objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12566b(KeyboardActionScope keyboardActionScope) {
                        function2.invoke(str);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12566b((KeyboardActionScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            } else {
                objMo14909L4 = new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$3$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m12566b(KeyboardActionScope keyboardActionScope) {
                        function2.invoke(str);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m12566b((KeyboardActionScope) obj);
                        return Unit.f175455a;
                    }
                };
                composerMo14944y.mo14902E(objMo14909L4);
            }
            KeyboardActions keyboardActions7 = new KeyboardActions(null, null, null, null, (Function1) objMo14909L4, null, 47, null);
            final boolean z115 = z5;
            final MutableInteractionSource mutableInteractionSource11 = mutableInteractionSource3;
            final Function2 function1114 = function10;
            final Function2 function1115 = function11;
            final Function2 function1116 = function12;
            final TextFieldColors textFieldColors16 = textFieldColors2;
            boolean z116 = z5;
            ComposableLambda composableLambdaM16516e7 = ComposableLambdaKt.m16516e(-2029278807, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }

                /* JADX INFO: renamed from: b */
                public final void m12567b(Function2 function1117, Composer composer3, int i115) {
                    int i26;
                    if ((i115 & 6) == 0) {
                        i26 = i115 | (composer3.mo14911N(function1117) ? 4 : 2);
                    } else {
                        i26 = i115;
                    }
                    if ((i26 & 19) == 18 && composer3.mo14921b()) {
                        composer3.mo14930k();
                        return;
                    }
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15078S(-2029278807, i26, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous> (SearchBar.android.kt:541)");
                    }
                    TextFieldDefaults textFieldDefaults = TextFieldDefaults.f21155a;
                    String str2 = str;
                    boolean z117 = z115;
                    VisualTransformation visualTransformationM23168c = VisualTransformation.INSTANCE.m23168c();
                    MutableInteractionSource mutableInteractionSource12 = mutableInteractionSource11;
                    Function2 function20 = function1114;
                    final Function2 function21 = function1115;
                    composer3.mo14936q(-1102017390);
                    ComposableLambda composableLambdaM16516e8 = function21 == null ? null : ComposableLambdaKt.m16516e(-1401341985, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$1$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12568b(Composer composer4, int i27) {
                            if ((i27 & 3) == 2 && composer4.mo14921b()) {
                                composer4.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(-1401341985, i27, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:551)");
                            }
                            Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, SearchBar_androidKt.f19841g, 0.0f, 2, null);
                            Function2 function22 = function21;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer4, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                            ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion9.m19969a();
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer4.mo14928i();
                            if (composer4.getInserting()) {
                                composer4.mo14915R(function0M19969a);
                            } else {
                                composer4.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer4);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion9.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion9.m19973e());
                            Function2 function2M19970b = companion9.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion9.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function22.invoke(composer4, 0);
                            composer4.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12568b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54);
                    composer3.mo14933n();
                    final Function2 function22 = function1116;
                    composer3.mo14936q(-1102010155);
                    ComposableLambda composableLambdaM16516e9 = function22 == null ? null : ComposableLambdaKt.m16516e(907752083, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$4$2$1
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m12569b(Composer composer4, int i27) {
                            if ((i27 & 3) == 2 && composer4.mo14921b()) {
                                composer4.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(907752083, i27, -1, "androidx.compose.material3.SearchBarDefaults.InputField.<anonymous>.<anonymous>.<anonymous> (SearchBar.android.kt:555)");
                            }
                            Modifier modifierM5352c = OffsetKt.m5352c(Modifier.INSTANCE, C1840Dp.m23553h(-SearchBar_androidKt.f19841g), 0.0f, 2, null);
                            Function2 function23 = function22;
                            MeasurePolicy measurePolicyM5080h = BoxKt.m5080h(Alignment.INSTANCE.m16923o(), false);
                            int iM14891a = ComposablesKt.m14891a(composer4, 0);
                            CompositionLocalMap compositionLocalMapMo14923d = composer4.mo14923d();
                            Modifier modifierM16934e = ComposedModifierKt.m16934e(composer4, modifierM5352c);
                            ComposeUiNode.Companion companion9 = ComposeUiNode.INSTANCE;
                            Function0 function0M19969a = companion9.m19969a();
                            if (!(composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.m14893c();
                            }
                            composer4.mo14928i();
                            if (composer4.getInserting()) {
                                composer4.mo14915R(function0M19969a);
                            } else {
                                composer4.mo14924e();
                            }
                            Composer composerM15873a = Updater.m15873a(composer4);
                            Updater.m15877e(composerM15873a, measurePolicyM5080h, companion9.m19971c());
                            Updater.m15877e(composerM15873a, compositionLocalMapMo14923d, companion9.m19973e());
                            Function2 function2M19970b = companion9.m19970b();
                            if (composerM15873a.getInserting() || !Intrinsics.m151739e(composerM15873a.mo14909L(), Integer.valueOf(iM14891a))) {
                                composerM15873a.mo14902E(Integer.valueOf(iM14891a));
                                composerM15873a.mo14922c(Integer.valueOf(iM14891a), function2M19970b);
                            }
                            Updater.m15877e(composerM15873a, modifierM16934e, companion9.m19972d());
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.f7298a;
                            function23.invoke(composer4, 0);
                            composer4.mo14926g();
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m12569b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54);
                    composer3.mo14933n();
                    textFieldDefaults.m13124c(str2, function1117, z117, true, visualTransformationM23168c, mutableInteractionSource12, false, null, function20, composableLambdaM16516e8, composableLambdaM16516e9, null, null, null, SearchBarDefaults.f19794a.m12559f(composer3, 6), textFieldColors16, TextFieldDefaults.m13120i(textFieldDefaults, 0.0f, 0.0f, 0.0f, 0.0f, 15, null), ComposableSingletons$SearchBar_androidKt.f17063a.m11332a(), composer3, ((i26 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 27648, 113246208, 14528);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    m12567b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            }, composerMo14944y, 54);
            int i115 = 102236160 | i10 | (i12 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
            int i26 = i12 >> 9;
            TextFieldColors textFieldColors17 = textFieldColors2;
            BasicTextFieldKt.m6918e(str, function1, modifierM21748d7, z116, false, textStyleM22418J7, keyboardOptions7, keyboardActions7, true, 0, 0, null, null, mutableInteractionSource3, solidColor7, composableLambdaM16516e7, composerMo14944y, i115 | (i26 & 7168), 196608, 7696);
            if (z2) {
                z11 = false;
            } else {
                z11 = false;
            }
            Boolean boolValueOf7 = Boolean.valueOf(z2);
            composer2 = composerMo14944y;
            zMo14938s = composer2.mo14938s(z11) | composer2.mo14911N(focusManager);
            objMo14909L5 = composer2.mo14909L();
            if (zMo14938s) {
                objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                composer2.mo14902E(objMo14909L5);
            } else {
                objMo14909L5 = new SearchBarDefaults$InputField$5$1(z11, focusManager, null);
                composer2.mo14902E(objMo14909L5);
            }
            EffectsKt.m15220e(boolValueOf7, (Function2) objMo14909L5, composer2, i26 & 14);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            modifier4 = modifier3;
            function13 = function10;
            function14 = function11;
            function15 = function12;
            mutableInteractionSource4 = mutableInteractionSource2;
            z12 = z116;
            textFieldColors3 = textFieldColors17;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBarDefaults$InputField$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m12570b(Composer composer3, int i27) {
                    this.f19819g.m12554a(str, function1, function2, z2, function3, modifier4, z12, function13, function14, function15, textFieldColors3, mutableInteractionSource4, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m12570b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final SearchBarColors m12555b(long j3, long j4, Composer composer, int i3, int i4) {
        long jM11251g = (i4 & 1) != 0 ? ColorSchemeKt.m11251g(SearchBarTokens.f24048a.m14576a(), composer, 6) : j3;
        long jM11251g2 = (i4 & 2) != 0 ? ColorSchemeKt.m11251g(SearchViewTokens.f24064a.m14583a(), composer, 6) : j4;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1507037523, i3, -1, "androidx.compose.material3.SearchBarDefaults.colors (SearchBar.android.kt:378)");
        }
        SearchBarColors searchBarColors = new SearchBarColors(jM11251g, jM11251g2, m12563j(0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 0, (i3 << 6) & 57344, 16383), null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return searchBarColors;
    }

    /* JADX INFO: renamed from: c */
    public final Shape m12556c(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1006952150, i3, -1, "androidx.compose.material3.SearchBarDefaults.<get-dockedShape> (SearchBar.android.kt:357)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(SearchViewTokens.f24064a.m14584b(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: d */
    public final Shape m12557d(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1665502056, i3, -1, "androidx.compose.material3.SearchBarDefaults.<get-fullScreenShape> (SearchBar.android.kt:353)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(SearchViewTokens.f24064a.m14585c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: e */
    public final float m12558e() {
        return InputFieldHeight;
    }

    /* JADX INFO: renamed from: f */
    public final Shape m12559f(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-971556142, i3, -1, "androidx.compose.material3.SearchBarDefaults.<get-inputFieldShape> (SearchBar.android.kt:349)");
        }
        Shape shapeM12687e = ShapesKt.m12687e(SearchBarTokens.f24048a.m14578c(), composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return shapeM12687e;
    }

    /* JADX INFO: renamed from: g */
    public final float m12560g() {
        return ShadowElevation;
    }

    /* JADX INFO: renamed from: h */
    public final float m12561h() {
        return TonalElevation;
    }

    /* JADX INFO: renamed from: i */
    public final WindowInsets m12562i(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(2112270157, i3, -1, "androidx.compose.material3.SearchBarDefaults.<get-windowInsets> (SearchBar.android.kt:361)");
        }
        WindowInsets windowInsetsM5659c = WindowInsets_androidKt.m5659c(WindowInsets.INSTANCE, composer, 6);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return windowInsetsM5659c;
    }

    /* JADX INFO: renamed from: j */
    public final TextFieldColors m12563j(long j3, long j4, long j5, long j6, SelectionColors selectionColors, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, Composer composer, int i3, int i4, int i5) {
        long jM17826l;
        long jM17826l2;
        long jM17826l3;
        long jM17826l4;
        long jM11251g = (i5 & 1) != 0 ? ColorSchemeKt.m11251g(SearchBarTokens.f24048a.m14579d(), composer, 6) : j3;
        long jM11251g2 = (i5 & 2) != 0 ? ColorSchemeKt.m11251g(SearchBarTokens.f24048a.m14579d(), composer, 6) : j4;
        if ((i5 & 4) != 0) {
            FilledTextFieldTokens filledTextFieldTokens = FilledTextFieldTokens.f23279a;
            jM17826l = Color.m17826l(ColorSchemeKt.m11251g(filledTextFieldTokens.m14235g(), composer, 6), filledTextFieldTokens.m14236h(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l = j5;
        }
        long jM11251g3 = (i5 & 8) != 0 ? ColorSchemeKt.m11251g(FilledTextFieldTokens.f23279a.m14230b(), composer, 6) : j6;
        SelectionColors selectionColors2 = (i5 & 16) != 0 ? (SelectionColors) composer.mo14900C(TextSelectionColorsKt.m9024b()) : selectionColors;
        long jM11251g4 = (i5 & 32) != 0 ? ColorSchemeKt.m11251g(SearchBarTokens.f24048a.m14580e(), composer, 6) : j7;
        long jM11251g5 = (i5 & 64) != 0 ? ColorSchemeKt.m11251g(SearchBarTokens.f24048a.m14580e(), composer, 6) : j8;
        if ((i5 & 128) != 0) {
            FilledTextFieldTokens filledTextFieldTokens2 = FilledTextFieldTokens.f23279a;
            jM17826l2 = Color.m17826l(ColorSchemeKt.m11251g(filledTextFieldTokens2.m14239k(), composer, 6), filledTextFieldTokens2.m14240l(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l2 = j9;
        }
        long jM11251g6 = (i5 & 256) != 0 ? ColorSchemeKt.m11251g(SearchBarTokens.f24048a.m14582g(), composer, 6) : j10;
        long jM11251g7 = (i5 & 512) != 0 ? ColorSchemeKt.m11251g(SearchBarTokens.f24048a.m14582g(), composer, 6) : j11;
        if ((i5 & 1024) != 0) {
            FilledTextFieldTokens filledTextFieldTokens3 = FilledTextFieldTokens.f23279a;
            jM17826l3 = Color.m17826l(ColorSchemeKt.m11251g(filledTextFieldTokens3.m14243o(), composer, 6), filledTextFieldTokens3.m14244p(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l3 = j12;
        }
        long jM11251g8 = (i5 & C13781a.f101803n) != 0 ? ColorSchemeKt.m11251g(SearchBarTokens.f24048a.m14581f(), composer, 6) : j13;
        long jM11251g9 = (i5 & 4096) != 0 ? ColorSchemeKt.m11251g(SearchBarTokens.f24048a.m14581f(), composer, 6) : j14;
        if ((i5 & Segment.SIZE) != 0) {
            FilledTextFieldTokens filledTextFieldTokens4 = FilledTextFieldTokens.f23279a;
            jM17826l4 = Color.m17826l(ColorSchemeKt.m11251g(filledTextFieldTokens4.m14235g(), composer, 6), filledTextFieldTokens4.m14236h(), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l4 = j15;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-602148837, i3, i4, "androidx.compose.material3.SearchBarDefaults.inputFieldColors (SearchBar.android.kt:437)");
        }
        int i6 = i4 << 18;
        TextFieldColors textFieldColorsM13126e = TextFieldDefaults.f21155a.m13126e(jM11251g, jM11251g2, jM17826l, 0L, 0L, 0L, 0L, 0L, jM11251g3, 0L, selectionColors2, 0L, 0L, 0L, 0L, jM11251g4, jM11251g5, jM17826l2, 0L, jM11251g6, jM11251g7, jM17826l3, 0L, 0L, 0L, 0L, 0L, jM11251g8, jM11251g9, jM17826l4, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, (i3 & 1022) | ((i3 << 15) & 234881024), ((i3 >> 12) & 14) | (458752 & i3) | (3670016 & i3) | (i3 & 29360128) | ((i3 << 3) & 1879048192), ((i3 >> 27) & 14) | ((i4 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | (i6 & 29360128) | (i6 & 234881024) | (i6 & 1879048192), 0, 3072, 1204058872, 4095);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return textFieldColorsM13126e;
    }
}
