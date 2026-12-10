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
@Metadata(m150670d1 = {"\u0000º\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 \u008f\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0004\u0090\u0001\u0091\u0001B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0015R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0015R \u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0015R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0015R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0015R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002000\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0015R \u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0015R \u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0015R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0015R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010\u0015R \u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0015R \u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0015R \u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bD\u0010\u0015R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020F0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0015R\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020I0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bJ\u0010\u0015R\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020L0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bM\u0010\u0015R\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020O0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R \u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u0010\u0015R \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0015R\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020W0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bX\u0010\u0015R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020Z0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0015R \u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u0010\u0015R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020_0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b`\u0010\u0015R \u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020b0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010\u0015R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020_0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\be\u0010\u0015R \u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020L0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bg\u0010\u0015R \u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bi\u0010\u0015R \u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bk\u0010\u0015R\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020Z0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bm\u0010\u0015R \u0010q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020o0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010\u0015R\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020r0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bs\u0010\u0015R\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020u0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bv\u0010\u0015R\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020x0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\by\u0010\u0015R\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020x0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b{\u0010\u0015R \u0010\u007f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020}0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b~\u0010\u0015R\"\u0010\u0081\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0080\u00010\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R#\u0010\u0084\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0082\u00010\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u0015R#\u0010\u0087\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0085\u00010 0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010\u0015R\u001d\u0010\u008a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010\u0015R#\u0010\u008c\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0088\u00010\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\u0015R\u001c\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020I0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010\u0015¨\u0006\u0092\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivContainerTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivContainer;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivContainerTemplate;ZLorg/json/JSONObject;)V", "rawData", "N", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivContainer;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivAccessibilityTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "accessibility", "Lcom/yandex/div2/DivActionTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "action", "Lcom/yandex/div2/DivAnimationTemplate;", "c", "actionAnimation", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "actions", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "e", "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "f", "alignmentVertical", "", "g", "alpha", "Lcom/yandex/div2/DivAspectTemplate;", "h", "aspect", "Lcom/yandex/div2/DivBackgroundTemplate;", "i", C23480G2.f163257g, "Lcom/yandex/div2/DivBorderTemplate;", "j", "border", CampaignEx.JSON_KEY_AD_K, "clipToBounds", "", "l", "columnSpan", "Lcom/yandex/div2/DivContentAlignmentHorizontal;", "m", "contentAlignmentHorizontal", "Lcom/yandex/div2/DivContentAlignmentVertical;", C13832nb.f102296q, "contentAlignmentVertical", "Lcom/yandex/div2/DivDisappearActionTemplate;", "o", "disappearActions", TtmlNode.TAG_P, "doubletapActions", "Lcom/yandex/div2/DivExtensionTemplate;", CampaignEx.JSON_KEY_AD_Q, "extensions", "Lcom/yandex/div2/DivFocusTemplate;", "r", "focus", "Lcom/yandex/div2/DivSizeTemplate;", "s", "height", "", "t", "id", "Lcom/yandex/div2/DivCollectionItemBuilderTemplate;", "itemBuilder", "Lcom/yandex/div2/DivTemplate;", "v", "items", "Lcom/yandex/div2/DivContainer$LayoutMode;", "w", "layoutMode", "Lcom/yandex/div2/DivLayoutProviderTemplate;", "x", "layoutProvider", "Lcom/yandex/div2/DivContainerTemplate$SeparatorTemplate;", "y", "lineSeparator", "z", "longtapActions", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", "A", "margins", "Lcom/yandex/div2/DivContainer$Orientation;", "B", "orientation", "C", "paddings", "D", "reuseId", "E", "rowSpan", "F", "selectedActions", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "separator", "Lcom/yandex/div2/DivTooltipTemplate;", "H", "tooltips", "Lcom/yandex/div2/DivTransformTemplate;", "I", "transform", "Lcom/yandex/div2/DivChangeTransitionTemplate;", "J", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransitionTemplate;", "K", "transitionIn", "L", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "M", "transitionTriggers", "Lcom/yandex/div2/DivTriggerTemplate;", "variableTriggers", "Lcom/yandex/div2/DivVariableTemplate;", "O", "variables", "Lcom/yandex/div2/DivVisibility;", "P", "visibility", "Lcom/yandex/div2/DivVisibilityActionTemplate;", "Q", "visibilityAction", "R", "visibilityActions", "S", "width", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Companion", "SeparatorTemplate", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivContainerTemplate implements JSONSerializable, JsonTemplate<DivContainer> {

    /* JADX INFO: renamed from: A0 */
    private static final Function3 f137690A0;

    /* JADX INFO: renamed from: B0 */
    private static final Function3 f137691B0;

    /* JADX INFO: renamed from: C0 */
    private static final Function3 f137692C0;

    /* JADX INFO: renamed from: D0 */
    private static final Function3 f137693D0;

    /* JADX INFO: renamed from: E0 */
    private static final Function3 f137694E0;

    /* JADX INFO: renamed from: F0 */
    private static final Function3 f137695F0;

    /* JADX INFO: renamed from: G0 */
    private static final Function3 f137696G0;

    /* JADX INFO: renamed from: H0 */
    private static final Function3 f137697H0;

    /* JADX INFO: renamed from: I0 */
    private static final Function3 f137698I0;

    /* JADX INFO: renamed from: J0 */
    private static final Function3 f137699J0;

    /* JADX INFO: renamed from: K0 */
    private static final Function3 f137700K0;

    /* JADX INFO: renamed from: L0 */
    private static final Function3 f137701L0;

    /* JADX INFO: renamed from: M0 */
    private static final Function3 f137702M0;

    /* JADX INFO: renamed from: N0 */
    private static final Function3 f137703N0;

    /* JADX INFO: renamed from: O0 */
    private static final Function3 f137704O0;

    /* JADX INFO: renamed from: P0 */
    private static final Function3 f137705P0;

    /* JADX INFO: renamed from: Q0 */
    private static final Function3 f137706Q0;

    /* JADX INFO: renamed from: R0 */
    private static final Function3 f137707R0;

    /* JADX INFO: renamed from: S0 */
    private static final Function3 f137708S0;

    /* JADX INFO: renamed from: T0 */
    private static final Function3 f137710T0;

    /* JADX INFO: renamed from: U */
    private static final DivAnimation f137711U;

    /* JADX INFO: renamed from: U0 */
    private static final Function3 f137712U0;

    /* JADX INFO: renamed from: V */
    private static final Expression f137713V;

    /* JADX INFO: renamed from: V0 */
    private static final Function3 f137714V0;

    /* JADX INFO: renamed from: W */
    private static final Expression f137715W;

    /* JADX INFO: renamed from: W0 */
    private static final Function3 f137716W0;

    /* JADX INFO: renamed from: X */
    private static final Expression f137717X;

    /* JADX INFO: renamed from: X0 */
    private static final Function3 f137718X0;

    /* JADX INFO: renamed from: Y */
    private static final Expression f137719Y;

    /* JADX INFO: renamed from: Y0 */
    private static final Function3 f137720Y0;

    /* JADX INFO: renamed from: Z */
    private static final DivSize.WrapContent f137721Z;

    /* JADX INFO: renamed from: Z0 */
    private static final Function3 f137722Z0;

    /* JADX INFO: renamed from: a0 */
    private static final Expression f137723a0;

    /* JADX INFO: renamed from: a1 */
    private static final Function3 f137724a1;

    /* JADX INFO: renamed from: b0 */
    private static final Expression f137725b0;

    /* JADX INFO: renamed from: b1 */
    private static final Function3 f137726b1;

    /* JADX INFO: renamed from: c0 */
    private static final Expression f137727c0;

    /* JADX INFO: renamed from: c1 */
    private static final Function3 f137728c1;

    /* JADX INFO: renamed from: d0 */
    private static final DivSize.MatchParent f137729d0;

    /* JADX INFO: renamed from: d1 */
    private static final Function3 f137730d1;

    /* JADX INFO: renamed from: e0 */
    private static final TypeHelper f137731e0;

    /* JADX INFO: renamed from: e1 */
    private static final Function3 f137732e1;

    /* JADX INFO: renamed from: f0 */
    private static final TypeHelper f137733f0;

    /* JADX INFO: renamed from: f1 */
    private static final Function3 f137734f1;

    /* JADX INFO: renamed from: g0 */
    private static final TypeHelper f137735g0;

    /* JADX INFO: renamed from: g1 */
    private static final Function3 f137736g1;

    /* JADX INFO: renamed from: h0 */
    private static final TypeHelper f137737h0;

    /* JADX INFO: renamed from: h1 */
    private static final Function3 f137738h1;

    /* JADX INFO: renamed from: i0 */
    private static final TypeHelper f137739i0;

    /* JADX INFO: renamed from: i1 */
    private static final Function3 f137740i1;

    /* JADX INFO: renamed from: j0 */
    private static final TypeHelper f137741j0;

    /* JADX INFO: renamed from: j1 */
    private static final Function3 f137742j1;

    /* JADX INFO: renamed from: k0 */
    private static final TypeHelper f137743k0;

    /* JADX INFO: renamed from: k1 */
    private static final Function3 f137744k1;

    /* JADX INFO: renamed from: l0 */
    private static final ValueValidator f137745l0;

    /* JADX INFO: renamed from: l1 */
    private static final Function3 f137746l1;

    /* JADX INFO: renamed from: m0 */
    private static final ValueValidator f137747m0;

    /* JADX INFO: renamed from: m1 */
    private static final Function3 f137748m1;

    /* JADX INFO: renamed from: n0 */
    private static final ValueValidator f137749n0;

    /* JADX INFO: renamed from: n1 */
    private static final Function2 f137750n1;

    /* JADX INFO: renamed from: o0 */
    private static final ValueValidator f137751o0;

    /* JADX INFO: renamed from: p0 */
    private static final ValueValidator f137752p0;

    /* JADX INFO: renamed from: q0 */
    private static final ValueValidator f137753q0;

    /* JADX INFO: renamed from: r0 */
    private static final ListValidator f137754r0;

    /* JADX INFO: renamed from: s0 */
    private static final ListValidator f137755s0;

    /* JADX INFO: renamed from: t0 */
    private static final Function3 f137756t0;

    /* JADX INFO: renamed from: u0 */
    private static final Function3 f137757u0;

    /* JADX INFO: renamed from: v0 */
    private static final Function3 f137758v0;

    /* JADX INFO: renamed from: w0 */
    private static final Function3 f137759w0;

    /* JADX INFO: renamed from: x0 */
    private static final Function3 f137760x0;

    /* JADX INFO: renamed from: y0 */
    private static final Function3 f137761y0;

    /* JADX INFO: renamed from: z0 */
    private static final Function3 f137762z0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Field margins;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Field orientation;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Field paddings;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Field reuseId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Field rowSpan;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Field selectedActions;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Field separator;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Field tooltips;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Field transform;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Field transitionChange;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Field transitionIn;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Field transitionOut;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final Field transitionTriggers;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Field variableTriggers;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Field variables;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final Field visibility;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final Field visibilityAction;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final Field visibilityActions;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final Field width;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field accessibility;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field action;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field actionAnimation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field actions;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Field alignmentHorizontal;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Field alignmentVertical;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Field alpha;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Field aspect;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Field background;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Field border;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Field clipToBounds;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Field columnSpan;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Field contentAlignmentHorizontal;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Field contentAlignmentVertical;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Field disappearActions;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Field doubletapActions;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Field extensions;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Field focus;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Field height;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Field id;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Field itemBuilder;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Field items;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Field layoutMode;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Field layoutProvider;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Field lineSeparator;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Field longtapActions;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001!B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015¨\u0006\""}, m150671d2 = {"Lcom/yandex/div2/DivContainerTemplate$SeparatorTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivContainer$Separator;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivContainerTemplate$SeparatorTemplate;ZLorg/json/JSONObject;)V", "rawData", "f", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivContainer$Separator;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "margins", "Lcom/yandex/div/json/expressions/Expression;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "showAtEnd", "c", "showAtStart", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "showBetween", "Lcom/yandex/div2/DivDrawableTemplate;", "e", TtmlNode.TAG_STYLE, "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class SeparatorTemplate implements JSONSerializable, JsonTemplate<DivContainer.Separator> {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: g */
        private static final Expression f137863g;

        /* JADX INFO: renamed from: h */
        private static final Expression f137864h;

        /* JADX INFO: renamed from: i */
        private static final Expression f137865i;

        /* JADX INFO: renamed from: j */
        private static final Function3 f137866j;

        /* JADX INFO: renamed from: k */
        private static final Function3 f137867k;

        /* JADX INFO: renamed from: l */
        private static final Function3 f137868l;

        /* JADX INFO: renamed from: m */
        private static final Function3 f137869m;

        /* JADX INFO: renamed from: n */
        private static final Function3 f137870n;

        /* JADX INFO: renamed from: o */
        private static final Function2 f137871o;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field margins;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Field showAtEnd;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Field showAtStart;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Field showBetween;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Field style;

        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, m150671d2 = {"Lcom/yandex/div2/DivContainerTemplate$SeparatorTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivContainerTemplate$SeparatorTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "", "SHOW_AT_END_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "SHOW_AT_START_DEFAULT_VALUE", "SHOW_BETWEEN_DEFAULT_VALUE", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function2 m125284a() {
                return SeparatorTemplate.f137871o;
            }
        }

        static {
            Expression.Companion companion = Expression.INSTANCE;
            Boolean bool = Boolean.FALSE;
            f137863g = companion.m124188a(bool);
            f137864h = companion.m124188a(bool);
            f137865i = companion.m124188a(Boolean.TRUE);
            f137866j = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivContainerTemplate$SeparatorTemplate$Companion$MARGINS_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
                }
            };
            f137867k = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivContainerTemplate$SeparatorTemplate$Companion$SHOW_AT_END_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivContainerTemplate.SeparatorTemplate.f137863g, TypeHelpersKt.f135651a);
                    return expressionM123356N == null ? DivContainerTemplate.SeparatorTemplate.f137863g : expressionM123356N;
                }
            };
            f137868l = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivContainerTemplate$SeparatorTemplate$Companion$SHOW_AT_START_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivContainerTemplate.SeparatorTemplate.f137864h, TypeHelpersKt.f135651a);
                    return expressionM123356N == null ? DivContainerTemplate.SeparatorTemplate.f137864h : expressionM123356N;
                }
            };
            f137869m = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivContainerTemplate$SeparatorTemplate$Companion$SHOW_BETWEEN_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivContainerTemplate.SeparatorTemplate.f137865i, TypeHelpersKt.f135651a);
                    return expressionM123356N == null ? DivContainerTemplate.SeparatorTemplate.f137865i : expressionM123356N;
                }
            };
            f137870n = new Function3<String, JSONObject, ParsingEnvironment, DivDrawable>() { // from class: com.yandex.div2.DivContainerTemplate$SeparatorTemplate$Companion$STYLE_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivDrawable invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Object objM123381s = JsonParser.m123381s(json, key, DivDrawable.INSTANCE.m125610b(), env.getLogger(), env);
                    Intrinsics.m151743i(objM123381s, "read(json, key, DivDrawa…CREATOR, env.logger, env)");
                    return (DivDrawable) objM123381s;
                }
            };
            f137871o = new Function2<ParsingEnvironment, JSONObject, SeparatorTemplate>() { // from class: com.yandex.div2.DivContainerTemplate$SeparatorTemplate$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivContainerTemplate.SeparatorTemplate invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return new DivContainerTemplate.SeparatorTemplate(env, null, false, it, 6, null);
                }
            };
        }

        public SeparatorTemplate(ParsingEnvironment env, SeparatorTemplate separatorTemplate, boolean z2, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Field fieldM123435s = JsonTemplateParser.m123435s(json, "margins", z2, separatorTemplate != null ? separatorTemplate.margins : null, DivEdgeInsetsTemplate.INSTANCE.m125690a(), logger, env);
            Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.margins = fieldM123435s;
            Field field = separatorTemplate != null ? separatorTemplate.showAtEnd : null;
            Function1 function1M123463a = ParsingConvertersKt.m123463a();
            TypeHelper typeHelper = TypeHelpersKt.f135651a;
            Field fieldM123439w = JsonTemplateParser.m123439w(json, "show_at_end", z2, field, function1M123463a, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
            this.showAtEnd = fieldM123439w;
            Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "show_at_start", z2, separatorTemplate != null ? separatorTemplate.showAtStart : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
            this.showAtStart = fieldM123439w2;
            Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "show_between", z2, separatorTemplate != null ? separatorTemplate.showBetween : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
            this.showBetween = fieldM123439w3;
            Field fieldM123424h = JsonTemplateParser.m123424h(json, TtmlNode.TAG_STYLE, z2, separatorTemplate != null ? separatorTemplate.style : null, DivDrawableTemplate.INSTANCE.m125618a(), logger, env);
            Intrinsics.m151743i(fieldM123424h, "readField(json, \"style\",…ate.CREATOR, logger, env)");
            this.style = fieldM123424h;
        }

        public /* synthetic */ SeparatorTemplate(ParsingEnvironment parsingEnvironment, SeparatorTemplate separatorTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(parsingEnvironment, (i3 & 2) != 0 ? null : separatorTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
        }

        @Override // com.yandex.div.json.JsonTemplate
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public DivContainer.Separator mo124140a(ParsingEnvironment env, JSONObject rawData) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(rawData, "rawData");
            DivEdgeInsets divEdgeInsets = (DivEdgeInsets) FieldKt.m123518h(this.margins, env, "margins", rawData, f137866j);
            Expression expression = (Expression) FieldKt.m123515e(this.showAtEnd, env, "show_at_end", rawData, f137867k);
            if (expression == null) {
                expression = f137863g;
            }
            Expression expression2 = expression;
            Expression expression3 = (Expression) FieldKt.m123515e(this.showAtStart, env, "show_at_start", rawData, f137868l);
            if (expression3 == null) {
                expression3 = f137864h;
            }
            Expression expression4 = expression3;
            Expression expression5 = (Expression) FieldKt.m123515e(this.showBetween, env, "show_between", rawData, f137869m);
            if (expression5 == null) {
                expression5 = f137865i;
            }
            return new DivContainer.Separator(divEdgeInsets, expression2, expression4, expression5, (DivDrawable) FieldKt.m123521k(this.style, env, TtmlNode.TAG_STYLE, rawData, f137870n));
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonTemplateParserKt.m123451i(jSONObject, "margins", this.margins);
            JsonTemplateParserKt.m123447e(jSONObject, "show_at_end", this.showAtEnd);
            JsonTemplateParserKt.m123447e(jSONObject, "show_at_start", this.showAtStart);
            JsonTemplateParserKt.m123447e(jSONObject, "show_between", this.showBetween);
            JsonTemplateParserKt.m123451i(jSONObject, TtmlNode.TAG_STYLE, this.style);
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        Expression expressionM124188a = companion.m124188a(100L);
        Expression expressionM124188a2 = companion.m124188a(Double.valueOf(0.6d));
        Expression expressionM124188a3 = companion.m124188a(DivAnimation.Name.FADE);
        Double dValueOf = Double.valueOf(1.0d);
        f137711U = new DivAnimation(expressionM124188a, expressionM124188a2, null, null, expressionM124188a3, null, null, companion.m124188a(dValueOf), 108, null);
        f137713V = companion.m124188a(dValueOf);
        f137715W = companion.m124188a(Boolean.TRUE);
        f137717X = companion.m124188a(DivContentAlignmentHorizontal.START);
        f137719Y = companion.m124188a(DivContentAlignmentVertical.TOP);
        f137721Z = new DivSize.WrapContent(new DivWrapContentSize(null, null, null == true ? 1 : 0, 7, null));
        f137723a0 = companion.m124188a(DivContainer.LayoutMode.NO_WRAP);
        f137725b0 = companion.m124188a(DivContainer.Orientation.VERTICAL);
        f137727c0 = companion.m124188a(DivVisibility.VISIBLE);
        f137729d0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f137731e0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f137733f0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f137735g0 = companion2.m123481a(ArraysKt.m150994p0(DivContentAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TYPE_HELPER_CONTENT_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivContentAlignmentHorizontal);
            }
        });
        f137737h0 = companion2.m123481a(ArraysKt.m150994p0(DivContentAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TYPE_HELPER_CONTENT_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivContentAlignmentVertical);
            }
        });
        f137739i0 = companion2.m123481a(ArraysKt.m150994p0(DivContainer.LayoutMode.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TYPE_HELPER_LAYOUT_MODE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivContainer.LayoutMode);
            }
        });
        f137741j0 = companion2.m123481a(ArraysKt.m150994p0(DivContainer.Orientation.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TYPE_HELPER_ORIENTATION$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivContainer.Orientation);
            }
        });
        f137743k0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f137745l0 = new ValueValidator() { // from class: com.yandex.div2.u0
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivContainerTemplate.m125208j(((Double) obj).doubleValue());
            }
        };
        f137747m0 = new ValueValidator() { // from class: com.yandex.div2.v0
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivContainerTemplate.m125209k(((Double) obj).doubleValue());
            }
        };
        f137749n0 = new ValueValidator() { // from class: com.yandex.div2.w0
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivContainerTemplate.m125210l(((Long) obj).longValue());
            }
        };
        f137751o0 = new ValueValidator() { // from class: com.yandex.div2.x0
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivContainerTemplate.m125211m(((Long) obj).longValue());
            }
        };
        f137752p0 = new ValueValidator() { // from class: com.yandex.div2.y0
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivContainerTemplate.m125212n(((Long) obj).longValue());
            }
        };
        f137753q0 = new ValueValidator() { // from class: com.yandex.div2.z0
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivContainerTemplate.m125213o(((Long) obj).longValue());
            }
        };
        f137754r0 = new ListValidator() { // from class: com.yandex.div2.a1
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivContainerTemplate.m125215q(list);
            }
        };
        f137755s0 = new ListValidator() { // from class: com.yandex.div2.b1
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivContainerTemplate.m125214p(list);
            }
        };
        f137756t0 = new Function3<String, JSONObject, ParsingEnvironment, DivAccessibility>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ACCESSIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibility invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAccessibility) JsonParser.m123345C(json, key, DivAccessibility.INSTANCE.m124609b(), env.getLogger(), env);
            }
        };
        f137757u0 = new Function3<String, JSONObject, ParsingEnvironment, DivAction>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAction) JsonParser.m123345C(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f137758v0 = new Function3<String, JSONObject, ParsingEnvironment, DivAnimation>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ACTION_ANIMATION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAnimation invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivAnimation divAnimation = (DivAnimation) JsonParser.m123345C(json, key, DivAnimation.INSTANCE.m124812b(), env.getLogger(), env);
                return divAnimation == null ? DivContainerTemplate.f137711U : divAnimation;
            }
        };
        f137759w0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f137760x0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivContainerTemplate.f137731e0);
            }
        };
        f137761y0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivContainerTemplate.f137733f0);
            }
        };
        f137762z0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivContainerTemplate.f137747m0, env.getLogger(), env, DivContainerTemplate.f137713V, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivContainerTemplate.f137713V : expressionM123354L;
            }
        };
        f137690A0 = new Function3<String, JSONObject, ParsingEnvironment, DivAspect>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ASPECT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAspect invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAspect) JsonParser.m123345C(json, key, DivAspect.INSTANCE.m124902b(), env.getLogger(), env);
            }
        };
        f137691B0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivBackground>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$BACKGROUND_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivBackground.INSTANCE.m124916b(), env.getLogger(), env);
            }
        };
        f137692C0 = new Function3<String, JSONObject, ParsingEnvironment, DivBorder>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$BORDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivBorder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivBorder) JsonParser.m123345C(json, key, DivBorder.INSTANCE.m124987b(), env.getLogger(), env);
            }
        };
        f137693D0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$CLIP_TO_BOUNDS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivContainerTemplate.f137715W, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivContainerTemplate.f137715W : expressionM123356N;
            }
        };
        f137694E0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$COLUMN_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivContainerTemplate.f137751o0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f137695F0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivContentAlignmentHorizontal>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$CONTENT_ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivContentAlignmentHorizontal.INSTANCE.m125302a(), env.getLogger(), env, DivContainerTemplate.f137717X, DivContainerTemplate.f137735g0);
                return expressionM123356N == null ? DivContainerTemplate.f137717X : expressionM123356N;
            }
        };
        f137696G0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivContentAlignmentVertical>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$CONTENT_ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivContentAlignmentVertical.INSTANCE.m125308a(), env.getLogger(), env, DivContainerTemplate.f137719Y, DivContainerTemplate.f137737h0);
                return expressionM123356N == null ? DivContainerTemplate.f137719Y : expressionM123356N;
            }
        };
        f137697H0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivDisappearAction>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$DISAPPEAR_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivDisappearAction.INSTANCE.m125563b(), env.getLogger(), env);
            }
        };
        f137698I0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$DOUBLETAP_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f137699J0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivExtension>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$EXTENSIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivExtension.INSTANCE.m125703b(), env.getLogger(), env);
            }
        };
        f137700K0 = new Function3<String, JSONObject, ParsingEnvironment, DivFocus>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$FOCUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFocus invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivFocus) JsonParser.m123345C(json, key, DivFocus.INSTANCE.m125877b(), env.getLogger(), env);
            }
        };
        f137701L0 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivContainerTemplate.f137721Z : divSize;
            }
        };
        f137702M0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f137703N0 = new Function3<String, JSONObject, ParsingEnvironment, DivCollectionItemBuilder>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ITEM_BUILDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivCollectionItemBuilder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivCollectionItemBuilder) JsonParser.m123345C(json, key, DivCollectionItemBuilder.INSTANCE.m125090b(), env.getLogger(), env);
            }
        };
        f137704O0 = new Function3<String, JSONObject, ParsingEnvironment, List<Div>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ITEMS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, Div.INSTANCE.m124533b(), env.getLogger(), env);
            }
        };
        f137705P0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivContainer.LayoutMode>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$LAYOUT_MODE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivContainer.LayoutMode.INSTANCE.m125163a(), env.getLogger(), env, DivContainerTemplate.f137723a0, DivContainerTemplate.f137739i0);
                return expressionM123356N == null ? DivContainerTemplate.f137723a0 : expressionM123356N;
            }
        };
        f137706Q0 = new Function3<String, JSONObject, ParsingEnvironment, DivLayoutProvider>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$LAYOUT_PROVIDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivLayoutProvider invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivLayoutProvider) JsonParser.m123345C(json, key, DivLayoutProvider.INSTANCE.m127068b(), env.getLogger(), env);
            }
        };
        f137707R0 = new Function3<String, JSONObject, ParsingEnvironment, DivContainer.Separator>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$LINE_SEPARATOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivContainer.Separator invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivContainer.Separator) JsonParser.m123345C(json, key, DivContainer.Separator.INSTANCE.m125177b(), env.getLogger(), env);
            }
        };
        f137708S0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$LONGTAP_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f137710T0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$MARGINS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f137712U0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivContainer.Orientation>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ORIENTATION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivContainer.Orientation.INSTANCE.m125169a(), env.getLogger(), env, DivContainerTemplate.f137725b0, DivContainerTemplate.f137741j0);
                return expressionM123356N == null ? DivContainerTemplate.f137725b0 : expressionM123356N;
            }
        };
        f137714V0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$PADDINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f137716W0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$REUSE_ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f137718X0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$ROW_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivContainerTemplate.f137753q0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f137720Y0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$SELECTED_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f137722Z0 = new Function3<String, JSONObject, ParsingEnvironment, DivContainer.Separator>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$SEPARATOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivContainer.Separator invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivContainer.Separator) JsonParser.m123345C(json, key, DivContainer.Separator.INSTANCE.m125177b(), env.getLogger(), env);
            }
        };
        f137724a1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTooltip>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TOOLTIPS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTooltip.INSTANCE.m129346b(), env.getLogger(), env);
            }
        };
        f137726b1 = new Function3<String, JSONObject, ParsingEnvironment, DivTransform>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TRANSFORM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTransform invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTransform) JsonParser.m123345C(json, key, DivTransform.INSTANCE.m129380b(), env.getLogger(), env);
            }
        };
        f137728c1 = new Function3<String, JSONObject, ParsingEnvironment, DivChangeTransition>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TRANSITION_CHANGE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivChangeTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivChangeTransition) JsonParser.m123345C(json, key, DivChangeTransition.INSTANCE.m125061b(), env.getLogger(), env);
            }
        };
        f137730d1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TRANSITION_IN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f137732e1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TRANSITION_OUT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f137734f1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTransitionTrigger>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TRANSITION_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123359Q(json, key, DivTransitionTrigger.INSTANCE.m129400a(), DivContainerTemplate.f137754r0, env.getLogger(), env);
            }
        };
        f137736g1 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$TYPE_READER$1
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
        f137738h1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTrigger>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$VARIABLE_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTrigger.INSTANCE.m129410b(), env.getLogger(), env);
            }
        };
        f137740i1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVariable>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$VARIABLES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVariable.INSTANCE.m129469b(), env.getLogger(), env);
            }
        };
        f137742j1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivVisibility>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$VISIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivVisibility.INSTANCE.m129679a(), env.getLogger(), env, DivContainerTemplate.f137727c0, DivContainerTemplate.f137743k0);
                return expressionM123356N == null ? DivContainerTemplate.f137727c0 : expressionM123356N;
            }
        };
        f137744k1 = new Function3<String, JSONObject, ParsingEnvironment, DivVisibilityAction>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$VISIBILITY_ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVisibilityAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivVisibilityAction) JsonParser.m123345C(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f137746l1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVisibilityAction>>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$VISIBILITY_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f137748m1 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$WIDTH_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivContainerTemplate.f137729d0 : divSize;
            }
        };
        f137750n1 = new Function2<ParsingEnvironment, JSONObject, DivContainerTemplate>() { // from class: com.yandex.div2.DivContainerTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivContainerTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivContainerTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivContainerTemplate(ParsingEnvironment env, DivContainerTemplate divContainerTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "accessibility", z2, divContainerTemplate != null ? divContainerTemplate.accessibility : null, DivAccessibilityTemplate.INSTANCE.m124632a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.accessibility = fieldM123435s;
        Field field = divContainerTemplate != null ? divContainerTemplate.action : null;
        DivActionTemplate.Companion companion = DivActionTemplate.INSTANCE;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "action", z2, field, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.action = fieldM123435s2;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "action_animation", z2, divContainerTemplate != null ? divContainerTemplate.actionAnimation : null, DivAnimationTemplate.INSTANCE.m124848a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.actionAnimation = fieldM123435s3;
        Field fieldM123414A = JsonTemplateParser.m123414A(json, "actions", z2, divContainerTemplate != null ? divContainerTemplate.actions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.actions = fieldM123414A;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "alignment_horizontal", z2, divContainerTemplate != null ? divContainerTemplate.alignmentHorizontal : null, DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, f137731e0);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…PER_ALIGNMENT_HORIZONTAL)");
        this.alignmentHorizontal = fieldM123439w;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "alignment_vertical", z2, divContainerTemplate != null ? divContainerTemplate.alignmentVertical : null, DivAlignmentVertical.INSTANCE.m124794a(), logger, env, f137733f0);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…ELPER_ALIGNMENT_VERTICAL)");
        this.alignmentVertical = fieldM123439w2;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "alpha", z2, divContainerTemplate != null ? divContainerTemplate.alpha : null, ParsingConvertersKt.m123465c(), f137745l0, logger, env, TypeHelpersKt.f135654d);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.alpha = fieldM123438v;
        Field fieldM123435s4 = JsonTemplateParser.m123435s(json, "aspect", z2, divContainerTemplate != null ? divContainerTemplate.aspect : null, DivAspectTemplate.INSTANCE.m124911a(), logger, env);
        Intrinsics.m151743i(fieldM123435s4, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.aspect = fieldM123435s4;
        Field fieldM123414A2 = JsonTemplateParser.m123414A(json, C23480G2.f163257g, z2, divContainerTemplate != null ? divContainerTemplate.background : null, DivBackgroundTemplate.INSTANCE.m124928a(), logger, env);
        Intrinsics.m151743i(fieldM123414A2, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.background = fieldM123414A2;
        Field fieldM123435s5 = JsonTemplateParser.m123435s(json, "border", z2, divContainerTemplate != null ? divContainerTemplate.border : null, DivBorderTemplate.INSTANCE.m124997a(), logger, env);
        Intrinsics.m151743i(fieldM123435s5, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.border = fieldM123435s5;
        Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "clip_to_bounds", z2, divContainerTemplate != null ? divContainerTemplate.clipToBounds : null, ParsingConvertersKt.m123463a(), logger, env, TypeHelpersKt.f135651a);
        Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.clipToBounds = fieldM123439w3;
        Field field2 = divContainerTemplate != null ? divContainerTemplate.columnSpan : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator = f137749n0;
        TypeHelper typeHelper = TypeHelpersKt.f135652b;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "column_span", z2, field2, function1M123466d, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.columnSpan = fieldM123438v2;
        Field fieldM123439w4 = JsonTemplateParser.m123439w(json, "content_alignment_horizontal", z2, divContainerTemplate != null ? divContainerTemplate.contentAlignmentHorizontal : null, DivContentAlignmentHorizontal.INSTANCE.m125302a(), logger, env, f137735g0);
        Intrinsics.m151743i(fieldM123439w4, "readOptionalFieldWithExp…ENT_ALIGNMENT_HORIZONTAL)");
        this.contentAlignmentHorizontal = fieldM123439w4;
        Field fieldM123439w5 = JsonTemplateParser.m123439w(json, "content_alignment_vertical", z2, divContainerTemplate != null ? divContainerTemplate.contentAlignmentVertical : null, DivContentAlignmentVertical.INSTANCE.m125308a(), logger, env, f137737h0);
        Intrinsics.m151743i(fieldM123439w5, "readOptionalFieldWithExp…NTENT_ALIGNMENT_VERTICAL)");
        this.contentAlignmentVertical = fieldM123439w5;
        Field fieldM123414A3 = JsonTemplateParser.m123414A(json, "disappear_actions", z2, divContainerTemplate != null ? divContainerTemplate.disappearActions : null, DivDisappearActionTemplate.INSTANCE.m125586a(), logger, env);
        Intrinsics.m151743i(fieldM123414A3, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.disappearActions = fieldM123414A3;
        Field fieldM123414A4 = JsonTemplateParser.m123414A(json, "doubletap_actions", z2, divContainerTemplate != null ? divContainerTemplate.doubletapActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A4, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.doubletapActions = fieldM123414A4;
        Field fieldM123414A5 = JsonTemplateParser.m123414A(json, "extensions", z2, divContainerTemplate != null ? divContainerTemplate.extensions : null, DivExtensionTemplate.INSTANCE.m125707a(), logger, env);
        Intrinsics.m151743i(fieldM123414A5, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.extensions = fieldM123414A5;
        Field fieldM123435s6 = JsonTemplateParser.m123435s(json, "focus", z2, divContainerTemplate != null ? divContainerTemplate.focus : null, DivFocusTemplate.INSTANCE.m125885a(), logger, env);
        Intrinsics.m151743i(fieldM123435s6, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.focus = fieldM123435s6;
        Field field3 = divContainerTemplate != null ? divContainerTemplate.height : null;
        DivSizeTemplate.Companion companion2 = DivSizeTemplate.INSTANCE;
        Field fieldM123435s7 = JsonTemplateParser.m123435s(json, "height", z2, field3, companion2.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s7, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.height = fieldM123435s7;
        Field fieldM123431o = JsonTemplateParser.m123431o(json, "id", z2, divContainerTemplate != null ? divContainerTemplate.id : null, logger, env);
        Intrinsics.m151743i(fieldM123431o, "readOptionalField(json, … parent?.id, logger, env)");
        this.id = fieldM123431o;
        Field fieldM123435s8 = JsonTemplateParser.m123435s(json, "item_builder", z2, divContainerTemplate != null ? divContainerTemplate.itemBuilder : null, DivCollectionItemBuilderTemplate.INSTANCE.m125105a(), logger, env);
        Intrinsics.m151743i(fieldM123435s8, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.itemBuilder = fieldM123435s8;
        Field fieldM123414A6 = JsonTemplateParser.m123414A(json, "items", z2, divContainerTemplate != null ? divContainerTemplate.items : null, DivTemplate.INSTANCE.m128843a(), logger, env);
        Intrinsics.m151743i(fieldM123414A6, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.items = fieldM123414A6;
        Field fieldM123439w6 = JsonTemplateParser.m123439w(json, "layout_mode", z2, divContainerTemplate != null ? divContainerTemplate.layoutMode : null, DivContainer.LayoutMode.INSTANCE.m125163a(), logger, env, f137739i0);
        Intrinsics.m151743i(fieldM123439w6, "readOptionalFieldWithExp… TYPE_HELPER_LAYOUT_MODE)");
        this.layoutMode = fieldM123439w6;
        Field fieldM123435s9 = JsonTemplateParser.m123435s(json, "layout_provider", z2, divContainerTemplate != null ? divContainerTemplate.layoutProvider : null, DivLayoutProviderTemplate.INSTANCE.m127072a(), logger, env);
        Intrinsics.m151743i(fieldM123435s9, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.layoutProvider = fieldM123435s9;
        Field field4 = divContainerTemplate != null ? divContainerTemplate.lineSeparator : null;
        SeparatorTemplate.Companion companion3 = SeparatorTemplate.INSTANCE;
        Field fieldM123435s10 = JsonTemplateParser.m123435s(json, "line_separator", z2, field4, companion3.m125284a(), logger, env);
        Intrinsics.m151743i(fieldM123435s10, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.lineSeparator = fieldM123435s10;
        Field fieldM123414A7 = JsonTemplateParser.m123414A(json, "longtap_actions", z2, divContainerTemplate != null ? divContainerTemplate.longtapActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A7, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.longtapActions = fieldM123414A7;
        Field field5 = divContainerTemplate != null ? divContainerTemplate.margins : null;
        DivEdgeInsetsTemplate.Companion companion4 = DivEdgeInsetsTemplate.INSTANCE;
        Field fieldM123435s11 = JsonTemplateParser.m123435s(json, "margins", z2, field5, companion4.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s11, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.margins = fieldM123435s11;
        Field fieldM123439w7 = JsonTemplateParser.m123439w(json, "orientation", z2, divContainerTemplate != null ? divContainerTemplate.orientation : null, DivContainer.Orientation.INSTANCE.m125169a(), logger, env, f137741j0);
        Intrinsics.m151743i(fieldM123439w7, "readOptionalFieldWithExp… TYPE_HELPER_ORIENTATION)");
        this.orientation = fieldM123439w7;
        Field fieldM123435s12 = JsonTemplateParser.m123435s(json, "paddings", z2, divContainerTemplate != null ? divContainerTemplate.paddings : null, companion4.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s12, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.paddings = fieldM123435s12;
        Field fieldM123437u = JsonTemplateParser.m123437u(json, "reuse_id", z2, divContainerTemplate != null ? divContainerTemplate.reuseId : null, logger, env, TypeHelpersKt.f135653c);
        Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.reuseId = fieldM123437u;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "row_span", z2, divContainerTemplate != null ? divContainerTemplate.rowSpan : null, ParsingConvertersKt.m123466d(), f137752p0, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.rowSpan = fieldM123438v3;
        Field fieldM123414A8 = JsonTemplateParser.m123414A(json, "selected_actions", z2, divContainerTemplate != null ? divContainerTemplate.selectedActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A8, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.selectedActions = fieldM123414A8;
        Field fieldM123435s13 = JsonTemplateParser.m123435s(json, "separator", z2, divContainerTemplate != null ? divContainerTemplate.separator : null, companion3.m125284a(), logger, env);
        Intrinsics.m151743i(fieldM123435s13, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.separator = fieldM123435s13;
        Field fieldM123414A9 = JsonTemplateParser.m123414A(json, "tooltips", z2, divContainerTemplate != null ? divContainerTemplate.tooltips : null, DivTooltipTemplate.INSTANCE.m129365a(), logger, env);
        Intrinsics.m151743i(fieldM123414A9, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.tooltips = fieldM123414A9;
        Field fieldM123435s14 = JsonTemplateParser.m123435s(json, "transform", z2, divContainerTemplate != null ? divContainerTemplate.transform : null, DivTransformTemplate.INSTANCE.m129386a(), logger, env);
        Intrinsics.m151743i(fieldM123435s14, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transform = fieldM123435s14;
        Field fieldM123435s15 = JsonTemplateParser.m123435s(json, "transition_change", z2, divContainerTemplate != null ? divContainerTemplate.transitionChange : null, DivChangeTransitionTemplate.INSTANCE.m125070a(), logger, env);
        Intrinsics.m151743i(fieldM123435s15, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionChange = fieldM123435s15;
        Field field6 = divContainerTemplate != null ? divContainerTemplate.transitionIn : null;
        DivAppearanceTransitionTemplate.Companion companion5 = DivAppearanceTransitionTemplate.INSTANCE;
        Field fieldM123435s16 = JsonTemplateParser.m123435s(json, "transition_in", z2, field6, companion5.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s16, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionIn = fieldM123435s16;
        Field fieldM123435s17 = JsonTemplateParser.m123435s(json, "transition_out", z2, divContainerTemplate != null ? divContainerTemplate.transitionOut : null, companion5.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s17, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionOut = fieldM123435s17;
        Field fieldM123441y = JsonTemplateParser.m123441y(json, "transition_triggers", z2, divContainerTemplate != null ? divContainerTemplate.transitionTriggers : null, DivTransitionTrigger.INSTANCE.m129400a(), f137755s0, logger, env);
        Intrinsics.m151743i(fieldM123441y, "readOptionalListField(js…E_VALIDATOR, logger, env)");
        this.transitionTriggers = fieldM123441y;
        Field fieldM123414A10 = JsonTemplateParser.m123414A(json, "variable_triggers", z2, divContainerTemplate != null ? divContainerTemplate.variableTriggers : null, DivTriggerTemplate.INSTANCE.m129429a(), logger, env);
        Intrinsics.m151743i(fieldM123414A10, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variableTriggers = fieldM123414A10;
        Field fieldM123414A11 = JsonTemplateParser.m123414A(json, "variables", z2, divContainerTemplate != null ? divContainerTemplate.variables : null, DivVariableTemplate.INSTANCE.m129484a(), logger, env);
        Intrinsics.m151743i(fieldM123414A11, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variables = fieldM123414A11;
        Field fieldM123439w8 = JsonTemplateParser.m123439w(json, "visibility", z2, divContainerTemplate != null ? divContainerTemplate.visibility : null, DivVisibility.INSTANCE.m129679a(), logger, env, f137743k0);
        Intrinsics.m151743i(fieldM123439w8, "readOptionalFieldWithExp…, TYPE_HELPER_VISIBILITY)");
        this.visibility = fieldM123439w8;
        Field field7 = divContainerTemplate != null ? divContainerTemplate.visibilityAction : null;
        DivVisibilityActionTemplate.Companion companion6 = DivVisibilityActionTemplate.INSTANCE;
        Field fieldM123435s18 = JsonTemplateParser.m123435s(json, "visibility_action", z2, field7, companion6.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123435s18, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.visibilityAction = fieldM123435s18;
        Field fieldM123414A12 = JsonTemplateParser.m123414A(json, "visibility_actions", z2, divContainerTemplate != null ? divContainerTemplate.visibilityActions : null, companion6.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123414A12, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.visibilityActions = fieldM123414A12;
        Field fieldM123435s19 = JsonTemplateParser.m123435s(json, "width", z2, divContainerTemplate != null ? divContainerTemplate.width : null, companion2.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s19, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.width = fieldM123435s19;
    }

    public /* synthetic */ DivContainerTemplate(ParsingEnvironment parsingEnvironment, DivContainerTemplate divContainerTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divContainerTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m125208j(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m125209k(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m125210l(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m125211m(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m125212n(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m125213o(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m125214p(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final boolean m125215q(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public DivContainer mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivAccessibility divAccessibility = (DivAccessibility) FieldKt.m123518h(this.accessibility, env, "accessibility", rawData, f137756t0);
        DivAction divAction = (DivAction) FieldKt.m123518h(this.action, env, "action", rawData, f137757u0);
        DivAnimation divAnimation = (DivAnimation) FieldKt.m123518h(this.actionAnimation, env, "action_animation", rawData, f137758v0);
        if (divAnimation == null) {
            divAnimation = f137711U;
        }
        DivAnimation divAnimation2 = divAnimation;
        List listM123520j = FieldKt.m123520j(this.actions, env, "actions", rawData, null, f137759w0, 8, null);
        Expression expression = (Expression) FieldKt.m123515e(this.alignmentHorizontal, env, "alignment_horizontal", rawData, f137760x0);
        Expression expression2 = (Expression) FieldKt.m123515e(this.alignmentVertical, env, "alignment_vertical", rawData, f137761y0);
        Expression expression3 = (Expression) FieldKt.m123515e(this.alpha, env, "alpha", rawData, f137762z0);
        if (expression3 == null) {
            expression3 = f137713V;
        }
        Expression expression4 = expression3;
        DivAspect divAspect = (DivAspect) FieldKt.m123518h(this.aspect, env, "aspect", rawData, f137690A0);
        List listM123520j2 = FieldKt.m123520j(this.background, env, C23480G2.f163257g, rawData, null, f137691B0, 8, null);
        DivBorder divBorder = (DivBorder) FieldKt.m123518h(this.border, env, "border", rawData, f137692C0);
        Expression expression5 = (Expression) FieldKt.m123515e(this.clipToBounds, env, "clip_to_bounds", rawData, f137693D0);
        if (expression5 == null) {
            expression5 = f137715W;
        }
        Expression expression6 = expression5;
        Expression expression7 = (Expression) FieldKt.m123515e(this.columnSpan, env, "column_span", rawData, f137694E0);
        Expression expression8 = (Expression) FieldKt.m123515e(this.contentAlignmentHorizontal, env, "content_alignment_horizontal", rawData, f137695F0);
        if (expression8 == null) {
            expression8 = f137717X;
        }
        Expression expression9 = expression8;
        Expression expression10 = (Expression) FieldKt.m123515e(this.contentAlignmentVertical, env, "content_alignment_vertical", rawData, f137696G0);
        if (expression10 == null) {
            expression10 = f137719Y;
        }
        Expression expression11 = expression10;
        List listM123520j3 = FieldKt.m123520j(this.disappearActions, env, "disappear_actions", rawData, null, f137697H0, 8, null);
        List listM123520j4 = FieldKt.m123520j(this.doubletapActions, env, "doubletap_actions", rawData, null, f137698I0, 8, null);
        List listM123520j5 = FieldKt.m123520j(this.extensions, env, "extensions", rawData, null, f137699J0, 8, null);
        DivFocus divFocus = (DivFocus) FieldKt.m123518h(this.focus, env, "focus", rawData, f137700K0);
        DivSize divSize = (DivSize) FieldKt.m123518h(this.height, env, "height", rawData, f137701L0);
        if (divSize == null) {
            divSize = f137721Z;
        }
        DivSize divSize2 = divSize;
        String str = (String) FieldKt.m123515e(this.id, env, "id", rawData, f137702M0);
        DivCollectionItemBuilder divCollectionItemBuilder = (DivCollectionItemBuilder) FieldKt.m123518h(this.itemBuilder, env, "item_builder", rawData, f137703N0);
        List listM123520j6 = FieldKt.m123520j(this.items, env, "items", rawData, null, f137704O0, 8, null);
        Expression expression12 = (Expression) FieldKt.m123515e(this.layoutMode, env, "layout_mode", rawData, f137705P0);
        if (expression12 == null) {
            expression12 = f137723a0;
        }
        Expression expression13 = expression12;
        DivLayoutProvider divLayoutProvider = (DivLayoutProvider) FieldKt.m123518h(this.layoutProvider, env, "layout_provider", rawData, f137706Q0);
        DivContainer.Separator separator = (DivContainer.Separator) FieldKt.m123518h(this.lineSeparator, env, "line_separator", rawData, f137707R0);
        List listM123520j7 = FieldKt.m123520j(this.longtapActions, env, "longtap_actions", rawData, null, f137708S0, 8, null);
        DivEdgeInsets divEdgeInsets = (DivEdgeInsets) FieldKt.m123518h(this.margins, env, "margins", rawData, f137710T0);
        Expression expression14 = (Expression) FieldKt.m123515e(this.orientation, env, "orientation", rawData, f137712U0);
        if (expression14 == null) {
            expression14 = f137725b0;
        }
        Expression expression15 = expression14;
        DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) FieldKt.m123518h(this.paddings, env, "paddings", rawData, f137714V0);
        Expression expression16 = (Expression) FieldKt.m123515e(this.reuseId, env, "reuse_id", rawData, f137716W0);
        Expression expression17 = (Expression) FieldKt.m123515e(this.rowSpan, env, "row_span", rawData, f137718X0);
        List listM123520j8 = FieldKt.m123520j(this.selectedActions, env, "selected_actions", rawData, null, f137720Y0, 8, null);
        DivContainer.Separator separator2 = (DivContainer.Separator) FieldKt.m123518h(this.separator, env, "separator", rawData, f137722Z0);
        List listM123520j9 = FieldKt.m123520j(this.tooltips, env, "tooltips", rawData, null, f137724a1, 8, null);
        DivTransform divTransform = (DivTransform) FieldKt.m123518h(this.transform, env, "transform", rawData, f137726b1);
        DivChangeTransition divChangeTransition = (DivChangeTransition) FieldKt.m123518h(this.transitionChange, env, "transition_change", rawData, f137728c1);
        DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) FieldKt.m123518h(this.transitionIn, env, "transition_in", rawData, f137730d1);
        DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) FieldKt.m123518h(this.transitionOut, env, "transition_out", rawData, f137732e1);
        List listM123517g = FieldKt.m123517g(this.transitionTriggers, env, "transition_triggers", rawData, f137754r0, f137734f1);
        List listM123520j10 = FieldKt.m123520j(this.variableTriggers, env, "variable_triggers", rawData, null, f137738h1, 8, null);
        List listM123520j11 = FieldKt.m123520j(this.variables, env, "variables", rawData, null, f137740i1, 8, null);
        Expression expression18 = (Expression) FieldKt.m123515e(this.visibility, env, "visibility", rawData, f137742j1);
        if (expression18 == null) {
            expression18 = f137727c0;
        }
        Expression expression19 = expression18;
        DivVisibilityAction divVisibilityAction = (DivVisibilityAction) FieldKt.m123518h(this.visibilityAction, env, "visibility_action", rawData, f137744k1);
        List listM123520j12 = FieldKt.m123520j(this.visibilityActions, env, "visibility_actions", rawData, null, f137746l1, 8, null);
        DivSize divSize3 = (DivSize) FieldKt.m123518h(this.width, env, "width", rawData, f137748m1);
        if (divSize3 == null) {
            divSize3 = f137729d0;
        }
        return new DivContainer(divAccessibility, divAction, divAnimation2, listM123520j, expression, expression2, expression4, divAspect, listM123520j2, divBorder, expression6, expression7, expression9, expression11, listM123520j3, listM123520j4, listM123520j5, divFocus, divSize2, str, divCollectionItemBuilder, listM123520j6, expression13, divLayoutProvider, separator, listM123520j7, divEdgeInsets, expression15, divEdgeInsets2, expression16, expression17, listM123520j8, separator2, listM123520j9, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123517g, listM123520j10, listM123520j11, expression19, divVisibilityAction, listM123520j12, divSize3);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "accessibility", this.accessibility);
        JsonTemplateParserKt.m123451i(jSONObject, "action", this.action);
        JsonTemplateParserKt.m123451i(jSONObject, "action_animation", this.actionAnimation);
        JsonTemplateParserKt.m123449g(jSONObject, "actions", this.actions);
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_horizontal", this.alignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivContainerTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_vertical", this.alignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivContainerTemplate$writeToJSON$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "alpha", this.alpha);
        JsonTemplateParserKt.m123451i(jSONObject, "aspect", this.aspect);
        JsonTemplateParserKt.m123449g(jSONObject, C23480G2.f163257g, this.background);
        JsonTemplateParserKt.m123451i(jSONObject, "border", this.border);
        JsonTemplateParserKt.m123447e(jSONObject, "clip_to_bounds", this.clipToBounds);
        JsonTemplateParserKt.m123447e(jSONObject, "column_span", this.columnSpan);
        JsonTemplateParserKt.m123448f(jSONObject, "content_alignment_horizontal", this.contentAlignmentHorizontal, new Function1<DivContentAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivContainerTemplate$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivContentAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivContentAlignmentHorizontal.INSTANCE.m125303b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "content_alignment_vertical", this.contentAlignmentVertical, new Function1<DivContentAlignmentVertical, String>() { // from class: com.yandex.div2.DivContainerTemplate$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivContentAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivContentAlignmentVertical.INSTANCE.m125309b(v2);
            }
        });
        JsonTemplateParserKt.m123449g(jSONObject, "disappear_actions", this.disappearActions);
        JsonTemplateParserKt.m123449g(jSONObject, "doubletap_actions", this.doubletapActions);
        JsonTemplateParserKt.m123449g(jSONObject, "extensions", this.extensions);
        JsonTemplateParserKt.m123451i(jSONObject, "focus", this.focus);
        JsonTemplateParserKt.m123451i(jSONObject, "height", this.height);
        JsonTemplateParserKt.m123446d(jSONObject, "id", this.id, null, 4, null);
        JsonTemplateParserKt.m123451i(jSONObject, "item_builder", this.itemBuilder);
        JsonTemplateParserKt.m123449g(jSONObject, "items", this.items);
        JsonTemplateParserKt.m123448f(jSONObject, "layout_mode", this.layoutMode, new Function1<DivContainer.LayoutMode, String>() { // from class: com.yandex.div2.DivContainerTemplate$writeToJSON$5
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivContainer.LayoutMode v2) {
                Intrinsics.m151744j(v2, "v");
                return DivContainer.LayoutMode.INSTANCE.m125164b(v2);
            }
        });
        JsonTemplateParserKt.m123451i(jSONObject, "layout_provider", this.layoutProvider);
        JsonTemplateParserKt.m123451i(jSONObject, "line_separator", this.lineSeparator);
        JsonTemplateParserKt.m123449g(jSONObject, "longtap_actions", this.longtapActions);
        JsonTemplateParserKt.m123451i(jSONObject, "margins", this.margins);
        JsonTemplateParserKt.m123448f(jSONObject, "orientation", this.orientation, new Function1<DivContainer.Orientation, String>() { // from class: com.yandex.div2.DivContainerTemplate$writeToJSON$6
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivContainer.Orientation v2) {
                Intrinsics.m151744j(v2, "v");
                return DivContainer.Orientation.INSTANCE.m125170b(v2);
            }
        });
        JsonTemplateParserKt.m123451i(jSONObject, "paddings", this.paddings);
        JsonTemplateParserKt.m123447e(jSONObject, "reuse_id", this.reuseId);
        JsonTemplateParserKt.m123447e(jSONObject, "row_span", this.rowSpan);
        JsonTemplateParserKt.m123449g(jSONObject, "selected_actions", this.selectedActions);
        JsonTemplateParserKt.m123451i(jSONObject, "separator", this.separator);
        JsonTemplateParserKt.m123449g(jSONObject, "tooltips", this.tooltips);
        JsonTemplateParserKt.m123451i(jSONObject, "transform", this.transform);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_change", this.transitionChange);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_in", this.transitionIn);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_out", this.transitionOut);
        JsonTemplateParserKt.m123450h(jSONObject, "transition_triggers", this.transitionTriggers, new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivContainerTemplate$writeToJSON$7
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "container", null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "variable_triggers", this.variableTriggers);
        JsonTemplateParserKt.m123449g(jSONObject, "variables", this.variables);
        JsonTemplateParserKt.m123448f(jSONObject, "visibility", this.visibility, new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivContainerTemplate$writeToJSON$8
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
