package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.json.C12918ad;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
public final class zzaly {
    public static final Pattern zza = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
    private static final Pattern zzb = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map zzc;
    private static final Map zzd;

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        zzc = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        zzd = Collections.unmodifiableMap(map2);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x0125  */
    static SpannedString zza(@Nullable String str, String str2, List list) {
        byte b3;
        int i3 = -1;
        int i4 = 1;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        char c3 = 0;
        int i5 = 0;
        while (i5 < str2.length()) {
            int i6 = i5 + 1;
            char cCharAt = str2.charAt(i5);
            if (cCharAt == '&') {
                int iIndexOf = str2.indexOf(59, i6);
                int iIndexOf2 = str2.indexOf(32, i6);
                if (iIndexOf == i3) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != i3) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != i3) {
                    String strSubstring = str2.substring(i6, iIndexOf);
                    int iHashCode = strSubstring.hashCode();
                    if (iHashCode != 3309) {
                        if (iHashCode != 3464) {
                            if (iHashCode != 96708) {
                                if (iHashCode == 3374865 && strSubstring.equals("nbsp")) {
                                    b3 = 2;
                                } else {
                                    b3 = -1;
                                }
                            } else if (strSubstring.equals("amp")) {
                                b3 = 3;
                            } else {
                                b3 = -1;
                            }
                        } else if (strSubstring.equals("lt")) {
                            b3 = 0;
                        } else {
                            b3 = -1;
                        }
                    } else if (strSubstring.equals("gt")) {
                        b3 = 1;
                    } else {
                        b3 = -1;
                    }
                    if (b3 == 0) {
                        spannableStringBuilder.append('<');
                    } else if (b3 == 1) {
                        spannableStringBuilder.append('>');
                    } else if (b3 == 2) {
                        spannableStringBuilder.append(' ');
                    } else if (b3 != 3) {
                        zzdt.zzf("WebvttCueParser", "ignoring unsupported entity: '&" + strSubstring + ";'");
                    } else {
                        spannableStringBuilder.append('&');
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i5 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
                i3 = -1;
                i4 = 1;
                c3 = 0;
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
            } else {
                if (i6 < str2.length()) {
                    char cCharAt2 = str2.charAt(i6);
                    int iIndexOf3 = str2.indexOf(62, i6);
                    int length = iIndexOf3 == i3 ? str2.length() : iIndexOf3 + i4;
                    int i7 = length - 2;
                    boolean z2 = str2.charAt(i7) == '/';
                    int i8 = i5 + (cCharAt2 == '/' ? 2 : 1);
                    if (!z2) {
                        i7 = length - 1;
                    }
                    String strSubstring2 = str2.substring(i8, i7);
                    if (!strSubstring2.trim().isEmpty()) {
                        String strTrim = strSubstring2.trim();
                        zzdb.zzd(!strTrim.isEmpty());
                        int i9 = zzen.zza;
                        String str3 = strTrim.split("[ \\.]", 2)[c3];
                        switch (str3) {
                            case "b":
                            case "c":
                            case "i":
                            case "lang":
                            case "ruby":
                            case "rt":
                            case "u":
                            case "v":
                                if (cCharAt2 == '/') {
                                    while (!arrayDeque.isEmpty()) {
                                        zzalu zzaluVar = (zzalu) arrayDeque.pop();
                                        zzg(str, zzaluVar, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new zzalt(zzaluVar, spannableStringBuilder.length(), null));
                                        }
                                        if (zzaluVar.zza.equals(str3)) {
                                            break;
                                        }
                                    }
                                    break;
                                } else {
                                    if (!z2) {
                                        arrayDeque.push(zzalu.zza(strSubstring2, spannableStringBuilder.length()));
                                    }
                                    break;
                                }
                                break;
                        }
                    }
                    i5 = length;
                }
                i4 = 1;
                c3 = 0;
            }
            i5 = i6;
            i3 = -1;
            i4 = 1;
            c3 = 0;
        }
        while (!arrayDeque.isEmpty()) {
            zzg(str, (zzalu) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        zzg(str, zzalu.zzb(), Collections.emptyList(), spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    static zzcr zzb(String str) {
        zzalw zzalwVar = new zzalw();
        zzh(str, zzalwVar);
        return zzalwVar.zza();
    }

    @Nullable
    public static zzalr zzc(zzed zzedVar, List list) {
        Charset charset = StandardCharsets.UTF_8;
        String strZzz = zzedVar.zzz(charset);
        if (strZzz != null) {
            Pattern pattern = zza;
            Matcher matcher = pattern.matcher(strZzz);
            if (matcher.matches()) {
                return zze(null, matcher, zzedVar, list);
            }
            String strZzz2 = zzedVar.zzz(charset);
            if (strZzz2 != null) {
                Matcher matcher2 = pattern.matcher(strZzz2);
                if (matcher2.matches()) {
                    return zze(strZzz.trim(), matcher2, zzedVar, list);
                }
            }
        }
        return null;
    }

    private static int zzd(List list, @Nullable String str, zzalu zzaluVar) {
        List listZzf = zzf(list, str, zzaluVar);
        for (int i3 = 0; i3 < listZzf.size(); i3++) {
            zzalq zzalqVar = ((zzalv) listZzf.get(i3)).zzb;
            if (zzalqVar.zze() != -1) {
                return zzalqVar.zze();
            }
        }
        return -1;
    }

    @Nullable
    private static zzalr zze(@Nullable String str, Matcher matcher, zzed zzedVar, List list) {
        zzalw zzalwVar = new zzalw();
        try {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                throw null;
            }
            zzalwVar.zza = zzama.zzb(strGroup);
            String strGroup2 = matcher.group(2);
            if (strGroup2 == null) {
                throw null;
            }
            zzalwVar.zzb = zzama.zzb(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            zzh(strGroup3, zzalwVar);
            StringBuilder sb = new StringBuilder();
            String strZzz = zzedVar.zzz(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strZzz)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strZzz.trim());
                strZzz = zzedVar.zzz(StandardCharsets.UTF_8);
            }
            zzalwVar.zzc = zza(str, sb.toString(), list);
            return new zzalr(zzalwVar.zza().zzp(), zzalwVar.zza, zzalwVar.zzb);
        } catch (NumberFormatException unused) {
            zzdt.zzf("WebvttCueParser", "Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }

    private static List zzf(List list, @Nullable String str, zzalu zzaluVar) {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzalq zzalqVar = (zzalq) list.get(i3);
            int iZzf = zzalqVar.zzf(str, zzaluVar.zza, zzaluVar.zzd, zzaluVar.zzc);
            if (iZzf > 0) {
                arrayList.add(new zzalv(iZzf, zzalqVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    private static void zzg(@Nullable String str, zzalu zzaluVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        byte b3;
        int i3 = zzaluVar.zzb;
        int length = spannableStringBuilder.length();
        String str2 = zzaluVar.zza;
        int iHashCode = str2.hashCode();
        int i4 = -1;
        if (iHashCode != 0) {
            if (iHashCode != 105) {
                if (iHashCode != 3314158) {
                    if (iHashCode != 3511770) {
                        if (iHashCode != 98) {
                            if (iHashCode != 99) {
                                if (iHashCode != 117) {
                                    if (iHashCode == 118 && str2.equals("v")) {
                                        b3 = 5;
                                    } else {
                                        b3 = -1;
                                    }
                                } else if (str2.equals("u")) {
                                    b3 = 3;
                                } else {
                                    b3 = -1;
                                }
                            } else if (str2.equals("c")) {
                                b3 = 4;
                            } else {
                                b3 = -1;
                            }
                        } else if (str2.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)) {
                            b3 = 0;
                        } else {
                            b3 = -1;
                        }
                    } else if (str2.equals("ruby")) {
                        b3 = 2;
                    } else {
                        b3 = -1;
                    }
                } else if (str2.equals(C12918ad.f95477p)) {
                    b3 = 6;
                } else {
                    b3 = -1;
                }
            } else if (str2.equals("i")) {
                b3 = 1;
            } else {
                b3 = -1;
            }
        } else if (str2.equals("")) {
            b3 = 7;
        } else {
            b3 = -1;
        }
        switch (b3) {
            case 0:
                spannableStringBuilder.setSpan(new StyleSpan(1), i3, length, 33);
                break;
            case 1:
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, length, 33);
                break;
            case 2:
                int iZzd = zzd(list2, str, zzaluVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, zzalt.zza);
                int i5 = zzaluVar.zzb;
                int i6 = 0;
                int length2 = 0;
                while (i6 < arrayList.size()) {
                    if ("rt".equals(((zzalt) arrayList.get(i6)).zzb.zza)) {
                        zzalt zzaltVar = (zzalt) arrayList.get(i6);
                        int iZzd2 = zzd(list2, str, zzaltVar.zzb);
                        if (iZzd2 == i4) {
                            iZzd2 = iZzd != i4 ? iZzd : 1;
                        }
                        int i7 = zzaltVar.zzb.zzb - length2;
                        int i8 = zzaltVar.zzc - length2;
                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i7, i8);
                        spannableStringBuilder.delete(i7, i8);
                        spannableStringBuilder.setSpan(new zzcx(charSequenceSubSequence.toString(), iZzd2), i5, i7, 33);
                        length2 += charSequenceSubSequence.length();
                        i5 = i7;
                    }
                    i6++;
                    i4 = -1;
                }
                break;
            case 3:
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, length, 33);
                break;
            case 4:
                for (String str3 : zzaluVar.zzd) {
                    Map map = zzc;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i3, length, 33);
                    } else {
                        Map map2 = zzd;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i3, length, 33);
                        }
                    }
                }
                break;
            case 5:
                spannableStringBuilder.setSpan(new zzda(zzaluVar.zzc), i3, length, 33);
                break;
            case 6:
            case 7:
                break;
            default:
                return;
        }
        List listZzf = zzf(list2, str, zzaluVar);
        for (int i9 = 0; i9 < listZzf.size(); i9++) {
            zzalq zzalqVar = ((zzalv) listZzf.get(i9)).zzb;
            if (zzalqVar != null) {
                if (zzalqVar.zzg() != -1) {
                    zzcy.zzb(spannableStringBuilder, new StyleSpan(zzalqVar.zzg()), i3, length, 33);
                }
                if (zzalqVar.zzz()) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i3, length, 33);
                }
                if (zzalqVar.zzy()) {
                    zzcy.zzb(spannableStringBuilder, new ForegroundColorSpan(zzalqVar.zzc()), i3, length, 33);
                }
                if (zzalqVar.zzx()) {
                    zzcy.zzb(spannableStringBuilder, new BackgroundColorSpan(zzalqVar.zzb()), i3, length, 33);
                }
                if (zzalqVar.zzr() != null) {
                    zzcy.zzb(spannableStringBuilder, new TypefaceSpan(zzalqVar.zzr()), i3, length, 33);
                }
                int iZzd3 = zzalqVar.zzd();
                if (iZzd3 == 1) {
                    zzcy.zzb(spannableStringBuilder, new AbsoluteSizeSpan((int) zzalqVar.zza(), true), i3, length, 33);
                } else if (iZzd3 == 2) {
                    zzcy.zzb(spannableStringBuilder, new RelativeSizeSpan(zzalqVar.zza()), i3, length, 33);
                } else if (iZzd3 == 3) {
                    zzcy.zzb(spannableStringBuilder, new RelativeSizeSpan(zzalqVar.zza() / 100.0f), i3, length, 33);
                }
                if (zzalqVar.zzw()) {
                    spannableStringBuilder.setSpan(new zzcw(), i3, length, 33);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static void zzh(String str, zzalw zzalwVar) {
        Matcher matcher = zzb.matcher(str);
        while (matcher.find()) {
            int i3 = 1;
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i4 = 2;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                byte b3 = -1;
                if ("line".equals(strGroup)) {
                    int iIndexOf = strGroup2.indexOf(44);
                    if (iIndexOf != -1) {
                        String strSubstring = strGroup2.substring(iIndexOf + 1);
                        switch (strSubstring.hashCode()) {
                            case -1364013995:
                                if (strSubstring.equals(TtmlNode.CENTER)) {
                                    b3 = 1;
                                }
                                break;
                            case -1074341483:
                                if (strSubstring.equals("middle")) {
                                    b3 = 2;
                                }
                                break;
                            case 100571:
                                if (strSubstring.equals(TtmlNode.END)) {
                                    b3 = 3;
                                }
                                break;
                            case 109757538:
                                if (strSubstring.equals("start")) {
                                    b3 = 0;
                                }
                                break;
                        }
                        if (b3 == 0) {
                            i4 = 0;
                        } else if (b3 == 1 || b3 == 2) {
                            i4 = 1;
                        } else if (b3 != 3) {
                            zzdt.zzf("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                            i4 = Integer.MIN_VALUE;
                        }
                        zzalwVar.zzg = i4;
                        strGroup2 = strGroup2.substring(0, iIndexOf);
                    }
                    if (strGroup2.endsWith("%")) {
                        zzalwVar.zze = zzama.zza(strGroup2);
                        zzalwVar.zzf = 0;
                    } else {
                        zzalwVar.zze = Integer.parseInt(strGroup2);
                        zzalwVar.zzf = 1;
                    }
                } else if ("align".equals(strGroup)) {
                    switch (strGroup2.hashCode()) {
                        case -1364013995:
                            if (strGroup2.equals(TtmlNode.CENTER)) {
                                b3 = 2;
                            }
                            break;
                        case -1074341483:
                            if (strGroup2.equals("middle")) {
                                b3 = 3;
                            }
                            break;
                        case 100571:
                            if (strGroup2.equals(TtmlNode.END)) {
                                b3 = 4;
                            }
                            break;
                        case 3317767:
                            if (strGroup2.equals(TtmlNode.LEFT)) {
                                b3 = 1;
                            }
                            break;
                        case 108511772:
                            if (strGroup2.equals(TtmlNode.RIGHT)) {
                                b3 = 5;
                            }
                            break;
                        case 109757538:
                            if (strGroup2.equals("start")) {
                                b3 = 0;
                            }
                            break;
                    }
                    if (b3 != 0) {
                        if (b3 == 1) {
                            i3 = 4;
                        } else if (b3 == 2 || b3 == 3) {
                            i3 = 2;
                        } else if (b3 == 4) {
                            i3 = 3;
                        } else if (b3 != 5) {
                            zzdt.zzf("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                            i3 = 2;
                        } else {
                            i3 = 5;
                        }
                    }
                    zzalwVar.zzd = i3;
                } else if (C14170v8.h.f104147L.equals(strGroup)) {
                    int iIndexOf2 = strGroup2.indexOf(44);
                    if (iIndexOf2 != -1) {
                        String strSubstring2 = strGroup2.substring(iIndexOf2 + 1);
                        switch (strSubstring2.hashCode()) {
                            case -1842484672:
                                if (strSubstring2.equals("line-left")) {
                                    b3 = 0;
                                }
                                break;
                            case -1364013995:
                                if (strSubstring2.equals(TtmlNode.CENTER)) {
                                    b3 = 2;
                                }
                                break;
                            case -1276788989:
                                if (strSubstring2.equals("line-right")) {
                                    b3 = 4;
                                }
                                break;
                            case -1074341483:
                                if (strSubstring2.equals("middle")) {
                                    b3 = 3;
                                }
                                break;
                            case 100571:
                                if (strSubstring2.equals(TtmlNode.END)) {
                                    b3 = 5;
                                }
                                break;
                            case 109757538:
                                if (strSubstring2.equals("start")) {
                                    b3 = 1;
                                }
                                break;
                        }
                        if (b3 == 0 || b3 == 1) {
                            i3 = 0;
                        } else if (b3 != 2 && b3 != 3) {
                            if (b3 == 4 || b3 == 5) {
                                i3 = 2;
                            } else {
                                zzdt.zzf("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring2));
                                i3 = Integer.MIN_VALUE;
                            }
                        }
                        zzalwVar.zzi = i3;
                        strGroup2 = strGroup2.substring(0, iIndexOf2);
                    }
                    zzalwVar.zzh = zzama.zza(strGroup2);
                } else if ("size".equals(strGroup)) {
                    zzalwVar.zzj = zzama.zza(strGroup2);
                } else if ("vertical".equals(strGroup)) {
                    int iHashCode = strGroup2.hashCode();
                    if (iHashCode != 3462) {
                        if (iHashCode == 3642 && strGroup2.equals("rl")) {
                            b3 = 0;
                        }
                    } else if (strGroup2.equals("lr")) {
                        b3 = 1;
                    }
                    if (b3 != 0) {
                        if (b3 != 1) {
                            zzdt.zzf("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                            i3 = Integer.MIN_VALUE;
                        } else {
                            i3 = 2;
                        }
                    }
                    zzalwVar.zzk = i3;
                } else {
                    zzdt.zzf("WebvttCueParser", "Unknown cue setting " + strGroup + StringUtils.PROCESS_POSTFIX_DELIMITER + strGroup2);
                }
            } catch (NumberFormatException unused) {
                zzdt.zzf("WebvttCueParser", "Skipping bad cue setting: ".concat(String.valueOf(matcher.group())));
            }
        }
    }
}
