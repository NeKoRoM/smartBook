package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaln implements zzaki {
    private final zzed zza = new zzed();
    private final boolean zzb;
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final float zzf;
    private final int zzg;

    public zzaln(List list) {
        int size = list.size();
        String str = C16907C.SANS_SERIF_NAME;
        if (size != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.zzc = 0;
            this.zzd = -1;
            this.zze = C16907C.SANS_SERIF_NAME;
            this.zzb = false;
            this.zzf = 0.85f;
            this.zzg = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.zzc = bArr[24];
        this.zzd = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.zze = true == "Serif".equals(zzen.zzC(bArr, 43, bArr.length + (-43))) ? C16907C.SERIF_NAME : str;
        int i3 = bArr[25] * Ascii.DC4;
        this.zzg = i3;
        boolean z2 = (bArr[0] & 32) != 0;
        this.zzb = z2;
        if (z2) {
            this.zzf = Math.max(0.0f, Math.min(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i3, 0.95f));
        } else {
            this.zzf = 0.85f;
        }
    }

    private static void zzb(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5, int i6, int i7) {
        if (i3 != i4) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i3 >>> 8) | ((i3 & 255) << 24)), i5, i6, i7 | 33);
        }
    }

    private static void zzc(SpannableStringBuilder spannableStringBuilder, int i3, int i4, int i5, int i6, int i7) {
        if (i3 != i4) {
            int i8 = i7 | 33;
            int i9 = i3 & 1;
            int i10 = i3 & 2;
            boolean z2 = true;
            if (i9 != 0) {
                if (i10 != 0) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i5, i6, i8);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i5, i6, i8);
                    z2 = false;
                }
            } else if (i10 != 0) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i5, i6, i8);
            } else {
                z2 = false;
            }
            if ((i3 & 4) != 0) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i5, i6, i8);
            } else {
                if (i9 != 0 || z2) {
                    return;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), i5, i6, i8);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaki
    public final void zza(byte[] bArr, int i3, int i4, zzakh zzakhVar, zzdg zzdgVar) {
        String strZzB;
        int length;
        this.zza.zzJ(bArr, i3 + i4);
        this.zza.zzL(i3);
        zzed zzedVar = this.zza;
        int i5 = 1;
        int i6 = 2;
        zzdb.zzd(zzedVar.zzb() >= 2);
        int iZzq = zzedVar.zzq();
        if (iZzq == 0) {
            strZzB = "";
        } else {
            int iZzd = zzedVar.zzd();
            Charset charsetZzC = zzedVar.zzC();
            int iZzd2 = zzedVar.zzd() - iZzd;
            if (charsetZzC == null) {
                charsetZzC = StandardCharsets.UTF_8;
            }
            strZzB = zzedVar.zzB(iZzq - iZzd2, charsetZzC);
        }
        if (strZzB.isEmpty()) {
            zzdgVar.zza(new zzaka(zzfzo.zzn(), C16907C.TIME_UNSET, C16907C.TIME_UNSET));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strZzB);
        zzc(spannableStringBuilder, this.zzc, 0, 0, spannableStringBuilder.length(), 16711680);
        zzb(spannableStringBuilder, this.zzd, -1, 0, spannableStringBuilder.length(), 16711680);
        String str = this.zze;
        int length2 = spannableStringBuilder.length();
        if (str != C16907C.SANS_SERIF_NAME) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length2, 16711713);
        }
        float fMax = this.zzf;
        while (true) {
            zzed zzedVar2 = this.zza;
            if (zzedVar2.zzb() < 8) {
                zzcr zzcrVar = new zzcr();
                zzcrVar.zzl(spannableStringBuilder);
                zzcrVar.zze(fMax, 0);
                zzcrVar.zzf(0);
                zzdgVar.zza(new zzaka(zzfzo.zzo(zzcrVar.zzp()), C16907C.TIME_UNSET, C16907C.TIME_UNSET));
                return;
            }
            int iZzd3 = zzedVar2.zzd();
            int iZzg = zzedVar2.zzg();
            int iZzg2 = this.zza.zzg();
            if (iZzg2 == 1937013100) {
                zzdb.zzd(this.zza.zzb() >= i6);
                int iZzq2 = this.zza.zzq();
                int i7 = 0;
                while (i7 < iZzq2) {
                    zzed zzedVar3 = this.zza;
                    zzdb.zzd(zzedVar3.zzb() >= 12);
                    int iZzq3 = zzedVar3.zzq();
                    int iZzq4 = zzedVar3.zzq();
                    zzedVar3.zzM(i6);
                    int iZzm = zzedVar3.zzm();
                    zzedVar3.zzM(i5);
                    int iZzg3 = zzedVar3.zzg();
                    if (iZzq4 > spannableStringBuilder.length()) {
                        zzdt.zzf("Tx3gParser", "Truncating styl end (" + iZzq4 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
                        length = spannableStringBuilder.length();
                    } else {
                        length = iZzq4;
                    }
                    if (iZzq3 >= length) {
                        zzdt.zzf("Tx3gParser", "Ignoring styl with start (" + iZzq3 + ") >= end (" + length + ").");
                    } else {
                        int i8 = length;
                        zzc(spannableStringBuilder, iZzm, this.zzc, iZzq3, i8, 0);
                        zzb(spannableStringBuilder, iZzg3, this.zzd, iZzq3, i8, 0);
                    }
                    i7++;
                    iZzq2 = iZzq2;
                    i5 = 1;
                    i6 = 2;
                }
            } else {
                if (iZzg2 == 1952608120 && this.zzb) {
                    zzdb.zzd(this.zza.zzb() >= 2);
                    fMax = Math.max(0.0f, Math.min(this.zza.zzq() / this.zzg, 0.95f));
                }
                this.zza.zzL(iZzd3 + iZzg);
                i5 = 1;
                i6 = 2;
            }
            this.zza.zzL(iZzd3 + iZzg);
            i5 = 1;
            i6 = 2;
        }
    }
}
