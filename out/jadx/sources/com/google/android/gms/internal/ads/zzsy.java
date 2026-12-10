package com.google.android.gms.internal.ads;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Trace;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.games.GamesStatusCodes;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.data.model.exception.GatewayException;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes11.dex */
public abstract class zzsy extends zzhw {
    private static final byte[] zzb = {0, 0, 1, 103, 66, -64, Ascii.f52493VT, -38, 37, -112, 0, 0, 1, 104, -50, Ascii.f52489SI, 19, 32, 0, 0, 1, 101, -120, -124, Ascii.f52480CR, -50, 113, Ascii.CAN, -96, 0, 47, -65, Ascii.f52483FS, 49, -61, 39, 93, 120};
    private int zzA;
    private boolean zzB;
    private boolean zzC;
    private boolean zzD;
    private boolean zzE;
    private boolean zzF;
    private boolean zzG;
    private long zzH;
    private int zzI;
    private int zzJ;

    @Nullable
    private ByteBuffer zzK;
    private boolean zzL;
    private boolean zzM;
    private boolean zzN;
    private boolean zzO;
    private boolean zzP;
    private boolean zzQ;
    private int zzR;
    private int zzS;
    private int zzT;
    private boolean zzU;
    private boolean zzV;
    private boolean zzW;
    private long zzX;
    private long zzY;
    private boolean zzZ;
    protected zzhx zza;
    private boolean zzaa;
    private boolean zzab;
    private zzsw zzac;
    private long zzad;
    private boolean zzae;

    @Nullable
    private zzrq zzaf;

    @Nullable
    private zzrq zzag;
    private final zzsl zzc;
    private final zzta zzd;
    private final float zze;
    private final zzhm zzf;
    private final zzhm zzg;
    private final zzhm zzh;
    private final zzse zzi;
    private final MediaCodec.BufferInfo zzj;
    private final ArrayDeque zzk;
    private final zzrd zzl;

    @Nullable
    private zzad zzm;

    @Nullable
    private zzad zzn;

    @Nullable
    private zzlm zzo;

    @Nullable
    private MediaCrypto zzp;
    private float zzq;
    private float zzr;

    @Nullable
    private zzsn zzs;

    @Nullable
    private zzad zzt;

    @Nullable
    private MediaFormat zzu;
    private boolean zzv;
    private float zzw;

    @Nullable
    private ArrayDeque zzx;

    @Nullable
    private zzsu zzy;

    @Nullable
    private zzsq zzz;

    public zzsy(int i3, zzsl zzslVar, zzta zztaVar, boolean z2, float f3) {
        super(i3);
        this.zzc = zzslVar;
        this.zzd = zztaVar;
        this.zze = f3;
        this.zzf = new zzhm(0, 0);
        this.zzg = new zzhm(0, 0);
        this.zzh = new zzhm(2, 0);
        zzse zzseVar = new zzse();
        this.zzi = zzseVar;
        this.zzj = new MediaCodec.BufferInfo();
        this.zzq = 1.0f;
        this.zzr = 1.0f;
        this.zzk = new ArrayDeque();
        this.zzac = zzsw.zza;
        zzseVar.zzj(0);
        zzseVar.zzc.order(ByteOrder.nativeOrder());
        this.zzl = new zzrd();
        this.zzw = -1.0f;
        this.zzA = 0;
        this.zzR = 0;
        this.zzI = -1;
        this.zzJ = -1;
        this.zzH = C16907C.TIME_UNSET;
        this.zzX = C16907C.TIME_UNSET;
        this.zzY = C16907C.TIME_UNSET;
        this.zzad = C16907C.TIME_UNSET;
        this.zzS = 0;
        this.zzT = 0;
        this.zza = new zzhx();
    }

    protected static boolean zzaP(zzad zzadVar) {
        return zzadVar.zzJ == 0;
    }

    private final void zzaQ() {
        this.zzJ = -1;
        this.zzK = null;
    }

    private final void zzaR(zzsw zzswVar) {
        this.zzac = zzswVar;
        if (zzswVar.zzd != C16907C.TIME_UNSET) {
            this.zzae = true;
        }
    }

    @RequiresApi
    private final void zzaS() throws zzig {
        zzrq zzrqVar = this.zzag;
        zzrqVar.getClass();
        this.zzaf = zzrqVar;
        this.zzS = 0;
        this.zzT = 0;
    }

    @TargetApi(23)
    private final boolean zzaT() throws zzig {
        if (this.zzU) {
            this.zzS = 1;
            if (this.zzC) {
                this.zzT = 3;
                return false;
            }
            this.zzT = 2;
        } else {
            zzaS();
        }
        return true;
    }

    private final boolean zzaU() {
        return this.zzJ >= 0;
    }

    private final boolean zzaV(long j3, long j4) {
        if (j4 >= j3) {
            return false;
        }
        zzad zzadVar = this.zzn;
        return (zzadVar != null && Objects.equals(zzadVar.zzo, MimeTypes.AUDIO_OPUS) && zzadm.zzf(j3, j4)) ? false : true;
    }

    private final boolean zzaW(int i3) throws zzig {
        zzhm zzhmVar = this.zzf;
        zzkj zzkjVarZzk = zzk();
        zzhmVar.zzb();
        int iZzcW = zzcW(zzkjVarZzk, this.zzf, i3 | 4);
        if (iZzcW == -5) {
            zzac(zzkjVarZzk);
            return true;
        }
        if (iZzcW != -4 || !this.zzf.zzf()) {
            return false;
        }
        this.zzZ = true;
        zzai();
        return false;
    }

    private final boolean zzaX(@Nullable zzad zzadVar) throws zzig {
        if (zzen.zza >= 23 && this.zzs != null && this.zzT != 3 && zzcV() != 0) {
            float f3 = this.zzr;
            zzadVar.getClass();
            float fZzZ = zzZ(f3, zzadVar, zzT());
            float f4 = this.zzw;
            if (f4 != fZzZ) {
                if (fZzZ == -1.0f) {
                    zzae();
                    return false;
                }
                if (f4 != -1.0f || fZzZ > this.zze) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", fZzZ);
                    zzsn zzsnVar = this.zzs;
                    zzsnVar.getClass();
                    zzsnVar.zzq(bundle);
                    this.zzw = fZzZ;
                }
            }
        }
        return true;
    }

    private final void zzad() {
        this.zzP = false;
        this.zzi.zzb();
        this.zzh.zzb();
        this.zzO = false;
        this.zzN = false;
        this.zzl.zzb();
    }

    private final void zzae() throws zzig {
        if (this.zzU) {
            this.zzS = 1;
            this.zzT = 3;
        } else {
            zzaG();
            zzaC();
        }
    }

    private final void zzah() {
        try {
            zzsn zzsnVar = this.zzs;
            zzdb.zzb(zzsnVar);
            zzsnVar.zzj();
        } finally {
            zzaH();
        }
    }

    @TargetApi(23)
    private final void zzai() throws zzig {
        int i3 = this.zzT;
        if (i3 == 1) {
            zzah();
            return;
        }
        if (i3 == 2) {
            zzah();
            zzaS();
        } else if (i3 != 3) {
            this.zzaa = true;
            zzaq();
        } else {
            zzaG();
            zzaC();
        }
    }

    private final void zzao() {
        this.zzI = -1;
        this.zzg.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    protected void zzC() {
        try {
            zzad();
            zzaG();
        } finally {
            this.zzag = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (r5 >= r1) goto L14;
     */
    @Override // com.google.android.gms.internal.ads.zzhw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void zzF(zzad[] zzadVarArr, long j3, long j4, zzur zzurVar) throws zzig {
        if (this.zzac.zzd == C16907C.TIME_UNSET) {
            zzaR(new zzsw(C16907C.TIME_UNSET, j3, j4));
            return;
        }
        if (this.zzk.isEmpty()) {
            long j5 = this.zzX;
            if (j5 != C16907C.TIME_UNSET) {
                long j6 = this.zzad;
                if (j6 != C16907C.TIME_UNSET) {
                }
            }
            zzaR(new zzsw(C16907C.TIME_UNSET, j3, j4));
            if (this.zzac.zzd != C16907C.TIME_UNSET) {
                zzap();
                return;
            }
            return;
        }
        this.zzk.add(new zzsw(this.zzX, j3, j4));
    }

    @Override // com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzln
    public void zzM(float f3, float f4) throws zzig {
        this.zzq = f3;
        this.zzr = f4;
        zzaX(this.zzt);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019a A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x01af A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01b5 A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c5 A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01f3 A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x0383 A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, TRY_LEAVE, TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x03df A[Catch: CryptoException -> 0x05c8, IllegalStateException -> 0x05cc, TryCatch #7 {CryptoException -> 0x05c8, blocks: (B:249:0x03db, B:251:0x03df, B:253:0x03e4, B:256:0x03ec, B:261:0x0405, B:271:0x0428), top: B:420:0x03db }] */
    /* JADX WARN: Code duplicated, block: B:389:0x0608  */
    /* JADX WARN: Code duplicated, block: B:391:0x060f  */
    /* JADX WARN: Code duplicated, block: B:395:0x0622  */
    /* JADX WARN: Code duplicated, block: B:398:0x062d  */
    /* JADX WARN: Code duplicated, block: B:400:0x0630  */
    /* JADX WARN: Code duplicated, block: B:403:0x063f  */
    /* JADX WARN: Code duplicated, block: B:404:0x0642  */
    /* JADX WARN: Code duplicated, block: B:407:0x064b A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:463:0x03e8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:500:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:506:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:507:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:508:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:509:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:510:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:? A[LOOP:4: B:66:0x00f2->B:511:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0100  */
    /* JADX WARN: Code duplicated, block: B:72:0x0109 A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, EDGE_INSN: B:72:0x0109->B:118:0x01eb BREAK  A[LOOP:4: B:66:0x00f2->B:511:?], TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x010f A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x011f A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0137 A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x013f A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, TRY_ENTER, TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0143 A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0169 A[Catch: IllegalStateException -> 0x000c, CryptoException -> 0x0013, TryCatch #21 {IllegalStateException -> 0x000c, blocks: (B:5:0x0008, B:16:0x001e, B:26:0x0041, B:32:0x007c, B:44:0x00a4, B:128:0x0208, B:51:0x00ba, B:57:0x00c6, B:59:0x00ca, B:61:0x00d2, B:65:0x00e3, B:66:0x00f2, B:70:0x0103, B:72:0x0109, B:118:0x01eb, B:120:0x01f3, B:121:0x01f6, B:123:0x01fe, B:125:0x0202, B:73:0x010f, B:75:0x0117, B:76:0x011f, B:78:0x012f, B:81:0x0139, B:84:0x013f, B:86:0x0143, B:88:0x014d, B:90:0x0157, B:92:0x0169, B:93:0x0177, B:94:0x0178, B:95:0x0180, B:96:0x0181, B:98:0x018a, B:100:0x0192, B:102:0x019a, B:103:0x01a1, B:105:0x01af, B:107:0x01b5, B:108:0x01bb, B:109:0x01bc, B:114:0x01db, B:116:0x01e5, B:112:0x01c5, B:80:0x0137, B:117:0x01e8, B:39:0x009d, B:140:0x0232, B:142:0x0236, B:155:0x025b, B:157:0x0261, B:159:0x0269, B:161:0x0273, B:163:0x027b, B:164:0x027e, B:165:0x0283, B:166:0x0284, B:169:0x0289, B:171:0x028d, B:173:0x0291, B:174:0x0295, B:176:0x0299, B:177:0x029f, B:179:0x02a5, B:181:0x02ab, B:182:0x02af, B:184:0x02b9, B:185:0x02cc, B:189:0x02db, B:191:0x02e8, B:195:0x02f3, B:197:0x0305, B:199:0x0309, B:201:0x030d, B:203:0x0319, B:208:0x0324, B:210:0x0328, B:211:0x0332, B:204:0x031c, B:206:0x0320, B:146:0x0241, B:148:0x0248, B:151:0x0250, B:214:0x0337, B:228:0x037f, B:230:0x0383), top: B:433:0x0006 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [android.media.MediaFormat, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.google.android.gms.internal.ads.zzsy] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11, types: [com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzsy] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v15, types: [com.google.android.gms.internal.ads.zzsy] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9, types: [com.google.android.gms.internal.ads.zzsy] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v109 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v111 */
    /* JADX WARN: Type inference failed for: r1v112 */
    /* JADX WARN: Type inference failed for: r1v113 */
    /* JADX WARN: Type inference failed for: r1v114 */
    /* JADX WARN: Type inference failed for: r1v115 */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v117 */
    /* JADX WARN: Type inference failed for: r1v118 */
    /* JADX WARN: Type inference failed for: r1v119 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v120 */
    /* JADX WARN: Type inference failed for: r1v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v45, types: [com.google.android.gms.internal.ads.zzsy] */
    /* JADX WARN: Type inference failed for: r1v47, types: [com.google.android.gms.internal.ads.zzsy] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzsy] */
    /* JADX WARN: Type inference failed for: r1v60, types: [com.google.android.gms.internal.ads.zzsy] */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v68 */
    /* JADX WARN: Type inference failed for: r1v69 */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzsy] */
    /* JADX WARN: Type inference failed for: r1v70, types: [com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzsy] */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v42, types: [java.util.List] */
    @Override // com.google.android.gms.internal.ads.zzln
    public void zzV(long j3, long j4) throws zzig {
        ?? r2;
        char c3;
        boolean z2;
        ?? r3;
        MediaCodec.CryptoException cryptoException;
        IllegalStateException illegalStateException;
        ?? r4;
        ?? r5;
        boolean z3;
        boolean z4;
        zzsp zzspVarZzaA;
        int i3;
        StackTraceElement[] stackTrace;
        ?? r6;
        ?? r7;
        ?? r14;
        ?? r8;
        ?? r12;
        zzkj zzkjVarZzk;
        int iZzcW;
        zzse zzseVar;
        zzhm zzhmVar;
        long jMax;
        zzad zzadVar;
        zzse zzseVar2;
        long jZzf;
        zzhm zzhmVar2;
        long jZzf2;
        zzhm zzhmVar3;
        zzrd zzrdVar;
        zzad zzadVar2;
        zzad zzadVar3;
        int iZza;
        zzad zzadVar4;
        Throwable th;
        boolean zZzar;
        zzsy zzsyVar;
        boolean z5;
        zzsn zzsnVar;
        ?? r15;
        int iZzb;
        ?? r16 = this;
        boolean z6 = true;
        try {
            try {
                try {
                    if (r16.zzaa) {
                        zzaq();
                        return;
                    }
                    int i4 = 2;
                    if (r16.zzm == null && !r16.zzaW(2)) {
                        return;
                    }
                    zzaC();
                    r2 = r16.zzN;
                    ?? r10 = 0;
                    try {
                        try {
                            if (r2 != 0) {
                                try {
                                    try {
                                        Trace.beginSection("bypassRender");
                                        ?? r17 = r16;
                                        while (true) {
                                            zzdb.zzf(r17.zzaa ^ z6);
                                            zzse zzseVar3 = r17.zzi;
                                            if (zzseVar3.zzq()) {
                                                ByteBuffer byteBuffer = zzseVar3.zzc;
                                                int i5 = r17.zzJ;
                                                int iZzm = zzseVar3.zzm();
                                                long j5 = zzseVar3.zze;
                                                boolean zZzaV = r17.zzaV(zzf(), zzseVar3.zzn());
                                                boolean zZzf = r17.zzi.zzf();
                                                zzad zzadVar5 = r17.zzn;
                                                if (zzadVar5 == null) {
                                                    throw r10;
                                                }
                                                if (!zzar(j3, j4, null, byteBuffer, i5, 0, iZzm, j5, zZzaV, zZzf, zzadVar5)) {
                                                    r16 = this;
                                                    break;
                                                }
                                                zzsy zzsyVar2 = this;
                                                zzsyVar2.zzaD(zzsyVar2.zzi.zzn());
                                                zzsyVar2.zzi.zzb();
                                                r14 = 0;
                                                r16 = zzsyVar2;
                                            } else {
                                                r14 = r10;
                                                r16 = r17;
                                            }
                                            try {
                                                if (r16.zzZ) {
                                                    r16.zzaa = true;
                                                    break;
                                                }
                                                z6 = true;
                                                if (r16.zzO) {
                                                    zzdb.zzf(r16.zzi.zzp(r16.zzh));
                                                    r12 = 0;
                                                    r16.zzO = false;
                                                } else {
                                                    r12 = 0;
                                                }
                                                if (r16.zzP) {
                                                    if (!r16.zzi.zzq()) {
                                                        zzad();
                                                        r16.zzP = r12;
                                                        zzaC();
                                                        if (!r16.zzN) {
                                                            break;
                                                        }
                                                        zzdb.zzf(!r16.zzZ);
                                                        zzkjVarZzk = zzk();
                                                        r16.zzh.zzb();
                                                        while (true) {
                                                            r16.zzh.zzb();
                                                            iZzcW = r16.zzcW(zzkjVarZzk, r16.zzh, r12);
                                                            if (iZzcW != -5) {
                                                                r16.zzac(zzkjVarZzk);
                                                                break;
                                                            }
                                                            if (iZzcW != -4) {
                                                                if (zzQ()) {
                                                                    break;
                                                                }
                                                                r16.zzY = r16.zzX;
                                                                break;
                                                            }
                                                            zzhmVar = r16.zzh;
                                                            if (zzhmVar.zzf()) {
                                                                r16.zzZ = true;
                                                                r16.zzY = r16.zzX;
                                                                break;
                                                            }
                                                            jMax = Math.max(r16.zzX, zzhmVar.zze);
                                                            r16.zzX = jMax;
                                                            if (zzQ()) {
                                                                r16.zzY = jMax;
                                                            } else {
                                                                r16.zzY = jMax;
                                                            }
                                                            if (r16.zzab) {
                                                                zzadVar3 = r16.zzm;
                                                                if (zzadVar3 != null) {
                                                                    throw r14;
                                                                }
                                                                r16.zzn = zzadVar3;
                                                                if (Objects.equals(zzadVar3.zzo, MimeTypes.AUDIO_OPUS)) {
                                                                    iZza = zzadm.zza((byte[]) r16.zzn.zzr.get(r12));
                                                                    zzadVar4 = r16.zzn;
                                                                    if (zzadVar4 != null) {
                                                                        throw r14;
                                                                    }
                                                                    zzab zzabVarZzb = zzadVar4.zzb();
                                                                    zzabVarZzb.zzG(iZza);
                                                                    r16.zzn = zzabVarZzb.zzaf();
                                                                }
                                                                r16.zzan(r16.zzn, r14);
                                                                r16.zzab = r12;
                                                            }
                                                            r16.zzh.zzk();
                                                            zzadVar = r16.zzn;
                                                            if (zzadVar != null) {
                                                                zzhmVar2 = r16.zzh;
                                                                if (zzhmVar2.zze()) {
                                                                    zzhmVar2.zza = r16.zzn;
                                                                    r16.zzaj(zzhmVar2);
                                                                }
                                                                jZzf2 = zzf();
                                                                zzhmVar3 = r16.zzh;
                                                                if (zzadm.zzf(jZzf2, zzhmVar3.zze)) {
                                                                    zzrdVar = r16.zzl;
                                                                    zzadVar2 = r16.zzn;
                                                                    if (zzadVar2 != null) {
                                                                        throw r14;
                                                                    }
                                                                    zzrdVar.zza(zzhmVar3, zzadVar2.zzr);
                                                                }
                                                            }
                                                            zzseVar2 = r16.zzi;
                                                            if (!zzseVar2.zzq()) {
                                                                jZzf = zzf();
                                                                if (r16.zzaV(jZzf, zzseVar2.zzn()) == r16.zzaV(jZzf, r16.zzh.zze)) {
                                                                }
                                                                r16.zzO = true;
                                                                break;
                                                            }
                                                            if (!r16.zzi.zzp(r16.zzh)) {
                                                                r16.zzO = true;
                                                                break;
                                                            }
                                                        }
                                                        zzseVar = r16.zzi;
                                                        if (zzseVar.zzq()) {
                                                            zzseVar.zzk();
                                                        }
                                                        if (!r16.zzi.zzq()) {
                                                            break;
                                                            break;
                                                        }
                                                        continue;
                                                    } else {
                                                        continue;
                                                    }
                                                    r10 = r14;
                                                    r17 = r16;
                                                } else {
                                                    zzdb.zzf(!r16.zzZ);
                                                    zzkjVarZzk = zzk();
                                                    r16.zzh.zzb();
                                                    while (true) {
                                                        r16.zzh.zzb();
                                                        iZzcW = r16.zzcW(zzkjVarZzk, r16.zzh, r12);
                                                        if (iZzcW != -5) {
                                                            r16.zzac(zzkjVarZzk);
                                                            break;
                                                        }
                                                        if (iZzcW != -4) {
                                                            if (zzQ()) {
                                                                break;
                                                            }
                                                            r16.zzY = r16.zzX;
                                                            break;
                                                        }
                                                        zzhmVar = r16.zzh;
                                                        if (zzhmVar.zzf()) {
                                                            r16.zzZ = true;
                                                            r16.zzY = r16.zzX;
                                                            break;
                                                        }
                                                        jMax = Math.max(r16.zzX, zzhmVar.zze);
                                                        r16.zzX = jMax;
                                                        if (zzQ() || r16.zzg.zzh()) {
                                                            r16.zzY = jMax;
                                                        }
                                                        if (r16.zzab) {
                                                            zzadVar3 = r16.zzm;
                                                            if (zzadVar3 != null) {
                                                                throw r14;
                                                            }
                                                            r16.zzn = zzadVar3;
                                                            if (Objects.equals(zzadVar3.zzo, MimeTypes.AUDIO_OPUS) && !r16.zzn.zzr.isEmpty()) {
                                                                iZza = zzadm.zza((byte[]) r16.zzn.zzr.get(r12));
                                                                zzadVar4 = r16.zzn;
                                                                if (zzadVar4 != null) {
                                                                    throw r14;
                                                                }
                                                                zzab zzabVarZzb2 = zzadVar4.zzb();
                                                                zzabVarZzb2.zzG(iZza);
                                                                r16.zzn = zzabVarZzb2.zzaf();
                                                            }
                                                            r16.zzan(r16.zzn, r14);
                                                            r16.zzab = r12;
                                                        }
                                                        r16.zzh.zzk();
                                                        zzadVar = r16.zzn;
                                                        if (zzadVar != null && Objects.equals(zzadVar.zzo, MimeTypes.AUDIO_OPUS)) {
                                                            zzhmVar2 = r16.zzh;
                                                            if (zzhmVar2.zze()) {
                                                                zzhmVar2.zza = r16.zzn;
                                                                r16.zzaj(zzhmVar2);
                                                            }
                                                            jZzf2 = zzf();
                                                            zzhmVar3 = r16.zzh;
                                                            if (zzadm.zzf(jZzf2, zzhmVar3.zze)) {
                                                                zzrdVar = r16.zzl;
                                                                zzadVar2 = r16.zzn;
                                                                if (zzadVar2 != null) {
                                                                    throw r14;
                                                                }
                                                                zzrdVar.zza(zzhmVar3, zzadVar2.zzr);
                                                            }
                                                        }
                                                        zzseVar2 = r16.zzi;
                                                        if (!zzseVar2.zzq()) {
                                                            jZzf = zzf();
                                                            if (r16.zzaV(jZzf, zzseVar2.zzn()) == r16.zzaV(jZzf, r16.zzh.zze)) {
                                                            }
                                                            r16.zzO = true;
                                                            break;
                                                        }
                                                        if (!r16.zzi.zzp(r16.zzh)) {
                                                            r16.zzO = true;
                                                            break;
                                                        }
                                                    }
                                                    zzseVar = r16.zzi;
                                                    if (zzseVar.zzq()) {
                                                        zzseVar.zzk();
                                                    }
                                                    if (!r16.zzi.zzq() && !r16.zzZ && !r16.zzP) {
                                                        break;
                                                    }
                                                    r10 = r14;
                                                    r17 = r16;
                                                }
                                            } catch (IllegalStateException e3) {
                                                e = e3;
                                                illegalStateException = e;
                                                r7 = r16;
                                                c3 = 0;
                                                r5 = r7;
                                                z3 = illegalStateException instanceof MediaCodec.CodecException;
                                                if (!z3) {
                                                    stackTrace = illegalStateException.getStackTrace();
                                                    if (stackTrace.length <= 0 || !stackTrace[c3].getClassName().equals("android.media.MediaCodec")) {
                                                        throw illegalStateException;
                                                    }
                                                }
                                                r5.zzak(illegalStateException);
                                                if (z3 || !((MediaCodec.CodecException) illegalStateException).isRecoverable()) {
                                                    z4 = false;
                                                } else {
                                                    z4 = true;
                                                }
                                                if (z4) {
                                                    zzaG();
                                                }
                                                zzspVarZzaA = r5.zzaA(illegalStateException, r5.zzz);
                                                if (zzspVarZzaA.zzb == 1101) {
                                                    i3 = GamesStatusCodes.STATUS_SNAPSHOT_CONFLICT_MISSING;
                                                } else {
                                                    i3 = GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED;
                                                }
                                                throw r5.zzcY(zzspVarZzaA, r5.zzm, z4, i3);
                                            }
                                        }
                                        Trace.endSection();
                                        r8 = r16;
                                    } catch (IllegalStateException e4) {
                                        e = e4;
                                    }
                                } catch (MediaCodec.CryptoException e5) {
                                    e = e5;
                                    cryptoException = e;
                                    r6 = r16;
                                    z2 = false;
                                    r4 = r6;
                                    throw r4.zzcY(cryptoException, r4.zzm, z2, zzen.zzl(cryptoException.getErrorCode()));
                                }
                            } else {
                                Throwable th2 = null;
                                boolean z7 = false;
                                if (r16.zzs != null) {
                                    zzi().zzb();
                                    Trace.beginSection("drainAndFeed");
                                    while (true) {
                                        zzsn zzsnVar2 = r16.zzs;
                                        if (zzsnVar2 == null) {
                                            throw th2;
                                        }
                                        if (!zzaU()) {
                                            if (r16.zzD && r16.zzV) {
                                                try {
                                                    iZzb = zzsnVar2.zzb(r16.zzj);
                                                } catch (IllegalStateException unused) {
                                                    zzai();
                                                    if (r16.zzaa) {
                                                        zzaG();
                                                    }
                                                }
                                            } else {
                                                iZzb = zzsnVar2.zzb(r16.zzj);
                                            }
                                            if (iZzb < 0) {
                                                if (iZzb == -2) {
                                                    r16.zzW = z6;
                                                    zzsn zzsnVar3 = r16.zzs;
                                                    if (zzsnVar3 == null) {
                                                        throw th2;
                                                    }
                                                    MediaFormat mediaFormatZzc = zzsnVar3.zzc();
                                                    if (r16.zzA != 0 && mediaFormatZzc.getInteger("width") == 32 && mediaFormatZzc.getInteger("height") == 32) {
                                                        r16.zzF = z6;
                                                    } else {
                                                        r16.zzu = mediaFormatZzc;
                                                        r16.zzv = z6;
                                                    }
                                                } else {
                                                    if (r16.zzG && (r16.zzZ || r16.zzS == i4)) {
                                                        zzai();
                                                    }
                                                    th = th2;
                                                    r15 = r16;
                                                }
                                            } else if (r16.zzF) {
                                                r16.zzF = z7;
                                                zzsnVar2.zzo(iZzb, z7);
                                            } else {
                                                MediaCodec.BufferInfo bufferInfo = r16.zzj;
                                                if (bufferInfo.size != 0 || (bufferInfo.flags & 4) == 0) {
                                                    r16.zzJ = iZzb;
                                                    ByteBuffer byteBufferZzg = zzsnVar2.zzg(iZzb);
                                                    r16.zzK = byteBufferZzg;
                                                    if (byteBufferZzg != null) {
                                                        byteBufferZzg.position(r16.zzj.offset);
                                                        ByteBuffer byteBuffer2 = r16.zzK;
                                                        MediaCodec.BufferInfo bufferInfo2 = r16.zzj;
                                                        byteBuffer2.limit(bufferInfo2.offset + bufferInfo2.size);
                                                    }
                                                    r16.zzL = r16.zzj.presentationTimeUs < zzf();
                                                    long j6 = r16.zzY;
                                                    r16.zzM = j6 != C16907C.TIME_UNSET && j6 <= r16.zzj.presentationTimeUs;
                                                    zzad zzadVar6 = (zzad) r16.zzac.zze.zzc(r16.zzj.presentationTimeUs);
                                                    if (zzadVar6 == null && r16.zzae && r16.zzu != null) {
                                                        zzadVar6 = (zzad) r16.zzac.zze.zzb();
                                                    }
                                                    if (zzadVar6 != null) {
                                                        r16.zzn = zzadVar6;
                                                    } else if (r16.zzv && r16.zzn != null) {
                                                    }
                                                    zzad zzadVar7 = r16.zzn;
                                                    if (zzadVar7 == null) {
                                                        throw th2;
                                                    }
                                                    r16.zzan(zzadVar7, r16.zzu);
                                                    r16.zzv = z7;
                                                    r16.zzae = z7;
                                                } else {
                                                    zzai();
                                                    th = th2;
                                                    r15 = r16;
                                                }
                                            }
                                            r2 = r15;
                                            while (true) {
                                                try {
                                                    try {
                                                        zzsnVar = r2.zzs;
                                                        if (zzsnVar == null && r2.zzS != 2 && !r2.zzZ) {
                                                            if (r2.zzI < 0) {
                                                                int iZza2 = zzsnVar.zza();
                                                                r2.zzI = iZza2;
                                                                if (iZza2 >= 0) {
                                                                    r2.zzg.zzc = zzsnVar.zzf(iZza2);
                                                                    r2.zzg.zzb();
                                                                }
                                                            }
                                                            if (r2.zzS == 1) {
                                                                try {
                                                                    if (!r2.zzG) {
                                                                        r2.zzV = true;
                                                                        zzsnVar.zzk(r2.zzI, 0, 0, 0L, 4);
                                                                        zzao();
                                                                    }
                                                                    r2.zzS = 2;
                                                                    break;
                                                                } catch (IllegalStateException e6) {
                                                                    illegalStateException = e6;
                                                                    c3 = 0;
                                                                    r5 = r2;
                                                                    z3 = illegalStateException instanceof MediaCodec.CodecException;
                                                                    if (!z3) {
                                                                        stackTrace = illegalStateException.getStackTrace();
                                                                        if (stackTrace.length <= 0) {
                                                                            throw illegalStateException;
                                                                        }
                                                                        throw illegalStateException;
                                                                    }
                                                                    r5.zzak(illegalStateException);
                                                                    if (z3) {
                                                                        z4 = false;
                                                                    } else {
                                                                        z4 = false;
                                                                    }
                                                                    if (z4) {
                                                                        zzaG();
                                                                    }
                                                                    zzspVarZzaA = r5.zzaA(illegalStateException, r5.zzz);
                                                                    if (zzspVarZzaA.zzb == 1101) {
                                                                        i3 = GamesStatusCodes.STATUS_SNAPSHOT_CONFLICT_MISSING;
                                                                    } else {
                                                                        i3 = GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED;
                                                                    }
                                                                    throw r5.zzcY(zzspVarZzaA, r5.zzm, z4, i3);
                                                                }
                                                            }
                                                            try {
                                                                if (r2.zzE) {
                                                                    r2.zzE = false;
                                                                    ByteBuffer byteBuffer3 = r2.zzg.zzc;
                                                                    if (byteBuffer3 == null) {
                                                                        throw th;
                                                                    }
                                                                    byteBuffer3.put(zzb);
                                                                    zzsnVar.zzk(r2.zzI, 0, 38, 0L, 0);
                                                                    zzao();
                                                                    r2.zzU = true;
                                                                } else {
                                                                    if (r2.zzR == 1) {
                                                                        int i6 = 0;
                                                                        while (true) {
                                                                            zzad zzadVar8 = r2.zzt;
                                                                            if (zzadVar8 == null) {
                                                                                throw th;
                                                                            }
                                                                            if (i6 >= zzadVar8.zzr.size()) {
                                                                                r2.zzR = 2;
                                                                                break;
                                                                            }
                                                                            byte[] bArr = (byte[]) r2.zzt.zzr.get(i6);
                                                                            ByteBuffer byteBuffer4 = r2.zzg.zzc;
                                                                            if (byteBuffer4 == null) {
                                                                                throw th;
                                                                            }
                                                                            byteBuffer4.put(bArr);
                                                                            i6++;
                                                                        }
                                                                    }
                                                                    ByteBuffer byteBuffer5 = r2.zzg.zzc;
                                                                    if (byteBuffer5 == null) {
                                                                        throw th;
                                                                    }
                                                                    int iPosition = byteBuffer5.position();
                                                                    zzkj zzkjVarZzk2 = zzk();
                                                                    try {
                                                                        int iZzcW2 = r2.zzcW(zzkjVarZzk2, r2.zzg, 0);
                                                                        if (iZzcW2 == -3) {
                                                                            if (!zzQ()) {
                                                                                break;
                                                                            }
                                                                            r2.zzY = r2.zzX;
                                                                            break;
                                                                        }
                                                                        if (iZzcW2 == -5) {
                                                                            if (r2.zzR == 2) {
                                                                                r2.zzg.zzb();
                                                                                r2.zzR = 1;
                                                                            }
                                                                            r2.zzac(zzkjVarZzk2);
                                                                        } else {
                                                                            zzhm zzhmVar4 = r2.zzg;
                                                                            if (zzhmVar4.zzf()) {
                                                                                r2.zzY = r2.zzX;
                                                                                if (r2.zzR == 2) {
                                                                                    zzhmVar4.zzb();
                                                                                    r2.zzR = 1;
                                                                                }
                                                                                r2.zzZ = true;
                                                                                if (!r2.zzU) {
                                                                                    zzai();
                                                                                    break;
                                                                                } else {
                                                                                    if (!r2.zzG) {
                                                                                        r2.zzV = true;
                                                                                        zzsnVar.zzk(r2.zzI, 0, 0, 0L, 4);
                                                                                        zzao();
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                }
                                                                            }
                                                                            if (!r2.zzU && !zzhmVar4.zzg()) {
                                                                                zzhmVar4.zzb();
                                                                                if (r2.zzR == 2) {
                                                                                    r2.zzR = 1;
                                                                                }
                                                                            } else if (r2.zzaO(zzhmVar4)) {
                                                                                r2.zzg.zzb();
                                                                                r2.zza.zzd++;
                                                                            } else {
                                                                                zzhm zzhmVar5 = r2.zzg;
                                                                                boolean zZzl = zzhmVar5.zzl();
                                                                                if (zZzl) {
                                                                                    zzhmVar5.zzb.zzb(iPosition);
                                                                                }
                                                                                long j7 = r2.zzg.zze;
                                                                                if (r2.zzab) {
                                                                                    if (r2.zzk.isEmpty()) {
                                                                                        zzej zzejVar = r2.zzac.zze;
                                                                                        zzad zzadVar9 = r2.zzm;
                                                                                        if (zzadVar9 == null) {
                                                                                            throw th;
                                                                                        }
                                                                                        zzejVar.zzd(j7, zzadVar9);
                                                                                    } else {
                                                                                        zzej zzejVar2 = ((zzsw) r2.zzk.peekLast()).zze;
                                                                                        zzad zzadVar10 = r2.zzm;
                                                                                        if (zzadVar10 == null) {
                                                                                            throw th;
                                                                                        }
                                                                                        zzejVar2.zzd(j7, zzadVar10);
                                                                                    }
                                                                                    r2.zzab = false;
                                                                                }
                                                                                long jMax2 = Math.max(r2.zzX, j7);
                                                                                r2.zzX = jMax2;
                                                                                if (zzQ() || r2.zzg.zzh()) {
                                                                                    r2.zzY = jMax2;
                                                                                }
                                                                                r2.zzg.zzk();
                                                                                zzhm zzhmVar6 = r2.zzg;
                                                                                if (zzhmVar6.zze()) {
                                                                                    r2.zzaj(zzhmVar6);
                                                                                }
                                                                                r2.zzaE(r2.zzg);
                                                                                r2.zzau(r2.zzg);
                                                                                if (zZzl) {
                                                                                    zzsnVar.zzl(r2.zzI, 0, r2.zzg.zzb, j7, 0);
                                                                                } else {
                                                                                    int i7 = r2.zzI;
                                                                                    ByteBuffer byteBuffer6 = r2.zzg.zzc;
                                                                                    if (byteBuffer6 == null) {
                                                                                        throw th;
                                                                                    }
                                                                                    zzsnVar.zzk(i7, 0, byteBuffer6.limit(), j7, 0);
                                                                                }
                                                                                zzao();
                                                                                r2.zzU = true;
                                                                                r2.zzR = 0;
                                                                                r2.zza.zzc++;
                                                                            }
                                                                        }
                                                                    } catch (zzhl e7) {
                                                                        r2.zzak(e7);
                                                                        r2.zzaW(0);
                                                                        zzah();
                                                                    }
                                                                }
                                                            } catch (IllegalStateException e8) {
                                                                e = e8;
                                                                c3 = 0;
                                                                illegalStateException = e;
                                                                r5 = r2;
                                                                z3 = illegalStateException instanceof MediaCodec.CodecException;
                                                                if (!z3) {
                                                                    stackTrace = illegalStateException.getStackTrace();
                                                                    if (stackTrace.length <= 0) {
                                                                        throw illegalStateException;
                                                                    }
                                                                    throw illegalStateException;
                                                                }
                                                                r5.zzak(illegalStateException);
                                                                if (z3) {
                                                                    z4 = false;
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                if (z4) {
                                                                    zzaG();
                                                                }
                                                                zzspVarZzaA = r5.zzaA(illegalStateException, r5.zzz);
                                                                if (zzspVarZzaA.zzb == 1101) {
                                                                    i3 = GamesStatusCodes.STATUS_SNAPSHOT_CONFLICT_MISSING;
                                                                } else {
                                                                    i3 = GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED;
                                                                }
                                                                throw r5.zzcY(zzspVarZzaA, r5.zzm, z4, i3);
                                                            }
                                                        }
                                                        break;
                                                    } catch (MediaCodec.CryptoException e9) {
                                                        e = e9;
                                                    }
                                                } catch (IllegalStateException e10) {
                                                    e = e10;
                                                    c3 = 0;
                                                    illegalStateException = e;
                                                    r5 = r2;
                                                    z3 = illegalStateException instanceof MediaCodec.CodecException;
                                                    if (!z3) {
                                                        stackTrace = illegalStateException.getStackTrace();
                                                        if (stackTrace.length <= 0) {
                                                            throw illegalStateException;
                                                        }
                                                        throw illegalStateException;
                                                    }
                                                    r5.zzak(illegalStateException);
                                                    if (z3) {
                                                        z4 = false;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                    if (z4) {
                                                        zzaG();
                                                    }
                                                    zzspVarZzaA = r5.zzaA(illegalStateException, r5.zzz);
                                                    if (zzspVarZzaA.zzb == 1101) {
                                                        i3 = GamesStatusCodes.STATUS_SNAPSHOT_CONFLICT_MISSING;
                                                    } else {
                                                        i3 = GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED;
                                                    }
                                                    throw r5.zzcY(zzspVarZzaA, r5.zzm, z4, i3);
                                                }
                                            }
                                            Trace.endSection();
                                            r8 = r2;
                                        }
                                        if (r16.zzD && r16.zzV) {
                                            try {
                                                try {
                                                    ByteBuffer byteBuffer7 = r16.zzK;
                                                    int i8 = r16.zzJ;
                                                    MediaCodec.BufferInfo bufferInfo3 = r16.zzj;
                                                    int i9 = bufferInfo3.flags;
                                                    long j8 = bufferInfo3.presentationTimeUs;
                                                    boolean z8 = r16.zzL;
                                                    boolean z9 = r16.zzM;
                                                    zzad zzadVar11 = r16.zzn;
                                                    if (zzadVar11 == null) {
                                                        th = th2;
                                                        throw th;
                                                    }
                                                    th = th2;
                                                    try {
                                                        zZzar = zzar(j3, j4, zzsnVar2, byteBuffer7, i8, i9, 1, j8, z8, z9, zzadVar11);
                                                    } catch (IllegalStateException unused2) {
                                                        zzai();
                                                        zzsyVar = this;
                                                        z5 = zzsyVar.zzaa;
                                                        r15 = zzsyVar;
                                                        if (z5) {
                                                            zzaG();
                                                            r15 = zzsyVar;
                                                        }
                                                        r2 = r15;
                                                    }
                                                    while (true) {
                                                        zzsnVar = r2.zzs;
                                                        if (zzsnVar == null) {
                                                        }
                                                        break;
                                                    }
                                                } catch (MediaCodec.CryptoException e11) {
                                                    e = e11;
                                                    z2 = false;
                                                    r3 = this;
                                                }
                                            } catch (IllegalStateException unused3) {
                                                th = th2;
                                            }
                                            zzai();
                                            zzsyVar = this;
                                            z5 = zzsyVar.zzaa;
                                            r15 = zzsyVar;
                                            if (z5) {
                                                zzaG();
                                                r15 = zzsyVar;
                                            }
                                            r2 = r15;
                                            Trace.endSection();
                                            r8 = r2;
                                        } else {
                                            th = th2;
                                            ByteBuffer byteBuffer8 = r16.zzK;
                                            int i10 = r16.zzJ;
                                            MediaCodec.BufferInfo bufferInfo4 = r16.zzj;
                                            int i11 = bufferInfo4.flags;
                                            long j9 = bufferInfo4.presentationTimeUs;
                                            boolean z10 = r16.zzL;
                                            boolean z11 = r16.zzM;
                                            zzad zzadVar12 = r16.zzn;
                                            if (zzadVar12 == null) {
                                                throw th;
                                            }
                                            try {
                                                zZzar = zzar(j3, j4, zzsnVar2, byteBuffer8, i10, i11, 1, j9, z10, z11, zzadVar12);
                                            } catch (IllegalStateException e12) {
                                                e = e12;
                                                c3 = 0;
                                                r2 = this;
                                                illegalStateException = e;
                                                r5 = r2;
                                                z3 = illegalStateException instanceof MediaCodec.CodecException;
                                                if (!z3) {
                                                    stackTrace = illegalStateException.getStackTrace();
                                                    if (stackTrace.length <= 0) {
                                                        throw illegalStateException;
                                                    }
                                                    throw illegalStateException;
                                                }
                                                r5.zzak(illegalStateException);
                                                if (z3) {
                                                    z4 = false;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                    zzaG();
                                                }
                                                zzspVarZzaA = r5.zzaA(illegalStateException, r5.zzz);
                                                if (zzspVarZzaA.zzb == 1101) {
                                                    i3 = GamesStatusCodes.STATUS_SNAPSHOT_CONFLICT_MISSING;
                                                } else {
                                                    i3 = GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED;
                                                }
                                                throw r5.zzcY(zzspVarZzaA, r5.zzm, z4, i3);
                                            }
                                        }
                                        if (zZzar) {
                                            r2 = this;
                                            try {
                                                try {
                                                    r2.zzaD(r2.zzj.presentationTimeUs);
                                                    int i12 = r2.zzj.flags & 4;
                                                    zzaQ();
                                                    if (i12 != 0) {
                                                        zzai();
                                                        r2 = r2;
                                                    } else {
                                                        r16 = r2;
                                                        th2 = th;
                                                        i4 = 2;
                                                        z7 = false;
                                                        z6 = true;
                                                    }
                                                } catch (MediaCodec.CryptoException e13) {
                                                    cryptoException = e13;
                                                    r6 = r2;
                                                    z2 = false;
                                                    r4 = r6;
                                                    throw r4.zzcY(cryptoException, r4.zzm, z2, zzen.zzl(cryptoException.getErrorCode()));
                                                }
                                            } catch (IllegalStateException e14) {
                                                illegalStateException = e14;
                                                r7 = r2;
                                                c3 = 0;
                                                r5 = r7;
                                                z3 = illegalStateException instanceof MediaCodec.CodecException;
                                                if (!z3) {
                                                    stackTrace = illegalStateException.getStackTrace();
                                                    if (stackTrace.length <= 0) {
                                                        throw illegalStateException;
                                                    }
                                                    throw illegalStateException;
                                                }
                                                r5.zzak(illegalStateException);
                                                if (z3) {
                                                    z4 = false;
                                                } else {
                                                    z4 = false;
                                                }
                                                if (z4) {
                                                    zzaG();
                                                }
                                                zzspVarZzaA = r5.zzaA(illegalStateException, r5.zzz);
                                                if (zzspVarZzaA.zzb == 1101) {
                                                    i3 = GamesStatusCodes.STATUS_SNAPSHOT_CONFLICT_MISSING;
                                                } else {
                                                    i3 = GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED;
                                                }
                                                throw r5.zzcY(zzspVarZzaA, r5.zzm, z4, i3);
                                            }
                                        } else {
                                            r2 = this;
                                        }
                                        while (true) {
                                            zzsnVar = r2.zzs;
                                            if (zzsnVar == null) {
                                            }
                                            break;
                                        }
                                        Trace.endSection();
                                        r8 = r2;
                                    }
                                } else {
                                    ?? r9 = r16;
                                    r9.zza.zzd += zzd(j3);
                                    r9.zzaW(1);
                                    r8 = r9;
                                }
                            }
                            r8.zza.zza();
                            return;
                        } catch (MediaCodec.CryptoException e15) {
                            e = e15;
                            r3 = r2;
                        } catch (IllegalStateException e16) {
                            e = e16;
                        }
                    } catch (MediaCodec.CryptoException e17) {
                        e = e17;
                        r16 = this;
                    } catch (IllegalStateException e18) {
                        e = e18;
                        r16 = this;
                    }
                } catch (IllegalStateException e19) {
                    e = e19;
                }
            } catch (MediaCodec.CryptoException e20) {
                e = e20;
            }
        } catch (MediaCodec.CryptoException e21) {
            e = e21;
            r2 = r16;
        } catch (IllegalStateException e22) {
            e = e22;
            r2 = r16;
        }
        z2 = false;
        r3 = r2;
        cryptoException = e;
        r4 = r3;
        throw r4.zzcY(cryptoException, r4.zzm, z2, zzen.zzl(cryptoException.getErrorCode()));
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public boolean zzW() {
        return this.zzaa;
    }

    @Override // com.google.android.gms.internal.ads.zzln
    public boolean zzX() {
        if (this.zzm == null) {
            return false;
        }
        if (zzS() || zzaU()) {
            return true;
        }
        return this.zzH != C16907C.TIME_UNSET && zzi().zzb() < this.zzH;
    }

    @Override // com.google.android.gms.internal.ads.zzlq
    public final int zzY(zzad zzadVar) throws zzig {
        try {
            return zzaa(this.zzd, zzadVar);
        } catch (zztf e3) {
            throw zzcY(e3, zzadVar, false, 4002);
        }
    }

    protected float zzZ(float f3, zzad zzadVar, zzad[] zzadVarArr) {
        throw null;
    }

    protected zzsp zzaA(Throwable th, @Nullable zzsq zzsqVar) {
        return new zzsp(th, zzsqVar);
    }

    @Nullable
    protected final zzsq zzaB() {
        return this.zzz;
    }

    /* JADX WARN: Code duplicated, block: B:235:0x040c  */
    /* JADX WARN: Code duplicated, block: B:242:0x0421  */
    /* JADX WARN: Code duplicated, block: B:275:0x0488  */
    /* JADX WARN: Code duplicated, block: B:324:0x0555 A[Catch: zzsu -> 0x0558, TryCatch #4 {zzsu -> 0x0558, blocks: (B:322:0x053a, B:324:0x0555, B:328:0x0560, B:331:0x0567, B:332:0x0569, B:327:0x055a, B:334:0x056d, B:335:0x056e, B:338:0x0577, B:339:0x0578, B:340:0x0584, B:342:0x0588), top: B:352:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:327:0x055a A[Catch: zzsu -> 0x0558, TryCatch #4 {zzsu -> 0x0558, blocks: (B:322:0x053a, B:324:0x0555, B:328:0x0560, B:331:0x0567, B:332:0x0569, B:327:0x055a, B:334:0x056d, B:335:0x056e, B:338:0x0577, B:339:0x0578, B:340:0x0584, B:342:0x0588), top: B:352:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:330:0x0566  */
    /* JADX WARN: Code duplicated, block: B:374:0x0567 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v46 */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v48 */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v50 */
    /* JADX WARN: Type inference failed for: r14v51 */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r14v53 */
    /* JADX WARN: Type inference failed for: r14v54 */
    /* JADX WARN: Type inference failed for: r14v55 */
    /* JADX WARN: Type inference failed for: r14v56 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.google.android.gms.internal.ads.zzsl] */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1 */
    /* JADX WARN: Type inference failed for: r22v10 */
    /* JADX WARN: Type inference failed for: r22v11 */
    /* JADX WARN: Type inference failed for: r22v12 */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3 */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r22v6 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r22v9 */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r23v11 */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v13 */
    /* JADX WARN: Type inference failed for: r23v14 */
    /* JADX WARN: Type inference failed for: r23v15 */
    /* JADX WARN: Type inference failed for: r23v16 */
    /* JADX WARN: Type inference failed for: r23v17 */
    /* JADX WARN: Type inference failed for: r23v19 */
    /* JADX WARN: Type inference failed for: r23v20 */
    /* JADX WARN: Type inference failed for: r23v21 */
    /* JADX WARN: Type inference failed for: r23v22 */
    /* JADX WARN: Type inference failed for: r23v26 */
    /* JADX WARN: Type inference failed for: r23v27 */
    /* JADX WARN: Type inference failed for: r23v28 */
    /* JADX WARN: Type inference failed for: r23v29 */
    /* JADX WARN: Type inference failed for: r23v30 */
    /* JADX WARN: Type inference failed for: r23v31 */
    /* JADX WARN: Type inference failed for: r23v32 */
    /* JADX WARN: Type inference failed for: r23v33 */
    /* JADX WARN: Type inference failed for: r23v34 */
    /* JADX WARN: Type inference failed for: r23v35 */
    /* JADX WARN: Type inference failed for: r23v36 */
    /* JADX WARN: Type inference failed for: r23v37 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzsy] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.google.android.gms.internal.ads.zzsq] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.media.MediaCrypto, com.google.android.gms.internal.ads.zzsx] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.ArrayDeque] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r9v10, types: [com.google.android.gms.internal.ads.zzsk] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.google.android.gms.internal.ads.zzsq] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected final void zzaC() throws zzig {
        zzad zzadVar;
        ?? r12;
        ?? r23;
        ?? r13;
        ?? r9;
        zzsu zzsuVar;
        zzsu zzsuVar2;
        ?? r22;
        ?? r24;
        ?? r25;
        ?? r14;
        ?? r26;
        ?? r27;
        ?? r28;
        zzsq zzsqVar;
        ?? r29;
        ?? r15;
        zzsq zzsqVar2;
        ?? r210;
        int i3;
        boolean z2;
        boolean z3 = true;
        if (this.zzs != null || this.zzN || (zzadVar = this.zzm) == null) {
            return;
        }
        if (zzaM(zzadVar)) {
            zzad();
            String str = zzadVar.zzo;
            if (MimeTypes.AUDIO_AAC.equals(str) || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
                this.zzi.zzo(32);
            } else {
                this.zzi.zzo(1);
            }
            this.zzN = true;
            return;
        }
        zzrq zzrqVar = this.zzag;
        this.zzaf = zzrqVar;
        if (zzrqVar != null) {
            zzdb.zzf(true);
            zzrq zzrqVar2 = this.zzaf;
            boolean z4 = zzrr.zza;
            zzrqVar2.zza();
        }
        try {
            if (this.zzaf != null) {
                zzdb.zzb(zzadVar.zzo);
            }
            zzad zzadVar2 = this.zzm;
            ?? r6 = 0;
            try {
                if (zzadVar2 == null) {
                    throw null;
                }
                if (this.zzx == null) {
                    try {
                        List listZzag = zzag(this.zzd, zzadVar2, false);
                        listZzag.isEmpty();
                        this.zzx = new ArrayDeque();
                        if (!listZzag.isEmpty()) {
                            this.zzx.add((zzsq) listZzag.get(0));
                        }
                        this.zzy = null;
                    } catch (zztf e3) {
                        throw new zzsu(zzadVar2, (Throwable) e3, false, -49998);
                    }
                }
                if (this.zzx.isEmpty()) {
                    throw new zzsu(zzadVar2, (Throwable) null, false, -49999);
                }
                ArrayDeque arrayDeque = this.zzx;
                ?? r7 = arrayDeque;
                ?? r16 = zzadVar;
                if (arrayDeque == null) {
                    throw null;
                }
                while (this.zzs == null) {
                    zzsq zzsqVar3 = (zzsq) r7.peekFirst();
                    if (zzsqVar3 == null) {
                        throw r6;
                    }
                    if (!zzaN(zzsqVar3)) {
                        return;
                    }
                    try {
                        zzad zzadVar3 = this.zzm;
                        if (zzadVar3 == null) {
                            throw r6;
                        }
                        String str2 = zzsqVar3.zza;
                        int i4 = zzen.zza;
                        float fZzZ = i4 < 23 ? -1.0f : zzZ(this.zzr, zzadVar3, zzT());
                        if (fZzZ <= this.zze) {
                            fZzZ = -1.0f;
                        }
                        zzaF(zzadVar3);
                        long jZzb = zzi().zzb();
                        ?? Zzaf = zzaf(zzsqVar3, zzadVar3, r6, fZzZ);
                        if (i4 >= 31) {
                            zzst.zza(Zzaf, zzo());
                        }
                        try {
                            Trace.beginSection("createCodec:" + str2);
                            zzsn zzsnVarZzd = this.zzc.zzd(Zzaf);
                            this.zzs = zzsnVarZzd;
                            zzsnVarZzd.zzs(new zzsv(this, r6));
                            Trace.endSection();
                            long jZzb2 = zzi().zzb();
                            if (zzsqVar3.zze(zzadVar3)) {
                                r210 = r7;
                                r23 = r16;
                            } else {
                                try {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append("id=");
                                    sb.append(zzadVar3.zza);
                                    sb.append(", mimeType=");
                                    sb.append(zzadVar3.zzo);
                                    if (zzadVar3.zzn != null) {
                                        try {
                                            sb.append(", container=");
                                            sb.append(zzadVar3.zzn);
                                        } catch (Exception e4) {
                                            e = e4;
                                            r12 = 0;
                                            r16 = r7;
                                            r9 = zzsqVar3;
                                            r13 = r12;
                                            r23 = r16;
                                            zzdt.zzg("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r9.zza), e);
                                            r16.removeFirst();
                                            zzsuVar = new zzsu(zzadVar2, (Throwable) e, false, (zzsq) r9);
                                            zzak(zzsuVar);
                                            zzsuVar2 = this.zzy;
                                            if (zzsuVar2 == null) {
                                                this.zzy = zzsuVar;
                                            } else {
                                                this.zzy = zzsu.zza(zzsuVar2, zzsuVar);
                                            }
                                            if (r16.isEmpty()) {
                                                throw this.zzy;
                                            }
                                        }
                                    }
                                    if (zzadVar3.zzj != -1) {
                                        sb.append(", bitrate=");
                                        sb.append(zzadVar3.zzj);
                                    }
                                    if (zzadVar3.zzk != null) {
                                        sb.append(", codecs=");
                                        sb.append(zzadVar3.zzk);
                                    }
                                    if (zzadVar3.zzs != null) {
                                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                                        int i5 = 0;
                                        while (true) {
                                            zzw zzwVar = zzadVar3.zzs;
                                            r22 = r7;
                                            try {
                                                if (i5 >= zzwVar.zzb) {
                                                    break;
                                                }
                                                UUID uuid = zzwVar.zza(i5).zza;
                                                try {
                                                    if (uuid.equals(zzj.zzb)) {
                                                        try {
                                                            linkedHashSet.add(C16907C.CENC_TYPE_cenc);
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            r24 = r16;
                                                            r25 = r22;
                                                        }
                                                    } else if (uuid.equals(zzj.zzc)) {
                                                        linkedHashSet.add("clearkey");
                                                    } else if (uuid.equals(zzj.zze)) {
                                                        linkedHashSet.add("playready");
                                                    } else if (uuid.equals(zzj.zzd)) {
                                                        linkedHashSet.add("widevine");
                                                    } else {
                                                        if (uuid.equals(zzj.zza)) {
                                                            linkedHashSet.add(GatewayException.GATEWAY_RESPONSE_DEPTH_UNIVERSAL);
                                                        } else {
                                                            String string = uuid.toString();
                                                            StringBuilder sb2 = new StringBuilder();
                                                            sb2.append("unknown (");
                                                            sb2.append(string);
                                                            sb2.append(")");
                                                            linkedHashSet.add(sb2.toString());
                                                        }
                                                        i5++;
                                                        r7 = r22;
                                                        r16 = r16;
                                                    }
                                                    i5++;
                                                    r7 = r22;
                                                    r16 = r16;
                                                } catch (Exception e6) {
                                                    e = e6;
                                                }
                                            } catch (Exception e7) {
                                                e = e7;
                                                r16 = r16;
                                            }
                                            r25 = r22;
                                            r24 = r16;
                                            r14 = r25;
                                            zzsqVar = zzsqVar3;
                                            r28 = r24;
                                            zzsqVar2 = zzsqVar;
                                            r15 = r14;
                                            r29 = r28;
                                            r13 = 0;
                                            r9 = zzsqVar2;
                                            r16 = r15;
                                            r23 = r29;
                                            zzdt.zzg("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r9.zza), e);
                                            r16.removeFirst();
                                            zzsuVar = new zzsu(zzadVar2, (Throwable) e, false, (zzsq) r9);
                                            zzak(zzsuVar);
                                            zzsuVar2 = this.zzy;
                                            if (zzsuVar2 == null) {
                                                this.zzy = zzsuVar;
                                            } else {
                                                this.zzy = zzsu.zza(zzsuVar2, zzsuVar);
                                            }
                                            if (r16.isEmpty()) {
                                                throw this.zzy;
                                            }
                                            r6 = r13;
                                            r7 = r16;
                                            r16 = r23;
                                            z3 = true;
                                        }
                                        r27 = r16;
                                        sb.append(", drm=[");
                                        zzfwi.zzb(sb, linkedHashSet, StringUtils.COMMA);
                                        sb.append(']');
                                        r26 = r22;
                                    } else {
                                        r26 = r7;
                                        r27 = r16;
                                    }
                                    if (zzadVar3.zzu != -1 && zzadVar3.zzv != -1) {
                                        sb.append(", res=");
                                        sb.append(zzadVar3.zzu);
                                        sb.append("x");
                                        sb.append(zzadVar3.zzv);
                                    }
                                    zzm zzmVar = zzadVar3.zzB;
                                    if (zzmVar != null && (zzmVar.zze() || zzmVar.zzf())) {
                                        sb.append(", color=");
                                        sb.append(zzadVar3.zzB.zzd());
                                    }
                                    if (zzadVar3.zzw != -1.0f) {
                                        sb.append(", fps=");
                                        sb.append(zzadVar3.zzw);
                                    }
                                    if (zzadVar3.zzC != -1) {
                                        sb.append(", channels=");
                                        sb.append(zzadVar3.zzC);
                                    }
                                    if (zzadVar3.zzD != -1) {
                                        sb.append(", sample_rate=");
                                        sb.append(zzadVar3.zzD);
                                    }
                                    if (zzadVar3.zzd != null) {
                                        sb.append(", language=");
                                        sb.append(zzadVar3.zzd);
                                    }
                                    if (!zzadVar3.zzc.isEmpty()) {
                                        sb.append(", labels=[");
                                        zzfwi.zzb(sb, zzgae.zzb(zzadVar3.zzc, new zzfwh() { // from class: com.google.android.gms.internal.ads.zzaa
                                            @Override // com.google.android.gms.internal.ads.zzfwh
                                            public final Object apply(Object obj) {
                                                zzai zzaiVar = (zzai) obj;
                                                int i6 = zzad.zzK;
                                                return zzaiVar.zza + ": " + zzaiVar.zzb;
                                            }
                                        }), StringUtils.COMMA);
                                        sb.append(C14170v8.i.f104248e);
                                    }
                                    if (zzadVar3.zze != 0) {
                                        sb.append(", selectionFlags=[");
                                        int i6 = zzadVar3.zze;
                                        ArrayList arrayList = new ArrayList();
                                        if ((i6 & 1) != 0) {
                                            arrayList.add("default");
                                        }
                                        if ((i6 & 2) != 0) {
                                            arrayList.add("forced");
                                        }
                                        zzfwi.zzb(sb, arrayList, StringUtils.COMMA);
                                        sb.append(C14170v8.i.f104248e);
                                    }
                                    if (zzadVar3.zzf != 0) {
                                        sb.append(", roleFlags=[");
                                        int i7 = zzadVar3.zzf;
                                        ArrayList arrayList2 = new ArrayList();
                                        if ((i7 & 1) != 0) {
                                            arrayList2.add(C14170v8.h.f104162Z);
                                        }
                                        if ((i7 & 2) != 0) {
                                            arrayList2.add("alt");
                                        }
                                        if ((i7 & 4) != 0) {
                                            arrayList2.add("supplementary");
                                        }
                                        if ((i7 & 8) != 0) {
                                            arrayList2.add("commentary");
                                        }
                                        if ((i7 & 16) != 0) {
                                            arrayList2.add("dub");
                                        }
                                        if ((i7 & 32) != 0) {
                                            arrayList2.add("emergency");
                                        }
                                        if ((i7 & 64) != 0) {
                                            arrayList2.add("caption");
                                        }
                                        if ((i7 & 128) != 0) {
                                            arrayList2.add("subtitle");
                                        }
                                        if ((i7 & 256) != 0) {
                                            arrayList2.add("sign");
                                        }
                                        if ((i7 & 512) != 0) {
                                            arrayList2.add("describes-video");
                                        }
                                        if ((i7 & 1024) != 0) {
                                            arrayList2.add("describes-music");
                                        }
                                        if ((i7 & C13781a.f101803n) != 0) {
                                            arrayList2.add("enhanced-intelligibility");
                                        }
                                        if ((i7 & 4096) != 0) {
                                            arrayList2.add("transcribes-dialog");
                                        }
                                        if ((i7 & Segment.SIZE) != 0) {
                                            arrayList2.add("easy-read");
                                        }
                                        if ((i7 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
                                            arrayList2.add("trick-play");
                                        }
                                        if ((i7 & 32768) != 0) {
                                            arrayList2.add("auxiliary");
                                        }
                                        zzfwi.zzb(sb, arrayList2, StringUtils.COMMA);
                                        sb.append(C14170v8.i.f104248e);
                                    }
                                    if ((zzadVar3.zzf & 32768) != 0) {
                                        sb.append(", auxiliaryTrackType=");
                                        sb.append("undefined");
                                    }
                                    zzdt.zzf("MediaCodecRenderer", String.format(Locale.US, "Format exceeds selected codec's capabilities [%s, %s]", sb.toString(), str2));
                                    r210 = r26;
                                    r23 = r27;
                                } catch (Exception e8) {
                                    e = e8;
                                    r22 = r7;
                                }
                            }
                            this.zzz = zzsqVar3;
                            this.zzw = fZzZ;
                            this.zzt = zzadVar3;
                            int i8 = zzen.zza;
                            if (i8 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str2)) {
                                String str3 = zzen.zzd;
                                if (str3.startsWith("SM-T585") || str3.startsWith("SM-A510") || str3.startsWith("SM-A520") || str3.startsWith("SM-J700")) {
                                    i3 = 2;
                                } else if (i8 < 24) {
                                    i3 = 0;
                                } else {
                                    i3 = 0;
                                }
                            } else if (i8 < 24 || !("OMX.Nvidia.h264.decode".equals(str2) || "OMX.Nvidia.h264.decode.secure".equals(str2))) {
                                i3 = 0;
                            } else {
                                String str4 = zzen.zzb;
                                if ("flounder".equals(str4) || "flounder_lte".equals(str4) || "grouper".equals(str4) || "tilapia".equals(str4)) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                            }
                            this.zzA = i3;
                            this.zzB = i8 == 29 && "c2.android.aac.decoder".equals(str2);
                            this.zzC = i8 <= 23 && "OMX.google.vorbis.decoder".equals(str2);
                            this.zzD = i8 == 21 && "OMX.google.aac.decoder".equals(str2);
                            String str5 = zzsqVar3.zza;
                            if (i8 <= 25 && "OMX.rk.video_decoder.avc".equals(str5)) {
                                z2 = true;
                            } else if ((i8 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str5) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str5) || "OMX.bcm.vdec.avc.tunnel".equals(str5) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str5) || "OMX.bcm.vdec.hevc.tunnel".equals(str5) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str5))) && !("Amazon".equals(zzen.zzc) && "AFTS".equals(zzen.zzd) && zzsqVar3.zzf)) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            this.zzG = z2;
                            if (this.zzs == null) {
                                throw null;
                            }
                            if (zzcV() == 2) {
                                try {
                                    this.zzH = zzi().zzb() + 1000;
                                } catch (Exception e9) {
                                    e = e9;
                                    zzsqVar = zzsqVar3;
                                    r14 = r210;
                                    r28 = r23;
                                    zzsqVar2 = zzsqVar;
                                    r15 = r14;
                                    r29 = r28;
                                }
                            }
                            try {
                                this.zza.zza++;
                                Zzaf = zzsqVar3;
                                r16 = r210;
                                z3 = false;
                                r13 = 0;
                                try {
                                    zzal(str2, Zzaf, jZzb2, jZzb2 - jZzb);
                                } catch (Exception e10) {
                                    e = e10;
                                    r9 = Zzaf;
                                    r13 = z3;
                                    r16 = r16;
                                    r23 = r23;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                zzsqVar2 = zzsqVar3;
                                r15 = r210;
                                r29 = r23;
                                r13 = 0;
                                r9 = zzsqVar2;
                                r16 = r15;
                                r23 = r29;
                                zzdt.zzg("MediaCodecRenderer", "Failed to initialize decoder: ".concat(r9.zza), e);
                                r16.removeFirst();
                                zzsuVar = new zzsu(zzadVar2, (Throwable) e, false, (zzsq) r9);
                                zzak(zzsuVar);
                                zzsuVar2 = this.zzy;
                                if (zzsuVar2 == null) {
                                    this.zzy = zzsuVar;
                                } else {
                                    this.zzy = zzsu.zza(zzsuVar2, zzsuVar);
                                }
                                if (r16.isEmpty()) {
                                    throw this.zzy;
                                }
                            }
                            r6 = r13;
                            r7 = r16;
                            r16 = r23;
                            z3 = true;
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        r12 = r6;
                    }
                }
                this.zzx = r6;
            } catch (zzsu e13) {
                e = e13;
                throw zzcY(e, zzadVar, false, 4001);
            }
        } catch (zzsu e14) {
            e = e14;
            throw zzcY(e, zzadVar, false, 4001);
        }
    }

    @CallSuper
    protected void zzaD(long j3) {
        this.zzad = j3;
        while (!this.zzk.isEmpty() && j3 >= ((zzsw) this.zzk.peek()).zzb) {
            zzsw zzswVar = (zzsw) this.zzk.poll();
            zzswVar.getClass();
            zzaR(zzswVar);
            zzap();
        }
    }

    protected void zzaE(zzhm zzhmVar) throws zzig {
    }

    protected void zzaF(zzad zzadVar) throws zzig {
    }

    protected final void zzaG() {
        try {
            zzsn zzsnVar = this.zzs;
            if (zzsnVar != null) {
                zzsnVar.zzm();
                this.zza.zzb++;
                zzsq zzsqVar = this.zzz;
                if (zzsqVar == null) {
                    throw null;
                }
                zzam(zzsqVar.zza);
            }
            this.zzs = null;
            this.zzp = null;
            this.zzaf = null;
            zzaI();
        } catch (Throwable th) {
            this.zzs = null;
            this.zzp = null;
            this.zzaf = null;
            zzaI();
            throw th;
        }
    }

    @CallSuper
    protected void zzaH() {
        zzao();
        zzaQ();
        this.zzH = C16907C.TIME_UNSET;
        this.zzV = false;
        this.zzU = false;
        this.zzE = false;
        this.zzF = false;
        this.zzL = false;
        this.zzM = false;
        this.zzX = C16907C.TIME_UNSET;
        this.zzY = C16907C.TIME_UNSET;
        this.zzad = C16907C.TIME_UNSET;
        this.zzS = 0;
        this.zzT = 0;
        this.zzR = this.zzQ ? 1 : 0;
    }

    @CallSuper
    protected final void zzaI() {
        zzaH();
        this.zzx = null;
        this.zzz = null;
        this.zzt = null;
        this.zzu = null;
        this.zzv = false;
        this.zzW = false;
        this.zzw = -1.0f;
        this.zzA = 0;
        this.zzB = false;
        this.zzC = false;
        this.zzD = false;
        this.zzG = false;
        this.zzQ = false;
        this.zzR = 0;
    }

    protected final boolean zzaJ() throws zzig {
        boolean zZzaK = zzaK();
        if (zZzaK) {
            zzaC();
        }
        return zZzaK;
    }

    protected final boolean zzaK() {
        if (this.zzs == null) {
            return false;
        }
        int i3 = this.zzT;
        if (i3 == 3 || ((this.zzB && !this.zzW) || (this.zzC && this.zzV))) {
            zzaG();
            return true;
        }
        if (i3 == 2) {
            int i4 = zzen.zza;
            zzdb.zzf(i4 >= 23);
            if (i4 >= 23) {
                try {
                    zzaS();
                } catch (zzig e3) {
                    zzdt.zzg("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e3);
                    zzaG();
                    return true;
                }
            }
        }
        zzah();
        return false;
    }

    protected final boolean zzaL() {
        return this.zzN;
    }

    protected final boolean zzaM(zzad zzadVar) {
        return this.zzag == null && zzas(zzadVar);
    }

    protected boolean zzaN(zzsq zzsqVar) {
        return true;
    }

    protected boolean zzaO(zzhm zzhmVar) {
        return false;
    }

    protected abstract int zzaa(zzta zztaVar, zzad zzadVar) throws zztf;

    protected zzhy zzab(zzsq zzsqVar, zzad zzadVar, zzad zzadVar2) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    @Nullable
    @CallSuper
    protected zzhy zzac(zzkj zzkjVar) throws zzig {
        int i3;
        boolean z2 = true;
        this.zzab = true;
        zzad zzadVarZzaf = zzkjVar.zza;
        zzadVarZzaf.getClass();
        String str = zzadVarZzaf.zzo;
        if (str == null) {
            throw zzcY(new IllegalArgumentException("Sample MIME type is null."), zzadVarZzaf, false, 4005);
        }
        if (str.equals(com.unity3d.services.core.device.MimeTypes.VIDEO_AV1) && !zzadVarZzaf.zzr.isEmpty()) {
            zzab zzabVarZzb = zzadVarZzaf.zzb();
            zzabVarZzb.zzM(null);
            zzadVarZzaf = zzabVarZzb.zzaf();
        }
        zzad zzadVar = zzadVarZzaf;
        this.zzag = zzkjVar.zzb;
        this.zzm = zzadVar;
        if (this.zzN) {
            this.zzP = true;
            return null;
        }
        zzsn zzsnVar = this.zzs;
        if (zzsnVar == null) {
            this.zzx = null;
            zzaC();
            return null;
        }
        zzsq zzsqVar = this.zzz;
        zzsqVar.getClass();
        zzad zzadVar2 = this.zzt;
        zzadVar2.getClass();
        zzrq zzrqVar = this.zzaf;
        zzrq zzrqVar2 = this.zzag;
        if (zzrqVar != zzrqVar2) {
            zzae();
            return new zzhy(zzsqVar.zza, zzadVar2, zzadVar, 0, 128);
        }
        boolean z3 = zzrqVar2 != zzrqVar;
        zzdb.zzf(!z3 || zzen.zza >= 23);
        zzhy zzhyVarZzab = zzab(zzsqVar, zzadVar2, zzadVar);
        int i4 = zzhyVarZzab.zzd;
        if (i4 != 0) {
            i3 = 2;
            if (i4 != 1) {
                if (i4 != 2) {
                    if (zzaX(zzadVar)) {
                        this.zzt = zzadVar;
                        if (!z3 || zzaT()) {
                        }
                    } else {
                        i3 = 16;
                    }
                } else if (zzaX(zzadVar)) {
                    this.zzQ = true;
                    this.zzR = 1;
                    int i5 = this.zzA;
                    if (i5 != 2 && (i5 != 1 || zzadVar.zzu != zzadVar2.zzu || zzadVar.zzv != zzadVar2.zzv)) {
                        z2 = false;
                    }
                    this.zzE = z2;
                    this.zzt = zzadVar;
                    if (!z3 || zzaT()) {
                    }
                } else {
                    i3 = 16;
                }
            } else if (zzaX(zzadVar)) {
                this.zzt = zzadVar;
                if (z3) {
                    if (zzaT()) {
                    }
                } else if (this.zzU) {
                    this.zzS = 1;
                    if (this.zzC) {
                        this.zzT = 3;
                    } else {
                        this.zzT = 1;
                    }
                }
            } else {
                i3 = 16;
            }
            return (zzhyVarZzab.zzd != 0 || (this.zzs == zzsnVar && this.zzT != 3)) ? zzhyVarZzab : new zzhy(zzsqVar.zza, zzadVar2, zzadVar, 0, i3);
        }
        zzae();
        i3 = 0;
        if (zzhyVarZzab.zzd != 0) {
        }
    }

    protected abstract zzsk zzaf(zzsq zzsqVar, zzad zzadVar, @Nullable MediaCrypto mediaCrypto, float f3);

    protected abstract List zzag(zzta zztaVar, zzad zzadVar, boolean z2) throws zztf;

    protected void zzaj(zzhm zzhmVar) throws zzig {
        throw null;
    }

    protected void zzak(Exception exc) {
        throw null;
    }

    protected void zzal(String str, zzsk zzskVar, long j3, long j4) {
        throw null;
    }

    protected void zzam(String str) {
        throw null;
    }

    protected void zzan(zzad zzadVar, @Nullable MediaFormat mediaFormat) throws zzig {
        throw null;
    }

    protected void zzap() {
    }

    protected void zzaq() throws zzig {
    }

    protected abstract boolean zzar(long j3, long j4, @Nullable zzsn zzsnVar, @Nullable ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, zzad zzadVar) throws zzig;

    protected boolean zzas(zzad zzadVar) {
        return false;
    }

    protected final float zzat() {
        return this.zzq;
    }

    protected int zzau(zzhm zzhmVar) {
        return 0;
    }

    protected final long zzav() {
        return this.zzac.zzd;
    }

    protected final long zzaw() {
        return this.zzac.zzc;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public final zzlm zzay() {
        return this.zzo;
    }

    @Nullable
    protected final zzsn zzaz() {
        return this.zzs;
    }

    @Override // com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzlq
    public final int zze() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzhw, com.google.android.gms.internal.ads.zzli
    public void zzu(int i3, @Nullable Object obj) throws zzig {
        if (i3 == 11) {
            this.zzo = (zzlm) obj;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    protected void zzx() {
        this.zzm = null;
        zzaR(zzsw.zza);
        this.zzk.clear();
        zzaK();
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    protected void zzy(boolean z2, boolean z3) throws zzig {
        this.zza = new zzhx();
    }

    @Override // com.google.android.gms.internal.ads.zzhw
    protected void zzz(long j3, boolean z2) throws zzig {
        this.zzZ = false;
        this.zzaa = false;
        if (this.zzN) {
            this.zzi.zzb();
            this.zzh.zzb();
            this.zzO = false;
            this.zzl.zzb();
        } else {
            zzaJ();
        }
        zzej zzejVar = this.zzac.zze;
        if (zzejVar.zza() > 0) {
            this.zzab = true;
        }
        zzejVar.zze();
        this.zzk.clear();
    }
}
