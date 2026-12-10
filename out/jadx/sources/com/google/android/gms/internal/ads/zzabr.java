package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import okio.Utf8;

/* JADX INFO: loaded from: classes4.dex */
public final class zzabr {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 3, 6};
    private static final int[] zzc = {48000, 44100, 32000};
    private static final int[] zzd = {24000, 22050, 16000};
    private static final int[] zze = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] zzf = {32, 40, 48, 56, 64, 80, 96, InterfaceC13347c3.d.b.f99519j, 128, 160, PsExtractor.AUDIO_STREAM, 224, 256, 320, 384, 448, 512, 576, 640};
    private static final int[] zzg = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static int zza(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return zzb[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    public static int zzb(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) <= 10) {
            byte b3 = bArr[4];
            return zzf((b3 & 192) >> 6, b3 & Utf8.REPLACEMENT_BYTE);
        }
        int i3 = bArr[2] & 7;
        int i4 = ((bArr[3] & 255) | (i3 << 8)) + 1;
        return i4 + i4;
    }

    public static zzad zzc(zzed zzedVar, String str, String str2, @Nullable zzw zzwVar) {
        zzec zzecVar = new zzec();
        zzecVar.zzj(zzedVar);
        int i3 = zzc[zzecVar.zzd(2)];
        zzecVar.zzn(8);
        int i4 = zze[zzecVar.zzd(3)];
        if (zzecVar.zzd(1) != 0) {
            i4++;
        }
        int i5 = zzf[zzecVar.zzd(5)] * 1000;
        zzecVar.zzf();
        zzedVar.zzL(zzecVar.zzb());
        zzab zzabVar = new zzab();
        zzabVar.zzL(str);
        zzabVar.zzZ(MimeTypes.AUDIO_AC3);
        zzabVar.zzz(i4);
        zzabVar.zzaa(i3);
        zzabVar.zzF(zzwVar);
        zzabVar.zzP(str2);
        zzabVar.zzy(i5);
        zzabVar.zzU(i5);
        return zzabVar.zzaf();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    public static zzad zzd(zzed zzedVar, String str, String str2, @Nullable zzw zzwVar) {
        String str3;
        zzec zzecVar = new zzec();
        zzecVar.zzj(zzedVar);
        int iZzd = zzecVar.zzd(13) * 1000;
        zzecVar.zzn(3);
        int i3 = zzc[zzecVar.zzd(2)];
        zzecVar.zzn(10);
        int i4 = zze[zzecVar.zzd(3)];
        if (zzecVar.zzd(1) != 0) {
            i4++;
        }
        zzecVar.zzn(3);
        int iZzd2 = zzecVar.zzd(4);
        zzecVar.zzn(1);
        if (iZzd2 > 0) {
            zzecVar.zzn(6);
            if (zzecVar.zzd(1) != 0) {
                i4 += 2;
            }
            zzecVar.zzn(1);
        }
        if (zzecVar.zza() > 7) {
            zzecVar.zzn(7);
            if (zzecVar.zzd(1) != 0) {
                str3 = MimeTypes.AUDIO_E_AC3_JOC;
            } else {
                str3 = MimeTypes.AUDIO_E_AC3;
            }
        } else {
            str3 = MimeTypes.AUDIO_E_AC3;
        }
        zzecVar.zzf();
        zzedVar.zzL(zzecVar.zzb());
        zzab zzabVar = new zzab();
        zzabVar.zzL(str);
        zzabVar.zzZ(str3);
        zzabVar.zzz(i4);
        zzabVar.zzaa(i3);
        zzabVar.zzF(zzwVar);
        zzabVar.zzP(str2);
        zzabVar.zzU(iZzd);
        return zzabVar.zzaf();
    }

    public static zzabp zze(zzec zzecVar) {
        String str;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iZzc = zzecVar.zzc();
        zzecVar.zzn(40);
        int iZzd = zzecVar.zzd(5);
        zzecVar.zzl(iZzc);
        int i14 = -1;
        if (iZzd > 10) {
            zzecVar.zzn(16);
            int iZzd2 = zzecVar.zzd(2);
            if (iZzd2 == 0) {
                i14 = 0;
            } else if (iZzd2 == 1) {
                i14 = 1;
            } else if (iZzd2 == 2) {
                i14 = 2;
            }
            zzecVar.zzn(3);
            int iZzd3 = zzecVar.zzd(11) + 1;
            int iZzd4 = zzecVar.zzd(2);
            if (iZzd4 == 3) {
                i10 = zzd[zzecVar.zzd(2)];
                i9 = 3;
                i11 = 6;
            } else {
                int iZzd5 = zzecVar.zzd(2);
                int i15 = zzb[iZzd5];
                i9 = iZzd5;
                i10 = zzc[iZzd4];
                i11 = i15;
            }
            int i16 = iZzd3 + iZzd3;
            int i17 = (i16 * i10) / (i11 * 32);
            int iZzd6 = zzecVar.zzd(3);
            boolean zZzp = zzecVar.zzp();
            int i18 = zze[iZzd6] + (zZzp ? 1 : 0);
            zzecVar.zzn(10);
            if (zzecVar.zzp()) {
                zzecVar.zzn(8);
            }
            if (iZzd6 == 0) {
                zzecVar.zzn(5);
                if (zzecVar.zzp()) {
                    zzecVar.zzn(8);
                }
                i12 = 0;
                iZzd6 = 0;
            } else {
                i12 = iZzd6;
            }
            if (i14 == 1) {
                if (zzecVar.zzp()) {
                    zzecVar.zzn(16);
                }
                i13 = 1;
            } else {
                i13 = i14;
            }
            if (zzecVar.zzp()) {
                if (i12 > 2) {
                    zzecVar.zzn(2);
                }
                if ((i12 & 1) != 0 && i12 > 2) {
                    zzecVar.zzn(6);
                }
                if ((i12 & 4) != 0) {
                    zzecVar.zzn(6);
                }
                if (zZzp && zzecVar.zzp()) {
                    zzecVar.zzn(5);
                }
                if (i13 == 0) {
                    if (zzecVar.zzp()) {
                        zzecVar.zzn(6);
                    }
                    if (i12 == 0 && zzecVar.zzp()) {
                        zzecVar.zzn(6);
                    }
                    if (zzecVar.zzp()) {
                        zzecVar.zzn(6);
                    }
                    int iZzd7 = zzecVar.zzd(2);
                    if (iZzd7 == 1) {
                        zzecVar.zzn(5);
                    } else if (iZzd7 == 2) {
                        zzecVar.zzn(12);
                    } else if (iZzd7 == 3) {
                        int iZzd8 = zzecVar.zzd(5);
                        if (zzecVar.zzp()) {
                            zzecVar.zzn(5);
                            if (zzecVar.zzp()) {
                                zzecVar.zzn(4);
                            }
                            if (zzecVar.zzp()) {
                                zzecVar.zzn(4);
                            }
                            if (zzecVar.zzp()) {
                                zzecVar.zzn(4);
                            }
                            if (zzecVar.zzp()) {
                                zzecVar.zzn(4);
                            }
                            if (zzecVar.zzp()) {
                                zzecVar.zzn(4);
                            }
                            if (zzecVar.zzp()) {
                                zzecVar.zzn(4);
                            }
                            if (zzecVar.zzp()) {
                                zzecVar.zzn(4);
                            }
                            if (zzecVar.zzp()) {
                                if (zzecVar.zzp()) {
                                    zzecVar.zzn(4);
                                }
                                if (zzecVar.zzp()) {
                                    zzecVar.zzn(4);
                                }
                            }
                        }
                        if (zzecVar.zzp()) {
                            zzecVar.zzn(5);
                            if (zzecVar.zzp()) {
                                zzecVar.zzn(7);
                                if (zzecVar.zzp()) {
                                    zzecVar.zzn(8);
                                }
                            }
                        }
                        zzecVar.zzn((iZzd8 + 2) * 8);
                        zzecVar.zzf();
                    }
                    if (i12 < 2) {
                        if (zzecVar.zzp()) {
                            zzecVar.zzn(14);
                        }
                        if (iZzd6 == 0 && zzecVar.zzp()) {
                            zzecVar.zzn(14);
                        }
                    }
                    if (!zzecVar.zzp()) {
                        i13 = 0;
                    } else if (i9 == 0) {
                        zzecVar.zzn(5);
                        i13 = 0;
                        i9 = 0;
                    } else {
                        for (int i19 = 0; i19 < i11; i19++) {
                            if (zzecVar.zzp()) {
                                zzecVar.zzn(5);
                            }
                        }
                        i13 = 0;
                    }
                }
            }
            if (zzecVar.zzp()) {
                zzecVar.zzn(5);
                if (i12 == 2) {
                    zzecVar.zzn(4);
                    i12 = 2;
                }
                if (i12 >= 6) {
                    zzecVar.zzn(2);
                }
                if (zzecVar.zzp()) {
                    zzecVar.zzn(8);
                }
                if (i12 == 0 && zzecVar.zzp()) {
                    zzecVar.zzn(8);
                }
                if (iZzd4 < 3) {
                    zzecVar.zzm();
                }
            }
            if (i13 == 0 && i9 != 3) {
                zzecVar.zzm();
            }
            if (i13 == 2 && (i9 == 3 || zzecVar.zzp())) {
                zzecVar.zzn(6);
            }
            str = (zzecVar.zzp() && zzecVar.zzd(6) == 1 && zzecVar.zzd(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i7 = i14;
            i4 = i16;
            i5 = i10;
            i8 = i11 * 256;
            i3 = i17;
            i6 = i18;
        } else {
            zzecVar.zzn(32);
            int iZzd9 = zzecVar.zzd(2);
            String str2 = iZzd9 == 3 ? null : MimeTypes.AUDIO_AC3;
            int iZzd10 = zzecVar.zzd(6);
            int i20 = zzf[iZzd10 / 2] * 1000;
            int iZzf = zzf(iZzd9, iZzd10);
            zzecVar.zzn(8);
            int iZzd11 = zzecVar.zzd(3);
            if ((iZzd11 & 1) != 0 && iZzd11 != 1) {
                zzecVar.zzn(2);
            }
            if ((iZzd11 & 4) != 0) {
                zzecVar.zzn(2);
            }
            if (iZzd11 == 2) {
                zzecVar.zzn(2);
            }
            str = str2;
            i3 = i20;
            i4 = iZzf;
            i5 = iZzd9 < 3 ? zzc[iZzd9] : -1;
            i6 = zze[iZzd11] + (zzecVar.zzp() ? 1 : 0);
            i7 = -1;
            i8 = 1536;
        }
        return new zzabp(str, i7, i6, i5, i4, i8, i3, null);
    }

    private static int zzf(int i3, int i4) {
        int i5;
        if (i3 < 0 || i3 >= 3 || i4 < 0 || (i5 = i4 >> 1) >= 19) {
            return -1;
        }
        int i6 = zzc[i3];
        if (i6 == 44100) {
            int i7 = zzg[i5] + (i4 & 1);
            return i7 + i7;
        }
        int i8 = zzf[i5];
        return i6 == 32000 ? i8 * 6 : i8 * 4;
    }
}
