package kotlin.text;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.metadata.C13781a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CharIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000f\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0015\u001a\u001d\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\u000b\u0010\n\u001a\u0011\u0010\f\u001a\u00020\b*\u00020\b¢\u0006\u0004\b\f\u0010\n\u001a#\u0010\u0010\u001a\u00020\b*\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0014\u0010\u0018\u001a\u00020\u0017*\u00020\bH\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010\u001e\u001a\u00020\u0000*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010\"\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010#\u001a#\u0010$\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b$\u0010%\u001a#\u0010&\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b&\u0010#\u001a#\u0010'\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b'\u0010%\u001a#\u0010(\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b(\u0010#\u001a#\u0010)\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b)\u0010%\u001a#\u0010*\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b*\u0010#\u001a#\u0010+\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\u00002\b\b\u0002\u0010!\u001a\u00020\u0000¢\u0006\u0004\b+\u0010%\u001a)\u0010/\u001a\u00020\b*\u00020\b2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\b¢\u0006\u0004\b/\u00100\u001a!\u00101\u001a\u00020\b*\u00020\b2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r¢\u0006\u0004\b1\u00102\u001a\u0019\u00104\u001a\u00020\u0000*\u00020\u00002\u0006\u00103\u001a\u00020\b¢\u0006\u0004\b4\u00105\u001a\u0019\u00107\u001a\u00020\u0000*\u00020\u00002\u0006\u00106\u001a\u00020\b¢\u0006\u0004\b7\u00105\u001a!\u00108\u001a\u00020\u0000*\u00020\u00002\u0006\u00103\u001a\u00020\b2\u0006\u00106\u001a\u00020\b¢\u0006\u0004\b8\u00109\u001a\u0019\u0010:\u001a\u00020\u0000*\u00020\u00002\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b:\u00105\u001a;\u0010?\u001a\u00020\u0014*\u00020\b2\u0006\u0010;\u001a\u00020\r2\u0006\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u0014H\u0000¢\u0006\u0004\b?\u0010@\u001a#\u0010B\u001a\u00020\u0014*\u00020\b2\u0006\u0010A\u001a\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bB\u0010C\u001a#\u0010D\u001a\u00020\u0014*\u00020\b2\u0006\u0010A\u001a\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bD\u0010C\u001a#\u0010E\u001a\u00020\u0014*\u00020\b2\u0006\u00103\u001a\u00020\b2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bE\u0010F\u001a#\u0010G\u001a\u00020\u0014*\u00020\b2\u0006\u00106\u001a\u00020\b2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bG\u0010F\u001a-\u0010H\u001a\u00020\r*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bH\u0010I\u001a-\u0010J\u001a\u00020\r*\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bJ\u0010I\u001a=\u0010L\u001a\u00020\r*\u00020\b2\u0006\u0010<\u001a\u00020\b2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u00142\b\b\u0002\u0010K\u001a\u00020\u0014H\u0002¢\u0006\u0004\bL\u0010M\u001aG\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0000\u0018\u00010P*\u00020\b2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00000N2\u0006\u0010,\u001a\u00020\r2\u0006\u0010>\u001a\u00020\u00142\u0006\u0010K\u001a\u00020\u0014H\u0002¢\u0006\u0004\bQ\u0010R\u001a-\u0010S\u001a\u00020\r*\u00020\b2\u0006\u0010A\u001a\u00020\u00022\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bS\u0010T\u001a-\u0010V\u001a\u00020\r*\u00020\b2\u0006\u0010U\u001a\u00020\u00002\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bV\u0010W\u001a-\u0010X\u001a\u00020\r*\u00020\b2\u0006\u0010A\u001a\u00020\u00022\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bX\u0010T\u001a-\u0010Y\u001a\u00020\r*\u00020\b2\u0006\u0010U\u001a\u00020\u00002\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u0014¢\u0006\u0004\bY\u0010W\u001a&\u0010Z\u001a\u00020\u0014*\u00020\b2\u0006\u0010<\u001a\u00020\b2\b\b\u0002\u0010>\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\bZ\u0010F\u001a&\u0010[\u001a\u00020\u0014*\u00020\b2\u0006\u0010A\u001a\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\b[\u0010C\u001a?\u0010_\u001a\b\u0012\u0004\u0012\u00020\u001a0^*\u00020\b2\u0006\u0010\\\u001a\u00020\u00012\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u00142\b\b\u0002\u0010]\u001a\u00020\rH\u0002¢\u0006\u0004\b_\u0010`\u001aG\u0010b\u001a\b\u0012\u0004\u0012\u00020\u001a0^*\u00020\b2\u000e\u0010\\\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000a2\b\b\u0002\u0010,\u001a\u00020\r2\b\b\u0002\u0010>\u001a\u00020\u00142\b\b\u0002\u0010]\u001a\u00020\rH\u0002¢\u0006\u0004\bb\u0010c\u001a\u0017\u0010e\u001a\u00020d2\u0006\u0010]\u001a\u00020\rH\u0000¢\u0006\u0004\be\u0010f\u001a?\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00000^*\u00020\b2\u0012\u0010\\\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000a\"\u00020\u00002\b\b\u0002\u0010>\u001a\u00020\u00142\b\b\u0002\u0010]\u001a\u00020\r¢\u0006\u0004\bg\u0010h\u001a?\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00000i*\u00020\b2\u0012\u0010\\\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000a\"\u00020\u00002\b\b\u0002\u0010>\u001a\u00020\u00142\b\b\u0002\u0010]\u001a\u00020\r¢\u0006\u0004\bj\u0010k\u001a7\u0010l\u001a\b\u0012\u0004\u0012\u00020\u00000i*\u00020\b2\n\u0010\\\u001a\u00020\u0001\"\u00020\u00022\b\b\u0002\u0010>\u001a\u00020\u00142\b\b\u0002\u0010]\u001a\u00020\r¢\u0006\u0004\bl\u0010m\u001a1\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00000i*\u00020\b2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u00142\u0006\u0010]\u001a\u00020\rH\u0002¢\u0006\u0004\bn\u0010o\u001a\u0017\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00000^*\u00020\b¢\u0006\u0004\bp\u0010q\u001a\u0017\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00000i*\u00020\b¢\u0006\u0004\br\u0010s\u001a\u001f\u0010t\u001a\u00020\u0014*\u0004\u0018\u00010\b2\b\u0010<\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\bt\u0010u\u001a\u0015\u0010v\u001a\u0004\u0018\u00010\u0014*\u00020\u0000H\u0007¢\u0006\u0004\bv\u0010w\"\u0015\u0010z\u001a\u00020\u001a*\u00020\b8F¢\u0006\u0006\u001a\u0004\bx\u0010y\"\u0015\u0010}\u001a\u00020\r*\u00020\b8F¢\u0006\u0006\u001a\u0004\b{\u0010|¨\u0006~"}, m150671d2 = {"", "", "", "chars", "p1", "(Ljava/lang/String;[C)Ljava/lang/String;", "t1", "r1", "", "o1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "s1", "q1", "", "length", "padChar", "w0", "(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;", "x0", "(Ljava/lang/String;IC)Ljava/lang/String;", "", "n0", "(Ljava/lang/CharSequence;)Z", "Lkotlin/collections/CharIterator;", "o0", "(Ljava/lang/CharSequence;)Lkotlin/collections/CharIterator;", "Lkotlin/ranges/IntRange;", "range", "W0", "(Ljava/lang/String;Lkotlin/ranges/IntRange;)Ljava/lang/String;", "V0", "(Ljava/lang/CharSequence;Lkotlin/ranges/IntRange;)Ljava/lang/String;", "delimiter", "missingDelimiterValue", "f1", "(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;", "g1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "X0", "Y0", "j1", "k1", "b1", "c1", "startIndex", "endIndex", "replacement", "I0", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;", "E0", "(Ljava/lang/CharSequence;II)Ljava/lang/CharSequence;", "prefix", "D0", "(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;", "suffix", "F0", "H0", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "G0", "thisOffset", "other", "otherOffset", "ignoreCase", "C0", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "char", "R0", "(Ljava/lang/CharSequence;CZ)Z", "Y", "S0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "Z", "l0", "(Ljava/lang/CharSequence;[CIZ)I", "t0", "last", "h0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Lkotlin/Pair;", "c0", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lkotlin/Pair;", "f0", "(Ljava/lang/CharSequence;CIZ)I", "string", "g0", "(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I", "p0", "q0", "U", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "delimiters", "limit", "Lkotlin/sequences/Sequence;", "y0", "(Ljava/lang/CharSequence;[CIZI)Lkotlin/sequences/Sequence;", "", "z0", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)Lkotlin/sequences/Sequence;", "", "J0", "(I)V", "P0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Lkotlin/sequences/Sequence;", "", "L0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "K0", "(Ljava/lang/CharSequence;[CZI)Ljava/util/List;", "M0", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "u0", "(Ljava/lang/CharSequence;)Lkotlin/sequences/Sequence;", "v0", "(Ljava/lang/CharSequence;)Ljava/util/List;", "X", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z", "n1", "(Ljava/lang/String;)Ljava/lang/Boolean;", "d0", "(Ljava/lang/CharSequence;)Lkotlin/ranges/IntRange;", "indices", "e0", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/text/StringsKt")
@SourceDebugExtension
public class StringsKt__StringsKt extends StringsKt__StringsJVMKt {
    /* JADX INFO: renamed from: A0 */
    static /* synthetic */ Sequence m157981A0(CharSequence charSequence, char[] cArr, int i3, boolean z2, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            z2 = false;
        }
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        return m158059y0(charSequence, cArr, i3, z2, i4);
    }

    /* JADX INFO: renamed from: B0 */
    static /* synthetic */ Sequence m157982B0(CharSequence charSequence, String[] strArr, int i3, boolean z2, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            z2 = false;
        }
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        return m158060z0(charSequence, strArr, i3, z2, i4);
    }

    /* JADX INFO: renamed from: C0 */
    public static final boolean m157983C0(CharSequence charSequence, int i3, CharSequence other, int i4, int i5, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(other, "other");
        if (i4 < 0 || i3 < 0 || i3 > charSequence.length() - i5 || i4 > other.length() - i5) {
            return false;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            if (!CharsKt__CharKt.m157867h(charSequence.charAt(i3 + i6), other.charAt(i4 + i6), z2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: D0 */
    public static String m157984D0(String str, CharSequence prefix) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(prefix, "prefix");
        if (!StringsKt.m158004U0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: E0 */
    public static CharSequence m157985E0(CharSequence charSequence, int i3, int i4) {
        Intrinsics.m151744j(charSequence, "<this>");
        if (i4 < i3) {
            throw new IndexOutOfBoundsException("End index (" + i4 + ") is less than start index (" + i3 + ").");
        }
        if (i4 == i3) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(charSequence.length() - (i4 - i3));
        sb.append(charSequence, 0, i3);
        Intrinsics.m151743i(sb, "append(...)");
        sb.append(charSequence, i4, charSequence.length());
        Intrinsics.m151743i(sb, "append(...)");
        return sb;
    }

    /* JADX INFO: renamed from: F0 */
    public static String m157986F0(String str, CharSequence suffix) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(suffix, "suffix");
        if (!StringsKt.m158017b0(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: G0 */
    public static String m157987G0(String str, CharSequence delimiter) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(delimiter, "delimiter");
        return m157988H0(str, delimiter, delimiter);
    }

    /* JADX INFO: renamed from: H0 */
    public static final String m157988H0(String str, CharSequence prefix, CharSequence suffix) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(suffix, "suffix");
        if (str.length() < prefix.length() + suffix.length() || !StringsKt.m158004U0(str, prefix, false, 2, null) || !StringsKt.m158017b0(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length(), str.length() - suffix.length());
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: I0 */
    public static CharSequence m157989I0(CharSequence charSequence, int i3, int i4, CharSequence replacement) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(replacement, "replacement");
        if (i4 >= i3) {
            StringBuilder sb = new StringBuilder();
            sb.append(charSequence, 0, i3);
            Intrinsics.m151743i(sb, "append(...)");
            sb.append(replacement);
            sb.append(charSequence, i4, charSequence.length());
            Intrinsics.m151743i(sb, "append(...)");
            return sb;
        }
        throw new IndexOutOfBoundsException("End index (" + i4 + ") is less than start index (" + i3 + ").");
    }

    /* JADX INFO: renamed from: J0 */
    public static final void m157990J0(int i3) {
        if (i3 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i3).toString());
    }

    /* JADX INFO: renamed from: K0 */
    public static final List m157991K0(CharSequence charSequence, char[] delimiters, boolean z2, int i3) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return m157993M0(charSequence, String.valueOf(delimiters[0]), z2, i3);
        }
        Iterable iterableN = SequencesKt.m157811n(m157981A0(charSequence, delimiters, 0, z2, i3, 2, null));
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterableN, 10));
        Iterator it = iterableN.iterator();
        while (it.hasNext()) {
            arrayList.add(m158006V0(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: L0 */
    public static final List m157992L0(CharSequence charSequence, String[] delimiters, boolean z2, int i3) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return m157993M0(charSequence, str, z2, i3);
            }
        }
        Iterable iterableN = SequencesKt.m157811n(m157982B0(charSequence, delimiters, 0, z2, i3, 2, null));
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterableN, 10));
        Iterator it = iterableN.iterator();
        while (it.hasNext()) {
            arrayList.add(m158006V0(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: M0 */
    private static final List m157993M0(CharSequence charSequence, String str, boolean z2, int i3) {
        m157990J0(i3);
        int length = 0;
        int iG0 = StringsKt.m158027g0(charSequence, str, 0, z2);
        if (iG0 == -1 || i3 == 1) {
            return CollectionsKt.m151033e(charSequence.toString());
        }
        boolean z3 = i3 > 0;
        ArrayList arrayList = new ArrayList(z3 ? RangesKt.m151907h(i3, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iG0).toString());
            length = str.length() + iG0;
            if (z3 && arrayList.size() == i3 - 1) {
                break;
            }
            iG0 = StringsKt.m158027g0(charSequence, str, length, z2);
        } while (iG0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: N0 */
    public static /* synthetic */ List m157994N0(CharSequence charSequence, char[] cArr, boolean z2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z2 = false;
        }
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return m157991K0(charSequence, cArr, z2, i3);
    }

    /* JADX INFO: renamed from: O0 */
    public static /* synthetic */ List m157995O0(CharSequence charSequence, String[] strArr, boolean z2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z2 = false;
        }
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return m157992L0(charSequence, strArr, z2, i3);
    }

    /* JADX INFO: renamed from: P0 */
    public static final Sequence m157996P0(final CharSequence charSequence, String[] delimiters, boolean z2, int i3) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(delimiters, "delimiters");
        return SequencesKt.m157796D(m157982B0(charSequence, delimiters, 0, z2, i3, 2, null), new Function1<IntRange, String>() { // from class: kotlin.text.StringsKt__StringsKt$splitToSequence$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(IntRange it) {
                Intrinsics.m151744j(it, "it");
                return StringsKt__StringsKt.m158006V0(charSequence, it);
            }
        });
    }

    /* JADX INFO: renamed from: Q0 */
    public static /* synthetic */ Sequence m157997Q0(CharSequence charSequence, String[] strArr, boolean z2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z2 = false;
        }
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return m157996P0(charSequence, strArr, z2, i3);
    }

    /* JADX INFO: renamed from: R0 */
    public static final boolean m157998R0(CharSequence charSequence, char c3, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        return charSequence.length() > 0 && CharsKt__CharKt.m157867h(charSequence.charAt(0), c3, z2);
    }

    /* JADX INFO: renamed from: S0 */
    public static final boolean m158000S0(CharSequence charSequence, CharSequence prefix, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(prefix, "prefix");
        return (!z2 && (charSequence instanceof String) && (prefix instanceof String)) ? StringsKt.m157971R((String) charSequence, (String) prefix, false, 2, null) : m157983C0(charSequence, 0, prefix, 0, prefix.length(), z2);
    }

    /* JADX INFO: renamed from: T */
    public static final boolean m158001T(CharSequence charSequence, char c3, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        return StringsKt.m158033j0(charSequence, c3, 0, z2, 2, null) >= 0;
    }

    /* JADX INFO: renamed from: T0 */
    public static /* synthetic */ boolean m158002T0(CharSequence charSequence, char c3, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return m157998R0(charSequence, c3, z2);
    }

    /* JADX INFO: renamed from: U */
    public static boolean m158003U(CharSequence charSequence, CharSequence other, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(other, "other");
        if (other instanceof String) {
            if (StringsKt.m158035k0(charSequence, (String) other, 0, z2, 2, null) < 0) {
                return false;
            }
        } else if (m158031i0(charSequence, other, 0, charSequence.length(), z2, false, 16, null) < 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: U0 */
    public static /* synthetic */ boolean m158004U0(CharSequence charSequence, CharSequence charSequence2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return m158000S0(charSequence, charSequence2, z2);
    }

    /* JADX INFO: renamed from: V */
    public static /* synthetic */ boolean m158005V(CharSequence charSequence, char c3, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return m158001T(charSequence, c3, z2);
    }

    /* JADX INFO: renamed from: V0 */
    public static final String m158006V0(CharSequence charSequence, IntRange range) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(range, "range");
        return charSequence.subSequence(range.getStart().intValue(), range.mo27675d().intValue() + 1).toString();
    }

    /* JADX INFO: renamed from: W */
    public static /* synthetic */ boolean m158007W(CharSequence charSequence, CharSequence charSequence2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return StringsKt.m158003U(charSequence, charSequence2, z2);
    }

    /* JADX INFO: renamed from: W0 */
    public static String m158008W0(String str, IntRange range) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(range, "range");
        String strSubstring = str.substring(range.getStart().intValue(), range.mo27675d().intValue() + 1);
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: X */
    public static final boolean m158009X(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return Intrinsics.m151739e(charSequence, charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (charSequence.charAt(i3) != charSequence2.charAt(i3)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: X0 */
    public static String m158010X0(String str, char c3, String missingDelimiterValue) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(missingDelimiterValue, "missingDelimiterValue");
        int iJ0 = StringsKt.m158033j0(str, c3, 0, false, 6, null);
        if (iJ0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iJ0 + 1, str.length());
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: Y */
    public static final boolean m158011Y(CharSequence charSequence, char c3, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        return charSequence.length() > 0 && CharsKt__CharKt.m157867h(charSequence.charAt(StringsKt.m158023e0(charSequence)), c3, z2);
    }

    /* JADX INFO: renamed from: Y0 */
    public static String m158012Y0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(delimiter, "delimiter");
        Intrinsics.m151744j(missingDelimiterValue, "missingDelimiterValue");
        int iK0 = StringsKt.m158035k0(str, delimiter, 0, false, 6, null);
        if (iK0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iK0 + delimiter.length(), str.length());
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: Z */
    public static final boolean m158013Z(CharSequence charSequence, CharSequence suffix, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(suffix, "suffix");
        return (!z2 && (charSequence instanceof String) && (suffix instanceof String)) ? StringsKt.m157980z((String) charSequence, (String) suffix, false, 2, null) : m157983C0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z2);
    }

    /* JADX INFO: renamed from: Z0 */
    public static /* synthetic */ String m158014Z0(String str, char c3, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str2 = str;
        }
        return StringsKt.m158010X0(str, c3, str2);
    }

    /* JADX INFO: renamed from: a0 */
    public static /* synthetic */ boolean m158015a0(CharSequence charSequence, char c3, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return m158011Y(charSequence, c3, z2);
    }

    /* JADX INFO: renamed from: a1 */
    public static /* synthetic */ String m158016a1(String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str3 = str;
        }
        return StringsKt.m158012Y0(str, str2, str3);
    }

    /* JADX INFO: renamed from: b0 */
    public static /* synthetic */ boolean m158017b0(CharSequence charSequence, CharSequence charSequence2, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        return m158013Z(charSequence, charSequence2, z2);
    }

    /* JADX INFO: renamed from: b1 */
    public static String m158018b1(String str, char c3, String missingDelimiterValue) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(missingDelimiterValue, "missingDelimiterValue");
        int iR0 = StringsKt.m158049r0(str, c3, 0, false, 6, null);
        if (iR0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iR0 + 1, str.length());
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final Pair m158019c0(CharSequence charSequence, Collection collection, int i3, boolean z2, boolean z3) {
        Object next;
        String str;
        Object next2;
        String str2;
        if (!z2 && collection.size() == 1) {
            String str3 = (String) CollectionsKt.m151110X0(collection);
            int iK0 = !z3 ? StringsKt.m158035k0(charSequence, str3, i3, false, 4, null) : StringsKt.m158051s0(charSequence, str3, i3, false, 4, null);
            if (iK0 < 0) {
                return null;
            }
            return TuplesKt.m150704a(Integer.valueOf(iK0), str3);
        }
        IntProgression intRange = !z3 ? new IntRange(RangesKt.m151903d(i3, 0), charSequence.length()) : RangesKt.m151917r(RangesKt.m151907h(i3, StringsKt.m158023e0(charSequence)), 0);
        if (charSequence instanceof String) {
            int iM151876g = intRange.getFirst();
            int iM151877h = intRange.getLast();
            int iM151878j = intRange.getStep();
            if ((iM151878j > 0 && iM151876g <= iM151877h) || (iM151878j < 0 && iM151877h <= iM151876g)) {
                while (true) {
                    Iterator it = collection.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        str2 = (String) next2;
                    } while (!StringsKt.m157957D(str2, 0, (String) charSequence, iM151876g, str2.length(), z2));
                    String str4 = (String) next2;
                    if (str4 != null) {
                        return TuplesKt.m150704a(Integer.valueOf(iM151876g), str4);
                    }
                    if (iM151876g != iM151877h) {
                        iM151876g += iM151878j;
                    }
                }
            }
        } else {
            int iM151876g2 = intRange.getFirst();
            int iM151877h2 = intRange.getLast();
            int iM151878j2 = intRange.getStep();
            if ((iM151878j2 > 0 && iM151876g2 <= iM151877h2) || (iM151878j2 < 0 && iM151877h2 <= iM151876g2)) {
                while (true) {
                    Iterator it2 = collection.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        str = (String) next;
                    } while (!m157983C0(str, 0, charSequence, iM151876g2, str.length(), z2));
                    String str5 = (String) next;
                    if (str5 != null) {
                        return TuplesKt.m150704a(Integer.valueOf(iM151876g2), str5);
                    }
                    if (iM151876g2 != iM151877h2) {
                        iM151876g2 += iM151878j2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c1 */
    public static final String m158020c1(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(delimiter, "delimiter");
        Intrinsics.m151744j(missingDelimiterValue, "missingDelimiterValue");
        int iS0 = StringsKt.m158051s0(str, delimiter, 0, false, 6, null);
        if (iS0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iS0 + delimiter.length(), str.length());
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: d0 */
    public static IntRange m158021d0(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        return new IntRange(0, charSequence.length() - 1);
    }

    /* JADX INFO: renamed from: d1 */
    public static /* synthetic */ String m158022d1(String str, char c3, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str2 = str;
        }
        return StringsKt.m158018b1(str, c3, str2);
    }

    /* JADX INFO: renamed from: e0 */
    public static int m158023e0(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: e1 */
    public static /* synthetic */ String m158024e1(String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str3 = str;
        }
        return m158020c1(str, str2, str3);
    }

    /* JADX INFO: renamed from: f0 */
    public static final int m158025f0(CharSequence charSequence, char c3, int i3, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        return (z2 || !(charSequence instanceof String)) ? m158037l0(charSequence, new char[]{c3}, i3, z2) : ((String) charSequence).indexOf(c3, i3);
    }

    /* JADX INFO: renamed from: f1 */
    public static final String m158026f1(String str, char c3, String missingDelimiterValue) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(missingDelimiterValue, "missingDelimiterValue");
        int iJ0 = StringsKt.m158033j0(str, c3, 0, false, 6, null);
        if (iJ0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iJ0);
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: g0 */
    public static int m158027g0(CharSequence charSequence, String string, int i3, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(string, "string");
        return (z2 || !(charSequence instanceof String)) ? m158031i0(charSequence, string, i3, charSequence.length(), z2, false, 16, null) : ((String) charSequence).indexOf(string, i3);
    }

    /* JADX INFO: renamed from: g1 */
    public static final String m158028g1(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(delimiter, "delimiter");
        Intrinsics.m151744j(missingDelimiterValue, "missingDelimiterValue");
        int iK0 = StringsKt.m158035k0(str, delimiter, 0, false, 6, null);
        if (iK0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iK0);
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: h0 */
    private static final int m158029h0(CharSequence charSequence, CharSequence charSequence2, int i3, int i4, boolean z2, boolean z3) {
        IntProgression intRange = !z3 ? new IntRange(RangesKt.m151903d(i3, 0), RangesKt.m151907h(i4, charSequence.length())) : RangesKt.m151917r(RangesKt.m151907h(i3, StringsKt.m158023e0(charSequence)), RangesKt.m151903d(i4, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iM151876g = intRange.getFirst();
            int iM151877h = intRange.getLast();
            int iM151878j = intRange.getStep();
            if ((iM151878j <= 0 || iM151876g > iM151877h) && (iM151878j >= 0 || iM151877h > iM151876g)) {
                return -1;
            }
            while (!StringsKt.m157957D((String) charSequence2, 0, (String) charSequence, iM151876g, charSequence2.length(), z2)) {
                if (iM151876g == iM151877h) {
                    return -1;
                }
                iM151876g += iM151878j;
            }
            return iM151876g;
        }
        int iM151876g2 = intRange.getFirst();
        int iM151877h2 = intRange.getLast();
        int iM151878j2 = intRange.getStep();
        if ((iM151878j2 <= 0 || iM151876g2 > iM151877h2) && (iM151878j2 >= 0 || iM151877h2 > iM151876g2)) {
            return -1;
        }
        while (!m157983C0(charSequence2, 0, charSequence, iM151876g2, charSequence2.length(), z2)) {
            if (iM151876g2 == iM151877h2) {
                return -1;
            }
            iM151876g2 += iM151878j2;
        }
        return iM151876g2;
    }

    /* JADX INFO: renamed from: h1 */
    public static /* synthetic */ String m158030h1(String str, char c3, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str2 = str;
        }
        return m158026f1(str, c3, str2);
    }

    /* JADX INFO: renamed from: i0 */
    static /* synthetic */ int m158031i0(CharSequence charSequence, CharSequence charSequence2, int i3, int i4, boolean z2, boolean z3, int i5, Object obj) {
        return m158029h0(charSequence, charSequence2, i3, i4, z2, (i5 & 16) != 0 ? false : z3);
    }

    /* JADX INFO: renamed from: i1 */
    public static /* synthetic */ String m158032i1(String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str3 = str;
        }
        return m158028g1(str, str2, str3);
    }

    /* JADX INFO: renamed from: j0 */
    public static /* synthetic */ int m158033j0(CharSequence charSequence, char c3, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            z2 = false;
        }
        return m158025f0(charSequence, c3, i3, z2);
    }

    /* JADX INFO: renamed from: j1 */
    public static final String m158034j1(String str, char c3, String missingDelimiterValue) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(missingDelimiterValue, "missingDelimiterValue");
        int iR0 = StringsKt.m158049r0(str, c3, 0, false, 6, null);
        if (iR0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iR0);
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: k0 */
    public static /* synthetic */ int m158035k0(CharSequence charSequence, String str, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            z2 = false;
        }
        return StringsKt.m158027g0(charSequence, str, i3, z2);
    }

    /* JADX INFO: renamed from: k1 */
    public static String m158036k1(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(delimiter, "delimiter");
        Intrinsics.m151744j(missingDelimiterValue, "missingDelimiterValue");
        int iS0 = StringsKt.m158051s0(str, delimiter, 0, false, 6, null);
        if (iS0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iS0);
        Intrinsics.m151743i(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: l0 */
    public static final int m158037l0(CharSequence charSequence, char[] chars, int i3, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(chars, "chars");
        if (!z2 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(ArraysKt.m150973e1(chars), i3);
        }
        int iD = RangesKt.m151903d(i3, 0);
        int iE0 = StringsKt.m158023e0(charSequence);
        if (iD > iE0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iD);
            for (char c3 : chars) {
                if (CharsKt__CharKt.m157867h(c3, cCharAt, z2)) {
                    return iD;
                }
            }
            if (iD == iE0) {
                return -1;
            }
            iD++;
        }
    }

    /* JADX INFO: renamed from: l1 */
    public static /* synthetic */ String m158038l1(String str, char c3, String str2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str2 = str;
        }
        return m158034j1(str, c3, str2);
    }

    /* JADX INFO: renamed from: m0 */
    public static /* synthetic */ int m158039m0(CharSequence charSequence, char[] cArr, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        if ((i4 & 4) != 0) {
            z2 = false;
        }
        return m158037l0(charSequence, cArr, i3, z2);
    }

    /* JADX INFO: renamed from: m1 */
    public static /* synthetic */ String m158040m1(String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str3 = str;
        }
        return StringsKt.m158036k1(str, str2, str3);
    }

    /* JADX INFO: renamed from: n0 */
    public static boolean m158041n0(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            if (!CharsKt.m157862c(charSequence.charAt(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n1 */
    public static Boolean m158042n1(String str) {
        Intrinsics.m151744j(str, "<this>");
        if (Intrinsics.m151739e(str, C13781a.f101796g)) {
            return Boolean.TRUE;
        }
        if (Intrinsics.m151739e(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    public static final CharIterator m158043o0(final CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        return new CharIterator() { // from class: kotlin.text.StringsKt__StringsKt$iterator$1

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private int index;

            @Override // kotlin.collections.CharIterator
            /* JADX INFO: renamed from: a */
            public char mo151028a() {
                CharSequence charSequence2 = charSequence;
                int i3 = this.index;
                this.index = i3 + 1;
                return charSequence2.charAt(i3);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.index < charSequence.length();
            }
        };
    }

    /* JADX INFO: renamed from: o1 */
    public static CharSequence m158044o1(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i3 = 0;
        boolean z2 = false;
        while (i3 <= length) {
            boolean zC = CharsKt.m157862c(charSequence.charAt(!z2 ? i3 : length));
            if (z2) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i3++;
            } else {
                z2 = true;
            }
        }
        return charSequence.subSequence(i3, length + 1);
    }

    /* JADX INFO: renamed from: p0 */
    public static final int m158045p0(CharSequence charSequence, char c3, int i3, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        return (z2 || !(charSequence instanceof String)) ? m158053t0(charSequence, new char[]{c3}, i3, z2) : ((String) charSequence).lastIndexOf(c3, i3);
    }

    /* JADX INFO: renamed from: p1 */
    public static String m158046p1(String str, char... chars) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(chars, "chars");
        int length = str.length() - 1;
        int i3 = 0;
        boolean z2 = false;
        while (i3 <= length) {
            boolean zE0 = ArraysKt.m150972e0(chars, str.charAt(!z2 ? i3 : length));
            if (z2) {
                if (!zE0) {
                    break;
                }
                length--;
            } else if (zE0) {
                i3++;
            } else {
                z2 = true;
            }
        }
        return str.subSequence(i3, length + 1).toString();
    }

    /* JADX INFO: renamed from: q0 */
    public static final int m158047q0(CharSequence charSequence, String string, int i3, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(string, "string");
        return (z2 || !(charSequence instanceof String)) ? m158029h0(charSequence, string, i3, 0, z2, true) : ((String) charSequence).lastIndexOf(string, i3);
    }

    /* JADX INFO: renamed from: q1 */
    public static CharSequence m158048q1(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i3 = length - 1;
                if (!CharsKt.m157862c(charSequence.charAt(length))) {
                    return charSequence.subSequence(0, length + 1);
                }
                if (i3 >= 0) {
                    length = i3;
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: r0 */
    public static /* synthetic */ int m158049r0(CharSequence charSequence, char c3, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = StringsKt.m158023e0(charSequence);
        }
        if ((i4 & 4) != 0) {
            z2 = false;
        }
        return m158045p0(charSequence, c3, i3, z2);
    }

    /* JADX INFO: renamed from: r1 */
    public static String m158050r1(String str, char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(chars, "chars");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i3 = length - 1;
            if (!ArraysKt.m150972e0(chars, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i3 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i3;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: s0 */
    public static /* synthetic */ int m158051s0(CharSequence charSequence, String str, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = StringsKt.m158023e0(charSequence);
        }
        if ((i4 & 4) != 0) {
            z2 = false;
        }
        return m158047q0(charSequence, str, i3, z2);
    }

    /* JADX INFO: renamed from: s1 */
    public static CharSequence m158052s1(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        int length = charSequence.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (!CharsKt.m157862c(charSequence.charAt(i3))) {
                return charSequence.subSequence(i3, charSequence.length());
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: t0 */
    public static final int m158053t0(CharSequence charSequence, char[] chars, int i3, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(chars, "chars");
        if (!z2 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(ArraysKt.m150973e1(chars), i3);
        }
        for (int iH = RangesKt.m151907h(i3, StringsKt.m158023e0(charSequence)); -1 < iH; iH--) {
            char cCharAt = charSequence.charAt(iH);
            for (char c3 : chars) {
                if (CharsKt__CharKt.m157867h(c3, cCharAt, z2)) {
                    return iH;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: t1 */
    public static String m158054t1(String str, char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(chars, "chars");
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (!ArraysKt.m150972e0(chars, str.charAt(i3))) {
                charSequenceSubSequence = str.subSequence(i3, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: u0 */
    public static Sequence m158055u0(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        return m157997Q0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    /* JADX INFO: renamed from: v0 */
    public static List m158056v0(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        return SequencesKt.m157807O(StringsKt.m158055u0(charSequence));
    }

    /* JADX INFO: renamed from: w0 */
    public static final CharSequence m158057w0(CharSequence charSequence, int i3, char c3) {
        Intrinsics.m151744j(charSequence, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException("Desired length " + i3 + " is less than zero.");
        }
        if (i3 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i3);
        int length = i3 - charSequence.length();
        int i4 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c3);
                if (i4 == length) {
                    break;
                }
                i4++;
            }
        }
        sb.append(charSequence);
        return sb;
    }

    /* JADX INFO: renamed from: x0 */
    public static String m158058x0(String str, int i3, char c3) {
        Intrinsics.m151744j(str, "<this>");
        return m158057w0(str, i3, c3).toString();
    }

    /* JADX INFO: renamed from: y0 */
    private static final Sequence m158059y0(CharSequence charSequence, final char[] cArr, int i3, final boolean z2, int i4) {
        m157990J0(i4);
        return new DelimitedRangesSequence(charSequence, i3, i4, new Function2<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final Pair m158061b(CharSequence $receiver, int i5) {
                Intrinsics.m151744j($receiver, "$this$$receiver");
                int iM158037l0 = StringsKt__StringsKt.m158037l0($receiver, cArr, i5, z2);
                if (iM158037l0 < 0) {
                    return null;
                }
                return TuplesKt.m150704a(Integer.valueOf(iM158037l0), 1);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m158061b((CharSequence) obj, ((Number) obj2).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: z0 */
    private static final Sequence m158060z0(CharSequence charSequence, String[] strArr, int i3, final boolean z2, int i4) {
        m157990J0(i4);
        final List listG = ArraysKt.m150870g(strArr);
        return new DelimitedRangesSequence(charSequence, i3, i4, new Function2<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final Pair m158062b(CharSequence $receiver, int i5) {
                Intrinsics.m151744j($receiver, "$this$$receiver");
                Pair pairM158019c0 = StringsKt__StringsKt.m158019c0($receiver, listG, i5, z2, false);
                if (pairM158019c0 != null) {
                    return TuplesKt.m150704a(pairM158019c0.m150681e(), Integer.valueOf(((String) pairM158019c0.m150682f()).length()));
                }
                return null;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return m158062b((CharSequence) obj, ((Number) obj2).intValue());
            }
        });
    }
}
