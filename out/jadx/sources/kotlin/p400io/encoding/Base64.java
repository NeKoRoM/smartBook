package kotlin.p400io.encoding;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.collections.AbstractList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import okio.Utf8;

/* JADX INFO: loaded from: classes12.dex */
@ExperimentalEncodingApi
@SinceKotlin
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0002\b\u0013\b\u0017\u0018\u0000 \u00192\u00020\u0001:\u000267B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J;\u0010!\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b!\u0010\u0013J)\u0010\"\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J;\u0010$\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b$\u0010\u0013J)\u0010&\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020%2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b&\u0010'J7\u0010(\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b(\u0010\u0013J\u0017\u0010*\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000eH\u0000¢\u0006\u0004\b*\u0010+J'\u0010,\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b,\u0010\u001cJ'\u0010-\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b-\u0010'J'\u0010.\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0000¢\u0006\u0004\b.\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u00100\u001a\u0004\b2\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u00103\u001a\u0004\b4\u00105¨\u00068"}, m150671d2 = {"Lkotlin/io/encoding/Base64;", "", "", "isUrlSafe", "isMimeScheme", "Lkotlin/io/encoding/Base64$PaddingOption;", "paddingOption", "<init>", "(ZZLkotlin/io/encoding/Base64$PaddingOption;)V", "r", "()Z", "", "source", "destination", "", "destinationOffset", "startIndex", "endIndex", "j", "([B[BIII)I", "padIndex", "byteStart", TtmlNode.TAG_P, "([BIII)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)V", "s", "([BII)I", "destinationSize", "capacityNeeded", "c", "(III)V", "m", "g", "([BII)[B", CampaignEx.JSON_KEY_AD_K, "", "f", "(Ljava/lang/CharSequence;II)[B", C13832nb.f102296q, "sourceSize", "o", "(I)I", "l", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "a", "Z", "isUrlSafe$kotlin_stdlib", CampaignEx.JSON_KEY_AD_Q, "Lkotlin/io/encoding/Base64$PaddingOption;", "getPaddingOption$kotlin_stdlib", "()Lkotlin/io/encoding/Base64$PaddingOption;", "Default", "PaddingOption", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public class Base64 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    private static final byte[] f175797e = {Ascii.f52480CR, 10};

    /* JADX INFO: renamed from: f */
    private static final Base64 f175798f;

    /* JADX INFO: renamed from: g */
    private static final Base64 f175799g;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean isUrlSafe;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean isMimeScheme;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final PaddingOption paddingOption;

    /* JADX INFO: renamed from: kotlin.io.encoding.Base64$Default, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00108\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, m150671d2 = {"Lkotlin/io/encoding/Base64$Default;", "Lkotlin/io/encoding/Base64;", "<init>", "()V", "", "mimeLineSeparatorSymbols", "[B", "t", "()[B", "", "bitsPerByte", "I", "bitsPerSymbol", "bytesPerGroup", "mimeGroupsPerLine", "mimeLineLength", "", "padSymbol", "B", "symbolsPerGroup", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion extends Base64 {
        /* JADX WARN: Illegal instructions before constructor call */
        private Companion() {
            boolean z2 = false;
            super(z2, z2, PaddingOption.PRESENT, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: t */
        public final byte[] m151543t() {
            return Base64.f175797e;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @SinceKotlin
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m150671d2 = {"Lkotlin/io/encoding/Base64$PaddingOption;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public enum PaddingOption {
        PRESENT,
        ABSENT,
        PRESENT_OPTIONAL,
        ABSENT_OPTIONAL;


        /* JADX INFO: renamed from: h */
        private static final /* synthetic */ EnumEntries f175808h = EnumEntriesKt.m151454a(m151544a());
    }

    static {
        PaddingOption paddingOption = PaddingOption.PRESENT;
        f175798f = new Base64(true, false, paddingOption);
        f175799g = new Base64(false, true, paddingOption);
    }

    private Base64(boolean z2, boolean z3, PaddingOption paddingOption) {
        this.isUrlSafe = z2;
        this.isMimeScheme = z3;
        this.paddingOption = paddingOption;
        if (z2 && z3) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public /* synthetic */ Base64(boolean z2, boolean z3, PaddingOption paddingOption, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, z3, paddingOption);
    }

    /* JADX INFO: renamed from: c */
    private final void m151525c(int destinationSize, int destinationOffset, int capacityNeeded) {
        if (destinationOffset < 0 || destinationOffset > destinationSize) {
            throw new IndexOutOfBoundsException("destination offset: " + destinationOffset + ", destination size: " + destinationSize);
        }
        int i3 = destinationOffset + capacityNeeded;
        if (i3 < 0 || i3 > destinationSize) {
            throw new IndexOutOfBoundsException("The destination array does not have enough capacity, destination offset: " + destinationOffset + ", destination size: " + destinationSize + ", capacity needed: " + capacityNeeded);
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m151526d(int padIndex) {
        if (this.paddingOption != PaddingOption.ABSENT) {
            return;
        }
        throw new IllegalArgumentException("The padding option is set to ABSENT, but the input has a pad character at index " + padIndex);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ byte[] m151527h(Base64 base64, CharSequence charSequence, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = charSequence.length();
        }
        return base64.m151535f(charSequence, i3, i4);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ byte[] m151528i(Base64 base64, byte[] bArr, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decode");
        }
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = bArr.length;
        }
        return base64.m151536g(bArr, i3, i4);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x007b  */
    /* JADX WARN: Code duplicated, block: B:22:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:51:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0082 A[SYNTHETIC] */
    /* JADX INFO: renamed from: j */
    private final int m151529j(byte[] source, byte[] destination, int destinationOffset, int startIndex, int endIndex) {
        boolean z2;
        int i3;
        int i4;
        int i5;
        int[] iArr = this.isUrlSafe ? Base64Kt.f175812d : Base64Kt.f175810b;
        int i6 = -8;
        int i7 = destinationOffset;
        int iM151530p = startIndex;
        int i8 = -8;
        int i9 = 0;
        while (true) {
            if (iM151530p >= endIndex) {
                z2 = false;
                break;
            }
            if (i8 != i6 || iM151530p + 3 >= endIndex) {
                i3 = source[iM151530p] & 255;
                i4 = iArr[i3];
                if (i4 < 0) {
                    iM151530p++;
                    i9 = (i9 << 6) | i4;
                    i5 = i8 + 6;
                    if (i5 >= 0) {
                        destination[i7] = (byte) (i9 >>> i5);
                        i9 &= (1 << i5) - 1;
                        i8 -= 2;
                        i7++;
                    } else {
                        i8 = i5;
                    }
                } else {
                    if (i4 == -2) {
                        iM151530p = m151530p(source, iM151530p, endIndex, i8);
                        z2 = true;
                        break;
                    }
                    if (this.isMimeScheme) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid symbol '");
                        sb.append((char) i3);
                        sb.append("'(");
                        String string = Integer.toString(i3, CharsKt.m157860a(8));
                        Intrinsics.m151743i(string, "toString(...)");
                        sb.append(string);
                        sb.append(") at index ");
                        sb.append(iM151530p);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    iM151530p++;
                }
            } else {
                int i10 = iM151530p + 4;
                int i11 = (iArr[source[iM151530p + 1] & 255] << 12) | (iArr[source[iM151530p] & 255] << 18) | (iArr[source[iM151530p + 2] & 255] << 6) | iArr[source[iM151530p + 3] & 255];
                if (i11 >= 0) {
                    destination[i7] = (byte) (i11 >> 16);
                    int i12 = i7 + 2;
                    destination[i7 + 1] = (byte) (i11 >> 8);
                    i7 += 3;
                    destination[i12] = (byte) i11;
                    iM151530p = i10;
                } else {
                    i3 = source[iM151530p] & 255;
                    i4 = iArr[i3];
                    if (i4 < 0) {
                        iM151530p++;
                        i9 = (i9 << 6) | i4;
                        i5 = i8 + 6;
                        if (i5 >= 0) {
                            destination[i7] = (byte) (i9 >>> i5);
                            i9 &= (1 << i5) - 1;
                            i8 -= 2;
                            i7++;
                        } else {
                            i8 = i5;
                        }
                    } else {
                        if (i4 == -2) {
                            iM151530p = m151530p(source, iM151530p, endIndex, i8);
                            z2 = true;
                            break;
                        }
                        if (this.isMimeScheme) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Invalid symbol '");
                            sb2.append((char) i3);
                            sb2.append("'(");
                            String string2 = Integer.toString(i3, CharsKt.m157860a(8));
                            Intrinsics.m151743i(string2, "toString(...)");
                            sb2.append(string2);
                            sb2.append(") at index ");
                            sb2.append(iM151530p);
                            throw new IllegalArgumentException(sb2.toString());
                        }
                        iM151530p++;
                    }
                }
            }
            i6 = -8;
        }
        if (i8 == -2) {
            throw new IllegalArgumentException("The last unit of input does not have enough bits");
        }
        if (i8 != -8 && !z2 && this.paddingOption == PaddingOption.PRESENT) {
            throw new IllegalArgumentException("The padding option is set to PRESENT, but the input is not properly padded");
        }
        if (i9 != 0) {
            throw new IllegalArgumentException("The pad bits must be zeros");
        }
        int iM151532s = m151532s(source, iM151530p, endIndex);
        if (iM151532s >= endIndex) {
            return i7 - destinationOffset;
        }
        int i13 = source[iM151532s] & 255;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Symbol '");
        sb3.append((char) i13);
        sb3.append("'(");
        String string3 = Integer.toString(i13, CharsKt.m157860a(8));
        Intrinsics.m151743i(string3, "toString(...)");
        sb3.append(string3);
        sb3.append(") at index ");
        sb3.append(iM151532s - 1);
        sb3.append(" is prohibited after the pad character");
        throw new IllegalArgumentException(sb3.toString());
    }

    /* JADX INFO: renamed from: p */
    private final int m151530p(byte[] source, int padIndex, int endIndex, int byteStart) {
        if (byteStart == -8) {
            throw new IllegalArgumentException("Redundant pad character at index " + padIndex);
        }
        if (byteStart == -6) {
            m151526d(padIndex);
        } else if (byteStart == -4) {
            m151526d(padIndex);
            padIndex = m151532s(source, padIndex + 1, endIndex);
            if (padIndex == endIndex || source[padIndex] != 61) {
                throw new IllegalArgumentException("Missing one pad character at index " + padIndex);
            }
        } else if (byteStart != -2) {
            throw new IllegalStateException("Unreachable");
        }
        return padIndex + 1;
    }

    /* JADX INFO: renamed from: r */
    private final boolean m151531r() {
        PaddingOption paddingOption = this.paddingOption;
        return paddingOption == PaddingOption.PRESENT || paddingOption == PaddingOption.PRESENT_OPTIONAL;
    }

    /* JADX INFO: renamed from: s */
    private final int m151532s(byte[] source, int startIndex, int endIndex) {
        if (!this.isMimeScheme) {
            return startIndex;
        }
        while (startIndex < endIndex) {
            if (Base64Kt.f175810b[source[startIndex] & 255] != -1) {
                return startIndex;
            }
            startIndex++;
        }
        return startIndex;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m151533b(CharSequence source, int startIndex, int endIndex) {
        Intrinsics.m151744j(source, "source");
        m151534e(source.length(), startIndex, endIndex);
        byte[] bArr = new byte[endIndex - startIndex];
        int i3 = 0;
        while (startIndex < endIndex) {
            char cCharAt = source.charAt(startIndex);
            if (cCharAt <= 255) {
                bArr[i3] = (byte) cCharAt;
                i3++;
            } else {
                bArr[i3] = Utf8.REPLACEMENT_BYTE;
                i3++;
            }
            startIndex++;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    public final void m151534e(int sourceSize, int startIndex, int endIndex) {
        AbstractList.INSTANCE.m150808a(startIndex, endIndex, sourceSize);
    }

    /* JADX INFO: renamed from: f */
    public final byte[] m151535f(CharSequence source, int startIndex, int endIndex) {
        byte[] bArrM151533b;
        Intrinsics.m151744j(source, "source");
        if (source instanceof String) {
            m151534e(source.length(), startIndex, endIndex);
            String strSubstring = ((String) source).substring(startIndex, endIndex);
            Intrinsics.m151743i(strSubstring, "substring(...)");
            Charset charset = Charsets.ISO_8859_1;
            Intrinsics.m151742h(strSubstring, "null cannot be cast to non-null type java.lang.String");
            bArrM151533b = strSubstring.getBytes(charset);
            Intrinsics.m151743i(bArrM151533b, "getBytes(...)");
        } else {
            bArrM151533b = m151533b(source, startIndex, endIndex);
        }
        return m151528i(this, bArrM151533b, 0, 0, 6, null);
    }

    /* JADX INFO: renamed from: g */
    public final byte[] m151536g(byte[] source, int startIndex, int endIndex) {
        Intrinsics.m151744j(source, "source");
        m151534e(source.length, startIndex, endIndex);
        int iM151538l = m151538l(source, startIndex, endIndex);
        byte[] bArr = new byte[iM151538l];
        if (m151529j(source, bArr, 0, startIndex, endIndex) == iM151538l) {
            return bArr;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX INFO: renamed from: k */
    public final int m151537k(byte[] source, byte[] destination, int destinationOffset, int startIndex, int endIndex) {
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(destination, "destination");
        m151534e(source.length, startIndex, endIndex);
        m151525c(destination.length, destinationOffset, m151538l(source, startIndex, endIndex));
        return m151529j(source, destination, destinationOffset, startIndex, endIndex);
    }

    /* JADX INFO: renamed from: l */
    public final int m151538l(byte[] source, int startIndex, int endIndex) {
        Intrinsics.m151744j(source, "source");
        int i3 = endIndex - startIndex;
        if (i3 == 0) {
            return 0;
        }
        if (i3 == 1) {
            throw new IllegalArgumentException("Input should have at least 2 symbols for Base64 decoding, startIndex: " + startIndex + ", endIndex: " + endIndex);
        }
        if (this.isMimeScheme) {
            while (startIndex < endIndex) {
                int i4 = Base64Kt.f175810b[source[startIndex] & 255];
                if (i4 < 0) {
                    if (i4 == -2) {
                        i3 -= endIndex - startIndex;
                        break;
                    }
                    i3--;
                }
                startIndex++;
            }
        } else if (source[endIndex - 1] == 61) {
            i3 = source[endIndex + (-2)] == 61 ? i3 - 2 : i3 - 1;
        }
        return (int) ((((long) i3) * ((long) 6)) / ((long) 8));
    }

    /* JADX INFO: renamed from: m */
    public final int m151539m(byte[] source, byte[] destination, int destinationOffset, int startIndex, int endIndex) {
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(destination, "destination");
        return m151540n(source, destination, destinationOffset, startIndex, endIndex);
    }

    /* JADX INFO: renamed from: n */
    public final int m151540n(byte[] source, byte[] destination, int destinationOffset, int startIndex, int endIndex) {
        int i3 = startIndex;
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(destination, "destination");
        m151534e(source.length, i3, endIndex);
        m151525c(destination.length, destinationOffset, m151541o(endIndex - i3));
        byte[] bArr = this.isUrlSafe ? Base64Kt.f175811c : Base64Kt.f175809a;
        int i4 = this.isMimeScheme ? 19 : Integer.MAX_VALUE;
        int i5 = destinationOffset;
        while (i3 + 2 < endIndex) {
            int iMin = Math.min((endIndex - i3) / 3, i4);
            for (int i6 = 0; i6 < iMin; i6++) {
                int i7 = source[i3] & 255;
                int i8 = i3 + 2;
                int i9 = source[i3 + 1] & 255;
                i3 += 3;
                int i10 = (i9 << 8) | (i7 << 16) | (source[i8] & 255);
                destination[i5] = bArr[i10 >>> 18];
                destination[i5 + 1] = bArr[(i10 >>> 12) & 63];
                int i11 = i5 + 3;
                destination[i5 + 2] = bArr[(i10 >>> 6) & 63];
                i5 += 4;
                destination[i11] = bArr[i10 & 63];
            }
            if (iMin == i4 && i3 != endIndex) {
                int i12 = i5 + 1;
                byte[] bArr2 = f175797e;
                destination[i5] = bArr2[0];
                i5 += 2;
                destination[i12] = bArr2[1];
            }
        }
        int i13 = endIndex - i3;
        if (i13 == 1) {
            int i14 = i3 + 1;
            int i15 = (source[i3] & 255) << 4;
            destination[i5] = bArr[i15 >>> 6];
            int i16 = i5 + 2;
            destination[i5 + 1] = bArr[i15 & 63];
            if (m151531r()) {
                int i17 = i5 + 3;
                destination[i16] = 61;
                i5 += 4;
                destination[i17] = 61;
                i3 = i14;
            } else {
                i3 = i14;
                i5 = i16;
            }
        } else if (i13 == 2) {
            int i18 = i3 + 1;
            int i19 = source[i3] & 255;
            i3 += 2;
            int i20 = ((source[i18] & 255) << 2) | (i19 << 10);
            destination[i5] = bArr[i20 >>> 12];
            destination[i5 + 1] = bArr[(i20 >>> 6) & 63];
            int i21 = i5 + 3;
            destination[i5 + 2] = bArr[i20 & 63];
            if (m151531r()) {
                i5 += 4;
                destination[i21] = 61;
            } else {
                i5 = i21;
            }
        }
        if (i3 == endIndex) {
            return i5 - destinationOffset;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX INFO: renamed from: o */
    public final int m151541o(int sourceSize) {
        int i3 = sourceSize / 3;
        int i4 = sourceSize % 3;
        int i5 = i3 * 4;
        if (i4 != 0) {
            i5 += m151531r() ? 4 : i4 + 1;
        }
        if (this.isMimeScheme) {
            i5 += ((i5 - 1) / 76) * 2;
        }
        if (i5 >= 0) {
            return i5;
        }
        throw new IllegalArgumentException("Input is too big");
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getIsMimeScheme() {
        return this.isMimeScheme;
    }
}
