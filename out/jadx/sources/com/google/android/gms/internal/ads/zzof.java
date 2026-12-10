package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.analytics.AbstractC2590b3;
import androidx.media3.exoplayer.analytics.AbstractC2609f2;
import androidx.media3.exoplayer.analytics.AbstractC2645m3;
import androidx.media3.exoplayer.analytics.AbstractC2654o2;
import androidx.media3.exoplayer.analytics.AbstractC2664q2;
import androidx.media3.exoplayer.analytics.AbstractC2665q3;
import androidx.media3.exoplayer.analytics.AbstractC2670r3;
import androidx.media3.exoplayer.analytics.AbstractC2683u1;
import com.google.android.gms.games.GamesStatusCodes;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi
public final class zzof implements zzlz, zzog {
    private final Context zza;
    private final zzoh zzb;
    private final PlaybackSession zzc;

    @Nullable
    private String zzi;

    @Nullable
    private PlaybackMetrics.Builder zzj;
    private int zzk;

    @Nullable
    private zzbi zzn;

    @Nullable
    private zzoe zzo;

    @Nullable
    private zzoe zzp;

    @Nullable
    private zzoe zzq;

    @Nullable
    private zzad zzr;

    @Nullable
    private zzad zzs;

    @Nullable
    private zzad zzt;
    private boolean zzu;
    private boolean zzv;
    private int zzw;
    private int zzx;
    private int zzy;
    private boolean zzz;
    private final zzbu zze = new zzbu();
    private final zzbt zzf = new zzbt();
    private final HashMap zzh = new HashMap();
    private final HashMap zzg = new HashMap();
    private final long zzd = SystemClock.elapsedRealtime();
    private int zzl = 0;
    private int zzm = 0;

    private zzof(Context context, PlaybackSession playbackSession) {
        this.zza = context.getApplicationContext();
        this.zzc = playbackSession;
        zzod zzodVar = new zzod(zzod.zza);
        this.zzb = zzodVar;
        zzodVar.zzh(this);
    }

    @Nullable
    public static zzof zzb(Context context) {
        MediaMetricsManager mediaMetricsManagerM34504a = AbstractC2670r3.m34504a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerM34504a == null) {
            return null;
        }
        return new zzof(context, mediaMetricsManagerM34504a.createPlaybackSession());
    }

    @SuppressLint({"SwitchIntDef"})
    private static int zzr(int i3) {
        switch (zzen.zzl(i3)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case GamesStatusCodes.STATUS_MULTIPLAYER_ERROR_INVALID_OPERATION /* 6004 */:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    private final void zzs() {
        PlaybackMetrics.Builder builder = this.zzj;
        if (builder != null && this.zzz) {
            builder.setAudioUnderrunCount(this.zzy);
            this.zzj.setVideoFramesDropped(this.zzw);
            this.zzj.setVideoFramesPlayed(this.zzx);
            Long l2 = (Long) this.zzg.get(this.zzi);
            this.zzj.setNetworkTransferDurationMillis(l2 == null ? 0L : l2.longValue());
            Long l3 = (Long) this.zzh.get(this.zzi);
            this.zzj.setNetworkBytesRead(l3 == null ? 0L : l3.longValue());
            this.zzj.setStreamSource((l3 == null || l3.longValue() <= 0) ? 0 : 1);
            this.zzc.reportPlaybackMetrics(this.zzj.build());
        }
        this.zzj = null;
        this.zzi = null;
        this.zzy = 0;
        this.zzw = 0;
        this.zzx = 0;
        this.zzr = null;
        this.zzs = null;
        this.zzt = null;
        this.zzz = false;
    }

    private final void zzt(long j3, @Nullable zzad zzadVar, int i3) {
        if (Objects.equals(this.zzs, zzadVar)) {
            return;
        }
        int i4 = this.zzs == null ? 1 : 0;
        this.zzs = zzadVar;
        zzx(0, j3, zzadVar, i4);
    }

    private final void zzu(long j3, @Nullable zzad zzadVar, int i3) {
        if (Objects.equals(this.zzt, zzadVar)) {
            return;
        }
        int i4 = this.zzt == null ? 1 : 0;
        this.zzt = zzadVar;
        zzx(2, j3, zzadVar, i4);
    }

    @RequiresNonNull
    private final void zzv(zzbv zzbvVar, @Nullable zzur zzurVar) {
        int iZza;
        PlaybackMetrics.Builder builder = this.zzj;
        if (zzurVar == null || (iZza = zzbvVar.zza(zzurVar.zza)) == -1) {
            return;
        }
        int i3 = 0;
        zzbvVar.zzd(iZza, this.zzf, false);
        zzbvVar.zze(this.zzf.zzc, this.zze, 0L);
        zzar zzarVar = this.zze.zzd.zzb;
        if (zzarVar != null) {
            int iZzo = zzen.zzo(zzarVar.zza);
            if (iZzo == 0) {
                i3 = 3;
            } else if (iZzo != 1) {
                i3 = iZzo != 2 ? 1 : 4;
            } else {
                i3 = 5;
            }
        }
        builder.setStreamType(i3);
        zzbu zzbuVar = this.zze;
        long j3 = zzbuVar.zzm;
        if (j3 != C16907C.TIME_UNSET && !zzbuVar.zzk && !zzbuVar.zzi && !zzbuVar.zzb()) {
            builder.setMediaDurationMillis(zzen.zzv(j3));
        }
        builder.setPlaybackType(true != this.zze.zzb() ? 1 : 2);
        this.zzz = true;
    }

    private final void zzw(long j3, @Nullable zzad zzadVar, int i3) {
        if (Objects.equals(this.zzr, zzadVar)) {
            return;
        }
        int i4 = this.zzr == null ? 1 : 0;
        this.zzr = zzadVar;
        zzx(1, j3, zzadVar, i4);
    }

    private final void zzx(int i3, long j3, @Nullable zzad zzadVar, int i4) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = AbstractC2683u1.m34509a(i3).setTimeSinceCreatedMillis(j3 - this.zzd);
        if (zzadVar != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i4 != 1 ? 1 : 2);
            String str = zzadVar.zzn;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = zzadVar.zzo;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = zzadVar.zzk;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i5 = zzadVar.zzj;
            if (i5 != -1) {
                timeSinceCreatedMillis.setBitrate(i5);
            }
            int i6 = zzadVar.zzu;
            if (i6 != -1) {
                timeSinceCreatedMillis.setWidth(i6);
            }
            int i7 = zzadVar.zzv;
            if (i7 != -1) {
                timeSinceCreatedMillis.setHeight(i7);
            }
            int i8 = zzadVar.zzC;
            if (i8 != -1) {
                timeSinceCreatedMillis.setChannelCount(i8);
            }
            int i9 = zzadVar.zzD;
            if (i9 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i9);
            }
            String str4 = zzadVar.zzd;
            if (str4 != null) {
                int i10 = zzen.zza;
                String[] strArrSplit = str4.split("-", -1);
                Pair pairCreate = Pair.create(strArrSplit[0], strArrSplit.length >= 2 ? strArrSplit[1] : null);
                timeSinceCreatedMillis.setLanguage((String) pairCreate.first);
                Object obj = pairCreate.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f3 = zzadVar.zzw;
            if (f3 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f3);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.zzz = true;
        this.zzc.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    @EnsuresNonNullIf
    private final boolean zzy(@Nullable zzoe zzoeVar) {
        if (zzoeVar != null) {
            return zzoeVar.zzc.equals(this.zzb.zze());
        }
        return false;
    }

    public final LogSessionId zza() {
        return this.zzc.getSessionId();
    }

    @Override // com.google.android.gms.internal.ads.zzog
    public final void zzc(zzlx zzlxVar, String str) {
        zzur zzurVar = zzlxVar.zzd;
        if (zzurVar == null || !zzurVar.zzb()) {
            zzs();
            this.zzi = str;
            this.zzj = AbstractC2664q2.m34501a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.5.0-alpha01");
            zzv(zzlxVar.zzb, zzlxVar.zzd);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzog
    public final void zzd(zzlx zzlxVar, String str, boolean z2) {
        zzur zzurVar = zzlxVar.zzd;
        if ((zzurVar == null || !zzurVar.zzb()) && str.equals(this.zzi)) {
            zzs();
        }
        this.zzg.remove(str);
        this.zzh.remove(str);
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final /* synthetic */ void zze(zzlx zzlxVar, zzad zzadVar, zzhy zzhyVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzf(zzlx zzlxVar, int i3, long j3, long j4) {
        zzur zzurVar = zzlxVar.zzd;
        if (zzurVar != null) {
            String strZzf = this.zzb.zzf(zzlxVar.zzb, zzurVar);
            Long l2 = (Long) this.zzh.get(strZzf);
            Long l3 = (Long) this.zzg.get(strZzf);
            this.zzh.put(strZzf, Long.valueOf((l2 == null ? 0L : l2.longValue()) + j3));
            this.zzg.put(strZzf, Long.valueOf((l3 != null ? l3.longValue() : 0L) + ((long) i3)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzg(zzlx zzlxVar, zzun zzunVar) {
        zzur zzurVar = zzlxVar.zzd;
        if (zzurVar == null) {
            return;
        }
        zzad zzadVar = zzunVar.zzb;
        zzadVar.getClass();
        zzoe zzoeVar = new zzoe(zzadVar, 0, this.zzb.zzf(zzlxVar.zzb, zzurVar));
        int i3 = zzunVar.zza;
        if (i3 != 0) {
            if (i3 == 1) {
                this.zzp = zzoeVar;
                return;
            } else if (i3 != 2) {
                if (i3 != 3) {
                    return;
                }
                this.zzq = zzoeVar;
                return;
            }
        }
        this.zzo = zzoeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final /* synthetic */ void zzh(zzlx zzlxVar, int i3, long j3) {
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0173  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:142:0x01f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x01f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:148:0x020a  */
    /* JADX WARN: Code duplicated, block: B:150:0x0210  */
    /* JADX WARN: Code duplicated, block: B:151:0x0218  */
    /* JADX WARN: Code duplicated, block: B:153:0x021c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0220  */
    /* JADX WARN: Code duplicated, block: B:156:0x0224  */
    /* JADX WARN: Code duplicated, block: B:157:0x022e  */
    /* JADX WARN: Code duplicated, block: B:159:0x0232  */
    /* JADX WARN: Code duplicated, block: B:160:0x023c  */
    /* JADX WARN: Code duplicated, block: B:162:0x0240  */
    /* JADX WARN: Code duplicated, block: B:163:0x024c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0294  */
    /* JADX WARN: Code duplicated, block: B:175:0x0299  */
    /* JADX WARN: Code duplicated, block: B:177:0x029e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzi(zzbp zzbpVar, zzly zzlyVar) {
        int i3;
        int i4;
        int i5;
        int errorCode;
        int iZzr;
        int iZzm;
        zzw zzwVar;
        int i6;
        int i7;
        if (zzlyVar.zzb() == 0) {
            return;
        }
        for (int i8 = 0; i8 < zzlyVar.zzb(); i8++) {
            int iZza = zzlyVar.zza(i8);
            zzlx zzlxVarZzc = zzlyVar.zzc(iZza);
            if (iZza == 0) {
                this.zzb.zzk(zzlxVarZzc);
            } else if (iZza == 11) {
                this.zzb.zzj(zzlxVarZzc, this.zzk);
            } else {
                this.zzb.zzi(zzlxVarZzc);
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (zzlyVar.zzd(0)) {
            zzlx zzlxVarZzc2 = zzlyVar.zzc(0);
            if (this.zzj != null) {
                zzv(zzlxVarZzc2.zzb, zzlxVarZzc2.zzd);
            }
        }
        if (zzlyVar.zzd(2) && this.zzj != null) {
            zzfzo zzfzoVarZza = zzbpVar.zzo().zza();
            int size = zzfzoVarZza.size();
            int i9 = 0;
            loop1: while (true) {
                if (i9 >= size) {
                    zzwVar = null;
                    break;
                }
                zzcc zzccVar = (zzcc) zzfzoVarZza.get(i9);
                int i10 = 0;
                while (true) {
                    i7 = i9 + 1;
                    if (i10 < zzccVar.zza) {
                        if (zzccVar.zzd(i10) && (zzwVar = zzccVar.zzb(i10).zzs) != null) {
                            break loop1;
                        } else {
                            i10++;
                        }
                    }
                }
                i9 = i7;
            }
            if (zzwVar != null) {
                PlaybackMetrics.Builder builder = this.zzj;
                int i11 = zzen.zza;
                PlaybackMetrics.Builder builderM34497a = AbstractC2654o2.m34497a(builder);
                int i12 = 0;
                while (true) {
                    if (i12 >= zzwVar.zzb) {
                        i6 = 1;
                        break;
                    }
                    UUID uuid = zzwVar.zza(i12).zza;
                    if (uuid.equals(zzj.zzd)) {
                        i6 = 3;
                        break;
                    } else if (uuid.equals(zzj.zze)) {
                        i6 = 2;
                        break;
                    } else {
                        if (uuid.equals(zzj.zzc)) {
                            i6 = 6;
                            break;
                        }
                        i12++;
                    }
                }
                builderM34497a.setDrmType(i6);
            }
        }
        if (zzlyVar.zzd(1011)) {
            this.zzy++;
        }
        zzbi zzbiVar = this.zzn;
        if (zzbiVar != null) {
            Context context = this.zza;
            if (zzbiVar.zza == 1001) {
                i5 = 20;
            } else {
                zzig zzigVar = (zzig) zzbiVar;
                boolean z2 = zzigVar.zzc == 1;
                int i13 = zzigVar.zzg;
                Throwable cause = zzbiVar.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    if (cause instanceof zzgw) {
                        iZzm = ((zzgw) cause).zzc;
                        i5 = 5;
                    } else if ((cause instanceof zzgv) || (cause instanceof zzbh)) {
                        i5 = 11;
                    } else {
                        boolean z3 = cause instanceof zzgu;
                        if (z3 || (cause instanceof zzhe)) {
                            if (zzeb.zzb(context).zza() == 1) {
                                i5 = 3;
                            } else {
                                Throwable cause2 = cause.getCause();
                                if (cause2 instanceof UnknownHostException) {
                                    i5 = 6;
                                } else if (cause2 instanceof SocketTimeoutException) {
                                    i5 = 7;
                                } else {
                                    i5 = (z3 && ((zzgu) cause).zzb == 1) ? 4 : 8;
                                }
                            }
                        } else if (zzbiVar.zza == 1002) {
                            i5 = 21;
                        } else if (cause instanceof zzri) {
                            Throwable cause3 = cause.getCause();
                            cause3.getClass();
                            if (cause3 instanceof MediaDrm.MediaDrmStateException) {
                                errorCode = zzen.zzm(((MediaDrm.MediaDrmStateException) cause3).getDiagnosticInfo());
                                iZzr = zzr(errorCode);
                                int i14 = iZzr;
                                iZzm = errorCode;
                                i5 = i14;
                            } else if (zzen.zza >= 23 && AbstractC2665q3.m34502a(cause3)) {
                                i5 = 27;
                            } else if (cause3 instanceof NotProvisionedException) {
                                i5 = 24;
                            } else if (cause3 instanceof DeniedByServerException) {
                                i5 = 29;
                            } else if (cause3 instanceof zzrs) {
                                i5 = 23;
                            } else {
                                i5 = cause3 instanceof zzrh ? 28 : 30;
                            }
                        } else if ((cause instanceof zzgr) && (cause.getCause() instanceof FileNotFoundException)) {
                            Throwable cause4 = cause.getCause();
                            cause4.getClass();
                            Throwable cause5 = cause4.getCause();
                            i5 = ((cause5 instanceof ErrnoException) && ((ErrnoException) cause5).errno == OsConstants.EACCES) ? 32 : 31;
                        } else {
                            i5 = 9;
                        }
                    }
                } else if (z2) {
                    i5 = 35;
                    if (i13 != 0 && i13 != 1) {
                        if (!z2 && i13 == 3) {
                            i5 = 15;
                        } else if (!z2 && i13 == 2) {
                            i5 = 23;
                        } else if (cause instanceof zzsu) {
                            iZzm = zzen.zzm(((zzsu) cause).zzd);
                            i5 = 13;
                        } else if (cause instanceof zzsp) {
                            iZzm = ((zzsp) cause).zzb;
                            i5 = 14;
                        } else if (cause instanceof OutOfMemoryError) {
                            i5 = 14;
                        } else if (cause instanceof zzpq) {
                            iZzm = ((zzpq) cause).zza;
                            i5 = 17;
                        } else if (cause instanceof zzpt) {
                            iZzm = ((zzpt) cause).zza;
                            i5 = 18;
                        } else if (cause instanceof MediaCodec.CryptoException) {
                            errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                            iZzr = zzr(errorCode);
                            int i15 = iZzr;
                            iZzm = errorCode;
                            i5 = i15;
                        } else {
                            i5 = 22;
                        }
                    }
                } else if (!z2) {
                    if (!z2) {
                    }
                    if (cause instanceof zzsu) {
                        iZzm = zzen.zzm(((zzsu) cause).zzd);
                        i5 = 13;
                    } else if (cause instanceof zzsp) {
                        iZzm = ((zzsp) cause).zzb;
                        i5 = 14;
                    } else if (cause instanceof OutOfMemoryError) {
                        i5 = 14;
                    } else if (cause instanceof zzpq) {
                        iZzm = ((zzpq) cause).zza;
                        i5 = 17;
                    } else if (cause instanceof zzpt) {
                        iZzm = ((zzpt) cause).zza;
                        i5 = 18;
                    } else if (cause instanceof MediaCodec.CryptoException) {
                        errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                        iZzr = zzr(errorCode);
                        int i16 = iZzr;
                        iZzm = errorCode;
                        i5 = i16;
                    } else {
                        i5 = 22;
                    }
                } else {
                    if (!z2) {
                    }
                    if (cause instanceof zzsu) {
                        iZzm = zzen.zzm(((zzsu) cause).zzd);
                        i5 = 13;
                    } else if (cause instanceof zzsp) {
                        iZzm = ((zzsp) cause).zzb;
                        i5 = 14;
                    } else if (cause instanceof OutOfMemoryError) {
                        i5 = 14;
                    } else if (cause instanceof zzpq) {
                        iZzm = ((zzpq) cause).zza;
                        i5 = 17;
                    } else if (cause instanceof zzpt) {
                        iZzm = ((zzpt) cause).zza;
                        i5 = 18;
                    } else if (cause instanceof MediaCodec.CryptoException) {
                        errorCode = ((MediaCodec.CryptoException) cause).getErrorCode();
                        iZzr = zzr(errorCode);
                        int i17 = iZzr;
                        iZzm = errorCode;
                        i5 = i17;
                    } else {
                        i5 = 22;
                    }
                }
                this.zzc.reportPlaybackErrorEvent(AbstractC2590b3.m34472a().setTimeSinceCreatedMillis(jElapsedRealtime - this.zzd).setErrorCode(i5).setSubErrorCode(iZzm).setException(zzbiVar).build());
                this.zzz = true;
                this.zzn = null;
            }
            iZzm = 0;
            this.zzc.reportPlaybackErrorEvent(AbstractC2590b3.m34472a().setTimeSinceCreatedMillis(jElapsedRealtime - this.zzd).setErrorCode(i5).setSubErrorCode(iZzm).setException(zzbiVar).build());
            this.zzz = true;
            this.zzn = null;
        }
        if (zzlyVar.zzd(2)) {
            zzcd zzcdVarZzo = zzbpVar.zzo();
            boolean zZzb = zzcdVarZzo.zzb(2);
            boolean zZzb2 = zzcdVarZzo.zzb(1);
            boolean zZzb3 = zzcdVarZzo.zzb(3);
            if (zZzb || zZzb2) {
                if (!zZzb) {
                    zzw(jElapsedRealtime, null, 0);
                }
                if (!zZzb2) {
                    zzt(jElapsedRealtime, null, 0);
                }
                if (!zZzb3) {
                    zzu(jElapsedRealtime, null, 0);
                }
            } else if (zZzb3) {
                zZzb3 = true;
                if (!zZzb) {
                    zzw(jElapsedRealtime, null, 0);
                }
                if (!zZzb2) {
                    zzt(jElapsedRealtime, null, 0);
                }
                if (!zZzb3) {
                    zzu(jElapsedRealtime, null, 0);
                }
            }
        }
        if (zzy(this.zzo)) {
            zzad zzadVar = this.zzo.zza;
            if (zzadVar.zzv != -1) {
                zzw(jElapsedRealtime, zzadVar, 0);
                this.zzo = null;
            }
        }
        if (zzy(this.zzp)) {
            zzt(jElapsedRealtime, this.zzp.zza, 0);
            this.zzp = null;
        }
        if (zzy(this.zzq)) {
            zzu(jElapsedRealtime, this.zzq.zza, 0);
            this.zzq = null;
        }
        switch (zzeb.zzb(this.zza).zza()) {
            case 0:
                i3 = 0;
                break;
            case 1:
                i3 = 9;
                break;
            case 2:
                i3 = 2;
                break;
            case 3:
                i3 = 4;
                break;
            case 4:
                i3 = 5;
                break;
            case 5:
                i3 = 6;
                break;
            case 6:
            case 8:
            default:
                i3 = 1;
                break;
            case 7:
                i3 = 3;
                break;
            case 9:
                i3 = 8;
                break;
            case 10:
                i3 = 7;
                break;
        }
        if (i3 != this.zzm) {
            this.zzm = i3;
            this.zzc.reportNetworkEvent(AbstractC2609f2.m34479a().setNetworkType(i3).setTimeSinceCreatedMillis(jElapsedRealtime - this.zzd).build());
        }
        if (zzbpVar.zzf() != 2) {
            this.zzu = false;
        }
        if (((zzlu) zzbpVar).zzC() == null) {
            this.zzv = false;
        } else if (zzlyVar.zzd(10)) {
            this.zzv = true;
        }
        int iZzf = zzbpVar.zzf();
        if (this.zzu) {
            i4 = 5;
        } else if (this.zzv) {
            i4 = 13;
        } else {
            i4 = 4;
            if (iZzf == 4) {
                i4 = 11;
            } else if (iZzf == 2) {
                int i18 = this.zzl;
                if (i18 == 0 || i18 == 2 || i18 == 12) {
                    i4 = 2;
                } else if (zzbpVar.zzu()) {
                    i4 = zzbpVar.zzg() != 0 ? 10 : 6;
                } else {
                    i4 = 7;
                }
            } else if (iZzf != 3) {
                i4 = (iZzf != 1 || this.zzl == 0) ? this.zzl : 12;
            } else if (zzbpVar.zzu()) {
                i4 = zzbpVar.zzg() != 0 ? 9 : 3;
            }
        }
        if (this.zzl != i4) {
            this.zzl = i4;
            this.zzz = true;
            this.zzc.reportPlaybackStateEvent(AbstractC2645m3.m34494a().setState(this.zzl).setTimeSinceCreatedMillis(jElapsedRealtime - this.zzd).build());
        }
        if (zzlyVar.zzd(IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED)) {
            this.zzb.zzg(zzlyVar.zzc(IronSourceError.ERROR_RV_LOAD_SUCCESS_UNEXPECTED));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzj(zzlx zzlxVar, zzui zzuiVar, zzun zzunVar, IOException iOException, boolean z2) {
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final /* synthetic */ void zzk(zzlx zzlxVar, int i3) {
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzl(zzlx zzlxVar, zzbi zzbiVar) {
        this.zzn = zzbiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzm(zzlx zzlxVar, zzbn zzbnVar, zzbn zzbnVar2, int i3) {
        if (i3 == 1) {
            this.zzu = true;
            i3 = 1;
        }
        this.zzk = i3;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final /* synthetic */ void zzn(zzlx zzlxVar, Object obj, long j3) {
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzo(zzlx zzlxVar, zzhx zzhxVar) {
        this.zzw += zzhxVar.zzg;
        this.zzx += zzhxVar.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final /* synthetic */ void zzp(zzlx zzlxVar, zzad zzadVar, zzhy zzhyVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzlz
    public final void zzq(zzlx zzlxVar, zzci zzciVar) {
        zzoe zzoeVar = this.zzo;
        if (zzoeVar != null) {
            zzad zzadVar = zzoeVar.zza;
            if (zzadVar.zzv == -1) {
                zzab zzabVarZzb = zzadVar.zzb();
                zzabVarZzb.zzae(zzciVar.zzb);
                zzabVarZzb.zzJ(zzciVar.zzc);
                this.zzo = new zzoe(zzabVarZzb.zzaf(), 0, zzoeVar.zzc);
            }
        }
    }
}
