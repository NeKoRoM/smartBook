package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class zzqw implements zzpu {
    private static final Object zza = new Object();

    @Nullable
    @GuardedBy
    private static ScheduledExecutorService zzb;

    @GuardedBy
    private static int zzc;
    private boolean zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private long zzE;
    private int zzF;
    private boolean zzG;
    private boolean zzH;
    private long zzI;
    private float zzJ;

    @Nullable
    private ByteBuffer zzK;
    private int zzL;

    @Nullable
    private ByteBuffer zzM;
    private boolean zzN;
    private boolean zzO;
    private boolean zzP;
    private boolean zzQ;
    private int zzR;
    private zzh zzS;

    @Nullable
    private zzow zzT;
    private long zzU;
    private boolean zzV;
    private boolean zzW;

    @Nullable
    private Looper zzX;
    private long zzY;
    private long zzZ;
    private Handler zzaa;
    private final zzqm zzab;
    private final zzqc zzac;

    @Nullable
    private final Context zzd;
    private final zzpz zze;
    private final zzrg zzf;
    private final zzfzo zzg;
    private final zzfzo zzh;
    private final zzpy zzi;
    private final ArrayDeque zzj;
    private zzqu zzk;
    private final zzqq zzl;
    private final zzqq zzm;

    @Nullable
    private zzoj zzn;

    @Nullable
    private zzpr zzo;

    @Nullable
    private zzql zzp;
    private zzql zzq;
    private zzcj zzr;

    @Nullable
    private AudioTrack zzs;
    private zzop zzt;
    private zzov zzu;

    @Nullable
    private zzqp zzv;
    private zzg zzw;

    @Nullable
    private zzqn zzx;
    private zzqn zzy;
    private zzbj zzz;

    /* synthetic */ zzqw(zzqk zzqkVar, zzqv zzqvVar) {
        zzop zzopVarZzc;
        Context context = zzqkVar.zza;
        this.zzd = context;
        zzg zzgVar = zzg.zza;
        this.zzw = zzgVar;
        zzqv zzqvVar2 = null;
        if (context != null) {
            zzop zzopVar = zzop.zza;
            int i3 = zzen.zza;
            zzopVarZzc = zzop.zzc(context, zzgVar, null);
        } else {
            zzopVarZzc = zzqkVar.zzb;
        }
        this.zzt = zzopVarZzc;
        this.zzab = zzqkVar.zze;
        int i4 = zzen.zza;
        zzqc zzqcVar = zzqkVar.zzf;
        zzqcVar.getClass();
        this.zzac = zzqcVar;
        this.zzi = new zzpy(new zzqr(this, zzqvVar2));
        zzpz zzpzVar = new zzpz();
        this.zze = zzpzVar;
        zzrg zzrgVar = new zzrg();
        this.zzf = zzrgVar;
        this.zzg = zzfzo.zzq(new zzcq(), zzpzVar, zzrgVar);
        this.zzh = zzfzo.zzo(new zzrf());
        this.zzJ = 1.0f;
        this.zzR = 0;
        this.zzS = new zzh(0, 0.0f);
        zzbj zzbjVar = zzbj.zza;
        this.zzy = new zzqn(zzbjVar, 0L, 0L, null);
        this.zzz = zzbjVar;
        this.zzA = false;
        this.zzj = new ArrayDeque();
        this.zzl = new zzqq();
        this.zzm = new zzqq();
    }

    public static /* synthetic */ void zzG(zzqw zzqwVar) {
        if (zzqwVar.zzZ >= 300000) {
            ((zzra) zzqwVar.zzo).zza.zzn = true;
            zzqwVar.zzZ = 0L;
        }
    }

    static /* synthetic */ void zzI(AudioTrack audioTrack, final zzpr zzprVar, Handler handler, final zzpo zzpoVar) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (zzprVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqg
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((zzra) zzprVar).zza.zzc.zzd(zzpoVar);
                    }
                });
            }
            synchronized (zza) {
                try {
                    int i3 = zzc - 1;
                    zzc = i3;
                    if (i3 == 0) {
                        zzb.shutdown();
                        zzb = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (zzprVar != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqg
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((zzra) zzprVar).zza.zzc.zzd(zzpoVar);
                    }
                });
            }
            synchronized (zza) {
                try {
                    int i4 = zzc - 1;
                    zzc = i4;
                    if (i4 == 0) {
                        zzb.shutdown();
                        zzb = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean zzK() {
        boolean z2;
        synchronized (zza) {
            z2 = zzc > 0;
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzL() {
        zzql zzqlVar = this.zzq;
        return zzqlVar.zzc == 0 ? this.zzB / ((long) zzqlVar.zzb) : this.zzC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zzM() {
        zzql zzqlVar = this.zzq;
        if (zzqlVar.zzc != 0) {
            return this.zzE;
        }
        long j3 = this.zzD;
        long j4 = zzqlVar.zzd;
        int i3 = zzen.zza;
        return ((j3 + j4) - 1) / j4;
    }

    private final AudioTrack zzN(zzql zzqlVar) throws zzpq {
        try {
            return zzqlVar.zza(this.zzw, this.zzR);
        } catch (zzpq e3) {
            zzpr zzprVar = this.zzo;
            if (zzprVar != null) {
                zzprVar.zza(e3);
            }
            throw e3;
        }
    }

    private final void zzO(long j3) {
        zzbj zzbjVar;
        boolean z2;
        if (zzab()) {
            zzqm zzqmVar = this.zzab;
            zzbjVar = this.zzz;
            zzqmVar.zzc(zzbjVar);
        } else {
            zzbjVar = zzbj.zza;
        }
        zzbj zzbjVar2 = zzbjVar;
        this.zzz = zzbjVar2;
        if (zzab()) {
            zzqm zzqmVar2 = this.zzab;
            z2 = this.zzA;
            zzqmVar2.zzd(z2);
        } else {
            z2 = false;
        }
        this.zzA = z2;
        this.zzj.add(new zzqn(zzbjVar2, Math.max(0L, j3), zzen.zzt(zzM(), this.zzq.zze), null));
        zzX();
        zzpr zzprVar = this.zzo;
        if (zzprVar != null) {
            ((zzra) zzprVar).zza.zzc.zzw(this.zzA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    private final void zzP(long j3) throws Exception {
        zzpr zzprVar;
        if (this.zzM == null || this.zzm.zzc()) {
            return;
        }
        int iRemaining = this.zzM.remaining();
        boolean z2 = true;
        int iWrite = this.zzs.write(this.zzM, iRemaining, 1);
        this.zzU = SystemClock.elapsedRealtime();
        if (iWrite < 0) {
            if ((zzen.zza < 24 || iWrite != -6) && iWrite != -32) {
                z2 = false;
            } else if (zzM() <= 0) {
                if (zzaa(this.zzs)) {
                    zzQ();
                } else {
                    z2 = false;
                }
            }
            zzpt zzptVar = new zzpt(iWrite, this.zzq.zza, z2);
            zzpr zzprVar2 = this.zzo;
            if (zzprVar2 != null) {
                zzprVar2.zza(zzptVar);
            }
            if (zzptVar.zzb) {
                this.zzt = zzop.zza;
                throw zzptVar;
            }
            this.zzm.zzb(zzptVar);
            return;
        }
        this.zzm.zza();
        if (zzaa(this.zzs)) {
            if (this.zzE > 0) {
                this.zzW = false;
            }
            if (this.zzQ && (zzprVar = this.zzo) != null && iWrite < iRemaining) {
            }
        }
        int i3 = this.zzq.zzc;
        if (i3 == 0) {
            this.zzD += (long) iWrite;
        }
        if (iWrite == iRemaining) {
            if (i3 != 0) {
                zzdb.zzf(this.zzM == this.zzK);
                this.zzE += ((long) this.zzF) * ((long) this.zzL);
            }
            this.zzM = null;
        }
    }

    private final void zzQ() {
        if (this.zzq.zzc()) {
            this.zzV = true;
        }
    }

    private final void zzR() {
        if (this.zzu != null || this.zzd == null) {
            return;
        }
        this.zzX = Looper.myLooper();
        zzov zzovVar = new zzov(this.zzd, new zzqf(this), this.zzw, this.zzT);
        this.zzu = zzovVar;
        this.zzt = zzovVar.zzc();
    }

    private final void zzS() {
        if (this.zzO) {
            return;
        }
        this.zzO = true;
        this.zzi.zzb(zzM());
        if (zzaa(this.zzs)) {
            this.zzP = false;
        }
        this.zzs.stop();
    }

    private final void zzT(long j3) throws Exception {
        zzP(j3);
        if (this.zzM != null) {
            return;
        }
        if (!this.zzr.zzh()) {
            ByteBuffer byteBuffer = this.zzK;
            if (byteBuffer != null) {
                zzV(byteBuffer);
                zzP(j3);
                return;
            }
            return;
        }
        while (!this.zzr.zzg()) {
            do {
                ByteBuffer byteBufferZzb = this.zzr.zzb();
                if (byteBufferZzb.hasRemaining()) {
                    zzV(byteBufferZzb);
                    zzP(j3);
                } else {
                    ByteBuffer byteBuffer2 = this.zzK;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.zzr.zze(this.zzK);
                    }
                }
            } while (this.zzM == null);
            return;
        }
    }

    private final void zzU(zzbj zzbjVar) {
        zzqn zzqnVar = new zzqn(zzbjVar, C16907C.TIME_UNSET, C16907C.TIME_UNSET, null);
        if (zzZ()) {
            this.zzx = zzqnVar;
        } else {
            this.zzy = zzqnVar;
        }
    }

    private final void zzV(ByteBuffer byteBuffer) {
        zzdb.zzf(this.zzM == null);
        if (byteBuffer.hasRemaining()) {
            this.zzM = byteBuffer;
        }
    }

    private final void zzW() {
        if (zzZ()) {
            this.zzs.setVolume(this.zzJ);
        }
    }

    private final void zzX() {
        zzcj zzcjVar = this.zzq.zzi;
        this.zzr = zzcjVar;
        zzcjVar.zzc();
    }

    private final boolean zzY() throws Exception {
        if (!this.zzr.zzh()) {
            zzP(Long.MIN_VALUE);
            return this.zzM == null;
        }
        this.zzr.zzd();
        zzT(Long.MIN_VALUE);
        if (!this.zzr.zzg()) {
            return false;
        }
        ByteBuffer byteBuffer = this.zzM;
        return byteBuffer == null || !byteBuffer.hasRemaining();
    }

    private final boolean zzZ() {
        return this.zzs != null;
    }

    private static boolean zzaa(AudioTrack audioTrack) {
        return zzen.zza >= 29 && audioTrack.isOffloadedPlayback();
    }

    private final boolean zzab() {
        zzql zzqlVar = this.zzq;
        if (zzqlVar.zzc != 0) {
            return false;
        }
        int i3 = zzqlVar.zza.zzE;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final boolean zzA(zzad zzadVar) {
        return zza(zzadVar) != 0;
    }

    public final void zzJ(zzop zzopVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.zzX;
        if (looper == looperMyLooper) {
            if (zzopVar.equals(this.zzt)) {
                return;
            }
            this.zzt = zzopVar;
            zzpr zzprVar = this.zzo;
            if (zzprVar != null) {
                ((zzra) zzprVar).zza.zzB();
                return;
            }
            return;
        }
        String name = looper == null ? "null" : looper.getThread().getName();
        throw new IllegalStateException("Current looper (" + (looperMyLooper != null ? looperMyLooper.getThread().getName() : "null") + ") is not the playback looper (" + name + ")");
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final int zza(zzad zzadVar) {
        zzR();
        if (!MimeTypes.AUDIO_RAW.equals(zzadVar.zzo)) {
            return this.zzt.zzb(zzadVar, this.zzw) != null ? 2 : 0;
        }
        if (zzen.zzJ(zzadVar.zzE)) {
            return zzadVar.zzE != 2 ? 1 : 2;
        }
        zzdt.zzf("DefaultAudioSink", "Invalid PCM encoding: " + zzadVar.zzE);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final long zzb(boolean z2) {
        long jZzq;
        if (!zzZ() || this.zzH) {
            return Long.MIN_VALUE;
        }
        long jMin = Math.min(this.zzi.zza(z2), zzen.zzt(zzM(), this.zzq.zze));
        while (!this.zzj.isEmpty() && jMin >= ((zzqn) this.zzj.getFirst()).zzc) {
            this.zzy = (zzqn) this.zzj.remove();
        }
        long j3 = jMin - this.zzy.zzc;
        if (this.zzj.isEmpty()) {
            jZzq = this.zzy.zzb + this.zzab.zza(j3);
        } else {
            zzqn zzqnVar = (zzqn) this.zzj.getFirst();
            jZzq = zzqnVar.zzb - zzen.zzq(zzqnVar.zzc - jMin, this.zzy.zza.zzb);
        }
        long jZzb = this.zzab.zzb();
        long jZzt = jZzq + zzen.zzt(jZzb, this.zzq.zze);
        long j4 = this.zzY;
        if (jZzb > j4) {
            long jZzt2 = zzen.zzt(jZzb - j4, this.zzq.zze);
            this.zzY = jZzb;
            this.zzZ += jZzt2;
            if (this.zzaa == null) {
                this.zzaa = new Handler(Looper.myLooper());
            }
            this.zzaa.removeCallbacksAndMessages(null);
            this.zzaa.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqe
                @Override // java.lang.Runnable
                public final void run() {
                    zzqw.zzG(this.zza);
                }
            }, 100L);
        }
        return jZzt;
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final zzbj zzc() {
        return this.zzz;
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final zzoz zzd(zzad zzadVar) {
        return this.zzV ? zzoz.zza : this.zzac.zza(zzadVar, this.zzw);
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zze(zzad zzadVar, int i3, @Nullable int[] iArr) throws zzpp {
        int iIntValue;
        zzcj zzcjVar;
        int i4;
        int iIntValue2;
        int iZzk;
        int i5;
        int iZzk2;
        int iMax;
        zzR();
        if (MimeTypes.AUDIO_RAW.equals(zzadVar.zzo)) {
            zzdb.zzd(zzen.zzJ(zzadVar.zzE));
            iZzk = zzen.zzk(zzadVar.zzE) * zzadVar.zzC;
            zzfzl zzfzlVar = new zzfzl();
            zzfzlVar.zzh(this.zzg);
            zzfzlVar.zzg(this.zzab.zze());
            zzcj zzcjVar2 = new zzcj(zzfzlVar.zzi());
            if (zzcjVar2.equals(this.zzr)) {
                zzcjVar2 = this.zzr;
            }
            this.zzf.zzq(zzadVar.zzF, zzadVar.zzG);
            this.zze.zzo(iArr);
            try {
                zzck zzckVarZza = zzcjVar2.zza(new zzck(zzadVar.zzD, zzadVar.zzC, zzadVar.zzE));
                iIntValue = zzckVarZza.zzd;
                i4 = zzckVarZza.zzb;
                int i6 = zzckVarZza.zzc;
                iIntValue2 = zzen.zzi(i6);
                zzcjVar = zzcjVar2;
                iZzk2 = zzen.zzk(iIntValue) * i6;
                i5 = 0;
            } catch (zzcl e3) {
                throw new zzpp(e3, zzadVar);
            }
        } else {
            zzcj zzcjVar3 = new zzcj(zzfzo.zzn());
            int i7 = zzadVar.zzD;
            zzoz zzozVar = zzoz.zza;
            Pair pairZzb = this.zzt.zzb(zzadVar, this.zzw);
            if (pairZzb == null) {
                throw new zzpp("Unable to configure passthrough for: ".concat(String.valueOf(zzadVar)), zzadVar);
            }
            iIntValue = ((Integer) pairZzb.first).intValue();
            zzcjVar = zzcjVar3;
            i4 = i7;
            iIntValue2 = ((Integer) pairZzb.second).intValue();
            iZzk = -1;
            i5 = 2;
            iZzk2 = -1;
        }
        if (iIntValue == 0) {
            throw new zzpp("Invalid output encoding (mode=" + i5 + ") for: " + String.valueOf(zzadVar), zzadVar);
        }
        if (iIntValue2 == 0) {
            throw new zzpp("Invalid output channel config (mode=" + i5 + ") for: " + String.valueOf(zzadVar), zzadVar);
        }
        int i8 = zzadVar.zzj;
        if (MimeTypes.AUDIO_DTS_EXPRESS.equals(zzadVar.zzo) && i8 == -1) {
            i8 = 768000;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i4, iIntValue2, iIntValue);
        zzdb.zzf(minBufferSize != -2);
        int i9 = iZzk2 != -1 ? iZzk2 : 1;
        int i10 = 250000;
        if (i5 == 0) {
            iMax = Math.max(zzqy.zza(250000, i4, i9), Math.min(minBufferSize * 4, zzqy.zza(750000, i4, i9)));
        } else if (i5 != 1) {
            if (iIntValue == 5) {
                i10 = 500000;
            } else if (iIntValue == 8) {
                i10 = 1000000;
                iIntValue = 8;
            }
            iMax = zzgcr.zzb((((long) i10) * ((long) (i8 != -1 ? zzgck.zzb(i8, 8, RoundingMode.CEILING) : zzqy.zzb(iIntValue)))) / 1000000);
        } else {
            iMax = zzgcr.zzb((((long) zzqy.zzb(iIntValue)) * 50000000) / 1000000);
        }
        int i11 = iIntValue;
        int iMax2 = (((Math.max(minBufferSize, iMax) + i9) - 1) / i9) * i9;
        this.zzV = false;
        zzql zzqlVar = new zzql(zzadVar, iZzk, i5, iZzk2, i4, iIntValue2, i11, iMax2, zzcjVar, false, false, false);
        if (zzZ()) {
            this.zzp = zzqlVar;
        } else {
            this.zzq = zzqlVar;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzf() {
        zzqp zzqpVar;
        if (zzZ()) {
            this.zzB = 0L;
            this.zzC = 0L;
            this.zzD = 0L;
            this.zzE = 0L;
            this.zzW = false;
            this.zzF = 0;
            this.zzy = new zzqn(this.zzz, 0L, 0L, null);
            this.zzI = 0L;
            this.zzx = null;
            this.zzj.clear();
            this.zzK = null;
            this.zzL = 0;
            this.zzM = null;
            this.zzO = false;
            this.zzN = false;
            this.zzP = false;
            this.zzf.zzp();
            zzX();
            if (this.zzi.zzh()) {
                this.zzs.pause();
            }
            if (zzaa(this.zzs)) {
                zzqu zzquVar = this.zzk;
                zzquVar.getClass();
                zzquVar.zzb(this.zzs);
            }
            final zzpo zzpoVarZzb = this.zzq.zzb();
            zzql zzqlVar = this.zzp;
            if (zzqlVar != null) {
                this.zzq = zzqlVar;
                this.zzp = null;
            }
            this.zzi.zzc();
            if (zzen.zza >= 24 && (zzqpVar = this.zzv) != null) {
                zzqpVar.zzb();
                this.zzv = null;
            }
            final AudioTrack audioTrack = this.zzs;
            final zzpr zzprVar = this.zzo;
            final Handler handler = new Handler(Looper.myLooper());
            synchronized (zza) {
                try {
                    if (zzb == null) {
                        final String str = "ExoPlayer:AudioTrackReleaseThread";
                        zzb = Executors.newSingleThreadScheduledExecutor(new ThreadFactory(str) { // from class: com.google.android.gms.internal.ads.zzem
                            public final /* synthetic */ String zza = "ExoPlayer:AudioTrackReleaseThread";

                            @Override // java.util.concurrent.ThreadFactory
                            public final Thread newThread(Runnable runnable) {
                                return new Thread(runnable, this.zza);
                            }
                        });
                    }
                    zzc++;
                    zzb.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzqd
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzqw.zzI(audioTrack, zzprVar, handler, zzpoVarZzb);
                        }
                    }, 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.zzs = null;
        }
        this.zzm.zza();
        this.zzl.zza();
        this.zzY = 0L;
        this.zzZ = 0L;
        Handler handler2 = this.zzaa;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzg() {
        this.zzG = true;
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzh() {
        this.zzQ = false;
        if (zzZ()) {
            if (this.zzi.zzk() || zzaa(this.zzs)) {
                this.zzs.pause();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzi() {
        this.zzQ = true;
        if (zzZ()) {
            this.zzi.zzf();
            this.zzs.play();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzj() throws zzpt {
        if (!this.zzN && zzZ() && zzY()) {
            zzS();
            this.zzN = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzk() {
        zzov zzovVar = this.zzu;
        if (zzovVar != null) {
            zzovVar.zzi();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzl() {
        zzf();
        zzfzo zzfzoVar = this.zzg;
        int size = zzfzoVar.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((zzcm) zzfzoVar.get(i3)).zzf();
        }
        zzfzo zzfzoVar2 = this.zzh;
        int size2 = zzfzoVar2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((zzcm) zzfzoVar2.get(i4)).zzf();
        }
        zzcj zzcjVar = this.zzr;
        if (zzcjVar != null) {
            zzcjVar.zzf();
        }
        this.zzQ = false;
        this.zzV = false;
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzm(zzg zzgVar) {
        if (this.zzw.equals(zzgVar)) {
            return;
        }
        this.zzw = zzgVar;
        zzov zzovVar = this.zzu;
        if (zzovVar != null) {
            zzovVar.zzg(zzgVar);
        }
        zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzn(int i3) {
        if (this.zzR != i3) {
            this.zzR = i3;
            zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzo(zzh zzhVar) {
        if (this.zzS.equals(zzhVar)) {
            return;
        }
        if (this.zzs != null) {
            int i3 = this.zzS.zza;
        }
        this.zzS = zzhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzp(zzdc zzdcVar) {
        this.zzi.zze(zzdcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzq(zzpr zzprVar) {
        this.zzo = zzprVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    @RequiresApi
    public final void zzr(int i3, int i4) {
        AudioTrack audioTrack = this.zzs;
        if (audioTrack != null) {
            zzaa(audioTrack);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzs(zzbj zzbjVar) {
        this.zzz = new zzbj(Math.max(0.1f, Math.min(zzbjVar.zzb, 8.0f)), Math.max(0.1f, Math.min(zzbjVar.zzc, 8.0f)));
        zzU(zzbjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzt(@Nullable zzoj zzojVar) {
        this.zzn = zzojVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    @RequiresApi
    public final void zzu(@Nullable AudioDeviceInfo audioDeviceInfo) {
        this.zzT = audioDeviceInfo == null ? null : new zzow(audioDeviceInfo);
        zzov zzovVar = this.zzu;
        if (zzovVar != null) {
            zzovVar.zzh(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.zzs;
        if (audioTrack != null) {
            zzqh.zza(audioTrack, this.zzT);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzv(boolean z2) {
        this.zzA = z2;
        zzU(this.zzz);
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final void zzw(float f3) {
        if (this.zzJ != f3) {
            this.zzJ = f3;
            zzW();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:114:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:136:0x0261  */
    /* JADX WARN: Code duplicated, block: B:137:0x0266  */
    /* JADX WARN: Code duplicated, block: B:139:0x0272  */
    /* JADX WARN: Code duplicated, block: B:142:0x027d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0286  */
    /* JADX WARN: Code duplicated, block: B:145:0x028a  */
    /* JADX WARN: Code duplicated, block: B:147:0x0294 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x0296 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x0298  */
    /* JADX WARN: Code duplicated, block: B:151:0x02af  */
    /* JADX WARN: Code duplicated, block: B:153:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:154:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ee  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzpu
    public final boolean zzx(ByteBuffer byteBuffer, long j3, int i3) throws Exception {
        AudioTrack audioTrackZzN;
        zzov zzovVar;
        zzoj zzojVar;
        boolean z2;
        int iZzb;
        int iPosition;
        byte b3;
        int i4;
        int i5;
        int i6;
        byte b4;
        int i7;
        int i8;
        ByteBuffer byteBuffer2 = this.zzK;
        zzdb.zzd(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.zzp != null) {
            if (!zzY()) {
                return false;
            }
            zzql zzqlVar = this.zzp;
            zzql zzqlVar2 = this.zzq;
            if (zzqlVar2.zzc == zzqlVar.zzc && zzqlVar2.zzg == zzqlVar.zzg && zzqlVar2.zze == zzqlVar.zze && zzqlVar2.zzf == zzqlVar.zzf && zzqlVar2.zzd == zzqlVar.zzd) {
                this.zzq = zzqlVar;
                this.zzp = null;
                AudioTrack audioTrack = this.zzs;
                if (audioTrack != null && zzaa(audioTrack)) {
                    boolean z3 = this.zzq.zzk;
                }
            } else {
                zzS();
                if (zzy()) {
                    return false;
                }
                zzf();
            }
            zzO(j3);
        }
        if (!zzZ()) {
            try {
                if (this.zzl.zzc()) {
                    return false;
                }
                try {
                    zzql zzqlVar3 = this.zzq;
                    if (zzqlVar3 == null) {
                        throw null;
                    }
                    audioTrackZzN = zzN(zzqlVar3);
                    this.zzs = audioTrackZzN;
                    if (zzaa(audioTrackZzN)) {
                        AudioTrack audioTrack2 = this.zzs;
                        if (this.zzk == null) {
                            this.zzk = new zzqu(this);
                        }
                        this.zzk.zza(audioTrack2);
                        boolean z4 = this.zzq.zzk;
                    }
                    int i9 = zzen.zza;
                    if (i9 >= 31 && (zzojVar = this.zzn) != null) {
                        zzqi.zza(this.zzs, zzojVar);
                    }
                    this.zzR = this.zzs.getAudioSessionId();
                    zzpy zzpyVar = this.zzi;
                    AudioTrack audioTrack3 = this.zzs;
                    zzql zzqlVar4 = this.zzq;
                    zzpyVar.zzd(audioTrack3, zzqlVar4.zzc == 2, zzqlVar4.zzg, zzqlVar4.zzd, zzqlVar4.zzh);
                    zzW();
                    int i10 = this.zzS.zza;
                    zzow zzowVar = this.zzT;
                    if (zzowVar != null && i9 >= 23) {
                        zzqh.zza(this.zzs, zzowVar);
                        zzov zzovVar2 = this.zzu;
                        if (zzovVar2 != null) {
                            zzovVar2.zzh(this.zzT.zza);
                        }
                    }
                    if (i9 >= 24 && (zzovVar = this.zzu) != null) {
                        this.zzv = new zzqp(this.zzs, zzovVar);
                    }
                    this.zzH = true;
                    zzpr zzprVar = this.zzo;
                    if (zzprVar != null) {
                        ((zzra) zzprVar).zza.zzc.zzc(this.zzq.zzb());
                    }
                } catch (zzpq e3) {
                    zzql zzqlVar5 = this.zzq;
                    if (zzqlVar5.zzh > 1000000) {
                        zzql zzqlVar6 = new zzql(zzqlVar5.zza, zzqlVar5.zzb, zzqlVar5.zzc, zzqlVar5.zzd, zzqlVar5.zze, zzqlVar5.zzf, zzqlVar5.zzg, 1000000, zzqlVar5.zzi, false, false, false);
                        try {
                            audioTrackZzN = zzN(zzqlVar6);
                            this.zzq = zzqlVar6;
                        } catch (zzpq e4) {
                            e3.addSuppressed(e4);
                            zzQ();
                            throw e3;
                        }
                    }
                    zzQ();
                    throw e3;
                }
            } catch (zzpq e5) {
                if (e5.zzb) {
                    throw e5;
                }
                this.zzl.zzb(e5);
                return false;
            }
        }
        this.zzl.zza();
        if (this.zzH) {
            this.zzI = Math.max(0L, j3);
            this.zzG = false;
            this.zzH = false;
            zzO(j3);
            if (this.zzQ) {
                zzi();
            }
        }
        if (!this.zzi.zzj(zzM())) {
            return false;
        }
        if (this.zzK == null) {
            zzdb.zzd(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            zzql zzqlVar7 = this.zzq;
            if (zzqlVar7.zzc != 0 && this.zzF == 0) {
                int i11 = zzqlVar7.zzg;
                if (i11 == 20) {
                    z2 = true;
                    iZzb = zzadm.zzb(byteBuffer);
                } else if (i11 != 30) {
                    switch (i11) {
                        case 5:
                        case 6:
                            iZzb = zzabr.zza(byteBuffer);
                            z2 = true;
                            break;
                        case 7:
                        case 8:
                            int i12 = zzacq.zza;
                            if (byteBuffer.getInt(0) == -233094848) {
                                z2 = true;
                                iZzb = 1024;
                            } else {
                                if (byteBuffer.getInt(0) == -398277519) {
                                    iZzb = 1024;
                                } else if (byteBuffer.getInt(0) != 622876772) {
                                    iPosition = byteBuffer.position();
                                    b3 = byteBuffer.get(iPosition);
                                    if (b3 != -2) {
                                        if (b3 != -1) {
                                            if (b3 != 31) {
                                                i6 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                                                i7 = byteBuffer.get(iPosition + 5) & 252;
                                                i5 = 2;
                                            } else {
                                                i5 = 2;
                                                i6 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                                                b4 = byteBuffer.get(iPosition + 6);
                                            }
                                            i4 = (i7 >> i5) | i6;
                                            z2 = true;
                                        } else {
                                            i5 = 2;
                                            i6 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                                            b4 = byteBuffer.get(iPosition + 7);
                                        }
                                        i7 = b4 & 60;
                                        i4 = (i7 >> i5) | i6;
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                        i4 = ((byteBuffer.get(iPosition + 5) & 1) << 6) | ((byteBuffer.get(iPosition + 4) & 252) >> 2);
                                    }
                                    iZzb = (i4 + (z2 ? 1 : 0)) * 32;
                                } else {
                                    iZzb = 4096;
                                }
                                z2 = true;
                            }
                            break;
                        case 9:
                            iZzb = zzadk.zzc(zzen.zzj(byteBuffer, byteBuffer.position()));
                            if (iZzb == -1) {
                                throw new IllegalArgumentException();
                            }
                            z2 = true;
                            break;
                        case 10:
                            iZzb = 1024;
                            z2 = true;
                            break;
                        case 11:
                        case 12:
                            iZzb = C13781a.f101803n;
                            z2 = true;
                            break;
                        default:
                            switch (i11) {
                                case 14:
                                    int i13 = zzabr.zza;
                                    int iPosition2 = byteBuffer.position();
                                    int iLimit = byteBuffer.limit() - 10;
                                    int i14 = iPosition2;
                                    while (true) {
                                        if (i14 > iLimit) {
                                            i8 = -1;
                                        } else if ((zzen.zzj(byteBuffer, i14 + 4) & (-2)) == -126718022) {
                                            i8 = i14 - iPosition2;
                                        } else {
                                            i14++;
                                        }
                                    }
                                    if (i8 != -1) {
                                        iZzb = (40 << ((byteBuffer.get((byteBuffer.position() + i8) + ((byteBuffer.get((byteBuffer.position() + i8) + 7) & 255) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                                    } else {
                                        iZzb = 0;
                                    }
                                    break;
                                case 15:
                                    iZzb = 512;
                                    break;
                                case 16:
                                    iZzb = 1024;
                                    break;
                                case 17:
                                    int i15 = zzabu.zza;
                                    byte[] bArr = new byte[16];
                                    int iPosition3 = byteBuffer.position();
                                    byteBuffer.get(bArr);
                                    byteBuffer.position(iPosition3);
                                    iZzb = zzabu.zza(new zzec(bArr, 16)).zzc;
                                    break;
                                case 18:
                                    iZzb = zzabr.zza(byteBuffer);
                                    break;
                                default:
                                    throw new IllegalStateException("Unexpected audio encoding: " + i11);
                            }
                            z2 = true;
                            break;
                    }
                } else {
                    int i16 = zzacq.zza;
                    if (byteBuffer.getInt(0) == -233094848) {
                        if (byteBuffer.getInt(0) == -398277519) {
                            iZzb = 1024;
                        } else if (byteBuffer.getInt(0) != 622876772) {
                            iZzb = 4096;
                        } else {
                            iPosition = byteBuffer.position();
                            b3 = byteBuffer.get(iPosition);
                            if (b3 != -2) {
                                if (b3 != -1) {
                                    if (b3 != 31) {
                                        i6 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                                        i7 = byteBuffer.get(iPosition + 5) & 252;
                                        i5 = 2;
                                    } else {
                                        i5 = 2;
                                        i6 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                                        b4 = byteBuffer.get(iPosition + 6);
                                    }
                                    i4 = (i7 >> i5) | i6;
                                    z2 = true;
                                } else {
                                    i5 = 2;
                                    i6 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                                    b4 = byteBuffer.get(iPosition + 7);
                                }
                                i7 = b4 & 60;
                                i4 = (i7 >> i5) | i6;
                                z2 = true;
                            } else {
                                z2 = true;
                                i4 = ((byteBuffer.get(iPosition + 5) & 1) << 6) | ((byteBuffer.get(iPosition + 4) & 252) >> 2);
                            }
                            iZzb = (i4 + (z2 ? 1 : 0)) * 32;
                        }
                        z2 = true;
                    } else {
                        z2 = true;
                        iZzb = 1024;
                    }
                }
                this.zzF = iZzb;
                if (iZzb == 0) {
                    return z2;
                }
            }
            if (this.zzx != null) {
                if (!zzY()) {
                    return false;
                }
                zzO(j3);
                this.zzx = null;
            }
            long jZzt = this.zzI + zzen.zzt(zzL() - this.zzf.zzo(), this.zzq.zza.zzD);
            if (!this.zzG && Math.abs(jZzt - j3) > 200000) {
                zzpr zzprVar2 = this.zzo;
                if (zzprVar2 != null) {
                    zzprVar2.zza(new zzps(j3, jZzt));
                }
                this.zzG = true;
            }
            if (this.zzG) {
                if (!zzY()) {
                    return false;
                }
                long j4 = j3 - jZzt;
                this.zzI += j4;
                this.zzG = false;
                zzO(j3);
                zzpr zzprVar3 = this.zzo;
                if (zzprVar3 != null && j4 != 0) {
                    ((zzra) zzprVar3).zza.zzao();
                }
            }
            if (this.zzq.zzc == 0) {
                this.zzB += (long) byteBuffer.remaining();
            } else {
                this.zzC += ((long) this.zzF) * ((long) i3);
            }
            this.zzK = byteBuffer;
            this.zzL = i3;
        }
        zzT(j3);
        if (!this.zzK.hasRemaining()) {
            this.zzK = null;
            this.zzL = 0;
            return true;
        }
        if (!this.zzi.zzi(zzM())) {
            return false;
        }
        zzdt.zzf("DefaultAudioSink", "Resetting stalled audio track");
        zzf();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final boolean zzy() {
        if (zzZ()) {
            return !(zzen.zza >= 29 && this.zzs.isOffloadedPlayback() && this.zzP) && this.zzi.zzg(zzM());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzpu
    public final boolean zzz() {
        if (zzZ()) {
            return this.zzN && !zzy();
        }
        return true;
    }
}
