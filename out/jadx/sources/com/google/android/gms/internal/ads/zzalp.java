package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
final class zzalp {
    private static final Pattern zza = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern zzb = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final zzed zzc = new zzed();
    private final StringBuilder zzd = new StringBuilder();

    @Nullable
    static String zza(zzed zzedVar, StringBuilder sb) {
        zzc(zzedVar);
        if (zzedVar.zzb() == 0) {
            return null;
        }
        String strZzd = zzd(zzedVar, sb);
        if (!"".equals(strZzd)) {
            return strZzd;
        }
        char cZzm = (char) zzedVar.zzm();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cZzm);
        return sb2.toString();
    }

    static void zzc(zzed zzedVar) {
        while (true) {
            for (boolean z2 = true; zzedVar.zzb() > 0 && z2; z2 = false) {
                char c3 = (char) zzedVar.zzN()[zzedVar.zzd()];
                if (c3 == '\t' || c3 == '\n' || c3 == '\f' || c3 == '\r' || c3 == ' ') {
                    zzedVar.zzM(1);
                } else {
                    int iZzd = zzedVar.zzd();
                    int iZze = zzedVar.zze();
                    byte[] bArrZzN = zzedVar.zzN();
                    if (iZzd + 2 <= iZze) {
                        int i3 = iZzd + 1;
                        if (bArrZzN[iZzd] == 47) {
                            int i4 = iZzd + 2;
                            if (bArrZzN[i3] == 42) {
                                while (true) {
                                    int i5 = i4 + 1;
                                    if (i5 >= iZze) {
                                        break;
                                    }
                                    if (((char) bArrZzN[i4]) == '*' && ((char) bArrZzN[i5]) == '/') {
                                        iZze = i4 + 2;
                                        i4 = iZze;
                                    } else {
                                        i4 = i5;
                                    }
                                }
                                zzedVar.zzM(iZze - zzedVar.zzd());
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return;
        }
    }

    private static String zzd(zzed zzedVar, StringBuilder sb) {
        char c3;
        sb.setLength(0);
        int iZzd = zzedVar.zzd();
        int iZze = zzedVar.zze();
        loop0: while (true) {
            boolean z2 = false;
            while (true) {
                if (iZzd < iZze && !z2) {
                    c3 = (char) zzedVar.zzN()[iZzd];
                    if ((c3 >= 'A' && c3 <= 'Z') || ((c3 >= 'a' && c3 <= 'z') || ((c3 >= '0' && c3 <= '9') || c3 == '#' || c3 == '-' || c3 == '.' || c3 == '_'))) {
                        break;
                    }
                    z2 = true;
                } else {
                    break loop0;
                }
            }
            sb.append(c3);
            iZzd++;
        }
        zzedVar.zzM(iZzd - zzedVar.zzd());
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:102:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:105:0x0205  */
    /* JADX WARN: Code duplicated, block: B:106:0x020a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0212  */
    /* JADX WARN: Code duplicated, block: B:112:0x0222  */
    /* JADX WARN: Code duplicated, block: B:115:0x022a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0232  */
    /* JADX WARN: Code duplicated, block: B:119:0x023a  */
    /* JADX WARN: Code duplicated, block: B:120:0x023f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0247  */
    /* JADX WARN: Code duplicated, block: B:123:0x024c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0254  */
    /* JADX WARN: Code duplicated, block: B:127:0x025c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0261  */
    /* JADX WARN: Code duplicated, block: B:130:0x0269  */
    /* JADX WARN: Code duplicated, block: B:132:0x0271  */
    /* JADX WARN: Code duplicated, block: B:133:0x0276  */
    /* JADX WARN: Code duplicated, block: B:135:0x027e  */
    /* JADX WARN: Code duplicated, block: B:137:0x028e  */
    /* JADX WARN: Code duplicated, block: B:138:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:140:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:142:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:148:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:150:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:151:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:153:0x02de  */
    /* JADX WARN: Code duplicated, block: B:154:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:156:0x02e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x02e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:174:0x02ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0307 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0307 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0307 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0307 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0307 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0045  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01de  */
    /* JADX WARN: Code duplicated, block: B:98:0x01e7  */
    /* JADX WARN: Instruction removed from duplicated block: B:137:0x028e, please report this as an issue */
    public final List zzb(zzed zzedVar) {
        String strTrim;
        String string;
        Matcher matcher;
        String strGroup;
        int iHashCode;
        byte b3;
        boolean z2;
        int i3 = -1;
        int i4 = 0;
        this.zzd.setLength(0);
        int iZzd = zzedVar.zzd();
        while (!TextUtils.isEmpty(zzedVar.zzz(StandardCharsets.UTF_8))) {
        }
        this.zzc.zzJ(zzedVar.zzN(), zzedVar.zzd());
        this.zzc.zzL(iZzd);
        ArrayList arrayList = new ArrayList();
        while (true) {
            zzed zzedVar2 = this.zzc;
            StringBuilder sb = this.zzd;
            zzc(zzedVar2);
            if (zzedVar2.zzb() >= 5 && "::cue".equals(zzedVar2.zzB(5, StandardCharsets.UTF_8))) {
                int iZzd2 = zzedVar2.zzd();
                String strZza = zza(zzedVar2, sb);
                if (strZza == null) {
                    strTrim = null;
                } else if ("{".equals(strZza)) {
                    zzedVar2.zzL(iZzd2);
                    strTrim = "";
                } else {
                    if ("(".equals(strZza)) {
                        int iZzd3 = zzedVar2.zzd();
                        int iZze = zzedVar2.zze();
                        boolean z3 = false;
                        while (iZzd3 < iZze && !z3) {
                            int i5 = iZzd3 + 1;
                            z3 = ((char) zzedVar2.zzN()[iZzd3]) == ')';
                            iZzd3 = i5;
                        }
                        strTrim = zzedVar2.zzB((iZzd3 + i3) - zzedVar2.zzd(), StandardCharsets.UTF_8).trim();
                    } else {
                        strTrim = null;
                    }
                    if (!")".equals(zza(zzedVar2, sb))) {
                        strTrim = null;
                    }
                }
            } else {
                strTrim = null;
            }
            if (strTrim == null || !"{".equals(zza(this.zzc, this.zzd))) {
                break;
            }
            zzalq zzalqVar = new zzalq();
            if (!"".equals(strTrim)) {
                int iIndexOf = strTrim.indexOf(91);
                if (iIndexOf != i3) {
                    Matcher matcher2 = zza.matcher(strTrim.substring(iIndexOf));
                    if (matcher2.matches()) {
                        String strGroup2 = matcher2.group(1);
                        strGroup2.getClass();
                        zzalqVar.zzv(strGroup2);
                    }
                    strTrim = strTrim.substring(i4, iIndexOf);
                }
                int i6 = zzen.zza;
                String[] strArrSplit = strTrim.split("\\.", i3);
                String str = strArrSplit[i4];
                int iIndexOf2 = str.indexOf(35);
                if (iIndexOf2 != i3) {
                    zzalqVar.zzu(str.substring(i4, iIndexOf2));
                    zzalqVar.zzt(str.substring(iIndexOf2 + 1));
                } else {
                    zzalqVar.zzu(str);
                }
                int length = strArrSplit.length;
                if (length > 1) {
                    zzalqVar.zzs((String[]) Arrays.copyOfRange(strArrSplit, 1, length));
                }
            }
            boolean z4 = false;
            String strZza2 = null;
            while (!z4) {
                zzed zzedVar3 = this.zzc;
                StringBuilder sb2 = this.zzd;
                int iZzd4 = zzedVar3.zzd();
                strZza2 = zza(zzedVar3, sb2);
                z4 = strZza2 == null || "}".equals(strZza2);
                if (!z4) {
                    this.zzc.zzL(iZzd4);
                    zzed zzedVar4 = this.zzc;
                    StringBuilder sb3 = this.zzd;
                    zzc(zzedVar4);
                    String strZzd = zzd(zzedVar4, sb3);
                    if (!"".equals(strZzd) && StringUtils.PROCESS_POSTFIX_DELIMITER.equals(zza(zzedVar4, sb3))) {
                        zzc(zzedVar4);
                        StringBuilder sb4 = new StringBuilder();
                        boolean z5 = false;
                        while (true) {
                            if (z5) {
                                string = sb4.toString();
                                break;
                            }
                            int iZzd5 = zzedVar4.zzd();
                            String strZza3 = zza(zzedVar4, sb3);
                            if (strZza3 == null) {
                                string = null;
                                break;
                            }
                            if ("}".equals(strZza3) || Word.TAGS_SPLITTER.equals(strZza3)) {
                                zzedVar4.zzL(iZzd5);
                                z5 = true;
                            } else {
                                sb4.append(strZza3);
                            }
                        }
                        if (string != null && !"".equals(string)) {
                            int iZzd6 = zzedVar4.zzd();
                            String strZza4 = zza(zzedVar4, sb3);
                            if (Word.TAGS_SPLITTER.equals(strZza4)) {
                                if ("color".equals(strZzd)) {
                                    zzalqVar.zzk(zzde.zza(string));
                                } else if ("background-color".equals(strZzd)) {
                                    zzalqVar.zzh(zzde.zza(string));
                                } else if ("ruby-position".equals(strZzd)) {
                                    if ("over".equals(string)) {
                                        zzalqVar.zzp(1);
                                    } else if ("under".equals(string)) {
                                        zzalqVar.zzp(2);
                                    }
                                } else if ("text-combine-upright".equals(strZzd)) {
                                    if ("all".equals(string)) {
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                    }
                                    zzalqVar.zzj(z2);
                                } else if ("text-decoration".equals(strZzd)) {
                                    if (TtmlNode.UNDERLINE.equals(string)) {
                                        zzalqVar.zzq(true);
                                    }
                                } else if ("font-family".equals(strZzd)) {
                                    zzalqVar.zzl(string);
                                } else if ("font-weight".equals(strZzd)) {
                                    if (TtmlNode.BOLD.equals(string)) {
                                        zzalqVar.zzi(true);
                                    }
                                } else if ("font-style".equals(strZzd)) {
                                    if (TtmlNode.ITALIC.equals(string)) {
                                        zzalqVar.zzo(true);
                                    }
                                } else if ("font-size".equals(strZzd)) {
                                    matcher = zzb.matcher(zzfwa.zza(string));
                                    if (matcher.matches()) {
                                        strGroup = matcher.group(2);
                                        strGroup.getClass();
                                        iHashCode = strGroup.hashCode();
                                        if (iHashCode != 37) {
                                            if (iHashCode != 3240) {
                                                if (iHashCode != 3592) {
                                                    b3 = -1;
                                                } else {
                                                    b3 = 0;
                                                }
                                            } else if (strGroup.equals("em")) {
                                                b3 = 1;
                                            } else {
                                                b3 = -1;
                                            }
                                        } else if (strGroup.equals("%")) {
                                            b3 = 2;
                                        } else {
                                            b3 = -1;
                                        }
                                        if (b3 != 0) {
                                            zzalqVar.zzn(1);
                                        } else if (b3 != 1) {
                                            zzalqVar.zzn(2);
                                        } else {
                                            if (b3 == 2) {
                                                throw new IllegalStateException();
                                            }
                                            zzalqVar.zzn(3);
                                        }
                                        String strGroup3 = matcher.group(1);
                                        strGroup3.getClass();
                                        zzalqVar.zzm(Float.parseFloat(strGroup3));
                                    } else {
                                        zzdt.zzf("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                    }
                                } else {
                                    continue;
                                }
                            } else if ("}".equals(strZza4)) {
                                zzedVar4.zzL(iZzd6);
                                if ("color".equals(strZzd)) {
                                    zzalqVar.zzk(zzde.zza(string));
                                } else if ("background-color".equals(strZzd)) {
                                    zzalqVar.zzh(zzde.zza(string));
                                } else if ("ruby-position".equals(strZzd)) {
                                    if ("over".equals(string)) {
                                        zzalqVar.zzp(1);
                                    } else if ("under".equals(string)) {
                                        zzalqVar.zzp(2);
                                    }
                                } else if ("text-combine-upright".equals(strZzd)) {
                                    if ("all".equals(string) || string.startsWith("digits")) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    zzalqVar.zzj(z2);
                                } else if ("text-decoration".equals(strZzd)) {
                                    if (TtmlNode.UNDERLINE.equals(string)) {
                                        zzalqVar.zzq(true);
                                    }
                                } else if ("font-family".equals(strZzd)) {
                                    zzalqVar.zzl(string);
                                } else if ("font-weight".equals(strZzd)) {
                                    if (TtmlNode.BOLD.equals(string)) {
                                        zzalqVar.zzi(true);
                                    }
                                } else if ("font-style".equals(strZzd)) {
                                    if (TtmlNode.ITALIC.equals(string)) {
                                        zzalqVar.zzo(true);
                                    }
                                } else if ("font-size".equals(strZzd)) {
                                    matcher = zzb.matcher(zzfwa.zza(string));
                                    if (matcher.matches()) {
                                        zzdt.zzf("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                    } else {
                                        strGroup = matcher.group(2);
                                        strGroup.getClass();
                                        iHashCode = strGroup.hashCode();
                                        if (iHashCode != 37) {
                                            if (iHashCode != 3240) {
                                                if (iHashCode != 3592 && strGroup.equals("px")) {
                                                    b3 = 0;
                                                } else {
                                                    b3 = -1;
                                                }
                                            } else if (strGroup.equals("em")) {
                                                b3 = 1;
                                            } else {
                                                b3 = -1;
                                            }
                                        } else if (strGroup.equals("%")) {
                                            b3 = 2;
                                        } else {
                                            b3 = -1;
                                        }
                                        if (b3 != 0) {
                                            zzalqVar.zzn(1);
                                        } else if (b3 != 1) {
                                            zzalqVar.zzn(2);
                                        } else {
                                            if (b3 == 2) {
                                                throw new IllegalStateException();
                                            }
                                            zzalqVar.zzn(3);
                                        }
                                        String strGroup4 = matcher.group(1);
                                        strGroup4.getClass();
                                        zzalqVar.zzm(Float.parseFloat(strGroup4));
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
            }
            if ("}".equals(strZza2)) {
                arrayList.add(zzalqVar);
            }
            i3 = -1;
            i4 = 0;
        }
        return arrayList;
    }
}
