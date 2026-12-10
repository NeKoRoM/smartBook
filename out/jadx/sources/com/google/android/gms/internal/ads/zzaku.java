package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.protobuf.DescriptorProtos;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzaku implements zzaki {
    private static final byte[] zza = {0, 7, 8, Ascii.f52489SI};
    private static final byte[] zzb = {0, 119, -120, -1};
    private static final byte[] zzc = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    private final Paint zzd;
    private final Paint zze;
    private final Canvas zzf;
    private final zzakn zzg;
    private final zzakm zzh;
    private final zzakt zzi;
    private Bitmap zzj;

    public zzaku(List list) {
        zzed zzedVar = new zzed((byte[]) list.get(0));
        int iZzq = zzedVar.zzq();
        int iZzq2 = zzedVar.zzq();
        Paint paint = new Paint();
        this.zzd = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.zze = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.zzf = new Canvas();
        this.zzg = new zzakn(719, 575, 0, 719, 0, 575);
        this.zzh = new zzakm(0, zzg(), zzh(), zzi());
        this.zzi = new zzakt(iZzq, iZzq2);
    }

    private static int zzb(int i3, int i4, int i5, int i6) {
        return (i3 << 24) | (i4 << 16) | (i5 << 8) | i6;
    }

    private static zzakm zzc(zzec zzecVar, int i3) {
        int[] iArr;
        int iZzd;
        int iZzd2;
        int iZzd3;
        int iZzd4;
        int i4 = 8;
        int iZzd5 = zzecVar.zzd(8);
        zzecVar.zzn(8);
        int[] iArrZzg = zzg();
        int[] iArrZzh = zzh();
        int[] iArrZzi = zzi();
        int i5 = i3 - 2;
        while (i5 > 0) {
            int iZzd6 = zzecVar.zzd(i4);
            int iZzd7 = zzecVar.zzd(i4);
            if ((iZzd7 & 128) != 0) {
                iArr = iArrZzg;
            } else {
                iArr = (iZzd7 & 64) != 0 ? iArrZzh : iArrZzi;
            }
            if ((iZzd7 & 1) != 0) {
                iZzd3 = zzecVar.zzd(i4);
                iZzd4 = zzecVar.zzd(i4);
                iZzd = zzecVar.zzd(i4);
                iZzd2 = zzecVar.zzd(i4);
                i5 -= 6;
            } else {
                int iZzd8 = zzecVar.zzd(6) << 2;
                int iZzd9 = zzecVar.zzd(4) << 4;
                i5 -= 4;
                iZzd = zzecVar.zzd(4) << 4;
                iZzd2 = zzecVar.zzd(2) << 6;
                iZzd3 = iZzd8;
                iZzd4 = iZzd9;
            }
            if (iZzd3 == 0) {
                iZzd2 = 255;
            }
            if (iZzd3 == 0) {
                iZzd = 0;
            }
            if (iZzd3 == 0) {
                iZzd4 = 0;
            }
            double d3 = iZzd3;
            double d4 = iZzd4 - 128;
            double d5 = iZzd - 128;
            iArr[iZzd6] = zzb((byte) (255 - (iZzd2 & 255)), Math.max(0, Math.min((int) (d3 + (1.402d * d4)), 255)), Math.max(0, Math.min((int) ((d3 - (0.34414d * d5)) - (d4 * 0.71414d)), 255)), Math.max(0, Math.min((int) (d3 + (d5 * 1.772d)), 255)));
            iZzd5 = iZzd5;
            i4 = 8;
        }
        return new zzakm(iZzd5, iArrZzg, iArrZzh, iArrZzi);
    }

    private static zzako zzd(zzec zzecVar) {
        byte[] bArr;
        int iZzd = zzecVar.zzd(16);
        zzecVar.zzn(4);
        int iZzd2 = zzecVar.zzd(2);
        boolean zZzp = zzecVar.zzp();
        zzecVar.zzn(1);
        byte[] bArr2 = zzen.zzf;
        if (iZzd2 != 1) {
            if (iZzd2 == 0) {
                int iZzd3 = zzecVar.zzd(16);
                int iZzd4 = zzecVar.zzd(16);
                if (iZzd3 > 0) {
                    bArr2 = new byte[iZzd3];
                    zzecVar.zzi(bArr2, 0, iZzd3);
                }
                if (iZzd4 > 0) {
                    bArr = new byte[iZzd4];
                    zzecVar.zzi(bArr, 0, iZzd4);
                }
            }
            return new zzako(iZzd, zZzp, bArr2, bArr);
        }
        zzecVar.zzn(zzecVar.zzd(8) * 16);
        bArr = bArr2;
        return new zzako(iZzd, zZzp, bArr2, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0215  */
    /* JADX WARN: Code duplicated, block: B:118:0x0224 A[LOOP:3: B:88:0x016c->B:118:0x0224, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x021e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x013b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0148 A[LOOP:2: B:40:0x00ac->B:75:0x0148, LOOP_END] */
    private static void zze(byte[] bArr, int[] iArr, int i3, int i4, int i5, @Nullable Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        int iZzd;
        int i6;
        int iZzd2;
        int iZzd3;
        boolean z2;
        int iZzd4;
        zzec zzecVar = new zzec(bArr, bArr.length);
        int i7 = i4;
        int i8 = i5;
        byte[] bArrZzf = null;
        byte[] bArrZzf2 = null;
        byte[] bArrZzf3 = null;
        while (zzecVar.zza() != 0) {
            int i9 = 8;
            int iZzd5 = zzecVar.zzd(8);
            if (iZzd5 != 240) {
                int i10 = 4;
                int i11 = 2;
                switch (iZzd5) {
                    case 16:
                        int i12 = 1;
                        if (i3 == 3) {
                            if (bArrZzf == null) {
                                bArr3 = zzb;
                                bArr2 = bArr3;
                            } else {
                                bArr2 = bArrZzf;
                            }
                        } else if (i3 != 2) {
                            bArr2 = null;
                        } else if (bArrZzf3 == null) {
                            bArr3 = zza;
                            bArr2 = bArr3;
                        } else {
                            bArr2 = bArrZzf3;
                        }
                        int i13 = i7;
                        boolean z3 = false;
                        while (true) {
                            int iZzd6 = zzecVar.zzd(2);
                            if (iZzd6 == 0) {
                                if (zzecVar.zzp()) {
                                    iZzd = zzecVar.zzd(3) + 3;
                                    iZzd6 = zzecVar.zzd(2);
                                    z3 = z3;
                                } else if (zzecVar.zzp()) {
                                    iZzd6 = 0;
                                } else {
                                    int iZzd7 = zzecVar.zzd(2);
                                    if (iZzd7 == 0) {
                                        iZzd6 = 0;
                                        iZzd = 0;
                                        z3 = true;
                                    } else if (iZzd7 == i12) {
                                        z3 = z3;
                                        iZzd6 = 0;
                                        iZzd = 2;
                                    } else if (iZzd7 == 2) {
                                        iZzd = zzecVar.zzd(4) + 12;
                                        iZzd6 = zzecVar.zzd(2);
                                        z3 = z3;
                                    } else if (iZzd7 != 3) {
                                        z3 = z3;
                                        iZzd6 = 0;
                                        iZzd = 0;
                                    } else {
                                        iZzd = zzecVar.zzd(8) + 29;
                                        iZzd6 = zzecVar.zzd(2);
                                        z3 = z3;
                                    }
                                }
                                if (iZzd == 0 && paint != null) {
                                    int i14 = i8 + 1;
                                    float f3 = i8;
                                    if (bArr2 != 0) {
                                        iZzd6 = bArr2[iZzd6];
                                    }
                                    paint.setColor(iArr[iZzd6]);
                                    canvas.drawRect(i13, f3, i13 + iZzd, i14, paint);
                                }
                                i13 += iZzd;
                                if (z3) {
                                    zzecVar.zzf();
                                    i7 = i13;
                                } else {
                                    z3 = z3;
                                    i12 = 1;
                                }
                                break;
                            }
                            iZzd = 1;
                            if (iZzd == 0) {
                            }
                            i13 += iZzd;
                            if (z3) {
                                zzecVar.zzf();
                                i7 = i13;
                            } else {
                                z3 = z3;
                                i12 = 1;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr4 = i3 == 3 ? bArrZzf2 == null ? zzc : bArrZzf2 : null;
                        int i15 = i7;
                        boolean z4 = false;
                        while (true) {
                            int iZzd8 = zzecVar.zzd(i10);
                            if (iZzd8 == 0) {
                                if (zzecVar.zzp()) {
                                    if (zzecVar.zzp()) {
                                        int iZzd9 = zzecVar.zzd(i11);
                                        if (iZzd9 == 0) {
                                            iZzd8 = 0;
                                        } else if (iZzd9 == 1) {
                                            z4 = z4;
                                            iZzd8 = 0;
                                            i6 = 2;
                                        } else if (iZzd9 == i11) {
                                            iZzd2 = zzecVar.zzd(i10) + 9;
                                            iZzd3 = zzecVar.zzd(i10);
                                        } else if (iZzd9 != 3) {
                                            z4 = z4;
                                            iZzd8 = 0;
                                            i6 = 0;
                                        } else {
                                            iZzd2 = zzecVar.zzd(i9) + 25;
                                            iZzd3 = zzecVar.zzd(i10);
                                        }
                                    } else {
                                        iZzd2 = zzecVar.zzd(i11) + i10;
                                        iZzd3 = zzecVar.zzd(i10);
                                    }
                                    z4 = z4;
                                    i6 = iZzd2;
                                    iZzd8 = iZzd3;
                                } else {
                                    int iZzd10 = zzecVar.zzd(3);
                                    if (iZzd10 != 0) {
                                        z4 = z4;
                                        i6 = iZzd10 + 2;
                                        iZzd8 = 0;
                                    } else {
                                        iZzd8 = 0;
                                        z4 = true;
                                        i6 = 0;
                                    }
                                }
                                if (i6 == 0 && paint != null) {
                                    int i16 = i8 + 1;
                                    float f4 = i8;
                                    if (bArr4 != 0) {
                                        iZzd8 = bArr4[iZzd8];
                                    }
                                    paint.setColor(iArr[iZzd8]);
                                    canvas.drawRect(i15, f4, i15 + i6, i16, paint);
                                }
                                i15 += i6;
                                if (z4) {
                                    zzecVar.zzf();
                                    i7 = i15;
                                } else {
                                    z4 = z4;
                                    i11 = 2;
                                    i10 = 4;
                                    i9 = 8;
                                }
                                break;
                            }
                            i6 = 1;
                            if (i6 == 0) {
                            }
                            i15 += i6;
                            if (z4) {
                                zzecVar.zzf();
                                i7 = i15;
                            } else {
                                z4 = z4;
                                i11 = 2;
                                i10 = 4;
                                i9 = 8;
                            }
                            break;
                        }
                        break;
                    case 18:
                        int i17 = i7;
                        boolean z5 = false;
                        while (true) {
                            int iZzd11 = zzecVar.zzd(8);
                            if (iZzd11 != 0) {
                                z2 = z5;
                                iZzd4 = 1;
                            } else if (zzecVar.zzp()) {
                                z2 = z5;
                                iZzd4 = zzecVar.zzd(7);
                                iZzd11 = zzecVar.zzd(8);
                            } else {
                                int iZzd12 = zzecVar.zzd(7);
                                if (iZzd12 != 0) {
                                    z2 = z5;
                                    iZzd4 = iZzd12;
                                    iZzd11 = 0;
                                } else {
                                    iZzd11 = 0;
                                    z2 = true;
                                    iZzd4 = 0;
                                }
                            }
                            if (iZzd4 != 0 && paint != null) {
                                paint.setColor(iArr[iZzd11]);
                                canvas.drawRect(i17, i8, i17 + iZzd4, i8 + 1, paint);
                            }
                            i17 += iZzd4;
                            if (z2) {
                                i7 = i17;
                            } else {
                                z5 = z2;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (iZzd5) {
                            case 32:
                                bArrZzf3 = zzf(4, 4, zzecVar);
                                break;
                            case 33:
                                bArrZzf = zzf(4, 8, zzecVar);
                                break;
                            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                                bArrZzf2 = zzf(16, 8, zzecVar);
                                break;
                        }
                        break;
                }
            } else {
                i8 += 2;
                i7 = i4;
            }
        }
    }

    private static byte[] zzf(int i3, int i4, zzec zzecVar) {
        byte[] bArr = new byte[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            bArr[i5] = (byte) zzecVar.zzd(i4);
        }
        return bArr;
    }

    private static int[] zzg() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] zzh() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i3 = 1; i3 < 16; i3++) {
            int i4 = i3 & 4;
            int i5 = i3 & 2;
            int i6 = i3 & 1;
            if (i3 < 8) {
                iArr[i3] = zzb(255, 1 != i6 ? 0 : 255, i5 != 0 ? 255 : 0, i4 != 0 ? 255 : 0);
            } else {
                iArr[i3] = zzb(255, 1 != i6 ? 0 : 127, i5 != 0 ? 127 : 0, i4 == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] zzi() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            if (i3 < 8) {
                iArr[i3] = zzb(63, 1 != (i3 & 1) ? 0 : 255, (i3 & 2) != 0 ? 255 : 0, (i3 & 4) == 0 ? 0 : 255);
            } else {
                int i4 = i3 & 136;
                if (i4 == 0) {
                    iArr[i3] = zzb(255, (1 != (i3 & 1) ? 0 : 85) + ((i3 & 16) != 0 ? 170 : 0), ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0), ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170));
                } else if (i4 == 8) {
                    iArr[i3] = zzb(127, (1 != (i3 & 1) ? 0 : 85) + ((i3 & 16) != 0 ? 170 : 0), ((i3 & 2) != 0 ? 85 : 0) + ((i3 & 32) != 0 ? 170 : 0), ((i3 & 4) == 0 ? 0 : 85) + ((i3 & 64) == 0 ? 0 : 170));
                } else if (i4 == 128) {
                    iArr[i3] = zzb(255, (1 != (i3 & 1) ? 0 : 43) + 127 + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + 127 + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + 127 + ((i3 & 64) == 0 ? 0 : 85));
                } else if (i4 == 136) {
                    iArr[i3] = zzb(255, (1 != (i3 & 1) ? 0 : 43) + ((i3 & 16) != 0 ? 85 : 0), ((i3 & 2) != 0 ? 43 : 0) + ((i3 & 32) != 0 ? 85 : 0), ((i3 & 4) == 0 ? 0 : 43) + ((i3 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    @Override // com.google.android.gms.internal.ads.zzaki
    public final void zza(byte[] bArr, int i3, int i4, zzakh zzakhVar, zzdg zzdgVar) {
        zzaka zzakaVar;
        zzakr zzakrVar;
        int i5;
        int iZzd;
        int iZzd2;
        int iZzd3;
        int iZzd4;
        int i6;
        int iZzd5;
        zzec zzecVar = new zzec(bArr, i3 + i4);
        zzecVar.zzl(i3);
        while (zzecVar.zza() >= 48 && zzecVar.zzd(8) == 15) {
            zzakt zzaktVar = this.zzi;
            int iZzd6 = zzecVar.zzd(8);
            int iZzd7 = zzecVar.zzd(16);
            int iZzd8 = zzecVar.zzd(16);
            int iZzb = zzecVar.zzb() + iZzd8;
            if (iZzd8 * 8 > zzecVar.zza()) {
                zzdt.zzf("DvbParser", "Data field length exceeds limit");
                zzecVar.zzn(zzecVar.zza());
            } else {
                switch (iZzd6) {
                    case 16:
                        if (iZzd7 == zzaktVar.zza) {
                            zzakp zzakpVar = zzaktVar.zzi;
                            int iZzd9 = zzecVar.zzd(8);
                            int iZzd10 = zzecVar.zzd(4);
                            int iZzd11 = zzecVar.zzd(2);
                            zzecVar.zzn(2);
                            SparseArray sparseArray = new SparseArray();
                            for (int i7 = iZzd8 - 2; i7 > 0; i7 -= 6) {
                                int iZzd12 = zzecVar.zzd(8);
                                zzecVar.zzn(8);
                                sparseArray.put(iZzd12, new zzakq(zzecVar.zzd(16), zzecVar.zzd(16)));
                            }
                            zzakp zzakpVar2 = new zzakp(iZzd9, iZzd10, iZzd11, sparseArray);
                            if (zzakpVar2.zzb != 0) {
                                zzaktVar.zzi = zzakpVar2;
                                zzaktVar.zzc.clear();
                                zzaktVar.zzd.clear();
                                zzaktVar.zze.clear();
                            } else if (zzakpVar != null) {
                                if (zzakpVar.zza != zzakpVar2.zza) {
                                    zzaktVar.zzi = zzakpVar2;
                                }
                            }
                        }
                        break;
                    case 17:
                        zzakp zzakpVar3 = zzaktVar.zzi;
                        if (iZzd7 == zzaktVar.zza && zzakpVar3 != null) {
                            int iZzd13 = zzecVar.zzd(8);
                            zzecVar.zzn(4);
                            boolean zZzp = zzecVar.zzp();
                            zzecVar.zzn(3);
                            int iZzd14 = zzecVar.zzd(16);
                            int iZzd15 = zzecVar.zzd(16);
                            int iZzd16 = zzecVar.zzd(3);
                            int iZzd17 = zzecVar.zzd(3);
                            zzecVar.zzn(2);
                            int iZzd18 = zzecVar.zzd(8);
                            int iZzd19 = zzecVar.zzd(8);
                            int iZzd20 = zzecVar.zzd(4);
                            int iZzd21 = zzecVar.zzd(2);
                            zzecVar.zzn(2);
                            int i8 = iZzd8 - 10;
                            SparseArray sparseArray2 = new SparseArray();
                            while (i8 > 0) {
                                int iZzd22 = zzecVar.zzd(16);
                                int iZzd23 = zzecVar.zzd(2);
                                int iZzd24 = zzecVar.zzd(2);
                                int iZzd25 = zzecVar.zzd(12);
                                zzecVar.zzn(4);
                                int iZzd26 = zzecVar.zzd(12);
                                int i9 = i8 - 6;
                                if (iZzd23 == 1) {
                                    i8 -= 8;
                                    i5 = iZzd23;
                                    iZzd = zzecVar.zzd(8);
                                    iZzd2 = zzecVar.zzd(8);
                                } else if (iZzd23 == 2) {
                                    iZzd23 = 2;
                                    i8 -= 8;
                                    i5 = iZzd23;
                                    iZzd = zzecVar.zzd(8);
                                    iZzd2 = zzecVar.zzd(8);
                                } else {
                                    i5 = iZzd23;
                                    i8 = i9;
                                    iZzd = 0;
                                    iZzd2 = 0;
                                }
                                sparseArray2.put(iZzd22, new zzaks(i5, iZzd24, iZzd25, iZzd26, iZzd, iZzd2));
                            }
                            zzakr zzakrVar2 = new zzakr(iZzd13, zZzp, iZzd14, iZzd15, iZzd16, iZzd17, iZzd18, iZzd19, iZzd20, iZzd21, sparseArray2);
                            if (zzakpVar3.zzb == 0 && (zzakrVar = (zzakr) zzaktVar.zzc.get(zzakrVar2.zza)) != null) {
                                int i10 = 0;
                                while (true) {
                                    SparseArray sparseArray3 = zzakrVar.zzj;
                                    if (i10 < sparseArray3.size()) {
                                        zzakrVar2.zzj.put(sparseArray3.keyAt(i10), (zzaks) sparseArray3.valueAt(i10));
                                        i10++;
                                    }
                                }
                            }
                            zzaktVar.zzc.put(zzakrVar2.zza, zzakrVar2);
                        }
                        break;
                    case 18:
                        if (iZzd7 == zzaktVar.zza) {
                            zzakm zzakmVarZzc = zzc(zzecVar, iZzd8);
                            zzaktVar.zzd.put(zzakmVarZzc.zza, zzakmVarZzc);
                        } else if (iZzd7 == zzaktVar.zzb) {
                            zzakm zzakmVarZzc2 = zzc(zzecVar, iZzd8);
                            zzaktVar.zzf.put(zzakmVarZzc2.zza, zzakmVarZzc2);
                        }
                        break;
                    case 19:
                        if (iZzd7 == zzaktVar.zza) {
                            zzako zzakoVarZzd = zzd(zzecVar);
                            zzaktVar.zze.put(zzakoVarZzd.zza, zzakoVarZzd);
                        } else if (iZzd7 == zzaktVar.zzb) {
                            zzako zzakoVarZzd2 = zzd(zzecVar);
                            zzaktVar.zzg.put(zzakoVarZzd2.zza, zzakoVarZzd2);
                        }
                        break;
                    case 20:
                        if (iZzd7 == zzaktVar.zza) {
                            zzecVar.zzn(4);
                            boolean zZzp2 = zzecVar.zzp();
                            zzecVar.zzn(3);
                            int iZzd27 = zzecVar.zzd(16);
                            int iZzd28 = zzecVar.zzd(16);
                            if (zZzp2) {
                                int iZzd29 = zzecVar.zzd(16);
                                iZzd3 = zzecVar.zzd(16);
                                iZzd5 = zzecVar.zzd(16);
                                iZzd4 = zzecVar.zzd(16);
                                i6 = iZzd29;
                            } else {
                                iZzd3 = iZzd27;
                                iZzd4 = iZzd28;
                                i6 = 0;
                                iZzd5 = 0;
                            }
                            zzaktVar.zzh = new zzakn(iZzd27, iZzd28, i6, iZzd3, iZzd5, iZzd4);
                        }
                        break;
                }
                zzecVar.zzo(iZzb - zzecVar.zzb());
            }
        }
        zzakt zzaktVar2 = this.zzi;
        zzakp zzakpVar4 = zzaktVar2.zzi;
        if (zzakpVar4 == null) {
            zzakaVar = new zzaka(zzfzo.zzn(), C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        } else {
            zzakn zzaknVar = zzaktVar2.zzh;
            if (zzaknVar == null) {
                zzaknVar = this.zzg;
            }
            Bitmap bitmap = this.zzj;
            if (bitmap == null || zzaknVar.zza + 1 != bitmap.getWidth() || zzaknVar.zzb + 1 != this.zzj.getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(zzaknVar.zza + 1, zzaknVar.zzb + 1, Bitmap.Config.ARGB_8888);
                this.zzj = bitmapCreateBitmap;
                this.zzf.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList = new ArrayList();
            SparseArray sparseArray4 = zzakpVar4.zzc;
            int i11 = 0;
            while (i11 < sparseArray4.size()) {
                this.zzf.save();
                zzakq zzakqVar = (zzakq) sparseArray4.valueAt(i11);
                zzakr zzakrVar3 = (zzakr) this.zzi.zzc.get(sparseArray4.keyAt(i11));
                int i12 = zzakqVar.zza + zzaknVar.zzc;
                int i13 = zzakqVar.zzb + zzaknVar.zze;
                this.zzf.clipRect(i12, i13, Math.min(zzakrVar3.zzc + i12, zzaknVar.zzd), Math.min(zzakrVar3.zzd + i13, zzaknVar.zzf));
                zzakm zzakmVar = (zzakm) this.zzi.zzd.get(zzakrVar3.zzf);
                if (zzakmVar == null) {
                    zzakmVar = (zzakm) this.zzi.zzf.get(zzakrVar3.zzf);
                    if (zzakmVar == null) {
                        zzakmVar = this.zzh;
                    }
                }
                SparseArray sparseArray5 = zzakrVar3.zzj;
                int i14 = 0;
                while (i14 < sparseArray5.size()) {
                    int iKeyAt = sparseArray5.keyAt(i14);
                    zzaks zzaksVar = (zzaks) sparseArray5.valueAt(i14);
                    zzako zzakoVar = (zzako) this.zzi.zze.get(iKeyAt);
                    if (zzakoVar == null) {
                        zzakoVar = (zzako) this.zzi.zzg.get(iKeyAt);
                    }
                    if (zzakoVar != null) {
                        Paint paint = zzakoVar.zzb ? null : this.zzd;
                        int i15 = zzakrVar3.zze;
                        int i16 = zzaksVar.zza + i12;
                        int i17 = zzaksVar.zzb + i13;
                        Canvas canvas = this.zzf;
                        int[] iArr = i15 == 3 ? zzakmVar.zzd : i15 == 2 ? zzakmVar.zzc : zzakmVar.zzb;
                        Paint paint2 = paint;
                        zze(zzakoVar.zzc, iArr, i15, i16, i17, paint2, canvas);
                        zze(zzakoVar.zzd, iArr, i15, i16, i17 + 1, paint2, canvas);
                    }
                    i14++;
                    sparseArray4 = sparseArray4;
                    sparseArray5 = sparseArray5;
                    i11 = i11;
                }
                SparseArray sparseArray6 = sparseArray4;
                int i18 = i11;
                float f3 = i13;
                float f4 = i12;
                if (zzakrVar3.zzb) {
                    int i19 = zzakrVar3.zze;
                    this.zze.setColor(i19 == 3 ? zzakmVar.zzd[zzakrVar3.zzg] : i19 == 2 ? zzakmVar.zzc[zzakrVar3.zzh] : zzakmVar.zzb[zzakrVar3.zzi]);
                    this.zzf.drawRect(f4, f3, zzakrVar3.zzc + i12, zzakrVar3.zzd + i13, this.zze);
                }
                zzcr zzcrVar = new zzcr();
                zzcrVar.zzc(Bitmap.createBitmap(this.zzj, i12, i13, zzakrVar3.zzc, zzakrVar3.zzd));
                zzcrVar.zzh(f4 / zzaknVar.zza);
                zzcrVar.zzi(0);
                zzcrVar.zze(f3 / zzaknVar.zzb, 0);
                zzcrVar.zzf(0);
                zzcrVar.zzk(zzakrVar3.zzc / zzaknVar.zza);
                zzcrVar.zzd(zzakrVar3.zzd / zzaknVar.zzb);
                arrayList.add(zzcrVar.zzp());
                this.zzf.drawColor(0, PorterDuff.Mode.CLEAR);
                this.zzf.restore();
                i11 = i18 + 1;
                sparseArray4 = sparseArray6;
            }
            zzakaVar = new zzaka(arrayList, C16907C.TIME_UNSET, C16907C.TIME_UNSET);
        }
        zzdgVar.zza(zzakaVar);
    }
}
