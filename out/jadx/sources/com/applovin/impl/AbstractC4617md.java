package com.applovin.impl;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: renamed from: com.applovin.impl.md */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC4617md {

    /* JADX INFO: renamed from: a */
    private static final Pattern f56294a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b */
    private static final HashMap f56295b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static int f56296c = -1;

    /* JADX INFO: renamed from: com.applovin.impl.md$b */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class b {

        /* JADX INFO: renamed from: a */
        public final String f56297a;

        /* JADX INFO: renamed from: b */
        public final boolean f56298b;

        /* JADX INFO: renamed from: c */
        public final boolean f56299c;

        public b(String str, boolean z2, boolean z3) {
            this.f56297a = str;
            this.f56298b = z2;
            this.f56299c = z3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return TextUtils.equals(this.f56297a, bVar.f56297a) && this.f56298b == bVar.f56298b && this.f56299c == bVar.f56299c;
        }

        public int hashCode() {
            return ((((this.f56297a.hashCode() + 31) * 31) + (this.f56298b ? 1231 : 1237)) * 31) + (this.f56299c ? 1231 : 1237);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.md$c */
    /* JADX INFO: loaded from: classes12.dex */
    public static class c extends Exception {
        private c(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.md$d */
    private interface d {
        /* JADX INFO: renamed from: a */
        int mo49731a();

        /* JADX INFO: renamed from: a */
        MediaCodecInfo mo49732a(int i3);

        /* JADX INFO: renamed from: a */
        boolean mo49733a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: b */
        boolean mo49734b();

        /* JADX INFO: renamed from: b */
        boolean mo49735b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);
    }

    /* JADX INFO: renamed from: com.applovin.impl.md$e */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class e implements d {
        private e() {
        }

        @Override // com.applovin.impl.AbstractC4617md.d
        /* JADX INFO: renamed from: a */
        public int mo49731a() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.applovin.impl.AbstractC4617md.d
        /* JADX INFO: renamed from: a */
        public MediaCodecInfo mo49732a(int i3) {
            return MediaCodecList.getCodecInfoAt(i3);
        }

        @Override // com.applovin.impl.AbstractC4617md.d
        /* JADX INFO: renamed from: a */
        public boolean mo49733a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // com.applovin.impl.AbstractC4617md.d
        /* JADX INFO: renamed from: b */
        public boolean mo49734b() {
            return false;
        }

        @Override // com.applovin.impl.AbstractC4617md.d
        /* JADX INFO: renamed from: b */
        public boolean mo49735b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.md$f */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class f implements d {

        /* JADX INFO: renamed from: a */
        private final int f56300a;

        /* JADX INFO: renamed from: b */
        private MediaCodecInfo[] f56301b;

        public f(boolean z2, boolean z3) {
            this.f56300a = (z2 || z3) ? 1 : 0;
        }

        /* JADX INFO: renamed from: c */
        private void m49736c() {
            if (this.f56301b == null) {
                this.f56301b = new MediaCodecList(this.f56300a).getCodecInfos();
            }
        }

        @Override // com.applovin.impl.AbstractC4617md.d
        /* JADX INFO: renamed from: a */
        public int mo49731a() {
            m49736c();
            return this.f56301b.length;
        }

        @Override // com.applovin.impl.AbstractC4617md.d
        /* JADX INFO: renamed from: a */
        public MediaCodecInfo mo49732a(int i3) {
            m49736c();
            return this.f56301b[i3];
        }

        @Override // com.applovin.impl.AbstractC4617md.d
        /* JADX INFO: renamed from: a */
        public boolean mo49733a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // com.applovin.impl.AbstractC4617md.d
        /* JADX INFO: renamed from: b */
        public boolean mo49734b() {
            return true;
        }

        @Override // com.applovin.impl.AbstractC4617md.d
        /* JADX INFO: renamed from: b */
        public boolean mo49735b(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.applovin.impl.md$g */
    /* JADX INFO: loaded from: classes11.dex */
    interface g {
        /* JADX INFO: renamed from: a */
        int mo45730a(Object obj);
    }

    /* JADX INFO: renamed from: a */
    private static int m49688a(int i3) {
        switch (i3) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return C13781a.f101803n;
            case 12:
                return 4096;
            case 13:
                return Segment.SIZE;
            case 14:
                return Http2.INITIAL_MAX_FRAME_SIZE;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m49689a(C4318e9 c4318e9, C4506jd c4506jd) {
        try {
            return c4506jd.m49009b(c4318e9) ? 1 : 0;
        } catch (c unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m49690a(C4506jd c4506jd) {
        String str = c4506jd.f55459a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (AbstractC5288xp.f60487a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m49691a(g gVar, Object obj, Object obj2) {
        return gVar.mo45730a(obj2) - gVar.mo45730a(obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX INFO: renamed from: a */
    public static Pair m49692a(C4318e9 c4318e9) {
        byte b3 = 0;
        String str = c4318e9.f54143j;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(c4318e9.f54146m)) {
            return m49714c(c4318e9.f54143j, strArrSplit);
        }
        String str2 = strArrSplit[0];
        str2.hashCode();
        switch (str2.hashCode()) {
            case 3004662:
                if (!str2.equals("av01")) {
                    b3 = -1;
                }
                break;
            case 3006243:
                if (!str2.equals("avc1")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 3006244:
                if (!str2.equals("avc2")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 3199032:
                if (!str2.equals("hev1")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 3214780:
                if (!str2.equals("hvc1")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 3356560:
                if (!str2.equals("mp4a")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 3624515:
                if (!str2.equals("vp09")) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                return m49694a(c4318e9.f54143j, strArrSplit, c4318e9.f54158y);
            case 1:
            case 2:
                return m49708b(c4318e9.f54143j, strArrSplit);
            case 3:
            case 4:
                return m49719d(c4318e9.f54143j, strArrSplit);
            case 5:
                return m49693a(c4318e9.f54143j, strArrSplit);
            case 6:
                return m49723e(c4318e9.f54143j, strArrSplit);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Pair m49693a(String str, String[] strArr) {
        int iM49721e;
        if (strArr.length != 3) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if (MimeTypes.AUDIO_AAC.equals(AbstractC4435hf.m48532a(Integer.parseInt(strArr[1], 16))) && (iM49721e = m49721e(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair(Integer.valueOf(iM49721e), 0);
            }
        } catch (NumberFormatException unused) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static Pair m49694a(String str, String[] strArr, C4899r3 c4899r3) {
        int i3;
        if (strArr.length < 4) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i4 = 1;
        try {
            int i5 = Integer.parseInt(strArr[1]);
            int i6 = Integer.parseInt(strArr[2].substring(0, 2));
            int i7 = Integer.parseInt(strArr[3]);
            if (i5 != 0) {
                AbstractC4791oc.m50452d("MediaCodecUtil", "Unknown AV1 profile: " + i5);
                return null;
            }
            if (i7 != 8 && i7 != 10) {
                AbstractC4791oc.m50452d("MediaCodecUtil", "Unknown AV1 bit depth: " + i7);
                return null;
            }
            if (i7 != 8) {
                i4 = (c4899r3 == null || !(c4899r3.f57663d != null || (i3 = c4899r3.f57662c) == 7 || i3 == 6)) ? 2 : 4096;
            }
            int iM49688a = m49688a(i6);
            if (iM49688a != -1) {
                return new Pair(Integer.valueOf(i4), Integer.valueOf(iM49688a));
            }
            AbstractC4791oc.m50452d("MediaCodecUtil", "Unknown AV1 level: " + i6);
            return null;
        } catch (NumberFormatException unused) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4506jd m49695a() {
        return m49696a(MimeTypes.AUDIO_RAW, false, false);
    }

    /* JADX INFO: renamed from: a */
    public static C4506jd m49696a(String str, boolean z2, boolean z3) {
        List listM49710b = m49710b(str, z2, z3);
        if (listM49710b.isEmpty()) {
            return null;
        }
        return (C4506jd) listM49710b.get(0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private static Integer m49697a(String str) {
        if (str == null) {
            return null;
        }
        byte b3 = -1;
        switch (str.hashCode()) {
            case 1537:
                if (str.equals("01")) {
                    b3 = 0;
                }
                break;
            case 1538:
                if (str.equals("02")) {
                    b3 = 1;
                }
                break;
            case 1539:
                if (str.equals("03")) {
                    b3 = 2;
                }
                break;
            case 1540:
                if (str.equals("04")) {
                    b3 = 3;
                }
                break;
            case 1541:
                if (str.equals("05")) {
                    b3 = 4;
                }
                break;
            case 1542:
                if (str.equals("06")) {
                    b3 = 5;
                }
                break;
            case 1543:
                if (str.equals("07")) {
                    b3 = 6;
                }
                break;
            case 1544:
                if (str.equals("08")) {
                    b3 = 7;
                }
                break;
            case 1545:
                if (str.equals("09")) {
                    b3 = 8;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    b3 = 9;
                }
                break;
            case 1568:
                if (str.equals("11")) {
                    b3 = 10;
                }
                break;
            case 1569:
                if (str.equals("12")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1570:
                if (str.equals("13")) {
                    b3 = Ascii.f52482FF;
                }
                break;
        }
        switch (b3) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return Integer.valueOf(C13781a.f101803n);
            case 12:
                return 4096;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m49698a(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals(MimeTypes.AUDIO_ALAC) && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals(MimeTypes.AUDIO_FLAC) && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0105 A[Catch: Exception -> 0x012e, TRY_ENTER, TryCatch #1 {Exception -> 0x012e, blocks: (B:3:0x0008, B:5:0x001b, B:61:0x0124, B:8:0x002d, B:11:0x0038, B:55:0x00fd, B:58:0x0105, B:60:0x010b, B:64:0x0130, B:65:0x0153), top: B:71:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    /* JADX WARN: Code duplicated, block: B:83:0x0130 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    private static ArrayList m49699a(b bVar, d dVar) throws c {
        String strM49698a;
        String str;
        int i3;
        boolean z2;
        int i4;
        b bVar2 = bVar;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = bVar2.f56297a;
            int iMo49731a = dVar.mo49731a();
            boolean zMo49734b = dVar.mo49734b();
            int i5 = 0;
            while (i5 < iMo49731a) {
                MediaCodecInfo mediaCodecInfoMo49732a = dVar.mo49732a(i5);
                if (m49703a(mediaCodecInfoMo49732a)) {
                    i3 = i5;
                    z2 = zMo49734b;
                    i4 = iMo49731a;
                } else {
                    String name = mediaCodecInfoMo49732a.getName();
                    if (m49704a(mediaCodecInfoMo49732a, name, zMo49734b, str2) && (strM49698a = m49698a(mediaCodecInfoMo49732a, name, str2)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoMo49732a.getCapabilitiesForType(strM49698a);
                            boolean zMo49735b = dVar.mo49735b("tunneled-playback", strM49698a, capabilitiesForType);
                            boolean zMo49733a = dVar.mo49733a("tunneled-playback", strM49698a, capabilitiesForType);
                            boolean z3 = bVar2.f56299c;
                            if ((z3 || !zMo49733a) && (!z3 || zMo49735b)) {
                                boolean zMo49735b2 = dVar.mo49735b("secure-playback", strM49698a, capabilitiesForType);
                                boolean zMo49733a2 = dVar.mo49733a("secure-playback", strM49698a, capabilitiesForType);
                                boolean z4 = bVar2.f56298b;
                                if ((z4 || !zMo49733a2) && (!z4 || zMo49735b2)) {
                                    boolean zM49716c = m49716c(mediaCodecInfoMo49732a);
                                    boolean zM49724e = m49724e(mediaCodecInfoMo49732a);
                                    boolean zM49729g = m49729g(mediaCodecInfoMo49732a);
                                    if (zMo49734b && bVar2.f56298b == zMo49735b2) {
                                        i3 = i5;
                                        z2 = zMo49734b;
                                        i4 = iMo49731a;
                                        arrayList.add(C4506jd.m48986a(name, str2, strM49698a, capabilitiesForType, zM49716c, zM49724e, zM49729g, false, false));
                                    } else {
                                        if (!zMo49734b) {
                                            try {
                                                if (!bVar2.f56298b) {
                                                    i3 = i5;
                                                    z2 = zMo49734b;
                                                    i4 = iMo49731a;
                                                    try {
                                                        arrayList.add(C4506jd.m48986a(name, str2, strM49698a, capabilitiesForType, zM49716c, zM49724e, zM49729g, false, false));
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        str = name;
                                                        if (AbstractC5288xp.f60487a <= 23) {
                                                        }
                                                        AbstractC4791oc.m50447b("MediaCodecUtil", "Failed to query codec " + str + " (" + strM49698a + ")");
                                                        throw e;
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                i3 = i5;
                                                z2 = zMo49734b;
                                                i4 = iMo49731a;
                                                str = name;
                                                if (AbstractC5288xp.f60487a <= 23 || arrayList.isEmpty()) {
                                                    AbstractC4791oc.m50447b("MediaCodecUtil", "Failed to query codec " + str + " (" + strM49698a + ")");
                                                    throw e;
                                                }
                                                AbstractC4791oc.m50447b("MediaCodecUtil", "Skipping codec " + str + " (failed to query capabilities)");
                                                i5 = i3 + 1;
                                                bVar2 = bVar;
                                                iMo49731a = i4;
                                                zMo49734b = z2;
                                            }
                                        }
                                        strM49698a = strM49698a;
                                        i3 = i5;
                                        z2 = zMo49734b;
                                        i4 = iMo49731a;
                                        if (!z2 && zMo49735b2) {
                                            StringBuilder sb = new StringBuilder();
                                            try {
                                                sb.append(name);
                                                sb.append(".secure");
                                                str = name;
                                                try {
                                                    arrayList.add(C4506jd.m48986a(sb.toString(), str2, strM49698a, capabilitiesForType, zM49716c, zM49724e, zM49729g, false, true));
                                                    return arrayList;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    if (AbstractC5288xp.f60487a <= 23) {
                                                    }
                                                    AbstractC4791oc.m50447b("MediaCodecUtil", "Failed to query codec " + str + " (" + strM49698a + ")");
                                                    throw e;
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                str = name;
                                            }
                                        }
                                    }
                                } else {
                                    i3 = i5;
                                    z2 = zMo49734b;
                                    i4 = iMo49731a;
                                }
                            } else {
                                i3 = i5;
                                z2 = zMo49734b;
                                i4 = iMo49731a;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            strM49698a = strM49698a;
                            str = name;
                            i3 = i5;
                            z2 = zMo49734b;
                            i4 = iMo49731a;
                        }
                    } else {
                        i3 = i5;
                        z2 = zMo49734b;
                        i4 = iMo49731a;
                    }
                }
                i5 = i3 + 1;
                bVar2 = bVar;
                iMo49731a = i4;
                zMo49734b = z2;
            }
            return arrayList;
        } catch (Exception e8) {
            throw new c(e8);
        }
    }

    /* JADX INFO: renamed from: a */
    public static List m49700a(List list, final C4318e9 c4318e9) {
        ArrayList arrayList = new ArrayList(list);
        m49702a(arrayList, new g() { // from class: com.applovin.impl.c00
            @Override // com.applovin.impl.AbstractC4617md.g
            /* JADX INFO: renamed from: a */
            public final int mo45730a(Object obj) {
                return AbstractC4617md.m49689a(c4318e9, (C4506jd) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static void m49701a(String str, List list) {
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            if (AbstractC5288xp.f60487a < 26 && AbstractC5288xp.f60488b.equals("R9") && list.size() == 1 && ((C4506jd) list.get(0)).f55459a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(C4506jd.m48986a("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, true, false, false, false));
            }
            m49702a(list, new g() { // from class: com.applovin.impl.a00
                @Override // com.applovin.impl.AbstractC4617md.g
                /* JADX INFO: renamed from: a */
                public final int mo45730a(Object obj) {
                    return AbstractC4617md.m49690a((C4506jd) obj);
                }
            });
        }
        int i3 = AbstractC5288xp.f60487a;
        if (i3 < 21 && list.size() > 1) {
            String str2 = ((C4506jd) list.get(0)).f55459a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                m49702a(list, new g() { // from class: com.applovin.impl.b00
                    @Override // com.applovin.impl.AbstractC4617md.g
                    /* JADX INFO: renamed from: a */
                    public final int mo45730a(Object obj) {
                        return AbstractC4617md.m49707b((C4506jd) obj);
                    }
                });
            }
        }
        if (i3 >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((C4506jd) list.get(0)).f55459a)) {
            return;
        }
        list.add((C4506jd) list.remove(0));
    }

    /* JADX INFO: renamed from: a */
    private static void m49702a(List list, final g gVar) {
        Collections.sort(list, new Comparator() { // from class: com.applovin.impl.zz
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC4617md.m49691a(gVar, obj, obj2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private static boolean m49703a(MediaCodecInfo mediaCodecInfo) {
        return AbstractC5288xp.f60487a >= 29 && m49711b(mediaCodecInfo);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m49704a(MediaCodecInfo mediaCodecInfo, String str, boolean z2, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z2 && str.endsWith(".secure"))) {
            return false;
        }
        int i3 = AbstractC5288xp.f60487a;
        if (i3 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i3 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = AbstractC5288xp.f60488b;
            if ("a70".equals(str3) || ("Xiaomi".equals(AbstractC5288xp.f60489c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i3 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = AbstractC5288xp.f60488b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i3 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = AbstractC5288xp.f60488b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i3 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(AbstractC5288xp.f60489c))) {
            String str6 = AbstractC5288xp.f60488b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i3 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(AbstractC5288xp.f60489c)) {
            String str7 = AbstractC5288xp.f60488b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i3 <= 19 && AbstractC5288xp.f60488b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (MimeTypes.AUDIO_E_AC3_JOC.equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static int m49705b() {
        if (f56296c == -1) {
            int iMax = 0;
            C4506jd c4506jdM49696a = m49696a("video/avc", false, false);
            if (c4506jdM49696a != null) {
                MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM49006a = c4506jdM49696a.m49006a();
                int length = codecProfileLevelArrM49006a.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(m49712c(codecProfileLevelArrM49006a[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, AbstractC5288xp.f60487a >= 21 ? 345600 : 172800);
            }
            f56296c = iMax;
        }
        return f56296c;
    }

    /* JADX INFO: renamed from: b */
    private static int m49706b(int i3) {
        switch (i3) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i3) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i3) {
                            case 30:
                                return 256;
                            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i3) {
                                    case 40:
                                        return C13781a.f101803n;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return Segment.SIZE;
                                    default:
                                        switch (i3) {
                                            case 50:
                                                return Http2.INITIAL_MAX_FRAME_SIZE;
                                            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                                return 32768;
                                            case IronSourceConstants.SET_USER_ID /* 52 */:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m49707b(C4506jd c4506jd) {
        return c4506jd.f55459a.startsWith("OMX.google") ? 1 : 0;
    }

    /* JADX INFO: renamed from: b */
    private static Pair m49708b(String str, String[] strArr) {
        int i3;
        int i4;
        if (strArr.length < 2) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i4 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i3 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i5 = Integer.parseInt(strArr[1]);
                i3 = Integer.parseInt(strArr[2]);
                i4 = i5;
            }
            int iM49717d = m49717d(i4);
            if (iM49717d == -1) {
                AbstractC4791oc.m50452d("MediaCodecUtil", "Unknown AVC profile: " + i4);
                return null;
            }
            int iM49706b = m49706b(i3);
            if (iM49706b != -1) {
                return new Pair(Integer.valueOf(iM49717d), Integer.valueOf(iM49706b));
            }
            AbstractC4791oc.m50452d("MediaCodecUtil", "Unknown AVC level: " + i3);
            return null;
        } catch (NumberFormatException unused) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static Integer m49709b(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "00":
                return 1;
            case "01":
                return 2;
            case "02":
                return 4;
            case "03":
                return 8;
            case "04":
                return 16;
            case "05":
                return 32;
            case "06":
                return 64;
            case "07":
                return 128;
            case "08":
                return 256;
            case "09":
                return 512;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized List m49710b(String str, boolean z2, boolean z3) {
        try {
            b bVar = new b(str, z2, z3);
            HashMap map = f56295b;
            List list = (List) map.get(bVar);
            if (list != null) {
                return list;
            }
            int i3 = AbstractC5288xp.f60487a;
            ArrayList arrayListM49699a = m49699a(bVar, i3 >= 21 ? new f(z2, z3) : new e());
            if (z2 && arrayListM49699a.isEmpty() && 21 <= i3 && i3 <= 23) {
                arrayListM49699a = m49699a(bVar, new e());
                if (!arrayListM49699a.isEmpty()) {
                    AbstractC4791oc.m50452d("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((C4506jd) arrayListM49699a.get(0)).f55459a);
                }
            }
            m49701a(str, arrayListM49699a);
            List listUnmodifiableList = Collections.unmodifiableList(arrayListM49699a);
            map.put(bVar, listUnmodifiableList);
            return listUnmodifiableList;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m49711b(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    /* JADX INFO: renamed from: c */
    private static int m49712c(int i3) {
        if (i3 == 1 || i3 == 2) {
            return 25344;
        }
        switch (i3) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case C13781a.f101803n /* 2048 */:
            case 4096:
                return 2097152;
            case Segment.SIZE /* 8192 */:
                return 2228224;
            case Http2.INITIAL_MAX_FRAME_SIZE /* 16384 */:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    private static Pair m49714c(String str, String[] strArr) {
        if (strArr.length < 3) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f56294a.matcher(strArr[1]);
        if (!matcher.matches()) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numM49709b = m49709b(strGroup);
        if (numM49709b == null) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numM49697a = m49697a(str2);
        if (numM49697a != null) {
            return new Pair(numM49709b, numM49697a);
        }
        AbstractC4791oc.m50452d("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c */
    private static Integer m49715c(String str) {
        if (str == null) {
            return null;
        }
        byte b3 = -1;
        switch (str.hashCode()) {
            case 70821:
                if (str.equals("H30")) {
                    b3 = 0;
                }
                break;
            case 70914:
                if (str.equals("H60")) {
                    b3 = 1;
                }
                break;
            case 70917:
                if (str.equals("H63")) {
                    b3 = 2;
                }
                break;
            case 71007:
                if (str.equals("H90")) {
                    b3 = 3;
                }
                break;
            case 71010:
                if (str.equals("H93")) {
                    b3 = 4;
                }
                break;
            case 74665:
                if (str.equals("L30")) {
                    b3 = 5;
                }
                break;
            case 74758:
                if (str.equals("L60")) {
                    b3 = 6;
                }
                break;
            case 74761:
                if (str.equals("L63")) {
                    b3 = 7;
                }
                break;
            case 74851:
                if (str.equals("L90")) {
                    b3 = 8;
                }
                break;
            case 74854:
                if (str.equals("L93")) {
                    b3 = 9;
                }
                break;
            case 2193639:
                if (str.equals("H120")) {
                    b3 = 10;
                }
                break;
            case 2193642:
                if (str.equals("H123")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 2193732:
                if (str.equals("H150")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 2193735:
                if (str.equals("H153")) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 2193738:
                if (str.equals("H156")) {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 2193825:
                if (str.equals("H180")) {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 2193828:
                if (str.equals("H183")) {
                    b3 = Ascii.DLE;
                }
                break;
            case 2193831:
                if (str.equals("H186")) {
                    b3 = 17;
                }
                break;
            case 2312803:
                if (str.equals("L120")) {
                    b3 = Ascii.DC2;
                }
                break;
            case 2312806:
                if (str.equals("L123")) {
                    b3 = 19;
                }
                break;
            case 2312896:
                if (str.equals("L150")) {
                    b3 = Ascii.DC4;
                }
                break;
            case 2312899:
                if (str.equals("L153")) {
                    b3 = Ascii.NAK;
                }
                break;
            case 2312902:
                if (str.equals("L156")) {
                    b3 = Ascii.SYN;
                }
                break;
            case 2312989:
                if (str.equals("L180")) {
                    b3 = Ascii.ETB;
                }
                break;
            case 2312992:
                if (str.equals("L183")) {
                    b3 = Ascii.CAN;
                }
                break;
            case 2312995:
                if (str.equals("L186")) {
                    b3 = Ascii.f52481EM;
                }
                break;
        }
        switch (b3) {
            case 0:
                return 2;
            case 1:
                return 8;
            case 2:
                return 32;
            case 3:
                return 128;
            case 4:
                return 512;
            case 5:
                return 1;
            case 6:
                return 4;
            case 7:
                return 16;
            case 8:
                return 64;
            case 9:
                return 256;
            case 10:
                return Integer.valueOf(C13781a.f101803n);
            case 11:
                return Integer.valueOf(Segment.SIZE);
            case 12:
                return 32768;
            case 13:
                return 131072;
            case 14:
                return 524288;
            case 15:
                return 2097152;
            case 16:
                return 8388608;
            case 17:
                return 33554432;
            case 18:
                return 1024;
            case 19:
                return 4096;
            case 20:
                return Integer.valueOf(Http2.INITIAL_MAX_FRAME_SIZE);
            case 21:
                return 65536;
            case 22:
                return 262144;
            case 23:
                return Integer.valueOf(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
            case 24:
                return 4194304;
            case 25:
                return 16777216;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m49716c(MediaCodecInfo mediaCodecInfo) {
        return AbstractC5288xp.f60487a >= 29 ? m49720d(mediaCodecInfo) : !m49724e(mediaCodecInfo);
    }

    /* JADX INFO: renamed from: d */
    private static int m49717d(int i3) {
        if (i3 == 66) {
            return 1;
        }
        if (i3 == 77) {
            return 2;
        }
        if (i3 == 88) {
            return 4;
        }
        if (i3 == 100) {
            return 8;
        }
        if (i3 == 110) {
            return 16;
        }
        if (i3 != 122) {
            return i3 != 244 ? -1 : 64;
        }
        return 32;
    }

    /* JADX INFO: renamed from: d */
    private static Pair m49719d(String str, String[] strArr) {
        if (strArr.length < 4) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i3 = 1;
        Matcher matcher = f56294a.matcher(strArr[1]);
        if (!matcher.matches()) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                AbstractC4791oc.m50452d("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
            i3 = 2;
        }
        String str2 = strArr[3];
        Integer numM49715c = m49715c(str2);
        if (numM49715c != null) {
            return new Pair(Integer.valueOf(i3), numM49715c);
        }
        AbstractC4791oc.m50452d("MediaCodecUtil", "Unknown HEVC level string: " + str2);
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m49720d(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    /* JADX INFO: renamed from: e */
    private static int m49721e(int i3) {
        int i4 = 17;
        if (i3 != 17) {
            i4 = 20;
            if (i3 != 20) {
                i4 = 23;
                if (i3 != 23) {
                    i4 = 29;
                    if (i3 != 29) {
                        i4 = 39;
                        if (i3 != 39) {
                            i4 = 42;
                            if (i3 != 42) {
                                switch (i3) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: e */
    private static Pair m49723e(String str, String[] strArr) {
        if (strArr.length < 3) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i3 = Integer.parseInt(strArr[1]);
            int i4 = Integer.parseInt(strArr[2]);
            int iM49728g = m49728g(i3);
            if (iM49728g == -1) {
                AbstractC4791oc.m50452d("MediaCodecUtil", "Unknown VP9 profile: " + i3);
                return null;
            }
            int iM49725f = m49725f(i4);
            if (iM49725f != -1) {
                return new Pair(Integer.valueOf(iM49728g), Integer.valueOf(iM49725f));
            }
            AbstractC4791oc.m50452d("MediaCodecUtil", "Unknown VP9 level: " + i4);
            return null;
        } catch (NumberFormatException unused) {
            AbstractC4791oc.m50452d("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private static boolean m49724e(MediaCodecInfo mediaCodecInfo) {
        if (AbstractC5288xp.f60487a >= 29) {
            return m49727f(mediaCodecInfo);
        }
        String lowerCase = Ascii.toLowerCase(mediaCodecInfo.getName());
        if (lowerCase.startsWith("arc.")) {
            return false;
        }
        return lowerCase.startsWith("omx.google.") || lowerCase.startsWith("omx.ffmpeg.") || (lowerCase.startsWith("omx.sec.") && lowerCase.contains(".sw.")) || lowerCase.equals("omx.qcom.video.decoder.hevcswvdec") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("c2.google.") || !(lowerCase.startsWith("omx.") || lowerCase.startsWith("c2."));
    }

    /* JADX INFO: renamed from: f */
    private static int m49725f(int i3) {
        if (i3 == 10) {
            return 1;
        }
        if (i3 == 11) {
            return 2;
        }
        if (i3 == 20) {
            return 4;
        }
        if (i3 == 21) {
            return 8;
        }
        if (i3 == 30) {
            return 16;
        }
        if (i3 == 31) {
            return 32;
        }
        if (i3 == 40) {
            return 64;
        }
        if (i3 == 41) {
            return 128;
        }
        if (i3 == 50) {
            return 256;
        }
        if (i3 == 51) {
            return 512;
        }
        switch (i3) {
            case C13864o6.f102389f /* 60 */:
                return C13781a.f101803n;
            case 61:
                return 4096;
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                return Segment.SIZE;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: f */
    private static boolean m49727f(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    /* JADX INFO: renamed from: g */
    private static int m49728g(int i3) {
        if (i3 == 0) {
            return 1;
        }
        if (i3 == 1) {
            return 2;
        }
        if (i3 != 2) {
            return i3 != 3 ? -1 : 8;
        }
        return 4;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m49729g(MediaCodecInfo mediaCodecInfo) {
        if (AbstractC5288xp.f60487a >= 29) {
            return m49730h(mediaCodecInfo);
        }
        String lowerCase = Ascii.toLowerCase(mediaCodecInfo.getName());
        return (lowerCase.startsWith("omx.google.") || lowerCase.startsWith("c2.android.") || lowerCase.startsWith("c2.google.")) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m49730h(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }
}
