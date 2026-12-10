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
@Metadata(m150670d1 = {"\u0000´\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u0094\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002\u0095\u0001B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0015R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0015R \u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0015R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0015R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020-0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u0015R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0015R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002030\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010\u0015R \u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0015R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0015R \u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0015R \u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010\u0015R \u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b@\u0010\u0015R \u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0015R \u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u0010\u0015R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020H0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0015R\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020K0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bL\u0010\u0015R \u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020O0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bP\u0010\u0015R \u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bS\u0010\u0015R\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020U0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bV\u0010\u0015R \u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bX\u0010\u0015R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020Z0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0015R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020Z0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u0010\u0015R \u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b`\u0010\u0015R \u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bb\u0010\u0015R \u0010e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020O0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bd\u0010\u0015R \u0010g\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020O0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bf\u0010\u0015R \u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002060 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bh\u0010\u0015R \u0010l\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020j0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bk\u0010\u0015R \u0010n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bm\u0010\u0015R \u0010p\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bo\u0010\u0015R \u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020q0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\br\u0010\u0015R \u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020t0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bu\u0010\u0015R\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020w0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bx\u0010\u0015R\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020z0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b{\u0010\u0015R\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020}0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b~\u0010\u0015R\u001c\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020}0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u0015R\"\u0010\u0083\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0082\u00010\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R#\u0010\u0086\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0084\u00010\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u0015R#\u0010\u0089\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0087\u00010\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010\u0015R#\u0010\u008c\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008a\u00010 0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\u0015R\u001d\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010\u0015R#\u0010\u0091\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008d\u00010\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010\u0015R\u001c\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020K0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010\u0015¨\u0006\u0096\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivImageTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivImage;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivImageTemplate;ZLorg/json/JSONObject;)V", "rawData", "P", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivImage;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivAccessibilityTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "accessibility", "Lcom/yandex/div2/DivActionTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "action", "Lcom/yandex/div2/DivAnimationTemplate;", "c", "actionAnimation", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "actions", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "e", "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "f", "alignmentVertical", "", "g", "alpha", "Lcom/yandex/div2/DivFadeTransitionTemplate;", "h", "appearanceAnimation", "Lcom/yandex/div2/DivAspectTemplate;", "i", "aspect", "Lcom/yandex/div2/DivBackgroundTemplate;", "j", C23480G2.f163257g, "Lcom/yandex/div2/DivBorderTemplate;", CampaignEx.JSON_KEY_AD_K, "border", "", "l", "columnSpan", "m", "contentAlignmentHorizontal", C13832nb.f102296q, "contentAlignmentVertical", "Lcom/yandex/div2/DivDisappearActionTemplate;", "o", "disappearActions", TtmlNode.TAG_P, "doubletapActions", "Lcom/yandex/div2/DivExtensionTemplate;", CampaignEx.JSON_KEY_AD_Q, "extensions", "Lcom/yandex/div2/DivFilterTemplate;", "r", "filters", "Lcom/yandex/div2/DivFocusTemplate;", "s", "focus", "Lcom/yandex/div2/DivSizeTemplate;", "t", "height", "highPriorityPreviewShow", "", "v", "id", "Landroid/net/Uri;", "w", "imageUrl", "Lcom/yandex/div2/DivLayoutProviderTemplate;", "x", "layoutProvider", "y", "longtapActions", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", "z", "margins", "A", "paddings", "", "B", "placeholderColor", "C", "preloadRequired", "D", "preview", "E", "reuseId", "F", "rowSpan", "Lcom/yandex/div2/DivImageScale;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "scale", "H", "selectedActions", "I", "tintColor", "Lcom/yandex/div2/DivBlendMode;", "J", "tintMode", "Lcom/yandex/div2/DivTooltipTemplate;", "K", "tooltips", "Lcom/yandex/div2/DivTransformTemplate;", "L", "transform", "Lcom/yandex/div2/DivChangeTransitionTemplate;", "M", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransitionTemplate;", "N", "transitionIn", "O", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "transitionTriggers", "Lcom/yandex/div2/DivTriggerTemplate;", "Q", "variableTriggers", "Lcom/yandex/div2/DivVariableTemplate;", "R", "variables", "Lcom/yandex/div2/DivVisibility;", "S", "visibility", "Lcom/yandex/div2/DivVisibilityActionTemplate;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "visibilityAction", "U", "visibilityActions", "V", "width", "W", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivImageTemplate implements JSONSerializable, JsonTemplate<DivImage> {

    /* JADX INFO: renamed from: A0 */
    private static final Function3 f139599A0;

    /* JADX INFO: renamed from: B0 */
    private static final Function3 f139600B0;

    /* JADX INFO: renamed from: C0 */
    private static final Function3 f139601C0;

    /* JADX INFO: renamed from: D0 */
    private static final Function3 f139602D0;

    /* JADX INFO: renamed from: E0 */
    private static final Function3 f139603E0;

    /* JADX INFO: renamed from: F0 */
    private static final Function3 f139604F0;

    /* JADX INFO: renamed from: G0 */
    private static final Function3 f139605G0;

    /* JADX INFO: renamed from: H0 */
    private static final Function3 f139606H0;

    /* JADX INFO: renamed from: I0 */
    private static final Function3 f139607I0;

    /* JADX INFO: renamed from: J0 */
    private static final Function3 f139608J0;

    /* JADX INFO: renamed from: K0 */
    private static final Function3 f139609K0;

    /* JADX INFO: renamed from: L0 */
    private static final Function3 f139610L0;

    /* JADX INFO: renamed from: M0 */
    private static final Function3 f139611M0;

    /* JADX INFO: renamed from: N0 */
    private static final Function3 f139612N0;

    /* JADX INFO: renamed from: O0 */
    private static final Function3 f139613O0;

    /* JADX INFO: renamed from: P0 */
    private static final Function3 f139614P0;

    /* JADX INFO: renamed from: Q0 */
    private static final Function3 f139615Q0;

    /* JADX INFO: renamed from: R0 */
    private static final Function3 f139616R0;

    /* JADX INFO: renamed from: S0 */
    private static final Function3 f139617S0;

    /* JADX INFO: renamed from: T0 */
    private static final Function3 f139618T0;

    /* JADX INFO: renamed from: U0 */
    private static final Function3 f139619U0;

    /* JADX INFO: renamed from: V0 */
    private static final Function3 f139620V0;

    /* JADX INFO: renamed from: W0 */
    private static final Function3 f139622W0;

    /* JADX INFO: renamed from: X */
    private static final DivAnimation f139623X;

    /* JADX INFO: renamed from: X0 */
    private static final Function3 f139624X0;

    /* JADX INFO: renamed from: Y */
    private static final Expression f139625Y;

    /* JADX INFO: renamed from: Y0 */
    private static final Function3 f139626Y0;

    /* JADX INFO: renamed from: Z */
    private static final Expression f139627Z;

    /* JADX INFO: renamed from: Z0 */
    private static final Function3 f139628Z0;

    /* JADX INFO: renamed from: a0 */
    private static final Expression f139629a0;

    /* JADX INFO: renamed from: a1 */
    private static final Function3 f139630a1;

    /* JADX INFO: renamed from: b0 */
    private static final DivSize.WrapContent f139631b0;

    /* JADX INFO: renamed from: b1 */
    private static final Function3 f139632b1;

    /* JADX INFO: renamed from: c0 */
    private static final Expression f139633c0;

    /* JADX INFO: renamed from: c1 */
    private static final Function3 f139634c1;

    /* JADX INFO: renamed from: d0 */
    private static final Expression f139635d0;

    /* JADX INFO: renamed from: d1 */
    private static final Function3 f139636d1;

    /* JADX INFO: renamed from: e0 */
    private static final Expression f139637e0;

    /* JADX INFO: renamed from: e1 */
    private static final Function3 f139638e1;

    /* JADX INFO: renamed from: f0 */
    private static final Expression f139639f0;

    /* JADX INFO: renamed from: f1 */
    private static final Function3 f139640f1;

    /* JADX INFO: renamed from: g0 */
    private static final Expression f139641g0;

    /* JADX INFO: renamed from: g1 */
    private static final Function3 f139642g1;

    /* JADX INFO: renamed from: h0 */
    private static final Expression f139643h0;

    /* JADX INFO: renamed from: h1 */
    private static final Function3 f139644h1;

    /* JADX INFO: renamed from: i0 */
    private static final DivSize.MatchParent f139645i0;

    /* JADX INFO: renamed from: i1 */
    private static final Function3 f139646i1;

    /* JADX INFO: renamed from: j0 */
    private static final TypeHelper f139647j0;

    /* JADX INFO: renamed from: j1 */
    private static final Function3 f139648j1;

    /* JADX INFO: renamed from: k0 */
    private static final TypeHelper f139649k0;

    /* JADX INFO: renamed from: k1 */
    private static final Function3 f139650k1;

    /* JADX INFO: renamed from: l0 */
    private static final TypeHelper f139651l0;

    /* JADX INFO: renamed from: l1 */
    private static final Function3 f139652l1;

    /* JADX INFO: renamed from: m0 */
    private static final TypeHelper f139653m0;

    /* JADX INFO: renamed from: m1 */
    private static final Function3 f139654m1;

    /* JADX INFO: renamed from: n0 */
    private static final TypeHelper f139655n0;

    /* JADX INFO: renamed from: n1 */
    private static final Function3 f139656n1;

    /* JADX INFO: renamed from: o0 */
    private static final TypeHelper f139657o0;

    /* JADX INFO: renamed from: o1 */
    private static final Function3 f139658o1;

    /* JADX INFO: renamed from: p0 */
    private static final TypeHelper f139659p0;

    /* JADX INFO: renamed from: p1 */
    private static final Function3 f139660p1;

    /* JADX INFO: renamed from: q0 */
    private static final ValueValidator f139661q0;

    /* JADX INFO: renamed from: q1 */
    private static final Function3 f139662q1;

    /* JADX INFO: renamed from: r0 */
    private static final ValueValidator f139663r0;

    /* JADX INFO: renamed from: r1 */
    private static final Function3 f139664r1;

    /* JADX INFO: renamed from: s0 */
    private static final ValueValidator f139665s0;

    /* JADX INFO: renamed from: s1 */
    private static final Function3 f139666s1;

    /* JADX INFO: renamed from: t0 */
    private static final ValueValidator f139667t0;

    /* JADX INFO: renamed from: t1 */
    private static final Function3 f139668t1;

    /* JADX INFO: renamed from: u0 */
    private static final ValueValidator f139669u0;

    /* JADX INFO: renamed from: u1 */
    private static final Function3 f139670u1;

    /* JADX INFO: renamed from: v0 */
    private static final ValueValidator f139671v0;

    /* JADX INFO: renamed from: v1 */
    private static final Function2 f139672v1;

    /* JADX INFO: renamed from: w0 */
    private static final ListValidator f139673w0;

    /* JADX INFO: renamed from: x0 */
    private static final ListValidator f139674x0;

    /* JADX INFO: renamed from: y0 */
    private static final Function3 f139675y0;

    /* JADX INFO: renamed from: z0 */
    private static final Function3 f139676z0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Field paddings;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Field placeholderColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Field preloadRequired;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Field preview;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Field reuseId;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Field rowSpan;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Field scale;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Field selectedActions;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Field tintColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Field tintMode;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Field tooltips;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Field transform;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final Field transitionChange;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Field transitionIn;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Field transitionOut;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final Field transitionTriggers;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final Field variableTriggers;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final Field variables;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final Field visibility;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final Field visibilityAction;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final Field visibilityActions;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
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
    public final Field appearanceAnimation;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Field aspect;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Field background;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Field border;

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
    public final Field filters;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Field focus;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Field height;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Field highPriorityPreviewShow;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Field id;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Field imageUrl;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Field layoutProvider;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Field longtapActions;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Field margins;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Expression.Companion companion = Expression.INSTANCE;
        Expression expressionM124188a = companion.m124188a(100L);
        Expression expressionM124188a2 = companion.m124188a(Double.valueOf(0.6d));
        Expression expressionM124188a3 = companion.m124188a(DivAnimation.Name.FADE);
        Double dValueOf = Double.valueOf(1.0d);
        f139623X = new DivAnimation(expressionM124188a, expressionM124188a2, null, null, expressionM124188a3, null, null, companion.m124188a(dValueOf), 108, null);
        f139625Y = companion.m124188a(dValueOf);
        f139627Z = companion.m124188a(DivAlignmentHorizontal.CENTER);
        f139629a0 = companion.m124188a(DivAlignmentVertical.CENTER);
        f139631b0 = new DivSize.WrapContent(new DivWrapContentSize(null, null, null == true ? 1 : 0, 7, null));
        Boolean bool = Boolean.FALSE;
        f139633c0 = companion.m124188a(bool);
        f139635d0 = companion.m124188a(335544320);
        f139637e0 = companion.m124188a(bool);
        f139639f0 = companion.m124188a(DivImageScale.FILL);
        f139641g0 = companion.m124188a(DivBlendMode.SOURCE_IN);
        f139643h0 = companion.m124188a(DivVisibility.VISIBLE);
        f139645i0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f139647j0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f139649k0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f139651l0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TYPE_HELPER_CONTENT_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f139653m0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TYPE_HELPER_CONTENT_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f139655n0 = companion2.m123481a(ArraysKt.m150994p0(DivImageScale.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TYPE_HELPER_SCALE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivImageScale);
            }
        });
        f139657o0 = companion2.m123481a(ArraysKt.m150994p0(DivBlendMode.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TYPE_HELPER_TINT_MODE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivBlendMode);
            }
        });
        f139659p0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f139661q0 = new ValueValidator() { // from class: com.yandex.div2.i6
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivImageTemplate.m126516j(((Double) obj).doubleValue());
            }
        };
        f139663r0 = new ValueValidator() { // from class: com.yandex.div2.j6
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivImageTemplate.m126517k(((Double) obj).doubleValue());
            }
        };
        f139665s0 = new ValueValidator() { // from class: com.yandex.div2.k6
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivImageTemplate.m126518l(((Long) obj).longValue());
            }
        };
        f139667t0 = new ValueValidator() { // from class: com.yandex.div2.l6
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivImageTemplate.m126519m(((Long) obj).longValue());
            }
        };
        f139669u0 = new ValueValidator() { // from class: com.yandex.div2.m6
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivImageTemplate.m126520n(((Long) obj).longValue());
            }
        };
        f139671v0 = new ValueValidator() { // from class: com.yandex.div2.n6
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivImageTemplate.m126521o(((Long) obj).longValue());
            }
        };
        f139673w0 = new ListValidator() { // from class: com.yandex.div2.o6
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivImageTemplate.m126523q(list);
            }
        };
        f139674x0 = new ListValidator() { // from class: com.yandex.div2.p6
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivImageTemplate.m126522p(list);
            }
        };
        f139675y0 = new Function3<String, JSONObject, ParsingEnvironment, DivAccessibility>() { // from class: com.yandex.div2.DivImageTemplate$Companion$ACCESSIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibility invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAccessibility) JsonParser.m123345C(json, key, DivAccessibility.INSTANCE.m124609b(), env.getLogger(), env);
            }
        };
        f139676z0 = new Function3<String, JSONObject, ParsingEnvironment, DivAction>() { // from class: com.yandex.div2.DivImageTemplate$Companion$ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAction) JsonParser.m123345C(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f139599A0 = new Function3<String, JSONObject, ParsingEnvironment, DivAnimation>() { // from class: com.yandex.div2.DivImageTemplate$Companion$ACTION_ANIMATION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAnimation invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivAnimation divAnimation = (DivAnimation) JsonParser.m123345C(json, key, DivAnimation.INSTANCE.m124812b(), env.getLogger(), env);
                return divAnimation == null ? DivImageTemplate.f139623X : divAnimation;
            }
        };
        f139600B0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f139601C0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivImageTemplate.f139647j0);
            }
        };
        f139602D0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivImageTemplate.f139649k0);
            }
        };
        f139603E0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivImageTemplate.f139663r0, env.getLogger(), env, DivImageTemplate.f139625Y, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivImageTemplate.f139625Y : expressionM123354L;
            }
        };
        f139604F0 = new Function3<String, JSONObject, ParsingEnvironment, DivFadeTransition>() { // from class: com.yandex.div2.DivImageTemplate$Companion$APPEARANCE_ANIMATION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFadeTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivFadeTransition) JsonParser.m123345C(json, key, DivFadeTransition.INSTANCE.m125730b(), env.getLogger(), env);
            }
        };
        f139605G0 = new Function3<String, JSONObject, ParsingEnvironment, DivAspect>() { // from class: com.yandex.div2.DivImageTemplate$Companion$ASPECT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAspect invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAspect) JsonParser.m123345C(json, key, DivAspect.INSTANCE.m124902b(), env.getLogger(), env);
            }
        };
        f139606H0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivBackground>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$BACKGROUND_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivBackground.INSTANCE.m124916b(), env.getLogger(), env);
            }
        };
        f139607I0 = new Function3<String, JSONObject, ParsingEnvironment, DivBorder>() { // from class: com.yandex.div2.DivImageTemplate$Companion$BORDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivBorder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivBorder) JsonParser.m123345C(json, key, DivBorder.INSTANCE.m124987b(), env.getLogger(), env);
            }
        };
        f139608J0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$COLUMN_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivImageTemplate.f139667t0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f139609K0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$CONTENT_ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivImageTemplate.f139627Z, DivImageTemplate.f139651l0);
                return expressionM123356N == null ? DivImageTemplate.f139627Z : expressionM123356N;
            }
        };
        f139610L0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$CONTENT_ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivImageTemplate.f139629a0, DivImageTemplate.f139653m0);
                return expressionM123356N == null ? DivImageTemplate.f139629a0 : expressionM123356N;
            }
        };
        f139611M0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivDisappearAction>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$DISAPPEAR_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivDisappearAction.INSTANCE.m125563b(), env.getLogger(), env);
            }
        };
        f139612N0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$DOUBLETAP_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f139613O0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivExtension>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$EXTENSIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivExtension.INSTANCE.m125703b(), env.getLogger(), env);
            }
        };
        f139614P0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivFilter>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$FILTERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivFilter.INSTANCE.m125768b(), env.getLogger(), env);
            }
        };
        f139615Q0 = new Function3<String, JSONObject, ParsingEnvironment, DivFocus>() { // from class: com.yandex.div2.DivImageTemplate$Companion$FOCUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFocus invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivFocus) JsonParser.m123345C(json, key, DivFocus.INSTANCE.m125877b(), env.getLogger(), env);
            }
        };
        f139616R0 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivImageTemplate$Companion$HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivImageTemplate.f139631b0 : divSize;
            }
        };
        f139617S0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$HIGH_PRIORITY_PREVIEW_SHOW_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivImageTemplate.f139633c0, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivImageTemplate.f139633c0 : expressionM123356N;
            }
        };
        f139618T0 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivImageTemplate$Companion$ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f139619U0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Uri>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$IMAGE_URL_READER$1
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
        f139620V0 = new Function3<String, JSONObject, ParsingEnvironment, DivLayoutProvider>() { // from class: com.yandex.div2.DivImageTemplate$Companion$LAYOUT_PROVIDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivLayoutProvider invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivLayoutProvider) JsonParser.m123345C(json, key, DivLayoutProvider.INSTANCE.m127068b(), env.getLogger(), env);
            }
        };
        f139622W0 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$LONGTAP_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f139624X0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivImageTemplate$Companion$MARGINS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f139626Y0 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivImageTemplate$Companion$PADDINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f139628Z0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$PLACEHOLDER_COLOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, DivImageTemplate.f139635d0, TypeHelpersKt.f135656f);
                return expressionM123356N == null ? DivImageTemplate.f139635d0 : expressionM123356N;
            }
        };
        f139630a1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$PRELOAD_REQUIRED_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivImageTemplate.f139637e0, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivImageTemplate.f139637e0 : expressionM123356N;
            }
        };
        f139632b1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$PREVIEW_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f139634c1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$REUSE_ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f139636d1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$ROW_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivImageTemplate.f139671v0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f139638e1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivImageScale>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$SCALE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivImageScale.INSTANCE.m126490a(), env.getLogger(), env, DivImageTemplate.f139639f0, DivImageTemplate.f139655n0);
                return expressionM123356N == null ? DivImageTemplate.f139639f0 : expressionM123356N;
            }
        };
        f139640f1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$SELECTED_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f139642g1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TINT_COLOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, TypeHelpersKt.f135656f);
            }
        };
        f139644h1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivBlendMode>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TINT_MODE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivBlendMode.INSTANCE.m124964a(), env.getLogger(), env, DivImageTemplate.f139641g0, DivImageTemplate.f139657o0);
                return expressionM123356N == null ? DivImageTemplate.f139641g0 : expressionM123356N;
            }
        };
        f139646i1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTooltip>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TOOLTIPS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTooltip.INSTANCE.m129346b(), env.getLogger(), env);
            }
        };
        f139648j1 = new Function3<String, JSONObject, ParsingEnvironment, DivTransform>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TRANSFORM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTransform invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTransform) JsonParser.m123345C(json, key, DivTransform.INSTANCE.m129380b(), env.getLogger(), env);
            }
        };
        f139650k1 = new Function3<String, JSONObject, ParsingEnvironment, DivChangeTransition>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TRANSITION_CHANGE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivChangeTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivChangeTransition) JsonParser.m123345C(json, key, DivChangeTransition.INSTANCE.m125061b(), env.getLogger(), env);
            }
        };
        f139652l1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TRANSITION_IN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f139654m1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TRANSITION_OUT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f139656n1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTransitionTrigger>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TRANSITION_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123359Q(json, key, DivTransitionTrigger.INSTANCE.m129400a(), DivImageTemplate.f139673w0, env.getLogger(), env);
            }
        };
        f139658o1 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivImageTemplate$Companion$TYPE_READER$1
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
        f139660p1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTrigger>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$VARIABLE_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTrigger.INSTANCE.m129410b(), env.getLogger(), env);
            }
        };
        f139662q1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVariable>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$VARIABLES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVariable.INSTANCE.m129469b(), env.getLogger(), env);
            }
        };
        f139664r1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivVisibility>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$VISIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivVisibility.INSTANCE.m129679a(), env.getLogger(), env, DivImageTemplate.f139643h0, DivImageTemplate.f139659p0);
                return expressionM123356N == null ? DivImageTemplate.f139643h0 : expressionM123356N;
            }
        };
        f139666s1 = new Function3<String, JSONObject, ParsingEnvironment, DivVisibilityAction>() { // from class: com.yandex.div2.DivImageTemplate$Companion$VISIBILITY_ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVisibilityAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivVisibilityAction) JsonParser.m123345C(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f139668t1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVisibilityAction>>() { // from class: com.yandex.div2.DivImageTemplate$Companion$VISIBILITY_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f139670u1 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivImageTemplate$Companion$WIDTH_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivImageTemplate.f139645i0 : divSize;
            }
        };
        f139672v1 = new Function2<ParsingEnvironment, JSONObject, DivImageTemplate>() { // from class: com.yandex.div2.DivImageTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivImageTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivImageTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivImageTemplate(ParsingEnvironment env, DivImageTemplate divImageTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "accessibility", z2, divImageTemplate != null ? divImageTemplate.accessibility : null, DivAccessibilityTemplate.INSTANCE.m124632a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.accessibility = fieldM123435s;
        Field field = divImageTemplate != null ? divImageTemplate.action : null;
        DivActionTemplate.Companion companion = DivActionTemplate.INSTANCE;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "action", z2, field, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.action = fieldM123435s2;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "action_animation", z2, divImageTemplate != null ? divImageTemplate.actionAnimation : null, DivAnimationTemplate.INSTANCE.m124848a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.actionAnimation = fieldM123435s3;
        Field fieldM123414A = JsonTemplateParser.m123414A(json, "actions", z2, divImageTemplate != null ? divImageTemplate.actions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.actions = fieldM123414A;
        Field field2 = divImageTemplate != null ? divImageTemplate.alignmentHorizontal : null;
        DivAlignmentHorizontal.Companion companion2 = DivAlignmentHorizontal.INSTANCE;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "alignment_horizontal", z2, field2, companion2.m124788a(), logger, env, f139647j0);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…PER_ALIGNMENT_HORIZONTAL)");
        this.alignmentHorizontal = fieldM123439w;
        Field field3 = divImageTemplate != null ? divImageTemplate.alignmentVertical : null;
        DivAlignmentVertical.Companion companion3 = DivAlignmentVertical.INSTANCE;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "alignment_vertical", z2, field3, companion3.m124794a(), logger, env, f139649k0);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…ELPER_ALIGNMENT_VERTICAL)");
        this.alignmentVertical = fieldM123439w2;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "alpha", z2, divImageTemplate != null ? divImageTemplate.alpha : null, ParsingConvertersKt.m123465c(), f139661q0, logger, env, TypeHelpersKt.f135654d);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.alpha = fieldM123438v;
        Field fieldM123435s4 = JsonTemplateParser.m123435s(json, "appearance_animation", z2, divImageTemplate != null ? divImageTemplate.appearanceAnimation : null, DivFadeTransitionTemplate.INSTANCE.m125756a(), logger, env);
        Intrinsics.m151743i(fieldM123435s4, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.appearanceAnimation = fieldM123435s4;
        Field fieldM123435s5 = JsonTemplateParser.m123435s(json, "aspect", z2, divImageTemplate != null ? divImageTemplate.aspect : null, DivAspectTemplate.INSTANCE.m124911a(), logger, env);
        Intrinsics.m151743i(fieldM123435s5, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.aspect = fieldM123435s5;
        Field fieldM123414A2 = JsonTemplateParser.m123414A(json, C23480G2.f163257g, z2, divImageTemplate != null ? divImageTemplate.background : null, DivBackgroundTemplate.INSTANCE.m124928a(), logger, env);
        Intrinsics.m151743i(fieldM123414A2, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.background = fieldM123414A2;
        Field fieldM123435s6 = JsonTemplateParser.m123435s(json, "border", z2, divImageTemplate != null ? divImageTemplate.border : null, DivBorderTemplate.INSTANCE.m124997a(), logger, env);
        Intrinsics.m151743i(fieldM123435s6, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.border = fieldM123435s6;
        Field field4 = divImageTemplate != null ? divImageTemplate.columnSpan : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator = f139665s0;
        TypeHelper typeHelper = TypeHelpersKt.f135652b;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "column_span", z2, field4, function1M123466d, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.columnSpan = fieldM123438v2;
        Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "content_alignment_horizontal", z2, divImageTemplate != null ? divImageTemplate.contentAlignmentHorizontal : null, companion2.m124788a(), logger, env, f139651l0);
        Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…ENT_ALIGNMENT_HORIZONTAL)");
        this.contentAlignmentHorizontal = fieldM123439w3;
        Field fieldM123439w4 = JsonTemplateParser.m123439w(json, "content_alignment_vertical", z2, divImageTemplate != null ? divImageTemplate.contentAlignmentVertical : null, companion3.m124794a(), logger, env, f139653m0);
        Intrinsics.m151743i(fieldM123439w4, "readOptionalFieldWithExp…NTENT_ALIGNMENT_VERTICAL)");
        this.contentAlignmentVertical = fieldM123439w4;
        Field fieldM123414A3 = JsonTemplateParser.m123414A(json, "disappear_actions", z2, divImageTemplate != null ? divImageTemplate.disappearActions : null, DivDisappearActionTemplate.INSTANCE.m125586a(), logger, env);
        Intrinsics.m151743i(fieldM123414A3, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.disappearActions = fieldM123414A3;
        Field fieldM123414A4 = JsonTemplateParser.m123414A(json, "doubletap_actions", z2, divImageTemplate != null ? divImageTemplate.doubletapActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A4, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.doubletapActions = fieldM123414A4;
        Field fieldM123414A5 = JsonTemplateParser.m123414A(json, "extensions", z2, divImageTemplate != null ? divImageTemplate.extensions : null, DivExtensionTemplate.INSTANCE.m125707a(), logger, env);
        Intrinsics.m151743i(fieldM123414A5, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.extensions = fieldM123414A5;
        Field fieldM123414A6 = JsonTemplateParser.m123414A(json, "filters", z2, divImageTemplate != null ? divImageTemplate.filters : null, DivFilterTemplate.INSTANCE.m125782a(), logger, env);
        Intrinsics.m151743i(fieldM123414A6, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.filters = fieldM123414A6;
        Field fieldM123435s7 = JsonTemplateParser.m123435s(json, "focus", z2, divImageTemplate != null ? divImageTemplate.focus : null, DivFocusTemplate.INSTANCE.m125885a(), logger, env);
        Intrinsics.m151743i(fieldM123435s7, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.focus = fieldM123435s7;
        Field field5 = divImageTemplate != null ? divImageTemplate.height : null;
        DivSizeTemplate.Companion companion4 = DivSizeTemplate.INSTANCE;
        Field fieldM123435s8 = JsonTemplateParser.m123435s(json, "height", z2, field5, companion4.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s8, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.height = fieldM123435s8;
        Field field6 = divImageTemplate != null ? divImageTemplate.highPriorityPreviewShow : null;
        Function1 function1M123463a = ParsingConvertersKt.m123463a();
        TypeHelper typeHelper2 = TypeHelpersKt.f135651a;
        Field fieldM123439w5 = JsonTemplateParser.m123439w(json, "high_priority_preview_show", z2, field6, function1M123463a, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123439w5, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.highPriorityPreviewShow = fieldM123439w5;
        Field fieldM123431o = JsonTemplateParser.m123431o(json, "id", z2, divImageTemplate != null ? divImageTemplate.id : null, logger, env);
        Intrinsics.m151743i(fieldM123431o, "readOptionalField(json, … parent?.id, logger, env)");
        this.id = fieldM123431o;
        Field fieldM123428l = JsonTemplateParser.m123428l(json, CampaignEx.JSON_KEY_IMAGE_URL, z2, divImageTemplate != null ? divImageTemplate.imageUrl : null, ParsingConvertersKt.m123468f(), logger, env, TypeHelpersKt.f135655e);
        Intrinsics.m151743i(fieldM123428l, "readFieldWithExpression(…er, env, TYPE_HELPER_URI)");
        this.imageUrl = fieldM123428l;
        Field fieldM123435s9 = JsonTemplateParser.m123435s(json, "layout_provider", z2, divImageTemplate != null ? divImageTemplate.layoutProvider : null, DivLayoutProviderTemplate.INSTANCE.m127072a(), logger, env);
        Intrinsics.m151743i(fieldM123435s9, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.layoutProvider = fieldM123435s9;
        Field fieldM123414A7 = JsonTemplateParser.m123414A(json, "longtap_actions", z2, divImageTemplate != null ? divImageTemplate.longtapActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A7, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.longtapActions = fieldM123414A7;
        Field field7 = divImageTemplate != null ? divImageTemplate.margins : null;
        DivEdgeInsetsTemplate.Companion companion5 = DivEdgeInsetsTemplate.INSTANCE;
        Field fieldM123435s10 = JsonTemplateParser.m123435s(json, "margins", z2, field7, companion5.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s10, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.margins = fieldM123435s10;
        Field fieldM123435s11 = JsonTemplateParser.m123435s(json, "paddings", z2, divImageTemplate != null ? divImageTemplate.paddings : null, companion5.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s11, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.paddings = fieldM123435s11;
        Field field8 = divImageTemplate != null ? divImageTemplate.placeholderColor : null;
        Function1 function1M123467e = ParsingConvertersKt.m123467e();
        TypeHelper typeHelper3 = TypeHelpersKt.f135656f;
        Field fieldM123439w6 = JsonTemplateParser.m123439w(json, "placeholder_color", z2, field8, function1M123467e, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123439w6, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
        this.placeholderColor = fieldM123439w6;
        Field fieldM123439w7 = JsonTemplateParser.m123439w(json, "preload_required", z2, divImageTemplate != null ? divImageTemplate.preloadRequired : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123439w7, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.preloadRequired = fieldM123439w7;
        Field field9 = divImageTemplate != null ? divImageTemplate.preview : null;
        TypeHelper typeHelper4 = TypeHelpersKt.f135653c;
        Field fieldM123437u = JsonTemplateParser.m123437u(json, "preview", z2, field9, logger, env, typeHelper4);
        Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.preview = fieldM123437u;
        Field fieldM123437u2 = JsonTemplateParser.m123437u(json, "reuse_id", z2, divImageTemplate != null ? divImageTemplate.reuseId : null, logger, env, typeHelper4);
        Intrinsics.m151743i(fieldM123437u2, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.reuseId = fieldM123437u2;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "row_span", z2, divImageTemplate != null ? divImageTemplate.rowSpan : null, ParsingConvertersKt.m123466d(), f139669u0, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.rowSpan = fieldM123438v3;
        Field fieldM123439w8 = JsonTemplateParser.m123439w(json, "scale", z2, divImageTemplate != null ? divImageTemplate.scale : null, DivImageScale.INSTANCE.m126490a(), logger, env, f139655n0);
        Intrinsics.m151743i(fieldM123439w8, "readOptionalFieldWithExp…, env, TYPE_HELPER_SCALE)");
        this.scale = fieldM123439w8;
        Field fieldM123414A8 = JsonTemplateParser.m123414A(json, "selected_actions", z2, divImageTemplate != null ? divImageTemplate.selectedActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A8, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.selectedActions = fieldM123414A8;
        Field fieldM123439w9 = JsonTemplateParser.m123439w(json, "tint_color", z2, divImageTemplate != null ? divImageTemplate.tintColor : null, ParsingConvertersKt.m123467e(), logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123439w9, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
        this.tintColor = fieldM123439w9;
        Field fieldM123439w10 = JsonTemplateParser.m123439w(json, "tint_mode", z2, divImageTemplate != null ? divImageTemplate.tintMode : null, DivBlendMode.INSTANCE.m124964a(), logger, env, f139657o0);
        Intrinsics.m151743i(fieldM123439w10, "readOptionalFieldWithExp…v, TYPE_HELPER_TINT_MODE)");
        this.tintMode = fieldM123439w10;
        Field fieldM123414A9 = JsonTemplateParser.m123414A(json, "tooltips", z2, divImageTemplate != null ? divImageTemplate.tooltips : null, DivTooltipTemplate.INSTANCE.m129365a(), logger, env);
        Intrinsics.m151743i(fieldM123414A9, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.tooltips = fieldM123414A9;
        Field fieldM123435s12 = JsonTemplateParser.m123435s(json, "transform", z2, divImageTemplate != null ? divImageTemplate.transform : null, DivTransformTemplate.INSTANCE.m129386a(), logger, env);
        Intrinsics.m151743i(fieldM123435s12, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transform = fieldM123435s12;
        Field fieldM123435s13 = JsonTemplateParser.m123435s(json, "transition_change", z2, divImageTemplate != null ? divImageTemplate.transitionChange : null, DivChangeTransitionTemplate.INSTANCE.m125070a(), logger, env);
        Intrinsics.m151743i(fieldM123435s13, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionChange = fieldM123435s13;
        Field field10 = divImageTemplate != null ? divImageTemplate.transitionIn : null;
        DivAppearanceTransitionTemplate.Companion companion6 = DivAppearanceTransitionTemplate.INSTANCE;
        Field fieldM123435s14 = JsonTemplateParser.m123435s(json, "transition_in", z2, field10, companion6.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s14, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionIn = fieldM123435s14;
        Field fieldM123435s15 = JsonTemplateParser.m123435s(json, "transition_out", z2, divImageTemplate != null ? divImageTemplate.transitionOut : null, companion6.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s15, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionOut = fieldM123435s15;
        Field fieldM123441y = JsonTemplateParser.m123441y(json, "transition_triggers", z2, divImageTemplate != null ? divImageTemplate.transitionTriggers : null, DivTransitionTrigger.INSTANCE.m129400a(), f139674x0, logger, env);
        Intrinsics.m151743i(fieldM123441y, "readOptionalListField(js…E_VALIDATOR, logger, env)");
        this.transitionTriggers = fieldM123441y;
        Field fieldM123414A10 = JsonTemplateParser.m123414A(json, "variable_triggers", z2, divImageTemplate != null ? divImageTemplate.variableTriggers : null, DivTriggerTemplate.INSTANCE.m129429a(), logger, env);
        Intrinsics.m151743i(fieldM123414A10, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variableTriggers = fieldM123414A10;
        Field fieldM123414A11 = JsonTemplateParser.m123414A(json, "variables", z2, divImageTemplate != null ? divImageTemplate.variables : null, DivVariableTemplate.INSTANCE.m129484a(), logger, env);
        Intrinsics.m151743i(fieldM123414A11, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variables = fieldM123414A11;
        Field fieldM123439w11 = JsonTemplateParser.m123439w(json, "visibility", z2, divImageTemplate != null ? divImageTemplate.visibility : null, DivVisibility.INSTANCE.m129679a(), logger, env, f139659p0);
        Intrinsics.m151743i(fieldM123439w11, "readOptionalFieldWithExp…, TYPE_HELPER_VISIBILITY)");
        this.visibility = fieldM123439w11;
        Field field11 = divImageTemplate != null ? divImageTemplate.visibilityAction : null;
        DivVisibilityActionTemplate.Companion companion7 = DivVisibilityActionTemplate.INSTANCE;
        Field fieldM123435s16 = JsonTemplateParser.m123435s(json, "visibility_action", z2, field11, companion7.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123435s16, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.visibilityAction = fieldM123435s16;
        Field fieldM123414A12 = JsonTemplateParser.m123414A(json, "visibility_actions", z2, divImageTemplate != null ? divImageTemplate.visibilityActions : null, companion7.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123414A12, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.visibilityActions = fieldM123414A12;
        Field fieldM123435s17 = JsonTemplateParser.m123435s(json, "width", z2, divImageTemplate != null ? divImageTemplate.width : null, companion4.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s17, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.width = fieldM123435s17;
    }

    public /* synthetic */ DivImageTemplate(ParsingEnvironment parsingEnvironment, DivImageTemplate divImageTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divImageTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final boolean m126516j(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final boolean m126517k(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final boolean m126518l(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m126519m(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m126520n(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m126521o(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final boolean m126522p(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final boolean m126523q(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public DivImage mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivAccessibility divAccessibility = (DivAccessibility) FieldKt.m123518h(this.accessibility, env, "accessibility", rawData, f139675y0);
        DivAction divAction = (DivAction) FieldKt.m123518h(this.action, env, "action", rawData, f139676z0);
        DivAnimation divAnimation = (DivAnimation) FieldKt.m123518h(this.actionAnimation, env, "action_animation", rawData, f139599A0);
        if (divAnimation == null) {
            divAnimation = f139623X;
        }
        DivAnimation divAnimation2 = divAnimation;
        List listM123520j = FieldKt.m123520j(this.actions, env, "actions", rawData, null, f139600B0, 8, null);
        Expression expression = (Expression) FieldKt.m123515e(this.alignmentHorizontal, env, "alignment_horizontal", rawData, f139601C0);
        Expression expression2 = (Expression) FieldKt.m123515e(this.alignmentVertical, env, "alignment_vertical", rawData, f139602D0);
        Expression expression3 = (Expression) FieldKt.m123515e(this.alpha, env, "alpha", rawData, f139603E0);
        if (expression3 == null) {
            expression3 = f139625Y;
        }
        Expression expression4 = expression3;
        DivFadeTransition divFadeTransition = (DivFadeTransition) FieldKt.m123518h(this.appearanceAnimation, env, "appearance_animation", rawData, f139604F0);
        DivAspect divAspect = (DivAspect) FieldKt.m123518h(this.aspect, env, "aspect", rawData, f139605G0);
        List listM123520j2 = FieldKt.m123520j(this.background, env, C23480G2.f163257g, rawData, null, f139606H0, 8, null);
        DivBorder divBorder = (DivBorder) FieldKt.m123518h(this.border, env, "border", rawData, f139607I0);
        Expression expression5 = (Expression) FieldKt.m123515e(this.columnSpan, env, "column_span", rawData, f139608J0);
        Expression expression6 = (Expression) FieldKt.m123515e(this.contentAlignmentHorizontal, env, "content_alignment_horizontal", rawData, f139609K0);
        if (expression6 == null) {
            expression6 = f139627Z;
        }
        Expression expression7 = expression6;
        Expression expression8 = (Expression) FieldKt.m123515e(this.contentAlignmentVertical, env, "content_alignment_vertical", rawData, f139610L0);
        if (expression8 == null) {
            expression8 = f139629a0;
        }
        Expression expression9 = expression8;
        List listM123520j3 = FieldKt.m123520j(this.disappearActions, env, "disappear_actions", rawData, null, f139611M0, 8, null);
        List listM123520j4 = FieldKt.m123520j(this.doubletapActions, env, "doubletap_actions", rawData, null, f139612N0, 8, null);
        List listM123520j5 = FieldKt.m123520j(this.extensions, env, "extensions", rawData, null, f139613O0, 8, null);
        List listM123520j6 = FieldKt.m123520j(this.filters, env, "filters", rawData, null, f139614P0, 8, null);
        DivFocus divFocus = (DivFocus) FieldKt.m123518h(this.focus, env, "focus", rawData, f139615Q0);
        DivSize divSize = (DivSize) FieldKt.m123518h(this.height, env, "height", rawData, f139616R0);
        if (divSize == null) {
            divSize = f139631b0;
        }
        DivSize divSize2 = divSize;
        Expression expression10 = (Expression) FieldKt.m123515e(this.highPriorityPreviewShow, env, "high_priority_preview_show", rawData, f139617S0);
        if (expression10 == null) {
            expression10 = f139633c0;
        }
        Expression expression11 = expression10;
        String str = (String) FieldKt.m123515e(this.id, env, "id", rawData, f139618T0);
        Expression expression12 = (Expression) FieldKt.m123512b(this.imageUrl, env, CampaignEx.JSON_KEY_IMAGE_URL, rawData, f139619U0);
        DivLayoutProvider divLayoutProvider = (DivLayoutProvider) FieldKt.m123518h(this.layoutProvider, env, "layout_provider", rawData, f139620V0);
        List listM123520j7 = FieldKt.m123520j(this.longtapActions, env, "longtap_actions", rawData, null, f139622W0, 8, null);
        DivEdgeInsets divEdgeInsets = (DivEdgeInsets) FieldKt.m123518h(this.margins, env, "margins", rawData, f139624X0);
        DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) FieldKt.m123518h(this.paddings, env, "paddings", rawData, f139626Y0);
        Expression expression13 = (Expression) FieldKt.m123515e(this.placeholderColor, env, "placeholder_color", rawData, f139628Z0);
        if (expression13 == null) {
            expression13 = f139635d0;
        }
        Expression expression14 = expression13;
        Expression expression15 = (Expression) FieldKt.m123515e(this.preloadRequired, env, "preload_required", rawData, f139630a1);
        if (expression15 == null) {
            expression15 = f139637e0;
        }
        Expression expression16 = expression15;
        Expression expression17 = (Expression) FieldKt.m123515e(this.preview, env, "preview", rawData, f139632b1);
        Expression expression18 = (Expression) FieldKt.m123515e(this.reuseId, env, "reuse_id", rawData, f139634c1);
        Expression expression19 = (Expression) FieldKt.m123515e(this.rowSpan, env, "row_span", rawData, f139636d1);
        Expression expression20 = (Expression) FieldKt.m123515e(this.scale, env, "scale", rawData, f139638e1);
        if (expression20 == null) {
            expression20 = f139639f0;
        }
        Expression expression21 = expression20;
        List listM123520j8 = FieldKt.m123520j(this.selectedActions, env, "selected_actions", rawData, null, f139640f1, 8, null);
        Expression expression22 = (Expression) FieldKt.m123515e(this.tintColor, env, "tint_color", rawData, f139642g1);
        Expression expression23 = (Expression) FieldKt.m123515e(this.tintMode, env, "tint_mode", rawData, f139644h1);
        if (expression23 == null) {
            expression23 = f139641g0;
        }
        Expression expression24 = expression23;
        List listM123520j9 = FieldKt.m123520j(this.tooltips, env, "tooltips", rawData, null, f139646i1, 8, null);
        DivTransform divTransform = (DivTransform) FieldKt.m123518h(this.transform, env, "transform", rawData, f139648j1);
        DivChangeTransition divChangeTransition = (DivChangeTransition) FieldKt.m123518h(this.transitionChange, env, "transition_change", rawData, f139650k1);
        DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) FieldKt.m123518h(this.transitionIn, env, "transition_in", rawData, f139652l1);
        DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) FieldKt.m123518h(this.transitionOut, env, "transition_out", rawData, f139654m1);
        List listM123517g = FieldKt.m123517g(this.transitionTriggers, env, "transition_triggers", rawData, f139673w0, f139656n1);
        List listM123520j10 = FieldKt.m123520j(this.variableTriggers, env, "variable_triggers", rawData, null, f139660p1, 8, null);
        List listM123520j11 = FieldKt.m123520j(this.variables, env, "variables", rawData, null, f139662q1, 8, null);
        Expression expression25 = (Expression) FieldKt.m123515e(this.visibility, env, "visibility", rawData, f139664r1);
        if (expression25 == null) {
            expression25 = f139643h0;
        }
        Expression expression26 = expression25;
        DivVisibilityAction divVisibilityAction = (DivVisibilityAction) FieldKt.m123518h(this.visibilityAction, env, "visibility_action", rawData, f139666s1);
        List listM123520j12 = FieldKt.m123520j(this.visibilityActions, env, "visibility_actions", rawData, null, f139668t1, 8, null);
        DivSize divSize3 = (DivSize) FieldKt.m123518h(this.width, env, "width", rawData, f139670u1);
        if (divSize3 == null) {
            divSize3 = f139645i0;
        }
        return new DivImage(divAccessibility, divAction, divAnimation2, listM123520j, expression, expression2, expression4, divFadeTransition, divAspect, listM123520j2, divBorder, expression5, expression7, expression9, listM123520j3, listM123520j4, listM123520j5, listM123520j6, divFocus, divSize2, expression11, str, expression12, divLayoutProvider, listM123520j7, divEdgeInsets, divEdgeInsets2, expression14, expression16, expression17, expression18, expression19, expression21, listM123520j8, expression22, expression24, listM123520j9, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123517g, listM123520j10, listM123520j11, expression26, divVisibilityAction, listM123520j12, divSize3);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "accessibility", this.accessibility);
        JsonTemplateParserKt.m123451i(jSONObject, "action", this.action);
        JsonTemplateParserKt.m123451i(jSONObject, "action_animation", this.actionAnimation);
        JsonTemplateParserKt.m123449g(jSONObject, "actions", this.actions);
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_horizontal", this.alignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivImageTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_vertical", this.alignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivImageTemplate$writeToJSON$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "alpha", this.alpha);
        JsonTemplateParserKt.m123451i(jSONObject, "appearance_animation", this.appearanceAnimation);
        JsonTemplateParserKt.m123451i(jSONObject, "aspect", this.aspect);
        JsonTemplateParserKt.m123449g(jSONObject, C23480G2.f163257g, this.background);
        JsonTemplateParserKt.m123451i(jSONObject, "border", this.border);
        JsonTemplateParserKt.m123447e(jSONObject, "column_span", this.columnSpan);
        JsonTemplateParserKt.m123448f(jSONObject, "content_alignment_horizontal", this.contentAlignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivImageTemplate$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "content_alignment_vertical", this.contentAlignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivImageTemplate$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonTemplateParserKt.m123449g(jSONObject, "disappear_actions", this.disappearActions);
        JsonTemplateParserKt.m123449g(jSONObject, "doubletap_actions", this.doubletapActions);
        JsonTemplateParserKt.m123449g(jSONObject, "extensions", this.extensions);
        JsonTemplateParserKt.m123449g(jSONObject, "filters", this.filters);
        JsonTemplateParserKt.m123451i(jSONObject, "focus", this.focus);
        JsonTemplateParserKt.m123451i(jSONObject, "height", this.height);
        JsonTemplateParserKt.m123447e(jSONObject, "high_priority_preview_show", this.highPriorityPreviewShow);
        JsonTemplateParserKt.m123446d(jSONObject, "id", this.id, null, 4, null);
        JsonTemplateParserKt.m123448f(jSONObject, CampaignEx.JSON_KEY_IMAGE_URL, this.imageUrl, ParsingConvertersKt.m123469g());
        JsonTemplateParserKt.m123451i(jSONObject, "layout_provider", this.layoutProvider);
        JsonTemplateParserKt.m123449g(jSONObject, "longtap_actions", this.longtapActions);
        JsonTemplateParserKt.m123451i(jSONObject, "margins", this.margins);
        JsonTemplateParserKt.m123451i(jSONObject, "paddings", this.paddings);
        JsonTemplateParserKt.m123448f(jSONObject, "placeholder_color", this.placeholderColor, ParsingConvertersKt.m123464b());
        JsonTemplateParserKt.m123447e(jSONObject, "preload_required", this.preloadRequired);
        JsonTemplateParserKt.m123447e(jSONObject, "preview", this.preview);
        JsonTemplateParserKt.m123447e(jSONObject, "reuse_id", this.reuseId);
        JsonTemplateParserKt.m123447e(jSONObject, "row_span", this.rowSpan);
        JsonTemplateParserKt.m123448f(jSONObject, "scale", this.scale, new Function1<DivImageScale, String>() { // from class: com.yandex.div2.DivImageTemplate$writeToJSON$5
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivImageScale v2) {
                Intrinsics.m151744j(v2, "v");
                return DivImageScale.INSTANCE.m126491b(v2);
            }
        });
        JsonTemplateParserKt.m123449g(jSONObject, "selected_actions", this.selectedActions);
        JsonTemplateParserKt.m123448f(jSONObject, "tint_color", this.tintColor, ParsingConvertersKt.m123464b());
        JsonTemplateParserKt.m123448f(jSONObject, "tint_mode", this.tintMode, new Function1<DivBlendMode, String>() { // from class: com.yandex.div2.DivImageTemplate$writeToJSON$6
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivBlendMode v2) {
                Intrinsics.m151744j(v2, "v");
                return DivBlendMode.INSTANCE.m124965b(v2);
            }
        });
        JsonTemplateParserKt.m123449g(jSONObject, "tooltips", this.tooltips);
        JsonTemplateParserKt.m123451i(jSONObject, "transform", this.transform);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_change", this.transitionChange);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_in", this.transitionIn);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_out", this.transitionOut);
        JsonTemplateParserKt.m123450h(jSONObject, "transition_triggers", this.transitionTriggers, new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivImageTemplate$writeToJSON$7
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "image", null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "variable_triggers", this.variableTriggers);
        JsonTemplateParserKt.m123449g(jSONObject, "variables", this.variables);
        JsonTemplateParserKt.m123448f(jSONObject, "visibility", this.visibility, new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivImageTemplate$writeToJSON$8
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
