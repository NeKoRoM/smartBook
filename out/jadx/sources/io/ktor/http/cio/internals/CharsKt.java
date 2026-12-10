package io.ktor.http.cio.internals;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.http.HttpMethod;
import io.ktor.utils.p391io.ByteWriteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0016\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a'\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\b\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\r\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\n*\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a\u001f\u0010\u0012\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\" \u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"\"\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&\"\u001a\u0010,\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010)\u001a\u0004\b*\u0010+\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006-"}, m150671d2 = {"", "", "start", TtmlNode.END, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/CharSequence;II)I", "other", "", "a", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Z", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/CharSequence;)J", "i", "j", "Lio/ktor/utils/io/ByteWriteChannel;", "value", "", "l", "(Lio/ktor/utils/io/ByteWriteChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s", "idx", "", "f", "(Ljava/lang/CharSequence;I)Ljava/lang/Void;", "cs", "h", "(Ljava/lang/CharSequence;I)V", "g", "(Ljava/lang/CharSequence;)V", "Lio/ktor/http/cio/internals/AsciiCharTree;", "Lio/ktor/http/HttpMethod;", "Lio/ktor/http/cio/internals/AsciiCharTree;", "c", "()Lio/ktor/http/cio/internals/AsciiCharTree;", "DefaultHttpMethods", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "[J", "HexTable", "", "[B", "getHexLetterTable", "()[B", "HexLetterTable", "ktor-http-cio"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CharsKt {

    /* JADX INFO: renamed from: a */
    private static final AsciiCharTree f168274a = AsciiCharTree.INSTANCE.m147425b(HttpMethod.INSTANCE.m147040a(), new Function1<HttpMethod, Integer>() { // from class: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(HttpMethod it) {
            Intrinsics.m151744j(it, "it");
            return Integer.valueOf(it.getValue().length());
        }
    }, new Function2<HttpMethod, Integer, Character>() { // from class: io.ktor.http.cio.internals.CharsKt$DefaultHttpMethods$2
        /* JADX INFO: renamed from: b */
        public final Character m147466b(HttpMethod m2, int i3) {
            Intrinsics.m151744j(m2, "m");
            return Character.valueOf(m2.getValue().charAt(i3));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m147466b((HttpMethod) obj, ((Number) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: b */
    private static final long[] f168275b;

    /* JADX INFO: renamed from: c */
    private static final byte[] f168276c;

    /* JADX WARN: Code duplicated, block: B:14:0x0050 A[PHI: r6
      0x0050: PHI (r6v2 long) = (r6v1 long), (r6v0 long) binds: [B:18:0x005e, B:13:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        long j3;
        IntRange intRange = new IntRange(0, 255);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iMo2657a = ((IntIterator) it).mo2657a();
            if (48 > iMo2657a || iMo2657a >= 58) {
                long j4 = iMo2657a;
                long j5 = 97;
                if (j4 < 97 || j4 > 102) {
                    j5 = 65;
                    if (j4 < 65 || j4 > 70) {
                        j3 = -1;
                    } else {
                        j3 = (j4 - j5) + ((long) 10);
                    }
                } else {
                    j3 = (j4 - j5) + ((long) 10);
                }
            } else {
                j3 = ((long) iMo2657a) - 48;
            }
            arrayList.add(Long.valueOf(j3));
        }
        f168275b = CollectionsKt.m151139p1(arrayList);
        IntRange intRange2 = new IntRange(0, 15);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(intRange2, 10));
        Iterator<Integer> it2 = intRange2.iterator();
        while (it2.hasNext()) {
            int iMo2657a2 = ((IntIterator) it2).mo2657a();
            arrayList2.add(Byte.valueOf((byte) (iMo2657a2 < 10 ? iMo2657a2 + 48 : (char) (((char) (iMo2657a2 + 97)) - '\n'))));
        }
        f168276c = CollectionsKt.m151125i1(arrayList2);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m147453a(CharSequence charSequence, int i3, int i4, CharSequence other) {
        Intrinsics.m151744j(charSequence, "<this>");
        Intrinsics.m151744j(other, "other");
        if (i4 - i3 != other.length()) {
            return false;
        }
        for (int i5 = i3; i5 < i4; i5++) {
            int iCharAt = charSequence.charAt(i5);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            int iCharAt2 = other.charAt(i5 - i3);
            if (65 <= iCharAt2 && iCharAt2 < 91) {
                iCharAt2 += 32;
            }
            if (iCharAt != iCharAt2) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m147454b(CharSequence charSequence, int i3, int i4, CharSequence charSequence2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = charSequence.length();
        }
        return m147453a(charSequence, i3, i4, charSequence2);
    }

    /* JADX INFO: renamed from: c */
    public static final AsciiCharTree m147455c() {
        return f168274a;
    }

    /* JADX INFO: renamed from: d */
    public static final int m147456d(CharSequence charSequence, int i3, int i4) {
        Intrinsics.m151744j(charSequence, "<this>");
        int i5 = 0;
        while (i3 < i4) {
            int iCharAt = charSequence.charAt(i3);
            if (65 <= iCharAt && iCharAt < 91) {
                iCharAt += 32;
            }
            i5 = (i5 * 31) + iCharAt;
            i3++;
        }
        return i5;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m147457e(CharSequence charSequence, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = charSequence.length();
        }
        return m147456d(charSequence, i3, i4);
    }

    /* JADX INFO: renamed from: f */
    private static final Void m147458f(CharSequence charSequence, int i3) {
        throw new NumberFormatException("Invalid HEX number: " + ((Object) charSequence) + ", wrong digit: " + charSequence.charAt(i3));
    }

    /* JADX INFO: renamed from: g */
    private static final void m147459g(CharSequence charSequence) {
        throw new NumberFormatException("Invalid number " + ((Object) charSequence) + ": too large for Long type");
    }

    /* JADX INFO: renamed from: h */
    private static final void m147460h(CharSequence charSequence, int i3) {
        throw new NumberFormatException("Invalid number: " + ((Object) charSequence) + ", wrong digit: " + charSequence.charAt(i3) + " at position " + i3);
    }

    /* JADX INFO: renamed from: i */
    public static final long m147461i(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        int length = charSequence.length();
        if (length > 19) {
            m147459g(charSequence);
        }
        if (length == 19) {
            return m147462j(charSequence);
        }
        long j3 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            long jCharAt = ((long) charSequence.charAt(i3)) - 48;
            if (jCharAt < 0 || jCharAt > 9) {
                m147460h(charSequence, i3);
            }
            j3 = (j3 << 3) + (j3 << 1) + jCharAt;
        }
        return j3;
    }

    /* JADX INFO: renamed from: j */
    private static final long m147462j(CharSequence charSequence) {
        int length = charSequence.length();
        long j3 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            long jCharAt = ((long) charSequence.charAt(i3)) - 48;
            if (jCharAt < 0 || jCharAt > 9) {
                m147460h(charSequence, i3);
            }
            j3 = (j3 << 3) + (j3 << 1) + jCharAt;
            if (j3 < 0) {
                m147459g(charSequence);
            }
        }
        return j3;
    }

    /* JADX INFO: renamed from: k */
    public static final long m147463k(CharSequence charSequence) {
        Intrinsics.m151744j(charSequence, "<this>");
        long[] jArr = f168275b;
        int length = charSequence.length();
        long j3 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int iCharAt = charSequence.charAt(i3) & 65535;
            long j4 = iCharAt < 255 ? jArr[iCharAt] : -1L;
            if (j4 == -1) {
                m147458f(charSequence, i3);
                throw new KotlinNothingValueException();
            }
            j3 = (j3 << 4) | j4;
        }
        return j3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public static final Object m147464l(ByteWriteChannel byteWriteChannel, int i3, Continuation continuation) {
        CharsKt$writeIntHex$1 charsKt$writeIntHex$1;
        byte[] bArr;
        int i4;
        if (continuation instanceof CharsKt$writeIntHex$1) {
            charsKt$writeIntHex$1 = (CharsKt$writeIntHex$1) continuation;
            int i5 = charsKt$writeIntHex$1.f168284q;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                charsKt$writeIntHex$1.f168284q = i5 - Integer.MIN_VALUE;
            } else {
                charsKt$writeIntHex$1 = new CharsKt$writeIntHex$1(continuation);
            }
        } else {
            charsKt$writeIntHex$1 = new CharsKt$writeIntHex$1(continuation);
        }
        Object obj = charsKt$writeIntHex$1.f168283p;
        Object objF = IntrinsicsKt.m151432f();
        int i6 = charsKt$writeIntHex$1.f168284q;
        if (i6 != 0) {
            if (i6 != 1 && i6 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i7 = charsKt$writeIntHex$1.f168282o;
            i3 = charsKt$writeIntHex$1.f168281n;
            bArr = (byte[]) charsKt$writeIntHex$1.f168280m;
            ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) charsKt$writeIntHex$1.f168279l;
            ResultKt.m150695b(obj);
            i4 = i7;
            byteWriteChannel = byteWriteChannel2;
            break;
        }
        ResultKt.m150695b(obj);
        if (i3 <= 0) {
            throw new IllegalArgumentException("Does only work for positive numbers");
        }
        bArr = f168276c;
        int i8 = 0;
        while (true) {
            i4 = i8 + 1;
            if (i8 >= 8) {
                break;
            }
            int i9 = i3 >>> 28;
            i3 <<= 4;
            if (i9 != 0) {
                byte b3 = bArr[i9];
                charsKt$writeIntHex$1.f168279l = byteWriteChannel;
                charsKt$writeIntHex$1.f168280m = bArr;
                charsKt$writeIntHex$1.f168281n = i3;
                charsKt$writeIntHex$1.f168282o = i4;
                charsKt$writeIntHex$1.f168284q = 1;
                if (byteWriteChannel.mo148416E(b3, charsKt$writeIntHex$1) != objF) {
                    break;
                }
                return objF;
            }
            i8 = i4;
        }
        while (true) {
            int i10 = i4 + 1;
            if (i4 >= 8) {
                return Unit.f175455a;
            }
            int i11 = i3 >>> 28;
            i3 <<= 4;
            byte b4 = bArr[i11];
            charsKt$writeIntHex$1.f168279l = byteWriteChannel;
            charsKt$writeIntHex$1.f168280m = bArr;
            charsKt$writeIntHex$1.f168281n = i3;
            charsKt$writeIntHex$1.f168282o = i10;
            charsKt$writeIntHex$1.f168284q = 2;
            if (byteWriteChannel.mo148416E(b4, charsKt$writeIntHex$1) == objF) {
                return objF;
            }
            i4 = i10;
        }
    }
}
