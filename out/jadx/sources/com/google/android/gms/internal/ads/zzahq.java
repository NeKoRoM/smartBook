package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.gms.drive.DriveFile;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes12.dex */
public final class zzahq implements zzacr {
    private static final byte[] zza = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] zzb;
    private static final byte[] zzc;
    private static final byte[] zzd;
    private static final UUID zze;
    private static final Map zzf;
    private long zzA;

    @Nullable
    private zzaho zzB;
    private boolean zzC;
    private int zzD;
    private long zzE;
    private boolean zzF;
    private long zzG;
    private long zzH;
    private long zzI;

    @Nullable
    private zzdu zzJ;

    @Nullable
    private zzdu zzK;
    private boolean zzL;
    private boolean zzM;
    private int zzN;
    private long zzO;
    private long zzP;
    private int zzQ;
    private int zzR;
    private int[] zzS;
    private int zzT;
    private int zzU;
    private int zzV;
    private int zzW;
    private boolean zzX;
    private long zzY;
    private int zzZ;
    private int zzaa;
    private int zzab;
    private boolean zzac;
    private boolean zzad;
    private boolean zzae;
    private int zzaf;
    private byte zzag;
    private boolean zzah;
    private zzacu zzai;
    private final zzahl zzaj;
    private final zzahs zzg;
    private final SparseArray zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final zzakg zzk;
    private final zzed zzl;
    private final zzed zzm;
    private final zzed zzn;
    private final zzed zzo;
    private final zzed zzp;
    private final zzed zzq;
    private final zzed zzr;
    private final zzed zzs;
    private final zzed zzt;
    private final zzed zzu;
    private ByteBuffer zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        int i3 = zzen.zza;
        zzb = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        zzc = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        zzd = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        zze = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        zzf = Collections.unmodifiableMap(map);
    }

    @Deprecated
    public zzahq() {
        this(new zzahl(), 2, zzakg.zza);
    }

    zzahq(zzahl zzahlVar, int i3, zzakg zzakgVar) {
        this.zzx = -1L;
        this.zzy = C16907C.TIME_UNSET;
        this.zzz = C16907C.TIME_UNSET;
        this.zzA = C16907C.TIME_UNSET;
        this.zzG = -1L;
        this.zzH = -1L;
        this.zzI = C16907C.TIME_UNSET;
        this.zzaj = zzahlVar;
        zzahlVar.zza(new zzahn(this, null));
        this.zzk = zzakgVar;
        this.zzi = 1 == ((i3 & 1) ^ 1);
        this.zzj = (i3 & 2) == 0;
        this.zzg = new zzahs();
        this.zzh = new SparseArray();
        this.zzn = new zzed(4);
        this.zzo = new zzed(ByteBuffer.allocate(4).putInt(-1).array());
        this.zzp = new zzed(4);
        this.zzl = new zzed(zzfp.zza);
        this.zzm = new zzed(4);
        this.zzq = new zzed();
        this.zzr = new zzed();
        this.zzs = new zzed(8);
        this.zzt = new zzed();
        this.zzu = new zzed();
        this.zzS = new int[1];
    }

    public zzahq(zzakg zzakgVar, int i3) {
        this(new zzahl(), 0, zzakgVar);
    }

    @RequiresNonNull
    private final int zzp(zzacs zzacsVar, zzaho zzahoVar, int i3, boolean z2) throws IOException {
        int i4;
        if ("S_TEXT/UTF8".equals(zzahoVar.zzb)) {
            zzx(zzacsVar, zza, i3);
            int i5 = this.zzaa;
            zzw();
            return i5;
        }
        if ("S_TEXT/ASS".equals(zzahoVar.zzb)) {
            zzx(zzacsVar, zzc, i3);
            int i6 = this.zzaa;
            zzw();
            return i6;
        }
        if ("S_TEXT/WEBVTT".equals(zzahoVar.zzb)) {
            zzx(zzacsVar, zzd, i3);
            int i7 = this.zzaa;
            zzw();
            return i7;
        }
        zzadx zzadxVar = zzahoVar.zzW;
        if (!this.zzac) {
            if (zzahoVar.zzg) {
                this.zzV &= -1073741825;
                if (!this.zzad) {
                    zzacsVar.zzi(this.zzn.zzN(), 0, 1);
                    this.zzZ++;
                    if ((this.zzn.zzN()[0] & 128) == 128) {
                        throw zzbh.zza("Extension bit is set in signal byte", null);
                    }
                    this.zzag = this.zzn.zzN()[0];
                    this.zzad = true;
                }
                byte b3 = this.zzag;
                if ((b3 & 1) == 1) {
                    int i8 = b3 & 2;
                    this.zzV |= 1073741824;
                    if (!this.zzah) {
                        zzacsVar.zzi(this.zzs.zzN(), 0, 8);
                        this.zzZ += 8;
                        this.zzah = true;
                        this.zzn.zzN()[0] = (byte) ((i8 != 2 ? 0 : 128) | 8);
                        this.zzn.zzL(0);
                        zzadxVar.zzr(this.zzn, 1, 1);
                        this.zzaa++;
                        this.zzs.zzL(0);
                        zzadxVar.zzr(this.zzs, 8, 1);
                        this.zzaa += 8;
                    }
                    if (i8 == 2) {
                        if (!this.zzae) {
                            zzacsVar.zzi(this.zzn.zzN(), 0, 1);
                            this.zzZ++;
                            this.zzn.zzL(0);
                            this.zzaf = this.zzn.zzm();
                            this.zzae = true;
                        }
                        int i9 = this.zzaf * 4;
                        this.zzn.zzI(i9);
                        zzacsVar.zzi(this.zzn.zzN(), 0, i9);
                        this.zzZ += i9;
                        int i10 = (this.zzaf >> 1) + 1;
                        int i11 = (i10 * 6) + 2;
                        ByteBuffer byteBuffer = this.zzv;
                        if (byteBuffer == null || byteBuffer.capacity() < i11) {
                            this.zzv = ByteBuffer.allocate(i11);
                        }
                        this.zzv.position(0);
                        this.zzv.putShort((short) i10);
                        int i12 = 0;
                        int i13 = 0;
                        while (true) {
                            i4 = this.zzaf;
                            if (i12 >= i4) {
                                break;
                            }
                            int iZzp = this.zzn.zzp();
                            int i14 = iZzp - i13;
                            if (i12 % 2 == 0) {
                                this.zzv.putShort((short) i14);
                            } else {
                                this.zzv.putInt(i14);
                            }
                            i12++;
                            i13 = iZzp;
                        }
                        int i15 = (i3 - this.zzZ) - i13;
                        if ((i4 & 1) == 1) {
                            this.zzv.putInt(i15);
                        } else {
                            this.zzv.putShort((short) i15);
                            this.zzv.putInt(0);
                        }
                        this.zzt.zzJ(this.zzv.array(), i11);
                        zzadxVar.zzr(this.zzt, i11, 1);
                        this.zzaa += i11;
                    }
                }
            } else {
                byte[] bArr = zzahoVar.zzh;
                if (bArr != null) {
                    this.zzq.zzJ(bArr, bArr.length);
                }
            }
            if (!"A_OPUS".equals(zzahoVar.zzb) ? zzahoVar.zzf > 0 : z2) {
                this.zzV |= DriveFile.MODE_READ_ONLY;
                this.zzu.zzI(0);
                int iZze = (this.zzq.zze() + i3) - this.zzZ;
                this.zzn.zzI(4);
                this.zzn.zzN()[0] = (byte) ((iZze >> 24) & 255);
                this.zzn.zzN()[1] = (byte) ((iZze >> 16) & 255);
                this.zzn.zzN()[2] = (byte) ((iZze >> 8) & 255);
                this.zzn.zzN()[3] = (byte) (iZze & 255);
                zzadxVar.zzr(this.zzn, 4, 2);
                this.zzaa += 4;
            }
            this.zzac = true;
        }
        int iZze2 = i3 + this.zzq.zze();
        if (!"V_MPEG4/ISO/AVC".equals(zzahoVar.zzb) && !"V_MPEGH/ISO/HEVC".equals(zzahoVar.zzb)) {
            if (zzahoVar.zzT != null) {
                zzdb.zzf(this.zzq.zze() == 0);
                zzahoVar.zzT.zzd(zzacsVar);
            }
            while (true) {
                int i16 = this.zzZ;
                if (i16 >= iZze2) {
                    break;
                }
                int iZzq = zzq(zzacsVar, zzadxVar, iZze2 - i16);
                this.zzZ += iZzq;
                this.zzaa += iZzq;
            }
        } else {
            byte[] bArrZzN = this.zzm.zzN();
            bArrZzN[0] = 0;
            bArrZzN[1] = 0;
            bArrZzN[2] = 0;
            int i17 = zzahoVar.zzX;
            int i18 = 4 - i17;
            while (this.zzZ < iZze2) {
                int i19 = this.zzab;
                if (i19 == 0) {
                    int iMin = Math.min(i17, this.zzq.zzb());
                    zzacsVar.zzi(bArrZzN, i18 + iMin, i17 - iMin);
                    if (iMin > 0) {
                        this.zzq.zzH(bArrZzN, i18, iMin);
                    }
                    this.zzZ += i17;
                    this.zzm.zzL(0);
                    this.zzab = this.zzm.zzp();
                    this.zzl.zzL(0);
                    zzadxVar.zzq(this.zzl, 4);
                    this.zzaa += 4;
                } else {
                    int iZzq2 = zzq(zzacsVar, zzadxVar, i19);
                    this.zzZ += iZzq2;
                    this.zzaa += iZzq2;
                    this.zzab -= iZzq2;
                }
            }
        }
        if ("A_VORBIS".equals(zzahoVar.zzb)) {
            this.zzo.zzL(0);
            zzadxVar.zzq(this.zzo, 4);
            this.zzaa += 4;
        }
        int i20 = this.zzaa;
        zzw();
        return i20;
    }

    private final int zzq(zzacs zzacsVar, zzadx zzadxVar, int i3) throws IOException {
        int iZzb = this.zzq.zzb();
        if (iZzb <= 0) {
            return zzadxVar.zzf(zzacsVar, i3, false);
        }
        int iMin = Math.min(i3, iZzb);
        zzadxVar.zzq(this.zzq, iMin);
        return iMin;
    }

    private final long zzr(long j3) throws zzbh {
        long j4 = this.zzy;
        if (j4 != C16907C.TIME_UNSET) {
            return zzen.zzu(j3, j4, 1000L, RoundingMode.FLOOR);
        }
        throw zzbh.zza("Can't scale timecode prior to timecodeScale being set.", null);
    }

    @EnsuresNonNull
    private final void zzs(int i3) throws zzbh {
        if (this.zzJ == null || this.zzK == null) {
            throw zzbh.zza("Element " + i3 + " must be in a Cues", null);
        }
    }

    @EnsuresNonNull
    private final void zzt(int i3) throws zzbh {
        if (this.zzB != null) {
            return;
        }
        throw zzbh.zza("Element " + i3 + " must be in a TrackEntry", null);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    @RequiresNonNull
    private final void zzu(zzaho zzahoVar, long j3, int i3, int i4, int i5) {
        byte b3;
        byte[] bArrZzy;
        int i6;
        int iZze;
        zzady zzadyVar = zzahoVar.zzT;
        if (zzadyVar != null) {
            zzadyVar.zzc(zzahoVar.zzW, j3, i3, i4, i5, zzahoVar.zzi);
        } else {
            if ("S_TEXT/UTF8".equals(zzahoVar.zzb) || "S_TEXT/ASS".equals(zzahoVar.zzb) || "S_TEXT/WEBVTT".equals(zzahoVar.zzb)) {
                if (this.zzR > 1) {
                    zzdt.zzf("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j4 = this.zzP;
                    if (j4 == C16907C.TIME_UNSET) {
                        zzdt.zzf("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = zzahoVar.zzb;
                        byte[] bArrZzN = this.zzr.zzN();
                        int iHashCode = str.hashCode();
                        if (iHashCode != 738597099) {
                            if (iHashCode != 1045209816) {
                                if (iHashCode == 1422270023 && str.equals("S_TEXT/UTF8")) {
                                    b3 = 0;
                                } else {
                                    b3 = -1;
                                }
                            } else if (str.equals("S_TEXT/WEBVTT")) {
                                b3 = 2;
                            } else {
                                b3 = -1;
                            }
                        } else if (str.equals("S_TEXT/ASS")) {
                            b3 = 1;
                        } else {
                            b3 = -1;
                        }
                        if (b3 == 0) {
                            bArrZzy = zzy(j4, "%02d:%02d:%02d,%03d", 1000L);
                            i6 = 19;
                        } else if (b3 == 1) {
                            bArrZzy = zzy(j4, "%01d:%02d:%02d:%02d", 10000L);
                            i6 = 21;
                        } else {
                            if (b3 != 2) {
                                throw new IllegalArgumentException();
                            }
                            bArrZzy = zzy(j4, "%02d:%02d:%02d.%03d", 1000L);
                            i6 = 25;
                        }
                        System.arraycopy(bArrZzy, 0, bArrZzN, i6, bArrZzy.length);
                        for (int iZzd = this.zzr.zzd(); iZzd < this.zzr.zze(); iZzd++) {
                            if (this.zzr.zzN()[iZzd] == 0) {
                                this.zzr.zzK(iZzd);
                                break;
                            }
                        }
                        zzadx zzadxVar = zzahoVar.zzW;
                        zzed zzedVar = this.zzr;
                        zzadxVar.zzq(zzedVar, zzedVar.zze());
                        iZze = i4 + this.zzr.zze();
                    }
                }
                iZze = i4;
            } else {
                iZze = i4;
            }
            if ((i3 & DriveFile.MODE_READ_ONLY) != 0) {
                if (this.zzR > 1) {
                    this.zzu.zzI(0);
                } else {
                    int iZze2 = this.zzu.zze();
                    zzahoVar.zzW.zzr(this.zzu, iZze2, 2);
                    iZze += iZze2;
                }
            }
            zzahoVar.zzW.zzs(j3, i3, iZze, i5, zzahoVar.zzi);
        }
        this.zzM = true;
    }

    private final void zzv(zzacs zzacsVar, int i3) throws IOException {
        if (this.zzn.zze() >= i3) {
            return;
        }
        if (this.zzn.zzc() < i3) {
            zzed zzedVar = this.zzn;
            int iZzc = zzedVar.zzc();
            zzedVar.zzF(Math.max(iZzc + iZzc, i3));
        }
        zzed zzedVar2 = this.zzn;
        zzacsVar.zzi(zzedVar2.zzN(), zzedVar2.zze(), i3 - zzedVar2.zze());
        this.zzn.zzK(i3);
    }

    private final void zzw() {
        this.zzZ = 0;
        this.zzaa = 0;
        this.zzab = 0;
        this.zzac = false;
        this.zzad = false;
        this.zzae = false;
        this.zzaf = 0;
        this.zzag = (byte) 0;
        this.zzah = false;
        this.zzq.zzI(0);
    }

    private final void zzx(zzacs zzacsVar, byte[] bArr, int i3) throws IOException {
        int length = bArr.length;
        int i4 = length + i3;
        if (this.zzr.zzc() < i4) {
            zzed zzedVar = this.zzr;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i4 + i3);
            zzedVar.zzJ(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, this.zzr.zzN(), 0, length);
        }
        zzacsVar.zzi(this.zzr.zzN(), length, i3);
        this.zzr.zzL(0);
        this.zzr.zzK(i4);
    }

    private static byte[] zzy(long j3, String str, long j4) {
        zzdb.zzd(j3 != C16907C.TIME_UNSET);
        Locale locale = Locale.US;
        int i3 = (int) (j3 / 3600000000L);
        Integer numValueOf = Integer.valueOf(i3);
        long j5 = j3 - (((long) i3) * 3600000000L);
        int i4 = (int) (j5 / 60000000);
        Integer numValueOf2 = Integer.valueOf(i4);
        long j6 = j5 - (((long) i4) * 60000000);
        int i5 = (int) (j6 / 1000000);
        String str2 = String.format(locale, str, numValueOf, numValueOf2, Integer.valueOf(i5), Integer.valueOf((int) ((j6 - (((long) i5) * 1000000)) / j4)));
        int i6 = zzen.zza;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    private static int[] zzz(@Nullable int[] iArr, int i3) {
        if (iArr == null) {
            return new int[i3];
        }
        int length = iArr.length;
        return length >= i3 ? iArr : new int[Math.max(length + length, i3)];
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final int zzb(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        this.zzM = false;
        while (!this.zzM) {
            if (!this.zzaj.zzc(zzacsVar)) {
                for (int i3 = 0; i3 < this.zzh.size(); i3++) {
                    zzaho zzahoVar = (zzaho) this.zzh.valueAt(i3);
                    zzahoVar.zzW.getClass();
                    zzady zzadyVar = zzahoVar.zzT;
                    if (zzadyVar != null) {
                        zzadyVar.zza(zzahoVar.zzW, zzahoVar.zzi);
                    }
                }
                return -1;
            }
            long jZzf = zzacsVar.zzf();
            if (this.zzF) {
                this.zzH = jZzf;
                zzadnVar.zza = this.zzG;
                this.zzF = false;
                return 1;
            }
            if (this.zzC) {
                long j3 = this.zzH;
                if (j3 != -1) {
                    zzadnVar.zza = j3;
                    this.zzH = -1L;
                    return 1;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ zzacr zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ List zzd() {
        return zzfzo.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zze(zzacu zzacuVar) {
        this.zzai = zzacuVar;
        if (this.zzj) {
            zzacuVar = new zzakj(zzacuVar, this.zzk);
        }
        this.zzai = zzacuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    @CallSuper
    public final void zzf(long j3, long j4) {
        this.zzI = C16907C.TIME_UNSET;
        this.zzN = 0;
        this.zzaj.zzb();
        this.zzg.zze();
        zzw();
        for (int i3 = 0; i3 < this.zzh.size(); i3++) {
            zzady zzadyVar = ((zzaho) this.zzh.valueAt(i3)).zzT;
            if (zzadyVar != null) {
                zzadyVar.zzb();
            }
        }
    }

    @CallSuper
    protected final void zzh(int i3, int i4, zzacs zzacsVar) throws IOException {
        long j3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = i3;
        Throwable th = null;
        int i11 = 1;
        if (i10 != 161 && i10 != 163) {
            if (i10 == 165) {
                if (this.zzN != 2) {
                    return;
                }
                zzaho zzahoVar = (zzaho) this.zzh.get(this.zzT);
                if (this.zzW != 4 || !"V_VP9".equals(zzahoVar.zzb)) {
                    zzacsVar.zzk(i4);
                    return;
                } else {
                    this.zzu.zzI(i4);
                    zzacsVar.zzi(this.zzu.zzN(), 0, i4);
                    return;
                }
            }
            if (i10 == 16877) {
                zzt(i3);
                zzaho zzahoVar2 = this.zzB;
                if (zzahoVar2.zzY != 1685485123 && zzahoVar2.zzY != 1685480259) {
                    zzacsVar.zzk(i4);
                    return;
                }
                byte[] bArr = new byte[i4];
                zzahoVar2.zzN = bArr;
                zzacsVar.zzi(bArr, 0, i4);
                return;
            }
            if (i10 == 16981) {
                zzt(i3);
                byte[] bArr2 = new byte[i4];
                this.zzB.zzh = bArr2;
                zzacsVar.zzi(bArr2, 0, i4);
                return;
            }
            if (i10 == 18402) {
                byte[] bArr3 = new byte[i4];
                zzacsVar.zzi(bArr3, 0, i4);
                zzt(i3);
                this.zzB.zzi = new zzadw(1, bArr3, 0, 0);
                return;
            }
            if (i10 == 21419) {
                Arrays.fill(this.zzp.zzN(), (byte) 0);
                zzacsVar.zzi(this.zzp.zzN(), 4 - i4, i4);
                this.zzp.zzL(0);
                this.zzD = (int) this.zzp.zzu();
                return;
            }
            if (i10 == 25506) {
                zzt(i3);
                byte[] bArr4 = new byte[i4];
                this.zzB.zzj = bArr4;
                zzacsVar.zzi(bArr4, 0, i4);
                return;
            }
            if (i10 != 30322) {
                throw zzbh.zza("Unexpected id: " + i10, null);
            }
            zzt(i3);
            byte[] bArr5 = new byte[i4];
            this.zzB.zzv = bArr5;
            zzacsVar.zzi(bArr5, 0, i4);
            return;
        }
        if (this.zzN == 0) {
            this.zzT = (int) this.zzg.zzd(zzacsVar, false, true, 8);
            this.zzU = this.zzg.zza();
            this.zzP = C16907C.TIME_UNSET;
            this.zzN = 1;
            this.zzn.zzI(0);
        }
        zzaho zzahoVar3 = (zzaho) this.zzh.get(this.zzT);
        if (zzahoVar3 == null) {
            zzacsVar.zzk(i4 - this.zzU);
            this.zzN = 0;
            return;
        }
        zzahoVar3.zzW.getClass();
        if (this.zzN == 1) {
            zzv(zzacsVar, 3);
            int i12 = (this.zzn.zzN()[2] & 6) >> 1;
            byte b3 = 255;
            if (i12 == 0) {
                this.zzR = 1;
                int[] iArrZzz = zzz(this.zzS, 1);
                this.zzS = iArrZzz;
                iArrZzz[0] = (i4 - this.zzU) - 3;
            } else {
                zzv(zzacsVar, 4);
                int i13 = (this.zzn.zzN()[3] & 255) + 1;
                this.zzR = i13;
                int[] iArrZzz2 = zzz(this.zzS, i13);
                this.zzS = iArrZzz2;
                if (i12 == 2) {
                    int i14 = (i4 - this.zzU) - 4;
                    int i15 = this.zzR;
                    Arrays.fill(iArrZzz2, 0, i15, i14 / i15);
                } else if (i12 == 1) {
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 4;
                    while (true) {
                        i6 = this.zzR - 1;
                        if (i16 >= i6) {
                            break;
                        }
                        this.zzS[i16] = 0;
                        while (true) {
                            i7 = i18 + 1;
                            zzv(zzacsVar, i7);
                            int i19 = this.zzn.zzN()[i18] & 255;
                            int[] iArr = this.zzS;
                            i8 = iArr[i16] + i19;
                            iArr[i16] = i8;
                            if (i19 != 255) {
                                break;
                            } else {
                                i18 = i7;
                            }
                        }
                        i17 += i8;
                        i16++;
                        i18 = i7;
                    }
                    this.zzS[i6] = ((i4 - this.zzU) - i18) - i17;
                } else {
                    if (i12 != 3) {
                        throw zzbh.zza("Unexpected lacing value: 2", null);
                    }
                    int i20 = 0;
                    int i21 = 4;
                    int i22 = 0;
                    while (true) {
                        int i23 = this.zzR - 1;
                        if (i20 >= i23) {
                            this.zzS[i23] = ((i4 - this.zzU) - i21) - i22;
                            break;
                        }
                        this.zzS[i20] = 0;
                        int i24 = i21 + 1;
                        zzv(zzacsVar, i24);
                        if (this.zzn.zzN()[i21] == 0) {
                            throw zzbh.zza("No valid varint length mask found", th);
                        }
                        int i25 = 0;
                        while (true) {
                            if (i25 >= 8) {
                                j3 = 0;
                                i5 = i24;
                                break;
                            }
                            int i26 = i11 << (7 - i25);
                            if ((this.zzn.zzN()[i21] & i26) != 0) {
                                int i27 = i24 + i25;
                                zzv(zzacsVar, i27);
                                j3 = this.zzn.zzN()[i21] & b3 & (~i26);
                                int i28 = i21 + 1;
                                while (i28 < i27) {
                                    j3 = (j3 << 8) | ((long) (this.zzn.zzN()[i28] & b3));
                                    i28++;
                                    i27 = i27;
                                    b3 = 255;
                                }
                                i5 = i27;
                                if (i20 <= 0) {
                                    break;
                                }
                                j3 -= (1 << ((i25 * 7) + 6)) - 1;
                                break;
                            }
                            i25++;
                            i11 = 1;
                            b3 = 255;
                        }
                        if (j3 < -2147483648L || j3 > 2147483647L) {
                            throw zzbh.zza("EBML lacing sample size out of range.", null);
                        }
                        int[] iArr2 = this.zzS;
                        int i29 = (int) j3;
                        if (i20 != 0) {
                            i29 += iArr2[i20 - 1];
                        }
                        iArr2[i20] = i29;
                        i22 += i29;
                        i20++;
                        i21 = i5;
                        th = null;
                        i11 = 1;
                        b3 = 255;
                    }
                }
            }
            this.zzO = this.zzI + zzr((this.zzn.zzN()[0] << 8) | (this.zzn.zzN()[1] & 255));
            if (zzahoVar3.zzd == 2) {
                i9 = 1;
            } else {
                if (i10 == 163) {
                    if ((this.zzn.zzN()[2] & 128) == 128) {
                        i10 = 163;
                        i9 = 1;
                    } else {
                        i10 = 163;
                    }
                }
                i9 = 0;
            }
            this.zzV = i9;
            this.zzN = 2;
            this.zzQ = 0;
        }
        if (i10 == 163) {
            while (true) {
                int i30 = this.zzQ;
                if (i30 >= this.zzR) {
                    this.zzN = 0;
                    return;
                }
                zzu(zzahoVar3, ((long) ((this.zzQ * zzahoVar3.zze) / 1000)) + this.zzO, this.zzV, zzp(zzacsVar, zzahoVar3, this.zzS[i30], false), 0);
                this.zzQ++;
            }
        } else {
            while (true) {
                int i31 = this.zzQ;
                if (i31 >= this.zzR) {
                    return;
                }
                int[] iArr3 = this.zzS;
                iArr3[i31] = zzp(zzacsVar, zzahoVar3, iArr3[i31], true);
                this.zzQ++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final boolean zzi(zzacs zzacsVar) throws IOException {
        return new zzahr().zza(zzacsVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:186:0x030f  */
    @CallSuper
    protected final void zzj(int i3) throws zzbh {
        int i4;
        zzadq zzadpVar;
        int i5;
        int i6 = 0;
        zzdb.zzb(this.zzai);
        if (i3 == 160) {
            if (this.zzN == 2) {
                zzaho zzahoVar = (zzaho) this.zzh.get(this.zzT);
                zzahoVar.zzW.getClass();
                if (this.zzY > 0 && "A_OPUS".equals(zzahoVar.zzb)) {
                    zzed zzedVar = this.zzu;
                    byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzY).array();
                    zzedVar.zzJ(bArrArray, bArrArray.length);
                }
                int i7 = 0;
                for (int i8 = 0; i8 < this.zzR; i8++) {
                    i7 += this.zzS[i8];
                }
                int i9 = 0;
                while (i9 < this.zzR) {
                    long j3 = this.zzO + ((long) ((zzahoVar.zze * i9) / 1000));
                    int i10 = this.zzV;
                    if (i9 == 0) {
                        if (!this.zzX) {
                            i10 |= 1;
                        }
                        i4 = 0;
                    } else {
                        i4 = i9;
                    }
                    int i11 = this.zzS[i4];
                    int i12 = i7 - i11;
                    zzu(zzahoVar, j3, i10, i11, i12);
                    i9 = i4 + 1;
                    i7 = i12;
                }
                this.zzN = 0;
                return;
            }
            return;
        }
        if (i3 != 174) {
            if (i3 == 19899) {
                int i13 = this.zzD;
                if (i13 != -1) {
                    long j4 = this.zzE;
                    if (j4 != -1) {
                        if (i13 == 475249515) {
                            this.zzG = j4;
                            return;
                        }
                        return;
                    }
                }
                throw zzbh.zza("Mandatory element SeekID or SeekPosition not found", null);
            }
            if (i3 == 25152) {
                zzt(i3);
                zzaho zzahoVar2 = this.zzB;
                if (zzahoVar2.zzg) {
                    if (zzahoVar2.zzi == null) {
                        throw zzbh.zza("Encrypted Track found but ContentEncKeyID was not found", null);
                    }
                    zzahoVar2.zzk = new zzw(null, new zzv(zzj.zza, null, "video/webm", this.zzB.zzi.zzb));
                    return;
                }
                return;
            }
            if (i3 == 28032) {
                zzt(i3);
                zzaho zzahoVar3 = this.zzB;
                if (zzahoVar3.zzg && zzahoVar3.zzh != null) {
                    throw zzbh.zza("Combining encryption and compression is not supported", null);
                }
                return;
            }
            if (i3 == 357149030) {
                if (this.zzy == C16907C.TIME_UNSET) {
                    this.zzy = 1000000L;
                }
                long j5 = this.zzz;
                if (j5 != C16907C.TIME_UNSET) {
                    this.zzA = zzr(j5);
                    return;
                }
                return;
            }
            if (i3 == 374648427) {
                if (this.zzh.size() == 0) {
                    throw zzbh.zza("No valid tracks were found", null);
                }
                this.zzai.zzD();
                return;
            }
            if (i3 != 475249515) {
                return;
            }
            if (!this.zzC) {
                zzacu zzacuVar = this.zzai;
                zzdu zzduVar = this.zzJ;
                zzdu zzduVar2 = this.zzK;
                if (this.zzx == -1 || this.zzA == C16907C.TIME_UNSET || zzduVar == null || zzduVar.zza() == 0 || zzduVar2 == null || zzduVar2.zza() != zzduVar.zza()) {
                    zzadpVar = new zzadp(this.zzA, 0L);
                } else {
                    int iZza = zzduVar.zza();
                    int[] iArrCopyOf = new int[iZza];
                    long[] jArrCopyOf = new long[iZza];
                    long[] jArrCopyOf2 = new long[iZza];
                    long[] jArrCopyOf3 = new long[iZza];
                    for (int i14 = 0; i14 < iZza; i14++) {
                        jArrCopyOf3[i14] = zzduVar.zzb(i14);
                        jArrCopyOf[i14] = this.zzx + zzduVar2.zzb(i14);
                    }
                    while (true) {
                        i5 = iZza - 1;
                        if (i6 >= i5) {
                            break;
                        }
                        int i15 = i6 + 1;
                        iArrCopyOf[i6] = (int) (jArrCopyOf[i15] - jArrCopyOf[i6]);
                        jArrCopyOf2[i6] = jArrCopyOf3[i15] - jArrCopyOf3[i6];
                        i6 = i15;
                    }
                    iArrCopyOf[i5] = (int) ((this.zzx + this.zzw) - jArrCopyOf[i5]);
                    long j6 = this.zzA - jArrCopyOf3[i5];
                    jArrCopyOf2[i5] = j6;
                    if (j6 <= 0) {
                        zzdt.zzf("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j6);
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, i5);
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i5);
                        jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i5);
                        jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i5);
                    }
                    zzadpVar = new zzace(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
                }
                zzacuVar.zzO(zzadpVar);
                this.zzC = true;
            }
            this.zzJ = null;
            this.zzK = null;
            return;
        }
        zzaho zzahoVar4 = this.zzB;
        zzdb.zzb(zzahoVar4);
        String str = zzahoVar4.zzb;
        if (str == null) {
            throw zzbh.zza("CodecId is missing in TrackEntry element", null);
        }
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals("V_MPEG4/ISO/AP")) {
                    i6 = 6;
                } else {
                    i6 = -1;
                }
                break;
            case -2095575984:
                if (str.equals("V_MPEG4/ISO/SP")) {
                    i6 = 4;
                } else {
                    i6 = -1;
                }
                break;
            case -1985379776:
                if (str.equals("A_MS/ACM")) {
                    i6 = 23;
                } else {
                    i6 = -1;
                }
                break;
            case -1784763192:
                if (str.equals("A_TRUEHD")) {
                    i6 = 18;
                } else {
                    i6 = -1;
                }
                break;
            case -1730367663:
                if (str.equals("A_VORBIS")) {
                    i6 = 12;
                } else {
                    i6 = -1;
                }
                break;
            case -1482641358:
                if (str.equals("A_MPEG/L2")) {
                    i6 = 14;
                } else {
                    i6 = -1;
                }
                break;
            case -1482641357:
                if (str.equals("A_MPEG/L3")) {
                    i6 = 15;
                } else {
                    i6 = -1;
                }
                break;
            case -1373388978:
                if (str.equals("V_MS/VFW/FOURCC")) {
                    i6 = 9;
                } else {
                    i6 = -1;
                }
                break;
            case -933872740:
                if (str.equals("S_DVBSUB")) {
                    i6 = 32;
                } else {
                    i6 = -1;
                }
                break;
            case -538363189:
                if (str.equals("V_MPEG4/ISO/ASP")) {
                    i6 = 5;
                } else {
                    i6 = -1;
                }
                break;
            case -538363109:
                if (str.equals("V_MPEG4/ISO/AVC")) {
                    i6 = 7;
                } else {
                    i6 = -1;
                }
                break;
            case -425012669:
                if (str.equals("S_VOBSUB")) {
                    i6 = 30;
                } else {
                    i6 = -1;
                }
                break;
            case -356037306:
                if (str.equals("A_DTS/LOSSLESS")) {
                    i6 = 21;
                } else {
                    i6 = -1;
                }
                break;
            case 62923557:
                if (str.equals("A_AAC")) {
                    i6 = 13;
                } else {
                    i6 = -1;
                }
                break;
            case 62923603:
                if (str.equals("A_AC3")) {
                    i6 = 16;
                } else {
                    i6 = -1;
                }
                break;
            case 62927045:
                if (str.equals("A_DTS")) {
                    i6 = 19;
                } else {
                    i6 = -1;
                }
                break;
            case 82318131:
                if (str.equals("V_AV1")) {
                    i6 = 2;
                } else {
                    i6 = -1;
                }
                break;
            case 82338133:
                if (!str.equals("V_VP8")) {
                    i6 = -1;
                }
                break;
            case 82338134:
                if (str.equals("V_VP9")) {
                    i6 = 1;
                } else {
                    i6 = -1;
                }
                break;
            case 99146302:
                if (str.equals("S_HDMV/PGS")) {
                    i6 = 31;
                } else {
                    i6 = -1;
                }
                break;
            case 444813526:
                if (str.equals("V_THEORA")) {
                    i6 = 10;
                } else {
                    i6 = -1;
                }
                break;
            case 542569478:
                if (str.equals("A_DTS/EXPRESS")) {
                    i6 = 20;
                } else {
                    i6 = -1;
                }
                break;
            case 635596514:
                if (str.equals("A_PCM/FLOAT/IEEE")) {
                    i6 = 26;
                } else {
                    i6 = -1;
                }
                break;
            case 725948237:
                if (str.equals("A_PCM/INT/BIG")) {
                    i6 = 25;
                } else {
                    i6 = -1;
                }
                break;
            case 725957860:
                if (str.equals("A_PCM/INT/LIT")) {
                    i6 = 24;
                } else {
                    i6 = -1;
                }
                break;
            case 738597099:
                if (str.equals("S_TEXT/ASS")) {
                    i6 = 28;
                } else {
                    i6 = -1;
                }
                break;
            case 855502857:
                if (str.equals("V_MPEGH/ISO/HEVC")) {
                    i6 = 8;
                } else {
                    i6 = -1;
                }
                break;
            case 1045209816:
                if (str.equals("S_TEXT/WEBVTT")) {
                    i6 = 29;
                } else {
                    i6 = -1;
                }
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    i6 = 27;
                } else {
                    i6 = -1;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    i6 = 3;
                } else {
                    i6 = -1;
                }
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    i6 = 17;
                } else {
                    i6 = -1;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    i6 = 22;
                } else {
                    i6 = -1;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    i6 = 11;
                } else {
                    i6 = -1;
                }
                break;
            default:
                i6 = -1;
                break;
        }
        switch (i6) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            case 29:
            case 30:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 32:
                zzahoVar4.zze(this.zzai, zzahoVar4.zzc);
                this.zzh.put(zzahoVar4.zzc, zzahoVar4);
                break;
        }
        this.zzB = null;
    }

    @CallSuper
    protected final void zzk(int i3, double d3) throws zzbh {
        if (i3 == 181) {
            zzt(i3);
            this.zzB.zzQ = (int) d3;
            return;
        }
        if (i3 == 17545) {
            this.zzz = (long) d3;
            return;
        }
        switch (i3) {
            case 21969:
                zzt(i3);
                this.zzB.zzD = (float) d3;
                break;
            case 21970:
                zzt(i3);
                this.zzB.zzE = (float) d3;
                break;
            case 21971:
                zzt(i3);
                this.zzB.zzF = (float) d3;
                break;
            case 21972:
                zzt(i3);
                this.zzB.zzG = (float) d3;
                break;
            case 21973:
                zzt(i3);
                this.zzB.zzH = (float) d3;
                break;
            case 21974:
                zzt(i3);
                this.zzB.zzI = (float) d3;
                break;
            case 21975:
                zzt(i3);
                this.zzB.zzJ = (float) d3;
                break;
            case 21976:
                zzt(i3);
                this.zzB.zzK = (float) d3;
                break;
            case 21977:
                zzt(i3);
                this.zzB.zzL = (float) d3;
                break;
            case 21978:
                zzt(i3);
                this.zzB.zzM = (float) d3;
                break;
            default:
                switch (i3) {
                    case 30323:
                        zzt(i3);
                        this.zzB.zzs = (float) d3;
                        break;
                    case 30324:
                        zzt(i3);
                        this.zzB.zzt = (float) d3;
                        break;
                    case 30325:
                        zzt(i3);
                        this.zzB.zzu = (float) d3;
                        break;
                }
                break;
        }
    }

    @CallSuper
    protected final void zzl(int i3, long j3) throws zzbh {
        boolean z2;
        if (i3 == 20529) {
            if (j3 == 0) {
                return;
            }
            throw zzbh.zza("ContentEncodingOrder " + j3 + " not supported", null);
        }
        if (i3 == 20530) {
            if (j3 == 1) {
                return;
            }
            throw zzbh.zza("ContentEncodingScope " + j3 + " not supported", null);
        }
        switch (i3) {
            case 131:
                zzt(i3);
                this.zzB.zzd = (int) j3;
                return;
            case 136:
                z2 = j3 == 1;
                zzt(i3);
                this.zzB.zzV = z2;
                return;
            case 155:
                this.zzP = zzr(j3);
                return;
            case 159:
                zzt(i3);
                this.zzB.zzO = (int) j3;
                return;
            case 176:
                zzt(i3);
                this.zzB.zzl = (int) j3;
                return;
            case 179:
                zzs(i3);
                this.zzJ.zzc(zzr(j3));
                return;
            case 186:
                zzt(i3);
                this.zzB.zzm = (int) j3;
                return;
            case 215:
                zzt(i3);
                this.zzB.zzc = (int) j3;
                return;
            case 231:
                this.zzI = zzr(j3);
                return;
            case 238:
                this.zzW = (int) j3;
                return;
            case 241:
                if (this.zzL) {
                    return;
                }
                zzs(i3);
                this.zzK.zzc(j3);
                this.zzL = true;
                return;
            case 251:
                this.zzX = true;
                return;
            case 16871:
                zzt(i3);
                this.zzB.zzY = (int) j3;
                return;
            case 16980:
                if (j3 == 3) {
                    return;
                }
                throw zzbh.zza("ContentCompAlgo " + j3 + " not supported", null);
            case 17029:
                if (j3 < 1 || j3 > 2) {
                    throw zzbh.zza("DocTypeReadVersion " + j3 + " not supported", null);
                }
                return;
            case 17143:
                if (j3 == 1) {
                    return;
                }
                throw zzbh.zza("EBMLReadVersion " + j3 + " not supported", null);
            case 18401:
                if (j3 == 5) {
                    return;
                }
                throw zzbh.zza("ContentEncAlgo " + j3 + " not supported", null);
            case 18408:
                if (j3 == 1) {
                    return;
                }
                throw zzbh.zza("AESSettingsCipherMode " + j3 + " not supported", null);
            case 21420:
                this.zzE = j3 + this.zzx;
                return;
            case 21432:
                int i4 = (int) j3;
                zzt(i3);
                if (i4 == 0) {
                    this.zzB.zzw = 0;
                    return;
                }
                if (i4 == 1) {
                    this.zzB.zzw = 2;
                    return;
                } else if (i4 == 3) {
                    this.zzB.zzw = 1;
                    return;
                } else {
                    if (i4 != 15) {
                        return;
                    }
                    this.zzB.zzw = 3;
                    return;
                }
            case 21680:
                zzt(i3);
                this.zzB.zzo = (int) j3;
                return;
            case 21682:
                zzt(i3);
                this.zzB.zzq = (int) j3;
                return;
            case 21690:
                zzt(i3);
                this.zzB.zzp = (int) j3;
                return;
            case 21930:
                z2 = j3 == 1;
                zzt(i3);
                this.zzB.zzU = z2;
                return;
            case 21938:
                zzt(i3);
                zzaho zzahoVar = this.zzB;
                zzahoVar.zzx = true;
                zzahoVar.zzn = (int) j3;
                return;
            case 21998:
                zzt(i3);
                this.zzB.zzf = (int) j3;
                return;
            case 22186:
                zzt(i3);
                this.zzB.zzR = j3;
                return;
            case 22203:
                zzt(i3);
                this.zzB.zzS = j3;
                return;
            case 25188:
                zzt(i3);
                this.zzB.zzP = (int) j3;
                return;
            case 30114:
                this.zzY = j3;
                return;
            case 30321:
                int i5 = (int) j3;
                zzt(i3);
                if (i5 == 0) {
                    this.zzB.zzr = 0;
                    return;
                }
                if (i5 == 1) {
                    this.zzB.zzr = 1;
                    return;
                } else if (i5 == 2) {
                    this.zzB.zzr = 2;
                    return;
                } else {
                    if (i5 != 3) {
                        return;
                    }
                    this.zzB.zzr = 3;
                    return;
                }
            case 2352003:
                zzt(i3);
                this.zzB.zze = (int) j3;
                return;
            case 2807729:
                this.zzy = j3;
                return;
            default:
                switch (i3) {
                    case 21945:
                        int i6 = (int) j3;
                        zzt(i3);
                        if (i6 == 1) {
                            this.zzB.zzA = 2;
                            return;
                        } else {
                            if (i6 != 2) {
                                return;
                            }
                            this.zzB.zzA = 1;
                            return;
                        }
                    case 21946:
                        zzt(i3);
                        int iZzb = zzm.zzb((int) j3);
                        if (iZzb != -1) {
                            this.zzB.zzz = iZzb;
                            return;
                        }
                        return;
                    case 21947:
                        zzt(i3);
                        this.zzB.zzx = true;
                        int iZza = zzm.zza((int) j3);
                        if (iZza != -1) {
                            this.zzB.zzy = iZza;
                            return;
                        }
                        return;
                    case 21948:
                        zzt(i3);
                        this.zzB.zzB = (int) j3;
                        return;
                    case 21949:
                        zzt(i3);
                        this.zzB.zzC = (int) j3;
                        return;
                    default:
                        return;
                }
        }
    }

    @CallSuper
    protected final void zzm(int i3, long j3, long j4) throws zzbh {
        zzdb.zzb(this.zzai);
        if (i3 == 160) {
            this.zzX = false;
            this.zzY = 0L;
            return;
        }
        if (i3 == 174) {
            this.zzB = new zzaho();
            return;
        }
        if (i3 == 187) {
            this.zzL = false;
            return;
        }
        if (i3 == 19899) {
            this.zzD = -1;
            this.zzE = -1L;
            return;
        }
        if (i3 == 20533) {
            zzt(i3);
            this.zzB.zzg = true;
            return;
        }
        if (i3 == 21968) {
            zzt(i3);
            this.zzB.zzx = true;
            return;
        }
        if (i3 == 408125543) {
            long j5 = this.zzx;
            if (j5 != -1 && j5 != j3) {
                throw zzbh.zza("Multiple Segment elements not supported", null);
            }
            this.zzx = j3;
            this.zzw = j4;
            return;
        }
        if (i3 == 475249515) {
            this.zzJ = new zzdu(32);
            this.zzK = new zzdu(32);
        } else if (i3 == 524531317 && !this.zzC) {
            if (this.zzi && this.zzG != -1) {
                this.zzF = true;
            } else {
                this.zzai.zzO(new zzadp(this.zzA, 0L));
                this.zzC = true;
            }
        }
    }

    @CallSuper
    protected final void zzn(int i3, String str) throws zzbh {
        if (i3 == 134) {
            zzt(i3);
            this.zzB.zzb = str;
            return;
        }
        if (i3 == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                return;
            }
            throw zzbh.zza("DocType " + str + " not supported", null);
        }
        if (i3 == 21358) {
            zzt(i3);
            this.zzB.zza = str;
        } else {
            if (i3 != 2274716) {
                return;
            }
            zzt(i3);
            this.zzB.zzZ = str;
        }
    }
}
