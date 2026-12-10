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
@Metadata(m150670d1 = {"\u0000Ä\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 \u00ad\u00012\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\b®\u0001¯\u0001°\u0001±\u0001B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0015R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0015R \u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0015R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0015R \u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0015R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020/0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0015R \u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0015R \u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0015R \u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u0010\u0015R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020:0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0015R \u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u0010\u0015R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020@0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0015R \u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bD\u0010\u0015R \u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0015R \u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010\u0015R \u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0015R \u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R \u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020O0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bP\u0010\u0015R \u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u0010\u0015R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020T0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u0010\u0015R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020F0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u0010\u0015R \u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bZ\u0010\u0015R\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020\\0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u0010\u0015R \u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b_\u0010\u0015R \u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\ba\u0010\u0015R \u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u0010\u0015R\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bf\u0010\u0015R \u0010i\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bh\u0010\u0015R \u0010k\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bj\u0010\u0015R\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bl\u0010\u0015R \u0010p\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020n0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bo\u0010\u0015R \u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bq\u0010\u0015R \u0010t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002020 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bs\u0010\u0015R \u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bu\u0010\u0015R \u0010x\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bw\u0010\u0015R \u0010{\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020y0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bz\u0010\u0015R \u0010}\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b|\u0010\u0015R \u0010\u007f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b~\u0010\u0015R\"\u0010\u0081\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0 0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u0015R\"\u0010\u0083\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0 0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\u0015R\u001d\u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u0015R\u001d\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010\u0015R#\u0010\u008c\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u008a\u00010\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\u0015R\u001d\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u008d\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010\u0015R\u001d\u0010\u0092\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010\u0015R\u001d\u0010\u0095\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010\u0015R\u001d\u0010\u0097\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010\u0015R#\u0010\u009a\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0098\u00010\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u0099\u0001\u0010\u0015R\"\u0010\u009c\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020y0 0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010\u0015R#\u0010\u009f\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u009d\u00010\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010\u0015R#\u0010¢\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030 \u00010\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¡\u0001\u0010\u0015R#\u0010¥\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030£\u00010 0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b¤\u0001\u0010\u0015R\u001d\u0010¨\u0001\u001a\t\u0012\u0005\u0012\u00030¦\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b§\u0001\u0010\u0015R#\u0010ª\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¦\u00010\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b©\u0001\u0010\u0015R\u001c\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020T0\u00128\u0006X\u0087\u0004¢\u0006\u0007\n\u0005\b«\u0001\u0010\u0015¨\u0006²\u0001"}, m150671d2 = {"Lcom/yandex/div2/DivTextTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivText;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivTextTemplate;ZLorg/json/JSONObject;)V", "rawData", "t0", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivText;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivAccessibilityTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "accessibility", "Lcom/yandex/div2/DivActionTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "action", "Lcom/yandex/div2/DivAnimationTemplate;", "c", "actionAnimation", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "actions", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "e", "alignmentHorizontal", "Lcom/yandex/div2/DivAlignmentVertical;", "f", "alignmentVertical", "", "g", "alpha", "h", "autoEllipsize", "Lcom/yandex/div2/DivBackgroundTemplate;", "i", C23480G2.f163257g, "Lcom/yandex/div2/DivBorderTemplate;", "j", "border", "", CampaignEx.JSON_KEY_AD_K, "columnSpan", "Lcom/yandex/div2/DivDisappearActionTemplate;", "l", "disappearActions", "m", "doubletapActions", "Lcom/yandex/div2/DivTextTemplate$EllipsisTemplate;", C13832nb.f102296q, "ellipsis", "Lcom/yandex/div2/DivExtensionTemplate;", "o", "extensions", "Lcom/yandex/div2/DivFocusTemplate;", TtmlNode.TAG_P, "focus", "", CampaignEx.JSON_KEY_AD_Q, "focusedTextColor", "", "r", TtmlNode.ATTR_TTS_FONT_FAMILY, "s", "fontFeatureSettings", "t", TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/yandex/div2/DivSizeUnit;", "fontSizeUnit", "Lcom/yandex/div2/DivFontWeight;", "v", TtmlNode.ATTR_TTS_FONT_WEIGHT, "w", "fontWeightValue", "Lcom/yandex/div2/DivSizeTemplate;", "x", "height", "y", "id", "Lcom/yandex/div2/DivTextTemplate$ImageTemplate;", "z", "images", "Lcom/yandex/div2/DivLayoutProviderTemplate;", "A", "layoutProvider", "B", "letterSpacing", "C", "lineHeight", "D", "longtapActions", "Lcom/yandex/div2/DivEdgeInsetsTemplate;", "E", "margins", "F", "maxLines", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "minHiddenLines", "H", "paddings", "Lcom/yandex/div2/DivTextTemplate$RangeTemplate;", "I", "ranges", "J", "reuseId", "K", "rowSpan", "L", "selectable", "M", "selectedActions", "Lcom/yandex/div2/DivLineStyle;", "N", "strike", "O", "text", "P", "textAlignmentHorizontal", "Q", "textAlignmentVertical", "R", "textColor", "Lcom/yandex/div2/DivTextGradientTemplate;", "S", "textGradient", "Lcom/yandex/div2/DivShadowTemplate;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "textShadow", "Lcom/yandex/div2/DivTooltipTemplate;", "U", "tooltips", "Lcom/yandex/div2/DivTransformTemplate;", "V", "transform", "Lcom/yandex/div2/DivChangeTransitionTemplate;", "W", "transitionChange", "Lcom/yandex/div2/DivAppearanceTransitionTemplate;", "X", "transitionIn", "Y", "transitionOut", "Lcom/yandex/div2/DivTransitionTrigger;", "Z", "transitionTriggers", "a0", TtmlNode.UNDERLINE, "Lcom/yandex/div2/DivTriggerTemplate;", "b0", "variableTriggers", "Lcom/yandex/div2/DivVariableTemplate;", "c0", "variables", "Lcom/yandex/div2/DivVisibility;", "d0", "visibility", "Lcom/yandex/div2/DivVisibilityActionTemplate;", "e0", "visibilityAction", "f0", "visibilityActions", "g0", "width", "h0", "Companion", "EllipsisTemplate", "ImageTemplate", "RangeTemplate", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class DivTextTemplate implements JSONSerializable, JsonTemplate<DivText> {

    /* JADX INFO: renamed from: A0 */
    private static final TypeHelper f143306A0;

    /* JADX INFO: renamed from: A1 */
    private static final Function3 f143307A1;

    /* JADX INFO: renamed from: B0 */
    private static final TypeHelper f143308B0;

    /* JADX INFO: renamed from: B1 */
    private static final Function3 f143309B1;

    /* JADX INFO: renamed from: C0 */
    private static final TypeHelper f143310C0;

    /* JADX INFO: renamed from: C1 */
    private static final Function3 f143311C1;

    /* JADX INFO: renamed from: D0 */
    private static final TypeHelper f143312D0;

    /* JADX INFO: renamed from: D1 */
    private static final Function3 f143313D1;

    /* JADX INFO: renamed from: E0 */
    private static final TypeHelper f143314E0;

    /* JADX INFO: renamed from: E1 */
    private static final Function3 f143315E1;

    /* JADX INFO: renamed from: F0 */
    private static final TypeHelper f143316F0;

    /* JADX INFO: renamed from: F1 */
    private static final Function3 f143317F1;

    /* JADX INFO: renamed from: G0 */
    private static final ValueValidator f143318G0;

    /* JADX INFO: renamed from: G1 */
    private static final Function3 f143319G1;

    /* JADX INFO: renamed from: H0 */
    private static final ValueValidator f143320H0;

    /* JADX INFO: renamed from: H1 */
    private static final Function3 f143321H1;

    /* JADX INFO: renamed from: I0 */
    private static final ValueValidator f143322I0;

    /* JADX INFO: renamed from: I1 */
    private static final Function3 f143323I1;

    /* JADX INFO: renamed from: J0 */
    private static final ValueValidator f143324J0;

    /* JADX INFO: renamed from: J1 */
    private static final Function3 f143325J1;

    /* JADX INFO: renamed from: K0 */
    private static final ValueValidator f143326K0;

    /* JADX INFO: renamed from: K1 */
    private static final Function3 f143327K1;

    /* JADX INFO: renamed from: L0 */
    private static final ValueValidator f143328L0;

    /* JADX INFO: renamed from: L1 */
    private static final Function3 f143329L1;

    /* JADX INFO: renamed from: M0 */
    private static final ValueValidator f143330M0;

    /* JADX INFO: renamed from: M1 */
    private static final Function3 f143331M1;

    /* JADX INFO: renamed from: N0 */
    private static final ValueValidator f143332N0;

    /* JADX INFO: renamed from: N1 */
    private static final Function3 f143333N1;

    /* JADX INFO: renamed from: O0 */
    private static final ValueValidator f143334O0;

    /* JADX INFO: renamed from: O1 */
    private static final Function3 f143335O1;

    /* JADX INFO: renamed from: P0 */
    private static final ValueValidator f143336P0;

    /* JADX INFO: renamed from: P1 */
    private static final Function3 f143337P1;

    /* JADX INFO: renamed from: Q0 */
    private static final ValueValidator f143338Q0;

    /* JADX INFO: renamed from: Q1 */
    private static final Function3 f143339Q1;

    /* JADX INFO: renamed from: R0 */
    private static final ValueValidator f143340R0;

    /* JADX INFO: renamed from: R1 */
    private static final Function3 f143341R1;

    /* JADX INFO: renamed from: S0 */
    private static final ValueValidator f143342S0;

    /* JADX INFO: renamed from: S1 */
    private static final Function3 f143343S1;

    /* JADX INFO: renamed from: T0 */
    private static final ValueValidator f143344T0;

    /* JADX INFO: renamed from: T1 */
    private static final Function3 f143345T1;

    /* JADX INFO: renamed from: U0 */
    private static final ValueValidator f143346U0;

    /* JADX INFO: renamed from: U1 */
    private static final Function3 f143347U1;

    /* JADX INFO: renamed from: V0 */
    private static final ValueValidator f143348V0;

    /* JADX INFO: renamed from: V1 */
    private static final Function3 f143349V1;

    /* JADX INFO: renamed from: W0 */
    private static final ListValidator f143350W0;

    /* JADX INFO: renamed from: W1 */
    private static final Function3 f143351W1;

    /* JADX INFO: renamed from: X0 */
    private static final ListValidator f143352X0;

    /* JADX INFO: renamed from: X1 */
    private static final Function3 f143353X1;

    /* JADX INFO: renamed from: Y0 */
    private static final Function3 f143354Y0;

    /* JADX INFO: renamed from: Y1 */
    private static final Function3 f143355Y1;

    /* JADX INFO: renamed from: Z0 */
    private static final Function3 f143356Z0;

    /* JADX INFO: renamed from: Z1 */
    private static final Function3 f143357Z1;

    /* JADX INFO: renamed from: a1 */
    private static final Function3 f143358a1;

    /* JADX INFO: renamed from: a2 */
    private static final Function3 f143359a2;

    /* JADX INFO: renamed from: b1 */
    private static final Function3 f143360b1;

    /* JADX INFO: renamed from: b2 */
    private static final Function3 f143361b2;

    /* JADX INFO: renamed from: c1 */
    private static final Function3 f143362c1;

    /* JADX INFO: renamed from: c2 */
    private static final Function3 f143363c2;

    /* JADX INFO: renamed from: d1 */
    private static final Function3 f143364d1;

    /* JADX INFO: renamed from: d2 */
    private static final Function3 f143365d2;

    /* JADX INFO: renamed from: e1 */
    private static final Function3 f143366e1;

    /* JADX INFO: renamed from: e2 */
    private static final Function3 f143367e2;

    /* JADX INFO: renamed from: f1 */
    private static final Function3 f143368f1;

    /* JADX INFO: renamed from: f2 */
    private static final Function3 f143369f2;

    /* JADX INFO: renamed from: g1 */
    private static final Function3 f143370g1;

    /* JADX INFO: renamed from: g2 */
    private static final Function2 f143371g2;

    /* JADX INFO: renamed from: h1 */
    private static final Function3 f143373h1;

    /* JADX INFO: renamed from: i0 */
    private static final DivAnimation f143374i0;

    /* JADX INFO: renamed from: i1 */
    private static final Function3 f143375i1;

    /* JADX INFO: renamed from: j0 */
    private static final Expression f143376j0;

    /* JADX INFO: renamed from: j1 */
    private static final Function3 f143377j1;

    /* JADX INFO: renamed from: k0 */
    private static final Expression f143378k0;

    /* JADX INFO: renamed from: k1 */
    private static final Function3 f143379k1;

    /* JADX INFO: renamed from: l0 */
    private static final Expression f143380l0;

    /* JADX INFO: renamed from: l1 */
    private static final Function3 f143381l1;

    /* JADX INFO: renamed from: m0 */
    private static final Expression f143382m0;

    /* JADX INFO: renamed from: m1 */
    private static final Function3 f143383m1;

    /* JADX INFO: renamed from: n0 */
    private static final DivSize.WrapContent f143384n0;

    /* JADX INFO: renamed from: n1 */
    private static final Function3 f143385n1;

    /* JADX INFO: renamed from: o0 */
    private static final Expression f143386o0;

    /* JADX INFO: renamed from: o1 */
    private static final Function3 f143387o1;

    /* JADX INFO: renamed from: p0 */
    private static final Expression f143388p0;

    /* JADX INFO: renamed from: p1 */
    private static final Function3 f143389p1;

    /* JADX INFO: renamed from: q0 */
    private static final Expression f143390q0;

    /* JADX INFO: renamed from: q1 */
    private static final Function3 f143391q1;

    /* JADX INFO: renamed from: r0 */
    private static final Expression f143392r0;

    /* JADX INFO: renamed from: r1 */
    private static final Function3 f143393r1;

    /* JADX INFO: renamed from: s0 */
    private static final Expression f143394s0;

    /* JADX INFO: renamed from: s1 */
    private static final Function3 f143395s1;

    /* JADX INFO: renamed from: t0 */
    private static final Expression f143396t0;

    /* JADX INFO: renamed from: t1 */
    private static final Function3 f143397t1;

    /* JADX INFO: renamed from: u0 */
    private static final Expression f143398u0;

    /* JADX INFO: renamed from: u1 */
    private static final Function3 f143399u1;

    /* JADX INFO: renamed from: v0 */
    private static final Expression f143400v0;

    /* JADX INFO: renamed from: v1 */
    private static final Function3 f143401v1;

    /* JADX INFO: renamed from: w0 */
    private static final DivSize.MatchParent f143402w0;

    /* JADX INFO: renamed from: w1 */
    private static final Function3 f143403w1;

    /* JADX INFO: renamed from: x0 */
    private static final TypeHelper f143404x0;

    /* JADX INFO: renamed from: x1 */
    private static final Function3 f143405x1;

    /* JADX INFO: renamed from: y0 */
    private static final TypeHelper f143406y0;

    /* JADX INFO: renamed from: y1 */
    private static final Function3 f143407y1;

    /* JADX INFO: renamed from: z0 */
    private static final TypeHelper f143408z0;

    /* JADX INFO: renamed from: z1 */
    private static final Function3 f143409z1;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Field layoutProvider;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Field letterSpacing;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Field lineHeight;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Field longtapActions;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Field margins;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Field maxLines;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Field minHiddenLines;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Field paddings;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Field ranges;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Field reuseId;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Field rowSpan;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final Field selectable;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public final Field selectedActions;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Field strike;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Field text;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public final Field textAlignmentHorizontal;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public final Field textAlignmentVertical;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public final Field textColor;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    public final Field textGradient;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    public final Field textShadow;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public final Field tooltips;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public final Field transform;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    public final Field transitionChange;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    public final Field transitionIn;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public final Field transitionOut;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    public final Field transitionTriggers;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Field accessibility;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
    public final Field underline;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Field action;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
    public final Field variableTriggers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Field actionAnimation;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
    public final Field variables;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Field actions;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
    public final Field visibility;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Field alignmentHorizontal;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
    public final Field visibilityAction;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Field alignmentVertical;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    public final Field visibilityActions;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Field alpha;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    public final Field width;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Field autoEllipsize;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Field background;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Field border;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Field columnSpan;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Field disappearActions;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Field doubletapActions;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Field ellipsis;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Field extensions;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Field focus;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Field focusedTextColor;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Field fontFamily;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Field fontFeatureSettings;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Field fontSize;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Field fontSizeUnit;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Field fontWeight;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Field fontWeightValue;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Field height;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Field id;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final Field images;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u0000 !2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\"B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0016¨\u0006#"}, m150671d2 = {"Lcom/yandex/div2/DivTextTemplate$EllipsisTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivText$Ellipsis;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivTextTemplate$EllipsisTemplate;ZLorg/json/JSONObject;)V", "rawData", "c", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivText$Ellipsis;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "", "Lcom/yandex/div2/DivActionTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "actions", "Lcom/yandex/div2/DivTextTemplate$ImageTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "images", "Lcom/yandex/div2/DivTextTemplate$RangeTemplate;", "ranges", "Lcom/yandex/div/json/expressions/Expression;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "text", "e", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class EllipsisTemplate implements JSONSerializable, JsonTemplate<DivText.Ellipsis> {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: f */
        private static final Function3 f143540f = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivTextTemplate$EllipsisTemplate$Companion$ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };

        /* JADX INFO: renamed from: g */
        private static final Function3 f143541g = new Function3<String, JSONObject, ParsingEnvironment, List<DivText.Image>>() { // from class: com.yandex.div2.DivTextTemplate$EllipsisTemplate$Companion$IMAGES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivText.Image.INSTANCE.m128954b(), env.getLogger(), env);
            }
        };

        /* JADX INFO: renamed from: h */
        private static final Function3 f143542h = new Function3<String, JSONObject, ParsingEnvironment, List<DivText.Range>>() { // from class: com.yandex.div2.DivTextTemplate$EllipsisTemplate$Companion$RANGES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivText.Range.INSTANCE.m128983b(), env.getLogger(), env);
            }
        };

        /* JADX INFO: renamed from: i */
        private static final Function3 f143543i = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivTextTemplate$EllipsisTemplate$Companion$TEXT_READER$1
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

        /* JADX INFO: renamed from: j */
        private static final Function2 f143544j = new Function2<ParsingEnvironment, JSONObject, EllipsisTemplate>() { // from class: com.yandex.div2.DivTextTemplate$EllipsisTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTextTemplate.EllipsisTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivTextTemplate.EllipsisTemplate(env, null, false, it, 6, null);
            }
        };

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field actions;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Field images;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Field ranges;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Field text;

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div2/DivTextTemplate$EllipsisTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivTextTemplate$EllipsisTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function2 m129194a() {
                return EllipsisTemplate.f143544j;
            }
        }

        public EllipsisTemplate(ParsingEnvironment env, EllipsisTemplate ellipsisTemplate, boolean z2, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Field fieldM123414A = JsonTemplateParser.m123414A(json, "actions", z2, ellipsisTemplate != null ? ellipsisTemplate.actions : null, DivActionTemplate.INSTANCE.m124736a(), logger, env);
            Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
            this.actions = fieldM123414A;
            Field fieldM123414A2 = JsonTemplateParser.m123414A(json, "images", z2, ellipsisTemplate != null ? ellipsisTemplate.images : null, ImageTemplate.INSTANCE.m129220a(), logger, env);
            Intrinsics.m151743i(fieldM123414A2, "readOptionalListField(js…ate.CREATOR, logger, env)");
            this.images = fieldM123414A2;
            Field fieldM123414A3 = JsonTemplateParser.m123414A(json, "ranges", z2, ellipsisTemplate != null ? ellipsisTemplate.ranges : null, RangeTemplate.INSTANCE.m129269a(), logger, env);
            Intrinsics.m151743i(fieldM123414A3, "readOptionalListField(js…ate.CREATOR, logger, env)");
            this.ranges = fieldM123414A3;
            Field fieldM123426j = JsonTemplateParser.m123426j(json, "text", z2, ellipsisTemplate != null ? ellipsisTemplate.text : null, logger, env, TypeHelpersKt.f135653c);
            Intrinsics.m151743i(fieldM123426j, "readFieldWithExpression(… env, TYPE_HELPER_STRING)");
            this.text = fieldM123426j;
        }

        public /* synthetic */ EllipsisTemplate(ParsingEnvironment parsingEnvironment, EllipsisTemplate ellipsisTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(parsingEnvironment, (i3 & 2) != 0 ? null : ellipsisTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
        }

        @Override // com.yandex.div.json.JsonTemplate
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public DivText.Ellipsis mo124140a(ParsingEnvironment env, JSONObject rawData) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(rawData, "rawData");
            return new DivText.Ellipsis(FieldKt.m123520j(this.actions, env, "actions", rawData, null, f143540f, 8, null), FieldKt.m123520j(this.images, env, "images", rawData, null, f143541g, 8, null), FieldKt.m123520j(this.ranges, env, "ranges", rawData, null, f143542h, 8, null), (Expression) FieldKt.m123512b(this.text, env, "text", rawData, f143543i));
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonTemplateParserKt.m123449g(jSONObject, "actions", this.actions);
            JsonTemplateParserKt.m123449g(jSONObject, "images", this.images);
            JsonTemplateParserKt.m123449g(jSONObject, "ranges", this.ranges);
            JsonTemplateParserKt.m123447e(jSONObject, "text", this.text);
            return jSONObject;
        }
    }

    @Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 +2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002,-B/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R \u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001a0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001a0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001a0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0015R \u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u001a0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0015R \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u001a0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0015R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0015¨\u0006."}, m150671d2 = {"Lcom/yandex/div2/DivTextTemplate$ImageTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivText$Image;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivTextTemplate$ImageTemplate;ZLorg/json/JSONObject;)V", "rawData", "m", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivText$Image;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div2/DivTextTemplate$ImageTemplate$AccessibilityTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "accessibility", "Lcom/yandex/div2/DivFixedSizeTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "height", "Lcom/yandex/div/json/expressions/Expression;", "c", "preloadRequired", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "start", "", "e", "tintColor", "Lcom/yandex/div2/DivBlendMode;", "f", "tintMode", "Landroid/net/Uri;", "g", "url", "h", "width", "i", "AccessibilityTemplate", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class ImageTemplate implements JSONSerializable, JsonTemplate<DivText.Image> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: j */
        private static final DivFixedSize f143555j;

        /* JADX INFO: renamed from: k */
        private static final Expression f143556k;

        /* JADX INFO: renamed from: l */
        private static final Expression f143557l;

        /* JADX INFO: renamed from: m */
        private static final DivFixedSize f143558m;

        /* JADX INFO: renamed from: n */
        private static final TypeHelper f143559n;

        /* JADX INFO: renamed from: o */
        private static final ValueValidator f143560o;

        /* JADX INFO: renamed from: p */
        private static final ValueValidator f143561p;

        /* JADX INFO: renamed from: q */
        private static final Function3 f143562q;

        /* JADX INFO: renamed from: r */
        private static final Function3 f143563r;

        /* JADX INFO: renamed from: s */
        private static final Function3 f143564s;

        /* JADX INFO: renamed from: t */
        private static final Function3 f143565t;

        /* JADX INFO: renamed from: u */
        private static final Function3 f143566u;

        /* JADX INFO: renamed from: v */
        private static final Function3 f143567v;

        /* JADX INFO: renamed from: w */
        private static final Function3 f143568w;

        /* JADX INFO: renamed from: x */
        private static final Function3 f143569x;

        /* JADX INFO: renamed from: y */
        private static final Function2 f143570y;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field accessibility;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Field height;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Field preloadRequired;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Field start;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Field tintColor;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Field tintMode;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Field url;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Field width;

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\u001cB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016¨\u0006\u001d"}, m150671d2 = {"Lcom/yandex/div2/DivTextTemplate$ImageTemplate$AccessibilityTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivText$Image$Accessibility;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivTextTemplate$ImageTemplate$AccessibilityTemplate;ZLorg/json/JSONObject;)V", "rawData", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivText$Image$Accessibility;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "Lcom/yandex/div/json/expressions/Expression;", "", "a", "Lcom/yandex/div/internal/template/Field;", "description", "Lcom/yandex/div2/DivText$Image$Accessibility$Type;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "type", "c", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static class AccessibilityTemplate implements JSONSerializable, JsonTemplate<DivText.Image.Accessibility> {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: d */
            private static final DivText.Image.Accessibility.Type f143580d = DivText.Image.Accessibility.Type.AUTO;

            /* JADX INFO: renamed from: e */
            private static final Function3 f143581e = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$AccessibilityTemplate$Companion$DESCRIPTION_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
                }
            };

            /* JADX INFO: renamed from: f */
            private static final Function3 f143582f = new Function3<String, JSONObject, ParsingEnvironment, DivText.Image.Accessibility.Type>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$AccessibilityTemplate$Companion$TYPE_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivText.Image.Accessibility.Type invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    DivText.Image.Accessibility.Type type = (DivText.Image.Accessibility.Type) JsonParser.m123349G(json, key, DivText.Image.Accessibility.Type.INSTANCE.m128949a(), env.getLogger(), env);
                    return type == null ? DivTextTemplate.ImageTemplate.AccessibilityTemplate.f143580d : type;
                }
            };

            /* JADX INFO: renamed from: g */
            private static final Function2 f143583g = new Function2<ParsingEnvironment, JSONObject, AccessibilityTemplate>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$AccessibilityTemplate$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivTextTemplate.ImageTemplate.AccessibilityTemplate invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return new DivTextTemplate.ImageTemplate.AccessibilityTemplate(env, null, false, it, 6, null);
                }
            };

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final Field description;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final Field type;

            /* JADX INFO: loaded from: classes3.dex */
            @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/div2/DivTextTemplate$ImageTemplate$AccessibilityTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivTextTemplate$ImageTemplate$AccessibilityTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div2/DivText$Image$Accessibility$Type;", "TYPE_DEFAULT_VALUE", "Lcom/yandex/div2/DivText$Image$Accessibility$Type;", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
            public static final class Companion {
                private Companion() {
                }

                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* JADX INFO: renamed from: a */
                public final Function2 m129215a() {
                    return AccessibilityTemplate.f143583g;
                }
            }

            public AccessibilityTemplate(ParsingEnvironment env, AccessibilityTemplate accessibilityTemplate, boolean z2, JSONObject json) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(json, "json");
                ParsingErrorLogger logger = env.getLogger();
                Field fieldM123437u = JsonTemplateParser.m123437u(json, "description", z2, accessibilityTemplate != null ? accessibilityTemplate.description : null, logger, env, TypeHelpersKt.f135653c);
                Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
                this.description = fieldM123437u;
                Field fieldM123433q = JsonTemplateParser.m123433q(json, "type", z2, accessibilityTemplate != null ? accessibilityTemplate.type : null, DivText.Image.Accessibility.Type.INSTANCE.m128949a(), logger, env);
                Intrinsics.m151743i(fieldM123433q, "readOptionalField(json, …FROM_STRING, logger, env)");
                this.type = fieldM123433q;
            }

            public /* synthetic */ AccessibilityTemplate(ParsingEnvironment parsingEnvironment, AccessibilityTemplate accessibilityTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(parsingEnvironment, (i3 & 2) != 0 ? null : accessibilityTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
            }

            @Override // com.yandex.div.json.JsonTemplate
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public DivText.Image.Accessibility mo124140a(ParsingEnvironment env, JSONObject rawData) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(rawData, "rawData");
                Expression expression = (Expression) FieldKt.m123515e(this.description, env, "description", rawData, f143581e);
                DivText.Image.Accessibility.Type type = (DivText.Image.Accessibility.Type) FieldKt.m123515e(this.type, env, "type", rawData, f143582f);
                if (type == null) {
                    type = f143580d;
                }
                return new DivText.Image.Accessibility(expression, type);
            }

            @Override // com.yandex.div.json.JSONSerializable
            /* JADX INFO: renamed from: u */
            public JSONObject mo124139u() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                JsonTemplateParserKt.m123447e(jSONObject, "description", this.description);
                JsonTemplateParserKt.m123445c(jSONObject, "type", this.type, new Function1<DivText.Image.Accessibility.Type, Object>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$AccessibilityTemplate$writeToJSON$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(DivText.Image.Accessibility.Type v2) {
                        Intrinsics.m151744j(v2, "v");
                        return DivText.Image.Accessibility.Type.INSTANCE.m128950b(v2);
                    }
                });
                return jSONObject;
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        @Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div2/DivTextTemplate$ImageTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivTextTemplate$ImageTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div2/DivFixedSize;", "HEIGHT_DEFAULT_VALUE", "Lcom/yandex/div2/DivFixedSize;", "Lcom/yandex/div/json/expressions/Expression;", "", "PRELOAD_REQUIRED_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "START_TEMPLATE_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "START_VALIDATOR", "Lcom/yandex/div2/DivBlendMode;", "TINT_MODE_DEFAULT_VALUE", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_TINT_MODE", "Lcom/yandex/div/internal/parser/TypeHelper;", "WIDTH_DEFAULT_VALUE", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function2 m129220a() {
                return ImageTemplate.f143570y;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        static {
            Expression.Companion companion = Expression.INSTANCE;
            int i3 = 1;
            f143555j = new DivFixedSize(null == true ? 1 : 0, companion.m124188a(20L), i3, null == true ? 1 : 0);
            f143556k = companion.m124188a(Boolean.FALSE);
            f143557l = companion.m124188a(DivBlendMode.SOURCE_IN);
            f143558m = new DivFixedSize(null == true ? 1 : 0, companion.m124188a(20L), i3, null == true ? 1 : 0);
            f143559n = TypeHelper.INSTANCE.m123481a(ArraysKt.m150994p0(DivBlendMode.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$Companion$TYPE_HELPER_TINT_MODE$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivBlendMode);
                }
            });
            f143560o = new ValueValidator() { // from class: com.yandex.div2.eh
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.ImageTemplate.m129202d(((Long) obj).longValue());
                }
            };
            f143561p = new ValueValidator() { // from class: com.yandex.div2.fh
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.ImageTemplate.m129203e(((Long) obj).longValue());
                }
            };
            f143562q = new Function3<String, JSONObject, ParsingEnvironment, DivText.Image.Accessibility>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$Companion$ACCESSIBILITY_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivText.Image.Accessibility invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return (DivText.Image.Accessibility) JsonParser.m123345C(json, key, DivText.Image.Accessibility.INSTANCE.m128944b(), env.getLogger(), env);
                }
            };
            f143563r = new Function3<String, JSONObject, ParsingEnvironment, DivFixedSize>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$Companion$HEIGHT_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivFixedSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, key, DivFixedSize.INSTANCE.m125855b(), env.getLogger(), env);
                    return divFixedSize == null ? DivTextTemplate.ImageTemplate.f143555j : divFixedSize;
                }
            };
            f143564s = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$Companion$PRELOAD_REQUIRED_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivTextTemplate.ImageTemplate.f143556k, TypeHelpersKt.f135651a);
                    return expressionM123356N == null ? DivTextTemplate.ImageTemplate.f143556k : expressionM123356N;
                }
            };
            f143565t = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$Companion$START_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123384v = JsonParser.m123384v(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.ImageTemplate.f143561p, env.getLogger(), env, TypeHelpersKt.f135652b);
                    Intrinsics.m151743i(expressionM123384v, "readExpression(json, key…er, env, TYPE_HELPER_INT)");
                    return expressionM123384v;
                }
            };
            f143566u = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$Companion$TINT_COLOR_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123355M(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, TypeHelpersKt.f135656f);
                }
            };
            f143567v = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivBlendMode>>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$Companion$TINT_MODE_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, DivBlendMode.INSTANCE.m124964a(), env.getLogger(), env, DivTextTemplate.ImageTemplate.f143557l, DivTextTemplate.ImageTemplate.f143559n);
                    return expressionM123356N == null ? DivTextTemplate.ImageTemplate.f143557l : expressionM123356N;
                }
            };
            f143568w = new Function3<String, JSONObject, ParsingEnvironment, Expression<Uri>>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$Companion$URL_READER$1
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
            f143569x = new Function3<String, JSONObject, ParsingEnvironment, DivFixedSize>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$Companion$WIDTH_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivFixedSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    DivFixedSize divFixedSize = (DivFixedSize) JsonParser.m123345C(json, key, DivFixedSize.INSTANCE.m125855b(), env.getLogger(), env);
                    return divFixedSize == null ? DivTextTemplate.ImageTemplate.f143558m : divFixedSize;
                }
            };
            f143570y = new Function2<ParsingEnvironment, JSONObject, ImageTemplate>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivTextTemplate.ImageTemplate invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return new DivTextTemplate.ImageTemplate(env, null, false, it, 6, null);
                }
            };
        }

        public ImageTemplate(ParsingEnvironment env, ImageTemplate imageTemplate, boolean z2, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Field fieldM123435s = JsonTemplateParser.m123435s(json, "accessibility", z2, imageTemplate != null ? imageTemplate.accessibility : null, AccessibilityTemplate.INSTANCE.m129215a(), logger, env);
            Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.accessibility = fieldM123435s;
            Field field = imageTemplate != null ? imageTemplate.height : null;
            DivFixedSizeTemplate.Companion companion = DivFixedSizeTemplate.INSTANCE;
            Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "height", z2, field, companion.m125868a(), logger, env);
            Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.height = fieldM123435s2;
            Field fieldM123439w = JsonTemplateParser.m123439w(json, "preload_required", z2, imageTemplate != null ? imageTemplate.preloadRequired : null, ParsingConvertersKt.m123463a(), logger, env, TypeHelpersKt.f135651a);
            Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
            this.preloadRequired = fieldM123439w;
            Field fieldM123427k = JsonTemplateParser.m123427k(json, "start", z2, imageTemplate != null ? imageTemplate.start : null, ParsingConvertersKt.m123466d(), f143560o, logger, env, TypeHelpersKt.f135652b);
            Intrinsics.m151743i(fieldM123427k, "readFieldWithExpression(…er, env, TYPE_HELPER_INT)");
            this.start = fieldM123427k;
            Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "tint_color", z2, imageTemplate != null ? imageTemplate.tintColor : null, ParsingConvertersKt.m123467e(), logger, env, TypeHelpersKt.f135656f);
            Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
            this.tintColor = fieldM123439w2;
            Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "tint_mode", z2, imageTemplate != null ? imageTemplate.tintMode : null, DivBlendMode.INSTANCE.m124964a(), logger, env, f143559n);
            Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…v, TYPE_HELPER_TINT_MODE)");
            this.tintMode = fieldM123439w3;
            Field fieldM123428l = JsonTemplateParser.m123428l(json, "url", z2, imageTemplate != null ? imageTemplate.url : null, ParsingConvertersKt.m123468f(), logger, env, TypeHelpersKt.f135655e);
            Intrinsics.m151743i(fieldM123428l, "readFieldWithExpression(…er, env, TYPE_HELPER_URI)");
            this.url = fieldM123428l;
            Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "width", z2, imageTemplate != null ? imageTemplate.width : null, companion.m125868a(), logger, env);
            Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.width = fieldM123435s3;
        }

        public /* synthetic */ ImageTemplate(ParsingEnvironment parsingEnvironment, ImageTemplate imageTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(parsingEnvironment, (i3 & 2) != 0 ? null : imageTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final boolean m129202d(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final boolean m129203e(long j3) {
            return j3 >= 0;
        }

        @Override // com.yandex.div.json.JsonTemplate
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public DivText.Image mo124140a(ParsingEnvironment env, JSONObject rawData) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(rawData, "rawData");
            DivText.Image.Accessibility accessibility = (DivText.Image.Accessibility) FieldKt.m123518h(this.accessibility, env, "accessibility", rawData, f143562q);
            DivFixedSize divFixedSize = (DivFixedSize) FieldKt.m123518h(this.height, env, "height", rawData, f143563r);
            if (divFixedSize == null) {
                divFixedSize = f143555j;
            }
            DivFixedSize divFixedSize2 = divFixedSize;
            Expression expression = (Expression) FieldKt.m123515e(this.preloadRequired, env, "preload_required", rawData, f143564s);
            if (expression == null) {
                expression = f143556k;
            }
            Expression expression2 = expression;
            Expression expression3 = (Expression) FieldKt.m123512b(this.start, env, "start", rawData, f143565t);
            Expression expression4 = (Expression) FieldKt.m123515e(this.tintColor, env, "tint_color", rawData, f143566u);
            Expression expression5 = (Expression) FieldKt.m123515e(this.tintMode, env, "tint_mode", rawData, f143567v);
            if (expression5 == null) {
                expression5 = f143557l;
            }
            Expression expression6 = expression5;
            Expression expression7 = (Expression) FieldKt.m123512b(this.url, env, "url", rawData, f143568w);
            DivFixedSize divFixedSize3 = (DivFixedSize) FieldKt.m123518h(this.width, env, "width", rawData, f143569x);
            if (divFixedSize3 == null) {
                divFixedSize3 = f143558m;
            }
            return new DivText.Image(accessibility, divFixedSize2, expression2, expression3, expression4, expression6, expression7, divFixedSize3);
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonTemplateParserKt.m123451i(jSONObject, "accessibility", this.accessibility);
            JsonTemplateParserKt.m123451i(jSONObject, "height", this.height);
            JsonTemplateParserKt.m123447e(jSONObject, "preload_required", this.preloadRequired);
            JsonTemplateParserKt.m123447e(jSONObject, "start", this.start);
            JsonTemplateParserKt.m123448f(jSONObject, "tint_color", this.tintColor, ParsingConvertersKt.m123464b());
            JsonTemplateParserKt.m123448f(jSONObject, "tint_mode", this.tintMode, new Function1<DivBlendMode, String>() { // from class: com.yandex.div2.DivTextTemplate$ImageTemplate$writeToJSON$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivBlendMode v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivBlendMode.INSTANCE.m124965b(v2);
                }
            });
            JsonTemplateParserKt.m123448f(jSONObject, "url", this.url, ParsingConvertersKt.m123469g());
            JsonTemplateParserKt.m123451i(jSONObject, "width", this.width);
            return jSONObject;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 E2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001FB/\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0000\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u0016R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0016R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0016R \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0016R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0016R \u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0016R \u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0016R \u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b2\u0010\u0016R \u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010\u0016R \u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u0010\u0016R \u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0016R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010\u0016R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020>0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0016R \u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0016R \u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u001e0\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0016¨\u0006G"}, m150671d2 = {"Lcom/yandex/div2/DivTextTemplate$RangeTemplate;", "Lcom/yandex/div/json/JSONSerializable;", "Lcom/yandex/div/json/JsonTemplate;", "Lcom/yandex/div2/DivText$Range;", "Lcom/yandex/div/json/ParsingEnvironment;", C13832nb.f102294o, "parent", "", "topLevel", "Lorg/json/JSONObject;", "json", "<init>", "(Lcom/yandex/div/json/ParsingEnvironment;Lcom/yandex/div2/DivTextTemplate$RangeTemplate;ZLorg/json/JSONObject;)V", "rawData", "M", "(Lcom/yandex/div/json/ParsingEnvironment;Lorg/json/JSONObject;)Lcom/yandex/div2/DivText$Range;", "u", "()Lorg/json/JSONObject;", "Lcom/yandex/div/internal/template/Field;", "", "Lcom/yandex/div2/DivActionTemplate;", "a", "Lcom/yandex/div/internal/template/Field;", "actions", "Lcom/yandex/div2/DivTextRangeBackgroundTemplate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C23480G2.f163257g, "Lcom/yandex/div2/DivTextRangeBorderTemplate;", "c", "border", "Lcom/yandex/div/json/expressions/Expression;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, TtmlNode.END, "", "e", TtmlNode.ATTR_TTS_FONT_FAMILY, "f", "fontFeatureSettings", "g", TtmlNode.ATTR_TTS_FONT_SIZE, "Lcom/yandex/div2/DivSizeUnit;", "h", "fontSizeUnit", "Lcom/yandex/div2/DivFontWeight;", "i", TtmlNode.ATTR_TTS_FONT_WEIGHT, "j", "fontWeightValue", "", CampaignEx.JSON_KEY_AD_K, "letterSpacing", "l", "lineHeight", "m", "start", "Lcom/yandex/div2/DivLineStyle;", C13832nb.f102296q, "strike", "", "o", "textColor", "Lcom/yandex/div2/DivShadowTemplate;", TtmlNode.TAG_P, "textShadow", CampaignEx.JSON_KEY_AD_Q, "topOffset", "r", TtmlNode.UNDERLINE, "s", "Companion", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static class RangeTemplate implements JSONSerializable, JsonTemplate<DivText.Range> {

        /* JADX INFO: renamed from: A */
        private static final ValueValidator f143601A;

        /* JADX INFO: renamed from: B */
        private static final ValueValidator f143602B;

        /* JADX INFO: renamed from: C */
        private static final ValueValidator f143603C;

        /* JADX INFO: renamed from: D */
        private static final ValueValidator f143604D;

        /* JADX INFO: renamed from: E */
        private static final ValueValidator f143605E;

        /* JADX INFO: renamed from: F */
        private static final ValueValidator f143606F;

        /* JADX INFO: renamed from: G */
        private static final ValueValidator f143607G;

        /* JADX INFO: renamed from: H */
        private static final ValueValidator f143608H;

        /* JADX INFO: renamed from: I */
        private static final ValueValidator f143609I;

        /* JADX INFO: renamed from: J */
        private static final ValueValidator f143610J;

        /* JADX INFO: renamed from: K */
        private static final Function3 f143611K;

        /* JADX INFO: renamed from: L */
        private static final Function3 f143612L;

        /* JADX INFO: renamed from: M */
        private static final Function3 f143613M;

        /* JADX INFO: renamed from: N */
        private static final Function3 f143614N;

        /* JADX INFO: renamed from: O */
        private static final Function3 f143615O;

        /* JADX INFO: renamed from: P */
        private static final Function3 f143616P;

        /* JADX INFO: renamed from: Q */
        private static final Function3 f143617Q;

        /* JADX INFO: renamed from: R */
        private static final Function3 f143618R;

        /* JADX INFO: renamed from: S */
        private static final Function3 f143619S;

        /* JADX INFO: renamed from: T */
        private static final Function3 f143620T;

        /* JADX INFO: renamed from: U */
        private static final Function3 f143621U;

        /* JADX INFO: renamed from: V */
        private static final Function3 f143622V;

        /* JADX INFO: renamed from: W */
        private static final Function3 f143623W;

        /* JADX INFO: renamed from: X */
        private static final Function3 f143624X;

        /* JADX INFO: renamed from: Y */
        private static final Function3 f143625Y;

        /* JADX INFO: renamed from: Z */
        private static final Function3 f143626Z;

        /* JADX INFO: renamed from: a0 */
        private static final Function3 f143627a0;

        /* JADX INFO: renamed from: b0 */
        private static final Function3 f143628b0;

        /* JADX INFO: renamed from: c0 */
        private static final Function2 f143629c0;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: t */
        private static final Expression f143631t = Expression.INSTANCE.m124188a(DivSizeUnit.SP);

        /* JADX INFO: renamed from: u */
        private static final TypeHelper f143632u;

        /* JADX INFO: renamed from: v */
        private static final TypeHelper f143633v;

        /* JADX INFO: renamed from: w */
        private static final TypeHelper f143634w;

        /* JADX INFO: renamed from: x */
        private static final TypeHelper f143635x;

        /* JADX INFO: renamed from: y */
        private static final ValueValidator f143636y;

        /* JADX INFO: renamed from: z */
        private static final ValueValidator f143637z;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Field actions;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Field background;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Field border;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Field end;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final Field fontFamily;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Field fontFeatureSettings;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Field fontSize;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Field fontSizeUnit;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Field fontWeight;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Field fontWeightValue;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Field letterSpacing;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final Field lineHeight;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final Field start;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final Field strike;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final Field textColor;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        public final Field textShadow;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final Field topOffset;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        public final Field underline;

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000fR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u000fR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u000fR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u000fR\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u000fR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u000fR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u000fR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020$0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010!¨\u0006'"}, m150671d2 = {"Lcom/yandex/div2/DivTextTemplate$RangeTemplate$Companion;", "", "<init>", "()V", "Lkotlin/Function2;", "Lcom/yandex/div/json/ParsingEnvironment;", "Lorg/json/JSONObject;", "Lcom/yandex/div2/DivTextTemplate$RangeTemplate;", "CREATOR", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "Lcom/yandex/div/internal/parser/ValueValidator;", "", "END_TEMPLATE_VALIDATOR", "Lcom/yandex/div/internal/parser/ValueValidator;", "END_VALIDATOR", "FONT_SIZE_TEMPLATE_VALIDATOR", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivSizeUnit;", "FONT_SIZE_UNIT_DEFAULT_VALUE", "Lcom/yandex/div/json/expressions/Expression;", "FONT_SIZE_VALIDATOR", "FONT_WEIGHT_VALUE_TEMPLATE_VALIDATOR", "FONT_WEIGHT_VALUE_VALIDATOR", "LINE_HEIGHT_TEMPLATE_VALIDATOR", "LINE_HEIGHT_VALIDATOR", "START_TEMPLATE_VALIDATOR", "START_VALIDATOR", "TOP_OFFSET_TEMPLATE_VALIDATOR", "TOP_OFFSET_VALIDATOR", "Lcom/yandex/div/internal/parser/TypeHelper;", "TYPE_HELPER_FONT_SIZE_UNIT", "Lcom/yandex/div/internal/parser/TypeHelper;", "Lcom/yandex/div2/DivFontWeight;", "TYPE_HELPER_FONT_WEIGHT", "Lcom/yandex/div2/DivLineStyle;", "TYPE_HELPER_STRIKE", "TYPE_HELPER_UNDERLINE", "div-data_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final Function2 m129269a() {
                return RangeTemplate.f143629c0;
            }
        }

        static {
            TypeHelper.Companion companion = TypeHelper.INSTANCE;
            f143632u = companion.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$TYPE_HELPER_FONT_SIZE_UNIT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivSizeUnit);
                }
            });
            f143633v = companion.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$TYPE_HELPER_FONT_WEIGHT$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivFontWeight);
                }
            });
            f143634w = companion.m123481a(ArraysKt.m150994p0(DivLineStyle.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$TYPE_HELPER_STRIKE$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivLineStyle);
                }
            });
            f143635x = companion.m123481a(ArraysKt.m150994p0(DivLineStyle.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$TYPE_HELPER_UNDERLINE$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object it) {
                    Intrinsics.m151744j(it, "it");
                    return Boolean.valueOf(it instanceof DivLineStyle);
                }
            });
            f143636y = new ValueValidator() { // from class: com.yandex.div2.gh
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.RangeTemplate.m129256n(((Long) obj).longValue());
                }
            };
            f143637z = new ValueValidator() { // from class: com.yandex.div2.lh
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.RangeTemplate.m129257o(((Long) obj).longValue());
                }
            };
            f143601A = new ValueValidator() { // from class: com.yandex.div2.mh
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.RangeTemplate.m129258p(((Long) obj).longValue());
                }
            };
            f143602B = new ValueValidator() { // from class: com.yandex.div2.nh
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.RangeTemplate.m129259q(((Long) obj).longValue());
                }
            };
            f143603C = new ValueValidator() { // from class: com.yandex.div2.oh
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.RangeTemplate.m129260r(((Long) obj).longValue());
                }
            };
            f143604D = new ValueValidator() { // from class: com.yandex.div2.ph
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.RangeTemplate.m129261s(((Long) obj).longValue());
                }
            };
            f143605E = new ValueValidator() { // from class: com.yandex.div2.qh
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.RangeTemplate.m129262t(((Long) obj).longValue());
                }
            };
            f143606F = new ValueValidator() { // from class: com.yandex.div2.rh
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.RangeTemplate.m129263v(((Long) obj).longValue());
                }
            };
            f143607G = new ValueValidator() { // from class: com.yandex.div2.hh
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.RangeTemplate.m129264w(((Long) obj).longValue());
                }
            };
            f143608H = new ValueValidator() { // from class: com.yandex.div2.ih
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.RangeTemplate.m129265x(((Long) obj).longValue());
                }
            };
            f143609I = new ValueValidator() { // from class: com.yandex.div2.jh
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.RangeTemplate.m129266y(((Long) obj).longValue());
                }
            };
            f143610J = new ValueValidator() { // from class: com.yandex.div2.kh
                @Override // com.yandex.div.internal.parser.ValueValidator
                /* JADX INFO: renamed from: a */
                public final boolean mo123489a(Object obj) {
                    return DivTextTemplate.RangeTemplate.m129267z(((Long) obj).longValue());
                }
            };
            f143611K = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$ACTIONS_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
                }
            };
            f143612L = new Function3<String, JSONObject, ParsingEnvironment, DivTextRangeBackground>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$BACKGROUND_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivTextRangeBackground invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return (DivTextRangeBackground) JsonParser.m123345C(json, key, DivTextRangeBackground.INSTANCE.m129022b(), env.getLogger(), env);
                }
            };
            f143613M = new Function3<String, JSONObject, ParsingEnvironment, DivTextRangeBorder>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$BORDER_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivTextRangeBorder invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return (DivTextRangeBorder) JsonParser.m123345C(json, key, DivTextRangeBorder.INSTANCE.m129039b(), env.getLogger(), env);
                }
            };
            f143614N = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$END_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123384v = JsonParser.m123384v(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.RangeTemplate.f143637z, env.getLogger(), env, TypeHelpersKt.f135652b);
                    Intrinsics.m151743i(expressionM123384v, "readExpression(json, key…er, env, TYPE_HELPER_INT)");
                    return expressionM123384v;
                }
            };
            f143615O = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$FONT_FAMILY_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
                }
            };
            f143616P = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$FONT_FEATURE_SETTINGS_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
                }
            };
            f143617Q = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$FONT_SIZE_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.RangeTemplate.f143602B, env.getLogger(), env, TypeHelpersKt.f135652b);
                }
            };
            f143618R = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivSizeUnit>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$FONT_SIZE_UNIT_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123356N = JsonParser.m123356N(json, key, DivSizeUnit.INSTANCE.m128119a(), env.getLogger(), env, DivTextTemplate.RangeTemplate.f143631t, DivTextTemplate.RangeTemplate.f143632u);
                    return expressionM123356N == null ? DivTextTemplate.RangeTemplate.f143631t : expressionM123356N;
                }
            };
            f143619S = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivFontWeight>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$FONT_WEIGHT_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123355M(json, key, DivFontWeight.INSTANCE.m125904a(), env.getLogger(), env, DivTextTemplate.RangeTemplate.f143633v);
                }
            };
            f143620T = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$FONT_WEIGHT_VALUE_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.RangeTemplate.f143604D, env.getLogger(), env, TypeHelpersKt.f135652b);
                }
            };
            f143621U = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$LETTER_SPACING_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123355M(json, key, ParsingConvertersKt.m123465c(), env.getLogger(), env, TypeHelpersKt.f135654d);
                }
            };
            f143622V = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$LINE_HEIGHT_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.RangeTemplate.f143606F, env.getLogger(), env, TypeHelpersKt.f135652b);
                }
            };
            f143623W = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$START_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    Expression expressionM123384v = JsonParser.m123384v(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.RangeTemplate.f143608H, env.getLogger(), env, TypeHelpersKt.f135652b);
                    Intrinsics.m151743i(expressionM123384v, "readExpression(json, key…er, env, TYPE_HELPER_INT)");
                    return expressionM123384v;
                }
            };
            f143624X = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivLineStyle>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$STRIKE_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123355M(json, key, DivLineStyle.INSTANCE.m127079a(), env.getLogger(), env, DivTextTemplate.RangeTemplate.f143634w);
                }
            };
            f143625Y = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$TEXT_COLOR_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123355M(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, TypeHelpersKt.f135656f);
                }
            };
            f143626Z = new Function3<String, JSONObject, ParsingEnvironment, DivShadow>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$TEXT_SHADOW_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivShadow invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return (DivShadow) JsonParser.m123345C(json, key, DivShadow.INSTANCE.m128050b(), env.getLogger(), env);
                }
            };
            f143627a0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$TOP_OFFSET_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.RangeTemplate.f143610J, env.getLogger(), env, TypeHelpersKt.f135652b);
                }
            };
            f143628b0 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivLineStyle>>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$UNDERLINE_READER$1
                @Override // kotlin.jvm.functions.Function3
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                    Intrinsics.m151744j(key, "key");
                    Intrinsics.m151744j(json, "json");
                    Intrinsics.m151744j(env, "env");
                    return JsonParser.m123355M(json, key, DivLineStyle.INSTANCE.m127079a(), env.getLogger(), env, DivTextTemplate.RangeTemplate.f143635x);
                }
            };
            f143629c0 = new Function2<ParsingEnvironment, JSONObject, RangeTemplate>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$Companion$CREATOR$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DivTextTemplate.RangeTemplate invoke(ParsingEnvironment env, JSONObject it) {
                    Intrinsics.m151744j(env, "env");
                    Intrinsics.m151744j(it, "it");
                    return new DivTextTemplate.RangeTemplate(env, null, false, it, 6, null);
                }
            };
        }

        public RangeTemplate(ParsingEnvironment env, RangeTemplate rangeTemplate, boolean z2, JSONObject json) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(json, "json");
            ParsingErrorLogger logger = env.getLogger();
            Field fieldM123414A = JsonTemplateParser.m123414A(json, "actions", z2, rangeTemplate != null ? rangeTemplate.actions : null, DivActionTemplate.INSTANCE.m124736a(), logger, env);
            Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
            this.actions = fieldM123414A;
            Field fieldM123435s = JsonTemplateParser.m123435s(json, C23480G2.f163257g, z2, rangeTemplate != null ? rangeTemplate.background : null, DivTextRangeBackgroundTemplate.INSTANCE.m129030a(), logger, env);
            Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.background = fieldM123435s;
            Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "border", z2, rangeTemplate != null ? rangeTemplate.border : null, DivTextRangeBorderTemplate.INSTANCE.m129048a(), logger, env);
            Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.border = fieldM123435s2;
            Field field = rangeTemplate != null ? rangeTemplate.end : null;
            Function1 function1M123466d = ParsingConvertersKt.m123466d();
            ValueValidator valueValidator = f143636y;
            TypeHelper typeHelper = TypeHelpersKt.f135652b;
            Field fieldM123427k = JsonTemplateParser.m123427k(json, TtmlNode.END, z2, field, function1M123466d, valueValidator, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123427k, "readFieldWithExpression(…er, env, TYPE_HELPER_INT)");
            this.end = fieldM123427k;
            Field field2 = rangeTemplate != null ? rangeTemplate.fontFamily : null;
            TypeHelper typeHelper2 = TypeHelpersKt.f135653c;
            Field fieldM123437u = JsonTemplateParser.m123437u(json, "font_family", z2, field2, logger, env, typeHelper2);
            Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
            this.fontFamily = fieldM123437u;
            Field fieldM123437u2 = JsonTemplateParser.m123437u(json, "font_feature_settings", z2, rangeTemplate != null ? rangeTemplate.fontFeatureSettings : null, logger, env, typeHelper2);
            Intrinsics.m151743i(fieldM123437u2, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
            this.fontFeatureSettings = fieldM123437u2;
            Field fieldM123438v = JsonTemplateParser.m123438v(json, "font_size", z2, rangeTemplate != null ? rangeTemplate.fontSize : null, ParsingConvertersKt.m123466d(), f143601A, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
            this.fontSize = fieldM123438v;
            Field fieldM123439w = JsonTemplateParser.m123439w(json, "font_size_unit", z2, rangeTemplate != null ? rangeTemplate.fontSizeUnit : null, DivSizeUnit.INSTANCE.m128119a(), logger, env, f143632u);
            Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…PE_HELPER_FONT_SIZE_UNIT)");
            this.fontSizeUnit = fieldM123439w;
            Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "font_weight", z2, rangeTemplate != null ? rangeTemplate.fontWeight : null, DivFontWeight.INSTANCE.m125904a(), logger, env, f143633v);
            Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp… TYPE_HELPER_FONT_WEIGHT)");
            this.fontWeight = fieldM123439w2;
            Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "font_weight_value", z2, rangeTemplate != null ? rangeTemplate.fontWeightValue : null, ParsingConvertersKt.m123466d(), f143603C, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
            this.fontWeightValue = fieldM123438v2;
            Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "letter_spacing", z2, rangeTemplate != null ? rangeTemplate.letterSpacing : null, ParsingConvertersKt.m123465c(), logger, env, TypeHelpersKt.f135654d);
            Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
            this.letterSpacing = fieldM123439w3;
            Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "line_height", z2, rangeTemplate != null ? rangeTemplate.lineHeight : null, ParsingConvertersKt.m123466d(), f143605E, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
            this.lineHeight = fieldM123438v3;
            Field fieldM123427k2 = JsonTemplateParser.m123427k(json, "start", z2, rangeTemplate != null ? rangeTemplate.start : null, ParsingConvertersKt.m123466d(), f143607G, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123427k2, "readFieldWithExpression(…er, env, TYPE_HELPER_INT)");
            this.start = fieldM123427k2;
            Field field3 = rangeTemplate != null ? rangeTemplate.strike : null;
            DivLineStyle.Companion companion = DivLineStyle.INSTANCE;
            Field fieldM123439w4 = JsonTemplateParser.m123439w(json, "strike", z2, field3, companion.m127079a(), logger, env, f143634w);
            Intrinsics.m151743i(fieldM123439w4, "readOptionalFieldWithExp… env, TYPE_HELPER_STRIKE)");
            this.strike = fieldM123439w4;
            Field fieldM123439w5 = JsonTemplateParser.m123439w(json, "text_color", z2, rangeTemplate != null ? rangeTemplate.textColor : null, ParsingConvertersKt.m123467e(), logger, env, TypeHelpersKt.f135656f);
            Intrinsics.m151743i(fieldM123439w5, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
            this.textColor = fieldM123439w5;
            Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "text_shadow", z2, rangeTemplate != null ? rangeTemplate.textShadow : null, DivShadowTemplate.INSTANCE.m128067a(), logger, env);
            Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
            this.textShadow = fieldM123435s3;
            Field fieldM123438v4 = JsonTemplateParser.m123438v(json, "top_offset", z2, rangeTemplate != null ? rangeTemplate.topOffset : null, ParsingConvertersKt.m123466d(), f143609I, logger, env, typeHelper);
            Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
            this.topOffset = fieldM123438v4;
            Field fieldM123439w6 = JsonTemplateParser.m123439w(json, TtmlNode.UNDERLINE, z2, rangeTemplate != null ? rangeTemplate.underline : null, companion.m127079a(), logger, env, f143635x);
            Intrinsics.m151743i(fieldM123439w6, "readOptionalFieldWithExp…v, TYPE_HELPER_UNDERLINE)");
            this.underline = fieldM123439w6;
        }

        public /* synthetic */ RangeTemplate(ParsingEnvironment parsingEnvironment, RangeTemplate rangeTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(parsingEnvironment, (i3 & 2) != 0 ? null : rangeTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static final boolean m129256n(long j3) {
            return j3 > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static final boolean m129257o(long j3) {
            return j3 > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final boolean m129258p(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static final boolean m129259q(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public static final boolean m129260r(long j3) {
            return j3 > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public static final boolean m129261s(long j3) {
            return j3 > 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public static final boolean m129262t(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public static final boolean m129263v(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public static final boolean m129264w(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: x */
        public static final boolean m129265x(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: y */
        public static final boolean m129266y(long j3) {
            return j3 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: z */
        public static final boolean m129267z(long j3) {
            return j3 >= 0;
        }

        @Override // com.yandex.div.json.JsonTemplate
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public DivText.Range mo124140a(ParsingEnvironment env, JSONObject rawData) {
            Intrinsics.m151744j(env, "env");
            Intrinsics.m151744j(rawData, "rawData");
            List listM123520j = FieldKt.m123520j(this.actions, env, "actions", rawData, null, f143611K, 8, null);
            DivTextRangeBackground divTextRangeBackground = (DivTextRangeBackground) FieldKt.m123518h(this.background, env, C23480G2.f163257g, rawData, f143612L);
            DivTextRangeBorder divTextRangeBorder = (DivTextRangeBorder) FieldKt.m123518h(this.border, env, "border", rawData, f143613M);
            Expression expression = (Expression) FieldKt.m123512b(this.end, env, TtmlNode.END, rawData, f143614N);
            Expression expression2 = (Expression) FieldKt.m123515e(this.fontFamily, env, "font_family", rawData, f143615O);
            Expression expression3 = (Expression) FieldKt.m123515e(this.fontFeatureSettings, env, "font_feature_settings", rawData, f143616P);
            Expression expression4 = (Expression) FieldKt.m123515e(this.fontSize, env, "font_size", rawData, f143617Q);
            Expression expression5 = (Expression) FieldKt.m123515e(this.fontSizeUnit, env, "font_size_unit", rawData, f143618R);
            if (expression5 == null) {
                expression5 = f143631t;
            }
            return new DivText.Range(listM123520j, divTextRangeBackground, divTextRangeBorder, expression, expression2, expression3, expression4, expression5, (Expression) FieldKt.m123515e(this.fontWeight, env, "font_weight", rawData, f143619S), (Expression) FieldKt.m123515e(this.fontWeightValue, env, "font_weight_value", rawData, f143620T), (Expression) FieldKt.m123515e(this.letterSpacing, env, "letter_spacing", rawData, f143621U), (Expression) FieldKt.m123515e(this.lineHeight, env, "line_height", rawData, f143622V), (Expression) FieldKt.m123512b(this.start, env, "start", rawData, f143623W), (Expression) FieldKt.m123515e(this.strike, env, "strike", rawData, f143624X), (Expression) FieldKt.m123515e(this.textColor, env, "text_color", rawData, f143625Y), (DivShadow) FieldKt.m123518h(this.textShadow, env, "text_shadow", rawData, f143626Z), (Expression) FieldKt.m123515e(this.topOffset, env, "top_offset", rawData, f143627a0), (Expression) FieldKt.m123515e(this.underline, env, TtmlNode.UNDERLINE, rawData, f143628b0));
        }

        @Override // com.yandex.div.json.JSONSerializable
        /* JADX INFO: renamed from: u */
        public JSONObject mo124139u() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            JsonTemplateParserKt.m123449g(jSONObject, "actions", this.actions);
            JsonTemplateParserKt.m123451i(jSONObject, C23480G2.f163257g, this.background);
            JsonTemplateParserKt.m123451i(jSONObject, "border", this.border);
            JsonTemplateParserKt.m123447e(jSONObject, TtmlNode.END, this.end);
            JsonTemplateParserKt.m123447e(jSONObject, "font_family", this.fontFamily);
            JsonTemplateParserKt.m123447e(jSONObject, "font_feature_settings", this.fontFeatureSettings);
            JsonTemplateParserKt.m123447e(jSONObject, "font_size", this.fontSize);
            JsonTemplateParserKt.m123448f(jSONObject, "font_size_unit", this.fontSizeUnit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$writeToJSON$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivSizeUnit v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivSizeUnit.INSTANCE.m128120b(v2);
                }
            });
            JsonTemplateParserKt.m123448f(jSONObject, "font_weight", this.fontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$writeToJSON$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivFontWeight v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivFontWeight.INSTANCE.m125905b(v2);
                }
            });
            JsonTemplateParserKt.m123447e(jSONObject, "font_weight_value", this.fontWeightValue);
            JsonTemplateParserKt.m123447e(jSONObject, "letter_spacing", this.letterSpacing);
            JsonTemplateParserKt.m123447e(jSONObject, "line_height", this.lineHeight);
            JsonTemplateParserKt.m123447e(jSONObject, "start", this.start);
            JsonTemplateParserKt.m123448f(jSONObject, "strike", this.strike, new Function1<DivLineStyle, String>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$writeToJSON$3
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivLineStyle v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivLineStyle.INSTANCE.m127080b(v2);
                }
            });
            JsonTemplateParserKt.m123448f(jSONObject, "text_color", this.textColor, ParsingConvertersKt.m123464b());
            JsonTemplateParserKt.m123451i(jSONObject, "text_shadow", this.textShadow);
            JsonTemplateParserKt.m123447e(jSONObject, "top_offset", this.topOffset);
            JsonTemplateParserKt.m123448f(jSONObject, TtmlNode.UNDERLINE, this.underline, new Function1<DivLineStyle, String>() { // from class: com.yandex.div2.DivTextTemplate$RangeTemplate$writeToJSON$4
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final String invoke(DivLineStyle v2) {
                    Intrinsics.m151744j(v2, "v");
                    return DivLineStyle.INSTANCE.m127080b(v2);
                }
            });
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
        f143374i0 = new DivAnimation(expressionM124188a, expressionM124188a2, null, null, expressionM124188a3, null, null, companion.m124188a(dValueOf), 108, null);
        f143376j0 = companion.m124188a(dValueOf);
        f143378k0 = companion.m124188a(12L);
        f143380l0 = companion.m124188a(DivSizeUnit.SP);
        f143382m0 = companion.m124188a(DivFontWeight.REGULAR);
        f143384n0 = new DivSize.WrapContent(new DivWrapContentSize(null, null, null == true ? 1 : 0, 7, null));
        f143386o0 = companion.m124188a(Double.valueOf(0.0d));
        f143388p0 = companion.m124188a(Boolean.FALSE);
        DivLineStyle divLineStyle = DivLineStyle.NONE;
        f143390q0 = companion.m124188a(divLineStyle);
        f143392r0 = companion.m124188a(DivAlignmentHorizontal.START);
        f143394s0 = companion.m124188a(DivAlignmentVertical.TOP);
        f143396t0 = companion.m124188a(-16777216);
        f143398u0 = companion.m124188a(divLineStyle);
        f143400v0 = companion.m124188a(DivVisibility.VISIBLE);
        f143402w0 = new DivSize.MatchParent(new DivMatchParentSize(null == true ? 1 : 0, 1, null == true ? 1 : 0));
        TypeHelper.Companion companion2 = TypeHelper.INSTANCE;
        f143404x0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TYPE_HELPER_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f143406y0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TYPE_HELPER_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f143408z0 = companion2.m123481a(ArraysKt.m150994p0(DivSizeUnit.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TYPE_HELPER_FONT_SIZE_UNIT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivSizeUnit);
            }
        });
        f143306A0 = companion2.m123481a(ArraysKt.m150994p0(DivFontWeight.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TYPE_HELPER_FONT_WEIGHT$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivFontWeight);
            }
        });
        f143308B0 = companion2.m123481a(ArraysKt.m150994p0(DivLineStyle.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TYPE_HELPER_STRIKE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivLineStyle);
            }
        });
        f143310C0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentHorizontal.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TYPE_HELPER_TEXT_ALIGNMENT_HORIZONTAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentHorizontal);
            }
        });
        f143312D0 = companion2.m123481a(ArraysKt.m150994p0(DivAlignmentVertical.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TYPE_HELPER_TEXT_ALIGNMENT_VERTICAL$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivAlignmentVertical);
            }
        });
        f143314E0 = companion2.m123481a(ArraysKt.m150994p0(DivLineStyle.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TYPE_HELPER_UNDERLINE$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivLineStyle);
            }
        });
        f143316F0 = companion2.m123481a(ArraysKt.m150994p0(DivVisibility.values()), new Function1<Object, Boolean>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TYPE_HELPER_VISIBILITY$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(it instanceof DivVisibility);
            }
        });
        f143318G0 = new ValueValidator() { // from class: com.yandex.div2.mg
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129115t(((Double) obj).doubleValue());
            }
        };
        f143320H0 = new ValueValidator() { // from class: com.yandex.div2.dh
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129116v(((Double) obj).doubleValue());
            }
        };
        f143322I0 = new ValueValidator() { // from class: com.yandex.div2.ng
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129117w(((Long) obj).longValue());
            }
        };
        f143324J0 = new ValueValidator() { // from class: com.yandex.div2.og
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129118x(((Long) obj).longValue());
            }
        };
        f143326K0 = new ValueValidator() { // from class: com.yandex.div2.pg
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129119y(((Long) obj).longValue());
            }
        };
        f143328L0 = new ValueValidator() { // from class: com.yandex.div2.qg
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129120z(((Long) obj).longValue());
            }
        };
        f143330M0 = new ValueValidator() { // from class: com.yandex.div2.rg
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129052A(((Long) obj).longValue());
            }
        };
        f143332N0 = new ValueValidator() { // from class: com.yandex.div2.sg
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129053B(((Long) obj).longValue());
            }
        };
        f143334O0 = new ValueValidator() { // from class: com.yandex.div2.tg
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129054C(((Long) obj).longValue());
            }
        };
        f143336P0 = new ValueValidator() { // from class: com.yandex.div2.ug
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129055D(((Long) obj).longValue());
            }
        };
        f143338Q0 = new ValueValidator() { // from class: com.yandex.div2.vg
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129056E(((Long) obj).longValue());
            }
        };
        f143340R0 = new ValueValidator() { // from class: com.yandex.div2.wg
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129057F(((Long) obj).longValue());
            }
        };
        f143342S0 = new ValueValidator() { // from class: com.yandex.div2.xg
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129058G(((Long) obj).longValue());
            }
        };
        f143344T0 = new ValueValidator() { // from class: com.yandex.div2.yg
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129059H(((Long) obj).longValue());
            }
        };
        f143346U0 = new ValueValidator() { // from class: com.yandex.div2.zg
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129060I(((Long) obj).longValue());
            }
        };
        f143348V0 = new ValueValidator() { // from class: com.yandex.div2.ah
            @Override // com.yandex.div.internal.parser.ValueValidator
            /* JADX INFO: renamed from: a */
            public final boolean mo123489a(Object obj) {
                return DivTextTemplate.m129061J(((Long) obj).longValue());
            }
        };
        f143350W0 = new ListValidator() { // from class: com.yandex.div2.bh
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivTextTemplate.m129063L(list);
            }
        };
        f143352X0 = new ListValidator() { // from class: com.yandex.div2.ch
            @Override // com.yandex.div.internal.parser.ListValidator
            public final boolean isValid(List list) {
                return DivTextTemplate.m129062K(list);
            }
        };
        f143354Y0 = new Function3<String, JSONObject, ParsingEnvironment, DivAccessibility>() { // from class: com.yandex.div2.DivTextTemplate$Companion$ACCESSIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAccessibility invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAccessibility) JsonParser.m123345C(json, key, DivAccessibility.INSTANCE.m124609b(), env.getLogger(), env);
            }
        };
        f143356Z0 = new Function3<String, JSONObject, ParsingEnvironment, DivAction>() { // from class: com.yandex.div2.DivTextTemplate$Companion$ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAction) JsonParser.m123345C(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f143358a1 = new Function3<String, JSONObject, ParsingEnvironment, DivAnimation>() { // from class: com.yandex.div2.DivTextTemplate$Companion$ACTION_ANIMATION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAnimation invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivAnimation divAnimation = (DivAnimation) JsonParser.m123345C(json, key, DivAnimation.INSTANCE.m124812b(), env.getLogger(), env);
                return divAnimation == null ? DivTextTemplate.f143374i0 : divAnimation;
            }
        };
        f143360b1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f143362c1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivTextTemplate.f143404x0);
            }
        };
        f143364d1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivTextTemplate.f143406y0);
            }
        };
        f143366e1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$ALPHA_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123465c(), DivTextTemplate.f143320H0, env.getLogger(), env, DivTextTemplate.f143376j0, TypeHelpersKt.f135654d);
                return expressionM123354L == null ? DivTextTemplate.f143376j0 : expressionM123354L;
            }
        };
        f143368f1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$AUTO_ELLIPSIZE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, TypeHelpersKt.f135651a);
            }
        };
        f143370g1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivBackground>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$BACKGROUND_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivBackground.INSTANCE.m124916b(), env.getLogger(), env);
            }
        };
        f143373h1 = new Function3<String, JSONObject, ParsingEnvironment, DivBorder>() { // from class: com.yandex.div2.DivTextTemplate$Companion$BORDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivBorder invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivBorder) JsonParser.m123345C(json, key, DivBorder.INSTANCE.m124987b(), env.getLogger(), env);
            }
        };
        f143375i1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$COLUMN_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.f143324J0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f143377j1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivDisappearAction>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$DISAPPEAR_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivDisappearAction.INSTANCE.m125563b(), env.getLogger(), env);
            }
        };
        f143379k1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$DOUBLETAP_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f143381l1 = new Function3<String, JSONObject, ParsingEnvironment, DivText.Ellipsis>() { // from class: com.yandex.div2.DivTextTemplate$Companion$ELLIPSIS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivText.Ellipsis invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivText.Ellipsis) JsonParser.m123345C(json, key, DivText.Ellipsis.INSTANCE.m128930b(), env.getLogger(), env);
            }
        };
        f143383m1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivExtension>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$EXTENSIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivExtension.INSTANCE.m125703b(), env.getLogger(), env);
            }
        };
        f143385n1 = new Function3<String, JSONObject, ParsingEnvironment, DivFocus>() { // from class: com.yandex.div2.DivTextTemplate$Companion$FOCUS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivFocus invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivFocus) JsonParser.m123345C(json, key, DivFocus.INSTANCE.m125877b(), env.getLogger(), env);
            }
        };
        f143387o1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$FOCUSED_TEXT_COLOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123355M(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, TypeHelpersKt.f135656f);
            }
        };
        f143389p1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$FONT_FAMILY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f143391q1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$FONT_FEATURE_SETTINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f143393r1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$FONT_SIZE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123354L = JsonParser.m123354L(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.f143328L0, env.getLogger(), env, DivTextTemplate.f143378k0, TypeHelpersKt.f135652b);
                return expressionM123354L == null ? DivTextTemplate.f143378k0 : expressionM123354L;
            }
        };
        f143395s1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivSizeUnit>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$FONT_SIZE_UNIT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivSizeUnit.INSTANCE.m128119a(), env.getLogger(), env, DivTextTemplate.f143380l0, DivTextTemplate.f143408z0);
                return expressionM123356N == null ? DivTextTemplate.f143380l0 : expressionM123356N;
            }
        };
        f143397t1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivFontWeight>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$FONT_WEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivFontWeight.INSTANCE.m125904a(), env.getLogger(), env, DivTextTemplate.f143382m0, DivTextTemplate.f143306A0);
                return expressionM123356N == null ? DivTextTemplate.f143382m0 : expressionM123356N;
            }
        };
        f143399u1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$FONT_WEIGHT_VALUE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.f143332N0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f143401v1 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivTextTemplate$Companion$HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivTextTemplate.f143384n0 : divSize;
            }
        };
        f143403w1 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivTextTemplate$Companion$ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (String) JsonParser.m123347E(json, key, env.getLogger(), env);
            }
        };
        f143405x1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivText.Image>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$IMAGES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivText.Image.INSTANCE.m128954b(), env.getLogger(), env);
            }
        };
        f143407y1 = new Function3<String, JSONObject, ParsingEnvironment, DivLayoutProvider>() { // from class: com.yandex.div2.DivTextTemplate$Companion$LAYOUT_PROVIDER_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivLayoutProvider invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivLayoutProvider) JsonParser.m123345C(json, key, DivLayoutProvider.INSTANCE.m127068b(), env.getLogger(), env);
            }
        };
        f143409z1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Double>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$LETTER_SPACING_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123465c(), env.getLogger(), env, DivTextTemplate.f143386o0, TypeHelpersKt.f135654d);
                return expressionM123356N == null ? DivTextTemplate.f143386o0 : expressionM123356N;
            }
        };
        f143307A1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$LINE_HEIGHT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.f143336P0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f143309B1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$LONGTAP_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f143311C1 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivTextTemplate$Companion$MARGINS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f143313D1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$MAX_LINES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.f143340R0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f143315E1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$MIN_HIDDEN_LINES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.f143344T0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f143317F1 = new Function3<String, JSONObject, ParsingEnvironment, DivEdgeInsets>() { // from class: com.yandex.div2.DivTextTemplate$Companion$PADDINGS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivEdgeInsets invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivEdgeInsets) JsonParser.m123345C(json, key, DivEdgeInsets.INSTANCE.m125648b(), env.getLogger(), env);
            }
        };
        f143319G1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivText.Range>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$RANGES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivText.Range.INSTANCE.m128983b(), env.getLogger(), env);
            }
        };
        f143321H1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$REUSE_ID_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123352J(json, key, env.getLogger(), env, TypeHelpersKt.f135653c);
            }
        };
        f143323I1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Long>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$ROW_SPAN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123353K(json, key, ParsingConvertersKt.m123466d(), DivTextTemplate.f143348V0, env.getLogger(), env, TypeHelpersKt.f135652b);
            }
        };
        f143325J1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Boolean>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$SELECTABLE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123463a(), env.getLogger(), env, DivTextTemplate.f143388p0, TypeHelpersKt.f135651a);
                return expressionM123356N == null ? DivTextTemplate.f143388p0 : expressionM123356N;
            }
        };
        f143327K1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivAction>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$SELECTED_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivAction.INSTANCE.m124647b(), env.getLogger(), env);
            }
        };
        f143329L1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivLineStyle>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$STRIKE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivLineStyle.INSTANCE.m127079a(), env.getLogger(), env, DivTextTemplate.f143390q0, DivTextTemplate.f143308B0);
                return expressionM123356N == null ? DivTextTemplate.f143390q0 : expressionM123356N;
            }
        };
        f143331M1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<String>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TEXT_READER$1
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
        f143333N1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentHorizontal>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TEXT_ALIGNMENT_HORIZONTAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivAlignmentHorizontal.INSTANCE.m124788a(), env.getLogger(), env, DivTextTemplate.f143392r0, DivTextTemplate.f143310C0);
                return expressionM123356N == null ? DivTextTemplate.f143392r0 : expressionM123356N;
            }
        };
        f143335O1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivAlignmentVertical>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TEXT_ALIGNMENT_VERTICAL_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivAlignmentVertical.INSTANCE.m124794a(), env.getLogger(), env, DivTextTemplate.f143394s0, DivTextTemplate.f143312D0);
                return expressionM123356N == null ? DivTextTemplate.f143394s0 : expressionM123356N;
            }
        };
        f143337P1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<Integer>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TEXT_COLOR_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, ParsingConvertersKt.m123467e(), env.getLogger(), env, DivTextTemplate.f143396t0, TypeHelpersKt.f135656f);
                return expressionM123356N == null ? DivTextTemplate.f143396t0 : expressionM123356N;
            }
        };
        f143339Q1 = new Function3<String, JSONObject, ParsingEnvironment, DivTextGradient>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TEXT_GRADIENT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTextGradient invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTextGradient) JsonParser.m123345C(json, key, DivTextGradient.INSTANCE.m129005b(), env.getLogger(), env);
            }
        };
        f143341R1 = new Function3<String, JSONObject, ParsingEnvironment, DivShadow>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TEXT_SHADOW_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivShadow invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivShadow) JsonParser.m123345C(json, key, DivShadow.INSTANCE.m128050b(), env.getLogger(), env);
            }
        };
        f143343S1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTooltip>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TOOLTIPS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTooltip.INSTANCE.m129346b(), env.getLogger(), env);
            }
        };
        f143345T1 = new Function3<String, JSONObject, ParsingEnvironment, DivTransform>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TRANSFORM_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTransform invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivTransform) JsonParser.m123345C(json, key, DivTransform.INSTANCE.m129380b(), env.getLogger(), env);
            }
        };
        f143347U1 = new Function3<String, JSONObject, ParsingEnvironment, DivChangeTransition>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TRANSITION_CHANGE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivChangeTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivChangeTransition) JsonParser.m123345C(json, key, DivChangeTransition.INSTANCE.m125061b(), env.getLogger(), env);
            }
        };
        f143349V1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TRANSITION_IN_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f143351W1 = new Function3<String, JSONObject, ParsingEnvironment, DivAppearanceTransition>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TRANSITION_OUT_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivAppearanceTransition invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivAppearanceTransition) JsonParser.m123345C(json, key, DivAppearanceTransition.INSTANCE.m124879b(), env.getLogger(), env);
            }
        };
        f143353X1 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTransitionTrigger>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TRANSITION_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123359Q(json, key, DivTransitionTrigger.INSTANCE.m129400a(), DivTextTemplate.f143350W0, env.getLogger(), env);
            }
        };
        f143355Y1 = new Function3<String, JSONObject, ParsingEnvironment, String>() { // from class: com.yandex.div2.DivTextTemplate$Companion$TYPE_READER$1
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
        f143357Z1 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivLineStyle>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$UNDERLINE_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivLineStyle.INSTANCE.m127079a(), env.getLogger(), env, DivTextTemplate.f143398u0, DivTextTemplate.f143314E0);
                return expressionM123356N == null ? DivTextTemplate.f143398u0 : expressionM123356N;
            }
        };
        f143359a2 = new Function3<String, JSONObject, ParsingEnvironment, List<DivTrigger>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$VARIABLE_TRIGGERS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivTrigger.INSTANCE.m129410b(), env.getLogger(), env);
            }
        };
        f143361b2 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVariable>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$VARIABLES_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVariable.INSTANCE.m129469b(), env.getLogger(), env);
            }
        };
        f143363c2 = new Function3<String, JSONObject, ParsingEnvironment, Expression<DivVisibility>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$VISIBILITY_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Expression invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                Expression expressionM123356N = JsonParser.m123356N(json, key, DivVisibility.INSTANCE.m129679a(), env.getLogger(), env, DivTextTemplate.f143400v0, DivTextTemplate.f143316F0);
                return expressionM123356N == null ? DivTextTemplate.f143400v0 : expressionM123356N;
            }
        };
        f143365d2 = new Function3<String, JSONObject, ParsingEnvironment, DivVisibilityAction>() { // from class: com.yandex.div2.DivTextTemplate$Companion$VISIBILITY_ACTION_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivVisibilityAction invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return (DivVisibilityAction) JsonParser.m123345C(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f143367e2 = new Function3<String, JSONObject, ParsingEnvironment, List<DivVisibilityAction>>() { // from class: com.yandex.div2.DivTextTemplate$Companion$VISIBILITY_ACTIONS_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                return JsonParser.m123362T(json, key, DivVisibilityAction.INSTANCE.m129697b(), env.getLogger(), env);
            }
        };
        f143369f2 = new Function3<String, JSONObject, ParsingEnvironment, DivSize>() { // from class: com.yandex.div2.DivTextTemplate$Companion$WIDTH_READER$1
            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivSize invoke(String key, JSONObject json, ParsingEnvironment env) {
                Intrinsics.m151744j(key, "key");
                Intrinsics.m151744j(json, "json");
                Intrinsics.m151744j(env, "env");
                DivSize divSize = (DivSize) JsonParser.m123345C(json, key, DivSize.INSTANCE.m128100b(), env.getLogger(), env);
                return divSize == null ? DivTextTemplate.f143402w0 : divSize;
            }
        };
        f143371g2 = new Function2<ParsingEnvironment, JSONObject, DivTextTemplate>() { // from class: com.yandex.div2.DivTextTemplate$Companion$CREATOR$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DivTextTemplate invoke(ParsingEnvironment env, JSONObject it) {
                Intrinsics.m151744j(env, "env");
                Intrinsics.m151744j(it, "it");
                return new DivTextTemplate(env, null, false, it, 6, null);
            }
        };
    }

    public DivTextTemplate(ParsingEnvironment env, DivTextTemplate divTextTemplate, boolean z2, JSONObject json) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(json, "json");
        ParsingErrorLogger logger = env.getLogger();
        Field fieldM123435s = JsonTemplateParser.m123435s(json, "accessibility", z2, divTextTemplate != null ? divTextTemplate.accessibility : null, DivAccessibilityTemplate.INSTANCE.m124632a(), logger, env);
        Intrinsics.m151743i(fieldM123435s, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.accessibility = fieldM123435s;
        Field field = divTextTemplate != null ? divTextTemplate.action : null;
        DivActionTemplate.Companion companion = DivActionTemplate.INSTANCE;
        Field fieldM123435s2 = JsonTemplateParser.m123435s(json, "action", z2, field, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123435s2, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.action = fieldM123435s2;
        Field fieldM123435s3 = JsonTemplateParser.m123435s(json, "action_animation", z2, divTextTemplate != null ? divTextTemplate.actionAnimation : null, DivAnimationTemplate.INSTANCE.m124848a(), logger, env);
        Intrinsics.m151743i(fieldM123435s3, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.actionAnimation = fieldM123435s3;
        Field fieldM123414A = JsonTemplateParser.m123414A(json, "actions", z2, divTextTemplate != null ? divTextTemplate.actions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.actions = fieldM123414A;
        Field field2 = divTextTemplate != null ? divTextTemplate.alignmentHorizontal : null;
        DivAlignmentHorizontal.Companion companion2 = DivAlignmentHorizontal.INSTANCE;
        Field fieldM123439w = JsonTemplateParser.m123439w(json, "alignment_horizontal", z2, field2, companion2.m124788a(), logger, env, f143404x0);
        Intrinsics.m151743i(fieldM123439w, "readOptionalFieldWithExp…PER_ALIGNMENT_HORIZONTAL)");
        this.alignmentHorizontal = fieldM123439w;
        Field field3 = divTextTemplate != null ? divTextTemplate.alignmentVertical : null;
        DivAlignmentVertical.Companion companion3 = DivAlignmentVertical.INSTANCE;
        Field fieldM123439w2 = JsonTemplateParser.m123439w(json, "alignment_vertical", z2, field3, companion3.m124794a(), logger, env, f143406y0);
        Intrinsics.m151743i(fieldM123439w2, "readOptionalFieldWithExp…ELPER_ALIGNMENT_VERTICAL)");
        this.alignmentVertical = fieldM123439w2;
        Field field4 = divTextTemplate != null ? divTextTemplate.alpha : null;
        Function1 function1M123465c = ParsingConvertersKt.m123465c();
        ValueValidator valueValidator = f143318G0;
        TypeHelper typeHelper = TypeHelpersKt.f135654d;
        Field fieldM123438v = JsonTemplateParser.m123438v(json, "alpha", z2, field4, function1M123465c, valueValidator, logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123438v, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.alpha = fieldM123438v;
        Field field5 = divTextTemplate != null ? divTextTemplate.autoEllipsize : null;
        Function1 function1M123463a = ParsingConvertersKt.m123463a();
        TypeHelper typeHelper2 = TypeHelpersKt.f135651a;
        Field fieldM123439w3 = JsonTemplateParser.m123439w(json, "auto_ellipsize", z2, field5, function1M123463a, logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123439w3, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.autoEllipsize = fieldM123439w3;
        Field fieldM123414A2 = JsonTemplateParser.m123414A(json, C23480G2.f163257g, z2, divTextTemplate != null ? divTextTemplate.background : null, DivBackgroundTemplate.INSTANCE.m124928a(), logger, env);
        Intrinsics.m151743i(fieldM123414A2, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.background = fieldM123414A2;
        Field fieldM123435s4 = JsonTemplateParser.m123435s(json, "border", z2, divTextTemplate != null ? divTextTemplate.border : null, DivBorderTemplate.INSTANCE.m124997a(), logger, env);
        Intrinsics.m151743i(fieldM123435s4, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.border = fieldM123435s4;
        Field field6 = divTextTemplate != null ? divTextTemplate.columnSpan : null;
        Function1 function1M123466d = ParsingConvertersKt.m123466d();
        ValueValidator valueValidator2 = f143322I0;
        TypeHelper typeHelper3 = TypeHelpersKt.f135652b;
        Field fieldM123438v2 = JsonTemplateParser.m123438v(json, "column_span", z2, field6, function1M123466d, valueValidator2, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123438v2, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.columnSpan = fieldM123438v2;
        Field fieldM123414A3 = JsonTemplateParser.m123414A(json, "disappear_actions", z2, divTextTemplate != null ? divTextTemplate.disappearActions : null, DivDisappearActionTemplate.INSTANCE.m125586a(), logger, env);
        Intrinsics.m151743i(fieldM123414A3, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.disappearActions = fieldM123414A3;
        Field fieldM123414A4 = JsonTemplateParser.m123414A(json, "doubletap_actions", z2, divTextTemplate != null ? divTextTemplate.doubletapActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A4, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.doubletapActions = fieldM123414A4;
        Field fieldM123435s5 = JsonTemplateParser.m123435s(json, "ellipsis", z2, divTextTemplate != null ? divTextTemplate.ellipsis : null, EllipsisTemplate.INSTANCE.m129194a(), logger, env);
        Intrinsics.m151743i(fieldM123435s5, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.ellipsis = fieldM123435s5;
        Field fieldM123414A5 = JsonTemplateParser.m123414A(json, "extensions", z2, divTextTemplate != null ? divTextTemplate.extensions : null, DivExtensionTemplate.INSTANCE.m125707a(), logger, env);
        Intrinsics.m151743i(fieldM123414A5, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.extensions = fieldM123414A5;
        Field fieldM123435s6 = JsonTemplateParser.m123435s(json, "focus", z2, divTextTemplate != null ? divTextTemplate.focus : null, DivFocusTemplate.INSTANCE.m125885a(), logger, env);
        Intrinsics.m151743i(fieldM123435s6, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.focus = fieldM123435s6;
        Field field7 = divTextTemplate != null ? divTextTemplate.focusedTextColor : null;
        Function1 function1M123467e = ParsingConvertersKt.m123467e();
        TypeHelper typeHelper4 = TypeHelpersKt.f135656f;
        Field fieldM123439w4 = JsonTemplateParser.m123439w(json, "focused_text_color", z2, field7, function1M123467e, logger, env, typeHelper4);
        Intrinsics.m151743i(fieldM123439w4, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
        this.focusedTextColor = fieldM123439w4;
        Field field8 = divTextTemplate != null ? divTextTemplate.fontFamily : null;
        TypeHelper typeHelper5 = TypeHelpersKt.f135653c;
        Field fieldM123437u = JsonTemplateParser.m123437u(json, "font_family", z2, field8, logger, env, typeHelper5);
        Intrinsics.m151743i(fieldM123437u, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.fontFamily = fieldM123437u;
        Field fieldM123437u2 = JsonTemplateParser.m123437u(json, "font_feature_settings", z2, divTextTemplate != null ? divTextTemplate.fontFeatureSettings : null, logger, env, typeHelper5);
        Intrinsics.m151743i(fieldM123437u2, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.fontFeatureSettings = fieldM123437u2;
        Field fieldM123438v3 = JsonTemplateParser.m123438v(json, "font_size", z2, divTextTemplate != null ? divTextTemplate.fontSize : null, ParsingConvertersKt.m123466d(), f143326K0, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123438v3, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.fontSize = fieldM123438v3;
        Field fieldM123439w5 = JsonTemplateParser.m123439w(json, "font_size_unit", z2, divTextTemplate != null ? divTextTemplate.fontSizeUnit : null, DivSizeUnit.INSTANCE.m128119a(), logger, env, f143408z0);
        Intrinsics.m151743i(fieldM123439w5, "readOptionalFieldWithExp…PE_HELPER_FONT_SIZE_UNIT)");
        this.fontSizeUnit = fieldM123439w5;
        Field fieldM123439w6 = JsonTemplateParser.m123439w(json, "font_weight", z2, divTextTemplate != null ? divTextTemplate.fontWeight : null, DivFontWeight.INSTANCE.m125904a(), logger, env, f143306A0);
        Intrinsics.m151743i(fieldM123439w6, "readOptionalFieldWithExp… TYPE_HELPER_FONT_WEIGHT)");
        this.fontWeight = fieldM123439w6;
        Field fieldM123438v4 = JsonTemplateParser.m123438v(json, "font_weight_value", z2, divTextTemplate != null ? divTextTemplate.fontWeightValue : null, ParsingConvertersKt.m123466d(), f143330M0, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123438v4, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.fontWeightValue = fieldM123438v4;
        Field field9 = divTextTemplate != null ? divTextTemplate.height : null;
        DivSizeTemplate.Companion companion4 = DivSizeTemplate.INSTANCE;
        Field fieldM123435s7 = JsonTemplateParser.m123435s(json, "height", z2, field9, companion4.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s7, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.height = fieldM123435s7;
        Field fieldM123431o = JsonTemplateParser.m123431o(json, "id", z2, divTextTemplate != null ? divTextTemplate.id : null, logger, env);
        Intrinsics.m151743i(fieldM123431o, "readOptionalField(json, … parent?.id, logger, env)");
        this.id = fieldM123431o;
        Field fieldM123414A6 = JsonTemplateParser.m123414A(json, "images", z2, divTextTemplate != null ? divTextTemplate.images : null, ImageTemplate.INSTANCE.m129220a(), logger, env);
        Intrinsics.m151743i(fieldM123414A6, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.images = fieldM123414A6;
        Field fieldM123435s8 = JsonTemplateParser.m123435s(json, "layout_provider", z2, divTextTemplate != null ? divTextTemplate.layoutProvider : null, DivLayoutProviderTemplate.INSTANCE.m127072a(), logger, env);
        Intrinsics.m151743i(fieldM123435s8, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.layoutProvider = fieldM123435s8;
        Field fieldM123439w7 = JsonTemplateParser.m123439w(json, "letter_spacing", z2, divTextTemplate != null ? divTextTemplate.letterSpacing : null, ParsingConvertersKt.m123465c(), logger, env, typeHelper);
        Intrinsics.m151743i(fieldM123439w7, "readOptionalFieldWithExp… env, TYPE_HELPER_DOUBLE)");
        this.letterSpacing = fieldM123439w7;
        Field fieldM123438v5 = JsonTemplateParser.m123438v(json, "line_height", z2, divTextTemplate != null ? divTextTemplate.lineHeight : null, ParsingConvertersKt.m123466d(), f143334O0, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123438v5, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.lineHeight = fieldM123438v5;
        Field fieldM123414A7 = JsonTemplateParser.m123414A(json, "longtap_actions", z2, divTextTemplate != null ? divTextTemplate.longtapActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A7, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.longtapActions = fieldM123414A7;
        Field field10 = divTextTemplate != null ? divTextTemplate.margins : null;
        DivEdgeInsetsTemplate.Companion companion5 = DivEdgeInsetsTemplate.INSTANCE;
        Field fieldM123435s9 = JsonTemplateParser.m123435s(json, "margins", z2, field10, companion5.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s9, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.margins = fieldM123435s9;
        Field fieldM123438v6 = JsonTemplateParser.m123438v(json, "max_lines", z2, divTextTemplate != null ? divTextTemplate.maxLines : null, ParsingConvertersKt.m123466d(), f143338Q0, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123438v6, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.maxLines = fieldM123438v6;
        Field fieldM123438v7 = JsonTemplateParser.m123438v(json, "min_hidden_lines", z2, divTextTemplate != null ? divTextTemplate.minHiddenLines : null, ParsingConvertersKt.m123466d(), f143342S0, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123438v7, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.minHiddenLines = fieldM123438v7;
        Field fieldM123435s10 = JsonTemplateParser.m123435s(json, "paddings", z2, divTextTemplate != null ? divTextTemplate.paddings : null, companion5.m125690a(), logger, env);
        Intrinsics.m151743i(fieldM123435s10, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.paddings = fieldM123435s10;
        Field fieldM123414A8 = JsonTemplateParser.m123414A(json, "ranges", z2, divTextTemplate != null ? divTextTemplate.ranges : null, RangeTemplate.INSTANCE.m129269a(), logger, env);
        Intrinsics.m151743i(fieldM123414A8, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.ranges = fieldM123414A8;
        Field fieldM123437u3 = JsonTemplateParser.m123437u(json, "reuse_id", z2, divTextTemplate != null ? divTextTemplate.reuseId : null, logger, env, typeHelper5);
        Intrinsics.m151743i(fieldM123437u3, "readOptionalFieldWithExp… env, TYPE_HELPER_STRING)");
        this.reuseId = fieldM123437u3;
        Field fieldM123438v8 = JsonTemplateParser.m123438v(json, "row_span", z2, divTextTemplate != null ? divTextTemplate.rowSpan : null, ParsingConvertersKt.m123466d(), f143346U0, logger, env, typeHelper3);
        Intrinsics.m151743i(fieldM123438v8, "readOptionalFieldWithExp…er, env, TYPE_HELPER_INT)");
        this.rowSpan = fieldM123438v8;
        Field fieldM123439w8 = JsonTemplateParser.m123439w(json, "selectable", z2, divTextTemplate != null ? divTextTemplate.selectable : null, ParsingConvertersKt.m123463a(), logger, env, typeHelper2);
        Intrinsics.m151743i(fieldM123439w8, "readOptionalFieldWithExp…env, TYPE_HELPER_BOOLEAN)");
        this.selectable = fieldM123439w8;
        Field fieldM123414A9 = JsonTemplateParser.m123414A(json, "selected_actions", z2, divTextTemplate != null ? divTextTemplate.selectedActions : null, companion.m124736a(), logger, env);
        Intrinsics.m151743i(fieldM123414A9, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.selectedActions = fieldM123414A9;
        Field field11 = divTextTemplate != null ? divTextTemplate.strike : null;
        DivLineStyle.Companion companion6 = DivLineStyle.INSTANCE;
        Field fieldM123439w9 = JsonTemplateParser.m123439w(json, "strike", z2, field11, companion6.m127079a(), logger, env, f143308B0);
        Intrinsics.m151743i(fieldM123439w9, "readOptionalFieldWithExp… env, TYPE_HELPER_STRIKE)");
        this.strike = fieldM123439w9;
        Field fieldM123426j = JsonTemplateParser.m123426j(json, "text", z2, divTextTemplate != null ? divTextTemplate.text : null, logger, env, typeHelper5);
        Intrinsics.m151743i(fieldM123426j, "readFieldWithExpression(… env, TYPE_HELPER_STRING)");
        this.text = fieldM123426j;
        Field fieldM123439w10 = JsonTemplateParser.m123439w(json, "text_alignment_horizontal", z2, divTextTemplate != null ? divTextTemplate.textAlignmentHorizontal : null, companion2.m124788a(), logger, env, f143310C0);
        Intrinsics.m151743i(fieldM123439w10, "readOptionalFieldWithExp…EXT_ALIGNMENT_HORIZONTAL)");
        this.textAlignmentHorizontal = fieldM123439w10;
        Field fieldM123439w11 = JsonTemplateParser.m123439w(json, "text_alignment_vertical", z2, divTextTemplate != null ? divTextTemplate.textAlignmentVertical : null, companion3.m124794a(), logger, env, f143312D0);
        Intrinsics.m151743i(fieldM123439w11, "readOptionalFieldWithExp…_TEXT_ALIGNMENT_VERTICAL)");
        this.textAlignmentVertical = fieldM123439w11;
        Field fieldM123439w12 = JsonTemplateParser.m123439w(json, "text_color", z2, divTextTemplate != null ? divTextTemplate.textColor : null, ParsingConvertersKt.m123467e(), logger, env, typeHelper4);
        Intrinsics.m151743i(fieldM123439w12, "readOptionalFieldWithExp…, env, TYPE_HELPER_COLOR)");
        this.textColor = fieldM123439w12;
        Field fieldM123435s11 = JsonTemplateParser.m123435s(json, "text_gradient", z2, divTextTemplate != null ? divTextTemplate.textGradient : null, DivTextGradientTemplate.INSTANCE.m129014a(), logger, env);
        Intrinsics.m151743i(fieldM123435s11, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.textGradient = fieldM123435s11;
        Field fieldM123435s12 = JsonTemplateParser.m123435s(json, "text_shadow", z2, divTextTemplate != null ? divTextTemplate.textShadow : null, DivShadowTemplate.INSTANCE.m128067a(), logger, env);
        Intrinsics.m151743i(fieldM123435s12, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.textShadow = fieldM123435s12;
        Field fieldM123414A10 = JsonTemplateParser.m123414A(json, "tooltips", z2, divTextTemplate != null ? divTextTemplate.tooltips : null, DivTooltipTemplate.INSTANCE.m129365a(), logger, env);
        Intrinsics.m151743i(fieldM123414A10, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.tooltips = fieldM123414A10;
        Field fieldM123435s13 = JsonTemplateParser.m123435s(json, "transform", z2, divTextTemplate != null ? divTextTemplate.transform : null, DivTransformTemplate.INSTANCE.m129386a(), logger, env);
        Intrinsics.m151743i(fieldM123435s13, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transform = fieldM123435s13;
        Field fieldM123435s14 = JsonTemplateParser.m123435s(json, "transition_change", z2, divTextTemplate != null ? divTextTemplate.transitionChange : null, DivChangeTransitionTemplate.INSTANCE.m125070a(), logger, env);
        Intrinsics.m151743i(fieldM123435s14, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionChange = fieldM123435s14;
        Field field12 = divTextTemplate != null ? divTextTemplate.transitionIn : null;
        DivAppearanceTransitionTemplate.Companion companion7 = DivAppearanceTransitionTemplate.INSTANCE;
        Field fieldM123435s15 = JsonTemplateParser.m123435s(json, "transition_in", z2, field12, companion7.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s15, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionIn = fieldM123435s15;
        Field fieldM123435s16 = JsonTemplateParser.m123435s(json, "transition_out", z2, divTextTemplate != null ? divTextTemplate.transitionOut : null, companion7.m124890a(), logger, env);
        Intrinsics.m151743i(fieldM123435s16, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.transitionOut = fieldM123435s16;
        Field fieldM123441y = JsonTemplateParser.m123441y(json, "transition_triggers", z2, divTextTemplate != null ? divTextTemplate.transitionTriggers : null, DivTransitionTrigger.INSTANCE.m129400a(), f143352X0, logger, env);
        Intrinsics.m151743i(fieldM123441y, "readOptionalListField(js…E_VALIDATOR, logger, env)");
        this.transitionTriggers = fieldM123441y;
        Field fieldM123439w13 = JsonTemplateParser.m123439w(json, TtmlNode.UNDERLINE, z2, divTextTemplate != null ? divTextTemplate.underline : null, companion6.m127079a(), logger, env, f143314E0);
        Intrinsics.m151743i(fieldM123439w13, "readOptionalFieldWithExp…v, TYPE_HELPER_UNDERLINE)");
        this.underline = fieldM123439w13;
        Field fieldM123414A11 = JsonTemplateParser.m123414A(json, "variable_triggers", z2, divTextTemplate != null ? divTextTemplate.variableTriggers : null, DivTriggerTemplate.INSTANCE.m129429a(), logger, env);
        Intrinsics.m151743i(fieldM123414A11, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variableTriggers = fieldM123414A11;
        Field fieldM123414A12 = JsonTemplateParser.m123414A(json, "variables", z2, divTextTemplate != null ? divTextTemplate.variables : null, DivVariableTemplate.INSTANCE.m129484a(), logger, env);
        Intrinsics.m151743i(fieldM123414A12, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.variables = fieldM123414A12;
        Field fieldM123439w14 = JsonTemplateParser.m123439w(json, "visibility", z2, divTextTemplate != null ? divTextTemplate.visibility : null, DivVisibility.INSTANCE.m129679a(), logger, env, f143316F0);
        Intrinsics.m151743i(fieldM123439w14, "readOptionalFieldWithExp…, TYPE_HELPER_VISIBILITY)");
        this.visibility = fieldM123439w14;
        Field field13 = divTextTemplate != null ? divTextTemplate.visibilityAction : null;
        DivVisibilityActionTemplate.Companion companion8 = DivVisibilityActionTemplate.INSTANCE;
        Field fieldM123435s17 = JsonTemplateParser.m123435s(json, "visibility_action", z2, field13, companion8.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123435s17, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.visibilityAction = fieldM123435s17;
        Field fieldM123414A13 = JsonTemplateParser.m123414A(json, "visibility_actions", z2, divTextTemplate != null ? divTextTemplate.visibilityActions : null, companion8.m129720a(), logger, env);
        Intrinsics.m151743i(fieldM123414A13, "readOptionalListField(js…ate.CREATOR, logger, env)");
        this.visibilityActions = fieldM123414A13;
        Field fieldM123435s18 = JsonTemplateParser.m123435s(json, "width", z2, divTextTemplate != null ? divTextTemplate.width : null, companion4.m128110a(), logger, env);
        Intrinsics.m151743i(fieldM123435s18, "readOptionalField(json, …ate.CREATOR, logger, env)");
        this.width = fieldM123435s18;
    }

    public /* synthetic */ DivTextTemplate(ParsingEnvironment parsingEnvironment, DivTextTemplate divTextTemplate, boolean z2, JSONObject jSONObject, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(parsingEnvironment, (i3 & 2) != 0 ? null : divTextTemplate, (i3 & 4) != 0 ? false : z2, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final boolean m129052A(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final boolean m129053B(long j3) {
        return j3 > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final boolean m129054C(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static final boolean m129055D(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final boolean m129056E(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final boolean m129057F(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final boolean m129058G(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final boolean m129059H(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final boolean m129060I(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final boolean m129061J(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final boolean m129062K(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final boolean m129063L(List it) {
        Intrinsics.m151744j(it, "it");
        return it.size() >= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final boolean m129115t(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final boolean m129116v(double d3) {
        return d3 >= 0.0d && d3 <= 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final boolean m129117w(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final boolean m129118x(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final boolean m129119y(long j3) {
        return j3 >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final boolean m129120z(long j3) {
        return j3 >= 0;
    }

    @Override // com.yandex.div.json.JsonTemplate
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public DivText mo124140a(ParsingEnvironment env, JSONObject rawData) {
        Intrinsics.m151744j(env, "env");
        Intrinsics.m151744j(rawData, "rawData");
        DivAccessibility divAccessibility = (DivAccessibility) FieldKt.m123518h(this.accessibility, env, "accessibility", rawData, f143354Y0);
        DivAction divAction = (DivAction) FieldKt.m123518h(this.action, env, "action", rawData, f143356Z0);
        DivAnimation divAnimation = (DivAnimation) FieldKt.m123518h(this.actionAnimation, env, "action_animation", rawData, f143358a1);
        if (divAnimation == null) {
            divAnimation = f143374i0;
        }
        DivAnimation divAnimation2 = divAnimation;
        List listM123520j = FieldKt.m123520j(this.actions, env, "actions", rawData, null, f143360b1, 8, null);
        Expression expression = (Expression) FieldKt.m123515e(this.alignmentHorizontal, env, "alignment_horizontal", rawData, f143362c1);
        Expression expression2 = (Expression) FieldKt.m123515e(this.alignmentVertical, env, "alignment_vertical", rawData, f143364d1);
        Expression expression3 = (Expression) FieldKt.m123515e(this.alpha, env, "alpha", rawData, f143366e1);
        if (expression3 == null) {
            expression3 = f143376j0;
        }
        Expression expression4 = expression3;
        Expression expression5 = (Expression) FieldKt.m123515e(this.autoEllipsize, env, "auto_ellipsize", rawData, f143368f1);
        List listM123520j2 = FieldKt.m123520j(this.background, env, C23480G2.f163257g, rawData, null, f143370g1, 8, null);
        DivBorder divBorder = (DivBorder) FieldKt.m123518h(this.border, env, "border", rawData, f143373h1);
        Expression expression6 = (Expression) FieldKt.m123515e(this.columnSpan, env, "column_span", rawData, f143375i1);
        List listM123520j3 = FieldKt.m123520j(this.disappearActions, env, "disappear_actions", rawData, null, f143377j1, 8, null);
        List listM123520j4 = FieldKt.m123520j(this.doubletapActions, env, "doubletap_actions", rawData, null, f143379k1, 8, null);
        DivText.Ellipsis ellipsis = (DivText.Ellipsis) FieldKt.m123518h(this.ellipsis, env, "ellipsis", rawData, f143381l1);
        List listM123520j5 = FieldKt.m123520j(this.extensions, env, "extensions", rawData, null, f143383m1, 8, null);
        DivFocus divFocus = (DivFocus) FieldKt.m123518h(this.focus, env, "focus", rawData, f143385n1);
        Expression expression7 = (Expression) FieldKt.m123515e(this.focusedTextColor, env, "focused_text_color", rawData, f143387o1);
        Expression expression8 = (Expression) FieldKt.m123515e(this.fontFamily, env, "font_family", rawData, f143389p1);
        Expression expression9 = (Expression) FieldKt.m123515e(this.fontFeatureSettings, env, "font_feature_settings", rawData, f143391q1);
        Expression expression10 = (Expression) FieldKt.m123515e(this.fontSize, env, "font_size", rawData, f143393r1);
        if (expression10 == null) {
            expression10 = f143378k0;
        }
        Expression expression11 = expression10;
        Expression expression12 = (Expression) FieldKt.m123515e(this.fontSizeUnit, env, "font_size_unit", rawData, f143395s1);
        if (expression12 == null) {
            expression12 = f143380l0;
        }
        Expression expression13 = expression12;
        Expression expression14 = (Expression) FieldKt.m123515e(this.fontWeight, env, "font_weight", rawData, f143397t1);
        if (expression14 == null) {
            expression14 = f143382m0;
        }
        Expression expression15 = expression14;
        Expression expression16 = (Expression) FieldKt.m123515e(this.fontWeightValue, env, "font_weight_value", rawData, f143399u1);
        DivSize divSize = (DivSize) FieldKt.m123518h(this.height, env, "height", rawData, f143401v1);
        if (divSize == null) {
            divSize = f143384n0;
        }
        DivSize divSize2 = divSize;
        String str = (String) FieldKt.m123515e(this.id, env, "id", rawData, f143403w1);
        List listM123520j6 = FieldKt.m123520j(this.images, env, "images", rawData, null, f143405x1, 8, null);
        DivLayoutProvider divLayoutProvider = (DivLayoutProvider) FieldKt.m123518h(this.layoutProvider, env, "layout_provider", rawData, f143407y1);
        Expression expression17 = (Expression) FieldKt.m123515e(this.letterSpacing, env, "letter_spacing", rawData, f143409z1);
        if (expression17 == null) {
            expression17 = f143386o0;
        }
        Expression expression18 = expression17;
        Expression expression19 = (Expression) FieldKt.m123515e(this.lineHeight, env, "line_height", rawData, f143307A1);
        List listM123520j7 = FieldKt.m123520j(this.longtapActions, env, "longtap_actions", rawData, null, f143309B1, 8, null);
        DivEdgeInsets divEdgeInsets = (DivEdgeInsets) FieldKt.m123518h(this.margins, env, "margins", rawData, f143311C1);
        Expression expression20 = (Expression) FieldKt.m123515e(this.maxLines, env, "max_lines", rawData, f143313D1);
        Expression expression21 = (Expression) FieldKt.m123515e(this.minHiddenLines, env, "min_hidden_lines", rawData, f143315E1);
        DivEdgeInsets divEdgeInsets2 = (DivEdgeInsets) FieldKt.m123518h(this.paddings, env, "paddings", rawData, f143317F1);
        List listM123520j8 = FieldKt.m123520j(this.ranges, env, "ranges", rawData, null, f143319G1, 8, null);
        Expression expression22 = (Expression) FieldKt.m123515e(this.reuseId, env, "reuse_id", rawData, f143321H1);
        Expression expression23 = (Expression) FieldKt.m123515e(this.rowSpan, env, "row_span", rawData, f143323I1);
        Expression expression24 = (Expression) FieldKt.m123515e(this.selectable, env, "selectable", rawData, f143325J1);
        if (expression24 == null) {
            expression24 = f143388p0;
        }
        Expression expression25 = expression24;
        List listM123520j9 = FieldKt.m123520j(this.selectedActions, env, "selected_actions", rawData, null, f143327K1, 8, null);
        Expression expression26 = (Expression) FieldKt.m123515e(this.strike, env, "strike", rawData, f143329L1);
        if (expression26 == null) {
            expression26 = f143390q0;
        }
        Expression expression27 = expression26;
        Expression expression28 = (Expression) FieldKt.m123512b(this.text, env, "text", rawData, f143331M1);
        Expression expression29 = (Expression) FieldKt.m123515e(this.textAlignmentHorizontal, env, "text_alignment_horizontal", rawData, f143333N1);
        if (expression29 == null) {
            expression29 = f143392r0;
        }
        Expression expression30 = expression29;
        Expression expression31 = (Expression) FieldKt.m123515e(this.textAlignmentVertical, env, "text_alignment_vertical", rawData, f143335O1);
        if (expression31 == null) {
            expression31 = f143394s0;
        }
        Expression expression32 = expression31;
        Expression expression33 = (Expression) FieldKt.m123515e(this.textColor, env, "text_color", rawData, f143337P1);
        if (expression33 == null) {
            expression33 = f143396t0;
        }
        Expression expression34 = expression33;
        DivTextGradient divTextGradient = (DivTextGradient) FieldKt.m123518h(this.textGradient, env, "text_gradient", rawData, f143339Q1);
        DivShadow divShadow = (DivShadow) FieldKt.m123518h(this.textShadow, env, "text_shadow", rawData, f143341R1);
        List listM123520j10 = FieldKt.m123520j(this.tooltips, env, "tooltips", rawData, null, f143343S1, 8, null);
        DivTransform divTransform = (DivTransform) FieldKt.m123518h(this.transform, env, "transform", rawData, f143345T1);
        DivChangeTransition divChangeTransition = (DivChangeTransition) FieldKt.m123518h(this.transitionChange, env, "transition_change", rawData, f143347U1);
        DivAppearanceTransition divAppearanceTransition = (DivAppearanceTransition) FieldKt.m123518h(this.transitionIn, env, "transition_in", rawData, f143349V1);
        DivAppearanceTransition divAppearanceTransition2 = (DivAppearanceTransition) FieldKt.m123518h(this.transitionOut, env, "transition_out", rawData, f143351W1);
        List listM123517g = FieldKt.m123517g(this.transitionTriggers, env, "transition_triggers", rawData, f143350W0, f143353X1);
        Expression expression35 = (Expression) FieldKt.m123515e(this.underline, env, TtmlNode.UNDERLINE, rawData, f143357Z1);
        if (expression35 == null) {
            expression35 = f143398u0;
        }
        Expression expression36 = expression35;
        List listM123520j11 = FieldKt.m123520j(this.variableTriggers, env, "variable_triggers", rawData, null, f143359a2, 8, null);
        List listM123520j12 = FieldKt.m123520j(this.variables, env, "variables", rawData, null, f143361b2, 8, null);
        Expression expression37 = (Expression) FieldKt.m123515e(this.visibility, env, "visibility", rawData, f143363c2);
        if (expression37 == null) {
            expression37 = f143400v0;
        }
        Expression expression38 = expression37;
        DivVisibilityAction divVisibilityAction = (DivVisibilityAction) FieldKt.m123518h(this.visibilityAction, env, "visibility_action", rawData, f143365d2);
        List listM123520j13 = FieldKt.m123520j(this.visibilityActions, env, "visibility_actions", rawData, null, f143367e2, 8, null);
        DivSize divSize3 = (DivSize) FieldKt.m123518h(this.width, env, "width", rawData, f143369f2);
        if (divSize3 == null) {
            divSize3 = f143402w0;
        }
        return new DivText(divAccessibility, divAction, divAnimation2, listM123520j, expression, expression2, expression4, expression5, listM123520j2, divBorder, expression6, listM123520j3, listM123520j4, ellipsis, listM123520j5, divFocus, expression7, expression8, expression9, expression11, expression13, expression15, expression16, divSize2, str, listM123520j6, divLayoutProvider, expression18, expression19, listM123520j7, divEdgeInsets, expression20, expression21, divEdgeInsets2, listM123520j8, expression22, expression23, expression25, listM123520j9, expression27, expression28, expression30, expression32, expression34, divTextGradient, divShadow, listM123520j10, divTransform, divChangeTransition, divAppearanceTransition, divAppearanceTransition2, listM123517g, expression36, listM123520j11, listM123520j12, expression38, divVisibilityAction, listM123520j13, divSize3);
    }

    @Override // com.yandex.div.json.JSONSerializable
    /* JADX INFO: renamed from: u */
    public JSONObject mo124139u() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JsonTemplateParserKt.m123451i(jSONObject, "accessibility", this.accessibility);
        JsonTemplateParserKt.m123451i(jSONObject, "action", this.action);
        JsonTemplateParserKt.m123451i(jSONObject, "action_animation", this.actionAnimation);
        JsonTemplateParserKt.m123449g(jSONObject, "actions", this.actions);
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_horizontal", this.alignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivTextTemplate$writeToJSON$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "alignment_vertical", this.alignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivTextTemplate$writeToJSON$2
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "alpha", this.alpha);
        JsonTemplateParserKt.m123447e(jSONObject, "auto_ellipsize", this.autoEllipsize);
        JsonTemplateParserKt.m123449g(jSONObject, C23480G2.f163257g, this.background);
        JsonTemplateParserKt.m123451i(jSONObject, "border", this.border);
        JsonTemplateParserKt.m123447e(jSONObject, "column_span", this.columnSpan);
        JsonTemplateParserKt.m123449g(jSONObject, "disappear_actions", this.disappearActions);
        JsonTemplateParserKt.m123449g(jSONObject, "doubletap_actions", this.doubletapActions);
        JsonTemplateParserKt.m123451i(jSONObject, "ellipsis", this.ellipsis);
        JsonTemplateParserKt.m123449g(jSONObject, "extensions", this.extensions);
        JsonTemplateParserKt.m123451i(jSONObject, "focus", this.focus);
        JsonTemplateParserKt.m123448f(jSONObject, "focused_text_color", this.focusedTextColor, ParsingConvertersKt.m123464b());
        JsonTemplateParserKt.m123447e(jSONObject, "font_family", this.fontFamily);
        JsonTemplateParserKt.m123447e(jSONObject, "font_feature_settings", this.fontFeatureSettings);
        JsonTemplateParserKt.m123447e(jSONObject, "font_size", this.fontSize);
        JsonTemplateParserKt.m123448f(jSONObject, "font_size_unit", this.fontSizeUnit, new Function1<DivSizeUnit, String>() { // from class: com.yandex.div2.DivTextTemplate$writeToJSON$3
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivSizeUnit v2) {
                Intrinsics.m151744j(v2, "v");
                return DivSizeUnit.INSTANCE.m128120b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "font_weight", this.fontWeight, new Function1<DivFontWeight, String>() { // from class: com.yandex.div2.DivTextTemplate$writeToJSON$4
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivFontWeight v2) {
                Intrinsics.m151744j(v2, "v");
                return DivFontWeight.INSTANCE.m125905b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "font_weight_value", this.fontWeightValue);
        JsonTemplateParserKt.m123451i(jSONObject, "height", this.height);
        JsonTemplateParserKt.m123446d(jSONObject, "id", this.id, null, 4, null);
        JsonTemplateParserKt.m123449g(jSONObject, "images", this.images);
        JsonTemplateParserKt.m123451i(jSONObject, "layout_provider", this.layoutProvider);
        JsonTemplateParserKt.m123447e(jSONObject, "letter_spacing", this.letterSpacing);
        JsonTemplateParserKt.m123447e(jSONObject, "line_height", this.lineHeight);
        JsonTemplateParserKt.m123449g(jSONObject, "longtap_actions", this.longtapActions);
        JsonTemplateParserKt.m123451i(jSONObject, "margins", this.margins);
        JsonTemplateParserKt.m123447e(jSONObject, "max_lines", this.maxLines);
        JsonTemplateParserKt.m123447e(jSONObject, "min_hidden_lines", this.minHiddenLines);
        JsonTemplateParserKt.m123451i(jSONObject, "paddings", this.paddings);
        JsonTemplateParserKt.m123449g(jSONObject, "ranges", this.ranges);
        JsonTemplateParserKt.m123447e(jSONObject, "reuse_id", this.reuseId);
        JsonTemplateParserKt.m123447e(jSONObject, "row_span", this.rowSpan);
        JsonTemplateParserKt.m123447e(jSONObject, "selectable", this.selectable);
        JsonTemplateParserKt.m123449g(jSONObject, "selected_actions", this.selectedActions);
        JsonTemplateParserKt.m123448f(jSONObject, "strike", this.strike, new Function1<DivLineStyle, String>() { // from class: com.yandex.div2.DivTextTemplate$writeToJSON$5
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivLineStyle v2) {
                Intrinsics.m151744j(v2, "v");
                return DivLineStyle.INSTANCE.m127080b(v2);
            }
        });
        JsonTemplateParserKt.m123447e(jSONObject, "text", this.text);
        JsonTemplateParserKt.m123448f(jSONObject, "text_alignment_horizontal", this.textAlignmentHorizontal, new Function1<DivAlignmentHorizontal, String>() { // from class: com.yandex.div2.DivTextTemplate$writeToJSON$6
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentHorizontal v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentHorizontal.INSTANCE.m124789b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "text_alignment_vertical", this.textAlignmentVertical, new Function1<DivAlignmentVertical, String>() { // from class: com.yandex.div2.DivTextTemplate$writeToJSON$7
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivAlignmentVertical v2) {
                Intrinsics.m151744j(v2, "v");
                return DivAlignmentVertical.INSTANCE.m124795b(v2);
            }
        });
        JsonTemplateParserKt.m123448f(jSONObject, "text_color", this.textColor, ParsingConvertersKt.m123464b());
        JsonTemplateParserKt.m123451i(jSONObject, "text_gradient", this.textGradient);
        JsonTemplateParserKt.m123451i(jSONObject, "text_shadow", this.textShadow);
        JsonTemplateParserKt.m123449g(jSONObject, "tooltips", this.tooltips);
        JsonTemplateParserKt.m123451i(jSONObject, "transform", this.transform);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_change", this.transitionChange);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_in", this.transitionIn);
        JsonTemplateParserKt.m123451i(jSONObject, "transition_out", this.transitionOut);
        JsonTemplateParserKt.m123450h(jSONObject, "transition_triggers", this.transitionTriggers, new Function1<DivTransitionTrigger, Object>() { // from class: com.yandex.div2.DivTextTemplate$writeToJSON$8
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(DivTransitionTrigger v2) {
                Intrinsics.m151744j(v2, "v");
                return DivTransitionTrigger.INSTANCE.m129401b(v2);
            }
        });
        JsonParserKt.m123401h(jSONObject, "type", "text", null, 4, null);
        JsonTemplateParserKt.m123448f(jSONObject, TtmlNode.UNDERLINE, this.underline, new Function1<DivLineStyle, String>() { // from class: com.yandex.div2.DivTextTemplate$writeToJSON$9
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(DivLineStyle v2) {
                Intrinsics.m151744j(v2, "v");
                return DivLineStyle.INSTANCE.m127080b(v2);
            }
        });
        JsonTemplateParserKt.m123449g(jSONObject, "variable_triggers", this.variableTriggers);
        JsonTemplateParserKt.m123449g(jSONObject, "variables", this.variables);
        JsonTemplateParserKt.m123448f(jSONObject, "visibility", this.visibility, new Function1<DivVisibility, String>() { // from class: com.yandex.div2.DivTextTemplate$writeToJSON$10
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
