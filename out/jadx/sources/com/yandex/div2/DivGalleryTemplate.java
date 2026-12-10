package com.yandex.div2;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.internal.parser.JsonParser;
import com.yandex.div.internal.parser.JsonParserKt;
import com.yandex.div.internal.parser.JsonTemplateParser;
import com.yandex.div.internal.parser.JsonTemplateParserKt;
import com.yandex.div.internal.parser.ListValidator;
import com.yandex.div.internal.parser.ParsingConvertersKt;
import com.yandex.div.internal.parser.TypeHelper;
import com.yandex.div.internal.parser.TypeHelpersKt;
import com.yandex.div.internal.parser.ValueValidator;
import com.yandex.div.internal.template.Field;
import com.yandex.div.internal.template.FieldKt;
import com.yandex.div.json.JSONSerializable;
import com.yandex.div.json.JsonTemplate;
import com.yandex.div.json.ParsingEnvironment;
import com.yandex.div.json.ParsingErrorLogger;
import com.yandex.div.json.expressions.Expression;
import io.appmetrica.analytics.impl.C23480G2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u0085\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002\u0086\u0001B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0015R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0015R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0015R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0015R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0015R \u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0015R \u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0015R \u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0015R \u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010\u0015R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020:0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0015R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020=0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010\u0015R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020@0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0015R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020C0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bD\u0010\u0015R \u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u0010\u0015R \u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0015R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020K0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bL\u0010\u0015R\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020N0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R \u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020P0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u0015R\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020N0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bS\u0010\u0015R \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0015R \u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0015R \u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0015R \u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\\\u0010\u0015R \u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020^0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b_\u0010\u0015R \u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bb\u0010\u0015R \u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020d0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\be\u0010\u0015R\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020g0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bh\u0010\u0015R\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020j0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bk\u0010\u0015R\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020m0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bn\u0010\u0015R\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020m0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010\u0015R \u0010t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020r0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bs\u0010\u0015R \u0010w\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020u0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bv\u0010\u0015R \u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020x0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\by\u0010\u0015R \u0010}\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020{0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b|\u0010\u0015R\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020~0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010\u0015R\"\u0010\u0082\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020~0!0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u0015R\u001c\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020=0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u0015¨\u0006\u0087\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivGalleryTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivGallery;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivGalleryTemplate;ZLorg/json/JSONObject;)V", "rawData", "i0", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivGallery;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivAccessibilityTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "accessibility", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "c", "alignmentVertical", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "alpha", "", "Lcom/yandex/div2/DivBackgroundTemplate;", "e", C23480G2.f163257g, "Lcom/yandex/div2/DivBorderTemplate;", "f", "border", "", "g", "columnCount", "h", "columnSpan", "Lcom/yandex/div2/DivGallery$CrossContentAlignment;", "i", "crossContentAlignment", "j", "crossSpacing", CampaignEx.JSON_KEY_AD_K, "defaultItem", "Lcom/yandex/div2/DivDisappearActionTemplate;", "l", "disappearActions", "Lcom/yandex/div2/DivExtensionTemplate;", "m", "extensions", "Lcom/yandex/div2/DivFocusTemplate;", C13832nb.f102296q, "focus", "Lcom/yandex/div2/DivSizeTemplate;", "o", "height", "", TtmlNode.TAG_P, "id", "Lcom/yandex/div2/DivCollectionItemBuilderTemplate;", CampaignEx.JSON_KEY_AD_Q, "itemBuilder", "r", "itemSpacing", "Lcom/yandex/div2/DivTemplate;", "s", "items", "Lcom/yandex/div2/DivLayoutProviderTemplate;", "t", "layoutProvider", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", "margins", "Lcom/yandex/div2/DivGallery$Orientation;", "v", "orientation", "w", "paddings", "x", "restrictParentScroll", "y", "reuseId", "z", "rowSpan", "Lcom/yandex/div2/DivGallery$ScrollMode;", "A", "scrollMode", "Lcom/yandex/div2/DivGallery$Scrollbar;", "B", "scrollbar", "Lcom/yandex/div2/DivActionTemplate;", "C", "selectedActions", "Lcom/yandex/div2/DivTooltipTemplate;", "D", "tooltips", "Lcom/yandex/div2/DivTransformTemplate;", "E", "transform", "Lcom/yandex/div2/DivChangeTransitionTemplate;", "F", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransitionTemplate;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "transitionIn", "H", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "I", "transitionTriggers", "Lcom/yandex/div2/DivTriggerTemplate;", "J", "variableTriggers", "Lcom/yandex/div2/DivVariableTemplate;", "K", "variables", "Lcom/yandex/div2/DivVisibility;", "L", "visibility", "Lcom/yandex/div2/DivVisibilityActionTemplate;", "M", "visibilityAction", "N", "visibilityActions", "O", "width", "P", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivGalleryTemplate implements JSONSerializable, JsonTemplate<DivGallery> {

    /* JADX INFO: renamed from: A0 */
    private static final Function3 f138777A0;

    /* JADX INFO: renamed from: B0 */
    private static final Function3 f138778B0;

    /* JADX INFO: renamed from: C0 */
    private static final Function3 f138779C0;

    /* JADX INFO: renamed from: D0 */
    private static final Function3 f138780D0;

    /* JADX INFO: renamed from: E0 */
    private static final Function3 f138781E0;

    /* JADX INFO: renamed from: F0 */
    private static final Function3 f138782F0;

    /* JADX INFO: renamed from: G0 */
    private static final Function3 f138783G0;

    /* JADX INFO: renamed from: H0 */
    private static final Function3 f138784H0;

    /* JADX INFO: renamed from: I0 */
    private static final Function3 f138785I0;

    /* JADX INFO: renamed from: J0 */
    private static final Function3 f138786J0;

    /* JADX INFO: renamed from: K0 */
    private static final Function3 f138787K0;

    /* JADX INFO: renamed from: L0 */
    private static final Function3 f138788L0;

    /* JADX INFO: renamed from: M0 */
    private static final Function3 f138789M0;

    /* JADX INFO: renamed from: N0 */
    private static final Function3 f138790N0;

    /* JADX INFO: renamed from: O0 */
    private static final Function3 f138791O0;

    /* JADX INFO: renamed from: P0 */
    private static final Function3 f138793P0;

    /* JADX INFO: renamed from: Q */
    private static final Expression f138794Q;

    /* JADX INFO: renamed from: Q0 */
    private static final Function3 f138795Q0;

    /* JADX INFO: renamed from: R */
    private static final Expression f138796R;

    /* JADX INFO: renamed from: R0 */
    private static final Function3 f138797R0;

    /* JADX INFO: renamed from: S */
    private static final Expression f138798S;

    /* JADX INFO: renamed from: S0 */
    private static final Function3 f138799S0;

    /* JADX INFO: renamed from: T */
    private static final DivSize.WrapContent f138800T;

    /* JADX INFO: renamed from: T0 */
    private static final Function3 f138801T0;

    /* JADX INFO: renamed from: U */
    private static final Expression f138802U;

    /* JADX INFO: renamed from: U0 */
    private static final Function3 f138803U0;

    /* JADX INFO: renamed from: V */
    private static final Expression f138804V;

    /* JADX INFO: renamed from: V0 */
    private static final Function3 f138805V0;

    /* JADX INFO: renamed from: W */
    private static final Expression f138806W;

    /* JADX INFO: renamed from: W0 */
    private static final Function3 f138807W0;

    /* JADX INFO: renamed from: X */
    private static final Expression f138808X;

    /* JADX INFO: renamed from: X0 */
    private static final Function3 f138809X0;

    /* JADX INFO: renamed from: Y */
    private static final Expression f138810Y;

    /* JADX INFO: renamed from: Y0 */
    private static final Function3 f138811Y0;

    /* JADX INFO: renamed from: Z */
    private static final Expression f138812Z;

    /* JADX INFO: renamed from: Z0 */
    private static final Function3 f138813Z0;

    /* JADX INFO: renamed from: a0 */
    private static final DivSize.MatchParent f138814a0;

    /* JADX INFO: renamed from: a1 */
    private static final Function3 f138815a1;

    /* JADX INFO: renamed from: b0 */
    private static final TypeHelper f138816b0;

    /* JADX INFO: renamed from: b1 */
    private static final Function3 f138817b1;

    /* JADX INFO: renamed from: c0 */
    private static final TypeHelper f138818c0;

    /* JADX INFO: renamed from: c1 */
    private static final Function3 f138819c1;

    /* JADX INFO: renamed from: d0 */
    private static final TypeHelper f138820d0;

    /* JADX INFO: renamed from: d1 */
    private static final Function3 f138821d1;

    /* JADX INFO: renamed from: e0 */
    private static final TypeHelper f138822e0;

    /* JADX INFO: renamed from: e1 */
    private static final Function3 f138823e1;

    /* JADX INFO: renamed from: f0 */
    private static final TypeHelper f138824f0;

    /* JADX INFO: renamed from: f1 */
    private static final Function3 f138825f1;

    /* JADX INFO: renamed from: g0 */
    private static final TypeHelper f138826g0;

    /* JADX INFO: renamed from: g1 */
    private static final Function3 f138827g1;

    /* JADX INFO: renamed from: h0 */
    private static final TypeHelper f138828h0;

    /* JADX INFO: renamed from: h1 */
    private static final Function3 f138829h1;

    /* JADX INFO: renamed from: i0 */
    private static final ValueValidator f138830i0;

    /* JADX INFO: renamed from: i1 */
    private static final Function3 f138831i1;

    /* JADX INFO: renamed from: j0 */
    private static final ValueValidator f138832j0;

    /* JADX INFO: renamed from: j1 */
    private static final Function3 f138833j1;

    /* JADX INFO: renamed from: k0 */
    private static final ValueValidator f138834k0;

    /* JADX INFO: renamed from: k1 */
    private static final Function3 f138835k1;

    /* JADX INFO: renamed from: l0 */
    private static final ValueValidator f138836l0;

    /* JADX INFO: renamed from: l1 */
    private static final Function3 f138837l1;

    /* JADX INFO: renamed from: m0 */
    private static final ValueValidator f138838m0;

    /* JADX INFO: renamed from: m1 */
    private static final Function3 f138839m1;

    /* JADX INFO: renamed from: n0 */
    private static final ValueValidator f138840n0;

    /* JADX INFO: renamed from: n1 */
    private static final Function3 f138841n1;

    /* JADX INFO: renamed from: o0 */
    private static final ValueValidator f138842o0;

    /* JADX INFO: renamed from: o1 */
    private static final Function2 f138843o1;

    /* JADX INFO: renamed from: p0 */
    private static final ValueValidator f138844p0;

    /* JADX INFO: renamed from: q0 */
    private static final ValueValidator f138845q0;

    /* JADX INFO: renamed from: r0 */
    private static final ValueValidator f138846r0;

    /* JADX INFO: renamed from: s0 */
    private static final ValueValidator f138847s0;

    /* JADX INFO: renamed from: t0 */
    private static final ValueValidator f138848t0;

    /* JADX INFO: renamed from: u0 */
    private static final ValueValidator f138849u0;

    /* JADX INFO: renamed from: v0 */
    private static final ValueValidator f138850v0;

    /* JADX INFO: renamed from: w0 */
    private static final ListValidator f138851w0;

    /* JADX INFO: renamed from: x0 */
    private static final ListValidator f138852x0;

    /* JADX INFO: renamed from: y0 */
    private static final Function3 f138853y0;

    /* JADX INFO: renamed from: z0 */
    private static final Function3 f138854z0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Field scrollMode;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Field scrollbar;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Field selectedActions;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Field tooltips;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Field transform;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Field transitionChange;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Field transitionIn;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Field transitionOut;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Field transitionTriggers;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Field variableTriggers;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Field variables;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Field visibility;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final Field visibilityAction;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Field visibilityActions;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Field width;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field accessibility;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field alignmentHorizontal;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field alignmentVertical;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field alpha;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Field background;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Field border;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Field columnCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Field columnSpan;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Field crossContentAlignment;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Field crossSpacing;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Field defaultItem;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Field disappearActions;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Field extensions;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Field focus;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Field height;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Field id;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Field itemBuilder;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Field itemSpacing;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Field items;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Field layoutProvider;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Field margins;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Field orientation;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Field paddings;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Field restrictParentScroll;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Field reuseId;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Field rowSpan;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        f138794Q = companion.m124188a(Double.valueOf(1.0d));
        f138796R = companion.m124188a(DivGallery.CrossContentAlignment.START);
        f138798S = companion.m124188a(0L);
        f138800T = new DivSize.WrapContent(new DivWrapContentSize(null, null, null, 7, null));
        f138802U = companion.m124188a(8L);
        f138804V = companion.m124188a(DivGallery.Orientation.HORIZONTAL);
        f138806W = companion.m124188a(Boolean.FALSE);
        f138808X = companion.m124188a(DivGallery.ScrollMode.DEFAULT);
        f138810Y = companion.m124188a(DivGallery.Scrollbar.NONE);
        f138812Z = companion.m124188a(DivVisibility.VISIBLE);
        f138814a0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f138816b0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f138818c0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f138820d0 = companion2.m123481a(ArraysKt.m150994p0(DivGallery.CrossContentAlignment.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TYPE_HELPER_CROSS_CONTENT_ALIGNMENT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivGallery.CrossContentAlignment);
            }
        });
        f138822e0 = companion2.m123481a(ArraysKt.m150994p0(DivGallery.Orientation.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TYPE_HELPER_ORIENTATION$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivGallery.Orientation);
            }
        });
        f138824f0 = companion2.m123481a(ArraysKt.m150994p0(DivGallery.ScrollMode.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TYPE_HELPER_SCROLL_MODE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivGallery.ScrollMode);
            }
        });
        f138826g0 = companion2.m123481a(ArraysKt.m150994p0(DivGallery.Scrollbar.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TYPE_HELPER_SCROLLBAR$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivGallery.Scrollbar);
            }
        });
        f138828h0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f138830i0 = new ValueValidator() { // from class: com.yandex.div2.k4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m126044r(((Double) obj).doubleValue());
            }
        };
        f138832j0 = new ValueValidator() { // from class: com.yandex.div2.x4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m126045s(((Double) obj).doubleValue());
            }
        };
        f138834k0 = new ValueValidator() { // from class: com.yandex.div2.y4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m126046t(((Long) obj).longValue());
            }
        };
        f138836l0 = new ValueValidator() { // from class: com.yandex.div2.z4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m126047v(((Long) obj).longValue());
            }
        };
        f138838m0 = new ValueValidator() { // from class: com.yandex.div2.l4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m126048w(((Long) obj).longValue());
            }
        };
        f138840n0 = new ValueValidator() { // from class: com.yandex.div2.m4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m126049x(((Long) obj).longValue());
            }
        };
        f138842o0 = new ValueValidator() { // from class: com.yandex.div2.n4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m126050y(((Long) obj).longValue());
            }
        };
        f138844p0 = new ValueValidator() { // from class: com.yandex.div2.o4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m126051z(((Long) obj).longValue());
            }
        };
        f138845q0 = new ValueValidator() { // from class: com.yandex.div2.p4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m125994A(((Long) obj).longValue());
            }
        };
        f138846r0 = new ValueValidator() { // from class: com.yandex.div2.q4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m125995B(((Long) obj).longValue());
            }
        };
        f138847s0 = new ValueValidator() { // from class: com.yandex.div2.r4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m125996C(((Long) obj).longValue());
            }
        };
        f138848t0 = new ValueValidator() { // from class: com.yandex.div2.s4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m125997D(((Long) obj).longValue());
            }
        };
        f138849u0 = new ValueValidator() { // from class: com.yandex.div2.t4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m125998E(((Long) obj).longValue());
            }
        };
        f138850v0 = new ValueValidator() { // from class: com.yandex.div2.u4
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivGalleryTemplate.m125999F(((Long) obj).longValue());
            }
        };
        f138851w0 = new ListValidator() { // from class: com.yandex.div2.v4
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivGalleryTemplate.m126001H(list);
            }
        };
        f138852x0 = new ListValidator() { // from class: com.yandex.div2.w4
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivGalleryTemplate.m126000G(list);
            }
        };
        f138853y0 = new Function3<String, JSONObject, ParsingEnvironment, DivAccessibility>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$ACCESSIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibility invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAccessibility) JsonParser.m123345C(json, key, DivAccessibility.INSTANCE.m124609b(), env.getLogger(), env);
            }
        };
        f138854z0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivGalleryTemplate.f138816b0);
            }
        };
        f138777A0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivGalleryTemplate.f138818c0);
            }
        };
        f138778B0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivGalleryTemplate.f138832j0, env.getLogger(), env, DivGalleryTemplate.f138794Q, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivGalleryTemplate.f138794Q : expressionM123354L;
            }
        };
        f138779C0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivBackground>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$BACKGROUND_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivBackground.INSTANCE.m124916b(), env.getLogger(), env);
            }
        };
        f138780D0 = new Function3<String, JSONObject, ParsingEnvironment, DivBorder>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$BORDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivBorder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivBorder) JsonParser.m123345C(json, key, DivBorder.INSTANCE.m124987b(), env.getLogger(), env);
            }
        };
        f138781E0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$COLUMN_COUNT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivGalleryTemplate.f138836l0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f138782F0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$COLUMN_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivGalleryTemplate.f138840n0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f138783G0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivGallery.CrossContentAlignment>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$CROSS_CONTENT_ALIGNMENT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivGallery.CrossContentAlignment.INSTANCE.m125965a(), env.getLogger(), env, DivGalleryTemplate.f138796R, DivGalleryTemplate.f138820d0);
                return expressionM123356N == null ? DivGalleryTemplate.f138796R : expressionM123356N;
            }
        };
        f138784H0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$CROSS_SPACING_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivGalleryTemplate.f138844p0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f138785I0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$DEFAULT_ITEM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivGalleryTemplate.f138846r0, env.getLogger(), env, DivGalleryTemplate.f138798S, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivGalleryTemplate.f138798S : expressionM123354L;
            }
        };
        f138786J0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivDisappearAction>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$DISAPPEAR_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivDisappearAction.INSTANCE.m125563b(), env.getLogger(), env);
            }
        };
        f138787K0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivExtension>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$EXTENSIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivExtension.INSTANCE.m125703b(), env.getLogger(), env);
            }
        };
        f138788L0 = new Function3<String, JSONObject, ParsingEnvironment, DivFocus>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$FOCUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFocus invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivFocus) JsonParser.m123345C(json, key, DivFocus.INSTANCE.m125877b(), env.getLogger(), env);
            }
        };
        f138789M0 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivGalleryTemplate.f138800T : divSize;
            }
        };
        f138790N0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f138791O0 = new Function3<String, JSONObject, ParsingEnvironment, DivCollectionItemBuilder>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$ITEM_BUILDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivCollectionItemBuilder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivCollectionItemBuilder) JsonParser.m123345C(json, key, DivCollectionItemBuilder.INSTANCE.m125090b(), env.getLogger(), env);
            }
        };
        f138793P0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$ITEM_SPACING_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivGalleryTemplate.f138848t0, env.getLogger(), env, DivGalleryTemplate.f138802U, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivGalleryTemplate.f138802U : expressionM123354L;
            }
        };
        f138795Q0 = new Function3<String, JSONObject, ParsingEnvironment, List<Div>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$ITEMS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, Div.INSTANCE.m124533b(), env.getLogger(), env);
            }
        };
        f138797R0 = new Function3<String, JSONObject, ParsingEnvironment, DivLayoutProvider>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$LAYOUT_PROVIDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivLayoutProvider invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivLayoutProvider) JsonParser.m123345C(json, key, DivLayoutProvider.INSTANCE.m127068b(), env.getLogger(), env);
            }
        };
        f138799S0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$MARGINS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f138801T0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivGallery.Orientation>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$ORIENTATION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivGallery.Orientation.INSTANCE.m125971a(), env.getLogger(), env, DivGalleryTemplate.f138804V, DivGalleryTemplate.f138822e0);
                return expressionM123356N == null ? DivGalleryTemplate.f138804V : expressionM123356N;
            }
        };
        f138803U0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$PADDINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f138805V0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$RESTRICT_PARENT_SCROLL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivGalleryTemplate.f138806W, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivGalleryTemplate.f138806W : expressionM123356N;
            }
        };
        f138807W0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$REUSE_ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f138809X0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$ROW_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivGalleryTemplate.f138850v0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f138811Y0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivGallery.ScrollMode>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$SCROLL_MODE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivGallery.ScrollMode.INSTANCE.m125977a(), env.getLogger(), env, DivGalleryTemplate.f138808X, DivGalleryTemplate.f138824f0);
                return expressionM123356N == null ? DivGalleryTemplate.f138808X : expressionM123356N;
            }
        };
        f138813Z0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivGallery.Scrollbar>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$SCROLLBAR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivGallery.Scrollbar.INSTANCE.m125983a(), env.getLogger(), env, DivGalleryTemplate.f138810Y, DivGalleryTemplate.f138826g0);
                return expressionM123356N == null ? DivGalleryTemplate.f138810Y : expressionM123356N;
            }
        };
        f138815a1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$SELECTED_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f138817b1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTooltip>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TOOLTIPS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTooltip.INSTANCE.m129346b(), env.getLogger(), env);
            }
        };
        f138819c1 = new Function3<String, JSONObject, ParsingEnvironment, DivTransform>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TRANSFORM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTransform invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTransform) JsonParser.m123345C(json, key, DivTransform.INSTANCE.m129380b(), env.getLogger(), env);
            }
        };
        f138821d1 = new Function3<String, JSONObject, ParsingEnvironment, DivChangeTransition>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TRANSITION_CHANGE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivChangeTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivChangeTransition) JsonParser.m123345C(json, key, DivChangeTransition.INSTANCE.m125061b(), env.getLogger(), env);
            }
        };
        f138823e1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TRANSITION_IN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f138825f1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TRANSITION_OUT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f138827g1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTransitionTrigger>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TRANSITION_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123359Q(json, key, DivTransitionTrigger.INSTANCE.m129400a(), DivGalleryTemplate.f138851w0, env.getLogger(), env);
            }
        };
        f138829h1 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$TYPE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Object objM123377o = JsonParser.m123377o(json, key, env.getLogger(), env);
                Intrinsics.m151743i(objM123377o, "read(json, key, env.logger, env)");
                return (String) objM123377o;
            }
        };
        f138831i1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTrigger>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$VARIABLE_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTrigger.INSTANCE.m129410b(), env.getLogger(), env);
            }
        };
        f138833j1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVariable>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$VARIABLES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVariable.INSTANCE.m129469b(), env.getLogger(), env);
            }
        };
        f138835k1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivVisibility>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$VISIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivVisibility.INSTANCE.m129679a(), env.getLogger(), env, DivGalleryTemplate.f138812Z, DivGalleryTemplate.f138828h0);
                return expressionM123356N == null ? DivGalleryTemplate.f138812Z : expressionM123356N;
            }
        };
        f138837l1 = new Function3<String, JSONObject, ParsingEnvironment, DivVisibilityAction>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$VISIBILITY_ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVisibilityAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivVisibilityAction) JsonParser.m123345C(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f138839m1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVisibilityAction>>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$VISIBILITY_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f138841n1 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$WIDTH_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivGalleryTemplate.f138814a0 : divSize;
            }
        };
        f138843o1 = new Function2<ParsingEnvironment, JSONObject, DivGalleryTemplate>() { // from class: com.yandex.div2.DivGalleryTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivGalleryTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivGalleryTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivGalleryTemplate(ParsingEnvironment env, DivGalleryTemplate divGalleryTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "accessibility", z2, divGalleryTemplate != null ? divGalleryTemplate.accessibility : null, DivAccessibilityTemplate.INSTANCE.m124632a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.accessibility = fieldM123435s;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "alignment_horizontal", z2, divGalleryTemplate != null ? divGalleryTemplate.alignmentHorizontal : null, DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, f138816b0);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…PER_ALIGNMENT_HORIZONTAL)");
        this.alignmentHorizontal = fieldM123439w;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "alignment_vertical", z2, divGalleryTemplate != null ? divGalleryTemplate.alignmentVertical : null, DivAlignmentVertical.INSTANCE.m124794a(), logger, env, f138818c0);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…ELPER_ALIGNMENT_VERTICAL)");
        this.alignmentVertical = fieldM123439w2;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "alpha", z2, divGalleryTemplate != null ? divGalleryTemplate.alpha : null, ParsingConvertersKt.m123465c(), f138830i0, logger, env, TypeHelpersKt.f135654d);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.alpha = fieldM123438v;
        Field fieldM123414A = JsonTemplateParser.m123414A(json, C23480G2.f163257g, z2, divGalleryTemplate != null ? divGalleryTemplate.background : null, DivBackgroundTemplate.INSTANCE.m124928a(), logger, env);
        Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.background = fieldM123414A;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "border", z2, divGalleryTemplate != null ? divGalleryTemplate.border : null, DivBorderTemplate.INSTANCE.m124997a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.border = fieldM123435s2;
        Field field = divGalleryTemplate != null ? divGalleryTemplate.columnCount : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator = f138834k0;
        TypeHelper typeHelper = TypeHelpersKt.f135652b;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "column_count", z2, field, function1M123466d, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.columnCount = fieldM123438v2;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "column_span", z2, divGalleryTemplate != null ? divGalleryTemplate.columnSpan : null, ParsingConvertersKt.m123466d(), f138838m0, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.columnSpan = fieldM123438v3;
        Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "cross_content_alignment", z2, divGalleryTemplate != null ? divGalleryTemplate.crossContentAlignment : null, DivGallery.CrossContentAlignment.INSTANCE.m125965a(), logger, env, f138820d0);
        Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…_CROSS_CONTENT_ALIGNMENT)");
        this.crossContentAlignment = fieldM123439w3;
        Field fieldM123438v4 = JsonTemplateParser.m123438v(json, "cross_spacing", z2, divGalleryTemplate != null ? divGalleryTemplate.crossSpacing : null, ParsingConvertersKt.m123466d(), f138842o0, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.crossSpacing = fieldM123438v4;
        Field fieldM123438v5 = JsonTemplateParser.m123438v(json, "default_item", z2, divGalleryTemplate != null ? divGalleryTemplate.defaultItem : null, ParsingConvertersKt.m123466d(), f138845q0, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v5, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.defaultItem = fieldM123438v5;
        Field fieldM123414A2 = JsonTemplateParser.m123414A(json, "disappear_actions", z2, divGalleryTemplate != null ? divGalleryTemplate.disappearActions : null, DivDisappearActionTemplate.INSTANCE.m125586a(), logger, env);
        Intrinsics.m151743i(fieldM123414A2, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.disappearActions = fieldM123414A2;
        Field fieldM123414A3 = JsonTemplateParser.m123414A(json, "extensions", z2, divGalleryTemplate != null ? divGalleryTemplate.extensions : null, DivExtensionTemplate.INSTANCE.m125707a(), logger, env);
        Intrinsics.m151743i(fieldM123414A3, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.extensions = fieldM123414A3;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "focus", z2, divGalleryTemplate != null ? divGalleryTemplate.focus : null, DivFocusTemplate.INSTANCE.m125885a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.focus = fieldM123435s3;
        Field field2 = divGalleryTemplate != null ? divGalleryTemplate.height : null;
        DivSizeTemplate.Companion companion = DivSizeTemplate.INSTANCE;
        Field fieldM123435s4 = JsonTemplateParser.m123435s(json, "height", z2, field2, companion.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s4, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.height = fieldM123435s4;
        Field fieldM123431o = JsonTemplateParser.m123431o(json, "id", z2, divGalleryTemplate != null ? divGalleryTemplate.id : null, logger, env);
        Intrinsics.m151743i(fieldM123431o, "readOptionalField(json, … parent?.id, logger, env)");
        this.id = fieldM123431o;
        Field fieldM123435s5 = JsonTemplateParser.m123435s(json, "item_builder", z2, divGalleryTemplate != null ? divGalleryTemplate.itemBuilder : null, DivCollectionItemBuilderTemplate.INSTANCE.m125105a(), logger, env);
        Intrinsics.m151743i(fieldM123435s5, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.itemBuilder = fieldM123435s5;
        Field fieldM123438v6 = JsonTemplateParser.m123438v(json, "item_spacing", z2, divGalleryTemplate != null ? divGalleryTemplate.itemSpacing : null, ParsingConvertersKt.m123466d(), f138847s0, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v6, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.itemSpacing = fieldM123438v6;
        Field fieldM123414A4 = JsonTemplateParser.m123414A(json, "items", z2, divGalleryTemplate != null ? divGalleryTemplate.items : null, DivTemplate.INSTANCE.m128843a(), logger, env);
        Intrinsics.m151743i(fieldM123414A4, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.items = fieldM123414A4;
        Field fieldM123435s6 = JsonTemplateParser.m123435s(json, "layout_provider", z2, divGalleryTemplate != null ? divGalleryTemplate.layoutProvider : null, DivLayoutProviderTemplate.INSTANCE.m127072a(), logger, env);
        Intrinsics.m151743i(fieldM123435s6, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.layoutProvider = fieldM123435s6;
        Field field3 = divGalleryTemplate != null ? divGalleryTemplate.margins : null;
        DivEdgeInsetsTemplate.Companion companion2 = DivEdgeInsetsTemplate.INSTANCE;
        Field fieldM123435s7 = JsonTemplateParser.m123435s(json, "margins", z2, field3, companion2.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s7, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.margins = fieldM123435s7;
        Field fieldM123439w4 = JsonTemplateParser.m123439w(json, "orientation", z2, divGalleryTemplate != null ? divGalleryTemplate.orientation : null, DivGallery.Orientation.INSTANCE.m125971a(), logger, env, f138822e0);
        Intrinsics.m151743i(fieldM123439w4, "readOptionalFieldWithExp… TYPE_HELPER_ORIENTATION)");
        this.orientation = fieldM123439w4;
        Field fieldM123435s8 = JsonTemplateParser.m123435s(json, "paddings", z2, divGalleryTemplate != null ? divGalleryTemplate.paddings : null, companion2.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s8, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.paddings = fieldM123435s8;
        Field fieldM123439w5 = JsonTemplateParser.m123439w(json, "restrict_parent_scroll", z2, divGalleryTemplate != null ? divGalleryTemplate.restrictParentScroll : null, ParsingConvertersKt.m123463a(), logger, env, TypeHelpersKt.f135651a);
        Intrinsics.m151743i(fieldM123439w5, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.restrictParentScroll = fieldM123439w5;
        Field fieldM123437u = JsonTemplateParser.m123437u(json, "reuse_id", z2, divGalleryTemplate != null ? divGalleryTemplate.reuseId : null, logger, env, TypeHelpersKt.f135653c);
        Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.reuseId = fieldM123437u;
        Field fieldM123438v7 = JsonTemplateParser.m123438v(json, "row_span", z2, divGalleryTemplate != null ? divGalleryTemplate.rowSpan : null, ParsingConvertersKt.m123466d(), f138849u0, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v7, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.rowSpan = fieldM123438v7;
        Field fieldM123439w6 = JsonTemplateParser.m123439w(json, "scroll_mode", z2, divGalleryTemplate != null ? divGalleryTemplate.scrollMode : null, DivGallery.ScrollMode.INSTANCE.m125977a(), logger, env, f138824f0);
        Intrinsics.m151743i(fieldM123439w6, "readOptionalFieldWithExp… TYPE_HELPER_SCROLL_MODE)");
        this.scrollMode = fieldM123439w6;
        Field fieldM123439w7 = JsonTemplateParser.m123439w(json, "scrollbar", z2, divGalleryTemplate != null ? divGalleryTemplate.scrollbar : null, DivGallery.Scrollbar.INSTANCE.m125983a(), logger, env, f138826g0);
        Intrinsics.m151743i(fieldM123439w7, "readOptionalFieldWithExp…v, TYPE_HELPER_SCROLLBAR)");
        this.scrollbar = fieldM123439w7;
        Field fieldM123414A5 = JsonTemplateParser.m123414A(json, "selected_actions", z2, divGalleryTemplate != null ? divGalleryTemplate.selectedActions : null, DivActionTemplate.INSTANCE.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A5, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.selectedActions = fieldM123414A5;
        Field fieldM123414A6 = JsonTemplateParser.m123414A(json, "tooltips", z2, divGalleryTemplate != null ? divGalleryTemplate.tooltips : null, DivTooltipTemplate.INSTANCE.m129365a(), logger, env);
        Intrinsics.m151743i(fieldM123414A6, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.tooltips = fieldM123414A6;
        Field fieldM123435s9 = JsonTemplateParser.m123435s(json, "transform", z2, divGalleryTemplate != null ? divGalleryTemplate.transform : null, DivTransformTemplate.INSTANCE.m129386a(), logger, env);
        Intrinsics.m151743i(fieldM123435s9, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transform = fieldM123435s9;
        Field fieldM123435s10 = JsonTemplateParser.m123435s(json, "transition_change", z2, divGalleryTemplate != null ? divGalleryTemplate.transitionChange : null, DivChangeTransitionTemplate.INSTANCE.m125070a(), logger, env);
        Intrinsics.m151743i(fieldM123435s10, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionChange = fieldM123435s10;
        Field field4 = divGalleryTemplate != null ? divGalleryTemplate.transitionIn : null;
        DivAppearanceTransitionTemplate.Companion companion3 = DivAppearanceTransitionTemplate.INSTANCE;
        Field fieldM123435s11 = JsonTemplateParser.m123435s(json, "transition_in", z2, field4, companion3.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s11, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionIn = fieldM123435s11;
        Field fieldM123435s12 = JsonTemplateParser.m123435s(json, "transition_out", z2, divGalleryTemplate != null ? divGalleryTemplate.transitionOut : null, companion3.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s12, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionOut = fieldM123435s12;
        Field fieldM123441y = JsonTemplateParser.m123441y(json, "transition_triggers", z2, divGalleryTemplate != null ? divGalleryTemplate.transitionTriggers : null, DivTransitionTrigger.INSTANCE.m129400a(), f138852x0, logger, env);
        Intrinsics.m151743i(fieldM123441y, "readOptionalListField(js…E_VALIDATOR, logger, env)");
        this.transitionTriggers = fieldM123441y;
        Field fieldM123414A7 = JsonTemplateParser.m123414A(json, "variable_triggers", z2, divGalleryTemplate != null ? divGalleryTemplate.variableTriggers : null, DivTriggerTemplate.INSTANCE.m129429a(), logger, env);
        Intrinsics.m151743i(fieldM123414A7, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variableTriggers = fieldM123414A7;
        Field fieldM123414A8 = JsonTemplateParser.m123414A(json, "variables", z2, divGalleryTemplate != null ? divGalleryTemplate.variables : null, DivVariableTemplate.INSTANCE.m129484a(), logger, env);
        Intrinsics.m151743i(fieldM123414A8, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variables = fieldM123414A8;
        Field fieldM123439w8 = JsonTemplateParser.m123439w(json, "visibility", z2, divGalleryTemplate != null ? divGalleryTemplate.visibility : null, DivVisibility.INSTANCE.m129679a(), logger, env, f138828h0);
        Intrinsics.m151743i(fieldM123439w8, "readOptionalFieldWithExp…, TYPE_HELPER_VISIBILITY)");
        this.visibility = fieldM123439w8;
        Field field5 = divGalleryTemplate != null ? divGalleryTemplate.visibilityAction : null;
        DivVisibilityActionTemplate.Companion companion4 = DivVisibilityActionTemplate.INSTANCE;
        Field fieldM123435s13 = JsonTemplateParser.m123435s(json, "visibility_action", z2, field5, companion4.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123435s13, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.visibilityAction = fieldM123435s13;
        Field fieldM123414A9 = JsonTemplateParser.m123414A(json, "visibility_actions", z2, divGalleryTemplate != null ? divGalleryTemplate.visibilityActions : null, companion4.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123414A9, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.visibilityActions = fieldM123414A9;
        Field fieldM123435s14 = JsonTemplateParser.m123435s(json, "width", z2, divGalleryTemplate != null ? divGalleryTemplate.width : null, companion.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s14, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.width = fieldM123435s14;
    }

    public /* synthetic */ DivGalleryTemplate(ParsingEnvironment parsingEnvironment, DivGalleryTemplate divGalleryTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divGalleryTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final boolean m125994A(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final boolean m125995B(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final boolean m125996C(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final boolean m125997D(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final boolean m125998E(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final boolean m125999F(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final boolean m126000G(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final boolean m126001H(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final boolean m126044r(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final boolean m126045s(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final boolean m126046t(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final boolean m126047v(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final boolean m126048w(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final boolean m126049x(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final boolean m126050y(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final boolean m126051z(long j3) {
        return j3 >= 0;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public DivGallery mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivAccessibility divAccessibility = (DivAccessibility) FieldKt.m123518h(this.accessibility, env, "accessibility", rawData, f138853y0);
        Expression expression = (Expression) FieldKt.m123515e(this.alignmentHorizontal, env, "alignment_horizontal", rawData, f138854z0);
        Expression expression2 = (Expression) FieldKt.m123515e(this.alignmentVertical, env, "alignment_vertical", rawData, f138777A0);
        Expression expression3 = (Expression) FieldKt.m123515e(this.alpha, env, "alpha", rawData, f138778B0);
        if (expression3 == null) {
            expression3 = f138794Q;
        }
        Expression expression4 = expression3;
        List listM123520j = FieldKt.m123520j(this.background, env, C23480G2.f163257g, rawData, null, f138779C0, 8, null);
        DivBorder divBorder = (DivBorder) FieldKt.m123518h(this.border, env, "border", rawData, f138780D0);
        Expression expression5 = (Expression) FieldKt.m123515e(this.columnCount, env, "column_count", rawData, f138781E0);
        Expression expression6 = (Expression) FieldKt.m123515e(this.columnSpan, env, "column_span", rawData, f138782F0);
        Expression expression7 = (Expression) FieldKt.m123515e(this.crossContentAlignment, env, "cross_content_alignment", rawData, f138783G0);
        if (expression7 == null) {
            expression7 = f138796R;
        }
        Expression expression8 = expression7;
        Expression expression9 = (Expression) FieldKt.m123515e(this.crossSpacing, env, "cross_spacing", rawData, f138784H0);
        Expression expression10 = (Expression) FieldKt.m123515e(this.defaultItem, env, "default_item", rawData, f138785I0);
        if (expression10 == null) {
            expression10 = f138798S;
        }
        Expression expression11 = expression10;
        List listM123520j2 = FieldKt.m123520j(this.disappearActions, env, "disappear_actions", rawData, null, f138786J0, 8, null);
        List listM123520j3 = FieldKt.m123520j(this.extensions, env, "extensions", rawData, null, f138787K0, 8, null);
        DivFocus divFocus = (DivFocus) FieldKt.m123518h(this.focus, env, "focus", rawData, f138788L0);
        DivSize divSize = (DivSize) FieldKt.m123518h(this.height, env, "height", rawData, f138789M0);
        if (divSize == null) {
            divSize = f138800T;
        }
        DivSize divSize2 = divSize;
        String str = (String) FieldKt.m123515e(this.id, env, "id", rawData, f138790N0);
        DivCollectionItemBuilder divCollectionItemBuilder = (DivCollectionItemBuilder) FieldKt.m123518h(this.itemBuilder, env, "item_builder", rawData, f138791O0);
        Expression expression12 = (Expression) FieldKt.m123515e(this.itemSpacing, env, "item_spacing", rawData, f138793P0);
        if (expression12 == null) {
            expression12 = f138802U;
        }
        Expression expression13 = expression12;
        List listM123520j4 = FieldKt.m123520j(this.items, env, "items", rawData, null, f138795Q0, 8, null);
        DivLayoutProvider divLayoutProvider = (DivLayoutProvider) FieldKt.m123518h(this.layoutProvider, env, "layout_provider", rawData, f138797R0);
        DivEdgeInsets divEdgeInsets = (DivEdgeInsets) FieldKt.m123518h(this.margins, env, "margins", rawData, f138799S0);
        Expression expression14 = (Expression) FieldKt.m123515e(this.orientation, env, "orientation", rawData, f138801T0);
        if (expression14 == null) {
            expression14 = f138804V;
        }
        Expression expression15 = expression14;
        DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) FieldKt.m123518h(this.paddings, env, "paddings", rawData, f138803U0);
        Expression expression16 = (Expression) FieldKt.m123515e(this.restrictParentScroll, env, "restrict_parent_scroll", rawData, f138805V0);
        if (expression16 == null) {
            expression16 = f138806W;
        }
        Expression expression17 = expression16;
        Expression expression18 = (Expression) FieldKt.m123515e(this.reuseId, env, "reuse_id", rawData, f138807W0);
        Expression expression19 = (Expression) FieldKt.m123515e(this.rowSpan, env, "row_span", rawData, f138809X0);
        Expression expression20 = (Expression) FieldKt.m123515e(this.scrollMode, env, "scroll_mode", rawData, f138811Y0);
        if (expression20 == null) {
            expression20 = f138808X;
        }
        Expression expression21 = expression20;
        Expression expression22 = (Expression) FieldKt.m123515e(this.scrollbar, env, "scrollbar", rawData, f138813Z0);
        if (expression22 == null) {
            expression22 = f138810Y;
        }
        Expression expression23 = expression22;
        List listM123520j5 = FieldKt.m123520j(this.selectedActions, env, "selected_actions", rawData, null, f138815a1, 8, null);
        List listM123520j6 = FieldKt.m123520j(this.tooltips, env, "tooltips", rawData, null, f138817b1, 8, null);
        DivTransform divTransform = (DivTransform) FieldKt.m123518h(this.transform, env, "transform", rawData, f138819c1);
        DivChangeTransition divChangeTransition = (DivChangeTransition) FieldKt.m123518h(this.transitionChange, env, "transition_change", rawData, f138821d1);
        DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) FieldKt.m123518h(this.transitionIn, env, "transition_in", rawData, f138823e1);
        DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) FieldKt.m123518h(this.transitionOut, env, "transition_out", rawData, f138825f1);
        List listM123517g = FieldKt.m123517g(this.transitionTriggers, env, "transition_triggers", rawData, f138851w0, f138827g1);
        List listM123520j7 = FieldKt.m123520j(this.variableTriggers, env, "variable_triggers", rawData, null, f138831i1, 8, null);
        List listM123520j8 = FieldKt.m123520j(this.variables, env, "variables", rawData, null, f138833j1, 8, null);
        Expression expression24 = (Expression) FieldKt.m123515e(this.visibility, env, "visibility", rawData, f138835k1);
        if (expression24 == null) {
            expression24 = f138812Z;
        }
        Expression expression25 = expression24;
        DivVisibilityAction divVisibilityAction = (DivVisibilityAction) FieldKt.m123518h(this.visibilityAction, env, "visibility_action", rawData, f138837l1);
        List listM123520j9 = FieldKt.m123520j(this.visibilityActions, env, "visibility_actions", rawData, null, f138839m1, 8, null);
        DivSize divSize3 = (DivSize) FieldKt.m123518h(this.width, env, "width", rawData, f138841n1);
        if (divSize3 == null) {
            divSize3 = f138814a0;
        }
        return new DivGallery(divAccessibility, expression, expression2, expression4, listM123520j, divBorder, expression5, expression6, expression8, expression9, expression11, listM123520j2, listM123520j3, divFocus, divSize2, str, divCollectionItemBuilder, expression13, listM123520j4, divLayoutProvider, divEdgeInsets, expression15, divEdgeInsets2, expression17, expression18, expression19, expression21, expression23, listM123520j5, listM123520j6, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123517g, listM123520j7, listM123520j8, expression25, divVisibilityAction, listM123520j9, divSize3);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "accessibility", this.accessibility);
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_horizontal", this.alignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivGalleryTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_vertical", this.alignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivGalleryTemplate$writeToJSON$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "alpha", this.alpha);
        JsonTemplateParserKt.m123449g(jSONObject, C23480G2.f163257g, this.background);
        JsonTemplateParserKt.m123451i(jSONObject, "border", this.border);
        JsonTemplateParserKt.m123447e(jSONObject, "column_count", this.columnCount);
        JsonTemplateParserKt.m123447e(jSONObject, "column_span", this.columnSpan);
        JsonTemplateParserKt.m123448f(jSONObject, "cross_content_alignment", this.crossContentAlignment, new Function1<DivGallery.CrossContentAlignment, String>() { // from class: com.yandex.div2.DivGalleryTemplate$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivGallery.CrossContentAlignment v2) {
                Intrinsics.m151744j(v2, "v");
                return DivGallery.CrossContentAlignment.INSTANCE.m125966b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "cross_spacing", this.crossSpacing);
        JsonTemplateParserKt.m123447e(jSONObject, "default_item", this.defaultItem);
        JsonTemplateParserKt.m123449g(jSONObject, "disappear_actions", this.disappearActions);
        JsonTemplateParserKt.m123449g(jSONObject, "extensions", this.extensions);
        JsonTemplateParserKt.m123451i(jSONObject, "focus", this.focus);
        JsonTemplateParserKt.m123451i(jSONObject, "height", this.height);
        JsonTemplateParserKt.m123446d(jSONObject, "id", this.id, null, 4, null);
        JsonTemplateParserKt.m123451i(jSONObject, "item_builder", this.itemBuilder);
        JsonTemplateParserKt.m123447e(jSONObject, "item_spacing", this.itemSpacing);
        JsonTemplateParserKt.m123449g(jSONObject, "items", this.items);
        JsonTemplateParserKt.m123451i(jSONObject, "layout_provider", this.layoutProvider);
        JsonTemplateParserKt.m123451i(jSONObject, "margins", this.margins);
        JsonTemplateParserKt.m123448f(jSONObject, "orientation", this.orientation, new Function1<DivGallery.Orientation, String>() { // from class: com.yandex.div2.DivGalleryTemplate$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivGallery.Orientation v2) {
                Intrinsics.m151744j(v2, "v");
                return DivGallery.Orientation.INSTANCE.m125972b(v2);
            }
        });
        JsonTemplateParserKt.m123451i(jSONObject, "paddings", this.paddings);
        JsonTemplateParserKt.m123447e(jSONObject, "restrict_parent_scroll", this.restrictParentScroll);
        JsonTemplateParserKt.m123447e(jSONObject, "reuse_id", this.reuseId);
        JsonTemplateParserKt.m123447e(jSONObject, "row_span", this.rowSpan);
        JsonTemplateParserKt.m123448f(jSONObject, "scroll_mode", this.scrollMode, new Function1<DivGallery.ScrollMode, String>() { // from class: com.yandex.div2.DivGalleryTemplate$writeToJSON$5
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivGallery.ScrollMode v2) {
                Intrinsics.m151744j(v2, "v");
                return DivGallery.ScrollMode.INSTANCE.m125978b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "scrollbar", this.scrollbar, new Function1<DivGallery.Scrollbar, String>() { // from class: com.yandex.div2.DivGalleryTemplate$writeToJSON$6
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivGallery.Scrollbar v2) {
                Intrinsics.m151744j(v2, "v");
                return DivGallery.Scrollbar.INSTANCE.m125984b(v2);
            }
        });
        JsonTemplateParserKt.m123449g(jSONObject, "selected_actions", this.selectedActions);
        JsonTemplateParserKt.m123449g(jSONObject, "tooltips", this.tooltips);
        JsonTemplateParserKt.m123451i(jSONObject, "transform", this.transform);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_change", this.transitionChange);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_in", this.transitionIn);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_out", this.transitionOut);
        JsonTemplateParserKt.m123450h(jSONObject, "transition_triggers", this.transitionTriggers, new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivGalleryTemplate$writeToJSON$7
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "gallery", null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "variable_triggers", this.variableTriggers);
        JsonTemplateParserKt.m123449g(jSONObject, "variables", this.variables);
        JsonTemplateParserKt.m123448f(jSONObject, "visibility", this.visibility, new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivGalleryTemplate$writeToJSON$8
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivVisibility v2) {
                Intrinsics.m151744j(v2, "v");
                return DivVisibility.INSTANCE.m129680b(v2);
            }
        });
        JsonTemplateParserKt.m123451i(jSONObject, "visibility_action", this.visibilityAction);
        JsonTemplateParserKt.m123449g(jSONObject, "visibility_actions", this.visibilityActions);
        JsonTemplateParserKt.m123451i(jSONObject, "width", this.width);
        return jSONObject;
    }
}
