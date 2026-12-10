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
@Metadata(m150670d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u0081\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002\u0082\u0001B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0015R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u0015R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0015R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0015R \u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0015R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0015R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002030\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010\u0015R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002060\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0015R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u0002090\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010\u0015R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010\u0015R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020>0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0015R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020A0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0015R \u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0015R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020G0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bH\u0010\u0015R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020J0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0015R\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020M0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bN\u0010\u0015R \u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020P0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020M0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u0010\u0015R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020T0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0015R \u0010X\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0015R \u0010Z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002090\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010\u0015R \u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0015R \u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020]0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b^\u0010\u0015R \u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\ba\u0010\u0015R\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020c0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bd\u0010\u0015R\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020f0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bg\u0010\u0015R\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020i0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bj\u0010\u0015R\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020i0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bl\u0010\u0015R \u0010p\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020n0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bo\u0010\u0015R \u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020q0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\br\u0010\u0015R \u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bu\u0010\u0015R \u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020w0\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bx\u0010\u0015R\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020z0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b{\u0010\u0015R \u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020z0!0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b}\u0010\u0015R\u001b\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u0002060\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u007f\u0010\u0015¨\u0006\u0083\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivPagerTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivPager;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivPagerTemplate;ZLorg/json/JSONObject;)V", "rawData", "O", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivPager;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivAccessibilityTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "accessibility", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "c", "alignmentVertical", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "alpha", "", "Lcom/yandex/div2/DivBackgroundTemplate;", "e", C23480G2.f163257g, "Lcom/yandex/div2/DivBorderTemplate;", "f", "border", "", "g", "columnSpan", "h", "defaultItem", "Lcom/yandex/div2/DivDisappearActionTemplate;", "i", "disappearActions", "Lcom/yandex/div2/DivExtensionTemplate;", "j", "extensions", "Lcom/yandex/div2/DivFocusTemplate;", CampaignEx.JSON_KEY_AD_K, "focus", "Lcom/yandex/div2/DivSizeTemplate;", "l", "height", "", "m", "id", C13832nb.f102296q, "infiniteScroll", "Lcom/yandex/div2/DivCollectionItemBuilderTemplate;", "o", "itemBuilder", "Lcom/yandex/div2/DivFixedSizeTemplate;", TtmlNode.TAG_P, "itemSpacing", "Lcom/yandex/div2/DivTemplate;", CampaignEx.JSON_KEY_AD_Q, "items", "Lcom/yandex/div2/DivPagerLayoutModeTemplate;", "r", "layoutMode", "Lcom/yandex/div2/DivLayoutProviderTemplate;", "s", "layoutProvider", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", "t", "margins", "Lcom/yandex/div2/DivPager$Orientation;", "orientation", "v", "paddings", "Lcom/yandex/div2/DivPageTransformationTemplate;", "w", "pageTransformation", "x", "restrictParentScroll", "y", "reuseId", "z", "rowSpan", "Lcom/yandex/div2/DivActionTemplate;", "A", "selectedActions", "Lcom/yandex/div2/DivTooltipTemplate;", "B", "tooltips", "Lcom/yandex/div2/DivTransformTemplate;", "C", "transform", "Lcom/yandex/div2/DivChangeTransitionTemplate;", "D", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransitionTemplate;", "E", "transitionIn", "F", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "transitionTriggers", "Lcom/yandex/div2/DivTriggerTemplate;", "H", "variableTriggers", "Lcom/yandex/div2/DivVariableTemplate;", "I", "variables", "Lcom/yandex/div2/DivVisibility;", "J", "visibility", "Lcom/yandex/div2/DivVisibilityActionTemplate;", "K", "visibilityAction", "L", "visibilityActions", "M", "width", "N", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivPagerTemplate implements JSONSerializable, JsonTemplate<DivPager> {

    /* JADX INFO: renamed from: A0 */
    private static final Function3 f140833A0;

    /* JADX INFO: renamed from: B0 */
    private static final Function3 f140834B0;

    /* JADX INFO: renamed from: C0 */
    private static final Function3 f140835C0;

    /* JADX INFO: renamed from: D0 */
    private static final Function3 f140836D0;

    /* JADX INFO: renamed from: E0 */
    private static final Function3 f140837E0;

    /* JADX INFO: renamed from: F0 */
    private static final Function3 f140838F0;

    /* JADX INFO: renamed from: G0 */
    private static final Function3 f140839G0;

    /* JADX INFO: renamed from: H0 */
    private static final Function3 f140840H0;

    /* JADX INFO: renamed from: I0 */
    private static final Function3 f140841I0;

    /* JADX INFO: renamed from: J0 */
    private static final Function3 f140842J0;

    /* JADX INFO: renamed from: K0 */
    private static final Function3 f140843K0;

    /* JADX INFO: renamed from: L0 */
    private static final Function3 f140844L0;

    /* JADX INFO: renamed from: M0 */
    private static final Function3 f140845M0;

    /* JADX INFO: renamed from: N0 */
    private static final Function3 f140847N0;

    /* JADX INFO: renamed from: O */
    private static final Expression f140848O;

    /* JADX INFO: renamed from: O0 */
    private static final Function3 f140849O0;

    /* JADX INFO: renamed from: P */
    private static final Expression f140850P;

    /* JADX INFO: renamed from: P0 */
    private static final Function3 f140851P0;

    /* JADX INFO: renamed from: Q */
    private static final DivSize.WrapContent f140852Q;

    /* JADX INFO: renamed from: Q0 */
    private static final Function3 f140853Q0;

    /* JADX INFO: renamed from: R */
    private static final Expression f140854R;

    /* JADX INFO: renamed from: R0 */
    private static final Function3 f140855R0;

    /* JADX INFO: renamed from: S */
    private static final DivFixedSize f140856S;

    /* JADX INFO: renamed from: S0 */
    private static final Function3 f140857S0;

    /* JADX INFO: renamed from: T */
    private static final Expression f140858T;

    /* JADX INFO: renamed from: T0 */
    private static final Function3 f140859T0;

    /* JADX INFO: renamed from: U */
    private static final Expression f140860U;

    /* JADX INFO: renamed from: U0 */
    private static final Function3 f140861U0;

    /* JADX INFO: renamed from: V */
    private static final Expression f140862V;

    /* JADX INFO: renamed from: V0 */
    private static final Function3 f140863V0;

    /* JADX INFO: renamed from: W */
    private static final DivSize.MatchParent f140864W;

    /* JADX INFO: renamed from: W0 */
    private static final Function3 f140865W0;

    /* JADX INFO: renamed from: X */
    private static final TypeHelper f140866X;

    /* JADX INFO: renamed from: X0 */
    private static final Function3 f140867X0;

    /* JADX INFO: renamed from: Y */
    private static final TypeHelper f140868Y;

    /* JADX INFO: renamed from: Y0 */
    private static final Function3 f140869Y0;

    /* JADX INFO: renamed from: Z */
    private static final TypeHelper f140870Z;

    /* JADX INFO: renamed from: Z0 */
    private static final Function2 f140871Z0;

    /* JADX INFO: renamed from: a0 */
    private static final TypeHelper f140872a0;

    /* JADX INFO: renamed from: b0 */
    private static final ValueValidator f140873b0;

    /* JADX INFO: renamed from: c0 */
    private static final ValueValidator f140874c0;

    /* JADX INFO: renamed from: d0 */
    private static final ValueValidator f140875d0;

    /* JADX INFO: renamed from: e0 */
    private static final ValueValidator f140876e0;

    /* JADX INFO: renamed from: f0 */
    private static final ValueValidator f140877f0;

    /* JADX INFO: renamed from: g0 */
    private static final ValueValidator f140878g0;

    /* JADX INFO: renamed from: h0 */
    private static final ValueValidator f140879h0;

    /* JADX INFO: renamed from: i0 */
    private static final ValueValidator f140880i0;

    /* JADX INFO: renamed from: j0 */
    private static final ListValidator f140881j0;

    /* JADX INFO: renamed from: k0 */
    private static final ListValidator f140882k0;

    /* JADX INFO: renamed from: l0 */
    private static final Function3 f140883l0;

    /* JADX INFO: renamed from: m0 */
    private static final Function3 f140884m0;

    /* JADX INFO: renamed from: n0 */
    private static final Function3 f140885n0;

    /* JADX INFO: renamed from: o0 */
    private static final Function3 f140886o0;

    /* JADX INFO: renamed from: p0 */
    private static final Function3 f140887p0;

    /* JADX INFO: renamed from: q0 */
    private static final Function3 f140888q0;

    /* JADX INFO: renamed from: r0 */
    private static final Function3 f140889r0;

    /* JADX INFO: renamed from: s0 */
    private static final Function3 f140890s0;

    /* JADX INFO: renamed from: t0 */
    private static final Function3 f140891t0;

    /* JADX INFO: renamed from: u0 */
    private static final Function3 f140892u0;

    /* JADX INFO: renamed from: v0 */
    private static final Function3 f140893v0;

    /* JADX INFO: renamed from: w0 */
    private static final Function3 f140894w0;

    /* JADX INFO: renamed from: x0 */
    private static final Function3 f140895x0;

    /* JADX INFO: renamed from: y0 */
    private static final Function3 f140896y0;

    /* JADX INFO: renamed from: z0 */
    private static final Function3 f140897z0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Field selectedActions;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Field tooltips;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Field transform;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Field transitionChange;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Field transitionIn;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Field transitionOut;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Field transitionTriggers;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Field variableTriggers;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Field variables;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Field visibility;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Field visibilityAction;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Field visibilityActions;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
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
    public final Field defaultItem;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Field disappearActions;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Field extensions;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Field focus;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Field height;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Field id;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Field infiniteScroll;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Field itemBuilder;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Field itemSpacing;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Field items;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Field layoutMode;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Field layoutProvider;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Field margins;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Field orientation;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Field paddings;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Field pageTransformation;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Field restrictParentScroll;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Field reuseId;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Field rowSpan;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        f140848O = companion.m124188a(Double.valueOf(1.0d));
        f140850P = companion.m124188a(0L);
        f140852Q = new DivSize.WrapContent(new DivWrapContentSize(null, null, null, 7, null));
        Boolean bool = Boolean.FALSE;
        f140854R = companion.m124188a(bool);
        int i3 = 1;
        f140856S = new DivFixedSize(null == true ? 1 : 0, companion.m124188a(0L), i3, null == true ? 1 : 0);
        f140858T = companion.m124188a(DivPager.Orientation.HORIZONTAL);
        f140860U = companion.m124188a(bool);
        f140862V = companion.m124188a(DivVisibility.VISIBLE);
        f140864W = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, i3, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f140866X = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f140868Y = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f140870Z = companion2.m123481a(ArraysKt.m150994p0(DivPager.Orientation.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$TYPE_HELPER_ORIENTATION$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivPager.Orientation);
            }
        });
        f140872a0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f140873b0 = new ValueValidator() { // from class: com.yandex.div2.v9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPagerTemplate.m127365l(((Double) obj).doubleValue());
            }
        };
        f140874c0 = new ValueValidator() { // from class: com.yandex.div2.w9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPagerTemplate.m127366m(((Double) obj).doubleValue());
            }
        };
        f140875d0 = new ValueValidator() { // from class: com.yandex.div2.x9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPagerTemplate.m127367n(((Long) obj).longValue());
            }
        };
        f140876e0 = new ValueValidator() { // from class: com.yandex.div2.y9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPagerTemplate.m127368o(((Long) obj).longValue());
            }
        };
        f140877f0 = new ValueValidator() { // from class: com.yandex.div2.z9
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPagerTemplate.m127369p(((Long) obj).longValue());
            }
        };
        f140878g0 = new ValueValidator() { // from class: com.yandex.div2.aa
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPagerTemplate.m127370q(((Long) obj).longValue());
            }
        };
        f140879h0 = new ValueValidator() { // from class: com.yandex.div2.ba
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPagerTemplate.m127371r(((Long) obj).longValue());
            }
        };
        f140880i0 = new ValueValidator() { // from class: com.yandex.div2.ca
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivPagerTemplate.m127372s(((Long) obj).longValue());
            }
        };
        f140881j0 = new ListValidator() { // from class: com.yandex.div2.da
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivPagerTemplate.m127374v(list);
            }
        };
        f140882k0 = new ListValidator() { // from class: com.yandex.div2.ea
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivPagerTemplate.m127373t(list);
            }
        };
        f140883l0 = new Function3<String, JSONObject, ParsingEnvironment, DivAccessibility>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$ACCESSIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibility invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAccessibility) JsonParser.m123345C(json, key, DivAccessibility.INSTANCE.m124609b(), env.getLogger(), env);
            }
        };
        f140884m0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivPagerTemplate.f140866X);
            }
        };
        f140885n0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivPagerTemplate.f140868Y);
            }
        };
        f140886o0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivPagerTemplate.f140874c0, env.getLogger(), env, DivPagerTemplate.f140848O, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivPagerTemplate.f140848O : expressionM123354L;
            }
        };
        f140887p0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivBackground>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$BACKGROUND_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivBackground.INSTANCE.m124916b(), env.getLogger(), env);
            }
        };
        f140888q0 = new Function3<String, JSONObject, ParsingEnvironment, DivBorder>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$BORDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivBorder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivBorder) JsonParser.m123345C(json, key, DivBorder.INSTANCE.m124987b(), env.getLogger(), env);
            }
        };
        f140889r0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$COLUMN_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivPagerTemplate.f140876e0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f140890s0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$DEFAULT_ITEM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivPagerTemplate.f140878g0, env.getLogger(), env, DivPagerTemplate.f140850P, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivPagerTemplate.f140850P : expressionM123354L;
            }
        };
        f140891t0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivDisappearAction>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$DISAPPEAR_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivDisappearAction.INSTANCE.m125563b(), env.getLogger(), env);
            }
        };
        f140892u0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivExtension>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$EXTENSIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivExtension.INSTANCE.m125703b(), env.getLogger(), env);
            }
        };
        f140893v0 = new Function3<String, JSONObject, ParsingEnvironment, DivFocus>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$FOCUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFocus invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivFocus) JsonParser.m123345C(json, key, DivFocus.INSTANCE.m125877b(), env.getLogger(), env);
            }
        };
        f140894w0 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivPagerTemplate.f140852Q : divSize;
            }
        };
        f140895x0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f140896y0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$INFINITE_SCROLL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivPagerTemplate.f140854R, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivPagerTemplate.f140854R : expressionM123356N;
            }
        };
        f140897z0 = new Function3<String, JSONObject, ParsingEnvironment, DivCollectionItemBuilder>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$ITEM_BUILDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivCollectionItemBuilder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivCollectionItemBuilder) JsonParser.m123345C(json, key, DivCollectionItemBuilder.INSTANCE.m125090b(), env.getLogger(), env);
            }
        };
        f140833A0 = new Function3<String, JSONObject, ParsingEnvironment, DivFixedSize>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$ITEM_SPACING_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFixedSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, key, DivFixedSize.INSTANCE.m125855b(), env.getLogger(), env);
                return divFixedSize == null ? DivPagerTemplate.f140856S : divFixedSize;
            }
        };
        f140834B0 = new Function3<String, JSONObject, ParsingEnvironment, List<Div>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$ITEMS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, Div.INSTANCE.m124533b(), env.getLogger(), env);
            }
        };
        f140835C0 = new Function3<String, JSONObject, ParsingEnvironment, DivPagerLayoutMode>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$LAYOUT_MODE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivPagerLayoutMode invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Object objM123381s = JsonParser.m123381s(json, key, DivPagerLayoutMode.INSTANCE.m127327b(), env.getLogger(), env);
                Intrinsics.m151743i(objM123381s, "read(json, key, DivPager…CREATOR, env.logger, env)");
                return (DivPagerLayoutMode) objM123381s;
            }
        };
        f140836D0 = new Function3<String, JSONObject, ParsingEnvironment, DivLayoutProvider>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$LAYOUT_PROVIDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivLayoutProvider invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivLayoutProvider) JsonParser.m123345C(json, key, DivLayoutProvider.INSTANCE.m127068b(), env.getLogger(), env);
            }
        };
        f140837E0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$MARGINS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f140838F0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivPager.Orientation>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$ORIENTATION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivPager.Orientation.INSTANCE.m127317a(), env.getLogger(), env, DivPagerTemplate.f140858T, DivPagerTemplate.f140870Z);
                return expressionM123356N == null ? DivPagerTemplate.f140858T : expressionM123356N;
            }
        };
        f140839G0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$PADDINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f140840H0 = new Function3<String, JSONObject, ParsingEnvironment, DivPageTransformation>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$PAGE_TRANSFORMATION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivPageTransformation invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivPageTransformation) JsonParser.m123345C(json, key, DivPageTransformation.INSTANCE.m127143b(), env.getLogger(), env);
            }
        };
        f140841I0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$RESTRICT_PARENT_SCROLL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivPagerTemplate.f140860U, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivPagerTemplate.f140860U : expressionM123356N;
            }
        };
        f140842J0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$REUSE_ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f140843K0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$ROW_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivPagerTemplate.f140880i0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f140844L0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$SELECTED_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f140845M0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTooltip>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$TOOLTIPS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTooltip.INSTANCE.m129346b(), env.getLogger(), env);
            }
        };
        f140847N0 = new Function3<String, JSONObject, ParsingEnvironment, DivTransform>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$TRANSFORM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTransform invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTransform) JsonParser.m123345C(json, key, DivTransform.INSTANCE.m129380b(), env.getLogger(), env);
            }
        };
        f140849O0 = new Function3<String, JSONObject, ParsingEnvironment, DivChangeTransition>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$TRANSITION_CHANGE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivChangeTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivChangeTransition) JsonParser.m123345C(json, key, DivChangeTransition.INSTANCE.m125061b(), env.getLogger(), env);
            }
        };
        f140851P0 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$TRANSITION_IN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f140853Q0 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$TRANSITION_OUT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f140855R0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTransitionTrigger>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$TRANSITION_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123359Q(json, key, DivTransitionTrigger.INSTANCE.m129400a(), DivPagerTemplate.f140881j0, env.getLogger(), env);
            }
        };
        f140857S0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$TYPE_READER$1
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
        f140859T0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTrigger>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$VARIABLE_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTrigger.INSTANCE.m129410b(), env.getLogger(), env);
            }
        };
        f140861U0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVariable>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$VARIABLES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVariable.INSTANCE.m129469b(), env.getLogger(), env);
            }
        };
        f140863V0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivVisibility>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$VISIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivVisibility.INSTANCE.m129679a(), env.getLogger(), env, DivPagerTemplate.f140862V, DivPagerTemplate.f140872a0);
                return expressionM123356N == null ? DivPagerTemplate.f140862V : expressionM123356N;
            }
        };
        f140865W0 = new Function3<String, JSONObject, ParsingEnvironment, DivVisibilityAction>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$VISIBILITY_ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVisibilityAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivVisibilityAction) JsonParser.m123345C(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f140867X0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVisibilityAction>>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$VISIBILITY_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f140869Y0 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$WIDTH_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivPagerTemplate.f140864W : divSize;
            }
        };
        f140871Z0 = new Function2<ParsingEnvironment, JSONObject, DivPagerTemplate>() { // from class: com.yandex.div2.DivPagerTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivPagerTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivPagerTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivPagerTemplate(ParsingEnvironment env, DivPagerTemplate divPagerTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "accessibility", z2, divPagerTemplate != null ? divPagerTemplate.accessibility : null, DivAccessibilityTemplate.INSTANCE.m124632a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.accessibility = fieldM123435s;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "alignment_horizontal", z2, divPagerTemplate != null ? divPagerTemplate.alignmentHorizontal : null, DivAlignmentHorizontal.INSTANCE.m124788a(), logger, env, f140866X);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…PER_ALIGNMENT_HORIZONTAL)");
        this.alignmentHorizontal = fieldM123439w;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "alignment_vertical", z2, divPagerTemplate != null ? divPagerTemplate.alignmentVertical : null, DivAlignmentVertical.INSTANCE.m124794a(), logger, env, f140868Y);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…ELPER_ALIGNMENT_VERTICAL)");
        this.alignmentVertical = fieldM123439w2;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "alpha", z2, divPagerTemplate != null ? divPagerTemplate.alpha : null, ParsingConvertersKt.m123465c(), f140873b0, logger, env, TypeHelpersKt.f135654d);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.alpha = fieldM123438v;
        Field fieldM123414A = JsonTemplateParser.m123414A(json, C23480G2.f163257g, z2, divPagerTemplate != null ? divPagerTemplate.background : null, DivBackgroundTemplate.INSTANCE.m124928a(), logger, env);
        Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.background = fieldM123414A;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "border", z2, divPagerTemplate != null ? divPagerTemplate.border : null, DivBorderTemplate.INSTANCE.m124997a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.border = fieldM123435s2;
        Field field = divPagerTemplate != null ? divPagerTemplate.columnSpan : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator = f140875d0;
        TypeHelper typeHelper = TypeHelpersKt.f135652b;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "column_span", z2, field, function1M123466d, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.columnSpan = fieldM123438v2;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "default_item", z2, divPagerTemplate != null ? divPagerTemplate.defaultItem : null, ParsingConvertersKt.m123466d(), f140877f0, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.defaultItem = fieldM123438v3;
        Field fieldM123414A2 = JsonTemplateParser.m123414A(json, "disappear_actions", z2, divPagerTemplate != null ? divPagerTemplate.disappearActions : null, DivDisappearActionTemplate.INSTANCE.m125586a(), logger, env);
        Intrinsics.m151743i(fieldM123414A2, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.disappearActions = fieldM123414A2;
        Field fieldM123414A3 = JsonTemplateParser.m123414A(json, "extensions", z2, divPagerTemplate != null ? divPagerTemplate.extensions : null, DivExtensionTemplate.INSTANCE.m125707a(), logger, env);
        Intrinsics.m151743i(fieldM123414A3, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.extensions = fieldM123414A3;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "focus", z2, divPagerTemplate != null ? divPagerTemplate.focus : null, DivFocusTemplate.INSTANCE.m125885a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.focus = fieldM123435s3;
        Field field2 = divPagerTemplate != null ? divPagerTemplate.height : null;
        DivSizeTemplate.Companion companion = DivSizeTemplate.INSTANCE;
        Field fieldM123435s4 = JsonTemplateParser.m123435s(json, "height", z2, field2, companion.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s4, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.height = fieldM123435s4;
        Field fieldM123431o = JsonTemplateParser.m123431o(json, "id", z2, divPagerTemplate != null ? divPagerTemplate.id : null, logger, env);
        Intrinsics.m151743i(fieldM123431o, "readOptionalField(json, … parent?.id, logger, env)");
        this.id = fieldM123431o;
        Field field3 = divPagerTemplate != null ? divPagerTemplate.infiniteScroll : null;
        Function1 function1M123463a = ParsingConvertersKt.m123463a();
        TypeHelper typeHelper2 = TypeHelpersKt.f135651a;
        Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "infinite_scroll", z2, field3, function1M123463a, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.infiniteScroll = fieldM123439w3;
        Field fieldM123435s5 = JsonTemplateParser.m123435s(json, "item_builder", z2, divPagerTemplate != null ? divPagerTemplate.itemBuilder : null, DivCollectionItemBuilderTemplate.INSTANCE.m125105a(), logger, env);
        Intrinsics.m151743i(fieldM123435s5, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.itemBuilder = fieldM123435s5;
        Field fieldM123435s6 = JsonTemplateParser.m123435s(json, "item_spacing", z2, divPagerTemplate != null ? divPagerTemplate.itemSpacing : null, DivFixedSizeTemplate.INSTANCE.m125868a(), logger, env);
        Intrinsics.m151743i(fieldM123435s6, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.itemSpacing = fieldM123435s6;
        Field fieldM123414A4 = JsonTemplateParser.m123414A(json, "items", z2, divPagerTemplate != null ? divPagerTemplate.items : null, DivTemplate.INSTANCE.m128843a(), logger, env);
        Intrinsics.m151743i(fieldM123414A4, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.items = fieldM123414A4;
        Field fieldM123424h = JsonTemplateParser.m123424h(json, "layout_mode", z2, divPagerTemplate != null ? divPagerTemplate.layoutMode : null, DivPagerLayoutModeTemplate.INSTANCE.m127336a(), logger, env);
        Intrinsics.m151743i(fieldM123424h, "readField(json, \"layout_…ate.CREATOR, logger, env)");
        this.layoutMode = fieldM123424h;
        Field fieldM123435s7 = JsonTemplateParser.m123435s(json, "layout_provider", z2, divPagerTemplate != null ? divPagerTemplate.layoutProvider : null, DivLayoutProviderTemplate.INSTANCE.m127072a(), logger, env);
        Intrinsics.m151743i(fieldM123435s7, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.layoutProvider = fieldM123435s7;
        Field field4 = divPagerTemplate != null ? divPagerTemplate.margins : null;
        DivEdgeInsetsTemplate.Companion companion2 = DivEdgeInsetsTemplate.INSTANCE;
        Field fieldM123435s8 = JsonTemplateParser.m123435s(json, "margins", z2, field4, companion2.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s8, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.margins = fieldM123435s8;
        Field fieldM123439w4 = JsonTemplateParser.m123439w(json, "orientation", z2, divPagerTemplate != null ? divPagerTemplate.orientation : null, DivPager.Orientation.INSTANCE.m127317a(), logger, env, f140870Z);
        Intrinsics.m151743i(fieldM123439w4, "readOptionalFieldWithExp… TYPE_HELPER_ORIENTATION)");
        this.orientation = fieldM123439w4;
        Field fieldM123435s9 = JsonTemplateParser.m123435s(json, "paddings", z2, divPagerTemplate != null ? divPagerTemplate.paddings : null, companion2.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s9, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.paddings = fieldM123435s9;
        Field fieldM123435s10 = JsonTemplateParser.m123435s(json, "page_transformation", z2, divPagerTemplate != null ? divPagerTemplate.pageTransformation : null, DivPageTransformationTemplate.INSTANCE.m127271a(), logger, env);
        Intrinsics.m151743i(fieldM123435s10, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.pageTransformation = fieldM123435s10;
        Field fieldM123439w5 = JsonTemplateParser.m123439w(json, "restrict_parent_scroll", z2, divPagerTemplate != null ? divPagerTemplate.restrictParentScroll : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123439w5, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.restrictParentScroll = fieldM123439w5;
        Field fieldM123437u = JsonTemplateParser.m123437u(json, "reuse_id", z2, divPagerTemplate != null ? divPagerTemplate.reuseId : null, logger, env, TypeHelpersKt.f135653c);
        Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.reuseId = fieldM123437u;
        Field fieldM123438v4 = JsonTemplateParser.m123438v(json, "row_span", z2, divPagerTemplate != null ? divPagerTemplate.rowSpan : null, ParsingConvertersKt.m123466d(), f140879h0, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.rowSpan = fieldM123438v4;
        Field fieldM123414A5 = JsonTemplateParser.m123414A(json, "selected_actions", z2, divPagerTemplate != null ? divPagerTemplate.selectedActions : null, DivActionTemplate.INSTANCE.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A5, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.selectedActions = fieldM123414A5;
        Field fieldM123414A6 = JsonTemplateParser.m123414A(json, "tooltips", z2, divPagerTemplate != null ? divPagerTemplate.tooltips : null, DivTooltipTemplate.INSTANCE.m129365a(), logger, env);
        Intrinsics.m151743i(fieldM123414A6, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.tooltips = fieldM123414A6;
        Field fieldM123435s11 = JsonTemplateParser.m123435s(json, "transform", z2, divPagerTemplate != null ? divPagerTemplate.transform : null, DivTransformTemplate.INSTANCE.m129386a(), logger, env);
        Intrinsics.m151743i(fieldM123435s11, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transform = fieldM123435s11;
        Field fieldM123435s12 = JsonTemplateParser.m123435s(json, "transition_change", z2, divPagerTemplate != null ? divPagerTemplate.transitionChange : null, DivChangeTransitionTemplate.INSTANCE.m125070a(), logger, env);
        Intrinsics.m151743i(fieldM123435s12, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionChange = fieldM123435s12;
        Field field5 = divPagerTemplate != null ? divPagerTemplate.transitionIn : null;
        DivAppearanceTransitionTemplate.Companion companion3 = DivAppearanceTransitionTemplate.INSTANCE;
        Field fieldM123435s13 = JsonTemplateParser.m123435s(json, "transition_in", z2, field5, companion3.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s13, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionIn = fieldM123435s13;
        Field fieldM123435s14 = JsonTemplateParser.m123435s(json, "transition_out", z2, divPagerTemplate != null ? divPagerTemplate.transitionOut : null, companion3.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s14, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionOut = fieldM123435s14;
        Field fieldM123441y = JsonTemplateParser.m123441y(json, "transition_triggers", z2, divPagerTemplate != null ? divPagerTemplate.transitionTriggers : null, DivTransitionTrigger.INSTANCE.m129400a(), f140882k0, logger, env);
        Intrinsics.m151743i(fieldM123441y, "readOptionalListField(js…E_VALIDATOR, logger, env)");
        this.transitionTriggers = fieldM123441y;
        Field fieldM123414A7 = JsonTemplateParser.m123414A(json, "variable_triggers", z2, divPagerTemplate != null ? divPagerTemplate.variableTriggers : null, DivTriggerTemplate.INSTANCE.m129429a(), logger, env);
        Intrinsics.m151743i(fieldM123414A7, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variableTriggers = fieldM123414A7;
        Field fieldM123414A8 = JsonTemplateParser.m123414A(json, "variables", z2, divPagerTemplate != null ? divPagerTemplate.variables : null, DivVariableTemplate.INSTANCE.m129484a(), logger, env);
        Intrinsics.m151743i(fieldM123414A8, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variables = fieldM123414A8;
        Field fieldM123439w6 = JsonTemplateParser.m123439w(json, "visibility", z2, divPagerTemplate != null ? divPagerTemplate.visibility : null, DivVisibility.INSTANCE.m129679a(), logger, env, f140872a0);
        Intrinsics.m151743i(fieldM123439w6, "readOptionalFieldWithExp…, TYPE_HELPER_VISIBILITY)");
        this.visibility = fieldM123439w6;
        Field field6 = divPagerTemplate != null ? divPagerTemplate.visibilityAction : null;
        DivVisibilityActionTemplate.Companion companion4 = DivVisibilityActionTemplate.INSTANCE;
        Field fieldM123435s15 = JsonTemplateParser.m123435s(json, "visibility_action", z2, field6, companion4.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123435s15, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.visibilityAction = fieldM123435s15;
        Field fieldM123414A9 = JsonTemplateParser.m123414A(json, "visibility_actions", z2, divPagerTemplate != null ? divPagerTemplate.visibilityActions : null, companion4.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123414A9, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.visibilityActions = fieldM123414A9;
        Field fieldM123435s16 = JsonTemplateParser.m123435s(json, "width", z2, divPagerTemplate != null ? divPagerTemplate.width : null, companion.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s16, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.width = fieldM123435s16;
    }

    public /* synthetic */ DivPagerTemplate(ParsingEnvironment parsingEnvironment, DivPagerTemplate divPagerTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divPagerTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m127365l(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m127366m(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m127367n(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m127368o(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m127369p(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final boolean m127370q(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final boolean m127371r(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final boolean m127372s(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final boolean m127373t(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final boolean m127374v(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public DivPager mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivAccessibility divAccessibility = (DivAccessibility) FieldKt.m123518h(this.accessibility, env, "accessibility", rawData, f140883l0);
        Expression expression = (Expression) FieldKt.m123515e(this.alignmentHorizontal, env, "alignment_horizontal", rawData, f140884m0);
        Expression expression2 = (Expression) FieldKt.m123515e(this.alignmentVertical, env, "alignment_vertical", rawData, f140885n0);
        Expression expression3 = (Expression) FieldKt.m123515e(this.alpha, env, "alpha", rawData, f140886o0);
        if (expression3 == null) {
            expression3 = f140848O;
        }
        Expression expression4 = expression3;
        List listM123520j = FieldKt.m123520j(this.background, env, C23480G2.f163257g, rawData, null, f140887p0, 8, null);
        DivBorder divBorder = (DivBorder) FieldKt.m123518h(this.border, env, "border", rawData, f140888q0);
        Expression expression5 = (Expression) FieldKt.m123515e(this.columnSpan, env, "column_span", rawData, f140889r0);
        Expression expression6 = (Expression) FieldKt.m123515e(this.defaultItem, env, "default_item", rawData, f140890s0);
        if (expression6 == null) {
            expression6 = f140850P;
        }
        Expression expression7 = expression6;
        List listM123520j2 = FieldKt.m123520j(this.disappearActions, env, "disappear_actions", rawData, null, f140891t0, 8, null);
        List listM123520j3 = FieldKt.m123520j(this.extensions, env, "extensions", rawData, null, f140892u0, 8, null);
        DivFocus divFocus = (DivFocus) FieldKt.m123518h(this.focus, env, "focus", rawData, f140893v0);
        DivSize divSize = (DivSize) FieldKt.m123518h(this.height, env, "height", rawData, f140894w0);
        if (divSize == null) {
            divSize = f140852Q;
        }
        DivSize divSize2 = divSize;
        String str = (String) FieldKt.m123515e(this.id, env, "id", rawData, f140895x0);
        Expression expression8 = (Expression) FieldKt.m123515e(this.infiniteScroll, env, "infinite_scroll", rawData, f140896y0);
        if (expression8 == null) {
            expression8 = f140854R;
        }
        Expression expression9 = expression8;
        DivCollectionItemBuilder divCollectionItemBuilder = (DivCollectionItemBuilder) FieldKt.m123518h(this.itemBuilder, env, "item_builder", rawData, f140897z0);
        DivFixedSize divFixedSize = (DivFixedSize) FieldKt.m123518h(this.itemSpacing, env, "item_spacing", rawData, f140833A0);
        if (divFixedSize == null) {
            divFixedSize = f140856S;
        }
        DivFixedSize divFixedSize2 = divFixedSize;
        List listM123520j4 = FieldKt.m123520j(this.items, env, "items", rawData, null, f140834B0, 8, null);
        DivPagerLayoutMode divPagerLayoutMode = (DivPagerLayoutMode) FieldKt.m123521k(this.layoutMode, env, "layout_mode", rawData, f140835C0);
        DivLayoutProvider divLayoutProvider = (DivLayoutProvider) FieldKt.m123518h(this.layoutProvider, env, "layout_provider", rawData, f140836D0);
        DivEdgeInsets divEdgeInsets = (DivEdgeInsets) FieldKt.m123518h(this.margins, env, "margins", rawData, f140837E0);
        Expression expression10 = (Expression) FieldKt.m123515e(this.orientation, env, "orientation", rawData, f140838F0);
        if (expression10 == null) {
            expression10 = f140858T;
        }
        Expression expression11 = expression10;
        DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) FieldKt.m123518h(this.paddings, env, "paddings", rawData, f140839G0);
        DivPageTransformation divPageTransformation = (DivPageTransformation) FieldKt.m123518h(this.pageTransformation, env, "page_transformation", rawData, f140840H0);
        Expression expression12 = (Expression) FieldKt.m123515e(this.restrictParentScroll, env, "restrict_parent_scroll", rawData, f140841I0);
        if (expression12 == null) {
            expression12 = f140860U;
        }
        Expression expression13 = expression12;
        Expression expression14 = (Expression) FieldKt.m123515e(this.reuseId, env, "reuse_id", rawData, f140842J0);
        Expression expression15 = (Expression) FieldKt.m123515e(this.rowSpan, env, "row_span", rawData, f140843K0);
        List listM123520j5 = FieldKt.m123520j(this.selectedActions, env, "selected_actions", rawData, null, f140844L0, 8, null);
        List listM123520j6 = FieldKt.m123520j(this.tooltips, env, "tooltips", rawData, null, f140845M0, 8, null);
        DivTransform divTransform = (DivTransform) FieldKt.m123518h(this.transform, env, "transform", rawData, f140847N0);
        DivChangeTransition divChangeTransition = (DivChangeTransition) FieldKt.m123518h(this.transitionChange, env, "transition_change", rawData, f140849O0);
        DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) FieldKt.m123518h(this.transitionIn, env, "transition_in", rawData, f140851P0);
        DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) FieldKt.m123518h(this.transitionOut, env, "transition_out", rawData, f140853Q0);
        List listM123517g = FieldKt.m123517g(this.transitionTriggers, env, "transition_triggers", rawData, f140881j0, f140855R0);
        List listM123520j7 = FieldKt.m123520j(this.variableTriggers, env, "variable_triggers", rawData, null, f140859T0, 8, null);
        List listM123520j8 = FieldKt.m123520j(this.variables, env, "variables", rawData, null, f140861U0, 8, null);
        Expression expression16 = (Expression) FieldKt.m123515e(this.visibility, env, "visibility", rawData, f140863V0);
        if (expression16 == null) {
            expression16 = f140862V;
        }
        Expression expression17 = expression16;
        DivVisibilityAction divVisibilityAction = (DivVisibilityAction) FieldKt.m123518h(this.visibilityAction, env, "visibility_action", rawData, f140865W0);
        List listM123520j9 = FieldKt.m123520j(this.visibilityActions, env, "visibility_actions", rawData, null, f140867X0, 8, null);
        DivSize divSize3 = (DivSize) FieldKt.m123518h(this.width, env, "width", rawData, f140869Y0);
        if (divSize3 == null) {
            divSize3 = f140864W;
        }
        return new DivPager(divAccessibility, expression, expression2, expression4, listM123520j, divBorder, expression5, expression7, listM123520j2, listM123520j3, divFocus, divSize2, str, expression9, divCollectionItemBuilder, divFixedSize2, listM123520j4, divPagerLayoutMode, divLayoutProvider, divEdgeInsets, expression11, divEdgeInsets2, divPageTransformation, expression13, expression14, expression15, listM123520j5, listM123520j6, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123517g, listM123520j7, listM123520j8, expression17, divVisibilityAction, listM123520j9, divSize3);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "accessibility", this.accessibility);
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_horizontal", this.alignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivPagerTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_vertical", this.alignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivPagerTemplate$writeToJSON$2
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
        JsonTemplateParserKt.m123447e(jSONObject, "default_item", this.defaultItem);
        JsonTemplateParserKt.m123449g(jSONObject, "disappear_actions", this.disappearActions);
        JsonTemplateParserKt.m123449g(jSONObject, "extensions", this.extensions);
        JsonTemplateParserKt.m123451i(jSONObject, "focus", this.focus);
        JsonTemplateParserKt.m123451i(jSONObject, "height", this.height);
        JsonTemplateParserKt.m123446d(jSONObject, "id", this.id, null, 4, null);
        JsonTemplateParserKt.m123447e(jSONObject, "infinite_scroll", this.infiniteScroll);
        JsonTemplateParserKt.m123451i(jSONObject, "item_builder", this.itemBuilder);
        JsonTemplateParserKt.m123451i(jSONObject, "item_spacing", this.itemSpacing);
        JsonTemplateParserKt.m123449g(jSONObject, "items", this.items);
        JsonTemplateParserKt.m123451i(jSONObject, "layout_mode", this.layoutMode);
        JsonTemplateParserKt.m123451i(jSONObject, "layout_provider", this.layoutProvider);
        JsonTemplateParserKt.m123451i(jSONObject, "margins", this.margins);
        JsonTemplateParserKt.m123448f(jSONObject, "orientation", this.orientation, new Function1<DivPager.Orientation, String>() { // from class: com.yandex.div2.DivPagerTemplate$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivPager.Orientation v2) {
                Intrinsics.m151744j(v2, "v");
                return DivPager.Orientation.INSTANCE.m127318b(v2);
            }
        });
        JsonTemplateParserKt.m123451i(jSONObject, "paddings", this.paddings);
        JsonTemplateParserKt.m123451i(jSONObject, "page_transformation", this.pageTransformation);
        JsonTemplateParserKt.m123447e(jSONObject, "restrict_parent_scroll", this.restrictParentScroll);
        JsonTemplateParserKt.m123447e(jSONObject, "reuse_id", this.reuseId);
        JsonTemplateParserKt.m123447e(jSONObject, "row_span", this.rowSpan);
        JsonTemplateParserKt.m123449g(jSONObject, "selected_actions", this.selectedActions);
        JsonTemplateParserKt.m123449g(jSONObject, "tooltips", this.tooltips);
        JsonTemplateParserKt.m123451i(jSONObject, "transform", this.transform);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_change", this.transitionChange);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_in", this.transitionIn);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_out", this.transitionOut);
        JsonTemplateParserKt.m123450h(jSONObject, "transition_triggers", this.transitionTriggers, new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivPagerTemplate$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "pager", null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "variable_triggers", this.variableTriggers);
        JsonTemplateParserKt.m123449g(jSONObject, "variables", this.variables);
        JsonTemplateParserKt.m123448f(jSONObject, "visibility", this.visibility, new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivPagerTemplate$writeToJSON$5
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
