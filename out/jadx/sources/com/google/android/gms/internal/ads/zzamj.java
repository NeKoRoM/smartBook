package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class zzamj implements zzanz {
    private final List zza;

    public zzamj() {
        this(0);
    }

    public zzamj(int i3) {
        this.zza = zzfzo.zzn();
    }

    public zzamj(int i3, List list) {
        this.zza = list;
    }

    private final zzanq zzc(zzany zzanyVar) {
        return new zzanq(zze(zzanyVar));
    }

    private final zzaod zzd(zzany zzanyVar) {
        return new zzaod(zze(zzanyVar));
    }

    private final List zze(zzany zzanyVar) {
        String str;
        int i3;
        List listSingletonList;
        zzed zzedVar = new zzed(zzanyVar.zze);
        List arrayList = this.zza;
        while (zzedVar.zzb() > 0) {
            int iZzm = zzedVar.zzm();
            int iZzd = zzedVar.zzd() + zzedVar.zzm();
            if (iZzm == 134) {
                arrayList = new ArrayList();
                int iZzm2 = zzedVar.zzm() & 31;
                for (int i4 = 0; i4 < iZzm2; i4++) {
                    String strZzB = zzedVar.zzB(3, StandardCharsets.UTF_8);
                    int iZzm3 = zzedVar.zzm();
                    boolean z2 = (iZzm3 & 128) != 0;
                    if (z2) {
                        i3 = iZzm3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i3 = 1;
                    }
                    byte bZzm = (byte) zzedVar.zzm();
                    zzedVar.zzM(1);
                    if (z2) {
                        int i5 = bZzm & 64;
                        int i6 = zzdd.zza;
                        listSingletonList = Collections.singletonList(i5 != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    zzab zzabVar = new zzab();
                    zzabVar.zzZ(str);
                    zzabVar.zzP(strZzB);
                    zzabVar.zzx(i3);
                    zzabVar.zzM(listSingletonList);
                    arrayList.add(zzabVar.zzaf());
                }
            }
            zzedVar.zzL(iZzd);
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzanz
    public final SparseArray zza() {
        return new SparseArray();
    }

    @Override // com.google.android.gms.internal.ads.zzanz
    @Nullable
    public final zzaob zzb(int i3, zzany zzanyVar) {
        if (i3 != 2) {
            if (i3 == 3 || i3 == 4) {
                return new zzang(new zzamy(zzanyVar.zzb, zzanyVar.zza()));
            }
            if (i3 == 21) {
                return new zzang(new zzamw());
            }
            if (i3 == 27) {
                return new zzang(new zzamt(zzc(zzanyVar), false, false));
            }
            if (i3 == 36) {
                return new zzang(new zzamv(zzc(zzanyVar)));
            }
            if (i3 == 45) {
                return new zzang(new zzamz());
            }
            if (i3 == 89) {
                return new zzang(new zzaml(zzanyVar.zzd));
            }
            if (i3 == 172) {
                return new zzang(new zzamg(zzanyVar.zzb, zzanyVar.zza()));
            }
            if (i3 == 257) {
                return new zzano(new zzanf("application/vnd.dvb.ait"));
            }
            if (i3 != 128) {
                if (i3 != 129) {
                    if (i3 != 138) {
                        if (i3 == 139) {
                            return new zzang(new zzamk(zzanyVar.zzb, zzanyVar.zza(), 5408));
                        }
                        switch (i3) {
                            case 15:
                                return new zzang(new zzami(false, zzanyVar.zzb, zzanyVar.zza()));
                            case 16:
                                return new zzang(new zzamr(zzd(zzanyVar)));
                            case 17:
                                return new zzang(new zzamx(zzanyVar.zzb, zzanyVar.zza()));
                            default:
                                switch (i3) {
                                    case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                                        return new zzano(new zzanf(MimeTypes.APPLICATION_SCTE35));
                                    case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                                        break;
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                    }
                    return new zzang(new zzamk(zzanyVar.zzb, zzanyVar.zza(), 4096));
                }
                return new zzang(new zzame(zzanyVar.zzb, zzanyVar.zza()));
            }
        }
        return new zzang(new zzamo(zzd(zzanyVar)));
    }
}
