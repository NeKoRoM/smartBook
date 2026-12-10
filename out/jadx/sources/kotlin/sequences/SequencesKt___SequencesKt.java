package kotlin.sequences;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a-\u0010\u0005\u001a\u00020\u0004\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\t\u0010\b\u001a*\u0010\u000b\u001a\u00020\n\"\t\b\u0000\u0010\u0001¢\u0006\u0002\b\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\r\u0010\b\u001a+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010\u001a7\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a7\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0004\b\u0015\u0010\u0014\u001a)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0016*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a+\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0010\u001a7\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0004\b\u001a\u0010\u0014\u001a?\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\u0010\u001d\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000\u001bj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`\u001c¢\u0006\u0004\b\u001e\u0010\u001f\u001a7\u0010\"\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\u0010\b\u0001\u0010\r*\n\u0012\u0006\b\u0000\u0012\u00028\u00000 *\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010!\u001a\u00028\u0001¢\u0006\u0004\b\"\u0010#\u001a#\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b%\u0010&\u001a#\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000'\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b(\u0010&\u001a#\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b*\u0010+\u001aE\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010,*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010.\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010-0\u0011H\u0007¢\u0006\u0004\b/\u0010\u0014\u001aC\u00100\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010,*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010.\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00020\u0011¢\u0006\u0004\b0\u0010\u0014\u001a=\u00101\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010,*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011¢\u0006\u0004\b1\u0010\u0014\u001aR\u00106\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010,*\b\u0012\u0004\u0012\u00028\u00000\u00022'\u0010.\u001a#\u0012\u0013\u0012\u00110\n¢\u0006\f\b3\u0012\b\b4\u0012\u0004\b\b(5\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000102¢\u0006\u0004\b6\u00107\u001aC\u00108\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\b\b\u0001\u0010,*\u00020\u0016*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010.\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0011¢\u0006\u0004\b8\u0010\u0014\u001a\u001d\u00109\u001a\u00020\n\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b9\u0010:\u001a=\u0010;\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u001a\u0010\u001d\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000\u001bj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`\u001cH\u0007¢\u0006\u0004\b;\u0010<\u001a.\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b=\u0010>\u001a4\u0010@\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0086\u0002¢\u0006\u0004\b@\u0010A\u001aF\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010C0\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010,*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002H\u0086\u0004¢\u0006\u0004\b,\u0010D\u001a}\u0010O\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0001\"\f\b\u0001\u0010G*\u00060Ej\u0002`F*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010H\u001a\u00028\u00012\b\b\u0002\u0010J\u001a\u00020I2\b\b\u0002\u0010K\u001a\u00020I2\b\b\u0002\u0010L\u001a\u00020I2\b\b\u0002\u0010M\u001a\u00020\n2\b\b\u0002\u0010N\u001a\u00020I2\u0016\b\u0002\u0010.\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020I\u0018\u00010\u0011¢\u0006\u0004\bO\u0010P\u001ag\u0010G\u001a\u00020Q\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010J\u001a\u00020I2\b\b\u0002\u0010K\u001a\u00020I2\b\b\u0002\u0010L\u001a\u00020I2\b\b\u0002\u0010M\u001a\u00020\n2\b\b\u0002\u0010N\u001a\u00020I2\u0016\b\u0002\u0010.\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020I\u0018\u00010\u0011¢\u0006\u0004\bG\u0010R\u001a#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000-\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000e\u0010S\u001a\u0019\u0010T\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\n0\u0002H\u0007¢\u0006\u0004\bT\u0010:¨\u0006U"}, m150671d2 = {"Lkotlin/internal/OnlyInputTypes;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/sequences/Sequence;", "element", "", "o", "(Lkotlin/sequences/Sequence;Ljava/lang/Object;)Z", "u", "(Lkotlin/sequences/Sequence;)Ljava/lang/Object;", "v", "", "y", "(Lkotlin/sequences/Sequence;Ljava/lang/Object;)I", "C", C13832nb.f102296q, CampaignEx.JSON_KEY_AD_Q, "(Lkotlin/sequences/Sequence;I)Lkotlin/sequences/Sequence;", "Lkotlin/Function1;", "predicate", "r", "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;", "s", "", "t", "(Lkotlin/sequences/Sequence;)Lkotlin/sequences/Sequence;", "L", "M", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "J", "(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Lkotlin/sequences/Sequence;", "", "destination", "N", "(Lkotlin/sequences/Sequence;Ljava/util/Collection;)Ljava/util/Collection;", "", "O", "(Lkotlin/sequences/Sequence;)Ljava/util/List;", "", "P", "", "Q", "(Lkotlin/sequences/Sequence;)Ljava/util/Set;", "R", "", "transform", "x", "w", "D", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "index", "E", "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function2;)Lkotlin/sequences/Sequence;", "F", TtmlNode.TAG_P, "(Lkotlin/sequences/Sequence;)I", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lkotlin/sequences/Sequence;Ljava/util/Comparator;)Ljava/lang/Object;", "I", "(Lkotlin/sequences/Sequence;Ljava/lang/Object;)Lkotlin/sequences/Sequence;", "elements", "H", "(Lkotlin/sequences/Sequence;Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;", "other", "Lkotlin/Pair;", "(Lkotlin/sequences/Sequence;Lkotlin/sequences/Sequence;)Lkotlin/sequences/Sequence;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "z", "(Lkotlin/sequences/Sequence;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "(Lkotlin/sequences/Sequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "(Lkotlin/sequences/Sequence;)Ljava/lang/Iterable;", "K", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/sequences/SequencesKt")
@SourceDebugExtension
public class SequencesKt___SequencesKt extends SequencesKt___SequencesJvmKt {
    /* JADX INFO: renamed from: A */
    public static final String m157793A(Sequence sequence, CharSequence separator, CharSequence prefix, CharSequence postfix, int i3, CharSequence truncated, Function1 function1) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(postfix, "postfix");
        Intrinsics.m151744j(truncated, "truncated");
        String string = ((StringBuilder) m157823z(sequence, new StringBuilder(), separator, prefix, postfix, i3, truncated, function1)).toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ String m157794B(Sequence sequence, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i3, CharSequence charSequence4, Function1 function1, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i4 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i4 & 4) == 0 ? charSequence3 : "";
        int i5 = (i4 & 8) != 0 ? -1 : i3;
        if ((i4 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i4 & 32) != 0) {
            function1 = null;
        }
        return m157793A(sequence, charSequence, charSequence5, charSequence6, i5, charSequence7, function1);
    }

    /* JADX INFO: renamed from: C */
    public static Object m157795C(Sequence sequence) {
        Intrinsics.m151744j(sequence, "<this>");
        Iterator f182958a = sequence.getF182958a();
        if (!f182958a.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        Object next = f182958a.next();
        while (f182958a.hasNext()) {
            next = f182958a.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: D */
    public static Sequence m157796D(Sequence sequence, Function1 transform) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(transform, "transform");
        return new TransformingSequence(sequence, transform);
    }

    /* JADX INFO: renamed from: E */
    public static Sequence m157797E(Sequence sequence, Function2 transform) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(transform, "transform");
        return new TransformingIndexedSequence(sequence, transform);
    }

    /* JADX INFO: renamed from: F */
    public static Sequence m157798F(Sequence sequence, Function1 transform) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(transform, "transform");
        return SequencesKt.m157817t(new TransformingSequence(sequence, transform));
    }

    /* JADX INFO: renamed from: G */
    public static Object m157799G(Sequence sequence, Comparator comparator) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(comparator, "comparator");
        Iterator f182958a = sequence.getF182958a();
        if (!f182958a.hasNext()) {
            return null;
        }
        Object next = f182958a.next();
        while (f182958a.hasNext()) {
            Object next2 = f182958a.next();
            if (comparator.compare(next, next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    /* JADX INFO: renamed from: H */
    public static Sequence m157800H(Sequence sequence, Iterable elements) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(elements, "elements");
        return SequencesKt__SequencesKt.m157782f(SequencesKt.m157788l(sequence, CollectionsKt.m151120g0(elements)));
    }

    /* JADX INFO: renamed from: I */
    public static Sequence m157801I(Sequence sequence, Object obj) {
        Intrinsics.m151744j(sequence, "<this>");
        return SequencesKt__SequencesKt.m157782f(SequencesKt.m157788l(sequence, SequencesKt.m157788l(obj)));
    }

    /* JADX INFO: renamed from: J */
    public static Sequence m157802J(final Sequence sequence, final Comparator comparator) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(comparator, "comparator");
        return new Sequence<Object>() { // from class: kotlin.sequences.SequencesKt___SequencesKt$sortedWith$1
            @Override // kotlin.sequences.Sequence
            /* JADX INFO: renamed from: iterator */
            public Iterator getF182958a() {
                List listP = SequencesKt.m157808P(sequence);
                CollectionsKt.m151059D(listP, comparator);
                return listP.iterator();
            }
        };
    }

    /* JADX INFO: renamed from: K */
    public static int m157803K(Sequence sequence) {
        Intrinsics.m151744j(sequence, "<this>");
        Iterator f182958a = sequence.getF182958a();
        int iIntValue = 0;
        while (f182958a.hasNext()) {
            iIntValue += ((Number) f182958a.next()).intValue();
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: L */
    public static Sequence m157804L(Sequence sequence, int i3) {
        Intrinsics.m151744j(sequence, "<this>");
        if (i3 >= 0) {
            if (i3 == 0) {
                return SequencesKt.m157781e();
            }
            return sequence instanceof DropTakeSequence ? ((DropTakeSequence) sequence).mo157748b(i3) : new TakeSequence(sequence, i3);
        }
        throw new IllegalArgumentException(("Requested element count " + i3 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: M */
    public static Sequence m157805M(Sequence sequence, Function1 predicate) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(predicate, "predicate");
        return new TakeWhileSequence(sequence, predicate);
    }

    /* JADX INFO: renamed from: N */
    public static final Collection m157806N(Sequence sequence, Collection destination) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(destination, "destination");
        Iterator f182958a = sequence.getF182958a();
        while (f182958a.hasNext()) {
            destination.add(f182958a.next());
        }
        return destination;
    }

    /* JADX INFO: renamed from: O */
    public static List m157807O(Sequence sequence) {
        Intrinsics.m151744j(sequence, "<this>");
        Iterator f182958a = sequence.getF182958a();
        if (!f182958a.hasNext()) {
            return CollectionsKt.m151042n();
        }
        Object next = f182958a.next();
        if (!f182958a.hasNext()) {
            return CollectionsKt.m151033e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (f182958a.hasNext()) {
            arrayList.add(f182958a.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P */
    public static List m157808P(Sequence sequence) {
        Intrinsics.m151744j(sequence, "<this>");
        return (List) m157806N(sequence, new ArrayList());
    }

    /* JADX INFO: renamed from: Q */
    public static Set m157809Q(Sequence sequence) {
        Intrinsics.m151744j(sequence, "<this>");
        Iterator f182958a = sequence.getF182958a();
        if (!f182958a.hasNext()) {
            return SetsKt.m151242e();
        }
        Object next = f182958a.next();
        if (!f182958a.hasNext()) {
            return SetsKt.m151241d(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (f182958a.hasNext()) {
            linkedHashSet.add(f182958a.next());
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: R */
    public static Sequence m157810R(Sequence sequence, Sequence other) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(other, "other");
        return new MergingSequence(sequence, other, new Function2<Object, Object, Pair<Object, Object>>() { // from class: kotlin.sequences.SequencesKt___SequencesKt$zip$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Pair invoke(Object obj, Object obj2) {
                return TuplesKt.m150704a(obj, obj2);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public static Iterable m157811n(Sequence sequence) {
        Intrinsics.m151744j(sequence, "<this>");
        return new SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1(sequence);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m157812o(Sequence sequence, Object obj) {
        Intrinsics.m151744j(sequence, "<this>");
        return m157822y(sequence, obj) >= 0;
    }

    /* JADX INFO: renamed from: p */
    public static int m157813p(Sequence sequence) {
        Intrinsics.m151744j(sequence, "<this>");
        Iterator f182958a = sequence.getF182958a();
        int i3 = 0;
        while (f182958a.hasNext()) {
            f182958a.next();
            i3++;
            if (i3 < 0) {
                CollectionsKt.m151051w();
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: q */
    public static Sequence m157814q(Sequence sequence, int i3) {
        Intrinsics.m151744j(sequence, "<this>");
        if (i3 >= 0) {
            if (i3 == 0) {
                return sequence;
            }
            return sequence instanceof DropTakeSequence ? ((DropTakeSequence) sequence).mo157747a(i3) : new DropSequence(sequence, i3);
        }
        throw new IllegalArgumentException(("Requested element count " + i3 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: r */
    public static Sequence m157815r(Sequence sequence, Function1 predicate) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(predicate, "predicate");
        return new FilteringSequence(sequence, true, predicate);
    }

    /* JADX INFO: renamed from: s */
    public static Sequence m157816s(Sequence sequence, Function1 predicate) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(predicate, "predicate");
        return new FilteringSequence(sequence, false, predicate);
    }

    /* JADX INFO: renamed from: t */
    public static Sequence m157817t(Sequence sequence) {
        Intrinsics.m151744j(sequence, "<this>");
        Sequence sequenceS = SequencesKt.m157816s(sequence, new Function1<Object, Boolean>() { // from class: kotlin.sequences.SequencesKt___SequencesKt$filterNotNull$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(Object obj) {
                return Boolean.valueOf(obj == null);
            }
        });
        Intrinsics.m151742h(sequenceS, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return sequenceS;
    }

    /* JADX INFO: renamed from: u */
    public static Object m157818u(Sequence sequence) {
        Intrinsics.m151744j(sequence, "<this>");
        Iterator f182958a = sequence.getF182958a();
        if (f182958a.hasNext()) {
            return f182958a.next();
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    /* JADX INFO: renamed from: v */
    public static Object m157819v(Sequence sequence) {
        Intrinsics.m151744j(sequence, "<this>");
        Iterator f182958a = sequence.getF182958a();
        if (f182958a.hasNext()) {
            return f182958a.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public static Sequence m157820w(Sequence sequence, Function1 transform) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(transform, "transform");
        return new FlatteningSequence(sequence, transform, SequencesKt___SequencesKt$flatMap$2.f180326b);
    }

    /* JADX INFO: renamed from: x */
    public static Sequence m157821x(Sequence sequence, Function1 transform) {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(transform, "transform");
        return new FlatteningSequence(sequence, transform, SequencesKt___SequencesKt$flatMap$1.f180325b);
    }

    /* JADX INFO: renamed from: y */
    public static final int m157822y(Sequence sequence, Object obj) {
        Intrinsics.m151744j(sequence, "<this>");
        int i3 = 0;
        for (Object obj2 : sequence) {
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            if (Intrinsics.m151739e(obj, obj2)) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: z */
    public static final Appendable m157823z(Sequence sequence, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i3, CharSequence truncated, Function1 function1) throws IOException {
        Intrinsics.m151744j(sequence, "<this>");
        Intrinsics.m151744j(buffer, "buffer");
        Intrinsics.m151744j(separator, "separator");
        Intrinsics.m151744j(prefix, "prefix");
        Intrinsics.m151744j(postfix, "postfix");
        Intrinsics.m151744j(truncated, "truncated");
        buffer.append(prefix);
        int i4 = 0;
        for (Object obj : sequence) {
            i4++;
            if (i4 > 1) {
                buffer.append(separator);
            }
            if (i3 >= 0 && i4 > i3) {
                break;
            }
            StringsKt.m157934a(buffer, obj, function1);
        }
        if (i3 >= 0 && i4 > i3) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }
}
