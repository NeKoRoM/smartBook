package okio.internal;

import com.json.C14128u3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Buffer;
import okio.ByteString;
import okio.C28473SegmentedByteString;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: okio.internal.-SegmentedByteString, reason: invalid class name */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a-\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u0017\u0010\u000e\u001a\u00020\u000f*\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0080\b\u001a\r\u0010\u0012\u001a\u00020\u0001*\u00020\bH\u0080\b\u001a\r\u0010\u0013\u001a\u00020\u0001*\u00020\bH\u0080\b\u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0001H\u0080\b\u001a-\u0010\u0017\u001a\u00020\u000f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a-\u0010\u0017\u001a\u00020\u000f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u001d\u0010\u001a\u001a\u00020\u0019*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\b\u001a\r\u0010\u001d\u001a\u00020\u000b*\u00020\bH\u0080\b\u001a%\u0010\u001e\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a]\u0010!\u001a\u00020\u0007*\u00020\b2K\u0010\"\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070#H\u0080\bø\u0001\u0000\u001aj\u0010!\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012K\u0010\"\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070#H\u0082\b\u001a\u0014\u0010'\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0001H\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006("}, m150671d2 = {"binarySearch", "", "", "value", "fromIndex", "toIndex", "commonCopyInto", "", "Lokio/SegmentedByteString;", "offset", "target", "", "targetOffset", "byteCount", "commonEquals", "", "other", "", "commonGetSize", "commonHashCode", "commonInternalGet", "", "pos", "commonRangeEquals", "otherOffset", "Lokio/ByteString;", "commonSubstring", "beginIndex", "endIndex", "commonToByteArray", "commonWrite", "buffer", "Lokio/Buffer;", "forEachSegment", "action", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "data", C14128u3.f103866i, "okio"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
@SourceDebugExtension
public final class SegmentedByteString {
    public static final int binarySearch(@NotNull int[] iArr, int i3, int i4, int i5) {
        Intrinsics.m151744j(iArr, "<this>");
        int i6 = i5 - 1;
        while (i4 <= i6) {
            int i7 = (i4 + i6) >>> 1;
            int i8 = iArr[i7];
            if (i8 < i3) {
                i4 = i7 + 1;
            } else {
                if (i8 <= i3) {
                    return i7;
                }
                i6 = i7 - 1;
            }
        }
        return (-i4) - 1;
    }

    public static final void commonCopyInto(@NotNull C28473SegmentedByteString c28473SegmentedByteString, int i3, @NotNull byte[] target, int i4, int i5) {
        Intrinsics.m151744j(c28473SegmentedByteString, "<this>");
        Intrinsics.m151744j(target, "target");
        long j3 = i5;
        okio.SegmentedByteString.checkOffsetAndCount(c28473SegmentedByteString.size(), i3, j3);
        okio.SegmentedByteString.checkOffsetAndCount(target.length, i4, j3);
        int i6 = i5 + i3;
        int iSegment = segment(c28473SegmentedByteString, i3);
        while (i3 < i6) {
            int i7 = iSegment == 0 ? 0 : c28473SegmentedByteString.getDirectory()[iSegment - 1];
            int i8 = c28473SegmentedByteString.getDirectory()[iSegment] - i7;
            int i9 = c28473SegmentedByteString.getDirectory()[c28473SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i6, i8 + i7) - i3;
            int i10 = i9 + (i3 - i7);
            ArraysKt.m150873j(c28473SegmentedByteString.getSegments()[iSegment], target, i4, i10, i10 + iMin);
            i4 += iMin;
            i3 += iMin;
            iSegment++;
        }
    }

    public static final boolean commonEquals(@NotNull C28473SegmentedByteString c28473SegmentedByteString, @Nullable Object obj) {
        Intrinsics.m151744j(c28473SegmentedByteString, "<this>");
        if (obj == c28473SegmentedByteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (byteString.size() == c28473SegmentedByteString.size() && c28473SegmentedByteString.rangeEquals(0, byteString, 0, c28473SegmentedByteString.size())) {
                return true;
            }
        }
        return false;
    }

    public static final int commonGetSize(@NotNull C28473SegmentedByteString c28473SegmentedByteString) {
        Intrinsics.m151744j(c28473SegmentedByteString, "<this>");
        return c28473SegmentedByteString.getDirectory()[c28473SegmentedByteString.getSegments().length - 1];
    }

    public static final int commonHashCode(@NotNull C28473SegmentedByteString c28473SegmentedByteString) {
        Intrinsics.m151744j(c28473SegmentedByteString, "<this>");
        int hashCode = c28473SegmentedByteString.getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int length = c28473SegmentedByteString.getSegments().length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i3 < length) {
            int i6 = c28473SegmentedByteString.getDirectory()[length + i3];
            int i7 = c28473SegmentedByteString.getDirectory()[i3];
            byte[] bArr = c28473SegmentedByteString.getSegments()[i3];
            int i8 = (i7 - i4) + i6;
            while (i6 < i8) {
                i5 = (i5 * 31) + bArr[i6];
                i6++;
            }
            i3++;
            i4 = i7;
        }
        c28473SegmentedByteString.setHashCode$okio(i5);
        return i5;
    }

    public static final byte commonInternalGet(@NotNull C28473SegmentedByteString c28473SegmentedByteString, int i3) {
        Intrinsics.m151744j(c28473SegmentedByteString, "<this>");
        okio.SegmentedByteString.checkOffsetAndCount(c28473SegmentedByteString.getDirectory()[c28473SegmentedByteString.getSegments().length - 1], i3, 1L);
        int iSegment = segment(c28473SegmentedByteString, i3);
        return c28473SegmentedByteString.getSegments()[iSegment][(i3 - (iSegment == 0 ? 0 : c28473SegmentedByteString.getDirectory()[iSegment - 1])) + c28473SegmentedByteString.getDirectory()[c28473SegmentedByteString.getSegments().length + iSegment]];
    }

    public static final boolean commonRangeEquals(@NotNull C28473SegmentedByteString c28473SegmentedByteString, int i3, @NotNull ByteString other, int i4, int i5) {
        Intrinsics.m151744j(c28473SegmentedByteString, "<this>");
        Intrinsics.m151744j(other, "other");
        if (i3 < 0 || i3 > c28473SegmentedByteString.size() - i5) {
            return false;
        }
        int i6 = i5 + i3;
        int iSegment = segment(c28473SegmentedByteString, i3);
        while (i3 < i6) {
            int i7 = iSegment == 0 ? 0 : c28473SegmentedByteString.getDirectory()[iSegment - 1];
            int i8 = c28473SegmentedByteString.getDirectory()[iSegment] - i7;
            int i9 = c28473SegmentedByteString.getDirectory()[c28473SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i6, i8 + i7) - i3;
            if (!other.rangeEquals(i4, c28473SegmentedByteString.getSegments()[iSegment], i9 + (i3 - i7), iMin)) {
                return false;
            }
            i4 += iMin;
            i3 += iMin;
            iSegment++;
        }
        return true;
    }

    public static final boolean commonRangeEquals(@NotNull C28473SegmentedByteString c28473SegmentedByteString, int i3, @NotNull byte[] other, int i4, int i5) {
        Intrinsics.m151744j(c28473SegmentedByteString, "<this>");
        Intrinsics.m151744j(other, "other");
        if (i3 < 0 || i3 > c28473SegmentedByteString.size() - i5 || i4 < 0 || i4 > other.length - i5) {
            return false;
        }
        int i6 = i5 + i3;
        int iSegment = segment(c28473SegmentedByteString, i3);
        while (i3 < i6) {
            int i7 = iSegment == 0 ? 0 : c28473SegmentedByteString.getDirectory()[iSegment - 1];
            int i8 = c28473SegmentedByteString.getDirectory()[iSegment] - i7;
            int i9 = c28473SegmentedByteString.getDirectory()[c28473SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i6, i8 + i7) - i3;
            if (!okio.SegmentedByteString.arrayRangeEquals(c28473SegmentedByteString.getSegments()[iSegment], i9 + (i3 - i7), other, i4, iMin)) {
                return false;
            }
            i4 += iMin;
            i3 += iMin;
            iSegment++;
        }
        return true;
    }

    @NotNull
    public static final ByteString commonSubstring(@NotNull C28473SegmentedByteString c28473SegmentedByteString, int i3, int i4) {
        Intrinsics.m151744j(c28473SegmentedByteString, "<this>");
        int iResolveDefaultParameter = okio.SegmentedByteString.resolveDefaultParameter(c28473SegmentedByteString, i4);
        if (i3 < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i3 + " < 0").toString());
        }
        if (iResolveDefaultParameter > c28473SegmentedByteString.size()) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " > length(" + c28473SegmentedByteString.size() + ')').toString());
        }
        int i5 = iResolveDefaultParameter - i3;
        if (i5 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iResolveDefaultParameter + " < beginIndex=" + i3).toString());
        }
        if (i3 == 0 && iResolveDefaultParameter == c28473SegmentedByteString.size()) {
            return c28473SegmentedByteString;
        }
        if (i3 == iResolveDefaultParameter) {
            return ByteString.EMPTY;
        }
        int iSegment = segment(c28473SegmentedByteString, i3);
        int iSegment2 = segment(c28473SegmentedByteString, iResolveDefaultParameter - 1);
        byte[][] bArr = (byte[][]) ArraysKt.m150884u(c28473SegmentedByteString.getSegments(), iSegment, iSegment2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iSegment <= iSegment2) {
            int i6 = iSegment;
            int i7 = 0;
            while (true) {
                iArr[i7] = Math.min(c28473SegmentedByteString.getDirectory()[i6] - i3, i5);
                int i8 = i7 + 1;
                iArr[i7 + bArr.length] = c28473SegmentedByteString.getDirectory()[c28473SegmentedByteString.getSegments().length + i6];
                if (i6 == iSegment2) {
                    break;
                }
                i6++;
                i7 = i8;
            }
        }
        int i9 = iSegment != 0 ? c28473SegmentedByteString.getDirectory()[iSegment - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i3 - i9);
        return new C28473SegmentedByteString(bArr, iArr);
    }

    @NotNull
    public static final byte[] commonToByteArray(@NotNull C28473SegmentedByteString c28473SegmentedByteString) {
        Intrinsics.m151744j(c28473SegmentedByteString, "<this>");
        byte[] bArr = new byte[c28473SegmentedByteString.size()];
        int length = c28473SegmentedByteString.getSegments().length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < length) {
            int i6 = c28473SegmentedByteString.getDirectory()[length + i3];
            int i7 = c28473SegmentedByteString.getDirectory()[i3];
            int i8 = i7 - i4;
            ArraysKt.m150873j(c28473SegmentedByteString.getSegments()[i3], bArr, i5, i6, i6 + i8);
            i5 += i8;
            i3++;
            i4 = i7;
        }
        return bArr;
    }

    public static final void commonWrite(@NotNull C28473SegmentedByteString c28473SegmentedByteString, @NotNull Buffer buffer, int i3, int i4) {
        Intrinsics.m151744j(c28473SegmentedByteString, "<this>");
        Intrinsics.m151744j(buffer, "buffer");
        int i5 = i3 + i4;
        int iSegment = segment(c28473SegmentedByteString, i3);
        while (i3 < i5) {
            int i6 = iSegment == 0 ? 0 : c28473SegmentedByteString.getDirectory()[iSegment - 1];
            int i7 = c28473SegmentedByteString.getDirectory()[iSegment] - i6;
            int i8 = c28473SegmentedByteString.getDirectory()[c28473SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i5, i7 + i6) - i3;
            int i9 = i8 + (i3 - i6);
            Segment segment = new Segment(c28473SegmentedByteString.getSegments()[iSegment], i9, i9 + iMin, true, false);
            Segment segment2 = buffer.head;
            if (segment2 == null) {
                segment.prev = segment;
                segment.next = segment;
                buffer.head = segment;
            } else {
                Intrinsics.m151741g(segment2);
                Segment segment3 = segment2.prev;
                Intrinsics.m151741g(segment3);
                segment3.push(segment);
            }
            i3 += iMin;
            iSegment++;
        }
        buffer.setSize$okio(buffer.size() + ((long) i4));
    }

    private static final void forEachSegment(C28473SegmentedByteString c28473SegmentedByteString, int i3, int i4, Function3<? super byte[], ? super Integer, ? super Integer, Unit> function3) {
        int iSegment = segment(c28473SegmentedByteString, i3);
        while (i3 < i4) {
            int i5 = iSegment == 0 ? 0 : c28473SegmentedByteString.getDirectory()[iSegment - 1];
            int i6 = c28473SegmentedByteString.getDirectory()[iSegment] - i5;
            int i7 = c28473SegmentedByteString.getDirectory()[c28473SegmentedByteString.getSegments().length + iSegment];
            int iMin = Math.min(i4, i6 + i5) - i3;
            function3.invoke(c28473SegmentedByteString.getSegments()[iSegment], Integer.valueOf(i7 + (i3 - i5)), Integer.valueOf(iMin));
            i3 += iMin;
            iSegment++;
        }
    }

    public static final void forEachSegment(@NotNull C28473SegmentedByteString c28473SegmentedByteString, @NotNull Function3<? super byte[], ? super Integer, ? super Integer, Unit> action) {
        Intrinsics.m151744j(c28473SegmentedByteString, "<this>");
        Intrinsics.m151744j(action, "action");
        int length = c28473SegmentedByteString.getSegments().length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = c28473SegmentedByteString.getDirectory()[length + i3];
            int i6 = c28473SegmentedByteString.getDirectory()[i3];
            action.invoke(c28473SegmentedByteString.getSegments()[i3], Integer.valueOf(i5), Integer.valueOf(i6 - i4));
            i3++;
            i4 = i6;
        }
    }

    public static final int segment(@NotNull C28473SegmentedByteString c28473SegmentedByteString, int i3) {
        Intrinsics.m151744j(c28473SegmentedByteString, "<this>");
        int iBinarySearch = binarySearch(c28473SegmentedByteString.getDirectory(), i3 + 1, 0, c28473SegmentedByteString.getSegments().length);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }
}
