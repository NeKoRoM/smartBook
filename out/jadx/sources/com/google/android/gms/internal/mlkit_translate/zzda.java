package com.google.android.gms.internal.mlkit_translate;

import com.json.mediationsdk.metadata.C13781a;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import okio.internal.Buffer;

/* JADX INFO: loaded from: classes7.dex */
public final class zzda implements Closeable {
    private final Reader zzb;
    private long zzi;
    private int zzj;
    private int[] zzk;
    private String[] zzm;
    private int[] zzn;
    private zzcj zzc = zzcj.LEGACY_STRICT;
    private final char[] zzd = new char[1024];
    private int zze = 0;
    private int zzf = 0;
    private int zzg = 0;
    private int zzh = 0;
    int zza = 0;
    private int zzl = 1;

    static {
        zzcl.zza = new zzcz();
    }

    public zzda(Reader reader) {
        int[] iArr = new int[32];
        this.zzk = iArr;
        iArr[0] = 6;
        this.zzm = new String[32];
        this.zzn = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.zzb = reader;
    }

    private final int zzo(boolean z2) throws IOException {
        int i3 = this.zze;
        int i4 = this.zzf;
        while (true) {
            if (i3 == i4) {
                this.zze = i3;
                if (!zzw(1)) {
                    if (z2) {
                        throw new EOFException("End of input".concat(zzc()));
                    }
                    return -1;
                }
                i3 = this.zze;
                i4 = this.zzf;
            }
            char[] cArr = this.zzd;
            int i5 = i3 + 1;
            char c3 = cArr[i3];
            if (c3 == '\n') {
                this.zzg++;
                this.zzh = i5;
            } else if (c3 != ' ' && c3 != '\r' && c3 != '\t') {
                if (c3 == '/') {
                    this.zze = i5;
                    if (i5 == i4) {
                        this.zze = i3;
                        boolean zZzw = zzw(2);
                        this.zze++;
                        if (!zZzw) {
                            return 47;
                        }
                    }
                    zzt();
                    int i6 = this.zze;
                    char c4 = cArr[i6];
                    if (c4 == '*') {
                        this.zze = i6 + 1;
                        while (true) {
                            if (this.zze + 2 > this.zzf && !zzw(2)) {
                                throw zzp("Unterminated comment");
                            }
                            char[] cArr2 = this.zzd;
                            int i7 = this.zze;
                            if (cArr2[i7] != '\n') {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= 2) {
                                        i3 = this.zze + 2;
                                        i4 = this.zzf;
                                        break;
                                    }
                                    if (this.zzd[this.zze + i8] != "*/".charAt(i8)) {
                                        break;
                                    }
                                    i8++;
                                }
                            } else {
                                this.zzg++;
                                this.zzh = i7 + 1;
                            }
                            this.zze++;
                        }
                    } else {
                        if (c4 != '/') {
                            return 47;
                        }
                        this.zze = i6 + 1;
                        zzv();
                        i3 = this.zze;
                        i4 = this.zzf;
                    }
                } else {
                    if (c3 != '#') {
                        this.zze = i5;
                        return c3;
                    }
                    this.zze = i5;
                    zzt();
                    zzv();
                    i3 = this.zze;
                    i4 = this.zzf;
                }
            }
            i3 = i5;
        }
    }

    private final zzdd zzp(String str) throws zzdd {
        throw new zzdd(str + zzc() + "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json");
    }

    private final IllegalStateException zzq(String str) throws IOException {
        int iZzn = zzn();
        String strZza = zzdb.zza(zzn());
        String strZzc = zzc();
        StringBuilder sb = new StringBuilder();
        sb.append("Expected ");
        sb.append(str);
        sb.append(" but was ");
        sb.append(strZza);
        sb.append(strZzc);
        sb.append("\nSee ");
        sb.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(iZzn == 9 ? "adapter-not-null-safe" : "unexpected-json-structure"));
        return new IllegalStateException(sb.toString());
    }

    private final String zzr(char c3) throws IOException {
        char[] cArr;
        int i3;
        StringBuilder sb = null;
        do {
            int i4 = this.zze;
            int i5 = this.zzf;
            int i6 = i4;
            while (true) {
                cArr = this.zzd;
                if (i4 < i5) {
                    int i7 = i4 + 1;
                    char c4 = cArr[i4];
                    zzcj zzcjVar = this.zzc;
                    zzcj zzcjVar2 = zzcj.STRICT;
                    if (zzcjVar == zzcjVar2 && c4 < ' ') {
                        throw zzp("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                    }
                    if (c4 == c3) {
                        int i8 = (i7 - i6) - 1;
                        this.zze = i7;
                        if (sb == null) {
                            return new String(cArr, i6, i8);
                        }
                        sb.append(cArr, i6, i8);
                        return sb.toString();
                    }
                    char c5 = '\n';
                    if (c4 == '\\') {
                        int i9 = i7 - i6;
                        int i10 = i9 - 1;
                        this.zze = i7;
                        if (sb == null) {
                            sb = new StringBuilder(Math.max(i9 + i9, 16));
                        }
                        sb.append(cArr, i6, i10);
                        if (this.zze == this.zzf && !zzw(1)) {
                            throw zzp("Unterminated escape sequence");
                        }
                        char[] cArr2 = this.zzd;
                        int i11 = this.zze;
                        int i12 = i11 + 1;
                        this.zze = i12;
                        char c6 = cArr2[i11];
                        if (c6 != '\n') {
                            if (c6 == '\"') {
                                c5 = c6;
                            } else {
                                if (c6 != '\'') {
                                    if (c6 != '/' && c6 != '\\') {
                                        if (c6 == 'b') {
                                            c5 = '\b';
                                        } else if (c6 == 'f') {
                                            c5 = '\f';
                                        } else if (c6 != 'n') {
                                            if (c6 == 'r') {
                                                c5 = '\r';
                                            } else if (c6 == 't') {
                                                c5 = '\t';
                                            } else {
                                                if (c6 != 'u') {
                                                    throw zzp("Invalid escape sequence");
                                                }
                                                if (i11 + 5 > this.zzf && !zzw(4)) {
                                                    throw zzp("Unterminated escape sequence");
                                                }
                                                int i13 = this.zze;
                                                int i14 = i13 + 4;
                                                int i15 = 0;
                                                while (i13 < i14) {
                                                    char[] cArr3 = this.zzd;
                                                    int i16 = i15 << 4;
                                                    char c7 = cArr3[i13];
                                                    if (c7 >= '0' && c7 <= '9') {
                                                        i3 = c7 - '0';
                                                    } else if (c7 >= 'a' && c7 <= 'f') {
                                                        i3 = c7 - 'W';
                                                    } else {
                                                        if (c7 < 'A' || c7 > 'F') {
                                                            throw zzp("Malformed Unicode escape \\u".concat(new String(cArr3, this.zze, 4)));
                                                        }
                                                        i3 = c7 - '7';
                                                    }
                                                    i15 = i16 + i3;
                                                    i13++;
                                                }
                                                this.zze += 4;
                                                c5 = (char) i15;
                                            }
                                        }
                                    }
                                }
                                c5 = c6;
                            }
                            sb.append(c5);
                            i6 = this.zze;
                            i5 = this.zzf;
                            i4 = i6;
                        } else {
                            if (this.zzc == zzcjVar2) {
                                throw zzp("Cannot escape a newline character in strict mode");
                            }
                            this.zzg++;
                            this.zzh = i12;
                        }
                        if (this.zzc == zzcjVar2) {
                            throw zzp("Invalid escaped character \"'\" in strict mode");
                        }
                        c5 = c6;
                        sb.append(c5);
                        i6 = this.zze;
                        i5 = this.zzf;
                        i4 = i6;
                    } else {
                        if (c4 == '\n') {
                            this.zzg++;
                            this.zzh = i7;
                        }
                        i4 = i7;
                    }
                }
            }
            int i17 = i4 - i6;
            if (sb == null) {
                sb = new StringBuilder(Math.max(i17 + i17, 16));
            }
            sb.append(cArr, i6, i17);
            this.zze = i4;
        } while (zzw(1));
        throw zzp("Unterminated string");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    private final String zzs() throws IOException {
        String string;
        int i3 = 0;
        StringBuilder sb = null;
        while (true) {
            int i4 = 0;
            while (true) {
                int i5 = this.zze + i4;
                if (i5 < this.zzf) {
                    char c3 = this.zzd[i5];
                    if (c3 != '\t' && c3 != '\n' && c3 != '\f' && c3 != '\r' && c3 != ' ') {
                        if (c3 != '#') {
                            if (c3 != ',') {
                                if (c3 != '/' && c3 != '=') {
                                    if (c3 != '{' && c3 != '}' && c3 != ':') {
                                        if (c3 != ';') {
                                            switch (c3) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i4++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        zzt();
                    }
                    i3 = i4;
                } else if (i4 >= 1024) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i4, 16));
                    }
                    sb.append(this.zzd, this.zze, i4);
                    this.zze += i4;
                    if (!zzw(1)) {
                    }
                } else if (!zzw(i4 + 1)) {
                    i3 = i4;
                }
                if (sb == null) {
                    string = new String(this.zzd, this.zze, i3);
                } else {
                    sb.append(this.zzd, this.zze, i3);
                    string = sb.toString();
                }
                this.zze += i3;
                return string;
            }
        }
    }

    private final void zzt() throws zzdd {
        if (this.zzc != zzcj.LENIENT) {
            throw zzp("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    private final void zzu(int i3) throws zzdd {
        int i4 = this.zzl;
        if (i4 - 1 >= 1280) {
            throw new zzdd("Nesting limit 1280 reached" + zzc());
        }
        int[] iArr = this.zzk;
        if (i4 == iArr.length) {
            int i5 = i4 + i4;
            this.zzk = Arrays.copyOf(iArr, i5);
            this.zzn = Arrays.copyOf(this.zzn, i5);
            this.zzm = (String[]) Arrays.copyOf(this.zzm, i5);
        }
        int[] iArr2 = this.zzk;
        int i6 = this.zzl;
        this.zzl = i6 + 1;
        iArr2[i6] = i3;
    }

    private final void zzv() throws IOException {
        char c3;
        do {
            if (this.zze >= this.zzf && !zzw(1)) {
                return;
            }
            char[] cArr = this.zzd;
            int i3 = this.zze;
            int i4 = i3 + 1;
            this.zze = i4;
            c3 = cArr[i3];
            if (c3 == '\n') {
                this.zzg++;
                this.zzh = i4;
                return;
            }
        } while (c3 != '\r');
    }

    private final boolean zzw(int i3) throws IOException {
        int i4;
        int i5 = this.zzh;
        int i6 = this.zze;
        this.zzh = i5 - i6;
        char[] cArr = this.zzd;
        int i7 = this.zzf;
        if (i7 != i6) {
            int i8 = i7 - i6;
            this.zzf = i8;
            System.arraycopy(cArr, i6, cArr, 0, i8);
        } else {
            this.zzf = 0;
        }
        this.zze = 0;
        do {
            Reader reader = this.zzb;
            int i9 = this.zzf;
            int i10 = reader.read(cArr, i9, 1024 - i9);
            if (i10 == -1) {
                return false;
            }
            i4 = this.zzf + i10;
            this.zzf = i4;
            if (this.zzg == 0 && this.zzh == 0 && i4 > 0 && cArr[0] == 65279) {
                this.zze++;
                this.zzh = 1;
                i3++;
            }
        } while (i4 < i3);
        return true;
    }

    private final boolean zzx(char c3) throws IOException {
        if (c3 == '\t' || c3 == '\n' || c3 == '\f' || c3 == '\r' || c3 == ' ') {
            return false;
        }
        if (c3 != '#') {
            if (c3 == ',') {
                return false;
            }
            if (c3 != '/' && c3 != '=') {
                if (c3 == '{' || c3 == '}' || c3 == ':') {
                    return false;
                }
                if (c3 != ';') {
                    switch (c3) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        zzt();
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza = 0;
        this.zzk[0] = 8;
        this.zzl = 1;
        this.zzb.close();
    }

    public final String toString() {
        return zzda.class.getSimpleName().concat(zzc());
    }

    /* JADX WARN: Code duplicated, block: B:106:0x016a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0172  */
    /* JADX WARN: Code duplicated, block: B:113:0x0189  */
    /* JADX WARN: Code duplicated, block: B:116:0x019b  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b3 A[PHI: r3 r4
      0x01b3: PHI (r3v10 int) = (r3v9 int), (r3v13 int) binds: [B:115:0x0199, B:122:0x01ad] A[DONT_GENERATE, DONT_INLINE]
      0x01b3: PHI (r4v9 int) = (r4v8 int), (r4v10 int) binds: [B:115:0x0199, B:122:0x01ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:125:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:127:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:167:0x021f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0221  */
    /* JADX WARN: Code duplicated, block: B:170:0x0227 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:173:0x022f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0236 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x0239 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x0249 A[DONT_INVERT, PHI: r1 r6
      0x0249: PHI (r1v58 char) = (r1v57 char), (r1v61 char) binds: [B:166:0x021d, B:172:0x022c] A[DONT_GENERATE, DONT_INLINE]
      0x0249: PHI (r6v23 char) = (r6v12 char), (r6v24 char) binds: [B:166:0x021d, B:172:0x022c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:184:0x024b  */
    /* JADX WARN: Code duplicated, block: B:197:0x0268  */
    /* JADX WARN: Code duplicated, block: B:199:0x026c  */
    /* JADX WARN: Code duplicated, block: B:202:0x0271  */
    /* JADX WARN: Code duplicated, block: B:207:0x027d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:208:0x027e  */
    /* JADX WARN: Code duplicated, block: B:210:0x028a  */
    /* JADX WARN: Code duplicated, block: B:212:0x0292  */
    /* JADX WARN: Code duplicated, block: B:214:0x0299 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:215:0x029a  */
    /* JADX WARN: Code duplicated, block: B:216:0x029d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:226:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:228:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:243:0x02ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:246:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:248:0x0304  */
    /* JADX WARN: Code duplicated, block: B:249:0x0307  */
    /* JADX WARN: Code duplicated, block: B:251:0x030c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x030f  */
    /* JADX WARN: Code duplicated, block: B:255:0x0314  */
    /* JADX WARN: Code duplicated, block: B:257:0x031c  */
    /* JADX WARN: Code duplicated, block: B:266:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x012b  */
    /* JADX WARN: Code duplicated, block: B:93:0x013b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0142  */
    /* JADX WARN: Code duplicated, block: B:98:0x014b  */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0236, code lost:
    
        if (r14 == false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x029d, code lost:
    
        if (r4 == 1) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final int zza() throws IOException {
        int iZzo;
        int iZzo2;
        int iZzo3;
        char c3;
        String str;
        String str2;
        int i3;
        int i4;
        int length;
        char c4;
        char[] cArr;
        int i5;
        int i6;
        long j3;
        char c5;
        int i7;
        boolean z2;
        boolean z3;
        char c6;
        int i8;
        char c7;
        int[] iArr = this.zzk;
        int i9 = this.zzl - 1;
        int i10 = iArr[i9];
        int i11 = 3;
        boolean z4 = true;
        if (i10 == 1) {
            iArr[i9] = 2;
        } else {
            if (i10 != 2) {
                if (i10 == 3 || i10 == 5) {
                    iArr[i9] = 4;
                    if (i10 != 5 || (iZzo2 = zzo(true)) == 44) {
                        iZzo = zzo(true);
                        if (iZzo != 34) {
                            i11 = 13;
                        } else {
                            if (iZzo != 39) {
                                zzt();
                                this.zza = 12;
                                return 12;
                            }
                            if (iZzo != 125) {
                                zzt();
                                this.zze--;
                                if (zzx((char) iZzo)) {
                                    throw zzp("Expected name");
                                }
                                i11 = 14;
                            } else {
                                if (i10 == 5) {
                                    throw zzp("Expected name");
                                }
                                i11 = 2;
                            }
                        }
                    } else {
                        if (iZzo2 == 59) {
                            zzt();
                            iZzo = zzo(true);
                            if (iZzo != 34) {
                                i11 = 13;
                            } else {
                                if (iZzo != 39) {
                                    zzt();
                                    this.zza = 12;
                                    return 12;
                                }
                                if (iZzo != 125) {
                                    zzt();
                                    this.zze--;
                                    if (zzx((char) iZzo)) {
                                        throw zzp("Expected name");
                                    }
                                    i11 = 14;
                                } else if (i10 == 5) {
                                    throw zzp("Expected name");
                                }
                            }
                        } else if (iZzo2 != 125) {
                            throw zzp("Unterminated object");
                        }
                        i11 = 2;
                    }
                } else if (i10 == 4) {
                    iArr[i9] = 5;
                    int iZzo4 = zzo(true);
                    if (iZzo4 != 58) {
                        if (iZzo4 != 61) {
                            throw zzp("Expected ':'");
                        }
                        zzt();
                        if (this.zze < this.zzf || zzw(1)) {
                            char[] cArr2 = this.zzd;
                            int i12 = this.zze;
                            if (cArr2[i12] == '>') {
                                this.zze = i12 + 1;
                            }
                        }
                    }
                } else if (i10 == 6) {
                    if (this.zzc == zzcj.LENIENT) {
                        zzo(true);
                        int i13 = this.zze;
                        this.zze = i13 - 1;
                        if (i13 + 4 <= this.zzf || zzw(5)) {
                            int i14 = this.zze;
                            char[] cArr3 = this.zzd;
                            if (cArr3[i14] == ')' && cArr3[i14 + 1] == ']' && cArr3[i14 + 2] == '}' && cArr3[i14 + 3] == '\'' && cArr3[i14 + 4] == '\n') {
                                this.zze = i14 + 5;
                            }
                        }
                    }
                    this.zzk[this.zzl - 1] = 7;
                } else {
                    if (i10 == 7) {
                        if (zzo(false) == -1) {
                            i11 = 17;
                        } else {
                            zzt();
                            this.zze--;
                        }
                    } else if (i10 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                    iZzo3 = zzo(true);
                    if (iZzo3 != 34) {
                        if (iZzo3 != 39) {
                            zzt();
                            this.zza = 8;
                            return 8;
                        }
                        if (iZzo3 != 44 && iZzo3 != 59) {
                            if (iZzo3 != 91) {
                                if (iZzo3 != 93) {
                                    if (iZzo3 != 123) {
                                        int i15 = this.zze - 1;
                                        this.zze = i15;
                                        c3 = this.zzd[i15];
                                        if (c3 != 't' || c3 == 'T') {
                                            str = "TRUE";
                                            str2 = C13781a.f101796g;
                                            i3 = 5;
                                        } else {
                                            if (c3 != 'f' && c3 != 'F') {
                                                if (c3 != 'n' && c3 != 'N') {
                                                    i3 = 0;
                                                    break;
                                                }
                                                str = "NULL";
                                                str2 = "null";
                                                i3 = 7;
                                                if (i3 != 0) {
                                                    return i3;
                                                }
                                                cArr = this.zzd;
                                                i5 = this.zze;
                                                i6 = this.zzf;
                                                long j4 = 0;
                                                j3 = 0;
                                                c5 = 0;
                                                i7 = 0;
                                                z2 = true;
                                                z3 = false;
                                                while (true) {
                                                    if (i5 + i7 != i6) {
                                                        c6 = cArr[i5 + i7];
                                                        if (c6 != '+') {
                                                            if (c6 != 'E' || c6 == 'e') {
                                                                if (c5 != 2 || c5 == 4) {
                                                                    c5 = 5;
                                                                    i7++;
                                                                }
                                                            } else if (c6 == '-') {
                                                                if (c5 == 0) {
                                                                    c5 = 1;
                                                                    z3 = true;
                                                                } else {
                                                                    if (c5 != 5) {
                                                                    }
                                                                    c5 = 6;
                                                                }
                                                                i7++;
                                                            } else if (c6 != '.') {
                                                                if (c6 >= '0' && c6 <= '9') {
                                                                    if (c5 == 1 || c5 == 0) {
                                                                        j3 = -(c6 - '0');
                                                                        c5 = 2;
                                                                    } else if (c5 == 2) {
                                                                        if (j3 != j4) {
                                                                            long j5 = (10 * j3) - ((long) (c6 - '0'));
                                                                            z2 &= j3 > Buffer.OVERFLOW_ZONE || (j3 == Buffer.OVERFLOW_ZONE && j5 < j3);
                                                                            j3 = j5;
                                                                        }
                                                                    } else if (c5 == 3) {
                                                                        c5 = 4;
                                                                    } else if (c5 == 5 || c5 == 6) {
                                                                        c5 = 7;
                                                                    }
                                                                    j4 = 0;
                                                                    i7++;
                                                                } else if (!zzx(c6)) {
                                                                    c7 = 2;
                                                                    if (c5 == 2) {
                                                                        if (z2) {
                                                                            if (j3 == Long.MIN_VALUE) {
                                                                                z4 = z3;
                                                                            } else if (z3) {
                                                                            }
                                                                            if (j3 == 0) {
                                                                                if (!z4) {
                                                                                }
                                                                                this.zzi = j3;
                                                                                this.zze += i7;
                                                                                i8 = 15;
                                                                            }
                                                                            j3 = -j3;
                                                                            this.zzi = j3;
                                                                            this.zze += i7;
                                                                            i8 = 15;
                                                                        }
                                                                        c7 = 2;
                                                                        c5 = 2;
                                                                        if (c5 != c7) {
                                                                        }
                                                                        this.zzj = i7;
                                                                        i8 = 16;
                                                                    } else if (c5 != c7 || c5 == 4 || c5 == 7) {
                                                                        this.zzj = i7;
                                                                        i8 = 16;
                                                                    }
                                                                    this.zza = i8;
                                                                }
                                                            } else if (c5 == 2) {
                                                                c5 = 3;
                                                                i7++;
                                                            }
                                                            if (i8 != 0) {
                                                                return i8;
                                                            }
                                                            if (zzx(this.zzd[this.zze])) {
                                                                throw zzp("Expected value");
                                                            }
                                                            zzt();
                                                            this.zza = 10;
                                                            return 10;
                                                        }
                                                        if (c5 != 5) {
                                                        }
                                                        c5 = 6;
                                                        i7++;
                                                    } else if (i7 != 1024) {
                                                        if (zzw(i7 + 1)) {
                                                            int i16 = this.zze;
                                                            i6 = this.zzf;
                                                            i5 = i16;
                                                            c6 = cArr[i5 + i7];
                                                            if (c6 != '+') {
                                                                if (c6 != 'E') {
                                                                    if (c5 != 2) {
                                                                    }
                                                                    c5 = 5;
                                                                    i7++;
                                                                } else {
                                                                    if (c5 != 2) {
                                                                    }
                                                                    c5 = 5;
                                                                    i7++;
                                                                }
                                                                if (i8 != 0) {
                                                                    return i8;
                                                                }
                                                                if (zzx(this.zzd[this.zze])) {
                                                                    throw zzp("Expected value");
                                                                }
                                                                zzt();
                                                                this.zza = 10;
                                                                return 10;
                                                            }
                                                            if (c5 != 5) {
                                                            }
                                                            c5 = 6;
                                                            i7++;
                                                        }
                                                        c7 = 2;
                                                        if (c5 == 2) {
                                                            if (c5 != c7) {
                                                            }
                                                            this.zzj = i7;
                                                            i8 = 16;
                                                        } else {
                                                            if (z2) {
                                                                if (j3 == Long.MIN_VALUE) {
                                                                    z4 = z3;
                                                                } else if (z3) {
                                                                }
                                                                if (j3 == 0) {
                                                                    if (!z4) {
                                                                    }
                                                                    this.zzi = j3;
                                                                    this.zze += i7;
                                                                    i8 = 15;
                                                                }
                                                                j3 = -j3;
                                                                this.zzi = j3;
                                                                this.zze += i7;
                                                                i8 = 15;
                                                            }
                                                            c7 = 2;
                                                            c5 = 2;
                                                            if (c5 != c7) {
                                                            }
                                                            this.zzj = i7;
                                                            i8 = 16;
                                                        }
                                                        this.zza = i8;
                                                        if (i8 != 0) {
                                                            return i8;
                                                        }
                                                        if (zzx(this.zzd[this.zze])) {
                                                            throw zzp("Expected value");
                                                        }
                                                        zzt();
                                                        this.zza = 10;
                                                        return 10;
                                                    }
                                                    i8 = 0;
                                                    if (i8 != 0) {
                                                        return i8;
                                                    }
                                                    if (zzx(this.zzd[this.zze])) {
                                                        throw zzp("Expected value");
                                                    }
                                                    zzt();
                                                    this.zza = 10;
                                                    return 10;
                                                }
                                            }
                                            str = "FALSE";
                                            str2 = "false";
                                            i3 = 6;
                                        }
                                        zzcj zzcjVar = this.zzc;
                                        zzcj zzcjVar2 = zzcj.STRICT;
                                        i4 = 0;
                                        while (true) {
                                            length = str2.length();
                                            if (i4 >= length) {
                                                if ((this.zze + length < this.zzf && !zzw(length + 1)) || !zzx(this.zzd[this.zze + length])) {
                                                    this.zze += length;
                                                    this.zza = i3;
                                                    break;
                                                }
                                                break;
                                            }
                                            if ((this.zze + i4 >= this.zzf || zzw(i4 + 1)) && ((c4 = this.zzd[this.zze + i4]) == str2.charAt(i4) || (zzcjVar != zzcjVar2 && c4 == str.charAt(i4)))) {
                                            }
                                            i3 = 0;
                                            break;
                                        }
                                        if (i3 != 0) {
                                            return i3;
                                        }
                                        cArr = this.zzd;
                                        i5 = this.zze;
                                        i6 = this.zzf;
                                        long j6 = 0;
                                        j3 = 0;
                                        c5 = 0;
                                        i7 = 0;
                                        z2 = true;
                                        z3 = false;
                                        while (true) {
                                            if (i5 + i7 != i6) {
                                                c6 = cArr[i5 + i7];
                                                if (c6 != '+') {
                                                    if (c6 != 'E') {
                                                        if (c5 != 2) {
                                                        }
                                                        c5 = 5;
                                                        i7++;
                                                    } else {
                                                        if (c5 != 2) {
                                                        }
                                                        c5 = 5;
                                                        i7++;
                                                    }
                                                    if (i8 != 0) {
                                                        return i8;
                                                    }
                                                    if (zzx(this.zzd[this.zze])) {
                                                        throw zzp("Expected value");
                                                    }
                                                    zzt();
                                                    this.zza = 10;
                                                    return 10;
                                                }
                                                if (c5 != 5) {
                                                }
                                                c5 = 6;
                                                i7++;
                                            } else if (i7 != 1024) {
                                                if (zzw(i7 + 1)) {
                                                    int i17 = this.zze;
                                                    i6 = this.zzf;
                                                    i5 = i17;
                                                    c6 = cArr[i5 + i7];
                                                    if (c6 != '+') {
                                                        if (c6 != 'E') {
                                                            if (c5 != 2) {
                                                            }
                                                            c5 = 5;
                                                            i7++;
                                                        } else {
                                                            if (c5 != 2) {
                                                            }
                                                            c5 = 5;
                                                            i7++;
                                                        }
                                                        if (i8 != 0) {
                                                            return i8;
                                                        }
                                                        if (zzx(this.zzd[this.zze])) {
                                                            throw zzp("Expected value");
                                                        }
                                                        zzt();
                                                        this.zza = 10;
                                                        return 10;
                                                    }
                                                    if (c5 != 5) {
                                                    }
                                                    c5 = 6;
                                                    i7++;
                                                }
                                                c7 = 2;
                                                if (c5 == 2) {
                                                    if (c5 != c7) {
                                                    }
                                                    this.zzj = i7;
                                                    i8 = 16;
                                                } else {
                                                    if (z2) {
                                                        if (j3 == Long.MIN_VALUE) {
                                                            z4 = z3;
                                                        } else if (z3) {
                                                        }
                                                        if (j3 == 0) {
                                                            if (!z4) {
                                                            }
                                                            this.zzi = j3;
                                                            this.zze += i7;
                                                            i8 = 15;
                                                        }
                                                        j3 = -j3;
                                                        this.zzi = j3;
                                                        this.zze += i7;
                                                        i8 = 15;
                                                    }
                                                    c7 = 2;
                                                    c5 = 2;
                                                    if (c5 != c7) {
                                                    }
                                                    this.zzj = i7;
                                                    i8 = 16;
                                                }
                                                this.zza = i8;
                                                if (i8 != 0) {
                                                    return i8;
                                                }
                                                if (zzx(this.zzd[this.zze])) {
                                                    throw zzp("Expected value");
                                                }
                                                zzt();
                                                this.zza = 10;
                                                return 10;
                                            }
                                            i8 = 0;
                                            if (i8 != 0) {
                                                return i8;
                                            }
                                            if (zzx(this.zzd[this.zze])) {
                                                throw zzp("Expected value");
                                            }
                                            zzt();
                                            this.zza = 10;
                                            return 10;
                                        }
                                    }
                                    i11 = 1;
                                }
                            }
                        }
                        if (i10 == 1 && i10 != 2) {
                            throw zzp("Unexpected value");
                        }
                        zzt();
                        this.zze--;
                        this.zza = 7;
                        return 7;
                    }
                    i11 = 9;
                }
                this.zza = i11;
                return i11;
            }
            int iZzo5 = zzo(true);
            if (iZzo5 != 44) {
                if (iZzo5 == 59) {
                    zzt();
                } else if (iZzo5 != 93) {
                    throw zzp("Unterminated array");
                }
                i11 = 4;
                this.zza = i11;
                return i11;
            }
        }
        iZzo3 = zzo(true);
        if (iZzo3 != 34) {
            if (iZzo3 != 39) {
                zzt();
                this.zza = 8;
                return 8;
            }
            if (iZzo3 != 44) {
                if (iZzo3 != 91) {
                    if (iZzo3 != 93) {
                        if (iZzo3 != 123) {
                            int i18 = this.zze - 1;
                            this.zze = i18;
                            c3 = this.zzd[i18];
                            if (c3 != 't') {
                                str = "TRUE";
                                str2 = C13781a.f101796g;
                                i3 = 5;
                                zzcj zzcjVar3 = this.zzc;
                                zzcj zzcjVar4 = zzcj.STRICT;
                                i4 = 0;
                                while (true) {
                                    length = str2.length();
                                    if (i4 >= length) {
                                        if (this.zze + length < this.zzf) {
                                        }
                                        this.zze += length;
                                        this.zza = i3;
                                        break;
                                    }
                                    i4 = this.zze + i4 >= this.zzf ? i4 + 1 : i4 + 1;
                                }
                                if (i3 != 0) {
                                    return i3;
                                }
                                cArr = this.zzd;
                                i5 = this.zze;
                                i6 = this.zzf;
                                long j7 = 0;
                                j3 = 0;
                                c5 = 0;
                                i7 = 0;
                                z2 = true;
                                z3 = false;
                                while (true) {
                                    if (i5 + i7 != i6) {
                                        c6 = cArr[i5 + i7];
                                        if (c6 != '+') {
                                            if (c6 != 'E') {
                                                if (c5 != 2) {
                                                }
                                                c5 = 5;
                                                i7++;
                                            } else {
                                                if (c5 != 2) {
                                                }
                                                c5 = 5;
                                                i7++;
                                            }
                                            if (i8 != 0) {
                                                return i8;
                                            }
                                            if (zzx(this.zzd[this.zze])) {
                                                throw zzp("Expected value");
                                            }
                                            zzt();
                                            this.zza = 10;
                                            return 10;
                                        }
                                        if (c5 != 5) {
                                        }
                                        c5 = 6;
                                        i7++;
                                    } else if (i7 != 1024) {
                                        if (zzw(i7 + 1)) {
                                            int i19 = this.zze;
                                            i6 = this.zzf;
                                            i5 = i19;
                                            c6 = cArr[i5 + i7];
                                            if (c6 != '+') {
                                                if (c6 != 'E') {
                                                    if (c5 != 2) {
                                                    }
                                                    c5 = 5;
                                                    i7++;
                                                } else {
                                                    if (c5 != 2) {
                                                    }
                                                    c5 = 5;
                                                    i7++;
                                                }
                                                if (i8 != 0) {
                                                    return i8;
                                                }
                                                if (zzx(this.zzd[this.zze])) {
                                                    throw zzp("Expected value");
                                                }
                                                zzt();
                                                this.zza = 10;
                                                return 10;
                                            }
                                            if (c5 != 5) {
                                            }
                                            c5 = 6;
                                            i7++;
                                        }
                                        c7 = 2;
                                        if (c5 == 2) {
                                            if (c5 != c7) {
                                            }
                                            this.zzj = i7;
                                            i8 = 16;
                                        } else {
                                            if (z2) {
                                                if (j3 == Long.MIN_VALUE) {
                                                    z4 = z3;
                                                } else if (z3) {
                                                }
                                                if (j3 == 0) {
                                                    if (!z4) {
                                                    }
                                                    this.zzi = j3;
                                                    this.zze += i7;
                                                    i8 = 15;
                                                }
                                                j3 = -j3;
                                                this.zzi = j3;
                                                this.zze += i7;
                                                i8 = 15;
                                            }
                                            c7 = 2;
                                            c5 = 2;
                                            if (c5 != c7) {
                                            }
                                            this.zzj = i7;
                                            i8 = 16;
                                        }
                                        this.zza = i8;
                                        if (i8 != 0) {
                                            return i8;
                                        }
                                        if (zzx(this.zzd[this.zze])) {
                                            throw zzp("Expected value");
                                        }
                                        zzt();
                                        this.zza = 10;
                                        return 10;
                                    }
                                    i8 = 0;
                                    if (i8 != 0) {
                                        return i8;
                                    }
                                    if (zzx(this.zzd[this.zze])) {
                                        throw zzp("Expected value");
                                    }
                                    zzt();
                                    this.zza = 10;
                                    return 10;
                                }
                            }
                            str = "TRUE";
                            str2 = C13781a.f101796g;
                            i3 = 5;
                            zzcj zzcjVar5 = this.zzc;
                            zzcj zzcjVar6 = zzcj.STRICT;
                            i4 = 0;
                            while (true) {
                                length = str2.length();
                                if (i4 >= length) {
                                    if (this.zze + length < this.zzf) {
                                    }
                                    this.zze += length;
                                    this.zza = i3;
                                    break;
                                }
                                if (this.zze + i4 >= this.zzf) {
                                }
                            }
                            if (i3 != 0) {
                                return i3;
                            }
                            cArr = this.zzd;
                            i5 = this.zze;
                            i6 = this.zzf;
                            long j8 = 0;
                            j3 = 0;
                            c5 = 0;
                            i7 = 0;
                            z2 = true;
                            z3 = false;
                            while (true) {
                                if (i5 + i7 != i6) {
                                    c6 = cArr[i5 + i7];
                                    if (c6 != '+') {
                                        if (c6 != 'E') {
                                            if (c5 != 2) {
                                            }
                                            c5 = 5;
                                            i7++;
                                        } else {
                                            if (c5 != 2) {
                                            }
                                            c5 = 5;
                                            i7++;
                                        }
                                        if (i8 != 0) {
                                            return i8;
                                        }
                                        if (zzx(this.zzd[this.zze])) {
                                            throw zzp("Expected value");
                                        }
                                        zzt();
                                        this.zza = 10;
                                        return 10;
                                    }
                                    if (c5 != 5) {
                                    }
                                    c5 = 6;
                                    i7++;
                                } else if (i7 != 1024) {
                                    if (zzw(i7 + 1)) {
                                        int i110 = this.zze;
                                        i6 = this.zzf;
                                        i5 = i110;
                                        c6 = cArr[i5 + i7];
                                        if (c6 != '+') {
                                            if (c6 != 'E') {
                                                if (c5 != 2) {
                                                }
                                                c5 = 5;
                                                i7++;
                                            } else {
                                                if (c5 != 2) {
                                                }
                                                c5 = 5;
                                                i7++;
                                            }
                                            if (i8 != 0) {
                                                return i8;
                                            }
                                            if (zzx(this.zzd[this.zze])) {
                                                throw zzp("Expected value");
                                            }
                                            zzt();
                                            this.zza = 10;
                                            return 10;
                                        }
                                        if (c5 != 5) {
                                        }
                                        c5 = 6;
                                        i7++;
                                    }
                                    c7 = 2;
                                    if (c5 == 2) {
                                        if (c5 != c7) {
                                        }
                                        this.zzj = i7;
                                        i8 = 16;
                                    } else {
                                        if (z2) {
                                            if (j3 == Long.MIN_VALUE) {
                                                z4 = z3;
                                            } else if (z3) {
                                            }
                                            if (j3 == 0) {
                                                if (!z4) {
                                                }
                                                this.zzi = j3;
                                                this.zze += i7;
                                                i8 = 15;
                                            }
                                            j3 = -j3;
                                            this.zzi = j3;
                                            this.zze += i7;
                                            i8 = 15;
                                        }
                                        c7 = 2;
                                        c5 = 2;
                                        if (c5 != c7) {
                                        }
                                        this.zzj = i7;
                                        i8 = 16;
                                    }
                                    this.zza = i8;
                                    if (i8 != 0) {
                                        return i8;
                                    }
                                    if (zzx(this.zzd[this.zze])) {
                                        throw zzp("Expected value");
                                    }
                                    zzt();
                                    this.zza = 10;
                                    return 10;
                                }
                                i8 = 0;
                                if (i8 != 0) {
                                    return i8;
                                }
                                if (zzx(this.zzd[this.zze])) {
                                    throw zzp("Expected value");
                                }
                                zzt();
                                this.zza = 10;
                                return 10;
                            }
                            i3 = 0;
                            if (i3 != 0) {
                                return i3;
                            }
                            cArr = this.zzd;
                            i5 = this.zze;
                            i6 = this.zzf;
                            long j9 = 0;
                            j3 = 0;
                            c5 = 0;
                            i7 = 0;
                            z2 = true;
                            z3 = false;
                            while (true) {
                                if (i5 + i7 != i6) {
                                    c6 = cArr[i5 + i7];
                                    if (c6 != '+') {
                                        if (c6 != 'E') {
                                            if (c5 != 2) {
                                            }
                                            c5 = 5;
                                            i7++;
                                        } else {
                                            if (c5 != 2) {
                                            }
                                            c5 = 5;
                                            i7++;
                                        }
                                        if (i8 != 0) {
                                            return i8;
                                        }
                                        if (zzx(this.zzd[this.zze])) {
                                            throw zzp("Expected value");
                                        }
                                        zzt();
                                        this.zza = 10;
                                        return 10;
                                    }
                                    if (c5 != 5) {
                                    }
                                    c5 = 6;
                                    i7++;
                                } else if (i7 != 1024) {
                                    if (zzw(i7 + 1)) {
                                        int i111 = this.zze;
                                        i6 = this.zzf;
                                        i5 = i111;
                                        c6 = cArr[i5 + i7];
                                        if (c6 != '+') {
                                            if (c6 != 'E') {
                                                if (c5 != 2) {
                                                }
                                                c5 = 5;
                                                i7++;
                                            } else {
                                                if (c5 != 2) {
                                                }
                                                c5 = 5;
                                                i7++;
                                            }
                                            if (i8 != 0) {
                                                return i8;
                                            }
                                            if (zzx(this.zzd[this.zze])) {
                                                throw zzp("Expected value");
                                            }
                                            zzt();
                                            this.zza = 10;
                                            return 10;
                                        }
                                        if (c5 != 5) {
                                        }
                                        c5 = 6;
                                        i7++;
                                    }
                                    c7 = 2;
                                    if (c5 == 2) {
                                        if (c5 != c7) {
                                        }
                                        this.zzj = i7;
                                        i8 = 16;
                                    } else {
                                        if (z2) {
                                            if (j3 == Long.MIN_VALUE) {
                                                z4 = z3;
                                            } else if (z3) {
                                            }
                                            if (j3 == 0) {
                                                if (!z4) {
                                                }
                                                this.zzi = j3;
                                                this.zze += i7;
                                                i8 = 15;
                                            }
                                            j3 = -j3;
                                            this.zzi = j3;
                                            this.zze += i7;
                                            i8 = 15;
                                        }
                                        c7 = 2;
                                        c5 = 2;
                                        if (c5 != c7) {
                                        }
                                        this.zzj = i7;
                                        i8 = 16;
                                    }
                                    this.zza = i8;
                                    if (i8 != 0) {
                                        return i8;
                                    }
                                    if (zzx(this.zzd[this.zze])) {
                                        throw zzp("Expected value");
                                    }
                                    zzt();
                                    this.zza = 10;
                                    return 10;
                                }
                                i8 = 0;
                                if (i8 != 0) {
                                    return i8;
                                }
                                if (zzx(this.zzd[this.zze])) {
                                    throw zzp("Expected value");
                                }
                                zzt();
                                this.zza = 10;
                                return 10;
                            }
                        }
                        i11 = 1;
                    }
                }
            }
            if (i10 == 1) {
            }
            zzt();
            this.zze--;
            this.zza = 7;
            return 7;
        }
        i11 = 9;
        this.zza = i11;
        return i11;
    }

    public final zzcj zzb() {
        return this.zzc;
    }

    final String zzc() {
        int i3 = this.zzg + 1;
        int i4 = this.zze - this.zzh;
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        for (int i5 = 0; i5 < this.zzl; i5++) {
            int i6 = this.zzk[i5];
            switch (i6) {
                case 1:
                case 2:
                    int i7 = this.zzn[i5];
                    sb.append('[');
                    sb.append(i7);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.zzm[i5];
                    if (str != null) {
                        sb.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError("Unknown scope value: " + i6);
            }
        }
        return " at line " + i3 + " column " + (i4 + 1) + " path " + sb.toString();
    }

    public final String zzd() throws IOException {
        String strZzr;
        int iZza = this.zza;
        if (iZza == 0) {
            iZza = zza();
        }
        if (iZza == 14) {
            strZzr = zzs();
        } else if (iZza == 12) {
            strZzr = zzr('\'');
        } else {
            if (iZza != 13) {
                throw zzq("a name");
            }
            strZzr = zzr('\"');
        }
        this.zza = 0;
        this.zzm[this.zzl - 1] = strZzr;
        return strZzr;
    }

    public final String zze() throws IOException {
        String string;
        int iZza = this.zza;
        if (iZza == 0) {
            iZza = zza();
        }
        if (iZza == 10) {
            string = zzs();
        } else if (iZza == 8) {
            string = zzr('\'');
        } else if (iZza == 9) {
            string = zzr('\"');
        } else if (iZza == 11) {
            string = null;
        } else if (iZza == 15) {
            string = Long.toString(this.zzi);
        } else {
            if (iZza != 16) {
                throw zzq("a string");
            }
            String str = new String(this.zzd, this.zze, this.zzj);
            this.zze += this.zzj;
            string = str;
        }
        this.zza = 0;
        int[] iArr = this.zzn;
        int i3 = this.zzl - 1;
        iArr[i3] = iArr[i3] + 1;
        return string;
    }

    public final void zzf() throws IOException {
        int iZza = this.zza;
        if (iZza == 0) {
            iZza = zza();
        }
        if (iZza != 3) {
            throw zzq("BEGIN_ARRAY");
        }
        zzu(1);
        this.zzn[this.zzl - 1] = 0;
        this.zza = 0;
    }

    public final void zzg() throws IOException {
        int iZza = this.zza;
        if (iZza == 0) {
            iZza = zza();
        }
        if (iZza != 1) {
            throw zzq("BEGIN_OBJECT");
        }
        zzu(3);
        this.zza = 0;
    }

    public final void zzh() throws IOException {
        int iZza = this.zza;
        if (iZza == 0) {
            iZza = zza();
        }
        if (iZza != 4) {
            throw zzq("END_ARRAY");
        }
        int i3 = this.zzl;
        this.zzl = i3 - 1;
        int[] iArr = this.zzn;
        int i4 = i3 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.zza = 0;
    }

    public final void zzi() throws IOException {
        int iZza = this.zza;
        if (iZza == 0) {
            iZza = zza();
        }
        if (iZza != 2) {
            throw zzq("END_OBJECT");
        }
        int i3 = this.zzl;
        int i4 = i3 - 1;
        this.zzl = i4;
        this.zzm[i4] = null;
        int[] iArr = this.zzn;
        int i5 = i3 - 2;
        iArr[i5] = iArr[i5] + 1;
        this.zza = 0;
    }

    public final void zzj() throws IOException {
        int iZza = this.zza;
        if (iZza == 0) {
            iZza = zza();
        }
        if (iZza != 7) {
            throw zzq("null");
        }
        this.zza = 0;
        int[] iArr = this.zzn;
        int i3 = this.zzl - 1;
        iArr[i3] = iArr[i3] + 1;
    }

    public final void zzk(zzcj zzcjVar) {
        Objects.requireNonNull(zzcjVar);
        this.zzc = zzcjVar;
    }

    public final boolean zzl() throws IOException {
        int iZza = this.zza;
        if (iZza == 0) {
            iZza = zza();
        }
        return (iZza == 2 || iZza == 4 || iZza == 17) ? false : true;
    }

    public final boolean zzm() throws IOException {
        int iZza = this.zza;
        if (iZza == 0) {
            iZza = zza();
        }
        if (iZza == 5) {
            this.zza = 0;
            int[] iArr = this.zzn;
            int i3 = this.zzl - 1;
            iArr[i3] = iArr[i3] + 1;
            return true;
        }
        if (iZza != 6) {
            throw zzq("a boolean");
        }
        this.zza = 0;
        int[] iArr2 = this.zzn;
        int i4 = this.zzl - 1;
        iArr2[i4] = iArr2[i4] + 1;
        return false;
    }

    public final int zzn() throws IOException {
        int iZza = this.zza;
        if (iZza == 0) {
            iZza = zza();
        }
        switch (iZza) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }
}
