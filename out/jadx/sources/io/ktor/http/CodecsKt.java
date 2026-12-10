package io.ktor.http;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.utils.p391io.charsets.EncodingKt;
import io.ktor.utils.p391io.core.ByteReadPacket;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.core.internal.UnsafeKt;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.CharRange;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\t\u001a3\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\n\u001a=\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00012\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0014\u0010\u0015\u001a3\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0016\u0010\u0017\u001a7\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0015\u001a?\u0010\u001b\u001a\u00020\u0000*\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001e\u001a\u00020\u0000*\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0010H\u0002¢\u0006\u0004\b%\u0010&\u001a'\u0010+\u001a\u00020)*\u00020'2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\b+\u0010,\"\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u001d0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/\"\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020 0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/\"\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020 0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/\"\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u001d058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107\"\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020 0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010/\" \u0010<\u001a\b\u0012\u0004\u0012\u00020 0-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010/\u001a\u0004\b:\u0010;\"\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001d058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00107¨\u0006>"}, m150671d2 = {"", "", "encodeFull", "spaceToPlus", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", C13832nb.f102271M, CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;ZZLjava/nio/charset/Charset;)Ljava/lang/String;", TtmlNode.TAG_P, "(Ljava/lang/String;)Ljava/lang/String;", "encodeSlash", "o", "(Ljava/lang/String;Z)Ljava/lang/String;", "l", C13832nb.f102296q, "", "start", TtmlNode.END, "plusIsSpace", "j", "(Ljava/lang/String;IIZLjava/nio/charset/Charset;)Ljava/lang/String;", "h", "(Ljava/lang/String;IILjava/nio/charset/Charset;)Ljava/lang/String;", "g", "", "prefixEnd", "f", "(Ljava/lang/CharSequence;IIIZLjava/nio/charset/Charset;)Ljava/lang/String;", "", "u", "(B)Ljava/lang/String;", "", "c2", "e", "(C)I", "digit", "t", "(I)C", "Lio/ktor/utils/io/core/ByteReadPacket;", "Lkotlin/Function1;", "", "block", "s", "(Lio/ktor/utils/io/core/ByteReadPacket;Lkotlin/jvm/functions/Function1;)V", "", "a", "Ljava/util/Set;", "URL_ALPHABET", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "URL_ALPHABET_CHARS", "c", "HEX_ALPHABET", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "URL_PROTOCOL_PART", "VALID_PATH_PART", "getATTRIBUTE_CHARACTERS", "()Ljava/util/Set;", "ATTRIBUTE_CHARACTERS", "SPECIAL_SYMBOLS", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CodecsKt {

    /* JADX INFO: renamed from: a */
    private static final Set f167622a;

    /* JADX INFO: renamed from: b */
    private static final Set f167623b;

    /* JADX INFO: renamed from: c */
    private static final Set f167624c;

    /* JADX INFO: renamed from: d */
    private static final List f167625d;

    /* JADX INFO: renamed from: e */
    private static final Set f167626e;

    /* JADX INFO: renamed from: f */
    private static final Set f167627f;

    /* JADX INFO: renamed from: g */
    private static final List f167628g;

    static {
        List listT0 = CollectionsKt.m151106T0(CollectionsKt.m151104R0(new CharRange('a', 'z'), new CharRange('A', 'Z')), new CharRange('0', '9'));
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listT0, 10));
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf((byte) ((Character) it.next()).charValue()));
        }
        f167622a = CollectionsKt.m151147t1(arrayList);
        f167623b = CollectionsKt.m151147t1(CollectionsKt.m151106T0(CollectionsKt.m151104R0(new CharRange('a', 'z'), new CharRange('A', 'Z')), new CharRange('0', '9')));
        f167624c = CollectionsKt.m151147t1(CollectionsKt.m151106T0(CollectionsKt.m151104R0(new CharRange('a', 'f'), new CharRange('A', 'F')), new CharRange('0', '9')));
        Set setI = SetsKt.m151246i(':', '/', '?', '#', '[', ']', '@', '!', '$', '&', '\'', '(', ')', '*', ',', ';', Character.valueOf(C13832nb.f102278T), '-', '.', '_', '~', '+');
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(setI, 10));
        Iterator it2 = setI.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Byte.valueOf((byte) ((Character) it2.next()).charValue()));
        }
        f167625d = arrayList2;
        f167626e = SetsKt.m151246i(':', '@', '!', '$', '&', '\'', '(', ')', '*', '+', ',', ';', Character.valueOf(C13832nb.f102278T), '-', '.', '_', '~');
        f167627f = SetsKt.m151249l(f167623b, SetsKt.m151246i('!', '#', '$', '&', '+', '-', '.', '^', '_', '`', '|', '~'));
        List listQ = CollectionsKt.m151045q('-', '.', '_', '~');
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(listQ, 10));
        Iterator it3 = listQ.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Byte.valueOf((byte) ((Character) it3.next()).charValue()));
        }
        f167628g = arrayList3;
    }

    /* JADX INFO: renamed from: e */
    private static final int m146845e(char c3) {
        if ('0' <= c3 && c3 < ':') {
            return c3 - '0';
        }
        if ('A' <= c3 && c3 < 'G') {
            return c3 - '7';
        }
        if ('a' > c3 || c3 >= 'g') {
            return -1;
        }
        return c3 - 'W';
    }

    /* JADX INFO: renamed from: f */
    private static final String m146846f(CharSequence charSequence, int i3, int i4, int i5, boolean z2, Charset charset) throws URLDecodeException {
        int i6 = i4 - i3;
        if (i6 > 255) {
            i6 /= 3;
        }
        StringBuilder sb = new StringBuilder(i6);
        if (i5 > i3) {
            sb.append(charSequence, i3, i5);
        }
        byte[] bArr = null;
        while (i5 < i4) {
            char cCharAt = charSequence.charAt(i5);
            if (z2 && cCharAt == '+') {
                sb.append(' ');
            } else if (cCharAt == '%') {
                if (bArr == null) {
                    bArr = new byte[(i4 - i5) / 3];
                }
                int i7 = 0;
                while (i5 < i4 && charSequence.charAt(i5) == '%') {
                    int i8 = i5 + 2;
                    if (i8 >= i4) {
                        throw new URLDecodeException("Incomplete trailing HEX escape: " + charSequence.subSequence(i5, charSequence.length()).toString() + ", in " + ((Object) charSequence) + " at " + i5);
                    }
                    int i9 = i5 + 1;
                    int iM146845e = m146845e(charSequence.charAt(i9));
                    int iM146845e2 = m146845e(charSequence.charAt(i8));
                    if (iM146845e == -1 || iM146845e2 == -1) {
                        throw new URLDecodeException("Wrong HEX escape: %" + charSequence.charAt(i9) + charSequence.charAt(i8) + ", in " + ((Object) charSequence) + ", at " + i5);
                    }
                    bArr[i7] = (byte) ((iM146845e * 16) + iM146845e2);
                    i5 += 3;
                    i7++;
                }
                sb.append(new String(bArr, 0, i7, charset));
            } else {
                sb.append(cCharAt);
            }
            i5++;
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "sb.toString()");
        return string;
    }

    /* JADX INFO: renamed from: g */
    private static final String m146847g(String str, int i3, int i4, boolean z2, Charset charset) {
        for (int i5 = i3; i5 < i4; i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt == '%' || (z2 && cCharAt == '+')) {
                return m146846f(str, i3, i4, i5, z2, charset);
            }
        }
        if (i3 == 0 && i4 == str.length()) {
            return str.toString();
        }
        String strSubstring = str.substring(i3, i4);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: h */
    public static final String m146848h(String str, int i3, int i4, Charset charset) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(charset, "charset");
        return m146847g(str, i3, i4, false, charset);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ String m146849i(String str, int i3, int i4, Charset charset, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = str.length();
        }
        if ((i5 & 4) != 0) {
            charset = Charsets.UTF_8;
        }
        return m146848h(str, i3, i4, charset);
    }

    /* JADX INFO: renamed from: j */
    public static final String m146850j(String str, int i3, int i4, boolean z2, Charset charset) {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(charset, "charset");
        return m146847g(str, i3, i4, z2, charset);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ String m146851k(String str, int i3, int i4, boolean z2, Charset charset, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = str.length();
        }
        if ((i5 & 4) != 0) {
            z2 = false;
        }
        if ((i5 & 8) != 0) {
            charset = Charsets.UTF_8;
        }
        return m146850j(str, i3, i4, z2, charset);
    }

    /* JADX INFO: renamed from: l */
    public static final String m146852l(String str, final boolean z2) throws Throwable {
        Intrinsics.m151744j(str, "<this>");
        final StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = Charsets.UTF_8.newEncoder();
        Intrinsics.m151743i(charsetEncoderNewEncoder, "UTF_8.newEncoder()");
        m146859s(EncodingKt.m148739e(charsetEncoderNewEncoder, str, 0, 0, 6, null), new Function1<Byte, Unit>() { // from class: io.ktor.http.CodecsKt$encodeURLParameter$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m146862b(byte b3) {
                if (CodecsKt.f167622a.contains(Byte.valueOf(b3)) || CodecsKt.f167628g.contains(Byte.valueOf(b3))) {
                    sb.append((char) b3);
                } else if (z2 && b3 == 32) {
                    sb.append('+');
                } else {
                    sb.append(CodecsKt.m146861u(b3));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m146862b(((Number) obj).byteValue());
                return Unit.f175455a;
            }
        });
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ String m146853m(String str, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        return m146852l(str, z2);
    }

    /* JADX INFO: renamed from: n */
    public static final String m146854n(String str) {
        Intrinsics.m151744j(str, "<this>");
        return m146852l(str, true);
    }

    /* JADX INFO: renamed from: o */
    public static final String m146855o(String str, boolean z2) throws Throwable {
        int i3;
        Intrinsics.m151744j(str, "<this>");
        final StringBuilder sb = new StringBuilder();
        Charset charset = Charsets.UTF_8;
        int i4 = 0;
        while (i4 < str.length()) {
            char cCharAt = str.charAt(i4);
            if ((!z2 && cCharAt == '/') || f167623b.contains(Character.valueOf(cCharAt)) || f167626e.contains(Character.valueOf(cCharAt))) {
                sb.append(cCharAt);
                i4++;
            } else {
                if (cCharAt == '%' && (i3 = i4 + 2) < str.length()) {
                    Set set = f167624c;
                    int i5 = i4 + 1;
                    if (set.contains(Character.valueOf(str.charAt(i5))) && set.contains(Character.valueOf(str.charAt(i3)))) {
                        sb.append(cCharAt);
                        sb.append(str.charAt(i5));
                        sb.append(str.charAt(i3));
                        i4 += 3;
                    }
                }
                int i6 = CharsKt.m157868i(cCharAt) ? 2 : 1;
                CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
                Intrinsics.m151743i(charsetEncoderNewEncoder, "charset.newEncoder()");
                int i7 = i6 + i4;
                m146859s(EncodingKt.m148737c(charsetEncoderNewEncoder, str, i4, i7), new Function1<Byte, Unit>() { // from class: io.ktor.http.CodecsKt$encodeURLPath$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m146863b(byte b3) {
                        sb.append(CodecsKt.m146861u(b3));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m146863b(((Number) obj).byteValue());
                        return Unit.f175455a;
                    }
                });
                i4 = i7;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: p */
    public static final String m146856p(String str) {
        Intrinsics.m151744j(str, "<this>");
        return m146855o(str, true);
    }

    /* JADX INFO: renamed from: q */
    public static final String m146857q(String str, final boolean z2, final boolean z3, Charset charset) throws Throwable {
        Intrinsics.m151744j(str, "<this>");
        Intrinsics.m151744j(charset, "charset");
        final StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        Intrinsics.m151743i(charsetEncoderNewEncoder, "charset.newEncoder()");
        m146859s(EncodingKt.m148739e(charsetEncoderNewEncoder, str, 0, 0, 6, null), new Function1<Byte, Unit>() { // from class: io.ktor.http.CodecsKt$encodeURLQueryComponent$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m146864b(byte b3) {
                if (b3 == 32) {
                    if (z3) {
                        sb.append('+');
                        return;
                    } else {
                        sb.append("%20");
                        return;
                    }
                }
                if (CodecsKt.f167622a.contains(Byte.valueOf(b3)) || (!z2 && CodecsKt.f167625d.contains(Byte.valueOf(b3)))) {
                    sb.append((char) b3);
                } else {
                    sb.append(CodecsKt.m146861u(b3));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m146864b(((Number) obj).byteValue());
                return Unit.f175455a;
            }
        });
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ String m146858r(String str, boolean z2, boolean z3, Charset charset, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        if ((i3 & 2) != 0) {
            z3 = false;
        }
        if ((i3 & 4) != 0) {
            charset = Charsets.UTF_8;
        }
        return m146857q(str, z2, z3, charset);
    }

    /* JADX INFO: renamed from: s */
    private static final void m146859s(ByteReadPacket byteReadPacket, Function1 function1) throws Throwable {
        boolean z2 = true;
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(byteReadPacket, 1);
        if (chunkBufferM149030b == null) {
            return;
        }
        while (true) {
            try {
                if (chunkBufferM149030b.getWritePosition() > chunkBufferM149030b.getReadPosition()) {
                    function1.invoke(Byte.valueOf(chunkBufferM149030b.m148766l()));
                } else {
                    try {
                        chunkBufferM149030b = UnsafeKt.m149031c(byteReadPacket, chunkBufferM149030b);
                        if (chunkBufferM149030b == null) {
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        z2 = false;
                        if (z2) {
                            UnsafeKt.m149029a(byteReadPacket, chunkBufferM149030b);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static final char m146860t(int i3) {
        return (char) ((i3 < 0 || i3 >= 10) ? ((char) (i3 + 65)) - '\n' : i3 + 48);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final String m146861u(byte b3) {
        return StringsKt.m157974t(new char[]{'%', m146860t((b3 & 255) >> 4), m146860t(b3 & Ascii.f52489SI)});
    }
}
