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
@Metadata(m150670d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u0089\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002\u008a\u0001B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0015R \u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0015R \u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0015R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0015R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0015R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0015R \u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010\u0015R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002060\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0015R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0015R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010\u0015R \u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010\u0015R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020@0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0015R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020C0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bD\u0010\u0015R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u0002060\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u0010\u0015R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020H0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0015R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020K0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bL\u0010\u0015R \u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020K0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u0010\u0015R \u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u0015R\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\t0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bS\u0010\u0015R \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0015R \u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0015R \u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0015R \u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0015R \u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u0010\u0015R \u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b_\u0010\u0015R \u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bb\u0010\u0015R \u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bd\u0010\u0015R \u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020f0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bg\u0010\u0015R\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020i0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bj\u0010\u0015R\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020l0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bm\u0010\u0015R\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020o0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010\u0015R\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020o0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\br\u0010\u0015R \u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bu\u0010\u0015R \u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020w0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bx\u0010\u0015R \u0010|\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020z0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b{\u0010\u0015R \u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020}0&0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\"\u0010\u0081\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u007f0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u0015R\u001d\u0010\u0084\u0001\u001a\t\u0012\u0005\u0012\u00030\u0082\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u0015R#\u0010\u0086\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0082\u00010&0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u0015R\u001c\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020C0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\u0015¨\u0006\u008b\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivVideoTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivVideo;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivVideoTemplate;ZLorg/json/JSONObject;)V", "rawData", "O", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivVideo;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivAccessibilityTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "accessibility", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "c", "alignmentVertical", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "alpha", "Lcom/yandex/div2/DivAspectTemplate;", "e", "aspect", "f", "autostart", "", "Lcom/yandex/div2/DivBackgroundTemplate;", "g", C23480G2.f163257g, "Lcom/yandex/div2/DivBorderTemplate;", "h", "border", "Lcom/yandex/div2/DivActionTemplate;", "i", "bufferingActions", "", "j", "columnSpan", "Lcom/yandex/div2/DivDisappearActionTemplate;", CampaignEx.JSON_KEY_AD_K, "disappearActions", "", "l", "elapsedTimeVariable", "m", "endActions", "Lcom/yandex/div2/DivExtensionTemplate;", C13832nb.f102296q, "extensions", "o", "fatalActions", "Lcom/yandex/div2/DivFocusTemplate;", TtmlNode.TAG_P, "focus", "Lcom/yandex/div2/DivSizeTemplate;", CampaignEx.JSON_KEY_AD_Q, "height", "r", "id", "Lcom/yandex/div2/DivLayoutProviderTemplate;", "s", "layoutProvider", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", "t", "margins", "muted", "v", "paddings", "w", "pauseActions", "x", "playerSettingsPayload", "y", "preloadRequired", "z", "preview", "A", "repeatable", "B", "resumeActions", "C", "reuseId", "D", "rowSpan", "Lcom/yandex/div2/DivVideoScale;", "E", "scale", "F", "selectedActions", "Lcom/yandex/div2/DivTooltipTemplate;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "tooltips", "Lcom/yandex/div2/DivTransformTemplate;", "H", "transform", "Lcom/yandex/div2/DivChangeTransitionTemplate;", "I", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransitionTemplate;", "J", "transitionIn", "K", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "L", "transitionTriggers", "Lcom/yandex/div2/DivTriggerTemplate;", "M", "variableTriggers", "Lcom/yandex/div2/DivVariableTemplate;", "N", "variables", "Lcom/yandex/div2/DivVideoSourceTemplate;", "videoSources", "Lcom/yandex/div2/DivVisibility;", "P", "visibility", "Lcom/yandex/div2/DivVisibilityActionTemplate;", "Q", "visibilityAction", "R", "visibilityActions", "S", "width", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivVideoTemplate implements JSONSerializable, JsonTemplate<DivVideo> {

    /* JADX INFO: renamed from: A0 */
    private static final Function3 f144047A0;

    /* JADX INFO: renamed from: B0 */
    private static final Function3 f144048B0;

    /* JADX INFO: renamed from: C0 */
    private static final Function3 f144049C0;

    /* JADX INFO: renamed from: D0 */
    private static final Function3 f144050D0;

    /* JADX INFO: renamed from: E0 */
    private static final Function3 f144051E0;

    /* JADX INFO: renamed from: F0 */
    private static final Function3 f144052F0;

    /* JADX INFO: renamed from: G0 */
    private static final Function3 f144053G0;

    /* JADX INFO: renamed from: H0 */
    private static final Function3 f144054H0;

    /* JADX INFO: renamed from: I0 */
    private static final Function3 f144055I0;

    /* JADX INFO: renamed from: J0 */
    private static final Function3 f144056J0;

    /* JADX INFO: renamed from: K0 */
    private static final Function3 f144057K0;

    /* JADX INFO: renamed from: L0 */
    private static final Function3 f144058L0;

    /* JADX INFO: renamed from: M0 */
    private static final Function3 f144059M0;

    /* JADX INFO: renamed from: N0 */
    private static final Function3 f144060N0;

    /* JADX INFO: renamed from: O0 */
    private static final Function3 f144061O0;

    /* JADX INFO: renamed from: P0 */
    private static final Function3 f144062P0;

    /* JADX INFO: renamed from: Q0 */
    private static final Function3 f144063Q0;

    /* JADX INFO: renamed from: R0 */
    private static final Function3 f144064R0;

    /* JADX INFO: renamed from: S0 */
    private static final Function3 f144065S0;

    /* JADX INFO: renamed from: T0 */
    private static final Function3 f144067T0;

    /* JADX INFO: renamed from: U */
    private static final Expression f144068U;

    /* JADX INFO: renamed from: U0 */
    private static final Function3 f144069U0;

    /* JADX INFO: renamed from: V */
    private static final Expression f144070V;

    /* JADX INFO: renamed from: V0 */
    private static final Function3 f144071V0;

    /* JADX INFO: renamed from: W */
    private static final DivSize.WrapContent f144072W;

    /* JADX INFO: renamed from: W0 */
    private static final Function3 f144073W0;

    /* JADX INFO: renamed from: X */
    private static final Expression f144074X;

    /* JADX INFO: renamed from: X0 */
    private static final Function3 f144075X0;

    /* JADX INFO: renamed from: Y */
    private static final Expression f144076Y;

    /* JADX INFO: renamed from: Y0 */
    private static final Function3 f144077Y0;

    /* JADX INFO: renamed from: Z */
    private static final Expression f144078Z;

    /* JADX INFO: renamed from: Z0 */
    private static final Function3 f144079Z0;

    /* JADX INFO: renamed from: a0 */
    private static final Expression f144080a0;

    /* JADX INFO: renamed from: a1 */
    private static final Function3 f144081a1;

    /* JADX INFO: renamed from: b0 */
    private static final Expression f144082b0;

    /* JADX INFO: renamed from: b1 */
    private static final Function3 f144083b1;

    /* JADX INFO: renamed from: c0 */
    private static final DivSize.MatchParent f144084c0;

    /* JADX INFO: renamed from: c1 */
    private static final Function3 f144085c1;

    /* JADX INFO: renamed from: d0 */
    private static final TypeHelper f144086d0;

    /* JADX INFO: renamed from: d1 */
    private static final Function3 f144087d1;

    /* JADX INFO: renamed from: e0 */
    private static final TypeHelper f144088e0;

    /* JADX INFO: renamed from: e1 */
    private static final Function3 f144089e1;

    /* JADX INFO: renamed from: f0 */
    private static final TypeHelper f144090f0;

    /* JADX INFO: renamed from: f1 */
    private static final Function3 f144091f1;

    /* JADX INFO: renamed from: g0 */
    private static final TypeHelper f144092g0;

    /* JADX INFO: renamed from: g1 */
    private static final Function3 f144093g1;

    /* JADX INFO: renamed from: h0 */
    private static final ValueValidator f144094h0;

    /* JADX INFO: renamed from: h1 */
    private static final Function3 f144095h1;

    /* JADX INFO: renamed from: i0 */
    private static final ValueValidator f144096i0;

    /* JADX INFO: renamed from: i1 */
    private static final Function3 f144097i1;

    /* JADX INFO: renamed from: j0 */
    private static final ValueValidator f144098j0;

    /* JADX INFO: renamed from: j1 */
    private static final Function3 f144099j1;

    /* JADX INFO: renamed from: k0 */
    private static final ValueValidator f144100k0;

    /* JADX INFO: renamed from: k1 */
    private static final Function3 f144101k1;

    /* JADX INFO: renamed from: l0 */
    private static final ValueValidator f144102l0;

    /* JADX INFO: renamed from: l1 */
    private static final Function2 f144103l1;

    /* JADX INFO: renamed from: m0 */
    private static final ValueValidator f144104m0;

    /* JADX INFO: renamed from: n0 */
    private static final ListValidator f144105n0;

    /* JADX INFO: renamed from: o0 */
    private static final ListValidator f144106o0;

    /* JADX INFO: renamed from: p0 */
    private static final ListValidator f144107p0;

    /* JADX INFO: renamed from: q0 */
    private static final ListValidator f144108q0;

    /* JADX INFO: renamed from: r0 */
    private static final Function3 f144109r0;

    /* JADX INFO: renamed from: s0 */
    private static final Function3 f144110s0;

    /* JADX INFO: renamed from: t0 */
    private static final Function3 f144111t0;

    /* JADX INFO: renamed from: u0 */
    private static final Function3 f144112u0;

    /* JADX INFO: renamed from: v0 */
    private static final Function3 f144113v0;

    /* JADX INFO: renamed from: w0 */
    private static final Function3 f144114w0;

    /* JADX INFO: renamed from: x0 */
    private static final Function3 f144115x0;

    /* JADX INFO: renamed from: y0 */
    private static final Function3 f144116y0;

    /* JADX INFO: renamed from: z0 */
    private static final Function3 f144117z0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Field repeatable;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Field resumeActions;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Field reuseId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Field rowSpan;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Field scale;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Field selectedActions;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Field tooltips;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Field transform;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Field transitionChange;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Field transitionIn;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Field transitionOut;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Field transitionTriggers;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final Field variableTriggers;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Field variables;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Field videoSources;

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
    public final Field alignmentHorizontal;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field alignmentVertical;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field alpha;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Field aspect;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Field autostart;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Field background;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Field border;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Field bufferingActions;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Field columnSpan;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Field disappearActions;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Field elapsedTimeVariable;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Field endActions;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Field extensions;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Field fatalActions;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Field focus;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Field height;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Field id;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Field layoutProvider;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Field margins;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Field muted;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Field paddings;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Field pauseActions;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Field playerSettingsPayload;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Field preloadRequired;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Field preview;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        f144068U = companion.m124188a(Double.valueOf(1.0d));
        Boolean bool = Boolean.FALSE;
        f144070V = companion.m124188a(bool);
        f144072W = new DivSize.WrapContent(new DivWrapContentSize(null, null, null, 7, null));
        f144074X = companion.m124188a(bool);
        f144076Y = companion.m124188a(bool);
        f144078Z = companion.m124188a(bool);
        f144080a0 = companion.m124188a(DivVideoScale.FIT);
        f144082b0 = companion.m124188a(DivVisibility.VISIBLE);
        f144084c0 = new DivSize.MatchParent(new DivMatchParentSize(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f144086d0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f144088e0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f144090f0 = companion2.m123481a(ArraysKt.m150994p0(DivVideoScale.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$TYPE_HELPER_SCALE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVideoScale);
            }
        });
        f144092g0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f144094h0 = new ValueValidator() { // from class: com.yandex.div2.pi
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVideoTemplate.m129605l(((Double) obj).doubleValue());
            }
        };
        f144096i0 = new ValueValidator() { // from class: com.yandex.div2.qi
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVideoTemplate.m129606m(((Double) obj).doubleValue());
            }
        };
        f144098j0 = new ValueValidator() { // from class: com.yandex.div2.ri
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVideoTemplate.m129607n(((Long) obj).longValue());
            }
        };
        f144100k0 = new ValueValidator() { // from class: com.yandex.div2.si
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVideoTemplate.m129608o(((Long) obj).longValue());
            }
        };
        f144102l0 = new ValueValidator() { // from class: com.yandex.div2.ti
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVideoTemplate.m129609p(((Long) obj).longValue());
            }
        };
        f144104m0 = new ValueValidator() { // from class: com.yandex.div2.ui
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivVideoTemplate.m129610q(((Long) obj).longValue());
            }
        };
        f144105n0 = new ListValidator() { // from class: com.yandex.div2.vi
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivVideoTemplate.m129612s(list);
            }
        };
        f144106o0 = new ListValidator() { // from class: com.yandex.div2.wi
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivVideoTemplate.m129611r(list);
            }
        };
        f144107p0 = new ListValidator() { // from class: com.yandex.div2.xi
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivVideoTemplate.m129614v(list);
            }
        };
        f144108q0 = new ListValidator() { // from class: com.yandex.div2.yi
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivVideoTemplate.m129613t(list);
            }
        };
        f144109r0 = new Function3<String, JSONObject, ParsingEnvironment, DivAccessibility>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$ACCESSIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibility invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAccessibility) JsonParser.m123345C(json, key, DivAccessibility.INSTANCE.m124609b(), env.getLogger(), env);
            }
        };
        f144110s0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivVideoTemplate.f144086d0);
            }
        };
        f144111t0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivVideoTemplate.f144088e0);
            }
        };
        f144112u0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivVideoTemplate.f144096i0, env.getLogger(), env, DivVideoTemplate.f144068U, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivVideoTemplate.f144068U : expressionM123354L;
            }
        };
        f144113v0 = new Function3<String, JSONObject, ParsingEnvironment, DivAspect>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$ASPECT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAspect invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAspect) JsonParser.m123345C(json, key, DivAspect.INSTANCE.m124902b(), env.getLogger(), env);
            }
        };
        f144114w0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$AUTOSTART_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivVideoTemplate.f144070V, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivVideoTemplate.f144070V : expressionM123356N;
            }
        };
        f144115x0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivBackground>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$BACKGROUND_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivBackground.INSTANCE.m124916b(), env.getLogger(), env);
            }
        };
        f144116y0 = new Function3<String, JSONObject, ParsingEnvironment, DivBorder>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$BORDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivBorder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivBorder) JsonParser.m123345C(json, key, DivBorder.INSTANCE.m124987b(), env.getLogger(), env);
            }
        };
        f144117z0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$BUFFERING_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f144047A0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$COLUMN_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivVideoTemplate.f144100k0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f144048B0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivDisappearAction>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$DISAPPEAR_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivDisappearAction.INSTANCE.m125563b(), env.getLogger(), env);
            }
        };
        f144049C0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$ELAPSED_TIME_VARIABLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f144050D0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$END_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f144051E0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivExtension>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$EXTENSIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivExtension.INSTANCE.m125703b(), env.getLogger(), env);
            }
        };
        f144052F0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$FATAL_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f144053G0 = new Function3<String, JSONObject, ParsingEnvironment, DivFocus>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$FOCUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFocus invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivFocus) JsonParser.m123345C(json, key, DivFocus.INSTANCE.m125877b(), env.getLogger(), env);
            }
        };
        f144054H0 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivVideoTemplate.f144072W : divSize;
            }
        };
        f144055I0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f144056J0 = new Function3<String, JSONObject, ParsingEnvironment, DivLayoutProvider>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$LAYOUT_PROVIDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivLayoutProvider invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivLayoutProvider) JsonParser.m123345C(json, key, DivLayoutProvider.INSTANCE.m127068b(), env.getLogger(), env);
            }
        };
        f144057K0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$MARGINS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f144058L0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$MUTED_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivVideoTemplate.f144074X, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivVideoTemplate.f144074X : expressionM123356N;
            }
        };
        f144059M0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$PADDINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f144060N0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$PAUSE_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f144061O0 = new Function3<String, JSONObject, ParsingEnvironment, JSONObject>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$PLAYER_SETTINGS_PAYLOAD_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final JSONObject invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (JSONObject) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f144062P0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$PRELOAD_REQUIRED_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivVideoTemplate.f144076Y, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivVideoTemplate.f144076Y : expressionM123356N;
            }
        };
        f144063Q0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$PREVIEW_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f144064R0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$REPEATABLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivVideoTemplate.f144078Z, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivVideoTemplate.f144078Z : expressionM123356N;
            }
        };
        f144065S0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$RESUME_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f144067T0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$REUSE_ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f144069U0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$ROW_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivVideoTemplate.f144104m0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f144071V0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivVideoScale>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$SCALE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivVideoScale.INSTANCE.m129538a(), env.getLogger(), env, DivVideoTemplate.f144080a0, DivVideoTemplate.f144090f0);
                return expressionM123356N == null ? DivVideoTemplate.f144080a0 : expressionM123356N;
            }
        };
        f144073W0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$SELECTED_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f144075X0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTooltip>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$TOOLTIPS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTooltip.INSTANCE.m129346b(), env.getLogger(), env);
            }
        };
        f144077Y0 = new Function3<String, JSONObject, ParsingEnvironment, DivTransform>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$TRANSFORM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTransform invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTransform) JsonParser.m123345C(json, key, DivTransform.INSTANCE.m129380b(), env.getLogger(), env);
            }
        };
        f144079Z0 = new Function3<String, JSONObject, ParsingEnvironment, DivChangeTransition>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$TRANSITION_CHANGE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivChangeTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivChangeTransition) JsonParser.m123345C(json, key, DivChangeTransition.INSTANCE.m125061b(), env.getLogger(), env);
            }
        };
        f144081a1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$TRANSITION_IN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f144083b1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$TRANSITION_OUT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f144085c1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTransitionTrigger>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$TRANSITION_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123359Q(json, key, DivTransitionTrigger.INSTANCE.m129400a(), DivVideoTemplate.f144105n0, env.getLogger(), env);
            }
        };
        f144087d1 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$TYPE_READER$1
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
        f144089e1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTrigger>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$VARIABLE_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTrigger.INSTANCE.m129410b(), env.getLogger(), env);
            }
        };
        f144091f1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVariable>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$VARIABLES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVariable.INSTANCE.m129469b(), env.getLogger(), env);
            }
        };
        f144093g1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVideoSource>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$VIDEO_SOURCES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                List listM123344B = JsonParser.m123344B(json, key, DivVideoSource.INSTANCE.m129543b(), DivVideoTemplate.f144107p0, env.getLogger(), env);
                Intrinsics.m151743i(listM123344B, "readList(json, key, DivV…LIDATOR, env.logger, env)");
                return listM123344B;
            }
        };
        f144095h1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivVisibility>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$VISIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivVisibility.INSTANCE.m129679a(), env.getLogger(), env, DivVideoTemplate.f144082b0, DivVideoTemplate.f144092g0);
                return expressionM123356N == null ? DivVideoTemplate.f144082b0 : expressionM123356N;
            }
        };
        f144097i1 = new Function3<String, JSONObject, ParsingEnvironment, DivVisibilityAction>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$VISIBILITY_ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVisibilityAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivVisibilityAction) JsonParser.m123345C(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f144099j1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVisibilityAction>>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$VISIBILITY_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f144101k1 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$WIDTH_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivVideoTemplate.f144084c0 : divSize;
            }
        };
        f144103l1 = new Function2<ParsingEnvironment, JSONObject, DivVideoTemplate>() { // from class: com.yandex.div2.DivVideoTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVideoTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivVideoTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivVideoTemplate(ParsingEnvironment env, DivVideoTemplate divVideoTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "accessibility", z2, divVideoTemplate != null ? divVideoTemplate.accessibility : null, DivAccessibilityTemplate.INSTANCE.m124632a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.accessibility = fieldM123435s;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "alignment_horizontal", z2, divVideoTemplate != null ? divVideoTemplate.alignmentHorizontal : null, DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, f144086d0);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…PER_ALIGNMENT_HORIZONTAL)");
        this.alignmentHorizontal = fieldM123439w;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "alignment_vertical", z2, divVideoTemplate != null ? divVideoTemplate.alignmentVertical : null, DivAlignmentVertical.INSTANCE.m124794a(), logger, env, f144088e0);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…ELPER_ALIGNMENT_VERTICAL)");
        this.alignmentVertical = fieldM123439w2;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "alpha", z2, divVideoTemplate != null ? divVideoTemplate.alpha : null, ParsingConvertersKt.m123465c(), f144094h0, logger, env, TypeHelpersKt.f135654d);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.alpha = fieldM123438v;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "aspect", z2, divVideoTemplate != null ? divVideoTemplate.aspect : null, DivAspectTemplate.INSTANCE.m124911a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.aspect = fieldM123435s2;
        Field field = divVideoTemplate != null ? divVideoTemplate.autostart : null;
        Function1 function1M123463a = ParsingConvertersKt.m123463a();
        TypeHelper typeHelper = TypeHelpersKt.f135651a;
        Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "autostart", z2, field, function1M123463a, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.autostart = fieldM123439w3;
        Field fieldM123414A = JsonTemplateParser.m123414A(json, C23480G2.f163257g, z2, divVideoTemplate != null ? divVideoTemplate.background : null, DivBackgroundTemplate.INSTANCE.m124928a(), logger, env);
        Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.background = fieldM123414A;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "border", z2, divVideoTemplate != null ? divVideoTemplate.border : null, DivBorderTemplate.INSTANCE.m124997a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.border = fieldM123435s3;
        Field field2 = divVideoTemplate != null ? divVideoTemplate.bufferingActions : null;
        DivActionTemplate.Companion companion = DivActionTemplate.INSTANCE;
        Field fieldM123414A2 = JsonTemplateParser.m123414A(json, "buffering_actions", z2, field2, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A2, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.bufferingActions = fieldM123414A2;
        Field field3 = divVideoTemplate != null ? divVideoTemplate.columnSpan : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator = f144098j0;
        TypeHelper typeHelper2 = TypeHelpersKt.f135652b;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "column_span", z2, field3, function1M123466d, valueValidator, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.columnSpan = fieldM123438v2;
        Field fieldM123414A3 = JsonTemplateParser.m123414A(json, "disappear_actions", z2, divVideoTemplate != null ? divVideoTemplate.disappearActions : null, DivDisappearActionTemplate.INSTANCE.m125586a(), logger, env);
        Intrinsics.m151743i(fieldM123414A3, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.disappearActions = fieldM123414A3;
        Field fieldM123431o = JsonTemplateParser.m123431o(json, "elapsed_time_variable", z2, divVideoTemplate != null ? divVideoTemplate.elapsedTimeVariable : null, logger, env);
        Intrinsics.m151743i(fieldM123431o, "readOptionalField(json, …imeVariable, logger, env)");
        this.elapsedTimeVariable = fieldM123431o;
        Field fieldM123414A4 = JsonTemplateParser.m123414A(json, "end_actions", z2, divVideoTemplate != null ? divVideoTemplate.endActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A4, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.endActions = fieldM123414A4;
        Field fieldM123414A5 = JsonTemplateParser.m123414A(json, "extensions", z2, divVideoTemplate != null ? divVideoTemplate.extensions : null, DivExtensionTemplate.INSTANCE.m125707a(), logger, env);
        Intrinsics.m151743i(fieldM123414A5, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.extensions = fieldM123414A5;
        Field fieldM123414A6 = JsonTemplateParser.m123414A(json, "fatal_actions", z2, divVideoTemplate != null ? divVideoTemplate.fatalActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A6, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.fatalActions = fieldM123414A6;
        Field fieldM123435s4 = JsonTemplateParser.m123435s(json, "focus", z2, divVideoTemplate != null ? divVideoTemplate.focus : null, DivFocusTemplate.INSTANCE.m125885a(), logger, env);
        Intrinsics.m151743i(fieldM123435s4, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.focus = fieldM123435s4;
        Field field4 = divVideoTemplate != null ? divVideoTemplate.height : null;
        DivSizeTemplate.Companion companion2 = DivSizeTemplate.INSTANCE;
        Field fieldM123435s5 = JsonTemplateParser.m123435s(json, "height", z2, field4, companion2.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s5, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.height = fieldM123435s5;
        Field fieldM123431o2 = JsonTemplateParser.m123431o(json, "id", z2, divVideoTemplate != null ? divVideoTemplate.id : null, logger, env);
        Intrinsics.m151743i(fieldM123431o2, "readOptionalField(json, … parent?.id, logger, env)");
        this.id = fieldM123431o2;
        Field fieldM123435s6 = JsonTemplateParser.m123435s(json, "layout_provider", z2, divVideoTemplate != null ? divVideoTemplate.layoutProvider : null, DivLayoutProviderTemplate.INSTANCE.m127072a(), logger, env);
        Intrinsics.m151743i(fieldM123435s6, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.layoutProvider = fieldM123435s6;
        Field field5 = divVideoTemplate != null ? divVideoTemplate.margins : null;
        DivEdgeInsetsTemplate.Companion companion3 = DivEdgeInsetsTemplate.INSTANCE;
        Field fieldM123435s7 = JsonTemplateParser.m123435s(json, "margins", z2, field5, companion3.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s7, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.margins = fieldM123435s7;
        Field fieldM123439w4 = JsonTemplateParser.m123439w(json, "muted", z2, divVideoTemplate != null ? divVideoTemplate.muted : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123439w4, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.muted = fieldM123439w4;
        Field fieldM123435s8 = JsonTemplateParser.m123435s(json, "paddings", z2, divVideoTemplate != null ? divVideoTemplate.paddings : null, companion3.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s8, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.paddings = fieldM123435s8;
        Field fieldM123414A7 = JsonTemplateParser.m123414A(json, "pause_actions", z2, divVideoTemplate != null ? divVideoTemplate.pauseActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A7, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.pauseActions = fieldM123414A7;
        Field fieldM123431o3 = JsonTemplateParser.m123431o(json, "player_settings_payload", z2, divVideoTemplate != null ? divVideoTemplate.playerSettingsPayload : null, logger, env);
        Intrinsics.m151743i(fieldM123431o3, "readOptionalField(json, …ingsPayload, logger, env)");
        this.playerSettingsPayload = fieldM123431o3;
        Field fieldM123439w5 = JsonTemplateParser.m123439w(json, "preload_required", z2, divVideoTemplate != null ? divVideoTemplate.preloadRequired : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123439w5, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.preloadRequired = fieldM123439w5;
        Field field6 = divVideoTemplate != null ? divVideoTemplate.preview : null;
        TypeHelper typeHelper3 = TypeHelpersKt.f135653c;
        Field fieldM123437u = JsonTemplateParser.m123437u(json, "preview", z2, field6, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.preview = fieldM123437u;
        Field fieldM123439w6 = JsonTemplateParser.m123439w(json, "repeatable", z2, divVideoTemplate != null ? divVideoTemplate.repeatable : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123439w6, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.repeatable = fieldM123439w6;
        Field fieldM123414A8 = JsonTemplateParser.m123414A(json, "resume_actions", z2, divVideoTemplate != null ? divVideoTemplate.resumeActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A8, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.resumeActions = fieldM123414A8;
        Field fieldM123437u2 = JsonTemplateParser.m123437u(json, "reuse_id", z2, divVideoTemplate != null ? divVideoTemplate.reuseId : null, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123437u2, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.reuseId = fieldM123437u2;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "row_span", z2, divVideoTemplate != null ? divVideoTemplate.rowSpan : null, ParsingConvertersKt.m123466d(), f144102l0, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.rowSpan = fieldM123438v3;
        Field fieldM123439w7 = JsonTemplateParser.m123439w(json, "scale", z2, divVideoTemplate != null ? divVideoTemplate.scale : null, DivVideoScale.INSTANCE.m129538a(), logger, env, f144090f0);
        Intrinsics.m151743i(fieldM123439w7, "readOptionalFieldWithExp…, env, TYPE_HELPER_SCALE)");
        this.scale = fieldM123439w7;
        Field fieldM123414A9 = JsonTemplateParser.m123414A(json, "selected_actions", z2, divVideoTemplate != null ? divVideoTemplate.selectedActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A9, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.selectedActions = fieldM123414A9;
        Field fieldM123414A10 = JsonTemplateParser.m123414A(json, "tooltips", z2, divVideoTemplate != null ? divVideoTemplate.tooltips : null, DivTooltipTemplate.INSTANCE.m129365a(), logger, env);
        Intrinsics.m151743i(fieldM123414A10, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.tooltips = fieldM123414A10;
        Field fieldM123435s9 = JsonTemplateParser.m123435s(json, "transform", z2, divVideoTemplate != null ? divVideoTemplate.transform : null, DivTransformTemplate.INSTANCE.m129386a(), logger, env);
        Intrinsics.m151743i(fieldM123435s9, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transform = fieldM123435s9;
        Field fieldM123435s10 = JsonTemplateParser.m123435s(json, "transition_change", z2, divVideoTemplate != null ? divVideoTemplate.transitionChange : null, DivChangeTransitionTemplate.INSTANCE.m125070a(), logger, env);
        Intrinsics.m151743i(fieldM123435s10, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionChange = fieldM123435s10;
        Field field7 = divVideoTemplate != null ? divVideoTemplate.transitionIn : null;
        DivAppearanceTransitionTemplate.Companion companion4 = DivAppearanceTransitionTemplate.INSTANCE;
        Field fieldM123435s11 = JsonTemplateParser.m123435s(json, "transition_in", z2, field7, companion4.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s11, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionIn = fieldM123435s11;
        Field fieldM123435s12 = JsonTemplateParser.m123435s(json, "transition_out", z2, divVideoTemplate != null ? divVideoTemplate.transitionOut : null, companion4.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s12, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionOut = fieldM123435s12;
        Field fieldM123441y = JsonTemplateParser.m123441y(json, "transition_triggers", z2, divVideoTemplate != null ? divVideoTemplate.transitionTriggers : null, DivTransitionTrigger.INSTANCE.m129400a(), f144106o0, logger, env);
        Intrinsics.m151743i(fieldM123441y, "readOptionalListField(js…E_VALIDATOR, logger, env)");
        this.transitionTriggers = fieldM123441y;
        Field fieldM123414A11 = JsonTemplateParser.m123414A(json, "variable_triggers", z2, divVideoTemplate != null ? divVideoTemplate.variableTriggers : null, DivTriggerTemplate.INSTANCE.m129429a(), logger, env);
        Intrinsics.m151743i(fieldM123414A11, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variableTriggers = fieldM123414A11;
        Field fieldM123414A12 = JsonTemplateParser.m123414A(json, "variables", z2, divVideoTemplate != null ? divVideoTemplate.variables : null, DivVariableTemplate.INSTANCE.m129484a(), logger, env);
        Intrinsics.m151743i(fieldM123414A12, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variables = fieldM123414A12;
        Field fieldM123430n = JsonTemplateParser.m123430n(json, "video_sources", z2, divVideoTemplate != null ? divVideoTemplate.videoSources : null, DivVideoSourceTemplate.INSTANCE.m129557a(), f144108q0, logger, env);
        Intrinsics.m151743i(fieldM123430n, "readListField(json, \"vid…E_VALIDATOR, logger, env)");
        this.videoSources = fieldM123430n;
        Field fieldM123439w8 = JsonTemplateParser.m123439w(json, "visibility", z2, divVideoTemplate != null ? divVideoTemplate.visibility : null, DivVisibility.INSTANCE.m129679a(), logger, env, f144092g0);
        Intrinsics.m151743i(fieldM123439w8, "readOptionalFieldWithExp…, TYPE_HELPER_VISIBILITY)");
        this.visibility = fieldM123439w8;
        Field field8 = divVideoTemplate != null ? divVideoTemplate.visibilityAction : null;
        DivVisibilityActionTemplate.Companion companion5 = DivVisibilityActionTemplate.INSTANCE;
        Field fieldM123435s13 = JsonTemplateParser.m123435s(json, "visibility_action", z2, field8, companion5.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123435s13, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.visibilityAction = fieldM123435s13;
        Field fieldM123414A13 = JsonTemplateParser.m123414A(json, "visibility_actions", z2, divVideoTemplate != null ? divVideoTemplate.visibilityActions : null, companion5.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123414A13, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.visibilityActions = fieldM123414A13;
        Field fieldM123435s14 = JsonTemplateParser.m123435s(json, "width", z2, divVideoTemplate != null ? divVideoTemplate.width : null, companion2.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s14, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.width = fieldM123435s14;
    }

    public /* synthetic */ DivVideoTemplate(ParsingEnvironment parsingEnvironment, DivVideoTemplate divVideoTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divVideoTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m129605l(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m129606m(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m129607n(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m129608o(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m129609p(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final boolean m129610q(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final boolean m129611r(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final boolean m129612s(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final boolean m129613t(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final boolean m129614v(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public DivVideo mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivAccessibility divAccessibility = (DivAccessibility) FieldKt.m123518h(this.accessibility, env, "accessibility", rawData, f144109r0);
        Expression expression = (Expression) FieldKt.m123515e(this.alignmentHorizontal, env, "alignment_horizontal", rawData, f144110s0);
        Expression expression2 = (Expression) FieldKt.m123515e(this.alignmentVertical, env, "alignment_vertical", rawData, f144111t0);
        Expression expression3 = (Expression) FieldKt.m123515e(this.alpha, env, "alpha", rawData, f144112u0);
        if (expression3 == null) {
            expression3 = f144068U;
        }
        Expression expression4 = expression3;
        DivAspect divAspect = (DivAspect) FieldKt.m123518h(this.aspect, env, "aspect", rawData, f144113v0);
        Expression expression5 = (Expression) FieldKt.m123515e(this.autostart, env, "autostart", rawData, f144114w0);
        if (expression5 == null) {
            expression5 = f144070V;
        }
        Expression expression6 = expression5;
        List listM123520j = FieldKt.m123520j(this.background, env, C23480G2.f163257g, rawData, null, f144115x0, 8, null);
        DivBorder divBorder = (DivBorder) FieldKt.m123518h(this.border, env, "border", rawData, f144116y0);
        List listM123520j2 = FieldKt.m123520j(this.bufferingActions, env, "buffering_actions", rawData, null, f144117z0, 8, null);
        Expression expression7 = (Expression) FieldKt.m123515e(this.columnSpan, env, "column_span", rawData, f144047A0);
        List listM123520j3 = FieldKt.m123520j(this.disappearActions, env, "disappear_actions", rawData, null, f144048B0, 8, null);
        String str = (String) FieldKt.m123515e(this.elapsedTimeVariable, env, "elapsed_time_variable", rawData, f144049C0);
        List listM123520j4 = FieldKt.m123520j(this.endActions, env, "end_actions", rawData, null, f144050D0, 8, null);
        List listM123520j5 = FieldKt.m123520j(this.extensions, env, "extensions", rawData, null, f144051E0, 8, null);
        List listM123520j6 = FieldKt.m123520j(this.fatalActions, env, "fatal_actions", rawData, null, f144052F0, 8, null);
        DivFocus divFocus = (DivFocus) FieldKt.m123518h(this.focus, env, "focus", rawData, f144053G0);
        DivSize divSize = (DivSize) FieldKt.m123518h(this.height, env, "height", rawData, f144054H0);
        if (divSize == null) {
            divSize = f144072W;
        }
        DivSize divSize2 = divSize;
        String str2 = (String) FieldKt.m123515e(this.id, env, "id", rawData, f144055I0);
        DivLayoutProvider divLayoutProvider = (DivLayoutProvider) FieldKt.m123518h(this.layoutProvider, env, "layout_provider", rawData, f144056J0);
        DivEdgeInsets divEdgeInsets = (DivEdgeInsets) FieldKt.m123518h(this.margins, env, "margins", rawData, f144057K0);
        Expression expression8 = (Expression) FieldKt.m123515e(this.muted, env, "muted", rawData, f144058L0);
        if (expression8 == null) {
            expression8 = f144074X;
        }
        Expression expression9 = expression8;
        DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) FieldKt.m123518h(this.paddings, env, "paddings", rawData, f144059M0);
        List listM123520j7 = FieldKt.m123520j(this.pauseActions, env, "pause_actions", rawData, null, f144060N0, 8, null);
        JSONObject jSONObject = (JSONObject) FieldKt.m123515e(this.playerSettingsPayload, env, "player_settings_payload", rawData, f144061O0);
        Expression expression10 = (Expression) FieldKt.m123515e(this.preloadRequired, env, "preload_required", rawData, f144062P0);
        if (expression10 == null) {
            expression10 = f144076Y;
        }
        Expression expression11 = expression10;
        Expression expression12 = (Expression) FieldKt.m123515e(this.preview, env, "preview", rawData, f144063Q0);
        Expression expression13 = (Expression) FieldKt.m123515e(this.repeatable, env, "repeatable", rawData, f144064R0);
        if (expression13 == null) {
            expression13 = f144078Z;
        }
        Expression expression14 = expression13;
        List listM123520j8 = FieldKt.m123520j(this.resumeActions, env, "resume_actions", rawData, null, f144065S0, 8, null);
        Expression expression15 = (Expression) FieldKt.m123515e(this.reuseId, env, "reuse_id", rawData, f144067T0);
        Expression expression16 = (Expression) FieldKt.m123515e(this.rowSpan, env, "row_span", rawData, f144069U0);
        Expression expression17 = (Expression) FieldKt.m123515e(this.scale, env, "scale", rawData, f144071V0);
        if (expression17 == null) {
            expression17 = f144080a0;
        }
        Expression expression18 = expression17;
        List listM123520j9 = FieldKt.m123520j(this.selectedActions, env, "selected_actions", rawData, null, f144073W0, 8, null);
        List listM123520j10 = FieldKt.m123520j(this.tooltips, env, "tooltips", rawData, null, f144075X0, 8, null);
        DivTransform divTransform = (DivTransform) FieldKt.m123518h(this.transform, env, "transform", rawData, f144077Y0);
        DivChangeTransition divChangeTransition = (DivChangeTransition) FieldKt.m123518h(this.transitionChange, env, "transition_change", rawData, f144079Z0);
        DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) FieldKt.m123518h(this.transitionIn, env, "transition_in", rawData, f144081a1);
        DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) FieldKt.m123518h(this.transitionOut, env, "transition_out", rawData, f144083b1);
        List listM123517g = FieldKt.m123517g(this.transitionTriggers, env, "transition_triggers", rawData, f144105n0, f144085c1);
        List listM123520j11 = FieldKt.m123520j(this.variableTriggers, env, "variable_triggers", rawData, null, f144089e1, 8, null);
        List listM123520j12 = FieldKt.m123520j(this.variables, env, "variables", rawData, null, f144091f1, 8, null);
        List listM123522l = FieldKt.m123522l(this.videoSources, env, "video_sources", rawData, f144107p0, f144093g1);
        Expression expression19 = (Expression) FieldKt.m123515e(this.visibility, env, "visibility", rawData, f144095h1);
        if (expression19 == null) {
            expression19 = f144082b0;
        }
        Expression expression20 = expression19;
        DivVisibilityAction divVisibilityAction = (DivVisibilityAction) FieldKt.m123518h(this.visibilityAction, env, "visibility_action", rawData, f144097i1);
        List listM123520j13 = FieldKt.m123520j(this.visibilityActions, env, "visibility_actions", rawData, null, f144099j1, 8, null);
        DivSize divSize3 = (DivSize) FieldKt.m123518h(this.width, env, "width", rawData, f144101k1);
        if (divSize3 == null) {
            divSize3 = f144084c0;
        }
        return new DivVideo(divAccessibility, expression, expression2, expression4, divAspect, expression6, listM123520j, divBorder, listM123520j2, expression7, listM123520j3, str, listM123520j4, listM123520j5, listM123520j6, divFocus, divSize2, str2, divLayoutProvider, divEdgeInsets, expression9, divEdgeInsets2, listM123520j7, jSONObject, expression11, expression12, expression14, listM123520j8, expression15, expression16, expression18, listM123520j9, listM123520j10, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123517g, listM123520j11, listM123520j12, listM123522l, expression20, divVisibilityAction, listM123520j13, divSize3);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "accessibility", this.accessibility);
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_horizontal", this.alignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivVideoTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_vertical", this.alignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivVideoTemplate$writeToJSON$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "alpha", this.alpha);
        JsonTemplateParserKt.m123451i(jSONObject, "aspect", this.aspect);
        JsonTemplateParserKt.m123447e(jSONObject, "autostart", this.autostart);
        JsonTemplateParserKt.m123449g(jSONObject, C23480G2.f163257g, this.background);
        JsonTemplateParserKt.m123451i(jSONObject, "border", this.border);
        JsonTemplateParserKt.m123449g(jSONObject, "buffering_actions", this.bufferingActions);
        JsonTemplateParserKt.m123447e(jSONObject, "column_span", this.columnSpan);
        JsonTemplateParserKt.m123449g(jSONObject, "disappear_actions", this.disappearActions);
        JsonTemplateParserKt.m123446d(jSONObject, "elapsed_time_variable", this.elapsedTimeVariable, null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "end_actions", this.endActions);
        JsonTemplateParserKt.m123449g(jSONObject, "extensions", this.extensions);
        JsonTemplateParserKt.m123449g(jSONObject, "fatal_actions", this.fatalActions);
        JsonTemplateParserKt.m123451i(jSONObject, "focus", this.focus);
        JsonTemplateParserKt.m123451i(jSONObject, "height", this.height);
        JsonTemplateParserKt.m123446d(jSONObject, "id", this.id, null, 4, null);
        JsonTemplateParserKt.m123451i(jSONObject, "layout_provider", this.layoutProvider);
        JsonTemplateParserKt.m123451i(jSONObject, "margins", this.margins);
        JsonTemplateParserKt.m123447e(jSONObject, "muted", this.muted);
        JsonTemplateParserKt.m123451i(jSONObject, "paddings", this.paddings);
        JsonTemplateParserKt.m123449g(jSONObject, "pause_actions", this.pauseActions);
        JsonTemplateParserKt.m123446d(jSONObject, "player_settings_payload", this.playerSettingsPayload, null, 4, null);
        JsonTemplateParserKt.m123447e(jSONObject, "preload_required", this.preloadRequired);
        JsonTemplateParserKt.m123447e(jSONObject, "preview", this.preview);
        JsonTemplateParserKt.m123447e(jSONObject, "repeatable", this.repeatable);
        JsonTemplateParserKt.m123449g(jSONObject, "resume_actions", this.resumeActions);
        JsonTemplateParserKt.m123447e(jSONObject, "reuse_id", this.reuseId);
        JsonTemplateParserKt.m123447e(jSONObject, "row_span", this.rowSpan);
        JsonTemplateParserKt.m123448f(jSONObject, "scale", this.scale, new Function1<DivVideoScale, String>() { // from class: com.yandex.div2.DivVideoTemplate$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivVideoScale v2) {
                Intrinsics.m151744j(v2, "v");
                return DivVideoScale.INSTANCE.m129539b(v2);
            }
        });
        JsonTemplateParserKt.m123449g(jSONObject, "selected_actions", this.selectedActions);
        JsonTemplateParserKt.m123449g(jSONObject, "tooltips", this.tooltips);
        JsonTemplateParserKt.m123451i(jSONObject, "transform", this.transform);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_change", this.transitionChange);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_in", this.transitionIn);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_out", this.transitionOut);
        JsonTemplateParserKt.m123450h(jSONObject, "transition_triggers", this.transitionTriggers, new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivVideoTemplate$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "video", null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "variable_triggers", this.variableTriggers);
        JsonTemplateParserKt.m123449g(jSONObject, "variables", this.variables);
        JsonTemplateParserKt.m123449g(jSONObject, "video_sources", this.videoSources);
        JsonTemplateParserKt.m123448f(jSONObject, "visibility", this.visibility, new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivVideoTemplate$writeToJSON$5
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
