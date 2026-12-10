package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
final class zzpy {
    private long zzA;
    private long zzB;
    private long zzC;
    private boolean zzD;
    private long zzE;
    private long zzF;
    private boolean zzG;
    private long zzH;
    private zzdc zzI;
    private final zzpx zza;
    private final long[] zzb;

    @Nullable
    private AudioTrack zzc;
    private int zzd;

    @Nullable
    private zzpw zze;
    private int zzf;
    private boolean zzg;
    private long zzh;
    private float zzi;
    private boolean zzj;
    private long zzk;
    private long zzl;

    @Nullable
    private Method zzm;
    private long zzn;
    private boolean zzo;
    private boolean zzp;
    private long zzq;
    private long zzr;
    private long zzs;
    private long zzt;
    private long zzu;
    private int zzv;
    private int zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    public zzpy(zzpx zzpxVar) {
        this.zza = zzpxVar;
        try {
            this.zzm = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.zzb = new long[10];
        this.zzI = zzdc.zza;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009b  */
    private final long zzl() {
        long jZzb = this.zzI.zzb();
        int i3 = 2;
        if (this.zzx != C16907C.TIME_UNSET) {
            AudioTrack audioTrack = this.zzc;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 2) {
                return this.zzz;
            }
            return Math.min(this.zzA, this.zzz + zzen.zzp(zzen.zzq(zzen.zzs(jZzb) - this.zzx, this.zzi), this.zzf));
        }
        if (jZzb - this.zzr >= 5) {
            AudioTrack audioTrack2 = this.zzc;
            audioTrack2.getClass();
            int playState = audioTrack2.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = ((long) audioTrack2.getPlaybackHeadPosition()) & 4294967295L;
                long j3 = 0;
                if (this.zzg) {
                    if (playState != 2) {
                        i3 = playState;
                    } else if (playbackHeadPosition == 0) {
                        this.zzu = this.zzs;
                    }
                    playbackHeadPosition += this.zzu;
                    playState = i3;
                }
                if (zzen.zza > 29) {
                    if (this.zzs > playbackHeadPosition) {
                        this.zzt++;
                    }
                    this.zzs = playbackHeadPosition;
                } else {
                    if (playbackHeadPosition != 0) {
                        j3 = playbackHeadPosition;
                    } else if (this.zzs > 0 && playState == 3) {
                        if (this.zzy == C16907C.TIME_UNSET) {
                            this.zzy = jZzb;
                        }
                    }
                    this.zzy = C16907C.TIME_UNSET;
                    playbackHeadPosition = j3;
                    if (this.zzs > playbackHeadPosition) {
                        this.zzt++;
                    }
                    this.zzs = playbackHeadPosition;
                }
            }
            this.zzr = jZzb;
        }
        return this.zzs + this.zzH + (this.zzt << 32);
    }

    private final long zzm() {
        return zzen.zzt(zzl(), this.zzf);
    }

    private final void zzn() {
        this.zzk = 0L;
        this.zzw = 0;
        this.zzv = 0;
        this.zzl = 0L;
        this.zzC = 0L;
        this.zzF = 0L;
        this.zzj = false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x0073  */
    /* JADX WARN: Code duplicated, block: B:23:0x0089  */
    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0 A[Catch: Exception -> 0x00f7, TryCatch #0 {Exception -> 0x00f7, blocks: (B:35:0x00cc, B:37:0x00d0, B:39:0x00ee, B:40:0x00f6), top: B:66:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ee A[Catch: Exception -> 0x00f7, TryCatch #0 {Exception -> 0x00f7, blocks: (B:35:0x00cc, B:37:0x00d0, B:39:0x00ee, B:40:0x00f6), top: B:66:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f6 A[Catch: Exception -> 0x00f7, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f7, blocks: (B:35:0x00cc, B:37:0x00d0, B:39:0x00ee, B:40:0x00f6), top: B:66:0x00cc }] */
    public final long zza(boolean z2) {
        long jMax;
        zzpw zzpwVar;
        Method method;
        AudioTrack audioTrack;
        long jMax2;
        long jZzb;
        long jZza;
        long jZzm;
        AudioTrack audioTrack2 = this.zzc;
        audioTrack2.getClass();
        if (audioTrack2.getPlayState() == 3) {
            long jZzc = this.zzI.zzc() / 1000;
            if (jZzc - this.zzl >= 30000) {
                long jZzm2 = zzm();
                if (jZzm2 != 0) {
                    this.zzb[this.zzv] = zzen.zzr(jZzm2, this.zzi) - jZzc;
                    this.zzv = (this.zzv + 1) % 10;
                    int i3 = this.zzw;
                    if (i3 < 10) {
                        this.zzw = i3 + 1;
                    }
                    this.zzl = jZzc;
                    this.zzk = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = this.zzw;
                        if (i4 >= i5) {
                            break;
                        }
                        this.zzk += this.zzb[i4] / ((long) i5);
                        i4++;
                    }
                    if (!this.zzg) {
                        zzpwVar = this.zze;
                        zzpwVar.getClass();
                        if (zzpwVar.zzg(jZzc)) {
                            jZzb = zzpwVar.zzb();
                            jZza = zzpwVar.zza();
                            jZzm = zzm();
                            if (Math.abs(jZzb - jZzc) > 5000000) {
                                this.zza.zzd(jZza, jZzb, jZzc, jZzm);
                                zzpwVar.zzd();
                            } else if (Math.abs(zzen.zzt(jZza, this.zzf) - jZzm) > 5000000) {
                                this.zza.zzc(jZza, jZzb, jZzc, jZzm);
                                zzpwVar.zzd();
                            } else {
                                zzpwVar.zzc();
                            }
                        }
                        if (this.zzp && (method = this.zzm) != null && jZzc - this.zzq >= 500000) {
                            try {
                                audioTrack = this.zzc;
                                if (audioTrack != null) {
                                    throw null;
                                }
                                Integer num = (Integer) method.invoke(audioTrack, null);
                                int i6 = zzen.zza;
                                long jIntValue = (((long) num.intValue()) * 1000) - this.zzh;
                                this.zzn = jIntValue;
                                jMax2 = Math.max(jIntValue, 0L);
                                this.zzn = jMax2;
                                if (jMax2 > 5000000) {
                                    this.zza.zza(jMax2);
                                    this.zzn = 0L;
                                }
                                this.zzq = jZzc;
                            } catch (Exception unused) {
                                this.zzm = null;
                            }
                        }
                    }
                }
            } else if (!this.zzg) {
                zzpwVar = this.zze;
                zzpwVar.getClass();
                if (zzpwVar.zzg(jZzc)) {
                    jZzb = zzpwVar.zzb();
                    jZza = zzpwVar.zza();
                    jZzm = zzm();
                    if (Math.abs(jZzb - jZzc) > 5000000) {
                        this.zza.zzd(jZza, jZzb, jZzc, jZzm);
                        zzpwVar.zzd();
                    } else if (Math.abs(zzen.zzt(jZza, this.zzf) - jZzm) > 5000000) {
                        this.zza.zzc(jZza, jZzb, jZzc, jZzm);
                        zzpwVar.zzd();
                    } else {
                        zzpwVar.zzc();
                    }
                }
                if (this.zzp) {
                    audioTrack = this.zzc;
                    if (audioTrack != null) {
                        throw null;
                    }
                    Integer num2 = (Integer) method.invoke(audioTrack, null);
                    int i7 = zzen.zza;
                    long jIntValue2 = (((long) num2.intValue()) * 1000) - this.zzh;
                    this.zzn = jIntValue2;
                    jMax2 = Math.max(jIntValue2, 0L);
                    this.zzn = jMax2;
                    if (jMax2 > 5000000) {
                        this.zza.zza(jMax2);
                        this.zzn = 0L;
                    }
                    this.zzq = jZzc;
                }
            }
        }
        long jZzc2 = this.zzI.zzc() / 1000;
        zzpw zzpwVar2 = this.zze;
        zzpwVar2.getClass();
        boolean zZzf = zzpwVar2.zzf();
        if (zZzf) {
            jMax = zzen.zzt(zzpwVar2.zza(), this.zzf) + zzen.zzq(jZzc2 - zzpwVar2.zzb(), this.zzi);
        } else {
            long jZzm3 = this.zzw == 0 ? zzm() : zzen.zzq(this.zzk + jZzc2, this.zzi);
            jMax = !z2 ? Math.max(0L, jZzm3 - this.zzn) : jZzm3;
        }
        if (this.zzD != zZzf) {
            this.zzF = this.zzC;
            this.zzE = this.zzB;
        }
        long j3 = jZzc2 - this.zzF;
        if (j3 < 1000000) {
            long jZzq = this.zzE + zzen.zzq(j3, this.zzi);
            long j4 = (j3 * 1000) / 1000000;
            jMax = ((jMax * j4) + ((1000 - j4) * jZzq)) / 1000;
        }
        if (!this.zzj) {
            long j5 = this.zzB;
            if (jMax > j5) {
                this.zzj = true;
                int i8 = zzen.zza;
                this.zza.zzb(this.zzI.zza() - zzen.zzv(zzen.zzr(zzen.zzv(jMax - j5), this.zzi)));
            }
        }
        this.zzC = jZzc2;
        this.zzB = jMax;
        this.zzD = zZzf;
        return jMax;
    }

    public final void zzb(long j3) {
        this.zzz = zzl();
        this.zzx = zzen.zzs(this.zzI.zzb());
        this.zzA = j3;
    }

    public final void zzc() {
        zzn();
        this.zzc = null;
        this.zze = null;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    public final void zzd(AudioTrack audioTrack, boolean z2, int i3, int i4, int i5) {
        boolean z3;
        this.zzc = audioTrack;
        this.zzd = i5;
        this.zze = new zzpw(audioTrack);
        this.zzf = audioTrack.getSampleRate();
        if (!z2 || zzen.zza >= 23) {
            z3 = false;
        } else {
            z3 = true;
            if (i3 != 5) {
                if (i3 == 6) {
                    i3 = 6;
                } else {
                    z3 = false;
                }
            }
        }
        this.zzg = z3;
        boolean zZzJ = zzen.zzJ(i3);
        this.zzp = zZzJ;
        this.zzh = zZzJ ? zzen.zzt(i5 / i4, this.zzf) : -9223372036854775807L;
        this.zzs = 0L;
        this.zzt = 0L;
        this.zzG = false;
        this.zzH = 0L;
        this.zzu = 0L;
        this.zzo = false;
        this.zzx = C16907C.TIME_UNSET;
        this.zzy = C16907C.TIME_UNSET;
        this.zzq = 0L;
        this.zzn = 0L;
        this.zzi = 1.0f;
    }

    public final void zze(zzdc zzdcVar) {
        this.zzI = zzdcVar;
    }

    public final void zzf() {
        if (this.zzx != C16907C.TIME_UNSET) {
            this.zzx = zzen.zzs(this.zzI.zzb());
        }
        zzpw zzpwVar = this.zze;
        zzpwVar.getClass();
        zzpwVar.zze();
    }

    public final boolean zzg(long j3) {
        if (j3 > zzen.zzp(zza(false), this.zzf)) {
            return true;
        }
        if (this.zzg) {
            AudioTrack audioTrack = this.zzc;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 2 && zzl() == 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean zzh() {
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 3;
    }

    public final boolean zzi(long j3) {
        return this.zzy != C16907C.TIME_UNSET && j3 > 0 && this.zzI.zzb() - this.zzy >= 200;
    }

    public final boolean zzj(long j3) {
        AudioTrack audioTrack = this.zzc;
        audioTrack.getClass();
        int playState = audioTrack.getPlayState();
        if (this.zzg) {
            if (playState == 2) {
                this.zzo = false;
                return false;
            }
            if (playState == 1) {
                if (zzl() == 0) {
                    return false;
                }
                playState = 1;
            }
        }
        boolean z2 = this.zzo;
        boolean zZzg = zzg(j3);
        this.zzo = zZzg;
        if (z2 && !zZzg && playState != 1) {
            this.zza.zze(this.zzd, zzen.zzv(this.zzh));
        }
        return true;
    }

    public final boolean zzk() {
        zzn();
        if (this.zzx != C16907C.TIME_UNSET) {
            this.zzz = zzl();
            return false;
        }
        zzpw zzpwVar = this.zze;
        zzpwVar.getClass();
        zzpwVar.zze();
        return true;
    }
}
