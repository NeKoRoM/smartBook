package kotlin.collections;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0094\u0001\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\r\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002*\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000e\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000f\u001aS\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a9\u0010\u0017\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00162\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a9\u0010\u0019\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a9\u0010\u001c\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u001b2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a9\u0010\u001e\u001a\u00020\t*\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a9\u0010!\u001a\u00020 *\u00020 2\u0006\u0010\u0010\u001a\u00020 2\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006H\u0007¢\u0006\u0004\b!\u0010\"\u001a5\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0001¢\u0006\u0004\b#\u0010$\u001a#\u0010%\u001a\u00020\u0016*\u00020\u00162\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0001¢\u0006\u0004\b%\u0010&\u001a9\u0010(\u001a\u00020'\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00028\u00002\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)\u001a-\u0010+\u001a\u00020'*\u00020\u00162\u0006\u0010\u000b\u001a\u00020*2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,\u001a-\u0010-\u001a\u00020'*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b-\u0010.\u001a-\u00100\u001a\u00020'*\u00020\u001b2\u0006\u0010\u000b\u001a\u00020/2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b0\u00101\u001a.\u00102\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u000b\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b2\u00103\u001a\u001c\u00104\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b4\u00105\u001a4\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u00107\u001a\b\u0012\u0004\u0012\u00028\u000006H\u0086\u0002¢\u0006\u0004\b8\u00109\u001a6\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\b:\u0010;\u001a\u001c\u0010<\u001a\u00020\u0016*\u00020\u00162\u0006\u00107\u001a\u00020\u0016H\u0086\u0002¢\u0006\u0004\b<\u0010=\u001a\u001c\u0010>\u001a\u00020\u0005*\u00020\u00052\u0006\u00107\u001a\u00020\u0005H\u0086\u0002¢\u0006\u0004\b>\u0010?\u001a\u001c\u0010@\u001a\u00020\u001b*\u00020\u001b2\u0006\u00107\u001a\u00020\u001bH\u0086\u0002¢\u0006\u0004\b@\u0010A\u001a\u001c\u0010B\u001a\u00020\t*\u00020\t2\u0006\u00107\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\bB\u0010C\u001a\u001c\u0010E\u001a\u00020D*\u00020D2\u0006\u00107\u001a\u00020DH\u0086\u0002¢\u0006\u0004\bE\u0010F\u001a\u001c\u0010H\u001a\u00020G*\u00020G2\u0006\u00107\u001a\u00020GH\u0086\u0002¢\u0006\u0004\bH\u0010I\u001a\u001f\u0010J\u001a\u00020'\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bJ\u0010K\u001a%\u0010L\u001a\u00020'*\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\bL\u0010M\u001a;\u0010Q\u001a\u00020'\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010P\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Nj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`O¢\u0006\u0004\bQ\u0010R\u001aO\u0010S\u001a\u00020'\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u0010P\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000Nj\n\u0012\u0006\b\u0000\u0012\u00028\u0000`O2\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\bS\u0010T\u001a\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u0005¢\u0006\u0004\bU\u0010V\u001a\u0017\u0010W\u001a\b\u0012\u0004\u0012\u00020/0\u0001*\u00020\u001b¢\u0006\u0004\bW\u0010X\u001a\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020\n0\u0001*\u00020\t¢\u0006\u0004\bY\u0010Z\u001a\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020[0\u0001*\u00020D¢\u0006\u0004\b\u0000\u0010\\\u001a\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\u0001*\u00020G¢\u0006\u0004\b^\u0010_\u001a/\u0010b\u001a\b\u0012\u0004\u0012\u00028\u00000a\"\u000e\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000`*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\bb\u0010c¨\u0006d"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "g", "([Ljava/lang/Object;)Ljava/util/List;", "", "", "f", "([I)Ljava/util/List;", "", "", "element", "fromIndex", "toIndex", "h", "([FFII)I", "destination", "destinationOffset", "startIndex", "endIndex", "o", "([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;", "", "j", "([B[BIII)[B", "m", "([I[IIII)[I", "", C13832nb.f102296q, "([J[JIII)[J", "l", "([F[FIII)[F", "", CampaignEx.JSON_KEY_AD_K, "([C[CIII)[C", "u", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "t", "([BII)[B", "", "y", "([Ljava/lang/Object;Ljava/lang/Object;II)V", "", "v", "([BBII)V", "w", "([IIII)V", "", "x", "([JJII)V", "J", "([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "([II)[I", "", "elements", "K", "([Ljava/lang/Object;Ljava/util/Collection;)[Ljava/lang/Object;", "L", "([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;", "D", "([B[B)[B", "H", "([I[I)[I", "I", "([J[J)[J", "F", "([F[F)[F", "", "E", "([D[D)[D", "", "M", "([Z[Z)[Z", "O", "([Ljava/lang/Object;)V", "N", "([III)V", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "P", "([Ljava/lang/Object;Ljava/util/Comparator;)V", "Q", "([Ljava/lang/Object;Ljava/util/Comparator;II)V", "V", "([I)[Ljava/lang/Integer;", "W", "([J)[Ljava/lang/Long;", "U", "([F)[Ljava/lang/Float;", "", "([D)[Ljava/lang/Double;", "", "S", "([Z)[Ljava/lang/Boolean;", "", "Ljava/util/SortedSet;", "R", "([Ljava/lang/Comparable;)Ljava/util/SortedSet;", "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/collections/ArraysKt")
@SourceDebugExtension
public class ArraysKt___ArraysJvmKt extends ArraysKt__ArraysKt {
    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m150846A(int[] iArr, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i4 = 0;
        }
        if ((i6 & 4) != 0) {
            i5 = iArr.length;
        }
        ArraysKt.m150886w(iArr, i3, i4, i5);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m150847B(long[] jArr, long j3, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = jArr.length;
        }
        m150887x(jArr, j3, i3, i4);
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m150848C(Object[] objArr, Object obj, int i3, int i4, int i5, Object obj2) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = objArr.length;
        }
        ArraysKt.m150888y(objArr, obj, i3, i4);
    }

    /* JADX INFO: renamed from: D */
    public static byte[] m150849D(byte[] bArr, byte[] elements) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(elements, "elements");
        int length = bArr.length;
        int length2 = elements.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(elements, 0, bArrCopyOf, length, length2);
        Intrinsics.m151741g(bArrCopyOf);
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: E */
    public static double[] m150850E(double[] dArr, double[] elements) {
        Intrinsics.m151744j(dArr, "<this>");
        Intrinsics.m151744j(elements, "elements");
        int length = dArr.length;
        int length2 = elements.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, length + length2);
        System.arraycopy(elements, 0, dArrCopyOf, length, length2);
        Intrinsics.m151741g(dArrCopyOf);
        return dArrCopyOf;
    }

    /* JADX INFO: renamed from: F */
    public static float[] m150851F(float[] fArr, float[] elements) {
        Intrinsics.m151744j(fArr, "<this>");
        Intrinsics.m151744j(elements, "elements");
        int length = fArr.length;
        int length2 = elements.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + length2);
        System.arraycopy(elements, 0, fArrCopyOf, length, length2);
        Intrinsics.m151741g(fArrCopyOf);
        return fArrCopyOf;
    }

    /* JADX INFO: renamed from: G */
    public static int[] m150852G(int[] iArr, int i3) {
        Intrinsics.m151744j(iArr, "<this>");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
        iArrCopyOf[length] = i3;
        Intrinsics.m151741g(iArrCopyOf);
        return iArrCopyOf;
    }

    /* JADX INFO: renamed from: H */
    public static int[] m150853H(int[] iArr, int[] elements) {
        Intrinsics.m151744j(iArr, "<this>");
        Intrinsics.m151744j(elements, "elements");
        int length = iArr.length;
        int length2 = elements.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(elements, 0, iArrCopyOf, length, length2);
        Intrinsics.m151741g(iArrCopyOf);
        return iArrCopyOf;
    }

    /* JADX INFO: renamed from: I */
    public static long[] m150854I(long[] jArr, long[] elements) {
        Intrinsics.m151744j(jArr, "<this>");
        Intrinsics.m151744j(elements, "elements");
        int length = jArr.length;
        int length2 = elements.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + length2);
        System.arraycopy(elements, 0, jArrCopyOf, length, length2);
        Intrinsics.m151741g(jArrCopyOf);
        return jArrCopyOf;
    }

    /* JADX INFO: renamed from: J */
    public static Object[] m150855J(Object[] objArr, Object obj) {
        Intrinsics.m151744j(objArr, "<this>");
        int length = objArr.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + 1);
        objArrCopyOf[length] = obj;
        Intrinsics.m151741g(objArrCopyOf);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: K */
    public static Object[] m150856K(Object[] objArr, Collection elements) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(elements, "elements");
        int length = objArr.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, elements.size() + length);
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        Intrinsics.m151741g(objArrCopyOf);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: L */
    public static Object[] m150857L(Object[] objArr, Object[] elements) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(elements, "elements");
        int length = objArr.length;
        int length2 = elements.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + length2);
        System.arraycopy(elements, 0, objArrCopyOf, length, length2);
        Intrinsics.m151741g(objArrCopyOf);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: M */
    public static boolean[] m150858M(boolean[] zArr, boolean[] elements) {
        Intrinsics.m151744j(zArr, "<this>");
        Intrinsics.m151744j(elements, "elements");
        int length = zArr.length;
        int length2 = elements.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + length2);
        System.arraycopy(elements, 0, zArrCopyOf, length, length2);
        Intrinsics.m151741g(zArrCopyOf);
        return zArrCopyOf;
    }

    /* JADX INFO: renamed from: N */
    public static void m150859N(int[] iArr, int i3, int i4) {
        Intrinsics.m151744j(iArr, "<this>");
        Arrays.sort(iArr, i3, i4);
    }

    /* JADX INFO: renamed from: O */
    public static void m150860O(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        if (objArr.length > 1) {
            Arrays.sort(objArr);
        }
    }

    /* JADX INFO: renamed from: P */
    public static final void m150861P(Object[] objArr, Comparator comparator) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m150862Q(Object[] objArr, Comparator comparator, int i3, int i4) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(comparator, "comparator");
        Arrays.sort(objArr, i3, i4, comparator);
    }

    /* JADX INFO: renamed from: R */
    public static SortedSet m150863R(Comparable[] comparableArr) {
        Intrinsics.m151744j(comparableArr, "<this>");
        return (SortedSet) ArraysKt.m150995p1(comparableArr, new TreeSet());
    }

    /* JADX INFO: renamed from: S */
    public static Boolean[] m150864S(boolean[] zArr) {
        Intrinsics.m151744j(zArr, "<this>");
        Boolean[] boolArr = new Boolean[zArr.length];
        int length = zArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            boolArr[i3] = Boolean.valueOf(zArr[i3]);
        }
        return boolArr;
    }

    /* JADX INFO: renamed from: T */
    public static Double[] m150865T(double[] dArr) {
        Intrinsics.m151744j(dArr, "<this>");
        Double[] dArr2 = new Double[dArr.length];
        int length = dArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            dArr2[i3] = Double.valueOf(dArr[i3]);
        }
        return dArr2;
    }

    /* JADX INFO: renamed from: U */
    public static Float[] m150866U(float[] fArr) {
        Intrinsics.m151744j(fArr, "<this>");
        Float[] fArr2 = new Float[fArr.length];
        int length = fArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            fArr2[i3] = Float.valueOf(fArr[i3]);
        }
        return fArr2;
    }

    /* JADX INFO: renamed from: V */
    public static Integer[] m150867V(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        Integer[] numArr = new Integer[iArr.length];
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            numArr[i3] = Integer.valueOf(iArr[i3]);
        }
        return numArr;
    }

    /* JADX INFO: renamed from: W */
    public static Long[] m150868W(long[] jArr) {
        Intrinsics.m151744j(jArr, "<this>");
        Long[] lArr = new Long[jArr.length];
        int length = jArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            lArr[i3] = Long.valueOf(jArr[i3]);
        }
        return lArr;
    }

    /* JADX INFO: renamed from: f */
    public static List m150869f(int[] iArr) {
        Intrinsics.m151744j(iArr, "<this>");
        return new ArraysKt___ArraysJvmKt$asList$3(iArr);
    }

    /* JADX INFO: renamed from: g */
    public static List m150870g(Object[] objArr) {
        Intrinsics.m151744j(objArr, "<this>");
        List listM151027a = ArraysUtilJVM.m151027a(objArr);
        Intrinsics.m151743i(listM151027a, "asList(...)");
        return listM151027a;
    }

    /* JADX INFO: renamed from: h */
    public static final int m150871h(float[] fArr, float f3, int i3, int i4) {
        Intrinsics.m151744j(fArr, "<this>");
        return Arrays.binarySearch(fArr, i3, i4, f3);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ int m150872i(float[] fArr, float f3, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = fArr.length;
        }
        return m150871h(fArr, f3, i3, i4);
    }

    /* JADX INFO: renamed from: j */
    public static byte[] m150873j(byte[] bArr, byte[] destination, int i3, int i4, int i5) {
        Intrinsics.m151744j(bArr, "<this>");
        Intrinsics.m151744j(destination, "destination");
        System.arraycopy(bArr, i4, destination, i3, i5 - i4);
        return destination;
    }

    /* JADX INFO: renamed from: k */
    public static char[] m150874k(char[] cArr, char[] destination, int i3, int i4, int i5) {
        Intrinsics.m151744j(cArr, "<this>");
        Intrinsics.m151744j(destination, "destination");
        System.arraycopy(cArr, i4, destination, i3, i5 - i4);
        return destination;
    }

    /* JADX INFO: renamed from: l */
    public static float[] m150875l(float[] fArr, float[] destination, int i3, int i4, int i5) {
        Intrinsics.m151744j(fArr, "<this>");
        Intrinsics.m151744j(destination, "destination");
        System.arraycopy(fArr, i4, destination, i3, i5 - i4);
        return destination;
    }

    /* JADX INFO: renamed from: m */
    public static int[] m150876m(int[] iArr, int[] destination, int i3, int i4, int i5) {
        Intrinsics.m151744j(iArr, "<this>");
        Intrinsics.m151744j(destination, "destination");
        System.arraycopy(iArr, i4, destination, i3, i5 - i4);
        return destination;
    }

    /* JADX INFO: renamed from: n */
    public static long[] m150877n(long[] jArr, long[] destination, int i3, int i4, int i5) {
        Intrinsics.m151744j(jArr, "<this>");
        Intrinsics.m151744j(destination, "destination");
        System.arraycopy(jArr, i4, destination, i3, i5 - i4);
        return destination;
    }

    /* JADX INFO: renamed from: o */
    public static Object[] m150878o(Object[] objArr, Object[] destination, int i3, int i4, int i5) {
        Intrinsics.m151744j(objArr, "<this>");
        Intrinsics.m151744j(destination, "destination");
        System.arraycopy(objArr, i4, destination, i3, i5 - i4);
        return destination;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ byte[] m150879p(byte[] bArr, byte[] bArr2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i3 = 0;
        }
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = bArr.length;
        }
        return ArraysKt.m150873j(bArr, bArr2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ float[] m150880q(float[] fArr, float[] fArr2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i3 = 0;
        }
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = fArr.length;
        }
        return ArraysKt.m150875l(fArr, fArr2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ int[] m150881r(int[] iArr, int[] iArr2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i3 = 0;
        }
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = iArr.length;
        }
        return ArraysKt.m150876m(iArr, iArr2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ Object[] m150882s(Object[] objArr, Object[] objArr2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            i3 = 0;
        }
        if ((i6 & 4) != 0) {
            i4 = 0;
        }
        if ((i6 & 8) != 0) {
            i5 = objArr.length;
        }
        return ArraysKt.m150878o(objArr, objArr2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: t */
    public static byte[] m150883t(byte[] bArr, int i3, int i4) {
        Intrinsics.m151744j(bArr, "<this>");
        ArraysKt__ArraysJVMKt.m150842b(i4, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, i4);
        Intrinsics.m151743i(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: u */
    public static Object[] m150884u(Object[] objArr, int i3, int i4) {
        Intrinsics.m151744j(objArr, "<this>");
        ArraysKt__ArraysJVMKt.m150842b(i4, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i3, i4);
        Intrinsics.m151743i(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    /* JADX INFO: renamed from: v */
    public static final void m150885v(byte[] bArr, byte b3, int i3, int i4) {
        Intrinsics.m151744j(bArr, "<this>");
        Arrays.fill(bArr, i3, i4, b3);
    }

    /* JADX INFO: renamed from: w */
    public static void m150886w(int[] iArr, int i3, int i4, int i5) {
        Intrinsics.m151744j(iArr, "<this>");
        Arrays.fill(iArr, i4, i5, i3);
    }

    /* JADX INFO: renamed from: x */
    public static final void m150887x(long[] jArr, long j3, int i3, int i4) {
        Intrinsics.m151744j(jArr, "<this>");
        Arrays.fill(jArr, i3, i4, j3);
    }

    /* JADX INFO: renamed from: y */
    public static void m150888y(Object[] objArr, Object obj, int i3, int i4) {
        Intrinsics.m151744j(objArr, "<this>");
        Arrays.fill(objArr, i3, i4, obj);
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m150889z(byte[] bArr, byte b3, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = bArr.length;
        }
        m150885v(bArr, b3, i3, i4);
    }
}
