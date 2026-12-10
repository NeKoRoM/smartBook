package com.google.android.gms.internal.ads;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class zzalc implements zzaki {
    private static final Pattern zza = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    private static final Pattern zzb = Pattern.compile("\\{\\\\.*?\\}");
    private final StringBuilder zzc = new StringBuilder();
    private final ArrayList zzd = new ArrayList();
    private final zzed zze = new zzed();

    @VisibleForTesting
    public static float zzb(int i3) {
        if (i3 == 0) {
            return 0.08f;
        }
        if (i3 == 1) {
            return 0.5f;
        }
        if (i3 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    private static long zzc(Matcher matcher, int i3) {
        String strGroup = matcher.group(i3 + 1);
        long j3 = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i3 + 2);
        strGroup2.getClass();
        long j4 = j3 + (Long.parseLong(strGroup2) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        String strGroup3 = matcher.group(i3 + 3);
        strGroup3.getClass();
        long j5 = j4 + (Long.parseLong(strGroup3) * 1000);
        String strGroup4 = matcher.group(i3 + 4);
        if (strGroup4 != null) {
            j5 += Long.parseLong(strGroup4);
        }
        return j5 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:59:0x013d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0197  */
    @Override // com.google.android.gms.internal.ads.zzaki
    public final void zza(byte[] bArr, int i3, int i4, zzakh zzakhVar, zzdg zzdgVar) {
        String str;
        byte b3;
        byte b4;
        zzct zzctVarZzp;
        zzalc zzalcVar = this;
        zzalcVar.zze.zzJ(bArr, i3 + i4);
        zzalcVar.zze.zzL(i3);
        Charset charsetZzC = zzalcVar.zze.zzC();
        if (charsetZzC == null) {
            charsetZzC = StandardCharsets.UTF_8;
        }
        while (true) {
            String strZzz = zzalcVar.zze.zzz(charsetZzC);
            if (strZzz == null) {
                return;
            }
            if (strZzz.length() != 0) {
                try {
                    Integer.parseInt(strZzz);
                    String strZzz2 = zzalcVar.zze.zzz(charsetZzC);
                    if (strZzz2 == null) {
                        zzdt.zzf("SubripParser", "Unexpected end");
                        return;
                    }
                    Matcher matcher = zza.matcher(strZzz2);
                    if (matcher.matches()) {
                        long jZzc = zzc(matcher, 1);
                        long jZzc2 = zzc(matcher, 6);
                        zzalcVar.zzc.setLength(0);
                        zzalcVar.zzd.clear();
                        for (String strZzz3 = zzalcVar.zze.zzz(charsetZzC); !TextUtils.isEmpty(strZzz3); strZzz3 = zzalcVar.zze.zzz(charsetZzC)) {
                            if (zzalcVar.zzc.length() > 0) {
                                zzalcVar.zzc.append("<br>");
                            }
                            StringBuilder sb = zzalcVar.zzc;
                            ArrayList arrayList = zzalcVar.zzd;
                            String strTrim = strZzz3.trim();
                            StringBuilder sb2 = new StringBuilder(strTrim);
                            Matcher matcher2 = zzb.matcher(strTrim);
                            int i5 = 0;
                            while (matcher2.find()) {
                                String strGroup = matcher2.group();
                                arrayList.add(strGroup);
                                int iStart = matcher2.start() - i5;
                                int length = strGroup.length();
                                sb2.replace(iStart, iStart + length, "");
                                i5 += length;
                            }
                            sb.append(sb2.toString());
                        }
                        Spanned spannedFromHtml = Html.fromHtml(zzalcVar.zzc.toString());
                        int i6 = 0;
                        while (true) {
                            if (i6 < zzalcVar.zzd.size()) {
                                str = (String) zzalcVar.zzd.get(i6);
                                if (!str.matches("\\{\\\\an[1-9]\\}")) {
                                    i6++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        zzcr zzcrVar = new zzcr();
                        zzcrVar.zzl(spannedFromHtml);
                        if (str == null) {
                            zzctVarZzp = zzcrVar.zzp();
                        } else {
                            switch (str) {
                                case "{\an1}":
                                    b3 = 0;
                                    break;
                                case "{\an3}":
                                    b3 = 3;
                                    break;
                                case "{\an4}":
                                    b3 = 1;
                                    break;
                                case "{\an6}":
                                    b3 = 4;
                                    break;
                                case "{\an7}":
                                    b3 = 2;
                                    break;
                                case "{\an9}":
                                    b3 = 5;
                                    break;
                                default:
                                    b3 = -1;
                                    break;
                            }
                            if (b3 == 0 || b3 == 1 || b3 == 2) {
                                zzcrVar.zzi(0);
                            } else if (b3 == 3 || b3 == 4 || b3 == 5) {
                                zzcrVar.zzi(2);
                            } else {
                                zzcrVar.zzi(1);
                            }
                            switch (str) {
                                case "{\an1}":
                                    b4 = 0;
                                    break;
                                case "{\an2}":
                                    b4 = 1;
                                    break;
                                case "{\an3}":
                                    b4 = 2;
                                    break;
                                case "{\an7}":
                                    b4 = 3;
                                    break;
                                case "{\an8}":
                                    b4 = 4;
                                    break;
                                case "{\an9}":
                                    b4 = 5;
                                    break;
                                default:
                                    b4 = -1;
                                    break;
                            }
                            if (b4 == 0 || b4 == 1 || b4 == 2) {
                                zzcrVar.zzf(2);
                            } else if (b4 == 3 || b4 == 4 || b4 == 5) {
                                zzcrVar.zzf(0);
                            } else {
                                zzcrVar.zzf(1);
                            }
                            zzcrVar.zzh(zzb(zzcrVar.zzb()));
                            zzcrVar.zze(zzb(zzcrVar.zza()), 0);
                            zzctVarZzp = zzcrVar.zzp();
                        }
                        zzdgVar.zza(new zzaka(zzfzo.zzo(zzctVarZzp), jZzc, jZzc2 - jZzc));
                    } else {
                        zzdt.zzf("SubripParser", "Skipping invalid timing: ".concat(strZzz2));
                    }
                } catch (NumberFormatException unused) {
                    zzdt.zzf("SubripParser", "Skipping invalid index: ".concat(strZzz));
                }
            }
            zzalcVar = this;
        }
    }
}
