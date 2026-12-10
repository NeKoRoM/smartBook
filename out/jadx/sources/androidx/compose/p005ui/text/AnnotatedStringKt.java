package androidx.compose.p005ui.text;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\r\u001a'\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a1\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\f\u001a3\u0010\u000f\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\f\u001a#\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001aK\u0010\u0014\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00122\u0016\u0010\u0013\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a/\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010!\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0000¢\u0006\u0004\b!\u0010\u001c\u001a\u000f\u0010\"\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\"\u0010#\"\u0014\u0010&\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, m150671d2 = {"Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/ui/text/ParagraphStyle;", "defaultParagraphStyle", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "m", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/ParagraphStyle;)Ljava/util/List;", "", "start", TtmlNode.END, "Landroidx/compose/ui/text/SpanStyle;", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/text/AnnotatedString;II)Ljava/util/List;", "j", "", "i", C13832nb.f102296q, "(Landroidx/compose/ui/text/AnnotatedString;II)Landroidx/compose/ui/text/AnnotatedString;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "ranges", "h", "(Ljava/util/List;II)Ljava/util/List;", "baseStart", "baseEnd", "targetStart", "targetEnd", "", "f", "(IIII)Z", "lStart", "lEnd", "rStart", "rEnd", "l", "g", "()Landroidx/compose/ui/text/AnnotatedString;", "a", "Landroidx/compose/ui/text/AnnotatedString;", "EmptyAnnotatedString", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnnotatedStringKt {

    /* JADX INFO: renamed from: a */
    private static final AnnotatedString f29663a = new AnnotatedString("", null, null, 6, null);

    /* JADX INFO: renamed from: f */
    public static final boolean m22029f(int i3, int i4, int i5, int i6) {
        if (i3 > i5 || i6 > i4) {
            return false;
        }
        if (i4 == i6) {
            if ((i5 == i6) != (i3 == i4)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static final AnnotatedString m22030g() {
        return f29663a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final List m22031h(List list, int i3, int i4) {
        if (i3 > i4) {
            throw new IllegalArgumentException(("start (" + i3 + ") should be less than or equal to end (" + i4 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = list.get(i5);
            AnnotatedString.Range range = (AnnotatedString.Range) obj;
            if (m22035l(i3, i4, range.m22022f(), range.m22020d())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList.get(i6);
            arrayList2.add(new AnnotatedString.Range(range2.m22021e(), Math.max(i3, range2.m22022f()) - i3, Math.min(i4, range2.m22020d()) - i3, range2.getTag()));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final List m22032i(AnnotatedString annotatedString, int i3, int i4) {
        List annotations;
        if (i3 == i4 || (annotations = annotatedString.getAnnotations()) == null) {
            return null;
        }
        if (i3 == 0 && i4 >= annotatedString.getText().length()) {
            return annotations;
        }
        ArrayList arrayList = new ArrayList(annotations.size());
        int size = annotations.size();
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = annotations.get(i5);
            AnnotatedString.Range range = (AnnotatedString.Range) obj;
            if (m22035l(i3, i4, range.m22022f(), range.m22020d())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList.get(i6);
            arrayList2.add(new AnnotatedString.Range(range2.m22021e(), RangesKt.m151912m(range2.m22022f(), i3, i4) - i3, RangesKt.m151912m(range2.m22020d(), i3, i4) - i3, range2.getTag()));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final List m22033j(AnnotatedString annotatedString, int i3, int i4) {
        List paragraphStylesOrNull;
        if (i3 == i4 || (paragraphStylesOrNull = annotatedString.getParagraphStylesOrNull()) == null) {
            return null;
        }
        if (i3 == 0 && i4 >= annotatedString.getText().length()) {
            return paragraphStylesOrNull;
        }
        ArrayList arrayList = new ArrayList(paragraphStylesOrNull.size());
        int size = paragraphStylesOrNull.size();
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = paragraphStylesOrNull.get(i5);
            AnnotatedString.Range range = (AnnotatedString.Range) obj;
            if (m22035l(i3, i4, range.m22022f(), range.m22020d())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList.get(i6);
            arrayList2.add(new AnnotatedString.Range(range2.m22021e(), RangesKt.m151912m(range2.m22022f(), i3, i4) - i3, RangesKt.m151912m(range2.m22020d(), i3, i4) - i3));
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final List m22034k(AnnotatedString annotatedString, int i3, int i4) {
        List spanStylesOrNull;
        if (i3 == i4 || (spanStylesOrNull = annotatedString.getSpanStylesOrNull()) == null) {
            return null;
        }
        if (i3 == 0 && i4 >= annotatedString.getText().length()) {
            return spanStylesOrNull;
        }
        ArrayList arrayList = new ArrayList(spanStylesOrNull.size());
        int size = spanStylesOrNull.size();
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = spanStylesOrNull.get(i5);
            AnnotatedString.Range range = (AnnotatedString.Range) obj;
            if (m22035l(i3, i4, range.m22022f(), range.m22020d())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i6 = 0; i6 < size2; i6++) {
            AnnotatedString.Range range2 = (AnnotatedString.Range) arrayList.get(i6);
            arrayList2.add(new AnnotatedString.Range(range2.m22021e(), RangesKt.m151912m(range2.m22022f(), i3, i4) - i3, RangesKt.m151912m(range2.m22020d(), i3, i4) - i3));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m22035l(int i3, int i4, int i5, int i6) {
        return Math.max(i3, i5) < Math.min(i4, i6) || m22029f(i3, i4, i5, i6) || m22029f(i5, i6, i3, i4);
    }

    /* JADX INFO: renamed from: m */
    public static final List m22036m(AnnotatedString annotatedString, ParagraphStyle paragraphStyle) {
        int length = annotatedString.getText().length();
        List paragraphStylesOrNull = annotatedString.getParagraphStylesOrNull();
        if (paragraphStylesOrNull == null) {
            paragraphStylesOrNull = CollectionsKt.m151042n();
        }
        ArrayList arrayList = new ArrayList();
        int size = paragraphStylesOrNull.size();
        int i3 = 0;
        int i4 = 0;
        while (i3 < size) {
            AnnotatedString.Range range = (AnnotatedString.Range) paragraphStylesOrNull.get(i3);
            ParagraphStyle paragraphStyle2 = (ParagraphStyle) range.getItem();
            int start = range.getStart();
            int end = range.getEnd();
            if (start != i4) {
                arrayList.add(new AnnotatedString.Range(paragraphStyle, i4, start));
            }
            arrayList.add(new AnnotatedString.Range(paragraphStyle.m22159l(paragraphStyle2), start, end));
            i3++;
            i4 = end;
        }
        if (i4 != length) {
            arrayList.add(new AnnotatedString.Range(paragraphStyle, i4, length));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new AnnotatedString.Range(paragraphStyle, 0, 0));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final AnnotatedString m22037n(AnnotatedString annotatedString, int i3, int i4) {
        String strSubstring;
        if (i3 != i4) {
            strSubstring = annotatedString.getText().substring(i3, i4);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        } else {
            strSubstring = "";
        }
        return new AnnotatedString(strSubstring, m22034k(annotatedString, i3, i4), null, null, 12, null);
    }
}
