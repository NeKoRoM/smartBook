package com.yandex.div2;

import android.net.Uri;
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
@Metadata(m150670d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 \u0083\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\b\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0015R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0015R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0015R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0015R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0015R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0015R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002030\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010\u0015R \u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0015R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u0002080\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0015R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020;0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010\u0015R \u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0015R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020A0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0015R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020D0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0015R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020D0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0015R \u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0015R \u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0015R \u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R \u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u0010\u0015R \u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u0015R \u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bT\u0010\u0015R\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020D0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bV\u0010\u0015R \u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bX\u0010\u0015R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020Z0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0015R\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020]0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b^\u0010\u0015R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020D0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b`\u0010\u0015R \u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020b0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010\u0015R\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bf\u0010\u0015R\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020h0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bi\u0010\u0015R\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020k0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bl\u0010\u0015R\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020k0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bn\u0010\u0015R \u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020p0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bq\u0010\u0015R \u0010u\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020s0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bt\u0010\u0015R \u0010x\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020v0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bw\u0010\u0015R \u0010{\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020y0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bz\u0010\u0015R\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020|0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b}\u0010\u0015R!\u0010\u0080\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020|0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010\u0015R\u001c\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u0002080\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u0015¨\u0006\u0088\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivTabsTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivTabs;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivTabsTemplate;ZLorg/json/JSONObject;)V", "rawData", "V", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivTabs;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivAccessibilityTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "accessibility", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "c", "alignmentVertical", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "alpha", "", "Lcom/yandex/div2/DivBackgroundTemplate;", "e", C23480G2.f163257g, "Lcom/yandex/div2/DivBorderTemplate;", "f", "border", "", "g", "columnSpan", "Lcom/yandex/div2/DivDisappearActionTemplate;", "h", "disappearActions", "i", "dynamicHeight", "Lcom/yandex/div2/DivExtensionTemplate;", "j", "extensions", "Lcom/yandex/div2/DivFocusTemplate;", CampaignEx.JSON_KEY_AD_K, "focus", "l", "hasSeparator", "Lcom/yandex/div2/DivSizeTemplate;", "m", "height", "", C13832nb.f102296q, "id", "Lcom/yandex/div2/DivTabsTemplate$ItemTemplate;", "o", "items", "Lcom/yandex/div2/DivLayoutProviderTemplate;", TtmlNode.TAG_P, "layoutProvider", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", CampaignEx.JSON_KEY_AD_Q, "margins", "r", "paddings", "s", "restrictParentScroll", "t", "reuseId", "rowSpan", "Lcom/yandex/div2/DivActionTemplate;", "v", "selectedActions", "w", "selectedTab", "", "x", "separatorColor", "y", "separatorPaddings", "z", "switchTabsByContentSwipeEnabled", "Lcom/yandex/div2/DivTabsTemplate$TabTitleDelimiterTemplate;", "A", "tabTitleDelimiter", "Lcom/yandex/div2/DivTabsTemplate$TabTitleStyleTemplate;", "B", "tabTitleStyle", "C", "titlePaddings", "Lcom/yandex/div2/DivTooltipTemplate;", "D", "tooltips", "Lcom/yandex/div2/DivTransformTemplate;", "E", "transform", "Lcom/yandex/div2/DivChangeTransitionTemplate;", "F", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransitionTemplate;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "transitionIn", "H", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "I", "transitionTriggers", "Lcom/yandex/div2/DivTriggerTemplate;", "J", "variableTriggers", "Lcom/yandex/div2/DivVariableTemplate;", "K", "variables", "Lcom/yandex/div2/DivVisibility;", "L", "visibility", "Lcom/yandex/div2/DivVisibilityActionTemplate;", "M", "visibilityAction", "N", "visibilityActions", "O", "width", "P", "Companion", "ItemTemplate", "TabTitleDelimiterTemplate", "TabTitleStyleTemplate", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivTabsTemplate implements JSONSerializable, JsonTemplate<DivTabs> {

    /* JADX INFO: renamed from: A0 */
    private static final Function3 f142766A0;

    /* JADX INFO: renamed from: B0 */
    private static final Function3 f142767B0;

    /* JADX INFO: renamed from: C0 */
    private static final Function3 f142768C0;

    /* JADX INFO: renamed from: D0 */
    private static final Function3 f142769D0;

    /* JADX INFO: renamed from: E0 */
    private static final Function3 f142770E0;

    /* JADX INFO: renamed from: F0 */
    private static final Function3 f142771F0;

    /* JADX INFO: renamed from: G0 */
    private static final Function3 f142772G0;

    /* JADX INFO: renamed from: H0 */
    private static final Function3 f142773H0;

    /* JADX INFO: renamed from: I0 */
    private static final Function3 f142774I0;

    /* JADX INFO: renamed from: J0 */
    private static final Function3 f142775J0;

    /* JADX INFO: renamed from: K0 */
    private static final Function3 f142776K0;

    /* JADX INFO: renamed from: L0 */
    private static final Function3 f142777L0;

    /* JADX INFO: renamed from: M0 */
    private static final Function3 f142778M0;

    /* JADX INFO: renamed from: N0 */
    private static final Function3 f142779N0;

    /* JADX INFO: renamed from: O0 */
    private static final Function3 f142780O0;

    /* JADX INFO: renamed from: P0 */
    private static final Function3 f142782P0;

    /* JADX INFO: renamed from: Q */
    private static final Expression f142783Q;

    /* JADX INFO: renamed from: Q0 */
    private static final Function3 f142784Q0;

    /* JADX INFO: renamed from: R */
    private static final Expression f142785R;

    /* JADX INFO: renamed from: R0 */
    private static final Function3 f142786R0;

    /* JADX INFO: renamed from: S */
    private static final Expression f142787S;

    /* JADX INFO: renamed from: S0 */
    private static final Function3 f142788S0;

    /* JADX INFO: renamed from: T */
    private static final DivSize.WrapContent f142789T;

    /* JADX INFO: renamed from: T0 */
    private static final Function3 f142790T0;

    /* JADX INFO: renamed from: U */
    private static final Expression f142791U;

    /* JADX INFO: renamed from: U0 */
    private static final Function3 f142792U0;

    /* JADX INFO: renamed from: V */
    private static final Expression f142793V;

    /* JADX INFO: renamed from: V0 */
    private static final Function3 f142794V0;

    /* JADX INFO: renamed from: W */
    private static final Expression f142795W;

    /* JADX INFO: renamed from: W0 */
    private static final Function3 f142796W0;

    /* JADX INFO: renamed from: X */
    private static final DivEdgeInsets f142797X;

    /* JADX INFO: renamed from: X0 */
    private static final Function3 f142798X0;

    /* JADX INFO: renamed from: Y */
    private static final Expression f142799Y;

    /* JADX INFO: renamed from: Y0 */
    private static final Function3 f142800Y0;

    /* JADX INFO: renamed from: Z */
    private static final DivEdgeInsets f142801Z;

    /* JADX INFO: renamed from: Z0 */
    private static final Function3 f142802Z0;

    /* JADX INFO: renamed from: a0 */
    private static final Expression f142803a0;

    /* JADX INFO: renamed from: a1 */
    private static final Function3 f142804a1;

    /* JADX INFO: renamed from: b0 */
    private static final DivSize.MatchParent f142805b0;

    /* JADX INFO: renamed from: b1 */
    private static final Function3 f142806b1;

    /* JADX INFO: renamed from: c0 */
    private static final TypeHelper f142807c0;

    /* JADX INFO: renamed from: c1 */
    private static final Function3 f142808c1;

    /* JADX INFO: renamed from: d0 */
    private static final TypeHelper f142809d0;

    /* JADX INFO: renamed from: d1 */
    private static final Function3 f142810d1;

    /* JADX INFO: renamed from: e0 */
    private static final TypeHelper f142811e0;

    /* JADX INFO: renamed from: e1 */
    private static final Function3 f142812e1;

    /* JADX INFO: renamed from: f0 */
    private static final ValueValidator f142813f0;

    /* JADX INFO: renamed from: f1 */
    private static final Function3 f142814f1;

    /* JADX INFO: renamed from: g0 */
    private static final ValueValidator f142815g0;

    /* JADX INFO: renamed from: g1 */
    private static final Function3 f142816g1;

    /* JADX INFO: renamed from: h0 */
    private static final ValueValidator f142817h0;

    /* JADX INFO: renamed from: h1 */
    private static final Function2 f142818h1;

    /* JADX INFO: renamed from: i0 */
    private static final ValueValidator f142819i0;

    /* JADX INFO: renamed from: j0 */
    private static final ListValidator f142820j0;

    /* JADX INFO: renamed from: k0 */
    private static final ListValidator f142821k0;

    /* JADX INFO: renamed from: l0 */
    private static final ValueValidator f142822l0;

    /* JADX INFO: renamed from: m0 */
    private static final ValueValidator f142823m0;

    /* JADX INFO: renamed from: n0 */
    private static final ValueValidator f142824n0;

    /* JADX INFO: renamed from: o0 */
    private static final ValueValidator f142825o0;

    /* JADX INFO: renamed from: p0 */
    private static final ListValidator f142826p0;

    /* JADX INFO: renamed from: q0 */
    private static final ListValidator f142827q0;

    /* JADX INFO: renamed from: r0 */
    private static final Function3 f142828r0;

    /* JADX INFO: renamed from: s0 */
    private static final Function3 f142829s0;

    /* JADX INFO: renamed from: t0 */
    private static final Function3 f142830t0;

    /* JADX INFO: renamed from: u0 */
    private static final Function3 f142831u0;

    /* JADX INFO: renamed from: v0 */
    private static final Function3 f142832v0;

    /* JADX INFO: renamed from: w0 */
    private static final Function3 f142833w0;

    /* JADX INFO: renamed from: x0 */
    private static final Function3 f142834x0;

    /* JADX INFO: renamed from: y0 */
    private static final Function3 f142835y0;

    /* JADX INFO: renamed from: z0 */
    private static final Function3 f142836z0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Field tabTitleDelimiter;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Field tabTitleStyle;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Field titlePaddings;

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
    public final Field columnSpan;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Field disappearActions;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Field dynamicHeight;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Field extensions;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Field focus;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Field hasSeparator;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Field height;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Field id;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Field items;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Field layoutProvider;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Field margins;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Field paddings;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Field restrictParentScroll;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Field reuseId;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Field rowSpan;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Field selectedActions;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Field selectedTab;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Field separatorColor;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Field separatorPaddings;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Field switchTabsByContentSwipeEnabled;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u001d2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001eB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div2/DivTabsTemplate$ItemTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivTabs$Item;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivTabsTemplate$ItemTemplate;ZLorg/json/JSONObject;)V", "rawData", "c", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivTabs$Item;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", TtmlNode.TAG_DIV, "Lcom/yandex/div/json/expressions/Expression;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "title", "Lcom/yandex/div2/DivActionTemplate;", "titleClickAction", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class ItemTemplate implements JSONSerializable, JsonTemplate<DivTabs.Item> {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: e */
        private static final Function3 f142925e = new Function3<String, JSONObject, ParsingEnvironment, Div>() { // from class: com.yandex.div2.DivTabsTemplate$ItemTemplate$Companion$DIV_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Div invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Object objM123381s = JsonParser.m123381s(json, key, Div.INSTANCE.m124533b(), env.getLogger(), env);
                Intrinsics.m151743i(objM123381s, "read(json, key, Div.CREATOR, env.logger, env)");
                return (Div) objM123381s;
            }
        };

        /* JADX INFO: renamed from: f */
        private static final Function3 f142926f = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivTabsTemplate$ItemTemplate$Companion$TITLE_READER$1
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

        /* JADX INFO: renamed from: g */
        private static final Function3 f142927g = new Function3<String, JSONObject, ParsingEnvironment, DivAction>() { // from class: com.yandex.div2.DivTabsTemplate$ItemTemplate$Companion$TITLE_CLICK_ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAction) JsonParser.m123345C(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };

        /* JADX INFO: renamed from: h */
        private static final Function2 f142928h = new Function2<ParsingEnvironment, JSONObject, ItemTemplate>() { // from class: com.yandex.div2.DivTabsTemplate$ItemTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTabsTemplate.ItemTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivTabsTemplate.ItemTemplate(env, null, false, it, 6, null);
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field div;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Field title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Field titleClickAction;

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div2/DivTabsTemplate$ItemTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivTabsTemplate$ItemTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function2 m128747a() {
                return ItemTemplate.f142928h;
            }
        }

        public ItemTemplate(ParsingEnvironment env, ItemTemplate itemTemplate, boolean z2, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Field fieldM123424h = JsonTemplateParser.m123424h(json, TtmlNode.TAG_DIV, z2, itemTemplate != null ? itemTemplate.div : null, DivTemplate.INSTANCE.m128843a(), logger, env);
            Intrinsics.m151743i(fieldM123424h, "readField(json, \"div\", t…ate.CREATOR, logger, env)");
            this.div = fieldM123424h;
            Field fieldM123426j = JsonTemplateParser.m123426j(json, "title", z2, itemTemplate != null ? itemTemplate.title : null, logger, env, TypeHelpersKt.f135653c);
            Intrinsics.m151743i(fieldM123426j, "readFieldWithExpression(… env, TYPE_HELPER_STRING)");
            this.title = fieldM123426j;
            Field fieldM123435s = JsonTemplateParser.m123435s(json, "title_click_action", z2, itemTemplate != null ? itemTemplate.titleClickAction : null, DivActionTemplate.INSTANCE.m124736a(), logger, env);
            Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.titleClickAction = fieldM123435s;
        }

        public /* synthetic */ ItemTemplate(ParsingEnvironment parsingEnvironment, ItemTemplate itemTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(parsingEnvironment, (i3 & 2) != 0 ? null : itemTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
        }

        @Override // com.yandex.div.json.JsonTemplate
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public DivTabs.Item mo124140a(ParsingEnvironment env, JSONObject rawData) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(rawData, "rawData");
            return new DivTabs.Item((Div) FieldKt.m123521k(this.div, env, TtmlNode.TAG_DIV, rawData, f142925e), (Expression) FieldKt.m123512b(this.title, env, "title", rawData, f142926f), (DivAction) FieldKt.m123518h(this.titleClickAction, env, "title_click_action", rawData, f142927g));
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonTemplateParserKt.m123451i(jSONObject, TtmlNode.TAG_DIV, this.div);
            JsonTemplateParserKt.m123447e(jSONObject, "title", this.title);
            JsonTemplateParserKt.m123451i(jSONObject, "title_click_action", this.titleClickAction);
            return jSONObject;
        }
    }

    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u001d2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001eB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015¨\u0006\u001f"}, m150671d2 = {"Lcom/yandex/div2/DivTabsTemplate$TabTitleDelimiterTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivTabs$TabTitleDelimiter;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivTabsTemplate$TabTitleDelimiterTemplate;ZLorg/json/JSONObject;)V", "rawData", "e", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivTabs$TabTitleDelimiter;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivFixedSizeTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "height", "Lcom/yandex/div/json/expressions/Expression;", "Landroid/net/Uri;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "imageUrl", "c", "width", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class TabTitleDelimiterTemplate implements JSONSerializable, JsonTemplate<DivTabs.TabTitleDelimiter> {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: e */
        private static final DivFixedSize f142937e;

        /* JADX INFO: renamed from: f */
        private static final DivFixedSize f142938f;

        /* JADX INFO: renamed from: g */
        private static final Function3 f142939g;

        /* JADX INFO: renamed from: h */
        private static final Function3 f142940h;

        /* JADX INFO: renamed from: i */
        private static final Function3 f142941i;

        /* JADX INFO: renamed from: j */
        private static final Function2 f142942j;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field height;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Field imageUrl;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Field width;

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div2/DivTabsTemplate$TabTitleDelimiterTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivTabsTemplate$TabTitleDelimiterTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div2/DivFixedSize;", "HEIGHT_DEFAULT_VALUE", "Lcom/yandex/div2/DivFixedSize;", "WIDTH_DEFAULT_VALUE", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function2 m128756a() {
                return TabTitleDelimiterTemplate.f142942j;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        static {
            Expression.Companion companion = Expression.INSTANCE;
            int i3 = 1;
            f142937e = new DivFixedSize(null == true ? 1 : 0, companion.m124188a(12L), i3, null == true ? 1 : 0);
            f142938f = new DivFixedSize(null == true ? 1 : 0, companion.m124188a(12L), i3, null == true ? 1 : 0);
            f142939g = new Function3<String, JSONObject, ParsingEnvironment, DivFixedSize>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleDelimiterTemplate$Companion$HEIGHT_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivFixedSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, key, DivFixedSize.INSTANCE.m125855b(), env.getLogger(), env);
                    return divFixedSize == null ? DivTabsTemplate.TabTitleDelimiterTemplate.f142937e : divFixedSize;
                }
            };
            f142940h = new Function3<String, JSONObject, ParsingEnvironment, Expression<Uri>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleDelimiterTemplate$Companion$IMAGE_URL_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123385w = JsonParser.m123385w(json, key, ParsingConvertersKt.m123468f(), env.getLogger(), env, TypeHelpersKt.f135655e);
                    Intrinsics.m151743i(expressionM123385w, "readExpression(json, key…er, env, TYPE_HELPER_URI)");
                    return expressionM123385w;
                }
            };
            f142941i = new Function3<String, JSONObject, ParsingEnvironment, DivFixedSize>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleDelimiterTemplate$Companion$WIDTH_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivFixedSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, key, DivFixedSize.INSTANCE.m125855b(), env.getLogger(), env);
                    return divFixedSize == null ? DivTabsTemplate.TabTitleDelimiterTemplate.f142938f : divFixedSize;
                }
            };
            f142942j = new Function2<ParsingEnvironment, JSONObject, TabTitleDelimiterTemplate>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleDelimiterTemplate$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivTabsTemplate.TabTitleDelimiterTemplate invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return new DivTabsTemplate.TabTitleDelimiterTemplate(env, null, false, it, 6, null);
                }
            };
        }

        public TabTitleDelimiterTemplate(ParsingEnvironment env, TabTitleDelimiterTemplate tabTitleDelimiterTemplate, boolean z2, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Field field = tabTitleDelimiterTemplate != null ? tabTitleDelimiterTemplate.height : null;
            DivFixedSizeTemplate.Companion companion = DivFixedSizeTemplate.INSTANCE;
            Field fieldM123435s = JsonTemplateParser.m123435s(json, "height", z2, field, companion.m125868a(), logger, env);
            Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.height = fieldM123435s;
            Field fieldM123428l = JsonTemplateParser.m123428l(json, CampaignEx.JSON_KEY_IMAGE_URL, z2, tabTitleDelimiterTemplate != null ? tabTitleDelimiterTemplate.imageUrl : null, ParsingConvertersKt.m123468f(), logger, env, TypeHelpersKt.f135655e);
            Intrinsics.m151743i(fieldM123428l, "readFieldWithExpression(…er, env, TYPE_HELPER_URI)");
            this.imageUrl = fieldM123428l;
            Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "width", z2, tabTitleDelimiterTemplate != null ? tabTitleDelimiterTemplate.width : null, companion.m125868a(), logger, env);
            Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.width = fieldM123435s2;
        }

        public /* synthetic */ TabTitleDelimiterTemplate(ParsingEnvironment parsingEnvironment, TabTitleDelimiterTemplate tabTitleDelimiterTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(parsingEnvironment, (i3 & 2) != 0 ? null : tabTitleDelimiterTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
        }

        @Override // com.yandex.div.json.JsonTemplate
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public DivTabs.TabTitleDelimiter mo124140a(ParsingEnvironment env, JSONObject rawData) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(rawData, "rawData");
            DivFixedSize divFixedSize = (DivFixedSize) FieldKt.m123518h(this.height, env, "height", rawData, f142939g);
            if (divFixedSize == null) {
                divFixedSize = f142937e;
            }
            Expression expression = (Expression) FieldKt.m123512b(this.imageUrl, env, CampaignEx.JSON_KEY_IMAGE_URL, rawData, f142940h);
            DivFixedSize divFixedSize2 = (DivFixedSize) FieldKt.m123518h(this.width, env, "width", rawData, f142941i);
            if (divFixedSize2 == null) {
                divFixedSize2 = f142938f;
            }
            return new DivTabs.TabTitleDelimiter(divFixedSize, expression, divFixedSize2);
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonTemplateParserKt.m123451i(jSONObject, "height", this.height);
            JsonTemplateParserKt.m123448f(jSONObject, CampaignEx.JSON_KEY_IMAGE_URL, this.imageUrl, ParsingConvertersKt.m123469g());
            JsonTemplateParserKt.m123451i(jSONObject, "width", this.width);
            return jSONObject;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 B2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001CB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0016R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0016R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0016R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0016R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0016R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0016R \u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0016R \u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0016R \u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010\u0016R \u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0016R \u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010\u0016R \u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0016R \u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0016R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020?0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b@\u0010\u0016¨\u0006D"}, m150671d2 = {"Lcom/yandex/div2/DivTabsTemplate$TabTitleStyleTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivTabs$TabTitleStyle;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivTabsTemplate$TabTitleStyleTemplate;ZLorg/json/JSONObject;)V", "rawData", "S", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivTabs$TabTitleStyle;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", "activeBackgroundColor", "Lcom/yandex/div2/DivFontWeight;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "activeFontWeight", "c", "activeTextColor", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "animationDuration", "Lcom/yandex/div2/DivTabs$TabTitleStyle$AnimationType;", "e", "animationType", "f", "cornerRadius", "Lcom/yandex/div2/DivCornersRadiusTemplate;", "g", "cornersRadius", "", "h", TtmlNode.ATTR_TTS_FONT_FAMILY, "i", TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/yandex/div2/DivSizeUnit;", "j", "fontSizeUnit", CampaignEx.JSON_KEY_AD_K, TtmlNode.ATTR_TTS_FONT_WEIGHT, "l", "inactiveBackgroundColor", "m", "inactiveFontWeight", C13832nb.f102296q, "inactiveTextColor", "o", "itemSpacing", "", TtmlNode.TAG_P, "letterSpacing", CampaignEx.JSON_KEY_AD_Q, "lineHeight", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", "r", "paddings", "s", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class TabTitleStyleTemplate implements JSONSerializable, JsonTemplate<DivTabs.TabTitleStyle> {

        /* JADX INFO: renamed from: A */
        private static final Expression f142950A;

        /* JADX INFO: renamed from: B */
        private static final Expression f142951B;

        /* JADX INFO: renamed from: C */
        private static final Expression f142952C;

        /* JADX INFO: renamed from: D */
        private static final DivEdgeInsets f142953D;

        /* JADX INFO: renamed from: E */
        private static final TypeHelper f142954E;

        /* JADX INFO: renamed from: F */
        private static final TypeHelper f142955F;

        /* JADX INFO: renamed from: G */
        private static final TypeHelper f142956G;

        /* JADX INFO: renamed from: H */
        private static final TypeHelper f142957H;

        /* JADX INFO: renamed from: I */
        private static final TypeHelper f142958I;

        /* JADX INFO: renamed from: J */
        private static final ValueValidator f142959J;

        /* JADX INFO: renamed from: K */
        private static final ValueValidator f142960K;

        /* JADX INFO: renamed from: L */
        private static final ValueValidator f142961L;

        /* JADX INFO: renamed from: M */
        private static final ValueValidator f142962M;

        /* JADX INFO: renamed from: N */
        private static final ValueValidator f142963N;

        /* JADX INFO: renamed from: O */
        private static final ValueValidator f142964O;

        /* JADX INFO: renamed from: P */
        private static final ValueValidator f142965P;

        /* JADX INFO: renamed from: Q */
        private static final ValueValidator f142966Q;

        /* JADX INFO: renamed from: R */
        private static final ValueValidator f142967R;

        /* JADX INFO: renamed from: S */
        private static final ValueValidator f142968S;

        /* JADX INFO: renamed from: T */
        private static final Function3 f142969T;

        /* JADX INFO: renamed from: U */
        private static final Function3 f142970U;

        /* JADX INFO: renamed from: V */
        private static final Function3 f142971V;

        /* JADX INFO: renamed from: W */
        private static final Function3 f142972W;

        /* JADX INFO: renamed from: X */
        private static final Function3 f142973X;

        /* JADX INFO: renamed from: Y */
        private static final Function3 f142974Y;

        /* JADX INFO: renamed from: Z */
        private static final Function3 f142975Z;

        /* JADX INFO: renamed from: a0 */
        private static final Function3 f142976a0;

        /* JADX INFO: renamed from: b0 */
        private static final Function3 f142977b0;

        /* JADX INFO: renamed from: c0 */
        private static final Function3 f142978c0;

        /* JADX INFO: renamed from: d0 */
        private static final Function3 f142979d0;

        /* JADX INFO: renamed from: e0 */
        private static final Function3 f142980e0;

        /* JADX INFO: renamed from: f0 */
        private static final Function3 f142981f0;

        /* JADX INFO: renamed from: g0 */
        private static final Function3 f142982g0;

        /* JADX INFO: renamed from: h0 */
        private static final Function3 f142983h0;

        /* JADX INFO: renamed from: i0 */
        private static final Function3 f142984i0;

        /* JADX INFO: renamed from: j0 */
        private static final Function3 f142985j0;

        /* JADX INFO: renamed from: k0 */
        private static final Function3 f142986k0;

        /* JADX INFO: renamed from: l0 */
        private static final Function2 f142987l0;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: t */
        private static final Expression f142989t;

        /* JADX INFO: renamed from: u */
        private static final Expression f142990u;

        /* JADX INFO: renamed from: v */
        private static final Expression f142991v;

        /* JADX INFO: renamed from: w */
        private static final Expression f142992w;

        /* JADX INFO: renamed from: x */
        private static final Expression f142993x;

        /* JADX INFO: renamed from: y */
        private static final Expression f142994y;

        /* JADX INFO: renamed from: z */
        private static final Expression f142995z;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field activeBackgroundColor;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Field activeFontWeight;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Field activeTextColor;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Field animationDuration;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Field animationType;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Field cornerRadius;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Field cornersRadius;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Field fontFamily;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Field fontSize;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Field fontSizeUnit;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Field fontWeight;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final Field inactiveBackgroundColor;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final Field inactiveFontWeight;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final Field inactiveTextColor;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final Field itemSpacing;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final Field letterSpacing;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final Field lineHeight;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public final Field paddings;

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u000fR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u000fR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u000fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u000fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u000fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0015R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0015R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u000fR\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0015R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0015R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020 0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00170-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010/R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u001d0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020 0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010/R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020 0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/¨\u00064"}, m150671d2 = {"Lcom/yandex/div2/DivTabsTemplate$TabTitleStyleTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivTabsTemplate$TabTitleStyleTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/json/expressions/Expression;", "", "ACTIVE_BACKGROUND_COLOR_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "ACTIVE_TEXT_COLOR_DEFAULT_VALUE", "", "ANIMATION_DURATION_DEFAULT_VALUE", "Lcom/yandex/div/internal/parser/ValueValidator;", "ANIMATION_DURATION_TEMPLATE_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "ANIMATION_DURATION_VALIDATOR", "Lcom/yandex/div2/DivTabs$TabTitleStyle$AnimationType;", "ANIMATION_TYPE_DEFAULT_VALUE", "CORNER_RADIUS_TEMPLATE_VALIDATOR", "CORNER_RADIUS_VALIDATOR", "FONT_SIZE_DEFAULT_VALUE", "FONT_SIZE_TEMPLATE_VALIDATOR", "Lcom/yandex/div2/DivSizeUnit;", "FONT_SIZE_UNIT_DEFAULT_VALUE", "FONT_SIZE_VALIDATOR", "Lcom/yandex/div2/DivFontWeight;", "FONT_WEIGHT_DEFAULT_VALUE", "INACTIVE_TEXT_COLOR_DEFAULT_VALUE", "ITEM_SPACING_DEFAULT_VALUE", "ITEM_SPACING_TEMPLATE_VALIDATOR", "ITEM_SPACING_VALIDATOR", "", "LETTER_SPACING_DEFAULT_VALUE", "LINE_HEIGHT_TEMPLATE_VALIDATOR", "LINE_HEIGHT_VALIDATOR", "Lcom/yandex/div2/DivEdgeInsets;", "PADDINGS_DEFAULT_VALUE", "Lcom/yandex/div2/DivEdgeInsets;", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_ACTIVE_FONT_WEIGHT", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_ANIMATION_TYPE", "TYPE_HELPER_FONT_SIZE_UNIT", "TYPE_HELPER_FONT_WEIGHT", "TYPE_HELPER_INACTIVE_FONT_WEIGHT", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function2 m128804a() {
                return TabTitleStyleTemplate.f142987l0;
            }
        }

        static {
            Expression.Companion companion = Expression.INSTANCE;
            f142989t = companion.m124188a(-9120);
            f142990u = companion.m124188a(-872415232);
            f142991v = companion.m124188a(300L);
            f142992w = companion.m124188a(DivTabs.TabTitleStyle.AnimationType.SLIDE);
            f142993x = companion.m124188a(12L);
            f142994y = companion.m124188a(DivSizeUnit.SP);
            f142995z = companion.m124188a(DivFontWeight.REGULAR);
            f142950A = companion.m124188a(Integer.MIN_VALUE);
            f142951B = companion.m124188a(0L);
            f142952C = companion.m124188a(Double.valueOf(0.0d));
            f142953D = new DivEdgeInsets(companion.m124188a(6L), null, companion.m124188a(8L), companion.m124188a(8L), null, companion.m124188a(6L), null, 82, null);
            TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
            f142954E = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$TYPE_HELPER_ACTIVE_FONT_WEIGHT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivFontWeight);
                }
            });
            f142955F = companion2.m123481a(ArraysKt.m150994p0(DivTabs.TabTitleStyle.AnimationType.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$TYPE_HELPER_ANIMATION_TYPE$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivTabs.TabTitleStyle.AnimationType);
                }
            });
            f142956G = companion2.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$TYPE_HELPER_FONT_SIZE_UNIT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivSizeUnit);
                }
            });
            f142957H = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$TYPE_HELPER_FONT_WEIGHT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivFontWeight);
                }
            });
            f142958I = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$TYPE_HELPER_INACTIVE_FONT_WEIGHT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivFontWeight);
                }
            });
            f142959J = new ValueValidator() { // from class: com.yandex.div2.jf
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabsTemplate.TabTitleStyleTemplate.m128789l(((Long) obj).longValue());
                }
            };
            f142960K = new ValueValidator() { // from class: com.yandex.div2.kf
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabsTemplate.TabTitleStyleTemplate.m128790m(((Long) obj).longValue());
                }
            };
            f142961L = new ValueValidator() { // from class: com.yandex.div2.lf
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabsTemplate.TabTitleStyleTemplate.m128791n(((Long) obj).longValue());
                }
            };
            f142962M = new ValueValidator() { // from class: com.yandex.div2.mf
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabsTemplate.TabTitleStyleTemplate.m128792o(((Long) obj).longValue());
                }
            };
            f142963N = new ValueValidator() { // from class: com.yandex.div2.nf
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabsTemplate.TabTitleStyleTemplate.m128793p(((Long) obj).longValue());
                }
            };
            f142964O = new ValueValidator() { // from class: com.yandex.div2.of
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabsTemplate.TabTitleStyleTemplate.m128794q(((Long) obj).longValue());
                }
            };
            f142965P = new ValueValidator() { // from class: com.yandex.div2.pf
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabsTemplate.TabTitleStyleTemplate.m128795r(((Long) obj).longValue());
                }
            };
            f142966Q = new ValueValidator() { // from class: com.yandex.div2.qf
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabsTemplate.TabTitleStyleTemplate.m128796s(((Long) obj).longValue());
                }
            };
            f142967R = new ValueValidator() { // from class: com.yandex.div2.rf
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabsTemplate.TabTitleStyleTemplate.m128797t(((Long) obj).longValue());
                }
            };
            f142968S = new ValueValidator() { // from class: com.yandex.div2.sf
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTabsTemplate.TabTitleStyleTemplate.m128798v(((Long) obj).longValue());
                }
            };
            f142969T = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$ACTIVE_BACKGROUND_COLOR_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, DivTabsTemplate.TabTitleStyleTemplate.f142989t, TypeHelpersKt.f135656f);
                    return expressionM123356N == null ? DivTabsTemplate.TabTitleStyleTemplate.f142989t : expressionM123356N;
                }
            };
            f142970U = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivFontWeight>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$ACTIVE_FONT_WEIGHT_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123355M(json, key, DivFontWeight.INSTANCE.m125904a(), env.getLogger(), env, DivTabsTemplate.TabTitleStyleTemplate.f142954E);
                }
            };
            f142971V = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$ACTIVE_TEXT_COLOR_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, DivTabsTemplate.TabTitleStyleTemplate.f142990u, TypeHelpersKt.f135656f);
                    return expressionM123356N == null ? DivTabsTemplate.TabTitleStyleTemplate.f142990u : expressionM123356N;
                }
            };
            f142972W = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$ANIMATION_DURATION_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivTabsTemplate.TabTitleStyleTemplate.f142960K, env.getLogger(), env, DivTabsTemplate.TabTitleStyleTemplate.f142991v, TypeHelpersKt.f135652b);
                    return expressionM123354L == null ? DivTabsTemplate.TabTitleStyleTemplate.f142991v : expressionM123354L;
                }
            };
            f142973X = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivTabs.TabTitleStyle.AnimationType>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$ANIMATION_TYPE_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, DivTabs.TabTitleStyle.AnimationType.INSTANCE.m128633a(), env.getLogger(), env, DivTabsTemplate.TabTitleStyleTemplate.f142992w, DivTabsTemplate.TabTitleStyleTemplate.f142955F);
                    return expressionM123356N == null ? DivTabsTemplate.TabTitleStyleTemplate.f142992w : expressionM123356N;
                }
            };
            f142974Y = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$CORNER_RADIUS_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTabsTemplate.TabTitleStyleTemplate.f142962M, env.getLogger(), env, TypeHelpersKt.f135652b);
                }
            };
            f142975Z = new Function3<String, JSONObject, ParsingEnvironment, DivCornersRadius>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$CORNERS_RADIUS_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivCornersRadius invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return (DivCornersRadius) JsonParser.m123345C(json, key, DivCornersRadius.INSTANCE.m125325b(), env.getLogger(), env);
                }
            };
            f142976a0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$FONT_FAMILY_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
                }
            };
            f142977b0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$FONT_SIZE_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivTabsTemplate.TabTitleStyleTemplate.f142964O, env.getLogger(), env, DivTabsTemplate.TabTitleStyleTemplate.f142993x, TypeHelpersKt.f135652b);
                    return expressionM123354L == null ? DivTabsTemplate.TabTitleStyleTemplate.f142993x : expressionM123354L;
                }
            };
            f142978c0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivSizeUnit>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$FONT_SIZE_UNIT_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, DivSizeUnit.INSTANCE.m128119a(), env.getLogger(), env, DivTabsTemplate.TabTitleStyleTemplate.f142994y, DivTabsTemplate.TabTitleStyleTemplate.f142956G);
                    return expressionM123356N == null ? DivTabsTemplate.TabTitleStyleTemplate.f142994y : expressionM123356N;
                }
            };
            f142979d0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivFontWeight>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$FONT_WEIGHT_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, DivFontWeight.INSTANCE.m125904a(), env.getLogger(), env, DivTabsTemplate.TabTitleStyleTemplate.f142995z, DivTabsTemplate.TabTitleStyleTemplate.f142957H);
                    return expressionM123356N == null ? DivTabsTemplate.TabTitleStyleTemplate.f142995z : expressionM123356N;
                }
            };
            f142980e0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$INACTIVE_BACKGROUND_COLOR_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123355M(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, TypeHelpersKt.f135656f);
                }
            };
            f142981f0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivFontWeight>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$INACTIVE_FONT_WEIGHT_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123355M(json, key, DivFontWeight.INSTANCE.m125904a(), env.getLogger(), env, DivTabsTemplate.TabTitleStyleTemplate.f142958I);
                }
            };
            f142982g0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$INACTIVE_TEXT_COLOR_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, DivTabsTemplate.TabTitleStyleTemplate.f142950A, TypeHelpersKt.f135656f);
                    return expressionM123356N == null ? DivTabsTemplate.TabTitleStyleTemplate.f142950A : expressionM123356N;
                }
            };
            f142983h0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$ITEM_SPACING_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivTabsTemplate.TabTitleStyleTemplate.f142966Q, env.getLogger(), env, DivTabsTemplate.TabTitleStyleTemplate.f142951B, TypeHelpersKt.f135652b);
                    return expressionM123354L == null ? DivTabsTemplate.TabTitleStyleTemplate.f142951B : expressionM123354L;
                }
            };
            f142984i0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$LETTER_SPACING_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123465c(), env.getLogger(), env, DivTabsTemplate.TabTitleStyleTemplate.f142952C, TypeHelpersKt.f135654d);
                    return expressionM123356N == null ? DivTabsTemplate.TabTitleStyleTemplate.f142952C : expressionM123356N;
                }
            };
            f142985j0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$LINE_HEIGHT_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTabsTemplate.TabTitleStyleTemplate.f142968S, env.getLogger(), env, TypeHelpersKt.f135652b);
                }
            };
            f142986k0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$PADDINGS_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
                    return divEdgeInsets == null ? DivTabsTemplate.TabTitleStyleTemplate.f142953D : divEdgeInsets;
                }
            };
            f142987l0 = new Function2<ParsingEnvironment, JSONObject, TabTitleStyleTemplate>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivTabsTemplate.TabTitleStyleTemplate invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return new DivTabsTemplate.TabTitleStyleTemplate(env, null, false, it, 6, null);
                }
            };
        }

        public TabTitleStyleTemplate(ParsingEnvironment env, TabTitleStyleTemplate tabTitleStyleTemplate, boolean z2, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Field field = tabTitleStyleTemplate != null ? tabTitleStyleTemplate.activeBackgroundColor : null;
            Function1 function1M123467e = ParsingConvertersKt.m123467e();
            TypeHelper typeHelper = TypeHelpersKt.f135656f;
            Field fieldM123439w = JsonTemplateParser.m123439w(json, "active_background_color", z2, field, function1M123467e, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
            this.activeBackgroundColor = fieldM123439w;
            Field field2 = tabTitleStyleTemplate != null ? tabTitleStyleTemplate.activeFontWeight : null;
            DivFontWeight.Companion companion = DivFontWeight.INSTANCE;
            Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "active_font_weight", z2, field2, companion.m125904a(), logger, env, f142954E);
            Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…ELPER_ACTIVE_FONT_WEIGHT)");
            this.activeFontWeight = fieldM123439w2;
            Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "active_text_color", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.activeTextColor : null, ParsingConvertersKt.m123467e(), logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
            this.activeTextColor = fieldM123439w3;
            Field field3 = tabTitleStyleTemplate != null ? tabTitleStyleTemplate.animationDuration : null;
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator = f142959J;
            TypeHelper typeHelper2 = TypeHelpersKt.f135652b;
            Field fieldM123438v = JsonTemplateParser.m123438v(json, "animation_duration", z2, field3, function1M123466d, valueValidator, logger, env, typeHelper2);
            Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
            this.animationDuration = fieldM123438v;
            Field fieldM123439w4 = JsonTemplateParser.m123439w(json, "animation_type", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.animationType : null, DivTabs.TabTitleStyle.AnimationType.INSTANCE.m128633a(), logger, env, f142955F);
            Intrinsics.m151743i(fieldM123439w4, "readOptionalFieldWithExp…PE_HELPER_ANIMATION_TYPE)");
            this.animationType = fieldM123439w4;
            Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "corner_radius", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.cornerRadius : null, ParsingConvertersKt.m123466d(), f142961L, logger, env, typeHelper2);
            Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
            this.cornerRadius = fieldM123438v2;
            Field fieldM123435s = JsonTemplateParser.m123435s(json, "corners_radius", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.cornersRadius : null, DivCornersRadiusTemplate.INSTANCE.m125349a(), logger, env);
            Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.cornersRadius = fieldM123435s;
            Field fieldM123437u = JsonTemplateParser.m123437u(json, "font_family", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.fontFamily : null, logger, env, TypeHelpersKt.f135653c);
            Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
            this.fontFamily = fieldM123437u;
            Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "font_size", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.fontSize : null, ParsingConvertersKt.m123466d(), f142963N, logger, env, typeHelper2);
            Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
            this.fontSize = fieldM123438v3;
            Field fieldM123439w5 = JsonTemplateParser.m123439w(json, "font_size_unit", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.fontSizeUnit : null, DivSizeUnit.INSTANCE.m128119a(), logger, env, f142956G);
            Intrinsics.m151743i(fieldM123439w5, "readOptionalFieldWithExp…PE_HELPER_FONT_SIZE_UNIT)");
            this.fontSizeUnit = fieldM123439w5;
            Field fieldM123439w6 = JsonTemplateParser.m123439w(json, "font_weight", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.fontWeight : null, companion.m125904a(), logger, env, f142957H);
            Intrinsics.m151743i(fieldM123439w6, "readOptionalFieldWithExp… TYPE_HELPER_FONT_WEIGHT)");
            this.fontWeight = fieldM123439w6;
            Field fieldM123439w7 = JsonTemplateParser.m123439w(json, "inactive_background_color", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.inactiveBackgroundColor : null, ParsingConvertersKt.m123467e(), logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123439w7, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
            this.inactiveBackgroundColor = fieldM123439w7;
            Field fieldM123439w8 = JsonTemplateParser.m123439w(json, "inactive_font_weight", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.inactiveFontWeight : null, companion.m125904a(), logger, env, f142958I);
            Intrinsics.m151743i(fieldM123439w8, "readOptionalFieldWithExp…PER_INACTIVE_FONT_WEIGHT)");
            this.inactiveFontWeight = fieldM123439w8;
            Field fieldM123439w9 = JsonTemplateParser.m123439w(json, "inactive_text_color", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.inactiveTextColor : null, ParsingConvertersKt.m123467e(), logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123439w9, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
            this.inactiveTextColor = fieldM123439w9;
            Field fieldM123438v4 = JsonTemplateParser.m123438v(json, "item_spacing", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.itemSpacing : null, ParsingConvertersKt.m123466d(), f142965P, logger, env, typeHelper2);
            Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
            this.itemSpacing = fieldM123438v4;
            Field fieldM123439w10 = JsonTemplateParser.m123439w(json, "letter_spacing", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.letterSpacing : null, ParsingConvertersKt.m123465c(), logger, env, TypeHelpersKt.f135654d);
            Intrinsics.m151743i(fieldM123439w10, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
            this.letterSpacing = fieldM123439w10;
            Field fieldM123438v5 = JsonTemplateParser.m123438v(json, "line_height", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.lineHeight : null, ParsingConvertersKt.m123466d(), f142967R, logger, env, typeHelper2);
            Intrinsics.m151743i(fieldM123438v5, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
            this.lineHeight = fieldM123438v5;
            Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "paddings", z2, tabTitleStyleTemplate != null ? tabTitleStyleTemplate.paddings : null, DivEdgeInsetsTemplate.INSTANCE.m125690a(), logger, env);
            Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.paddings = fieldM123435s2;
        }

        public /* synthetic */ TabTitleStyleTemplate(ParsingEnvironment parsingEnvironment, TabTitleStyleTemplate tabTitleStyleTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(parsingEnvironment, (i3 & 2) != 0 ? null : tabTitleStyleTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public static final boolean m128789l(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public static final boolean m128790m(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static final boolean m128791n(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static final boolean m128792o(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final boolean m128793p(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static final boolean m128794q(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public static final boolean m128795r(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public static final boolean m128796s(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public static final boolean m128797t(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public static final boolean m128798v(long j3) {
            return j3 >= 0;
        }

        @Override // com.yandex.div.json.JsonTemplate
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public DivTabs.TabTitleStyle mo124140a(ParsingEnvironment env, JSONObject rawData) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(rawData, "rawData");
            Expression expression = (Expression) FieldKt.m123515e(this.activeBackgroundColor, env, "active_background_color", rawData, f142969T);
            if (expression == null) {
                expression = f142989t;
            }
            Expression expression2 = expression;
            Expression expression3 = (Expression) FieldKt.m123515e(this.activeFontWeight, env, "active_font_weight", rawData, f142970U);
            Expression expression4 = (Expression) FieldKt.m123515e(this.activeTextColor, env, "active_text_color", rawData, f142971V);
            if (expression4 == null) {
                expression4 = f142990u;
            }
            Expression expression5 = expression4;
            Expression expression6 = (Expression) FieldKt.m123515e(this.animationDuration, env, "animation_duration", rawData, f142972W);
            if (expression6 == null) {
                expression6 = f142991v;
            }
            Expression expression7 = expression6;
            Expression expression8 = (Expression) FieldKt.m123515e(this.animationType, env, "animation_type", rawData, f142973X);
            if (expression8 == null) {
                expression8 = f142992w;
            }
            Expression expression9 = expression8;
            Expression expression10 = (Expression) FieldKt.m123515e(this.cornerRadius, env, "corner_radius", rawData, f142974Y);
            DivCornersRadius divCornersRadius = (DivCornersRadius) FieldKt.m123518h(this.cornersRadius, env, "corners_radius", rawData, f142975Z);
            Expression expression11 = (Expression) FieldKt.m123515e(this.fontFamily, env, "font_family", rawData, f142976a0);
            Expression expression12 = (Expression) FieldKt.m123515e(this.fontSize, env, "font_size", rawData, f142977b0);
            if (expression12 == null) {
                expression12 = f142993x;
            }
            Expression expression13 = expression12;
            Expression expression14 = (Expression) FieldKt.m123515e(this.fontSizeUnit, env, "font_size_unit", rawData, f142978c0);
            if (expression14 == null) {
                expression14 = f142994y;
            }
            Expression expression15 = expression14;
            Expression expression16 = (Expression) FieldKt.m123515e(this.fontWeight, env, "font_weight", rawData, f142979d0);
            if (expression16 == null) {
                expression16 = f142995z;
            }
            Expression expression17 = expression16;
            Expression expression18 = (Expression) FieldKt.m123515e(this.inactiveBackgroundColor, env, "inactive_background_color", rawData, f142980e0);
            Expression expression19 = (Expression) FieldKt.m123515e(this.inactiveFontWeight, env, "inactive_font_weight", rawData, f142981f0);
            Expression expression20 = (Expression) FieldKt.m123515e(this.inactiveTextColor, env, "inactive_text_color", rawData, f142982g0);
            if (expression20 == null) {
                expression20 = f142950A;
            }
            Expression expression21 = expression20;
            Expression expression22 = (Expression) FieldKt.m123515e(this.itemSpacing, env, "item_spacing", rawData, f142983h0);
            if (expression22 == null) {
                expression22 = f142951B;
            }
            Expression expression23 = expression22;
            Expression expression24 = (Expression) FieldKt.m123515e(this.letterSpacing, env, "letter_spacing", rawData, f142984i0);
            if (expression24 == null) {
                expression24 = f142952C;
            }
            Expression expression25 = expression24;
            Expression expression26 = (Expression) FieldKt.m123515e(this.lineHeight, env, "line_height", rawData, f142985j0);
            DivEdgeInsets divEdgeInsets = (DivEdgeInsets) FieldKt.m123518h(this.paddings, env, "paddings", rawData, f142986k0);
            if (divEdgeInsets == null) {
                divEdgeInsets = f142953D;
            }
            return new DivTabs.TabTitleStyle(expression2, expression3, expression5, expression7, expression9, expression10, divCornersRadius, expression11, expression13, expression15, expression17, expression18, expression19, expression21, expression23, expression25, expression26, divEdgeInsets);
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonTemplateParserKt.m123448f(jSONObject, "active_background_color", this.activeBackgroundColor, ParsingConvertersKt.m123464b());
            JsonTemplateParserKt.m123448f(jSONObject, "active_font_weight", this.activeFontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$writeToJSON$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivFontWeight v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivFontWeight.INSTANCE.m125905b(v2);
                }
            });
            JsonTemplateParserKt.m123448f(jSONObject, "active_text_color", this.activeTextColor, ParsingConvertersKt.m123464b());
            JsonTemplateParserKt.m123447e(jSONObject, "animation_duration", this.animationDuration);
            JsonTemplateParserKt.m123448f(jSONObject, "animation_type", this.animationType, new Function1<DivTabs.TabTitleStyle.AnimationType, String>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$writeToJSON$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivTabs.TabTitleStyle.AnimationType v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivTabs.TabTitleStyle.AnimationType.INSTANCE.m128634b(v2);
                }
            });
            JsonTemplateParserKt.m123447e(jSONObject, "corner_radius", this.cornerRadius);
            JsonTemplateParserKt.m123451i(jSONObject, "corners_radius", this.cornersRadius);
            JsonTemplateParserKt.m123447e(jSONObject, "font_family", this.fontFamily);
            JsonTemplateParserKt.m123447e(jSONObject, "font_size", this.fontSize);
            JsonTemplateParserKt.m123448f(jSONObject, "font_size_unit", this.fontSizeUnit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$writeToJSON$3
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivSizeUnit v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivSizeUnit.INSTANCE.m128120b(v2);
                }
            });
            JsonTemplateParserKt.m123448f(jSONObject, "font_weight", this.fontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$writeToJSON$4
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivFontWeight v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivFontWeight.INSTANCE.m125905b(v2);
                }
            });
            JsonTemplateParserKt.m123448f(jSONObject, "inactive_background_color", this.inactiveBackgroundColor, ParsingConvertersKt.m123464b());
            JsonTemplateParserKt.m123448f(jSONObject, "inactive_font_weight", this.inactiveFontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivTabsTemplate$TabTitleStyleTemplate$writeToJSON$5
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivFontWeight v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivFontWeight.INSTANCE.m125905b(v2);
                }
            });
            JsonTemplateParserKt.m123448f(jSONObject, "inactive_text_color", this.inactiveTextColor, ParsingConvertersKt.m123464b());
            JsonTemplateParserKt.m123447e(jSONObject, "item_spacing", this.itemSpacing);
            JsonTemplateParserKt.m123447e(jSONObject, "letter_spacing", this.letterSpacing);
            JsonTemplateParserKt.m123447e(jSONObject, "line_height", this.lineHeight);
            JsonTemplateParserKt.m123451i(jSONObject, "paddings", this.paddings);
            return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        f142783Q = companion.m124188a(Double.valueOf(1.0d));
        Boolean bool = Boolean.FALSE;
        f142785R = companion.m124188a(bool);
        f142787S = companion.m124188a(bool);
        f142789T = new DivSize.WrapContent(new DivWrapContentSize(null, null, null, 7, null));
        f142791U = companion.m124188a(bool);
        f142793V = companion.m124188a(0L);
        f142795W = companion.m124188a(335544320);
        f142797X = new DivEdgeInsets(companion.m124188a(0L), null, companion.m124188a(12L), companion.m124188a(12L), null, companion.m124188a(0L), null, 82, null);
        f142799Y = companion.m124188a(Boolean.TRUE);
        f142801Z = new DivEdgeInsets(companion.m124188a(8L), null, companion.m124188a(12L), companion.m124188a(12L), null, companion.m124188a(0L), null, 82, null);
        f142803a0 = companion.m124188a(DivVisibility.VISIBLE);
        f142805b0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f142807c0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f142809d0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f142811e0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f142813f0 = new ValueValidator() { // from class: com.yandex.div2.xe
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTabsTemplate.m128686n(((Double) obj).doubleValue());
            }
        };
        f142815g0 = new ValueValidator() { // from class: com.yandex.div2.cf
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTabsTemplate.m128687o(((Double) obj).doubleValue());
            }
        };
        f142817h0 = new ValueValidator() { // from class: com.yandex.div2.df
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTabsTemplate.m128688p(((Long) obj).longValue());
            }
        };
        f142819i0 = new ValueValidator() { // from class: com.yandex.div2.ef
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTabsTemplate.m128689q(((Long) obj).longValue());
            }
        };
        f142820j0 = new ListValidator() { // from class: com.yandex.div2.ff
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivTabsTemplate.m128691s(list);
            }
        };
        f142821k0 = new ListValidator() { // from class: com.yandex.div2.gf
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivTabsTemplate.m128690r(list);
            }
        };
        f142822l0 = new ValueValidator() { // from class: com.yandex.div2.hf
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTabsTemplate.m128692t(((Long) obj).longValue());
            }
        };
        f142823m0 = new ValueValidator() { // from class: com.yandex.div2.if
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTabsTemplate.m128693v(((Long) obj).longValue());
            }
        };
        f142824n0 = new ValueValidator() { // from class: com.yandex.div2.ye
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTabsTemplate.m128694w(((Long) obj).longValue());
            }
        };
        f142825o0 = new ValueValidator() { // from class: com.yandex.div2.ze
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTabsTemplate.m128695x(((Long) obj).longValue());
            }
        };
        f142826p0 = new ListValidator() { // from class: com.yandex.div2.af
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivTabsTemplate.m128697z(list);
            }
        };
        f142827q0 = new ListValidator() { // from class: com.yandex.div2.bf
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivTabsTemplate.m128696y(list);
            }
        };
        f142828r0 = new Function3<String, JSONObject, ParsingEnvironment, DivAccessibility>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$ACCESSIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibility invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAccessibility) JsonParser.m123345C(json, key, DivAccessibility.INSTANCE.m124609b(), env.getLogger(), env);
            }
        };
        f142829s0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivTabsTemplate.f142807c0);
            }
        };
        f142830t0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivTabsTemplate.f142809d0);
            }
        };
        f142831u0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivTabsTemplate.f142815g0, env.getLogger(), env, DivTabsTemplate.f142783Q, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivTabsTemplate.f142783Q : expressionM123354L;
            }
        };
        f142832v0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivBackground>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$BACKGROUND_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivBackground.INSTANCE.m124916b(), env.getLogger(), env);
            }
        };
        f142833w0 = new Function3<String, JSONObject, ParsingEnvironment, DivBorder>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$BORDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivBorder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivBorder) JsonParser.m123345C(json, key, DivBorder.INSTANCE.m124987b(), env.getLogger(), env);
            }
        };
        f142834x0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$COLUMN_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTabsTemplate.f142819i0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f142835y0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivDisappearAction>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$DISAPPEAR_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivDisappearAction.INSTANCE.m125563b(), env.getLogger(), env);
            }
        };
        f142836z0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$DYNAMIC_HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivTabsTemplate.f142785R, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivTabsTemplate.f142785R : expressionM123356N;
            }
        };
        f142766A0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivExtension>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$EXTENSIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivExtension.INSTANCE.m125703b(), env.getLogger(), env);
            }
        };
        f142767B0 = new Function3<String, JSONObject, ParsingEnvironment, DivFocus>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$FOCUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFocus invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivFocus) JsonParser.m123345C(json, key, DivFocus.INSTANCE.m125877b(), env.getLogger(), env);
            }
        };
        f142768C0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$HAS_SEPARATOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivTabsTemplate.f142787S, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivTabsTemplate.f142787S : expressionM123356N;
            }
        };
        f142769D0 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivTabsTemplate.f142789T : divSize;
            }
        };
        f142770E0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f142771F0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTabs.Item>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$ITEMS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                List listM123344B = JsonParser.m123344B(json, key, DivTabs.Item.INSTANCE.m128590b(), DivTabsTemplate.f142820j0, env.getLogger(), env);
                Intrinsics.m151743i(listM123344B, "readList(json, key, DivT…LIDATOR, env.logger, env)");
                return listM123344B;
            }
        };
        f142772G0 = new Function3<String, JSONObject, ParsingEnvironment, DivLayoutProvider>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$LAYOUT_PROVIDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivLayoutProvider invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivLayoutProvider) JsonParser.m123345C(json, key, DivLayoutProvider.INSTANCE.m127068b(), env.getLogger(), env);
            }
        };
        f142773H0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$MARGINS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f142774I0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$PADDINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f142775J0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$RESTRICT_PARENT_SCROLL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivTabsTemplate.f142791U, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivTabsTemplate.f142791U : expressionM123356N;
            }
        };
        f142776K0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$REUSE_ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f142777L0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$ROW_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTabsTemplate.f142823m0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f142778M0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$SELECTED_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f142779N0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$SELECTED_TAB_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivTabsTemplate.f142825o0, env.getLogger(), env, DivTabsTemplate.f142793V, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivTabsTemplate.f142793V : expressionM123354L;
            }
        };
        f142780O0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$SEPARATOR_COLOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, DivTabsTemplate.f142795W, TypeHelpersKt.f135656f);
                return expressionM123356N == null ? DivTabsTemplate.f142795W : expressionM123356N;
            }
        };
        f142782P0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$SEPARATOR_PADDINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
                return divEdgeInsets == null ? DivTabsTemplate.f142797X : divEdgeInsets;
            }
        };
        f142784Q0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$SWITCH_TABS_BY_CONTENT_SWIPE_ENABLED_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivTabsTemplate.f142799Y, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivTabsTemplate.f142799Y : expressionM123356N;
            }
        };
        f142786R0 = new Function3<String, JSONObject, ParsingEnvironment, DivTabs.TabTitleDelimiter>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TAB_TITLE_DELIMITER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTabs.TabTitleDelimiter invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTabs.TabTitleDelimiter) JsonParser.m123345C(json, key, DivTabs.TabTitleDelimiter.INSTANCE.m128596b(), env.getLogger(), env);
            }
        };
        f142788S0 = new Function3<String, JSONObject, ParsingEnvironment, DivTabs.TabTitleStyle>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TAB_TITLE_STYLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTabs.TabTitleStyle invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTabs.TabTitleStyle) JsonParser.m123345C(json, key, DivTabs.TabTitleStyle.INSTANCE.m128637b(), env.getLogger(), env);
            }
        };
        f142790T0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TITLE_PADDINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivEdgeInsets divEdgeInsets = (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
                return divEdgeInsets == null ? DivTabsTemplate.f142801Z : divEdgeInsets;
            }
        };
        f142792U0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTooltip>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TOOLTIPS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTooltip.INSTANCE.m129346b(), env.getLogger(), env);
            }
        };
        f142794V0 = new Function3<String, JSONObject, ParsingEnvironment, DivTransform>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TRANSFORM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTransform invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTransform) JsonParser.m123345C(json, key, DivTransform.INSTANCE.m129380b(), env.getLogger(), env);
            }
        };
        f142796W0 = new Function3<String, JSONObject, ParsingEnvironment, DivChangeTransition>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TRANSITION_CHANGE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivChangeTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivChangeTransition) JsonParser.m123345C(json, key, DivChangeTransition.INSTANCE.m125061b(), env.getLogger(), env);
            }
        };
        f142798X0 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TRANSITION_IN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f142800Y0 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TRANSITION_OUT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f142802Z0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTransitionTrigger>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TRANSITION_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123359Q(json, key, DivTransitionTrigger.INSTANCE.m129400a(), DivTabsTemplate.f142826p0, env.getLogger(), env);
            }
        };
        f142804a1 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$TYPE_READER$1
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
        f142806b1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTrigger>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$VARIABLE_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTrigger.INSTANCE.m129410b(), env.getLogger(), env);
            }
        };
        f142808c1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVariable>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$VARIABLES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVariable.INSTANCE.m129469b(), env.getLogger(), env);
            }
        };
        f142810d1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivVisibility>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$VISIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivVisibility.INSTANCE.m129679a(), env.getLogger(), env, DivTabsTemplate.f142803a0, DivTabsTemplate.f142811e0);
                return expressionM123356N == null ? DivTabsTemplate.f142803a0 : expressionM123356N;
            }
        };
        f142812e1 = new Function3<String, JSONObject, ParsingEnvironment, DivVisibilityAction>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$VISIBILITY_ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVisibilityAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivVisibilityAction) JsonParser.m123345C(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f142814f1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVisibilityAction>>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$VISIBILITY_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f142816g1 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$WIDTH_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivTabsTemplate.f142805b0 : divSize;
            }
        };
        f142818h1 = new Function2<ParsingEnvironment, JSONObject, DivTabsTemplate>() { // from class: com.yandex.div2.DivTabsTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTabsTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivTabsTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivTabsTemplate(ParsingEnvironment env, DivTabsTemplate divTabsTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "accessibility", z2, divTabsTemplate != null ? divTabsTemplate.accessibility : null, DivAccessibilityTemplate.INSTANCE.m124632a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.accessibility = fieldM123435s;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "alignment_horizontal", z2, divTabsTemplate != null ? divTabsTemplate.alignmentHorizontal : null, DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, f142807c0);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…PER_ALIGNMENT_HORIZONTAL)");
        this.alignmentHorizontal = fieldM123439w;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "alignment_vertical", z2, divTabsTemplate != null ? divTabsTemplate.alignmentVertical : null, DivAlignmentVertical.INSTANCE.m124794a(), logger, env, f142809d0);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…ELPER_ALIGNMENT_VERTICAL)");
        this.alignmentVertical = fieldM123439w2;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "alpha", z2, divTabsTemplate != null ? divTabsTemplate.alpha : null, ParsingConvertersKt.m123465c(), f142813f0, logger, env, TypeHelpersKt.f135654d);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.alpha = fieldM123438v;
        Field fieldM123414A = JsonTemplateParser.m123414A(json, C23480G2.f163257g, z2, divTabsTemplate != null ? divTabsTemplate.background : null, DivBackgroundTemplate.INSTANCE.m124928a(), logger, env);
        Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.background = fieldM123414A;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "border", z2, divTabsTemplate != null ? divTabsTemplate.border : null, DivBorderTemplate.INSTANCE.m124997a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.border = fieldM123435s2;
        Field field = divTabsTemplate != null ? divTabsTemplate.columnSpan : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator = f142817h0;
        TypeHelper typeHelper = TypeHelpersKt.f135652b;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "column_span", z2, field, function1M123466d, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.columnSpan = fieldM123438v2;
        Field fieldM123414A2 = JsonTemplateParser.m123414A(json, "disappear_actions", z2, divTabsTemplate != null ? divTabsTemplate.disappearActions : null, DivDisappearActionTemplate.INSTANCE.m125586a(), logger, env);
        Intrinsics.m151743i(fieldM123414A2, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.disappearActions = fieldM123414A2;
        Field field2 = divTabsTemplate != null ? divTabsTemplate.dynamicHeight : null;
        Function1 function1M123463a = ParsingConvertersKt.m123463a();
        TypeHelper typeHelper2 = TypeHelpersKt.f135651a;
        Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "dynamic_height", z2, field2, function1M123463a, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.dynamicHeight = fieldM123439w3;
        Field fieldM123414A3 = JsonTemplateParser.m123414A(json, "extensions", z2, divTabsTemplate != null ? divTabsTemplate.extensions : null, DivExtensionTemplate.INSTANCE.m125707a(), logger, env);
        Intrinsics.m151743i(fieldM123414A3, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.extensions = fieldM123414A3;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "focus", z2, divTabsTemplate != null ? divTabsTemplate.focus : null, DivFocusTemplate.INSTANCE.m125885a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.focus = fieldM123435s3;
        Field fieldM123439w4 = JsonTemplateParser.m123439w(json, "has_separator", z2, divTabsTemplate != null ? divTabsTemplate.hasSeparator : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123439w4, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.hasSeparator = fieldM123439w4;
        Field field3 = divTabsTemplate != null ? divTabsTemplate.height : null;
        DivSizeTemplate.Companion companion = DivSizeTemplate.INSTANCE;
        Field fieldM123435s4 = JsonTemplateParser.m123435s(json, "height", z2, field3, companion.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s4, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.height = fieldM123435s4;
        Field fieldM123431o = JsonTemplateParser.m123431o(json, "id", z2, divTabsTemplate != null ? divTabsTemplate.id : null, logger, env);
        Intrinsics.m151743i(fieldM123431o, "readOptionalField(json, … parent?.id, logger, env)");
        this.id = fieldM123431o;
        Field fieldM123430n = JsonTemplateParser.m123430n(json, "items", z2, divTabsTemplate != null ? divTabsTemplate.items : null, ItemTemplate.INSTANCE.m128747a(), f142821k0, logger, env);
        Intrinsics.m151743i(fieldM123430n, "readListField(json, \"ite…E_VALIDATOR, logger, env)");
        this.items = fieldM123430n;
        Field fieldM123435s5 = JsonTemplateParser.m123435s(json, "layout_provider", z2, divTabsTemplate != null ? divTabsTemplate.layoutProvider : null, DivLayoutProviderTemplate.INSTANCE.m127072a(), logger, env);
        Intrinsics.m151743i(fieldM123435s5, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.layoutProvider = fieldM123435s5;
        Field field4 = divTabsTemplate != null ? divTabsTemplate.margins : null;
        DivEdgeInsetsTemplate.Companion companion2 = DivEdgeInsetsTemplate.INSTANCE;
        Field fieldM123435s6 = JsonTemplateParser.m123435s(json, "margins", z2, field4, companion2.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s6, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.margins = fieldM123435s6;
        Field fieldM123435s7 = JsonTemplateParser.m123435s(json, "paddings", z2, divTabsTemplate != null ? divTabsTemplate.paddings : null, companion2.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s7, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.paddings = fieldM123435s7;
        Field fieldM123439w5 = JsonTemplateParser.m123439w(json, "restrict_parent_scroll", z2, divTabsTemplate != null ? divTabsTemplate.restrictParentScroll : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123439w5, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.restrictParentScroll = fieldM123439w5;
        Field fieldM123437u = JsonTemplateParser.m123437u(json, "reuse_id", z2, divTabsTemplate != null ? divTabsTemplate.reuseId : null, logger, env, TypeHelpersKt.f135653c);
        Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.reuseId = fieldM123437u;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "row_span", z2, divTabsTemplate != null ? divTabsTemplate.rowSpan : null, ParsingConvertersKt.m123466d(), f142822l0, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.rowSpan = fieldM123438v3;
        Field fieldM123414A4 = JsonTemplateParser.m123414A(json, "selected_actions", z2, divTabsTemplate != null ? divTabsTemplate.selectedActions : null, DivActionTemplate.INSTANCE.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A4, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.selectedActions = fieldM123414A4;
        Field fieldM123438v4 = JsonTemplateParser.m123438v(json, "selected_tab", z2, divTabsTemplate != null ? divTabsTemplate.selectedTab : null, ParsingConvertersKt.m123466d(), f142824n0, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.selectedTab = fieldM123438v4;
        Field fieldM123439w6 = JsonTemplateParser.m123439w(json, "separator_color", z2, divTabsTemplate != null ? divTabsTemplate.separatorColor : null, ParsingConvertersKt.m123467e(), logger, env, TypeHelpersKt.f135656f);
        Intrinsics.m151743i(fieldM123439w6, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
        this.separatorColor = fieldM123439w6;
        Field fieldM123435s8 = JsonTemplateParser.m123435s(json, "separator_paddings", z2, divTabsTemplate != null ? divTabsTemplate.separatorPaddings : null, companion2.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s8, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.separatorPaddings = fieldM123435s8;
        Field fieldM123439w7 = JsonTemplateParser.m123439w(json, "switch_tabs_by_content_swipe_enabled", z2, divTabsTemplate != null ? divTabsTemplate.switchTabsByContentSwipeEnabled : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123439w7, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.switchTabsByContentSwipeEnabled = fieldM123439w7;
        Field fieldM123435s9 = JsonTemplateParser.m123435s(json, "tab_title_delimiter", z2, divTabsTemplate != null ? divTabsTemplate.tabTitleDelimiter : null, TabTitleDelimiterTemplate.INSTANCE.m128756a(), logger, env);
        Intrinsics.m151743i(fieldM123435s9, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.tabTitleDelimiter = fieldM123435s9;
        Field fieldM123435s10 = JsonTemplateParser.m123435s(json, "tab_title_style", z2, divTabsTemplate != null ? divTabsTemplate.tabTitleStyle : null, TabTitleStyleTemplate.INSTANCE.m128804a(), logger, env);
        Intrinsics.m151743i(fieldM123435s10, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.tabTitleStyle = fieldM123435s10;
        Field fieldM123435s11 = JsonTemplateParser.m123435s(json, "title_paddings", z2, divTabsTemplate != null ? divTabsTemplate.titlePaddings : null, companion2.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s11, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.titlePaddings = fieldM123435s11;
        Field fieldM123414A5 = JsonTemplateParser.m123414A(json, "tooltips", z2, divTabsTemplate != null ? divTabsTemplate.tooltips : null, DivTooltipTemplate.INSTANCE.m129365a(), logger, env);
        Intrinsics.m151743i(fieldM123414A5, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.tooltips = fieldM123414A5;
        Field fieldM123435s12 = JsonTemplateParser.m123435s(json, "transform", z2, divTabsTemplate != null ? divTabsTemplate.transform : null, DivTransformTemplate.INSTANCE.m129386a(), logger, env);
        Intrinsics.m151743i(fieldM123435s12, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transform = fieldM123435s12;
        Field fieldM123435s13 = JsonTemplateParser.m123435s(json, "transition_change", z2, divTabsTemplate != null ? divTabsTemplate.transitionChange : null, DivChangeTransitionTemplate.INSTANCE.m125070a(), logger, env);
        Intrinsics.m151743i(fieldM123435s13, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionChange = fieldM123435s13;
        Field field5 = divTabsTemplate != null ? divTabsTemplate.transitionIn : null;
        DivAppearanceTransitionTemplate.Companion companion3 = DivAppearanceTransitionTemplate.INSTANCE;
        Field fieldM123435s14 = JsonTemplateParser.m123435s(json, "transition_in", z2, field5, companion3.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s14, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionIn = fieldM123435s14;
        Field fieldM123435s15 = JsonTemplateParser.m123435s(json, "transition_out", z2, divTabsTemplate != null ? divTabsTemplate.transitionOut : null, companion3.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s15, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionOut = fieldM123435s15;
        Field fieldM123441y = JsonTemplateParser.m123441y(json, "transition_triggers", z2, divTabsTemplate != null ? divTabsTemplate.transitionTriggers : null, DivTransitionTrigger.INSTANCE.m129400a(), f142827q0, logger, env);
        Intrinsics.m151743i(fieldM123441y, "readOptionalListField(js…E_VALIDATOR, logger, env)");
        this.transitionTriggers = fieldM123441y;
        Field fieldM123414A6 = JsonTemplateParser.m123414A(json, "variable_triggers", z2, divTabsTemplate != null ? divTabsTemplate.variableTriggers : null, DivTriggerTemplate.INSTANCE.m129429a(), logger, env);
        Intrinsics.m151743i(fieldM123414A6, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variableTriggers = fieldM123414A6;
        Field fieldM123414A7 = JsonTemplateParser.m123414A(json, "variables", z2, divTabsTemplate != null ? divTabsTemplate.variables : null, DivVariableTemplate.INSTANCE.m129484a(), logger, env);
        Intrinsics.m151743i(fieldM123414A7, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variables = fieldM123414A7;
        Field fieldM123439w8 = JsonTemplateParser.m123439w(json, "visibility", z2, divTabsTemplate != null ? divTabsTemplate.visibility : null, DivVisibility.INSTANCE.m129679a(), logger, env, f142811e0);
        Intrinsics.m151743i(fieldM123439w8, "readOptionalFieldWithExp…, TYPE_HELPER_VISIBILITY)");
        this.visibility = fieldM123439w8;
        Field field6 = divTabsTemplate != null ? divTabsTemplate.visibilityAction : null;
        DivVisibilityActionTemplate.Companion companion4 = DivVisibilityActionTemplate.INSTANCE;
        Field fieldM123435s16 = JsonTemplateParser.m123435s(json, "visibility_action", z2, field6, companion4.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123435s16, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.visibilityAction = fieldM123435s16;
        Field fieldM123414A8 = JsonTemplateParser.m123414A(json, "visibility_actions", z2, divTabsTemplate != null ? divTabsTemplate.visibilityActions : null, companion4.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123414A8, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.visibilityActions = fieldM123414A8;
        Field fieldM123435s17 = JsonTemplateParser.m123435s(json, "width", z2, divTabsTemplate != null ? divTabsTemplate.width : null, companion.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s17, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.width = fieldM123435s17;
    }

    public /* synthetic */ DivTabsTemplate(ParsingEnvironment parsingEnvironment, DivTabsTemplate divTabsTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divTabsTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m128686n(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m128687o(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m128688p(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final boolean m128689q(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final boolean m128690r(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final boolean m128691s(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final boolean m128692t(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final boolean m128693v(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final boolean m128694w(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final boolean m128695x(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final boolean m128696y(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final boolean m128697z(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public DivTabs mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivAccessibility divAccessibility = (DivAccessibility) FieldKt.m123518h(this.accessibility, env, "accessibility", rawData, f142828r0);
        Expression expression = (Expression) FieldKt.m123515e(this.alignmentHorizontal, env, "alignment_horizontal", rawData, f142829s0);
        Expression expression2 = (Expression) FieldKt.m123515e(this.alignmentVertical, env, "alignment_vertical", rawData, f142830t0);
        Expression expression3 = (Expression) FieldKt.m123515e(this.alpha, env, "alpha", rawData, f142831u0);
        if (expression3 == null) {
            expression3 = f142783Q;
        }
        Expression expression4 = expression3;
        List listM123520j = FieldKt.m123520j(this.background, env, C23480G2.f163257g, rawData, null, f142832v0, 8, null);
        DivBorder divBorder = (DivBorder) FieldKt.m123518h(this.border, env, "border", rawData, f142833w0);
        Expression expression5 = (Expression) FieldKt.m123515e(this.columnSpan, env, "column_span", rawData, f142834x0);
        List listM123520j2 = FieldKt.m123520j(this.disappearActions, env, "disappear_actions", rawData, null, f142835y0, 8, null);
        Expression expression6 = (Expression) FieldKt.m123515e(this.dynamicHeight, env, "dynamic_height", rawData, f142836z0);
        if (expression6 == null) {
            expression6 = f142785R;
        }
        Expression expression7 = expression6;
        List listM123520j3 = FieldKt.m123520j(this.extensions, env, "extensions", rawData, null, f142766A0, 8, null);
        DivFocus divFocus = (DivFocus) FieldKt.m123518h(this.focus, env, "focus", rawData, f142767B0);
        Expression expression8 = (Expression) FieldKt.m123515e(this.hasSeparator, env, "has_separator", rawData, f142768C0);
        if (expression8 == null) {
            expression8 = f142787S;
        }
        Expression expression9 = expression8;
        DivSize divSize = (DivSize) FieldKt.m123518h(this.height, env, "height", rawData, f142769D0);
        if (divSize == null) {
            divSize = f142789T;
        }
        DivSize divSize2 = divSize;
        String str = (String) FieldKt.m123515e(this.id, env, "id", rawData, f142770E0);
        List listM123522l = FieldKt.m123522l(this.items, env, "items", rawData, f142820j0, f142771F0);
        DivLayoutProvider divLayoutProvider = (DivLayoutProvider) FieldKt.m123518h(this.layoutProvider, env, "layout_provider", rawData, f142772G0);
        DivEdgeInsets divEdgeInsets = (DivEdgeInsets) FieldKt.m123518h(this.margins, env, "margins", rawData, f142773H0);
        DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) FieldKt.m123518h(this.paddings, env, "paddings", rawData, f142774I0);
        Expression expression10 = (Expression) FieldKt.m123515e(this.restrictParentScroll, env, "restrict_parent_scroll", rawData, f142775J0);
        if (expression10 == null) {
            expression10 = f142791U;
        }
        Expression expression11 = expression10;
        Expression expression12 = (Expression) FieldKt.m123515e(this.reuseId, env, "reuse_id", rawData, f142776K0);
        Expression expression13 = (Expression) FieldKt.m123515e(this.rowSpan, env, "row_span", rawData, f142777L0);
        List listM123520j4 = FieldKt.m123520j(this.selectedActions, env, "selected_actions", rawData, null, f142778M0, 8, null);
        Expression expression14 = (Expression) FieldKt.m123515e(this.selectedTab, env, "selected_tab", rawData, f142779N0);
        if (expression14 == null) {
            expression14 = f142793V;
        }
        Expression expression15 = expression14;
        Expression expression16 = (Expression) FieldKt.m123515e(this.separatorColor, env, "separator_color", rawData, f142780O0);
        if (expression16 == null) {
            expression16 = f142795W;
        }
        Expression expression17 = expression16;
        DivEdgeInsets divEdgeInsets3 = (DivEdgeInsets) FieldKt.m123518h(this.separatorPaddings, env, "separator_paddings", rawData, f142782P0);
        if (divEdgeInsets3 == null) {
            divEdgeInsets3 = f142797X;
        }
        DivEdgeInsets divEdgeInsets4 = divEdgeInsets3;
        Expression expression18 = (Expression) FieldKt.m123515e(this.switchTabsByContentSwipeEnabled, env, "switch_tabs_by_content_swipe_enabled", rawData, f142784Q0);
        if (expression18 == null) {
            expression18 = f142799Y;
        }
        Expression expression19 = expression18;
        DivTabs.TabTitleDelimiter tabTitleDelimiter = (DivTabs.TabTitleDelimiter) FieldKt.m123518h(this.tabTitleDelimiter, env, "tab_title_delimiter", rawData, f142786R0);
        DivTabs.TabTitleStyle tabTitleStyle = (DivTabs.TabTitleStyle) FieldKt.m123518h(this.tabTitleStyle, env, "tab_title_style", rawData, f142788S0);
        DivEdgeInsets divEdgeInsets5 = (DivEdgeInsets) FieldKt.m123518h(this.titlePaddings, env, "title_paddings", rawData, f142790T0);
        if (divEdgeInsets5 == null) {
            divEdgeInsets5 = f142801Z;
        }
        DivEdgeInsets divEdgeInsets6 = divEdgeInsets5;
        List listM123520j5 = FieldKt.m123520j(this.tooltips, env, "tooltips", rawData, null, f142792U0, 8, null);
        DivTransform divTransform = (DivTransform) FieldKt.m123518h(this.transform, env, "transform", rawData, f142794V0);
        DivChangeTransition divChangeTransition = (DivChangeTransition) FieldKt.m123518h(this.transitionChange, env, "transition_change", rawData, f142796W0);
        DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) FieldKt.m123518h(this.transitionIn, env, "transition_in", rawData, f142798X0);
        DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) FieldKt.m123518h(this.transitionOut, env, "transition_out", rawData, f142800Y0);
        List listM123517g = FieldKt.m123517g(this.transitionTriggers, env, "transition_triggers", rawData, f142826p0, f142802Z0);
        List listM123520j6 = FieldKt.m123520j(this.variableTriggers, env, "variable_triggers", rawData, null, f142806b1, 8, null);
        List listM123520j7 = FieldKt.m123520j(this.variables, env, "variables", rawData, null, f142808c1, 8, null);
        Expression expression20 = (Expression) FieldKt.m123515e(this.visibility, env, "visibility", rawData, f142810d1);
        if (expression20 == null) {
            expression20 = f142803a0;
        }
        Expression expression21 = expression20;
        DivVisibilityAction divVisibilityAction = (DivVisibilityAction) FieldKt.m123518h(this.visibilityAction, env, "visibility_action", rawData, f142812e1);
        List listM123520j8 = FieldKt.m123520j(this.visibilityActions, env, "visibility_actions", rawData, null, f142814f1, 8, null);
        DivSize divSize3 = (DivSize) FieldKt.m123518h(this.width, env, "width", rawData, f142816g1);
        if (divSize3 == null) {
            divSize3 = f142805b0;
        }
        return new DivTabs(divAccessibility, expression, expression2, expression4, listM123520j, divBorder, expression5, listM123520j2, expression7, listM123520j3, divFocus, expression9, divSize2, str, listM123522l, divLayoutProvider, divEdgeInsets, divEdgeInsets2, expression11, expression12, expression13, listM123520j4, expression15, expression17, divEdgeInsets4, expression19, tabTitleDelimiter, tabTitleStyle, divEdgeInsets6, listM123520j5, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123517g, listM123520j6, listM123520j7, expression21, divVisibilityAction, listM123520j8, divSize3);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "accessibility", this.accessibility);
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_horizontal", this.alignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivTabsTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_vertical", this.alignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivTabsTemplate$writeToJSON$2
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
        JsonTemplateParserKt.m123447e(jSONObject, "dynamic_height", this.dynamicHeight);
        JsonTemplateParserKt.m123449g(jSONObject, "extensions", this.extensions);
        JsonTemplateParserKt.m123451i(jSONObject, "focus", this.focus);
        JsonTemplateParserKt.m123447e(jSONObject, "has_separator", this.hasSeparator);
        JsonTemplateParserKt.m123451i(jSONObject, "height", this.height);
        JsonTemplateParserKt.m123446d(jSONObject, "id", this.id, null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "items", this.items);
        JsonTemplateParserKt.m123451i(jSONObject, "layout_provider", this.layoutProvider);
        JsonTemplateParserKt.m123451i(jSONObject, "margins", this.margins);
        JsonTemplateParserKt.m123451i(jSONObject, "paddings", this.paddings);
        JsonTemplateParserKt.m123447e(jSONObject, "restrict_parent_scroll", this.restrictParentScroll);
        JsonTemplateParserKt.m123447e(jSONObject, "reuse_id", this.reuseId);
        JsonTemplateParserKt.m123447e(jSONObject, "row_span", this.rowSpan);
        JsonTemplateParserKt.m123449g(jSONObject, "selected_actions", this.selectedActions);
        JsonTemplateParserKt.m123447e(jSONObject, "selected_tab", this.selectedTab);
        JsonTemplateParserKt.m123448f(jSONObject, "separator_color", this.separatorColor, ParsingConvertersKt.m123464b());
        JsonTemplateParserKt.m123451i(jSONObject, "separator_paddings", this.separatorPaddings);
        JsonTemplateParserKt.m123447e(jSONObject, "switch_tabs_by_content_swipe_enabled", this.switchTabsByContentSwipeEnabled);
        JsonTemplateParserKt.m123451i(jSONObject, "tab_title_delimiter", this.tabTitleDelimiter);
        JsonTemplateParserKt.m123451i(jSONObject, "tab_title_style", this.tabTitleStyle);
        JsonTemplateParserKt.m123451i(jSONObject, "title_paddings", this.titlePaddings);
        JsonTemplateParserKt.m123449g(jSONObject, "tooltips", this.tooltips);
        JsonTemplateParserKt.m123451i(jSONObject, "transform", this.transform);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_change", this.transitionChange);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_in", this.transitionIn);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_out", this.transitionOut);
        JsonTemplateParserKt.m123450h(jSONObject, "transition_triggers", this.transitionTriggers, new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivTabsTemplate$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "tabs", null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "variable_triggers", this.variableTriggers);
        JsonTemplateParserKt.m123449g(jSONObject, "variables", this.variables);
        JsonTemplateParserKt.m123448f(jSONObject, "visibility", this.visibility, new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivTabsTemplate$writeToJSON$4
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
