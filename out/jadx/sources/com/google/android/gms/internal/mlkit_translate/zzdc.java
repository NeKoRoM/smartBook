package com.google.android.gms.internal.mlkit_translate;

import com.json.mediationsdk.metadata.C13781a;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
public final class zzdc implements Closeable, Flushable {
    private static final Pattern zza = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    private static final String[] zzb = new String[128];
    private static final String[] zzc;
    private final Writer zzd;
    private int[] zze = new int[32];
    private int zzf = 0;
    private final zzbz zzg;
    private final String zzh;
    private String zzi;
    private final boolean zzj;
    private zzcj zzk;
    private String zzl;

    static {
        for (int i3 = 0; i3 <= 31; i3++) {
            zzb[i3] = String.format("\\u%04x", Integer.valueOf(i3));
        }
        String[] strArr = zzb;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        zzc = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public zzdc(Writer writer) {
        boolean z2 = false;
        zzp(6);
        this.zzk = zzcj.LEGACY_STRICT;
        Objects.requireNonNull(writer, "out == null");
        this.zzd = writer;
        zzbz zzbzVar = zzbz.zza;
        Objects.requireNonNull(zzbzVar);
        this.zzg = zzbzVar;
        this.zzi = StringUtils.COMMA;
        if (zzbzVar.zzc()) {
            this.zzh = ": ";
            if (zzbzVar.zzb().isEmpty()) {
                this.zzi = ", ";
            }
        } else {
            this.zzh = StringUtils.PROCESS_POSTFIX_DELIMITER;
        }
        if (zzbzVar.zzb().isEmpty() && zzbzVar.zza().isEmpty()) {
            z2 = true;
        }
        this.zzj = z2;
    }

    private final int zzk() {
        int i3 = this.zzf;
        if (i3 != 0) {
            return this.zze[i3 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private final zzdc zzl(int i3, int i4, char c3) throws IOException {
        int iZzk = zzk();
        if (iZzk != i4 && iZzk != i3) {
            throw new IllegalStateException("Nesting problem.");
        }
        String str = this.zzl;
        if (str != null) {
            throw new IllegalStateException("Dangling name: ".concat(str));
        }
        this.zzf--;
        if (iZzk == i4) {
            zzo();
        }
        this.zzd.write(c3);
        return this;
    }

    private final zzdc zzm(int i3, char c3) throws IOException {
        zzn();
        zzp(i3);
        this.zzd.write(c3);
        return this;
    }

    private final void zzn() throws IOException {
        int iZzk = zzk();
        if (iZzk == 1) {
            zzq(2);
            zzo();
            return;
        }
        if (iZzk == 2) {
            this.zzd.append((CharSequence) this.zzi);
            zzo();
        } else {
            if (iZzk == 4) {
                this.zzd.append((CharSequence) this.zzh);
                zzq(5);
                return;
            }
            if (iZzk != 6) {
                if (iZzk != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.zzk != zzcj.LENIENT) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            zzq(7);
        }
    }

    private final void zzo() throws IOException {
        if (this.zzj) {
            return;
        }
        this.zzd.write(this.zzg.zzb());
        int i3 = this.zzf;
        for (int i4 = 1; i4 < i3; i4++) {
            this.zzd.write(this.zzg.zza());
        }
    }

    private final void zzp(int i3) {
        int i4 = this.zzf;
        int[] iArr = this.zze;
        if (i4 == iArr.length) {
            this.zze = Arrays.copyOf(iArr, i4 + i4);
        }
        int[] iArr2 = this.zze;
        int i5 = this.zzf;
        this.zzf = i5 + 1;
        iArr2[i5] = i3;
    }

    private final void zzq(int i3) {
        this.zze[this.zzf - 1] = i3;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    private final void zzr(String str) throws IOException {
        String str2;
        Writer writer = this.zzd;
        String[] strArr = zzb;
        writer.write(34);
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = i3 + 1;
            char cCharAt = str.charAt(i3);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i4 < i3) {
                        this.zzd.write(str, i4, i3 - i4);
                    }
                    this.zzd.write(str2);
                    i4 = i5;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i4 < i3) {
                    this.zzd.write(str, i4, i3 - i4);
                }
                this.zzd.write(str2);
                i4 = i5;
            }
            i3 = i5;
        }
        if (i4 < length) {
            this.zzd.write(str, i4, length - i4);
        }
        this.zzd.write(34);
    }

    private final void zzs() throws IOException {
        if (this.zzl != null) {
            int iZzk = zzk();
            if (iZzk == 5) {
                this.zzd.write(this.zzi);
            } else if (iZzk != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            zzo();
            zzq(4);
            zzr(this.zzl);
            this.zzl = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zzd.close();
        int i3 = this.zzf;
        if (i3 > 1 || (i3 == 1 && this.zze[0] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.zzf = 0;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.zzf == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.zzd.flush();
    }

    public final zzdc zza() throws IOException {
        zzs();
        zzm(1, '[');
        return this;
    }

    public final zzdc zzb() throws IOException {
        zzs();
        zzm(3, '{');
        return this;
    }

    public final zzdc zzc() throws IOException {
        zzl(1, 2, ']');
        return this;
    }

    public final zzdc zzd() throws IOException {
        zzl(3, 5, '}');
        return this;
    }

    public final zzdc zze(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.zzl != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int iZzk = zzk();
        if (iZzk != 3 && iZzk != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.zzl = str;
        return this;
    }

    public final zzdc zzf() throws IOException {
        if (this.zzl != null) {
            zzs();
        }
        zzn();
        this.zzd.write("null");
        return this;
    }

    public final zzdc zzg(Number number) throws IOException {
        if (number == null) {
            zzf();
            return this;
        }
        zzs();
        String string = number.toString();
        Class<?> cls = number.getClass();
        if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                if (this.zzk != zzcj.LENIENT) {
                    throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
                }
            } else if (cls != Float.class && cls != Double.class && !zza.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + String.valueOf(cls) + " is not a valid JSON number: " + string);
            }
        }
        zzn();
        this.zzd.append((CharSequence) string);
        return this;
    }

    public final zzdc zzh(String str) throws IOException {
        if (str == null) {
            zzf();
            return this;
        }
        zzs();
        zzn();
        zzr(str);
        return this;
    }

    public final zzdc zzi(boolean z2) throws IOException {
        zzs();
        zzn();
        this.zzd.write(true != z2 ? "false" : C13781a.f101796g);
        return this;
    }

    public final void zzj(zzcj zzcjVar) {
        Objects.requireNonNull(zzcjVar);
        this.zzk = zzcjVar;
    }
}
