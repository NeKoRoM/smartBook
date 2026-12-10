package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes.dex */
final class zzaiv {
    /* JADX WARN: Code duplicated, block: B:127:0x025c A[Catch: all -> 0x004c, TryCatch #0 {all -> 0x004c, blocks: (B:9:0x0035, B:11:0x0040, B:14:0x004f, B:17:0x005b, B:20:0x0068, B:23:0x0077, B:26:0x0084, B:29:0x0092, B:31:0x009c, B:39:0x00b7, B:40:0x00cd, B:41:0x00e0, B:44:0x00ec, B:47:0x00f9, B:50:0x0106, B:53:0x0113, B:56:0x0120, B:59:0x012d, B:62:0x013a, B:64:0x0144, B:66:0x014e, B:68:0x0158, B:72:0x0169, B:74:0x016f, B:76:0x0183, B:77:0x018a, B:79:0x0191, B:84:0x019c, B:89:0x01a8, B:127:0x025c, B:90:0x01bd, B:92:0x01c4, B:94:0x01ce, B:95:0x01e2, B:108:0x020e, B:111:0x021b, B:114:0x0227, B:117:0x0233, B:120:0x023f, B:123:0x024b, B:126:0x0255, B:128:0x0275, B:129:0x027c), top: B:134:0x0027 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x025c, please report this as an issue */
    @Nullable
    public static zzbc zza(zzed zzedVar) {
        String str;
        int iZzd = zzedVar.zzd() + zzedVar.zzg();
        int iZzg = zzedVar.zzg();
        int i3 = (iZzg >> 24) & 255;
        zzbc zzbcVarZze = null;
        try {
            if (i3 == 169 || i3 == 253) {
                int i4 = iZzg & 16777215;
                if (i4 == 6516084) {
                    int iZzg2 = zzedVar.zzg();
                    if (zzedVar.zzg() == 1684108385) {
                        zzedVar.zzM(8);
                        String strZzA = zzedVar.zzA(iZzg2 - 16);
                        zzbcVarZze = new zzagf(C16907C.LANGUAGE_UNDETERMINED, strZzA, strZzA);
                    } else {
                        zzdt.zzf("MetadataUtil", "Failed to parse comment attribute: ".concat(zzev.zze(iZzg)));
                    }
                } else if (i4 == 7233901 || i4 == 7631467) {
                    zzbcVarZze = zze(iZzg, "TIT2", zzedVar);
                } else if (i4 == 6516589 || i4 == 7828084) {
                    zzbcVarZze = zze(iZzg, "TCOM", zzedVar);
                } else if (i4 == 6578553) {
                    zzbcVarZze = zze(iZzg, "TDRC", zzedVar);
                } else if (i4 == 4280916) {
                    zzbcVarZze = zze(iZzg, "TPE1", zzedVar);
                } else if (i4 == 7630703) {
                    zzbcVarZze = zze(iZzg, "TSSE", zzedVar);
                } else if (i4 == 6384738) {
                    zzbcVarZze = zze(iZzg, "TALB", zzedVar);
                } else if (i4 == 7108978) {
                    zzbcVarZze = zze(iZzg, "USLT", zzedVar);
                } else if (i4 == 6776174) {
                    zzbcVarZze = zze(iZzg, "TCON", zzedVar);
                } else if (i4 == 6779504) {
                    zzbcVarZze = zze(iZzg, "TIT1", zzedVar);
                } else {
                    zzdt.zzb("MetadataUtil", "Skipped unknown metadata entry: " + zzev.zze(iZzg));
                }
            } else if (iZzg == 1735291493) {
                String strZza = zzagm.zza(zzb(zzedVar) - 1);
                if (strZza != null) {
                    zzbcVarZze = new zzagu("TCON", null, zzfzo.zzo(strZza));
                } else {
                    zzdt.zzf("MetadataUtil", "Failed to parse standard genre code");
                }
            } else if (iZzg == 1684632427) {
                zzbcVarZze = zzd(1684632427, "TPOS", zzedVar);
            } else if (iZzg == 1953655662) {
                zzbcVarZze = zzd(1953655662, "TRCK", zzedVar);
            } else if (iZzg == 1953329263) {
                zzbcVarZze = zzc(1953329263, "TBPM", zzedVar, true, false);
            } else if (iZzg == 1668311404) {
                zzbcVarZze = zzc(1668311404, "TCMP", zzedVar, true, true);
            } else if (iZzg == 1668249202) {
                int iZzg3 = zzedVar.zzg();
                if (zzedVar.zzg() == 1684108385) {
                    int iZzg4 = zzedVar.zzg();
                    int i5 = zzain.zza;
                    int i6 = iZzg4 & 16777215;
                    if (i6 == 13) {
                        str = "image/jpeg";
                    } else if (i6 == 14) {
                        str = "image/png";
                        i6 = 14;
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        zzdt.zzf("MetadataUtil", "Unrecognized cover art flags: " + i6);
                    } else {
                        zzedVar.zzM(4);
                        int i7 = iZzg3 - 16;
                        byte[] bArr = new byte[i7];
                        zzedVar.zzH(bArr, 0, i7);
                        zzbcVarZze = new zzafx(str, null, 3, bArr);
                    }
                } else {
                    zzdt.zzf("MetadataUtil", "Failed to parse cover art attribute");
                }
            } else if (iZzg == 1631670868) {
                zzbcVarZze = zze(1631670868, "TPE2", zzedVar);
            } else if (iZzg == 1936682605) {
                zzbcVarZze = zze(1936682605, "TSOT", zzedVar);
            } else if (iZzg == 1936679276) {
                zzbcVarZze = zze(1936679276, "TSOA", zzedVar);
            } else if (iZzg == 1936679282) {
                zzbcVarZze = zze(1936679282, "TSOP", zzedVar);
            } else if (iZzg == 1936679265) {
                zzbcVarZze = zze(1936679265, "TSO2", zzedVar);
            } else if (iZzg == 1936679791) {
                zzbcVarZze = zze(1936679791, "TSOC", zzedVar);
            } else if (iZzg == 1920233063) {
                zzbcVarZze = zzc(1920233063, "ITUNESADVISORY", zzedVar, false, false);
            } else if (iZzg == 1885823344) {
                zzbcVarZze = zzc(1885823344, "ITUNESGAPLESS", zzedVar, false, true);
            } else if (iZzg == 1936683886) {
                zzbcVarZze = zze(1936683886, "TVSHOWSORT", zzedVar);
            } else if (iZzg == 1953919848) {
                zzbcVarZze = zze(1953919848, "TVSHOW", zzedVar);
            } else if (iZzg == 757935405) {
                String strZzA2 = null;
                String strZzA3 = null;
                int i8 = -1;
                int i9 = -1;
                while (zzedVar.zzd() < iZzd) {
                    int iZzd2 = zzedVar.zzd();
                    int iZzg5 = zzedVar.zzg();
                    int iZzg6 = zzedVar.zzg();
                    zzedVar.zzM(4);
                    if (iZzg6 == 1835360622) {
                        strZzA2 = zzedVar.zzA(iZzg5 - 12);
                    } else {
                        int i10 = iZzg5 - 12;
                        if (iZzg6 == 1851878757) {
                            strZzA3 = zzedVar.zzA(i10);
                        } else {
                            if (iZzg6 == 1684108385) {
                                i9 = iZzg5;
                            }
                            if (iZzg6 == 1684108385) {
                                i8 = iZzd2;
                            }
                            zzedVar.zzM(i10);
                        }
                    }
                }
                if (strZzA2 != null && strZzA3 != null && i8 != -1) {
                    zzedVar.zzL(i8);
                    zzedVar.zzM(16);
                    zzbcVarZze = new zzago(strZzA2, strZzA3, zzedVar.zzA(i9 - 16));
                }
            } else {
                zzdt.zzb("MetadataUtil", "Skipped unknown metadata entry: " + zzev.zze(iZzg));
            }
            zzedVar.zzL(iZzd);
            return zzbcVarZze;
        } catch (Throwable th) {
            zzedVar.zzL(iZzd);
            throw th;
        }
    }

    private static int zzb(zzed zzedVar) {
        int iZzg = zzedVar.zzg();
        if (zzedVar.zzg() == 1684108385) {
            zzedVar.zzM(8);
            int i3 = iZzg - 16;
            if (i3 == 1) {
                return zzedVar.zzm();
            }
            if (i3 == 2) {
                return zzedVar.zzq();
            }
            if (i3 == 3) {
                return zzedVar.zzo();
            }
            if (i3 == 4 && (zzedVar.zzf() & 128) == 0) {
                return zzedVar.zzp();
            }
        }
        zzdt.zzf("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    @Nullable
    private static zzagl zzc(int i3, String str, zzed zzedVar, boolean z2, boolean z3) {
        int iZzb = zzb(zzedVar);
        if (z3) {
            iZzb = Math.min(1, iZzb);
        }
        if (iZzb >= 0) {
            return z2 ? new zzagu(str, null, zzfzo.zzo(Integer.toString(iZzb))) : new zzagf(C16907C.LANGUAGE_UNDETERMINED, str, Integer.toString(iZzb));
        }
        zzdt.zzf("MetadataUtil", "Failed to parse uint8 attribute: ".concat(zzev.zze(i3)));
        return null;
    }

    @Nullable
    private static zzagu zzd(int i3, String str, zzed zzedVar) {
        int iZzg = zzedVar.zzg();
        if (zzedVar.zzg() == 1684108385 && iZzg >= 22) {
            zzedVar.zzM(10);
            int iZzq = zzedVar.zzq();
            if (iZzq > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(iZzq);
                String string = sb.toString();
                int iZzq2 = zzedVar.zzq();
                if (iZzq2 > 0) {
                    string = string + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + iZzq2;
                }
                return new zzagu(str, null, zzfzo.zzo(string));
            }
        }
        zzdt.zzf("MetadataUtil", "Failed to parse index/count attribute: ".concat(zzev.zze(i3)));
        return null;
    }

    @Nullable
    private static zzagu zze(int i3, String str, zzed zzedVar) {
        int iZzg = zzedVar.zzg();
        if (zzedVar.zzg() == 1684108385) {
            zzedVar.zzM(8);
            return new zzagu(str, null, zzfzo.zzo(zzedVar.zzA(iZzg - 16)));
        }
        zzdt.zzf("MetadataUtil", "Failed to parse text attribute: ".concat(zzev.zze(i3)));
        return null;
    }
}
