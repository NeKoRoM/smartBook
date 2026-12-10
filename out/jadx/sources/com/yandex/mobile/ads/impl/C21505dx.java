package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dx */
/* JADX INFO: loaded from: classes9.dex */
public final class C21505dx implements k40 {

    /* JADX INFO: renamed from: a */
    private static final int[] f151698a = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14};

    /* JADX INFO: renamed from: b */
    private static final a f151699b = new a(new a.InterfaceC28395a() { // from class: com.yandex.mobile.ads.impl.qj2
        @Override // com.yandex.mobile.ads.impl.C21505dx.a.InterfaceC28395a
        /* JADX INFO: renamed from: a */
        public final Constructor mo135592a() {
            return C21505dx.m135587b();
        }
    });

    /* JADX INFO: renamed from: c */
    private static final a f151700c = new a(new a.InterfaceC28395a() { // from class: com.yandex.mobile.ads.impl.rj2
        @Override // com.yandex.mobile.ads.impl.C21505dx.a.InterfaceC28395a
        /* JADX INFO: renamed from: a */
        public final Constructor mo135592a() {
            return C21505dx.m135588c();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dx$a */
    /* JADX INFO: loaded from: classes4.dex */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC28395a f151701a;

        /* JADX INFO: renamed from: b */
        private final AtomicBoolean f151702b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dx$a$a, reason: collision with other inner class name */
        public interface InterfaceC28395a {
            @Nullable
            /* JADX INFO: renamed from: a */
            Constructor<? extends g40> mo135592a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC28395a interfaceC28395a) {
            this.f151701a = interfaceC28395a;
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final g40 m135591a(Object... objArr) {
            Constructor<? extends g40> constructorMo135592a;
            synchronized (this.f151702b) {
                if (!this.f151702b.get()) {
                    try {
                        constructorMo135592a = this.f151701a.mo135592a();
                    } catch (ClassNotFoundException unused) {
                        this.f151702b.set(true);
                        constructorMo135592a = null;
                    } catch (Exception e3) {
                        throw new RuntimeException("Error instantiating extension", e3);
                    }
                }
                constructorMo135592a = null;
            }
            if (constructorMo135592a == null) {
                return null;
            }
            try {
                return constructorMo135592a.newInstance(objArr);
            } catch (Exception e4) {
                throw new IllegalStateException("Unexpected error creating extractor", e4);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m135586a(int i3, ArrayList arrayList) {
        switch (i3) {
            case 0:
                arrayList.add(new C22346r());
                break;
            case 1:
                arrayList.add(new C22532u());
                break;
            case 2:
                arrayList.add(new C21397ca());
                break;
            case 3:
                arrayList.add(new C22364rb());
                break;
            case 4:
                g40 g40VarM135591a = f151699b.m135591a(0);
                if (g40VarM135591a == null) {
                    arrayList.add(new w70());
                } else {
                    arrayList.add(g40VarM135591a);
                }
                break;
            case 5:
                arrayList.add(new e80());
                break;
            case 6:
                arrayList.add(new vp0());
                break;
            case 7:
                arrayList.add(new zw0((Object) null));
                break;
            case 8:
                arrayList.add(new q80(Collections.emptyList()));
                arrayList.add(new ax0(0));
                break;
            case 9:
                arrayList.add(new f81());
                break;
            case 10:
                arrayList.add(new rg1(new jy1(0L)));
                break;
            case 11:
                arrayList.add(new f02(0));
                break;
            case 12:
                arrayList.add(new jb2());
                break;
            case 14:
                arrayList.add(new cm0());
                break;
            case 15:
                g40 g40VarM135591a2 = f151700c.m135591a(new Object[0]);
                if (g40VarM135591a2 != null) {
                    arrayList.add(g40VarM135591a2);
                }
                break;
            case 16:
                arrayList.add(new C22371rg());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    /* JADX INFO: renamed from: b */
    public static Constructor<? extends g40> m135587b() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        if (Boolean.TRUE.equals(Class.forName("com.monetization.ads.exo.ext.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("com.monetization.ads.exo.ext.flac.FlacExtractor").asSubclass(g40.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static Constructor<? extends g40> m135588c() throws NoSuchMethodException, ClassNotFoundException {
        return Class.forName("com.monetization.ads.exo.decoder.midi.MidiExtractor").asSubclass(g40.class).getConstructor(null);
    }

    @Override // com.yandex.mobile.ads.impl.k40
    /* JADX INFO: renamed from: a */
    public final synchronized g40[] mo134005a() {
        return mo134006a(Uri.EMPTY, new HashMap());
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0216 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:4:0x0002, B:6:0x0018, B:9:0x001f, B:168:0x0216, B:169:0x0219, B:268:0x0392, B:271:0x0398, B:274:0x039e, B:275:0x03a1, B:276:0x03a3, B:172:0x0221, B:174:0x0229, B:177:0x0233, B:180:0x023e, B:182:0x0246, B:185:0x0250, B:188:0x025b, B:191:0x0266, B:194:0x0271, B:196:0x0279, B:198:0x0281, B:201:0x028b, B:203:0x0299, B:206:0x02a3, B:209:0x02ae, B:211:0x02b6, B:213:0x02c4, B:215:0x02d2, B:218:0x02e2, B:220:0x02f0, B:223:0x02fa, B:225:0x0302, B:227:0x030a, B:229:0x0312, B:232:0x031c, B:234:0x0324, B:237:0x0333, B:239:0x033b, B:242:0x0344, B:244:0x034c, B:247:0x0355, B:249:0x035d, B:252:0x0366, B:16:0x0044, B:42:0x008a, B:43:0x008e, B:149:0x01e7, B:45:0x0093, B:49:0x00a1, B:53:0x00af, B:57:0x00bd, B:61:0x00cb, B:65:0x00d9, B:69:0x00e7, B:73:0x00f5, B:77:0x0103, B:81:0x0111, B:85:0x011f, B:89:0x012d, B:93:0x013b, B:97:0x0149, B:101:0x0157, B:105:0x0165, B:109:0x0173, B:113:0x0181, B:117:0x018f, B:121:0x019a, B:125:0x01a5, B:129:0x01b0, B:133:0x01bb, B:137:0x01c6, B:141:0x01d1, B:145:0x01dc, B:23:0x005a, B:27:0x0065, B:31:0x0070), top: B:281:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x021f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0221 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:4:0x0002, B:6:0x0018, B:9:0x001f, B:168:0x0216, B:169:0x0219, B:268:0x0392, B:271:0x0398, B:274:0x039e, B:275:0x03a1, B:276:0x03a3, B:172:0x0221, B:174:0x0229, B:177:0x0233, B:180:0x023e, B:182:0x0246, B:185:0x0250, B:188:0x025b, B:191:0x0266, B:194:0x0271, B:196:0x0279, B:198:0x0281, B:201:0x028b, B:203:0x0299, B:206:0x02a3, B:209:0x02ae, B:211:0x02b6, B:213:0x02c4, B:215:0x02d2, B:218:0x02e2, B:220:0x02f0, B:223:0x02fa, B:225:0x0302, B:227:0x030a, B:229:0x0312, B:232:0x031c, B:234:0x0324, B:237:0x0333, B:239:0x033b, B:242:0x0344, B:244:0x034c, B:247:0x0355, B:249:0x035d, B:252:0x0366, B:16:0x0044, B:42:0x008a, B:43:0x008e, B:149:0x01e7, B:45:0x0093, B:49:0x00a1, B:53:0x00af, B:57:0x00bd, B:61:0x00cb, B:65:0x00d9, B:69:0x00e7, B:73:0x00f5, B:77:0x0103, B:81:0x0111, B:85:0x011f, B:89:0x012d, B:93:0x013b, B:97:0x0149, B:101:0x0157, B:105:0x0165, B:109:0x0173, B:113:0x0181, B:117:0x018f, B:121:0x019a, B:125:0x01a5, B:129:0x01b0, B:133:0x01bb, B:137:0x01c6, B:141:0x01d1, B:145:0x01dc, B:23:0x005a, B:27:0x0065, B:31:0x0070), top: B:281:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:265:0x038d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0390 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:271:0x0398 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:4:0x0002, B:6:0x0018, B:9:0x001f, B:168:0x0216, B:169:0x0219, B:268:0x0392, B:271:0x0398, B:274:0x039e, B:275:0x03a1, B:276:0x03a3, B:172:0x0221, B:174:0x0229, B:177:0x0233, B:180:0x023e, B:182:0x0246, B:185:0x0250, B:188:0x025b, B:191:0x0266, B:194:0x0271, B:196:0x0279, B:198:0x0281, B:201:0x028b, B:203:0x0299, B:206:0x02a3, B:209:0x02ae, B:211:0x02b6, B:213:0x02c4, B:215:0x02d2, B:218:0x02e2, B:220:0x02f0, B:223:0x02fa, B:225:0x0302, B:227:0x030a, B:229:0x0312, B:232:0x031c, B:234:0x0324, B:237:0x0333, B:239:0x033b, B:242:0x0344, B:244:0x034c, B:247:0x0355, B:249:0x035d, B:252:0x0366, B:16:0x0044, B:42:0x008a, B:43:0x008e, B:149:0x01e7, B:45:0x0093, B:49:0x00a1, B:53:0x00af, B:57:0x00bd, B:61:0x00cb, B:65:0x00d9, B:69:0x00e7, B:73:0x00f5, B:77:0x0103, B:81:0x0111, B:85:0x011f, B:89:0x012d, B:93:0x013b, B:97:0x0149, B:101:0x0157, B:105:0x0165, B:109:0x0173, B:113:0x0181, B:117:0x018f, B:121:0x019a, B:125:0x01a5, B:129:0x01b0, B:133:0x01bb, B:137:0x01c6, B:141:0x01d1, B:145:0x01dc, B:23:0x005a, B:27:0x0065, B:31:0x0070), top: B:281:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x039c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:285:0x03a1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.yandex.mobile.ads.impl.k40
    /* JADX INFO: renamed from: a */
    public final synchronized g40[] mo134006a(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        byte b3;
        byte b4;
        int i3;
        String lastPathSegment;
        int i4;
        int i5;
        try {
            int[] iArr = f151698a;
            arrayList = new ArrayList(16);
            List<String> list = map.get("Content-Type");
            String str = (list == null || list.isEmpty()) ? null : list.get(0);
            int i6 = 2;
            if (str != null) {
                int i7 = xv0.f161071c;
                int iHashCode = str.hashCode();
                if (iHashCode != -1007807498) {
                    if (iHashCode != -586683234) {
                        b3 = (iHashCode == 187090231 && str.equals("audio/mp3")) ? (byte) 2 : (byte) -1;
                    } else if (str.equals("audio/x-wav")) {
                        b3 = 1;
                    }
                } else if (str.equals("audio/x-flac")) {
                    b3 = 0;
                }
                if (b3 == 0) {
                    str = MimeTypes.AUDIO_FLAC;
                } else if (b3 == 1) {
                    str = "audio/wav";
                } else if (b3 == 2) {
                    str = MimeTypes.AUDIO_MPEG;
                }
                switch (str.hashCode()) {
                    case -2123537834:
                        b4 = str.equals(MimeTypes.AUDIO_E_AC3_JOC) ? (byte) 0 : (byte) -1;
                        break;
                    case -1662384011:
                        if (str.equals("video/mp2p")) {
                            b4 = 1;
                        }
                        break;
                    case -1662384007:
                        if (str.equals("video/mp2t")) {
                            b4 = 2;
                        }
                        break;
                    case -1662095187:
                        if (str.equals("video/webm")) {
                            b4 = 3;
                        }
                        break;
                    case -1606874997:
                        if (str.equals(MimeTypes.AUDIO_AMR_WB)) {
                            b4 = 4;
                        }
                        break;
                    case -1487394660:
                        if (str.equals("image/jpeg")) {
                            b4 = 5;
                        }
                        break;
                    case -1248337486:
                        if (str.equals(MimeTypes.APPLICATION_MP4)) {
                            b4 = 6;
                        }
                        break;
                    case -1079884372:
                        if (str.equals("video/x-msvideo")) {
                            b4 = 7;
                        }
                        break;
                    case -1004728940:
                        if (str.equals(MimeTypes.TEXT_VTT)) {
                            b4 = 8;
                        }
                        break;
                    case -387023398:
                        if (str.equals("audio/x-matroska")) {
                            b4 = 9;
                        }
                        break;
                    case -43467528:
                        if (str.equals(MimeTypes.APPLICATION_WEBM)) {
                            b4 = 10;
                        }
                        break;
                    case 13915911:
                        if (str.equals("video/x-flv")) {
                            b4 = Ascii.f52493VT;
                        }
                        break;
                    case 187078296:
                        if (str.equals(MimeTypes.AUDIO_AC3)) {
                            b4 = Ascii.f52482FF;
                        }
                        break;
                    case 187078297:
                        if (str.equals("audio/ac4")) {
                            b4 = Ascii.f52480CR;
                        }
                        break;
                    case 187078669:
                        if (str.equals("audio/amr")) {
                            b4 = Ascii.f52490SO;
                        }
                        break;
                    case 187090232:
                        if (str.equals(MimeTypes.AUDIO_MP4)) {
                            b4 = Ascii.f52489SI;
                        }
                        break;
                    case 187091926:
                        if (str.equals("audio/ogg")) {
                            b4 = Ascii.DLE;
                        }
                        break;
                    case 187099443:
                        if (str.equals("audio/wav")) {
                            b4 = 17;
                        }
                        break;
                    case 1331848029:
                        if (str.equals(MimeTypes.VIDEO_MP4)) {
                            b4 = Ascii.DC2;
                        }
                        break;
                    case 1503095341:
                        if (str.equals(MimeTypes.AUDIO_AMR_NB)) {
                            b4 = 19;
                        }
                        break;
                    case 1504578661:
                        if (str.equals(MimeTypes.AUDIO_E_AC3)) {
                            b4 = Ascii.DC4;
                        }
                        break;
                    case 1504619009:
                        if (str.equals(MimeTypes.AUDIO_FLAC)) {
                            b4 = Ascii.NAK;
                        }
                        break;
                    case 1504824762:
                        if (str.equals("audio/midi")) {
                            b4 = Ascii.SYN;
                        }
                        break;
                    case 1504831518:
                        if (str.equals(MimeTypes.AUDIO_MPEG)) {
                            b4 = Ascii.ETB;
                        }
                        break;
                    case 1505118770:
                        if (str.equals(MimeTypes.AUDIO_WEBM)) {
                            b4 = Ascii.CAN;
                        }
                        break;
                    case 2039520277:
                        if (str.equals("video/x-matroska")) {
                            b4 = Ascii.f52481EM;
                        }
                        break;
                    default:
                        break;
                }
                switch (b4) {
                    case 0:
                    case 12:
                    case 20:
                        i3 = 0;
                        break;
                    case 1:
                        i3 = 10;
                        break;
                    case 2:
                        i3 = 11;
                        break;
                    case 3:
                    case 9:
                    case 10:
                    case 24:
                    case 25:
                        i3 = 6;
                        break;
                    case 4:
                    case 14:
                    case 19:
                        i3 = 3;
                        break;
                    case 5:
                        i3 = 14;
                        break;
                    case 6:
                    case 15:
                    case 18:
                        i3 = 8;
                        break;
                    case 7:
                        i3 = 16;
                        break;
                    case 8:
                        i3 = 13;
                        break;
                    case 11:
                        i3 = 5;
                        break;
                    case 13:
                        i3 = 1;
                        break;
                    case 16:
                        i3 = 9;
                        break;
                    case 17:
                        i3 = 12;
                        break;
                    case 21:
                        i3 = 4;
                        break;
                    case 22:
                        i3 = 15;
                        break;
                    case 23:
                        i3 = 7;
                        break;
                }
                if (i3 != -1) {
                    m135586a(i3, arrayList);
                }
                lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    if (!lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
                        i6 = 0;
                    } else if (lastPathSegment.endsWith(".ac4")) {
                        i6 = 1;
                    } else if (!lastPathSegment.endsWith(".adts") && !lastPathSegment.endsWith(".aac")) {
                        if (lastPathSegment.endsWith(".amr")) {
                            i6 = 3;
                        } else if (lastPathSegment.endsWith(".flac")) {
                            i6 = 4;
                        } else if (lastPathSegment.endsWith(".flv")) {
                            i6 = 5;
                        } else if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
                            i6 = 15;
                        } else if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
                            i6 = 6;
                        } else if (lastPathSegment.endsWith(".mp3")) {
                            i6 = 7;
                        } else if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
                            i6 = 8;
                        } else if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
                            i6 = 9;
                        } else if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
                            i6 = 10;
                        } else if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
                            i6 = 11;
                        } else if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
                            i6 = 12;
                        } else if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
                            i6 = 13;
                        } else if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
                            i6 = 14;
                        } else if (lastPathSegment.endsWith(".avi")) {
                            i6 = 16;
                        }
                    }
                    if (i6 != -1 && i6 != i3) {
                        m135586a(i6, arrayList);
                    }
                    for (i4 = 0; i4 < 16; i4++) {
                        i5 = iArr[i4];
                        if (i5 == i3 && i5 != i6) {
                            m135586a(i5, arrayList);
                        }
                    }
                }
                i6 = -1;
                if (i6 != -1) {
                    m135586a(i6, arrayList);
                }
                while (i4 < 16) {
                    i5 = iArr[i4];
                    if (i5 == i3) {
                    }
                }
            }
            i3 = -1;
            if (i3 != -1) {
                m135586a(i3, arrayList);
            }
            lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                if (lastPathSegment.endsWith(".ac3")) {
                    i6 = 0;
                } else {
                    i6 = 0;
                }
                if (i6 != -1) {
                    m135586a(i6, arrayList);
                }
                while (i4 < 16) {
                    i5 = iArr[i4];
                    if (i5 == i3) {
                    }
                }
            }
            i6 = -1;
            if (i6 != -1) {
                m135586a(i6, arrayList);
            }
            while (i4 < 16) {
                i5 = iArr[i4];
                if (i5 == i3) {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (g40[]) arrayList.toArray(new g40[arrayList.size()]);
    }
}
