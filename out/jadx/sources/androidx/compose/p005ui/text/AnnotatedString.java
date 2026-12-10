package androidx.compose.p005ui.text;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.Saver;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 B2\u00020\u0001:\u0003EFGB[\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0005\u0018\u00010\u0004\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0005\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rB=\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u0004¢\u0006\u0004\b\f\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b\u001f\u0010 J1\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u00042\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011¢\u0006\u0004\b$\u0010%J%\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011¢\u0006\u0004\b'\u0010(J)\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u00050\u00042\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011¢\u0006\u0004\b*\u0010+J+\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u00050\u00042\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011H\u0007¢\u0006\u0004\b-\u0010+J)\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\u00050\u00042\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011¢\u0006\u0004\b/\u0010+J\u001d\u00100\u001a\u00020&2\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0011¢\u0006\u0004\b0\u00101J\u001a\u00102\u001a\u00020&2\b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0011H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0002H\u0016¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u0000¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u00107R(\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R(\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0005\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u0010>\u001a\u0004\bA\u0010@R*\u0010\u000b\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0005\u0018\u00010\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010>\u001a\u0004\b:\u0010@R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048F¢\u0006\u0006\u001a\u0004\bB\u0010@R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00048F¢\u0006\u0006\u001a\u0004\bC\u0010@R\u0014\u0010D\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u00105\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006H"}, m150671d2 = {"Landroidx/compose/ui/text/AnnotatedString;", "", "", "text", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "spanStylesOrNull", "Landroidx/compose/ui/text/ParagraphStyle;", "paragraphStylesOrNull", "", "annotations", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "spanStyles", "paragraphStyles", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", "index", "", "a", "(I)C", "startIndex", "endIndex", CampaignEx.JSON_KEY_AD_Q, "(II)Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/ui/text/TextRange;", "range", "r", "(J)Landroidx/compose/ui/text/AnnotatedString;", "other", TtmlNode.TAG_P, "(Landroidx/compose/ui/text/AnnotatedString;)Landroidx/compose/ui/text/AnnotatedString;", "tag", "start", TtmlNode.END, "i", "(Ljava/lang/String;II)Ljava/util/List;", "", "o", "(Ljava/lang/String;II)Z", "Landroidx/compose/ui/text/TtsAnnotation;", CampaignEx.JSON_KEY_AD_K, "(II)Ljava/util/List;", "Landroidx/compose/ui/text/UrlAnnotation;", "l", "Landroidx/compose/ui/text/LinkAnnotation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, C13832nb.f102296q, "(II)Z", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "m", "(Landroidx/compose/ui/text/AnnotatedString;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "j", "c", "Ljava/util/List;", "h", "()Ljava/util/List;", "f", "g", "e", "length", "Builder", "Companion", Command.HTTP_HEADER_RANGE, "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnnotatedString implements CharSequence {

    /* JADX INFO: renamed from: h */
    private static final Saver f29645h = SaversKt.m22209h();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String text;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List spanStylesOrNull;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List paragraphStylesOrNull;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final List annotations;

    /* JADX INFO: loaded from: classes2.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u00010B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0013\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\tJ%\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010!\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010$R\u0018\u0010\b\u001a\u00060%j\u0002`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010'R \u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010*R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010*R\"\u0010.\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020-0)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010*R\"\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020-0)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010*¨\u00061"}, m150671d2 = {"Landroidx/compose/ui/text/AnnotatedString$Builder;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "", "capacity", "<init>", "(I)V", "Landroidx/compose/ui/text/AnnotatedString;", "text", "(Landroidx/compose/ui/text/AnnotatedString;)V", "", "", "h", "(Ljava/lang/String;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/CharSequence;)Landroidx/compose/ui/text/AnnotatedString$Builder;", "start", TtmlNode.END, "e", "(Ljava/lang/CharSequence;II)Landroidx/compose/ui/text/AnnotatedString$Builder;", "", "char", "c", "(C)Landroidx/compose/ui/text/AnnotatedString$Builder;", "f", "g", "(Landroidx/compose/ui/text/AnnotatedString;II)V", "Landroidx/compose/ui/text/SpanStyle;", TtmlNode.TAG_STYLE, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/SpanStyle;II)V", "Landroidx/compose/ui/text/ParagraphStyle;", "a", "(Landroidx/compose/ui/text/ParagraphStyle;II)V", "i", "()Landroidx/compose/ui/text/AnnotatedString;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "", "Landroidx/compose/ui/text/AnnotatedString$Builder$MutableRange;", "Ljava/util/List;", "spanStyles", "paragraphStyles", "", "annotations", "styleStack", "MutableRange", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Builder implements Appendable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final StringBuilder text;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final List spanStyles;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final List paragraphStyles;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final List annotations;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final List styleStack;

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B+\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0010¨\u0006$"}, m150671d2 = {"Landroidx/compose/ui/text/AnnotatedString$Builder$MutableRange;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "item", "", "start", TtmlNode.END, "", "tag", "<init>", "(Ljava/lang/Object;IILjava/lang/String;)V", "defaultEnd", "Landroidx/compose/ui/text/AnnotatedString$Range;", "a", "(I)Landroidx/compose/ui/text/AnnotatedString$Range;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "getItem", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getStart", "c", "getEnd", "setEnd", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "getTag", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        @SourceDebugExtension
        private static final /* data */ class MutableRange<T> {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final Object item;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final int start;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            private int end;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            private final String tag;

            public MutableRange(Object obj, int i3, int i4, String str) {
                this.item = obj;
                this.start = i3;
                this.end = i4;
                this.tag = str;
            }

            public /* synthetic */ MutableRange(Object obj, int i3, int i4, String str, int i5, DefaultConstructorMarker defaultConstructorMarker) {
                this(obj, i3, (i5 & 4) != 0 ? Integer.MIN_VALUE : i4, (i5 & 8) != 0 ? "" : str);
            }

            /* JADX INFO: renamed from: a */
            public final Range m22016a(int defaultEnd) {
                int i3 = this.end;
                if (i3 != Integer.MIN_VALUE) {
                    defaultEnd = i3;
                }
                if (defaultEnd != Integer.MIN_VALUE) {
                    return new Range(this.item, this.start, defaultEnd, this.tag);
                }
                throw new IllegalStateException("Item.end should be set first");
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MutableRange)) {
                    return false;
                }
                MutableRange mutableRange = (MutableRange) other;
                return Intrinsics.m151739e(this.item, mutableRange.item) && this.start == mutableRange.start && this.end == mutableRange.end && Intrinsics.m151739e(this.tag, mutableRange.tag);
            }

            public int hashCode() {
                Object obj = this.item;
                return ((((((obj == null ? 0 : obj.hashCode()) * 31) + this.start) * 31) + this.end) * 31) + this.tag.hashCode();
            }

            public String toString() {
                return "MutableRange(item=" + this.item + ", start=" + this.start + ", end=" + this.end + ", tag=" + this.tag + ')';
            }
        }

        public Builder(int i3) {
            this.text = new StringBuilder(i3);
            this.spanStyles = new ArrayList();
            this.paragraphStyles = new ArrayList();
            this.annotations = new ArrayList();
            this.styleStack = new ArrayList();
        }

        public /* synthetic */ Builder(int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 16 : i3);
        }

        public Builder(AnnotatedString annotatedString) {
            this(0, 1, null);
            m22012f(annotatedString);
        }

        /* JADX INFO: renamed from: a */
        public final void m22007a(ParagraphStyle style, int start, int end) {
            this.paragraphStyles.add(new MutableRange(style, start, end, null, 8, null));
        }

        /* JADX INFO: renamed from: b */
        public final void m22008b(SpanStyle style, int start, int end) {
            this.spanStyles.add(new MutableRange(style, start, end, null, 8, null));
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Builder append(char c3) {
            this.text.append(c3);
            return this;
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Builder append(CharSequence text) {
            if (text instanceof AnnotatedString) {
                m22012f((AnnotatedString) text);
            } else {
                this.text.append(text);
            }
            return this;
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Builder append(CharSequence text, int start, int end) {
            if (text instanceof AnnotatedString) {
                m22013g((AnnotatedString) text, start, end);
            } else {
                this.text.append(text, start, end);
            }
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final void m22012f(AnnotatedString text) {
            int length = this.text.length();
            this.text.append(text.getText());
            List spanStylesOrNull = text.getSpanStylesOrNull();
            if (spanStylesOrNull != null) {
                int size = spanStylesOrNull.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Range range = (Range) spanStylesOrNull.get(i3);
                    m22008b((SpanStyle) range.m22021e(), range.m22022f() + length, range.m22020d() + length);
                }
            }
            List paragraphStylesOrNull = text.getParagraphStylesOrNull();
            if (paragraphStylesOrNull != null) {
                int size2 = paragraphStylesOrNull.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Range range2 = (Range) paragraphStylesOrNull.get(i4);
                    m22007a((ParagraphStyle) range2.m22021e(), range2.m22022f() + length, range2.m22020d() + length);
                }
            }
            List annotations = text.getAnnotations();
            if (annotations != null) {
                int size3 = annotations.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    Range range3 = (Range) annotations.get(i5);
                    this.annotations.add(new MutableRange(range3.m22021e(), range3.m22022f() + length, range3.m22020d() + length, range3.getTag()));
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m22013g(AnnotatedString text, int start, int end) {
            int length = this.text.length();
            this.text.append((CharSequence) text.getText(), start, end);
            List listM22034k = AnnotatedStringKt.m22034k(text, start, end);
            if (listM22034k != null) {
                int size = listM22034k.size();
                for (int i3 = 0; i3 < size; i3++) {
                    Range range = (Range) listM22034k.get(i3);
                    m22008b((SpanStyle) range.m22021e(), range.m22022f() + length, range.m22020d() + length);
                }
            }
            List listM22033j = AnnotatedStringKt.m22033j(text, start, end);
            if (listM22033j != null) {
                int size2 = listM22033j.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    Range range2 = (Range) listM22033j.get(i4);
                    m22007a((ParagraphStyle) range2.m22021e(), range2.m22022f() + length, range2.m22020d() + length);
                }
            }
            List listM22032i = AnnotatedStringKt.m22032i(text, start, end);
            if (listM22032i != null) {
                int size3 = listM22032i.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    Range range3 = (Range) listM22032i.get(i5);
                    this.annotations.add(new MutableRange(range3.m22021e(), range3.m22022f() + length, range3.m22020d() + length, range3.getTag()));
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m22014h(String text) {
            this.text.append(text);
        }

        /* JADX INFO: renamed from: i */
        public final AnnotatedString m22015i() {
            String string = this.text.toString();
            List list = this.spanStyles;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(((MutableRange) list.get(i3)).m22016a(this.text.length()));
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            List list2 = this.paragraphStyles;
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                arrayList2.add(((MutableRange) list2.get(i4)).m22016a(this.text.length()));
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            List list3 = this.annotations;
            ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            for (int i5 = 0; i5 < size3; i5++) {
                arrayList3.add(((MutableRange) list3.get(i5)).m22016a(this.text.length()));
            }
            return new AnnotatedString(string, arrayList, arrayList2, arrayList3.isEmpty() ? null : arrayList3);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000fJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/ui/text/AnnotatedString$Range;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "item", "", "start", TtmlNode.END, "", "tag", "<init>", "(Ljava/lang/Object;IILjava/lang/String;)V", "(Ljava/lang/Object;II)V", "a", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "c", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "e", "I", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "g", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @Immutable
    @SourceDebugExtension
    public static final /* data */ class Range<T> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Object item;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final int start;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final int end;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final String tag;

        public Range(Object obj, int i3, int i4) {
            this(obj, i3, i4, "");
        }

        public Range(Object obj, int i3, int i4, String str) {
            this.item = obj;
            this.start = i3;
            this.end = i4;
            this.tag = str;
            if (i3 > i4) {
                throw new IllegalArgumentException("Reversed range is not supported");
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Object getItem() {
            return this.item;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        /* JADX INFO: renamed from: d */
        public final int m22020d() {
            return this.end;
        }

        /* JADX INFO: renamed from: e */
        public final Object m22021e() {
            return this.item;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Range)) {
                return false;
            }
            Range range = (Range) other;
            return Intrinsics.m151739e(this.item, range.item) && this.start == range.start && this.end == range.end && Intrinsics.m151739e(this.tag, range.tag);
        }

        /* JADX INFO: renamed from: f */
        public final int m22022f() {
            return this.start;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public int hashCode() {
            Object obj = this.item;
            return ((((((obj == null ? 0 : obj.hashCode()) * 31) + this.start) * 31) + this.end) * 31) + this.tag.hashCode();
        }

        public String toString() {
            return "Range(item=" + this.item + ", start=" + this.start + ", end=" + this.end + ", tag=" + this.tag + ')';
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnnotatedString(String str, List list, List list2) {
        List list3 = list;
        List list4 = list2;
        this(str, list3.isEmpty() ? null : list3, list4.isEmpty() ? null : list4, null);
    }

    public /* synthetic */ AnnotatedString(String str, List list, List list2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? CollectionsKt.m151042n() : list, (i3 & 4) != 0 ? CollectionsKt.m151042n() : list2);
    }

    public AnnotatedString(String str, List list, List list2, List list3) {
        List listD1;
        this.text = str;
        this.spanStylesOrNull = list;
        this.paragraphStylesOrNull = list2;
        this.annotations = list3;
        if (list2 == null || (listD1 = CollectionsKt.m151116d1(list2, new Comparator() { // from class: androidx.compose.ui.text.AnnotatedString$special$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ComparisonsKt.m151394d(Integer.valueOf(((AnnotatedString.Range) obj).m22022f()), Integer.valueOf(((AnnotatedString.Range) obj2).m22022f()));
            }
        })) == null) {
            return;
        }
        int size = listD1.size();
        int iM22020d = -1;
        for (int i3 = 0; i3 < size; i3++) {
            Range range = (Range) listD1.get(i3);
            if (range.m22022f() < iM22020d) {
                throw new IllegalArgumentException("ParagraphStyle should not overlap");
            }
            if (range.m22020d() > this.text.length()) {
                throw new IllegalArgumentException(("ParagraphStyle range [" + range.m22022f() + ", " + range.m22020d() + ") is out of boundary").toString());
            }
            iM22020d = range.m22020d();
        }
    }

    public /* synthetic */ AnnotatedString(String str, List list, List list2, List list3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : list, (i3 & 4) != 0 ? null : list2, (i3 & 8) != 0 ? null : list3);
    }

    /* JADX INFO: renamed from: a */
    public char m21989a(int index) {
        return this.text.charAt(index);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getAnnotations() {
        return this.annotations;
    }

    /* JADX INFO: renamed from: c */
    public int m21991c() {
        return this.text.length();
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i3) {
        return m21989a(i3);
    }

    /* JADX INFO: renamed from: d */
    public final List m21992d(int start, int end) {
        List listN;
        List list = this.annotations;
        if (list != null) {
            listN = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = list.get(i3);
                Range range = (Range) obj;
                if ((range.m22021e() instanceof LinkAnnotation) && AnnotatedStringKt.m22035l(start, end, range.m22022f(), range.m22020d())) {
                    listN.add(obj);
                }
            }
        } else {
            listN = CollectionsKt.m151042n();
        }
        Intrinsics.m151742h(listN, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>");
        return listN;
    }

    /* JADX INFO: renamed from: e */
    public final List m21993e() {
        List list = this.paragraphStylesOrNull;
        return list == null ? CollectionsKt.m151042n() : list;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnnotatedString)) {
            return false;
        }
        AnnotatedString annotatedString = (AnnotatedString) other;
        return Intrinsics.m151739e(this.text, annotatedString.text) && Intrinsics.m151739e(this.spanStylesOrNull, annotatedString.spanStylesOrNull) && Intrinsics.m151739e(this.paragraphStylesOrNull, annotatedString.paragraphStylesOrNull) && Intrinsics.m151739e(this.annotations, annotatedString.annotations);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getParagraphStylesOrNull() {
        return this.paragraphStylesOrNull;
    }

    /* JADX INFO: renamed from: g */
    public final List m21995g() {
        List list = this.spanStylesOrNull;
        return list == null ? CollectionsKt.m151042n() : list;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final List getSpanStylesOrNull() {
        return this.spanStylesOrNull;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        List list = this.spanStylesOrNull;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.paragraphStylesOrNull;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.annotations;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i */
    public final List m21997i(String tag, int start, int end) {
        List listN;
        List list = this.annotations;
        if (list != null) {
            listN = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = list.get(i3);
                Range range = (Range) obj;
                if ((range.m22021e() instanceof String) && Intrinsics.m151739e(tag, range.getTag()) && AnnotatedStringKt.m22035l(start, end, range.m22022f(), range.m22020d())) {
                    listN.add(obj);
                }
            }
        } else {
            listN = CollectionsKt.m151042n();
        }
        Intrinsics.m151742h(listN, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.String>>");
        return listN;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: k */
    public final List m21999k(int start, int end) {
        List listN;
        List list = this.annotations;
        if (list != null) {
            listN = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = list.get(i3);
                Range range = (Range) obj;
                if ((range.m22021e() instanceof TtsAnnotation) && AnnotatedStringKt.m22035l(start, end, range.m22022f(), range.m22020d())) {
                    listN.add(obj);
                }
            }
        } else {
            listN = CollectionsKt.m151042n();
        }
        Intrinsics.m151742h(listN, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
        return listN;
    }

    /* JADX INFO: renamed from: l */
    public final List m22000l(int start, int end) {
        List listN;
        List list = this.annotations;
        if (list != null) {
            listN = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = list.get(i3);
                Range range = (Range) obj;
                if ((range.m22021e() instanceof UrlAnnotation) && AnnotatedStringKt.m22035l(start, end, range.m22022f(), range.m22020d())) {
                    listN.add(obj);
                }
            }
        } else {
            listN = CollectionsKt.m151042n();
        }
        Intrinsics.m151742h(listN, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
        return listN;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return m21991c();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m22001m(AnnotatedString other) {
        return Intrinsics.m151739e(this.annotations, other.annotations);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m22002n(int start, int end) {
        List list = this.annotations;
        if (list == null) {
            return false;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Range range = (Range) list.get(i3);
            if ((range.m22021e() instanceof LinkAnnotation) && AnnotatedStringKt.m22035l(start, end, range.m22022f(), range.m22020d())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m22003o(String tag, int start, int end) {
        List list = this.annotations;
        if (list == null) {
            return false;
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Range range = (Range) list.get(i3);
            if ((range.m22021e() instanceof String) && Intrinsics.m151739e(tag, range.getTag()) && AnnotatedStringKt.m22035l(start, end, range.m22022f(), range.m22020d())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final AnnotatedString m22004p(AnnotatedString other) {
        Builder builder = new Builder(this);
        builder.m22012f(other);
        return builder.m22015i();
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public AnnotatedString subSequence(int startIndex, int endIndex) {
        if (startIndex <= endIndex) {
            if (startIndex == 0 && endIndex == this.text.length()) {
                return this;
            }
            String strSubstring = this.text.substring(startIndex, endIndex);
            Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return new AnnotatedString(strSubstring, AnnotatedStringKt.m22031h(this.spanStylesOrNull, startIndex, endIndex), AnnotatedStringKt.m22031h(this.paragraphStylesOrNull, startIndex, endIndex), AnnotatedStringKt.m22031h(this.annotations, startIndex, endIndex));
        }
        throw new IllegalArgumentException(("start (" + startIndex + ") should be less or equal to end (" + endIndex + ')').toString());
    }

    /* JADX INFO: renamed from: r */
    public final AnnotatedString m22006r(long range) {
        return subSequence(TextRange.m22393l(range), TextRange.m22392k(range));
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.text;
    }
}
