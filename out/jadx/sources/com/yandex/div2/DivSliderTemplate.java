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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 \u0087\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0006\u0088\u0001\u0089\u0001\u008a\u0001B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0015R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0015R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0015R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0015R \u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0015R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002010\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0015R\u001a\u00106\u001a\b\u0012\u0004\u0012\u0002040\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0015R\u001a\u00109\u001a\b\u0012\u0004\u0012\u0002070\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010\u0015R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020:0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0015R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020=0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010\u0015R \u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b@\u0010\u0015R \u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0015R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020=0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bD\u0010\u0015R \u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0015R \u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0015R \u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0015R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R \u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u0010\u0015R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u0010\u0015R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020T0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0015R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u0002070\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0015R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020Q0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0015R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020T0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0015R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u0002070\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u0010\u0015R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020Q0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b_\u0010\u0015R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020Q0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\ba\u0010\u0015R \u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020c0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bd\u0010\u0015R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020Q0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020Q0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bg\u0010\u0015R\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020i0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bj\u0010\u0015R\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020l0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bm\u0010\u0015R\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020o0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010\u0015R\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020o0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\br\u0010\u0015R \u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bu\u0010\u0015R \u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020w0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bx\u0010\u0015R \u0010|\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020z0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b{\u0010\u0015R \u0010\u007f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020}0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b~\u0010\u0015R\u001d\u0010\u0082\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u0015R#\u0010\u0084\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0080\u00010!0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u0015R\u001c\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u0002040\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u0015¨\u0006\u008b\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivSliderTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivSlider;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivSliderTemplate;ZLorg/json/JSONObject;)V", "rawData", "F", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivSlider;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivAccessibilityTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "accessibility", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "c", "alignmentVertical", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "alpha", "", "Lcom/yandex/div2/DivBackgroundTemplate;", "e", C23480G2.f163257g, "Lcom/yandex/div2/DivBorderTemplate;", "f", "border", "", "g", "columnSpan", "Lcom/yandex/div2/DivDisappearActionTemplate;", "h", "disappearActions", "Lcom/yandex/div2/DivExtensionTemplate;", "i", "extensions", "Lcom/yandex/div2/DivFocusTemplate;", "j", "focus", "Lcom/yandex/div2/DivSizeTemplate;", CampaignEx.JSON_KEY_AD_K, "height", "", "l", "id", "Lcom/yandex/div2/DivLayoutProviderTemplate;", "m", "layoutProvider", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", C13832nb.f102296q, "margins", "o", "maxValue", TtmlNode.TAG_P, "minValue", CampaignEx.JSON_KEY_AD_Q, "paddings", "Lcom/yandex/div2/DivSliderTemplate$RangeTemplate;", "r", "ranges", "s", "reuseId", "t", "rowSpan", "secondaryValueAccessibility", "Lcom/yandex/div2/DivActionTemplate;", "v", "selectedActions", "Lcom/yandex/div2/DivDrawableTemplate;", "w", "thumbSecondaryStyle", "Lcom/yandex/div2/DivSliderTemplate$TextStyleTemplate;", "x", "thumbSecondaryTextStyle", "y", "thumbSecondaryValueVariable", "z", "thumbStyle", "A", "thumbTextStyle", "B", "thumbValueVariable", "C", "tickMarkActiveStyle", "D", "tickMarkInactiveStyle", "Lcom/yandex/div2/DivTooltipTemplate;", "E", "tooltips", "trackActiveStyle", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "trackInactiveStyle", "Lcom/yandex/div2/DivTransformTemplate;", "H", "transform", "Lcom/yandex/div2/DivChangeTransitionTemplate;", "I", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransitionTemplate;", "J", "transitionIn", "K", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "L", "transitionTriggers", "Lcom/yandex/div2/DivTriggerTemplate;", "M", "variableTriggers", "Lcom/yandex/div2/DivVariableTemplate;", "N", "variables", "Lcom/yandex/div2/DivVisibility;", "O", "visibility", "Lcom/yandex/div2/DivVisibilityActionTemplate;", "P", "visibilityAction", "Q", "visibilityActions", "R", "width", "S", "Companion", "RangeTemplate", "TextStyleTemplate", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivSliderTemplate implements JSONSerializable, JsonTemplate<DivSlider> {

    /* JADX INFO: renamed from: A0 */
    private static final Function3 f142105A0;

    /* JADX INFO: renamed from: B0 */
    private static final Function3 f142106B0;

    /* JADX INFO: renamed from: C0 */
    private static final Function3 f142107C0;

    /* JADX INFO: renamed from: D0 */
    private static final Function3 f142108D0;

    /* JADX INFO: renamed from: E0 */
    private static final Function3 f142109E0;

    /* JADX INFO: renamed from: F0 */
    private static final Function3 f142110F0;

    /* JADX INFO: renamed from: G0 */
    private static final Function3 f142111G0;

    /* JADX INFO: renamed from: H0 */
    private static final Function3 f142112H0;

    /* JADX INFO: renamed from: I0 */
    private static final Function3 f142113I0;

    /* JADX INFO: renamed from: J0 */
    private static final Function3 f142114J0;

    /* JADX INFO: renamed from: K0 */
    private static final Function3 f142115K0;

    /* JADX INFO: renamed from: L0 */
    private static final Function3 f142116L0;

    /* JADX INFO: renamed from: M0 */
    private static final Function3 f142117M0;

    /* JADX INFO: renamed from: N0 */
    private static final Function3 f142118N0;

    /* JADX INFO: renamed from: O0 */
    private static final Function3 f142119O0;

    /* JADX INFO: renamed from: P0 */
    private static final Function3 f142120P0;

    /* JADX INFO: renamed from: Q0 */
    private static final Function3 f142121Q0;

    /* JADX INFO: renamed from: R0 */
    private static final Function3 f142122R0;

    /* JADX INFO: renamed from: S0 */
    private static final Function3 f142124S0;

    /* JADX INFO: renamed from: T */
    private static final Expression f142125T;

    /* JADX INFO: renamed from: T0 */
    private static final Function3 f142126T0;

    /* JADX INFO: renamed from: U */
    private static final DivSize.WrapContent f142127U;

    /* JADX INFO: renamed from: U0 */
    private static final Function3 f142128U0;

    /* JADX INFO: renamed from: V */
    private static final Expression f142129V;

    /* JADX INFO: renamed from: V0 */
    private static final Function3 f142130V0;

    /* JADX INFO: renamed from: W */
    private static final Expression f142131W;

    /* JADX INFO: renamed from: W0 */
    private static final Function3 f142132W0;

    /* JADX INFO: renamed from: X */
    private static final Expression f142133X;

    /* JADX INFO: renamed from: X0 */
    private static final Function3 f142134X0;

    /* JADX INFO: renamed from: Y */
    private static final DivSize.MatchParent f142135Y;

    /* JADX INFO: renamed from: Y0 */
    private static final Function3 f142136Y0;

    /* JADX INFO: renamed from: Z */
    private static final TypeHelper f142137Z;

    /* JADX INFO: renamed from: Z0 */
    private static final Function3 f142138Z0;

    /* JADX INFO: renamed from: a0 */
    private static final TypeHelper f142139a0;

    /* JADX INFO: renamed from: a1 */
    private static final Function3 f142140a1;

    /* JADX INFO: renamed from: b0 */
    private static final TypeHelper f142141b0;

    /* JADX INFO: renamed from: b1 */
    private static final Function3 f142142b1;

    /* JADX INFO: renamed from: c0 */
    private static final ValueValidator f142143c0;

    /* JADX INFO: renamed from: c1 */
    private static final Function3 f142144c1;

    /* JADX INFO: renamed from: d0 */
    private static final ValueValidator f142145d0;

    /* JADX INFO: renamed from: d1 */
    private static final Function2 f142146d1;

    /* JADX INFO: renamed from: e0 */
    private static final ValueValidator f142147e0;

    /* JADX INFO: renamed from: f0 */
    private static final ValueValidator f142148f0;

    /* JADX INFO: renamed from: g0 */
    private static final ValueValidator f142149g0;

    /* JADX INFO: renamed from: h0 */
    private static final ValueValidator f142150h0;

    /* JADX INFO: renamed from: i0 */
    private static final ListValidator f142151i0;

    /* JADX INFO: renamed from: j0 */
    private static final ListValidator f142152j0;

    /* JADX INFO: renamed from: k0 */
    private static final Function3 f142153k0;

    /* JADX INFO: renamed from: l0 */
    private static final Function3 f142154l0;

    /* JADX INFO: renamed from: m0 */
    private static final Function3 f142155m0;

    /* JADX INFO: renamed from: n0 */
    private static final Function3 f142156n0;

    /* JADX INFO: renamed from: o0 */
    private static final Function3 f142157o0;

    /* JADX INFO: renamed from: p0 */
    private static final Function3 f142158p0;

    /* JADX INFO: renamed from: q0 */
    private static final Function3 f142159q0;

    /* JADX INFO: renamed from: r0 */
    private static final Function3 f142160r0;

    /* JADX INFO: renamed from: s0 */
    private static final Function3 f142161s0;

    /* JADX INFO: renamed from: t0 */
    private static final Function3 f142162t0;

    /* JADX INFO: renamed from: u0 */
    private static final Function3 f142163u0;

    /* JADX INFO: renamed from: v0 */
    private static final Function3 f142164v0;

    /* JADX INFO: renamed from: w0 */
    private static final Function3 f142165w0;

    /* JADX INFO: renamed from: x0 */
    private static final Function3 f142166x0;

    /* JADX INFO: renamed from: y0 */
    private static final Function3 f142167y0;

    /* JADX INFO: renamed from: z0 */
    private static final Function3 f142168z0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Field thumbTextStyle;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Field thumbValueVariable;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Field tickMarkActiveStyle;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Field tickMarkInactiveStyle;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Field tooltips;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Field trackActiveStyle;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Field trackInactiveStyle;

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
    public final Field visibility;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final Field visibilityAction;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final Field visibilityActions;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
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
    public final Field columnSpan;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Field disappearActions;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Field extensions;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Field focus;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Field height;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Field id;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Field layoutProvider;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Field margins;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Field maxValue;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Field minValue;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Field paddings;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Field ranges;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Field reuseId;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Field rowSpan;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Field secondaryValueAccessibility;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Field selectedActions;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Field thumbSecondaryStyle;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Field thumbSecondaryTextStyle;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Field thumbSecondaryValueVariable;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Field thumbStyle;

    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 !2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\"B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016¨\u0006#"}, m150671d2 = {"Lcom/yandex/div2/DivSliderTemplate$RangeTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivSlider$Range;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivSliderTemplate$RangeTemplate;ZLorg/json/JSONObject;)V", "rawData", "c", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivSlider$Range;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", TtmlNode.END, "Lcom/yandex/div2/DivEdgeInsetsTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "margins", "start", "Lcom/yandex/div2/DivDrawableTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "trackActiveStyle", "e", "trackInactiveStyle", "f", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class RangeTemplate implements JSONSerializable, JsonTemplate<DivSlider.Range> {

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: g */
        private static final Function3 f142263g = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSliderTemplate$RangeTemplate$Companion$END_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, ParsingConvertersKt.m123466d(), env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };

        /* JADX INFO: renamed from: h */
        private static final Function3 f142264h = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivSliderTemplate$RangeTemplate$Companion$MARGINS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };

        /* JADX INFO: renamed from: i */
        private static final Function3 f142265i = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSliderTemplate$RangeTemplate$Companion$START_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, ParsingConvertersKt.m123466d(), env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };

        /* JADX INFO: renamed from: j */
        private static final Function3 f142266j = new Function3<String, JSONObject, ParsingEnvironment, DivDrawable>() { // from class: com.yandex.div2.DivSliderTemplate$RangeTemplate$Companion$TRACK_ACTIVE_STYLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivDrawable invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivDrawable) JsonParser.m123345C(json, key, DivDrawable.INSTANCE.m125610b(), env.getLogger(), env);
            }
        };

        /* JADX INFO: renamed from: k */
        private static final Function3 f142267k = new Function3<String, JSONObject, ParsingEnvironment, DivDrawable>() { // from class: com.yandex.div2.DivSliderTemplate$RangeTemplate$Companion$TRACK_INACTIVE_STYLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivDrawable invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivDrawable) JsonParser.m123345C(json, key, DivDrawable.INSTANCE.m125610b(), env.getLogger(), env);
            }
        };

        /* JADX INFO: renamed from: l */
        private static final Function2 f142268l = new Function2<ParsingEnvironment, JSONObject, RangeTemplate>() { // from class: com.yandex.div2.DivSliderTemplate$RangeTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSliderTemplate.RangeTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivSliderTemplate.RangeTemplate(env, null, false, it, 6, null);
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field end;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Field margins;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Field start;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Field trackActiveStyle;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Field trackInactiveStyle;

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div2/DivSliderTemplate$RangeTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivSliderTemplate$RangeTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function2 m128315a() {
                return RangeTemplate.f142268l;
            }
        }

        public RangeTemplate(ParsingEnvironment env, RangeTemplate rangeTemplate, boolean z2, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Field field = rangeTemplate != null ? rangeTemplate.end : null;
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            TypeHelper typeHelper = TypeHelpersKt.f135652b;
            Field fieldM123439w = JsonTemplateParser.m123439w(json, TtmlNode.END, z2, field, function1M123466d, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
            this.end = fieldM123439w;
            Field fieldM123435s = JsonTemplateParser.m123435s(json, "margins", z2, rangeTemplate != null ? rangeTemplate.margins : null, DivEdgeInsetsTemplate.INSTANCE.m125690a(), logger, env);
            Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.margins = fieldM123435s;
            Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "start", z2, rangeTemplate != null ? rangeTemplate.start : null, ParsingConvertersKt.m123466d(), logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
            this.start = fieldM123439w2;
            Field field2 = rangeTemplate != null ? rangeTemplate.trackActiveStyle : null;
            DivDrawableTemplate.Companion companion = DivDrawableTemplate.INSTANCE;
            Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "track_active_style", z2, field2, companion.m125618a(), logger, env);
            Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.trackActiveStyle = fieldM123435s2;
            Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "track_inactive_style", z2, rangeTemplate != null ? rangeTemplate.trackInactiveStyle : null, companion.m125618a(), logger, env);
            Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.trackInactiveStyle = fieldM123435s3;
        }

        public /* synthetic */ RangeTemplate(ParsingEnvironment parsingEnvironment, RangeTemplate rangeTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(parsingEnvironment, (i3 & 2) != 0 ? null : rangeTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
        }

        @Override // com.yandex.div.json.JsonTemplate
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public DivSlider.Range mo124140a(ParsingEnvironment env, JSONObject rawData) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(rawData, "rawData");
            return new DivSlider.Range((Expression) FieldKt.m123515e(this.end, env, TtmlNode.END, rawData, f142263g), (DivEdgeInsets) FieldKt.m123518h(this.margins, env, "margins", rawData, f142264h), (Expression) FieldKt.m123515e(this.start, env, "start", rawData, f142265i), (DivDrawable) FieldKt.m123518h(this.trackActiveStyle, env, "track_active_style", rawData, f142266j), (DivDrawable) FieldKt.m123518h(this.trackInactiveStyle, env, "track_inactive_style", rawData, f142267k));
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonTemplateParserKt.m123447e(jSONObject, TtmlNode.END, this.end);
            JsonTemplateParserKt.m123451i(jSONObject, "margins", this.margins);
            JsonTemplateParserKt.m123447e(jSONObject, "start", this.start);
            JsonTemplateParserKt.m123451i(jSONObject, "track_active_style", this.trackActiveStyle);
            JsonTemplateParserKt.m123451i(jSONObject, "track_inactive_style", this.trackInactiveStyle);
            return jSONObject;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u0000 &2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001'B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0016R \u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0016¨\u0006("}, m150671d2 = {"Lcom/yandex/div2/DivSliderTemplate$TextStyleTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivSlider$TextStyle;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivSliderTemplate$TextStyleTemplate;ZLorg/json/JSONObject;)V", "rawData", "r", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivSlider$TextStyle;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/yandex/div2/DivSizeUnit;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "fontSizeUnit", "Lcom/yandex/div2/DivFontWeight;", "c", TtmlNode.ATTR_TTS_FONT_WEIGHT, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "fontWeightValue", "Lcom/yandex/div2/DivPointTemplate;", "e", "offset", "", "f", "textColor", "g", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class TextStyleTemplate implements JSONSerializable, JsonTemplate<DivSlider.TextStyle> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: h */
        private static final Expression f142281h;

        /* JADX INFO: renamed from: i */
        private static final Expression f142282i;

        /* JADX INFO: renamed from: j */
        private static final Expression f142283j;

        /* JADX INFO: renamed from: k */
        private static final TypeHelper f142284k;

        /* JADX INFO: renamed from: l */
        private static final TypeHelper f142285l;

        /* JADX INFO: renamed from: m */
        private static final ValueValidator f142286m;

        /* JADX INFO: renamed from: n */
        private static final ValueValidator f142287n;

        /* JADX INFO: renamed from: o */
        private static final ValueValidator f142288o;

        /* JADX INFO: renamed from: p */
        private static final ValueValidator f142289p;

        /* JADX INFO: renamed from: q */
        private static final Function3 f142290q;

        /* JADX INFO: renamed from: r */
        private static final Function3 f142291r;

        /* JADX INFO: renamed from: s */
        private static final Function3 f142292s;

        /* JADX INFO: renamed from: t */
        private static final Function3 f142293t;

        /* JADX INFO: renamed from: u */
        private static final Function3 f142294u;

        /* JADX INFO: renamed from: v */
        private static final Function3 f142295v;

        /* JADX INFO: renamed from: w */
        private static final Function2 f142296w;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field fontSize;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Field fontSizeUnit;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Field fontWeight;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Field fontWeightValue;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Field offset;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Field textColor;

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div2/DivSliderTemplate$TextStyleTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivSliderTemplate$TextStyleTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "FONT_SIZE_TEMPLATE_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivSizeUnit;", "FONT_SIZE_UNIT_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "FONT_SIZE_VALIDATOR", "Lcom/yandex/div2/DivFontWeight;", "FONT_WEIGHT_DEFAULT_VALUE", "FONT_WEIGHT_VALUE_TEMPLATE_VALIDATOR", "FONT_WEIGHT_VALUE_VALIDATOR", "", "TEXT_COLOR_DEFAULT_VALUE", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_FONT_SIZE_UNIT", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_FONT_WEIGHT", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function2 m128339a() {
                return TextStyleTemplate.f142296w;
            }
        }

        static {
            Expression.Companion companion = Expression.INSTANCE;
            f142281h = companion.m124188a(DivSizeUnit.SP);
            f142282i = companion.m124188a(DivFontWeight.REGULAR);
            f142283j = companion.m124188a(-16777216);
            TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
            f142284k = companion2.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSliderTemplate$TextStyleTemplate$Companion$TYPE_HELPER_FONT_SIZE_UNIT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivSizeUnit);
                }
            });
            f142285l = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSliderTemplate$TextStyleTemplate$Companion$TYPE_HELPER_FONT_WEIGHT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivFontWeight);
                }
            });
            f142286m = new ValueValidator() { // from class: com.yandex.div2.nd
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivSliderTemplate.TextStyleTemplate.m128326f(((Long) obj).longValue());
                }
            };
            f142287n = new ValueValidator() { // from class: com.yandex.div2.od
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivSliderTemplate.TextStyleTemplate.m128327g(((Long) obj).longValue());
                }
            };
            f142288o = new ValueValidator() { // from class: com.yandex.div2.pd
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivSliderTemplate.TextStyleTemplate.m128328h(((Long) obj).longValue());
                }
            };
            f142289p = new ValueValidator() { // from class: com.yandex.div2.qd
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivSliderTemplate.TextStyleTemplate.m128329i(((Long) obj).longValue());
                }
            };
            f142290q = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSliderTemplate$TextStyleTemplate$Companion$FONT_SIZE_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123384v = JsonParser.m123384v(json, key, ParsingConvertersKt.m123466d(), DivSliderTemplate.TextStyleTemplate.f142287n, env.getLogger(), env, TypeHelpersKt.f135652b);
                    Intrinsics.m151743i(expressionM123384v, "readExpression(json, key…er, env, TYPE_HELPER_INT)");
                    return expressionM123384v;
                }
            };
            f142291r = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivSizeUnit>>() { // from class: com.yandex.div2.DivSliderTemplate$TextStyleTemplate$Companion$FONT_SIZE_UNIT_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, DivSizeUnit.INSTANCE.m128119a(), env.getLogger(), env, DivSliderTemplate.TextStyleTemplate.f142281h, DivSliderTemplate.TextStyleTemplate.f142284k);
                    return expressionM123356N == null ? DivSliderTemplate.TextStyleTemplate.f142281h : expressionM123356N;
                }
            };
            f142292s = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivFontWeight>>() { // from class: com.yandex.div2.DivSliderTemplate$TextStyleTemplate$Companion$FONT_WEIGHT_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, DivFontWeight.INSTANCE.m125904a(), env.getLogger(), env, DivSliderTemplate.TextStyleTemplate.f142282i, DivSliderTemplate.TextStyleTemplate.f142285l);
                    return expressionM123356N == null ? DivSliderTemplate.TextStyleTemplate.f142282i : expressionM123356N;
                }
            };
            f142293t = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSliderTemplate$TextStyleTemplate$Companion$FONT_WEIGHT_VALUE_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivSliderTemplate.TextStyleTemplate.f142289p, env.getLogger(), env, TypeHelpersKt.f135652b);
                }
            };
            f142294u = new Function3<String, JSONObject, ParsingEnvironment, DivPoint>() { // from class: com.yandex.div2.DivSliderTemplate$TextStyleTemplate$Companion$OFFSET_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivPoint invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return (DivPoint) JsonParser.m123345C(json, key, DivPoint.INSTANCE.m127535b(), env.getLogger(), env);
                }
            };
            f142295v = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivSliderTemplate$TextStyleTemplate$Companion$TEXT_COLOR_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, DivSliderTemplate.TextStyleTemplate.f142283j, TypeHelpersKt.f135656f);
                    return expressionM123356N == null ? DivSliderTemplate.TextStyleTemplate.f142283j : expressionM123356N;
                }
            };
            f142296w = new Function2<ParsingEnvironment, JSONObject, TextStyleTemplate>() { // from class: com.yandex.div2.DivSliderTemplate$TextStyleTemplate$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivSliderTemplate.TextStyleTemplate invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return new DivSliderTemplate.TextStyleTemplate(env, null, false, it, 6, null);
                }
            };
        }

        public TextStyleTemplate(ParsingEnvironment env, TextStyleTemplate textStyleTemplate, boolean z2, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Field field = textStyleTemplate != null ? textStyleTemplate.fontSize : null;
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator = f142286m;
            TypeHelper typeHelper = TypeHelpersKt.f135652b;
            Field fieldM123427k = JsonTemplateParser.m123427k(json, "font_size", z2, field, function1M123466d, valueValidator, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123427k, "readFieldWithExpression(…er, env, TYPE_HELPER_INT)");
            this.fontSize = fieldM123427k;
            Field fieldM123439w = JsonTemplateParser.m123439w(json, "font_size_unit", z2, textStyleTemplate != null ? textStyleTemplate.fontSizeUnit : null, DivSizeUnit.INSTANCE.m128119a(), logger, env, f142284k);
            Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…PE_HELPER_FONT_SIZE_UNIT)");
            this.fontSizeUnit = fieldM123439w;
            Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "font_weight", z2, textStyleTemplate != null ? textStyleTemplate.fontWeight : null, DivFontWeight.INSTANCE.m125904a(), logger, env, f142285l);
            Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp… TYPE_HELPER_FONT_WEIGHT)");
            this.fontWeight = fieldM123439w2;
            Field fieldM123438v = JsonTemplateParser.m123438v(json, "font_weight_value", z2, textStyleTemplate != null ? textStyleTemplate.fontWeightValue : null, ParsingConvertersKt.m123466d(), f142288o, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
            this.fontWeightValue = fieldM123438v;
            Field fieldM123435s = JsonTemplateParser.m123435s(json, "offset", z2, textStyleTemplate != null ? textStyleTemplate.offset : null, DivPointTemplate.INSTANCE.m127539a(), logger, env);
            Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.offset = fieldM123435s;
            Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "text_color", z2, textStyleTemplate != null ? textStyleTemplate.textColor : null, ParsingConvertersKt.m123467e(), logger, env, TypeHelpersKt.f135656f);
            Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
            this.textColor = fieldM123439w3;
        }

        public /* synthetic */ TextStyleTemplate(ParsingEnvironment parsingEnvironment, TextStyleTemplate textStyleTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(parsingEnvironment, (i3 & 2) != 0 ? null : textStyleTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static final boolean m128326f(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static final boolean m128327g(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static final boolean m128328h(long j3) {
            return j3 > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final boolean m128329i(long j3) {
            return j3 > 0;
        }

        @Override // com.yandex.div.json.JsonTemplate
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public DivSlider.TextStyle mo124140a(ParsingEnvironment env, JSONObject rawData) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(rawData, "rawData");
            Expression expression = (Expression) FieldKt.m123512b(this.fontSize, env, "font_size", rawData, f142290q);
            Expression expression2 = (Expression) FieldKt.m123515e(this.fontSizeUnit, env, "font_size_unit", rawData, f142291r);
            if (expression2 == null) {
                expression2 = f142281h;
            }
            Expression expression3 = expression2;
            Expression expression4 = (Expression) FieldKt.m123515e(this.fontWeight, env, "font_weight", rawData, f142292s);
            if (expression4 == null) {
                expression4 = f142282i;
            }
            Expression expression5 = expression4;
            Expression expression6 = (Expression) FieldKt.m123515e(this.fontWeightValue, env, "font_weight_value", rawData, f142293t);
            DivPoint divPoint = (DivPoint) FieldKt.m123518h(this.offset, env, "offset", rawData, f142294u);
            Expression expression7 = (Expression) FieldKt.m123515e(this.textColor, env, "text_color", rawData, f142295v);
            if (expression7 == null) {
                expression7 = f142283j;
            }
            return new DivSlider.TextStyle(expression, expression3, expression5, expression6, divPoint, expression7);
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonTemplateParserKt.m123447e(jSONObject, "font_size", this.fontSize);
            JsonTemplateParserKt.m123448f(jSONObject, "font_size_unit", this.fontSizeUnit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivSliderTemplate$TextStyleTemplate$writeToJSON$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivSizeUnit v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivSizeUnit.INSTANCE.m128120b(v2);
                }
            });
            JsonTemplateParserKt.m123448f(jSONObject, "font_weight", this.fontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivSliderTemplate$TextStyleTemplate$writeToJSON$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivFontWeight v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivFontWeight.INSTANCE.m125905b(v2);
                }
            });
            JsonTemplateParserKt.m123447e(jSONObject, "font_weight_value", this.fontWeightValue);
            JsonTemplateParserKt.m123451i(jSONObject, "offset", this.offset);
            JsonTemplateParserKt.m123448f(jSONObject, "text_color", this.textColor, ParsingConvertersKt.m123464b());
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        f142125T = companion.m124188a(Double.valueOf(1.0d));
        f142127U = new DivSize.WrapContent(new DivWrapContentSize(null, null, null, 7, null));
        f142129V = companion.m124188a(100L);
        f142131W = companion.m124188a(0L);
        f142133X = companion.m124188a(DivVisibility.VISIBLE);
        f142135Y = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f142137Z = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f142139a0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f142141b0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f142143c0 = new ValueValidator() { // from class: com.yandex.div2.fd
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSliderTemplate.m128247j(((Double) obj).doubleValue());
            }
        };
        f142145d0 = new ValueValidator() { // from class: com.yandex.div2.gd
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSliderTemplate.m128248k(((Double) obj).doubleValue());
            }
        };
        f142147e0 = new ValueValidator() { // from class: com.yandex.div2.hd
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSliderTemplate.m128249l(((Long) obj).longValue());
            }
        };
        f142148f0 = new ValueValidator() { // from class: com.yandex.div2.id
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSliderTemplate.m128250m(((Long) obj).longValue());
            }
        };
        f142149g0 = new ValueValidator() { // from class: com.yandex.div2.jd
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSliderTemplate.m128251n(((Long) obj).longValue());
            }
        };
        f142150h0 = new ValueValidator() { // from class: com.yandex.div2.kd
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSliderTemplate.m128252o(((Long) obj).longValue());
            }
        };
        f142151i0 = new ListValidator() { // from class: com.yandex.div2.ld
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivSliderTemplate.m128254q(list);
            }
        };
        f142152j0 = new ListValidator() { // from class: com.yandex.div2.md
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivSliderTemplate.m128253p(list);
            }
        };
        f142153k0 = new Function3<String, JSONObject, ParsingEnvironment, DivAccessibility>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$ACCESSIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibility invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAccessibility) JsonParser.m123345C(json, key, DivAccessibility.INSTANCE.m124609b(), env.getLogger(), env);
            }
        };
        f142154l0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivSliderTemplate.f142137Z);
            }
        };
        f142155m0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivSliderTemplate.f142139a0);
            }
        };
        f142156n0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivSliderTemplate.f142145d0, env.getLogger(), env, DivSliderTemplate.f142125T, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivSliderTemplate.f142125T : expressionM123354L;
            }
        };
        f142157o0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivBackground>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$BACKGROUND_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivBackground.INSTANCE.m124916b(), env.getLogger(), env);
            }
        };
        f142158p0 = new Function3<String, JSONObject, ParsingEnvironment, DivBorder>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$BORDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivBorder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivBorder) JsonParser.m123345C(json, key, DivBorder.INSTANCE.m124987b(), env.getLogger(), env);
            }
        };
        f142159q0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$COLUMN_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivSliderTemplate.f142148f0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f142160r0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivDisappearAction>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$DISAPPEAR_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivDisappearAction.INSTANCE.m125563b(), env.getLogger(), env);
            }
        };
        f142161s0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivExtension>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$EXTENSIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivExtension.INSTANCE.m125703b(), env.getLogger(), env);
            }
        };
        f142162t0 = new Function3<String, JSONObject, ParsingEnvironment, DivFocus>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$FOCUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFocus invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivFocus) JsonParser.m123345C(json, key, DivFocus.INSTANCE.m125877b(), env.getLogger(), env);
            }
        };
        f142163u0 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivSliderTemplate.f142127U : divSize;
            }
        };
        f142164v0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f142165w0 = new Function3<String, JSONObject, ParsingEnvironment, DivLayoutProvider>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$LAYOUT_PROVIDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivLayoutProvider invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivLayoutProvider) JsonParser.m123345C(json, key, DivLayoutProvider.INSTANCE.m127068b(), env.getLogger(), env);
            }
        };
        f142166x0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$MARGINS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f142167y0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$MAX_VALUE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123466d(), env.getLogger(), env, DivSliderTemplate.f142129V, TypeHelpersKt.f135652b);
                return expressionM123356N == null ? DivSliderTemplate.f142129V : expressionM123356N;
            }
        };
        f142168z0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$MIN_VALUE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123466d(), env.getLogger(), env, DivSliderTemplate.f142131W, TypeHelpersKt.f135652b);
                return expressionM123356N == null ? DivSliderTemplate.f142131W : expressionM123356N;
            }
        };
        f142105A0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$PADDINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f142106B0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivSlider.Range>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$RANGES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivSlider.Range.INSTANCE.m128209b(), env.getLogger(), env);
            }
        };
        f142107C0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$REUSE_ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f142108D0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$ROW_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivSliderTemplate.f142150h0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f142109E0 = new Function3<String, JSONObject, ParsingEnvironment, DivAccessibility>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$SECONDARY_VALUE_ACCESSIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibility invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAccessibility) JsonParser.m123345C(json, key, DivAccessibility.INSTANCE.m124609b(), env.getLogger(), env);
            }
        };
        f142110F0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$SELECTED_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f142111G0 = new Function3<String, JSONObject, ParsingEnvironment, DivDrawable>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$THUMB_SECONDARY_STYLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivDrawable invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivDrawable) JsonParser.m123345C(json, key, DivDrawable.INSTANCE.m125610b(), env.getLogger(), env);
            }
        };
        f142112H0 = new Function3<String, JSONObject, ParsingEnvironment, DivSlider.TextStyle>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$THUMB_SECONDARY_TEXT_STYLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSlider.TextStyle invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivSlider.TextStyle) JsonParser.m123345C(json, key, DivSlider.TextStyle.INSTANCE.m128224b(), env.getLogger(), env);
            }
        };
        f142113I0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$THUMB_SECONDARY_VALUE_VARIABLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f142114J0 = new Function3<String, JSONObject, ParsingEnvironment, DivDrawable>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$THUMB_STYLE_READER$1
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
        f142115K0 = new Function3<String, JSONObject, ParsingEnvironment, DivSlider.TextStyle>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$THUMB_TEXT_STYLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSlider.TextStyle invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivSlider.TextStyle) JsonParser.m123345C(json, key, DivSlider.TextStyle.INSTANCE.m128224b(), env.getLogger(), env);
            }
        };
        f142116L0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$THUMB_VALUE_VARIABLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f142117M0 = new Function3<String, JSONObject, ParsingEnvironment, DivDrawable>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TICK_MARK_ACTIVE_STYLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivDrawable invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivDrawable) JsonParser.m123345C(json, key, DivDrawable.INSTANCE.m125610b(), env.getLogger(), env);
            }
        };
        f142118N0 = new Function3<String, JSONObject, ParsingEnvironment, DivDrawable>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TICK_MARK_INACTIVE_STYLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivDrawable invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivDrawable) JsonParser.m123345C(json, key, DivDrawable.INSTANCE.m125610b(), env.getLogger(), env);
            }
        };
        f142119O0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTooltip>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TOOLTIPS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTooltip.INSTANCE.m129346b(), env.getLogger(), env);
            }
        };
        f142120P0 = new Function3<String, JSONObject, ParsingEnvironment, DivDrawable>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TRACK_ACTIVE_STYLE_READER$1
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
        f142121Q0 = new Function3<String, JSONObject, ParsingEnvironment, DivDrawable>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TRACK_INACTIVE_STYLE_READER$1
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
        f142122R0 = new Function3<String, JSONObject, ParsingEnvironment, DivTransform>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TRANSFORM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTransform invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTransform) JsonParser.m123345C(json, key, DivTransform.INSTANCE.m129380b(), env.getLogger(), env);
            }
        };
        f142124S0 = new Function3<String, JSONObject, ParsingEnvironment, DivChangeTransition>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TRANSITION_CHANGE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivChangeTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivChangeTransition) JsonParser.m123345C(json, key, DivChangeTransition.INSTANCE.m125061b(), env.getLogger(), env);
            }
        };
        f142126T0 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TRANSITION_IN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f142128U0 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TRANSITION_OUT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f142130V0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTransitionTrigger>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TRANSITION_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123359Q(json, key, DivTransitionTrigger.INSTANCE.m129400a(), DivSliderTemplate.f142151i0, env.getLogger(), env);
            }
        };
        f142132W0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$TYPE_READER$1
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
        f142134X0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTrigger>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$VARIABLE_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTrigger.INSTANCE.m129410b(), env.getLogger(), env);
            }
        };
        f142136Y0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVariable>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$VARIABLES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVariable.INSTANCE.m129469b(), env.getLogger(), env);
            }
        };
        f142138Z0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivVisibility>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$VISIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivVisibility.INSTANCE.m129679a(), env.getLogger(), env, DivSliderTemplate.f142133X, DivSliderTemplate.f142141b0);
                return expressionM123356N == null ? DivSliderTemplate.f142133X : expressionM123356N;
            }
        };
        f142140a1 = new Function3<String, JSONObject, ParsingEnvironment, DivVisibilityAction>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$VISIBILITY_ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVisibilityAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivVisibilityAction) JsonParser.m123345C(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f142142b1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVisibilityAction>>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$VISIBILITY_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f142144c1 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$WIDTH_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivSliderTemplate.f142135Y : divSize;
            }
        };
        f142146d1 = new Function2<ParsingEnvironment, JSONObject, DivSliderTemplate>() { // from class: com.yandex.div2.DivSliderTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSliderTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivSliderTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivSliderTemplate(ParsingEnvironment env, DivSliderTemplate divSliderTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field field = divSliderTemplate != null ? divSliderTemplate.accessibility : null;
        DivAccessibilityTemplate.Companion companion = DivAccessibilityTemplate.INSTANCE;
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "accessibility", z2, field, companion.m124632a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.accessibility = fieldM123435s;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "alignment_horizontal", z2, divSliderTemplate != null ? divSliderTemplate.alignmentHorizontal : null, DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, f142137Z);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…PER_ALIGNMENT_HORIZONTAL)");
        this.alignmentHorizontal = fieldM123439w;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "alignment_vertical", z2, divSliderTemplate != null ? divSliderTemplate.alignmentVertical : null, DivAlignmentVertical.INSTANCE.m124794a(), logger, env, f142139a0);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…ELPER_ALIGNMENT_VERTICAL)");
        this.alignmentVertical = fieldM123439w2;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "alpha", z2, divSliderTemplate != null ? divSliderTemplate.alpha : null, ParsingConvertersKt.m123465c(), f142143c0, logger, env, TypeHelpersKt.f135654d);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.alpha = fieldM123438v;
        Field fieldM123414A = JsonTemplateParser.m123414A(json, C23480G2.f163257g, z2, divSliderTemplate != null ? divSliderTemplate.background : null, DivBackgroundTemplate.INSTANCE.m124928a(), logger, env);
        Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.background = fieldM123414A;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "border", z2, divSliderTemplate != null ? divSliderTemplate.border : null, DivBorderTemplate.INSTANCE.m124997a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.border = fieldM123435s2;
        Field field2 = divSliderTemplate != null ? divSliderTemplate.columnSpan : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator = f142147e0;
        TypeHelper typeHelper = TypeHelpersKt.f135652b;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "column_span", z2, field2, function1M123466d, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.columnSpan = fieldM123438v2;
        Field fieldM123414A2 = JsonTemplateParser.m123414A(json, "disappear_actions", z2, divSliderTemplate != null ? divSliderTemplate.disappearActions : null, DivDisappearActionTemplate.INSTANCE.m125586a(), logger, env);
        Intrinsics.m151743i(fieldM123414A2, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.disappearActions = fieldM123414A2;
        Field fieldM123414A3 = JsonTemplateParser.m123414A(json, "extensions", z2, divSliderTemplate != null ? divSliderTemplate.extensions : null, DivExtensionTemplate.INSTANCE.m125707a(), logger, env);
        Intrinsics.m151743i(fieldM123414A3, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.extensions = fieldM123414A3;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "focus", z2, divSliderTemplate != null ? divSliderTemplate.focus : null, DivFocusTemplate.INSTANCE.m125885a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.focus = fieldM123435s3;
        Field field3 = divSliderTemplate != null ? divSliderTemplate.height : null;
        DivSizeTemplate.Companion companion2 = DivSizeTemplate.INSTANCE;
        Field fieldM123435s4 = JsonTemplateParser.m123435s(json, "height", z2, field3, companion2.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s4, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.height = fieldM123435s4;
        Field fieldM123431o = JsonTemplateParser.m123431o(json, "id", z2, divSliderTemplate != null ? divSliderTemplate.id : null, logger, env);
        Intrinsics.m151743i(fieldM123431o, "readOptionalField(json, … parent?.id, logger, env)");
        this.id = fieldM123431o;
        Field fieldM123435s5 = JsonTemplateParser.m123435s(json, "layout_provider", z2, divSliderTemplate != null ? divSliderTemplate.layoutProvider : null, DivLayoutProviderTemplate.INSTANCE.m127072a(), logger, env);
        Intrinsics.m151743i(fieldM123435s5, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.layoutProvider = fieldM123435s5;
        Field field4 = divSliderTemplate != null ? divSliderTemplate.margins : null;
        DivEdgeInsetsTemplate.Companion companion3 = DivEdgeInsetsTemplate.INSTANCE;
        Field fieldM123435s6 = JsonTemplateParser.m123435s(json, "margins", z2, field4, companion3.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s6, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.margins = fieldM123435s6;
        Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "max_value", z2, divSliderTemplate != null ? divSliderTemplate.maxValue : null, ParsingConvertersKt.m123466d(), logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.maxValue = fieldM123439w3;
        Field fieldM123439w4 = JsonTemplateParser.m123439w(json, "min_value", z2, divSliderTemplate != null ? divSliderTemplate.minValue : null, ParsingConvertersKt.m123466d(), logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123439w4, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.minValue = fieldM123439w4;
        Field fieldM123435s7 = JsonTemplateParser.m123435s(json, "paddings", z2, divSliderTemplate != null ? divSliderTemplate.paddings : null, companion3.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s7, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.paddings = fieldM123435s7;
        Field fieldM123414A4 = JsonTemplateParser.m123414A(json, "ranges", z2, divSliderTemplate != null ? divSliderTemplate.ranges : null, RangeTemplate.INSTANCE.m128315a(), logger, env);
        Intrinsics.m151743i(fieldM123414A4, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.ranges = fieldM123414A4;
        Field fieldM123437u = JsonTemplateParser.m123437u(json, "reuse_id", z2, divSliderTemplate != null ? divSliderTemplate.reuseId : null, logger, env, TypeHelpersKt.f135653c);
        Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.reuseId = fieldM123437u;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "row_span", z2, divSliderTemplate != null ? divSliderTemplate.rowSpan : null, ParsingConvertersKt.m123466d(), f142149g0, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.rowSpan = fieldM123438v3;
        Field fieldM123435s8 = JsonTemplateParser.m123435s(json, "secondary_value_accessibility", z2, divSliderTemplate != null ? divSliderTemplate.secondaryValueAccessibility : null, companion.m124632a(), logger, env);
        Intrinsics.m151743i(fieldM123435s8, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.secondaryValueAccessibility = fieldM123435s8;
        Field fieldM123414A5 = JsonTemplateParser.m123414A(json, "selected_actions", z2, divSliderTemplate != null ? divSliderTemplate.selectedActions : null, DivActionTemplate.INSTANCE.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A5, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.selectedActions = fieldM123414A5;
        Field field5 = divSliderTemplate != null ? divSliderTemplate.thumbSecondaryStyle : null;
        DivDrawableTemplate.Companion companion4 = DivDrawableTemplate.INSTANCE;
        Field fieldM123435s9 = JsonTemplateParser.m123435s(json, "thumb_secondary_style", z2, field5, companion4.m125618a(), logger, env);
        Intrinsics.m151743i(fieldM123435s9, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.thumbSecondaryStyle = fieldM123435s9;
        Field field6 = divSliderTemplate != null ? divSliderTemplate.thumbSecondaryTextStyle : null;
        TextStyleTemplate.Companion companion5 = TextStyleTemplate.INSTANCE;
        Field fieldM123435s10 = JsonTemplateParser.m123435s(json, "thumb_secondary_text_style", z2, field6, companion5.m128339a(), logger, env);
        Intrinsics.m151743i(fieldM123435s10, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.thumbSecondaryTextStyle = fieldM123435s10;
        Field fieldM123431o2 = JsonTemplateParser.m123431o(json, "thumb_secondary_value_variable", z2, divSliderTemplate != null ? divSliderTemplate.thumbSecondaryValueVariable : null, logger, env);
        Intrinsics.m151743i(fieldM123431o2, "readOptionalField(json, …lueVariable, logger, env)");
        this.thumbSecondaryValueVariable = fieldM123431o2;
        Field fieldM123424h = JsonTemplateParser.m123424h(json, "thumb_style", z2, divSliderTemplate != null ? divSliderTemplate.thumbStyle : null, companion4.m125618a(), logger, env);
        Intrinsics.m151743i(fieldM123424h, "readField(json, \"thumb_s…ate.CREATOR, logger, env)");
        this.thumbStyle = fieldM123424h;
        Field fieldM123435s11 = JsonTemplateParser.m123435s(json, "thumb_text_style", z2, divSliderTemplate != null ? divSliderTemplate.thumbTextStyle : null, companion5.m128339a(), logger, env);
        Intrinsics.m151743i(fieldM123435s11, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.thumbTextStyle = fieldM123435s11;
        Field fieldM123431o3 = JsonTemplateParser.m123431o(json, "thumb_value_variable", z2, divSliderTemplate != null ? divSliderTemplate.thumbValueVariable : null, logger, env);
        Intrinsics.m151743i(fieldM123431o3, "readOptionalField(json, …lueVariable, logger, env)");
        this.thumbValueVariable = fieldM123431o3;
        Field fieldM123435s12 = JsonTemplateParser.m123435s(json, "tick_mark_active_style", z2, divSliderTemplate != null ? divSliderTemplate.tickMarkActiveStyle : null, companion4.m125618a(), logger, env);
        Intrinsics.m151743i(fieldM123435s12, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.tickMarkActiveStyle = fieldM123435s12;
        Field fieldM123435s13 = JsonTemplateParser.m123435s(json, "tick_mark_inactive_style", z2, divSliderTemplate != null ? divSliderTemplate.tickMarkInactiveStyle : null, companion4.m125618a(), logger, env);
        Intrinsics.m151743i(fieldM123435s13, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.tickMarkInactiveStyle = fieldM123435s13;
        Field fieldM123414A6 = JsonTemplateParser.m123414A(json, "tooltips", z2, divSliderTemplate != null ? divSliderTemplate.tooltips : null, DivTooltipTemplate.INSTANCE.m129365a(), logger, env);
        Intrinsics.m151743i(fieldM123414A6, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.tooltips = fieldM123414A6;
        Field fieldM123424h2 = JsonTemplateParser.m123424h(json, "track_active_style", z2, divSliderTemplate != null ? divSliderTemplate.trackActiveStyle : null, companion4.m125618a(), logger, env);
        Intrinsics.m151743i(fieldM123424h2, "readField(json, \"track_a…ate.CREATOR, logger, env)");
        this.trackActiveStyle = fieldM123424h2;
        Field fieldM123424h3 = JsonTemplateParser.m123424h(json, "track_inactive_style", z2, divSliderTemplate != null ? divSliderTemplate.trackInactiveStyle : null, companion4.m125618a(), logger, env);
        Intrinsics.m151743i(fieldM123424h3, "readField(json, \"track_i…ate.CREATOR, logger, env)");
        this.trackInactiveStyle = fieldM123424h3;
        Field fieldM123435s14 = JsonTemplateParser.m123435s(json, "transform", z2, divSliderTemplate != null ? divSliderTemplate.transform : null, DivTransformTemplate.INSTANCE.m129386a(), logger, env);
        Intrinsics.m151743i(fieldM123435s14, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transform = fieldM123435s14;
        Field fieldM123435s15 = JsonTemplateParser.m123435s(json, "transition_change", z2, divSliderTemplate != null ? divSliderTemplate.transitionChange : null, DivChangeTransitionTemplate.INSTANCE.m125070a(), logger, env);
        Intrinsics.m151743i(fieldM123435s15, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionChange = fieldM123435s15;
        Field field7 = divSliderTemplate != null ? divSliderTemplate.transitionIn : null;
        DivAppearanceTransitionTemplate.Companion companion6 = DivAppearanceTransitionTemplate.INSTANCE;
        Field fieldM123435s16 = JsonTemplateParser.m123435s(json, "transition_in", z2, field7, companion6.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s16, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionIn = fieldM123435s16;
        Field fieldM123435s17 = JsonTemplateParser.m123435s(json, "transition_out", z2, divSliderTemplate != null ? divSliderTemplate.transitionOut : null, companion6.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s17, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionOut = fieldM123435s17;
        Field fieldM123441y = JsonTemplateParser.m123441y(json, "transition_triggers", z2, divSliderTemplate != null ? divSliderTemplate.transitionTriggers : null, DivTransitionTrigger.INSTANCE.m129400a(), f142152j0, logger, env);
        Intrinsics.m151743i(fieldM123441y, "readOptionalListField(js…E_VALIDATOR, logger, env)");
        this.transitionTriggers = fieldM123441y;
        Field fieldM123414A7 = JsonTemplateParser.m123414A(json, "variable_triggers", z2, divSliderTemplate != null ? divSliderTemplate.variableTriggers : null, DivTriggerTemplate.INSTANCE.m129429a(), logger, env);
        Intrinsics.m151743i(fieldM123414A7, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variableTriggers = fieldM123414A7;
        Field fieldM123414A8 = JsonTemplateParser.m123414A(json, "variables", z2, divSliderTemplate != null ? divSliderTemplate.variables : null, DivVariableTemplate.INSTANCE.m129484a(), logger, env);
        Intrinsics.m151743i(fieldM123414A8, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variables = fieldM123414A8;
        Field fieldM123439w5 = JsonTemplateParser.m123439w(json, "visibility", z2, divSliderTemplate != null ? divSliderTemplate.visibility : null, DivVisibility.INSTANCE.m129679a(), logger, env, f142141b0);
        Intrinsics.m151743i(fieldM123439w5, "readOptionalFieldWithExp…, TYPE_HELPER_VISIBILITY)");
        this.visibility = fieldM123439w5;
        Field field8 = divSliderTemplate != null ? divSliderTemplate.visibilityAction : null;
        DivVisibilityActionTemplate.Companion companion7 = DivVisibilityActionTemplate.INSTANCE;
        Field fieldM123435s18 = JsonTemplateParser.m123435s(json, "visibility_action", z2, field8, companion7.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123435s18, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.visibilityAction = fieldM123435s18;
        Field fieldM123414A9 = JsonTemplateParser.m123414A(json, "visibility_actions", z2, divSliderTemplate != null ? divSliderTemplate.visibilityActions : null, companion7.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123414A9, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.visibilityActions = fieldM123414A9;
        Field fieldM123435s19 = JsonTemplateParser.m123435s(json, "width", z2, divSliderTemplate != null ? divSliderTemplate.width : null, companion2.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s19, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.width = fieldM123435s19;
    }

    public /* synthetic */ DivSliderTemplate(ParsingEnvironment parsingEnvironment, DivSliderTemplate divSliderTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divSliderTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m128247j(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m128248k(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m128249l(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m128250m(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m128251n(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m128252o(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m128253p(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final boolean m128254q(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public DivSlider mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivAccessibility divAccessibility = (DivAccessibility) FieldKt.m123518h(this.accessibility, env, "accessibility", rawData, f142153k0);
        Expression expression = (Expression) FieldKt.m123515e(this.alignmentHorizontal, env, "alignment_horizontal", rawData, f142154l0);
        Expression expression2 = (Expression) FieldKt.m123515e(this.alignmentVertical, env, "alignment_vertical", rawData, f142155m0);
        Expression expression3 = (Expression) FieldKt.m123515e(this.alpha, env, "alpha", rawData, f142156n0);
        if (expression3 == null) {
            expression3 = f142125T;
        }
        Expression expression4 = expression3;
        List listM123520j = FieldKt.m123520j(this.background, env, C23480G2.f163257g, rawData, null, f142157o0, 8, null);
        DivBorder divBorder = (DivBorder) FieldKt.m123518h(this.border, env, "border", rawData, f142158p0);
        Expression expression5 = (Expression) FieldKt.m123515e(this.columnSpan, env, "column_span", rawData, f142159q0);
        List listM123520j2 = FieldKt.m123520j(this.disappearActions, env, "disappear_actions", rawData, null, f142160r0, 8, null);
        List listM123520j3 = FieldKt.m123520j(this.extensions, env, "extensions", rawData, null, f142161s0, 8, null);
        DivFocus divFocus = (DivFocus) FieldKt.m123518h(this.focus, env, "focus", rawData, f142162t0);
        DivSize divSize = (DivSize) FieldKt.m123518h(this.height, env, "height", rawData, f142163u0);
        if (divSize == null) {
            divSize = f142127U;
        }
        DivSize divSize2 = divSize;
        String str = (String) FieldKt.m123515e(this.id, env, "id", rawData, f142164v0);
        DivLayoutProvider divLayoutProvider = (DivLayoutProvider) FieldKt.m123518h(this.layoutProvider, env, "layout_provider", rawData, f142165w0);
        DivEdgeInsets divEdgeInsets = (DivEdgeInsets) FieldKt.m123518h(this.margins, env, "margins", rawData, f142166x0);
        Expression expression6 = (Expression) FieldKt.m123515e(this.maxValue, env, "max_value", rawData, f142167y0);
        if (expression6 == null) {
            expression6 = f142129V;
        }
        Expression expression7 = expression6;
        Expression expression8 = (Expression) FieldKt.m123515e(this.minValue, env, "min_value", rawData, f142168z0);
        if (expression8 == null) {
            expression8 = f142131W;
        }
        Expression expression9 = expression8;
        DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) FieldKt.m123518h(this.paddings, env, "paddings", rawData, f142105A0);
        List listM123520j4 = FieldKt.m123520j(this.ranges, env, "ranges", rawData, null, f142106B0, 8, null);
        Expression expression10 = (Expression) FieldKt.m123515e(this.reuseId, env, "reuse_id", rawData, f142107C0);
        Expression expression11 = (Expression) FieldKt.m123515e(this.rowSpan, env, "row_span", rawData, f142108D0);
        DivAccessibility divAccessibility2 = (DivAccessibility) FieldKt.m123518h(this.secondaryValueAccessibility, env, "secondary_value_accessibility", rawData, f142109E0);
        List listM123520j5 = FieldKt.m123520j(this.selectedActions, env, "selected_actions", rawData, null, f142110F0, 8, null);
        DivDrawable divDrawable = (DivDrawable) FieldKt.m123518h(this.thumbSecondaryStyle, env, "thumb_secondary_style", rawData, f142111G0);
        DivSlider.TextStyle textStyle = (DivSlider.TextStyle) FieldKt.m123518h(this.thumbSecondaryTextStyle, env, "thumb_secondary_text_style", rawData, f142112H0);
        String str2 = (String) FieldKt.m123515e(this.thumbSecondaryValueVariable, env, "thumb_secondary_value_variable", rawData, f142113I0);
        DivDrawable divDrawable2 = (DivDrawable) FieldKt.m123521k(this.thumbStyle, env, "thumb_style", rawData, f142114J0);
        DivSlider.TextStyle textStyle2 = (DivSlider.TextStyle) FieldKt.m123518h(this.thumbTextStyle, env, "thumb_text_style", rawData, f142115K0);
        String str3 = (String) FieldKt.m123515e(this.thumbValueVariable, env, "thumb_value_variable", rawData, f142116L0);
        DivDrawable divDrawable3 = (DivDrawable) FieldKt.m123518h(this.tickMarkActiveStyle, env, "tick_mark_active_style", rawData, f142117M0);
        DivDrawable divDrawable4 = (DivDrawable) FieldKt.m123518h(this.tickMarkInactiveStyle, env, "tick_mark_inactive_style", rawData, f142118N0);
        List listM123520j6 = FieldKt.m123520j(this.tooltips, env, "tooltips", rawData, null, f142119O0, 8, null);
        DivDrawable divDrawable5 = (DivDrawable) FieldKt.m123521k(this.trackActiveStyle, env, "track_active_style", rawData, f142120P0);
        DivDrawable divDrawable6 = (DivDrawable) FieldKt.m123521k(this.trackInactiveStyle, env, "track_inactive_style", rawData, f142121Q0);
        DivTransform divTransform = (DivTransform) FieldKt.m123518h(this.transform, env, "transform", rawData, f142122R0);
        DivChangeTransition divChangeTransition = (DivChangeTransition) FieldKt.m123518h(this.transitionChange, env, "transition_change", rawData, f142124S0);
        DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) FieldKt.m123518h(this.transitionIn, env, "transition_in", rawData, f142126T0);
        DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) FieldKt.m123518h(this.transitionOut, env, "transition_out", rawData, f142128U0);
        List listM123517g = FieldKt.m123517g(this.transitionTriggers, env, "transition_triggers", rawData, f142151i0, f142130V0);
        List listM123520j7 = FieldKt.m123520j(this.variableTriggers, env, "variable_triggers", rawData, null, f142134X0, 8, null);
        List listM123520j8 = FieldKt.m123520j(this.variables, env, "variables", rawData, null, f142136Y0, 8, null);
        Expression expression12 = (Expression) FieldKt.m123515e(this.visibility, env, "visibility", rawData, f142138Z0);
        if (expression12 == null) {
            expression12 = f142133X;
        }
        Expression expression13 = expression12;
        DivVisibilityAction divVisibilityAction = (DivVisibilityAction) FieldKt.m123518h(this.visibilityAction, env, "visibility_action", rawData, f142140a1);
        List listM123520j9 = FieldKt.m123520j(this.visibilityActions, env, "visibility_actions", rawData, null, f142142b1, 8, null);
        DivSize divSize3 = (DivSize) FieldKt.m123518h(this.width, env, "width", rawData, f142144c1);
        if (divSize3 == null) {
            divSize3 = f142135Y;
        }
        return new DivSlider(divAccessibility, expression, expression2, expression4, listM123520j, divBorder, expression5, listM123520j2, listM123520j3, divFocus, divSize2, str, divLayoutProvider, divEdgeInsets, expression7, expression9, divEdgeInsets2, listM123520j4, expression10, expression11, divAccessibility2, listM123520j5, divDrawable, textStyle, str2, divDrawable2, textStyle2, str3, divDrawable3, divDrawable4, listM123520j6, divDrawable5, divDrawable6, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123517g, listM123520j7, listM123520j8, expression13, divVisibilityAction, listM123520j9, divSize3);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "accessibility", this.accessibility);
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_horizontal", this.alignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivSliderTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_vertical", this.alignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivSliderTemplate$writeToJSON$2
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
        JsonTemplateParserKt.m123447e(jSONObject, "column_span", this.columnSpan);
        JsonTemplateParserKt.m123449g(jSONObject, "disappear_actions", this.disappearActions);
        JsonTemplateParserKt.m123449g(jSONObject, "extensions", this.extensions);
        JsonTemplateParserKt.m123451i(jSONObject, "focus", this.focus);
        JsonTemplateParserKt.m123451i(jSONObject, "height", this.height);
        JsonTemplateParserKt.m123446d(jSONObject, "id", this.id, null, 4, null);
        JsonTemplateParserKt.m123451i(jSONObject, "layout_provider", this.layoutProvider);
        JsonTemplateParserKt.m123451i(jSONObject, "margins", this.margins);
        JsonTemplateParserKt.m123447e(jSONObject, "max_value", this.maxValue);
        JsonTemplateParserKt.m123447e(jSONObject, "min_value", this.minValue);
        JsonTemplateParserKt.m123451i(jSONObject, "paddings", this.paddings);
        JsonTemplateParserKt.m123449g(jSONObject, "ranges", this.ranges);
        JsonTemplateParserKt.m123447e(jSONObject, "reuse_id", this.reuseId);
        JsonTemplateParserKt.m123447e(jSONObject, "row_span", this.rowSpan);
        JsonTemplateParserKt.m123451i(jSONObject, "secondary_value_accessibility", this.secondaryValueAccessibility);
        JsonTemplateParserKt.m123449g(jSONObject, "selected_actions", this.selectedActions);
        JsonTemplateParserKt.m123451i(jSONObject, "thumb_secondary_style", this.thumbSecondaryStyle);
        JsonTemplateParserKt.m123451i(jSONObject, "thumb_secondary_text_style", this.thumbSecondaryTextStyle);
        JsonTemplateParserKt.m123446d(jSONObject, "thumb_secondary_value_variable", this.thumbSecondaryValueVariable, null, 4, null);
        JsonTemplateParserKt.m123451i(jSONObject, "thumb_style", this.thumbStyle);
        JsonTemplateParserKt.m123451i(jSONObject, "thumb_text_style", this.thumbTextStyle);
        JsonTemplateParserKt.m123446d(jSONObject, "thumb_value_variable", this.thumbValueVariable, null, 4, null);
        JsonTemplateParserKt.m123451i(jSONObject, "tick_mark_active_style", this.tickMarkActiveStyle);
        JsonTemplateParserKt.m123451i(jSONObject, "tick_mark_inactive_style", this.tickMarkInactiveStyle);
        JsonTemplateParserKt.m123449g(jSONObject, "tooltips", this.tooltips);
        JsonTemplateParserKt.m123451i(jSONObject, "track_active_style", this.trackActiveStyle);
        JsonTemplateParserKt.m123451i(jSONObject, "track_inactive_style", this.trackInactiveStyle);
        JsonTemplateParserKt.m123451i(jSONObject, "transform", this.transform);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_change", this.transitionChange);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_in", this.transitionIn);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_out", this.transitionOut);
        JsonTemplateParserKt.m123450h(jSONObject, "transition_triggers", this.transitionTriggers, new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivSliderTemplate$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "slider", null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "variable_triggers", this.variableTriggers);
        JsonTemplateParserKt.m123449g(jSONObject, "variables", this.variables);
        JsonTemplateParserKt.m123448f(jSONObject, "visibility", this.visibility, new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivSliderTemplate$writeToJSON$4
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
