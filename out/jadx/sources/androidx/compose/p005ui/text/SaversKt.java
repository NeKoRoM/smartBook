package androidx.compose.p005ui.text;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.Shadow;
import androidx.compose.p005ui.text.font.FontStyle;
import androidx.compose.p005ui.text.font.FontSynthesis;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.text.intl.Locale;
import androidx.compose.p005ui.text.intl.LocaleList;
import androidx.compose.p005ui.text.style.BaselineShift;
import androidx.compose.p005ui.text.style.TextAlign;
import androidx.compose.p005ui.text.style.TextDecoration;
import androidx.compose.p005ui.text.style.TextDirection;
import androidx.compose.p005ui.text.style.TextGeometricTransform;
import androidx.compose.p005ui.text.style.TextIndent;
import androidx.compose.p005ui.unit.TextUnit;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.p005ui.unit.TextUnitType;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000ª\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aK\u0010\t\u001a\u00020\b\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0080\u0001\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0003*\u00020\b2.\u0010\u000f\u001a*\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000b¢\u0006\u0002\b\u000e2#\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"&\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\".\u0010\u001f\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u001d0\u001c\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018\".\u0010#\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u001d\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b \u0010\u0018\u0012\u0004\b!\u0010\"\" \u0010&\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0018\"&\u0010*\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b(\u0010\u0018\u0012\u0004\b)\u0010\"\" \u0010-\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0018\" \u00100\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0018\"&\u00103\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b2\u0010\u001a\"&\u00106\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010\u0018\u001a\u0004\b5\u0010\u001a\"&\u0010:\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\b0\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b8\u0010\u0018\u001a\u0004\b9\u0010\u001a\" \u0010=\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010\u0018\" \u0010@\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0018\" \u0010C\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010\u0018\" \u0010F\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0018\" \u0010I\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010\u0018\" \u0010L\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010\u0018\" \u0010O\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010\u0018\" \u0010S\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R\" \u0010V\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010R\" \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\b0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010R\" \u0010\\\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\u0018\" \u0010^\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0018\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\b0\u0000*\u00020_8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010`\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\b0\u0000*\u00020b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010c\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020\b0\u0000*\u00020d8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010e\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\b0\u0000*\u00020f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010g\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\b0\u0000*\u00020h8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bN\u0010i\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020J\u0012\u0004\u0012\u00020\b0\u0000*\u00020j8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bB\u0010k\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\b0\u0000*\u00020l8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010m\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\b0\u0000*\u00020n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b<\u0010o\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\b0\u0000*\u00020p8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b[\u0010q\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\b0\u0000*\u00020r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b8\u0010s\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\b0\u0000*\u00020t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u0010u\"$\u0010a\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\b0\u0000*\u00020v8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bH\u0010w¨\u0006x"}, m150671d2 = {"Landroidx/compose/runtime/saveable/Saver;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Original", "Saveable", "value", "saver", "Landroidx/compose/runtime/saveable/SaverScope;", "scope", "", "y", "(Ljava/lang/Object;Landroidx/compose/runtime/saveable/Saver;Landroidx/compose/runtime/saveable/SaverScope;)Ljava/lang/Object;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lkotlin/ExtensionFunctionType;", "save", "Lkotlin/Function1;", "restore", "Landroidx/compose/ui/text/NonNullValueClassSaver;", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/NonNullValueClassSaver;", "x", "(Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/runtime/saveable/Saver;", "h", "()Landroidx/compose/runtime/saveable/Saver;", "AnnotatedStringSaver", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "AnnotationRangeListSaver", "c", "getAnnotationRangeSaver$annotations", "()V", "AnnotationRangeSaver", "Landroidx/compose/ui/text/VerbatimTtsAnnotation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "VerbatimTtsAnnotationSaver", "Landroidx/compose/ui/text/UrlAnnotation;", "e", "getUrlAnnotationSaver$annotations", "UrlAnnotationSaver", "Landroidx/compose/ui/text/LinkAnnotation$Url;", "f", "LinkSaver", "Landroidx/compose/ui/text/LinkAnnotation$Clickable;", "g", "ClickableSaver", "Landroidx/compose/ui/text/ParagraphStyle;", "i", "ParagraphStyleSaver", "Landroidx/compose/ui/text/SpanStyle;", "v", "SpanStyleSaver", "Landroidx/compose/ui/text/TextLinkStyles;", "j", "w", "TextLinkStylesSaver", "Landroidx/compose/ui/text/style/TextDecoration;", CampaignEx.JSON_KEY_AD_K, "TextDecorationSaver", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "l", "TextGeometricTransformSaver", "Landroidx/compose/ui/text/style/TextIndent;", "m", "TextIndentSaver", "Landroidx/compose/ui/text/font/FontWeight;", C13832nb.f102296q, "FontWeightSaver", "Landroidx/compose/ui/text/style/BaselineShift;", "o", "BaselineShiftSaver", "Landroidx/compose/ui/text/TextRange;", TtmlNode.TAG_P, "TextRangeSaver", "Landroidx/compose/ui/graphics/Shadow;", CampaignEx.JSON_KEY_AD_Q, "ShadowSaver", "Landroidx/compose/ui/graphics/Color;", "r", "Landroidx/compose/ui/text/NonNullValueClassSaver;", "ColorSaver", "Landroidx/compose/ui/unit/TextUnit;", "s", "TextUnitSaver", "Landroidx/compose/ui/geometry/Offset;", "t", "OffsetSaver", "Landroidx/compose/ui/text/intl/LocaleList;", "u", "LocaleListSaver", "Landroidx/compose/ui/text/intl/Locale;", "LocaleSaver", "Landroidx/compose/ui/text/style/TextDecoration$Companion;", "(Landroidx/compose/ui/text/style/TextDecoration$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Saver", "Landroidx/compose/ui/text/style/TextGeometricTransform$Companion;", "(Landroidx/compose/ui/text/style/TextGeometricTransform$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/style/TextIndent$Companion;", "(Landroidx/compose/ui/text/style/TextIndent$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/font/FontWeight$Companion;", "(Landroidx/compose/ui/text/font/FontWeight$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/style/BaselineShift$Companion;", "(Landroidx/compose/ui/text/style/BaselineShift$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/TextRange$Companion;", "(Landroidx/compose/ui/text/TextRange$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/graphics/Shadow$Companion;", "(Landroidx/compose/ui/graphics/Shadow$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/graphics/Color$Companion;", "(Landroidx/compose/ui/graphics/Color$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/unit/TextUnit$Companion;", "(Landroidx/compose/ui/unit/TextUnit$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/geometry/Offset$Companion;", "(Landroidx/compose/ui/geometry/Offset$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/intl/LocaleList$Companion;", "(Landroidx/compose/ui/text/intl/LocaleList$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/intl/Locale$Companion;", "(Landroidx/compose/ui/text/intl/Locale$Companion;)Landroidx/compose/runtime/saveable/Saver;", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SaversKt {

    /* JADX INFO: renamed from: a */
    private static final Saver f29764a = SaverKt.m16590a(new Function2<SaverScope, AnnotatedString, Object>() { // from class: androidx.compose.ui.text.SaversKt$AnnotatedStringSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, AnnotatedString annotatedString) {
            return CollectionsKt.m151036h(SaversKt.m22225x(annotatedString.getText()), SaversKt.m22226y(annotatedString.m21995g(), SaversKt.f29765b, saverScope), SaversKt.m22226y(annotatedString.m21993e(), SaversKt.f29765b, saverScope), SaversKt.m22226y(annotatedString.getAnnotations(), SaversKt.f29765b, saverScope));
        }
    }, new Function1<Object, AnnotatedString>() { // from class: androidx.compose.ui.text.SaversKt$AnnotatedStringSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AnnotatedString invoke(Object obj) {
            List list;
            List list2;
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list3 = (List) obj;
            Object obj2 = list3.get(1);
            Saver saver = SaversKt.f29765b;
            Boolean bool = Boolean.FALSE;
            List list4 = null;
            List list5 = ((!Intrinsics.m151739e(obj2, bool) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) ? (List) saver.mo7504b(obj2) : null;
            Object obj3 = list3.get(2);
            Saver saver2 = SaversKt.f29765b;
            List list6 = ((!Intrinsics.m151739e(obj3, bool) || (saver2 instanceof NonNullValueClassSaver)) && obj3 != null) ? (List) saver2.mo7504b(obj3) : null;
            Object obj4 = list3.get(0);
            String str = obj4 != null ? (String) obj4 : null;
            Intrinsics.m151741g(str);
            if (list5 != null) {
                List list7 = list5;
                if (list7.isEmpty()) {
                    list7 = null;
                }
                list = list7;
            } else {
                list = null;
            }
            if (list6 != null) {
                List list8 = list6;
                if (list8.isEmpty()) {
                    list8 = null;
                }
                list2 = list8;
            } else {
                list2 = null;
            }
            Object obj5 = list3.get(3);
            Saver saver3 = SaversKt.f29765b;
            if ((!Intrinsics.m151739e(obj5, bool) || (saver3 instanceof NonNullValueClassSaver)) && obj5 != null) {
                list4 = (List) saver3.mo7504b(obj5);
            }
            return new AnnotatedString(str, list, list2, list4);
        }
    });

    /* JADX INFO: renamed from: b */
    private static final Saver f29765b = SaverKt.m16590a(new Function2<SaverScope, List<? extends AnnotatedString.Range<? extends Object>>, Object>() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeListSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, List list) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(SaversKt.m22226y((AnnotatedString.Range) list.get(i3), SaversKt.f29766c, saverScope));
            }
            return arrayList;
        }
    }, new Function1<Object, List<? extends AnnotatedString.Range<? extends Object>>>() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeListSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj2 = list.get(i3);
                Saver saver = SaversKt.f29766c;
                AnnotatedString.Range range = null;
                if ((!Intrinsics.m151739e(obj2, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj2 != null) {
                    range = (AnnotatedString.Range) saver.mo7504b(obj2);
                }
                Intrinsics.m151741g(range);
                arrayList.add(range);
            }
            return arrayList;
        }
    });

    /* JADX INFO: renamed from: c */
    private static final Saver f29766c = SaverKt.m16590a(new Function2<SaverScope, AnnotatedString.Range<? extends Object>, Object>() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeSaver$1

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f29791a;

            static {
                int[] iArr = new int[AnnotationType.values().length];
                try {
                    iArr[AnnotationType.Paragraph.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AnnotationType.Span.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AnnotationType.VerbatimTts.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AnnotationType.Url.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AnnotationType.Link.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AnnotationType.Clickable.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AnnotationType.String.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f29791a = iArr;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, AnnotatedString.Range range) {
            AnnotationType annotationType;
            Object objM22226y;
            Object objM22021e = range.m22021e();
            if (objM22021e instanceof ParagraphStyle) {
                annotationType = AnnotationType.Paragraph;
            } else if (objM22021e instanceof SpanStyle) {
                annotationType = AnnotationType.Span;
            } else if (objM22021e instanceof VerbatimTtsAnnotation) {
                annotationType = AnnotationType.VerbatimTts;
            } else if (objM22021e instanceof UrlAnnotation) {
                annotationType = AnnotationType.Url;
            } else if (objM22021e instanceof LinkAnnotation.Url) {
                annotationType = AnnotationType.Link;
            } else {
                annotationType = objM22021e instanceof LinkAnnotation.Clickable ? AnnotationType.Clickable : AnnotationType.String;
            }
            switch (WhenMappings.f29791a[annotationType.ordinal()]) {
                case 1:
                    Object objM22021e2 = range.m22021e();
                    Intrinsics.m151742h(objM22021e2, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                    objM22226y = SaversKt.m22226y((ParagraphStyle) objM22021e2, SaversKt.m22210i(), saverScope);
                    break;
                case 2:
                    Object objM22021e3 = range.m22021e();
                    Intrinsics.m151742h(objM22021e3, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                    objM22226y = SaversKt.m22226y((SpanStyle) objM22021e3, SaversKt.m22223v(), saverScope);
                    break;
                case 3:
                    Object objM22021e4 = range.m22021e();
                    Intrinsics.m151742h(objM22021e4, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                    objM22226y = SaversKt.m22226y((VerbatimTtsAnnotation) objM22021e4, SaversKt.f29767d, saverScope);
                    break;
                case 4:
                    Object objM22021e5 = range.m22021e();
                    Intrinsics.m151742h(objM22021e5, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                    objM22226y = SaversKt.m22226y((UrlAnnotation) objM22021e5, SaversKt.f29768e, saverScope);
                    break;
                case 5:
                    Object objM22021e6 = range.m22021e();
                    Intrinsics.m151742h(objM22021e6, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                    objM22226y = SaversKt.m22226y((LinkAnnotation.Url) objM22021e6, SaversKt.f29769f, saverScope);
                    break;
                case 6:
                    Object objM22021e7 = range.m22021e();
                    Intrinsics.m151742h(objM22021e7, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                    objM22226y = SaversKt.m22226y((LinkAnnotation.Clickable) objM22021e7, SaversKt.f29770g, saverScope);
                    break;
                case 7:
                    objM22226y = SaversKt.m22225x(range.m22021e());
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return CollectionsKt.m151036h(SaversKt.m22225x(annotationType), objM22226y, SaversKt.m22225x(Integer.valueOf(range.m22022f())), SaversKt.m22225x(Integer.valueOf(range.m22020d())), SaversKt.m22225x(range.getTag()));
        }
    }, new Function1<Object, AnnotatedString.Range<? extends Object>>() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeSaver$2

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f29793a;

            static {
                int[] iArr = new int[AnnotationType.values().length];
                try {
                    iArr[AnnotationType.Paragraph.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AnnotationType.Span.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AnnotationType.VerbatimTts.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AnnotationType.Url.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AnnotationType.Link.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AnnotationType.Clickable.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AnnotationType.String.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f29793a = iArr;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AnnotatedString.Range invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Object obj3 = null;
            AnnotationType annotationType = obj2 != null ? (AnnotationType) obj2 : null;
            Intrinsics.m151741g(annotationType);
            Object obj4 = list.get(2);
            Integer num = obj4 != null ? (Integer) obj4 : null;
            Intrinsics.m151741g(num);
            int iIntValue = num.intValue();
            Object obj5 = list.get(3);
            Integer num2 = obj5 != null ? (Integer) obj5 : null;
            Intrinsics.m151741g(num2);
            int iIntValue2 = num2.intValue();
            Object obj6 = list.get(4);
            String str = obj6 != null ? (String) obj6 : null;
            Intrinsics.m151741g(str);
            switch (WhenMappings.f29793a[annotationType.ordinal()]) {
                case 1:
                    Object obj7 = list.get(1);
                    Saver saverM22210i = SaversKt.m22210i();
                    if ((!Intrinsics.m151739e(obj7, Boolean.FALSE) || (saverM22210i instanceof NonNullValueClassSaver)) && obj7 != null) {
                        obj3 = (ParagraphStyle) saverM22210i.mo7504b(obj7);
                    }
                    Intrinsics.m151741g(obj3);
                    return new AnnotatedString.Range(obj3, iIntValue, iIntValue2, str);
                case 2:
                    Object obj8 = list.get(1);
                    Saver saverM22223v = SaversKt.m22223v();
                    if ((!Intrinsics.m151739e(obj8, Boolean.FALSE) || (saverM22223v instanceof NonNullValueClassSaver)) && obj8 != null) {
                        obj3 = (SpanStyle) saverM22223v.mo7504b(obj8);
                    }
                    Intrinsics.m151741g(obj3);
                    return new AnnotatedString.Range(obj3, iIntValue, iIntValue2, str);
                case 3:
                    Object obj9 = list.get(1);
                    Saver saver = SaversKt.f29767d;
                    if ((!Intrinsics.m151739e(obj9, Boolean.FALSE) || (saver instanceof NonNullValueClassSaver)) && obj9 != null) {
                        obj3 = (VerbatimTtsAnnotation) saver.mo7504b(obj9);
                    }
                    Intrinsics.m151741g(obj3);
                    return new AnnotatedString.Range(obj3, iIntValue, iIntValue2, str);
                case 4:
                    Object obj10 = list.get(1);
                    Saver saver2 = SaversKt.f29768e;
                    if ((!Intrinsics.m151739e(obj10, Boolean.FALSE) || (saver2 instanceof NonNullValueClassSaver)) && obj10 != null) {
                        obj3 = (UrlAnnotation) saver2.mo7504b(obj10);
                    }
                    Intrinsics.m151741g(obj3);
                    return new AnnotatedString.Range(obj3, iIntValue, iIntValue2, str);
                case 5:
                    Object obj11 = list.get(1);
                    Saver saver3 = SaversKt.f29769f;
                    if ((!Intrinsics.m151739e(obj11, Boolean.FALSE) || (saver3 instanceof NonNullValueClassSaver)) && obj11 != null) {
                        obj3 = (LinkAnnotation.Url) saver3.mo7504b(obj11);
                    }
                    Intrinsics.m151741g(obj3);
                    return new AnnotatedString.Range(obj3, iIntValue, iIntValue2, str);
                case 6:
                    Object obj12 = list.get(1);
                    Saver saver4 = SaversKt.f29770g;
                    if ((!Intrinsics.m151739e(obj12, Boolean.FALSE) || (saver4 instanceof NonNullValueClassSaver)) && obj12 != null) {
                        obj3 = (LinkAnnotation.Clickable) saver4.mo7504b(obj12);
                    }
                    Intrinsics.m151741g(obj3);
                    return new AnnotatedString.Range(obj3, iIntValue, iIntValue2, str);
                case 7:
                    Object obj13 = list.get(1);
                    obj3 = obj13 != null ? (String) obj13 : null;
                    Intrinsics.m151741g(obj3);
                    return new AnnotatedString.Range(obj3, iIntValue, iIntValue2, str);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    });

    /* JADX INFO: renamed from: d */
    private static final Saver f29767d = SaverKt.m16590a(new Function2<SaverScope, VerbatimTtsAnnotation, Object>() { // from class: androidx.compose.ui.text.SaversKt$VerbatimTtsAnnotationSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, VerbatimTtsAnnotation verbatimTtsAnnotation) {
            return SaversKt.m22225x(verbatimTtsAnnotation.getVerbatim());
        }
    }, new Function1<Object, VerbatimTtsAnnotation>() { // from class: androidx.compose.ui.text.SaversKt$VerbatimTtsAnnotationSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final VerbatimTtsAnnotation invoke(Object obj) {
            String str = obj != null ? (String) obj : null;
            Intrinsics.m151741g(str);
            return new VerbatimTtsAnnotation(str);
        }
    });

    /* JADX INFO: renamed from: e */
    private static final Saver f29768e = SaverKt.m16590a(new Function2<SaverScope, UrlAnnotation, Object>() { // from class: androidx.compose.ui.text.SaversKt$UrlAnnotationSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, UrlAnnotation urlAnnotation) {
            return SaversKt.m22225x(urlAnnotation.getUrl());
        }
    }, new Function1<Object, UrlAnnotation>() { // from class: androidx.compose.ui.text.SaversKt$UrlAnnotationSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final UrlAnnotation invoke(Object obj) {
            String str = obj != null ? (String) obj : null;
            Intrinsics.m151741g(str);
            return new UrlAnnotation(str);
        }
    });

    /* JADX INFO: renamed from: f */
    private static final Saver f29769f = SaverKt.m16590a(new Function2<SaverScope, LinkAnnotation.Url, Object>() { // from class: androidx.compose.ui.text.SaversKt$LinkSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, LinkAnnotation.Url url) {
            return CollectionsKt.m151036h(SaversKt.m22225x(url.getUrl()), SaversKt.m22226y(url.getStyles(), SaversKt.m22224w(), saverScope));
        }
    }, new Function1<Object, LinkAnnotation.Url>() { // from class: androidx.compose.ui.text.SaversKt$LinkSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LinkAnnotation.Url invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            TextLinkStyles textLinkStyles = null;
            String str = obj2 != null ? (String) obj2 : null;
            Intrinsics.m151741g(str);
            Object obj3 = list.get(1);
            Saver saverM22224w = SaversKt.m22224w();
            if ((!Intrinsics.m151739e(obj3, Boolean.FALSE) || (saverM22224w instanceof NonNullValueClassSaver)) && obj3 != null) {
                textLinkStyles = (TextLinkStyles) saverM22224w.mo7504b(obj3);
            }
            return new LinkAnnotation.Url(str, textLinkStyles, null, 4, null);
        }
    });

    /* JADX INFO: renamed from: g */
    private static final Saver f29770g = SaverKt.m16590a(new Function2<SaverScope, LinkAnnotation.Clickable, Object>() { // from class: androidx.compose.ui.text.SaversKt$ClickableSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, LinkAnnotation.Clickable clickable) {
            return CollectionsKt.m151036h(SaversKt.m22225x(clickable.getTag()), SaversKt.m22226y(clickable.getStyles(), SaversKt.m22224w(), saverScope));
        }
    }, new Function1<Object, LinkAnnotation.Clickable>() { // from class: androidx.compose.ui.text.SaversKt$ClickableSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LinkAnnotation.Clickable invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            String str = obj2 != null ? (String) obj2 : null;
            Intrinsics.m151741g(str);
            Object obj3 = list.get(1);
            Saver saverM22224w = SaversKt.m22224w();
            return new LinkAnnotation.Clickable(str, ((!Intrinsics.m151739e(obj3, Boolean.FALSE) || (saverM22224w instanceof NonNullValueClassSaver)) && obj3 != null) ? (TextLinkStyles) saverM22224w.mo7504b(obj3) : null, null);
        }
    });

    /* JADX INFO: renamed from: h */
    private static final Saver f29771h = SaverKt.m16590a(new Function2<SaverScope, ParagraphStyle, Object>() { // from class: androidx.compose.ui.text.SaversKt$ParagraphStyleSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, ParagraphStyle paragraphStyle) {
            return CollectionsKt.m151036h(SaversKt.m22225x(TextAlign.m23414h(paragraphStyle.getTextAlign())), SaversKt.m22225x(TextDirection.m23443g(paragraphStyle.getTextDirection())), SaversKt.m22226y(TextUnit.m23651b(paragraphStyle.getLineHeight()), SaversKt.m22222u(TextUnit.INSTANCE), saverScope), SaversKt.m22226y(paragraphStyle.getTextIndent(), SaversKt.m22221t(TextIndent.INSTANCE), saverScope));
        }
    }, new Function1<Object, ParagraphStyle>() { // from class: androidx.compose.ui.text.SaversKt$ParagraphStyleSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ParagraphStyle invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            TextAlign textAlign = obj2 != null ? (TextAlign) obj2 : null;
            Intrinsics.m151741g(textAlign);
            int value = textAlign.getValue();
            Object obj3 = list.get(1);
            TextDirection textDirection = obj3 != null ? (TextDirection) obj3 : null;
            Intrinsics.m151741g(textDirection);
            int value2 = textDirection.getValue();
            Object obj4 = list.get(2);
            Saver saverM22222u = SaversKt.m22222u(TextUnit.INSTANCE);
            Boolean bool = Boolean.FALSE;
            TextUnit textUnit = ((!Intrinsics.m151739e(obj4, bool) || (saverM22222u instanceof NonNullValueClassSaver)) && obj4 != null) ? (TextUnit) saverM22222u.mo7504b(obj4) : null;
            Intrinsics.m151741g(textUnit);
            long packedValue = textUnit.getPackedValue();
            Object obj5 = list.get(3);
            Saver saverM22221t = SaversKt.m22221t(TextIndent.INSTANCE);
            return new ParagraphStyle(value, value2, packedValue, ((!Intrinsics.m151739e(obj5, bool) || (saverM22221t instanceof NonNullValueClassSaver)) && obj5 != null) ? (TextIndent) saverM22221t.mo7504b(obj5) : null, null, null, 0, 0, null, 496, null);
        }
    });

    /* JADX INFO: renamed from: i */
    private static final Saver f29772i = SaverKt.m16590a(new Function2<SaverScope, SpanStyle, Object>() { // from class: androidx.compose.ui.text.SaversKt$SpanStyleSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, SpanStyle spanStyle) {
            Color colorM17822h = Color.m17822h(spanStyle.m22277g());
            Color.Companion companion = Color.INSTANCE;
            Object objM22226y = SaversKt.m22226y(colorM17822h, SaversKt.m22212k(companion), saverScope);
            TextUnit textUnitM23651b = TextUnit.m23651b(spanStyle.getFontSize());
            TextUnit.Companion companion2 = TextUnit.INSTANCE;
            return CollectionsKt.m151036h(objM22226y, SaversKt.m22226y(textUnitM23651b, SaversKt.m22222u(companion2), saverScope), SaversKt.m22226y(spanStyle.getFontWeight(), SaversKt.m22215n(FontWeight.INSTANCE), saverScope), SaversKt.m22225x(spanStyle.getFontStyle()), SaversKt.m22225x(spanStyle.getFontSynthesis()), SaversKt.m22225x(-1), SaversKt.m22225x(spanStyle.getFontFeatureSettings()), SaversKt.m22226y(TextUnit.m23651b(spanStyle.getLetterSpacing()), SaversKt.m22222u(companion2), saverScope), SaversKt.m22226y(spanStyle.getBaselineShift(), SaversKt.m22218q(BaselineShift.INSTANCE), saverScope), SaversKt.m22226y(spanStyle.getTextGeometricTransform(), SaversKt.m22220s(TextGeometricTransform.INSTANCE), saverScope), SaversKt.m22226y(spanStyle.getLocaleList(), SaversKt.m22217p(LocaleList.INSTANCE), saverScope), SaversKt.m22226y(Color.m17822h(spanStyle.getBackground()), SaversKt.m22212k(companion), saverScope), SaversKt.m22226y(spanStyle.getTextDecoration(), SaversKt.m22219r(TextDecoration.INSTANCE), saverScope), SaversKt.m22226y(spanStyle.getShadow(), SaversKt.m22213l(Shadow.INSTANCE), saverScope));
        }
    }, new Function1<Object, SpanStyle>() { // from class: androidx.compose.ui.text.SaversKt$SpanStyleSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SpanStyle invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Color.Companion companion = Color.INSTANCE;
            Saver saverM22212k = SaversKt.m22212k(companion);
            Boolean bool = Boolean.FALSE;
            Color color = ((!Intrinsics.m151739e(obj2, bool) || (saverM22212k instanceof NonNullValueClassSaver)) && obj2 != null) ? (Color) saverM22212k.mo7504b(obj2) : null;
            Intrinsics.m151741g(color);
            long value = color.getValue();
            Object obj3 = list.get(1);
            TextUnit.Companion companion2 = TextUnit.INSTANCE;
            Saver saverM22222u = SaversKt.m22222u(companion2);
            TextUnit textUnit = ((!Intrinsics.m151739e(obj3, bool) || (saverM22222u instanceof NonNullValueClassSaver)) && obj3 != null) ? (TextUnit) saverM22222u.mo7504b(obj3) : null;
            Intrinsics.m151741g(textUnit);
            long packedValue = textUnit.getPackedValue();
            Object obj4 = list.get(2);
            Saver saverM22215n = SaversKt.m22215n(FontWeight.INSTANCE);
            FontWeight fontWeight = ((!Intrinsics.m151739e(obj4, bool) || (saverM22215n instanceof NonNullValueClassSaver)) && obj4 != null) ? (FontWeight) saverM22215n.mo7504b(obj4) : null;
            Object obj5 = list.get(3);
            FontStyle fontStyle = obj5 != null ? (FontStyle) obj5 : null;
            Object obj6 = list.get(4);
            FontSynthesis fontSynthesis = obj6 != null ? (FontSynthesis) obj6 : null;
            Object obj7 = list.get(6);
            String str = obj7 != null ? (String) obj7 : null;
            Object obj8 = list.get(7);
            Saver saverM22222u2 = SaversKt.m22222u(companion2);
            TextUnit textUnit2 = ((!Intrinsics.m151739e(obj8, bool) || (saverM22222u2 instanceof NonNullValueClassSaver)) && obj8 != null) ? (TextUnit) saverM22222u2.mo7504b(obj8) : null;
            Intrinsics.m151741g(textUnit2);
            long packedValue2 = textUnit2.getPackedValue();
            Object obj9 = list.get(8);
            Saver saverM22218q = SaversKt.m22218q(BaselineShift.INSTANCE);
            BaselineShift baselineShift = ((!Intrinsics.m151739e(obj9, bool) || (saverM22218q instanceof NonNullValueClassSaver)) && obj9 != null) ? (BaselineShift) saverM22218q.mo7504b(obj9) : null;
            Object obj10 = list.get(9);
            Saver saverM22220s = SaversKt.m22220s(TextGeometricTransform.INSTANCE);
            TextGeometricTransform textGeometricTransform = ((!Intrinsics.m151739e(obj10, bool) || (saverM22220s instanceof NonNullValueClassSaver)) && obj10 != null) ? (TextGeometricTransform) saverM22220s.mo7504b(obj10) : null;
            Object obj11 = list.get(10);
            Saver saverM22217p = SaversKt.m22217p(LocaleList.INSTANCE);
            LocaleList localeList = ((!Intrinsics.m151739e(obj11, bool) || (saverM22217p instanceof NonNullValueClassSaver)) && obj11 != null) ? (LocaleList) saverM22217p.mo7504b(obj11) : null;
            Object obj12 = list.get(11);
            Saver saverM22212k2 = SaversKt.m22212k(companion);
            Color color2 = ((!Intrinsics.m151739e(obj12, bool) || (saverM22212k2 instanceof NonNullValueClassSaver)) && obj12 != null) ? (Color) saverM22212k2.mo7504b(obj12) : null;
            Intrinsics.m151741g(color2);
            long value2 = color2.getValue();
            Object obj13 = list.get(12);
            Saver saverM22219r = SaversKt.m22219r(TextDecoration.INSTANCE);
            TextDecoration textDecoration = ((!Intrinsics.m151739e(obj13, bool) || (saverM22219r instanceof NonNullValueClassSaver)) && obj13 != null) ? (TextDecoration) saverM22219r.mo7504b(obj13) : null;
            Object obj14 = list.get(13);
            Saver saverM22213l = SaversKt.m22213l(Shadow.INSTANCE);
            return new SpanStyle(value, packedValue, fontWeight, fontStyle, fontSynthesis, null, str, packedValue2, baselineShift, textGeometricTransform, localeList, value2, textDecoration, ((!Intrinsics.m151739e(obj14, bool) || (saverM22213l instanceof NonNullValueClassSaver)) && obj14 != null) ? (Shadow) saverM22213l.mo7504b(obj14) : null, null, null, 49184, null);
        }
    });

    /* JADX INFO: renamed from: j */
    private static final Saver f29773j = SaverKt.m16590a(new Function2<SaverScope, TextLinkStyles, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextLinkStylesSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, TextLinkStyles textLinkStyles) {
            return CollectionsKt.m151036h(SaversKt.m22226y(textLinkStyles.getStyle(), SaversKt.m22223v(), saverScope), SaversKt.m22226y(textLinkStyles.getFocusedStyle(), SaversKt.m22223v(), saverScope), SaversKt.m22226y(textLinkStyles.getHoveredStyle(), SaversKt.m22223v(), saverScope), SaversKt.m22226y(textLinkStyles.getPressedStyle(), SaversKt.m22223v(), saverScope));
        }
    }, new Function1<Object, TextLinkStyles>() { // from class: androidx.compose.ui.text.SaversKt$TextLinkStylesSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextLinkStyles invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Saver saverM22223v = SaversKt.m22223v();
            Boolean bool = Boolean.FALSE;
            SpanStyle spanStyle = null;
            SpanStyle spanStyle2 = ((!Intrinsics.m151739e(obj2, bool) || (saverM22223v instanceof NonNullValueClassSaver)) && obj2 != null) ? (SpanStyle) saverM22223v.mo7504b(obj2) : null;
            Object obj3 = list.get(1);
            Saver saverM22223v2 = SaversKt.m22223v();
            SpanStyle spanStyle3 = ((!Intrinsics.m151739e(obj3, bool) || (saverM22223v2 instanceof NonNullValueClassSaver)) && obj3 != null) ? (SpanStyle) saverM22223v2.mo7504b(obj3) : null;
            Object obj4 = list.get(2);
            Saver saverM22223v3 = SaversKt.m22223v();
            SpanStyle spanStyle4 = ((!Intrinsics.m151739e(obj4, bool) || (saverM22223v3 instanceof NonNullValueClassSaver)) && obj4 != null) ? (SpanStyle) saverM22223v3.mo7504b(obj4) : null;
            Object obj5 = list.get(3);
            Saver saverM22223v4 = SaversKt.m22223v();
            if ((!Intrinsics.m151739e(obj5, bool) || (saverM22223v4 instanceof NonNullValueClassSaver)) && obj5 != null) {
                spanStyle = (SpanStyle) saverM22223v4.mo7504b(obj5);
            }
            return new TextLinkStyles(spanStyle2, spanStyle3, spanStyle4, spanStyle);
        }
    });

    /* JADX INFO: renamed from: k */
    private static final Saver f29774k = SaverKt.m16590a(new Function2<SaverScope, TextDecoration, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextDecorationSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, TextDecoration textDecoration) {
            return Integer.valueOf(textDecoration.getMask());
        }
    }, new Function1<Object, TextDecoration>() { // from class: androidx.compose.ui.text.SaversKt$TextDecorationSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextDecoration invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Int");
            return new TextDecoration(((Integer) obj).intValue());
        }
    });

    /* JADX INFO: renamed from: l */
    private static final Saver f29775l = SaverKt.m16590a(new Function2<SaverScope, TextGeometricTransform, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextGeometricTransformSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, TextGeometricTransform textGeometricTransform) {
            return CollectionsKt.m151036h(Float.valueOf(textGeometricTransform.getScaleX()), Float.valueOf(textGeometricTransform.getSkewX()));
        }
    }, new Function1<Object, TextGeometricTransform>() { // from class: androidx.compose.ui.text.SaversKt$TextGeometricTransformSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextGeometricTransform invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
            List list = (List) obj;
            return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
        }
    });

    /* JADX INFO: renamed from: m */
    private static final Saver f29776m = SaverKt.m16590a(new Function2<SaverScope, TextIndent, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextIndentSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, TextIndent textIndent) {
            TextUnit textUnitM23651b = TextUnit.m23651b(textIndent.getFirstLine());
            TextUnit.Companion companion = TextUnit.INSTANCE;
            return CollectionsKt.m151036h(SaversKt.m22226y(textUnitM23651b, SaversKt.m22222u(companion), saverScope), SaversKt.m22226y(TextUnit.m23651b(textIndent.getRestLine()), SaversKt.m22222u(companion), saverScope));
        }
    }, new Function1<Object, TextIndent>() { // from class: androidx.compose.ui.text.SaversKt$TextIndentSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextIndent invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            TextUnit.Companion companion = TextUnit.INSTANCE;
            Saver saverM22222u = SaversKt.m22222u(companion);
            Boolean bool = Boolean.FALSE;
            TextUnit textUnit = null;
            TextUnit textUnit2 = ((!Intrinsics.m151739e(obj2, bool) || (saverM22222u instanceof NonNullValueClassSaver)) && obj2 != null) ? (TextUnit) saverM22222u.mo7504b(obj2) : null;
            Intrinsics.m151741g(textUnit2);
            long packedValue = textUnit2.getPackedValue();
            Object obj3 = list.get(1);
            Saver saverM22222u2 = SaversKt.m22222u(companion);
            if ((!Intrinsics.m151739e(obj3, bool) || (saverM22222u2 instanceof NonNullValueClassSaver)) && obj3 != null) {
                textUnit = (TextUnit) saverM22222u2.mo7504b(obj3);
            }
            Intrinsics.m151741g(textUnit);
            return new TextIndent(packedValue, textUnit.getPackedValue(), null);
        }
    });

    /* JADX INFO: renamed from: n */
    private static final Saver f29777n = SaverKt.m16590a(new Function2<SaverScope, FontWeight, Object>() { // from class: androidx.compose.ui.text.SaversKt$FontWeightSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, FontWeight fontWeight) {
            return Integer.valueOf(fontWeight.m22881j());
        }
    }, new Function1<Object, FontWeight>() { // from class: androidx.compose.ui.text.SaversKt$FontWeightSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FontWeight invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Int");
            return new FontWeight(((Integer) obj).intValue());
        }
    });

    /* JADX INFO: renamed from: o */
    private static final Saver f29778o = SaverKt.m16590a(new Function2<SaverScope, BaselineShift, Object>() { // from class: androidx.compose.ui.text.SaversKt$BaselineShiftSaver$1
        /* JADX INFO: renamed from: b */
        public final Object m22233b(SaverScope saverScope, float f3) {
            return Float.valueOf(f3);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m22233b((SaverScope) obj, ((BaselineShift) obj2).getMultiplier());
        }
    }, new Function1<Object, BaselineShift>() { // from class: androidx.compose.ui.text.SaversKt$BaselineShiftSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final BaselineShift invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Float");
            return BaselineShift.m23294b(BaselineShift.m23295c(((Float) obj).floatValue()));
        }
    });

    /* JADX INFO: renamed from: p */
    private static final Saver f29779p = SaverKt.m16590a(new Function2<SaverScope, TextRange, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextRangeSaver$1
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public final Object m22263b(SaverScope saverScope, long j3) {
            return CollectionsKt.m151036h(SaversKt.m22225x(Integer.valueOf(TextRange.m22395n(j3))), SaversKt.m22225x(Integer.valueOf(TextRange.m22390i(j3))));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m22263b((SaverScope) obj, ((TextRange) obj2).getPackedValue());
        }
    }, new Function1<Object, TextRange>() { // from class: androidx.compose.ui.text.SaversKt$TextRangeSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextRange invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Integer num = obj2 != null ? (Integer) obj2 : null;
            Intrinsics.m151741g(num);
            int iIntValue = num.intValue();
            Object obj3 = list.get(1);
            Integer num2 = obj3 != null ? (Integer) obj3 : null;
            Intrinsics.m151741g(num2);
            return TextRange.m22383b(TextRangeKt.m22402b(iIntValue, num2.intValue()));
        }
    });

    /* JADX INFO: renamed from: q */
    private static final Saver f29780q = SaverKt.m16590a(new Function2<SaverScope, Shadow, Object>() { // from class: androidx.compose.ui.text.SaversKt$ShadowSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, Shadow shadow) {
            return CollectionsKt.m151036h(SaversKt.m22226y(Color.m17822h(shadow.getColor()), SaversKt.m22212k(Color.INSTANCE), saverScope), SaversKt.m22226y(Offset.m17453d(shadow.getOffset()), SaversKt.m22211j(Offset.INSTANCE), saverScope), SaversKt.m22225x(Float.valueOf(shadow.getBlurRadius())));
        }
    }, new Function1<Object, Shadow>() { // from class: androidx.compose.ui.text.SaversKt$ShadowSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Shadow invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Saver saverM22212k = SaversKt.m22212k(Color.INSTANCE);
            Boolean bool = Boolean.FALSE;
            Color color = ((!Intrinsics.m151739e(obj2, bool) || (saverM22212k instanceof NonNullValueClassSaver)) && obj2 != null) ? (Color) saverM22212k.mo7504b(obj2) : null;
            Intrinsics.m151741g(color);
            long value = color.getValue();
            Object obj3 = list.get(1);
            Saver saverM22211j = SaversKt.m22211j(Offset.INSTANCE);
            Offset offset = ((!Intrinsics.m151739e(obj3, bool) || (saverM22211j instanceof NonNullValueClassSaver)) && obj3 != null) ? (Offset) saverM22211j.mo7504b(obj3) : null;
            Intrinsics.m151741g(offset);
            long packedValue = offset.getPackedValue();
            Object obj4 = list.get(2);
            Float f3 = obj4 != null ? (Float) obj4 : null;
            Intrinsics.m151741g(f3);
            return new Shadow(value, packedValue, f3.floatValue(), null);
        }
    });

    /* JADX INFO: renamed from: r */
    private static final NonNullValueClassSaver f29781r = m22202a(new Function2<SaverScope, Color, Object>() { // from class: androidx.compose.ui.text.SaversKt$ColorSaver$1
        /* JADX INFO: renamed from: b */
        public final Object m22237b(SaverScope saverScope, long j3) {
            return j3 == 16 ? Boolean.FALSE : Integer.valueOf(ColorKt.m17856j(j3));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m22237b((SaverScope) obj, ((Color) obj2).getValue());
        }
    }, new Function1<Object, Color>() { // from class: androidx.compose.ui.text.SaversKt$ColorSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Color invoke(Object obj) {
            long jM17848b;
            if (Intrinsics.m151739e(obj, Boolean.FALSE)) {
                jM17848b = Color.INSTANCE.m17842f();
            } else {
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.Int");
                jM17848b = ColorKt.m17848b(((Integer) obj).intValue());
            }
            return Color.m17822h(jM17848b);
        }
    });

    /* JADX INFO: renamed from: s */
    private static final NonNullValueClassSaver f29782s = m22202a(new Function2<SaverScope, TextUnit, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextUnitSaver$1
        /* JADX INFO: renamed from: b */
        public final Object m22265b(SaverScope saverScope, long j3) {
            return TextUnit.m23654e(j3, TextUnit.INSTANCE.m23661a()) ? Boolean.FALSE : CollectionsKt.m151036h(SaversKt.m22225x(Float.valueOf(TextUnit.m23657h(j3))), SaversKt.m22225x(TextUnitType.m23674d(TextUnit.m23656g(j3))));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m22265b((SaverScope) obj, ((TextUnit) obj2).getPackedValue());
        }
    }, new Function1<Object, TextUnit>() { // from class: androidx.compose.ui.text.SaversKt$TextUnitSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextUnit invoke(Object obj) {
            if (Intrinsics.m151739e(obj, Boolean.FALSE)) {
                return TextUnit.m23651b(TextUnit.INSTANCE.m23661a());
            }
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Float f3 = obj2 != null ? (Float) obj2 : null;
            Intrinsics.m151741g(f3);
            float fFloatValue = f3.floatValue();
            Object obj3 = list.get(1);
            TextUnitType textUnitType = obj3 != null ? (TextUnitType) obj3 : null;
            Intrinsics.m151741g(textUnitType);
            return TextUnit.m23651b(TextUnitKt.m23662a(fFloatValue, textUnitType.getType()));
        }
    });

    /* JADX INFO: renamed from: t */
    private static final NonNullValueClassSaver f29783t = m22202a(new Function2<SaverScope, Offset, Object>() { // from class: androidx.compose.ui.text.SaversKt$OffsetSaver$1
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public final Object m22247b(SaverScope saverScope, long j3) {
            return Offset.m17459j(j3, Offset.INSTANCE.m17473b()) ? Boolean.FALSE : CollectionsKt.m151036h(SaversKt.m22225x(Float.valueOf(Offset.m17462m(j3))), SaversKt.m22225x(Float.valueOf(Offset.m17463n(j3))));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m22247b((SaverScope) obj, ((Offset) obj2).getPackedValue());
        }
    }, new Function1<Object, Offset>() { // from class: androidx.compose.ui.text.SaversKt$OffsetSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Offset invoke(Object obj) {
            if (Intrinsics.m151739e(obj, Boolean.FALSE)) {
                return Offset.m17453d(Offset.INSTANCE.m17473b());
            }
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Float f3 = obj2 != null ? (Float) obj2 : null;
            Intrinsics.m151741g(f3);
            float fFloatValue = f3.floatValue();
            Object obj3 = list.get(1);
            Float f4 = obj3 != null ? (Float) obj3 : null;
            Intrinsics.m151741g(f4);
            return Offset.m17453d(OffsetKt.m17475a(fFloatValue, f4.floatValue()));
        }
    });

    /* JADX INFO: renamed from: u */
    private static final Saver f29784u = SaverKt.m16590a(new Function2<SaverScope, LocaleList, Object>() { // from class: androidx.compose.ui.text.SaversKt$LocaleListSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, LocaleList localeList) {
            List localeList2 = localeList.getLocaleList();
            ArrayList arrayList = new ArrayList(localeList2.size());
            int size = localeList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(SaversKt.m22226y((Locale) localeList2.get(i3), SaversKt.m22216o(Locale.INSTANCE), saverScope));
            }
            return arrayList;
        }
    }, new Function1<Object, LocaleList>() { // from class: androidx.compose.ui.text.SaversKt$LocaleListSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LocaleList invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj2 = list.get(i3);
                Saver saverM22216o = SaversKt.m22216o(Locale.INSTANCE);
                Locale locale = null;
                if ((!Intrinsics.m151739e(obj2, Boolean.FALSE) || (saverM22216o instanceof NonNullValueClassSaver)) && obj2 != null) {
                    locale = (Locale) saverM22216o.mo7504b(obj2);
                }
                Intrinsics.m151741g(locale);
                arrayList.add(locale);
            }
            return new LocaleList(arrayList);
        }
    });

    /* JADX INFO: renamed from: v */
    private static final Saver f29785v = SaverKt.m16590a(new Function2<SaverScope, Locale, Object>() { // from class: androidx.compose.ui.text.SaversKt$LocaleSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, Locale locale) {
            return locale.m23184d();
        }
    }, new Function1<Object, Locale>() { // from class: androidx.compose.ui.text.SaversKt$LocaleSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Locale invoke(Object obj) {
            Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlin.String");
            return new Locale((String) obj);
        }
    });

    /* JADX INFO: renamed from: a */
    private static final NonNullValueClassSaver m22202a(final Function2 function2, final Function1 function1) {
        return new NonNullValueClassSaver<Object, Object>() { // from class: androidx.compose.ui.text.SaversKt$NonNullValueClassSaver$1
            @Override // androidx.compose.runtime.saveable.Saver
            /* JADX INFO: renamed from: a */
            public Object mo7503a(SaverScope saverScope, Object obj) {
                return function2.invoke(saverScope, obj);
            }

            @Override // androidx.compose.runtime.saveable.Saver
            /* JADX INFO: renamed from: b */
            public Object mo7504b(Object value) {
                return function1.invoke(value);
            }
        };
    }

    /* JADX INFO: renamed from: h */
    public static final Saver m22209h() {
        return f29764a;
    }

    /* JADX INFO: renamed from: i */
    public static final Saver m22210i() {
        return f29771h;
    }

    /* JADX INFO: renamed from: j */
    public static final Saver m22211j(Offset.Companion companion) {
        return f29783t;
    }

    /* JADX INFO: renamed from: k */
    public static final Saver m22212k(Color.Companion companion) {
        return f29781r;
    }

    /* JADX INFO: renamed from: l */
    public static final Saver m22213l(Shadow.Companion companion) {
        return f29780q;
    }

    /* JADX INFO: renamed from: m */
    public static final Saver m22214m(TextRange.Companion companion) {
        return f29779p;
    }

    /* JADX INFO: renamed from: n */
    public static final Saver m22215n(FontWeight.Companion companion) {
        return f29777n;
    }

    /* JADX INFO: renamed from: o */
    public static final Saver m22216o(Locale.Companion companion) {
        return f29785v;
    }

    /* JADX INFO: renamed from: p */
    public static final Saver m22217p(LocaleList.Companion companion) {
        return f29784u;
    }

    /* JADX INFO: renamed from: q */
    public static final Saver m22218q(BaselineShift.Companion companion) {
        return f29778o;
    }

    /* JADX INFO: renamed from: r */
    public static final Saver m22219r(TextDecoration.Companion companion) {
        return f29774k;
    }

    /* JADX INFO: renamed from: s */
    public static final Saver m22220s(TextGeometricTransform.Companion companion) {
        return f29775l;
    }

    /* JADX INFO: renamed from: t */
    public static final Saver m22221t(TextIndent.Companion companion) {
        return f29776m;
    }

    /* JADX INFO: renamed from: u */
    public static final Saver m22222u(TextUnit.Companion companion) {
        return f29782s;
    }

    /* JADX INFO: renamed from: v */
    public static final Saver m22223v() {
        return f29772i;
    }

    /* JADX INFO: renamed from: w */
    public static final Saver m22224w() {
        return f29773j;
    }

    /* JADX INFO: renamed from: x */
    public static final Object m22225x(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: y */
    public static final Object m22226y(Object obj, Saver saver, SaverScope saverScope) {
        Object objMo7503a;
        return (obj == null || (objMo7503a = saver.mo7503a(saverScope, obj)) == null) ? Boolean.FALSE : objMo7503a;
    }
}
