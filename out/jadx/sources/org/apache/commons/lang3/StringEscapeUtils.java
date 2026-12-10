package org.apache.commons.lang3;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.io.Writer;
import org.apache.commons.lang3.text.translate.AggregateTranslator;
import org.apache.commons.lang3.text.translate.CharSequenceTranslator;
import org.apache.commons.lang3.text.translate.EntityArrays;
import org.apache.commons.lang3.text.translate.JavaUnicodeEscaper;
import org.apache.commons.lang3.text.translate.LookupTranslator;
import org.apache.commons.lang3.text.translate.NumericEntityEscaper;
import org.apache.commons.lang3.text.translate.NumericEntityUnescaper;
import org.apache.commons.lang3.text.translate.OctalUnescaper;
import org.apache.commons.lang3.text.translate.UnicodeUnescaper;
import org.apache.commons.lang3.text.translate.UnicodeUnpairedSurrogateRemover;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class StringEscapeUtils {

    /* JADX INFO: renamed from: a */
    public static final CharSequenceTranslator f185384a = new LookupTranslator(new String[]{"\"", "\\\""}, new String[]{"\\", "\\\\"}).m163489e(new LookupTranslator(EntityArrays.m163499i())).m163489e(JavaUnicodeEscaper.m163502h(32, 127));

    /* JADX INFO: renamed from: b */
    public static final CharSequenceTranslator f185385b = new AggregateTranslator(new LookupTranslator(new String[]{"'", "\\'"}, new String[]{"\"", "\\\""}, new String[]{"\\", "\\\\"}, new String[]{UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, "\\/"}), new LookupTranslator(EntityArrays.m163499i()), JavaUnicodeEscaper.m163502h(32, 127));

    /* JADX INFO: renamed from: c */
    public static final CharSequenceTranslator f185386c = new AggregateTranslator(new LookupTranslator(new String[]{"\"", "\\\""}, new String[]{"\\", "\\\\"}, new String[]{UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, "\\/"}), new LookupTranslator(EntityArrays.m163499i()), JavaUnicodeEscaper.m163502h(32, 127));

    /* JADX INFO: renamed from: d */
    public static final CharSequenceTranslator f185387d = new AggregateTranslator(new LookupTranslator(EntityArrays.m163493c()), new LookupTranslator(EntityArrays.m163491a()));

    /* JADX INFO: renamed from: e */
    public static final CharSequenceTranslator f185388e = new AggregateTranslator(new LookupTranslator(EntityArrays.m163493c()), new LookupTranslator(EntityArrays.m163491a()), new LookupTranslator(new String[]{"\u0000", ""}, new String[]{"\u0001", ""}, new String[]{"\u0002", ""}, new String[]{"\u0003", ""}, new String[]{"\u0004", ""}, new String[]{"\u0005", ""}, new String[]{"\u0006", ""}, new String[]{"\u0007", ""}, new String[]{"\b", ""}, new String[]{"\u000b", ""}, new String[]{"\f", ""}, new String[]{"\u000e", ""}, new String[]{"\u000f", ""}, new String[]{"\u0010", ""}, new String[]{"\u0011", ""}, new String[]{"\u0012", ""}, new String[]{"\u0013", ""}, new String[]{"\u0014", ""}, new String[]{"\u0015", ""}, new String[]{"\u0016", ""}, new String[]{"\u0017", ""}, new String[]{"\u0018", ""}, new String[]{"\u0019", ""}, new String[]{"\u001a", ""}, new String[]{"\u001b", ""}, new String[]{"\u001c", ""}, new String[]{"\u001d", ""}, new String[]{"\u001e", ""}, new String[]{"\u001f", ""}, new String[]{"\ufffe", ""}, new String[]{"\uffff", ""}), NumericEntityEscaper.m163504g(127, 132), NumericEntityEscaper.m163504g(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 159), new UnicodeUnpairedSurrogateRemover());

    /* JADX INFO: renamed from: f */
    public static final CharSequenceTranslator f185389f = new AggregateTranslator(new LookupTranslator(EntityArrays.m163493c()), new LookupTranslator(EntityArrays.m163491a()), new LookupTranslator(new String[]{"\u0000", ""}, new String[]{"\u000b", "&#11;"}, new String[]{"\f", "&#12;"}, new String[]{"\ufffe", ""}, new String[]{"\uffff", ""}), NumericEntityEscaper.m163504g(1, 8), NumericEntityEscaper.m163504g(14, 31), NumericEntityEscaper.m163504g(127, 132), NumericEntityEscaper.m163504g(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 159), new UnicodeUnpairedSurrogateRemover());

    /* JADX INFO: renamed from: g */
    public static final CharSequenceTranslator f185390g = new AggregateTranslator(new LookupTranslator(EntityArrays.m163493c()), new LookupTranslator(EntityArrays.m163497g()));

    /* JADX INFO: renamed from: h */
    public static final CharSequenceTranslator f185391h = new AggregateTranslator(new LookupTranslator(EntityArrays.m163493c()), new LookupTranslator(EntityArrays.m163497g()), new LookupTranslator(EntityArrays.m163495e()));

    /* JADX INFO: renamed from: i */
    public static final CharSequenceTranslator f185392i = new CsvEscaper();

    /* JADX INFO: renamed from: j */
    public static final CharSequenceTranslator f185393j;

    /* JADX INFO: renamed from: k */
    public static final CharSequenceTranslator f185394k;

    /* JADX INFO: renamed from: l */
    public static final CharSequenceTranslator f185395l;

    /* JADX INFO: renamed from: m */
    public static final CharSequenceTranslator f185396m;

    /* JADX INFO: renamed from: n */
    public static final CharSequenceTranslator f185397n;

    /* JADX INFO: renamed from: o */
    public static final CharSequenceTranslator f185398o;

    /* JADX INFO: renamed from: p */
    public static final CharSequenceTranslator f185399p;

    /* JADX INFO: loaded from: classes4.dex */
    static class CsvEscaper extends CharSequenceTranslator {

        /* JADX INFO: renamed from: b */
        private static final String f185400b = String.valueOf('\"');

        /* JADX INFO: renamed from: c */
        private static final char[] f185401c = {',', '\"', '\r', '\n'};

        CsvEscaper() {
        }

        @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
        /* JADX INFO: renamed from: b */
        public int mo163090b(CharSequence charSequence, int i3, Writer writer) throws IOException {
            if (i3 != 0) {
                throw new IllegalStateException("CsvEscaper should never reach the [1] index");
            }
            if (StringUtils.m163092b(charSequence.toString(), f185401c)) {
                writer.write(charSequence.toString());
            } else {
                writer.write(34);
                String string = charSequence.toString();
                String str = f185400b;
                writer.write(StringUtils.m163102l(string, str, str + str));
                writer.write(34);
            }
            return Character.codePointCount(charSequence, 0, charSequence.length());
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class CsvUnescaper extends CharSequenceTranslator {

        /* JADX INFO: renamed from: b */
        private static final String f185402b = String.valueOf('\"');

        /* JADX INFO: renamed from: c */
        private static final char[] f185403c = {',', '\"', '\r', '\n'};

        CsvUnescaper() {
        }

        @Override // org.apache.commons.lang3.text.translate.CharSequenceTranslator
        /* JADX INFO: renamed from: b */
        public int mo163090b(CharSequence charSequence, int i3, Writer writer) throws IOException {
            if (i3 != 0) {
                throw new IllegalStateException("CsvUnescaper should never reach the [1] index");
            }
            if (charSequence.charAt(0) != '\"' || charSequence.charAt(charSequence.length() - 1) != '\"') {
                writer.write(charSequence.toString());
                return Character.codePointCount(charSequence, 0, charSequence.length());
            }
            String string = charSequence.subSequence(1, charSequence.length() - 1).toString();
            if (StringUtils.m163091a(string, f185403c)) {
                StringBuilder sb = new StringBuilder();
                String str = f185402b;
                sb.append(str);
                sb.append(str);
                writer.write(StringUtils.m163102l(string, sb.toString(), str));
            } else {
                writer.write(charSequence.toString());
            }
            return Character.codePointCount(charSequence, 0, charSequence.length());
        }
    }

    static {
        AggregateTranslator aggregateTranslator = new AggregateTranslator(new OctalUnescaper(), new UnicodeUnescaper(), new LookupTranslator(EntityArrays.m163500j()), new LookupTranslator(new String[]{"\\\\", "\\"}, new String[]{"\\\"", "\""}, new String[]{"\\'", "'"}, new String[]{"\\", ""}));
        f185393j = aggregateTranslator;
        f185394k = aggregateTranslator;
        f185395l = aggregateTranslator;
        f185396m = new AggregateTranslator(new LookupTranslator(EntityArrays.m163494d()), new LookupTranslator(EntityArrays.m163498h()), new NumericEntityUnescaper(new NumericEntityUnescaper.OPTION[0]));
        f185397n = new AggregateTranslator(new LookupTranslator(EntityArrays.m163494d()), new LookupTranslator(EntityArrays.m163498h()), new LookupTranslator(EntityArrays.m163496f()), new NumericEntityUnescaper(new NumericEntityUnescaper.OPTION[0]));
        f185398o = new AggregateTranslator(new LookupTranslator(EntityArrays.m163494d()), new LookupTranslator(EntityArrays.m163492b()), new NumericEntityUnescaper(new NumericEntityUnescaper.OPTION[0]));
        f185399p = new CsvUnescaper();
    }

    /* JADX INFO: renamed from: a */
    public static final String m163089a(String str) {
        return f185386c.m163487c(str);
    }
}
