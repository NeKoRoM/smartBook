package org.jetbrains.compose.resources.vector;

import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.graphics.Brush;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.graphics.PathFillType;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.StrokeJoin;
import androidx.compose.p005ui.graphics.TileMode;
import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.p005ui.graphics.vector.VectorKt;
import androidx.compose.p005ui.unit.Density;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.compose.resources.vector.xmldom.Element;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\r\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\f\u001a\u001b\u0010\u000e\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0010\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\f\u001a#\u0010\u0011\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\f\u001a\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0017*\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u00020\u0017*\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u0019\u001a\u0013\u0010\u001c\u001a\u00020\u0017*\u00020\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u0019\u001a\u0013\u0010\u001d\u001a\u00020\u0017*\u00020\u0000H\u0002¢\u0006\u0004\b\u001d\u0010\u0019\u001a%\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f0\u001e*\u00020\u0000H\u0002¢\u0006\u0004\b\"\u0010#\u001a)\u0010%\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!\u0018\u00010\u001f*\u00020\u00002\u0006\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010&\u001a%\u0010)\u001a\u0004\u0018\u00010\u0012*\u00020\u00002\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0012H\u0002¢\u0006\u0004\b)\u0010*\u001a%\u0010+\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0012H\u0002¢\u0006\u0004\b+\u0010,\"\u001e\u00101\u001a\b\u0012\u0004\u0012\u00020.0-*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, m150671d2 = {"Lorg/jetbrains/compose/resources/vector/xmldom/Element;", "Landroidx/compose/ui/unit/Density;", "density", "Landroidx/compose/ui/graphics/vector/ImageVector;", CampaignEx.JSON_KEY_AD_Q, "(Lorg/jetbrains/compose/resources/vector/xmldom/Element;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/vector/ImageVector;", "Landroidx/compose/ui/graphics/vector/ImageVector$Builder;", "builder", "Lorg/jetbrains/compose/resources/vector/BuildContext;", "context", "", TtmlNode.TAG_P, "(Lorg/jetbrains/compose/resources/vector/xmldom/Element;Landroidx/compose/ui/graphics/vector/ImageVector$Builder;Lorg/jetbrains/compose/resources/vector/BuildContext;)V", "o", CampaignEx.JSON_KEY_AD_K, "(Lorg/jetbrains/compose/resources/vector/xmldom/Element;Landroidx/compose/ui/graphics/vector/ImageVector$Builder;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "i", "", "str", "Landroidx/compose/ui/graphics/SolidColor;", "m", "(Ljava/lang/String;)Landroidx/compose/ui/graphics/SolidColor;", "Landroidx/compose/ui/graphics/Brush;", "g", "(Lorg/jetbrains/compose/resources/vector/xmldom/Element;)Landroidx/compose/ui/graphics/Brush;", "h", "j", "l", C13832nb.f102296q, "", "Lkotlin/Pair;", "", "Landroidx/compose/ui/graphics/Color;", "f", "(Lorg/jetbrains/compose/resources/vector/xmldom/Element;)[Lkotlin/Pair;", "defaultOffset", "e", "(Lorg/jetbrains/compose/resources/vector/xmldom/Element;F)Lkotlin/Pair;", "namespace", "name", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lorg/jetbrains/compose/resources/vector/xmldom/Element;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "a", "(Lorg/jetbrains/compose/resources/vector/xmldom/Element;Ljava/lang/String;Ljava/lang/String;)Lorg/jetbrains/compose/resources/vector/xmldom/Element;", "Lkotlin/sequences/Sequence;", "Lorg/jetbrains/compose/resources/vector/xmldom/Node;", "c", "(Lorg/jetbrains/compose/resources/vector/xmldom/Element;)Lkotlin/sequences/Sequence;", "childrenSequence", "library_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class XmlVectorParserKt {
    /* JADX INFO: renamed from: a */
    private static final Element m163777a(Element element, String str, String str2) {
        Object next;
        String strMo163802d = element.mo163802d(str);
        Sequence sequenceR = SequencesKt.m157815r(m163779c(element), new Function1<Object, Boolean>() { // from class: org.jetbrains.compose.resources.vector.XmlVectorParserKt$apptAttr$$inlined$filterIsInstance$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(obj instanceof Element);
            }
        });
        Intrinsics.m151742h(sequenceR, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        Iterator f180295a = sequenceR.getF180295a();
        while (f180295a.hasNext()) {
            next = f180295a.next();
            Element element2 = (Element) next;
            if (Intrinsics.m151739e(element2.mo163803e(), "http://schemas.android.com/aapt") && Intrinsics.m151739e(element2.mo163804f(), "attr")) {
                if (Intrinsics.m151739e(element2.mo163799a("name"), strMo163802d + StringUtils.PROCESS_POSTFIX_DELIMITER + str2)) {
                    return (Element) next;
                }
            }
        }
        next = null;
        return (Element) next;
    }

    /* JADX INFO: renamed from: b */
    private static final String m163778b(Element element, String str, String str2) {
        String strMo163800c = element.mo163800c(str, str2);
        if (StringsKt.m158041n0(strMo163800c)) {
            return null;
        }
        return strMo163800c;
    }

    /* JADX INFO: renamed from: c */
    private static final Sequence m163779c(Element element) {
        return SequencesKt.m157778b(new XmlVectorParserKt$childrenSequence$1(element, null));
    }

    /* JADX INFO: renamed from: d */
    private static final void m163780d(Element element, ImageVector.Builder builder, BuildContext buildContext) {
        String strM163778b = m163778b(element, "http://schemas.android.com/apk/res/android", "name");
        if (strM163778b == null) {
            strM163778b = "";
        }
        builder.m18831a((254 & 1) != 0 ? "" : strM163778b, (254 & 2) != 0 ? 0.0f : 0.0f, (254 & 4) != 0 ? 0.0f : 0.0f, (254 & 8) != 0 ? 0.0f : 0.0f, (254 & 16) != 0 ? 1.0f : 0.0f, (254 & 32) == 0 ? 0.0f : 1.0f, (254 & 64) != 0 ? 0.0f : 0.0f, (254 & 128) == 0 ? 0.0f : 0.0f, (254 & 256) != 0 ? VectorKt.m19017e() : VectorKt.m19013a(m163778b(element, "http://schemas.android.com/apk/res/android", "pathData")));
        buildContext.getCurrentGroups().add(BuildContext.Group.Virtual);
    }

    /* JADX INFO: renamed from: e */
    private static final Pair m163781e(Element element, float f3) {
        String strM163778b = m163778b(element, "http://schemas.android.com/apk/res/android", "offset");
        if (strM163778b != null) {
            f3 = Float.parseFloat(strM163778b);
        }
        String strM163778b2 = m163778b(element, "http://schemas.android.com/apk/res/android", "color");
        if (strM163778b2 == null) {
            return null;
        }
        return TuplesKt.m150704a(Float.valueOf(f3), Color.m17822h(ColorKt.m17848b(ValueParsersKt.m163771a(strM163778b2))));
    }

    /* JADX INFO: renamed from: f */
    private static final Pair[] m163782f(Element element) {
        Sequence sequenceR = SequencesKt.m157815r(m163779c(element), new Function1<Object, Boolean>() { // from class: org.jetbrains.compose.resources.vector.XmlVectorParserKt$parseColorStops$$inlined$filterIsInstance$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(obj instanceof Element);
            }
        });
        Intrinsics.m151742h(sequenceR, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        List listO = SequencesKt.m157807O(SequencesKt.m157815r(sequenceR, new Function1<Element, Boolean>() { // from class: org.jetbrains.compose.resources.vector.XmlVectorParserKt$parseColorStops$items$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Element it) {
                Intrinsics.m151744j(it, "it");
                return Boolean.valueOf(Intrinsics.m151739e(it.mo163801b(), "item"));
            }
        }));
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        for (Object obj : listO) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            Pair pairM163781e = m163781e((Element) obj, i3 / RangesKt.m151903d(CollectionsKt.m151044p(listO), 1));
            if (pairM163781e != null) {
                arrayList.add(pairM163781e);
            }
            i3 = i4;
        }
        if (arrayList.isEmpty()) {
            String strM163778b = m163778b(element, "http://schemas.android.com/apk/res/android", "startColor");
            Integer numValueOf = strM163778b != null ? Integer.valueOf(ValueParsersKt.m163771a(strM163778b)) : null;
            String strM163778b2 = m163778b(element, "http://schemas.android.com/apk/res/android", "centerColor");
            Integer numValueOf2 = strM163778b2 != null ? Integer.valueOf(ValueParsersKt.m163771a(strM163778b2)) : null;
            String strM163778b3 = m163778b(element, "http://schemas.android.com/apk/res/android", "endColor");
            Integer numValueOf3 = strM163778b3 != null ? Integer.valueOf(ValueParsersKt.m163771a(strM163778b3)) : null;
            if (numValueOf != null) {
                arrayList.add(TuplesKt.m150704a(Float.valueOf(0.0f), Color.m17822h(ColorKt.m17848b(numValueOf.intValue()))));
            }
            if (numValueOf2 != null) {
                arrayList.add(TuplesKt.m150704a(Float.valueOf(0.5f), Color.m17822h(ColorKt.m17848b(numValueOf2.intValue()))));
            }
            if (numValueOf3 != null) {
                arrayList.add(TuplesKt.m150704a(Float.valueOf(1.0f), Color.m17822h(ColorKt.m17848b(numValueOf3.intValue()))));
            }
        }
        return (Pair[]) arrayList.toArray(new Pair[0]);
    }

    /* JADX INFO: renamed from: g */
    private static final Brush m163783g(Element element) {
        Object next;
        Sequence sequenceR = SequencesKt.m157815r(m163779c(element), new Function1<Object, Boolean>() { // from class: org.jetbrains.compose.resources.vector.XmlVectorParserKt$parseElementBrush$$inlined$filterIsInstance$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(obj instanceof Element);
            }
        });
        Intrinsics.m151742h(sequenceR, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        Iterator f180295a = sequenceR.getF180295a();
        do {
            if (!f180295a.hasNext()) {
                next = null;
                break;
            }
            next = f180295a.next();
        } while (!Intrinsics.m151739e(((Element) next).mo163801b(), "gradient"));
        Element element2 = (Element) next;
        if (element2 != null) {
            return m163784h(element2);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private static final Brush m163784h(Element element) {
        String strM163778b = m163778b(element, "http://schemas.android.com/apk/res/android", "type");
        if (strM163778b != null) {
            int iHashCode = strM163778b.hashCode();
            if (iHashCode != -1102672091) {
                if (iHashCode != -938579425) {
                    if (iHashCode == 109850348 && strM163778b.equals("sweep")) {
                        return m163790n(element);
                    }
                } else if (strM163778b.equals("radial")) {
                    return m163788l(element);
                }
            } else if (strM163778b.equals("linear")) {
                return m163786j(element);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private static final void m163785i(Element element, ImageVector.Builder builder, BuildContext buildContext) {
        BuildContext.Group group;
        String strM163778b = m163778b(element, "http://schemas.android.com/apk/res/android", "name");
        if (strM163778b == null) {
            strM163778b = "";
        }
        String str = strM163778b;
        String strM163778b2 = m163778b(element, "http://schemas.android.com/apk/res/android", "rotation");
        float f3 = strM163778b2 != null ? Float.parseFloat(strM163778b2) : 0.0f;
        String strM163778b3 = m163778b(element, "http://schemas.android.com/apk/res/android", "pivotX");
        float f4 = strM163778b3 != null ? Float.parseFloat(strM163778b3) : 0.0f;
        String strM163778b4 = m163778b(element, "http://schemas.android.com/apk/res/android", "pivotY");
        float f5 = strM163778b4 != null ? Float.parseFloat(strM163778b4) : 0.0f;
        String strM163778b5 = m163778b(element, "http://schemas.android.com/apk/res/android", "scaleX");
        float f6 = strM163778b5 != null ? Float.parseFloat(strM163778b5) : 1.0f;
        String strM163778b6 = m163778b(element, "http://schemas.android.com/apk/res/android", "scaleY");
        float f7 = strM163778b6 != null ? Float.parseFloat(strM163778b6) : 1.0f;
        String strM163778b7 = m163778b(element, "http://schemas.android.com/apk/res/android", "translateX");
        float f8 = strM163778b7 != null ? Float.parseFloat(strM163778b7) : 0.0f;
        String strM163778b8 = m163778b(element, "http://schemas.android.com/apk/res/android", "translateY");
        builder.m18831a(str, f3, f4, f5, f6, f7, f8, strM163778b8 != null ? Float.parseFloat(strM163778b8) : 0.0f, VectorKt.m19017e());
        buildContext.getCurrentGroups().add(BuildContext.Group.Real);
        m163792p(element, builder, buildContext);
        do {
            group = (BuildContext.Group) CollectionsKt.m151072Q(buildContext.getCurrentGroups());
            builder.m18834g();
        } while (group == BuildContext.Group.Virtual);
    }

    /* JADX INFO: renamed from: j */
    private static final Brush m163786j(Element element) {
        Brush.Companion companion = Brush.INSTANCE;
        Pair[] pairArrM163782f = m163782f(element);
        Pair[] pairArr = (Pair[]) Arrays.copyOf(pairArrM163782f, pairArrM163782f.length);
        String strM163778b = m163778b(element, "http://schemas.android.com/apk/res/android", "startX");
        float f3 = strM163778b != null ? Float.parseFloat(strM163778b) : 0.0f;
        String strM163778b2 = m163778b(element, "http://schemas.android.com/apk/res/android", "startY");
        long jM17475a = OffsetKt.m17475a(f3, strM163778b2 != null ? Float.parseFloat(strM163778b2) : 0.0f);
        String strM163778b3 = m163778b(element, "http://schemas.android.com/apk/res/android", "endX");
        float f4 = strM163778b3 != null ? Float.parseFloat(strM163778b3) : 0.0f;
        String strM163778b4 = m163778b(element, "http://schemas.android.com/apk/res/android", "endY");
        long jM17475a2 = OffsetKt.m17475a(f4, strM163778b4 != null ? Float.parseFloat(strM163778b4) : 0.0f);
        String strM163778b5 = m163778b(element, "http://schemas.android.com/apk/res/android", "tileMode");
        return companion.m17795a(pairArr, jM17475a, jM17475a2, strM163778b5 != null ? ValueParsersKt.m163776f(strM163778b5) : TileMode.INSTANCE.m18202a());
    }

    /* JADX INFO: renamed from: k */
    private static final void m163787k(Element element, ImageVector.Builder builder) {
        Brush brushM163783g;
        Brush brushM163783g2;
        SolidColor solidColorM163789m;
        List listM19013a = VectorKt.m19013a(m163778b(element, "http://schemas.android.com/apk/res/android", "pathData"));
        String strM163778b = m163778b(element, "http://schemas.android.com/apk/res/android", "fillType");
        int iM163773c = strM163778b != null ? ValueParsersKt.m163773c(strM163778b) : PathFillType.INSTANCE.m18050b();
        String strM163778b2 = m163778b(element, "http://schemas.android.com/apk/res/android", "name");
        if (strM163778b2 == null) {
            strM163778b2 = "";
        }
        String str = strM163778b2;
        String strM163778b3 = m163778b(element, "http://schemas.android.com/apk/res/android", "fillColor");
        if (strM163778b3 == null || (solidColorM163789m = m163789m(strM163778b3)) == null) {
            Element elementM163777a = m163777a(element, "http://schemas.android.com/apk/res/android", "fillColor");
            brushM163783g = elementM163777a != null ? m163783g(elementM163777a) : null;
        } else {
            brushM163783g = solidColorM163789m;
        }
        String strM163778b4 = m163778b(element, "http://schemas.android.com/apk/res/android", "fillAlpha");
        float f3 = strM163778b4 != null ? Float.parseFloat(strM163778b4) : 1.0f;
        String strM163778b5 = m163778b(element, "http://schemas.android.com/apk/res/android", "strokeColor");
        if (strM163778b5 == null || (brushM163783g2 = m163789m(strM163778b5)) == null) {
            Element elementM163777a2 = m163777a(element, "http://schemas.android.com/apk/res/android", "strokeColor");
            brushM163783g2 = elementM163777a2 != null ? m163783g(elementM163777a2) : null;
        }
        String strM163778b6 = m163778b(element, "http://schemas.android.com/apk/res/android", "strokeAlpha");
        float f4 = strM163778b6 != null ? Float.parseFloat(strM163778b6) : 1.0f;
        String strM163778b7 = m163778b(element, "http://schemas.android.com/apk/res/android", "strokeWidth");
        float f5 = strM163778b7 != null ? Float.parseFloat(strM163778b7) : 1.0f;
        String strM163778b8 = m163778b(element, "http://schemas.android.com/apk/res/android", "strokeLineCap");
        int iM163774d = strM163778b8 != null ? ValueParsersKt.m163774d(strM163778b8) : StrokeCap.INSTANCE.m18176a();
        String strM163778b9 = m163778b(element, "http://schemas.android.com/apk/res/android", "strokeLineJoin");
        int iM163775e = strM163778b9 != null ? ValueParsersKt.m163775e(strM163778b9) : StrokeJoin.INSTANCE.m18190b();
        String strM163778b10 = m163778b(element, "http://schemas.android.com/apk/res/android", "strokeMiterLimit");
        float f6 = strM163778b10 != null ? Float.parseFloat(strM163778b10) : 1.0f;
        String strM163778b11 = m163778b(element, "http://schemas.android.com/apk/res/android", "trimPathStart");
        float f7 = strM163778b11 != null ? Float.parseFloat(strM163778b11) : 0.0f;
        String strM163778b12 = m163778b(element, "http://schemas.android.com/apk/res/android", "trimPathEnd");
        float f8 = strM163778b12 != null ? Float.parseFloat(strM163778b12) : 1.0f;
        String strM163778b13 = m163778b(element, "http://schemas.android.com/apk/res/android", "trimPathOffset");
        builder.m18832c(listM19013a, iM163773c, str, brushM163783g, f3, brushM163783g2, f4, f5, iM163774d, iM163775e, f6, f7, f8, strM163778b13 != null ? Float.parseFloat(strM163778b13) : 0.0f);
    }

    /* JADX INFO: renamed from: l */
    private static final Brush m163788l(Element element) {
        Brush.Companion companion = Brush.INSTANCE;
        Pair[] pairArrM163782f = m163782f(element);
        Pair[] pairArr = (Pair[]) Arrays.copyOf(pairArrM163782f, pairArrM163782f.length);
        String strM163778b = m163778b(element, "http://schemas.android.com/apk/res/android", "centerX");
        float f3 = strM163778b != null ? Float.parseFloat(strM163778b) : 0.0f;
        String strM163778b2 = m163778b(element, "http://schemas.android.com/apk/res/android", "centerY");
        long jM17475a = OffsetKt.m17475a(f3, strM163778b2 != null ? Float.parseFloat(strM163778b2) : 0.0f);
        String strM163778b3 = m163778b(element, "http://schemas.android.com/apk/res/android", "gradientRadius");
        float f4 = strM163778b3 != null ? Float.parseFloat(strM163778b3) : 0.0f;
        String strM163778b4 = m163778b(element, "http://schemas.android.com/apk/res/android", "tileMode");
        return companion.m17796b(pairArr, jM17475a, f4, strM163778b4 != null ? ValueParsersKt.m163776f(strM163778b4) : TileMode.INSTANCE.m18202a());
    }

    /* JADX INFO: renamed from: m */
    private static final SolidColor m163789m(String str) {
        return new SolidColor(ColorKt.m17848b(ValueParsersKt.m163771a(str)), null);
    }

    /* JADX INFO: renamed from: n */
    private static final Brush m163790n(Element element) {
        Brush.Companion companion = Brush.INSTANCE;
        Pair[] pairArrM163782f = m163782f(element);
        Pair[] pairArr = (Pair[]) Arrays.copyOf(pairArrM163782f, pairArrM163782f.length);
        String strM163778b = m163778b(element, "http://schemas.android.com/apk/res/android", "centerX");
        float f3 = strM163778b != null ? Float.parseFloat(strM163778b) : 0.0f;
        String strM163778b2 = m163778b(element, "http://schemas.android.com/apk/res/android", "centerY");
        return companion.m17797c(pairArr, OffsetKt.m17475a(f3, strM163778b2 != null ? Float.parseFloat(strM163778b2) : 0.0f));
    }

    /* JADX INFO: renamed from: o */
    private static final void m163791o(Element element, ImageVector.Builder builder, BuildContext buildContext) {
        String strMo163801b = element.mo163801b();
        int iHashCode = strMo163801b.hashCode();
        if (iHashCode == -1649314686) {
            if (strMo163801b.equals("clip-path")) {
                m163780d(element, builder, buildContext);
            }
        } else if (iHashCode == 3433509) {
            if (strMo163801b.equals("path")) {
                m163787k(element, builder);
            }
        } else if (iHashCode == 98629247 && strMo163801b.equals("group")) {
            m163785i(element, builder, buildContext);
        }
    }

    /* JADX INFO: renamed from: p */
    private static final void m163792p(Element element, ImageVector.Builder builder, BuildContext buildContext) {
        Sequence sequenceR = SequencesKt.m157815r(m163779c(element), new Function1<Object, Boolean>() { // from class: org.jetbrains.compose.resources.vector.XmlVectorParserKt$parseVectorNodes$$inlined$filterIsInstance$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(obj instanceof Element);
            }
        });
        Intrinsics.m151742h(sequenceR, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        Iterator f180295a = sequenceR.getF180295a();
        while (f180295a.hasNext()) {
            m163791o((Element) f180295a.next(), builder, buildContext);
        }
    }

    /* JADX INFO: renamed from: q */
    public static final ImageVector m163793q(Element element, Density density) {
        Intrinsics.m151744j(element, "<this>");
        Intrinsics.m151744j(density, "density");
        BuildContext buildContext = new BuildContext();
        float fM163772b = ValueParsersKt.m163772b(m163778b(element, "http://schemas.android.com/apk/res/android", "width"), density);
        float fM163772b2 = ValueParsersKt.m163772b(m163778b(element, "http://schemas.android.com/apk/res/android", "height"), density);
        String strM163778b = m163778b(element, "http://schemas.android.com/apk/res/android", "viewportWidth");
        float f3 = strM163778b != null ? Float.parseFloat(strM163778b) : 0.0f;
        String strM163778b2 = m163778b(element, "http://schemas.android.com/apk/res/android", "viewportHeight");
        ImageVector.Builder builder = new ImageVector.Builder(null, fM163772b, fM163772b2, f3, strM163778b2 != null ? Float.parseFloat(strM163778b2) : 0.0f, 0L, 0, false, 225, null);
        m163792p(element, builder, buildContext);
        return builder.m18833f();
    }
}
