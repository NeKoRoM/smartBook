package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class zzagk {
    public static final zzagi zza = new Object() { // from class: com.google.android.gms.internal.ads.zzagi
    };

    /* JADX WARN: Code duplicated, block: B:30:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x0104  */
    /* JADX WARN: Code duplicated, block: B:58:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00fe A[SYNTHETIC] */
    @Nullable
    public static final zzbd zza(byte[] bArr, int i3, zzagi zzagiVar, zzafm zzafmVar) {
        boolean z2;
        zzagj zzagjVar;
        int i4;
        int iZze;
        zzagl zzaglVarZzl;
        ArrayList arrayList = new ArrayList();
        zzed zzedVar = new zzed(bArr, i3);
        boolean z3 = false;
        if (zzedVar.zzb() < 10) {
            zzdt.zzf("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iZzo = zzedVar.zzo();
            if (iZzo == 4801587) {
                int iZzm = zzedVar.zzm();
                zzedVar.zzM(1);
                int iZzm2 = zzedVar.zzm();
                int iZzl = zzedVar.zzl();
                if (iZzm != 2) {
                    if (iZzm == 3) {
                        if ((iZzm2 & 64) != 0) {
                            int iZzg = zzedVar.zzg();
                            zzedVar.zzM(iZzg);
                            iZzl -= iZzg + 4;
                        }
                    } else if (iZzm == 4) {
                        if ((iZzm2 & 64) != 0) {
                            int iZzl2 = zzedVar.zzl();
                            zzedVar.zzM(iZzl2 - 4);
                            iZzl -= iZzl2;
                        }
                        if ((iZzm2 & 16) != 0) {
                            iZzl -= 10;
                        }
                    } else {
                        zzdt.zzf("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iZzm);
                    }
                    if (iZzm < 4) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    zzagjVar = new zzagj(iZzm, z2, iZzl);
                } else if ((iZzm2 & 64) != 0) {
                    zzdt.zzf("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                } else {
                    if (iZzm < 4 || (iZzm2 & 128) == 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    zzagjVar = new zzagj(iZzm, z2, iZzl);
                }
                if (zzagjVar == null) {
                    return null;
                }
                int iZzd = zzedVar.zzd();
                i4 = zzagjVar.zza == 2 ? 6 : 10;
                iZze = zzagjVar.zzc;
                if (zzagjVar.zzb) {
                    iZze = zze(zzedVar, zzagjVar.zzc);
                }
                zzedVar.zzK(iZzd + iZze);
                if (!zzj(zzedVar, zzagjVar.zza, i4, false)) {
                    if (zzagjVar.zza == 4 || !zzj(zzedVar, 4, i4, true)) {
                        zzdt.zzf("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + zzagjVar.zza);
                        return null;
                    }
                    z3 = true;
                }
                while (zzedVar.zzb() >= i4) {
                    zzaglVarZzl = zzl(zzagjVar.zza, zzedVar, z3, i4, zzagiVar);
                    if (zzaglVarZzl != null) {
                        arrayList.add(zzaglVarZzl);
                    }
                }
                return new zzbd(arrayList);
            }
            zzdt.zzf("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iZzo))));
        }
        zzagjVar = null;
        if (zzagjVar == null) {
            return null;
        }
        int iZzd2 = zzedVar.zzd();
        if (zzagjVar.zza == 2) {
        }
        iZze = zzagjVar.zzc;
        if (zzagjVar.zzb) {
            iZze = zze(zzedVar, zzagjVar.zzc);
        }
        zzedVar.zzK(iZzd2 + iZze);
        if (!zzj(zzedVar, zzagjVar.zza, i4, false)) {
            if (zzagjVar.zza == 4) {
            }
            zzdt.zzf("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + zzagjVar.zza);
            return null;
        }
        while (zzedVar.zzb() >= i4) {
            zzaglVarZzl = zzl(zzagjVar.zza, zzedVar, z3, i4, zzagiVar);
            if (zzaglVarZzl != null) {
                arrayList.add(zzaglVarZzl);
            }
        }
        return new zzbd(arrayList);
    }

    private static int zzb(int i3) {
        return (i3 == 0 || i3 == 3) ? 1 : 2;
    }

    private static int zzc(byte[] bArr, int i3, int i4) {
        int iZzd = zzd(bArr, i3);
        if (i4 == 0 || i4 == 3) {
            return iZzd;
        }
        while (true) {
            int length = bArr.length;
            if (iZzd >= length - 1) {
                return length;
            }
            int i5 = iZzd + 1;
            if ((iZzd - i3) % 2 == 0 && bArr[i5] == 0) {
                return iZzd;
            }
            iZzd = zzd(bArr, i5);
        }
    }

    private static int zzd(byte[] bArr, int i3) {
        while (true) {
            int length = bArr.length;
            if (i3 >= length) {
                return length;
            }
            if (bArr[i3] == 0) {
                return i3;
            }
            i3++;
        }
    }

    private static int zze(zzed zzedVar, int i3) {
        byte[] bArrZzN = zzedVar.zzN();
        int iZzd = zzedVar.zzd();
        int i4 = iZzd;
        while (true) {
            int i5 = i4 + 1;
            if (i5 >= iZzd + i3) {
                return i3;
            }
            if ((bArrZzN[i4] & 255) == 255 && bArrZzN[i5] == 0) {
                System.arraycopy(bArrZzN, i4 + 2, bArrZzN, i5, (i3 - (i4 - iZzd)) - 2);
                i3--;
            }
            i4 = i5;
        }
    }

    private static zzfzo zzf(byte[] bArr, int i3, int i4) {
        if (i4 >= bArr.length) {
            return zzfzo.zzo("");
        }
        zzfzl zzfzlVar = new zzfzl();
        int iZzc = zzc(bArr, i4, i3);
        while (i4 < iZzc) {
            zzfzlVar.zzf(new String(bArr, i4, iZzc - i4, zzi(i3)));
            i4 = zzb(i3) + iZzc;
            iZzc = zzc(bArr, i4, i3);
        }
        zzfzo zzfzoVarZzi = zzfzlVar.zzi();
        return zzfzoVarZzi.isEmpty() ? zzfzo.zzo("") : zzfzoVarZzi;
    }

    private static String zzg(byte[] bArr, int i3, int i4, Charset charset) {
        return (i4 <= i3 || i4 > bArr.length) ? "" : new String(bArr, i3, i4 - i3, charset);
    }

    private static String zzh(int i3, int i4, int i5, int i6, int i7) {
        return i3 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7));
    }

    private static Charset zzi(int i3) {
        if (i3 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i3 != 2) {
            return i3 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006c A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004a, B:25:0x006c, B:29:0x0072, B:41:0x008e, B:42:0x0090, B:45:0x0096, B:48:0x00a0, B:31:0x007c, B:35:0x0083, B:10:0x0025), top: B:54:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004a, B:25:0x006c, B:29:0x0072, B:41:0x008e, B:42:0x0090, B:45:0x0096, B:48:0x00a0, B:31:0x007c, B:35:0x0083, B:10:0x0025), top: B:54:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x008a  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004a, B:25:0x006c, B:29:0x0072, B:41:0x008e, B:42:0x0090, B:45:0x0096, B:48:0x00a0, B:31:0x007c, B:35:0x0083, B:10:0x0025), top: B:54:0x0008 }] */
    private static boolean zzj(zzed zzedVar, int i3, int i4, boolean z2) {
        boolean z3;
        int iZzo;
        long jZzo;
        int iZzq;
        int i5;
        int iZzd = zzedVar.zzd();
        while (true) {
            try {
                z3 = true;
                z3 = true;
                int i6 = 1;
                int i7 = 1;
                if (zzedVar.zzb() >= i4) {
                    if (i3 >= 3) {
                        iZzo = zzedVar.zzg();
                        jZzo = zzedVar.zzu();
                        iZzq = zzedVar.zzq();
                    } else {
                        iZzo = zzedVar.zzo();
                        jZzo = zzedVar.zzo();
                        iZzq = 0;
                    }
                    if (iZzo != 0 || jZzo != 0 || iZzq != 0) {
                        if (i3 != 4 || z2) {
                            if (i3 == 4) {
                                if ((iZzq & 64) != 0) {
                                    i6 = 0;
                                }
                                int i8 = i6;
                                i7 = iZzq & 1;
                                i5 = i8;
                            } else {
                                if (i3 == 3) {
                                    if ((iZzq & 32) != 0) {
                                        i5 = 1;
                                    } else {
                                        i5 = 0;
                                    }
                                    if ((iZzq & 128) != 0) {
                                    }
                                } else {
                                    i5 = 0;
                                }
                                i7 = 0;
                            }
                            if (i7 != 0) {
                                i5 += 4;
                            }
                            if (jZzo >= i5 && zzedVar.zzb() >= jZzo) {
                                zzedVar.zzM((int) jZzo);
                            }
                        } else if ((8421504 & jZzo) == 0) {
                            long j3 = ((jZzo >> 16) & 255) << 14;
                            jZzo = ((jZzo >> 24) << 21) | j3 | (jZzo & 255) | (((jZzo >> 8) & 255) << 7);
                            if (i3 == 4) {
                                if ((iZzq & 64) != 0) {
                                    i6 = 0;
                                }
                                int i9 = i6;
                                i7 = iZzq & 1;
                                i5 = i9;
                            } else {
                                if (i3 == 3) {
                                    if ((iZzq & 32) != 0) {
                                        i5 = 1;
                                    } else {
                                        i5 = 0;
                                    }
                                    if ((iZzq & 128) != 0) {
                                    }
                                } else {
                                    i5 = 0;
                                }
                                i7 = 0;
                            }
                            if (i7 != 0) {
                                i5 += 4;
                            }
                            if (jZzo >= i5) {
                                zzedVar.zzM((int) jZzo);
                            }
                        }
                        z3 = false;
                        break;
                    }
                    break;
                }
                break;
            } catch (Throwable th) {
                zzedVar.zzL(iZzd);
                throw th;
            }
        }
        zzedVar.zzL(iZzd);
        return z3;
    }

    private static byte[] zzk(byte[] bArr, int i3, int i4) {
        return i4 <= i3 ? zzen.zzf : Arrays.copyOfRange(bArr, i3, i4);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 15321. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @androidx.annotation.Nullable
    private static com.google.android.gms.internal.ads.zzagl zzl(int r35, com.google.android.gms.internal.ads.zzed r36, boolean r37, int r38, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzagi r39) {
        /*
            Method dump skipped, instruction units count: 1532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzagk.zzl(int, com.google.android.gms.internal.ads.zzed, boolean, int, com.google.android.gms.internal.ads.zzagi):com.google.android.gms.internal.ads.zzagl");
    }
}
