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
@Metadata(m150670d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 \u0085\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0004\u0086\u0001\u0087\u0001B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0015R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0015R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0015R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0015R \u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0015R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002010\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0015R \u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0015R \u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0015R \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010\u0015R \u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0015R \u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0015R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020A0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0015R \u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0015R \u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0015R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u0002040\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0015R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020K0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bL\u0010\u0015R \u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R \u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u0010\u0015R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u0010\u0015R \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0015R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020Q0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0015R \u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0015R \u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0015R \u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020]0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b^\u0010\u0015R \u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b`\u0010\u0015R \u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020b0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010\u0015R\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bf\u0010\u0015R\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020h0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bi\u0010\u0015R\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020k0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bl\u0010\u0015R\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020k0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bn\u0010\u0015R \u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020p0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bq\u0010\u0015R\u001a\u0010t\u001a\b\u0012\u0004\u0012\u0002040\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bs\u0010\u0015R \u0010w\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020u0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bv\u0010\u0015R \u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020x0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\by\u0010\u0015R \u0010}\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020{0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b|\u0010\u0015R\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020~0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010\u0015R\"\u0010\u0082\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020~0!0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u0015R\u001c\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020A0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u0015¨\u0006\u0088\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivSelectTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivSelect;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivSelectTemplate;ZLorg/json/JSONObject;)V", "rawData", "f0", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivSelect;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivAccessibilityTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "accessibility", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "c", "alignmentVertical", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "alpha", "", "Lcom/yandex/div2/DivBackgroundTemplate;", "e", C23480G2.f163257g, "Lcom/yandex/div2/DivBorderTemplate;", "f", "border", "", "g", "columnSpan", "Lcom/yandex/div2/DivDisappearActionTemplate;", "h", "disappearActions", "Lcom/yandex/div2/DivExtensionTemplate;", "i", "extensions", "Lcom/yandex/div2/DivFocusTemplate;", "j", "focus", "", CampaignEx.JSON_KEY_AD_K, TtmlNode.ATTR_TTS_FONT_FAMILY, "l", TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/yandex/div2/DivSizeUnit;", "m", "fontSizeUnit", "Lcom/yandex/div2/DivFontWeight;", C13832nb.f102296q, TtmlNode.ATTR_TTS_FONT_WEIGHT, "o", "fontWeightValue", "Lcom/yandex/div2/DivSizeTemplate;", TtmlNode.TAG_P, "height", "", CampaignEx.JSON_KEY_AD_Q, "hintColor", "r", "hintText", "s", "id", "Lcom/yandex/div2/DivLayoutProviderTemplate;", "t", "layoutProvider", "letterSpacing", "v", "lineHeight", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", "w", "margins", "Lcom/yandex/div2/DivSelectTemplate$OptionTemplate;", "x", "options", "y", "paddings", "z", "reuseId", "A", "rowSpan", "Lcom/yandex/div2/DivActionTemplate;", "B", "selectedActions", "C", "textColor", "Lcom/yandex/div2/DivTooltipTemplate;", "D", "tooltips", "Lcom/yandex/div2/DivTransformTemplate;", "E", "transform", "Lcom/yandex/div2/DivChangeTransitionTemplate;", "F", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransitionTemplate;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "transitionIn", "H", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "I", "transitionTriggers", "J", "valueVariable", "Lcom/yandex/div2/DivTriggerTemplate;", "K", "variableTriggers", "Lcom/yandex/div2/DivVariableTemplate;", "L", "variables", "Lcom/yandex/div2/DivVisibility;", "M", "visibility", "Lcom/yandex/div2/DivVisibilityActionTemplate;", "N", "visibilityAction", "O", "visibilityActions", "P", "width", "Q", "Companion", "OptionTemplate", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivSelectTemplate implements JSONSerializable, JsonTemplate<DivSelect> {

    /* JADX INFO: renamed from: A0 */
    private static final Function3 f141446A0;

    /* JADX INFO: renamed from: B0 */
    private static final Function3 f141447B0;

    /* JADX INFO: renamed from: C0 */
    private static final Function3 f141448C0;

    /* JADX INFO: renamed from: D0 */
    private static final Function3 f141449D0;

    /* JADX INFO: renamed from: E0 */
    private static final Function3 f141450E0;

    /* JADX INFO: renamed from: F0 */
    private static final Function3 f141451F0;

    /* JADX INFO: renamed from: G0 */
    private static final Function3 f141452G0;

    /* JADX INFO: renamed from: H0 */
    private static final Function3 f141453H0;

    /* JADX INFO: renamed from: I0 */
    private static final Function3 f141454I0;

    /* JADX INFO: renamed from: J0 */
    private static final Function3 f141455J0;

    /* JADX INFO: renamed from: K0 */
    private static final Function3 f141456K0;

    /* JADX INFO: renamed from: L0 */
    private static final Function3 f141457L0;

    /* JADX INFO: renamed from: M0 */
    private static final Function3 f141458M0;

    /* JADX INFO: renamed from: N0 */
    private static final Function3 f141459N0;

    /* JADX INFO: renamed from: O0 */
    private static final Function3 f141460O0;

    /* JADX INFO: renamed from: P0 */
    private static final Function3 f141461P0;

    /* JADX INFO: renamed from: Q0 */
    private static final Function3 f141463Q0;

    /* JADX INFO: renamed from: R */
    private static final Expression f141464R;

    /* JADX INFO: renamed from: R0 */
    private static final Function3 f141465R0;

    /* JADX INFO: renamed from: S */
    private static final Expression f141466S;

    /* JADX INFO: renamed from: S0 */
    private static final Function3 f141467S0;

    /* JADX INFO: renamed from: T */
    private static final Expression f141468T;

    /* JADX INFO: renamed from: T0 */
    private static final Function3 f141469T0;

    /* JADX INFO: renamed from: U */
    private static final Expression f141470U;

    /* JADX INFO: renamed from: U0 */
    private static final Function3 f141471U0;

    /* JADX INFO: renamed from: V */
    private static final DivSize.WrapContent f141472V;

    /* JADX INFO: renamed from: V0 */
    private static final Function3 f141473V0;

    /* JADX INFO: renamed from: W */
    private static final Expression f141474W;

    /* JADX INFO: renamed from: W0 */
    private static final Function3 f141475W0;

    /* JADX INFO: renamed from: X */
    private static final Expression f141476X;

    /* JADX INFO: renamed from: X0 */
    private static final Function3 f141477X0;

    /* JADX INFO: renamed from: Y */
    private static final Expression f141478Y;

    /* JADX INFO: renamed from: Y0 */
    private static final Function3 f141479Y0;

    /* JADX INFO: renamed from: Z */
    private static final Expression f141480Z;

    /* JADX INFO: renamed from: Z0 */
    private static final Function3 f141481Z0;

    /* JADX INFO: renamed from: a0 */
    private static final DivSize.MatchParent f141482a0;

    /* JADX INFO: renamed from: a1 */
    private static final Function3 f141483a1;

    /* JADX INFO: renamed from: b0 */
    private static final TypeHelper f141484b0;

    /* JADX INFO: renamed from: b1 */
    private static final Function3 f141485b1;

    /* JADX INFO: renamed from: c0 */
    private static final TypeHelper f141486c0;

    /* JADX INFO: renamed from: c1 */
    private static final Function3 f141487c1;

    /* JADX INFO: renamed from: d0 */
    private static final TypeHelper f141488d0;

    /* JADX INFO: renamed from: d1 */
    private static final Function3 f141489d1;

    /* JADX INFO: renamed from: e0 */
    private static final TypeHelper f141490e0;

    /* JADX INFO: renamed from: e1 */
    private static final Function3 f141491e1;

    /* JADX INFO: renamed from: f0 */
    private static final TypeHelper f141492f0;

    /* JADX INFO: renamed from: f1 */
    private static final Function3 f141493f1;

    /* JADX INFO: renamed from: g0 */
    private static final ValueValidator f141494g0;

    /* JADX INFO: renamed from: g1 */
    private static final Function3 f141495g1;

    /* JADX INFO: renamed from: h0 */
    private static final ValueValidator f141496h0;

    /* JADX INFO: renamed from: h1 */
    private static final Function3 f141497h1;

    /* JADX INFO: renamed from: i0 */
    private static final ValueValidator f141498i0;

    /* JADX INFO: renamed from: i1 */
    private static final Function3 f141499i1;

    /* JADX INFO: renamed from: j0 */
    private static final ValueValidator f141500j0;

    /* JADX INFO: renamed from: j1 */
    private static final Function3 f141501j1;

    /* JADX INFO: renamed from: k0 */
    private static final ValueValidator f141502k0;

    /* JADX INFO: renamed from: k1 */
    private static final Function3 f141503k1;

    /* JADX INFO: renamed from: l0 */
    private static final ValueValidator f141504l0;

    /* JADX INFO: renamed from: l1 */
    private static final Function3 f141505l1;

    /* JADX INFO: renamed from: m0 */
    private static final ValueValidator f141506m0;

    /* JADX INFO: renamed from: m1 */
    private static final Function3 f141507m1;

    /* JADX INFO: renamed from: n0 */
    private static final ValueValidator f141508n0;

    /* JADX INFO: renamed from: n1 */
    private static final Function2 f141509n1;

    /* JADX INFO: renamed from: o0 */
    private static final ValueValidator f141510o0;

    /* JADX INFO: renamed from: p0 */
    private static final ValueValidator f141511p0;

    /* JADX INFO: renamed from: q0 */
    private static final ListValidator f141512q0;

    /* JADX INFO: renamed from: r0 */
    private static final ListValidator f141513r0;

    /* JADX INFO: renamed from: s0 */
    private static final ValueValidator f141514s0;

    /* JADX INFO: renamed from: t0 */
    private static final ValueValidator f141515t0;

    /* JADX INFO: renamed from: u0 */
    private static final ListValidator f141516u0;

    /* JADX INFO: renamed from: v0 */
    private static final ListValidator f141517v0;

    /* JADX INFO: renamed from: w0 */
    private static final Function3 f141518w0;

    /* JADX INFO: renamed from: x0 */
    private static final Function3 f141519x0;

    /* JADX INFO: renamed from: y0 */
    private static final Function3 f141520y0;

    /* JADX INFO: renamed from: z0 */
    private static final Function3 f141521z0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Field rowSpan;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Field selectedActions;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Field textColor;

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
    public final Field valueVariable;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Field variableTriggers;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Field variables;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final Field visibility;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Field visibilityAction;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Field visibilityActions;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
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
    public final Field fontFamily;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Field fontSize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Field fontSizeUnit;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Field fontWeight;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Field fontWeightValue;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Field height;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Field hintColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Field hintText;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Field id;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Field layoutProvider;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Field letterSpacing;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Field lineHeight;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Field margins;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Field options;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Field paddings;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Field reuseId;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u0000 \u000e2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001aB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/div2/DivSelectTemplate$OptionTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivSelect$Option;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivSelectTemplate$OptionTemplate;ZLorg/json/JSONObject;)V", "rawData", "c", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivSelect$Option;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", "text", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "value", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class OptionTemplate implements JSONSerializable, JsonTemplate<DivSelect.Option> {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: d */
        private static final Function3 f141614d = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivSelectTemplate$OptionTemplate$Companion$TEXT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };

        /* JADX INFO: renamed from: e */
        private static final Function3 f141615e = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivSelectTemplate$OptionTemplate$Companion$VALUE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123383u = JsonParser.m123383u(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
                Intrinsics.m151743i(expressionM123383u, "readExpression(json, key… env, TYPE_HELPER_STRING)");
                return expressionM123383u;
            }
        };

        /* JADX INFO: renamed from: f */
        private static final Function2 f141616f = new Function2<ParsingEnvironment, JSONObject, OptionTemplate>() { // from class: com.yandex.div2.DivSelectTemplate$OptionTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSelectTemplate.OptionTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivSelectTemplate.OptionTemplate(env, null, false, it, 6, null);
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field text;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Field value;

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div2/DivSelectTemplate$OptionTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivSelectTemplate$OptionTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function2 m127896a() {
                return OptionTemplate.f141616f;
            }
        }

        public OptionTemplate(ParsingEnvironment env, OptionTemplate optionTemplate, boolean z2, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Field field = optionTemplate != null ? optionTemplate.text : null;
            TypeHelper typeHelper = TypeHelpersKt.f135653c;
            Field fieldM123437u = JsonTemplateParser.m123437u(json, "text", z2, field, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
            this.text = fieldM123437u;
            Field fieldM123426j = JsonTemplateParser.m123426j(json, "value", z2, optionTemplate != null ? optionTemplate.value : null, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123426j, "readFieldWithExpression(… env, TYPE_HELPER_STRING)");
            this.value = fieldM123426j;
        }

        public /* synthetic */ OptionTemplate(ParsingEnvironment parsingEnvironment, OptionTemplate optionTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(parsingEnvironment, (i3 & 2) != 0 ? null : optionTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
        }

        @Override // com.yandex.div.json.JsonTemplate
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public DivSelect.Option mo124140a(ParsingEnvironment env, JSONObject rawData) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(rawData, "rawData");
            return new DivSelect.Option((Expression) FieldKt.m123515e(this.text, env, "text", rawData, f141614d), (Expression) FieldKt.m123512b(this.value, env, "value", rawData, f141615e));
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonTemplateParserKt.m123447e(jSONObject, "text", this.text);
            JsonTemplateParserKt.m123447e(jSONObject, "value", this.value);
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        f141464R = companion.m124188a(Double.valueOf(1.0d));
        f141466S = companion.m124188a(12L);
        f141468T = companion.m124188a(DivSizeUnit.SP);
        f141470U = companion.m124188a(DivFontWeight.REGULAR);
        f141472V = new DivSize.WrapContent(new DivWrapContentSize(null, null, null, 7, null));
        f141474W = companion.m124188a(1929379840);
        f141476X = companion.m124188a(Double.valueOf(0.0d));
        f141478Y = companion.m124188a(-16777216);
        f141480Z = companion.m124188a(DivVisibility.VISIBLE);
        f141482a0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f141484b0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f141486c0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f141488d0 = companion2.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TYPE_HELPER_FONT_SIZE_UNIT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivSizeUnit);
            }
        });
        f141490e0 = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TYPE_HELPER_FONT_WEIGHT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivFontWeight);
            }
        });
        f141492f0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f141494g0 = new ValueValidator() { // from class: com.yandex.div2.lb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelectTemplate.m127836r(((Double) obj).doubleValue());
            }
        };
        f141496h0 = new ValueValidator() { // from class: com.yandex.div2.yb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelectTemplate.m127837s(((Double) obj).doubleValue());
            }
        };
        f141498i0 = new ValueValidator() { // from class: com.yandex.div2.zb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelectTemplate.m127838t(((Long) obj).longValue());
            }
        };
        f141500j0 = new ValueValidator() { // from class: com.yandex.div2.ac
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelectTemplate.m127839v(((Long) obj).longValue());
            }
        };
        f141502k0 = new ValueValidator() { // from class: com.yandex.div2.mb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelectTemplate.m127840w(((Long) obj).longValue());
            }
        };
        f141504l0 = new ValueValidator() { // from class: com.yandex.div2.nb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelectTemplate.m127841x(((Long) obj).longValue());
            }
        };
        f141506m0 = new ValueValidator() { // from class: com.yandex.div2.ob
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelectTemplate.m127842y(((Long) obj).longValue());
            }
        };
        f141508n0 = new ValueValidator() { // from class: com.yandex.div2.pb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelectTemplate.m127843z(((Long) obj).longValue());
            }
        };
        f141510o0 = new ValueValidator() { // from class: com.yandex.div2.qb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelectTemplate.m127789A(((Long) obj).longValue());
            }
        };
        f141511p0 = new ValueValidator() { // from class: com.yandex.div2.rb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelectTemplate.m127790B(((Long) obj).longValue());
            }
        };
        f141512q0 = new ListValidator() { // from class: com.yandex.div2.sb
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivSelectTemplate.m127792D(list);
            }
        };
        f141513r0 = new ListValidator() { // from class: com.yandex.div2.tb
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivSelectTemplate.m127791C(list);
            }
        };
        f141514s0 = new ValueValidator() { // from class: com.yandex.div2.ub
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelectTemplate.m127793E(((Long) obj).longValue());
            }
        };
        f141515t0 = new ValueValidator() { // from class: com.yandex.div2.vb
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivSelectTemplate.m127794F(((Long) obj).longValue());
            }
        };
        f141516u0 = new ListValidator() { // from class: com.yandex.div2.wb
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivSelectTemplate.m127796H(list);
            }
        };
        f141517v0 = new ListValidator() { // from class: com.yandex.div2.xb
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivSelectTemplate.m127795G(list);
            }
        };
        f141518w0 = new Function3<String, JSONObject, ParsingEnvironment, DivAccessibility>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$ACCESSIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibility invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAccessibility) JsonParser.m123345C(json, key, DivAccessibility.INSTANCE.m124609b(), env.getLogger(), env);
            }
        };
        f141519x0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivSelectTemplate.f141484b0);
            }
        };
        f141520y0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivSelectTemplate.f141486c0);
            }
        };
        f141521z0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivSelectTemplate.f141496h0, env.getLogger(), env, DivSelectTemplate.f141464R, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivSelectTemplate.f141464R : expressionM123354L;
            }
        };
        f141446A0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivBackground>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$BACKGROUND_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivBackground.INSTANCE.m124916b(), env.getLogger(), env);
            }
        };
        f141447B0 = new Function3<String, JSONObject, ParsingEnvironment, DivBorder>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$BORDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivBorder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivBorder) JsonParser.m123345C(json, key, DivBorder.INSTANCE.m124987b(), env.getLogger(), env);
            }
        };
        f141448C0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$COLUMN_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivSelectTemplate.f141500j0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f141449D0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivDisappearAction>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$DISAPPEAR_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivDisappearAction.INSTANCE.m125563b(), env.getLogger(), env);
            }
        };
        f141450E0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivExtension>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$EXTENSIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivExtension.INSTANCE.m125703b(), env.getLogger(), env);
            }
        };
        f141451F0 = new Function3<String, JSONObject, ParsingEnvironment, DivFocus>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$FOCUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFocus invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivFocus) JsonParser.m123345C(json, key, DivFocus.INSTANCE.m125877b(), env.getLogger(), env);
            }
        };
        f141452G0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$FONT_FAMILY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f141453H0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$FONT_SIZE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivSelectTemplate.f141504l0, env.getLogger(), env, DivSelectTemplate.f141466S, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivSelectTemplate.f141466S : expressionM123354L;
            }
        };
        f141454I0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivSizeUnit>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$FONT_SIZE_UNIT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivSizeUnit.INSTANCE.m128119a(), env.getLogger(), env, DivSelectTemplate.f141468T, DivSelectTemplate.f141488d0);
                return expressionM123356N == null ? DivSelectTemplate.f141468T : expressionM123356N;
            }
        };
        f141455J0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivFontWeight>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$FONT_WEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivFontWeight.INSTANCE.m125904a(), env.getLogger(), env, DivSelectTemplate.f141470U, DivSelectTemplate.f141490e0);
                return expressionM123356N == null ? DivSelectTemplate.f141470U : expressionM123356N;
            }
        };
        f141456K0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$FONT_WEIGHT_VALUE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivSelectTemplate.f141508n0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f141457L0 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivSelectTemplate.f141472V : divSize;
            }
        };
        f141458M0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$HINT_COLOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, DivSelectTemplate.f141474W, TypeHelpersKt.f135656f);
                return expressionM123356N == null ? DivSelectTemplate.f141474W : expressionM123356N;
            }
        };
        f141459N0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$HINT_TEXT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f141460O0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f141461P0 = new Function3<String, JSONObject, ParsingEnvironment, DivLayoutProvider>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$LAYOUT_PROVIDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivLayoutProvider invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivLayoutProvider) JsonParser.m123345C(json, key, DivLayoutProvider.INSTANCE.m127068b(), env.getLogger(), env);
            }
        };
        f141463Q0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$LETTER_SPACING_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123465c(), env.getLogger(), env, DivSelectTemplate.f141476X, TypeHelpersKt.f135654d);
                return expressionM123356N == null ? DivSelectTemplate.f141476X : expressionM123356N;
            }
        };
        f141465R0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$LINE_HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivSelectTemplate.f141511p0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f141467S0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$MARGINS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f141469T0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivSelect.Option>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$OPTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                List listM123344B = JsonParser.m123344B(json, key, DivSelect.Option.INSTANCE.m127781b(), DivSelectTemplate.f141512q0, env.getLogger(), env);
                Intrinsics.m151743i(listM123344B, "readList(json, key, DivS…LIDATOR, env.logger, env)");
                return listM123344B;
            }
        };
        f141471U0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$PADDINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f141473V0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$REUSE_ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f141475W0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$ROW_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivSelectTemplate.f141515t0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f141477X0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$SELECTED_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f141479Y0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TEXT_COLOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, DivSelectTemplate.f141478Y, TypeHelpersKt.f135656f);
                return expressionM123356N == null ? DivSelectTemplate.f141478Y : expressionM123356N;
            }
        };
        f141481Z0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTooltip>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TOOLTIPS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTooltip.INSTANCE.m129346b(), env.getLogger(), env);
            }
        };
        f141483a1 = new Function3<String, JSONObject, ParsingEnvironment, DivTransform>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TRANSFORM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTransform invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTransform) JsonParser.m123345C(json, key, DivTransform.INSTANCE.m129380b(), env.getLogger(), env);
            }
        };
        f141485b1 = new Function3<String, JSONObject, ParsingEnvironment, DivChangeTransition>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TRANSITION_CHANGE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivChangeTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivChangeTransition) JsonParser.m123345C(json, key, DivChangeTransition.INSTANCE.m125061b(), env.getLogger(), env);
            }
        };
        f141487c1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TRANSITION_IN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f141489d1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TRANSITION_OUT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f141491e1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTransitionTrigger>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TRANSITION_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123359Q(json, key, DivTransitionTrigger.INSTANCE.m129400a(), DivSelectTemplate.f141516u0, env.getLogger(), env);
            }
        };
        f141493f1 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$TYPE_READER$1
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
        f141495g1 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$VALUE_VARIABLE_READER$1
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
        f141497h1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTrigger>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$VARIABLE_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTrigger.INSTANCE.m129410b(), env.getLogger(), env);
            }
        };
        f141499i1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVariable>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$VARIABLES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVariable.INSTANCE.m129469b(), env.getLogger(), env);
            }
        };
        f141501j1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivVisibility>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$VISIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivVisibility.INSTANCE.m129679a(), env.getLogger(), env, DivSelectTemplate.f141480Z, DivSelectTemplate.f141492f0);
                return expressionM123356N == null ? DivSelectTemplate.f141480Z : expressionM123356N;
            }
        };
        f141503k1 = new Function3<String, JSONObject, ParsingEnvironment, DivVisibilityAction>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$VISIBILITY_ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVisibilityAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivVisibilityAction) JsonParser.m123345C(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f141505l1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVisibilityAction>>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$VISIBILITY_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f141507m1 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$WIDTH_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivSelectTemplate.f141482a0 : divSize;
            }
        };
        f141509n1 = new Function2<ParsingEnvironment, JSONObject, DivSelectTemplate>() { // from class: com.yandex.div2.DivSelectTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSelectTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivSelectTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivSelectTemplate(ParsingEnvironment env, DivSelectTemplate divSelectTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "accessibility", z2, divSelectTemplate != null ? divSelectTemplate.accessibility : null, DivAccessibilityTemplate.INSTANCE.m124632a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.accessibility = fieldM123435s;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "alignment_horizontal", z2, divSelectTemplate != null ? divSelectTemplate.alignmentHorizontal : null, DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, f141484b0);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…PER_ALIGNMENT_HORIZONTAL)");
        this.alignmentHorizontal = fieldM123439w;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "alignment_vertical", z2, divSelectTemplate != null ? divSelectTemplate.alignmentVertical : null, DivAlignmentVertical.INSTANCE.m124794a(), logger, env, f141486c0);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…ELPER_ALIGNMENT_VERTICAL)");
        this.alignmentVertical = fieldM123439w2;
        Field field = divSelectTemplate != null ? divSelectTemplate.alpha : null;
        Function1 function1M123465c = ParsingConvertersKt.m123465c();
        ValueValidator valueValidator = f141494g0;
        TypeHelper typeHelper = TypeHelpersKt.f135654d;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "alpha", z2, field, function1M123465c, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.alpha = fieldM123438v;
        Field fieldM123414A = JsonTemplateParser.m123414A(json, C23480G2.f163257g, z2, divSelectTemplate != null ? divSelectTemplate.background : null, DivBackgroundTemplate.INSTANCE.m124928a(), logger, env);
        Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.background = fieldM123414A;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "border", z2, divSelectTemplate != null ? divSelectTemplate.border : null, DivBorderTemplate.INSTANCE.m124997a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.border = fieldM123435s2;
        Field field2 = divSelectTemplate != null ? divSelectTemplate.columnSpan : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator2 = f141498i0;
        TypeHelper typeHelper2 = TypeHelpersKt.f135652b;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "column_span", z2, field2, function1M123466d, valueValidator2, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.columnSpan = fieldM123438v2;
        Field fieldM123414A2 = JsonTemplateParser.m123414A(json, "disappear_actions", z2, divSelectTemplate != null ? divSelectTemplate.disappearActions : null, DivDisappearActionTemplate.INSTANCE.m125586a(), logger, env);
        Intrinsics.m151743i(fieldM123414A2, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.disappearActions = fieldM123414A2;
        Field fieldM123414A3 = JsonTemplateParser.m123414A(json, "extensions", z2, divSelectTemplate != null ? divSelectTemplate.extensions : null, DivExtensionTemplate.INSTANCE.m125707a(), logger, env);
        Intrinsics.m151743i(fieldM123414A3, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.extensions = fieldM123414A3;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "focus", z2, divSelectTemplate != null ? divSelectTemplate.focus : null, DivFocusTemplate.INSTANCE.m125885a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.focus = fieldM123435s3;
        Field field3 = divSelectTemplate != null ? divSelectTemplate.fontFamily : null;
        TypeHelper typeHelper3 = TypeHelpersKt.f135653c;
        Field fieldM123437u = JsonTemplateParser.m123437u(json, "font_family", z2, field3, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.fontFamily = fieldM123437u;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "font_size", z2, divSelectTemplate != null ? divSelectTemplate.fontSize : null, ParsingConvertersKt.m123466d(), f141502k0, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.fontSize = fieldM123438v3;
        Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "font_size_unit", z2, divSelectTemplate != null ? divSelectTemplate.fontSizeUnit : null, DivSizeUnit.INSTANCE.m128119a(), logger, env, f141488d0);
        Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…PE_HELPER_FONT_SIZE_UNIT)");
        this.fontSizeUnit = fieldM123439w3;
        Field fieldM123439w4 = JsonTemplateParser.m123439w(json, "font_weight", z2, divSelectTemplate != null ? divSelectTemplate.fontWeight : null, DivFontWeight.INSTANCE.m125904a(), logger, env, f141490e0);
        Intrinsics.m151743i(fieldM123439w4, "readOptionalFieldWithExp… TYPE_HELPER_FONT_WEIGHT)");
        this.fontWeight = fieldM123439w4;
        Field fieldM123438v4 = JsonTemplateParser.m123438v(json, "font_weight_value", z2, divSelectTemplate != null ? divSelectTemplate.fontWeightValue : null, ParsingConvertersKt.m123466d(), f141506m0, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.fontWeightValue = fieldM123438v4;
        Field field4 = divSelectTemplate != null ? divSelectTemplate.height : null;
        DivSizeTemplate.Companion companion = DivSizeTemplate.INSTANCE;
        Field fieldM123435s4 = JsonTemplateParser.m123435s(json, "height", z2, field4, companion.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s4, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.height = fieldM123435s4;
        Field field5 = divSelectTemplate != null ? divSelectTemplate.hintColor : null;
        Function1 function1M123467e = ParsingConvertersKt.m123467e();
        TypeHelper typeHelper4 = TypeHelpersKt.f135656f;
        Field fieldM123439w5 = JsonTemplateParser.m123439w(json, "hint_color", z2, field5, function1M123467e, logger, env, typeHelper4);
        Intrinsics.m151743i(fieldM123439w5, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
        this.hintColor = fieldM123439w5;
        Field fieldM123437u2 = JsonTemplateParser.m123437u(json, "hint_text", z2, divSelectTemplate != null ? divSelectTemplate.hintText : null, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123437u2, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.hintText = fieldM123437u2;
        Field fieldM123431o = JsonTemplateParser.m123431o(json, "id", z2, divSelectTemplate != null ? divSelectTemplate.id : null, logger, env);
        Intrinsics.m151743i(fieldM123431o, "readOptionalField(json, … parent?.id, logger, env)");
        this.id = fieldM123431o;
        Field fieldM123435s5 = JsonTemplateParser.m123435s(json, "layout_provider", z2, divSelectTemplate != null ? divSelectTemplate.layoutProvider : null, DivLayoutProviderTemplate.INSTANCE.m127072a(), logger, env);
        Intrinsics.m151743i(fieldM123435s5, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.layoutProvider = fieldM123435s5;
        Field fieldM123439w6 = JsonTemplateParser.m123439w(json, "letter_spacing", z2, divSelectTemplate != null ? divSelectTemplate.letterSpacing : null, ParsingConvertersKt.m123465c(), logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123439w6, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.letterSpacing = fieldM123439w6;
        Field fieldM123438v5 = JsonTemplateParser.m123438v(json, "line_height", z2, divSelectTemplate != null ? divSelectTemplate.lineHeight : null, ParsingConvertersKt.m123466d(), f141510o0, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v5, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.lineHeight = fieldM123438v5;
        Field field6 = divSelectTemplate != null ? divSelectTemplate.margins : null;
        DivEdgeInsetsTemplate.Companion companion2 = DivEdgeInsetsTemplate.INSTANCE;
        Field fieldM123435s6 = JsonTemplateParser.m123435s(json, "margins", z2, field6, companion2.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s6, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.margins = fieldM123435s6;
        Field fieldM123430n = JsonTemplateParser.m123430n(json, "options", z2, divSelectTemplate != null ? divSelectTemplate.options : null, OptionTemplate.INSTANCE.m127896a(), f141513r0, logger, env);
        Intrinsics.m151743i(fieldM123430n, "readListField(json, \"opt…E_VALIDATOR, logger, env)");
        this.options = fieldM123430n;
        Field fieldM123435s7 = JsonTemplateParser.m123435s(json, "paddings", z2, divSelectTemplate != null ? divSelectTemplate.paddings : null, companion2.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s7, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.paddings = fieldM123435s7;
        Field fieldM123437u3 = JsonTemplateParser.m123437u(json, "reuse_id", z2, divSelectTemplate != null ? divSelectTemplate.reuseId : null, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123437u3, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.reuseId = fieldM123437u3;
        Field fieldM123438v6 = JsonTemplateParser.m123438v(json, "row_span", z2, divSelectTemplate != null ? divSelectTemplate.rowSpan : null, ParsingConvertersKt.m123466d(), f141514s0, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v6, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.rowSpan = fieldM123438v6;
        Field fieldM123414A4 = JsonTemplateParser.m123414A(json, "selected_actions", z2, divSelectTemplate != null ? divSelectTemplate.selectedActions : null, DivActionTemplate.INSTANCE.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A4, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.selectedActions = fieldM123414A4;
        Field fieldM123439w7 = JsonTemplateParser.m123439w(json, "text_color", z2, divSelectTemplate != null ? divSelectTemplate.textColor : null, ParsingConvertersKt.m123467e(), logger, env, typeHelper4);
        Intrinsics.m151743i(fieldM123439w7, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
        this.textColor = fieldM123439w7;
        Field fieldM123414A5 = JsonTemplateParser.m123414A(json, "tooltips", z2, divSelectTemplate != null ? divSelectTemplate.tooltips : null, DivTooltipTemplate.INSTANCE.m129365a(), logger, env);
        Intrinsics.m151743i(fieldM123414A5, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.tooltips = fieldM123414A5;
        Field fieldM123435s8 = JsonTemplateParser.m123435s(json, "transform", z2, divSelectTemplate != null ? divSelectTemplate.transform : null, DivTransformTemplate.INSTANCE.m129386a(), logger, env);
        Intrinsics.m151743i(fieldM123435s8, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transform = fieldM123435s8;
        Field fieldM123435s9 = JsonTemplateParser.m123435s(json, "transition_change", z2, divSelectTemplate != null ? divSelectTemplate.transitionChange : null, DivChangeTransitionTemplate.INSTANCE.m125070a(), logger, env);
        Intrinsics.m151743i(fieldM123435s9, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionChange = fieldM123435s9;
        Field field7 = divSelectTemplate != null ? divSelectTemplate.transitionIn : null;
        DivAppearanceTransitionTemplate.Companion companion3 = DivAppearanceTransitionTemplate.INSTANCE;
        Field fieldM123435s10 = JsonTemplateParser.m123435s(json, "transition_in", z2, field7, companion3.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s10, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionIn = fieldM123435s10;
        Field fieldM123435s11 = JsonTemplateParser.m123435s(json, "transition_out", z2, divSelectTemplate != null ? divSelectTemplate.transitionOut : null, companion3.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s11, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionOut = fieldM123435s11;
        Field fieldM123441y = JsonTemplateParser.m123441y(json, "transition_triggers", z2, divSelectTemplate != null ? divSelectTemplate.transitionTriggers : null, DivTransitionTrigger.INSTANCE.m129400a(), f141517v0, logger, env);
        Intrinsics.m151743i(fieldM123441y, "readOptionalListField(js…E_VALIDATOR, logger, env)");
        this.transitionTriggers = fieldM123441y;
        Field fieldM123420d = JsonTemplateParser.m123420d(json, "value_variable", z2, divSelectTemplate != null ? divSelectTemplate.valueVariable : null, logger, env);
        Intrinsics.m151743i(fieldM123420d, "readField(json, \"value_v…lueVariable, logger, env)");
        this.valueVariable = fieldM123420d;
        Field fieldM123414A6 = JsonTemplateParser.m123414A(json, "variable_triggers", z2, divSelectTemplate != null ? divSelectTemplate.variableTriggers : null, DivTriggerTemplate.INSTANCE.m129429a(), logger, env);
        Intrinsics.m151743i(fieldM123414A6, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variableTriggers = fieldM123414A6;
        Field fieldM123414A7 = JsonTemplateParser.m123414A(json, "variables", z2, divSelectTemplate != null ? divSelectTemplate.variables : null, DivVariableTemplate.INSTANCE.m129484a(), logger, env);
        Intrinsics.m151743i(fieldM123414A7, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variables = fieldM123414A7;
        Field fieldM123439w8 = JsonTemplateParser.m123439w(json, "visibility", z2, divSelectTemplate != null ? divSelectTemplate.visibility : null, DivVisibility.INSTANCE.m129679a(), logger, env, f141492f0);
        Intrinsics.m151743i(fieldM123439w8, "readOptionalFieldWithExp…, TYPE_HELPER_VISIBILITY)");
        this.visibility = fieldM123439w8;
        Field field8 = divSelectTemplate != null ? divSelectTemplate.visibilityAction : null;
        DivVisibilityActionTemplate.Companion companion4 = DivVisibilityActionTemplate.INSTANCE;
        Field fieldM123435s12 = JsonTemplateParser.m123435s(json, "visibility_action", z2, field8, companion4.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123435s12, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.visibilityAction = fieldM123435s12;
        Field fieldM123414A8 = JsonTemplateParser.m123414A(json, "visibility_actions", z2, divSelectTemplate != null ? divSelectTemplate.visibilityActions : null, companion4.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123414A8, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.visibilityActions = fieldM123414A8;
        Field fieldM123435s13 = JsonTemplateParser.m123435s(json, "width", z2, divSelectTemplate != null ? divSelectTemplate.width : null, companion.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s13, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.width = fieldM123435s13;
    }

    public /* synthetic */ DivSelectTemplate(ParsingEnvironment parsingEnvironment, DivSelectTemplate divSelectTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divSelectTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final boolean m127789A(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final boolean m127790B(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final boolean m127791C(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final boolean m127792D(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final boolean m127793E(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final boolean m127794F(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final boolean m127795G(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final boolean m127796H(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final boolean m127836r(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final boolean m127837s(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final boolean m127838t(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final boolean m127839v(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final boolean m127840w(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final boolean m127841x(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final boolean m127842y(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final boolean m127843z(long j3) {
        return j3 > 0;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public DivSelect mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivAccessibility divAccessibility = (DivAccessibility) FieldKt.m123518h(this.accessibility, env, "accessibility", rawData, f141518w0);
        Expression expression = (Expression) FieldKt.m123515e(this.alignmentHorizontal, env, "alignment_horizontal", rawData, f141519x0);
        Expression expression2 = (Expression) FieldKt.m123515e(this.alignmentVertical, env, "alignment_vertical", rawData, f141520y0);
        Expression expression3 = (Expression) FieldKt.m123515e(this.alpha, env, "alpha", rawData, f141521z0);
        if (expression3 == null) {
            expression3 = f141464R;
        }
        Expression expression4 = expression3;
        List listM123520j = FieldKt.m123520j(this.background, env, C23480G2.f163257g, rawData, null, f141446A0, 8, null);
        DivBorder divBorder = (DivBorder) FieldKt.m123518h(this.border, env, "border", rawData, f141447B0);
        Expression expression5 = (Expression) FieldKt.m123515e(this.columnSpan, env, "column_span", rawData, f141448C0);
        List listM123520j2 = FieldKt.m123520j(this.disappearActions, env, "disappear_actions", rawData, null, f141449D0, 8, null);
        List listM123520j3 = FieldKt.m123520j(this.extensions, env, "extensions", rawData, null, f141450E0, 8, null);
        DivFocus divFocus = (DivFocus) FieldKt.m123518h(this.focus, env, "focus", rawData, f141451F0);
        Expression expression6 = (Expression) FieldKt.m123515e(this.fontFamily, env, "font_family", rawData, f141452G0);
        Expression expression7 = (Expression) FieldKt.m123515e(this.fontSize, env, "font_size", rawData, f141453H0);
        if (expression7 == null) {
            expression7 = f141466S;
        }
        Expression expression8 = expression7;
        Expression expression9 = (Expression) FieldKt.m123515e(this.fontSizeUnit, env, "font_size_unit", rawData, f141454I0);
        if (expression9 == null) {
            expression9 = f141468T;
        }
        Expression expression10 = expression9;
        Expression expression11 = (Expression) FieldKt.m123515e(this.fontWeight, env, "font_weight", rawData, f141455J0);
        if (expression11 == null) {
            expression11 = f141470U;
        }
        Expression expression12 = expression11;
        Expression expression13 = (Expression) FieldKt.m123515e(this.fontWeightValue, env, "font_weight_value", rawData, f141456K0);
        DivSize divSize = (DivSize) FieldKt.m123518h(this.height, env, "height", rawData, f141457L0);
        if (divSize == null) {
            divSize = f141472V;
        }
        DivSize divSize2 = divSize;
        Expression expression14 = (Expression) FieldKt.m123515e(this.hintColor, env, "hint_color", rawData, f141458M0);
        if (expression14 == null) {
            expression14 = f141474W;
        }
        Expression expression15 = expression14;
        Expression expression16 = (Expression) FieldKt.m123515e(this.hintText, env, "hint_text", rawData, f141459N0);
        String str = (String) FieldKt.m123515e(this.id, env, "id", rawData, f141460O0);
        DivLayoutProvider divLayoutProvider = (DivLayoutProvider) FieldKt.m123518h(this.layoutProvider, env, "layout_provider", rawData, f141461P0);
        Expression expression17 = (Expression) FieldKt.m123515e(this.letterSpacing, env, "letter_spacing", rawData, f141463Q0);
        if (expression17 == null) {
            expression17 = f141476X;
        }
        Expression expression18 = expression17;
        Expression expression19 = (Expression) FieldKt.m123515e(this.lineHeight, env, "line_height", rawData, f141465R0);
        DivEdgeInsets divEdgeInsets = (DivEdgeInsets) FieldKt.m123518h(this.margins, env, "margins", rawData, f141467S0);
        List listM123522l = FieldKt.m123522l(this.options, env, "options", rawData, f141512q0, f141469T0);
        DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) FieldKt.m123518h(this.paddings, env, "paddings", rawData, f141471U0);
        Expression expression20 = (Expression) FieldKt.m123515e(this.reuseId, env, "reuse_id", rawData, f141473V0);
        Expression expression21 = (Expression) FieldKt.m123515e(this.rowSpan, env, "row_span", rawData, f141475W0);
        List listM123520j4 = FieldKt.m123520j(this.selectedActions, env, "selected_actions", rawData, null, f141477X0, 8, null);
        Expression expression22 = (Expression) FieldKt.m123515e(this.textColor, env, "text_color", rawData, f141479Y0);
        if (expression22 == null) {
            expression22 = f141478Y;
        }
        Expression expression23 = expression22;
        List listM123520j5 = FieldKt.m123520j(this.tooltips, env, "tooltips", rawData, null, f141481Z0, 8, null);
        DivTransform divTransform = (DivTransform) FieldKt.m123518h(this.transform, env, "transform", rawData, f141483a1);
        DivChangeTransition divChangeTransition = (DivChangeTransition) FieldKt.m123518h(this.transitionChange, env, "transition_change", rawData, f141485b1);
        DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) FieldKt.m123518h(this.transitionIn, env, "transition_in", rawData, f141487c1);
        DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) FieldKt.m123518h(this.transitionOut, env, "transition_out", rawData, f141489d1);
        List listM123517g = FieldKt.m123517g(this.transitionTriggers, env, "transition_triggers", rawData, f141516u0, f141491e1);
        String str2 = (String) FieldKt.m123512b(this.valueVariable, env, "value_variable", rawData, f141495g1);
        List listM123520j6 = FieldKt.m123520j(this.variableTriggers, env, "variable_triggers", rawData, null, f141497h1, 8, null);
        List listM123520j7 = FieldKt.m123520j(this.variables, env, "variables", rawData, null, f141499i1, 8, null);
        Expression expression24 = (Expression) FieldKt.m123515e(this.visibility, env, "visibility", rawData, f141501j1);
        if (expression24 == null) {
            expression24 = f141480Z;
        }
        Expression expression25 = expression24;
        DivVisibilityAction divVisibilityAction = (DivVisibilityAction) FieldKt.m123518h(this.visibilityAction, env, "visibility_action", rawData, f141503k1);
        List listM123520j8 = FieldKt.m123520j(this.visibilityActions, env, "visibility_actions", rawData, null, f141505l1, 8, null);
        DivSize divSize3 = (DivSize) FieldKt.m123518h(this.width, env, "width", rawData, f141507m1);
        if (divSize3 == null) {
            divSize3 = f141482a0;
        }
        return new DivSelect(divAccessibility, expression, expression2, expression4, listM123520j, divBorder, expression5, listM123520j2, listM123520j3, divFocus, expression6, expression8, expression10, expression12, expression13, divSize2, expression15, expression16, str, divLayoutProvider, expression18, expression19, divEdgeInsets, listM123522l, divEdgeInsets2, expression20, expression21, listM123520j4, expression23, listM123520j5, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123517g, str2, listM123520j6, listM123520j7, expression25, divVisibilityAction, listM123520j8, divSize3);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "accessibility", this.accessibility);
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_horizontal", this.alignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivSelectTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_vertical", this.alignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivSelectTemplate$writeToJSON$2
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
        JsonTemplateParserKt.m123447e(jSONObject, "font_family", this.fontFamily);
        JsonTemplateParserKt.m123447e(jSONObject, "font_size", this.fontSize);
        JsonTemplateParserKt.m123448f(jSONObject, "font_size_unit", this.fontSizeUnit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivSelectTemplate$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivSizeUnit v2) {
                Intrinsics.m151744j(v2, "v");
                return DivSizeUnit.INSTANCE.m128120b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "font_weight", this.fontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivSelectTemplate$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivFontWeight v2) {
                Intrinsics.m151744j(v2, "v");
                return DivFontWeight.INSTANCE.m125905b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "font_weight_value", this.fontWeightValue);
        JsonTemplateParserKt.m123451i(jSONObject, "height", this.height);
        JsonTemplateParserKt.m123448f(jSONObject, "hint_color", this.hintColor, ParsingConvertersKt.m123464b());
        JsonTemplateParserKt.m123447e(jSONObject, "hint_text", this.hintText);
        JsonTemplateParserKt.m123446d(jSONObject, "id", this.id, null, 4, null);
        JsonTemplateParserKt.m123451i(jSONObject, "layout_provider", this.layoutProvider);
        JsonTemplateParserKt.m123447e(jSONObject, "letter_spacing", this.letterSpacing);
        JsonTemplateParserKt.m123447e(jSONObject, "line_height", this.lineHeight);
        JsonTemplateParserKt.m123451i(jSONObject, "margins", this.margins);
        JsonTemplateParserKt.m123449g(jSONObject, "options", this.options);
        JsonTemplateParserKt.m123451i(jSONObject, "paddings", this.paddings);
        JsonTemplateParserKt.m123447e(jSONObject, "reuse_id", this.reuseId);
        JsonTemplateParserKt.m123447e(jSONObject, "row_span", this.rowSpan);
        JsonTemplateParserKt.m123449g(jSONObject, "selected_actions", this.selectedActions);
        JsonTemplateParserKt.m123448f(jSONObject, "text_color", this.textColor, ParsingConvertersKt.m123464b());
        JsonTemplateParserKt.m123449g(jSONObject, "tooltips", this.tooltips);
        JsonTemplateParserKt.m123451i(jSONObject, "transform", this.transform);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_change", this.transitionChange);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_in", this.transitionIn);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_out", this.transitionOut);
        JsonTemplateParserKt.m123450h(jSONObject, "transition_triggers", this.transitionTriggers, new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivSelectTemplate$writeToJSON$5
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "select", null, 4, null);
        JsonTemplateParserKt.m123446d(jSONObject, "value_variable", this.valueVariable, null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "variable_triggers", this.variableTriggers);
        JsonTemplateParserKt.m123449g(jSONObject, "variables", this.variables);
        JsonTemplateParserKt.m123448f(jSONObject, "visibility", this.visibility, new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivSelectTemplate$writeToJSON$6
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
