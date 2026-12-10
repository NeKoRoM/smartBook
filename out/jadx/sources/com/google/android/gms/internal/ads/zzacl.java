package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public final class zzacl implements zzacw {
    private static final int[] zza = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    private static final zzack zzb = new zzack(new zzacj() { // from class: com.google.android.gms.internal.ads.zzach
        @Override // com.google.android.gms.internal.ads.zzacj
        public final Constructor zza() {
            if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(zzacr.class).getConstructor(Integer.TYPE);
            }
            return null;
        }
    });
    private static final zzack zzc = new zzack(new zzacj() { // from class: com.google.android.gms.internal.ads.zzaci
        @Override // com.google.android.gms.internal.ads.zzacj
        public final Constructor zza() {
            return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(zzacr.class).getConstructor(null);
        }
    });

    @Nullable
    private zzfzo zzd;
    private final zzakg zze = new zzakb();

    private final void zzb(int i3, List list) {
        switch (i3) {
            case 0:
                list.add(new zzamd());
                break;
            case 1:
                list.add(new zzamf());
                break;
            case 2:
                list.add(new zzamh(0));
                break;
            case 3:
                list.add(new zzaee(0));
                break;
            case 4:
                zzacr zzacrVarZza = zzb.zza(0);
                if (zzacrVarZza == null) {
                    list.add(new zzaew(0));
                } else {
                    list.add(zzacrVarZza);
                }
                break;
            case 5:
                list.add(new zzaey());
                break;
            case 6:
                list.add(new zzahq(this.zze, 0));
                break;
            case 7:
                list.add(new zzahw(0));
                break;
            case 8:
                list.add(new zzait(this.zze, 0, null, null, zzfzo.zzn(), null));
                list.add(new zzaiy(this.zze, 0));
                break;
            case 9:
                list.add(new zzajo());
                break;
            case 10:
                list.add(new zzanm());
                break;
            case 11:
                if (this.zzd == null) {
                    this.zzd = zzfzo.zzn();
                }
                list.add(new zzanw(1, 0, this.zze, new zzek(0L), new zzamj(0, this.zzd), 112800));
                break;
            case 12:
                list.add(new zzaoh());
                break;
            case 14:
                list.add(new zzafe(0));
                break;
            case 15:
                zzacr zzacrVarZza2 = zzc.zza(new Object[0]);
                if (zzacrVarZza2 != null) {
                    list.add(zzacrVarZza2);
                }
                break;
            case 16:
                list.add(new zzaej(0, this.zze));
                break;
            case 17:
                list.add(new zzajz());
                break;
            case 18:
                list.add(new zzaom());
                break;
            case 19:
                list.add(new zzaer());
                break;
            case 20:
                list.add(new zzafd());
                break;
            case 21:
                list.add(new zzaeq());
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:142:0x0210  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzacw
    public final synchronized zzacr[] zza(Uri uri, Map map) {
        ArrayList arrayList;
        byte b3;
        int i3;
        int i4;
        try {
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            String str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
            if (str != null) {
                String strZze = zzbg.zze(str);
                switch (strZze.hashCode()) {
                    case -2123537834:
                        if (strZze.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                            b3 = 2;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -1662384011:
                        if (strZze.equals("video/mp2p")) {
                            b3 = Ascii.DC4;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -1662384007:
                        if (strZze.equals("video/mp2t")) {
                            b3 = Ascii.NAK;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -1662095187:
                        if (strZze.equals("video/webm")) {
                            b3 = Ascii.f52482FF;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -1606874997:
                        if (strZze.equals(MimeTypes.AUDIO_AMR_WB)) {
                            b3 = 6;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -1487656890:
                        if (strZze.equals("image/avif")) {
                            b3 = Ascii.f52492US;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -1487464693:
                        if (strZze.equals("image/heic")) {
                            b3 = Ascii.f52488RS;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -1487464690:
                        if (strZze.equals("image/heif")) {
                            b3 = Ascii.f52484GS;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -1487394660:
                        if (strZze.equals("image/jpeg")) {
                            b3 = Ascii.CAN;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -1487018032:
                        if (strZze.equals("image/webp")) {
                            b3 = Ascii.ESC;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -1248337486:
                        if (strZze.equals(MimeTypes.APPLICATION_MP4)) {
                            b3 = Ascii.DC2;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -1079884372:
                        if (strZze.equals("video/x-msvideo")) {
                            b3 = Ascii.f52481EM;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -1004728940:
                        if (strZze.equals(MimeTypes.TEXT_VTT)) {
                            b3 = Ascii.ETB;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -879272239:
                        if (strZze.equals("image/bmp")) {
                            b3 = Ascii.f52483FS;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -879258763:
                        if (strZze.equals("image/png")) {
                            b3 = Ascii.SUB;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -387023398:
                        if (strZze.equals("audio/x-matroska")) {
                            b3 = Ascii.f52493VT;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case -43467528:
                        if (strZze.equals(MimeTypes.APPLICATION_WEBM)) {
                            b3 = Ascii.f52490SO;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 13915911:
                        if (strZze.equals("video/x-flv")) {
                            b3 = 8;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 187078296:
                        if (strZze.equals(MimeTypes.AUDIO_AC3)) {
                            b3 = 0;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 187078297:
                        if (strZze.equals("audio/ac4")) {
                            b3 = 3;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 187078669:
                        if (strZze.equals("audio/amr")) {
                            b3 = 4;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 187090232:
                        if (strZze.equals(MimeTypes.AUDIO_MP4)) {
                            b3 = 17;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 187091926:
                        if (strZze.equals("audio/ogg")) {
                            b3 = 19;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 187099443:
                        if (strZze.equals("audio/wav")) {
                            b3 = Ascii.SYN;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 1331848029:
                        if (strZze.equals(MimeTypes.VIDEO_MP4)) {
                            b3 = Ascii.DLE;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 1503095341:
                        if (strZze.equals(MimeTypes.AUDIO_AMR_NB)) {
                            b3 = 5;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 1504578661:
                        if (strZze.equals(MimeTypes.AUDIO_E_AC3)) {
                            b3 = 1;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 1504619009:
                        if (strZze.equals(MimeTypes.AUDIO_FLAC)) {
                            b3 = 7;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 1504824762:
                        if (strZze.equals("audio/midi")) {
                            b3 = 9;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 1504831518:
                        if (strZze.equals(MimeTypes.AUDIO_MPEG)) {
                            b3 = Ascii.f52489SI;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 1505118770:
                        if (strZze.equals(MimeTypes.AUDIO_WEBM)) {
                            b3 = Ascii.f52480CR;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 2039520277:
                        if (strZze.equals("video/x-matroska")) {
                            b3 = 10;
                        } else {
                            b3 = -1;
                        }
                        break;
                    default:
                        b3 = -1;
                        break;
                }
                switch (b3) {
                    case 0:
                    case 1:
                    case 2:
                        i3 = 0;
                        break;
                    case 3:
                        i3 = 1;
                        break;
                    case 4:
                    case 5:
                    case 6:
                        i3 = 3;
                        break;
                    case 7:
                        i3 = 4;
                        break;
                    case 8:
                        i3 = 5;
                        break;
                    case 9:
                        i3 = 15;
                        break;
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                        i3 = 6;
                        break;
                    case 15:
                        i3 = 7;
                        break;
                    case 16:
                    case 17:
                    case 18:
                        i3 = 8;
                        break;
                    case 19:
                        i3 = 9;
                        break;
                    case 20:
                        i3 = 10;
                        break;
                    case 21:
                        i3 = 11;
                        break;
                    case 22:
                        i3 = 12;
                        break;
                    case 23:
                        i3 = 13;
                        break;
                    case 24:
                        i3 = 14;
                        break;
                    case 25:
                        i3 = 16;
                        break;
                    case 26:
                        i3 = 17;
                        break;
                    case 27:
                        i3 = 18;
                        break;
                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        i3 = 19;
                        break;
                    case 29:
                    case 30:
                        i3 = 20;
                        break;
                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                        i3 = 21;
                        break;
                    default:
                        i3 = -1;
                        break;
                }
            } else {
                i3 = -1;
            }
            if (i3 != -1) {
                zzb(i3, arrayList);
            }
            String lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment == null) {
                i4 = -1;
            } else if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
                i4 = 0;
            } else if (lastPathSegment.endsWith(".ac4")) {
                i4 = 1;
            } else if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
                i4 = 2;
            } else if (lastPathSegment.endsWith(".amr")) {
                i4 = 3;
            } else if (lastPathSegment.endsWith(".flac")) {
                i4 = 4;
            } else if (lastPathSegment.endsWith(".flv")) {
                i4 = 5;
            } else if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
                i4 = 15;
            } else if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
                i4 = 6;
            } else if (lastPathSegment.endsWith(".mp3")) {
                i4 = 7;
            } else if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
                i4 = 8;
            } else if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
                i4 = 9;
            } else if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
                i4 = 10;
            } else if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
                i4 = 11;
            } else if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
                i4 = 12;
            } else if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
                i4 = 13;
            } else if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
                i4 = 14;
            } else if (lastPathSegment.endsWith(".avi")) {
                i4 = 16;
            } else if (lastPathSegment.endsWith(".png")) {
                i4 = 17;
            } else if (lastPathSegment.endsWith(".webp")) {
                i4 = 18;
            } else if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
                i4 = 19;
            } else if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
                i4 = 20;
            } else if (lastPathSegment.endsWith(".avif")) {
                i4 = 21;
            } else {
                i4 = -1;
            }
            if (i4 != -1 && i4 != i3) {
                zzb(i4, arrayList);
            }
            int[] iArr = zza;
            for (int i5 = 0; i5 < 21; i5++) {
                int i6 = iArr[i5];
                if (i6 != i3 && i6 != i4) {
                    zzb(i6, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (zzacr[]) arrayList.toArray(new zzacr[arrayList.size()]);
    }
}
