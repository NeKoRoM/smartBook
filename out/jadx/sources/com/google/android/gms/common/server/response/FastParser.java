package com.google.android.gms.common.server.response;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import okio.internal.Buffer;

/* JADX INFO: loaded from: classes9.dex */
@ShowFirstParty
@KeepForSdk
public class FastParser<T extends FastJsonResponse> {
    private static final char[] zaa = {'u', 'l', 'l'};
    private static final char[] zab = {'r', 'u', 'e'};
    private static final char[] zac = {'r', 'u', 'e', '\"'};
    private static final char[] zad = {'a', 'l', 's', 'e'};
    private static final char[] zae = {'a', 'l', 's', 'e', '\"'};
    private static final char[] zaf = {'\n'};
    private static final zai zag = new zaa();
    private static final zai zah = new zab();
    private static final zai zai = new zac();
    private static final zai zaj = new zad();
    private static final zai zak = new zae();
    private static final zai zal = new zaf();
    private static final zai zam = new zag();
    private static final zai zan = new zah();
    private final char[] zao = new char[1];
    private final char[] zap = new char[32];
    private final char[] zaq = new char[1024];
    private final StringBuilder zar = new StringBuilder(32);
    private final StringBuilder zas = new StringBuilder(1024);
    private final Stack zat = new Stack();

    /* JADX INFO: loaded from: classes13.dex */
    @ShowFirstParty
    @KeepForSdk
    public static class ParseException extends Exception {
        public ParseException(@NonNull String str) {
            super(str);
        }

        public ParseException(@NonNull String str, @NonNull Throwable th) {
            super("Error instantiating inner object", th);
        }

        public ParseException(@NonNull Throwable th) {
            super(th);
        }
    }

    private static final String zaA(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, @Nullable char[] cArr2) throws ParseException, IOException {
        sb.setLength(0);
        bufferedReader.mark(cArr.length);
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            int i3 = bufferedReader.read(cArr);
            if (i3 == -1) {
                throw new ParseException("Unexpected EOF while parsing string");
            }
            int i4 = 0;
            while (i4 < i3) {
                char c3 = cArr[i4];
                if (Character.isISOControl(c3) && (cArr2 == null || cArr2[0] != c3)) {
                    throw new ParseException("Unexpected control character while reading string");
                }
                int i5 = i4 + 1;
                if (c3 != '\"') {
                    if (c3 == '\\') {
                        z2 = !z2;
                        z3 = true;
                    }
                    i4 = i5;
                } else if (!z2) {
                    sb.append(cArr, 0, i4);
                    bufferedReader.reset();
                    bufferedReader.skip(i5);
                    return z3 ? JsonUtils.unescapeString(sb.toString()) : sb.toString();
                }
                z2 = false;
                i4 = i5;
            }
            sb.append(cArr, 0, i3);
            bufferedReader.mark(cArr.length);
        }
    }

    private final char zai(BufferedReader bufferedReader) throws ParseException, IOException {
        if (bufferedReader.read(this.zao) != -1) {
            while (Character.isWhitespace(this.zao[0])) {
                if (bufferedReader.read(this.zao) == -1) {
                }
            }
            return this.zao[0];
        }
        return (char) 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double zaj(BufferedReader bufferedReader) throws ParseException, IOException {
        int iZam = zam(bufferedReader, this.zaq);
        if (iZam == 0) {
            return 0.0d;
        }
        return Double.parseDouble(new String(this.zaq, 0, iZam));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float zak(BufferedReader bufferedReader) throws ParseException, IOException {
        int iZam = zam(bufferedReader, this.zaq);
        if (iZam == 0) {
            return 0.0f;
        }
        return Float.parseFloat(new String(this.zaq, 0, iZam));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zal(BufferedReader bufferedReader) throws ParseException, IOException {
        int i3;
        int i4;
        int iZam = zam(bufferedReader, this.zaq);
        if (iZam == 0) {
            return 0;
        }
        char[] cArr = this.zaq;
        if (iZam <= 0) {
            throw new ParseException("No number to parse");
        }
        char c3 = cArr[0];
        int i5 = c3 == '-' ? Integer.MIN_VALUE : -2147483647;
        int i6 = c3 == '-' ? 1 : 0;
        if (i6 < iZam) {
            i3 = i6 + 1;
            int iDigit = Character.digit(cArr[i6], 10);
            if (iDigit < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            i4 = -iDigit;
        } else {
            i3 = i6;
            i4 = 0;
        }
        while (i3 < iZam) {
            int i7 = i3 + 1;
            int iDigit2 = Character.digit(cArr[i3], 10);
            if (iDigit2 < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            if (i4 < -214748364) {
                throw new ParseException("Number too large");
            }
            int i8 = i4 * 10;
            if (i8 < i5 + iDigit2) {
                throw new ParseException("Number too large");
            }
            i4 = i8 - iDigit2;
            i3 = i7;
        }
        if (i6 == 0) {
            return -i4;
        }
        if (i3 > 1) {
            return i4;
        }
        throw new ParseException("No digits to parse");
    }

    @ResultIgnorabilityUnspecified
    private final int zam(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i3;
        char cZai = zai(bufferedReader);
        if (cZai == 0) {
            throw new ParseException("Unexpected EOF");
        }
        if (cZai == ',') {
            throw new ParseException("Missing value");
        }
        if (cZai == 'n') {
            zax(bufferedReader, zaa);
            return 0;
        }
        bufferedReader.mark(1024);
        if (cZai == '\"') {
            i3 = 0;
            boolean z2 = false;
            while (i3 < 1024 && bufferedReader.read(cArr, i3, 1) != -1) {
                char c3 = cArr[i3];
                if (Character.isISOControl(c3)) {
                    throw new ParseException("Unexpected control character while reading string");
                }
                int i4 = i3 + 1;
                if (c3 != '\"') {
                    z2 = c3 == '\\' ? !z2 : false;
                    i3 = i4;
                } else if (!z2) {
                    bufferedReader.reset();
                    bufferedReader.skip(i4);
                    return i3;
                }
                i3 = i4;
            }
        } else {
            cArr[0] = cZai;
            i3 = 1;
            while (i3 < 1024 && bufferedReader.read(cArr, i3, 1) != -1) {
                char c4 = cArr[i3];
                if (c4 == '}' || c4 == ',' || Character.isWhitespace(c4) || cArr[i3] == ']') {
                    bufferedReader.reset();
                    bufferedReader.skip(i3 - 1);
                    cArr[i3] = 0;
                    return i3;
                }
                i3++;
            }
        }
        if (i3 == 1024) {
            throw new ParseException("Absurdly long value");
        }
        throw new ParseException("Unexpected EOF");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zan(BufferedReader bufferedReader) throws ParseException, IOException {
        long j3;
        int i3;
        int iZam = zam(bufferedReader, this.zaq);
        if (iZam == 0) {
            return 0L;
        }
        char[] cArr = this.zaq;
        if (iZam <= 0) {
            throw new ParseException("No number to parse");
        }
        char c3 = cArr[0];
        long j4 = c3 == '-' ? Long.MIN_VALUE : C16907C.TIME_UNSET;
        int i4 = c3 == '-' ? 1 : 0;
        if (i4 < iZam) {
            i3 = i4 + 1;
            int iDigit = Character.digit(cArr[i4], 10);
            if (iDigit < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            j3 = -iDigit;
        } else {
            j3 = 0;
            i3 = i4;
        }
        while (i3 < iZam) {
            int i5 = i3 + 1;
            int iDigit2 = Character.digit(cArr[i3], 10);
            if (iDigit2 < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            if (j3 < Buffer.OVERFLOW_ZONE) {
                throw new ParseException("Number too large");
            }
            long j5 = j3 * 10;
            long j6 = iDigit2;
            if (j5 < j4 + j6) {
                throw new ParseException("Number too large");
            }
            j3 = j5 - j6;
            i3 = i5;
        }
        if (i4 == 0) {
            return -j3;
        }
        if (i3 > 1) {
            return j3;
        }
        throw new ParseException("No digits to parse");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public final String zao(BufferedReader bufferedReader) throws ParseException, IOException {
        return zap(bufferedReader, this.zap, this.zar, null);
    }

    @Nullable
    private final String zap(BufferedReader bufferedReader, char[] cArr, StringBuilder sb, @Nullable char[] cArr2) throws ParseException, IOException {
        char cZai = zai(bufferedReader);
        if (cZai == '\"') {
            return zaA(bufferedReader, cArr, sb, cArr2);
        }
        if (cZai != 'n') {
            throw new ParseException("Expected string");
        }
        zax(bufferedReader, zaa);
        return null;
    }

    @Nullable
    @ResultIgnorabilityUnspecified
    private final String zaq(BufferedReader bufferedReader) throws ParseException, IOException {
        this.zat.push(2);
        char cZai = zai(bufferedReader);
        if (cZai == '\"') {
            this.zat.push(3);
            String strZaA = zaA(bufferedReader, this.zap, this.zar, null);
            zaw(3);
            if (zai(bufferedReader) == ':') {
                return strZaA;
            }
            throw new ParseException("Expected key/value separator");
        }
        if (cZai == ']') {
            zaw(2);
            zaw(1);
            zaw(5);
            return null;
        }
        if (cZai == '}') {
            zaw(2);
            return null;
        }
        throw new ParseException("Unexpected token: " + cZai);
    }

    @Nullable
    private final String zar(BufferedReader bufferedReader) throws ParseException, IOException {
        bufferedReader.mark(1024);
        char cZai = zai(bufferedReader);
        int i3 = 1;
        if (cZai != '\"') {
            if (cZai == ',') {
                throw new ParseException("Missing value");
            }
            if (cZai == '[') {
                this.zat.push(5);
                bufferedReader.mark(32);
                if (zai(bufferedReader) != ']') {
                    bufferedReader.reset();
                    boolean z2 = false;
                    loop1: while (true) {
                        boolean z3 = false;
                        while (i3 > 0) {
                            char cZai2 = zai(bufferedReader);
                            if (cZai2 == 0) {
                                throw new ParseException("Unexpected EOF while parsing array");
                            }
                            if (Character.isISOControl(cZai2)) {
                                throw new ParseException("Unexpected control character while reading array");
                            }
                            if (cZai2 == '\"') {
                                if (!z3) {
                                    z2 = !z2;
                                }
                                cZai2 = '\"';
                            }
                            if (cZai2 == '[') {
                                if (!z2) {
                                    i3++;
                                }
                                cZai2 = '[';
                            }
                            if (cZai2 == ']' && !z2) {
                                i3--;
                            }
                            if (cZai2 == '\\' && z2) {
                                z3 = !z3;
                            }
                        }
                        zaw(5);
                        break loop1;
                    }
                } else {
                    zaw(5);
                }
            } else if (cZai != '{') {
                bufferedReader.reset();
                zam(bufferedReader, this.zaq);
            } else {
                this.zat.push(1);
                bufferedReader.mark(32);
                char cZai3 = zai(bufferedReader);
                if (cZai3 == '}') {
                    zaw(1);
                } else {
                    if (cZai3 != '\"') {
                        throw new ParseException("Unexpected token " + cZai3);
                    }
                    bufferedReader.reset();
                    zaq(bufferedReader);
                    while (zar(bufferedReader) != null) {
                    }
                    zaw(1);
                }
            }
        } else {
            if (bufferedReader.read(this.zao) == -1) {
                throw new ParseException("Unexpected EOF while parsing string");
            }
            char c3 = this.zao[0];
            boolean z4 = false;
            while (true) {
                if (c3 == '\"') {
                    if (!z4) {
                        break;
                    }
                    c3 = '\"';
                    z4 = true;
                }
                z4 = c3 == '\\' ? !z4 : false;
                if (bufferedReader.read(this.zao) == -1) {
                    throw new ParseException("Unexpected EOF while parsing string");
                }
                c3 = this.zao[0];
                if (Character.isISOControl(c3)) {
                    throw new ParseException("Unexpected control character while reading string");
                }
            }
        }
        char cZai4 = zai(bufferedReader);
        if (cZai4 == ',') {
            zaw(2);
            return zaq(bufferedReader);
        }
        if (cZai4 == '}') {
            zaw(2);
            return null;
        }
        throw new ParseException("Unexpected token " + cZai4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public final BigDecimal zas(BufferedReader bufferedReader) throws ParseException, IOException {
        int iZam = zam(bufferedReader, this.zaq);
        if (iZam == 0) {
            return null;
        }
        return new BigDecimal(new String(this.zaq, 0, iZam));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public final BigInteger zat(BufferedReader bufferedReader) throws ParseException, IOException {
        int iZam = zam(bufferedReader, this.zaq);
        if (iZam == 0) {
            return null;
        }
        return new BigInteger(new String(this.zaq, 0, iZam));
    }

    @Nullable
    private final ArrayList zau(BufferedReader bufferedReader, zai zaiVar) throws ParseException, IOException {
        char cZai = zai(bufferedReader);
        if (cZai == 'n') {
            zax(bufferedReader, zaa);
            return null;
        }
        if (cZai != '[') {
            throw new ParseException("Expected start of array");
        }
        this.zat.push(5);
        ArrayList arrayList = new ArrayList();
        while (true) {
            bufferedReader.mark(1024);
            char cZai2 = zai(bufferedReader);
            if (cZai2 == 0) {
                throw new ParseException("Unexpected EOF");
            }
            if (cZai2 != ',') {
                if (cZai2 == ']') {
                    zaw(5);
                    return arrayList;
                }
                bufferedReader.reset();
                arrayList.add(zaiVar.zaa(this, bufferedReader));
            }
        }
    }

    @Nullable
    private final ArrayList zav(BufferedReader bufferedReader, FastJsonResponse.Field field) throws ParseException, IOException {
        ArrayList arrayList = new ArrayList();
        char cZai = zai(bufferedReader);
        if (cZai == ']') {
            zaw(5);
            return arrayList;
        }
        if (cZai == 'n') {
            zax(bufferedReader, zaa);
            zaw(5);
            return null;
        }
        if (cZai != '{') {
            throw new ParseException("Unexpected token: " + cZai);
        }
        this.zat.push(1);
        while (true) {
            try {
                FastJsonResponse fastJsonResponseZad = field.zad();
                if (!zaz(bufferedReader, fastJsonResponseZad)) {
                    return arrayList;
                }
                arrayList.add(fastJsonResponseZad);
                char cZai2 = zai(bufferedReader);
                if (cZai2 != ',') {
                    if (cZai2 == ']') {
                        zaw(5);
                        return arrayList;
                    }
                    throw new ParseException("Unexpected token: " + cZai2);
                }
                if (zai(bufferedReader) != '{') {
                    throw new ParseException("Expected start of next object in array");
                }
                this.zat.push(1);
            } catch (IllegalAccessException e3) {
                throw new ParseException("Error instantiating inner object", e3);
            } catch (InstantiationException e4) {
                throw new ParseException("Error instantiating inner object", e4);
            }
        }
    }

    private final void zaw(int i3) throws ParseException {
        if (this.zat.isEmpty()) {
            throw new ParseException("Expected state " + i3 + " but had empty stack");
        }
        int iIntValue = ((Integer) this.zat.pop()).intValue();
        if (iIntValue == i3) {
            return;
        }
        throw new ParseException("Expected state " + i3 + " but had " + iIntValue);
    }

    private final void zax(BufferedReader bufferedReader, char[] cArr) throws ParseException, IOException {
        int i3 = 0;
        while (true) {
            int length = cArr.length;
            if (i3 >= length) {
                return;
            }
            int i4 = bufferedReader.read(this.zap, 0, length - i3);
            if (i4 == -1) {
                throw new ParseException("Unexpected EOF");
            }
            for (int i5 = 0; i5 < i4; i5++) {
                if (cArr[i5 + i3] != this.zap[i5]) {
                    throw new ParseException("Unexpected character");
                }
            }
            i3 += i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean zay(BufferedReader bufferedReader, boolean z2) throws ParseException, IOException {
        char cZai = zai(bufferedReader);
        if (cZai == '\"') {
            if (z2) {
                throw new ParseException("No boolean value found in string");
            }
            return zay(bufferedReader, true);
        }
        if (cZai == 'f') {
            zax(bufferedReader, z2 ? zae : zad);
            return false;
        }
        if (cZai == 'n') {
            zax(bufferedReader, zaa);
            return false;
        }
        if (cZai == 't') {
            zax(bufferedReader, z2 ? zac : zab);
            return true;
        }
        throw new ParseException("Unexpected token: " + cZai);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ResultIgnorabilityUnspecified
    private final boolean zaz(BufferedReader bufferedReader, FastJsonResponse fastJsonResponse) throws ParseException, IOException {
        HashMap map;
        Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = fastJsonResponse.getFieldMappings();
        String strZaq = zaq(bufferedReader);
        if (strZaq == null) {
            zaw(1);
            return false;
        }
        while (strZaq != null) {
            FastJsonResponse.Field<?, ?> field = fieldMappings.get(strZaq);
            if (field == null) {
                strZaq = zar(bufferedReader);
            } else {
                this.zat.push(4);
                int i3 = field.zaa;
                switch (i3) {
                    case 0:
                        if (!field.zab) {
                            fastJsonResponse.zau(field, zal(bufferedReader));
                        } else {
                            fastJsonResponse.zav(field, zau(bufferedReader, zag));
                        }
                        break;
                    case 1:
                        if (!field.zab) {
                            fastJsonResponse.zae(field, zat(bufferedReader));
                        } else {
                            fastJsonResponse.zag(field, zau(bufferedReader, zam));
                        }
                        break;
                    case 2:
                        if (!field.zab) {
                            fastJsonResponse.zax(field, zan(bufferedReader));
                        } else {
                            fastJsonResponse.zay(field, zau(bufferedReader, zah));
                        }
                        break;
                    case 3:
                        if (!field.zab) {
                            fastJsonResponse.zaq(field, zak(bufferedReader));
                        } else {
                            fastJsonResponse.zas(field, zau(bufferedReader, zai));
                        }
                        break;
                    case 4:
                        if (!field.zab) {
                            fastJsonResponse.zam(field, zaj(bufferedReader));
                        } else {
                            fastJsonResponse.zao(field, zau(bufferedReader, zaj));
                        }
                        break;
                    case 5:
                        if (!field.zab) {
                            fastJsonResponse.zaa(field, zas(bufferedReader));
                        } else {
                            fastJsonResponse.zac(field, zau(bufferedReader, zan));
                        }
                        break;
                    case 6:
                        if (!field.zab) {
                            fastJsonResponse.zai(field, zay(bufferedReader, false));
                        } else {
                            fastJsonResponse.zaj(field, zau(bufferedReader, zak));
                        }
                        break;
                    case 7:
                        if (!field.zab) {
                            fastJsonResponse.zaA(field, zao(bufferedReader));
                        } else {
                            fastJsonResponse.zaC(field, zau(bufferedReader, zal));
                        }
                        break;
                    case 8:
                        fastJsonResponse.zal(field, Base64Utils.decode(zap(bufferedReader, this.zaq, this.zas, zaf)));
                        break;
                    case 9:
                        fastJsonResponse.zal(field, Base64Utils.decodeUrlSafe(zap(bufferedReader, this.zaq, this.zas, zaf)));
                        break;
                    case 10:
                        char cZai = zai(bufferedReader);
                        if (cZai == 'n') {
                            zax(bufferedReader, zaa);
                            map = null;
                        } else {
                            if (cZai != '{') {
                                throw new ParseException("Expected start of a map object");
                            }
                            this.zat.push(1);
                            map = new HashMap();
                            while (true) {
                                char cZai2 = zai(bufferedReader);
                                if (cZai2 == 0) {
                                    throw new ParseException("Unexpected EOF");
                                }
                                if (cZai2 == '\"') {
                                    String strZaA = zaA(bufferedReader, this.zap, this.zar, null);
                                    if (zai(bufferedReader) != ':') {
                                        throw new ParseException("No map value found for key ".concat(String.valueOf(strZaA)));
                                    }
                                    if (zai(bufferedReader) != '\"') {
                                        throw new ParseException("Expected String value for key ".concat(String.valueOf(strZaA)));
                                    }
                                    map.put(strZaA, zaA(bufferedReader, this.zap, this.zar, null));
                                    char cZai3 = zai(bufferedReader);
                                    if (cZai3 != ',') {
                                        if (cZai3 != '}') {
                                            throw new ParseException("Unexpected character while parsing string map: " + cZai3);
                                        }
                                        zaw(1);
                                    }
                                } else if (cZai2 == '}') {
                                    zaw(1);
                                }
                            }
                        }
                        fastJsonResponse.zaB(field, map);
                        break;
                    case 11:
                        if (field.zab) {
                            char cZai4 = zai(bufferedReader);
                            if (cZai4 == 'n') {
                                zax(bufferedReader, zaa);
                                fastJsonResponse.addConcreteTypeArrayInternal(field, field.zae, null);
                            } else {
                                this.zat.push(5);
                                if (cZai4 != '[') {
                                    throw new ParseException("Expected array start");
                                }
                                fastJsonResponse.addConcreteTypeArrayInternal(field, field.zae, zav(bufferedReader, field));
                            }
                        } else {
                            char cZai5 = zai(bufferedReader);
                            if (cZai5 == 'n') {
                                zax(bufferedReader, zaa);
                                fastJsonResponse.addConcreteTypeInternal(field, field.zae, null);
                            } else {
                                this.zat.push(1);
                                if (cZai5 != '{') {
                                    throw new ParseException("Expected start of object");
                                }
                                try {
                                    FastJsonResponse fastJsonResponseZad = field.zad();
                                    zaz(bufferedReader, fastJsonResponseZad);
                                    fastJsonResponse.addConcreteTypeInternal(field, field.zae, fastJsonResponseZad);
                                } catch (IllegalAccessException e3) {
                                    throw new ParseException("Error instantiating inner object", e3);
                                } catch (InstantiationException e4) {
                                    throw new ParseException("Error instantiating inner object", e4);
                                }
                            }
                        }
                        break;
                    default:
                        throw new ParseException("Invalid field type " + i3);
                }
                zaw(4);
                zaw(2);
                char cZai6 = zai(bufferedReader);
                if (cZai6 == ',') {
                    strZaq = zaq(bufferedReader);
                } else {
                    if (cZai6 != '}') {
                        throw new ParseException("Expected end of object or field separator, but found: " + cZai6);
                    }
                    strZaq = null;
                }
            }
        }
        zaw(1);
        return true;
    }

    @KeepForSdk
    public void parse(@NonNull InputStream inputStream, @NonNull T t2) throws ParseException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 1024);
        try {
            try {
                this.zat.push(0);
                char cZai = zai(bufferedReader);
                if (cZai == 0) {
                    throw new ParseException("No data to parse");
                }
                if (cZai == '[') {
                    this.zat.push(5);
                    Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = t2.getFieldMappings();
                    if (fieldMappings.size() != 1) {
                        throw new ParseException("Object array response class must have a single Field");
                    }
                    FastJsonResponse.Field<?, ?> value = fieldMappings.entrySet().iterator().next().getValue();
                    t2.addConcreteTypeArrayInternal(value, value.zae, zav(bufferedReader, value));
                } else {
                    if (cZai != '{') {
                        throw new ParseException("Unexpected token: " + cZai);
                    }
                    this.zat.push(1);
                    zaz(bufferedReader, t2);
                }
                zaw(0);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                    Log.w("FastParser", "Failed to close reader while parsing.");
                }
            } catch (IOException e3) {
                throw new ParseException(e3);
            }
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (IOException unused2) {
                Log.w("FastParser", "Failed to close reader while parsing.");
            }
            throw th;
        }
    }
}
