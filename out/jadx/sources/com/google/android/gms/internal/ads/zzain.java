package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public final class zzain {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb;

    static {
        int i3 = zzen.zza;
        zzb = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static int zza(int i3) {
        return (i3 >> 24) & 255;
    }

    @Nullable
    public static zzbd zzb(zzes zzesVar) {
        zzer zzerVar;
        zzet zzetVarZzb = zzesVar.zzb(1751411826);
        zzet zzetVarZzb2 = zzesVar.zzb(1801812339);
        zzet zzetVarZzb3 = zzesVar.zzb(1768715124);
        if (zzetVarZzb != null && zzetVarZzb2 != null && zzetVarZzb3 != null && zzi(zzetVarZzb.zza) == 1835299937) {
            zzed zzedVar = zzetVarZzb2.zza;
            zzedVar.zzL(12);
            int iZzg = zzedVar.zzg();
            String[] strArr = new String[iZzg];
            for (int i3 = 0; i3 < iZzg; i3++) {
                int iZzg2 = zzedVar.zzg();
                zzedVar.zzM(4);
                strArr[i3] = zzedVar.zzB(iZzg2 - 8, StandardCharsets.UTF_8);
            }
            zzed zzedVar2 = zzetVarZzb3.zza;
            zzedVar2.zzL(8);
            ArrayList arrayList = new ArrayList();
            while (zzedVar2.zzb() > 8) {
                int iZzd = zzedVar2.zzd() + zzedVar2.zzg();
                int iZzg3 = zzedVar2.zzg() - 1;
                if (iZzg3 < 0 || iZzg3 >= iZzg) {
                    zzdt.zzf("BoxParsers", "Skipped metadata with unknown key index: " + iZzg3);
                } else {
                    String str = strArr[iZzg3];
                    while (true) {
                        int iZzd2 = zzedVar2.zzd();
                        if (iZzd2 >= iZzd) {
                            zzerVar = null;
                            break;
                        }
                        int iZzg4 = zzedVar2.zzg();
                        if (zzedVar2.zzg() == 1684108385) {
                            int iZzg5 = zzedVar2.zzg();
                            int iZzg6 = zzedVar2.zzg();
                            int i4 = iZzg4 - 16;
                            byte[] bArr = new byte[i4];
                            zzedVar2.zzH(bArr, 0, i4);
                            zzerVar = new zzer(str, bArr, iZzg6, iZzg5);
                            break;
                        }
                        zzedVar2.zzL(iZzd2 + iZzg4);
                    }
                    if (zzerVar != null) {
                        arrayList.add(zzerVar);
                    }
                }
                zzedVar2.zzL(iZzd);
            }
            if (!arrayList.isEmpty()) {
                return new zzbd(arrayList);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    public static zzbd zzc(zzet zzetVar) {
        int iZzn;
        zzed zzedVar = zzetVar.zza;
        zzedVar.zzL(8);
        zzbd zzbdVar = new zzbd(C16907C.TIME_UNSET, new zzbc[0]);
        while (zzedVar.zzb() >= 8) {
            int iZzd = zzedVar.zzd();
            int iZzg = zzedVar.zzg() + iZzd;
            int iZzg2 = zzedVar.zzg();
            zzbd zzbdVar2 = null;
            if (iZzg2 == 1835365473) {
                zzedVar.zzL(iZzd);
                zzedVar.zzM(8);
                zzg(zzedVar);
                while (zzedVar.zzd() < iZzg) {
                    int iZzd2 = zzedVar.zzd();
                    int iZzg3 = zzedVar.zzg() + iZzd2;
                    if (zzedVar.zzg() == 1768715124) {
                        zzedVar.zzL(iZzd2);
                        zzedVar.zzM(8);
                        ArrayList arrayList = new ArrayList();
                        while (zzedVar.zzd() < iZzg3) {
                            zzbc zzbcVarZza = zzaiv.zza(zzedVar);
                            if (zzbcVarZza != null) {
                                arrayList.add(zzbcVarZza);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            zzbdVar2 = new zzbd(arrayList);
                            break;
                        }
                        break;
                    }
                    zzedVar.zzL(iZzg3);
                }
                zzbdVar = zzbdVar.zzd(zzbdVar2);
            } else if (iZzg2 == 1936553057) {
                zzedVar.zzL(iZzd);
                zzedVar.zzM(12);
                while (zzedVar.zzd() < iZzg) {
                    int iZzd3 = zzedVar.zzd();
                    int iZzg4 = zzedVar.zzg();
                    if (zzedVar.zzg() == 1935766900) {
                        if (iZzg4 < 16) {
                            break;
                        }
                        zzedVar.zzM(4);
                        int i3 = -1;
                        int i4 = 0;
                        for (int i5 = 0; i5 < 2; i5++) {
                            int iZzm = zzedVar.zzm();
                            int iZzm2 = zzedVar.zzm();
                            if (iZzm == 0) {
                                i3 = iZzm2;
                            } else if (iZzm == 1) {
                                i4 = iZzm2;
                            }
                        }
                        if (i3 == 12) {
                            iZzn = PsExtractor.VIDEO_STREAM_MASK;
                        } else if (i3 == 13) {
                            iZzn = 120;
                        } else if (i3 == 21 && zzedVar.zzb() >= 8 && zzedVar.zzd() + 8 <= iZzg) {
                            int iZzg5 = zzedVar.zzg();
                            int iZzg6 = zzedVar.zzg();
                            if (iZzg5 < 12 || iZzg6 != 1936877170) {
                                iZzn = -2147483647;
                            } else {
                                iZzn = zzedVar.zzn();
                            }
                        } else {
                            iZzn = -2147483647;
                        }
                        if (iZzn == -2147483647) {
                            break;
                        }
                        zzbdVar2 = new zzbd(C16907C.TIME_UNSET, new zzahg(iZzn, i4));
                        break;
                    }
                    zzedVar.zzL(iZzd3 + iZzg4);
                }
                zzbdVar = zzbdVar.zzd(zzbdVar2);
            } else if (iZzg2 == -1451722374) {
                zzbdVar = zzbdVar.zzd(zzk(zzedVar));
            }
            zzedVar.zzL(iZzg);
        }
        return zzbdVar;
    }

    public static zzfb zzd(zzed zzedVar) {
        long jZzt;
        long jZzt2;
        zzedVar.zzL(8);
        if (zza(zzedVar.zzg()) == 0) {
            jZzt = zzedVar.zzu();
            jZzt2 = zzedVar.zzu();
        } else {
            jZzt = zzedVar.zzt();
            jZzt2 = zzedVar.zzt();
        }
        return new zzfb(jZzt, jZzt2, zzedVar.zzu());
    }

    /* JADX WARN: Code duplicated, block: B:103:0x026d A[DONT_INVERT, LOOP:12: B:103:0x026d->B:107:0x0277, LOOP_START, PHI: r16
      0x026d: PHI (r16v6 int) = (r16v2 int), (r16v7 int) binds: [B:102:0x026b, B:107:0x0277] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x026f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0277 A[LOOP:12: B:103:0x026d->B:107:0x0277, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x027e A[EDGE_INSN: B:108:0x027e->B:109:0x027f BREAK  A[LOOP:12: B:103:0x026d->B:107:0x0277]] */
    /* JADX WARN: Code duplicated, block: B:110:0x0281  */
    /* JADX WARN: Code duplicated, block: B:111:0x0283 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0285 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0287 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0289 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x028b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0296  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:121:0x02b6 A[PHI: r11
      0x02b6: PHI (r11v6 int) = (r11v4 int), (r11v7 int) binds: [B:110:0x0281, B:120:0x02b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:122:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:125:0x0309  */
    /* JADX WARN: Code duplicated, block: B:126:0x030c  */
    /* JADX WARN: Code duplicated, block: B:160:0x040f  */
    /* JADX WARN: Code duplicated, block: B:249:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x025a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x023f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x01ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x027e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x018e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0196  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a0 A[LOOP:10: B:64:0x0194->B:67:0x01a0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x01d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x01dc A[ADDED_TO_REGION, LOOP:11: B:74:0x01dc->B:76:0x01e0, LOOP_START, PHI: r16 r23 r24
      0x01dc: PHI (r16v8 int) = (r16v2 int), (r16v9 int) binds: [B:72:0x01d7, B:76:0x01e0] A[DONT_GENERATE, DONT_INLINE]
      0x01dc: PHI (r23v2 int) = (r23v1 int), (r23v3 int) binds: [B:72:0x01d7, B:76:0x01e0] A[DONT_GENERATE, DONT_INLINE]
      0x01dc: PHI (r24v2 int) = (r24v1 int), (r24v6 int) binds: [B:72:0x01d7, B:76:0x01e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x01de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01e0 A[LOOP:11: B:74:0x01dc->B:76:0x01e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0202  */
    /* JADX WARN: Code duplicated, block: B:85:0x020a  */
    /* JADX WARN: Code duplicated, block: B:86:0x020c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0213  */
    /* JADX WARN: Code duplicated, block: B:91:0x021a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0227  */
    /* JADX WARN: Code duplicated, block: B:96:0x022f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0231  */
    /* JADX WARN: Code duplicated, block: B:98:0x023e  */
    public static zzajh zze(zzaje zzajeVar, zzes zzesVar, zzadf zzadfVar) throws zzbh {
        zzaig zzaikVar;
        boolean z2;
        int iZzp;
        int iZzp2;
        int iZzp3;
        long[] jArrCopyOf;
        int[] iArrCopyOf;
        long[] jArrCopyOf2;
        int[] iArrCopyOf2;
        int i3;
        int i4;
        int i5;
        int i6;
        int iZzg;
        int iZzp4;
        long j3;
        long j4;
        int i7;
        boolean z3;
        int i8;
        int i9;
        int i10;
        int i11;
        long[] jArr;
        int i12;
        long j5;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        int i13;
        String str;
        long j6;
        boolean zZza;
        int i14;
        int i15;
        int i16;
        int i17;
        int iZzc;
        int i18;
        int iZzp5;
        int i19;
        int[] iArr3;
        int i20;
        long[] jArr3;
        int[] iArr4;
        int[] iArr5;
        int[] iArr6;
        int i21;
        boolean z4;
        int i22;
        int i23;
        int length;
        zzet zzetVarZzb = zzesVar.zzb(1937011578);
        if (zzetVarZzb != null) {
            zzaikVar = new zzaij(zzetVarZzb, zzajeVar.zzf);
        } else {
            zzet zzetVarZzb2 = zzesVar.zzb(1937013298);
            if (zzetVarZzb2 == null) {
                throw zzbh.zza("Track has no sample table size information", null);
            }
            zzaikVar = new zzaik(zzetVarZzb2);
        }
        int iZzb = zzaikVar.zzb();
        if (iZzb == 0) {
            return new zzajh(zzajeVar, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        zzet zzetVarZzb3 = zzesVar.zzb(1937007471);
        if (zzetVarZzb3 == null) {
            zzetVarZzb3 = zzesVar.zzb(1668232756);
            zzetVarZzb3.getClass();
            z2 = true;
        } else {
            z2 = false;
        }
        zzet zzetVarZzb4 = zzesVar.zzb(1937011555);
        zzetVarZzb4.getClass();
        zzed zzedVar = zzetVarZzb4.zza;
        zzet zzetVarZzb5 = zzesVar.zzb(1937011827);
        zzetVarZzb5.getClass();
        zzed zzedVar2 = zzetVarZzb5.zza;
        zzet zzetVarZzb6 = zzesVar.zzb(1937011571);
        zzed zzedVar3 = zzetVarZzb6 != null ? zzetVarZzb6.zza : null;
        zzet zzetVarZzb7 = zzesVar.zzb(1668576371);
        zzed zzedVar4 = zzetVarZzb7 != null ? zzetVarZzb7.zza : null;
        zzaid zzaidVar = new zzaid(zzedVar, zzetVarZzb3.zza, z2);
        zzedVar2.zzL(12);
        int iZzp6 = zzedVar2.zzp() - 1;
        int iZzp7 = zzedVar2.zzp();
        int iZzp8 = zzedVar2.zzp();
        if (zzedVar4 != null) {
            zzedVar4.zzL(12);
            iZzp = zzedVar4.zzp();
        } else {
            iZzp = 0;
        }
        if (zzedVar3 != null) {
            zzedVar3.zzL(12);
            iZzp3 = zzedVar3.zzp();
            if (iZzp3 > 0) {
                iZzp2 = zzedVar3.zzp() - 1;
            } else {
                zzedVar3 = null;
                iZzp2 = -1;
            }
        } else {
            iZzp2 = -1;
            iZzp3 = 0;
        }
        int iZza = zzaikVar.zza();
        String str2 = zzajeVar.zzf.zzo;
        if (iZza == -1 || !((MimeTypes.AUDIO_RAW.equals(str2) || MimeTypes.AUDIO_MLAW.equals(str2) || MimeTypes.AUDIO_ALAW.equals(str2)) && iZzp6 == 0)) {
            jArrCopyOf = new long[iZzb];
            iArrCopyOf = new int[iZzb];
            jArrCopyOf2 = new long[iZzb];
            iArrCopyOf2 = new int[iZzb];
            i3 = iZzp6;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            iZzg = 0;
            iZzp4 = 0;
            j3 = 0;
            j4 = 0;
            while (true) {
                if (i5 < iZzb) {
                    i7 = i4;
                    break;
                }
                j6 = j3;
                zZza = true;
                i14 = i4;
                while (true) {
                    if (i14 == 0) {
                        i15 = iZzb;
                        i16 = iZzp2;
                        i17 = i14;
                        break;
                    }
                    zZza = zzaidVar.zza();
                    i15 = iZzb;
                    i16 = iZzp2;
                    if (zZza) {
                        i17 = 0;
                        break;
                    }
                    j6 = zzaidVar.zzd;
                    i14 = zzaidVar.zzc;
                    iZzb = i15;
                    iZzp2 = i16;
                }
                if (!zZza) {
                    zzdt.zzf("BoxParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i5);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i5);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i5);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i5);
                    iZzb = i5;
                    i7 = i14;
                    break;
                }
                if (zzedVar4 != null) {
                    while (iZzp4 == 0) {
                        if (iZzp > 0) {
                            iZzp4 = 0;
                            break;
                        }
                        iZzp--;
                        iZzp4 = zzedVar4.zzp();
                        iZzg = zzedVar4.zzg();
                    }
                    iZzp4--;
                }
                int i24 = iZzg;
                jArrCopyOf[i5] = j6;
                iZzc = zzaikVar.zzc();
                iArrCopyOf[i5] = iZzc;
                zzed zzedVar5 = zzedVar4;
                long[] jArr4 = jArrCopyOf;
                if (iZzc > i6) {
                    i6 = iZzc;
                }
                jArrCopyOf2[i5] = j4 + ((long) i24);
                if (zzedVar3 == null) {
                    i18 = 1;
                } else {
                    i18 = 0;
                }
                iArrCopyOf2[i5] = i18;
                iZzp5 = i16;
                if (i5 == iZzp5) {
                    iArrCopyOf2[i5] = 1;
                    i19 = -1;
                    iZzp3--;
                    if (iZzp3 > 0) {
                        zzedVar3.getClass();
                        iZzp5 = zzedVar3.zzp() - 1;
                    }
                } else {
                    i19 = -1;
                }
                long[] jArr5 = jArrCopyOf2;
                int[] iArr7 = iArrCopyOf2;
                j4 += (long) iZzp8;
                iZzp7 += i19;
                if (iZzp7 != 0) {
                    if (i3 > 0) {
                        i3--;
                        iZzp7 = zzedVar2.zzp();
                        iZzp8 = zzedVar2.zzg();
                    } else {
                        iZzp7 = 0;
                    }
                }
                long j7 = j6 + ((long) iArrCopyOf[i5]);
                i5++;
                i4 = i17 + i19;
                iZzg = i24;
                jArrCopyOf = jArr4;
                iZzb = i15;
                iZzp2 = iZzp5;
                zzedVar4 = zzedVar5;
                j3 = j7;
                jArrCopyOf2 = jArr5;
                iArrCopyOf2 = iArr7;
            }
            long j8 = j4 + ((long) iZzg);
            if (zzedVar4 != 0) {
                z3 = true;
                break;
            }
            while (true) {
                if (iZzp > 0) {
                    z3 = true;
                    break;
                }
                if (zzedVar4.zzp() != 0) {
                    z3 = false;
                    break;
                }
                zzedVar4.zzg();
                iZzp--;
            }
            if (iZzp3 == 0) {
                if (iZzp7 != 0) {
                    zzajeVar = zzajeVar;
                    i8 = i7;
                    jArrCopyOf = jArrCopyOf;
                    i10 = i3;
                    i11 = iZzp4;
                    i9 = 0;
                } else if (i7 == 0) {
                    if (i3 == 0) {
                        i9 = 0;
                        iZzp7 = 0;
                        i8 = 0;
                        i10 = i3;
                    } else if (iZzp4 == 0) {
                        i9 = 0;
                        iZzp7 = 0;
                        i8 = 0;
                        i10 = 0;
                    } else if (z3) {
                        zzajeVar = zzajeVar;
                        jArrCopyOf = jArrCopyOf;
                    } else {
                        i9 = 0;
                        z3 = false;
                        iZzp7 = 0;
                        i8 = 0;
                        i10 = 0;
                        i11 = 0;
                        zzajeVar = zzajeVar;
                        jArrCopyOf = jArrCopyOf;
                    }
                    i11 = iZzp4;
                } else {
                    iZzp7 = 0;
                    zzajeVar = zzajeVar;
                    i8 = i7;
                    jArrCopyOf = jArrCopyOf;
                    i10 = i3;
                    i11 = iZzp4;
                    i9 = 0;
                }
                jArr = jArrCopyOf;
                i12 = iZzb;
                j5 = j8;
                iArr = iArrCopyOf;
                jArr2 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
                i13 = i6;
            } else {
                i8 = i7;
                jArrCopyOf = jArrCopyOf;
                i9 = iZzp3;
                i10 = i3;
                i11 = iZzp4;
                zzajeVar = zzajeVar;
            }
            int i25 = zzajeVar.zza;
            StringBuilder sb = new StringBuilder();
            sb.append("Inconsistent stbl box for track ");
            sb.append(i25);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i9);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(iZzp7);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i8);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i10);
            sb.append(", remainingSamplesAtTimestampOffset ");
            sb.append(i11);
            if (true != z3) {
                str = ", ctts invalid";
            } else {
                str = "";
            }
            sb.append(str);
            zzdt.zzf("BoxParsers", sb.toString());
            jArr = jArrCopyOf;
            i12 = iZzb;
            j5 = j8;
            iArr = iArrCopyOf;
            jArr2 = jArrCopyOf2;
            iArr2 = iArrCopyOf2;
            i13 = i6;
        } else if (iZzp == 0 && iZzp3 == 0) {
            int i26 = zzaidVar.zza;
            long[] jArr6 = new long[i26];
            int[] iArr8 = new int[i26];
            while (zzaidVar.zza()) {
                int i27 = zzaidVar.zzb;
                jArr6[i27] = zzaidVar.zzd;
                iArr8[i27] = zzaidVar.zzc;
            }
            long j9 = iZzp8;
            int i28 = Segment.SIZE / iZza;
            int i29 = 0;
            for (int i30 = 0; i30 < i26; i30++) {
                int i31 = iArr8[i30];
                int i32 = zzen.zza;
                i29 += ((i31 + i28) - 1) / i28;
            }
            long[] jArr7 = new long[i29];
            int[] iArr9 = new int[i29];
            long[] jArr8 = new long[i29];
            int[] iArr10 = new int[i29];
            int i33 = 0;
            int i34 = 0;
            int iMax = 0;
            int i35 = 0;
            while (i33 < i26) {
                int i36 = iArr8[i33];
                long j10 = jArr6[i33];
                int i37 = i36;
                while (i37 > 0) {
                    int iMin = Math.min(i28, i37);
                    jArr7[i35] = j10;
                    int i38 = i26;
                    int i39 = iZza * iMin;
                    iArr9[i35] = i39;
                    iMax = Math.max(iMax, i39);
                    jArr8[i35] = ((long) i34) * j9;
                    iArr10[i35] = 1;
                    j10 += (long) iArr9[i35];
                    i34 += iMin;
                    i37 -= iMin;
                    i35++;
                    i26 = i38;
                    jArr6 = jArr6;
                }
                i33++;
                i26 = i26;
            }
            i12 = iZzb;
            jArr = jArr7;
            j5 = j9 * ((long) i34);
            iArr2 = iArr10;
            iArr = iArr9;
            jArr2 = jArr8;
            i13 = iMax;
            zzajeVar = zzajeVar;
        } else {
            iZzp6 = 0;
            jArrCopyOf = new long[iZzb];
            iArrCopyOf = new int[iZzb];
            jArrCopyOf2 = new long[iZzb];
            iArrCopyOf2 = new int[iZzb];
            i3 = iZzp6;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            iZzg = 0;
            iZzp4 = 0;
            j3 = 0;
            j4 = 0;
            while (true) {
                if (i5 < iZzb) {
                    i7 = i4;
                    break;
                }
                j6 = j3;
                zZza = true;
                i14 = i4;
                while (true) {
                    if (i14 == 0) {
                        i15 = iZzb;
                        i16 = iZzp2;
                        i17 = i14;
                        break;
                    }
                    zZza = zzaidVar.zza();
                    i15 = iZzb;
                    i16 = iZzp2;
                    if (zZza) {
                        i17 = 0;
                        break;
                    }
                    j6 = zzaidVar.zzd;
                    i14 = zzaidVar.zzc;
                    iZzb = i15;
                    iZzp2 = i16;
                }
                if (!zZza) {
                    zzdt.zzf("BoxParsers", "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i5);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i5);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i5);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i5);
                    iZzb = i5;
                    i7 = i14;
                    break;
                }
                if (zzedVar4 != null) {
                    while (iZzp4 == 0) {
                        if (iZzp > 0) {
                            iZzp4 = 0;
                            break;
                        }
                        iZzp--;
                        iZzp4 = zzedVar4.zzp();
                        iZzg = zzedVar4.zzg();
                    }
                    iZzp4--;
                }
                int i210 = iZzg;
                jArrCopyOf[i5] = j6;
                iZzc = zzaikVar.zzc();
                iArrCopyOf[i5] = iZzc;
                zzed zzedVar6 = zzedVar4;
                long[] jArr9 = jArrCopyOf;
                if (iZzc > i6) {
                    i6 = iZzc;
                }
                jArrCopyOf2[i5] = j4 + ((long) i210);
                if (zzedVar3 == null) {
                    i18 = 1;
                } else {
                    i18 = 0;
                }
                iArrCopyOf2[i5] = i18;
                iZzp5 = i16;
                if (i5 == iZzp5) {
                    iArrCopyOf2[i5] = 1;
                    i19 = -1;
                    iZzp3--;
                    if (iZzp3 > 0) {
                        zzedVar3.getClass();
                        iZzp5 = zzedVar3.zzp() - 1;
                    }
                } else {
                    i19 = -1;
                }
                long[] jArr10 = jArrCopyOf2;
                int[] iArr11 = iArrCopyOf2;
                j4 += (long) iZzp8;
                iZzp7 += i19;
                if (iZzp7 != 0) {
                    if (i3 > 0) {
                        i3--;
                        iZzp7 = zzedVar2.zzp();
                        iZzp8 = zzedVar2.zzg();
                    } else {
                        iZzp7 = 0;
                    }
                }
                long j11 = j6 + ((long) iArrCopyOf[i5]);
                i5++;
                i4 = i17 + i19;
                iZzg = i210;
                jArrCopyOf = jArr9;
                iZzb = i15;
                iZzp2 = iZzp5;
                zzedVar4 = zzedVar6;
                j3 = j11;
                jArrCopyOf2 = jArr10;
                iArrCopyOf2 = iArr11;
            }
            long j12 = j4 + ((long) iZzg);
            if (zzedVar4 != 0) {
                z3 = true;
                break;
            }
            while (true) {
                if (iZzp > 0) {
                    z3 = true;
                    break;
                }
                if (zzedVar4.zzp() != 0) {
                    z3 = false;
                    break;
                }
                zzedVar4.zzg();
                iZzp--;
            }
            if (iZzp3 == 0) {
                if (iZzp7 != 0) {
                    zzajeVar = zzajeVar;
                    i8 = i7;
                    jArrCopyOf = jArrCopyOf;
                    i10 = i3;
                    i11 = iZzp4;
                    i9 = 0;
                } else if (i7 == 0) {
                    if (i3 == 0) {
                        i9 = 0;
                        iZzp7 = 0;
                        i8 = 0;
                        i10 = i3;
                    } else if (iZzp4 == 0) {
                        i9 = 0;
                        iZzp7 = 0;
                        i8 = 0;
                        i10 = 0;
                    } else if (z3) {
                        i9 = 0;
                        z3 = false;
                        iZzp7 = 0;
                        i8 = 0;
                        i10 = 0;
                        i11 = 0;
                        zzajeVar = zzajeVar;
                        jArrCopyOf = jArrCopyOf;
                    } else {
                        zzajeVar = zzajeVar;
                        jArrCopyOf = jArrCopyOf;
                    }
                    i11 = iZzp4;
                } else {
                    iZzp7 = 0;
                    zzajeVar = zzajeVar;
                    i8 = i7;
                    jArrCopyOf = jArrCopyOf;
                    i10 = i3;
                    i11 = iZzp4;
                    i9 = 0;
                }
                jArr = jArrCopyOf;
                i12 = iZzb;
                j5 = j12;
                iArr = iArrCopyOf;
                jArr2 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
                i13 = i6;
            } else {
                i8 = i7;
                jArrCopyOf = jArrCopyOf;
                i9 = iZzp3;
                i10 = i3;
                i11 = iZzp4;
                zzajeVar = zzajeVar;
            }
            int i211 = zzajeVar.zza;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Inconsistent stbl box for track ");
            sb2.append(i211);
            sb2.append(": remainingSynchronizationSamples ");
            sb2.append(i9);
            sb2.append(", remainingSamplesAtTimestampDelta ");
            sb2.append(iZzp7);
            sb2.append(", remainingSamplesInChunk ");
            sb2.append(i8);
            sb2.append(", remainingTimestampDeltaChanges ");
            sb2.append(i10);
            sb2.append(", remainingSamplesAtTimestampOffset ");
            sb2.append(i11);
            if (true != z3) {
                str = ", ctts invalid";
            } else {
                str = "";
            }
            sb2.append(str);
            zzdt.zzf("BoxParsers", sb2.toString());
            jArr = jArrCopyOf;
            i12 = iZzb;
            j5 = j12;
            iArr = iArrCopyOf;
            jArr2 = jArrCopyOf2;
            iArr2 = iArrCopyOf2;
            i13 = i6;
        }
        long j13 = zzajeVar.zzc;
        RoundingMode roundingMode = RoundingMode.FLOOR;
        long jZzu = zzen.zzu(j5, 1000000L, j13, roundingMode);
        long[] jArr11 = zzajeVar.zzh;
        if (jArr11 == null) {
            zzen.zzF(jArr2, 1000000L, zzajeVar.zzc);
            return new zzajh(zzajeVar, jArr, iArr, i13, jArr2, iArr2, jZzu);
        }
        if (jArr11.length == 1 && zzajeVar.zzb == 1 && (length = jArr2.length) >= 2) {
            long[] jArr12 = zzajeVar.zzi;
            jArr12.getClass();
            long j14 = jArr12[0];
            long jZzu2 = j14 + zzen.zzu(jArr11[0], zzajeVar.zzc, zzajeVar.zzd, roundingMode);
            int i40 = (-1) + length;
            int iMax2 = Math.max(0, Math.min(4, i40));
            int iMax3 = Math.max(0, Math.min(length - 4, i40));
            long j15 = jArr2[0];
            if (j15 > j14 || j14 >= jArr2[iMax2] || jArr2[iMax3] >= jZzu2 || jZzu2 > j5) {
                iArr3 = iArr;
                i20 = i13;
                jArr3 = jArr2;
                iArr4 = iArr2;
            } else {
                iArr3 = iArr;
                i20 = i13;
                long jZzu3 = zzen.zzu(j14 - j15, zzajeVar.zzf.zzD, zzajeVar.zzc, roundingMode);
                long[] jArr13 = jArr2;
                iArr4 = iArr2;
                long jZzu4 = zzen.zzu(j5 - jZzu2, zzajeVar.zzf.zzD, zzajeVar.zzc, roundingMode);
                if (jZzu3 != 0) {
                    if (jZzu3 <= 2147483647L && jZzu4 <= 2147483647L) {
                        zzadfVar.zza = (int) jZzu3;
                        zzadfVar.zzb = (int) jZzu4;
                        zzen.zzF(jArr13, 1000000L, zzajeVar.zzc);
                        return new zzajh(zzajeVar, jArr, iArr3, i20, jArr13, iArr4, zzen.zzu(zzajeVar.zzh[0], 1000000L, zzajeVar.zzd, roundingMode));
                    }
                } else if (jZzu4 != 0) {
                    jZzu3 = 0;
                    if (jZzu3 <= 2147483647L) {
                        zzadfVar.zza = (int) jZzu3;
                        zzadfVar.zzb = (int) jZzu4;
                        zzen.zzF(jArr13, 1000000L, zzajeVar.zzc);
                        return new zzajh(zzajeVar, jArr, iArr3, i20, jArr13, iArr4, zzen.zzu(zzajeVar.zzh[0], 1000000L, zzajeVar.zzd, roundingMode));
                    }
                }
                jArr3 = jArr13;
            }
        } else {
            iArr3 = iArr;
            i20 = i13;
            jArr3 = jArr2;
            iArr4 = iArr2;
        }
        long[] jArr14 = zzajeVar.zzh;
        int length2 = jArr14.length;
        if (length2 == 1) {
            if (jArr14[0] == 0) {
                long[] jArr15 = zzajeVar.zzi;
                jArr15.getClass();
                long j16 = jArr15[0];
                for (int i41 = 0; i41 < jArr3.length; i41++) {
                    jArr3[i41] = zzen.zzu(jArr3[i41] - j16, 1000000L, zzajeVar.zzc, RoundingMode.FLOOR);
                }
                return new zzajh(zzajeVar, jArr, iArr3, i20, jArr3, iArr4, zzen.zzu(j5 - j16, 1000000L, zzajeVar.zzc, RoundingMode.FLOOR));
            }
            length2 = 1;
        }
        boolean z5 = zzajeVar.zzb == 1;
        long[] jArr16 = zzajeVar.zzi;
        int[] iArr12 = new int[length2];
        int[] iArr13 = new int[length2];
        jArr16.getClass();
        int i42 = 0;
        boolean z6 = false;
        int i43 = 0;
        int i44 = 0;
        while (true) {
            long[] jArr17 = zzajeVar.zzh;
            if (i44 >= jArr17.length) {
                break;
            }
            long j17 = jArr16[i44];
            if (j17 != -1) {
                boolean z7 = z6;
                int i45 = i43;
                long jZzu5 = zzen.zzu(jArr17[i44], zzajeVar.zzc, zzajeVar.zzd, RoundingMode.FLOOR);
                int i46 = 1;
                iArr12[i44] = zzen.zzd(jArr3, j17, true, true);
                iArr13[i44] = zzen.zza(jArr3, j17 + jZzu5, z5, false);
                while (true) {
                    i22 = iArr12[i44];
                    i23 = iArr13[i44];
                    if (i22 >= i23 || (iArr4[i22] & i46) != 0) {
                        break;
                    }
                    iArr12[i44] = i22 + i46;
                    i46 = 1;
                }
                i42 += i23 - i22;
                z4 = z7 | (i45 != i22);
                i21 = i23;
            } else {
                i21 = i43;
                z4 = z6;
            }
            i44++;
            z6 = z4;
            i43 = i21;
            i20 = i20;
        }
        boolean z8 = z6;
        int i47 = i20;
        int i48 = 0;
        boolean z9 = z8 | (i42 != i12);
        long[] jArr18 = z9 ? new long[i42] : jArr;
        int[] iArr14 = z9 ? new int[i42] : iArr3;
        if (true == z9) {
            i47 = 0;
        }
        int[] iArr15 = z9 ? new int[i42] : iArr4;
        long[] jArr19 = new long[i42];
        int i49 = 0;
        long j18 = 0;
        while (i48 < zzajeVar.zzh.length) {
            long j19 = zzajeVar.zzi[i48];
            int i50 = iArr12[i48];
            int i51 = iArr13[i48];
            if (z9) {
                int i52 = i51 - i50;
                System.arraycopy(jArr, i50, jArr18, i49, i52);
                iArr6 = iArr3;
                System.arraycopy(iArr6, i50, iArr14, i49, i52);
                iArr5 = iArr4;
                System.arraycopy(iArr5, i50, iArr15, i49, i52);
            } else {
                iArr5 = iArr4;
                iArr6 = iArr3;
            }
            int i53 = i47;
            while (i50 < i51) {
                long[] jArr20 = jArr18;
                int[] iArr16 = iArr5;
                long j20 = zzajeVar.zzd;
                RoundingMode roundingMode2 = RoundingMode.FLOOR;
                long jZzu6 = zzen.zzu(j18, 1000000L, j20, roundingMode2);
                long[] jArr21 = jArr3;
                long j21 = j18;
                long jZzu7 = zzen.zzu(jArr3[i50] - j19, 1000000L, zzajeVar.zzc, roundingMode2);
                int i54 = i51;
                if (zzajeVar.zzb != 1) {
                    jZzu7 = Math.max(0L, jZzu7);
                }
                jArr19[i49] = jZzu6 + jZzu7;
                if (z9 && iArr14[i49] > i53) {
                    i53 = iArr6[i50];
                }
                i49++;
                i50++;
                j18 = j21;
                jArr18 = jArr20;
                i51 = i54;
                jArr3 = jArr21;
                iArr5 = iArr16;
            }
            int[] iArr17 = iArr5;
            long j22 = j18 + zzajeVar.zzh[i48];
            i48++;
            iArr3 = iArr6;
            i47 = i53;
            j18 = j22;
            jArr18 = jArr18;
            iArr13 = iArr13;
            jArr3 = jArr3;
            jArr = jArr;
            iArr12 = iArr12;
            iArr4 = iArr17;
        }
        return new zzajh(zzajeVar, jArr18, iArr14, i47, jArr19, iArr15, zzen.zzu(j18, 1000000L, zzajeVar.zzd, RoundingMode.FLOOR));
    }

    /* JADX WARN: Code duplicated, block: B:429:0x0940 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:430:0x0942  */
    /* JADX WARN: Code duplicated, block: B:431:0x0945  */
    /* JADX WARN: Code duplicated, block: B:475:0x0a3b  */
    /* JADX WARN: Code duplicated, block: B:476:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:479:0x0a4b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:480:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:481:0x0a51  */
    /* JADX WARN: Code duplicated, block: B:483:0x0a54  */
    /* JADX WARN: Code duplicated, block: B:486:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:489:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:491:0x0a73  */
    /* JADX WARN: Code duplicated, block: B:493:0x0a76 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:494:0x0a78 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:495:0x0a7a  */
    /* JADX WARN: Code duplicated, block: B:497:0x0a81  */
    /* JADX WARN: Code duplicated, block: B:498:0x0a83  */
    /* JADX WARN: Code duplicated, block: B:503:0x0a94  */
    /* JADX WARN: Code duplicated, block: B:504:0x0a96  */
    /* JADX WARN: Code duplicated, block: B:60:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:638:0x0e5c  */
    /* JADX WARN: Code duplicated, block: B:639:0x0e60  */
    /* JADX WARN: Code duplicated, block: B:63:0x0149  */
    /* JADX WARN: Code duplicated, block: B:642:0x0e93  */
    /* JADX WARN: Code duplicated, block: B:644:0x0ebe  */
    /* JADX WARN: Code duplicated, block: B:66:0x0150  */
    /* JADX WARN: Code duplicated, block: B:67:0x0152  */
    /* JADX WARN: Code duplicated, block: B:68:0x0154  */
    /* JADX WARN: Code duplicated, block: B:74:0x0162  */
    /* JADX WARN: Instruction removed from duplicated block: B:486:0x0a5c, please report this as an issue */
    public static List zzf(zzes zzesVar, zzadf zzadfVar, long j3, @Nullable zzw zzwVar, boolean z2, boolean z3, zzfwh zzfwhVar) throws zzbh {
        int i3;
        long jZzu;
        int i4;
        int i5;
        ArrayList arrayList;
        int i6;
        long[] jArr;
        long[] jArr2;
        zzaje zzajeVar;
        Pair pairCreate;
        int i7;
        zzed zzedVar;
        zzw zzwVar2;
        int i8;
        String str;
        int i9;
        int i10;
        int i11;
        String str2;
        zzaii zzaiiVar;
        zzfm zzfmVar;
        boolean z4;
        int i12;
        int i13;
        int i14;
        boolean zZzp;
        boolean z5;
        zzm zzmVarZzg;
        int iZzd;
        int iZzd2;
        int iZzd3;
        int i15;
        int i16;
        int iZzd4;
        int i17;
        int i18;
        boolean z6;
        int i19;
        String str3;
        boolean z7;
        boolean z8;
        boolean z9;
        zzw zzwVarZzb;
        int iIntValue;
        String str4;
        long j4;
        zzfzo zzfzoVarZzo;
        zzaje zzajeVar2;
        ArrayList arrayList2;
        int i20 = 1835297121;
        int i21 = 16;
        int i22 = 4;
        int i23 = 8;
        int i24 = 1;
        ArrayList arrayList3 = new ArrayList();
        int i25 = 0;
        while (i25 < zzesVar.zzc.size()) {
            zzes zzesVar2 = (zzes) zzesVar.zzc.get(i25);
            if (zzesVar2.zzd != 1953653099) {
                arrayList2 = arrayList3;
                i6 = i25;
            } else {
                zzet zzetVarZzb = zzesVar.zzb(1836476516);
                zzetVarZzb.getClass();
                zzes zzesVarZza = zzesVar2.zza(i20);
                zzesVarZza.getClass();
                zzet zzetVarZzb2 = zzesVarZza.zzb(1751411826);
                zzetVarZzb2.getClass();
                int iZzi = zzi(zzetVarZzb2.zza);
                if (iZzi == 1936684398) {
                    i3 = 1;
                } else if (iZzi == 1986618469) {
                    i3 = 2;
                } else if (iZzi == 1952807028 || iZzi == 1935832172 || iZzi == 1937072756 || iZzi == 1668047728) {
                    i3 = 3;
                } else {
                    i3 = iZzi == 1835365473 ? 5 : -1;
                }
                if (i3 == -1) {
                    arrayList = arrayList3;
                    i6 = i25;
                    zzajeVar = null;
                } else {
                    zzet zzetVarZzb3 = zzesVar2.zzb(1953196132);
                    zzetVarZzb3.getClass();
                    zzed zzedVar2 = zzetVarZzb3.zza;
                    zzedVar2.zzL(i23);
                    int iZza = zza(zzedVar2.zzg());
                    if (iZza != 0) {
                        i23 = 16;
                    }
                    zzedVar2.zzM(i23);
                    int iZzg = zzedVar2.zzg();
                    zzedVar2.zzM(i22);
                    int iZzd5 = zzedVar2.zzd();
                    int i26 = 0;
                    while (true) {
                        int i27 = iZza == 0 ? 4 : 8;
                        if (i26 >= i27) {
                            zzedVar2.zzM(i27);
                        } else {
                            if (zzedVar2.zzN()[iZzd5 + i26] != -1) {
                                jZzu = iZza == 0 ? zzedVar2.zzu() : zzedVar2.zzw();
                                if (jZzu != 0) {
                                    break;
                                }
                                break;
                            }
                            i26 += i24;
                        }
                        jZzu = -9223372036854775807L;
                        break;
                    }
                    zzedVar2.zzM(i21);
                    int iZzg2 = zzedVar2.zzg();
                    int iZzg3 = zzedVar2.zzg();
                    zzedVar2.zzM(i22);
                    int iZzg4 = zzedVar2.zzg();
                    int iZzg5 = zzedVar2.zzg();
                    int i28 = 65536;
                    if (iZzg2 != 0) {
                        if (iZzg2 == 0) {
                            if (iZzg3 == -65536) {
                                if (iZzg4 == 65536) {
                                    i28 = iZzg4;
                                } else if (iZzg5 == 0) {
                                    i5 = 270;
                                }
                                iZzg3 = -65536;
                            } else {
                                i28 = iZzg4;
                            }
                            i4 = 0;
                        } else {
                            i28 = iZzg4;
                            i4 = iZzg2;
                        }
                        if (i4 != -65536 && iZzg3 == 0 && i28 == 0 && iZzg5 == -65536) {
                            i5 = 180;
                        } else {
                            i5 = 0;
                        }
                    } else {
                        if (iZzg3 == 65536) {
                            if (iZzg4 != -65536) {
                                iZzg3 = 65536;
                            } else if (iZzg5 == 0) {
                                i5 = 90;
                            } else {
                                iZzg3 = 65536;
                                iZzg4 = -65536;
                            }
                        }
                        iZzg2 = 0;
                        if (iZzg2 == 0) {
                            if (iZzg3 == -65536) {
                                if (iZzg4 == 65536) {
                                    i28 = iZzg4;
                                } else if (iZzg5 == 0) {
                                    i5 = 270;
                                }
                                iZzg3 = -65536;
                            } else {
                                i28 = iZzg4;
                            }
                            i4 = 0;
                        } else {
                            i28 = iZzg4;
                            i4 = iZzg2;
                        }
                        if (i4 != -65536) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                        }
                    }
                    zzail zzailVar = new zzail(iZzg, jZzu, i5);
                    long j5 = j3 == C16907C.TIME_UNSET ? zzailVar.zzb : j3;
                    long j6 = zzd(zzetVarZzb.zza).zzc;
                    long jZzu2 = j5 == C16907C.TIME_UNSET ? -9223372036854775807L : zzen.zzu(j5, 1000000L, j6, RoundingMode.FLOOR);
                    zzes zzesVarZza2 = zzesVarZza.zza(1835626086);
                    zzesVarZza2.getClass();
                    zzes zzesVarZza3 = zzesVarZza2.zza(1937007212);
                    zzesVarZza3.getClass();
                    zzet zzetVarZzb4 = zzesVarZza.zzb(1835296868);
                    zzetVarZzb4.getClass();
                    zzed zzedVar3 = zzetVarZzb4.zza;
                    zzedVar3.zzL(8);
                    int iZza2 = zza(zzedVar3.zzg());
                    zzedVar3.zzM(iZza2 == 0 ? 8 : 16);
                    int i29 = iZza2 == 0 ? 4 : 8;
                    long jZzu3 = zzedVar3.zzu();
                    zzedVar3.zzM(i29);
                    int iZzq = zzedVar3.zzq();
                    StringBuilder sb = new StringBuilder();
                    sb.append((char) (((iZzq >> 10) & 31) + 96));
                    sb.append((char) (((iZzq >> 5) & 31) + 96));
                    sb.append((char) ((iZzq & 31) + 96));
                    Pair pairCreate2 = Pair.create(Long.valueOf(jZzu3), sb.toString());
                    zzet zzetVarZzb5 = zzesVarZza3.zzb(1937011556);
                    if (zzetVarZzb5 == null) {
                        throw zzbh.zza("Malformed sample table (stbl) missing sample description (stsd)", null);
                    }
                    int i30 = zzailVar.zza;
                    int i31 = zzailVar.zzc;
                    String str5 = (String) pairCreate2.second;
                    zzed zzedVar4 = zzetVarZzb5.zza;
                    zzedVar4.zzL(12);
                    int iZzg6 = zzedVar4.zzg();
                    zzaii zzaiiVar2 = new zzaii(iZzg6);
                    int i32 = 0;
                    while (i32 < iZzg6) {
                        int i33 = iZzg6;
                        int iZzd6 = zzedVar4.zzd();
                        Pair pair = pairCreate2;
                        int iZzg7 = zzedVar4.zzg();
                        String str6 = "childAtomSize must be positive";
                        zzacv.zzb(iZzg7 > 0, "childAtomSize must be positive");
                        int iZzg8 = zzedVar4.zzg();
                        zzes zzesVar3 = zzesVar2;
                        if (iZzg8 == 1635148593 || iZzg8 == 1635148595 || iZzg8 == 1701733238) {
                            i7 = i25;
                        } else {
                            i7 = i25;
                            if (iZzg8 == 1831958048 || iZzg8 == 1836070006 || iZzg8 == 1752589105 || iZzg8 == 1751479857 || iZzg8 == 1932670515 || iZzg8 == 1211250227 || iZzg8 == 1987063864 || iZzg8 == 1987063865 || iZzg8 == 1635135537 || iZzg8 == 1685479798 || iZzg8 == 1685479729 || iZzg8 == 1685481573 || iZzg8 == 1685481521) {
                                i7 = i7;
                            } else if (iZzg8 == 1836069985 || iZzg8 == 1701733217 || iZzg8 == 1633889587 || iZzg8 == 1700998451 || iZzg8 == 1633889588 || iZzg8 == 1835823201 || iZzg8 == 1685353315 || iZzg8 == 1685353317 || iZzg8 == 1685353320 || iZzg8 == 1685353324 || iZzg8 == 1685353336 || iZzg8 == 1935764850 || iZzg8 == 1935767394 || iZzg8 == 1819304813 || iZzg8 == 1936684916 || iZzg8 == 1953984371 || iZzg8 == 778924082 || iZzg8 == 778924083 || iZzg8 == 1835557169 || iZzg8 == 1835560241 || iZzg8 == 1634492771 || iZzg8 == 1634492791 || iZzg8 == 1970037111 || iZzg8 == 1332770163 || iZzg8 == 1716281667 || iZzg8 == 1767992678) {
                                zzed zzedVar5 = zzedVar4;
                                str5 = str5;
                                zzedVar = zzedVar5;
                                zzn(zzedVar5, iZzg8, iZzd6, iZzg7, i30, str5, z3, zzwVar, zzaiiVar2, i32);
                                i10 = i31;
                                i9 = i30;
                            } else if (iZzg8 == 1414810956 || iZzg8 == 1954034535 || iZzg8 == 2004251764 || iZzg8 == 1937010800 || iZzg8 == 1664495672) {
                                zzedVar4.zzL(iZzd6 + 16);
                                if (iZzg8 == 1414810956) {
                                    str4 = MimeTypes.APPLICATION_TTML;
                                } else {
                                    if (iZzg8 == 1954034535) {
                                        int i34 = iZzg7 - 16;
                                        byte[] bArr = new byte[i34];
                                        zzedVar4.zzH(bArr, 0, i34);
                                        j4 = Long.MAX_VALUE;
                                        zzfzoVarZzo = zzfzo.zzo(bArr);
                                        str4 = MimeTypes.APPLICATION_TX3G;
                                    } else if (iZzg8 == 2004251764) {
                                        str4 = MimeTypes.APPLICATION_MP4VTT;
                                    } else if (iZzg8 == 1937010800) {
                                        str4 = MimeTypes.APPLICATION_TTML;
                                        j4 = 0;
                                        zzfzoVarZzo = null;
                                    } else {
                                        zzaiiVar2.zzd = 1;
                                        str4 = MimeTypes.APPLICATION_MP4CEA608;
                                    }
                                    zzab zzabVar = new zzab();
                                    zzabVar.zzK(i30);
                                    zzabVar.zzZ(str4);
                                    zzabVar.zzP(str5);
                                    zzabVar.zzad(j4);
                                    zzabVar.zzM(zzfzoVarZzo);
                                    zzaiiVar2.zzb = zzabVar.zzaf();
                                    iZzd6 = iZzd6;
                                    str5 = str5;
                                    arrayList3 = arrayList3;
                                    i9 = i30;
                                    i3 = i3;
                                    zzailVar = zzailVar;
                                    zzaiiVar2 = zzaiiVar2;
                                    i32 = i32;
                                    iZzg7 = iZzg7;
                                    i7 = i7;
                                    zzesVar3 = zzesVar3;
                                    zzedVar = zzedVar4;
                                    i10 = i31;
                                }
                                j4 = Long.MAX_VALUE;
                                zzfzoVarZzo = null;
                                zzab zzabVar2 = new zzab();
                                zzabVar2.zzK(i30);
                                zzabVar2.zzZ(str4);
                                zzabVar2.zzP(str5);
                                zzabVar2.zzad(j4);
                                zzabVar2.zzM(zzfzoVarZzo);
                                zzaiiVar2.zzb = zzabVar2.zzaf();
                                iZzd6 = iZzd6;
                                str5 = str5;
                                arrayList3 = arrayList3;
                                i9 = i30;
                                i3 = i3;
                                zzailVar = zzailVar;
                                zzaiiVar2 = zzaiiVar2;
                                i32 = i32;
                                iZzg7 = iZzg7;
                                i7 = i7;
                                zzesVar3 = zzesVar3;
                                zzedVar = zzedVar4;
                                i10 = i31;
                            } else {
                                if (iZzg8 == 1835365492) {
                                    zzedVar4.zzL(iZzd6 + 16);
                                    zzedVar4.zzy((char) 0);
                                    String strZzy = zzedVar4.zzy((char) 0);
                                    if (strZzy != null) {
                                        zzab zzabVar3 = new zzab();
                                        zzabVar3.zzK(i30);
                                        zzabVar3.zzZ(strZzy);
                                        zzaiiVar2.zzb = zzabVar3.zzaf();
                                    }
                                } else if (iZzg8 == 1667329389) {
                                    zzab zzabVar4 = new zzab();
                                    zzabVar4.zzK(i30);
                                    zzabVar4.zzZ(MimeTypes.APPLICATION_CAMERA_MOTION);
                                    zzaiiVar2.zzb = zzabVar4.zzaf();
                                }
                                str5 = str5;
                                i9 = i30;
                                zzedVar = zzedVar4;
                                i10 = i31;
                            }
                            zzedVar.zzL(iZzd6 + iZzg7);
                            i32++;
                            zzwVar = zzwVar;
                            i31 = i10;
                            zzaiiVar2 = zzaiiVar2;
                            zzedVar4 = zzedVar;
                            i3 = i3;
                            i25 = i7;
                            iZzg6 = i33;
                            zzailVar = zzailVar;
                            pairCreate2 = pair;
                            zzesVar2 = zzesVar3;
                            arrayList3 = arrayList3;
                            i30 = i9;
                            str5 = str5;
                        }
                        zzesVar3 = zzesVar3;
                        zzedVar = zzedVar4;
                        zzedVar.zzL(iZzd6 + 16);
                        zzedVar.zzM(16);
                        int iZzq2 = zzedVar.zzq();
                        int iZzq3 = zzedVar.zzq();
                        zzedVar.zzM(50);
                        int iZzd7 = zzedVar.zzd();
                        if (iZzg8 == 1701733238) {
                            Pair pairZzj = zzj(zzedVar, iZzd6, iZzg7);
                            if (pairZzj != null) {
                                iIntValue = ((Integer) pairZzj.first).intValue();
                                zzwVarZzb = zzwVar == null ? null : zzwVar.zzb(((zzajf) pairZzj.second).zzb);
                                zzaiiVar2.zza[i32] = (zzajf) pairZzj.second;
                            } else {
                                zzwVarZzb = zzwVar;
                                iIntValue = 1701733238;
                            }
                            zzedVar.zzL(iZzd7);
                            zzwVar2 = zzwVarZzb;
                            iZzg8 = iIntValue;
                        } else {
                            zzwVar2 = zzwVar;
                        }
                        if (iZzg8 == 1831958048) {
                            i8 = iZzg8;
                            str = MimeTypes.VIDEO_MPEG;
                        } else if (iZzg8 == 1211250227) {
                            str = MimeTypes.VIDEO_H263;
                            i8 = 1211250227;
                        } else {
                            i8 = iZzg8;
                            str = null;
                        }
                        int i35 = i8;
                        zzw zzwVar3 = zzwVar2;
                        i32 = i32;
                        int i36 = 8;
                        int i37 = 8;
                        int i38 = -1;
                        int iZzb = -1;
                        int i39 = -1;
                        List listZzo = null;
                        ByteBuffer byteBufferZzm = null;
                        zzaie zzaieVar = null;
                        int i40 = -1;
                        byte[] bArrCopyOfRange = null;
                        String str7 = null;
                        boolean z10 = false;
                        float fZzp = 1.0f;
                        int i41 = iZzd7;
                        String str8 = str;
                        zzfm zzfmVar2 = null;
                        int i42 = -1;
                        while (i41 - iZzd6 < iZzg7) {
                            zzedVar.zzL(i41);
                            int iZzd8 = zzedVar.zzd();
                            int iZzg9 = zzedVar.zzg();
                            if (iZzg9 != 0) {
                                i11 = iZzg9;
                            } else {
                                if (zzedVar.zzd() - iZzd6 == iZzg7) {
                                    break;
                                }
                                i11 = 0;
                            }
                            zzacv.zzb(i11 > 0, str6);
                            int iZzg10 = zzedVar.zzg();
                            int i43 = iZzg7;
                            if (iZzg10 == 1635148611) {
                                int i44 = iZzd8 + 8;
                                zzacv.zzb(str8 == null, null);
                                zzedVar.zzL(i44);
                                zzabv zzabvVarZza = zzabv.zza(zzedVar);
                                List list = zzabvVarZza.zza;
                                zzaiiVar2.zzc = zzabvVarZza.zzb;
                                if (z10) {
                                    z9 = true;
                                } else {
                                    fZzp = zzabvVarZza.zzk;
                                    z9 = false;
                                }
                                String str9 = zzabvVarZza.zzl;
                                int i45 = zzabvVarZza.zzj;
                                int i46 = zzabvVarZza.zzg;
                                int i47 = zzabvVarZza.zzh;
                                int i48 = zzabvVarZza.zzi;
                                z10 = z9;
                                str7 = str9;
                                str2 = str6;
                                zzaiiVar = zzaiiVar2;
                                i37 = zzabvVarZza.zze;
                                str8 = "video/avc";
                                i35 = i35;
                                i36 = zzabvVarZza.zzf;
                                zzfmVar = zzfmVar2;
                                i40 = i45;
                                i38 = i47;
                                i42 = i46;
                                iZzb = i48;
                                listZzo = list;
                            } else if (iZzg10 == 1752589123) {
                                int i49 = iZzd8 + 8;
                                zzacv.zzb(str8 == null, null);
                                zzedVar.zzL(i49);
                                zzadg zzadgVarZza = zzadg.zza(zzedVar);
                                List list2 = zzadgVarZza.zza;
                                zzaiiVar2.zzc = zzadgVarZza.zzb;
                                if (z10) {
                                    z8 = true;
                                } else {
                                    fZzp = zzadgVarZza.zzi;
                                    z8 = false;
                                }
                                int i50 = zzadgVarZza.zzj;
                                String str10 = zzadgVarZza.zzk;
                                int i51 = zzadgVarZza.zzh;
                                if (i51 != -1) {
                                    i39 = i51;
                                }
                                int i52 = zzadgVarZza.zze;
                                int i53 = zzadgVarZza.zzf;
                                int i54 = zzadgVarZza.zzg;
                                int i55 = zzadgVarZza.zzc;
                                z10 = z8;
                                str7 = str10;
                                str2 = str6;
                                zzaiiVar = zzaiiVar2;
                                i36 = zzadgVarZza.zzd;
                                str8 = "video/hevc";
                                i35 = i35;
                                zzfmVar = zzadgVarZza.zzl;
                                i40 = i50;
                                i37 = i55;
                                listZzo = list2;
                                i42 = i52;
                                i38 = i53;
                                iZzb = i54;
                            } else {
                                if (iZzg10 == 1818785347) {
                                    int i56 = iZzd8 + 8;
                                    zzacv.zzb("video/hevc".equals(str8), "lhvC must follow hvcC atom");
                                    if (zzfmVar2 != null) {
                                        z7 = zzfmVar2.zza.size() >= 2;
                                    } else {
                                        z7 = false;
                                        zzfmVar2 = null;
                                    }
                                    zzacv.zzb(z7, "must have at least two layers");
                                    zzedVar.zzL(i56);
                                    zzfmVar2.getClass();
                                    zzadg zzadgVarZzb = zzadg.zzb(zzedVar, zzfmVar2);
                                    zzacv.zzb(zzaiiVar2.zzc == zzadgVarZzb.zzb, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                    int i57 = zzadgVarZzb.zze;
                                    if (i57 != -1) {
                                        zzacv.zzb(i42 == i57, "colorSpace must be the same for both views");
                                    }
                                    int i58 = zzadgVarZzb.zzf;
                                    if (i58 != -1) {
                                        zzacv.zzb(i38 == i58, "colorRange must be the same for both views");
                                    }
                                    int i59 = zzadgVarZzb.zzg;
                                    if (i59 != -1) {
                                        zzacv.zzb(iZzb == i59, "colorTransfer must be the same for both views");
                                    }
                                    zzacv.zzb(i37 == zzadgVarZzb.zzc, "bitdepthLuma must be the same for both views");
                                    zzacv.zzb(i36 == zzadgVarZzb.zzd, "bitdepthChroma must be the same for both views");
                                    if (listZzo != null) {
                                        zzfzl zzfzlVar = new zzfzl();
                                        zzfzlVar.zzh(listZzo);
                                        zzfzlVar.zzh(zzadgVarZzb.zza);
                                        listZzo = zzfzlVar.zzi();
                                    } else {
                                        zzacv.zzb(false, "initializationData must be already set from hvcC atom");
                                    }
                                    str7 = zzadgVarZzb.zzk;
                                    str8 = "video/mv-hevc";
                                    str2 = str6;
                                    zzaiiVar = zzaiiVar2;
                                } else {
                                    if (iZzg10 == 1986361461) {
                                        zzedVar.zzL(iZzd8 + 8);
                                        int iZzd9 = zzedVar.zzd();
                                        zzaiiVar = zzaiiVar2;
                                        zzaif zzaifVar = null;
                                        while (iZzd9 - iZzd8 < i11) {
                                            zzedVar.zzL(iZzd9);
                                            int iZzg11 = zzedVar.zzg();
                                            zzacv.zzb(iZzg11 > 0, str6);
                                            int i60 = i37;
                                            if (zzedVar.zzg() == 1702454643) {
                                                zzedVar.zzL(iZzd9 + 8);
                                                int iZzd10 = zzedVar.zzd();
                                                while (true) {
                                                    if (iZzd10 - iZzd9 >= iZzg11) {
                                                        i38 = i38;
                                                        str3 = str6;
                                                        zzaifVar = null;
                                                        break;
                                                    }
                                                    zzedVar.zzL(iZzd10);
                                                    int iZzg12 = zzedVar.zzg();
                                                    zzacv.zzb(iZzg12 > 0, str6);
                                                    str3 = str6;
                                                    if (zzedVar.zzg() == 1937011305) {
                                                        zzedVar.zzM(4);
                                                        int iZzm = zzedVar.zzm();
                                                        zzaifVar = new zzaif(new zzaih(1 == (iZzm & 1), (iZzm & 2) == 2, (iZzm & 8) == 8, (iZzm & 4) == 4));
                                                        break;
                                                    }
                                                    iZzd10 += iZzg12;
                                                    str6 = str3;
                                                }
                                            } else {
                                                i38 = i38;
                                                str3 = str6;
                                            }
                                            iZzd9 += iZzg11;
                                            i36 = i36;
                                            i37 = i60;
                                            str6 = str3;
                                            i38 = i38;
                                            listZzo = listZzo;
                                        }
                                        i36 = i36;
                                        i37 = i37;
                                        i38 = i38;
                                        str2 = str6;
                                        listZzo = listZzo;
                                        zzaim zzaimVar = zzaifVar == null ? null : new zzaim(zzaifVar);
                                        if (zzaimVar != null) {
                                            if (zzfmVar2 == null) {
                                                z6 = true;
                                                i19 = -1;
                                                zzfmVar2 = null;
                                            } else if (zzfmVar2.zza.size() >= 2) {
                                                zzacv.zzb(zzaimVar.zzb(), "both eye views must be marked as available");
                                                zzacv.zzb(!zzaimVar.zza.zza.zzc, "for MV-HEVC, eye_views_reversed must be set to false");
                                            } else {
                                                z6 = true;
                                                i19 = -1;
                                            }
                                            if (i39 == i19) {
                                                boolean z11 = zzaimVar.zza.zza.zzc;
                                                i35 = i35;
                                                i36 = i36;
                                                i37 = i37;
                                                i38 = i38;
                                                listZzo = listZzo;
                                                i39 = z6 != z11 ? 4 : 5;
                                            } else {
                                                i36 = i36;
                                                i37 = i37;
                                                i38 = i38;
                                                listZzo = listZzo;
                                            }
                                            zzfmVar = zzfmVar2;
                                        }
                                        i35 = i35;
                                        zzfmVar = zzfmVar2;
                                    } else {
                                        i36 = i36;
                                        i37 = i37;
                                        i38 = i38;
                                        str2 = str6;
                                        listZzo = listZzo;
                                        zzaiiVar = zzaiiVar2;
                                        if (iZzg10 == 1685480259 || iZzg10 == 1685485123) {
                                            i35 = i35;
                                            zzfmVar = zzfmVar2;
                                            zzacn zzacnVarZza = zzacn.zza(zzedVar);
                                            if (zzacnVarZza != null) {
                                                str7 = zzacnVarZza.zza;
                                                str8 = "video/dolby-vision";
                                            }
                                            i36 = i36;
                                            i37 = i37;
                                            i38 = i38;
                                            listZzo = listZzo;
                                        } else if (iZzg10 == 1987076931) {
                                            zzacv.zzb(str8 == null, null);
                                            zzedVar.zzL(iZzd8 + 12);
                                            byte bZzm = (byte) zzedVar.zzm();
                                            byte bZzm2 = (byte) zzedVar.zzm();
                                            int iZzm2 = zzedVar.zzm();
                                            int i61 = iZzm2 >> 4;
                                            int i62 = 7 & (iZzm2 >> 1);
                                            int i63 = i35;
                                            String str11 = i63 == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                                            if (str11.equals(MimeTypes.VIDEO_VP9)) {
                                                int i64 = zzdd.zza;
                                                i18 = 1;
                                                listZzo = zzfzo.zzo(new byte[]{1, 1, bZzm, 2, 1, bZzm2, 3, 1, (byte) i61, 4, 1, (byte) i62});
                                            } else {
                                                i18 = 1;
                                                listZzo = listZzo;
                                            }
                                            int i65 = iZzm2 & 1;
                                            int iZzm3 = zzedVar.zzm();
                                            int iZzm4 = zzedVar.zzm();
                                            int iZza3 = zzm.zza(iZzm3);
                                            zzfmVar = zzfmVar2;
                                            i35 = i63;
                                            i37 = i61;
                                            str8 = str11;
                                            i38 = i18 != i65 ? 2 : 1;
                                            i42 = iZza3;
                                            iZzb = zzm.zzb(iZzm4);
                                            i36 = i37;
                                        } else {
                                            int i66 = i35;
                                            if (iZzg10 == 1635135811) {
                                                int i67 = i11 - 8;
                                                byte[] bArr2 = new byte[i67];
                                                zzedVar.zzH(bArr2, 0, i67);
                                                zzfzo zzfzoVarZzo2 = zzfzo.zzo(bArr2);
                                                zzedVar.zzL(iZzd8 + 8);
                                                zzk zzkVar = new zzk();
                                                byte[] bArrZzN = zzedVar.zzN();
                                                zzec zzecVar = new zzec(bArrZzN, bArrZzN.length);
                                                zzecVar.zzl(zzedVar.zzd() * 8);
                                                zzecVar.zzo(1);
                                                int iZzd11 = zzecVar.zzd(3);
                                                zzecVar.zzn(6);
                                                boolean zZzp2 = zzecVar.zzp();
                                                boolean zZzp3 = zzecVar.zzp();
                                                if (iZzd11 != 2) {
                                                    if (iZzd11 <= 2) {
                                                        if (true != zZzp2) {
                                                            i12 = 8;
                                                        } else {
                                                            i12 = 10;
                                                        }
                                                        zzkVar.zzf(i12);
                                                        zzkVar.zza(i12);
                                                    }
                                                } else if (zZzp2) {
                                                    int i68 = true != zZzp3 ? 10 : 12;
                                                    zzkVar.zzf(i68);
                                                    zzkVar.zza(i68);
                                                } else {
                                                    zZzp2 = false;
                                                    iZzd11 = 2;
                                                    if (iZzd11 <= 2) {
                                                        if (true != zZzp2) {
                                                            i12 = 8;
                                                        } else {
                                                            i12 = 10;
                                                        }
                                                        zzkVar.zzf(i12);
                                                        zzkVar.zza(i12);
                                                    }
                                                }
                                                int i69 = 13;
                                                zzecVar.zzn(13);
                                                zzecVar.zzm();
                                                int iZzd12 = zzecVar.zzd(4);
                                                if (iZzd12 != 1) {
                                                    zzdt.zze("BoxParsers", "Unsupported obu_type: " + iZzd12);
                                                    zzmVarZzg = zzkVar.zzg();
                                                } else if (zzecVar.zzp()) {
                                                    zzdt.zze("BoxParsers", "Unsupported obu_extension_flag");
                                                    zzmVarZzg = zzkVar.zzg();
                                                } else {
                                                    boolean zZzp4 = zzecVar.zzp();
                                                    zzecVar.zzm();
                                                    if (!zZzp4 || zzecVar.zzd(8) <= 127) {
                                                        int iZzd13 = zzecVar.zzd(3);
                                                        zzecVar.zzm();
                                                        if (zzecVar.zzp()) {
                                                            zzdt.zze("BoxParsers", "Unsupported reduced_still_picture_header");
                                                            zzmVarZzg = zzkVar.zzg();
                                                        } else if (zzecVar.zzp()) {
                                                            zzdt.zze("BoxParsers", "Unsupported timing_info_present_flag");
                                                            zzmVarZzg = zzkVar.zzg();
                                                        } else {
                                                            if (zzecVar.zzp()) {
                                                                zzdt.zze("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                                zzmVarZzg = zzkVar.zzg();
                                                            } else {
                                                                int iZzd14 = zzecVar.zzd(5);
                                                                for (int i70 = 0; i70 <= iZzd14; i70++) {
                                                                    zzecVar.zzn(12);
                                                                    if (zzecVar.zzd(5) > 7) {
                                                                        zzecVar.zzm();
                                                                    }
                                                                }
                                                                int iZzd15 = zzecVar.zzd(4);
                                                                int iZzd16 = zzecVar.zzd(4);
                                                                zzecVar.zzn(iZzd15 + 1);
                                                                zzecVar.zzn(iZzd16 + 1);
                                                                if (zzecVar.zzp()) {
                                                                    zzecVar.zzn(7);
                                                                }
                                                                zzecVar.zzn(7);
                                                                boolean zZzp5 = zzecVar.zzp();
                                                                if (zZzp5) {
                                                                    zzecVar.zzn(2);
                                                                }
                                                                if (zzecVar.zzp()) {
                                                                    i13 = 1;
                                                                } else {
                                                                    i13 = 1;
                                                                    if (zzecVar.zzd(1) > 0) {
                                                                    }
                                                                    if (zZzp5) {
                                                                        i14 = 3;
                                                                        zzecVar.zzn(3);
                                                                    } else {
                                                                        i14 = 3;
                                                                    }
                                                                    zzecVar.zzn(i14);
                                                                    zZzp = zzecVar.zzp();
                                                                    if (iZzd13 == 2) {
                                                                        z5 = iZzd13 != 1;
                                                                        if (zzecVar.zzp()) {
                                                                            iZzd = zzecVar.zzd(8);
                                                                            iZzd2 = zzecVar.zzd(8);
                                                                            iZzd3 = zzecVar.zzd(8);
                                                                            if (z5) {
                                                                                i15 = 1;
                                                                            } else {
                                                                                i15 = 1;
                                                                                if (iZzd == 1) {
                                                                                    if (iZzd2 == 13) {
                                                                                        if (iZzd3 == 0) {
                                                                                            iZzd4 = 1;
                                                                                            i16 = 1;
                                                                                        }
                                                                                        zzkVar.zzc(zzm.zza(i16));
                                                                                        if (iZzd4 == i15) {
                                                                                            i17 = 1;
                                                                                        } else {
                                                                                            i17 = 2;
                                                                                        }
                                                                                        zzkVar.zzb(i17);
                                                                                        zzkVar.zzd(zzm.zzb(i69));
                                                                                    } else {
                                                                                        i69 = iZzd2;
                                                                                    }
                                                                                    i16 = 1;
                                                                                }
                                                                                iZzd4 = zzecVar.zzd(i15);
                                                                                zzkVar.zzc(zzm.zza(i16));
                                                                                if (iZzd4 == i15) {
                                                                                    i17 = 1;
                                                                                } else {
                                                                                    i17 = 2;
                                                                                }
                                                                                zzkVar.zzb(i17);
                                                                                zzkVar.zzd(zzm.zzb(i69));
                                                                            }
                                                                            i16 = iZzd;
                                                                            i69 = iZzd2;
                                                                            iZzd4 = zzecVar.zzd(i15);
                                                                            zzkVar.zzc(zzm.zza(i16));
                                                                            if (iZzd4 == i15) {
                                                                                i17 = 1;
                                                                            } else {
                                                                                i17 = 2;
                                                                            }
                                                                            zzkVar.zzb(i17);
                                                                            zzkVar.zzd(zzm.zzb(i69));
                                                                        }
                                                                        zzmVarZzg = zzkVar.zzg();
                                                                    } else if (zZzp) {
                                                                        zzecVar.zzm();
                                                                    }
                                                                    if (zzecVar.zzp()) {
                                                                    }
                                                                    if (zzecVar.zzp()) {
                                                                        iZzd = zzecVar.zzd(8);
                                                                        iZzd2 = zzecVar.zzd(8);
                                                                        iZzd3 = zzecVar.zzd(8);
                                                                        if (z5) {
                                                                            i15 = 1;
                                                                            if (iZzd == 1) {
                                                                                if (iZzd2 == 13) {
                                                                                    if (iZzd3 == 0) {
                                                                                        iZzd4 = 1;
                                                                                        i16 = 1;
                                                                                    }
                                                                                    zzkVar.zzc(zzm.zza(i16));
                                                                                    if (iZzd4 == i15) {
                                                                                        i17 = 1;
                                                                                    } else {
                                                                                        i17 = 2;
                                                                                    }
                                                                                    zzkVar.zzb(i17);
                                                                                    zzkVar.zzd(zzm.zzb(i69));
                                                                                } else {
                                                                                    i69 = iZzd2;
                                                                                }
                                                                                i16 = 1;
                                                                            }
                                                                            iZzd4 = zzecVar.zzd(i15);
                                                                            zzkVar.zzc(zzm.zza(i16));
                                                                            if (iZzd4 == i15) {
                                                                                i17 = 1;
                                                                            } else {
                                                                                i17 = 2;
                                                                            }
                                                                            zzkVar.zzb(i17);
                                                                            zzkVar.zzd(zzm.zzb(i69));
                                                                        } else {
                                                                            i15 = 1;
                                                                        }
                                                                        i16 = iZzd;
                                                                        i69 = iZzd2;
                                                                        iZzd4 = zzecVar.zzd(i15);
                                                                        zzkVar.zzc(zzm.zza(i16));
                                                                        if (iZzd4 == i15) {
                                                                            i17 = 1;
                                                                        } else {
                                                                            i17 = 2;
                                                                        }
                                                                        zzkVar.zzb(i17);
                                                                        zzkVar.zzd(zzm.zzb(i69));
                                                                    }
                                                                    zzmVarZzg = zzkVar.zzg();
                                                                }
                                                                if (!zzecVar.zzp()) {
                                                                    zzecVar.zzn(i13);
                                                                }
                                                                if (zZzp5) {
                                                                    i14 = 3;
                                                                    zzecVar.zzn(3);
                                                                } else {
                                                                    i14 = 3;
                                                                }
                                                                zzecVar.zzn(i14);
                                                                zZzp = zzecVar.zzp();
                                                                if (iZzd13 == 2) {
                                                                    if (iZzd13 != 1) {
                                                                    }
                                                                    if (zzecVar.zzp()) {
                                                                        iZzd = zzecVar.zzd(8);
                                                                        iZzd2 = zzecVar.zzd(8);
                                                                        iZzd3 = zzecVar.zzd(8);
                                                                        if (z5) {
                                                                            i15 = 1;
                                                                            if (iZzd == 1) {
                                                                                if (iZzd2 == 13) {
                                                                                    if (iZzd3 == 0) {
                                                                                        iZzd4 = 1;
                                                                                        i16 = 1;
                                                                                    }
                                                                                    zzkVar.zzc(zzm.zza(i16));
                                                                                    if (iZzd4 == i15) {
                                                                                        i17 = 1;
                                                                                    } else {
                                                                                        i17 = 2;
                                                                                    }
                                                                                    zzkVar.zzb(i17);
                                                                                    zzkVar.zzd(zzm.zzb(i69));
                                                                                } else {
                                                                                    i69 = iZzd2;
                                                                                }
                                                                                i16 = 1;
                                                                            }
                                                                            iZzd4 = zzecVar.zzd(i15);
                                                                            zzkVar.zzc(zzm.zza(i16));
                                                                            if (iZzd4 == i15) {
                                                                                i17 = 1;
                                                                            } else {
                                                                                i17 = 2;
                                                                            }
                                                                            zzkVar.zzb(i17);
                                                                            zzkVar.zzd(zzm.zzb(i69));
                                                                        } else {
                                                                            i15 = 1;
                                                                        }
                                                                        i16 = iZzd;
                                                                        i69 = iZzd2;
                                                                        iZzd4 = zzecVar.zzd(i15);
                                                                        zzkVar.zzc(zzm.zza(i16));
                                                                        if (iZzd4 == i15) {
                                                                            i17 = 1;
                                                                        } else {
                                                                            i17 = 2;
                                                                        }
                                                                        zzkVar.zzb(i17);
                                                                        zzkVar.zzd(zzm.zzb(i69));
                                                                    }
                                                                    zzmVarZzg = zzkVar.zzg();
                                                                } else if (zZzp) {
                                                                    zzecVar.zzm();
                                                                }
                                                                if (zzecVar.zzp()) {
                                                                }
                                                                if (zzecVar.zzp()) {
                                                                    iZzd = zzecVar.zzd(8);
                                                                    iZzd2 = zzecVar.zzd(8);
                                                                    iZzd3 = zzecVar.zzd(8);
                                                                    if (z5) {
                                                                        i15 = 1;
                                                                        if (iZzd == 1) {
                                                                            if (iZzd2 == 13) {
                                                                                if (iZzd3 == 0) {
                                                                                    iZzd4 = 1;
                                                                                    i16 = 1;
                                                                                }
                                                                                zzkVar.zzc(zzm.zza(i16));
                                                                                if (iZzd4 == i15) {
                                                                                    i17 = 1;
                                                                                } else {
                                                                                    i17 = 2;
                                                                                }
                                                                                zzkVar.zzb(i17);
                                                                                zzkVar.zzd(zzm.zzb(i69));
                                                                            } else {
                                                                                i69 = iZzd2;
                                                                            }
                                                                            i16 = 1;
                                                                        }
                                                                        iZzd4 = zzecVar.zzd(i15);
                                                                        zzkVar.zzc(zzm.zza(i16));
                                                                        if (iZzd4 == i15) {
                                                                            i17 = 1;
                                                                        } else {
                                                                            i17 = 2;
                                                                        }
                                                                        zzkVar.zzb(i17);
                                                                        zzkVar.zzd(zzm.zzb(i69));
                                                                    } else {
                                                                        i15 = 1;
                                                                    }
                                                                    i16 = iZzd;
                                                                    i69 = iZzd2;
                                                                    iZzd4 = zzecVar.zzd(i15);
                                                                    zzkVar.zzc(zzm.zza(i16));
                                                                    if (iZzd4 == i15) {
                                                                        i17 = 1;
                                                                    } else {
                                                                        i17 = 2;
                                                                    }
                                                                    zzkVar.zzb(i17);
                                                                    zzkVar.zzd(zzm.zzb(i69));
                                                                }
                                                                zzmVarZzg = zzkVar.zzg();
                                                            }
                                                            int i71 = zzmVarZzg.zzf;
                                                            int i72 = zzmVarZzg.zzg;
                                                            int i73 = zzmVarZzg.zzb;
                                                            int i74 = zzmVarZzg.zzc;
                                                            int i75 = zzmVarZzg.zzd;
                                                            listZzo = zzfzoVarZzo2;
                                                            zzfmVar = zzfmVar2;
                                                            i35 = i66;
                                                            i38 = i74;
                                                            str8 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                                                            i42 = i73;
                                                            iZzb = i75;
                                                            i37 = i71;
                                                            i36 = i72;
                                                        }
                                                    } else {
                                                        zzdt.zze("BoxParsers", "Excessive obu_size");
                                                        zzmVarZzg = zzkVar.zzg();
                                                    }
                                                }
                                                int i76 = zzmVarZzg.zzf;
                                                int i77 = zzmVarZzg.zzg;
                                                int i78 = zzmVarZzg.zzb;
                                                int i79 = zzmVarZzg.zzc;
                                                int i710 = zzmVarZzg.zzd;
                                                listZzo = zzfzoVarZzo2;
                                                zzfmVar = zzfmVar2;
                                                i35 = i66;
                                                i38 = i79;
                                                str8 = com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
                                                i42 = i78;
                                                iZzb = i710;
                                                i37 = i76;
                                                i36 = i77;
                                            } else {
                                                if (iZzg10 == 1668050025) {
                                                    if (byteBufferZzm == null) {
                                                        byteBufferZzm = zzm();
                                                    }
                                                    ByteBuffer byteBuffer = byteBufferZzm;
                                                    byteBuffer.position(21);
                                                    byteBuffer.putShort(zzedVar.zzE());
                                                    byteBuffer.putShort(zzedVar.zzE());
                                                    byteBufferZzm = byteBuffer;
                                                    zzfmVar = zzfmVar2;
                                                    i35 = i66;
                                                } else if (iZzg10 == 1835295606) {
                                                    if (byteBufferZzm == null) {
                                                        byteBufferZzm = zzm();
                                                    }
                                                    ByteBuffer byteBuffer2 = byteBufferZzm;
                                                    short sZzE = zzedVar.zzE();
                                                    short sZzE2 = zzedVar.zzE();
                                                    short sZzE3 = zzedVar.zzE();
                                                    short sZzE4 = zzedVar.zzE();
                                                    short sZzE5 = zzedVar.zzE();
                                                    short sZzE6 = zzedVar.zzE();
                                                    short sZzE7 = zzedVar.zzE();
                                                    zzfmVar = zzfmVar2;
                                                    short sZzE8 = zzedVar.zzE();
                                                    long jZzu4 = zzedVar.zzu();
                                                    long jZzu5 = zzedVar.zzu();
                                                    i35 = i66;
                                                    byteBuffer2.position(1);
                                                    byteBuffer2.putShort(sZzE5);
                                                    byteBuffer2.putShort(sZzE6);
                                                    byteBuffer2.putShort(sZzE);
                                                    byteBuffer2.putShort(sZzE2);
                                                    byteBuffer2.putShort(sZzE3);
                                                    byteBuffer2.putShort(sZzE4);
                                                    byteBuffer2.putShort(sZzE7);
                                                    byteBuffer2.putShort(sZzE8);
                                                    byteBuffer2.putShort((short) (jZzu4 / 10000));
                                                    byteBuffer2.putShort((short) (jZzu5 / 10000));
                                                    byteBufferZzm = byteBuffer2;
                                                } else {
                                                    zzfmVar = zzfmVar2;
                                                    i35 = i66;
                                                    if (iZzg10 == 1681012275) {
                                                        zzacv.zzb(str8 == null, null);
                                                        str8 = MimeTypes.VIDEO_H263;
                                                    } else if (iZzg10 == 1702061171) {
                                                        zzacv.zzb(str8 == null, null);
                                                        zzaie zzaieVarZzl = zzl(zzedVar, iZzd8);
                                                        String str12 = zzaieVarZzl.zza;
                                                        byte[] bArr3 = zzaieVarZzl.zzb;
                                                        if (bArr3 != null) {
                                                            zzaieVar = zzaieVarZzl;
                                                            str8 = str12;
                                                            listZzo = zzfzo.zzo(bArr3);
                                                        } else {
                                                            zzaieVar = zzaieVarZzl;
                                                            str8 = str12;
                                                        }
                                                    } else if (iZzg10 == 1885434736) {
                                                        zzedVar.zzL(iZzd8 + 8);
                                                        fZzp = zzedVar.zzp() / zzedVar.zzp();
                                                        i36 = i36;
                                                        i37 = i37;
                                                        i38 = i38;
                                                        listZzo = listZzo;
                                                        z10 = true;
                                                    } else if (iZzg10 == 1937126244) {
                                                        int i80 = iZzd8 + 8;
                                                        while (true) {
                                                            if (i80 - iZzd8 < i11) {
                                                                zzedVar.zzL(i80);
                                                                int iZzg13 = zzedVar.zzg() + i80;
                                                                if (zzedVar.zzg() == 1886547818) {
                                                                    bArrCopyOfRange = Arrays.copyOfRange(zzedVar.zzN(), i80, iZzg13);
                                                                } else {
                                                                    i80 = iZzg13;
                                                                }
                                                            } else {
                                                                i36 = i36;
                                                                i37 = i37;
                                                                i38 = i38;
                                                                listZzo = listZzo;
                                                                bArrCopyOfRange = null;
                                                            }
                                                        }
                                                    } else if (iZzg10 == 1936995172) {
                                                        int iZzm5 = zzedVar.zzm();
                                                        zzedVar.zzM(3);
                                                        if (iZzm5 == 0) {
                                                            int iZzm6 = zzedVar.zzm();
                                                            if (iZzm6 == 0) {
                                                                i36 = i36;
                                                                i37 = i37;
                                                                i38 = i38;
                                                                listZzo = listZzo;
                                                                i39 = 0;
                                                            } else if (iZzm6 == 1) {
                                                                i36 = i36;
                                                                i37 = i37;
                                                                i38 = i38;
                                                                listZzo = listZzo;
                                                                i39 = 1;
                                                            } else if (iZzm6 == 2) {
                                                                i36 = i36;
                                                                i37 = i37;
                                                                i38 = i38;
                                                                listZzo = listZzo;
                                                                i39 = 2;
                                                            } else if (iZzm6 == 3) {
                                                                i36 = i36;
                                                                i37 = i37;
                                                                i38 = i38;
                                                                listZzo = listZzo;
                                                                i39 = 3;
                                                            }
                                                        }
                                                    } else if (iZzg10 == 1668246642) {
                                                        if (i42 == -1) {
                                                            if (iZzb == -1) {
                                                                int iZzg14 = zzedVar.zzg();
                                                                if (iZzg14 == 1852009592 || iZzg14 == 1852009571) {
                                                                    int iZzq4 = zzedVar.zzq();
                                                                    int iZzq5 = zzedVar.zzq();
                                                                    zzedVar.zzM(2);
                                                                    if (i11 == 19) {
                                                                        z4 = (zzedVar.zzm() & 128) != 0;
                                                                        i11 = 19;
                                                                    } else {
                                                                        z4 = false;
                                                                    }
                                                                    int iZza4 = zzm.zza(iZzq4);
                                                                    i38 = true != z4 ? 2 : 1;
                                                                    i42 = iZza4;
                                                                    iZzb = zzm.zzb(iZzq5);
                                                                    i36 = i36;
                                                                    i37 = i37;
                                                                    listZzo = listZzo;
                                                                } else {
                                                                    zzdt.zzf("BoxParsers", "Unsupported color type: ".concat(zzev.zze(iZzg14)));
                                                                    iZzb = -1;
                                                                }
                                                            }
                                                            i42 = -1;
                                                        }
                                                    }
                                                }
                                                listZzo = listZzo;
                                            }
                                        }
                                    }
                                    i36 = i36;
                                    i37 = i37;
                                    i38 = i38;
                                    listZzo = listZzo;
                                }
                                zzfmVar = zzfmVar2;
                            }
                            i41 += i11;
                            zzfmVar2 = zzfmVar;
                            iZzd6 = iZzd6;
                            iZzg7 = i43;
                            zzaiiVar2 = zzaiiVar;
                            str6 = str2;
                            i35 = i35;
                        }
                        iZzd6 = iZzd6;
                        int i81 = i36;
                        int i82 = i37;
                        int i83 = i38;
                        List list3 = listZzo;
                        zzaii zzaiiVar3 = zzaiiVar2;
                        iZzg7 = iZzg7;
                        if (str8 == null) {
                            i10 = i31;
                            i9 = i30;
                            zzaiiVar2 = zzaiiVar3;
                        } else {
                            zzab zzabVar5 = new zzab();
                            i9 = i30;
                            zzabVar5.zzK(i9);
                            zzabVar5.zzZ(str8);
                            zzabVar5.zzA(str7);
                            zzabVar5.zzae(iZzq2);
                            zzabVar5.zzJ(iZzq3);
                            zzabVar5.zzV(fZzp);
                            i10 = i31;
                            zzabVar5.zzY(i10);
                            zzabVar5.zzW(bArrCopyOfRange);
                            zzabVar5.zzac(i39);
                            zzabVar5.zzM(list3);
                            zzabVar5.zzR(i40);
                            zzabVar5.zzF(zzwVar3);
                            zzk zzkVar2 = new zzk();
                            zzkVar2.zzc(i42);
                            zzkVar2.zzb(i83);
                            zzkVar2.zzd(iZzb);
                            zzkVar2.zze(byteBufferZzm != null ? byteBufferZzm.array() : null);
                            zzkVar2.zzf(i82);
                            zzkVar2.zza(i81);
                            zzabVar5.zzB(zzkVar2.zzg());
                            if (zzaieVar != null) {
                                zzabVar5.zzy(zzgcr.zze(zzaieVar.zzc));
                                zzabVar5.zzU(zzgcr.zze(zzaieVar.zzd));
                            }
                            zzaiiVar2 = zzaiiVar3;
                            zzaiiVar2.zzb = zzabVar5.zzaf();
                        }
                        zzedVar.zzL(iZzd6 + iZzg7);
                        i32++;
                        zzwVar = zzwVar;
                        i31 = i10;
                        zzaiiVar2 = zzaiiVar2;
                        zzedVar4 = zzedVar;
                        i3 = i3;
                        i25 = i7;
                        iZzg6 = i33;
                        zzailVar = zzailVar;
                        pairCreate2 = pair;
                        zzesVar2 = zzesVar3;
                        arrayList3 = arrayList3;
                        i30 = i9;
                        str5 = str5;
                    }
                    zzes zzesVar4 = zzesVar2;
                    arrayList = arrayList3;
                    int i84 = i3;
                    i6 = i25;
                    zzail zzailVar2 = zzailVar;
                    zzaii zzaiiVar4 = zzaiiVar2;
                    Pair pair2 = pairCreate2;
                    if (z2) {
                        zzesVar2 = zzesVar4;
                    } else {
                        zzesVar2 = zzesVar4;
                        zzes zzesVarZza4 = zzesVar2.zza(1701082227);
                        if (zzesVarZza4 != null) {
                            zzet zzetVarZzb6 = zzesVarZza4.zzb(1701606260);
                            if (zzetVarZzb6 == null) {
                                pairCreate = null;
                            } else {
                                zzed zzedVar6 = zzetVarZzb6.zza;
                                zzedVar6.zzL(8);
                                int iZza5 = zza(zzedVar6.zzg());
                                int iZzp = zzedVar6.zzp();
                                long[] jArr3 = new long[iZzp];
                                long[] jArr4 = new long[iZzp];
                                for (int i85 = 0; i85 < iZzp; i85++) {
                                    jArr3[i85] = iZza5 == 1 ? zzedVar6.zzw() : zzedVar6.zzu();
                                    jArr4[i85] = iZza5 == 1 ? zzedVar6.zzt() : zzedVar6.zzg();
                                    if (zzedVar6.zzE() != 1) {
                                        throw new IllegalArgumentException("Unsupported media rate.");
                                    }
                                    zzedVar6.zzM(2);
                                }
                                pairCreate = Pair.create(jArr3, jArr4);
                            }
                            if (pairCreate != null) {
                                long[] jArr5 = (long[]) pairCreate.first;
                                jArr2 = (long[]) pairCreate.second;
                                jArr = jArr5;
                            }
                            if (zzaiiVar4.zzb == null) {
                                zzajeVar = null;
                            } else {
                                zzajeVar = new zzaje(zzailVar2.zza, i84, ((Long) pair2.first).longValue(), j6, jZzu2, zzaiiVar4.zzb, zzaiiVar4.zzd, zzaiiVar4.zza, zzaiiVar4.zzc, jArr, jArr2);
                            }
                            zzajeVar2 = (zzaje) zzfwhVar.apply(zzajeVar);
                            if (zzajeVar2 != null) {
                                zzes zzesVarZza5 = zzesVar2.zza(1835297121);
                                zzesVarZza5.getClass();
                                zzes zzesVarZza6 = zzesVarZza5.zza(1835626086);
                                zzesVarZza6.getClass();
                                zzes zzesVarZza7 = zzesVarZza6.zza(1937007212);
                                zzesVarZza7.getClass();
                                zzajh zzajhVarZze = zze(zzajeVar2, zzesVarZza7, zzadfVar);
                                arrayList2 = arrayList;
                                arrayList2.add(zzajhVarZze);
                            } else {
                                arrayList2 = arrayList;
                            }
                        }
                        jArr = null;
                        jArr2 = null;
                        if (zzaiiVar4.zzb == null) {
                            zzajeVar = null;
                        } else {
                            zzajeVar = new zzaje(zzailVar2.zza, i84, ((Long) pair2.first).longValue(), j6, jZzu2, zzaiiVar4.zzb, zzaiiVar4.zzd, zzaiiVar4.zza, zzaiiVar4.zzc, jArr, jArr2);
                        }
                        zzajeVar2 = (zzaje) zzfwhVar.apply(zzajeVar);
                        if (zzajeVar2 != null) {
                            zzes zzesVarZza8 = zzesVar2.zza(1835297121);
                            zzesVarZza8.getClass();
                            zzes zzesVarZza9 = zzesVarZza8.zza(1835626086);
                            zzesVarZza9.getClass();
                            zzes zzesVarZza10 = zzesVarZza9.zza(1937007212);
                            zzesVarZza10.getClass();
                            zzajh zzajhVarZze2 = zze(zzajeVar2, zzesVarZza10, zzadfVar);
                            arrayList2 = arrayList;
                            arrayList2.add(zzajhVarZze2);
                        } else {
                            arrayList2 = arrayList;
                        }
                    }
                    jArr = null;
                    jArr2 = null;
                    if (zzaiiVar4.zzb == null) {
                        zzajeVar = null;
                    } else {
                        zzajeVar = new zzaje(zzailVar2.zza, i84, ((Long) pair2.first).longValue(), j6, jZzu2, zzaiiVar4.zzb, zzaiiVar4.zzd, zzaiiVar4.zza, zzaiiVar4.zzc, jArr, jArr2);
                    }
                    zzajeVar2 = (zzaje) zzfwhVar.apply(zzajeVar);
                    if (zzajeVar2 != null) {
                        zzes zzesVarZza11 = zzesVar2.zza(1835297121);
                        zzesVarZza11.getClass();
                        zzes zzesVarZza12 = zzesVarZza11.zza(1835626086);
                        zzesVarZza12.getClass();
                        zzes zzesVarZza13 = zzesVarZza12.zza(1937007212);
                        zzesVarZza13.getClass();
                        zzajh zzajhVarZze3 = zze(zzajeVar2, zzesVarZza13, zzadfVar);
                        arrayList2 = arrayList;
                        arrayList2.add(zzajhVarZze3);
                    } else {
                        arrayList2 = arrayList;
                    }
                }
                zzajeVar2 = (zzaje) zzfwhVar.apply(zzajeVar);
                if (zzajeVar2 != null) {
                    zzes zzesVarZza14 = zzesVar2.zza(1835297121);
                    zzesVarZza14.getClass();
                    zzes zzesVarZza15 = zzesVarZza14.zza(1835626086);
                    zzesVarZza15.getClass();
                    zzes zzesVarZza16 = zzesVarZza15.zza(1937007212);
                    zzesVarZza16.getClass();
                    zzajh zzajhVarZze4 = zze(zzajeVar2, zzesVarZza16, zzadfVar);
                    arrayList2 = arrayList;
                    arrayList2.add(zzajhVarZze4);
                } else {
                    arrayList2 = arrayList;
                }
            }
            i25 = i6 + 1;
            arrayList3 = arrayList2;
            i20 = 1835297121;
            i21 = 16;
            i22 = 4;
            i23 = 8;
            i24 = 1;
        }
        return arrayList3;
    }

    public static void zzg(zzed zzedVar) {
        int iZzd = zzedVar.zzd();
        zzedVar.zzM(4);
        if (zzedVar.zzg() != 1751411826) {
            iZzd += 4;
        }
        zzedVar.zzL(iZzd);
    }

    private static int zzh(zzed zzedVar) {
        int iZzm = zzedVar.zzm();
        int i3 = iZzm & 127;
        while ((iZzm & 128) == 128) {
            iZzm = zzedVar.zzm();
            i3 = (i3 << 7) | (iZzm & 127);
        }
        return i3;
    }

    private static int zzi(zzed zzedVar) {
        zzedVar.zzL(16);
        return zzedVar.zzg();
    }

    @Nullable
    private static Pair zzj(zzed zzedVar, int i3, int i4) throws zzbh {
        zzajf zzajfVar;
        Pair pairCreate;
        int i5;
        int i6;
        byte[] bArr;
        int iZzd = zzedVar.zzd();
        while (iZzd - i3 < i4) {
            zzedVar.zzL(iZzd);
            int iZzg = zzedVar.zzg();
            zzacv.zzb(iZzg > 0, "childAtomSize must be positive");
            if (zzedVar.zzg() == 1936289382) {
                int i7 = iZzd + 8;
                int i8 = -1;
                int i9 = 0;
                String strZzB = null;
                Integer numValueOf = null;
                while (i7 - iZzd < iZzg) {
                    zzedVar.zzL(i7);
                    int iZzg2 = zzedVar.zzg();
                    int iZzg3 = zzedVar.zzg();
                    if (iZzg3 == 1718775137) {
                        numValueOf = Integer.valueOf(zzedVar.zzg());
                    } else if (iZzg3 == 1935894637) {
                        zzedVar.zzM(4);
                        strZzB = zzedVar.zzB(4, StandardCharsets.UTF_8);
                    } else if (iZzg3 == 1935894633) {
                        i8 = i7;
                        i9 = iZzg2;
                    }
                    i7 += iZzg2;
                }
                if (C16907C.CENC_TYPE_cenc.equals(strZzB) || C16907C.CENC_TYPE_cbc1.equals(strZzB) || C16907C.CENC_TYPE_cens.equals(strZzB) || C16907C.CENC_TYPE_cbcs.equals(strZzB)) {
                    zzacv.zzb(numValueOf != null, "frma atom is mandatory");
                    zzacv.zzb(i8 != -1, "schi atom is mandatory");
                    int i10 = i8 + 8;
                    while (true) {
                        if (i10 - i8 >= i9) {
                            zzajfVar = null;
                            break;
                        }
                        zzedVar.zzL(i10);
                        int iZzg4 = zzedVar.zzg();
                        if (zzedVar.zzg() == 1952804451) {
                            int iZza = zza(zzedVar.zzg());
                            zzedVar.zzM(1);
                            if (iZza == 0) {
                                zzedVar.zzM(1);
                                i5 = 0;
                                i6 = 0;
                            } else {
                                int iZzm = zzedVar.zzm();
                                int i11 = (iZzm & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                                i5 = iZzm & 15;
                                i6 = i11;
                            }
                            boolean z2 = zzedVar.zzm() == 1;
                            int iZzm2 = zzedVar.zzm();
                            byte[] bArr2 = new byte[16];
                            zzedVar.zzH(bArr2, 0, 16);
                            if (z2 && iZzm2 == 0) {
                                int iZzm3 = zzedVar.zzm();
                                byte[] bArr3 = new byte[iZzm3];
                                zzedVar.zzH(bArr3, 0, iZzm3);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            zzajfVar = new zzajf(z2, strZzB, iZzm2, bArr2, i6, i5, bArr);
                            break;
                        }
                        i10 += iZzg4;
                    }
                    zzacv.zzb(zzajfVar != null, "tenc atom is mandatory");
                    int i12 = zzen.zza;
                    pairCreate = Pair.create(numValueOf, zzajfVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            iZzd += iZzg;
        }
        return null;
    }

    @Nullable
    private static zzbd zzk(zzed zzedVar) {
        short sZzE = zzedVar.zzE();
        zzedVar.zzM(2);
        String strZzB = zzedVar.zzB(sZzE, StandardCharsets.UTF_8);
        int iMax = Math.max(strZzB.lastIndexOf(43), strZzB.lastIndexOf(45));
        try {
            return new zzbd(C16907C.TIME_UNSET, new zzey(Float.parseFloat(strZzB.substring(0, iMax)), Float.parseFloat(strZzB.substring(iMax, strZzB.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static zzaie zzl(zzed zzedVar, int i3) {
        zzedVar.zzL(i3 + 12);
        zzedVar.zzM(1);
        zzh(zzedVar);
        zzedVar.zzM(2);
        int iZzm = zzedVar.zzm();
        if ((iZzm & 128) != 0) {
            zzedVar.zzM(2);
        }
        if ((iZzm & 64) != 0) {
            zzedVar.zzM(zzedVar.zzm());
        }
        if ((iZzm & 32) != 0) {
            zzedVar.zzM(2);
        }
        zzedVar.zzM(1);
        zzh(zzedVar);
        String strZzd = zzbg.zzd(zzedVar.zzm());
        if (MimeTypes.AUDIO_MPEG.equals(strZzd) || MimeTypes.AUDIO_DTS.equals(strZzd) || MimeTypes.AUDIO_DTS_HD.equals(strZzd)) {
            return new zzaie(strZzd, null, -1L, -1L);
        }
        zzedVar.zzM(4);
        long jZzu = zzedVar.zzu();
        long jZzu2 = zzedVar.zzu();
        zzedVar.zzM(1);
        int iZzh = zzh(zzedVar);
        byte[] bArr = new byte[iZzh];
        zzedVar.zzH(bArr, 0, iZzh);
        return new zzaie(strZzd, bArr, jZzu2 <= 0 ? -1L : jZzu2, jZzu > 0 ? jZzu : -1L);
    }

    private static ByteBuffer zzm() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:78:0x013e  */
    private static void zzn(zzed zzedVar, int i3, int i4, int i5, int i6, String str, boolean z2, @Nullable zzw zzwVar, zzaii zzaiiVar, int i7) throws zzbh {
        int iZzq;
        int i8;
        int i9;
        int i10;
        int i11;
        String str2;
        int i12;
        int i13;
        String str3;
        String str4;
        int i14;
        String str5;
        boolean z3;
        int i15;
        zzed zzedVar2 = zzedVar;
        int i16 = i4;
        int i17 = i5;
        zzw zzwVarZzb = zzwVar;
        zzedVar2.zzL(i16 + 16);
        if (z2) {
            iZzq = zzedVar.zzq();
            zzedVar2.zzM(6);
        } else {
            zzedVar2.zzM(8);
            iZzq = 0;
        }
        if (iZzq == 0 || iZzq == 1) {
            int iZzq2 = zzedVar.zzq();
            zzedVar2.zzM(6);
            int iZzn = zzedVar.zzn();
            zzedVar2.zzL(zzedVar.zzd() - 4);
            int iZzg = zzedVar.zzg();
            if (iZzq == 1) {
                zzedVar2.zzM(16);
            }
            i8 = iZzn;
            i9 = iZzq2;
            i10 = iZzg;
            i11 = -1;
        } else {
            if (iZzq != 2) {
                return;
            }
            zzedVar2.zzM(16);
            int iRound = (int) Math.round(Double.longBitsToDouble(zzedVar.zzt()));
            int iZzp = zzedVar.zzp();
            zzedVar2.zzM(4);
            int iZzp2 = zzedVar.zzp();
            int iZzp3 = zzedVar.zzp();
            int i18 = iZzp3 & 1;
            int i19 = iZzp3 & 2;
            if (i18 == 0) {
                if (iZzp2 == 8) {
                    i11 = 3;
                } else if (iZzp2 == 16) {
                    i11 = i19 != 0 ? DriveFile.MODE_READ_ONLY : 2;
                } else if (iZzp2 == 24) {
                    i11 = i19 != 0 ? 1342177280 : 21;
                } else if (iZzp2 == 32) {
                    i11 = i19 != 0 ? 1610612736 : 22;
                } else {
                    i11 = -1;
                }
            } else if (iZzp2 == 32) {
                i11 = 4;
            } else {
                i11 = -1;
            }
            zzedVar2.zzM(8);
            i8 = iRound;
            i9 = iZzp;
            i10 = 0;
        }
        int iZzd = zzedVar.zzd();
        int iIntValue = 1701733217;
        int i20 = i3;
        if (i20 == 1701733217) {
            Pair pairZzj = zzj(zzedVar2, i16, i17);
            if (pairZzj != null) {
                iIntValue = ((Integer) pairZzj.first).intValue();
                zzwVarZzb = zzwVarZzb == null ? null : zzwVarZzb.zzb(((zzajf) pairZzj.second).zzb);
                zzaiiVar.zza[i7] = (zzajf) pairZzj.second;
            }
            zzedVar2.zzL(iZzd);
            i20 = iIntValue;
        }
        String str6 = "audio/mhm1";
        String str7 = "audio/ac4";
        if (i20 == 1633889587) {
            str2 = MimeTypes.AUDIO_AC3;
        } else if (i20 == 1700998451) {
            str2 = MimeTypes.AUDIO_E_AC3;
        } else if (i20 == 1633889588) {
            str2 = "audio/ac4";
        } else if (i20 == 1685353315) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (i20 == 1685353320 || i20 == 1685353324) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (i20 == 1685353317) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (i20 == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (i20 == 1935764850) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else if (i20 == 1935767394) {
            str2 = MimeTypes.AUDIO_AMR_WB;
        } else if (i20 == 1936684916) {
            str2 = MimeTypes.AUDIO_RAW;
            i11 = 2;
        } else if (i20 == 1953984371) {
            str2 = MimeTypes.AUDIO_RAW;
            i11 = DriveFile.MODE_READ_ONLY;
        } else if (i20 == 1819304813) {
            if (i11 == -1) {
                str2 = MimeTypes.AUDIO_RAW;
                i11 = 2;
            } else {
                str2 = MimeTypes.AUDIO_RAW;
            }
        } else if (i20 == 778924082 || i20 == 778924083) {
            str2 = MimeTypes.AUDIO_MPEG;
        } else if (i20 == 1835557169) {
            str2 = "audio/mha1";
        } else if (i20 == 1835560241) {
            str2 = "audio/mhm1";
        } else if (i20 == 1634492771) {
            str2 = MimeTypes.AUDIO_ALAC;
        } else if (i20 == 1634492791) {
            str2 = MimeTypes.AUDIO_ALAW;
        } else if (i20 == 1970037111) {
            str2 = MimeTypes.AUDIO_MLAW;
        } else if (i20 == 1332770163) {
            str2 = MimeTypes.AUDIO_OPUS;
        } else if (i20 == 1716281667) {
            str2 = MimeTypes.AUDIO_FLAC;
        } else if (i20 == 1835823201) {
            str2 = MimeTypes.AUDIO_TRUEHD;
        } else {
            str2 = i20 == 1767992678 ? "audio/iamf" : null;
        }
        int i21 = i11;
        String str8 = null;
        List listZzo = null;
        zzaie zzaieVarZzl = null;
        while (iZzd - i16 < i17) {
            zzedVar2.zzL(iZzd);
            int iZzg2 = zzedVar.zzg();
            String str9 = "childAtomSize must be positive";
            zzacv.zzb(iZzg2 > 0, "childAtomSize must be positive");
            int iZzg3 = zzedVar.zzg();
            i8 = i8;
            if (iZzg3 == 1835557187) {
                zzedVar2.zzL(iZzd + 8);
                zzedVar2.zzM(1);
                int iZzm = zzedVar.zzm();
                zzedVar2.zzM(1);
                if (Objects.equals(str2, str6)) {
                    i15 = 0;
                    str3 = String.format("mhm1.%02X", Integer.valueOf(iZzm));
                } else {
                    i15 = 0;
                    str3 = String.format("mha1.%02X", Integer.valueOf(iZzm));
                }
                int iZzq3 = zzedVar.zzq();
                byte[] bArr = new byte[iZzq3];
                zzedVar2.zzH(bArr, i15, iZzq3);
                listZzo = listZzo == null ? zzfzo.zzo(bArr) : zzfzo.zzp(bArr, (byte[]) listZzo.get(i15));
            } else {
                str6 = str6;
                if (iZzg3 == 1835557200) {
                    zzedVar2.zzL(iZzd + 8);
                    int iZzm2 = zzedVar.zzm();
                    if (iZzm2 > 0) {
                        byte[] bArr2 = new byte[iZzm2];
                        zzedVar2.zzH(bArr2, 0, iZzm2);
                        listZzo = listZzo == null ? zzfzo.zzo(bArr2) : zzfzo.zzp((byte[]) listZzo.get(0), bArr2);
                        str3 = str8;
                    }
                    i8 = i8;
                    str3 = str8;
                } else {
                    if (iZzg3 == 1702061171) {
                        i12 = iZzd;
                        i13 = -1;
                    } else if (z2 && iZzg3 == 2002876005) {
                        int iZzd2 = zzedVar.zzd();
                        if (iZzd2 >= iZzd) {
                            str5 = null;
                            z3 = true;
                        } else {
                            str5 = null;
                            z3 = false;
                        }
                        zzacv.zzb(z3, str5);
                        while (true) {
                            if (iZzd2 - iZzd >= iZzg2) {
                                i12 = -1;
                                i13 = -1;
                                break;
                            }
                            zzedVar2.zzL(iZzd2);
                            int iZzg4 = zzedVar.zzg();
                            zzacv.zzb(iZzg4 > 0, str9);
                            String str10 = str9;
                            if (zzedVar.zzg() == 1702061171) {
                                i12 = iZzd2;
                                i13 = -1;
                                break;
                            } else {
                                iZzd2 += iZzg4;
                                str9 = str10;
                            }
                        }
                    } else {
                        if (iZzg3 == 1684103987) {
                            zzedVar2.zzL(iZzd + 8);
                            zzaiiVar.zzb = zzabr.zzc(zzedVar2, Integer.toString(i6), str, zzwVarZzb);
                        } else if (iZzg3 == 1684366131) {
                            zzedVar2.zzL(iZzd + 8);
                            zzaiiVar.zzb = zzabr.zzd(zzedVar2, Integer.toString(i6), str, zzwVarZzb);
                        } else if (iZzg3 == 1684103988) {
                            zzedVar2.zzL(iZzd + 8);
                            String string = Integer.toString(i6);
                            int i22 = zzabu.zza;
                            zzedVar2.zzM(1);
                            int iZzm3 = zzedVar.zzm() & 32;
                            zzab zzabVar = new zzab();
                            zzabVar.zzL(string);
                            zzabVar.zzZ(str7);
                            zzabVar.zzz(2);
                            zzabVar.zzaa(1 != (iZzm3 >> 5) ? 44100 : 48000);
                            zzabVar.zzF(zzwVarZzb);
                            zzabVar.zzP(str);
                            zzaiiVar.zzb = zzabVar.zzaf();
                        } else if (iZzg3 != 1684892784) {
                            if (iZzg3 == 1684305011 || iZzg3 == 1969517683) {
                                zzab zzabVar2 = new zzab();
                                zzabVar2.zzK(i6);
                                zzabVar2.zzZ(str2);
                                zzabVar2.zzz(i9);
                                i8 = i8;
                                zzabVar2.zzaa(i8);
                                zzabVar2.zzF(zzwVarZzb);
                                zzabVar2.zzP(str);
                                zzaiiVar.zzb = zzabVar2.zzaf();
                            } else if (iZzg3 == 1682927731) {
                                int i23 = iZzg2 - 8;
                                byte[] bArr3 = zzb;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i23);
                                zzedVar2.zzL(iZzd + 8);
                                zzedVar2.zzH(bArrCopyOf, bArr3.length, i23);
                                listZzo = zzadm.zze(bArrCopyOf);
                                str3 = str8;
                            } else {
                                if (iZzg3 == 1684425825) {
                                    byte[] bArr4 = new byte[iZzg2 - 8];
                                    bArr4[0] = 102;
                                    bArr4[1] = 76;
                                    bArr4[2] = 97;
                                    bArr4[3] = 67;
                                    zzedVar2.zzL(iZzd + 12);
                                    zzedVar2.zzH(bArr4, 4, iZzg2 - 12);
                                    listZzo = zzfzo.zzo(bArr4);
                                } else if (iZzg3 == 1634492771) {
                                    int i24 = iZzg2 - 12;
                                    byte[] bArr5 = new byte[i24];
                                    zzedVar2.zzL(iZzd + 12);
                                    zzedVar2.zzH(bArr5, 0, i24);
                                    int i25 = zzdd.zza;
                                    zzed zzedVar3 = new zzed(bArr5);
                                    zzedVar3.zzL(9);
                                    int iZzm4 = zzedVar3.zzm();
                                    zzedVar3.zzL(20);
                                    Pair pairCreate = Pair.create(Integer.valueOf(zzedVar3.zzp()), Integer.valueOf(iZzm4));
                                    int iIntValue2 = ((Integer) pairCreate.first).intValue();
                                    int iIntValue3 = ((Integer) pairCreate.second).intValue();
                                    zzfzo zzfzoVarZzo = zzfzo.zzo(bArr5);
                                    str3 = str8;
                                    str7 = str7;
                                    i8 = iIntValue2;
                                    listZzo = zzfzoVarZzo;
                                    i9 = iIntValue3;
                                } else if (iZzg3 == 1767990114) {
                                    zzedVar2.zzL(iZzd + 9);
                                    int iZzb = zzgcr.zzb(zzedVar.zzv());
                                    byte[] bArr6 = new byte[iZzb];
                                    zzedVar2.zzH(bArr6, 0, iZzb);
                                    listZzo = zzfzo.zzo(bArr6);
                                } else {
                                    i8 = i8;
                                }
                                str3 = str8;
                                i8 = i8;
                                str7 = str7;
                            }
                            str3 = str8;
                        } else {
                            if (i10 <= 0) {
                                throw zzbh.zza("Invalid sample rate for Dolby TrueHD MLP stream: " + i10, null);
                            }
                            str3 = str8;
                            i8 = i10;
                            i9 = 2;
                        }
                        i8 = i8;
                        str3 = str8;
                    }
                    if (i12 != i13) {
                        zzaieVarZzl = zzl(zzedVar2, i12);
                        String str11 = zzaieVarZzl.zza;
                        byte[] bArr7 = zzaieVarZzl.zzb;
                        if (bArr7 != null) {
                            if (MimeTypes.AUDIO_VORBIS.equals(str11)) {
                                zzed zzedVar4 = new zzed(bArr7);
                                int i26 = 1;
                                zzedVar4.zzM(1);
                                int i27 = 0;
                                while (true) {
                                    if (zzedVar4.zzb() <= 0) {
                                        str7 = str7;
                                        i14 = 255;
                                        break;
                                    }
                                    str7 = str7;
                                    i14 = 255;
                                    if (zzedVar4.zzf() != 255) {
                                        break;
                                    }
                                    zzedVar4.zzM(i26);
                                    i27 += 255;
                                    str7 = str7;
                                    i26 = 1;
                                }
                                int iZzm5 = i27 + zzedVar4.zzm();
                                int i28 = 0;
                                while (zzedVar4.zzb() > 0 && zzedVar4.zzf() == i14) {
                                    zzedVar4.zzM(1);
                                    i28 += i14;
                                }
                                int iZzm6 = i28 + zzedVar4.zzm();
                                byte[] bArr8 = new byte[iZzm5];
                                int iZzd3 = zzedVar4.zzd();
                                System.arraycopy(bArr7, iZzd3, bArr8, 0, iZzm5);
                                int i29 = iZzd3 + iZzm5 + iZzm6;
                                int length = bArr7.length - i29;
                                byte[] bArr9 = new byte[length];
                                System.arraycopy(bArr7, i29, bArr9, 0, length);
                                listZzo = zzfzo.zzp(bArr8, bArr9);
                            } else {
                                str7 = str7;
                                if (MimeTypes.AUDIO_AAC.equals(str11)) {
                                    zzabm zzabmVarZza = zzabo.zza(bArr7);
                                    i8 = zzabmVarZza.zza;
                                    i9 = zzabmVarZza.zzb;
                                    str4 = zzabmVarZza.zzc;
                                } else {
                                    str4 = str8;
                                }
                                listZzo = zzfzo.zzo(bArr7);
                                str3 = str4;
                            }
                            str2 = str11;
                        } else {
                            str7 = str7;
                        }
                        str3 = str8;
                        str2 = str11;
                    } else {
                        str3 = str8;
                    }
                }
                iZzd += iZzg2;
                zzedVar2 = zzedVar;
                i16 = i4;
                str7 = str7;
                str8 = str3;
                str6 = str6;
                i17 = i5;
            }
            i8 = i8;
            iZzd += iZzg2;
            zzedVar2 = zzedVar;
            i16 = i4;
            str7 = str7;
            str8 = str3;
            str6 = str6;
            i17 = i5;
        }
        if (zzaiiVar.zzb != null || str2 == null) {
            return;
        }
        zzab zzabVar3 = new zzab();
        zzabVar3.zzK(i6);
        zzabVar3.zzZ(str2);
        zzabVar3.zzA(str8);
        zzabVar3.zzz(i9);
        zzabVar3.zzaa(i8);
        zzabVar3.zzT(i21);
        zzabVar3.zzM(listZzo);
        zzabVar3.zzF(zzwVarZzb);
        zzabVar3.zzP(str);
        if (zzaieVarZzl != null) {
            zzabVar3.zzy(zzgcr.zze(zzaieVarZzl.zzc));
            zzabVar3.zzU(zzgcr.zze(zzaieVarZzl.zzd));
        }
        zzaiiVar.zzb = zzabVar3.zzaf();
    }
}
