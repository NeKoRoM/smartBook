package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public final class zzrc extends zzsy implements zzkp {
    private final Context zzb;
    private final zzpm zzc;
    private final zzpu zzd;

    @Nullable
    private final zzsj zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;

    @Nullable
    private zzad zzi;

    @Nullable
    private zzad zzj;
    private long zzk;
    private boolean zzl;
    private boolean zzm;
    private boolean zzn;
    private int zzo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzrc(Context context, zzsl zzslVar, zzta zztaVar, boolean z2, @Nullable Handler handler, @Nullable zzpn zzpnVar, zzpu zzpuVar) {
        super(1, zzslVar, zztaVar, false, 44100.0f);
        zzrb zzrbVar = null;
        zzsj zzsjVar = zzen.zza >= 35 ? new zzsj(zzsi.zza) : null;
        this.zzb = context.getApplicationContext();
        this.zzd = zzpuVar;
        this.zze = zzsjVar;
        this.zzo = -1000;
        this.zzc = new zzpm(handler, zzpnVar);
        zzpuVar.zzq(new zzra(this, zzrbVar));
    }

    private final int zzaQ(zzsq zzsqVar, zzad zzadVar) {
        int i3;
        if (!"OMX.google.raw.decoder".equals(zzsqVar.zza) || (i3 = zzen.zza) >= 24 || (i3 == 23 && zzen.zzM(this.zzb))) {
            return zzadVar.zzp;
        }
        return -1;
    }

    private static List zzaR(zzta zztaVar, zzad zzadVar, boolean z2, zzpu zzpuVar) throws zztf {
        zzsq zzsqVarZza;
        if (zzadVar.zzo == null) {
            return zzfzo.zzn();
        }
        return (!zzpuVar.zzA(zzadVar) || (zzsqVarZza = zztl.zza()) == null) ? zztl.zze(zztaVar, zzadVar, false, false) : zzfzo.zzo(zzsqVarZza);
    }

    private final void zzaS() {
        long jZzb = this.zzd.zzb(zzW());
        if (jZzb != Long.MIN_VALUE) {
            if (!this.zzl) {
                jZzb = Math.max(this.zzk, jZzb);
            }
            this.zzk = jZzb;
            this.zzl = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    protected final void zzA() {
        zzsj zzsjVar;
        this.zzd.zzk();
        if (zzen.zza < 35 || (zzsjVar = this.zze) == null) {
            return;
        }
        zzsjVar.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzhw
    protected final void zzC() {
        this.zzn = false;
        try {
            super.zzC();
            if (this.zzm) {
            }
        } finally {
            if (this.zzm) {
                this.zzm = false;
                this.zzd.zzl();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    protected final void zzD() {
        this.zzd.zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    protected final void zzE() {
        zzaS();
        this.zzd.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzln, com.google.android.gms.internal.ads.zzlq
    public final String zzU() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzln
    public final boolean zzW() {
        return super.zzW() && this.zzd.zzz();
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzln
    public final boolean zzX() {
        return this.zzd.zzy() || super.zzX();
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final float zzZ(float f3, zzad zzadVar, zzad[] zzadVarArr) {
        int iMax = -1;
        for (zzad zzadVar2 : zzadVarArr) {
            int i3 = zzadVar2.zzD;
            if (i3 != -1) {
                iMax = Math.max(iMax, i3);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f3;
    }

    @Override // com.google.android.gms.internal.ads.zzkp
    public final long zza() {
        if (zzcV() == 2) {
            zzaS();
        }
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final int zzaa(zzta zztaVar, zzad zzadVar) throws zztf {
        int i3;
        boolean z2;
        if (!zzbg.zzg(zzadVar.zzo)) {
            return 128;
        }
        int i4 = zzadVar.zzJ;
        boolean zZzaP = zzsy.zzaP(zzadVar);
        int i5 = 1;
        if (!zZzaP || (i4 != 0 && zztl.zza() == null)) {
            i3 = 0;
        } else {
            zzoz zzozVarZzd = this.zzd.zzd(zzadVar);
            if (zzozVarZzd.zzb) {
                i3 = true != zzozVarZzd.zzc ? 512 : 1536;
                if (zzozVarZzd.zzd) {
                    i3 |= C13781a.f101803n;
                }
            } else {
                i3 = 0;
            }
            if (this.zzd.zzA(zzadVar)) {
                return i3 | 172;
            }
        }
        if ((!MimeTypes.AUDIO_RAW.equals(zzadVar.zzo) || this.zzd.zzA(zzadVar)) && this.zzd.zzA(zzen.zzA(2, zzadVar.zzC, zzadVar.zzD))) {
            List listZzaR = zzaR(zztaVar, zzadVar, false, this.zzd);
            if (!listZzaR.isEmpty()) {
                if (zZzaP) {
                    zzsq zzsqVar = (zzsq) listZzaR.get(0);
                    boolean zZze = zzsqVar.zze(zzadVar);
                    if (!zZze) {
                        int i6 = 1;
                        while (true) {
                            if (i6 >= listZzaR.size()) {
                                z2 = true;
                                break;
                            }
                            zzsq zzsqVar2 = (zzsq) listZzaR.get(i6);
                            if (zzsqVar2.zze(zzadVar)) {
                                zzsqVar = zzsqVar2;
                                z2 = false;
                                zZze = true;
                                break;
                            }
                            i6++;
                        }
                    } else {
                        z2 = true;
                        break;
                    }
                    int i7 = true != zZze ? 3 : 4;
                    int i8 = 8;
                    if (zZze && zzsqVar.zzf(zzadVar)) {
                        i8 = 16;
                    }
                    return i7 | i8 | 32 | (true != zzsqVar.zzg ? 0 : 64) | (true != z2 ? 0 : 128) | i3;
                }
                i5 = 2;
            }
        }
        return i5 | 128;
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final zzhy zzab(zzsq zzsqVar, zzad zzadVar, zzad zzadVar2) {
        int i3;
        int i4;
        zzhy zzhyVarZzb = zzsqVar.zzb(zzadVar, zzadVar2);
        int i5 = zzhyVarZzb.zze;
        if (zzaM(zzadVar2)) {
            i5 |= 32768;
        }
        if (zzaQ(zzsqVar, zzadVar2) > this.zzf) {
            i5 |= 64;
        }
        String str = zzsqVar.zza;
        if (i5 != 0) {
            i4 = i5;
            i3 = 0;
        } else {
            i3 = zzhyVarZzb.zzd;
            i4 = 0;
        }
        return new zzhy(str, zzadVar, zzadVar2, i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    @Nullable
    protected final zzhy zzac(zzkj zzkjVar) throws zzig {
        zzad zzadVar = zzkjVar.zza;
        zzadVar.getClass();
        this.zzi = zzadVar;
        zzhy zzhyVarZzac = super.zzac(zzkjVar);
        this.zzc.zzi(zzadVar, zzhyVarZzac);
        return zzhyVarZzac;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    @Override // com.google.android.gms.internal.ads.zzsy
    protected final zzsk zzaf(zzsq zzsqVar, zzad zzadVar, @Nullable MediaCrypto mediaCrypto, float f3) {
        boolean z2;
        zzad[] zzadVarArrZzT = zzT();
        int length = zzadVarArrZzT.length;
        int iZzaQ = zzaQ(zzsqVar, zzadVar);
        if (length != 1) {
            for (zzad zzadVar2 : zzadVarArrZzT) {
                if (zzsqVar.zzb(zzadVar, zzadVar2).zzd != 0) {
                    iZzaQ = Math.max(iZzaQ, zzaQ(zzsqVar, zzadVar2));
                }
            }
        }
        this.zzf = iZzaQ;
        String str = zzsqVar.zza;
        int i3 = zzen.zza;
        if (i3 < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(zzen.zzc)) {
            String str2 = zzen.zzb;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.zzg = z2;
        String str3 = zzsqVar.zza;
        this.zzh = str3.equals("OMX.google.opus.decoder") || str3.equals("c2.android.opus.decoder") || str3.equals("OMX.google.vorbis.decoder") || str3.equals("c2.android.vorbis.decoder");
        String str4 = zzsqVar.zzc;
        int i4 = this.zzf;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str4);
        mediaFormat.setInteger("channel-count", zzadVar.zzC);
        mediaFormat.setInteger("sample-rate", zzadVar.zzD);
        zzdw.zzb(mediaFormat, zzadVar.zzr);
        zzdw.zza(mediaFormat, "max-input-size", i4);
        if (i3 >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f3 != -1.0f) {
                if (i3 == 23) {
                    String str5 = zzen.zzd;
                    if (!"ZTE B2017G".equals(str5) && !"AXON 7 mini".equals(str5)) {
                        mediaFormat.setFloat("operating-rate", f3);
                    }
                } else {
                    mediaFormat.setFloat("operating-rate", f3);
                }
            }
        }
        if (i3 <= 28 && "audio/ac4".equals(zzadVar.zzo)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i3 >= 24 && this.zzd.zza(zzen.zzA(4, zzadVar.zzC, zzadVar.zzD)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i3 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i3 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.zzo));
        }
        this.zzj = (!MimeTypes.AUDIO_RAW.equals(zzsqVar.zzb) || MimeTypes.AUDIO_RAW.equals(zzadVar.zzo)) ? null : zzadVar;
        return zzsk.zza(zzsqVar, mediaFormat, zzadVar, null, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final List zzag(zzta zztaVar, zzad zzadVar, boolean z2) throws zztf {
        return zztl.zzf(zzaR(zztaVar, zzadVar, false, this.zzd), zzadVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final void zzaj(zzhm zzhmVar) {
        zzad zzadVar;
        if (zzen.zza < 29 || (zzadVar = zzhmVar.zza) == null || !Objects.equals(zzadVar.zzo, MimeTypes.AUDIO_OPUS) || !zzaL()) {
            return;
        }
        ByteBuffer byteBuffer = zzhmVar.zzf;
        byteBuffer.getClass();
        zzad zzadVar2 = zzhmVar.zza;
        zzadVar2.getClass();
        int i3 = zzadVar2.zzF;
        if (byteBuffer.remaining() == 8) {
            this.zzd.zzr(i3, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / C16907C.NANOS_PER_SECOND));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final void zzak(Exception exc) {
        zzdt.zzd("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.zzc.zza(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final void zzal(String str, zzsk zzskVar, long j3, long j4) {
        this.zzc.zze(str, j3, j4);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final void zzam(String str) {
        this.zzc.zzf(str);
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final void zzan(zzad zzadVar, @Nullable MediaFormat mediaFormat) throws zzig {
        int iZzn;
        int i3;
        zzad zzadVar2 = this.zzj;
        int[] iArr = null;
        boolean z2 = true;
        if (zzadVar2 != null) {
            zzadVar = zzadVar2;
        } else if (zzaz() != null) {
            mediaFormat.getClass();
            if (MimeTypes.AUDIO_RAW.equals(zzadVar.zzo)) {
                iZzn = zzadVar.zzE;
            } else if (zzen.zza < 24 || !mediaFormat.containsKey("pcm-encoding")) {
                iZzn = mediaFormat.containsKey("v-bits-per-sample") ? zzen.zzn(mediaFormat.getInteger("v-bits-per-sample")) : 2;
            } else {
                iZzn = mediaFormat.getInteger("pcm-encoding");
            }
            zzab zzabVar = new zzab();
            zzabVar.zzZ(MimeTypes.AUDIO_RAW);
            zzabVar.zzT(iZzn);
            zzabVar.zzG(zzadVar.zzF);
            zzabVar.zzH(zzadVar.zzG);
            zzabVar.zzS(zzadVar.zzl);
            zzabVar.zzL(zzadVar.zza);
            zzabVar.zzN(zzadVar.zzb);
            zzabVar.zzO(zzadVar.zzc);
            zzabVar.zzP(zzadVar.zzd);
            zzabVar.zzab(zzadVar.zze);
            zzabVar.zzX(zzadVar.zzf);
            zzabVar.zzz(mediaFormat.getInteger("channel-count"));
            zzabVar.zzaa(mediaFormat.getInteger("sample-rate"));
            zzad zzadVarZzaf = zzabVar.zzaf();
            if (this.zzg && zzadVarZzaf.zzC == 6 && (i3 = zzadVar.zzC) < 6) {
                iArr = new int[i3];
                for (int i4 = 0; i4 < zzadVar.zzC; i4++) {
                    iArr[i4] = i4;
                }
            } else if (this.zzh) {
                int i5 = zzadVarZzaf.zzC;
                if (i5 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i5 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i5 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i5 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i5 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
            zzadVar = zzadVarZzaf;
        }
        try {
            int i6 = zzen.zza;
            if (i6 >= 29) {
                if (zzaL()) {
                    zzn();
                }
                if (i6 < 29) {
                    z2 = false;
                }
                zzdb.zzf(z2);
            }
            this.zzd.zze(zzadVar, 0, iArr);
        } catch (zzpp e3) {
            throw zzcY(e3, e3.zza, false, 5001);
        }
    }

    @CallSuper
    protected final void zzao() {
        this.zzl = true;
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final void zzap() {
        this.zzd.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final void zzaq() throws zzig {
        try {
            this.zzd.zzj();
        } catch (zzpt e3) {
            throw zzcY(e3, e3.zzc, e3.zzb, true != zzaL() ? IronSourceConstants.errorCode_isReadyException : IronSourceConstants.errorCode_loadInProgress);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final boolean zzar(long j3, long j4, @Nullable zzsn zzsnVar, @Nullable ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, zzad zzadVar) throws zzig {
        byteBuffer.getClass();
        if (this.zzj != null && (i4 & 2) != 0) {
            zzsnVar.getClass();
            zzsnVar.zzo(i3, false);
            return true;
        }
        if (z2) {
            if (zzsnVar != null) {
                zzsnVar.zzo(i3, false);
            }
            ((zzsy) this).zza.zzf += i5;
            this.zzd.zzg();
            return true;
        }
        try {
            if (!this.zzd.zzx(byteBuffer, j5, i5)) {
                return false;
            }
            if (zzsnVar != null) {
                zzsnVar.zzo(i3, false);
            }
            ((zzsy) this).zza.zze += i5;
            return true;
        } catch (zzpq e3) {
            zzad zzadVar2 = this.zzi;
            if (zzaL()) {
                zzn();
            }
            throw zzcY(e3, zzadVar2, e3.zzb, 5001);
        } catch (zzpt e4) {
            if (zzaL()) {
                zzn();
            }
            throw zzcY(e4, zzadVar, e4.zzb, IronSourceConstants.errorCode_isReadyException);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy
    protected final boolean zzas(zzad zzadVar) {
        zzn();
        return this.zzd.zzA(zzadVar);
    }

    @Override // com.google.android.gms.internal.ads.zzkp
    public final zzbj zzc() {
        return this.zzd.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzkp
    public final void zzg(zzbj zzbjVar) {
        this.zzd.zzs(zzbjVar);
    }

    @Override // com.google.android.gms.internal.ads.zzkp
    public final boolean zzj() {
        boolean z2 = this.zzn;
        this.zzn = false;
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzln
    @Nullable
    public final zzkp zzl() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzli
    public final void zzu(int i3, @Nullable Object obj) throws zzig {
        zzsj zzsjVar;
        if (i3 == 2) {
            zzpu zzpuVar = this.zzd;
            obj.getClass();
            zzpuVar.zzw(((Float) obj).floatValue());
            return;
        }
        if (i3 == 3) {
            zzg zzgVar = (zzg) obj;
            zzpu zzpuVar2 = this.zzd;
            zzgVar.getClass();
            zzpuVar2.zzm(zzgVar);
            return;
        }
        if (i3 == 6) {
            zzh zzhVar = (zzh) obj;
            zzpu zzpuVar3 = this.zzd;
            zzhVar.getClass();
            zzpuVar3.zzo(zzhVar);
            return;
        }
        if (i3 == 12) {
            if (zzen.zza >= 23) {
                zzqz.zza(this.zzd, obj);
                return;
            }
            return;
        }
        if (i3 == 16) {
            obj.getClass();
            this.zzo = ((Integer) obj).intValue();
            zzsn zzsnVarZzaz = zzaz();
            if (zzsnVarZzaz == null || zzen.zza < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.zzo));
            zzsnVarZzaz.zzq(bundle);
            return;
        }
        if (i3 == 9) {
            zzpu zzpuVar4 = this.zzd;
            obj.getClass();
            zzpuVar4.zzv(((Boolean) obj).booleanValue());
        } else {
            if (i3 != 10) {
                super.zzu(i3, obj);
                return;
            }
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            this.zzd.zzn(iIntValue);
            if (zzen.zza < 35 || (zzsjVar = this.zze) == null) {
                return;
            }
            zzsjVar.zzd(iIntValue);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzhw
    protected final void zzx() {
        this.zzm = true;
        this.zzi = null;
        try {
            this.zzd.zzf();
            super.zzx();
        } catch (Throwable th) {
            super.zzx();
            throw th;
        } finally {
            this.zzc.zzg(((zzsy) this).zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzhw
    protected final void zzy(boolean z2, boolean z3) throws zzig {
        super.zzy(z2, z3);
        this.zzc.zzh(((zzsy) this).zza);
        zzn();
        this.zzd.zzt(zzo());
        this.zzd.zzp(zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzsy, com.google.android.gms.internal.ads.zzhw
    protected final void zzz(long j3, boolean z2) throws zzig {
        super.zzz(j3, z2);
        this.zzd.zzf();
        this.zzk = j3;
        this.zzn = false;
        this.zzl = true;
    }
}
