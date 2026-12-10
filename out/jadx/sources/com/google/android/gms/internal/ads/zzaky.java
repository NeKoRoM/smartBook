package com.google.android.gms.internal.ads;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaky implements zzaki {
    private static final Pattern zza = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    private final boolean zzb;

    @Nullable
    private final zzakx zzc;
    private final zzed zzd;
    private Map zze;
    private float zzf;
    private float zzg;

    public zzaky() {
        this(null);
    }

    public zzaky(@Nullable List list) {
        this.zzf = -3.4028235E38f;
        this.zzg = -3.4028235E38f;
        this.zzd = new zzed();
        if (list == null || list.isEmpty()) {
            this.zzb = false;
            this.zzc = null;
            return;
        }
        this.zzb = true;
        String strZzB = zzen.zzB((byte[]) list.get(0));
        zzdb.zzd(strZzB.startsWith("Format:"));
        zzakx zzakxVarZza = zzakx.zza(strZzB);
        zzakxVarZza.getClass();
        this.zzc = zzakxVarZza;
        zze(new zzed((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    private static float zzb(int i3) {
        if (i3 == 0) {
            return 0.05f;
        }
        if (i3 != 1) {
            return i3 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static int zzc(long j3, List list, List list2) {
        int i3;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                i3 = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j3) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j3) {
                i3 = size + 1;
                break;
            }
        }
        list.add(i3, Long.valueOf(j3));
        list2.add(i3, i3 == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i3 - 1)));
        return i3;
    }

    private static long zzd(String str) {
        Matcher matcher = zza.matcher(str.trim());
        if (!matcher.matches()) {
            return C16907C.TIME_UNSET;
        }
        String strGroup = matcher.group(1);
        int i3 = zzen.zza;
        long j3 = Long.parseLong(strGroup) * 3600000000L;
        long j4 = Long.parseLong(matcher.group(2)) * 60000000;
        return j3 + j4 + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void zze(zzed zzedVar, Charset charset) {
        while (true) {
            String strZzz = zzedVar.zzz(charset);
            if (strZzz == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strZzz)) {
                while (true) {
                    String strZzz2 = zzedVar.zzz(charset);
                    if (strZzz2 == null || (zzedVar.zzb() != 0 && zzedVar.zza(charset) == '[')) {
                        break;
                    }
                    String[] strArrSplit = strZzz2.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
                    if (strArrSplit.length == 2) {
                        byte b3 = 0;
                        String strZza = zzfwa.zza(strArrSplit[0].trim());
                        switch (strZza.hashCode()) {
                            case 1879649548:
                                if (!strZza.equals("playresx")) {
                                    b3 = -1;
                                }
                                break;
                            case 1879649549:
                                if (!strZza.equals("playresy")) {
                                    b3 = -1;
                                } else {
                                    b3 = 1;
                                }
                                break;
                            default:
                                b3 = -1;
                                break;
                        }
                        if (b3 == 0) {
                            this.zzf = Float.parseFloat(strArrSplit[1].trim());
                        } else if (b3 == 1) {
                            try {
                                this.zzg = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strZzz)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                zzakz zzakzVarZza = null;
                while (true) {
                    String strZzz3 = zzedVar.zzz(charset);
                    if (strZzz3 != null && (zzedVar.zzb() == 0 || zzedVar.zza(charset) != '[')) {
                        if (strZzz3.startsWith("Format:")) {
                            zzakzVarZza = zzakz.zza(strZzz3);
                        } else if (strZzz3.startsWith("Style:")) {
                            if (zzakzVarZza == null) {
                                zzdt.zzf("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strZzz3));
                            } else {
                                zzalb zzalbVarZzb = zzalb.zzb(strZzz3, zzakzVarZza);
                                if (zzalbVarZzb != null) {
                                    linkedHashMap.put(zzalbVarZzb.zza, zzalbVarZzb);
                                }
                            }
                        }
                    }
                }
                this.zze = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strZzz)) {
                zzdt.zze("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strZzz)) {
                return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:134:0x02df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x019c  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ac  */
    @Override // com.google.android.gms.internal.ads.zzaki
    public final void zza(byte[] bArr, int i3, int i4, zzakh zzakhVar, zzdg zzdgVar) {
        int i5;
        zzed zzedVar;
        Layout.Alignment alignment;
        int i6;
        int i7;
        int i8;
        int i9;
        Integer num;
        int i10;
        zzaky zzakyVar = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        zzakyVar.zzd.zzJ(bArr, i3 + i4);
        zzakyVar.zzd.zzL(i3);
        Charset charsetZzC = zzakyVar.zzd.zzC();
        if (charsetZzC == null) {
            charsetZzC = StandardCharsets.UTF_8;
        }
        if (!zzakyVar.zzb) {
            zzakyVar.zze(zzakyVar.zzd, charsetZzC);
        }
        zzed zzedVar2 = zzakyVar.zzd;
        zzakx zzakxVarZza = zzakyVar.zzb ? zzakyVar.zzc : null;
        while (true) {
            String strZzz = zzedVar2.zzz(charsetZzC);
            if (strZzz == null) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    List list = (List) arrayList.get(i11);
                    if (!list.isEmpty()) {
                        if (i11 != arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        zzdgVar.zza(new zzaka(list, ((Long) arrayList2.get(i11)).longValue(), ((Long) arrayList2.get(i11 + 1)).longValue() - ((Long) arrayList2.get(i11)).longValue()));
                        i5 = 1;
                    } else if (i11 != 0) {
                        i5 = 1;
                    } else {
                        i11 = 0;
                        if (i11 != arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        zzdgVar.zza(new zzaka(list, ((Long) arrayList2.get(i11)).longValue(), ((Long) arrayList2.get(i11 + 1)).longValue() - ((Long) arrayList2.get(i11)).longValue()));
                        i5 = 1;
                    }
                    i11 += i5;
                }
                return;
            }
            if (strZzz.startsWith("Format:")) {
                zzakxVarZza = zzakx.zza(strZzz);
            } else {
                if (strZzz.startsWith("Dialogue:")) {
                    if (zzakxVarZza == null) {
                        zzdt.zzf("SsaParser", "Skipping dialogue line before complete format: ".concat(strZzz));
                    } else {
                        zzdb.zzd(strZzz.startsWith("Dialogue:"));
                        String[] strArrSplit = strZzz.substring(9).split(StringUtils.COMMA, zzakxVarZza.zze);
                        if (strArrSplit.length != zzakxVarZza.zze) {
                            zzdt.zzf("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strZzz));
                        } else {
                            long jZzd = zzd(strArrSplit[zzakxVarZza.zza]);
                            if (jZzd == C16907C.TIME_UNSET) {
                                zzdt.zzf("SsaParser", "Skipping invalid timing: ".concat(strZzz));
                            } else {
                                long jZzd2 = zzd(strArrSplit[zzakxVarZza.zzb]);
                                if (jZzd2 == C16907C.TIME_UNSET) {
                                    zzdt.zzf("SsaParser", "Skipping invalid timing: ".concat(strZzz));
                                } else {
                                    Map map = zzakyVar.zze;
                                    zzalb zzalbVar = (map == null || (i10 = zzakxVarZza.zzc) == -1) ? null : (zzalb) map.get(strArrSplit[i10].trim());
                                    String str = strArrSplit[zzakxVarZza.zzd];
                                    zzala zzalaVarZza = zzala.zza(str);
                                    String strReplace = zzala.zzb(str).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f3 = zzakyVar.zzf;
                                    float f4 = zzakyVar.zzg;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    zzcr zzcrVar = new zzcr();
                                    zzcrVar.zzl(spannableString);
                                    if (zzalbVar != null) {
                                        Integer num2 = zzalbVar.zzc;
                                        zzedVar = zzedVar2;
                                        if (num2 != null) {
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        }
                                        if (zzalbVar.zzj == 3 && (num = zzalbVar.zzd) != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f5 = zzalbVar.zze;
                                        if (f5 != -3.4028235E38f && f4 != -3.4028235E38f) {
                                            zzcrVar.zzn(f5 / f4, 1);
                                        }
                                        if (!zzalbVar.zzf) {
                                            i8 = 0;
                                            i9 = 33;
                                            if (zzalbVar.zzg) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                            if (zzalbVar.zzh) {
                                                spannableString.setSpan(new UnderlineSpan(), i8, spannableString.length(), i9);
                                            }
                                            if (zzalbVar.zzi) {
                                                spannableString.setSpan(new StrikethroughSpan(), i8, spannableString.length(), i9);
                                            }
                                        } else if (zzalbVar.zzg) {
                                            i8 = 0;
                                            i9 = 33;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            i8 = 0;
                                            i9 = 33;
                                            spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                        }
                                        if (zzalbVar.zzh) {
                                            spannableString.setSpan(new UnderlineSpan(), i8, spannableString.length(), i9);
                                        }
                                        if (zzalbVar.zzi) {
                                            spannableString.setSpan(new StrikethroughSpan(), i8, spannableString.length(), i9);
                                        }
                                    } else {
                                        zzedVar = zzedVar2;
                                        zzakxVarZza = zzakxVarZza;
                                        jZzd2 = jZzd2;
                                    }
                                    int i12 = zzalaVarZza.zza;
                                    if (i12 == -1) {
                                        i12 = zzalbVar != null ? zzalbVar.zzb : -1;
                                    }
                                    switch (i12) {
                                        case 0:
                                        default:
                                            zzdt.zzf("SsaParser", "Unknown alignment: " + i12);
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    zzcrVar.zzm(alignment);
                                    switch (i12) {
                                        case 0:
                                        default:
                                            zzdt.zzf("SsaParser", "Unknown alignment: " + i12);
                                        case -1:
                                            i6 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i6 = 0;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i6 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i6 = 2;
                                            break;
                                    }
                                    zzcrVar.zzi(i6);
                                    switch (i12) {
                                        case 0:
                                        default:
                                            zzdt.zzf("SsaParser", "Unknown alignment: " + i12);
                                        case -1:
                                            i7 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i7 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i7 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i7 = 0;
                                            break;
                                    }
                                    zzcrVar.zzf(i7);
                                    PointF pointF = zzalaVarZza.zzb;
                                    if (pointF == null || f4 == -3.4028235E38f || f3 == -3.4028235E38f) {
                                        zzcrVar.zzh(zzb(zzcrVar.zzb()));
                                        zzcrVar.zze(zzb(zzcrVar.zza()), 0);
                                    } else {
                                        zzcrVar.zzh(pointF.x / f3);
                                        zzcrVar.zze(zzalaVarZza.zzb.y / f4, 0);
                                    }
                                    zzct zzctVarZzp = zzcrVar.zzp();
                                    int iZzc = zzc(jZzd2, arrayList2, arrayList);
                                    for (int iZzc2 = zzc(jZzd, arrayList2, arrayList); iZzc2 < iZzc; iZzc2++) {
                                        ((List) arrayList.get(iZzc2)).add(zzctVarZzp);
                                    }
                                }
                            }
                        }
                    }
                    zzedVar = zzedVar2;
                    zzakxVarZza = zzakxVarZza;
                } else {
                    zzedVar = zzedVar2;
                    zzakxVarZza = zzakxVarZza;
                }
                zzakyVar = this;
                charsetZzC = charsetZzC;
                zzedVar2 = zzedVar;
                zzakxVarZza = zzakxVarZza;
            }
        }
    }
}
