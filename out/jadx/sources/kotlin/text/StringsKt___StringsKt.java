package kotlin.text;

import com.json.C13832nb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SlidingWindowKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0010\r\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\n\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\n\u0010\u0003\u001a\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\u0005\u001a\u0011\u0010\f\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\f\u0010\u0003\u001a\u0019\u0010\u000f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0011\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u0019\u0010\u0012\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u0019\u0010\u0013\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0010\u001a\u0011\u0010\u0014\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0019\u001a\u00028\u0000\"\u0010\b\u0000\u0010\u0017*\n\u0012\u0006\b\u0000\u0012\u00020\u00010\u0016*\u00020\u00002\u0006\u0010\u0018\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u001b*\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u001e*\u00020\u0000¢\u0006\u0004\b\u001f\u0010\u001d\u001a!\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u001b*\u00020\u00002\u0006\u0010 \u001a\u00020\u0006H\u0007¢\u0006\u0004\b!\u0010\"\u001a5\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\u001b*\u00020\u00002\u0006\u0010 \u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b&\u0010'\u001aO\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b\"\u0004\b\u0000\u0010(*\u00020\u00002\u0006\u0010 \u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020$2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000)H\u0007¢\u0006\u0004\b+\u0010,¨\u0006-"}, m150671d2 = {"", "", "x1", "(Ljava/lang/CharSequence;)C", "y1", "(Ljava/lang/CharSequence;)Ljava/lang/Character;", "", "index", "z1", "(Ljava/lang/CharSequence;I)Ljava/lang/Character;", "A1", "B1", "D1", "", C13832nb.f102296q, "v1", "(Ljava/lang/String;I)Ljava/lang/String;", "w1", "E1", "F1", "C1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "", "C", "destination", "G1", "(Ljava/lang/CharSequence;Ljava/util/Collection;)Ljava/util/Collection;", "", "H1", "(Ljava/lang/CharSequence;)Ljava/util/List;", "", "I1", "size", "u1", "(Ljava/lang/CharSequence;I)Ljava/util/List;", "step", "", "partialWindows", "J1", "(Ljava/lang/CharSequence;IIZ)Ljava/util/List;", "R", "Lkotlin/Function1;", "transform", "K1", "(Ljava/lang/CharSequence;IIZLkotlin/jvm/functions/Function1;)Ljava/util/List;", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/text/StringsKt")
@SourceDebugExtension
public class StringsKt___StringsKt extends StringsKt___StringsJvmKt {
    /* JADX INFO: renamed from: A1 */
    public static char m158065A1(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(StringsKt.m158023e0(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: B1 */
    public static Character m158066B1(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(charSequence.length() - 1));
    }

    /* JADX INFO: renamed from: C1 */
    public static CharSequence m158067C1(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        StringBuilder sbReverse = new StringBuilder(charSequence).reverse();
        Intrinsics.m151743i(sbReverse, "reverse(...)");
        return sbReverse;
    }

    /* JADX INFO: renamed from: D1 */
    public static char m158068D1(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        throw new IllegalArgumentException("Char sequence has more than one element.");
    }

    /* JADX INFO: renamed from: E1 */
    public static String m158069E1(String str, int i3) {
        Intrinsics.m151744j(str, "<this>");
        if (i3 >= 0) {
            String strSubstring = str.substring(0, RangesKt.m151907h(i3, str.length()));
            Intrinsics.m151743i(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i3 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: F1 */
    public static String m158070F1(String str, int i3) {
        Intrinsics.m151744j(str, "<this>");
        if (i3 >= 0) {
            int length = str.length();
            String strSubstring = str.substring(length - RangesKt.m151907h(i3, length));
            Intrinsics.m151743i(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i3 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: G1 */
    public static final Collection m158071G1(CharSequence charSequence, Collection destination) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(destination, "destination");
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            destination.add(Character.valueOf(charSequence.charAt(i3)));
        }
        return destination;
    }

    /* JADX INFO: renamed from: H1 */
    public static List m158072H1(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        int length = charSequence.length();
        if (length != 0) {
            return length != 1 ? m158073I1(charSequence) : CollectionsKt.m151033e(Character.valueOf(charSequence.charAt(0)));
        }
        return CollectionsKt.m151042n();
    }

    /* JADX INFO: renamed from: I1 */
    public static final List m158073I1(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        return (List) m158071G1(charSequence, new ArrayList(charSequence.length()));
    }

    /* JADX INFO: renamed from: J1 */
    public static final List m158074J1(CharSequence charSequence, int i3, int i4, boolean z2) {
        Intrinsics.m151744j(charSequence, "<this>");
        return m158075K1(charSequence, i3, i4, z2, new Function1<CharSequence, String>() { // from class: kotlin.text.StringsKt___StringsKt$windowed$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke(CharSequence it) {
                Intrinsics.m151744j(it, "it");
                return it.toString();
            }
        });
    }

    /* JADX INFO: renamed from: K1 */
    public static final List m158075K1(CharSequence charSequence, int i3, int i4, boolean z2, Function1 transform) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(transform, "transform");
        SlidingWindowKt.m151252a(i3, i4);
        int length = charSequence.length();
        int i5 = 0;
        ArrayList arrayList = new ArrayList((length / i4) + (length % i4 == 0 ? 0 : 1));
        while (i5 >= 0 && i5 < length) {
            int i6 = i5 + i3;
            if (i6 < 0 || i6 > length) {
                if (!z2) {
                    break;
                }
                i6 = length;
            }
            arrayList.add(transform.invoke(charSequence.subSequence(i5, i6)));
            i5 += i4;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: u1 */
    public static List m158076u1(CharSequence charSequence, int i3) {
        Intrinsics.m151744j(charSequence, "<this>");
        return m158074J1(charSequence, i3, i3, true);
    }

    /* JADX INFO: renamed from: v1 */
    public static String m158077v1(String str, int i3) {
        Intrinsics.m151744j(str, "<this>");
        if (i3 >= 0) {
            String strSubstring = str.substring(RangesKt.m151907h(i3, str.length()));
            Intrinsics.m151743i(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i3 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: w1 */
    public static String m158078w1(String str, int i3) {
        Intrinsics.m151744j(str, "<this>");
        if (i3 >= 0) {
            return StringsKt.m158069E1(str, RangesKt.m151903d(str.length() - i3, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i3 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: x1 */
    public static char m158079x1(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: y1 */
    public static Character m158080y1(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(0));
    }

    /* JADX INFO: renamed from: z1 */
    public static Character m158081z1(CharSequence charSequence, int i3) {
        Intrinsics.m151744j(charSequence, "<this>");
        if (i3 < 0 || i3 >= charSequence.length()) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i3));
    }
}
