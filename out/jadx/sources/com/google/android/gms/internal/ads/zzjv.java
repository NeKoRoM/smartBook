package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
final class zzjv extends zzi implements zzir {
    public static final /* synthetic */ int zzd = 0;
    private boolean zzA;
    private zzls zzB;
    private zziq zzC;
    private zzbl zzD;
    private zzba zzE;

    @Nullable
    private Object zzF;

    @Nullable
    private Surface zzG;
    private int zzH;
    private zzee zzI;
    private int zzJ;
    private zzg zzK;
    private float zzL;
    private boolean zzM;
    private boolean zzN;
    private boolean zzO;
    private int zzP;
    private zzba zzQ;
    private zzlg zzR;
    private int zzS;
    private long zzT;
    private final zzjd zzU;
    private zzwj zzV;
    final zzyk zzb;
    final zzbl zzc;
    private final zzdf zze;
    private final Context zzf;
    private final zzbp zzg;
    private final zzln[] zzh;
    private final zzyj zzi;
    private final zzdm zzj;
    private final zzkh zzk;
    private final zzds zzl;
    private final CopyOnWriteArraySet zzm;
    private final zzbt zzn;
    private final List zzo;
    private final boolean zzp;
    private final zzlw zzq;
    private final Looper zzr;
    private final zzyr zzs;
    private final zzdc zzt;
    private final zzjr zzu;
    private final zzjs zzv;
    private final zzhv zzw;
    private final long zzx;
    private int zzy;
    private int zzz;

    static {
        zzax.zzb("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public zzjv(zzip zzipVar, @Nullable zzbp zzbpVar) {
        zzdf zzdfVar = new zzdf(zzdc.zza);
        this.zze = zzdfVar;
        try {
            zzdt.zze("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.5.0-alpha01] [" + zzen.zze + C14170v8.i.f104248e);
            Context applicationContext = zzipVar.zza.getApplicationContext();
            this.zzf = applicationContext;
            zzlw zzlwVar = (zzlw) zzipVar.zzh.apply(zzipVar.zzb);
            this.zzq = zzlwVar;
            this.zzP = zzipVar.zzj;
            this.zzK = zzipVar.zzk;
            this.zzH = zzipVar.zzl;
            this.zzM = false;
            this.zzx = zzipVar.zzp;
            zzju zzjuVar = null;
            zzjr zzjrVar = new zzjr(this, zzjuVar);
            this.zzu = zzjrVar;
            zzjs zzjsVar = new zzjs(zzjuVar);
            this.zzv = zzjsVar;
            Handler handler = new Handler(zzipVar.zzi);
            zzln[] zzlnVarArrZza = ((zzii) zzipVar.zzc).zza.zza(handler, zzjrVar, zzjrVar, zzjrVar, zzjrVar);
            this.zzh = zzlnVarArrZza;
            int length = zzlnVarArrZza.length;
            zzyj zzyjVar = (zzyj) zzipVar.zze.zza();
            this.zzi = zzyjVar;
            zzip.zza(((zzij) zzipVar.zzd).zza);
            zzyv zzyvVarZzh = zzyv.zzh(((zzim) zzipVar.zzg).zza);
            this.zzs = zzyvVarZzh;
            this.zzp = zzipVar.zzm;
            this.zzB = zzipVar.zzn;
            Looper looper = zzipVar.zzi;
            this.zzr = looper;
            zzdc zzdcVar = zzipVar.zzb;
            this.zzt = zzdcVar;
            this.zzg = zzbpVar;
            zzds zzdsVar = new zzds(looper, zzdcVar, new zzdq(this) { // from class: com.google.android.gms.internal.ads.zzjc
                @Override // com.google.android.gms.internal.ads.zzdq
                public final void zza(Object obj, zzz zzzVar) {
                }
            });
            this.zzl = zzdsVar;
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.zzm = copyOnWriteArraySet;
            this.zzo = new ArrayList();
            this.zzV = new zzwj(0);
            this.zzC = zziq.zza;
            int length2 = zzlnVarArrZza.length;
            zzyk zzykVar = new zzyk(new zzlr[2], new zzyd[2], zzcd.zza, null);
            this.zzb = zzykVar;
            this.zzn = new zzbt();
            zzbk zzbkVar = new zzbk();
            zzbkVar.zzc(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            zzyjVar.zzn();
            zzbkVar.zzd(29, true);
            zzbkVar.zzd(23, false);
            zzbkVar.zzd(25, false);
            zzbkVar.zzd(33, false);
            zzbkVar.zzd(26, false);
            zzbkVar.zzd(34, false);
            zzbl zzblVarZze = zzbkVar.zze();
            this.zzc = zzblVarZze;
            zzbk zzbkVar2 = new zzbk();
            zzbkVar2.zzb(zzblVarZze);
            zzbkVar2.zza(4);
            zzbkVar2.zza(10);
            this.zzD = zzbkVar2.zze();
            this.zzj = zzdcVar.zzd(looper, null);
            zzjd zzjdVar = new zzjd(this);
            this.zzU = zzjdVar;
            this.zzR = zzlg.zzg(zzykVar);
            zzlwVar.zzS(zzbpVar, looper);
            this.zzk = new zzkh(zzlnVarArrZza, zzyjVar, zzykVar, (zzkl) zzipVar.zzf.zza(), zzyvVarZzh, 0, false, zzlwVar, this.zzB, zzipVar.zzt, zzipVar.zzo, false, false, looper, zzdcVar, zzjdVar, zzen.zza < 31 ? new zzoj(zzipVar.zzs) : zzjn.zza(applicationContext, this, zzipVar.zzq, zzipVar.zzs), null, this.zzC);
            this.zzL = 1.0f;
            zzba zzbaVar = zzba.zza;
            this.zzE = zzbaVar;
            this.zzQ = zzbaVar;
            this.zzS = -1;
            AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
            this.zzJ = audioManager == null ? -1 : audioManager.generateAudioSessionId();
            int i3 = zzcu.zza;
            this.zzN = true;
            if (zzlwVar == null) {
                throw null;
            }
            zzdsVar.zzb(zzlwVar);
            zzyvVarZzh.zzf(new Handler(looper), zzlwVar);
            copyOnWriteArraySet.add(zzjrVar);
            new zzhq(zzipVar.zza, handler, zzjrVar);
            this.zzw = new zzhv(zzipVar.zza, handler, zzjrVar);
            zzipVar.zza.getApplicationContext();
            zzipVar.zza.getApplicationContext();
            new zzq(0).zza();
            zzci zzciVar = zzci.zza;
            this.zzI = zzee.zza;
            zzyjVar.zzk(this.zzK);
            zzab(1, 10, Integer.valueOf(this.zzJ));
            zzab(2, 10, Integer.valueOf(this.zzJ));
            zzab(1, 3, this.zzK);
            zzab(2, 4, Integer.valueOf(this.zzH));
            zzab(2, 5, 0);
            zzab(1, 9, Boolean.valueOf(this.zzM));
            zzab(2, 7, zzjsVar);
            zzab(6, 8, zzjsVar);
            zzab(-1, 16, Integer.valueOf(this.zzP));
            zzdfVar.zze();
        } catch (Throwable th) {
            this.zze.zze();
            throw th;
        }
    }

    static /* bridge */ /* synthetic */ void zzK(zzjv zzjvVar, SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        zzjvVar.zzad(surface);
        zzjvVar.zzG = surface;
    }

    private final int zzR(zzlg zzlgVar) {
        return zzlgVar.zza.zzo() ? this.zzS : zzlgVar.zza.zzn(zzlgVar.zzb.zza, this.zzn).zzc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzS(int i3) {
        return i3 == -1 ? 2 : 1;
    }

    private final long zzT(zzlg zzlgVar) {
        if (!zzlgVar.zzb.zzb()) {
            return zzen.zzv(zzU(zzlgVar));
        }
        zzlgVar.zza.zzn(zzlgVar.zzb.zza, this.zzn);
        long j3 = zzlgVar.zzc;
        if (j3 != C16907C.TIME_UNSET) {
            return zzen.zzv(j3) + zzen.zzv(0L);
        }
        long j4 = zzlgVar.zza.zze(zzR(zzlgVar), this.zza, 0L).zzl;
        return zzen.zzv(0L);
    }

    private final long zzU(zzlg zzlgVar) {
        if (zzlgVar.zza.zzo()) {
            return zzen.zzs(this.zzT);
        }
        long j3 = zzlgVar.zzs;
        if (zzlgVar.zzb.zzb()) {
            return j3;
        }
        zzW(zzlgVar.zza, zzlgVar.zzb, j3);
        return j3;
    }

    private static long zzV(zzlg zzlgVar) {
        zzbu zzbuVar = new zzbu();
        zzbt zzbtVar = new zzbt();
        zzlgVar.zza.zzn(zzlgVar.zzb.zza, zzbtVar);
        long j3 = zzlgVar.zzc;
        if (j3 != C16907C.TIME_UNSET) {
            return j3;
        }
        long j4 = zzlgVar.zza.zze(zzbtVar.zzc, zzbuVar, 0L).zzl;
        return 0L;
    }

    private final long zzW(zzbv zzbvVar, zzur zzurVar, long j3) {
        zzbvVar.zzn(zzurVar.zza, this.zzn);
        return j3;
    }

    @Nullable
    private final Pair zzX(zzbv zzbvVar, int i3, long j3) {
        if (zzbvVar.zzo()) {
            this.zzS = i3;
            if (j3 == C16907C.TIME_UNSET) {
                j3 = 0;
            }
            this.zzT = j3;
            return null;
        }
        if (i3 == -1 || i3 >= zzbvVar.zzc()) {
            i3 = zzbvVar.zzg(false);
            long j4 = zzbvVar.zze(i3, this.zza, 0L).zzl;
            j3 = zzen.zzv(0L);
        }
        return zzbvVar.zzl(this.zza, this.zzn, i3, zzen.zzs(j3));
    }

    private final zzlg zzY(zzlg zzlgVar, zzbv zzbvVar, @Nullable Pair pair) {
        zzdb.zzd(zzbvVar.zzo() || pair != null);
        zzbv zzbvVar2 = zzlgVar.zza;
        long jZzT = zzT(zzlgVar);
        zzlg zzlgVarZzf = zzlgVar.zzf(zzbvVar);
        if (zzbvVar.zzo()) {
            zzur zzurVarZzh = zzlg.zzh();
            long jZzs = zzen.zzs(this.zzT);
            zzlg zzlgVarZza = zzlgVarZzf.zzb(zzurVarZzh, jZzs, jZzs, jZzs, 0L, zzwr.zza, this.zzb, zzfzo.zzn()).zza(zzurVarZzh);
            zzlgVarZza.zzq = zzlgVarZza.zzs;
            return zzlgVarZza;
        }
        Object obj = zzlgVarZzf.zzb.zza;
        int i3 = zzen.zza;
        boolean zEquals = obj.equals(pair.first);
        zzur zzurVar = !zEquals ? new zzur(pair.first, -1L) : zzlgVarZzf.zzb;
        long jLongValue = ((Long) pair.second).longValue();
        long jZzs2 = zzen.zzs(jZzT);
        if (!zzbvVar2.zzo()) {
            zzbvVar2.zzn(obj, this.zzn);
        }
        if (!zEquals || jLongValue < jZzs2) {
            zzdb.zzf(!zzurVar.zzb());
            zzlg zzlgVarZza2 = zzlgVarZzf.zzb(zzurVar, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? zzwr.zza : zzlgVarZzf.zzh, !zEquals ? this.zzb : zzlgVarZzf.zzi, !zEquals ? zzfzo.zzn() : zzlgVarZzf.zzj).zza(zzurVar);
            zzlgVarZza2.zzq = jLongValue;
            return zzlgVarZza2;
        }
        if (jLongValue != jZzs2) {
            zzdb.zzf(!zzurVar.zzb());
            long jMax = Math.max(0L, zzlgVarZzf.zzr - (jLongValue - jZzs2));
            long j3 = zzlgVarZzf.zzq;
            if (zzlgVarZzf.zzk.equals(zzlgVarZzf.zzb)) {
                j3 = jLongValue + jMax;
            }
            zzlg zzlgVarZzb = zzlgVarZzf.zzb(zzurVar, jLongValue, jLongValue, jLongValue, jMax, zzlgVarZzf.zzh, zzlgVarZzf.zzi, zzlgVarZzf.zzj);
            zzlgVarZzb.zzq = j3;
            return zzlgVarZzb;
        }
        int iZza = zzbvVar.zza(zzlgVarZzf.zzk.zza);
        if (iZza != -1 && zzbvVar.zzd(iZza, this.zzn, false).zzc == zzbvVar.zzn(zzurVar.zza, this.zzn).zzc) {
            return zzlgVarZzf;
        }
        zzbvVar.zzn(zzurVar.zza, this.zzn);
        long jZzf = zzurVar.zzb() ? this.zzn.zzf(zzurVar.zzb, zzurVar.zzc) : this.zzn.zzd;
        zzlg zzlgVarZza3 = zzlgVarZzf.zzb(zzurVar, zzlgVarZzf.zzs, zzlgVarZzf.zzs, zzlgVarZzf.zzd, jZzf - zzlgVarZzf.zzs, zzlgVarZzf.zzh, zzlgVarZzf.zzi, zzlgVarZzf.zzj).zza(zzurVar);
        zzlgVarZza3.zzq = jZzf;
        return zzlgVarZza3;
    }

    private final zzlj zzZ(zzli zzliVar) {
        int iZzR = zzR(this.zzR);
        zzbv zzbvVar = this.zzR.zza;
        int i3 = iZzR == -1 ? 0 : iZzR;
        zzdc zzdcVar = this.zzt;
        zzkh zzkhVar = this.zzk;
        return new zzlj(zzkhVar, zzliVar, zzbvVar, i3, zzdcVar, zzkhVar.zzc());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaa(final int i3, final int i4) {
        if (i3 == this.zzI.zzb() && i4 == this.zzI.zza()) {
            return;
        }
        this.zzI = new zzee(i3, i4);
        zzds zzdsVar = this.zzl;
        zzdsVar.zzd(24, new zzdp() { // from class: com.google.android.gms.internal.ads.zziy
            @Override // com.google.android.gms.internal.ads.zzdp
            public final void zza(Object obj) {
                int i5 = zzjv.zzd;
                ((zzbm) obj).zzo(i3, i4);
            }
        });
        zzdsVar.zzc();
        zzab(2, 14, new zzee(i3, i4));
    }

    private final void zzab(int i3, int i4, @Nullable Object obj) {
        zzln[] zzlnVarArr = this.zzh;
        int length = zzlnVarArr.length;
        for (int i5 = 0; i5 < 2; i5++) {
            zzln zzlnVar = zzlnVarArr[i5];
            if (i3 == -1 || zzlnVar.zzb() == i3) {
                zzlj zzljVarZzZ = zzZ(zzlnVar);
                zzljVarZzZ.zzf(i4);
                zzljVarZzZ.zze(obj);
                zzljVarZzZ.zzd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzac() {
        zzab(1, 2, Float.valueOf(this.zzL * this.zzw.zza()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzad(@Nullable Object obj) {
        ArrayList arrayList = new ArrayList();
        zzln[] zzlnVarArr = this.zzh;
        int length = zzlnVarArr.length;
        boolean z2 = false;
        for (int i3 = 0; i3 < 2; i3++) {
            zzln zzlnVar = zzlnVarArr[i3];
            if (zzlnVar.zzb() == 2) {
                zzlj zzljVarZzZ = zzZ(zzlnVar);
                zzljVarZzZ.zzf(1);
                zzljVarZzZ.zze(obj);
                zzljVarZzZ.zzd();
                arrayList.add(zzljVarZzZ);
            }
        }
        Object obj2 = this.zzF;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((zzlj) it.next()).zzi(this.zzx);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z2 = true;
            }
            Object obj3 = this.zzF;
            Surface surface = this.zzG;
            if (obj3 == surface) {
                surface.release();
                this.zzG = null;
            }
        }
        this.zzF = obj;
        if (z2) {
            zzae(zzig.zzd(new zzki(3), 1003));
        }
    }

    private final void zzae(@Nullable zzig zzigVar) {
        zzlg zzlgVar = this.zzR;
        zzlg zzlgVarZza = zzlgVar.zza(zzlgVar.zzb);
        zzlgVarZza.zzq = zzlgVarZza.zzs;
        zzlgVarZza.zzr = 0L;
        zzlg zzlgVarZze = zzlgVarZza.zze(1);
        if (zzigVar != null) {
            zzlgVarZze = zzlgVarZze.zzd(zzigVar);
        }
        this.zzy++;
        this.zzk.zzo();
        zzag(zzlgVarZze, 0, false, 5, C16907C.TIME_UNSET, -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaf(boolean z2, int i3, int i4) {
        boolean z3 = z2 && i3 != -1;
        int i5 = i3 == 0 ? 1 : 0;
        zzlg zzlgVar = this.zzR;
        if (zzlgVar.zzl == z3 && zzlgVar.zzn == i5 && zzlgVar.zzm == i4) {
            return;
        }
        this.zzy++;
        zzlg zzlgVarZzc = zzlgVar.zzc(z3, i4, i5);
        this.zzk.zzn(z3, i4, i5);
        zzag(zzlgVarZzc, 0, false, 5, C16907C.TIME_UNSET, -1, false);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:101:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:103:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:105:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:110:0x0308  */
    /* JADX WARN: Code duplicated, block: B:113:0x0318  */
    /* JADX WARN: Code duplicated, block: B:115:0x032c  */
    /* JADX WARN: Code duplicated, block: B:117:0x033c  */
    /* JADX WARN: Code duplicated, block: B:120:0x034b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0359  */
    /* JADX WARN: Code duplicated, block: B:128:0x036c  */
    /* JADX WARN: Code duplicated, block: B:131:0x037d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0392  */
    /* JADX WARN: Code duplicated, block: B:137:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:143:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:146:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:148:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:153:0x040b  */
    /* JADX WARN: Code duplicated, block: B:154:0x040d  */
    /* JADX WARN: Code duplicated, block: B:156:0x041d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0428  */
    /* JADX WARN: Code duplicated, block: B:161:0x043a  */
    /* JADX WARN: Code duplicated, block: B:163:0x043e  */
    /* JADX WARN: Code duplicated, block: B:166:0x044b  */
    /* JADX WARN: Code duplicated, block: B:169:0x045b  */
    /* JADX WARN: Code duplicated, block: B:172:0x0474 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x0478  */
    /* JADX WARN: Code duplicated, block: B:177:0x047e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x0483  */
    /* JADX WARN: Code duplicated, block: B:183:0x048a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:187:0x0491  */
    /* JADX WARN: Code duplicated, block: B:193:0x049d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:195:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:198:0x04a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:207:0x04c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:213:0x04ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:218:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:40:0x010d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0113  */
    /* JADX WARN: Code duplicated, block: B:46:0x0120  */
    /* JADX WARN: Code duplicated, block: B:49:0x012f  */
    /* JADX WARN: Code duplicated, block: B:52:0x013c A[LOOP:1: B:50:0x0136->B:52:0x013c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x0159  */
    /* JADX WARN: Code duplicated, block: B:58:0x015c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0187  */
    /* JADX WARN: Code duplicated, block: B:62:0x0189  */
    /* JADX WARN: Code duplicated, block: B:65:0x0190  */
    /* JADX WARN: Code duplicated, block: B:66:0x0192  */
    /* JADX WARN: Code duplicated, block: B:69:0x0197  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:82:0x0203  */
    /* JADX WARN: Code duplicated, block: B:84:0x020b  */
    /* JADX WARN: Code duplicated, block: B:85:0x021a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0221  */
    /* JADX WARN: Code duplicated, block: B:89:0x0229  */
    /* JADX WARN: Code duplicated, block: B:90:0x022c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0234  */
    /* JADX WARN: Code duplicated, block: B:93:0x023b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0267  */
    /* JADX WARN: Code duplicated, block: B:97:0x029a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    private final void zzag(final zzlg zzlgVar, final int i3, boolean z2, int i4, long j3, int i5, boolean z3) {
        final int i6;
        boolean z4;
        Pair pair;
        boolean z5;
        boolean z6;
        int i7;
        Pair pair2;
        boolean zBooleanValue;
        final int iIntValue;
        final zzaw zzawVar;
        zzay zzayVarZza;
        List list;
        int i8;
        zzbd zzbdVar;
        int i9;
        zzbv zzbvVarZzn;
        zzba zzbaVarZzu;
        boolean zEquals;
        boolean z7;
        boolean z8;
        boolean z9;
        zzyk zzykVar;
        zzyk zzykVar2;
        zzbl zzblVar;
        zzi zziVar;
        zzbv zzbvVarZzn2;
        boolean z10;
        zzbv zzbvVarZzn3;
        boolean z11;
        int i10;
        boolean z12;
        ?? r12;
        zzbv zzbvVarZzn4;
        int iZzd;
        boolean z13;
        zzbv zzbvVarZzn5;
        long j4;
        zzbv zzbvVarZzn6;
        boolean z14;
        boolean zZzo;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        int i11;
        boolean z21;
        zzbl zzblVarZze;
        zzbt zzbtVar;
        int i12;
        Object obj;
        zzaw zzawVar2;
        Object obj2;
        int i13;
        long jZzV;
        long jZzV2;
        int iZzd2;
        Object obj3;
        zzaw zzawVar3;
        Object obj4;
        int iZza;
        long jZzv;
        long jZzv2;
        int i14 = i4;
        zzlg zzlgVar2 = this.zzR;
        this.zzR = zzlgVar;
        boolean zEquals2 = zzlgVar2.zza.equals(zzlgVar.zza);
        zzbv zzbvVar = zzlgVar2.zza;
        zzbv zzbvVar2 = zzlgVar.zza;
        if (!zzbvVar2.zzo() || !zzbvVar.zzo()) {
            if (zzbvVar2.zzo() != zzbvVar.zzo()) {
                pair2 = new Pair(Boolean.TRUE, 3);
            } else if (zzbvVar.zze(zzbvVar.zzn(zzlgVar2.zzb.zza, this.zzn).zzc, this.zza, 0L).zzb.equals(zzbvVar2.zze(zzbvVar2.zzn(zzlgVar.zzb.zza, this.zzn).zzc, this.zza, 0L).zzb)) {
                if (!z2) {
                    i6 = i14;
                    z4 = false;
                } else if (i14 != 0) {
                    i6 = i14;
                    z4 = true;
                } else if (zzlgVar2.zzb.zzd < zzlgVar.zzb.zzd) {
                    pair = new Pair(Boolean.TRUE, 0);
                    z4 = true;
                    i6 = 0;
                } else {
                    z4 = true;
                    i6 = 0;
                }
                pair = new Pair(Boolean.FALSE, -1);
            } else {
                if (z2) {
                    if (i14 == 0) {
                        i14 = 0;
                        z5 = true;
                        i7 = 1;
                    } else {
                        z5 = true;
                        z6 = true;
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i7));
                    boolean z22 = z5;
                    i6 = i14;
                    z4 = z22;
                } else {
                    z5 = false;
                    z6 = false;
                }
                if (z5 && i14 == 1) {
                    z5 = z6;
                    i7 = 2;
                } else {
                    if (zEquals2) {
                        throw new IllegalStateException();
                    }
                    i7 = 3;
                }
                pair = new Pair(Boolean.TRUE, Integer.valueOf(i7));
                boolean z23 = z5;
                i6 = i14;
                z4 = z23;
            }
            zBooleanValue = ((Boolean) pair.first).booleanValue();
            iIntValue = ((Integer) pair.second).intValue();
            if (zBooleanValue) {
                if (zzlgVar.zza.zzo()) {
                    zzawVar = null;
                } else {
                    zzawVar = zzlgVar.zza.zze(zzlgVar.zza.zzn(zzlgVar.zzb.zza, this.zzn).zzc, this.zza, 0L).zzd;
                }
                this.zzQ = zzba.zza;
            } else {
                zzawVar = null;
            }
            if (zBooleanValue || !zzlgVar2.zzj.equals(zzlgVar.zzj)) {
                zzayVarZza = this.zzQ.zza();
                list = zzlgVar.zzj;
                for (i8 = 0; i8 < list.size(); i8++) {
                    zzbdVar = (zzbd) list.get(i8);
                    for (i9 = 0; i9 < zzbdVar.zza(); i9++) {
                        zzbdVar.zzb(i9).zza(zzayVarZza);
                    }
                }
                this.zzQ = zzayVarZza.zzu();
            }
            zzbvVarZzn = zzn();
            if (zzbvVarZzn.zzo()) {
                zzbaVarZzu = this.zzQ;
            } else {
                zzaw zzawVar4 = zzbvVarZzn.zze(zzd(), this.zza, 0L).zzd;
                zzay zzayVarZza2 = this.zzQ.zza();
                zzayVarZza2.zzb(zzawVar4.zzd);
                zzbaVarZzu = zzayVarZza2.zzu();
            }
            zEquals = zzbaVarZzu.equals(this.zzE);
            this.zzE = zzbaVarZzu;
            if (zzlgVar2.zzl != zzlgVar.zzl) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (zzlgVar2.zze != zzlgVar.zze) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z8 || z7) {
                zzah();
            }
            if (zzlgVar2.zzg != zzlgVar.zzg) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (!zEquals2) {
                this.zzl.zzd(0, new zzdp() { // from class: com.google.android.gms.internal.ads.zzis
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj5) {
                        int i15 = zzjv.zzd;
                        ((zzbm) obj5).zzp(zzlgVar.zza, i3);
                    }
                });
            }
            if (z4) {
                zzbtVar = new zzbt();
                if (zzlgVar2.zza.zzo()) {
                    i12 = i5;
                    obj = null;
                    zzawVar2 = null;
                    obj2 = null;
                    i13 = -1;
                } else {
                    Object obj5 = zzlgVar2.zzb.zza;
                    zzlgVar2.zza.zzn(obj5, zzbtVar);
                    int i15 = zzbtVar.zzc;
                    int iZza2 = zzlgVar2.zza.zza(obj5);
                    obj2 = obj5;
                    obj = zzlgVar2.zza.zze(i15, this.zza, 0L).zzb;
                    zzawVar2 = this.zza.zzd;
                    i13 = iZza2;
                    i12 = i15;
                }
                if (i6 == 0) {
                    if (zzlgVar2.zzb.zzb()) {
                        zzur zzurVar = zzlgVar2.zzb;
                        jZzV = zzbtVar.zzf(zzurVar.zzb, zzurVar.zzc);
                        jZzV2 = zzV(zzlgVar2);
                    } else {
                        if (zzlgVar2.zzb.zze != -1) {
                            jZzV = zzV(this.zzR);
                        } else {
                            jZzV = zzbtVar.zzd;
                        }
                        jZzV2 = jZzV;
                    }
                } else if (zzlgVar2.zzb.zzb()) {
                    jZzV = zzlgVar2.zzs;
                    jZzV2 = zzV(zzlgVar2);
                } else {
                    jZzV = zzlgVar2.zzs;
                    jZzV2 = jZzV;
                }
                int i16 = zzen.zza;
                zzur zzurVar2 = zzlgVar2.zzb;
                final zzbn zzbnVar = new zzbn(obj, i12, zzawVar2, obj2, i13, zzen.zzv(jZzV), zzen.zzv(jZzV2), zzurVar2.zzb, zzurVar2.zzc);
                iZzd2 = zzd();
                if (this.zzR.zza.zzo()) {
                    obj3 = null;
                    zzawVar3 = null;
                    obj4 = null;
                    iZza = -1;
                } else {
                    zzlg zzlgVar3 = this.zzR;
                    Object obj6 = zzlgVar3.zzb.zza;
                    zzlgVar3.zza.zzn(obj6, this.zzn);
                    iZza = this.zzR.zza.zza(obj6);
                    obj3 = this.zzR.zza.zze(iZzd2, this.zza, 0L).zzb;
                    zzawVar3 = this.zza.zzd;
                    obj4 = obj6;
                }
                jZzv = zzen.zzv(j3);
                if (this.zzR.zzb.zzb()) {
                    jZzv2 = zzen.zzv(zzV(this.zzR));
                } else {
                    jZzv2 = jZzv;
                }
                zzur zzurVar3 = this.zzR.zzb;
                final zzbn zzbnVar2 = new zzbn(obj3, iZzd2, zzawVar3, obj4, iZza, jZzv, jZzv2, zzurVar3.zzb, zzurVar3.zzc);
                this.zzl.zzd(11, new zzdp() { // from class: com.google.android.gms.internal.ads.zzji
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        int i17 = zzjv.zzd;
                        ((zzbm) obj7).zzm(zzbnVar, zzbnVar2, i6);
                    }
                });
            } else {
                z8 = z8;
                z9 = z9;
            }
            if (zBooleanValue) {
                this.zzl.zzd(1, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjj
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        int i17 = zzjv.zzd;
                        ((zzbm) obj7).zzd(zzawVar, iIntValue);
                    }
                });
            }
            if (zzlgVar2.zzf != zzlgVar.zzf) {
                this.zzl.zzd(10, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjk
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        int i17 = zzjv.zzd;
                        ((zzbm) obj7).zzk(zzlgVar.zzf);
                    }
                });
                if (zzlgVar.zzf != null) {
                    this.zzl.zzd(10, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjl
                        @Override // com.google.android.gms.internal.ads.zzdp
                        public final void zza(Object obj7) {
                            int i17 = zzjv.zzd;
                            ((zzbm) obj7).zzj(zzlgVar.zzf);
                        }
                    });
                }
            }
            zzykVar = zzlgVar2.zzi;
            zzykVar2 = zzlgVar.zzi;
            if (zzykVar != zzykVar2) {
                this.zzi.zzp(zzykVar2.zze);
                this.zzl.zzd(2, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjm
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        int i17 = zzjv.zzd;
                        ((zzbm) obj7).zzq(zzlgVar.zzi.zzd);
                    }
                });
            }
            if (!zEquals) {
                final zzba zzbaVar = this.zzE;
                this.zzl.zzd(14, new zzdp() { // from class: com.google.android.gms.internal.ads.zzit
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        int i17 = zzjv.zzd;
                        ((zzbm) obj7).zze(zzbaVar);
                    }
                });
            }
            if (z9) {
                this.zzl.zzd(3, new zzdp() { // from class: com.google.android.gms.internal.ads.zziu
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        int i17 = zzjv.zzd;
                        ((zzbm) obj7).zzb(zzlgVar.zzg);
                    }
                });
            }
            if (z8 || z7) {
                this.zzl.zzd(-1, new zzdp() { // from class: com.google.android.gms.internal.ads.zziv
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        int i17 = zzjv.zzd;
                        zzlg zzlgVar4 = zzlgVar;
                        ((zzbm) obj7).zzl(zzlgVar4.zzl, zzlgVar4.zze);
                    }
                });
            }
            if (z8) {
                this.zzl.zzd(4, new zzdp() { // from class: com.google.android.gms.internal.ads.zziw
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        int i17 = zzjv.zzd;
                        ((zzbm) obj7).zzh(zzlgVar.zze);
                    }
                });
            }
            if (z7 || zzlgVar2.zzm != zzlgVar.zzm) {
                this.zzl.zzd(5, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjb
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        int i17 = zzjv.zzd;
                        zzlg zzlgVar4 = zzlgVar;
                        ((zzbm) obj7).zzf(zzlgVar4.zzl, zzlgVar4.zzm);
                    }
                });
            }
            if (zzlgVar2.zzn != zzlgVar.zzn) {
                this.zzl.zzd(6, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjf
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        int i17 = zzjv.zzd;
                        ((zzbm) obj7).zzi(zzlgVar.zzn);
                    }
                });
            }
            if (zzlgVar2.zzi() != zzlgVar.zzi()) {
                this.zzl.zzd(7, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjg
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        int i17 = zzjv.zzd;
                        ((zzbm) obj7).zzc(zzlgVar.zzi());
                    }
                });
            }
            if (!zzlgVar2.zzo.equals(zzlgVar.zzo)) {
                this.zzl.zzd(12, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjh
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        int i17 = zzjv.zzd;
                        ((zzbm) obj7).zzg(zzlgVar.zzo);
                    }
                });
            }
            zzblVar = this.zzD;
            zzbp zzbpVar = this.zzg;
            zzbl zzblVar2 = this.zzc;
            int i17 = zzen.zza;
            boolean zZzw = zzbpVar.zzw();
            zziVar = (zzi) zzbpVar;
            zzbvVarZzn2 = zziVar.zzn();
            if (zzbvVarZzn2.zzo() && zzbvVarZzn2.zze(zziVar.zzd(), zziVar.zza, 0L).zzh) {
                z10 = true;
            } else {
                z10 = false;
            }
            zzbvVarZzn3 = zziVar.zzn();
            if (zzbvVarZzn3.zzo()) {
                int iZzd3 = zziVar.zzd();
                zziVar.zzh();
                zziVar.zzv();
                z11 = false;
                r12 = 0;
                int iZzk = zzbvVarZzn3.zzk(iZzd3, 0, false);
                i10 = -1;
                z12 = iZzk != -1;
                zzbvVarZzn4 = zziVar.zzn();
                if (zzbvVarZzn4.zzo()) {
                    z13 = false;
                } else {
                    iZzd = zziVar.zzd();
                    zziVar.zzh();
                    zziVar.zzv();
                    if (zzbvVarZzn4.zzj(iZzd, r12, r12) != i10) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                }
                zzbvVarZzn5 = zziVar.zzn();
                if (!zzbvVarZzn5.zzo()) {
                    j4 = 0;
                    boolean z24 = zzbvVarZzn5.zze(zziVar.zzd(), zziVar.zza, 0L).zzb();
                    zzbvVarZzn6 = zziVar.zzn();
                    if (zzbvVarZzn6.zzo() && zzbvVarZzn6.zze(zziVar.zzd(), zziVar.zza, j4).zzi) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    zZzo = zzbpVar.zzn().zzo();
                    zzbk zzbkVar = new zzbk();
                    zzbkVar.zzb(zzblVar2);
                    boolean z25 = !zZzw;
                    zzbkVar.zzd(4, z25);
                    if (z10 || zZzw) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    zzbkVar.zzd(5, z15);
                    if (z12 || zZzw) {
                        z16 = false;
                    } else {
                        z16 = true;
                    }
                    zzbkVar.zzd(6, z16);
                    if (!zZzo || (!(z12 || !z24 || z10) || zZzw)) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    zzbkVar.zzd(7, z17);
                    if (z13 || zZzw) {
                        z18 = false;
                    } else {
                        z18 = true;
                    }
                    zzbkVar.zzd(8, z18);
                    if (!zZzo || (!(z13 || (z24 && z14)) || zZzw)) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    zzbkVar.zzd(9, z19);
                    zzbkVar.zzd(10, z25);
                    if (z10 || zZzw) {
                        z20 = false;
                    } else {
                        z20 = true;
                    }
                    zzbkVar.zzd(11, z20);
                    if (z10 || zZzw) {
                        i11 = 12;
                        z21 = false;
                    } else {
                        i11 = 12;
                        z21 = true;
                    }
                    zzbkVar.zzd(i11, z21);
                    zzblVarZze = zzbkVar.zze();
                    this.zzD = zzblVarZze;
                    if (!zzblVarZze.equals(zzblVar)) {
                        this.zzl.zzd(13, new zzdp() { // from class: com.google.android.gms.internal.ads.zzje
                            @Override // com.google.android.gms.internal.ads.zzdp
                            public final void zza(Object obj7) {
                                this.zza.zzP((zzbm) obj7);
                            }
                        });
                    }
                    this.zzl.zzc();
                }
                j4 = 0;
                zzbvVarZzn6 = zziVar.zzn();
                if (zzbvVarZzn6.zzo()) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                zZzo = zzbpVar.zzn().zzo();
                zzbk zzbkVar2 = new zzbk();
                zzbkVar2.zzb(zzblVar2);
                boolean z26 = !zZzw;
                zzbkVar2.zzd(4, z26);
                if (z10) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                zzbkVar2.zzd(5, z15);
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                zzbkVar2.zzd(6, z16);
                if (zZzo) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                zzbkVar2.zzd(7, z17);
                if (z13) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                zzbkVar2.zzd(8, z18);
                if (zZzo) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                zzbkVar2.zzd(9, z19);
                zzbkVar2.zzd(10, z26);
                if (z10) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                zzbkVar2.zzd(11, z20);
                if (z10) {
                    i11 = 12;
                    z21 = false;
                } else {
                    i11 = 12;
                    z21 = false;
                }
                zzbkVar2.zzd(i11, z21);
                zzblVarZze = zzbkVar2.zze();
                this.zzD = zzblVarZze;
                if (!zzblVarZze.equals(zzblVar)) {
                    this.zzl.zzd(13, new zzdp() { // from class: com.google.android.gms.internal.ads.zzje
                        @Override // com.google.android.gms.internal.ads.zzdp
                        public final void zza(Object obj7) {
                            this.zza.zzP((zzbm) obj7);
                        }
                    });
                }
                this.zzl.zzc();
            }
            i10 = -1;
            z11 = false;
            r12 = z11;
            zzbvVarZzn4 = zziVar.zzn();
            if (zzbvVarZzn4.zzo()) {
                z13 = false;
            } else {
                iZzd = zziVar.zzd();
                zziVar.zzh();
                zziVar.zzv();
                if (zzbvVarZzn4.zzj(iZzd, r12, r12) != i10) {
                    z13 = true;
                } else {
                    z13 = false;
                }
            }
            zzbvVarZzn5 = zziVar.zzn();
            if (!zzbvVarZzn5.zzo()) {
                j4 = 0;
                if (zzbvVarZzn5.zze(zziVar.zzd(), zziVar.zza, 0L).zzb()) {
                }
                zzbvVarZzn6 = zziVar.zzn();
                if (zzbvVarZzn6.zzo()) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                zZzo = zzbpVar.zzn().zzo();
                zzbk zzbkVar3 = new zzbk();
                zzbkVar3.zzb(zzblVar2);
                boolean z27 = !zZzw;
                zzbkVar3.zzd(4, z27);
                if (z10) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                zzbkVar3.zzd(5, z15);
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                zzbkVar3.zzd(6, z16);
                if (zZzo) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                zzbkVar3.zzd(7, z17);
                if (z13) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                zzbkVar3.zzd(8, z18);
                if (zZzo) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                zzbkVar3.zzd(9, z19);
                zzbkVar3.zzd(10, z27);
                if (z10) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                zzbkVar3.zzd(11, z20);
                if (z10) {
                    i11 = 12;
                    z21 = false;
                } else {
                    i11 = 12;
                    z21 = false;
                }
                zzbkVar3.zzd(i11, z21);
                zzblVarZze = zzbkVar3.zze();
                this.zzD = zzblVarZze;
                if (!zzblVarZze.equals(zzblVar)) {
                    this.zzl.zzd(13, new zzdp() { // from class: com.google.android.gms.internal.ads.zzje
                        @Override // com.google.android.gms.internal.ads.zzdp
                        public final void zza(Object obj7) {
                            this.zza.zzP((zzbm) obj7);
                        }
                    });
                }
                this.zzl.zzc();
            }
            j4 = 0;
            zzbvVarZzn6 = zziVar.zzn();
            if (zzbvVarZzn6.zzo()) {
                z14 = false;
            } else {
                z14 = false;
            }
            zZzo = zzbpVar.zzn().zzo();
            zzbk zzbkVar4 = new zzbk();
            zzbkVar4.zzb(zzblVar2);
            boolean z28 = !zZzw;
            zzbkVar4.zzd(4, z28);
            if (z10) {
                z15 = false;
            } else {
                z15 = false;
            }
            zzbkVar4.zzd(5, z15);
            if (z12) {
                z16 = false;
            } else {
                z16 = false;
            }
            zzbkVar4.zzd(6, z16);
            if (zZzo) {
                z17 = false;
            } else {
                z17 = false;
            }
            zzbkVar4.zzd(7, z17);
            if (z13) {
                z18 = false;
            } else {
                z18 = false;
            }
            zzbkVar4.zzd(8, z18);
            if (zZzo) {
                z19 = false;
            } else {
                z19 = false;
            }
            zzbkVar4.zzd(9, z19);
            zzbkVar4.zzd(10, z28);
            if (z10) {
                z20 = false;
            } else {
                z20 = false;
            }
            zzbkVar4.zzd(11, z20);
            if (z10) {
                i11 = 12;
                z21 = false;
            } else {
                i11 = 12;
                z21 = false;
            }
            zzbkVar4.zzd(i11, z21);
            zzblVarZze = zzbkVar4.zze();
            this.zzD = zzblVarZze;
            if (!zzblVarZze.equals(zzblVar)) {
                this.zzl.zzd(13, new zzdp() { // from class: com.google.android.gms.internal.ads.zzje
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj7) {
                        this.zza.zzP((zzbm) obj7);
                    }
                });
            }
            this.zzl.zzc();
        }
        pair2 = new Pair(Boolean.FALSE, -1);
        pair = pair2;
        i6 = i14;
        z4 = z2;
        zBooleanValue = ((Boolean) pair.first).booleanValue();
        iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            if (zzlgVar.zza.zzo()) {
                zzawVar = zzlgVar.zza.zze(zzlgVar.zza.zzn(zzlgVar.zzb.zza, this.zzn).zzc, this.zza, 0L).zzd;
            } else {
                zzawVar = null;
            }
            this.zzQ = zzba.zza;
        } else {
            zzawVar = null;
        }
        if (zBooleanValue) {
            zzayVarZza = this.zzQ.zza();
            list = zzlgVar.zzj;
            while (i8 < list.size()) {
                zzbdVar = (zzbd) list.get(i8);
                while (i9 < zzbdVar.zza()) {
                    zzbdVar.zzb(i9).zza(zzayVarZza);
                }
            }
            this.zzQ = zzayVarZza.zzu();
        } else {
            zzayVarZza = this.zzQ.zza();
            list = zzlgVar.zzj;
            while (i8 < list.size()) {
                zzbdVar = (zzbd) list.get(i8);
                while (i9 < zzbdVar.zza()) {
                    zzbdVar.zzb(i9).zza(zzayVarZza);
                }
            }
            this.zzQ = zzayVarZza.zzu();
        }
        zzbvVarZzn = zzn();
        if (zzbvVarZzn.zzo()) {
            zzbaVarZzu = this.zzQ;
        } else {
            zzaw zzawVar5 = zzbvVarZzn.zze(zzd(), this.zza, 0L).zzd;
            zzay zzayVarZza3 = this.zzQ.zza();
            zzayVarZza3.zzb(zzawVar5.zzd);
            zzbaVarZzu = zzayVarZza3.zzu();
        }
        zEquals = zzbaVarZzu.equals(this.zzE);
        this.zzE = zzbaVarZzu;
        if (zzlgVar2.zzl != zzlgVar.zzl) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (zzlgVar2.zze != zzlgVar.zze) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (z8) {
            zzah();
        } else {
            zzah();
        }
        if (zzlgVar2.zzg != zzlgVar.zzg) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!zEquals2) {
            this.zzl.zzd(0, new zzdp() { // from class: com.google.android.gms.internal.ads.zzis
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj7) {
                    int i18 = zzjv.zzd;
                    ((zzbm) obj7).zzp(zzlgVar.zza, i3);
                }
            });
        }
        if (z4) {
            zzbtVar = new zzbt();
            if (zzlgVar2.zza.zzo()) {
                Object obj7 = zzlgVar2.zzb.zza;
                zzlgVar2.zza.zzn(obj7, zzbtVar);
                int i18 = zzbtVar.zzc;
                int iZza3 = zzlgVar2.zza.zza(obj7);
                obj2 = obj7;
                obj = zzlgVar2.zza.zze(i18, this.zza, 0L).zzb;
                zzawVar2 = this.zza.zzd;
                i13 = iZza3;
                i12 = i18;
            } else {
                i12 = i5;
                obj = null;
                zzawVar2 = null;
                obj2 = null;
                i13 = -1;
            }
            if (i6 == 0) {
                if (zzlgVar2.zzb.zzb()) {
                    zzur zzurVar4 = zzlgVar2.zzb;
                    jZzV = zzbtVar.zzf(zzurVar4.zzb, zzurVar4.zzc);
                    jZzV2 = zzV(zzlgVar2);
                } else {
                    if (zzlgVar2.zzb.zze != -1) {
                        jZzV = zzV(this.zzR);
                    } else {
                        jZzV = zzbtVar.zzd;
                    }
                    jZzV2 = jZzV;
                }
            } else if (zzlgVar2.zzb.zzb()) {
                jZzV = zzlgVar2.zzs;
                jZzV2 = zzV(zzlgVar2);
            } else {
                jZzV = zzlgVar2.zzs;
                jZzV2 = jZzV;
            }
            int i19 = zzen.zza;
            zzur zzurVar5 = zzlgVar2.zzb;
            final zzbn zzbnVar3 = new zzbn(obj, i12, zzawVar2, obj2, i13, zzen.zzv(jZzV), zzen.zzv(jZzV2), zzurVar5.zzb, zzurVar5.zzc);
            iZzd2 = zzd();
            if (this.zzR.zza.zzo()) {
                zzlg zzlgVar4 = this.zzR;
                Object obj8 = zzlgVar4.zzb.zza;
                zzlgVar4.zza.zzn(obj8, this.zzn);
                iZza = this.zzR.zza.zza(obj8);
                obj3 = this.zzR.zza.zze(iZzd2, this.zza, 0L).zzb;
                zzawVar3 = this.zza.zzd;
                obj4 = obj8;
            } else {
                obj3 = null;
                zzawVar3 = null;
                obj4 = null;
                iZza = -1;
            }
            jZzv = zzen.zzv(j3);
            if (this.zzR.zzb.zzb()) {
                jZzv2 = zzen.zzv(zzV(this.zzR));
            } else {
                jZzv2 = jZzv;
            }
            zzur zzurVar6 = this.zzR.zzb;
            final zzbn zzbnVar4 = new zzbn(obj3, iZzd2, zzawVar3, obj4, iZza, jZzv, jZzv2, zzurVar6.zzb, zzurVar6.zzc);
            this.zzl.zzd(11, new zzdp() { // from class: com.google.android.gms.internal.ads.zzji
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    ((zzbm) obj9).zzm(zzbnVar3, zzbnVar4, i6);
                }
            });
        } else {
            z8 = z8;
            z9 = z9;
        }
        if (zBooleanValue) {
            this.zzl.zzd(1, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjj
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    ((zzbm) obj9).zzd(zzawVar, iIntValue);
                }
            });
        }
        if (zzlgVar2.zzf != zzlgVar.zzf) {
            this.zzl.zzd(10, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjk
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    ((zzbm) obj9).zzk(zzlgVar.zzf);
                }
            });
            if (zzlgVar.zzf != null) {
                this.zzl.zzd(10, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjl
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj9) {
                        int i110 = zzjv.zzd;
                        ((zzbm) obj9).zzj(zzlgVar.zzf);
                    }
                });
            }
        }
        zzykVar = zzlgVar2.zzi;
        zzykVar2 = zzlgVar.zzi;
        if (zzykVar != zzykVar2) {
            this.zzi.zzp(zzykVar2.zze);
            this.zzl.zzd(2, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjm
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    ((zzbm) obj9).zzq(zzlgVar.zzi.zzd);
                }
            });
        }
        if (!zEquals) {
            final zzba zzbaVar2 = this.zzE;
            this.zzl.zzd(14, new zzdp() { // from class: com.google.android.gms.internal.ads.zzit
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    ((zzbm) obj9).zze(zzbaVar2);
                }
            });
        }
        if (z9) {
            this.zzl.zzd(3, new zzdp() { // from class: com.google.android.gms.internal.ads.zziu
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    ((zzbm) obj9).zzb(zzlgVar.zzg);
                }
            });
        }
        if (z8) {
            this.zzl.zzd(-1, new zzdp() { // from class: com.google.android.gms.internal.ads.zziv
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    zzlg zzlgVar5 = zzlgVar;
                    ((zzbm) obj9).zzl(zzlgVar5.zzl, zzlgVar5.zze);
                }
            });
        } else {
            this.zzl.zzd(-1, new zzdp() { // from class: com.google.android.gms.internal.ads.zziv
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    zzlg zzlgVar5 = zzlgVar;
                    ((zzbm) obj9).zzl(zzlgVar5.zzl, zzlgVar5.zze);
                }
            });
        }
        if (z8) {
            this.zzl.zzd(4, new zzdp() { // from class: com.google.android.gms.internal.ads.zziw
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    ((zzbm) obj9).zzh(zzlgVar.zze);
                }
            });
        }
        if (z7) {
            this.zzl.zzd(5, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjb
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    zzlg zzlgVar5 = zzlgVar;
                    ((zzbm) obj9).zzf(zzlgVar5.zzl, zzlgVar5.zzm);
                }
            });
        } else {
            this.zzl.zzd(5, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjb
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    zzlg zzlgVar5 = zzlgVar;
                    ((zzbm) obj9).zzf(zzlgVar5.zzl, zzlgVar5.zzm);
                }
            });
        }
        if (zzlgVar2.zzn != zzlgVar.zzn) {
            this.zzl.zzd(6, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjf
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    ((zzbm) obj9).zzi(zzlgVar.zzn);
                }
            });
        }
        if (zzlgVar2.zzi() != zzlgVar.zzi()) {
            this.zzl.zzd(7, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjg
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    ((zzbm) obj9).zzc(zzlgVar.zzi());
                }
            });
        }
        if (!zzlgVar2.zzo.equals(zzlgVar.zzo)) {
            this.zzl.zzd(12, new zzdp() { // from class: com.google.android.gms.internal.ads.zzjh
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    int i110 = zzjv.zzd;
                    ((zzbm) obj9).zzg(zzlgVar.zzo);
                }
            });
        }
        zzblVar = this.zzD;
        zzbp zzbpVar2 = this.zzg;
        zzbl zzblVar3 = this.zzc;
        int i110 = zzen.zza;
        boolean zZzw2 = zzbpVar2.zzw();
        zziVar = (zzi) zzbpVar2;
        zzbvVarZzn2 = zziVar.zzn();
        if (zzbvVarZzn2.zzo()) {
            z10 = false;
        } else {
            z10 = false;
        }
        zzbvVarZzn3 = zziVar.zzn();
        if (zzbvVarZzn3.zzo()) {
            int iZzd4 = zziVar.zzd();
            zziVar.zzh();
            zziVar.zzv();
            z11 = false;
            r12 = 0;
            int iZzk2 = zzbvVarZzn3.zzk(iZzd4, 0, false);
            i10 = -1;
            if (iZzk2 != -1) {
            }
            zzbvVarZzn4 = zziVar.zzn();
            if (zzbvVarZzn4.zzo()) {
                z13 = false;
            } else {
                iZzd = zziVar.zzd();
                zziVar.zzh();
                zziVar.zzv();
                if (zzbvVarZzn4.zzj(iZzd, r12, r12) != i10) {
                    z13 = true;
                } else {
                    z13 = false;
                }
            }
            zzbvVarZzn5 = zziVar.zzn();
            if (!zzbvVarZzn5.zzo()) {
                j4 = 0;
                if (zzbvVarZzn5.zze(zziVar.zzd(), zziVar.zza, 0L).zzb()) {
                }
                zzbvVarZzn6 = zziVar.zzn();
                if (zzbvVarZzn6.zzo()) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                zZzo = zzbpVar2.zzn().zzo();
                zzbk zzbkVar5 = new zzbk();
                zzbkVar5.zzb(zzblVar3);
                boolean z29 = !zZzw2;
                zzbkVar5.zzd(4, z29);
                if (z10) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                zzbkVar5.zzd(5, z15);
                if (z12) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                zzbkVar5.zzd(6, z16);
                if (zZzo) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                zzbkVar5.zzd(7, z17);
                if (z13) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                zzbkVar5.zzd(8, z18);
                if (zZzo) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                zzbkVar5.zzd(9, z19);
                zzbkVar5.zzd(10, z29);
                if (z10) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                zzbkVar5.zzd(11, z20);
                if (z10) {
                    i11 = 12;
                    z21 = false;
                } else {
                    i11 = 12;
                    z21 = false;
                }
                zzbkVar5.zzd(i11, z21);
                zzblVarZze = zzbkVar5.zze();
                this.zzD = zzblVarZze;
                if (!zzblVarZze.equals(zzblVar)) {
                    this.zzl.zzd(13, new zzdp() { // from class: com.google.android.gms.internal.ads.zzje
                        @Override // com.google.android.gms.internal.ads.zzdp
                        public final void zza(Object obj9) {
                            this.zza.zzP((zzbm) obj9);
                        }
                    });
                }
                this.zzl.zzc();
            }
            j4 = 0;
            zzbvVarZzn6 = zziVar.zzn();
            if (zzbvVarZzn6.zzo()) {
                z14 = false;
            } else {
                z14 = false;
            }
            zZzo = zzbpVar2.zzn().zzo();
            zzbk zzbkVar6 = new zzbk();
            zzbkVar6.zzb(zzblVar3);
            boolean z210 = !zZzw2;
            zzbkVar6.zzd(4, z210);
            if (z10) {
                z15 = false;
            } else {
                z15 = false;
            }
            zzbkVar6.zzd(5, z15);
            if (z12) {
                z16 = false;
            } else {
                z16 = false;
            }
            zzbkVar6.zzd(6, z16);
            if (zZzo) {
                z17 = false;
            } else {
                z17 = false;
            }
            zzbkVar6.zzd(7, z17);
            if (z13) {
                z18 = false;
            } else {
                z18 = false;
            }
            zzbkVar6.zzd(8, z18);
            if (zZzo) {
                z19 = false;
            } else {
                z19 = false;
            }
            zzbkVar6.zzd(9, z19);
            zzbkVar6.zzd(10, z210);
            if (z10) {
                z20 = false;
            } else {
                z20 = false;
            }
            zzbkVar6.zzd(11, z20);
            if (z10) {
                i11 = 12;
                z21 = false;
            } else {
                i11 = 12;
                z21 = false;
            }
            zzbkVar6.zzd(i11, z21);
            zzblVarZze = zzbkVar6.zze();
            this.zzD = zzblVarZze;
            if (!zzblVarZze.equals(zzblVar)) {
                this.zzl.zzd(13, new zzdp() { // from class: com.google.android.gms.internal.ads.zzje
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj9) {
                        this.zza.zzP((zzbm) obj9);
                    }
                });
            }
            this.zzl.zzc();
        }
        i10 = -1;
        z11 = false;
        r12 = z11;
        zzbvVarZzn4 = zziVar.zzn();
        if (zzbvVarZzn4.zzo()) {
            z13 = false;
        } else {
            iZzd = zziVar.zzd();
            zziVar.zzh();
            zziVar.zzv();
            if (zzbvVarZzn4.zzj(iZzd, r12, r12) != i10) {
                z13 = true;
            } else {
                z13 = false;
            }
        }
        zzbvVarZzn5 = zziVar.zzn();
        if (!zzbvVarZzn5.zzo()) {
            j4 = 0;
            if (zzbvVarZzn5.zze(zziVar.zzd(), zziVar.zza, 0L).zzb()) {
            }
            zzbvVarZzn6 = zziVar.zzn();
            if (zzbvVarZzn6.zzo()) {
                z14 = false;
            } else {
                z14 = false;
            }
            zZzo = zzbpVar2.zzn().zzo();
            zzbk zzbkVar7 = new zzbk();
            zzbkVar7.zzb(zzblVar3);
            boolean z211 = !zZzw2;
            zzbkVar7.zzd(4, z211);
            if (z10) {
                z15 = false;
            } else {
                z15 = false;
            }
            zzbkVar7.zzd(5, z15);
            if (z12) {
                z16 = false;
            } else {
                z16 = false;
            }
            zzbkVar7.zzd(6, z16);
            if (zZzo) {
                z17 = false;
            } else {
                z17 = false;
            }
            zzbkVar7.zzd(7, z17);
            if (z13) {
                z18 = false;
            } else {
                z18 = false;
            }
            zzbkVar7.zzd(8, z18);
            if (zZzo) {
                z19 = false;
            } else {
                z19 = false;
            }
            zzbkVar7.zzd(9, z19);
            zzbkVar7.zzd(10, z211);
            if (z10) {
                z20 = false;
            } else {
                z20 = false;
            }
            zzbkVar7.zzd(11, z20);
            if (z10) {
                i11 = 12;
                z21 = false;
            } else {
                i11 = 12;
                z21 = false;
            }
            zzbkVar7.zzd(i11, z21);
            zzblVarZze = zzbkVar7.zze();
            this.zzD = zzblVarZze;
            if (!zzblVarZze.equals(zzblVar)) {
                this.zzl.zzd(13, new zzdp() { // from class: com.google.android.gms.internal.ads.zzje
                    @Override // com.google.android.gms.internal.ads.zzdp
                    public final void zza(Object obj9) {
                        this.zza.zzP((zzbm) obj9);
                    }
                });
            }
            this.zzl.zzc();
        }
        j4 = 0;
        zzbvVarZzn6 = zziVar.zzn();
        if (zzbvVarZzn6.zzo()) {
            z14 = false;
        } else {
            z14 = false;
        }
        zZzo = zzbpVar2.zzn().zzo();
        zzbk zzbkVar8 = new zzbk();
        zzbkVar8.zzb(zzblVar3);
        boolean z212 = !zZzw2;
        zzbkVar8.zzd(4, z212);
        if (z10) {
            z15 = false;
        } else {
            z15 = false;
        }
        zzbkVar8.zzd(5, z15);
        if (z12) {
            z16 = false;
        } else {
            z16 = false;
        }
        zzbkVar8.zzd(6, z16);
        if (zZzo) {
            z17 = false;
        } else {
            z17 = false;
        }
        zzbkVar8.zzd(7, z17);
        if (z13) {
            z18 = false;
        } else {
            z18 = false;
        }
        zzbkVar8.zzd(8, z18);
        if (zZzo) {
            z19 = false;
        } else {
            z19 = false;
        }
        zzbkVar8.zzd(9, z19);
        zzbkVar8.zzd(10, z212);
        if (z10) {
            z20 = false;
        } else {
            z20 = false;
        }
        zzbkVar8.zzd(11, z20);
        if (z10) {
            i11 = 12;
            z21 = false;
        } else {
            i11 = 12;
            z21 = false;
        }
        zzbkVar8.zzd(i11, z21);
        zzblVarZze = zzbkVar8.zze();
        this.zzD = zzblVarZze;
        if (!zzblVarZze.equals(zzblVar)) {
            this.zzl.zzd(13, new zzdp() { // from class: com.google.android.gms.internal.ads.zzje
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj9) {
                    this.zza.zzP((zzbm) obj9);
                }
            });
        }
        this.zzl.zzc();
    }

    private final void zzah() {
        int iZzf = zzf();
        if (iZzf == 2 || iZzf == 3) {
            zzai();
            boolean z2 = this.zzR.zzp;
            zzu();
            zzu();
        }
    }

    private final void zzai() {
        this.zze.zzb();
        if (Thread.currentThread() != this.zzr.getThread()) {
            String str = String.format(Locale.US, "Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), this.zzr.getThread().getName());
            if (this.zzN) {
                throw new IllegalStateException(str);
            }
            zzdt.zzg("ExoPlayerImpl", str, this.zzO ? null : new IllegalStateException());
            this.zzO = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzir
    public final void zzA(zzlz zzlzVar) {
        zzai();
        this.zzq.zzR(zzlzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzir
    public final void zzB(zzut zzutVar) {
        zzai();
        List listSingletonList = Collections.singletonList(zzutVar);
        zzai();
        zzai();
        zzR(this.zzR);
        zzk();
        this.zzy++;
        boolean z2 = false;
        if (!this.zzo.isEmpty()) {
            int size = this.zzo.size();
            for (int i3 = size - 1; i3 >= 0; i3--) {
                this.zzo.remove(i3);
            }
            this.zzV = this.zzV.zzh(0, size);
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < listSingletonList.size(); i4++) {
            zzld zzldVar = new zzld((zzut) listSingletonList.get(i4), this.zzp);
            arrayList.add(zzldVar);
            this.zzo.add(i4, new zzjt(zzldVar.zzb, zzldVar.zza));
        }
        this.zzV = this.zzV.zzg(0, arrayList.size());
        zzll zzllVar = new zzll(this.zzo, this.zzV);
        if (!zzllVar.zzo() && zzllVar.zzc() < 0) {
            throw new zzah(zzllVar, -1, C16907C.TIME_UNSET);
        }
        int iZzg = zzllVar.zzg(false);
        zzlg zzlgVarZzY = zzY(this.zzR, zzllVar, zzX(zzllVar, iZzg, C16907C.TIME_UNSET));
        int i5 = zzlgVarZzY.zze;
        if (iZzg != -1 && i5 != 1) {
            i5 = 4;
            if (!zzllVar.zzo() && iZzg < zzllVar.zzc()) {
                i5 = 2;
            }
        }
        zzlg zzlgVarZze = zzlgVarZzY.zze(i5);
        this.zzk.zzq(arrayList, iZzg, zzen.zzs(C16907C.TIME_UNSET), this.zzV);
        if (!this.zzR.zzb.zza.equals(zzlgVarZze.zzb.zza) && !this.zzR.zza.zzo()) {
            z2 = true;
        }
        zzag(zzlgVarZze, 0, z2, 4, zzU(zzlgVarZze), -1, false);
    }

    @Nullable
    public final zzig zzE() {
        zzai();
        return this.zzR.zzf;
    }

    final /* synthetic */ void zzN(zzke zzkeVar) {
        long j3;
        int i3 = this.zzy - zzkeVar.zzb;
        this.zzy = i3;
        boolean z2 = true;
        if (zzkeVar.zzc) {
            this.zzz = zzkeVar.zzd;
            this.zzA = true;
        }
        if (i3 == 0) {
            zzbv zzbvVar = zzkeVar.zza.zza;
            if (!this.zzR.zza.zzo() && zzbvVar.zzo()) {
                this.zzS = -1;
                this.zzT = 0L;
            }
            if (!zzbvVar.zzo()) {
                List listZzw = ((zzll) zzbvVar).zzw();
                zzdb.zzf(listZzw.size() == this.zzo.size());
                for (int i4 = 0; i4 < listZzw.size(); i4++) {
                    ((zzjt) this.zzo.get(i4)).zzc((zzbv) listZzw.get(i4));
                }
            }
            boolean z3 = this.zzA;
            long j4 = C16907C.TIME_UNSET;
            if (z3) {
                if (zzkeVar.zza.zzb.equals(this.zzR.zzb) && zzkeVar.zza.zzd == this.zzR.zzs) {
                    z2 = false;
                }
                if (z2) {
                    if (zzbvVar.zzo() || zzkeVar.zza.zzb.zzb()) {
                        j3 = zzkeVar.zza.zzd;
                    } else {
                        zzlg zzlgVar = zzkeVar.zza;
                        zzur zzurVar = zzlgVar.zzb;
                        j3 = zzlgVar.zzd;
                        zzW(zzbvVar, zzurVar, j3);
                    }
                    j4 = j3;
                }
            } else {
                z2 = false;
            }
            this.zzA = false;
            zzag(zzkeVar.zza, 1, z2, this.zzz, j4, -1, false);
        }
    }

    final /* synthetic */ void zzO(final zzke zzkeVar) {
        this.zzj.zzh(new Runnable() { // from class: com.google.android.gms.internal.ads.zzja
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzN(zzkeVar);
            }
        });
    }

    final /* synthetic */ void zzP(zzbm zzbmVar) {
        zzbmVar.zza(this.zzD);
    }

    @Override // com.google.android.gms.internal.ads.zzi
    public final void zza(int i3, long j3, int i4, boolean z2) {
        zzai();
        if (i3 == -1) {
            return;
        }
        zzdb.zzd(i3 >= 0);
        zzbv zzbvVar = this.zzR.zza;
        if (zzbvVar.zzo() || i3 < zzbvVar.zzc()) {
            this.zzq.zzu();
            this.zzy++;
            if (zzw()) {
                zzdt.zzf("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                zzke zzkeVar = new zzke(this.zzR);
                zzkeVar.zza(1);
                this.zzU.zza.zzO(zzkeVar);
                return;
            }
            zzlg zzlgVarZze = this.zzR;
            int i5 = zzlgVarZze.zze;
            if (i5 == 3 || (i5 == 4 && !zzbvVar.zzo())) {
                zzlgVarZze = this.zzR.zze(2);
            }
            int iZzd = zzd();
            zzlg zzlgVarZzY = zzY(zzlgVarZze, zzbvVar, zzX(zzbvVar, i3, j3));
            this.zzk.zzl(zzbvVar, i3, zzen.zzs(j3));
            zzag(zzlgVarZzY, 0, true, 1, zzU(zzlgVarZzY), iZzd, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final int zzb() {
        zzai();
        if (zzw()) {
            return this.zzR.zzb.zzb;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final int zzc() {
        zzai();
        if (zzw()) {
            return this.zzR.zzb.zzc;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final int zzd() {
        zzai();
        int iZzR = zzR(this.zzR);
        if (iZzR == -1) {
            return 0;
        }
        return iZzR;
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final int zze() {
        zzai();
        if (this.zzR.zza.zzo()) {
            return 0;
        }
        zzlg zzlgVar = this.zzR;
        return zzlgVar.zza.zza(zzlgVar.zzb.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final int zzf() {
        zzai();
        return this.zzR.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final int zzg() {
        zzai();
        return this.zzR.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final int zzh() {
        zzai();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final long zzi() {
        zzai();
        if (zzw()) {
            zzlg zzlgVar = this.zzR;
            return zzlgVar.zzk.equals(zzlgVar.zzb) ? zzen.zzv(this.zzR.zzq) : zzl();
        }
        zzai();
        if (this.zzR.zza.zzo()) {
            return this.zzT;
        }
        zzlg zzlgVar2 = this.zzR;
        long j3 = 0;
        if (zzlgVar2.zzk.zzd != zzlgVar2.zzb.zzd) {
            return zzen.zzv(zzlgVar2.zza.zze(zzd(), this.zza, 0L).zzm);
        }
        long j4 = zzlgVar2.zzq;
        if (this.zzR.zzk.zzb()) {
            zzlg zzlgVar3 = this.zzR;
            zzlgVar3.zza.zzn(zzlgVar3.zzk.zza, this.zzn).zzg(this.zzR.zzk.zzb);
        } else {
            j3 = j4;
        }
        zzlg zzlgVar4 = this.zzR;
        zzW(zzlgVar4.zza, zzlgVar4.zzk, j3);
        return zzen.zzv(j3);
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final long zzj() {
        zzai();
        return zzT(this.zzR);
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final long zzk() {
        zzai();
        return zzen.zzv(zzU(this.zzR));
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final long zzl() {
        zzai();
        if (!zzw()) {
            zzbv zzbvVarZzn = zzn();
            return zzbvVarZzn.zzo() ? C16907C.TIME_UNSET : zzen.zzv(zzbvVarZzn.zze(zzd(), this.zza, 0L).zzm);
        }
        zzlg zzlgVar = this.zzR;
        zzur zzurVar = zzlgVar.zzb;
        zzlgVar.zza.zzn(zzurVar.zza, this.zzn);
        return zzen.zzv(this.zzn.zzf(zzurVar.zzb, zzurVar.zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final long zzm() {
        zzai();
        return zzen.zzv(this.zzR.zzr);
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final zzbv zzn() {
        zzai();
        return this.zzR.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final zzcd zzo() {
        zzai();
        return this.zzR.zzi.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final void zzp() {
        zzai();
        zzhv zzhvVar = this.zzw;
        boolean zZzu = zzu();
        zzhvVar.zzb(zZzu, 2);
        zzaf(zZzu, 1, zzS(1));
        zzlg zzlgVar = this.zzR;
        if (zzlgVar.zze != 1) {
            return;
        }
        zzlg zzlgVarZzd = zzlgVar.zzd(null);
        zzlg zzlgVarZze = zzlgVarZzd.zze(true == zzlgVarZzd.zza.zzo() ? 4 : 2);
        this.zzy++;
        this.zzk.zzk();
        zzag(zzlgVarZze, 1, false, 5, C16907C.TIME_UNSET, -1, false);
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final void zzq(boolean z2) {
        zzai();
        this.zzw.zzb(z2, zzf());
        zzaf(z2, 1, zzS(1));
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final void zzr(@Nullable Surface surface) {
        zzai();
        zzad(surface);
        int i3 = surface == null ? 0 : -1;
        zzaa(i3, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final void zzs(float f3) {
        zzai();
        final float fMax = Math.max(0.0f, Math.min(f3, 1.0f));
        if (this.zzL == fMax) {
            return;
        }
        this.zzL = fMax;
        zzac();
        zzds zzdsVar = this.zzl;
        zzdsVar.zzd(22, new zzdp() { // from class: com.google.android.gms.internal.ads.zzix
            @Override // com.google.android.gms.internal.ads.zzdp
            public final void zza(Object obj) {
                int i3 = zzjv.zzd;
                ((zzbm) obj).zzs(fMax);
            }
        });
        zzdsVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final void zzt() {
        zzai();
        this.zzw.zzb(zzu(), 1);
        zzae(null);
        int i3 = zzcu.zza;
        zzfzo zzfzoVarZzn = zzfzo.zzn();
        long j3 = this.zzR.zzs;
        zzfzo.zzl(zzfzoVarZzn);
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final boolean zzu() {
        zzai();
        return this.zzR.zzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final boolean zzv() {
        zzai();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzbp
    public final boolean zzw() {
        zzai();
        return this.zzR.zzb.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzir
    public final int zzx() {
        zzai();
        int length = this.zzh.length;
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzir
    public final void zzy(zzlz zzlzVar) {
        this.zzq.zzt(zzlzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzir
    public final void zzz() {
        zzdt.zze("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.5.0-alpha01] [" + zzen.zze + "] [" + zzax.zza() + C14170v8.i.f104248e);
        zzai();
        this.zzw.zzd();
        if (!this.zzk.zzp()) {
            zzds zzdsVar = this.zzl;
            zzdsVar.zzd(10, new zzdp() { // from class: com.google.android.gms.internal.ads.zziz
                @Override // com.google.android.gms.internal.ads.zzdp
                public final void zza(Object obj) {
                    ((zzbm) obj).zzj(zzig.zzd(new zzki(1), 1003));
                }
            });
            zzdsVar.zzc();
        }
        this.zzl.zze();
        this.zzj.zze(null);
        this.zzs.zzg(this.zzq);
        zzlg zzlgVar = this.zzR;
        boolean z2 = zzlgVar.zzp;
        zzlg zzlgVarZze = zzlgVar.zze(1);
        this.zzR = zzlgVarZze;
        zzlg zzlgVarZza = zzlgVarZze.zza(zzlgVarZze.zzb);
        this.zzR = zzlgVarZza;
        zzlgVarZza.zzq = zzlgVarZza.zzs;
        this.zzR.zzr = 0L;
        this.zzq.zzQ();
        this.zzi.zzj();
        Surface surface = this.zzG;
        if (surface != null) {
            surface.release();
            this.zzG = null;
        }
        int i3 = zzcu.zza;
    }
}
