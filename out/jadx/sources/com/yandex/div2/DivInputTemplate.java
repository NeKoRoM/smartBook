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
@Metadata(m150670d1 = {"\u0000ª\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 \u009c\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0004\u009d\u0001\u009e\u0001B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0015R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0015R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0015R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0015R \u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0015R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002010\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0015R \u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0015R \u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0015R \u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010\u0015R \u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0015R \u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0015R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020A0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0015R \u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0015R \u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0015R \u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0015R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u0002040\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0015R \u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R \u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u0010\u0015R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u0010\u0015R \u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bT\u0010\u0015R \u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bV\u0010\u0015R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020X0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0015R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020[0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\\\u0010\u0015R \u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b^\u0010\u0015R \u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b`\u0010\u0015R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020b0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010\u0015R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020X0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\be\u0010\u0015R \u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bg\u0010\u0015R \u0010j\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bi\u0010\u0015R \u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bk\u0010\u0015R \u0010o\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020m0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bn\u0010\u0015R \u0010q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bp\u0010\u0015R \u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\br\u0010\u0015R \u0010u\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bt\u0010\u0015R\u001a\u0010w\u001a\b\u0012\u0004\u0012\u0002040\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bv\u0010\u0015R \u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020x0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\by\u0010\u0015R\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020{0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b|\u0010\u0015R\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020~0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010\u0015R\u001d\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\u0015R\u001d\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010\u0015R#\u0010\u0088\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0086\u00010!0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\u0015R#\u0010\u008b\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0089\u00010!0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010\u0015R#\u0010\u008e\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008c\u00010!0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010\u0015R#\u0010\u0091\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008f\u00010!0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010\u0015R#\u0010\u0094\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0092\u00010\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010\u0015R\u001d\u0010\u0097\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010\u0015R#\u0010\u0099\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0095\u00010!0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010\u0015R\u001c\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020A0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010\u0015¨\u0006\u009f\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivInputTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivInput;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivInputTemplate;ZLorg/json/JSONObject;)V", "rawData", "s0", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivInput;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivAccessibilityTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "accessibility", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "c", "alignmentVertical", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "alpha", "", "Lcom/yandex/div2/DivBackgroundTemplate;", "e", C23480G2.f163257g, "Lcom/yandex/div2/DivBorderTemplate;", "f", "border", "", "g", "columnSpan", "Lcom/yandex/div2/DivDisappearActionTemplate;", "h", "disappearActions", "Lcom/yandex/div2/DivExtensionTemplate;", "i", "extensions", "Lcom/yandex/div2/DivFocusTemplate;", "j", "focus", "", CampaignEx.JSON_KEY_AD_K, TtmlNode.ATTR_TTS_FONT_FAMILY, "l", TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/yandex/div2/DivSizeUnit;", "m", "fontSizeUnit", "Lcom/yandex/div2/DivFontWeight;", C13832nb.f102296q, TtmlNode.ATTR_TTS_FONT_WEIGHT, "o", "fontWeightValue", "Lcom/yandex/div2/DivSizeTemplate;", TtmlNode.TAG_P, "height", "", CampaignEx.JSON_KEY_AD_Q, "highlightColor", "r", "hintColor", "s", "hintText", "t", "id", "isEnabled", "Lcom/yandex/div2/DivInput$KeyboardType;", "v", "keyboardType", "Lcom/yandex/div2/DivLayoutProviderTemplate;", "w", "layoutProvider", "x", "letterSpacing", "y", "lineHeight", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", "z", "margins", "Lcom/yandex/div2/DivInputMaskTemplate;", "A", "mask", "B", "maxLength", "C", "maxVisibleLines", "Lcom/yandex/div2/DivInputTemplate$NativeInterfaceTemplate;", "D", "nativeInterface", "E", "paddings", "F", "reuseId", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "rowSpan", "H", "selectAllOnFocus", "Lcom/yandex/div2/DivActionTemplate;", "I", "selectedActions", "J", "textAlignmentHorizontal", "K", "textAlignmentVertical", "L", "textColor", "M", "textVariable", "Lcom/yandex/div2/DivTooltipTemplate;", "N", "tooltips", "Lcom/yandex/div2/DivTransformTemplate;", "O", "transform", "Lcom/yandex/div2/DivChangeTransitionTemplate;", "P", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransitionTemplate;", "Q", "transitionIn", "R", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "S", "transitionTriggers", "Lcom/yandex/div2/DivInputValidatorTemplate;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "validators", "Lcom/yandex/div2/DivTriggerTemplate;", "U", "variableTriggers", "Lcom/yandex/div2/DivVariableTemplate;", "V", "variables", "Lcom/yandex/div2/DivVisibility;", "W", "visibility", "Lcom/yandex/div2/DivVisibilityActionTemplate;", "X", "visibilityAction", "Y", "visibilityActions", "Z", "width", "a0", "Companion", "NativeInterfaceTemplate", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivInputTemplate implements JSONSerializable, JsonTemplate<DivInput> {

    /* JADX INFO: renamed from: A0 */
    private static final ValueValidator f140196A0;

    /* JADX INFO: renamed from: A1 */
    private static final Function3 f140197A1;

    /* JADX INFO: renamed from: B0 */
    private static final ValueValidator f140198B0;

    /* JADX INFO: renamed from: B1 */
    private static final Function3 f140199B1;

    /* JADX INFO: renamed from: C0 */
    private static final ValueValidator f140200C0;

    /* JADX INFO: renamed from: C1 */
    private static final Function3 f140201C1;

    /* JADX INFO: renamed from: D0 */
    private static final ValueValidator f140202D0;

    /* JADX INFO: renamed from: D1 */
    private static final Function3 f140203D1;

    /* JADX INFO: renamed from: E0 */
    private static final ValueValidator f140204E0;

    /* JADX INFO: renamed from: E1 */
    private static final Function3 f140205E1;

    /* JADX INFO: renamed from: F0 */
    private static final ValueValidator f140206F0;

    /* JADX INFO: renamed from: F1 */
    private static final Function3 f140207F1;

    /* JADX INFO: renamed from: G0 */
    private static final ValueValidator f140208G0;

    /* JADX INFO: renamed from: G1 */
    private static final Function3 f140209G1;

    /* JADX INFO: renamed from: H0 */
    private static final ValueValidator f140210H0;

    /* JADX INFO: renamed from: H1 */
    private static final Function3 f140211H1;

    /* JADX INFO: renamed from: I0 */
    private static final ValueValidator f140212I0;

    /* JADX INFO: renamed from: I1 */
    private static final Function3 f140213I1;

    /* JADX INFO: renamed from: J0 */
    private static final ValueValidator f140214J0;

    /* JADX INFO: renamed from: J1 */
    private static final Function3 f140215J1;

    /* JADX INFO: renamed from: K0 */
    private static final ValueValidator f140216K0;

    /* JADX INFO: renamed from: K1 */
    private static final Function3 f140217K1;

    /* JADX INFO: renamed from: L0 */
    private static final ValueValidator f140218L0;

    /* JADX INFO: renamed from: L1 */
    private static final Function3 f140219L1;

    /* JADX INFO: renamed from: M0 */
    private static final ValueValidator f140220M0;

    /* JADX INFO: renamed from: M1 */
    private static final Function3 f140221M1;

    /* JADX INFO: renamed from: N0 */
    private static final ValueValidator f140222N0;

    /* JADX INFO: renamed from: N1 */
    private static final Function3 f140223N1;

    /* JADX INFO: renamed from: O0 */
    private static final ListValidator f140224O0;

    /* JADX INFO: renamed from: O1 */
    private static final Function3 f140225O1;

    /* JADX INFO: renamed from: P0 */
    private static final ListValidator f140226P0;

    /* JADX INFO: renamed from: P1 */
    private static final Function3 f140227P1;

    /* JADX INFO: renamed from: Q0 */
    private static final Function3 f140228Q0;

    /* JADX INFO: renamed from: Q1 */
    private static final Function3 f140229Q1;

    /* JADX INFO: renamed from: R0 */
    private static final Function3 f140230R0;

    /* JADX INFO: renamed from: R1 */
    private static final Function2 f140231R1;

    /* JADX INFO: renamed from: S0 */
    private static final Function3 f140232S0;

    /* JADX INFO: renamed from: T0 */
    private static final Function3 f140233T0;

    /* JADX INFO: renamed from: U0 */
    private static final Function3 f140234U0;

    /* JADX INFO: renamed from: V0 */
    private static final Function3 f140235V0;

    /* JADX INFO: renamed from: W0 */
    private static final Function3 f140236W0;

    /* JADX INFO: renamed from: X0 */
    private static final Function3 f140237X0;

    /* JADX INFO: renamed from: Y0 */
    private static final Function3 f140238Y0;

    /* JADX INFO: renamed from: Z0 */
    private static final Function3 f140239Z0;

    /* JADX INFO: renamed from: a1 */
    private static final Function3 f140241a1;

    /* JADX INFO: renamed from: b0 */
    private static final Expression f140242b0;

    /* JADX INFO: renamed from: b1 */
    private static final Function3 f140243b1;

    /* JADX INFO: renamed from: c0 */
    private static final Expression f140244c0;

    /* JADX INFO: renamed from: c1 */
    private static final Function3 f140245c1;

    /* JADX INFO: renamed from: d0 */
    private static final Expression f140246d0;

    /* JADX INFO: renamed from: d1 */
    private static final Function3 f140247d1;

    /* JADX INFO: renamed from: e0 */
    private static final Expression f140248e0;

    /* JADX INFO: renamed from: e1 */
    private static final Function3 f140249e1;

    /* JADX INFO: renamed from: f0 */
    private static final DivSize.WrapContent f140250f0;

    /* JADX INFO: renamed from: f1 */
    private static final Function3 f140251f1;

    /* JADX INFO: renamed from: g0 */
    private static final Expression f140252g0;

    /* JADX INFO: renamed from: g1 */
    private static final Function3 f140253g1;

    /* JADX INFO: renamed from: h0 */
    private static final Expression f140254h0;

    /* JADX INFO: renamed from: h1 */
    private static final Function3 f140255h1;

    /* JADX INFO: renamed from: i0 */
    private static final Expression f140256i0;

    /* JADX INFO: renamed from: i1 */
    private static final Function3 f140257i1;

    /* JADX INFO: renamed from: j0 */
    private static final Expression f140258j0;

    /* JADX INFO: renamed from: j1 */
    private static final Function3 f140259j1;

    /* JADX INFO: renamed from: k0 */
    private static final Expression f140260k0;

    /* JADX INFO: renamed from: k1 */
    private static final Function3 f140261k1;

    /* JADX INFO: renamed from: l0 */
    private static final Expression f140262l0;

    /* JADX INFO: renamed from: l1 */
    private static final Function3 f140263l1;

    /* JADX INFO: renamed from: m0 */
    private static final Expression f140264m0;

    /* JADX INFO: renamed from: m1 */
    private static final Function3 f140265m1;

    /* JADX INFO: renamed from: n0 */
    private static final Expression f140266n0;

    /* JADX INFO: renamed from: n1 */
    private static final Function3 f140267n1;

    /* JADX INFO: renamed from: o0 */
    private static final Expression f140268o0;

    /* JADX INFO: renamed from: o1 */
    private static final Function3 f140269o1;

    /* JADX INFO: renamed from: p0 */
    private static final DivSize.MatchParent f140270p0;

    /* JADX INFO: renamed from: p1 */
    private static final Function3 f140271p1;

    /* JADX INFO: renamed from: q0 */
    private static final TypeHelper f140272q0;

    /* JADX INFO: renamed from: q1 */
    private static final Function3 f140273q1;

    /* JADX INFO: renamed from: r0 */
    private static final TypeHelper f140274r0;

    /* JADX INFO: renamed from: r1 */
    private static final Function3 f140275r1;

    /* JADX INFO: renamed from: s0 */
    private static final TypeHelper f140276s0;

    /* JADX INFO: renamed from: s1 */
    private static final Function3 f140277s1;

    /* JADX INFO: renamed from: t0 */
    private static final TypeHelper f140278t0;

    /* JADX INFO: renamed from: t1 */
    private static final Function3 f140279t1;

    /* JADX INFO: renamed from: u0 */
    private static final TypeHelper f140280u0;

    /* JADX INFO: renamed from: u1 */
    private static final Function3 f140281u1;

    /* JADX INFO: renamed from: v0 */
    private static final TypeHelper f140282v0;

    /* JADX INFO: renamed from: v1 */
    private static final Function3 f140283v1;

    /* JADX INFO: renamed from: w0 */
    private static final TypeHelper f140284w0;

    /* JADX INFO: renamed from: w1 */
    private static final Function3 f140285w1;

    /* JADX INFO: renamed from: x0 */
    private static final TypeHelper f140286x0;

    /* JADX INFO: renamed from: x1 */
    private static final Function3 f140287x1;

    /* JADX INFO: renamed from: y0 */
    private static final ValueValidator f140288y0;

    /* JADX INFO: renamed from: y1 */
    private static final Function3 f140289y1;

    /* JADX INFO: renamed from: z0 */
    private static final ValueValidator f140290z0;

    /* JADX INFO: renamed from: z1 */
    private static final Function3 f140291z1;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Field mask;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Field maxLength;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Field maxVisibleLines;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Field nativeInterface;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Field paddings;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Field reuseId;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Field rowSpan;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Field selectAllOnFocus;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Field selectedActions;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Field textAlignmentHorizontal;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Field textAlignmentVertical;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Field textColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final Field textVariable;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Field tooltips;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Field transform;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final Field transitionChange;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final Field transitionIn;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final Field transitionOut;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final Field transitionTriggers;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final Field validators;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final Field variableTriggers;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final Field variables;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final Field visibility;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public final Field visibilityAction;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public final Field visibilityActions;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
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
    public final Field highlightColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Field hintColor;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Field hintText;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Field id;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Field isEnabled;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Field keyboardType;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Field layoutProvider;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Field letterSpacing;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Field lineHeight;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Field margins;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00182\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u0019B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, m150671d2 = {"Lcom/yandex/div2/DivInputTemplate$NativeInterfaceTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivInput$NativeInterface;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivInputTemplate$NativeInterfaceTemplate;ZLorg/json/JSONObject;)V", "rawData", "c", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivInput$NativeInterface;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", "color", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class NativeInterfaceTemplate implements JSONSerializable, JsonTemplate<DivInput.NativeInterface> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: c */
        private static final Function3 f140407c = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivInputTemplate$NativeInterfaceTemplate$Companion$COLOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123385w = JsonParser.m123385w(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, TypeHelpersKt.f135656f);
                Intrinsics.m151743i(expressionM123385w, "readExpression(json, key…, env, TYPE_HELPER_COLOR)");
                return expressionM123385w;
            }
        };

        /* JADX INFO: renamed from: d */
        private static final Function2 f140408d = new Function2<ParsingEnvironment, JSONObject, NativeInterfaceTemplate>() { // from class: com.yandex.div2.DivInputTemplate$NativeInterfaceTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivInputTemplate.NativeInterfaceTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivInputTemplate.NativeInterfaceTemplate(env, null, false, it, 6, null);
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field color;

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div2/DivInputTemplate$NativeInterfaceTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivInputTemplate$NativeInterfaceTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function2 m127007a() {
                return NativeInterfaceTemplate.f140408d;
            }
        }

        public NativeInterfaceTemplate(ParsingEnvironment env, NativeInterfaceTemplate nativeInterfaceTemplate, boolean z2, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            Field fieldM123428l = JsonTemplateParser.m123428l(json, "color", z2, nativeInterfaceTemplate != null ? nativeInterfaceTemplate.color : null, ParsingConvertersKt.m123467e(), env.getLogger(), env, TypeHelpersKt.f135656f);
            Intrinsics.m151743i(fieldM123428l, "readFieldWithExpression(…, env, TYPE_HELPER_COLOR)");
            this.color = fieldM123428l;
        }

        public /* synthetic */ NativeInterfaceTemplate(ParsingEnvironment parsingEnvironment, NativeInterfaceTemplate nativeInterfaceTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(parsingEnvironment, (i3 & 2) != 0 ? null : nativeInterfaceTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
        }

        @Override // com.yandex.div.json.JsonTemplate
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public DivInput.NativeInterface mo124140a(ParsingEnvironment env, JSONObject rawData) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(rawData, "rawData");
            return new DivInput.NativeInterface((Expression) FieldKt.m123512b(this.color, env, "color", rawData, f140407c));
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonTemplateParserKt.m123448f(jSONObject, "color", this.color, ParsingConvertersKt.m123464b());
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        f140242b0 = companion.m124188a(Double.valueOf(1.0d));
        f140244c0 = companion.m124188a(12L);
        f140246d0 = companion.m124188a(DivSizeUnit.SP);
        f140248e0 = companion.m124188a(DivFontWeight.REGULAR);
        f140250f0 = new DivSize.WrapContent(new DivWrapContentSize(null, null, null, 7, null));
        f140252g0 = companion.m124188a(1929379840);
        f140254h0 = companion.m124188a(Boolean.TRUE);
        f140256i0 = companion.m124188a(DivInput.KeyboardType.MULTI_LINE_TEXT);
        f140258j0 = companion.m124188a(Double.valueOf(0.0d));
        f140260k0 = companion.m124188a(Boolean.FALSE);
        f140262l0 = companion.m124188a(DivAlignmentHorizontal.START);
        f140264m0 = companion.m124188a(DivAlignmentVertical.CENTER);
        f140266n0 = companion.m124188a(-16777216);
        f140268o0 = companion.m124188a(DivVisibility.VISIBLE);
        f140270p0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f140272q0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f140274r0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f140276s0 = companion2.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TYPE_HELPER_FONT_SIZE_UNIT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivSizeUnit);
            }
        });
        f140278t0 = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TYPE_HELPER_FONT_WEIGHT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivFontWeight);
            }
        });
        f140280u0 = companion2.m123481a(ArraysKt.m150994p0(DivInput.KeyboardType.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TYPE_HELPER_KEYBOARD_TYPE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivInput.KeyboardType);
            }
        });
        f140282v0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TYPE_HELPER_TEXT_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f140284w0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TYPE_HELPER_TEXT_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f140286x0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f140288y0 = new ValueValidator() { // from class: com.yandex.div2.r7
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126936t(((Double) obj).doubleValue());
            }
        };
        f140290z0 = new ValueValidator() { // from class: com.yandex.div2.i8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126937v(((Double) obj).doubleValue());
            }
        };
        f140196A0 = new ValueValidator() { // from class: com.yandex.div2.s7
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126938w(((Long) obj).longValue());
            }
        };
        f140198B0 = new ValueValidator() { // from class: com.yandex.div2.t7
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126939x(((Long) obj).longValue());
            }
        };
        f140200C0 = new ValueValidator() { // from class: com.yandex.div2.u7
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126940y(((Long) obj).longValue());
            }
        };
        f140202D0 = new ValueValidator() { // from class: com.yandex.div2.v7
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126941z(((Long) obj).longValue());
            }
        };
        f140204E0 = new ValueValidator() { // from class: com.yandex.div2.w7
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126874A(((Long) obj).longValue());
            }
        };
        f140206F0 = new ValueValidator() { // from class: com.yandex.div2.x7
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126875B(((Long) obj).longValue());
            }
        };
        f140208G0 = new ValueValidator() { // from class: com.yandex.div2.y7
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126876C(((Long) obj).longValue());
            }
        };
        f140210H0 = new ValueValidator() { // from class: com.yandex.div2.z7
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126877D(((Long) obj).longValue());
            }
        };
        f140212I0 = new ValueValidator() { // from class: com.yandex.div2.a8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126878E(((Long) obj).longValue());
            }
        };
        f140214J0 = new ValueValidator() { // from class: com.yandex.div2.b8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126879F(((Long) obj).longValue());
            }
        };
        f140216K0 = new ValueValidator() { // from class: com.yandex.div2.c8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126880G(((Long) obj).longValue());
            }
        };
        f140218L0 = new ValueValidator() { // from class: com.yandex.div2.d8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126881H(((Long) obj).longValue());
            }
        };
        f140220M0 = new ValueValidator() { // from class: com.yandex.div2.e8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126882I(((Long) obj).longValue());
            }
        };
        f140222N0 = new ValueValidator() { // from class: com.yandex.div2.f8
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivInputTemplate.m126883J(((Long) obj).longValue());
            }
        };
        f140224O0 = new ListValidator() { // from class: com.yandex.div2.g8
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivInputTemplate.m126885L(list);
            }
        };
        f140226P0 = new ListValidator() { // from class: com.yandex.div2.h8
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivInputTemplate.m126884K(list);
            }
        };
        f140228Q0 = new Function3<String, JSONObject, ParsingEnvironment, DivAccessibility>() { // from class: com.yandex.div2.DivInputTemplate$Companion$ACCESSIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibility invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAccessibility) JsonParser.m123345C(json, key, DivAccessibility.INSTANCE.m124609b(), env.getLogger(), env);
            }
        };
        f140230R0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivInputTemplate.f140272q0);
            }
        };
        f140232S0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivInputTemplate.f140274r0);
            }
        };
        f140233T0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivInputTemplate.f140290z0, env.getLogger(), env, DivInputTemplate.f140242b0, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivInputTemplate.f140242b0 : expressionM123354L;
            }
        };
        f140234U0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivBackground>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$BACKGROUND_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivBackground.INSTANCE.m124916b(), env.getLogger(), env);
            }
        };
        f140235V0 = new Function3<String, JSONObject, ParsingEnvironment, DivBorder>() { // from class: com.yandex.div2.DivInputTemplate$Companion$BORDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivBorder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivBorder) JsonParser.m123345C(json, key, DivBorder.INSTANCE.m124987b(), env.getLogger(), env);
            }
        };
        f140236W0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$COLUMN_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivInputTemplate.f140198B0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f140237X0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivDisappearAction>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$DISAPPEAR_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivDisappearAction.INSTANCE.m125563b(), env.getLogger(), env);
            }
        };
        f140238Y0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivExtension>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$EXTENSIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivExtension.INSTANCE.m125703b(), env.getLogger(), env);
            }
        };
        f140239Z0 = new Function3<String, JSONObject, ParsingEnvironment, DivFocus>() { // from class: com.yandex.div2.DivInputTemplate$Companion$FOCUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFocus invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivFocus) JsonParser.m123345C(json, key, DivFocus.INSTANCE.m125877b(), env.getLogger(), env);
            }
        };
        f140241a1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$FONT_FAMILY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f140243b1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$FONT_SIZE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivInputTemplate.f140202D0, env.getLogger(), env, DivInputTemplate.f140244c0, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivInputTemplate.f140244c0 : expressionM123354L;
            }
        };
        f140245c1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivSizeUnit>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$FONT_SIZE_UNIT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivSizeUnit.INSTANCE.m128119a(), env.getLogger(), env, DivInputTemplate.f140246d0, DivInputTemplate.f140276s0);
                return expressionM123356N == null ? DivInputTemplate.f140246d0 : expressionM123356N;
            }
        };
        f140247d1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivFontWeight>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$FONT_WEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivFontWeight.INSTANCE.m125904a(), env.getLogger(), env, DivInputTemplate.f140248e0, DivInputTemplate.f140278t0);
                return expressionM123356N == null ? DivInputTemplate.f140248e0 : expressionM123356N;
            }
        };
        f140249e1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$FONT_WEIGHT_VALUE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivInputTemplate.f140206F0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f140251f1 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivInputTemplate$Companion$HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivInputTemplate.f140250f0 : divSize;
            }
        };
        f140253g1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$HIGHLIGHT_COLOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, TypeHelpersKt.f135656f);
            }
        };
        f140255h1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$HINT_COLOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, DivInputTemplate.f140252g0, TypeHelpersKt.f135656f);
                return expressionM123356N == null ? DivInputTemplate.f140252g0 : expressionM123356N;
            }
        };
        f140257i1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$HINT_TEXT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f140259j1 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivInputTemplate$Companion$ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f140261k1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$IS_ENABLED_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivInputTemplate.f140254h0, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivInputTemplate.f140254h0 : expressionM123356N;
            }
        };
        f140263l1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivInput.KeyboardType>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$KEYBOARD_TYPE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivInput.KeyboardType.INSTANCE.m126839a(), env.getLogger(), env, DivInputTemplate.f140256i0, DivInputTemplate.f140280u0);
                return expressionM123356N == null ? DivInputTemplate.f140256i0 : expressionM123356N;
            }
        };
        f140265m1 = new Function3<String, JSONObject, ParsingEnvironment, DivLayoutProvider>() { // from class: com.yandex.div2.DivInputTemplate$Companion$LAYOUT_PROVIDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivLayoutProvider invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivLayoutProvider) JsonParser.m123345C(json, key, DivLayoutProvider.INSTANCE.m127068b(), env.getLogger(), env);
            }
        };
        f140267n1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$LETTER_SPACING_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123465c(), env.getLogger(), env, DivInputTemplate.f140258j0, TypeHelpersKt.f135654d);
                return expressionM123356N == null ? DivInputTemplate.f140258j0 : expressionM123356N;
            }
        };
        f140269o1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$LINE_HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivInputTemplate.f140210H0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f140271p1 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivInputTemplate$Companion$MARGINS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f140273q1 = new Function3<String, JSONObject, ParsingEnvironment, DivInputMask>() { // from class: com.yandex.div2.DivInputTemplate$Companion$MASK_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivInputMask invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivInputMask) JsonParser.m123345C(json, key, DivInputMask.INSTANCE.m126858b(), env.getLogger(), env);
            }
        };
        f140275r1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$MAX_LENGTH_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivInputTemplate.f140214J0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f140277s1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$MAX_VISIBLE_LINES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivInputTemplate.f140218L0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f140279t1 = new Function3<String, JSONObject, ParsingEnvironment, DivInput.NativeInterface>() { // from class: com.yandex.div2.DivInputTemplate$Companion$NATIVE_INTERFACE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivInput.NativeInterface invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivInput.NativeInterface) JsonParser.m123345C(json, key, DivInput.NativeInterface.INSTANCE.m126844b(), env.getLogger(), env);
            }
        };
        f140281u1 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivInputTemplate$Companion$PADDINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f140283v1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$REUSE_ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f140285w1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$ROW_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivInputTemplate.f140222N0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f140287x1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$SELECT_ALL_ON_FOCUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivInputTemplate.f140260k0, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivInputTemplate.f140260k0 : expressionM123356N;
            }
        };
        f140289y1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$SELECTED_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f140291z1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TEXT_ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivInputTemplate.f140262l0, DivInputTemplate.f140282v0);
                return expressionM123356N == null ? DivInputTemplate.f140262l0 : expressionM123356N;
            }
        };
        f140197A1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TEXT_ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivInputTemplate.f140264m0, DivInputTemplate.f140284w0);
                return expressionM123356N == null ? DivInputTemplate.f140264m0 : expressionM123356N;
            }
        };
        f140199B1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TEXT_COLOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, DivInputTemplate.f140266n0, TypeHelpersKt.f135656f);
                return expressionM123356N == null ? DivInputTemplate.f140266n0 : expressionM123356N;
            }
        };
        f140201C1 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TEXT_VARIABLE_READER$1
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
        f140203D1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTooltip>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TOOLTIPS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTooltip.INSTANCE.m129346b(), env.getLogger(), env);
            }
        };
        f140205E1 = new Function3<String, JSONObject, ParsingEnvironment, DivTransform>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TRANSFORM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTransform invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTransform) JsonParser.m123345C(json, key, DivTransform.INSTANCE.m129380b(), env.getLogger(), env);
            }
        };
        f140207F1 = new Function3<String, JSONObject, ParsingEnvironment, DivChangeTransition>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TRANSITION_CHANGE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivChangeTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivChangeTransition) JsonParser.m123345C(json, key, DivChangeTransition.INSTANCE.m125061b(), env.getLogger(), env);
            }
        };
        f140209G1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TRANSITION_IN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f140211H1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TRANSITION_OUT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f140213I1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTransitionTrigger>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TRANSITION_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123359Q(json, key, DivTransitionTrigger.INSTANCE.m129400a(), DivInputTemplate.f140224O0, env.getLogger(), env);
            }
        };
        f140215J1 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivInputTemplate$Companion$TYPE_READER$1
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
        f140217K1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivInputValidator>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$VALIDATORS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivInputValidator.INSTANCE.m127021b(), env.getLogger(), env);
            }
        };
        f140219L1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTrigger>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$VARIABLE_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTrigger.INSTANCE.m129410b(), env.getLogger(), env);
            }
        };
        f140221M1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVariable>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$VARIABLES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVariable.INSTANCE.m129469b(), env.getLogger(), env);
            }
        };
        f140223N1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivVisibility>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$VISIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivVisibility.INSTANCE.m129679a(), env.getLogger(), env, DivInputTemplate.f140268o0, DivInputTemplate.f140286x0);
                return expressionM123356N == null ? DivInputTemplate.f140268o0 : expressionM123356N;
            }
        };
        f140225O1 = new Function3<String, JSONObject, ParsingEnvironment, DivVisibilityAction>() { // from class: com.yandex.div2.DivInputTemplate$Companion$VISIBILITY_ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVisibilityAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivVisibilityAction) JsonParser.m123345C(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f140227P1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVisibilityAction>>() { // from class: com.yandex.div2.DivInputTemplate$Companion$VISIBILITY_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f140229Q1 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivInputTemplate$Companion$WIDTH_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivInputTemplate.f140270p0 : divSize;
            }
        };
        f140231R1 = new Function2<ParsingEnvironment, JSONObject, DivInputTemplate>() { // from class: com.yandex.div2.DivInputTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivInputTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivInputTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivInputTemplate(ParsingEnvironment env, DivInputTemplate divInputTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "accessibility", z2, divInputTemplate != null ? divInputTemplate.accessibility : null, DivAccessibilityTemplate.INSTANCE.m124632a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.accessibility = fieldM123435s;
        Field field = divInputTemplate != null ? divInputTemplate.alignmentHorizontal : null;
        DivAlignmentHorizontal.Companion companion = DivAlignmentHorizontal.INSTANCE;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "alignment_horizontal", z2, field, companion.m124788a(), logger, env, f140272q0);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…PER_ALIGNMENT_HORIZONTAL)");
        this.alignmentHorizontal = fieldM123439w;
        Field field2 = divInputTemplate != null ? divInputTemplate.alignmentVertical : null;
        DivAlignmentVertical.Companion companion2 = DivAlignmentVertical.INSTANCE;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "alignment_vertical", z2, field2, companion2.m124794a(), logger, env, f140274r0);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…ELPER_ALIGNMENT_VERTICAL)");
        this.alignmentVertical = fieldM123439w2;
        Field field3 = divInputTemplate != null ? divInputTemplate.alpha : null;
        Function1 function1M123465c = ParsingConvertersKt.m123465c();
        ValueValidator valueValidator = f140288y0;
        TypeHelper typeHelper = TypeHelpersKt.f135654d;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "alpha", z2, field3, function1M123465c, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.alpha = fieldM123438v;
        Field fieldM123414A = JsonTemplateParser.m123414A(json, C23480G2.f163257g, z2, divInputTemplate != null ? divInputTemplate.background : null, DivBackgroundTemplate.INSTANCE.m124928a(), logger, env);
        Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.background = fieldM123414A;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "border", z2, divInputTemplate != null ? divInputTemplate.border : null, DivBorderTemplate.INSTANCE.m124997a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.border = fieldM123435s2;
        Field field4 = divInputTemplate != null ? divInputTemplate.columnSpan : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator2 = f140196A0;
        TypeHelper typeHelper2 = TypeHelpersKt.f135652b;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "column_span", z2, field4, function1M123466d, valueValidator2, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.columnSpan = fieldM123438v2;
        Field fieldM123414A2 = JsonTemplateParser.m123414A(json, "disappear_actions", z2, divInputTemplate != null ? divInputTemplate.disappearActions : null, DivDisappearActionTemplate.INSTANCE.m125586a(), logger, env);
        Intrinsics.m151743i(fieldM123414A2, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.disappearActions = fieldM123414A2;
        Field fieldM123414A3 = JsonTemplateParser.m123414A(json, "extensions", z2, divInputTemplate != null ? divInputTemplate.extensions : null, DivExtensionTemplate.INSTANCE.m125707a(), logger, env);
        Intrinsics.m151743i(fieldM123414A3, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.extensions = fieldM123414A3;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "focus", z2, divInputTemplate != null ? divInputTemplate.focus : null, DivFocusTemplate.INSTANCE.m125885a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.focus = fieldM123435s3;
        Field field5 = divInputTemplate != null ? divInputTemplate.fontFamily : null;
        TypeHelper typeHelper3 = TypeHelpersKt.f135653c;
        Field fieldM123437u = JsonTemplateParser.m123437u(json, "font_family", z2, field5, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.fontFamily = fieldM123437u;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "font_size", z2, divInputTemplate != null ? divInputTemplate.fontSize : null, ParsingConvertersKt.m123466d(), f140200C0, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.fontSize = fieldM123438v3;
        Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "font_size_unit", z2, divInputTemplate != null ? divInputTemplate.fontSizeUnit : null, DivSizeUnit.INSTANCE.m128119a(), logger, env, f140276s0);
        Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…PE_HELPER_FONT_SIZE_UNIT)");
        this.fontSizeUnit = fieldM123439w3;
        Field fieldM123439w4 = JsonTemplateParser.m123439w(json, "font_weight", z2, divInputTemplate != null ? divInputTemplate.fontWeight : null, DivFontWeight.INSTANCE.m125904a(), logger, env, f140278t0);
        Intrinsics.m151743i(fieldM123439w4, "readOptionalFieldWithExp… TYPE_HELPER_FONT_WEIGHT)");
        this.fontWeight = fieldM123439w4;
        Field fieldM123438v4 = JsonTemplateParser.m123438v(json, "font_weight_value", z2, divInputTemplate != null ? divInputTemplate.fontWeightValue : null, ParsingConvertersKt.m123466d(), f140204E0, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.fontWeightValue = fieldM123438v4;
        Field field6 = divInputTemplate != null ? divInputTemplate.height : null;
        DivSizeTemplate.Companion companion3 = DivSizeTemplate.INSTANCE;
        Field fieldM123435s4 = JsonTemplateParser.m123435s(json, "height", z2, field6, companion3.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s4, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.height = fieldM123435s4;
        Field field7 = divInputTemplate != null ? divInputTemplate.highlightColor : null;
        Function1 function1M123467e = ParsingConvertersKt.m123467e();
        TypeHelper typeHelper4 = TypeHelpersKt.f135656f;
        Field fieldM123439w5 = JsonTemplateParser.m123439w(json, "highlight_color", z2, field7, function1M123467e, logger, env, typeHelper4);
        Intrinsics.m151743i(fieldM123439w5, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
        this.highlightColor = fieldM123439w5;
        Field fieldM123439w6 = JsonTemplateParser.m123439w(json, "hint_color", z2, divInputTemplate != null ? divInputTemplate.hintColor : null, ParsingConvertersKt.m123467e(), logger, env, typeHelper4);
        Intrinsics.m151743i(fieldM123439w6, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
        this.hintColor = fieldM123439w6;
        Field fieldM123437u2 = JsonTemplateParser.m123437u(json, "hint_text", z2, divInputTemplate != null ? divInputTemplate.hintText : null, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123437u2, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.hintText = fieldM123437u2;
        Field fieldM123431o = JsonTemplateParser.m123431o(json, "id", z2, divInputTemplate != null ? divInputTemplate.id : null, logger, env);
        Intrinsics.m151743i(fieldM123431o, "readOptionalField(json, … parent?.id, logger, env)");
        this.id = fieldM123431o;
        Field field8 = divInputTemplate != null ? divInputTemplate.isEnabled : null;
        Function1 function1M123463a = ParsingConvertersKt.m123463a();
        TypeHelper typeHelper5 = TypeHelpersKt.f135651a;
        Field fieldM123439w7 = JsonTemplateParser.m123439w(json, "is_enabled", z2, field8, function1M123463a, logger, env, typeHelper5);
        Intrinsics.m151743i(fieldM123439w7, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.isEnabled = fieldM123439w7;
        Field fieldM123439w8 = JsonTemplateParser.m123439w(json, "keyboard_type", z2, divInputTemplate != null ? divInputTemplate.keyboardType : null, DivInput.KeyboardType.INSTANCE.m126839a(), logger, env, f140280u0);
        Intrinsics.m151743i(fieldM123439w8, "readOptionalFieldWithExp…YPE_HELPER_KEYBOARD_TYPE)");
        this.keyboardType = fieldM123439w8;
        Field fieldM123435s5 = JsonTemplateParser.m123435s(json, "layout_provider", z2, divInputTemplate != null ? divInputTemplate.layoutProvider : null, DivLayoutProviderTemplate.INSTANCE.m127072a(), logger, env);
        Intrinsics.m151743i(fieldM123435s5, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.layoutProvider = fieldM123435s5;
        Field fieldM123439w9 = JsonTemplateParser.m123439w(json, "letter_spacing", z2, divInputTemplate != null ? divInputTemplate.letterSpacing : null, ParsingConvertersKt.m123465c(), logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123439w9, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.letterSpacing = fieldM123439w9;
        Field fieldM123438v5 = JsonTemplateParser.m123438v(json, "line_height", z2, divInputTemplate != null ? divInputTemplate.lineHeight : null, ParsingConvertersKt.m123466d(), f140208G0, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v5, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.lineHeight = fieldM123438v5;
        Field field9 = divInputTemplate != null ? divInputTemplate.margins : null;
        DivEdgeInsetsTemplate.Companion companion4 = DivEdgeInsetsTemplate.INSTANCE;
        Field fieldM123435s6 = JsonTemplateParser.m123435s(json, "margins", z2, field9, companion4.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s6, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.margins = fieldM123435s6;
        Field fieldM123435s7 = JsonTemplateParser.m123435s(json, "mask", z2, divInputTemplate != null ? divInputTemplate.mask : null, DivInputMaskTemplate.INSTANCE.m126868a(), logger, env);
        Intrinsics.m151743i(fieldM123435s7, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.mask = fieldM123435s7;
        Field fieldM123438v6 = JsonTemplateParser.m123438v(json, "max_length", z2, divInputTemplate != null ? divInputTemplate.maxLength : null, ParsingConvertersKt.m123466d(), f140212I0, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v6, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.maxLength = fieldM123438v6;
        Field fieldM123438v7 = JsonTemplateParser.m123438v(json, "max_visible_lines", z2, divInputTemplate != null ? divInputTemplate.maxVisibleLines : null, ParsingConvertersKt.m123466d(), f140216K0, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v7, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.maxVisibleLines = fieldM123438v7;
        Field fieldM123435s8 = JsonTemplateParser.m123435s(json, "native_interface", z2, divInputTemplate != null ? divInputTemplate.nativeInterface : null, NativeInterfaceTemplate.INSTANCE.m127007a(), logger, env);
        Intrinsics.m151743i(fieldM123435s8, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.nativeInterface = fieldM123435s8;
        Field fieldM123435s9 = JsonTemplateParser.m123435s(json, "paddings", z2, divInputTemplate != null ? divInputTemplate.paddings : null, companion4.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s9, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.paddings = fieldM123435s9;
        Field fieldM123437u3 = JsonTemplateParser.m123437u(json, "reuse_id", z2, divInputTemplate != null ? divInputTemplate.reuseId : null, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123437u3, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.reuseId = fieldM123437u3;
        Field fieldM123438v8 = JsonTemplateParser.m123438v(json, "row_span", z2, divInputTemplate != null ? divInputTemplate.rowSpan : null, ParsingConvertersKt.m123466d(), f140220M0, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123438v8, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.rowSpan = fieldM123438v8;
        Field fieldM123439w10 = JsonTemplateParser.m123439w(json, "select_all_on_focus", z2, divInputTemplate != null ? divInputTemplate.selectAllOnFocus : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper5);
        Intrinsics.m151743i(fieldM123439w10, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.selectAllOnFocus = fieldM123439w10;
        Field fieldM123414A4 = JsonTemplateParser.m123414A(json, "selected_actions", z2, divInputTemplate != null ? divInputTemplate.selectedActions : null, DivActionTemplate.INSTANCE.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A4, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.selectedActions = fieldM123414A4;
        Field fieldM123439w11 = JsonTemplateParser.m123439w(json, "text_alignment_horizontal", z2, divInputTemplate != null ? divInputTemplate.textAlignmentHorizontal : null, companion.m124788a(), logger, env, f140282v0);
        Intrinsics.m151743i(fieldM123439w11, "readOptionalFieldWithExp…EXT_ALIGNMENT_HORIZONTAL)");
        this.textAlignmentHorizontal = fieldM123439w11;
        Field fieldM123439w12 = JsonTemplateParser.m123439w(json, "text_alignment_vertical", z2, divInputTemplate != null ? divInputTemplate.textAlignmentVertical : null, companion2.m124794a(), logger, env, f140284w0);
        Intrinsics.m151743i(fieldM123439w12, "readOptionalFieldWithExp…_TEXT_ALIGNMENT_VERTICAL)");
        this.textAlignmentVertical = fieldM123439w12;
        Field fieldM123439w13 = JsonTemplateParser.m123439w(json, "text_color", z2, divInputTemplate != null ? divInputTemplate.textColor : null, ParsingConvertersKt.m123467e(), logger, env, typeHelper4);
        Intrinsics.m151743i(fieldM123439w13, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
        this.textColor = fieldM123439w13;
        Field fieldM123420d = JsonTemplateParser.m123420d(json, "text_variable", z2, divInputTemplate != null ? divInputTemplate.textVariable : null, logger, env);
        Intrinsics.m151743i(fieldM123420d, "readField(json, \"text_va…extVariable, logger, env)");
        this.textVariable = fieldM123420d;
        Field fieldM123414A5 = JsonTemplateParser.m123414A(json, "tooltips", z2, divInputTemplate != null ? divInputTemplate.tooltips : null, DivTooltipTemplate.INSTANCE.m129365a(), logger, env);
        Intrinsics.m151743i(fieldM123414A5, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.tooltips = fieldM123414A5;
        Field fieldM123435s10 = JsonTemplateParser.m123435s(json, "transform", z2, divInputTemplate != null ? divInputTemplate.transform : null, DivTransformTemplate.INSTANCE.m129386a(), logger, env);
        Intrinsics.m151743i(fieldM123435s10, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transform = fieldM123435s10;
        Field fieldM123435s11 = JsonTemplateParser.m123435s(json, "transition_change", z2, divInputTemplate != null ? divInputTemplate.transitionChange : null, DivChangeTransitionTemplate.INSTANCE.m125070a(), logger, env);
        Intrinsics.m151743i(fieldM123435s11, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionChange = fieldM123435s11;
        Field field10 = divInputTemplate != null ? divInputTemplate.transitionIn : null;
        DivAppearanceTransitionTemplate.Companion companion5 = DivAppearanceTransitionTemplate.INSTANCE;
        Field fieldM123435s12 = JsonTemplateParser.m123435s(json, "transition_in", z2, field10, companion5.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s12, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionIn = fieldM123435s12;
        Field fieldM123435s13 = JsonTemplateParser.m123435s(json, "transition_out", z2, divInputTemplate != null ? divInputTemplate.transitionOut : null, companion5.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s13, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionOut = fieldM123435s13;
        Field fieldM123441y = JsonTemplateParser.m123441y(json, "transition_triggers", z2, divInputTemplate != null ? divInputTemplate.transitionTriggers : null, DivTransitionTrigger.INSTANCE.m129400a(), f140226P0, logger, env);
        Intrinsics.m151743i(fieldM123441y, "readOptionalListField(js…E_VALIDATOR, logger, env)");
        this.transitionTriggers = fieldM123441y;
        Field fieldM123414A6 = JsonTemplateParser.m123414A(json, "validators", z2, divInputTemplate != null ? divInputTemplate.validators : null, DivInputValidatorTemplate.INSTANCE.m127061a(), logger, env);
        Intrinsics.m151743i(fieldM123414A6, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.validators = fieldM123414A6;
        Field fieldM123414A7 = JsonTemplateParser.m123414A(json, "variable_triggers", z2, divInputTemplate != null ? divInputTemplate.variableTriggers : null, DivTriggerTemplate.INSTANCE.m129429a(), logger, env);
        Intrinsics.m151743i(fieldM123414A7, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variableTriggers = fieldM123414A7;
        Field fieldM123414A8 = JsonTemplateParser.m123414A(json, "variables", z2, divInputTemplate != null ? divInputTemplate.variables : null, DivVariableTemplate.INSTANCE.m129484a(), logger, env);
        Intrinsics.m151743i(fieldM123414A8, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variables = fieldM123414A8;
        Field fieldM123439w14 = JsonTemplateParser.m123439w(json, "visibility", z2, divInputTemplate != null ? divInputTemplate.visibility : null, DivVisibility.INSTANCE.m129679a(), logger, env, f140286x0);
        Intrinsics.m151743i(fieldM123439w14, "readOptionalFieldWithExp…, TYPE_HELPER_VISIBILITY)");
        this.visibility = fieldM123439w14;
        Field field11 = divInputTemplate != null ? divInputTemplate.visibilityAction : null;
        DivVisibilityActionTemplate.Companion companion6 = DivVisibilityActionTemplate.INSTANCE;
        Field fieldM123435s14 = JsonTemplateParser.m123435s(json, "visibility_action", z2, field11, companion6.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123435s14, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.visibilityAction = fieldM123435s14;
        Field fieldM123414A9 = JsonTemplateParser.m123414A(json, "visibility_actions", z2, divInputTemplate != null ? divInputTemplate.visibilityActions : null, companion6.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123414A9, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.visibilityActions = fieldM123414A9;
        Field fieldM123435s15 = JsonTemplateParser.m123435s(json, "width", z2, divInputTemplate != null ? divInputTemplate.width : null, companion3.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s15, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.width = fieldM123435s15;
    }

    public /* synthetic */ DivInputTemplate(ParsingEnvironment parsingEnvironment, DivInputTemplate divInputTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divInputTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final boolean m126874A(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final boolean m126875B(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final boolean m126876C(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final boolean m126877D(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final boolean m126878E(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final boolean m126879F(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final boolean m126880G(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final boolean m126881H(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final boolean m126882I(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final boolean m126883J(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final boolean m126884K(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final boolean m126885L(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final boolean m126936t(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final boolean m126937v(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final boolean m126938w(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final boolean m126939x(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final boolean m126940y(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final boolean m126941z(long j3) {
        return j3 >= 0;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public DivInput mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivAccessibility divAccessibility = (DivAccessibility) FieldKt.m123518h(this.accessibility, env, "accessibility", rawData, f140228Q0);
        Expression expression = (Expression) FieldKt.m123515e(this.alignmentHorizontal, env, "alignment_horizontal", rawData, f140230R0);
        Expression expression2 = (Expression) FieldKt.m123515e(this.alignmentVertical, env, "alignment_vertical", rawData, f140232S0);
        Expression expression3 = (Expression) FieldKt.m123515e(this.alpha, env, "alpha", rawData, f140233T0);
        if (expression3 == null) {
            expression3 = f140242b0;
        }
        Expression expression4 = expression3;
        List listM123520j = FieldKt.m123520j(this.background, env, C23480G2.f163257g, rawData, null, f140234U0, 8, null);
        DivBorder divBorder = (DivBorder) FieldKt.m123518h(this.border, env, "border", rawData, f140235V0);
        Expression expression5 = (Expression) FieldKt.m123515e(this.columnSpan, env, "column_span", rawData, f140236W0);
        List listM123520j2 = FieldKt.m123520j(this.disappearActions, env, "disappear_actions", rawData, null, f140237X0, 8, null);
        List listM123520j3 = FieldKt.m123520j(this.extensions, env, "extensions", rawData, null, f140238Y0, 8, null);
        DivFocus divFocus = (DivFocus) FieldKt.m123518h(this.focus, env, "focus", rawData, f140239Z0);
        Expression expression6 = (Expression) FieldKt.m123515e(this.fontFamily, env, "font_family", rawData, f140241a1);
        Expression expression7 = (Expression) FieldKt.m123515e(this.fontSize, env, "font_size", rawData, f140243b1);
        if (expression7 == null) {
            expression7 = f140244c0;
        }
        Expression expression8 = expression7;
        Expression expression9 = (Expression) FieldKt.m123515e(this.fontSizeUnit, env, "font_size_unit", rawData, f140245c1);
        if (expression9 == null) {
            expression9 = f140246d0;
        }
        Expression expression10 = expression9;
        Expression expression11 = (Expression) FieldKt.m123515e(this.fontWeight, env, "font_weight", rawData, f140247d1);
        if (expression11 == null) {
            expression11 = f140248e0;
        }
        Expression expression12 = expression11;
        Expression expression13 = (Expression) FieldKt.m123515e(this.fontWeightValue, env, "font_weight_value", rawData, f140249e1);
        DivSize divSize = (DivSize) FieldKt.m123518h(this.height, env, "height", rawData, f140251f1);
        if (divSize == null) {
            divSize = f140250f0;
        }
        DivSize divSize2 = divSize;
        Expression expression14 = (Expression) FieldKt.m123515e(this.highlightColor, env, "highlight_color", rawData, f140253g1);
        Expression expression15 = (Expression) FieldKt.m123515e(this.hintColor, env, "hint_color", rawData, f140255h1);
        if (expression15 == null) {
            expression15 = f140252g0;
        }
        Expression expression16 = expression15;
        Expression expression17 = (Expression) FieldKt.m123515e(this.hintText, env, "hint_text", rawData, f140257i1);
        String str = (String) FieldKt.m123515e(this.id, env, "id", rawData, f140259j1);
        Expression expression18 = (Expression) FieldKt.m123515e(this.isEnabled, env, "is_enabled", rawData, f140261k1);
        if (expression18 == null) {
            expression18 = f140254h0;
        }
        Expression expression19 = expression18;
        Expression expression20 = (Expression) FieldKt.m123515e(this.keyboardType, env, "keyboard_type", rawData, f140263l1);
        if (expression20 == null) {
            expression20 = f140256i0;
        }
        Expression expression21 = expression20;
        DivLayoutProvider divLayoutProvider = (DivLayoutProvider) FieldKt.m123518h(this.layoutProvider, env, "layout_provider", rawData, f140265m1);
        Expression expression22 = (Expression) FieldKt.m123515e(this.letterSpacing, env, "letter_spacing", rawData, f140267n1);
        if (expression22 == null) {
            expression22 = f140258j0;
        }
        Expression expression23 = expression22;
        Expression expression24 = (Expression) FieldKt.m123515e(this.lineHeight, env, "line_height", rawData, f140269o1);
        DivEdgeInsets divEdgeInsets = (DivEdgeInsets) FieldKt.m123518h(this.margins, env, "margins", rawData, f140271p1);
        DivInputMask divInputMask = (DivInputMask) FieldKt.m123518h(this.mask, env, "mask", rawData, f140273q1);
        Expression expression25 = (Expression) FieldKt.m123515e(this.maxLength, env, "max_length", rawData, f140275r1);
        Expression expression26 = (Expression) FieldKt.m123515e(this.maxVisibleLines, env, "max_visible_lines", rawData, f140277s1);
        DivInput.NativeInterface nativeInterface = (DivInput.NativeInterface) FieldKt.m123518h(this.nativeInterface, env, "native_interface", rawData, f140279t1);
        DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) FieldKt.m123518h(this.paddings, env, "paddings", rawData, f140281u1);
        Expression expression27 = (Expression) FieldKt.m123515e(this.reuseId, env, "reuse_id", rawData, f140283v1);
        Expression expression28 = (Expression) FieldKt.m123515e(this.rowSpan, env, "row_span", rawData, f140285w1);
        Expression expression29 = (Expression) FieldKt.m123515e(this.selectAllOnFocus, env, "select_all_on_focus", rawData, f140287x1);
        if (expression29 == null) {
            expression29 = f140260k0;
        }
        Expression expression30 = expression29;
        List listM123520j4 = FieldKt.m123520j(this.selectedActions, env, "selected_actions", rawData, null, f140289y1, 8, null);
        Expression expression31 = (Expression) FieldKt.m123515e(this.textAlignmentHorizontal, env, "text_alignment_horizontal", rawData, f140291z1);
        if (expression31 == null) {
            expression31 = f140262l0;
        }
        Expression expression32 = expression31;
        Expression expression33 = (Expression) FieldKt.m123515e(this.textAlignmentVertical, env, "text_alignment_vertical", rawData, f140197A1);
        if (expression33 == null) {
            expression33 = f140264m0;
        }
        Expression expression34 = expression33;
        Expression expression35 = (Expression) FieldKt.m123515e(this.textColor, env, "text_color", rawData, f140199B1);
        if (expression35 == null) {
            expression35 = f140266n0;
        }
        Expression expression36 = expression35;
        String str2 = (String) FieldKt.m123512b(this.textVariable, env, "text_variable", rawData, f140201C1);
        List listM123520j5 = FieldKt.m123520j(this.tooltips, env, "tooltips", rawData, null, f140203D1, 8, null);
        DivTransform divTransform = (DivTransform) FieldKt.m123518h(this.transform, env, "transform", rawData, f140205E1);
        DivChangeTransition divChangeTransition = (DivChangeTransition) FieldKt.m123518h(this.transitionChange, env, "transition_change", rawData, f140207F1);
        DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) FieldKt.m123518h(this.transitionIn, env, "transition_in", rawData, f140209G1);
        DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) FieldKt.m123518h(this.transitionOut, env, "transition_out", rawData, f140211H1);
        List listM123517g = FieldKt.m123517g(this.transitionTriggers, env, "transition_triggers", rawData, f140224O0, f140213I1);
        List listM123520j6 = FieldKt.m123520j(this.validators, env, "validators", rawData, null, f140217K1, 8, null);
        List listM123520j7 = FieldKt.m123520j(this.variableTriggers, env, "variable_triggers", rawData, null, f140219L1, 8, null);
        List listM123520j8 = FieldKt.m123520j(this.variables, env, "variables", rawData, null, f140221M1, 8, null);
        Expression expression37 = (Expression) FieldKt.m123515e(this.visibility, env, "visibility", rawData, f140223N1);
        if (expression37 == null) {
            expression37 = f140268o0;
        }
        Expression expression38 = expression37;
        DivVisibilityAction divVisibilityAction = (DivVisibilityAction) FieldKt.m123518h(this.visibilityAction, env, "visibility_action", rawData, f140225O1);
        List listM123520j9 = FieldKt.m123520j(this.visibilityActions, env, "visibility_actions", rawData, null, f140227P1, 8, null);
        DivSize divSize3 = (DivSize) FieldKt.m123518h(this.width, env, "width", rawData, f140229Q1);
        if (divSize3 == null) {
            divSize3 = f140270p0;
        }
        return new DivInput(divAccessibility, expression, expression2, expression4, listM123520j, divBorder, expression5, listM123520j2, listM123520j3, divFocus, expression6, expression8, expression10, expression12, expression13, divSize2, expression14, expression16, expression17, str, expression19, expression21, divLayoutProvider, expression23, expression24, divEdgeInsets, divInputMask, expression25, expression26, nativeInterface, divEdgeInsets2, expression27, expression28, expression30, listM123520j4, expression32, expression34, expression36, str2, listM123520j5, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123517g, listM123520j6, listM123520j7, listM123520j8, expression38, divVisibilityAction, listM123520j9, divSize3);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "accessibility", this.accessibility);
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_horizontal", this.alignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivInputTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_vertical", this.alignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivInputTemplate$writeToJSON$2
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
        JsonTemplateParserKt.m123448f(jSONObject, "font_size_unit", this.fontSizeUnit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivInputTemplate$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivSizeUnit v2) {
                Intrinsics.m151744j(v2, "v");
                return DivSizeUnit.INSTANCE.m128120b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "font_weight", this.fontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivInputTemplate$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivFontWeight v2) {
                Intrinsics.m151744j(v2, "v");
                return DivFontWeight.INSTANCE.m125905b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "font_weight_value", this.fontWeightValue);
        JsonTemplateParserKt.m123451i(jSONObject, "height", this.height);
        JsonTemplateParserKt.m123448f(jSONObject, "highlight_color", this.highlightColor, ParsingConvertersKt.m123464b());
        JsonTemplateParserKt.m123448f(jSONObject, "hint_color", this.hintColor, ParsingConvertersKt.m123464b());
        JsonTemplateParserKt.m123447e(jSONObject, "hint_text", this.hintText);
        JsonTemplateParserKt.m123446d(jSONObject, "id", this.id, null, 4, null);
        JsonTemplateParserKt.m123447e(jSONObject, "is_enabled", this.isEnabled);
        JsonTemplateParserKt.m123448f(jSONObject, "keyboard_type", this.keyboardType, new Function1<DivInput.KeyboardType, String>() { // from class: com.yandex.div2.DivInputTemplate$writeToJSON$5
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivInput.KeyboardType v2) {
                Intrinsics.m151744j(v2, "v");
                return DivInput.KeyboardType.INSTANCE.m126840b(v2);
            }
        });
        JsonTemplateParserKt.m123451i(jSONObject, "layout_provider", this.layoutProvider);
        JsonTemplateParserKt.m123447e(jSONObject, "letter_spacing", this.letterSpacing);
        JsonTemplateParserKt.m123447e(jSONObject, "line_height", this.lineHeight);
        JsonTemplateParserKt.m123451i(jSONObject, "margins", this.margins);
        JsonTemplateParserKt.m123451i(jSONObject, "mask", this.mask);
        JsonTemplateParserKt.m123447e(jSONObject, "max_length", this.maxLength);
        JsonTemplateParserKt.m123447e(jSONObject, "max_visible_lines", this.maxVisibleLines);
        JsonTemplateParserKt.m123451i(jSONObject, "native_interface", this.nativeInterface);
        JsonTemplateParserKt.m123451i(jSONObject, "paddings", this.paddings);
        JsonTemplateParserKt.m123447e(jSONObject, "reuse_id", this.reuseId);
        JsonTemplateParserKt.m123447e(jSONObject, "row_span", this.rowSpan);
        JsonTemplateParserKt.m123447e(jSONObject, "select_all_on_focus", this.selectAllOnFocus);
        JsonTemplateParserKt.m123449g(jSONObject, "selected_actions", this.selectedActions);
        JsonTemplateParserKt.m123448f(jSONObject, "text_alignment_horizontal", this.textAlignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivInputTemplate$writeToJSON$6
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "text_alignment_vertical", this.textAlignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivInputTemplate$writeToJSON$7
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "text_color", this.textColor, ParsingConvertersKt.m123464b());
        JsonTemplateParserKt.m123446d(jSONObject, "text_variable", this.textVariable, null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "tooltips", this.tooltips);
        JsonTemplateParserKt.m123451i(jSONObject, "transform", this.transform);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_change", this.transitionChange);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_in", this.transitionIn);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_out", this.transitionOut);
        JsonTemplateParserKt.m123450h(jSONObject, "transition_triggers", this.transitionTriggers, new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivInputTemplate$writeToJSON$8
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "input", null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "validators", this.validators);
        JsonTemplateParserKt.m123449g(jSONObject, "variable_triggers", this.variableTriggers);
        JsonTemplateParserKt.m123449g(jSONObject, "variables", this.variables);
        JsonTemplateParserKt.m123448f(jSONObject, "visibility", this.visibility, new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivInputTemplate$writeToJSON$9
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
