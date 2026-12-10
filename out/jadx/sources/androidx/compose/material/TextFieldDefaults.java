package androidx.compose.material;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.p005ui.ComposedModifierKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.text.input.VisualTransformation;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.google.android.gms.drive.DriveFile;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010JP\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ:\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001eJ:\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\fH\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010\u001eJä\u0001\u00107\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020!2\b\b\u0002\u0010%\u001a\u00020!2\b\b\u0002\u0010&\u001a\u00020!2\b\b\u0002\u0010'\u001a\u00020!2\b\b\u0002\u0010(\u001a\u00020!2\b\b\u0002\u0010)\u001a\u00020!2\b\b\u0002\u0010*\u001a\u00020!2\b\b\u0002\u0010+\u001a\u00020!2\b\b\u0002\u0010,\u001a\u00020!2\b\b\u0002\u0010-\u001a\u00020!2\b\b\u0002\u0010.\u001a\u00020!2\b\b\u0002\u0010/\u001a\u00020!2\b\b\u0002\u00100\u001a\u00020!2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u00102\u001a\u00020!2\b\b\u0002\u00103\u001a\u00020!2\b\b\u0002\u00104\u001a\u00020!2\b\b\u0002\u00105\u001a\u00020!2\b\b\u0002\u00106\u001a\u00020!H\u0007ø\u0001\u0000¢\u0006\u0004\b7\u00108Jä\u0001\u0010=\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020!2\b\b\u0002\u0010$\u001a\u00020!2\b\b\u0002\u0010%\u001a\u00020!2\b\b\u0002\u0010&\u001a\u00020!2\b\b\u0002\u00109\u001a\u00020!2\b\b\u0002\u0010:\u001a\u00020!2\b\b\u0002\u0010;\u001a\u00020!2\b\b\u0002\u0010<\u001a\u00020!2\b\b\u0002\u0010+\u001a\u00020!2\b\b\u0002\u0010,\u001a\u00020!2\b\b\u0002\u0010-\u001a\u00020!2\b\b\u0002\u0010.\u001a\u00020!2\b\b\u0002\u0010/\u001a\u00020!2\b\b\u0002\u00100\u001a\u00020!2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u00102\u001a\u00020!2\b\b\u0002\u00103\u001a\u00020!2\b\b\u0002\u00104\u001a\u00020!2\b\b\u0002\u00105\u001a\u00020!2\b\b\u0002\u00106\u001a\u00020!H\u0007ø\u0001\u0000¢\u0006\u0004\b=\u00108JÎ\u0001\u0010K\u001a\u00020\u00152\u0006\u0010?\u001a\u00020>2\u0011\u0010B\u001a\r\u0012\u0004\u0012\u00020\u00150@¢\u0006\u0002\bA2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u00052\u0006\u0010E\u001a\u00020D2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0015\b\u0002\u0010F\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\u0015\b\u0002\u0010G\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\u0015\b\u0002\u0010H\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\u0015\b\u0002\u0010I\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010J\u001a\u00020\u001cH\u0007¢\u0006\u0004\bK\u0010LJã\u0001\u0010N\u001a\u00020\u00152\u0006\u0010?\u001a\u00020>2\u0011\u0010B\u001a\r\u0012\u0004\u0012\u00020\u00150@¢\u0006\u0002\bA2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u00052\u0006\u0010E\u001a\u00020D2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0015\b\u0002\u0010F\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\u0015\b\u0002\u0010G\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\u0015\b\u0002\u0010H\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\u0015\b\u0002\u0010I\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010J\u001a\u00020\u001c2\u0013\b\u0002\u0010M\u001a\r\u0012\u0004\u0012\u00020\u00150@¢\u0006\u0002\bAH\u0007¢\u0006\u0004\bN\u0010OJÄ\u0001\u0010P\u001a\u00020\u00152\u0006\u0010?\u001a\u00020>2\u0011\u0010B\u001a\r\u0012\u0004\u0012\u00020\u00150@¢\u0006\u0002\bA2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u00052\u0006\u0010E\u001a\u00020D2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0015\b\u0002\u0010F\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\u0015\b\u0002\u0010G\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\u0015\b\u0002\u0010H\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\u0015\b\u0002\u0010I\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010J\u001a\u00020\u001cH\u0007¢\u0006\u0004\bP\u0010QJÙ\u0001\u0010R\u001a\u00020\u00152\u0006\u0010?\u001a\u00020>2\u0011\u0010B\u001a\r\u0012\u0004\u0012\u00020\u00150@¢\u0006\u0002\bA2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u00052\u0006\u0010E\u001a\u00020D2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u0015\b\u0002\u0010F\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\u0015\b\u0002\u0010G\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\u0015\b\u0002\u0010H\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\u0015\b\u0002\u0010I\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010@¢\u0006\u0002\bA2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010J\u001a\u00020\u001c2\u0013\b\u0002\u0010M\u001a\r\u0012\u0004\u0012\u00020\u00150@¢\u0006\u0002\bAH\u0007¢\u0006\u0004\bR\u0010SR\u001d\u0010W\u001a\u00020\f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bR\u0010T\u001a\u0004\bU\u0010VR\u001d\u0010Y\u001a\u00020\f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bN\u0010T\u001a\u0004\bX\u0010VR\u001d\u0010[\u001a\u00020\f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bP\u0010T\u001a\u0004\bZ\u0010VR\u001d\u0010]\u001a\u00020\f8\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bK\u0010T\u001a\u0004\b\\\u0010VR\u0011\u0010`\u001a\u00020\u00118G¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0011\u0010b\u001a\u00020\u00118G¢\u0006\u0006\u001a\u0004\ba\u0010_\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006c"}, m150671d2 = {"Landroidx/compose/material/TextFieldDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/Modifier;", "", "enabled", "isError", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "Landroidx/compose/material/TextFieldColors;", "colors", "Landroidx/compose/ui/unit/Dp;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "j", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material/TextFieldColors;FF)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/Shape;", "shape", "focusedBorderThickness", "unfocusedBorderThickness", "", "a", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "start", TtmlNode.END, "top", "bottom", "Landroidx/compose/foundation/layout/PaddingValues;", TtmlNode.TAG_P, "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", "r", "m", "Landroidx/compose/ui/graphics/Color;", "textColor", "disabledTextColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "o", "(JJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIII)Landroidx/compose/material/TextFieldColors;", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "l", "", "value", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "innerTextField", "singleLine", "Landroidx/compose/ui/text/input/VisualTransformation;", "visualTransformation", "label", "placeholder", "leadingIcon", "trailingIcon", "contentPadding", "e", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;III)V", "border", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;III)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "F", "f", "()F", "MinHeight", "g", "MinWidth", "getUnfocusedBorderThickness-D9Ej5fM", "UnfocusedBorderThickness", "getFocusedBorderThickness-D9Ej5fM", "FocusedBorderThickness", "i", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "TextFieldShape", "h", "OutlinedTextFieldShape", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextFieldDefaults {

    /* JADX INFO: renamed from: a */
    public static final TextFieldDefaults f14932a = new TextFieldDefaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final float MinHeight = C1840Dp.m23553h(56);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final float MinWidth = C1840Dp.m23553h(280);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final float UnfocusedBorderThickness = C1840Dp.m23553h(1);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final float FocusedBorderThickness = C1840Dp.m23553h(2);

    private TextFieldDefaults() {
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ PaddingValues m10364n(TextFieldDefaults textFieldDefaults, float f3, float f4, float f5, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = TextFieldImplKt.m10400g();
        }
        if ((i3 & 2) != 0) {
            f4 = TextFieldImplKt.m10400g();
        }
        if ((i3 & 4) != 0) {
            f5 = TextFieldImplKt.m10400g();
        }
        if ((i3 & 8) != 0) {
            f6 = TextFieldImplKt.m10400g();
        }
        return textFieldDefaults.m10378m(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ PaddingValues m10365q(TextFieldDefaults textFieldDefaults, float f3, float f4, float f5, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = TextFieldImplKt.m10400g();
        }
        if ((i3 & 2) != 0) {
            f4 = TextFieldImplKt.m10400g();
        }
        if ((i3 & 4) != 0) {
            f5 = TextFieldKt.m10430n();
        }
        if ((i3 & 8) != 0) {
            f6 = TextFieldKt.m10431o();
        }
        return textFieldDefaults.m10380p(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ PaddingValues m10366s(TextFieldDefaults textFieldDefaults, float f3, float f4, float f5, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = TextFieldImplKt.m10400g();
        }
        if ((i3 & 2) != 0) {
            f4 = TextFieldImplKt.m10400g();
        }
        if ((i3 & 4) != 0) {
            f5 = TextFieldImplKt.m10400g();
        }
        if ((i3 & 8) != 0) {
            f6 = TextFieldImplKt.m10400g();
        }
        return textFieldDefaults.m10381r(f3, f4, f5, f6);
    }

    /* JADX INFO: renamed from: a */
    public final void m10367a(final boolean z2, final boolean z3, final InteractionSource interactionSource, final TextFieldColors textFieldColors, Shape shape, float f3, float f4, Composer composer, final int i3, final int i4) {
        int i5;
        Shape shapeM10374h;
        float f5;
        float f6;
        final Shape shape2;
        final float f7;
        final float f8;
        int i6;
        Composer composerMo14944y = composer.mo14944y(943754022);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (composerMo14944y.mo14938s(z2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= composerMo14944y.mo14938s(z3) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= composerMo14944y.mo14935p(interactionSource) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= composerMo14944y.mo14935p(textFieldColors) ? C13781a.f101803n : 1024;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                shapeM10374h = shape;
                if (composerMo14944y.mo14935p(shapeM10374h)) {
                    i6 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i5 |= i6;
            } else {
                shapeM10374h = shape;
            }
            i6 = Segment.SIZE;
            i5 |= i6;
        } else {
            shapeM10374h = shape;
        }
        if ((196608 & i3) == 0) {
            if ((i4 & 32) == 0) {
                f5 = f3;
                int i7 = composerMo14944y.mo14939t(f5) ? 131072 : 65536;
                i5 |= i7;
            } else {
                f5 = f3;
            }
            i5 |= i7;
        } else {
            f5 = f3;
        }
        if ((1572864 & i3) == 0) {
            if ((i4 & 64) == 0) {
                f6 = f4;
                int i8 = composerMo14944y.mo14939t(f6) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
                i5 |= i8;
            } else {
                f6 = f4;
            }
            i5 |= i8;
        } else {
            f6 = f4;
        }
        if ((i4 & 128) != 0) {
            i5 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            i5 |= composerMo14944y.mo14935p(this) ? 8388608 : 4194304;
        }
        if ((4793491 & i5) == 4793490 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
            shape2 = shapeM10374h;
            f7 = f5;
            f8 = f6;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) == 0 || composerMo14944y.mo14931l()) {
                if ((i4 & 16) != 0) {
                    shapeM10374h = m10374h(composerMo14944y, (i5 >> 21) & 14);
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    f5 = FocusedBorderThickness;
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    f6 = UnfocusedBorderThickness;
                    i5 &= -3670017;
                }
            } else {
                composerMo14944y.mo14930k();
                if ((i4 & 16) != 0) {
                    i5 &= -57345;
                }
                if ((i4 & 32) != 0) {
                    i5 &= -458753;
                }
                if ((i4 & 64) != 0) {
                    i5 &= -3670017;
                }
            }
            Shape shape3 = shapeM10374h;
            float f9 = f5;
            float f10 = f6;
            composerMo14944y.mo14903F();
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(943754022, i5, -1, "androidx.compose.material.TextFieldDefaults.BorderBox (TextFieldDefaults.kt:335)");
            }
            int i9 = i5 & 8190;
            int i10 = i5 >> 3;
            BoxKt.m5073a(BorderKt.m3907e(Modifier.INSTANCE, (BorderStroke) TextFieldDefaultsKt.m10392b(z2, z3, interactionSource, textFieldColors, f9, f10, composerMo14944y, i9 | (57344 & i10) | (i10 & 458752)).getValue(), shape3), composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            shape2 = shape3;
            f7 = f9;
            f8 = f10;
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$BorderBox$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10382b(Composer composer2, int i11) {
                    this.f14937g.m10367a(z2, z3, interactionSource, textFieldColors, shape2, f7, f8, composer2, RecomposeScopeImplKt.m15433a(i3 | 1), i4);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10382b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0131  */
    /* JADX WARN: Code duplicated, block: B:103:0x0134  */
    /* JADX WARN: Code duplicated, block: B:107:0x013c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0141  */
    /* JADX WARN: Code duplicated, block: B:110:0x0147  */
    /* JADX WARN: Code duplicated, block: B:112:0x014d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0150  */
    /* JADX WARN: Code duplicated, block: B:115:0x0155  */
    /* JADX WARN: Code duplicated, block: B:118:0x015b  */
    /* JADX WARN: Code duplicated, block: B:120:0x015f  */
    /* JADX WARN: Code duplicated, block: B:123:0x016a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x0171  */
    /* JADX WARN: Code duplicated, block: B:129:0x0177  */
    /* JADX WARN: Code duplicated, block: B:131:0x017b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0186 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x018d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0194  */
    /* JADX WARN: Code duplicated, block: B:142:0x0199  */
    /* JADX WARN: Code duplicated, block: B:144:0x019d  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:152:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:154:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:156:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:160:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:166:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:168:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:178:0x0222 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0224  */
    /* JADX WARN: Code duplicated, block: B:180:0x0226  */
    /* JADX WARN: Code duplicated, block: B:183:0x022b  */
    /* JADX WARN: Code duplicated, block: B:184:0x022e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0232  */
    /* JADX WARN: Code duplicated, block: B:187:0x0235  */
    /* JADX WARN: Code duplicated, block: B:189:0x0239  */
    /* JADX WARN: Code duplicated, block: B:190:0x023c  */
    /* JADX WARN: Code duplicated, block: B:192:0x0240  */
    /* JADX WARN: Code duplicated, block: B:193:0x0243  */
    /* JADX WARN: Code duplicated, block: B:196:0x0249  */
    /* JADX WARN: Code duplicated, block: B:197:0x0297  */
    /* JADX WARN: Code duplicated, block: B:200:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:201:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:203:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:205:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:208:0x0302  */
    /* JADX WARN: Code duplicated, block: B:209:0x030d  */
    /* JADX WARN: Code duplicated, block: B:212:0x035f  */
    /* JADX WARN: Code duplicated, block: B:216:0x0378  */
    /* JADX WARN: Code duplicated, block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0093  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:58:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00da  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:87:0x0102  */
    /* JADX WARN: Code duplicated, block: B:88:0x0107  */
    /* JADX WARN: Code duplicated, block: B:90:0x010d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0113  */
    /* JADX WARN: Code duplicated, block: B:93:0x0116  */
    /* JADX WARN: Code duplicated, block: B:97:0x0120  */
    /* JADX WARN: Code duplicated, block: B:98:0x0125  */
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m10368b(final String str, final Function2 function2, final boolean z2, final boolean z3, final VisualTransformation visualTransformation, final InteractionSource interactionSource, boolean z4, Function2 function3, Function2 function4, Function2 function5, Function2 function6, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2 function7, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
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
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z5;
        Function2 function8;
        Function2 function9;
        Function2 function10;
        Function2 function11;
        int i25;
        Composer composer2;
        final TextFieldColors textFieldColorsM10377l;
        PaddingValues paddingValuesM10364n;
        Composer composer3;
        final boolean z6;
        Function2 function2M16516e;
        boolean z7;
        int i26;
        Composer composer4;
        final boolean z8;
        final TextFieldColors textFieldColors2;
        final PaddingValues paddingValues2;
        final Function2 function12;
        final Function2 function13;
        final Function2 function14;
        final Function2 function15;
        final Function2 function16;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1280721485);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        int i27 = 128;
        if ((i5 & 4) != 0) {
            i6 |= 384;
        } else if ((i3 & 384) == 0) {
            i6 |= composerMo14944y.mo14938s(z2) ? 256 : 128;
        }
        if ((i5 & 8) == 0) {
            if ((i3 & 3072) == 0) {
                i6 |= composerMo14944y.mo14938s(z3) ? C13781a.f101803n : 1024;
            }
            i7 = i5 & 16;
            i8 = Segment.SIZE;
            if (i7 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(visualTransformation)) {
                        i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i9 = Segment.SIZE;
                    }
                    i6 |= i9;
                }
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i6 |= i10;
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i12 = 524288;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 128;
                if (i13 != 0) {
                    i6 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function3)) {
                        i14 = 8388608;
                    } else {
                        i14 = 4194304;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 256;
                if (i15 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i6 |= i16;
                }
                i17 = i5 & 512;
                if (i17 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i18 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i18 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 1024;
                if (i19 != 0) {
                    i20 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i20 = i4 | i21;
                } else {
                    i20 = i4;
                }
                if ((i4 & 48) != 0) {
                    i20 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 16 : 32;
                }
                if ((i4 & 384) != 0) {
                    if ((i5 & 4096) == 0 && composerMo14944y.mo14935p(paddingValues)) {
                        i27 = 256;
                    }
                    i20 |= i27;
                }
                i22 = i20;
                i23 = i5 & Segment.SIZE;
                if (i23 != 0) {
                    if ((i4 & 3072) == 0) {
                        i22 |= composerMo14944y.mo14911N(function7) ? C13781a.f101803n : 1024;
                    }
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        i22 |= 24576;
                    } else if ((i4 & 24576) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                        }
                        i22 |= i8;
                    }
                    i24 = i22;
                    if ((306783379 & i6) != 306783378 && (i24 & 9363) == 9362 && composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14930k();
                        z8 = z4;
                        function13 = function3;
                        function15 = function5;
                        function16 = function6;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function12 = function7;
                        composer4 = composerMo14944y;
                        function14 = function4;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i11 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i13 != 0) {
                                function8 = null;
                            } else {
                                function8 = function3;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function4;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function5;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                i25 = i6;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i24 &= -113;
                            } else {
                                i25 = i6;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & 4096) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 &= -897;
                            } else {
                                paddingValuesM10364n = paddingValues;
                            }
                            if (i23 != 0) {
                                z6 = z5;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10385b(Composer composer5, int i28) {
                                        if ((i28 & 3) == 2 && composer5.mo14921b()) {
                                            composer5.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(1261916269, i28, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10385b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                z6 = z5;
                                function2M16516e = function7;
                            }
                            z7 = z6;
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i5 & C13781a.f101803n) != 0) {
                                i24 &= -113;
                            }
                            if ((i5 & 4096) != 0) {
                                i24 &= -897;
                            }
                            z7 = z4;
                            function8 = function3;
                            function9 = function4;
                            function10 = function5;
                            function11 = function6;
                            textFieldColorsM10377l = textFieldColors;
                            paddingValuesM10364n = paddingValues;
                            function2M16516e = function7;
                            i25 = i6;
                            composer3 = composerMo14944y;
                        }
                        composer3.mo14903F();
                        if (ComposerKt.m15069J()) {
                            i26 = i25;
                            ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                        } else {
                            i26 = i25;
                        }
                        int i28 = i24 << 3;
                        composer4 = composer3;
                        m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i28 & 896) | (i28 & 7168) | (57344 & i28) | (i28 & 458752), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        z8 = z7;
                        textFieldColors2 = textFieldColorsM10377l;
                        paddingValues2 = paddingValuesM10364n;
                        function12 = function2M16516e;
                        function13 = function8;
                        function14 = function9;
                        function15 = function10;
                        function16 = function11;
                    }
                    scopeUpdateScopeMo14898A = composer4.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10386b(Composer composer5, int i29) {
                                this.f14975g.m10368b(str, function2, z2, z3, visualTransformation, interactionSource, z8, function13, function14, function15, function16, textFieldColors2, paddingValues2, function12, composer5, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10386b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i22 |= 3072;
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    i22 |= 24576;
                } else if ((i4 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i22 |= i8;
                }
                i24 = i22;
                if ((306783379 & i6) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i13 != 0) {
                            function8 = null;
                        } else {
                            function8 = function3;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 &= -113;
                        } else {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 &= -897;
                        } else {
                            paddingValuesM10364n = paddingValues;
                        }
                        if (i23 != 0) {
                            z6 = z5;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10385b(Composer composer5, int i29) {
                                    if ((i29 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1261916269, i29, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10385b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            z6 = z5;
                            function2M16516e = function7;
                        }
                        z7 = z6;
                    } else {
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i13 != 0) {
                            function8 = null;
                        } else {
                            function8 = function3;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 &= -113;
                        } else {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 &= -897;
                        } else {
                            paddingValuesM10364n = paddingValues;
                        }
                        if (i23 != 0) {
                            z6 = z5;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10385b(Composer composer5, int i29) {
                                    if ((i29 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1261916269, i29, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10385b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            z6 = z5;
                            function2M16516e = function7;
                        }
                        z7 = z6;
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i26 = i25;
                        ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                    } else {
                        i26 = i25;
                    }
                    int i29 = i24 << 3;
                    composer4 = composer3;
                    m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i29 & 896) | (i29 & 7168) | (57344 & i29) | (i29 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z8 = z7;
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function12 = function2M16516e;
                    function13 = function8;
                    function14 = function9;
                    function15 = function10;
                    function16 = function11;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i13 != 0) {
                            function8 = null;
                        } else {
                            function8 = function3;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 &= -113;
                        } else {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 &= -897;
                        } else {
                            paddingValuesM10364n = paddingValues;
                        }
                        if (i23 != 0) {
                            z6 = z5;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10385b(Composer composer5, int i210) {
                                    if ((i210 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1261916269, i210, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10385b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            z6 = z5;
                            function2M16516e = function7;
                        }
                        z7 = z6;
                    } else {
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i13 != 0) {
                            function8 = null;
                        } else {
                            function8 = function3;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 &= -113;
                        } else {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 &= -897;
                        } else {
                            paddingValuesM10364n = paddingValues;
                        }
                        if (i23 != 0) {
                            z6 = z5;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10385b(Composer composer5, int i210) {
                                    if ((i210 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1261916269, i210, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10385b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            z6 = z5;
                            function2M16516e = function7;
                        }
                        z7 = z6;
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i26 = i25;
                        ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                    } else {
                        i26 = i25;
                    }
                    int i210 = i24 << 3;
                    composer4 = composer3;
                    m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i210 & 896) | (i210 & 7168) | (57344 & i210) | (i210 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z8 = z7;
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function12 = function2M16516e;
                    function13 = function8;
                    function14 = function9;
                    function15 = function10;
                    function16 = function11;
                }
                scopeUpdateScopeMo14898A = composer4.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10386b(Composer composer5, int i211) {
                            this.f14975g.m10368b(str, function2, z2, z3, visualTransformation, interactionSource, z8, function13, function14, function15, function16, textFieldColors2, paddingValues2, function12, composer5, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10386b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i6 |= i10;
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i6 |= i12;
            }
            i13 = i5 & 128;
            if (i13 != 0) {
                i6 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i6 |= i14;
            }
            i15 = i5 & 256;
            if (i15 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i6 |= i16;
            }
            i17 = i5 & 512;
            if (i17 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i18 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i18 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i18;
            }
            i19 = i5 & 1024;
            if (i19 != 0) {
                i20 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i4 | i21;
            } else {
                i20 = i4;
            }
            if ((i4 & 48) != 0) {
                i20 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 16 : 32;
            }
            if ((i4 & 384) != 0) {
                if ((i5 & 4096) == 0) {
                    i27 = 256;
                }
                i20 |= i27;
            }
            i22 = i20;
            i23 = i5 & Segment.SIZE;
            if (i23 != 0) {
                if ((i4 & 3072) == 0) {
                    i22 |= composerMo14944y.mo14911N(function7) ? C13781a.f101803n : 1024;
                }
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    i22 |= 24576;
                } else if ((i4 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i22 |= i8;
                }
                i24 = i22;
                if ((306783379 & i6) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i13 != 0) {
                            function8 = null;
                        } else {
                            function8 = function3;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 &= -113;
                        } else {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 &= -897;
                        } else {
                            paddingValuesM10364n = paddingValues;
                        }
                        if (i23 != 0) {
                            z6 = z5;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10385b(Composer composer5, int i211) {
                                    if ((i211 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1261916269, i211, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10385b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            z6 = z5;
                            function2M16516e = function7;
                        }
                        z7 = z6;
                    } else {
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i13 != 0) {
                            function8 = null;
                        } else {
                            function8 = function3;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 &= -113;
                        } else {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 &= -897;
                        } else {
                            paddingValuesM10364n = paddingValues;
                        }
                        if (i23 != 0) {
                            z6 = z5;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10385b(Composer composer5, int i211) {
                                    if ((i211 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1261916269, i211, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10385b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            z6 = z5;
                            function2M16516e = function7;
                        }
                        z7 = z6;
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i26 = i25;
                        ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                    } else {
                        i26 = i25;
                    }
                    int i211 = i24 << 3;
                    composer4 = composer3;
                    m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i211 & 896) | (i211 & 7168) | (57344 & i211) | (i211 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z8 = z7;
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function12 = function2M16516e;
                    function13 = function8;
                    function14 = function9;
                    function15 = function10;
                    function16 = function11;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i13 != 0) {
                            function8 = null;
                        } else {
                            function8 = function3;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 &= -113;
                        } else {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 &= -897;
                        } else {
                            paddingValuesM10364n = paddingValues;
                        }
                        if (i23 != 0) {
                            z6 = z5;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10385b(Composer composer5, int i212) {
                                    if ((i212 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1261916269, i212, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10385b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            z6 = z5;
                            function2M16516e = function7;
                        }
                        z7 = z6;
                    } else {
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i13 != 0) {
                            function8 = null;
                        } else {
                            function8 = function3;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 &= -113;
                        } else {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 &= -897;
                        } else {
                            paddingValuesM10364n = paddingValues;
                        }
                        if (i23 != 0) {
                            z6 = z5;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10385b(Composer composer5, int i212) {
                                    if ((i212 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1261916269, i212, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10385b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            z6 = z5;
                            function2M16516e = function7;
                        }
                        z7 = z6;
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i26 = i25;
                        ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                    } else {
                        i26 = i25;
                    }
                    int i212 = i24 << 3;
                    composer4 = composer3;
                    m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i212 & 896) | (i212 & 7168) | (57344 & i212) | (i212 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z8 = z7;
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function12 = function2M16516e;
                    function13 = function8;
                    function14 = function9;
                    function15 = function10;
                    function16 = function11;
                }
                scopeUpdateScopeMo14898A = composer4.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10386b(Composer composer5, int i213) {
                            this.f14975g.m10368b(str, function2, z2, z3, visualTransformation, interactionSource, z8, function13, function14, function15, function16, textFieldColors2, paddingValues2, function12, composer5, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10386b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i22 |= 3072;
            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                i22 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i22 |= i8;
            }
            i24 = i22;
            if ((306783379 & i6) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i13 != 0) {
                        function8 = null;
                    } else {
                        function8 = function3;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 &= -113;
                    } else {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 &= -897;
                    } else {
                        paddingValuesM10364n = paddingValues;
                    }
                    if (i23 != 0) {
                        z6 = z5;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10385b(Composer composer5, int i213) {
                                if ((i213 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1261916269, i213, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10385b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        z6 = z5;
                        function2M16516e = function7;
                    }
                    z7 = z6;
                } else {
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i13 != 0) {
                        function8 = null;
                    } else {
                        function8 = function3;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 &= -113;
                    } else {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 &= -897;
                    } else {
                        paddingValuesM10364n = paddingValues;
                    }
                    if (i23 != 0) {
                        z6 = z5;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10385b(Composer composer5, int i213) {
                                if ((i213 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1261916269, i213, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10385b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        z6 = z5;
                        function2M16516e = function7;
                    }
                    z7 = z6;
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i26 = i25;
                    ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                } else {
                    i26 = i25;
                }
                int i213 = i24 << 3;
                composer4 = composer3;
                m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i213 & 896) | (i213 & 7168) | (57344 & i213) | (i213 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z8 = z7;
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function12 = function2M16516e;
                function13 = function8;
                function14 = function9;
                function15 = function10;
                function16 = function11;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i13 != 0) {
                        function8 = null;
                    } else {
                        function8 = function3;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 &= -113;
                    } else {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 &= -897;
                    } else {
                        paddingValuesM10364n = paddingValues;
                    }
                    if (i23 != 0) {
                        z6 = z5;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10385b(Composer composer5, int i214) {
                                if ((i214 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1261916269, i214, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10385b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        z6 = z5;
                        function2M16516e = function7;
                    }
                    z7 = z6;
                } else {
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i13 != 0) {
                        function8 = null;
                    } else {
                        function8 = function3;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 &= -113;
                    } else {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 &= -897;
                    } else {
                        paddingValuesM10364n = paddingValues;
                    }
                    if (i23 != 0) {
                        z6 = z5;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10385b(Composer composer5, int i214) {
                                if ((i214 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1261916269, i214, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10385b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        z6 = z5;
                        function2M16516e = function7;
                    }
                    z7 = z6;
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i26 = i25;
                    ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                } else {
                    i26 = i25;
                }
                int i214 = i24 << 3;
                composer4 = composer3;
                m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i214 & 896) | (i214 & 7168) | (57344 & i214) | (i214 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z8 = z7;
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function12 = function2M16516e;
                function13 = function8;
                function14 = function9;
                function15 = function10;
                function16 = function11;
            }
            scopeUpdateScopeMo14898A = composer4.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10386b(Composer composer5, int i215) {
                        this.f14975g.m10368b(str, function2, z2, z3, visualTransformation, interactionSource, z8, function13, function14, function15, function16, textFieldColors2, paddingValues2, function12, composer5, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10386b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        i7 = i5 & 16;
        i8 = Segment.SIZE;
        if (i7 != 0) {
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(visualTransformation)) {
                    i9 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i9 = Segment.SIZE;
                }
                i6 |= i9;
            }
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i6 |= i10;
            }
            i11 = i5 & 64;
            if (i11 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i12 = 524288;
                }
                i6 |= i12;
            }
            i13 = i5 & 128;
            if (i13 != 0) {
                i6 |= 12582912;
            } else if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function3)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i6 |= i14;
            }
            i15 = i5 & 256;
            if (i15 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i6 |= i16;
            }
            i17 = i5 & 512;
            if (i17 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i18 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i18 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i18;
            }
            i19 = i5 & 1024;
            if (i19 != 0) {
                i20 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i21 = 4;
                } else {
                    i21 = 2;
                }
                i20 = i4 | i21;
            } else {
                i20 = i4;
            }
            if ((i4 & 48) != 0) {
                i20 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 16 : 32;
            }
            if ((i4 & 384) != 0) {
                if ((i5 & 4096) == 0) {
                    i27 = 256;
                }
                i20 |= i27;
            }
            i22 = i20;
            i23 = i5 & Segment.SIZE;
            if (i23 != 0) {
                if ((i4 & 3072) == 0) {
                    i22 |= composerMo14944y.mo14911N(function7) ? C13781a.f101803n : 1024;
                }
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    i22 |= 24576;
                } else if ((i4 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    }
                    i22 |= i8;
                }
                i24 = i22;
                if ((306783379 & i6) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i13 != 0) {
                            function8 = null;
                        } else {
                            function8 = function3;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 &= -113;
                        } else {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 &= -897;
                        } else {
                            paddingValuesM10364n = paddingValues;
                        }
                        if (i23 != 0) {
                            z6 = z5;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10385b(Composer composer5, int i215) {
                                    if ((i215 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1261916269, i215, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10385b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            z6 = z5;
                            function2M16516e = function7;
                        }
                        z7 = z6;
                    } else {
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i13 != 0) {
                            function8 = null;
                        } else {
                            function8 = function3;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 &= -113;
                        } else {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 &= -897;
                        } else {
                            paddingValuesM10364n = paddingValues;
                        }
                        if (i23 != 0) {
                            z6 = z5;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10385b(Composer composer5, int i215) {
                                    if ((i215 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1261916269, i215, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10385b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            z6 = z5;
                            function2M16516e = function7;
                        }
                        z7 = z6;
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i26 = i25;
                        ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                    } else {
                        i26 = i25;
                    }
                    int i215 = i24 << 3;
                    composer4 = composer3;
                    m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i215 & 896) | (i215 & 7168) | (57344 & i215) | (i215 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z8 = z7;
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function12 = function2M16516e;
                    function13 = function8;
                    function14 = function9;
                    function15 = function10;
                    function16 = function11;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i13 != 0) {
                            function8 = null;
                        } else {
                            function8 = function3;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 &= -113;
                        } else {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 &= -897;
                        } else {
                            paddingValuesM10364n = paddingValues;
                        }
                        if (i23 != 0) {
                            z6 = z5;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10385b(Composer composer5, int i216) {
                                    if ((i216 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1261916269, i216, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10385b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            z6 = z5;
                            function2M16516e = function7;
                        }
                        z7 = z6;
                    } else {
                        if (i11 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i13 != 0) {
                            function8 = null;
                        } else {
                            function8 = function3;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 &= -113;
                        } else {
                            i25 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 &= -897;
                        } else {
                            paddingValuesM10364n = paddingValues;
                        }
                        if (i23 != 0) {
                            z6 = z5;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10385b(Composer composer5, int i216) {
                                    if ((i216 & 3) == 2 && composer5.mo14921b()) {
                                        composer5.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(1261916269, i216, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10385b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            z6 = z5;
                            function2M16516e = function7;
                        }
                        z7 = z6;
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i26 = i25;
                        ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                    } else {
                        i26 = i25;
                    }
                    int i216 = i24 << 3;
                    composer4 = composer3;
                    m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i216 & 896) | (i216 & 7168) | (57344 & i216) | (i216 & 458752), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    z8 = z7;
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function12 = function2M16516e;
                    function13 = function8;
                    function14 = function9;
                    function15 = function10;
                    function16 = function11;
                }
                scopeUpdateScopeMo14898A = composer4.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10386b(Composer composer5, int i217) {
                            this.f14975g.m10368b(str, function2, z2, z3, visualTransformation, interactionSource, z8, function13, function14, function15, function16, textFieldColors2, paddingValues2, function12, composer5, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10386b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i22 |= 3072;
            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                i22 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i22 |= i8;
            }
            i24 = i22;
            if ((306783379 & i6) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i13 != 0) {
                        function8 = null;
                    } else {
                        function8 = function3;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 &= -113;
                    } else {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 &= -897;
                    } else {
                        paddingValuesM10364n = paddingValues;
                    }
                    if (i23 != 0) {
                        z6 = z5;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10385b(Composer composer5, int i217) {
                                if ((i217 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1261916269, i217, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10385b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        z6 = z5;
                        function2M16516e = function7;
                    }
                    z7 = z6;
                } else {
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i13 != 0) {
                        function8 = null;
                    } else {
                        function8 = function3;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 &= -113;
                    } else {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 &= -897;
                    } else {
                        paddingValuesM10364n = paddingValues;
                    }
                    if (i23 != 0) {
                        z6 = z5;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10385b(Composer composer5, int i217) {
                                if ((i217 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1261916269, i217, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10385b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        z6 = z5;
                        function2M16516e = function7;
                    }
                    z7 = z6;
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i26 = i25;
                    ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                } else {
                    i26 = i25;
                }
                int i217 = i24 << 3;
                composer4 = composer3;
                m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i217 & 896) | (i217 & 7168) | (57344 & i217) | (i217 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z8 = z7;
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function12 = function2M16516e;
                function13 = function8;
                function14 = function9;
                function15 = function10;
                function16 = function11;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i13 != 0) {
                        function8 = null;
                    } else {
                        function8 = function3;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 &= -113;
                    } else {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 &= -897;
                    } else {
                        paddingValuesM10364n = paddingValues;
                    }
                    if (i23 != 0) {
                        z6 = z5;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10385b(Composer composer5, int i218) {
                                if ((i218 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1261916269, i218, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10385b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        z6 = z5;
                        function2M16516e = function7;
                    }
                    z7 = z6;
                } else {
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i13 != 0) {
                        function8 = null;
                    } else {
                        function8 = function3;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 &= -113;
                    } else {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 &= -897;
                    } else {
                        paddingValuesM10364n = paddingValues;
                    }
                    if (i23 != 0) {
                        z6 = z5;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10385b(Composer composer5, int i218) {
                                if ((i218 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1261916269, i218, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10385b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        z6 = z5;
                        function2M16516e = function7;
                    }
                    z7 = z6;
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i26 = i25;
                    ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                } else {
                    i26 = i25;
                }
                int i218 = i24 << 3;
                composer4 = composer3;
                m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i218 & 896) | (i218 & 7168) | (57344 & i218) | (i218 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z8 = z7;
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function12 = function2M16516e;
                function13 = function8;
                function14 = function9;
                function15 = function10;
                function16 = function11;
            }
            scopeUpdateScopeMo14898A = composer4.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10386b(Composer composer5, int i219) {
                        this.f14975g.m10368b(str, function2, z2, z3, visualTransformation, interactionSource, z8, function13, function14, function15, function16, textFieldColors2, paddingValues2, function12, composer5, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10386b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        if ((i5 & 32) != 0) {
            i6 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14935p(interactionSource)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i6 |= i10;
        }
        i11 = i5 & 64;
        if (i11 != 0) {
            i6 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14938s(z4)) {
                i12 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i12 = 524288;
            }
            i6 |= i12;
        }
        i13 = i5 & 128;
        if (i13 != 0) {
            i6 |= 12582912;
        } else if ((i3 & 12582912) == 0) {
            if (composerMo14944y.mo14911N(function3)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i6 |= i14;
        }
        i15 = i5 & 256;
        if (i15 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i16 = 67108864;
            } else {
                i16 = 33554432;
            }
            i6 |= i16;
        }
        i17 = i5 & 512;
        if (i17 != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14911N(function5)) {
                i18 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i18 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i18;
        }
        i19 = i5 & 1024;
        if (i19 != 0) {
            i20 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(function6)) {
                i21 = 4;
            } else {
                i21 = 2;
            }
            i20 = i4 | i21;
        } else {
            i20 = i4;
        }
        if ((i4 & 48) != 0) {
            i20 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 16 : 32;
        }
        if ((i4 & 384) != 0) {
            if ((i5 & 4096) == 0) {
                i27 = 256;
            }
            i20 |= i27;
        }
        i22 = i20;
        i23 = i5 & Segment.SIZE;
        if (i23 != 0) {
            if ((i4 & 3072) == 0) {
                i22 |= composerMo14944y.mo14911N(function7) ? C13781a.f101803n : 1024;
            }
            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                i22 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                }
                i22 |= i8;
            }
            i24 = i22;
            if ((306783379 & i6) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i13 != 0) {
                        function8 = null;
                    } else {
                        function8 = function3;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 &= -113;
                    } else {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 &= -897;
                    } else {
                        paddingValuesM10364n = paddingValues;
                    }
                    if (i23 != 0) {
                        z6 = z5;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10385b(Composer composer5, int i219) {
                                if ((i219 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1261916269, i219, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10385b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        z6 = z5;
                        function2M16516e = function7;
                    }
                    z7 = z6;
                } else {
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i13 != 0) {
                        function8 = null;
                    } else {
                        function8 = function3;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 &= -113;
                    } else {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 &= -897;
                    } else {
                        paddingValuesM10364n = paddingValues;
                    }
                    if (i23 != 0) {
                        z6 = z5;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10385b(Composer composer5, int i219) {
                                if ((i219 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1261916269, i219, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10385b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        z6 = z5;
                        function2M16516e = function7;
                    }
                    z7 = z6;
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i26 = i25;
                    ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                } else {
                    i26 = i25;
                }
                int i219 = i24 << 3;
                composer4 = composer3;
                m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i219 & 896) | (i219 & 7168) | (57344 & i219) | (i219 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z8 = z7;
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function12 = function2M16516e;
                function13 = function8;
                function14 = function9;
                function15 = function10;
                function16 = function11;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i13 != 0) {
                        function8 = null;
                    } else {
                        function8 = function3;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 &= -113;
                    } else {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 &= -897;
                    } else {
                        paddingValuesM10364n = paddingValues;
                    }
                    if (i23 != 0) {
                        z6 = z5;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10385b(Composer composer5, int i2110) {
                                if ((i2110 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1261916269, i2110, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10385b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        z6 = z5;
                        function2M16516e = function7;
                    }
                    z7 = z6;
                } else {
                    if (i11 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i13 != 0) {
                        function8 = null;
                    } else {
                        function8 = function3;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 &= -113;
                    } else {
                        i25 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 &= -897;
                    } else {
                        paddingValuesM10364n = paddingValues;
                    }
                    if (i23 != 0) {
                        z6 = z5;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10385b(Composer composer5, int i2110) {
                                if ((i2110 & 3) == 2 && composer5.mo14921b()) {
                                    composer5.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(1261916269, i2110, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10385b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        z6 = z5;
                        function2M16516e = function7;
                    }
                    z7 = z6;
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i26 = i25;
                    ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
                } else {
                    i26 = i25;
                }
                int i2110 = i24 << 3;
                composer4 = composer3;
                m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i2110 & 896) | (i2110 & 7168) | (57344 & i2110) | (i2110 & 458752), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                z8 = z7;
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function12 = function2M16516e;
                function13 = function8;
                function14 = function9;
                function15 = function10;
                function16 = function11;
            }
            scopeUpdateScopeMo14898A = composer4.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10386b(Composer composer5, int i2111) {
                        this.f14975g.m10368b(str, function2, z2, z3, visualTransformation, interactionSource, z8, function13, function14, function15, function16, textFieldColors2, paddingValues2, function12, composer5, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10386b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i22 |= 3072;
        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            i22 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (composerMo14944y.mo14935p(this)) {
                i8 = Http2.INITIAL_MAX_FRAME_SIZE;
            }
            i22 |= i8;
        }
        i24 = i22;
        if ((306783379 & i6) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i13 != 0) {
                    function8 = null;
                } else {
                    function8 = function3;
                }
                if (i15 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i17 != 0) {
                    function10 = null;
                } else {
                    function10 = function5;
                }
                if (i19 != 0) {
                    function11 = null;
                } else {
                    function11 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i25 = i6;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i24 &= -113;
                } else {
                    i25 = i6;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = textFieldColors;
                }
                if ((i5 & 4096) != 0) {
                    paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i24 &= -897;
                } else {
                    paddingValuesM10364n = paddingValues;
                }
                if (i23 != 0) {
                    z6 = z5;
                    composer3 = composer2;
                    function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10385b(Composer composer5, int i2111) {
                            if ((i2111 & 3) == 2 && composer5.mo14921b()) {
                                composer5.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1261916269, i2111, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                            }
                            TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10385b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54);
                } else {
                    composer3 = composer2;
                    z6 = z5;
                    function2M16516e = function7;
                }
                z7 = z6;
            } else {
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i13 != 0) {
                    function8 = null;
                } else {
                    function8 = function3;
                }
                if (i15 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i17 != 0) {
                    function10 = null;
                } else {
                    function10 = function5;
                }
                if (i19 != 0) {
                    function11 = null;
                } else {
                    function11 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i25 = i6;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i24 &= -113;
                } else {
                    i25 = i6;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = textFieldColors;
                }
                if ((i5 & 4096) != 0) {
                    paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i24 &= -897;
                } else {
                    paddingValuesM10364n = paddingValues;
                }
                if (i23 != 0) {
                    z6 = z5;
                    composer3 = composer2;
                    function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10385b(Composer composer5, int i2111) {
                            if ((i2111 & 3) == 2 && composer5.mo14921b()) {
                                composer5.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1261916269, i2111, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                            }
                            TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10385b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54);
                } else {
                    composer3 = composer2;
                    z6 = z5;
                    function2M16516e = function7;
                }
                z7 = z6;
            }
            composer3.mo14903F();
            if (ComposerKt.m15069J()) {
                i26 = i25;
                ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
            } else {
                i26 = i25;
            }
            int i2111 = i24 << 3;
            composer4 = composer3;
            m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i2111 & 896) | (i2111 & 7168) | (57344 & i2111) | (i2111 & 458752), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z8 = z7;
            textFieldColors2 = textFieldColorsM10377l;
            paddingValues2 = paddingValuesM10364n;
            function12 = function2M16516e;
            function13 = function8;
            function14 = function9;
            function15 = function10;
            function16 = function11;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i13 != 0) {
                    function8 = null;
                } else {
                    function8 = function3;
                }
                if (i15 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i17 != 0) {
                    function10 = null;
                } else {
                    function10 = function5;
                }
                if (i19 != 0) {
                    function11 = null;
                } else {
                    function11 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i25 = i6;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i24 &= -113;
                } else {
                    i25 = i6;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = textFieldColors;
                }
                if ((i5 & 4096) != 0) {
                    paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i24 &= -897;
                } else {
                    paddingValuesM10364n = paddingValues;
                }
                if (i23 != 0) {
                    z6 = z5;
                    composer3 = composer2;
                    function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10385b(Composer composer5, int i2112) {
                            if ((i2112 & 3) == 2 && composer5.mo14921b()) {
                                composer5.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1261916269, i2112, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                            }
                            TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10385b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54);
                } else {
                    composer3 = composer2;
                    z6 = z5;
                    function2M16516e = function7;
                }
                z7 = z6;
            } else {
                if (i11 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i13 != 0) {
                    function8 = null;
                } else {
                    function8 = function3;
                }
                if (i15 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i17 != 0) {
                    function10 = null;
                } else {
                    function10 = function5;
                }
                if (i19 != 0) {
                    function11 = null;
                } else {
                    function11 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    i25 = i6;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i24 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i24 &= -113;
                } else {
                    i25 = i6;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = textFieldColors;
                }
                if ((i5 & 4096) != 0) {
                    paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i24 &= -897;
                } else {
                    paddingValuesM10364n = paddingValues;
                }
                if (i23 != 0) {
                    z6 = z5;
                    composer3 = composer2;
                    function2M16516e = ComposableLambdaKt.m16516e(1261916269, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10385b(Composer composer5, int i2112) {
                            if ((i2112 & 3) == 2 && composer5.mo14921b()) {
                                composer5.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(1261916269, i2112, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:759)");
                            }
                            TextFieldDefaults.f14932a.m10367a(z2, z6, interactionSource, textFieldColorsM10377l, null, 0.0f, 0.0f, composer5, 12582912, InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10385b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54);
                } else {
                    composer3 = composer2;
                    z6 = z5;
                    function2M16516e = function7;
                }
                z7 = z6;
            }
            composer3.mo14903F();
            if (ComposerKt.m15069J()) {
                i26 = i25;
                ComposerKt.m15078S(-1280721485, i26, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:761)");
            } else {
                i26 = i25;
            }
            int i2112 = i24 << 3;
            composer4 = composer3;
            m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z7, function8, function9, function10, function11, m10374h(composer3, (i24 >> 12) & 14), textFieldColorsM10377l, paddingValuesM10364n, function2M16516e, composer4, i26 & 2147483646, (i24 & 14) | (i2112 & 896) | (i2112 & 7168) | (57344 & i2112) | (i2112 & 458752), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            z8 = z7;
            textFieldColors2 = textFieldColorsM10377l;
            paddingValues2 = paddingValuesM10364n;
            function12 = function2M16516e;
            function13 = function8;
            function14 = function9;
            function15 = function10;
            function16 = function11;
        }
        scopeUpdateScopeMo14898A = composer4.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10386b(Composer composer5, int i2113) {
                    this.f14975g.m10368b(str, function2, z2, z3, visualTransformation, interactionSource, z8, function13, function14, function15, function16, textFieldColors2, paddingValues2, function12, composer5, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10386b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0132  */
    /* JADX WARN: Code duplicated, block: B:104:0x0135  */
    /* JADX WARN: Code duplicated, block: B:108:0x013d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0142  */
    /* JADX WARN: Code duplicated, block: B:111:0x0148  */
    /* JADX WARN: Code duplicated, block: B:113:0x014e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0151  */
    /* JADX WARN: Code duplicated, block: B:116:0x0156  */
    /* JADX WARN: Code duplicated, block: B:119:0x015c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0160  */
    /* JADX WARN: Code duplicated, block: B:124:0x016b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0172  */
    /* JADX WARN: Code duplicated, block: B:130:0x0178  */
    /* JADX WARN: Code duplicated, block: B:132:0x017c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0187 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x018e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0194  */
    /* JADX WARN: Code duplicated, block: B:143:0x0198  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:152:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:154:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:156:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:159:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:163:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:164:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:166:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:168:0x01db  */
    /* JADX WARN: Code duplicated, block: B:169:0x01de  */
    /* JADX WARN: Code duplicated, block: B:173:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:179:0x0216  */
    /* JADX WARN: Code duplicated, block: B:181:0x021d  */
    /* JADX WARN: Code duplicated, block: B:194:0x0251 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x0253  */
    /* JADX WARN: Code duplicated, block: B:196:0x0257  */
    /* JADX WARN: Code duplicated, block: B:199:0x025c  */
    /* JADX WARN: Code duplicated, block: B:200:0x025f  */
    /* JADX WARN: Code duplicated, block: B:202:0x0263  */
    /* JADX WARN: Code duplicated, block: B:203:0x0266  */
    /* JADX WARN: Code duplicated, block: B:205:0x026a  */
    /* JADX WARN: Code duplicated, block: B:206:0x026d  */
    /* JADX WARN: Code duplicated, block: B:208:0x0271  */
    /* JADX WARN: Code duplicated, block: B:209:0x0274  */
    /* JADX WARN: Code duplicated, block: B:212:0x027a  */
    /* JADX WARN: Code duplicated, block: B:214:0x0288  */
    /* JADX WARN: Code duplicated, block: B:217:0x028f  */
    /* JADX WARN: Code duplicated, block: B:218:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:221:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:222:0x0309  */
    /* JADX WARN: Code duplicated, block: B:224:0x030e  */
    /* JADX WARN: Code duplicated, block: B:225:0x032c  */
    /* JADX WARN: Code duplicated, block: B:228:0x0339  */
    /* JADX WARN: Code duplicated, block: B:229:0x0344  */
    /* JADX WARN: Code duplicated, block: B:232:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:236:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x0103  */
    /* JADX WARN: Code duplicated, block: B:89:0x0108  */
    /* JADX WARN: Code duplicated, block: B:91:0x010e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0114  */
    /* JADX WARN: Code duplicated, block: B:94:0x0117  */
    /* JADX WARN: Code duplicated, block: B:98:0x0121  */
    /* JADX WARN: Code duplicated, block: B:99:0x0126  */
    /* JADX INFO: renamed from: c */
    public final void m10369c(final String str, final Function2 function2, final boolean z2, final boolean z3, final VisualTransformation visualTransformation, final InteractionSource interactionSource, boolean z4, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Shape shape, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2 function7, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Function2 function8;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z5;
        Function2 function9;
        Function2 function10;
        Function2 function11;
        Function2 function12;
        Shape shape2;
        int i28;
        int i29;
        Composer composer2;
        TextFieldColors textFieldColorsM10377l;
        PaddingValues paddingValuesM10364n;
        Composer composer3;
        Function2 function2M16516e;
        int i30;
        final TextFieldColors textFieldColors2;
        final PaddingValues paddingValues2;
        final Function2 function13;
        final boolean z6;
        final Function2 function14;
        final Function2 function15;
        final Function2 function16;
        final Shape shape3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-920823490);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i5 & 4) == 0) {
            if ((i3 & 384) == 0) {
                i6 |= composerMo14944y.mo14938s(z2) ? 256 : 128;
            }
            i7 = 1024;
            if ((i5 & 8) != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 16;
                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                if (i9 != 0) {
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14935p(visualTransformation)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i6 |= i11;
                    }
                    if ((i5 & 32) != 0) {
                        i6 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(interactionSource)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 64;
                    if (i13 != 0) {
                        i6 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z4)) {
                            i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 128;
                    if (i15 != 0) {
                        i6 |= 12582912;
                        function8 = function3;
                    } else {
                        function8 = function3;
                        if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14911N(function8)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i6 |= i16;
                        }
                    }
                    i17 = i5 & 256;
                    if (i17 != 0) {
                        i6 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i6 |= i18;
                    }
                    i19 = i5 & 512;
                    if (i19 != 0) {
                        i6 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function5)) {
                            i20 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i20 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i20;
                    }
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    if ((i4 & 48) != 0) {
                        i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
                    }
                    if ((i4 & 384) != 0) {
                        i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
                    }
                    if ((i4 & 3072) != 0) {
                        if ((i5 & Segment.SIZE) == 0 && composerMo14944y.mo14935p(paddingValues)) {
                            i7 = C13781a.f101803n;
                        }
                        i22 |= i7;
                    }
                    i24 = i22;
                    i25 = i5 & Http2.INITIAL_MAX_FRAME_SIZE;
                    if (i25 != 0) {
                        if ((i4 & 24576) == 0) {
                            if (!composerMo14944y.mo14911N(function7)) {
                                i10 = Segment.SIZE;
                            }
                            i24 |= i10;
                        }
                        if ((i5 & 32768) != 0) {
                            i24 |= 196608;
                        } else if ((i4 & 196608) == 0) {
                            if (composerMo14944y.mo14935p(this)) {
                                i26 = 131072;
                            } else {
                                i26 = 65536;
                            }
                            i24 |= i26;
                        }
                        i27 = i6;
                        if ((i6 & 306783379) != 306783378 && (74899 & i24) == 74898 && composerMo14944y.mo14921b()) {
                            composerMo14944y.mo14930k();
                            z6 = z4;
                            function15 = function4;
                            function11 = function5;
                            shape3 = shape;
                            paddingValues2 = paddingValues;
                            function13 = function7;
                            function14 = function8;
                            composer3 = composerMo14944y;
                            function16 = function6;
                            textFieldColors2 = textFieldColors;
                        } else {
                            composerMo14944y.mo14912O();
                            if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                                if (i13 != 0) {
                                    z5 = false;
                                } else {
                                    z5 = z4;
                                }
                                if (i15 != 0) {
                                    function9 = null;
                                } else {
                                    function9 = function8;
                                }
                                if (i17 != 0) {
                                    function10 = null;
                                } else {
                                    function10 = function4;
                                }
                                if (i19 != 0) {
                                    function11 = null;
                                } else {
                                    function11 = function5;
                                }
                                if (i21 != 0) {
                                    function12 = null;
                                } else {
                                    function12 = function6;
                                }
                                if ((i5 & C13781a.f101803n) != 0) {
                                    Shape shapeM10374h = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                    i24 &= -113;
                                    shape2 = shapeM10374h;
                                } else {
                                    shape2 = shape;
                                }
                                i28 = i24;
                                if ((i5 & 4096) != 0) {
                                    i29 = i27;
                                    composer2 = composerMo14944y;
                                    textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                    i28 &= -897;
                                } else {
                                    i29 = i27;
                                    composer2 = composerMo14944y;
                                    textFieldColorsM10377l = textFieldColors;
                                }
                                if ((i5 & Segment.SIZE) != 0) {
                                    paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i24 = i28 & (-7169);
                                } else {
                                    paddingValuesM10364n = paddingValues;
                                    i24 = i28;
                                }
                                if (i25 != 0) {
                                    final boolean z7 = z5;
                                    final TextFieldColors textFieldColors3 = textFieldColorsM10377l;
                                    final Shape shape4 = shape2;
                                    composer3 = composer2;
                                    function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(2);
                                        }

                                        /* JADX INFO: renamed from: b */
                                        public final void m10383b(Composer composer4, int i31) {
                                            if ((i31 & 3) == 2 && composer4.mo14921b()) {
                                                composer4.mo14930k();
                                                return;
                                            }
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15078S(2147252344, i31, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                            }
                                            TextFieldDefaults.f14932a.m10367a(z2, z7, interactionSource, textFieldColors3, shape4, 0.0f, 0.0f, composer4, 12582912, 96);
                                            if (ComposerKt.m15069J()) {
                                                ComposerKt.m15077R();
                                            }
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                            m10383b((Composer) obj, ((Number) obj2).intValue());
                                            return Unit.f175455a;
                                        }
                                    }, composer3, 54);
                                } else {
                                    composer3 = composer2;
                                    function2M16516e = function7;
                                }
                            } else {
                                composerMo14944y.mo14930k();
                                if ((i5 & C13781a.f101803n) != 0) {
                                    i24 &= -113;
                                }
                                if ((i5 & 4096) != 0) {
                                    i24 &= -897;
                                }
                                if ((i5 & Segment.SIZE) != 0) {
                                    i24 &= -7169;
                                }
                                z5 = z4;
                                function10 = function4;
                                function11 = function5;
                                function12 = function6;
                                shape2 = shape;
                                textFieldColorsM10377l = textFieldColors;
                                paddingValuesM10364n = paddingValues;
                                function2M16516e = function7;
                                i29 = i27;
                                function9 = function8;
                                composer3 = composerMo14944y;
                            }
                            composer3.mo14903F();
                            if (ComposerKt.m15069J()) {
                                i30 = i29;
                                ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                            } else {
                                i30 = i29;
                            }
                            int i31 = i30 << 3;
                            int i32 = i30 >> 9;
                            int i33 = i24 << 6;
                            TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i31 & 896) | (i31 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i32) | (458752 & i32) | (i32 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i33 & 7168) | (i33 & 57344) | ((i24 << 3) & 458752));
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                            textFieldColors2 = textFieldColorsM10377l;
                            paddingValues2 = paddingValuesM10364n;
                            function13 = function2M16516e;
                            z6 = z5;
                            function14 = function9;
                            function15 = function10;
                            function16 = function12;
                            shape3 = shape2;
                        }
                        scopeUpdateScopeMo14898A = composer3.mo14898A();
                        if (scopeUpdateScopeMo14898A != null) {
                            final Function2 function17 = function11;
                            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10384b(Composer composer4, int i34) {
                                    this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function17, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10384b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            });
                        }
                    }
                    i24 |= 24576;
                    if ((i5 & 32768) != 0) {
                        i24 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i26 = 131072;
                        } else {
                            i26 = 65536;
                        }
                        i24 |= i26;
                    }
                    i27 = i6;
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h2 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h2;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z8 = z5;
                                final TextFieldColors textFieldColors4 = textFieldColorsM10377l;
                                final Shape shape5 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i34) {
                                        if ((i34 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i34, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z8, interactionSource, textFieldColors4, shape5, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h3 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h3;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z9 = z5;
                                final TextFieldColors textFieldColors5 = textFieldColorsM10377l;
                                final Shape shape6 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i34) {
                                        if ((i34 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i34, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z9, interactionSource, textFieldColors5, shape6, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        }
                        composer3.mo14903F();
                        if (ComposerKt.m15069J()) {
                            i30 = i29;
                            ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                        } else {
                            i30 = i29;
                        }
                        int i34 = i30 << 3;
                        int i35 = i30 >> 9;
                        int i36 = i24 << 6;
                        TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i34 & 896) | (i34 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i35) | (458752 & i35) | (i35 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i36 & 7168) | (i36 & 57344) | ((i24 << 3) & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        textFieldColors2 = textFieldColorsM10377l;
                        paddingValues2 = paddingValuesM10364n;
                        function13 = function2M16516e;
                        z6 = z5;
                        function14 = function9;
                        function15 = function10;
                        function16 = function12;
                        shape3 = shape2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h4 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h4;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z10 = z5;
                                final TextFieldColors textFieldColors6 = textFieldColorsM10377l;
                                final Shape shape7 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i37) {
                                        if ((i37 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i37, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z10, interactionSource, textFieldColors6, shape7, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h5 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h5;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z11 = z5;
                                final TextFieldColors textFieldColors7 = textFieldColorsM10377l;
                                final Shape shape8 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i37) {
                                        if ((i37 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i37, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z11, interactionSource, textFieldColors7, shape8, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        }
                        composer3.mo14903F();
                        if (ComposerKt.m15069J()) {
                            i30 = i29;
                            ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                        } else {
                            i30 = i29;
                        }
                        int i37 = i30 << 3;
                        int i38 = i30 >> 9;
                        int i39 = i24 << 6;
                        TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i37 & 896) | (i37 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i38) | (458752 & i38) | (i38 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i39 & 7168) | (i39 & 57344) | ((i24 << 3) & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        textFieldColors2 = textFieldColorsM10377l;
                        paddingValues2 = paddingValuesM10364n;
                        function13 = function2M16516e;
                        z6 = z5;
                        function14 = function9;
                        function15 = function10;
                        function16 = function12;
                        shape3 = shape2;
                    }
                    scopeUpdateScopeMo14898A = composer3.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Function2 function18 = function11;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10384b(Composer composer4, int i310) {
                                this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function18, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10384b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 24576;
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                    function8 = function3;
                } else {
                    function8 = function3;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function8)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i20 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i20 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i20;
                }
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) != 0) {
                    i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
                }
                if ((i4 & 384) != 0) {
                    i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
                }
                if ((i4 & 3072) != 0) {
                    if ((i5 & Segment.SIZE) == 0) {
                        i7 = C13781a.f101803n;
                    }
                    i22 |= i7;
                }
                i24 = i22;
                i25 = i5 & Http2.INITIAL_MAX_FRAME_SIZE;
                if (i25 != 0) {
                    if ((i4 & 24576) == 0) {
                        if (!composerMo14944y.mo14911N(function7)) {
                            i10 = Segment.SIZE;
                        }
                        i24 |= i10;
                    }
                    if ((i5 & 32768) != 0) {
                        i24 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i26 = 131072;
                        } else {
                            i26 = 65536;
                        }
                        i24 |= i26;
                    }
                    i27 = i6;
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h6 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h6;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z12 = z5;
                                final TextFieldColors textFieldColors8 = textFieldColorsM10377l;
                                final Shape shape9 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i310) {
                                        if ((i310 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i310, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z12, interactionSource, textFieldColors8, shape9, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h7 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h7;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z13 = z5;
                                final TextFieldColors textFieldColors9 = textFieldColorsM10377l;
                                final Shape shape10 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i310) {
                                        if ((i310 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i310, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z13, interactionSource, textFieldColors9, shape10, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        }
                        composer3.mo14903F();
                        if (ComposerKt.m15069J()) {
                            i30 = i29;
                            ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                        } else {
                            i30 = i29;
                        }
                        int i310 = i30 << 3;
                        int i311 = i30 >> 9;
                        int i312 = i24 << 6;
                        TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i310 & 896) | (i310 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i311) | (458752 & i311) | (i311 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i312 & 7168) | (i312 & 57344) | ((i24 << 3) & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        textFieldColors2 = textFieldColorsM10377l;
                        paddingValues2 = paddingValuesM10364n;
                        function13 = function2M16516e;
                        z6 = z5;
                        function14 = function9;
                        function15 = function10;
                        function16 = function12;
                        shape3 = shape2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h8 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h8;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z14 = z5;
                                final TextFieldColors textFieldColors10 = textFieldColorsM10377l;
                                final Shape shape11 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i313) {
                                        if ((i313 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i313, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z14, interactionSource, textFieldColors10, shape11, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h9 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h9;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z15 = z5;
                                final TextFieldColors textFieldColors11 = textFieldColorsM10377l;
                                final Shape shape12 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i313) {
                                        if ((i313 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i313, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z15, interactionSource, textFieldColors11, shape12, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        }
                        composer3.mo14903F();
                        if (ComposerKt.m15069J()) {
                            i30 = i29;
                            ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                        } else {
                            i30 = i29;
                        }
                        int i313 = i30 << 3;
                        int i314 = i30 >> 9;
                        int i315 = i24 << 6;
                        TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i313 & 896) | (i313 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i314) | (458752 & i314) | (i314 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i315 & 7168) | (i315 & 57344) | ((i24 << 3) & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        textFieldColors2 = textFieldColorsM10377l;
                        paddingValues2 = paddingValuesM10364n;
                        function13 = function2M16516e;
                        z6 = z5;
                        function14 = function9;
                        function15 = function10;
                        function16 = function12;
                        shape3 = shape2;
                    }
                    scopeUpdateScopeMo14898A = composer3.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Function2 function19 = function11;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10384b(Composer composer4, int i316) {
                                this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function19, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10384b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i24 |= 24576;
                if ((i5 & 32768) != 0) {
                    i24 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i26 = 131072;
                    } else {
                        i26 = 65536;
                    }
                    i24 |= i26;
                }
                i27 = i6;
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h10 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h10;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z16 = z5;
                            final TextFieldColors textFieldColors12 = textFieldColorsM10377l;
                            final Shape shape13 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i316) {
                                    if ((i316 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i316, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z16, interactionSource, textFieldColors12, shape13, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h11 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h11;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z17 = z5;
                            final TextFieldColors textFieldColors13 = textFieldColorsM10377l;
                            final Shape shape14 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i316) {
                                    if ((i316 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i316, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z17, interactionSource, textFieldColors13, shape14, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i30 = i29;
                        ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                    } else {
                        i30 = i29;
                    }
                    int i316 = i30 << 3;
                    int i317 = i30 >> 9;
                    int i318 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i316 & 896) | (i316 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i317) | (458752 & i317) | (i317 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i318 & 7168) | (i318 & 57344) | ((i24 << 3) & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function13 = function2M16516e;
                    z6 = z5;
                    function14 = function9;
                    function15 = function10;
                    function16 = function12;
                    shape3 = shape2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h12 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h12;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z18 = z5;
                            final TextFieldColors textFieldColors14 = textFieldColorsM10377l;
                            final Shape shape15 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i319) {
                                    if ((i319 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i319, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z18, interactionSource, textFieldColors14, shape15, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h13 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h13;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z19 = z5;
                            final TextFieldColors textFieldColors15 = textFieldColorsM10377l;
                            final Shape shape16 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i319) {
                                    if ((i319 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i319, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z19, interactionSource, textFieldColors15, shape16, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i30 = i29;
                        ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                    } else {
                        i30 = i29;
                    }
                    int i319 = i30 << 3;
                    int i3110 = i30 >> 9;
                    int i3111 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i319 & 896) | (i319 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i3110) | (458752 & i3110) | (i3110 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3111 & 7168) | (i3111 & 57344) | ((i24 << 3) & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function13 = function2M16516e;
                    z6 = z5;
                    function14 = function9;
                    function15 = function10;
                    function16 = function12;
                    shape3 = shape2;
                }
                scopeUpdateScopeMo14898A = composer3.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function2 function110 = function11;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10384b(Composer composer4, int i3112) {
                            this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function110, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10384b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            i9 = i5 & 16;
            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(visualTransformation)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i6 |= i11;
                }
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                    function8 = function3;
                } else {
                    function8 = function3;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function8)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i20 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i20 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i20;
                }
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) != 0) {
                    i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
                }
                if ((i4 & 384) != 0) {
                    i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
                }
                if ((i4 & 3072) != 0) {
                    if ((i5 & Segment.SIZE) == 0) {
                        i7 = C13781a.f101803n;
                    }
                    i22 |= i7;
                }
                i24 = i22;
                i25 = i5 & Http2.INITIAL_MAX_FRAME_SIZE;
                if (i25 != 0) {
                    if ((i4 & 24576) == 0) {
                        if (!composerMo14944y.mo14911N(function7)) {
                            i10 = Segment.SIZE;
                        }
                        i24 |= i10;
                    }
                    if ((i5 & 32768) != 0) {
                        i24 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i26 = 131072;
                        } else {
                            i26 = 65536;
                        }
                        i24 |= i26;
                    }
                    i27 = i6;
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h14 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h14;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z110 = z5;
                                final TextFieldColors textFieldColors16 = textFieldColorsM10377l;
                                final Shape shape17 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i3112) {
                                        if ((i3112 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i3112, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z110, interactionSource, textFieldColors16, shape17, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h15 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h15;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z111 = z5;
                                final TextFieldColors textFieldColors17 = textFieldColorsM10377l;
                                final Shape shape18 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i3112) {
                                        if ((i3112 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i3112, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z111, interactionSource, textFieldColors17, shape18, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        }
                        composer3.mo14903F();
                        if (ComposerKt.m15069J()) {
                            i30 = i29;
                            ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                        } else {
                            i30 = i29;
                        }
                        int i3112 = i30 << 3;
                        int i3113 = i30 >> 9;
                        int i3114 = i24 << 6;
                        TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i3112 & 896) | (i3112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i3113) | (458752 & i3113) | (i3113 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3114 & 7168) | (i3114 & 57344) | ((i24 << 3) & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        textFieldColors2 = textFieldColorsM10377l;
                        paddingValues2 = paddingValuesM10364n;
                        function13 = function2M16516e;
                        z6 = z5;
                        function14 = function9;
                        function15 = function10;
                        function16 = function12;
                        shape3 = shape2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h16 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h16;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z112 = z5;
                                final TextFieldColors textFieldColors18 = textFieldColorsM10377l;
                                final Shape shape19 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i3115) {
                                        if ((i3115 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i3115, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z112, interactionSource, textFieldColors18, shape19, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h17 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h17;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z113 = z5;
                                final TextFieldColors textFieldColors19 = textFieldColorsM10377l;
                                final Shape shape110 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i3115) {
                                        if ((i3115 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i3115, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z113, interactionSource, textFieldColors19, shape110, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        }
                        composer3.mo14903F();
                        if (ComposerKt.m15069J()) {
                            i30 = i29;
                            ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                        } else {
                            i30 = i29;
                        }
                        int i3115 = i30 << 3;
                        int i3116 = i30 >> 9;
                        int i3117 = i24 << 6;
                        TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i3115 & 896) | (i3115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i3116) | (458752 & i3116) | (i3116 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3117 & 7168) | (i3117 & 57344) | ((i24 << 3) & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        textFieldColors2 = textFieldColorsM10377l;
                        paddingValues2 = paddingValuesM10364n;
                        function13 = function2M16516e;
                        z6 = z5;
                        function14 = function9;
                        function15 = function10;
                        function16 = function12;
                        shape3 = shape2;
                    }
                    scopeUpdateScopeMo14898A = composer3.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Function2 function111 = function11;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10384b(Composer composer4, int i3118) {
                                this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function111, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10384b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i24 |= 24576;
                if ((i5 & 32768) != 0) {
                    i24 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i26 = 131072;
                    } else {
                        i26 = 65536;
                    }
                    i24 |= i26;
                }
                i27 = i6;
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h18 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h18;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z114 = z5;
                            final TextFieldColors textFieldColors110 = textFieldColorsM10377l;
                            final Shape shape111 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i3118) {
                                    if ((i3118 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i3118, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z114, interactionSource, textFieldColors110, shape111, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h19 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h19;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z115 = z5;
                            final TextFieldColors textFieldColors111 = textFieldColorsM10377l;
                            final Shape shape112 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i3118) {
                                    if ((i3118 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i3118, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z115, interactionSource, textFieldColors111, shape112, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i30 = i29;
                        ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                    } else {
                        i30 = i29;
                    }
                    int i3118 = i30 << 3;
                    int i3119 = i30 >> 9;
                    int i31110 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i3118 & 896) | (i3118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i3119) | (458752 & i3119) | (i3119 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i31110 & 7168) | (i31110 & 57344) | ((i24 << 3) & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function13 = function2M16516e;
                    z6 = z5;
                    function14 = function9;
                    function15 = function10;
                    function16 = function12;
                    shape3 = shape2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h110 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h110;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z116 = z5;
                            final TextFieldColors textFieldColors112 = textFieldColorsM10377l;
                            final Shape shape113 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i31111) {
                                    if ((i31111 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i31111, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z116, interactionSource, textFieldColors112, shape113, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h111 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h111;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z117 = z5;
                            final TextFieldColors textFieldColors113 = textFieldColorsM10377l;
                            final Shape shape114 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i31111) {
                                    if ((i31111 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i31111, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z117, interactionSource, textFieldColors113, shape114, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i30 = i29;
                        ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                    } else {
                        i30 = i29;
                    }
                    int i31111 = i30 << 3;
                    int i31112 = i30 >> 9;
                    int i31113 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i31111 & 896) | (i31111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i31112) | (458752 & i31112) | (i31112 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i31113 & 7168) | (i31113 & 57344) | ((i24 << 3) & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function13 = function2M16516e;
                    z6 = z5;
                    function14 = function9;
                    function15 = function10;
                    function16 = function12;
                    shape3 = shape2;
                }
                scopeUpdateScopeMo14898A = composer3.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function2 function112 = function11;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10384b(Composer composer4, int i31114) {
                            this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function112, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10384b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
                function8 = function3;
            } else {
                function8 = function3;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function8)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i20 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i20 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i20;
            }
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            if ((i4 & 48) != 0) {
                i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
            }
            if ((i4 & 384) != 0) {
                i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
            }
            if ((i4 & 3072) != 0) {
                if ((i5 & Segment.SIZE) == 0) {
                    i7 = C13781a.f101803n;
                }
                i22 |= i7;
            }
            i24 = i22;
            i25 = i5 & Http2.INITIAL_MAX_FRAME_SIZE;
            if (i25 != 0) {
                if ((i4 & 24576) == 0) {
                    if (!composerMo14944y.mo14911N(function7)) {
                        i10 = Segment.SIZE;
                    }
                    i24 |= i10;
                }
                if ((i5 & 32768) != 0) {
                    i24 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i26 = 131072;
                    } else {
                        i26 = 65536;
                    }
                    i24 |= i26;
                }
                i27 = i6;
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h112 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h112;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z118 = z5;
                            final TextFieldColors textFieldColors114 = textFieldColorsM10377l;
                            final Shape shape115 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i31114) {
                                    if ((i31114 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i31114, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z118, interactionSource, textFieldColors114, shape115, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h113 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h113;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z119 = z5;
                            final TextFieldColors textFieldColors115 = textFieldColorsM10377l;
                            final Shape shape116 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i31114) {
                                    if ((i31114 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i31114, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z119, interactionSource, textFieldColors115, shape116, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i30 = i29;
                        ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                    } else {
                        i30 = i29;
                    }
                    int i31114 = i30 << 3;
                    int i31115 = i30 >> 9;
                    int i31116 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i31114 & 896) | (i31114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i31115) | (458752 & i31115) | (i31115 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i31116 & 7168) | (i31116 & 57344) | ((i24 << 3) & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function13 = function2M16516e;
                    z6 = z5;
                    function14 = function9;
                    function15 = function10;
                    function16 = function12;
                    shape3 = shape2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h114 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h114;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z1110 = z5;
                            final TextFieldColors textFieldColors116 = textFieldColorsM10377l;
                            final Shape shape117 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i31117) {
                                    if ((i31117 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i31117, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z1110, interactionSource, textFieldColors116, shape117, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h115 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h115;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z1111 = z5;
                            final TextFieldColors textFieldColors117 = textFieldColorsM10377l;
                            final Shape shape118 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i31117) {
                                    if ((i31117 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i31117, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z1111, interactionSource, textFieldColors117, shape118, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i30 = i29;
                        ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                    } else {
                        i30 = i29;
                    }
                    int i31117 = i30 << 3;
                    int i31118 = i30 >> 9;
                    int i31119 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i31117 & 896) | (i31117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i31118) | (458752 & i31118) | (i31118 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i31119 & 7168) | (i31119 & 57344) | ((i24 << 3) & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function13 = function2M16516e;
                    z6 = z5;
                    function14 = function9;
                    function15 = function10;
                    function16 = function12;
                    shape3 = shape2;
                }
                scopeUpdateScopeMo14898A = composer3.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function2 function113 = function11;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10384b(Composer composer4, int i311110) {
                            this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function113, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10384b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i24 |= 24576;
            if ((i5 & 32768) != 0) {
                i24 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i26 = 131072;
                } else {
                    i26 = 65536;
                }
                i24 |= i26;
            }
            i27 = i6;
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h116 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h116;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z1112 = z5;
                        final TextFieldColors textFieldColors118 = textFieldColorsM10377l;
                        final Shape shape119 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i311110) {
                                if ((i311110 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i311110, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z1112, interactionSource, textFieldColors118, shape119, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h117 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h117;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z1113 = z5;
                        final TextFieldColors textFieldColors119 = textFieldColorsM10377l;
                        final Shape shape1110 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i311110) {
                                if ((i311110 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i311110, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z1113, interactionSource, textFieldColors119, shape1110, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i30 = i29;
                    ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                } else {
                    i30 = i29;
                }
                int i311110 = i30 << 3;
                int i311111 = i30 >> 9;
                int i311112 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i311110 & 896) | (i311110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i311111) | (458752 & i311111) | (i311111 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i311112 & 7168) | (i311112 & 57344) | ((i24 << 3) & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function13 = function2M16516e;
                z6 = z5;
                function14 = function9;
                function15 = function10;
                function16 = function12;
                shape3 = shape2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h118 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h118;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z1114 = z5;
                        final TextFieldColors textFieldColors1110 = textFieldColorsM10377l;
                        final Shape shape1111 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i311113) {
                                if ((i311113 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i311113, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z1114, interactionSource, textFieldColors1110, shape1111, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h119 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h119;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z1115 = z5;
                        final TextFieldColors textFieldColors1111 = textFieldColorsM10377l;
                        final Shape shape1112 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i311113) {
                                if ((i311113 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i311113, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z1115, interactionSource, textFieldColors1111, shape1112, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i30 = i29;
                    ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                } else {
                    i30 = i29;
                }
                int i311113 = i30 << 3;
                int i311114 = i30 >> 9;
                int i311115 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i311113 & 896) | (i311113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i311114) | (458752 & i311114) | (i311114 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i311115 & 7168) | (i311115 & 57344) | ((i24 << 3) & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function13 = function2M16516e;
                z6 = z5;
                function14 = function9;
                function15 = function10;
                function16 = function12;
                shape3 = shape2;
            }
            scopeUpdateScopeMo14898A = composer3.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Function2 function114 = function11;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10384b(Composer composer4, int i311116) {
                        this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function114, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10384b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        i7 = 1024;
        if ((i5 & 8) != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            i9 = i5 & 16;
            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(visualTransformation)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i6 |= i11;
                }
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                    function8 = function3;
                } else {
                    function8 = function3;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function8)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i20 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i20 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i20;
                }
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) != 0) {
                    i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
                }
                if ((i4 & 384) != 0) {
                    i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
                }
                if ((i4 & 3072) != 0) {
                    if ((i5 & Segment.SIZE) == 0) {
                        i7 = C13781a.f101803n;
                    }
                    i22 |= i7;
                }
                i24 = i22;
                i25 = i5 & Http2.INITIAL_MAX_FRAME_SIZE;
                if (i25 != 0) {
                    if ((i4 & 24576) == 0) {
                        if (!composerMo14944y.mo14911N(function7)) {
                            i10 = Segment.SIZE;
                        }
                        i24 |= i10;
                    }
                    if ((i5 & 32768) != 0) {
                        i24 |= 196608;
                    } else if ((i4 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(this)) {
                            i26 = 131072;
                        } else {
                            i26 = 65536;
                        }
                        i24 |= i26;
                    }
                    i27 = i6;
                    if ((i6 & 306783379) != 306783378) {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h1110 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h1110;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z1116 = z5;
                                final TextFieldColors textFieldColors1112 = textFieldColorsM10377l;
                                final Shape shape1113 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i311116) {
                                        if ((i311116 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i311116, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z1116, interactionSource, textFieldColors1112, shape1113, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h1111 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h1111;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z1117 = z5;
                                final TextFieldColors textFieldColors1113 = textFieldColorsM10377l;
                                final Shape shape1114 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i311116) {
                                        if ((i311116 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i311116, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z1117, interactionSource, textFieldColors1113, shape1114, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        }
                        composer3.mo14903F();
                        if (ComposerKt.m15069J()) {
                            i30 = i29;
                            ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                        } else {
                            i30 = i29;
                        }
                        int i311116 = i30 << 3;
                        int i311117 = i30 >> 9;
                        int i311118 = i24 << 6;
                        TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i311116 & 896) | (i311116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i311117) | (458752 & i311117) | (i311117 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i311118 & 7168) | (i311118 & 57344) | ((i24 << 3) & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        textFieldColors2 = textFieldColorsM10377l;
                        paddingValues2 = paddingValuesM10364n;
                        function13 = function2M16516e;
                        z6 = z5;
                        function14 = function9;
                        function15 = function10;
                        function16 = function12;
                        shape3 = shape2;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h1112 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h1112;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z1118 = z5;
                                final TextFieldColors textFieldColors1114 = textFieldColorsM10377l;
                                final Shape shape1115 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i311119) {
                                        if ((i311119 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i311119, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z1118, interactionSource, textFieldColors1114, shape1115, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        } else {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function9 = null;
                            } else {
                                function9 = function8;
                            }
                            if (i17 != 0) {
                                function10 = null;
                            } else {
                                function10 = function4;
                            }
                            if (i19 != 0) {
                                function11 = null;
                            } else {
                                function11 = function5;
                            }
                            if (i21 != 0) {
                                function12 = null;
                            } else {
                                function12 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10374h1113 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                                i24 &= -113;
                                shape2 = shapeM10374h1113;
                            } else {
                                shape2 = shape;
                            }
                            i28 = i24;
                            if ((i5 & 4096) != 0) {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i28 &= -897;
                            } else {
                                i29 = i27;
                                composer2 = composerMo14944y;
                                textFieldColorsM10377l = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i24 = i28 & (-7169);
                            } else {
                                paddingValuesM10364n = paddingValues;
                                i24 = i28;
                            }
                            if (i25 != 0) {
                                final boolean z1119 = z5;
                                final TextFieldColors textFieldColors1115 = textFieldColorsM10377l;
                                final Shape shape1116 = shape2;
                                composer3 = composer2;
                                function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    /* JADX INFO: renamed from: b */
                                    public final void m10383b(Composer composer4, int i311119) {
                                        if ((i311119 & 3) == 2 && composer4.mo14921b()) {
                                            composer4.mo14930k();
                                            return;
                                        }
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15078S(2147252344, i311119, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                        }
                                        TextFieldDefaults.f14932a.m10367a(z2, z1119, interactionSource, textFieldColors1115, shape1116, 0.0f, 0.0f, composer4, 12582912, 96);
                                        if (ComposerKt.m15069J()) {
                                            ComposerKt.m15077R();
                                        }
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                        m10383b((Composer) obj, ((Number) obj2).intValue());
                                        return Unit.f175455a;
                                    }
                                }, composer3, 54);
                            } else {
                                composer3 = composer2;
                                function2M16516e = function7;
                            }
                        }
                        composer3.mo14903F();
                        if (ComposerKt.m15069J()) {
                            i30 = i29;
                            ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                        } else {
                            i30 = i29;
                        }
                        int i311119 = i30 << 3;
                        int i3111110 = i30 >> 9;
                        int i3111111 = i24 << 6;
                        TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i311119 & 896) | (i311119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i3111110) | (458752 & i3111110) | (i3111110 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3111111 & 7168) | (i3111111 & 57344) | ((i24 << 3) & 458752));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        textFieldColors2 = textFieldColorsM10377l;
                        paddingValues2 = paddingValuesM10364n;
                        function13 = function2M16516e;
                        z6 = z5;
                        function14 = function9;
                        function15 = function10;
                        function16 = function12;
                        shape3 = shape2;
                    }
                    scopeUpdateScopeMo14898A = composer3.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Function2 function115 = function11;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10384b(Composer composer4, int i3111112) {
                                this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function115, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10384b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i24 |= 24576;
                if ((i5 & 32768) != 0) {
                    i24 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i26 = 131072;
                    } else {
                        i26 = 65536;
                    }
                    i24 |= i26;
                }
                i27 = i6;
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h1114 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h1114;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z11110 = z5;
                            final TextFieldColors textFieldColors1116 = textFieldColorsM10377l;
                            final Shape shape1117 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i3111112) {
                                    if ((i3111112 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i3111112, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z11110, interactionSource, textFieldColors1116, shape1117, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h1115 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h1115;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z11111 = z5;
                            final TextFieldColors textFieldColors1117 = textFieldColorsM10377l;
                            final Shape shape1118 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i3111112) {
                                    if ((i3111112 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i3111112, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z11111, interactionSource, textFieldColors1117, shape1118, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i30 = i29;
                        ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                    } else {
                        i30 = i29;
                    }
                    int i3111112 = i30 << 3;
                    int i3111113 = i30 >> 9;
                    int i3111114 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i3111112 & 896) | (i3111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i3111113) | (458752 & i3111113) | (i3111113 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3111114 & 7168) | (i3111114 & 57344) | ((i24 << 3) & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function13 = function2M16516e;
                    z6 = z5;
                    function14 = function9;
                    function15 = function10;
                    function16 = function12;
                    shape3 = shape2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h1116 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h1116;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z11112 = z5;
                            final TextFieldColors textFieldColors1118 = textFieldColorsM10377l;
                            final Shape shape1119 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i3111115) {
                                    if ((i3111115 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i3111115, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z11112, interactionSource, textFieldColors1118, shape1119, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h1117 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h1117;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z11113 = z5;
                            final TextFieldColors textFieldColors1119 = textFieldColorsM10377l;
                            final Shape shape11110 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i3111115) {
                                    if ((i3111115 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i3111115, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z11113, interactionSource, textFieldColors1119, shape11110, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i30 = i29;
                        ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                    } else {
                        i30 = i29;
                    }
                    int i3111115 = i30 << 3;
                    int i3111116 = i30 >> 9;
                    int i3111117 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i3111115 & 896) | (i3111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i3111116) | (458752 & i3111116) | (i3111116 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3111117 & 7168) | (i3111117 & 57344) | ((i24 << 3) & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function13 = function2M16516e;
                    z6 = z5;
                    function14 = function9;
                    function15 = function10;
                    function16 = function12;
                    shape3 = shape2;
                }
                scopeUpdateScopeMo14898A = composer3.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function2 function116 = function11;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10384b(Composer composer4, int i3111118) {
                            this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function116, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10384b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
                function8 = function3;
            } else {
                function8 = function3;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function8)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i20 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i20 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i20;
            }
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            if ((i4 & 48) != 0) {
                i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
            }
            if ((i4 & 384) != 0) {
                i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
            }
            if ((i4 & 3072) != 0) {
                if ((i5 & Segment.SIZE) == 0) {
                    i7 = C13781a.f101803n;
                }
                i22 |= i7;
            }
            i24 = i22;
            i25 = i5 & Http2.INITIAL_MAX_FRAME_SIZE;
            if (i25 != 0) {
                if ((i4 & 24576) == 0) {
                    if (!composerMo14944y.mo14911N(function7)) {
                        i10 = Segment.SIZE;
                    }
                    i24 |= i10;
                }
                if ((i5 & 32768) != 0) {
                    i24 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i26 = 131072;
                    } else {
                        i26 = 65536;
                    }
                    i24 |= i26;
                }
                i27 = i6;
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h1118 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h1118;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z11114 = z5;
                            final TextFieldColors textFieldColors11110 = textFieldColorsM10377l;
                            final Shape shape11111 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i3111118) {
                                    if ((i3111118 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i3111118, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z11114, interactionSource, textFieldColors11110, shape11111, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h1119 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h1119;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z11115 = z5;
                            final TextFieldColors textFieldColors11111 = textFieldColorsM10377l;
                            final Shape shape11112 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i3111118) {
                                    if ((i3111118 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i3111118, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z11115, interactionSource, textFieldColors11111, shape11112, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i30 = i29;
                        ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                    } else {
                        i30 = i29;
                    }
                    int i3111118 = i30 << 3;
                    int i3111119 = i30 >> 9;
                    int i31111110 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i3111118 & 896) | (i3111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i3111119) | (458752 & i3111119) | (i3111119 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i31111110 & 7168) | (i31111110 & 57344) | ((i24 << 3) & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function13 = function2M16516e;
                    z6 = z5;
                    function14 = function9;
                    function15 = function10;
                    function16 = function12;
                    shape3 = shape2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h11110 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h11110;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z11116 = z5;
                            final TextFieldColors textFieldColors11112 = textFieldColorsM10377l;
                            final Shape shape11113 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i31111111) {
                                    if ((i31111111 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i31111111, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z11116, interactionSource, textFieldColors11112, shape11113, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h11111 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h11111;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z11117 = z5;
                            final TextFieldColors textFieldColors11113 = textFieldColorsM10377l;
                            final Shape shape11114 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i31111111) {
                                    if ((i31111111 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i31111111, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z11117, interactionSource, textFieldColors11113, shape11114, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i30 = i29;
                        ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                    } else {
                        i30 = i29;
                    }
                    int i31111111 = i30 << 3;
                    int i31111112 = i30 >> 9;
                    int i31111113 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i31111111 & 896) | (i31111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i31111112) | (458752 & i31111112) | (i31111112 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i31111113 & 7168) | (i31111113 & 57344) | ((i24 << 3) & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function13 = function2M16516e;
                    z6 = z5;
                    function14 = function9;
                    function15 = function10;
                    function16 = function12;
                    shape3 = shape2;
                }
                scopeUpdateScopeMo14898A = composer3.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function2 function117 = function11;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10384b(Composer composer4, int i31111114) {
                            this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function117, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10384b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i24 |= 24576;
            if ((i5 & 32768) != 0) {
                i24 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i26 = 131072;
                } else {
                    i26 = 65536;
                }
                i24 |= i26;
            }
            i27 = i6;
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h11112 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h11112;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z11118 = z5;
                        final TextFieldColors textFieldColors11114 = textFieldColorsM10377l;
                        final Shape shape11115 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i31111114) {
                                if ((i31111114 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i31111114, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z11118, interactionSource, textFieldColors11114, shape11115, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h11113 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h11113;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z11119 = z5;
                        final TextFieldColors textFieldColors11115 = textFieldColorsM10377l;
                        final Shape shape11116 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i31111114) {
                                if ((i31111114 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i31111114, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z11119, interactionSource, textFieldColors11115, shape11116, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i30 = i29;
                    ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                } else {
                    i30 = i29;
                }
                int i31111114 = i30 << 3;
                int i31111115 = i30 >> 9;
                int i31111116 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i31111114 & 896) | (i31111114 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i31111115) | (458752 & i31111115) | (i31111115 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i31111116 & 7168) | (i31111116 & 57344) | ((i24 << 3) & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function13 = function2M16516e;
                z6 = z5;
                function14 = function9;
                function15 = function10;
                function16 = function12;
                shape3 = shape2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h11114 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h11114;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z111110 = z5;
                        final TextFieldColors textFieldColors11116 = textFieldColorsM10377l;
                        final Shape shape11117 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i31111117) {
                                if ((i31111117 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i31111117, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z111110, interactionSource, textFieldColors11116, shape11117, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h11115 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h11115;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z111111 = z5;
                        final TextFieldColors textFieldColors11117 = textFieldColorsM10377l;
                        final Shape shape11118 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i31111117) {
                                if ((i31111117 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i31111117, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z111111, interactionSource, textFieldColors11117, shape11118, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i30 = i29;
                    ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                } else {
                    i30 = i29;
                }
                int i31111117 = i30 << 3;
                int i31111118 = i30 >> 9;
                int i31111119 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i31111117 & 896) | (i31111117 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i31111118) | (458752 & i31111118) | (i31111118 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i31111119 & 7168) | (i31111119 & 57344) | ((i24 << 3) & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function13 = function2M16516e;
                z6 = z5;
                function14 = function9;
                function15 = function10;
                function16 = function12;
                shape3 = shape2;
            }
            scopeUpdateScopeMo14898A = composer3.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Function2 function118 = function11;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10384b(Composer composer4, int i311111110) {
                        this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function118, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10384b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        i9 = i5 & 16;
        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
        if (i9 != 0) {
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(visualTransformation)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i6 |= i11;
            }
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
                function8 = function3;
            } else {
                function8 = function3;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function8)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i20 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i20 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i20;
            }
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            if ((i4 & 48) != 0) {
                i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
            }
            if ((i4 & 384) != 0) {
                i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
            }
            if ((i4 & 3072) != 0) {
                if ((i5 & Segment.SIZE) == 0) {
                    i7 = C13781a.f101803n;
                }
                i22 |= i7;
            }
            i24 = i22;
            i25 = i5 & Http2.INITIAL_MAX_FRAME_SIZE;
            if (i25 != 0) {
                if ((i4 & 24576) == 0) {
                    if (!composerMo14944y.mo14911N(function7)) {
                        i10 = Segment.SIZE;
                    }
                    i24 |= i10;
                }
                if ((i5 & 32768) != 0) {
                    i24 |= 196608;
                } else if ((i4 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(this)) {
                        i26 = 131072;
                    } else {
                        i26 = 65536;
                    }
                    i24 |= i26;
                }
                i27 = i6;
                if ((i6 & 306783379) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h11116 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h11116;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z111112 = z5;
                            final TextFieldColors textFieldColors11118 = textFieldColorsM10377l;
                            final Shape shape11119 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i311111110) {
                                    if ((i311111110 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i311111110, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z111112, interactionSource, textFieldColors11118, shape11119, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h11117 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h11117;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z111113 = z5;
                            final TextFieldColors textFieldColors11119 = textFieldColorsM10377l;
                            final Shape shape111110 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i311111110) {
                                    if ((i311111110 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i311111110, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z111113, interactionSource, textFieldColors11119, shape111110, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i30 = i29;
                        ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                    } else {
                        i30 = i29;
                    }
                    int i311111110 = i30 << 3;
                    int i311111111 = i30 >> 9;
                    int i311111112 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i311111110 & 896) | (i311111110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i311111111) | (458752 & i311111111) | (i311111111 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i311111112 & 7168) | (i311111112 & 57344) | ((i24 << 3) & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function13 = function2M16516e;
                    z6 = z5;
                    function14 = function9;
                    function15 = function10;
                    function16 = function12;
                    shape3 = shape2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h11118 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h11118;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z111114 = z5;
                            final TextFieldColors textFieldColors111110 = textFieldColorsM10377l;
                            final Shape shape111111 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i311111113) {
                                    if ((i311111113 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i311111113, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z111114, interactionSource, textFieldColors111110, shape111111, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function9 = null;
                        } else {
                            function9 = function8;
                        }
                        if (i17 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i19 != 0) {
                            function11 = null;
                        } else {
                            function11 = function5;
                        }
                        if (i21 != 0) {
                            function12 = null;
                        } else {
                            function12 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10374h11119 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                            i24 &= -113;
                            shape2 = shapeM10374h11119;
                        } else {
                            shape2 = shape;
                        }
                        i28 = i24;
                        if ((i5 & 4096) != 0) {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i28 &= -897;
                        } else {
                            i29 = i27;
                            composer2 = composerMo14944y;
                            textFieldColorsM10377l = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i24 = i28 & (-7169);
                        } else {
                            paddingValuesM10364n = paddingValues;
                            i24 = i28;
                        }
                        if (i25 != 0) {
                            final boolean z111115 = z5;
                            final TextFieldColors textFieldColors111111 = textFieldColorsM10377l;
                            final Shape shape111112 = shape2;
                            composer3 = composer2;
                            function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                /* JADX INFO: renamed from: b */
                                public final void m10383b(Composer composer4, int i311111113) {
                                    if ((i311111113 & 3) == 2 && composer4.mo14921b()) {
                                        composer4.mo14930k();
                                        return;
                                    }
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15078S(2147252344, i311111113, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                    }
                                    TextFieldDefaults.f14932a.m10367a(z2, z111115, interactionSource, textFieldColors111111, shape111112, 0.0f, 0.0f, composer4, 12582912, 96);
                                    if (ComposerKt.m15069J()) {
                                        ComposerKt.m15077R();
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                    m10383b((Composer) obj, ((Number) obj2).intValue());
                                    return Unit.f175455a;
                                }
                            }, composer3, 54);
                        } else {
                            composer3 = composer2;
                            function2M16516e = function7;
                        }
                    }
                    composer3.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i30 = i29;
                        ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                    } else {
                        i30 = i29;
                    }
                    int i311111113 = i30 << 3;
                    int i311111114 = i30 >> 9;
                    int i311111115 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i311111113 & 896) | (i311111113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i311111114) | (458752 & i311111114) | (i311111114 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i311111115 & 7168) | (i311111115 & 57344) | ((i24 << 3) & 458752));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10377l;
                    paddingValues2 = paddingValuesM10364n;
                    function13 = function2M16516e;
                    z6 = z5;
                    function14 = function9;
                    function15 = function10;
                    function16 = function12;
                    shape3 = shape2;
                }
                scopeUpdateScopeMo14898A = composer3.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function2 function119 = function11;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10384b(Composer composer4, int i311111116) {
                            this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function119, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10384b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i24 |= 24576;
            if ((i5 & 32768) != 0) {
                i24 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i26 = 131072;
                } else {
                    i26 = 65536;
                }
                i24 |= i26;
            }
            i27 = i6;
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h111110 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h111110;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z111116 = z5;
                        final TextFieldColors textFieldColors111112 = textFieldColorsM10377l;
                        final Shape shape111113 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i311111116) {
                                if ((i311111116 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i311111116, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z111116, interactionSource, textFieldColors111112, shape111113, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h111111 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h111111;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z111117 = z5;
                        final TextFieldColors textFieldColors111113 = textFieldColorsM10377l;
                        final Shape shape111114 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i311111116) {
                                if ((i311111116 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i311111116, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z111117, interactionSource, textFieldColors111113, shape111114, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i30 = i29;
                    ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                } else {
                    i30 = i29;
                }
                int i311111116 = i30 << 3;
                int i311111117 = i30 >> 9;
                int i311111118 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i311111116 & 896) | (i311111116 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i311111117) | (458752 & i311111117) | (i311111117 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i311111118 & 7168) | (i311111118 & 57344) | ((i24 << 3) & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function13 = function2M16516e;
                z6 = z5;
                function14 = function9;
                function15 = function10;
                function16 = function12;
                shape3 = shape2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h111112 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h111112;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z111118 = z5;
                        final TextFieldColors textFieldColors111114 = textFieldColorsM10377l;
                        final Shape shape111115 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i311111119) {
                                if ((i311111119 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i311111119, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z111118, interactionSource, textFieldColors111114, shape111115, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h111113 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h111113;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z111119 = z5;
                        final TextFieldColors textFieldColors111115 = textFieldColorsM10377l;
                        final Shape shape111116 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i311111119) {
                                if ((i311111119 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i311111119, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z111119, interactionSource, textFieldColors111115, shape111116, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i30 = i29;
                    ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                } else {
                    i30 = i29;
                }
                int i311111119 = i30 << 3;
                int i3111111110 = i30 >> 9;
                int i3111111111 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i311111119 & 896) | (i311111119 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i3111111110) | (458752 & i3111111110) | (i3111111110 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3111111111 & 7168) | (i3111111111 & 57344) | ((i24 << 3) & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function13 = function2M16516e;
                z6 = z5;
                function14 = function9;
                function15 = function10;
                function16 = function12;
                shape3 = shape2;
            }
            scopeUpdateScopeMo14898A = composer3.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Function2 function1110 = function11;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10384b(Composer composer4, int i3111111112) {
                        this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function1110, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10384b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        if ((i5 & 32) != 0) {
            i6 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14935p(interactionSource)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i6 |= i12;
        }
        i13 = i5 & 64;
        if (i13 != 0) {
            i6 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14938s(z4)) {
                i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i14 = 524288;
            }
            i6 |= i14;
        }
        i15 = i5 & 128;
        if (i15 != 0) {
            i6 |= 12582912;
            function8 = function3;
        } else {
            function8 = function3;
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function8)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
        }
        i17 = i5 & 256;
        if (i17 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i6 |= i18;
        }
        i19 = i5 & 512;
        if (i19 != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14911N(function5)) {
                i20 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i20 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i20;
        }
        i21 = i5 & 1024;
        if (i21 != 0) {
            i22 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(function6)) {
                i23 = 4;
            } else {
                i23 = 2;
            }
            i22 = i4 | i23;
        } else {
            i22 = i4;
        }
        if ((i4 & 48) != 0) {
            i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
        }
        if ((i4 & 384) != 0) {
            i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
        }
        if ((i4 & 3072) != 0) {
            if ((i5 & Segment.SIZE) == 0) {
                i7 = C13781a.f101803n;
            }
            i22 |= i7;
        }
        i24 = i22;
        i25 = i5 & Http2.INITIAL_MAX_FRAME_SIZE;
        if (i25 != 0) {
            if ((i4 & 24576) == 0) {
                if (!composerMo14944y.mo14911N(function7)) {
                    i10 = Segment.SIZE;
                }
                i24 |= i10;
            }
            if ((i5 & 32768) != 0) {
                i24 |= 196608;
            } else if ((i4 & 196608) == 0) {
                if (composerMo14944y.mo14935p(this)) {
                    i26 = 131072;
                } else {
                    i26 = 65536;
                }
                i24 |= i26;
            }
            i27 = i6;
            if ((i6 & 306783379) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h111114 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h111114;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z1111110 = z5;
                        final TextFieldColors textFieldColors111116 = textFieldColorsM10377l;
                        final Shape shape111117 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i3111111112) {
                                if ((i3111111112 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i3111111112, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z1111110, interactionSource, textFieldColors111116, shape111117, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h111115 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h111115;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z1111111 = z5;
                        final TextFieldColors textFieldColors111117 = textFieldColorsM10377l;
                        final Shape shape111118 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i3111111112) {
                                if ((i3111111112 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i3111111112, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z1111111, interactionSource, textFieldColors111117, shape111118, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i30 = i29;
                    ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                } else {
                    i30 = i29;
                }
                int i3111111112 = i30 << 3;
                int i3111111113 = i30 >> 9;
                int i3111111114 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i3111111112 & 896) | (i3111111112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i3111111113) | (458752 & i3111111113) | (i3111111113 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3111111114 & 7168) | (i3111111114 & 57344) | ((i24 << 3) & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function13 = function2M16516e;
                z6 = z5;
                function14 = function9;
                function15 = function10;
                function16 = function12;
                shape3 = shape2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h111116 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h111116;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z1111112 = z5;
                        final TextFieldColors textFieldColors111118 = textFieldColorsM10377l;
                        final Shape shape111119 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i3111111115) {
                                if ((i3111111115 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i3111111115, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z1111112, interactionSource, textFieldColors111118, shape111119, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function9 = null;
                    } else {
                        function9 = function8;
                    }
                    if (i17 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i19 != 0) {
                        function11 = null;
                    } else {
                        function11 = function5;
                    }
                    if (i21 != 0) {
                        function12 = null;
                    } else {
                        function12 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10374h111117 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                        i24 &= -113;
                        shape2 = shapeM10374h111117;
                    } else {
                        shape2 = shape;
                    }
                    i28 = i24;
                    if ((i5 & 4096) != 0) {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i28 &= -897;
                    } else {
                        i29 = i27;
                        composer2 = composerMo14944y;
                        textFieldColorsM10377l = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i24 = i28 & (-7169);
                    } else {
                        paddingValuesM10364n = paddingValues;
                        i24 = i28;
                    }
                    if (i25 != 0) {
                        final boolean z1111113 = z5;
                        final TextFieldColors textFieldColors111119 = textFieldColorsM10377l;
                        final Shape shape1111110 = shape2;
                        composer3 = composer2;
                        function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10383b(Composer composer4, int i3111111115) {
                                if ((i3111111115 & 3) == 2 && composer4.mo14921b()) {
                                    composer4.mo14930k();
                                    return;
                                }
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15078S(2147252344, i3111111115, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                                }
                                TextFieldDefaults.f14932a.m10367a(z2, z1111113, interactionSource, textFieldColors111119, shape1111110, 0.0f, 0.0f, composer4, 12582912, 96);
                                if (ComposerKt.m15069J()) {
                                    ComposerKt.m15077R();
                                }
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10383b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        }, composer3, 54);
                    } else {
                        composer3 = composer2;
                        function2M16516e = function7;
                    }
                }
                composer3.mo14903F();
                if (ComposerKt.m15069J()) {
                    i30 = i29;
                    ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
                } else {
                    i30 = i29;
                }
                int i3111111115 = i30 << 3;
                int i3111111116 = i30 >> 9;
                int i3111111117 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i3111111115 & 896) | (i3111111115 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i3111111116) | (458752 & i3111111116) | (i3111111116 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3111111117 & 7168) | (i3111111117 & 57344) | ((i24 << 3) & 458752));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10377l;
                paddingValues2 = paddingValuesM10364n;
                function13 = function2M16516e;
                z6 = z5;
                function14 = function9;
                function15 = function10;
                function16 = function12;
                shape3 = shape2;
            }
            scopeUpdateScopeMo14898A = composer3.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Function2 function1111 = function11;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10384b(Composer composer4, int i3111111118) {
                        this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function1111, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10384b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i24 |= 24576;
        if ((i5 & 32768) != 0) {
            i24 |= 196608;
        } else if ((i4 & 196608) == 0) {
            if (composerMo14944y.mo14935p(this)) {
                i26 = 131072;
            } else {
                i26 = 65536;
            }
            i24 |= i26;
        }
        i27 = i6;
        if ((i6 & 306783379) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    function9 = null;
                } else {
                    function9 = function8;
                }
                if (i17 != 0) {
                    function10 = null;
                } else {
                    function10 = function4;
                }
                if (i19 != 0) {
                    function11 = null;
                } else {
                    function11 = function5;
                }
                if (i21 != 0) {
                    function12 = null;
                } else {
                    function12 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    Shape shapeM10374h111118 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                    i24 &= -113;
                    shape2 = shapeM10374h111118;
                } else {
                    shape2 = shape;
                }
                i28 = i24;
                if ((i5 & 4096) != 0) {
                    i29 = i27;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i28 &= -897;
                } else {
                    i29 = i27;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = textFieldColors;
                }
                if ((i5 & Segment.SIZE) != 0) {
                    paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i24 = i28 & (-7169);
                } else {
                    paddingValuesM10364n = paddingValues;
                    i24 = i28;
                }
                if (i25 != 0) {
                    final boolean z1111114 = z5;
                    final TextFieldColors textFieldColors1111110 = textFieldColorsM10377l;
                    final Shape shape1111111 = shape2;
                    composer3 = composer2;
                    function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10383b(Composer composer4, int i3111111118) {
                            if ((i3111111118 & 3) == 2 && composer4.mo14921b()) {
                                composer4.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2147252344, i3111111118, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                            }
                            TextFieldDefaults.f14932a.m10367a(z2, z1111114, interactionSource, textFieldColors1111110, shape1111111, 0.0f, 0.0f, composer4, 12582912, 96);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10383b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54);
                } else {
                    composer3 = composer2;
                    function2M16516e = function7;
                }
            } else {
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    function9 = null;
                } else {
                    function9 = function8;
                }
                if (i17 != 0) {
                    function10 = null;
                } else {
                    function10 = function4;
                }
                if (i19 != 0) {
                    function11 = null;
                } else {
                    function11 = function5;
                }
                if (i21 != 0) {
                    function12 = null;
                } else {
                    function12 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    Shape shapeM10374h111119 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                    i24 &= -113;
                    shape2 = shapeM10374h111119;
                } else {
                    shape2 = shape;
                }
                i28 = i24;
                if ((i5 & 4096) != 0) {
                    i29 = i27;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i28 &= -897;
                } else {
                    i29 = i27;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = textFieldColors;
                }
                if ((i5 & Segment.SIZE) != 0) {
                    paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i24 = i28 & (-7169);
                } else {
                    paddingValuesM10364n = paddingValues;
                    i24 = i28;
                }
                if (i25 != 0) {
                    final boolean z1111115 = z5;
                    final TextFieldColors textFieldColors1111111 = textFieldColorsM10377l;
                    final Shape shape1111112 = shape2;
                    composer3 = composer2;
                    function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10383b(Composer composer4, int i3111111118) {
                            if ((i3111111118 & 3) == 2 && composer4.mo14921b()) {
                                composer4.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2147252344, i3111111118, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                            }
                            TextFieldDefaults.f14932a.m10367a(z2, z1111115, interactionSource, textFieldColors1111111, shape1111112, 0.0f, 0.0f, composer4, 12582912, 96);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10383b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54);
                } else {
                    composer3 = composer2;
                    function2M16516e = function7;
                }
            }
            composer3.mo14903F();
            if (ComposerKt.m15069J()) {
                i30 = i29;
                ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
            } else {
                i30 = i29;
            }
            int i3111111118 = i30 << 3;
            int i3111111119 = i30 >> 9;
            int i31111111110 = i24 << 6;
            TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i3111111118 & 896) | (i3111111118 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i3111111119) | (458752 & i3111111119) | (i3111111119 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i31111111110 & 7168) | (i31111111110 & 57344) | ((i24 << 3) & 458752));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            textFieldColors2 = textFieldColorsM10377l;
            paddingValues2 = paddingValuesM10364n;
            function13 = function2M16516e;
            z6 = z5;
            function14 = function9;
            function15 = function10;
            function16 = function12;
            shape3 = shape2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    function9 = null;
                } else {
                    function9 = function8;
                }
                if (i17 != 0) {
                    function10 = null;
                } else {
                    function10 = function4;
                }
                if (i19 != 0) {
                    function11 = null;
                } else {
                    function11 = function5;
                }
                if (i21 != 0) {
                    function12 = null;
                } else {
                    function12 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    Shape shapeM10374h1111110 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                    i24 &= -113;
                    shape2 = shapeM10374h1111110;
                } else {
                    shape2 = shape;
                }
                i28 = i24;
                if ((i5 & 4096) != 0) {
                    i29 = i27;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i28 &= -897;
                } else {
                    i29 = i27;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = textFieldColors;
                }
                if ((i5 & Segment.SIZE) != 0) {
                    paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i24 = i28 & (-7169);
                } else {
                    paddingValuesM10364n = paddingValues;
                    i24 = i28;
                }
                if (i25 != 0) {
                    final boolean z1111116 = z5;
                    final TextFieldColors textFieldColors1111112 = textFieldColorsM10377l;
                    final Shape shape1111113 = shape2;
                    composer3 = composer2;
                    function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10383b(Composer composer4, int i31111111111) {
                            if ((i31111111111 & 3) == 2 && composer4.mo14921b()) {
                                composer4.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2147252344, i31111111111, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                            }
                            TextFieldDefaults.f14932a.m10367a(z2, z1111116, interactionSource, textFieldColors1111112, shape1111113, 0.0f, 0.0f, composer4, 12582912, 96);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10383b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54);
                } else {
                    composer3 = composer2;
                    function2M16516e = function7;
                }
            } else {
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    function9 = null;
                } else {
                    function9 = function8;
                }
                if (i17 != 0) {
                    function10 = null;
                } else {
                    function10 = function4;
                }
                if (i19 != 0) {
                    function11 = null;
                } else {
                    function11 = function5;
                }
                if (i21 != 0) {
                    function12 = null;
                } else {
                    function12 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    Shape shapeM10374h1111111 = m10374h(composerMo14944y, (i24 >> 15) & 14);
                    i24 &= -113;
                    shape2 = shapeM10374h1111111;
                } else {
                    shape2 = shape;
                }
                i28 = i24;
                if ((i5 & 4096) != 0) {
                    i29 = i27;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = m10377l(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i28 &= -897;
                } else {
                    i29 = i27;
                    composer2 = composerMo14944y;
                    textFieldColorsM10377l = textFieldColors;
                }
                if ((i5 & Segment.SIZE) != 0) {
                    paddingValuesM10364n = m10364n(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i24 = i28 & (-7169);
                } else {
                    paddingValuesM10364n = paddingValues;
                    i24 = i28;
                }
                if (i25 != 0) {
                    final boolean z1111117 = z5;
                    final TextFieldColors textFieldColors1111113 = textFieldColorsM10377l;
                    final Shape shape1111114 = shape2;
                    composer3 = composer2;
                    function2M16516e = ComposableLambdaKt.m16516e(2147252344, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10383b(Composer composer4, int i31111111111) {
                            if ((i31111111111 & 3) == 2 && composer4.mo14921b()) {
                                composer4.mo14930k();
                                return;
                            }
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15078S(2147252344, i31111111111, -1, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox.<anonymous> (TextFieldDefaults.kt:673)");
                            }
                            TextFieldDefaults.f14932a.m10367a(z2, z1111117, interactionSource, textFieldColors1111113, shape1111114, 0.0f, 0.0f, composer4, 12582912, 96);
                            if (ComposerKt.m15069J()) {
                                ComposerKt.m15077R();
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10383b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    }, composer3, 54);
                } else {
                    composer3 = composer2;
                    function2M16516e = function7;
                }
            }
            composer3.mo14903F();
            if (ComposerKt.m15069J()) {
                i30 = i29;
                ComposerKt.m15078S(-920823490, i30, i24, "androidx.compose.material.TextFieldDefaults.OutlinedTextFieldDecorationBox (TextFieldDefaults.kt:675)");
            } else {
                i30 = i29;
            }
            int i31111111111 = i30 << 3;
            int i31111111112 = i30 >> 9;
            int i31111111113 = i24 << 6;
            TextFieldImplKt.m10394a(TextFieldType.Outlined, str, function2, visualTransformation, function9, function10, function11, function12, z3, z2, z5, interactionSource, paddingValuesM10364n, shape2, textFieldColorsM10377l, function2M16516e, composer3, (i31111111111 & 896) | (i31111111111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i30 >> 3) & 7168) | (57344 & i31111111112) | (458752 & i31111111112) | (i31111111112 & 3670016) | ((i24 << 21) & 29360128) | ((i30 << 15) & 234881024) | ((i30 << 21) & 1879048192), ((i30 >> 18) & 14) | ((i30 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i31111111113 & 7168) | (i31111111113 & 57344) | ((i24 << 3) & 458752));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            textFieldColors2 = textFieldColorsM10377l;
            paddingValues2 = paddingValuesM10364n;
            function13 = function2M16516e;
            z6 = z5;
            function14 = function9;
            function15 = function10;
            function16 = function12;
            shape3 = shape2;
        }
        scopeUpdateScopeMo14898A = composer3.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Function2 function1112 = function11;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$OutlinedTextFieldDecorationBox$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10384b(Composer composer4, int i31111111114) {
                    this.f14952g.m10369c(str, function2, z2, z3, visualTransformation, interactionSource, z6, function14, function15, function1112, function16, shape3, textFieldColors2, paddingValues2, function13, composer4, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10384b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0128  */
    /* JADX WARN: Code duplicated, block: B:103:0x012e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0131  */
    /* JADX WARN: Code duplicated, block: B:108:0x0139  */
    /* JADX WARN: Code duplicated, block: B:109:0x013e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0144  */
    /* JADX WARN: Code duplicated, block: B:113:0x014a  */
    /* JADX WARN: Code duplicated, block: B:114:0x014d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0152  */
    /* JADX WARN: Code duplicated, block: B:119:0x0158  */
    /* JADX WARN: Code duplicated, block: B:121:0x015c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0167 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x016e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0174  */
    /* JADX WARN: Code duplicated, block: B:132:0x0178  */
    /* JADX WARN: Code duplicated, block: B:135:0x0183 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x018c  */
    /* JADX WARN: Code duplicated, block: B:142:0x0193  */
    /* JADX WARN: Code duplicated, block: B:144:0x0197  */
    /* JADX WARN: Code duplicated, block: B:146:0x019b  */
    /* JADX WARN: Code duplicated, block: B:148:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:152:0x01af  */
    /* JADX WARN: Code duplicated, block: B:158:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:160:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:170:0x0202 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x0204  */
    /* JADX WARN: Code duplicated, block: B:172:0x0208  */
    /* JADX WARN: Code duplicated, block: B:175:0x020d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0210  */
    /* JADX WARN: Code duplicated, block: B:178:0x0214  */
    /* JADX WARN: Code duplicated, block: B:179:0x0217  */
    /* JADX WARN: Code duplicated, block: B:181:0x021b  */
    /* JADX WARN: Code duplicated, block: B:182:0x021e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0222  */
    /* JADX WARN: Code duplicated, block: B:185:0x0225  */
    /* JADX WARN: Code duplicated, block: B:188:0x022b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0276  */
    /* JADX WARN: Code duplicated, block: B:192:0x0284 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x0286  */
    /* JADX WARN: Code duplicated, block: B:194:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:196:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:199:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:200:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:203:0x0326  */
    /* JADX WARN: Code duplicated, block: B:207:0x033d  */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x0104  */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:0x0113  */
    /* JADX WARN: Code duplicated, block: B:98:0x011d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0122  */
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m10370d(final String str, final Function2 function2, final boolean z2, final boolean z3, final VisualTransformation visualTransformation, final InteractionSource interactionSource, boolean z4, Function2 function3, Function2 function4, Function2 function5, Function2 function6, TextFieldColors textFieldColors, PaddingValues paddingValues, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Function2 function7;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z5;
        Function2 function8;
        Function2 function9;
        Function2 function10;
        Function2 function11;
        int i23;
        Composer composer2;
        TextFieldColors textFieldColorsM10379o;
        PaddingValues paddingValues2;
        TextFieldColors textFieldColors2;
        PaddingValues paddingValuesM10365q;
        int i24;
        Composer composer3;
        final TextFieldColors textFieldColors3;
        final PaddingValues paddingValues3;
        final boolean z6;
        final Function2 function12;
        final Function2 function13;
        final Function2 function14;
        final Function2 function15;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(1171040065);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i5 & 4) == 0) {
            if ((i3 & 384) == 0) {
                i6 |= composerMo14944y.mo14938s(z2) ? 256 : 128;
            }
            if ((i5 & 8) != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i7 = C13781a.f101803n;
                    } else {
                        i7 = 1024;
                    }
                    i6 |= i7;
                }
                if ((i5 & 16) != 0) {
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14935p(visualTransformation)) {
                            i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i8 = Segment.SIZE;
                        }
                        i6 |= i8;
                    }
                    if ((i5 & 32) != 0) {
                        i6 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(interactionSource)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i6 |= i9;
                    }
                    i10 = i5 & 64;
                    if (i10 != 0) {
                        i6 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z4)) {
                            i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i11 = 524288;
                        }
                        i6 |= i11;
                    }
                    i12 = i5 & 128;
                    if (i12 != 0) {
                        i6 |= 12582912;
                        function7 = function3;
                    } else {
                        function7 = function3;
                        if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14911N(function7)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i6 |= i13;
                        }
                    }
                    i14 = i5 & 256;
                    if (i14 != 0) {
                        i6 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i6 |= i15;
                    }
                    i16 = i5 & 512;
                    if (i16 != 0) {
                        i6 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function5)) {
                            i17 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i17 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i17;
                    }
                    i18 = i5 & 1024;
                    if (i18 != 0) {
                        i19 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i19 = i4 | i20;
                    } else {
                        i19 = i4;
                    }
                    if ((i4 & 48) != 0) {
                        i19 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 16 : 32;
                    }
                    if ((i4 & 384) != 0) {
                        i19 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(paddingValues)) ? 128 : 256;
                    }
                    i21 = i19;
                    if ((i5 & Segment.SIZE) != 0) {
                        i21 |= 3072;
                    } else if ((i4 & 3072) == 0) {
                        i21 |= composerMo14944y.mo14935p(this) ? C13781a.f101803n : 1024;
                    }
                    i22 = i21;
                    if ((306783379 & i6) != 306783378 && (i22 & 1171) == 1170 && composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14930k();
                        z6 = z4;
                        function13 = function4;
                        function14 = function5;
                        textFieldColors3 = textFieldColors;
                        paddingValues3 = paddingValues;
                        function12 = function7;
                        composer3 = composerMo14944y;
                        function15 = function6;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i10 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i12 != 0) {
                                function8 = null;
                            } else {
                                function8 = function7;
                            }
                            if (i14 != 0) {
                                function9 = null;
                            } else {
                                function9 = function4;
                            }
                            if (i16 != 0) {
                                function10 = null;
                            } else {
                                function10 = function5;
                            }
                            if (i18 != 0) {
                                function11 = null;
                            } else {
                                function11 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                composer2 = composerMo14944y;
                                i23 = i6;
                                textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i22 &= -113;
                            } else {
                                i23 = i6;
                                composer2 = composerMo14944y;
                                textFieldColorsM10379o = textFieldColors;
                            }
                            if ((i5 & 4096) != 0) {
                                if (function8 == null) {
                                    paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i22 &= -897;
                                textFieldColors2 = textFieldColorsM10379o;
                                paddingValues2 = paddingValuesM10365q;
                            } else {
                                paddingValues2 = paddingValues;
                                textFieldColors2 = textFieldColorsM10379o;
                            }
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i5 & C13781a.f101803n) != 0) {
                                i22 &= -113;
                            }
                            if ((i5 & 4096) != 0) {
                                i22 &= -897;
                            }
                            z5 = z4;
                            function9 = function4;
                            function10 = function5;
                            function11 = function6;
                            textFieldColors2 = textFieldColors;
                            paddingValues2 = paddingValues;
                            i23 = i6;
                            function8 = function7;
                            composer2 = composerMo14944y;
                        }
                        composer2.mo14903F();
                        if (ComposerKt.m15069J()) {
                            i24 = i23;
                            ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                        } else {
                            i24 = i23;
                        }
                        Composer composer4 = composer2;
                        int i25 = i22 << 3;
                        composer3 = composer4;
                        m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer4, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i25 & 896) | (i25 & 7168) | (i25 & 57344), 0);
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        textFieldColors3 = textFieldColors2;
                        paddingValues3 = paddingValues2;
                        z6 = z5;
                        function12 = function8;
                        function13 = function9;
                        function14 = function10;
                        function15 = function11;
                    }
                    scopeUpdateScopeMo14898A = composer3.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10388b(Composer composer5, int i26) {
                                this.f15011g.m10370d(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function14, function15, textFieldColors3, paddingValues3, composer5, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10388b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 24576;
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i6 |= i9;
                }
                i10 = i5 & 64;
                if (i10 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 128;
                if (i12 != 0) {
                    i6 |= 12582912;
                    function7 = function3;
                } else {
                    function7 = function3;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function7)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i6 |= i13;
                    }
                }
                i14 = i5 & 256;
                if (i14 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 512;
                if (i16 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i17 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i17 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 1024;
                if (i18 != 0) {
                    i19 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i4 | i20;
                } else {
                    i19 = i4;
                }
                if ((i4 & 48) != 0) {
                    i19 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 16 : 32;
                }
                if ((i4 & 384) != 0) {
                    i19 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(paddingValues)) ? 128 : 256;
                }
                i21 = i19;
                if ((i5 & Segment.SIZE) != 0) {
                    i21 |= 3072;
                } else if ((i4 & 3072) == 0) {
                    i21 |= composerMo14944y.mo14935p(this) ? C13781a.f101803n : 1024;
                }
                i22 = i21;
                if ((306783379 & i6) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i12 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i14 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i16 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i18 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            composer2 = composerMo14944y;
                            i23 = i6;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i22 &= -113;
                        } else {
                            i23 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i22 &= -897;
                            textFieldColors2 = textFieldColorsM10379o;
                            paddingValues2 = paddingValuesM10365q;
                        } else {
                            paddingValues2 = paddingValues;
                            textFieldColors2 = textFieldColorsM10379o;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i12 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i14 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i16 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i18 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            composer2 = composerMo14944y;
                            i23 = i6;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i22 &= -113;
                        } else {
                            i23 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i22 &= -897;
                            textFieldColors2 = textFieldColorsM10379o;
                            paddingValues2 = paddingValuesM10365q;
                        } else {
                            paddingValues2 = paddingValues;
                            textFieldColors2 = textFieldColorsM10379o;
                        }
                    }
                    composer2.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i24 = i23;
                        ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                    } else {
                        i24 = i23;
                    }
                    Composer composer5 = composer2;
                    int i26 = i22 << 3;
                    composer3 = composer5;
                    m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer5, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i26 & 896) | (i26 & 7168) | (i26 & 57344), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors3 = textFieldColors2;
                    paddingValues3 = paddingValues2;
                    z6 = z5;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    function15 = function11;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i12 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i14 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i16 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i18 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            composer2 = composerMo14944y;
                            i23 = i6;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i22 &= -113;
                        } else {
                            i23 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i22 &= -897;
                            textFieldColors2 = textFieldColorsM10379o;
                            paddingValues2 = paddingValuesM10365q;
                        } else {
                            paddingValues2 = paddingValues;
                            textFieldColors2 = textFieldColorsM10379o;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i12 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i14 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i16 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i18 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            composer2 = composerMo14944y;
                            i23 = i6;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i22 &= -113;
                        } else {
                            i23 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i22 &= -897;
                            textFieldColors2 = textFieldColorsM10379o;
                            paddingValues2 = paddingValuesM10365q;
                        } else {
                            paddingValues2 = paddingValues;
                            textFieldColors2 = textFieldColorsM10379o;
                        }
                    }
                    composer2.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i24 = i23;
                        ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                    } else {
                        i24 = i23;
                    }
                    Composer composer6 = composer2;
                    int i27 = i22 << 3;
                    composer3 = composer6;
                    m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer6, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i27 & 896) | (i27 & 7168) | (i27 & 57344), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors3 = textFieldColors2;
                    paddingValues3 = paddingValues2;
                    z6 = z5;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    function15 = function11;
                }
                scopeUpdateScopeMo14898A = composer3.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10388b(Composer composer7, int i28) {
                            this.f15011g.m10370d(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function14, function15, textFieldColors3, paddingValues3, composer7, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10388b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            if ((i5 & 16) != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(visualTransformation)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i6 |= i8;
                }
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i6 |= i9;
                }
                i10 = i5 & 64;
                if (i10 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 128;
                if (i12 != 0) {
                    i6 |= 12582912;
                    function7 = function3;
                } else {
                    function7 = function3;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function7)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i6 |= i13;
                    }
                }
                i14 = i5 & 256;
                if (i14 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 512;
                if (i16 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i17 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i17 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 1024;
                if (i18 != 0) {
                    i19 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i4 | i20;
                } else {
                    i19 = i4;
                }
                if ((i4 & 48) != 0) {
                    i19 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 16 : 32;
                }
                if ((i4 & 384) != 0) {
                    i19 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(paddingValues)) ? 128 : 256;
                }
                i21 = i19;
                if ((i5 & Segment.SIZE) != 0) {
                    i21 |= 3072;
                } else if ((i4 & 3072) == 0) {
                    i21 |= composerMo14944y.mo14935p(this) ? C13781a.f101803n : 1024;
                }
                i22 = i21;
                if ((306783379 & i6) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i12 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i14 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i16 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i18 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            composer2 = composerMo14944y;
                            i23 = i6;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i22 &= -113;
                        } else {
                            i23 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i22 &= -897;
                            textFieldColors2 = textFieldColorsM10379o;
                            paddingValues2 = paddingValuesM10365q;
                        } else {
                            paddingValues2 = paddingValues;
                            textFieldColors2 = textFieldColorsM10379o;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i12 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i14 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i16 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i18 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            composer2 = composerMo14944y;
                            i23 = i6;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i22 &= -113;
                        } else {
                            i23 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i22 &= -897;
                            textFieldColors2 = textFieldColorsM10379o;
                            paddingValues2 = paddingValuesM10365q;
                        } else {
                            paddingValues2 = paddingValues;
                            textFieldColors2 = textFieldColorsM10379o;
                        }
                    }
                    composer2.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i24 = i23;
                        ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                    } else {
                        i24 = i23;
                    }
                    Composer composer7 = composer2;
                    int i28 = i22 << 3;
                    composer3 = composer7;
                    m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer7, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i28 & 896) | (i28 & 7168) | (i28 & 57344), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors3 = textFieldColors2;
                    paddingValues3 = paddingValues2;
                    z6 = z5;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    function15 = function11;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i12 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i14 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i16 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i18 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            composer2 = composerMo14944y;
                            i23 = i6;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i22 &= -113;
                        } else {
                            i23 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i22 &= -897;
                            textFieldColors2 = textFieldColorsM10379o;
                            paddingValues2 = paddingValuesM10365q;
                        } else {
                            paddingValues2 = paddingValues;
                            textFieldColors2 = textFieldColorsM10379o;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i12 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i14 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i16 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i18 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            composer2 = composerMo14944y;
                            i23 = i6;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i22 &= -113;
                        } else {
                            i23 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i22 &= -897;
                            textFieldColors2 = textFieldColorsM10379o;
                            paddingValues2 = paddingValuesM10365q;
                        } else {
                            paddingValues2 = paddingValues;
                            textFieldColors2 = textFieldColorsM10379o;
                        }
                    }
                    composer2.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i24 = i23;
                        ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                    } else {
                        i24 = i23;
                    }
                    Composer composer8 = composer2;
                    int i29 = i22 << 3;
                    composer3 = composer8;
                    m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer8, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i29 & 896) | (i29 & 7168) | (i29 & 57344), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors3 = textFieldColors2;
                    paddingValues3 = paddingValues2;
                    z6 = z5;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    function15 = function11;
                }
                scopeUpdateScopeMo14898A = composer3.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10388b(Composer composer9, int i210) {
                            this.f15011g.m10370d(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function14, function15, textFieldColors3, paddingValues3, composer9, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10388b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i6 |= i9;
            }
            i10 = i5 & 64;
            if (i10 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i6 |= i11;
            }
            i12 = i5 & 128;
            if (i12 != 0) {
                i6 |= 12582912;
                function7 = function3;
            } else {
                function7 = function3;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function7)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i6 |= i13;
                }
            }
            i14 = i5 & 256;
            if (i14 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i6 |= i15;
            }
            i16 = i5 & 512;
            if (i16 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i17 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i17 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i17;
            }
            i18 = i5 & 1024;
            if (i18 != 0) {
                i19 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i4 | i20;
            } else {
                i19 = i4;
            }
            if ((i4 & 48) != 0) {
                i19 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 16 : 32;
            }
            if ((i4 & 384) != 0) {
                i19 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(paddingValues)) ? 128 : 256;
            }
            i21 = i19;
            if ((i5 & Segment.SIZE) != 0) {
                i21 |= 3072;
            } else if ((i4 & 3072) == 0) {
                i21 |= composerMo14944y.mo14935p(this) ? C13781a.f101803n : 1024;
            }
            i22 = i21;
            if ((306783379 & i6) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i12 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i14 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i16 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i18 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        composer2 = composerMo14944y;
                        i23 = i6;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i22 &= -113;
                    } else {
                        i23 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i22 &= -897;
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                    } else {
                        paddingValues2 = paddingValues;
                        textFieldColors2 = textFieldColorsM10379o;
                    }
                } else {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i12 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i14 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i16 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i18 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        composer2 = composerMo14944y;
                        i23 = i6;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i22 &= -113;
                    } else {
                        i23 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i22 &= -897;
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                    } else {
                        paddingValues2 = paddingValues;
                        textFieldColors2 = textFieldColorsM10379o;
                    }
                }
                composer2.mo14903F();
                if (ComposerKt.m15069J()) {
                    i24 = i23;
                    ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                } else {
                    i24 = i23;
                }
                Composer composer9 = composer2;
                int i210 = i22 << 3;
                composer3 = composer9;
                m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer9, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i210 & 896) | (i210 & 7168) | (i210 & 57344), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors3 = textFieldColors2;
                paddingValues3 = paddingValues2;
                z6 = z5;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                function15 = function11;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i12 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i14 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i16 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i18 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        composer2 = composerMo14944y;
                        i23 = i6;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i22 &= -113;
                    } else {
                        i23 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i22 &= -897;
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                    } else {
                        paddingValues2 = paddingValues;
                        textFieldColors2 = textFieldColorsM10379o;
                    }
                } else {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i12 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i14 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i16 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i18 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        composer2 = composerMo14944y;
                        i23 = i6;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i22 &= -113;
                    } else {
                        i23 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i22 &= -897;
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                    } else {
                        paddingValues2 = paddingValues;
                        textFieldColors2 = textFieldColorsM10379o;
                    }
                }
                composer2.mo14903F();
                if (ComposerKt.m15069J()) {
                    i24 = i23;
                    ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                } else {
                    i24 = i23;
                }
                Composer composer10 = composer2;
                int i211 = i22 << 3;
                composer3 = composer10;
                m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer10, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i211 & 896) | (i211 & 7168) | (i211 & 57344), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors3 = textFieldColors2;
                paddingValues3 = paddingValues2;
                z6 = z5;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                function15 = function11;
            }
            scopeUpdateScopeMo14898A = composer3.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10388b(Composer composer11, int i212) {
                        this.f15011g.m10370d(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function14, function15, textFieldColors3, paddingValues3, composer11, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10388b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        if ((i5 & 8) != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i7 = C13781a.f101803n;
                } else {
                    i7 = 1024;
                }
                i6 |= i7;
            }
            if ((i5 & 16) != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(visualTransformation)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = Segment.SIZE;
                    }
                    i6 |= i8;
                }
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i6 |= i9;
                }
                i10 = i5 & 64;
                if (i10 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i11 = 524288;
                    }
                    i6 |= i11;
                }
                i12 = i5 & 128;
                if (i12 != 0) {
                    i6 |= 12582912;
                    function7 = function3;
                } else {
                    function7 = function3;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function7)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i6 |= i13;
                    }
                }
                i14 = i5 & 256;
                if (i14 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i6 |= i15;
                }
                i16 = i5 & 512;
                if (i16 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i17 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i17 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i17;
                }
                i18 = i5 & 1024;
                if (i18 != 0) {
                    i19 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i4 | i20;
                } else {
                    i19 = i4;
                }
                if ((i4 & 48) != 0) {
                    i19 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 16 : 32;
                }
                if ((i4 & 384) != 0) {
                    i19 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(paddingValues)) ? 128 : 256;
                }
                i21 = i19;
                if ((i5 & Segment.SIZE) != 0) {
                    i21 |= 3072;
                } else if ((i4 & 3072) == 0) {
                    i21 |= composerMo14944y.mo14935p(this) ? C13781a.f101803n : 1024;
                }
                i22 = i21;
                if ((306783379 & i6) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i12 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i14 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i16 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i18 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            composer2 = composerMo14944y;
                            i23 = i6;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i22 &= -113;
                        } else {
                            i23 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i22 &= -897;
                            textFieldColors2 = textFieldColorsM10379o;
                            paddingValues2 = paddingValuesM10365q;
                        } else {
                            paddingValues2 = paddingValues;
                            textFieldColors2 = textFieldColorsM10379o;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i12 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i14 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i16 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i18 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            composer2 = composerMo14944y;
                            i23 = i6;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i22 &= -113;
                        } else {
                            i23 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i22 &= -897;
                            textFieldColors2 = textFieldColorsM10379o;
                            paddingValues2 = paddingValuesM10365q;
                        } else {
                            paddingValues2 = paddingValues;
                            textFieldColors2 = textFieldColorsM10379o;
                        }
                    }
                    composer2.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i24 = i23;
                        ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                    } else {
                        i24 = i23;
                    }
                    Composer composer11 = composer2;
                    int i212 = i22 << 3;
                    composer3 = composer11;
                    m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer11, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i212 & 896) | (i212 & 7168) | (i212 & 57344), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors3 = textFieldColors2;
                    paddingValues3 = paddingValues2;
                    z6 = z5;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    function15 = function11;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i12 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i14 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i16 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i18 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            composer2 = composerMo14944y;
                            i23 = i6;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i22 &= -113;
                        } else {
                            i23 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i22 &= -897;
                            textFieldColors2 = textFieldColorsM10379o;
                            paddingValues2 = paddingValuesM10365q;
                        } else {
                            paddingValues2 = paddingValues;
                            textFieldColors2 = textFieldColorsM10379o;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i12 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i14 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i16 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i18 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            composer2 = composerMo14944y;
                            i23 = i6;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i22 &= -113;
                        } else {
                            i23 = i6;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & 4096) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i22 &= -897;
                            textFieldColors2 = textFieldColorsM10379o;
                            paddingValues2 = paddingValuesM10365q;
                        } else {
                            paddingValues2 = paddingValues;
                            textFieldColors2 = textFieldColorsM10379o;
                        }
                    }
                    composer2.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i24 = i23;
                        ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                    } else {
                        i24 = i23;
                    }
                    Composer composer12 = composer2;
                    int i213 = i22 << 3;
                    composer3 = composer12;
                    m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer12, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i213 & 896) | (i213 & 7168) | (i213 & 57344), 0);
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors3 = textFieldColors2;
                    paddingValues3 = paddingValues2;
                    z6 = z5;
                    function12 = function8;
                    function13 = function9;
                    function14 = function10;
                    function15 = function11;
                }
                scopeUpdateScopeMo14898A = composer3.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10388b(Composer composer13, int i214) {
                            this.f15011g.m10370d(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function14, function15, textFieldColors3, paddingValues3, composer13, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10388b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i6 |= i9;
            }
            i10 = i5 & 64;
            if (i10 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i6 |= i11;
            }
            i12 = i5 & 128;
            if (i12 != 0) {
                i6 |= 12582912;
                function7 = function3;
            } else {
                function7 = function3;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function7)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i6 |= i13;
                }
            }
            i14 = i5 & 256;
            if (i14 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i6 |= i15;
            }
            i16 = i5 & 512;
            if (i16 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i17 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i17 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i17;
            }
            i18 = i5 & 1024;
            if (i18 != 0) {
                i19 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i4 | i20;
            } else {
                i19 = i4;
            }
            if ((i4 & 48) != 0) {
                i19 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 16 : 32;
            }
            if ((i4 & 384) != 0) {
                i19 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(paddingValues)) ? 128 : 256;
            }
            i21 = i19;
            if ((i5 & Segment.SIZE) != 0) {
                i21 |= 3072;
            } else if ((i4 & 3072) == 0) {
                i21 |= composerMo14944y.mo14935p(this) ? C13781a.f101803n : 1024;
            }
            i22 = i21;
            if ((306783379 & i6) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i12 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i14 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i16 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i18 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        composer2 = composerMo14944y;
                        i23 = i6;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i22 &= -113;
                    } else {
                        i23 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i22 &= -897;
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                    } else {
                        paddingValues2 = paddingValues;
                        textFieldColors2 = textFieldColorsM10379o;
                    }
                } else {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i12 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i14 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i16 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i18 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        composer2 = composerMo14944y;
                        i23 = i6;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i22 &= -113;
                    } else {
                        i23 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i22 &= -897;
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                    } else {
                        paddingValues2 = paddingValues;
                        textFieldColors2 = textFieldColorsM10379o;
                    }
                }
                composer2.mo14903F();
                if (ComposerKt.m15069J()) {
                    i24 = i23;
                    ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                } else {
                    i24 = i23;
                }
                Composer composer13 = composer2;
                int i214 = i22 << 3;
                composer3 = composer13;
                m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer13, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i214 & 896) | (i214 & 7168) | (i214 & 57344), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors3 = textFieldColors2;
                paddingValues3 = paddingValues2;
                z6 = z5;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                function15 = function11;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i12 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i14 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i16 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i18 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        composer2 = composerMo14944y;
                        i23 = i6;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i22 &= -113;
                    } else {
                        i23 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i22 &= -897;
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                    } else {
                        paddingValues2 = paddingValues;
                        textFieldColors2 = textFieldColorsM10379o;
                    }
                } else {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i12 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i14 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i16 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i18 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        composer2 = composerMo14944y;
                        i23 = i6;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i22 &= -113;
                    } else {
                        i23 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i22 &= -897;
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                    } else {
                        paddingValues2 = paddingValues;
                        textFieldColors2 = textFieldColorsM10379o;
                    }
                }
                composer2.mo14903F();
                if (ComposerKt.m15069J()) {
                    i24 = i23;
                    ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                } else {
                    i24 = i23;
                }
                Composer composer14 = composer2;
                int i215 = i22 << 3;
                composer3 = composer14;
                m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer14, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i215 & 896) | (i215 & 7168) | (i215 & 57344), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors3 = textFieldColors2;
                paddingValues3 = paddingValues2;
                z6 = z5;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                function15 = function11;
            }
            scopeUpdateScopeMo14898A = composer3.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10388b(Composer composer15, int i216) {
                        this.f15011g.m10370d(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function14, function15, textFieldColors3, paddingValues3, composer15, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10388b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        if ((i5 & 16) != 0) {
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(visualTransformation)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = Segment.SIZE;
                }
                i6 |= i8;
            }
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i6 |= i9;
            }
            i10 = i5 & 64;
            if (i10 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i11 = 524288;
                }
                i6 |= i11;
            }
            i12 = i5 & 128;
            if (i12 != 0) {
                i6 |= 12582912;
                function7 = function3;
            } else {
                function7 = function3;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function7)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i6 |= i13;
                }
            }
            i14 = i5 & 256;
            if (i14 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i6 |= i15;
            }
            i16 = i5 & 512;
            if (i16 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i17 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i17 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i17;
            }
            i18 = i5 & 1024;
            if (i18 != 0) {
                i19 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i4 | i20;
            } else {
                i19 = i4;
            }
            if ((i4 & 48) != 0) {
                i19 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 16 : 32;
            }
            if ((i4 & 384) != 0) {
                i19 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(paddingValues)) ? 128 : 256;
            }
            i21 = i19;
            if ((i5 & Segment.SIZE) != 0) {
                i21 |= 3072;
            } else if ((i4 & 3072) == 0) {
                i21 |= composerMo14944y.mo14935p(this) ? C13781a.f101803n : 1024;
            }
            i22 = i21;
            if ((306783379 & i6) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i12 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i14 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i16 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i18 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        composer2 = composerMo14944y;
                        i23 = i6;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i22 &= -113;
                    } else {
                        i23 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i22 &= -897;
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                    } else {
                        paddingValues2 = paddingValues;
                        textFieldColors2 = textFieldColorsM10379o;
                    }
                } else {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i12 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i14 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i16 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i18 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        composer2 = composerMo14944y;
                        i23 = i6;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i22 &= -113;
                    } else {
                        i23 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i22 &= -897;
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                    } else {
                        paddingValues2 = paddingValues;
                        textFieldColors2 = textFieldColorsM10379o;
                    }
                }
                composer2.mo14903F();
                if (ComposerKt.m15069J()) {
                    i24 = i23;
                    ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                } else {
                    i24 = i23;
                }
                Composer composer15 = composer2;
                int i216 = i22 << 3;
                composer3 = composer15;
                m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer15, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i216 & 896) | (i216 & 7168) | (i216 & 57344), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors3 = textFieldColors2;
                paddingValues3 = paddingValues2;
                z6 = z5;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                function15 = function11;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i12 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i14 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i16 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i18 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        composer2 = composerMo14944y;
                        i23 = i6;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i22 &= -113;
                    } else {
                        i23 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i22 &= -897;
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                    } else {
                        paddingValues2 = paddingValues;
                        textFieldColors2 = textFieldColorsM10379o;
                    }
                } else {
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i12 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i14 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i16 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i18 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        composer2 = composerMo14944y;
                        i23 = i6;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i22 &= -113;
                    } else {
                        i23 = i6;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & 4096) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i22 &= -897;
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                    } else {
                        paddingValues2 = paddingValues;
                        textFieldColors2 = textFieldColorsM10379o;
                    }
                }
                composer2.mo14903F();
                if (ComposerKt.m15069J()) {
                    i24 = i23;
                    ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
                } else {
                    i24 = i23;
                }
                Composer composer16 = composer2;
                int i217 = i22 << 3;
                composer3 = composer16;
                m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer16, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i217 & 896) | (i217 & 7168) | (i217 & 57344), 0);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors3 = textFieldColors2;
                paddingValues3 = paddingValues2;
                z6 = z5;
                function12 = function8;
                function13 = function9;
                function14 = function10;
                function15 = function11;
            }
            scopeUpdateScopeMo14898A = composer3.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10388b(Composer composer17, int i218) {
                        this.f15011g.m10370d(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function14, function15, textFieldColors3, paddingValues3, composer17, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10388b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        if ((i5 & 32) != 0) {
            i6 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14935p(interactionSource)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i6 |= i9;
        }
        i10 = i5 & 64;
        if (i10 != 0) {
            i6 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14938s(z4)) {
                i11 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i11 = 524288;
            }
            i6 |= i11;
        }
        i12 = i5 & 128;
        if (i12 != 0) {
            i6 |= 12582912;
            function7 = function3;
        } else {
            function7 = function3;
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function7)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i6 |= i13;
            }
        }
        i14 = i5 & 256;
        if (i14 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i6 |= i15;
        }
        i16 = i5 & 512;
        if (i16 != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14911N(function5)) {
                i17 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i17 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i17;
        }
        i18 = i5 & 1024;
        if (i18 != 0) {
            i19 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(function6)) {
                i20 = 4;
            } else {
                i20 = 2;
            }
            i19 = i4 | i20;
        } else {
            i19 = i4;
        }
        if ((i4 & 48) != 0) {
            i19 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 16 : 32;
        }
        if ((i4 & 384) != 0) {
            i19 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(paddingValues)) ? 128 : 256;
        }
        i21 = i19;
        if ((i5 & Segment.SIZE) != 0) {
            i21 |= 3072;
        } else if ((i4 & 3072) == 0) {
            i21 |= composerMo14944y.mo14935p(this) ? C13781a.f101803n : 1024;
        }
        i22 = i21;
        if ((306783379 & i6) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i12 != 0) {
                    function8 = null;
                } else {
                    function8 = function7;
                }
                if (i14 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i16 != 0) {
                    function10 = null;
                } else {
                    function10 = function5;
                }
                if (i18 != 0) {
                    function11 = null;
                } else {
                    function11 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    composer2 = composerMo14944y;
                    i23 = i6;
                    textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i22 &= -113;
                } else {
                    i23 = i6;
                    composer2 = composerMo14944y;
                    textFieldColorsM10379o = textFieldColors;
                }
                if ((i5 & 4096) != 0) {
                    if (function8 == null) {
                        paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    } else {
                        paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    }
                    i22 &= -897;
                    textFieldColors2 = textFieldColorsM10379o;
                    paddingValues2 = paddingValuesM10365q;
                } else {
                    paddingValues2 = paddingValues;
                    textFieldColors2 = textFieldColorsM10379o;
                }
            } else {
                if (i10 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i12 != 0) {
                    function8 = null;
                } else {
                    function8 = function7;
                }
                if (i14 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i16 != 0) {
                    function10 = null;
                } else {
                    function10 = function5;
                }
                if (i18 != 0) {
                    function11 = null;
                } else {
                    function11 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    composer2 = composerMo14944y;
                    i23 = i6;
                    textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i22 &= -113;
                } else {
                    i23 = i6;
                    composer2 = composerMo14944y;
                    textFieldColorsM10379o = textFieldColors;
                }
                if ((i5 & 4096) != 0) {
                    if (function8 == null) {
                        paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    } else {
                        paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    }
                    i22 &= -897;
                    textFieldColors2 = textFieldColorsM10379o;
                    paddingValues2 = paddingValuesM10365q;
                } else {
                    paddingValues2 = paddingValues;
                    textFieldColors2 = textFieldColorsM10379o;
                }
            }
            composer2.mo14903F();
            if (ComposerKt.m15069J()) {
                i24 = i23;
                ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
            } else {
                i24 = i23;
            }
            Composer composer17 = composer2;
            int i218 = i22 << 3;
            composer3 = composer17;
            m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer17, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i218 & 896) | (i218 & 7168) | (i218 & 57344), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            textFieldColors3 = textFieldColors2;
            paddingValues3 = paddingValues2;
            z6 = z5;
            function12 = function8;
            function13 = function9;
            function14 = function10;
            function15 = function11;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i10 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i12 != 0) {
                    function8 = null;
                } else {
                    function8 = function7;
                }
                if (i14 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i16 != 0) {
                    function10 = null;
                } else {
                    function10 = function5;
                }
                if (i18 != 0) {
                    function11 = null;
                } else {
                    function11 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    composer2 = composerMo14944y;
                    i23 = i6;
                    textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i22 &= -113;
                } else {
                    i23 = i6;
                    composer2 = composerMo14944y;
                    textFieldColorsM10379o = textFieldColors;
                }
                if ((i5 & 4096) != 0) {
                    if (function8 == null) {
                        paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    } else {
                        paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    }
                    i22 &= -897;
                    textFieldColors2 = textFieldColorsM10379o;
                    paddingValues2 = paddingValuesM10365q;
                } else {
                    paddingValues2 = paddingValues;
                    textFieldColors2 = textFieldColorsM10379o;
                }
            } else {
                if (i10 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i12 != 0) {
                    function8 = null;
                } else {
                    function8 = function7;
                }
                if (i14 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i16 != 0) {
                    function10 = null;
                } else {
                    function10 = function5;
                }
                if (i18 != 0) {
                    function11 = null;
                } else {
                    function11 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    composer2 = composerMo14944y;
                    i23 = i6;
                    textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i22 >> 6) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i22 &= -113;
                } else {
                    i23 = i6;
                    composer2 = composerMo14944y;
                    textFieldColorsM10379o = textFieldColors;
                }
                if ((i5 & 4096) != 0) {
                    if (function8 == null) {
                        paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    } else {
                        paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    }
                    i22 &= -897;
                    textFieldColors2 = textFieldColorsM10379o;
                    paddingValues2 = paddingValuesM10365q;
                } else {
                    paddingValues2 = paddingValues;
                    textFieldColors2 = textFieldColorsM10379o;
                }
            }
            composer2.mo14903F();
            if (ComposerKt.m15069J()) {
                i24 = i23;
                ComposerKt.m15078S(1171040065, i24, i22, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:721)");
            } else {
                i24 = i23;
            }
            Composer composer18 = composer2;
            int i219 = i22 << 3;
            composer3 = composer18;
            m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z5, function8, function9, function10, function11, m10375i(composer18, (i22 >> 9) & 14), textFieldColors2, paddingValues2, composer3, i24 & 2147483646, (i22 & 14) | (i219 & 896) | (i219 & 7168) | (i219 & 57344), 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            textFieldColors3 = textFieldColors2;
            paddingValues3 = paddingValues2;
            z6 = z5;
            function12 = function8;
            function13 = function9;
            function14 = function10;
            function15 = function11;
        }
        scopeUpdateScopeMo14898A = composer3.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10388b(Composer composer19, int i2110) {
                    this.f15011g.m10370d(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function14, function15, textFieldColors3, paddingValues3, composer19, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10388b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0132  */
    /* JADX WARN: Code duplicated, block: B:104:0x0135  */
    /* JADX WARN: Code duplicated, block: B:108:0x013d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0142  */
    /* JADX WARN: Code duplicated, block: B:111:0x0148  */
    /* JADX WARN: Code duplicated, block: B:113:0x014e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0151  */
    /* JADX WARN: Code duplicated, block: B:116:0x0156  */
    /* JADX WARN: Code duplicated, block: B:119:0x015c  */
    /* JADX WARN: Code duplicated, block: B:121:0x0160  */
    /* JADX WARN: Code duplicated, block: B:124:0x016b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:127:0x0172  */
    /* JADX WARN: Code duplicated, block: B:130:0x0178  */
    /* JADX WARN: Code duplicated, block: B:132:0x017c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0187 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x018e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0194  */
    /* JADX WARN: Code duplicated, block: B:143:0x0198  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:152:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:153:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:155:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:158:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:162:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:168:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:170:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:183:0x022c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x022e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0232  */
    /* JADX WARN: Code duplicated, block: B:188:0x0237  */
    /* JADX WARN: Code duplicated, block: B:189:0x023a  */
    /* JADX WARN: Code duplicated, block: B:191:0x023e  */
    /* JADX WARN: Code duplicated, block: B:192:0x0241  */
    /* JADX WARN: Code duplicated, block: B:194:0x0245  */
    /* JADX WARN: Code duplicated, block: B:195:0x0248  */
    /* JADX WARN: Code duplicated, block: B:197:0x024c  */
    /* JADX WARN: Code duplicated, block: B:198:0x024f  */
    /* JADX WARN: Code duplicated, block: B:201:0x0255  */
    /* JADX WARN: Code duplicated, block: B:203:0x0263  */
    /* JADX WARN: Code duplicated, block: B:206:0x026a  */
    /* JADX WARN: Code duplicated, block: B:207:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:210:0x02c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:211:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:212:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:214:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:217:0x0307  */
    /* JADX WARN: Code duplicated, block: B:218:0x0312  */
    /* JADX WARN: Code duplicated, block: B:221:0x038a  */
    /* JADX WARN: Code duplicated, block: B:225:0x039f  */
    /* JADX WARN: Code duplicated, block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:88:0x0103  */
    /* JADX WARN: Code duplicated, block: B:89:0x0108  */
    /* JADX WARN: Code duplicated, block: B:91:0x010e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0114  */
    /* JADX WARN: Code duplicated, block: B:94:0x0117  */
    /* JADX WARN: Code duplicated, block: B:98:0x0121  */
    /* JADX WARN: Code duplicated, block: B:99:0x0126  */
    /* JADX INFO: renamed from: e */
    public final void m10371e(final String str, final Function2 function2, final boolean z2, final boolean z3, final VisualTransformation visualTransformation, final InteractionSource interactionSource, boolean z4, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Shape shape, TextFieldColors textFieldColors, PaddingValues paddingValues, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Function2 function7;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z5;
        Function2 function8;
        Function2 function9;
        Function2 function10;
        Function2 function11;
        Shape shape2;
        int i26;
        int i27;
        Composer composer2;
        TextFieldColors textFieldColorsM10379o;
        PaddingValues paddingValuesM10365q;
        int i28;
        final TextFieldColors textFieldColors2;
        final PaddingValues paddingValues2;
        final boolean z6;
        final Function2 function12;
        final Function2 function13;
        final Function2 function14;
        final Shape shape3;
        ScopeUpdateScope scopeUpdateScopeMo14898A;
        Composer composerMo14944y = composer.mo14944y(-1391531252);
        if ((i5 & 1) != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (composerMo14944y.mo14935p(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i5 & 2) != 0) {
            i6 |= 48;
        } else if ((i3 & 48) == 0) {
            i6 |= composerMo14944y.mo14911N(function2) ? 32 : 16;
        }
        if ((i5 & 4) == 0) {
            if ((i3 & 384) == 0) {
                i6 |= composerMo14944y.mo14938s(z2) ? 256 : 128;
            }
            i7 = 1024;
            if ((i5 & 8) != 0) {
                if ((i3 & 3072) == 0) {
                    if (composerMo14944y.mo14938s(z3)) {
                        i8 = C13781a.f101803n;
                    } else {
                        i8 = 1024;
                    }
                    i6 |= i8;
                }
                i9 = i5 & 16;
                i10 = Http2.INITIAL_MAX_FRAME_SIZE;
                if (i9 != 0) {
                    if ((i3 & 24576) == 0) {
                        if (composerMo14944y.mo14935p(visualTransformation)) {
                            i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i11 = Segment.SIZE;
                        }
                        i6 |= i11;
                    }
                    if ((i5 & 32) != 0) {
                        i6 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerMo14944y.mo14935p(interactionSource)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 64;
                    if (i13 != 0) {
                        i6 |= 1572864;
                    } else if ((i3 & 1572864) == 0) {
                        if (composerMo14944y.mo14938s(z4)) {
                            i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 128;
                    if (i15 != 0) {
                        i6 |= 12582912;
                        function7 = function3;
                    } else {
                        function7 = function3;
                        if ((i3 & 12582912) == 0) {
                            if (composerMo14944y.mo14911N(function7)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i6 |= i16;
                        }
                    }
                    i17 = i5 & 256;
                    if (i17 != 0) {
                        i6 |= 100663296;
                    } else if ((i3 & 100663296) == 0) {
                        if (composerMo14944y.mo14911N(function4)) {
                            i18 = 67108864;
                        } else {
                            i18 = 33554432;
                        }
                        i6 |= i18;
                    }
                    i19 = i5 & 512;
                    if (i19 != 0) {
                        i6 |= DriveFile.MODE_READ_WRITE;
                    } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                        if (composerMo14944y.mo14911N(function5)) {
                            i20 = DriveFile.MODE_WRITE_ONLY;
                        } else {
                            i20 = DriveFile.MODE_READ_ONLY;
                        }
                        i6 |= i20;
                    }
                    i21 = i5 & 1024;
                    if (i21 != 0) {
                        i22 = i4 | 6;
                    } else if ((i4 & 6) == 0) {
                        if (composerMo14944y.mo14911N(function6)) {
                            i23 = 4;
                        } else {
                            i23 = 2;
                        }
                        i22 = i4 | i23;
                    } else {
                        i22 = i4;
                    }
                    if ((i4 & 48) != 0) {
                        i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
                    }
                    if ((i4 & 384) != 0) {
                        i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
                    }
                    if ((i4 & 3072) != 0) {
                        if ((i5 & Segment.SIZE) == 0 && composerMo14944y.mo14935p(paddingValues)) {
                            i7 = C13781a.f101803n;
                        }
                        i22 |= i7;
                    }
                    i24 = i22;
                    if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                        i24 |= 24576;
                    } else if ((i4 & 24576) == 0) {
                        if (!composerMo14944y.mo14935p(this)) {
                            i10 = Segment.SIZE;
                        }
                        i24 |= i10;
                    }
                    i25 = i6;
                    if ((306783379 & i6) != 306783378 && (i24 & 9363) == 9362 && composerMo14944y.mo14921b()) {
                        composerMo14944y.mo14930k();
                        z6 = z4;
                        function13 = function4;
                        function10 = function5;
                        shape3 = shape;
                        paddingValues2 = paddingValues;
                        function12 = function7;
                        composer2 = composerMo14944y;
                        function14 = function6;
                        textFieldColors2 = textFieldColors;
                    } else {
                        composerMo14944y.mo14912O();
                        if ((i3 & 1) != 0 || composerMo14944y.mo14931l()) {
                            if (i13 != 0) {
                                z5 = false;
                            } else {
                                z5 = z4;
                            }
                            if (i15 != 0) {
                                function8 = null;
                            } else {
                                function8 = function7;
                            }
                            if (i17 != 0) {
                                function9 = null;
                            } else {
                                function9 = function4;
                            }
                            if (i19 != 0) {
                                function10 = null;
                            } else {
                                function10 = function5;
                            }
                            if (i21 != 0) {
                                function11 = null;
                            } else {
                                function11 = function6;
                            }
                            if ((i5 & C13781a.f101803n) != 0) {
                                Shape shapeM10375i = m10375i(composerMo14944y, (i24 >> 12) & 14);
                                i24 &= -113;
                                shape2 = shapeM10375i;
                            } else {
                                shape2 = shape;
                            }
                            i26 = i24;
                            if ((i5 & 4096) != 0) {
                                i27 = i25;
                                composer2 = composerMo14944y;
                                textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                                i24 = i26 & (-897);
                            } else {
                                i27 = i25;
                                i24 = i26;
                                composer2 = composerMo14944y;
                                textFieldColorsM10379o = textFieldColors;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                if (function8 == null) {
                                    paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i24 &= -7169;
                            } else {
                                paddingValuesM10365q = paddingValues;
                            }
                        } else {
                            composerMo14944y.mo14930k();
                            if ((i5 & C13781a.f101803n) != 0) {
                                i24 &= -113;
                            }
                            if ((i5 & 4096) != 0) {
                                i24 &= -897;
                            }
                            if ((i5 & Segment.SIZE) != 0) {
                                i24 &= -7169;
                            }
                            z5 = z4;
                            function9 = function4;
                            function10 = function5;
                            function11 = function6;
                            shape2 = shape;
                            textFieldColorsM10379o = textFieldColors;
                            paddingValuesM10365q = paddingValues;
                            i27 = i25;
                            function8 = function7;
                            composer2 = composerMo14944y;
                        }
                        composer2.mo14903F();
                        if (ComposerKt.m15069J()) {
                            i28 = i27;
                            ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                        } else {
                            i28 = i27;
                        }
                        int i29 = i28 << 3;
                        int i30 = i28 >> 9;
                        int i31 = i24 << 6;
                        TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i29 & 896) | (i29 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i30) | (458752 & i30) | (i30 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i31 & 7168) | (i31 & 57344));
                        if (ComposerKt.m15069J()) {
                            ComposerKt.m15077R();
                        }
                        textFieldColors2 = textFieldColorsM10379o;
                        paddingValues2 = paddingValuesM10365q;
                        z6 = z5;
                        function12 = function8;
                        function13 = function9;
                        function14 = function11;
                        shape3 = shape2;
                    }
                    scopeUpdateScopeMo14898A = composer2.mo14898A();
                    if (scopeUpdateScopeMo14898A != null) {
                        final Function2 function15 = function10;
                        scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m10387b(Composer composer3, int i32) {
                                this.f14993g.m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function15, function14, shape3, textFieldColors2, paddingValues2, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                                m10387b((Composer) obj, ((Number) obj2).intValue());
                                return Unit.f175455a;
                            }
                        });
                    }
                }
                i6 |= 24576;
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                    function7 = function3;
                } else {
                    function7 = function3;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function7)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i20 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i20 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i20;
                }
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) != 0) {
                    i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
                }
                if ((i4 & 384) != 0) {
                    i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
                }
                if ((i4 & 3072) != 0) {
                    if ((i5 & Segment.SIZE) == 0) {
                        i7 = C13781a.f101803n;
                    }
                    i22 |= i7;
                }
                i24 = i22;
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    i24 |= 24576;
                } else if ((i4 & 24576) == 0) {
                    if (!composerMo14944y.mo14935p(this)) {
                        i10 = Segment.SIZE;
                    }
                    i24 |= i10;
                }
                i25 = i6;
                if ((306783379 & i6) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i17 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i19 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i21 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10375i2 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                            i24 &= -113;
                            shape2 = shapeM10375i2;
                        } else {
                            shape2 = shape;
                        }
                        i26 = i24;
                        if ((i5 & 4096) != 0) {
                            i27 = i25;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 = i26 & (-897);
                        } else {
                            i27 = i25;
                            i24 = i26;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i24 &= -7169;
                        } else {
                            paddingValuesM10365q = paddingValues;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i17 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i19 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i21 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10375i3 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                            i24 &= -113;
                            shape2 = shapeM10375i3;
                        } else {
                            shape2 = shape;
                        }
                        i26 = i24;
                        if ((i5 & 4096) != 0) {
                            i27 = i25;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 = i26 & (-897);
                        } else {
                            i27 = i25;
                            i24 = i26;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i24 &= -7169;
                        } else {
                            paddingValuesM10365q = paddingValues;
                        }
                    }
                    composer2.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i28 = i27;
                        ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                    } else {
                        i28 = i27;
                    }
                    int i210 = i28 << 3;
                    int i32 = i28 >> 9;
                    int i33 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i210 & 896) | (i210 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i32) | (458752 & i32) | (i32 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i33 & 7168) | (i33 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10379o;
                    paddingValues2 = paddingValuesM10365q;
                    z6 = z5;
                    function12 = function8;
                    function13 = function9;
                    function14 = function11;
                    shape3 = shape2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i17 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i19 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i21 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10375i4 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                            i24 &= -113;
                            shape2 = shapeM10375i4;
                        } else {
                            shape2 = shape;
                        }
                        i26 = i24;
                        if ((i5 & 4096) != 0) {
                            i27 = i25;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 = i26 & (-897);
                        } else {
                            i27 = i25;
                            i24 = i26;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i24 &= -7169;
                        } else {
                            paddingValuesM10365q = paddingValues;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i17 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i19 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i21 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10375i5 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                            i24 &= -113;
                            shape2 = shapeM10375i5;
                        } else {
                            shape2 = shape;
                        }
                        i26 = i24;
                        if ((i5 & 4096) != 0) {
                            i27 = i25;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 = i26 & (-897);
                        } else {
                            i27 = i25;
                            i24 = i26;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i24 &= -7169;
                        } else {
                            paddingValuesM10365q = paddingValues;
                        }
                    }
                    composer2.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i28 = i27;
                        ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                    } else {
                        i28 = i27;
                    }
                    int i211 = i28 << 3;
                    int i34 = i28 >> 9;
                    int i35 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i211 & 896) | (i211 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i34) | (458752 & i34) | (i34 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i35 & 7168) | (i35 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10379o;
                    paddingValues2 = paddingValuesM10365q;
                    z6 = z5;
                    function12 = function8;
                    function13 = function9;
                    function14 = function11;
                    shape3 = shape2;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function2 function16 = function10;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10387b(Composer composer3, int i36) {
                            this.f14993g.m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function16, function14, shape3, textFieldColors2, paddingValues2, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10387b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 3072;
            i9 = i5 & 16;
            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(visualTransformation)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i6 |= i11;
                }
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                    function7 = function3;
                } else {
                    function7 = function3;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function7)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i20 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i20 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i20;
                }
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) != 0) {
                    i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
                }
                if ((i4 & 384) != 0) {
                    i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
                }
                if ((i4 & 3072) != 0) {
                    if ((i5 & Segment.SIZE) == 0) {
                        i7 = C13781a.f101803n;
                    }
                    i22 |= i7;
                }
                i24 = i22;
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    i24 |= 24576;
                } else if ((i4 & 24576) == 0) {
                    if (!composerMo14944y.mo14935p(this)) {
                        i10 = Segment.SIZE;
                    }
                    i24 |= i10;
                }
                i25 = i6;
                if ((306783379 & i6) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i17 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i19 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i21 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10375i6 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                            i24 &= -113;
                            shape2 = shapeM10375i6;
                        } else {
                            shape2 = shape;
                        }
                        i26 = i24;
                        if ((i5 & 4096) != 0) {
                            i27 = i25;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 = i26 & (-897);
                        } else {
                            i27 = i25;
                            i24 = i26;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i24 &= -7169;
                        } else {
                            paddingValuesM10365q = paddingValues;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i17 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i19 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i21 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10375i7 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                            i24 &= -113;
                            shape2 = shapeM10375i7;
                        } else {
                            shape2 = shape;
                        }
                        i26 = i24;
                        if ((i5 & 4096) != 0) {
                            i27 = i25;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 = i26 & (-897);
                        } else {
                            i27 = i25;
                            i24 = i26;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i24 &= -7169;
                        } else {
                            paddingValuesM10365q = paddingValues;
                        }
                    }
                    composer2.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i28 = i27;
                        ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                    } else {
                        i28 = i27;
                    }
                    int i212 = i28 << 3;
                    int i36 = i28 >> 9;
                    int i37 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i212 & 896) | (i212 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i36) | (458752 & i36) | (i36 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i37 & 7168) | (i37 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10379o;
                    paddingValues2 = paddingValuesM10365q;
                    z6 = z5;
                    function12 = function8;
                    function13 = function9;
                    function14 = function11;
                    shape3 = shape2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i17 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i19 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i21 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10375i8 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                            i24 &= -113;
                            shape2 = shapeM10375i8;
                        } else {
                            shape2 = shape;
                        }
                        i26 = i24;
                        if ((i5 & 4096) != 0) {
                            i27 = i25;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 = i26 & (-897);
                        } else {
                            i27 = i25;
                            i24 = i26;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i24 &= -7169;
                        } else {
                            paddingValuesM10365q = paddingValues;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i17 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i19 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i21 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10375i9 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                            i24 &= -113;
                            shape2 = shapeM10375i9;
                        } else {
                            shape2 = shape;
                        }
                        i26 = i24;
                        if ((i5 & 4096) != 0) {
                            i27 = i25;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 = i26 & (-897);
                        } else {
                            i27 = i25;
                            i24 = i26;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i24 &= -7169;
                        } else {
                            paddingValuesM10365q = paddingValues;
                        }
                    }
                    composer2.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i28 = i27;
                        ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                    } else {
                        i28 = i27;
                    }
                    int i213 = i28 << 3;
                    int i38 = i28 >> 9;
                    int i39 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i213 & 896) | (i213 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i38) | (458752 & i38) | (i38 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i39 & 7168) | (i39 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10379o;
                    paddingValues2 = paddingValuesM10365q;
                    z6 = z5;
                    function12 = function8;
                    function13 = function9;
                    function14 = function11;
                    shape3 = shape2;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function2 function17 = function10;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10387b(Composer composer3, int i310) {
                            this.f14993g.m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function17, function14, shape3, textFieldColors2, paddingValues2, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10387b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
                function7 = function3;
            } else {
                function7 = function3;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function7)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i20 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i20 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i20;
            }
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            if ((i4 & 48) != 0) {
                i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
            }
            if ((i4 & 384) != 0) {
                i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
            }
            if ((i4 & 3072) != 0) {
                if ((i5 & Segment.SIZE) == 0) {
                    i7 = C13781a.f101803n;
                }
                i22 |= i7;
            }
            i24 = i22;
            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                i24 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (!composerMo14944y.mo14935p(this)) {
                    i10 = Segment.SIZE;
                }
                i24 |= i10;
            }
            i25 = i6;
            if ((306783379 & i6) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i17 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i19 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i21 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10375i10 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                        i24 &= -113;
                        shape2 = shapeM10375i10;
                    } else {
                        shape2 = shape;
                    }
                    i26 = i24;
                    if ((i5 & 4096) != 0) {
                        i27 = i25;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 = i26 & (-897);
                    } else {
                        i27 = i25;
                        i24 = i26;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i24 &= -7169;
                    } else {
                        paddingValuesM10365q = paddingValues;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i17 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i19 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i21 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10375i11 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                        i24 &= -113;
                        shape2 = shapeM10375i11;
                    } else {
                        shape2 = shape;
                    }
                    i26 = i24;
                    if ((i5 & 4096) != 0) {
                        i27 = i25;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 = i26 & (-897);
                    } else {
                        i27 = i25;
                        i24 = i26;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i24 &= -7169;
                    } else {
                        paddingValuesM10365q = paddingValues;
                    }
                }
                composer2.mo14903F();
                if (ComposerKt.m15069J()) {
                    i28 = i27;
                    ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                } else {
                    i28 = i27;
                }
                int i214 = i28 << 3;
                int i310 = i28 >> 9;
                int i311 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i214 & 896) | (i214 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i310) | (458752 & i310) | (i310 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i311 & 7168) | (i311 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10379o;
                paddingValues2 = paddingValuesM10365q;
                z6 = z5;
                function12 = function8;
                function13 = function9;
                function14 = function11;
                shape3 = shape2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i17 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i19 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i21 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10375i12 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                        i24 &= -113;
                        shape2 = shapeM10375i12;
                    } else {
                        shape2 = shape;
                    }
                    i26 = i24;
                    if ((i5 & 4096) != 0) {
                        i27 = i25;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 = i26 & (-897);
                    } else {
                        i27 = i25;
                        i24 = i26;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i24 &= -7169;
                    } else {
                        paddingValuesM10365q = paddingValues;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i17 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i19 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i21 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10375i13 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                        i24 &= -113;
                        shape2 = shapeM10375i13;
                    } else {
                        shape2 = shape;
                    }
                    i26 = i24;
                    if ((i5 & 4096) != 0) {
                        i27 = i25;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 = i26 & (-897);
                    } else {
                        i27 = i25;
                        i24 = i26;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i24 &= -7169;
                    } else {
                        paddingValuesM10365q = paddingValues;
                    }
                }
                composer2.mo14903F();
                if (ComposerKt.m15069J()) {
                    i28 = i27;
                    ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                } else {
                    i28 = i27;
                }
                int i215 = i28 << 3;
                int i312 = i28 >> 9;
                int i313 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i215 & 896) | (i215 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i312) | (458752 & i312) | (i312 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i313 & 7168) | (i313 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10379o;
                paddingValues2 = paddingValuesM10365q;
                z6 = z5;
                function12 = function8;
                function13 = function9;
                function14 = function11;
                shape3 = shape2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Function2 function18 = function10;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10387b(Composer composer3, int i314) {
                        this.f14993g.m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function18, function14, shape3, textFieldColors2, paddingValues2, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10387b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 384;
        i7 = 1024;
        if ((i5 & 8) != 0) {
            if ((i3 & 3072) == 0) {
                if (composerMo14944y.mo14938s(z3)) {
                    i8 = C13781a.f101803n;
                } else {
                    i8 = 1024;
                }
                i6 |= i8;
            }
            i9 = i5 & 16;
            i10 = Http2.INITIAL_MAX_FRAME_SIZE;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerMo14944y.mo14935p(visualTransformation)) {
                        i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i11 = Segment.SIZE;
                    }
                    i6 |= i11;
                }
                if ((i5 & 32) != 0) {
                    i6 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerMo14944y.mo14935p(interactionSource)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    if (composerMo14944y.mo14938s(z4)) {
                        i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    i6 |= 12582912;
                    function7 = function3;
                } else {
                    function7 = function3;
                    if ((i3 & 12582912) == 0) {
                        if (composerMo14944y.mo14911N(function7)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                }
                i17 = i5 & 256;
                if (i17 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    if (composerMo14944y.mo14911N(function4)) {
                        i18 = 67108864;
                    } else {
                        i18 = 33554432;
                    }
                    i6 |= i18;
                }
                i19 = i5 & 512;
                if (i19 != 0) {
                    i6 |= DriveFile.MODE_READ_WRITE;
                } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                    if (composerMo14944y.mo14911N(function5)) {
                        i20 = DriveFile.MODE_WRITE_ONLY;
                    } else {
                        i20 = DriveFile.MODE_READ_ONLY;
                    }
                    i6 |= i20;
                }
                i21 = i5 & 1024;
                if (i21 != 0) {
                    i22 = i4 | 6;
                } else if ((i4 & 6) == 0) {
                    if (composerMo14944y.mo14911N(function6)) {
                        i23 = 4;
                    } else {
                        i23 = 2;
                    }
                    i22 = i4 | i23;
                } else {
                    i22 = i4;
                }
                if ((i4 & 48) != 0) {
                    i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
                }
                if ((i4 & 384) != 0) {
                    i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
                }
                if ((i4 & 3072) != 0) {
                    if ((i5 & Segment.SIZE) == 0) {
                        i7 = C13781a.f101803n;
                    }
                    i22 |= i7;
                }
                i24 = i22;
                if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                    i24 |= 24576;
                } else if ((i4 & 24576) == 0) {
                    if (!composerMo14944y.mo14935p(this)) {
                        i10 = Segment.SIZE;
                    }
                    i24 |= i10;
                }
                i25 = i6;
                if ((306783379 & i6) != 306783378) {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i17 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i19 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i21 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10375i14 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                            i24 &= -113;
                            shape2 = shapeM10375i14;
                        } else {
                            shape2 = shape;
                        }
                        i26 = i24;
                        if ((i5 & 4096) != 0) {
                            i27 = i25;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 = i26 & (-897);
                        } else {
                            i27 = i25;
                            i24 = i26;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i24 &= -7169;
                        } else {
                            paddingValuesM10365q = paddingValues;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i17 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i19 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i21 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10375i15 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                            i24 &= -113;
                            shape2 = shapeM10375i15;
                        } else {
                            shape2 = shape;
                        }
                        i26 = i24;
                        if ((i5 & 4096) != 0) {
                            i27 = i25;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 = i26 & (-897);
                        } else {
                            i27 = i25;
                            i24 = i26;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i24 &= -7169;
                        } else {
                            paddingValuesM10365q = paddingValues;
                        }
                    }
                    composer2.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i28 = i27;
                        ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                    } else {
                        i28 = i27;
                    }
                    int i216 = i28 << 3;
                    int i314 = i28 >> 9;
                    int i315 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i216 & 896) | (i216 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i314) | (458752 & i314) | (i314 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i315 & 7168) | (i315 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10379o;
                    paddingValues2 = paddingValuesM10365q;
                    z6 = z5;
                    function12 = function8;
                    function13 = function9;
                    function14 = function11;
                    shape3 = shape2;
                } else {
                    composerMo14944y.mo14912O();
                    if ((i3 & 1) != 0) {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i17 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i19 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i21 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10375i16 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                            i24 &= -113;
                            shape2 = shapeM10375i16;
                        } else {
                            shape2 = shape;
                        }
                        i26 = i24;
                        if ((i5 & 4096) != 0) {
                            i27 = i25;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 = i26 & (-897);
                        } else {
                            i27 = i25;
                            i24 = i26;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i24 &= -7169;
                        } else {
                            paddingValuesM10365q = paddingValues;
                        }
                    } else {
                        if (i13 != 0) {
                            z5 = false;
                        } else {
                            z5 = z4;
                        }
                        if (i15 != 0) {
                            function8 = null;
                        } else {
                            function8 = function7;
                        }
                        if (i17 != 0) {
                            function9 = null;
                        } else {
                            function9 = function4;
                        }
                        if (i19 != 0) {
                            function10 = null;
                        } else {
                            function10 = function5;
                        }
                        if (i21 != 0) {
                            function11 = null;
                        } else {
                            function11 = function6;
                        }
                        if ((i5 & C13781a.f101803n) != 0) {
                            Shape shapeM10375i17 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                            i24 &= -113;
                            shape2 = shapeM10375i17;
                        } else {
                            shape2 = shape;
                        }
                        i26 = i24;
                        if ((i5 & 4096) != 0) {
                            i27 = i25;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                            i24 = i26 & (-897);
                        } else {
                            i27 = i25;
                            i24 = i26;
                            composer2 = composerMo14944y;
                            textFieldColorsM10379o = textFieldColors;
                        }
                        if ((i5 & Segment.SIZE) != 0) {
                            if (function8 == null) {
                                paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i24 &= -7169;
                        } else {
                            paddingValuesM10365q = paddingValues;
                        }
                    }
                    composer2.mo14903F();
                    if (ComposerKt.m15069J()) {
                        i28 = i27;
                        ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                    } else {
                        i28 = i27;
                    }
                    int i217 = i28 << 3;
                    int i316 = i28 >> 9;
                    int i317 = i24 << 6;
                    TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i217 & 896) | (i217 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i316) | (458752 & i316) | (i316 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i317 & 7168) | (i317 & 57344));
                    if (ComposerKt.m15069J()) {
                        ComposerKt.m15077R();
                    }
                    textFieldColors2 = textFieldColorsM10379o;
                    paddingValues2 = paddingValuesM10365q;
                    z6 = z5;
                    function12 = function8;
                    function13 = function9;
                    function14 = function11;
                    shape3 = shape2;
                }
                scopeUpdateScopeMo14898A = composer2.mo14898A();
                if (scopeUpdateScopeMo14898A != null) {
                    final Function2 function19 = function10;
                    scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m10387b(Composer composer3, int i318) {
                            this.f14993g.m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function19, function14, shape3, textFieldColors2, paddingValues2, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            m10387b((Composer) obj, ((Number) obj2).intValue());
                            return Unit.f175455a;
                        }
                    });
                }
            }
            i6 |= 24576;
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
                function7 = function3;
            } else {
                function7 = function3;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function7)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i20 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i20 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i20;
            }
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            if ((i4 & 48) != 0) {
                i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
            }
            if ((i4 & 384) != 0) {
                i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
            }
            if ((i4 & 3072) != 0) {
                if ((i5 & Segment.SIZE) == 0) {
                    i7 = C13781a.f101803n;
                }
                i22 |= i7;
            }
            i24 = i22;
            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                i24 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (!composerMo14944y.mo14935p(this)) {
                    i10 = Segment.SIZE;
                }
                i24 |= i10;
            }
            i25 = i6;
            if ((306783379 & i6) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i17 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i19 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i21 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10375i18 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                        i24 &= -113;
                        shape2 = shapeM10375i18;
                    } else {
                        shape2 = shape;
                    }
                    i26 = i24;
                    if ((i5 & 4096) != 0) {
                        i27 = i25;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 = i26 & (-897);
                    } else {
                        i27 = i25;
                        i24 = i26;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i24 &= -7169;
                    } else {
                        paddingValuesM10365q = paddingValues;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i17 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i19 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i21 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10375i19 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                        i24 &= -113;
                        shape2 = shapeM10375i19;
                    } else {
                        shape2 = shape;
                    }
                    i26 = i24;
                    if ((i5 & 4096) != 0) {
                        i27 = i25;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 = i26 & (-897);
                    } else {
                        i27 = i25;
                        i24 = i26;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i24 &= -7169;
                    } else {
                        paddingValuesM10365q = paddingValues;
                    }
                }
                composer2.mo14903F();
                if (ComposerKt.m15069J()) {
                    i28 = i27;
                    ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                } else {
                    i28 = i27;
                }
                int i218 = i28 << 3;
                int i318 = i28 >> 9;
                int i319 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i218 & 896) | (i218 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i318) | (458752 & i318) | (i318 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i319 & 7168) | (i319 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10379o;
                paddingValues2 = paddingValuesM10365q;
                z6 = z5;
                function12 = function8;
                function13 = function9;
                function14 = function11;
                shape3 = shape2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i17 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i19 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i21 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10375i110 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                        i24 &= -113;
                        shape2 = shapeM10375i110;
                    } else {
                        shape2 = shape;
                    }
                    i26 = i24;
                    if ((i5 & 4096) != 0) {
                        i27 = i25;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 = i26 & (-897);
                    } else {
                        i27 = i25;
                        i24 = i26;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i24 &= -7169;
                    } else {
                        paddingValuesM10365q = paddingValues;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i17 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i19 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i21 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10375i111 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                        i24 &= -113;
                        shape2 = shapeM10375i111;
                    } else {
                        shape2 = shape;
                    }
                    i26 = i24;
                    if ((i5 & 4096) != 0) {
                        i27 = i25;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 = i26 & (-897);
                    } else {
                        i27 = i25;
                        i24 = i26;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i24 &= -7169;
                    } else {
                        paddingValuesM10365q = paddingValues;
                    }
                }
                composer2.mo14903F();
                if (ComposerKt.m15069J()) {
                    i28 = i27;
                    ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                } else {
                    i28 = i27;
                }
                int i219 = i28 << 3;
                int i3110 = i28 >> 9;
                int i3111 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i219 & 896) | (i219 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i3110) | (458752 & i3110) | (i3110 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3111 & 7168) | (i3111 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10379o;
                paddingValues2 = paddingValuesM10365q;
                z6 = z5;
                function12 = function8;
                function13 = function9;
                function14 = function11;
                shape3 = shape2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Function2 function110 = function10;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10387b(Composer composer3, int i3112) {
                        this.f14993g.m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function110, function14, shape3, textFieldColors2, paddingValues2, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10387b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 3072;
        i9 = i5 & 16;
        i10 = Http2.INITIAL_MAX_FRAME_SIZE;
        if (i9 != 0) {
            if ((i3 & 24576) == 0) {
                if (composerMo14944y.mo14935p(visualTransformation)) {
                    i11 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i11 = Segment.SIZE;
                }
                i6 |= i11;
            }
            if ((i5 & 32) != 0) {
                i6 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerMo14944y.mo14935p(interactionSource)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i6 |= i12;
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                i6 |= 1572864;
            } else if ((i3 & 1572864) == 0) {
                if (composerMo14944y.mo14938s(z4)) {
                    i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                i6 |= 12582912;
                function7 = function3;
            } else {
                function7 = function3;
                if ((i3 & 12582912) == 0) {
                    if (composerMo14944y.mo14911N(function7)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
            }
            i17 = i5 & 256;
            if (i17 != 0) {
                i6 |= 100663296;
            } else if ((i3 & 100663296) == 0) {
                if (composerMo14944y.mo14911N(function4)) {
                    i18 = 67108864;
                } else {
                    i18 = 33554432;
                }
                i6 |= i18;
            }
            i19 = i5 & 512;
            if (i19 != 0) {
                i6 |= DriveFile.MODE_READ_WRITE;
            } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
                if (composerMo14944y.mo14911N(function5)) {
                    i20 = DriveFile.MODE_WRITE_ONLY;
                } else {
                    i20 = DriveFile.MODE_READ_ONLY;
                }
                i6 |= i20;
            }
            i21 = i5 & 1024;
            if (i21 != 0) {
                i22 = i4 | 6;
            } else if ((i4 & 6) == 0) {
                if (composerMo14944y.mo14911N(function6)) {
                    i23 = 4;
                } else {
                    i23 = 2;
                }
                i22 = i4 | i23;
            } else {
                i22 = i4;
            }
            if ((i4 & 48) != 0) {
                i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
            }
            if ((i4 & 384) != 0) {
                i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
            }
            if ((i4 & 3072) != 0) {
                if ((i5 & Segment.SIZE) == 0) {
                    i7 = C13781a.f101803n;
                }
                i22 |= i7;
            }
            i24 = i22;
            if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                i24 |= 24576;
            } else if ((i4 & 24576) == 0) {
                if (!composerMo14944y.mo14935p(this)) {
                    i10 = Segment.SIZE;
                }
                i24 |= i10;
            }
            i25 = i6;
            if ((306783379 & i6) != 306783378) {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i17 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i19 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i21 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10375i112 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                        i24 &= -113;
                        shape2 = shapeM10375i112;
                    } else {
                        shape2 = shape;
                    }
                    i26 = i24;
                    if ((i5 & 4096) != 0) {
                        i27 = i25;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 = i26 & (-897);
                    } else {
                        i27 = i25;
                        i24 = i26;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i24 &= -7169;
                    } else {
                        paddingValuesM10365q = paddingValues;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i17 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i19 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i21 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10375i113 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                        i24 &= -113;
                        shape2 = shapeM10375i113;
                    } else {
                        shape2 = shape;
                    }
                    i26 = i24;
                    if ((i5 & 4096) != 0) {
                        i27 = i25;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 = i26 & (-897);
                    } else {
                        i27 = i25;
                        i24 = i26;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i24 &= -7169;
                    } else {
                        paddingValuesM10365q = paddingValues;
                    }
                }
                composer2.mo14903F();
                if (ComposerKt.m15069J()) {
                    i28 = i27;
                    ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                } else {
                    i28 = i27;
                }
                int i2110 = i28 << 3;
                int i3112 = i28 >> 9;
                int i3113 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i2110 & 896) | (i2110 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i3112) | (458752 & i3112) | (i3112 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3113 & 7168) | (i3113 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10379o;
                paddingValues2 = paddingValuesM10365q;
                z6 = z5;
                function12 = function8;
                function13 = function9;
                function14 = function11;
                shape3 = shape2;
            } else {
                composerMo14944y.mo14912O();
                if ((i3 & 1) != 0) {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i17 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i19 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i21 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10375i114 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                        i24 &= -113;
                        shape2 = shapeM10375i114;
                    } else {
                        shape2 = shape;
                    }
                    i26 = i24;
                    if ((i5 & 4096) != 0) {
                        i27 = i25;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 = i26 & (-897);
                    } else {
                        i27 = i25;
                        i24 = i26;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i24 &= -7169;
                    } else {
                        paddingValuesM10365q = paddingValues;
                    }
                } else {
                    if (i13 != 0) {
                        z5 = false;
                    } else {
                        z5 = z4;
                    }
                    if (i15 != 0) {
                        function8 = null;
                    } else {
                        function8 = function7;
                    }
                    if (i17 != 0) {
                        function9 = null;
                    } else {
                        function9 = function4;
                    }
                    if (i19 != 0) {
                        function10 = null;
                    } else {
                        function10 = function5;
                    }
                    if (i21 != 0) {
                        function11 = null;
                    } else {
                        function11 = function6;
                    }
                    if ((i5 & C13781a.f101803n) != 0) {
                        Shape shapeM10375i115 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                        i24 &= -113;
                        shape2 = shapeM10375i115;
                    } else {
                        shape2 = shape;
                    }
                    i26 = i24;
                    if ((i5 & 4096) != 0) {
                        i27 = i25;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                        i24 = i26 & (-897);
                    } else {
                        i27 = i25;
                        i24 = i26;
                        composer2 = composerMo14944y;
                        textFieldColorsM10379o = textFieldColors;
                    }
                    if ((i5 & Segment.SIZE) != 0) {
                        if (function8 == null) {
                            paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i24 &= -7169;
                    } else {
                        paddingValuesM10365q = paddingValues;
                    }
                }
                composer2.mo14903F();
                if (ComposerKt.m15069J()) {
                    i28 = i27;
                    ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
                } else {
                    i28 = i27;
                }
                int i2111 = i28 << 3;
                int i3114 = i28 >> 9;
                int i3115 = i24 << 6;
                TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i2111 & 896) | (i2111 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i3114) | (458752 & i3114) | (i3114 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3115 & 7168) | (i3115 & 57344));
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                textFieldColors2 = textFieldColorsM10379o;
                paddingValues2 = paddingValuesM10365q;
                z6 = z5;
                function12 = function8;
                function13 = function9;
                function14 = function11;
                shape3 = shape2;
            }
            scopeUpdateScopeMo14898A = composer2.mo14898A();
            if (scopeUpdateScopeMo14898A != null) {
                final Function2 function111 = function10;
                scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m10387b(Composer composer3, int i3116) {
                        this.f14993g.m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function111, function14, shape3, textFieldColors2, paddingValues2, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        m10387b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.f175455a;
                    }
                });
            }
        }
        i6 |= 24576;
        if ((i5 & 32) != 0) {
            i6 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerMo14944y.mo14935p(interactionSource)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i6 |= i12;
        }
        i13 = i5 & 64;
        if (i13 != 0) {
            i6 |= 1572864;
        } else if ((i3 & 1572864) == 0) {
            if (composerMo14944y.mo14938s(z4)) {
                i14 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            } else {
                i14 = 524288;
            }
            i6 |= i14;
        }
        i15 = i5 & 128;
        if (i15 != 0) {
            i6 |= 12582912;
            function7 = function3;
        } else {
            function7 = function3;
            if ((i3 & 12582912) == 0) {
                if (composerMo14944y.mo14911N(function7)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
        }
        i17 = i5 & 256;
        if (i17 != 0) {
            i6 |= 100663296;
        } else if ((i3 & 100663296) == 0) {
            if (composerMo14944y.mo14911N(function4)) {
                i18 = 67108864;
            } else {
                i18 = 33554432;
            }
            i6 |= i18;
        }
        i19 = i5 & 512;
        if (i19 != 0) {
            i6 |= DriveFile.MODE_READ_WRITE;
        } else if ((i3 & DriveFile.MODE_READ_WRITE) == 0) {
            if (composerMo14944y.mo14911N(function5)) {
                i20 = DriveFile.MODE_WRITE_ONLY;
            } else {
                i20 = DriveFile.MODE_READ_ONLY;
            }
            i6 |= i20;
        }
        i21 = i5 & 1024;
        if (i21 != 0) {
            i22 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            if (composerMo14944y.mo14911N(function6)) {
                i23 = 4;
            } else {
                i23 = 2;
            }
            i22 = i4 | i23;
        } else {
            i22 = i4;
        }
        if ((i4 & 48) != 0) {
            i22 |= ((i5 & C13781a.f101803n) == 0 || !composerMo14944y.mo14935p(shape)) ? 16 : 32;
        }
        if ((i4 & 384) != 0) {
            i22 |= ((i5 & 4096) == 0 || !composerMo14944y.mo14935p(textFieldColors)) ? 128 : 256;
        }
        if ((i4 & 3072) != 0) {
            if ((i5 & Segment.SIZE) == 0) {
                i7 = C13781a.f101803n;
            }
            i22 |= i7;
        }
        i24 = i22;
        if ((i5 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            i24 |= 24576;
        } else if ((i4 & 24576) == 0) {
            if (!composerMo14944y.mo14935p(this)) {
                i10 = Segment.SIZE;
            }
            i24 |= i10;
        }
        i25 = i6;
        if ((306783379 & i6) != 306783378) {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    function8 = null;
                } else {
                    function8 = function7;
                }
                if (i17 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i19 != 0) {
                    function10 = null;
                } else {
                    function10 = function5;
                }
                if (i21 != 0) {
                    function11 = null;
                } else {
                    function11 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    Shape shapeM10375i116 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                    i24 &= -113;
                    shape2 = shapeM10375i116;
                } else {
                    shape2 = shape;
                }
                i26 = i24;
                if ((i5 & 4096) != 0) {
                    i27 = i25;
                    composer2 = composerMo14944y;
                    textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i24 = i26 & (-897);
                } else {
                    i27 = i25;
                    i24 = i26;
                    composer2 = composerMo14944y;
                    textFieldColorsM10379o = textFieldColors;
                }
                if ((i5 & Segment.SIZE) != 0) {
                    if (function8 == null) {
                        paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    } else {
                        paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    }
                    i24 &= -7169;
                } else {
                    paddingValuesM10365q = paddingValues;
                }
            } else {
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    function8 = null;
                } else {
                    function8 = function7;
                }
                if (i17 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i19 != 0) {
                    function10 = null;
                } else {
                    function10 = function5;
                }
                if (i21 != 0) {
                    function11 = null;
                } else {
                    function11 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    Shape shapeM10375i117 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                    i24 &= -113;
                    shape2 = shapeM10375i117;
                } else {
                    shape2 = shape;
                }
                i26 = i24;
                if ((i5 & 4096) != 0) {
                    i27 = i25;
                    composer2 = composerMo14944y;
                    textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i24 = i26 & (-897);
                } else {
                    i27 = i25;
                    i24 = i26;
                    composer2 = composerMo14944y;
                    textFieldColorsM10379o = textFieldColors;
                }
                if ((i5 & Segment.SIZE) != 0) {
                    if (function8 == null) {
                        paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    } else {
                        paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    }
                    i24 &= -7169;
                } else {
                    paddingValuesM10365q = paddingValues;
                }
            }
            composer2.mo14903F();
            if (ComposerKt.m15069J()) {
                i28 = i27;
                ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
            } else {
                i28 = i27;
            }
            int i2112 = i28 << 3;
            int i3116 = i28 >> 9;
            int i3117 = i24 << 6;
            TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i2112 & 896) | (i2112 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i3116) | (458752 & i3116) | (i3116 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3117 & 7168) | (i3117 & 57344));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            textFieldColors2 = textFieldColorsM10379o;
            paddingValues2 = paddingValuesM10365q;
            z6 = z5;
            function12 = function8;
            function13 = function9;
            function14 = function11;
            shape3 = shape2;
        } else {
            composerMo14944y.mo14912O();
            if ((i3 & 1) != 0) {
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    function8 = null;
                } else {
                    function8 = function7;
                }
                if (i17 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i19 != 0) {
                    function10 = null;
                } else {
                    function10 = function5;
                }
                if (i21 != 0) {
                    function11 = null;
                } else {
                    function11 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    Shape shapeM10375i118 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                    i24 &= -113;
                    shape2 = shapeM10375i118;
                } else {
                    shape2 = shape;
                }
                i26 = i24;
                if ((i5 & 4096) != 0) {
                    i27 = i25;
                    composer2 = composerMo14944y;
                    textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i24 = i26 & (-897);
                } else {
                    i27 = i25;
                    i24 = i26;
                    composer2 = composerMo14944y;
                    textFieldColorsM10379o = textFieldColors;
                }
                if ((i5 & Segment.SIZE) != 0) {
                    if (function8 == null) {
                        paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    } else {
                        paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    }
                    i24 &= -7169;
                } else {
                    paddingValuesM10365q = paddingValues;
                }
            } else {
                if (i13 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                if (i15 != 0) {
                    function8 = null;
                } else {
                    function8 = function7;
                }
                if (i17 != 0) {
                    function9 = null;
                } else {
                    function9 = function4;
                }
                if (i19 != 0) {
                    function10 = null;
                } else {
                    function10 = function5;
                }
                if (i21 != 0) {
                    function11 = null;
                } else {
                    function11 = function6;
                }
                if ((i5 & C13781a.f101803n) != 0) {
                    Shape shapeM10375i119 = m10375i(composerMo14944y, (i24 >> 12) & 14);
                    i24 &= -113;
                    shape2 = shapeM10375i119;
                } else {
                    shape2 = shape;
                }
                i26 = i24;
                if ((i5 & 4096) != 0) {
                    i27 = i25;
                    composer2 = composerMo14944y;
                    textFieldColorsM10379o = m10379o(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 0, 0, (i26 >> 9) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 2097151);
                    i24 = i26 & (-897);
                } else {
                    i27 = i25;
                    i24 = i26;
                    composer2 = composerMo14944y;
                    textFieldColorsM10379o = textFieldColors;
                }
                if ((i5 & Segment.SIZE) != 0) {
                    if (function8 == null) {
                        paddingValuesM10365q = m10366s(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    } else {
                        paddingValuesM10365q = m10365q(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    }
                    i24 &= -7169;
                } else {
                    paddingValuesM10365q = paddingValues;
                }
            }
            composer2.mo14903F();
            if (ComposerKt.m15069J()) {
                i28 = i27;
                ComposerKt.m15078S(-1391531252, i28, i24, "androidx.compose.material.TextFieldDefaults.TextFieldDecorationBox (TextFieldDefaults.kt:581)");
            } else {
                i28 = i27;
            }
            int i2113 = i28 << 3;
            int i3118 = i28 >> 9;
            int i3119 = i24 << 6;
            TextFieldImplKt.m10394a(TextFieldType.Filled, str, function2, visualTransformation, function8, function9, function10, function11, z3, z2, z5, interactionSource, paddingValuesM10365q, shape2, textFieldColorsM10379o, null, composer2, (i2113 & 896) | (i2113 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | 6 | ((i28 >> 3) & 7168) | (57344 & i3118) | (458752 & i3118) | (i3118 & 3670016) | ((i24 << 21) & 29360128) | ((i28 << 15) & 234881024) | ((i28 << 21) & 1879048192), ((i28 >> 18) & 14) | 196608 | ((i28 >> 12) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) | ((i24 >> 3) & 896) | (i3119 & 7168) | (i3119 & 57344));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            textFieldColors2 = textFieldColorsM10379o;
            paddingValues2 = paddingValuesM10365q;
            z6 = z5;
            function12 = function8;
            function13 = function9;
            function14 = function11;
            shape3 = shape2;
        }
        scopeUpdateScopeMo14898A = composer2.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            final Function2 function112 = function10;
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$TextFieldDecorationBox$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m10387b(Composer composer3, int i31110) {
                    this.f14993g.m10371e(str, function2, z2, z3, visualTransformation, interactionSource, z6, function12, function13, function112, function14, shape3, textFieldColors2, paddingValues2, composer3, RecomposeScopeImplKt.m15433a(i3 | 1), RecomposeScopeImplKt.m15433a(i4), i5);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m10387b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public final float m10372f() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: g */
    public final float m10373g() {
        return MinWidth;
    }

    /* JADX INFO: renamed from: h */
    public final Shape m10374h(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1899109048, i3, -1, "androidx.compose.material.TextFieldDefaults.<get-OutlinedTextFieldShape> (TextFieldDefaults.kt:242)");
        }
        CornerBasedShape small = MaterialTheme.f13391a.m9757b(composer, 6).getSmall();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return small;
    }

    /* JADX INFO: renamed from: i */
    public final Shape m10375i(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1117199624, i3, -1, "androidx.compose.material.TextFieldDefaults.<get-TextFieldShape> (TextFieldDefaults.kt:233)");
        }
        CornerBasedShape cornerBasedShapeM6864d = CornerBasedShape.m6864d(MaterialTheme.f13391a.m9757b(composer, 6).getSmall(), null, null, CornerSizeKt.m6873c(), CornerSizeKt.m6873c(), 3, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return cornerBasedShapeM6864d;
    }

    /* JADX INFO: renamed from: j */
    public final Modifier m10376j(Modifier modifier, final boolean z2, final boolean z3, final InteractionSource interactionSource, final TextFieldColors textFieldColors, final float f3, final float f4) {
        return ComposedModifierKt.m16931b(modifier, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.material.TextFieldDefaults$indicatorLine-gv0btCI$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m10390b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("indicatorLine");
                inspectorInfo.getProperties().m21411c("enabled", Boolean.valueOf(z2));
                inspectorInfo.getProperties().m21411c("isError", Boolean.valueOf(z3));
                inspectorInfo.getProperties().m21411c("interactionSource", interactionSource);
                inspectorInfo.getProperties().m21411c("colors", textFieldColors);
                inspectorInfo.getProperties().m21411c("focusedIndicatorLineThickness", C1840Dp.m23551d(f3));
                inspectorInfo.getProperties().m21411c("unfocusedIndicatorLineThickness", C1840Dp.m23551d(f4));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m10390b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.material.TextFieldDefaults$indicatorLine$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX INFO: renamed from: b */
            public final Modifier m10389b(Modifier modifier2, Composer composer, int i3) {
                composer.mo14936q(1398930845);
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15078S(1398930845, i3, -1, "androidx.compose.material.TextFieldDefaults.indicatorLine.<anonymous> (TextFieldDefaults.kt:299)");
                }
                Modifier modifierM10429m = TextFieldKt.m10429m(Modifier.INSTANCE, (BorderStroke) TextFieldDefaultsKt.m10392b(z2, z3, interactionSource, textFieldColors, f3, f4, composer, 0).getValue());
                if (ComposerKt.m15069J()) {
                    ComposerKt.m15077R();
                }
                composer.mo14933n();
                return modifierM10429m;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return m10389b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: l */
    public final TextFieldColors m10377l(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, Composer composer, int i3, int i4, int i5, int i6) {
        long jM17826l;
        long jM17826l2;
        int i7;
        long jM9410d;
        long jM17826l3;
        long jM17826l4;
        int i8;
        long jM9410d2;
        long jM17826l5;
        int i9;
        long jM9410d3;
        long jM17826l6;
        long jM17826l7 = (i6 & 1) != 0 ? Color.m17826l(((Color) composer.mo14900C(ContentColorKt.m9483a())).getValue(), ((Number) composer.mo14900C(ContentAlphaKt.m9481a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null) : j3;
        if ((i6 & 2) != 0) {
            jM17826l = Color.m17826l(jM17826l7, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l = j4;
        }
        long jM17841e = (i6 & 4) != 0 ? Color.INSTANCE.m17841e() : j5;
        long jM9416j = (i6 & 8) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9416j() : j6;
        long jM9410d4 = (i6 & 16) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9410d() : j7;
        long jM17826l8 = (i6 & 32) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9416j(), ContentAlpha.f12829a.m9479c(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j8;
        long jM17826l9 = (i6 & 64) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j9;
        if ((i6 & 128) != 0) {
            jM17826l2 = Color.m17826l(jM17826l9, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l2 = j10;
        }
        if ((i6 & 256) != 0) {
            i7 = 6;
            jM9410d = MaterialTheme.f13391a.m9756a(composer, 6).m9410d();
        } else {
            i7 = 6;
            jM9410d = j11;
        }
        long jM17826l10 = (i6 & 512) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, i7).m9415i(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j12;
        if ((i6 & 1024) != 0) {
            jM17826l3 = Color.m17826l(jM17826l10, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l3 = j13;
        }
        long j24 = (i6 & C13781a.f101803n) != 0 ? jM17826l10 : j14;
        long jM17826l11 = (i6 & 4096) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j15;
        if ((i6 & Segment.SIZE) != 0) {
            jM17826l4 = Color.m17826l(jM17826l11, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l4 = j16;
        }
        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            i8 = 6;
            jM9410d2 = MaterialTheme.f13391a.m9756a(composer, 6).m9410d();
        } else {
            i8 = 6;
            jM9410d2 = j17;
        }
        long jM17826l12 = (32768 & i6) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, i8).m9416j(), ContentAlpha.f12829a.m9479c(composer, i8), 0.0f, 0.0f, 0.0f, 14, null) : j18;
        long jM17826l13 = (65536 & i6) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), ContentAlpha.f12829a.m9480d(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j19;
        if ((131072 & i6) != 0) {
            jM17826l5 = Color.m17826l(jM17826l13, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l5 = j20;
        }
        if ((262144 & i6) != 0) {
            i9 = 6;
            jM9410d3 = MaterialTheme.f13391a.m9756a(composer, 6).m9410d();
        } else {
            i9 = 6;
            jM9410d3 = j21;
        }
        long jM17826l14 = (524288 & i6) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, i9).m9415i(), ContentAlpha.f12829a.m9480d(composer, i9), 0.0f, 0.0f, 0.0f, 14, null) : j22;
        if ((i6 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0) {
            jM17826l6 = Color.m17826l(jM17826l14, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l6 = j23;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1762667317, i3, i4, "androidx.compose.material.TextFieldDefaults.outlinedTextFieldColors (TextFieldDefaults.kt:480)");
        }
        DefaultTextFieldColors defaultTextFieldColors = new DefaultTextFieldColors(jM17826l7, jM17826l, jM9416j, jM9410d4, jM17826l8, jM17826l9, jM9410d, jM17826l2, jM17826l10, jM17826l3, j24, jM17826l11, jM17826l4, jM9410d2, jM17841e, jM17826l12, jM17826l13, jM17826l5, jM9410d3, jM17826l14, jM17826l6, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultTextFieldColors;
    }

    /* JADX INFO: renamed from: m */
    public final PaddingValues m10378m(float start, float top, float end, float bottom) {
        return PaddingKt.m5386d(start, top, end, bottom);
    }

    /* JADX INFO: renamed from: o */
    public final TextFieldColors m10379o(long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, Composer composer, int i3, int i4, int i5, int i6) {
        long jM17826l;
        long jM17826l2;
        int i7;
        long jM9410d;
        long jM17826l3;
        long jM17826l4;
        int i8;
        long jM9410d2;
        long jM17826l5;
        int i9;
        long jM9410d3;
        long jM17826l6;
        long jM17826l7 = (i6 & 1) != 0 ? Color.m17826l(((Color) composer.mo14900C(ContentColorKt.m9483a())).getValue(), ((Number) composer.mo14900C(ContentAlphaKt.m9481a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null) : j3;
        if ((i6 & 2) != 0) {
            jM17826l = Color.m17826l(jM17826l7, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l = j4;
        }
        long jM17826l8 = (i6 & 4) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null) : j5;
        long jM9416j = (i6 & 8) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9416j() : j6;
        long jM9410d4 = (i6 & 16) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9410d() : j7;
        long jM17826l9 = (i6 & 32) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9416j(), ContentAlpha.f12829a.m9479c(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j8;
        long jM17826l10 = (i6 & 64) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.42f, 0.0f, 0.0f, 0.0f, 14, null) : j9;
        if ((i6 & 128) != 0) {
            jM17826l2 = Color.m17826l(jM17826l10, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l2 = j10;
        }
        if ((i6 & 256) != 0) {
            i7 = 6;
            jM9410d = MaterialTheme.f13391a.m9756a(composer, 6).m9410d();
        } else {
            i7 = 6;
            jM9410d = j11;
        }
        long jM17826l11 = (i6 & 512) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, i7).m9415i(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j12;
        if ((i6 & 1024) != 0) {
            jM17826l3 = Color.m17826l(jM17826l11, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l3 = j13;
        }
        long j24 = (i6 & C13781a.f101803n) != 0 ? jM17826l11 : j14;
        long jM17826l12 = (i6 & 4096) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.54f, 0.0f, 0.0f, 0.0f, 14, null) : j15;
        if ((i6 & Segment.SIZE) != 0) {
            jM17826l4 = Color.m17826l(jM17826l12, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l4 = j16;
        }
        if ((i6 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            i8 = 6;
            jM9410d2 = MaterialTheme.f13391a.m9756a(composer, 6).m9410d();
        } else {
            i8 = 6;
            jM9410d2 = j17;
        }
        long jM17826l13 = (32768 & i6) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, i8).m9416j(), ContentAlpha.f12829a.m9479c(composer, i8), 0.0f, 0.0f, 0.0f, 14, null) : j18;
        long jM17826l14 = (65536 & i6) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), ContentAlpha.f12829a.m9480d(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j19;
        if ((131072 & i6) != 0) {
            jM17826l5 = Color.m17826l(jM17826l14, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l5 = j20;
        }
        if ((262144 & i6) != 0) {
            i9 = 6;
            jM9410d3 = MaterialTheme.f13391a.m9756a(composer, 6).m9410d();
        } else {
            i9 = 6;
            jM9410d3 = j21;
        }
        long jM17826l15 = (524288 & i6) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, i9).m9415i(), ContentAlpha.f12829a.m9480d(composer, i9), 0.0f, 0.0f, 0.0f, 14, null) : j22;
        if ((i6 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0) {
            jM17826l6 = Color.m17826l(jM17826l15, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l6 = j23;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(231892599, i3, i4, "androidx.compose.material.TextFieldDefaults.textFieldColors (TextFieldDefaults.kt:422)");
        }
        DefaultTextFieldColors defaultTextFieldColors = new DefaultTextFieldColors(jM17826l7, jM17826l, jM9416j, jM9410d4, jM17826l9, jM17826l10, jM9410d, jM17826l2, jM17826l11, jM17826l3, j24, jM17826l12, jM17826l4, jM9410d2, jM17826l8, jM17826l13, jM17826l14, jM17826l5, jM9410d3, jM17826l15, jM17826l6, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultTextFieldColors;
    }

    /* JADX INFO: renamed from: p */
    public final PaddingValues m10380p(float start, float end, float top, float bottom) {
        return PaddingKt.m5386d(start, top, end, bottom);
    }

    /* JADX INFO: renamed from: r */
    public final PaddingValues m10381r(float start, float top, float end, float bottom) {
        return PaddingKt.m5386d(start, top, end, bottom);
    }
}
