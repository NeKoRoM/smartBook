package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.CheckResult;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"InlinedApi"})
public final class br0 {

    /* JADX INFO: renamed from: a */
    private static final cr0 f150594a;

    /* JADX INFO: renamed from: b */
    private static final Pattern f150595b;

    /* JADX INFO: renamed from: c */
    @GuardedBy
    private static final HashMap<C21362a, List<tq0>> f150596c;

    /* JADX INFO: renamed from: d */
    private static final String f150597d;

    /* JADX INFO: renamed from: e */
    private static final String f150598e;

    /* JADX INFO: renamed from: f */
    private static final String f150599f;

    /* JADX INFO: renamed from: g */
    private static final String f150600g;

    /* JADX INFO: renamed from: h */
    private static final String f150601h;

    /* JADX INFO: renamed from: i */
    private static final String f150602i;

    /* JADX INFO: renamed from: j */
    private static final String f150603j;

    /* JADX INFO: renamed from: k */
    private static int f150604k;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.br0$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class C21362a {

        /* JADX INFO: renamed from: a */
        public final String f150605a;

        /* JADX INFO: renamed from: b */
        public final boolean f150606b;

        /* JADX INFO: renamed from: c */
        public final boolean f150607c;

        public C21362a(String str, boolean z2, boolean z3) {
            this.f150605a = str;
            this.f150606b = z2;
            this.f150607c = z3;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != C21362a.class) {
                return false;
            }
            C21362a c21362a = (C21362a) obj;
            return TextUtils.equals(this.f150605a, c21362a.f150605a) && this.f150606b == c21362a.f150606b && this.f150607c == c21362a.f150607c;
        }

        public final int hashCode() {
            return ((C22159o3.m139341a(this.f150605a, 31, 31) + (this.f150606b ? 1231 : 1237)) * 31) + (this.f150607c ? 1231 : 1237);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.br0$b */
    /* JADX INFO: loaded from: classes7.dex */
    public static class C21363b extends Exception {
        private C21363b(Exception exc) {
            super("Failed to query underlying media codecs", exc);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.br0$c */
    /* JADX INFO: loaded from: classes4.dex */
    private interface InterfaceC21364c {
        /* JADX INFO: renamed from: a */
        int mo134583a();

        /* JADX INFO: renamed from: a */
        MediaCodecInfo mo134584a(int i3);

        /* JADX INFO: renamed from: a */
        boolean mo134585a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: a */
        boolean mo134586a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: b */
        boolean mo134587b();
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.br0$d */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class C21365d implements InterfaceC21364c {
        private C21365d() {
        }

        @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21364c
        /* JADX INFO: renamed from: a */
        public final int mo134583a() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21364c
        /* JADX INFO: renamed from: a */
        public final MediaCodecInfo mo134584a(int i3) {
            return MediaCodecList.getCodecInfoAt(i3);
        }

        @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21364c
        /* JADX INFO: renamed from: a */
        public final boolean mo134585a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21364c
        /* JADX INFO: renamed from: a */
        public final boolean mo134586a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21364c
        /* JADX INFO: renamed from: b */
        public final boolean mo134587b() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.br0$e */
    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    private static final class C21366e implements InterfaceC21364c {

        /* JADX INFO: renamed from: a */
        private final int f150608a;

        /* JADX INFO: renamed from: b */
        @Nullable
        private MediaCodecInfo[] f150609b;

        public C21366e(boolean z2, boolean z3) {
            this.f150608a = (z2 || z3) ? 1 : 0;
        }

        @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21364c
        /* JADX INFO: renamed from: a */
        public final int mo134583a() {
            if (this.f150609b == null) {
                this.f150609b = new MediaCodecList(this.f150608a).getCodecInfos();
            }
            return this.f150609b.length;
        }

        @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21364c
        /* JADX INFO: renamed from: a */
        public final MediaCodecInfo mo134584a(int i3) {
            if (this.f150609b == null) {
                this.f150609b = new MediaCodecList(this.f150608a).getCodecInfos();
            }
            return this.f150609b[i3];
        }

        @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21364c
        /* JADX INFO: renamed from: a */
        public final boolean mo134585a(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21364c
        /* JADX INFO: renamed from: a */
        public final boolean mo134586a(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21364c
        /* JADX INFO: renamed from: b */
        public final boolean mo134587b() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.br0$f */
    /* JADX INFO: loaded from: classes11.dex */
    interface InterfaceC21367f<T> {
        /* JADX INFO: renamed from: a */
        int mo134588a(T t2);
    }

    static {
        cr0 cr0VarM136695g = gg1.m136695g();
        f150594a = cr0VarM136695g;
        f150595b = Pattern.compile("^\\D?(\\d+)$");
        f150596c = new HashMap<>();
        f150597d = cr0VarM136695g.m135027b();
        f150598e = cr0VarM136695g.m135028c();
        f150599f = cr0VarM136695g.m135025O();
        f150600g = cr0VarM136695g.m135042q();
        f150601h = cr0VarM136695g.m135043r();
        f150602i = cr0VarM136695g.m135026a();
        f150603j = cr0VarM136695g.m135016F();
        f150604k = -1;
    }

    /* JADX INFO: renamed from: a */
    public static int m134564a() throws C21363b {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i3;
        if (f150604k == -1) {
            int iMax = 0;
            List<tq0> listM134572a = m134572a("video/avc", false, false);
            tq0 tq0Var = listM134572a.isEmpty() ? null : listM134572a.get(0);
            if (tq0Var != null) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = tq0Var.f158904d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                int length = codecProfileLevelArr.length;
                int iMax2 = 0;
                while (iMax < length) {
                    int i4 = codecProfileLevelArr[iMax].level;
                    if (i4 != 1 && i4 != 2) {
                        switch (i4) {
                            case 8:
                            case 16:
                            case 32:
                                i3 = 101376;
                                break;
                            case 64:
                                i3 = 202752;
                                break;
                            case 128:
                            case 256:
                                i3 = 414720;
                                break;
                            case 512:
                                i3 = 921600;
                                break;
                            case 1024:
                                i3 = 1310720;
                                break;
                            case C13781a.f101803n /* 2048 */:
                            case 4096:
                                i3 = 2097152;
                                break;
                            case Segment.SIZE /* 8192 */:
                                i3 = 2228224;
                                break;
                            case Http2.INITIAL_MAX_FRAME_SIZE /* 16384 */:
                                i3 = 5652480;
                                break;
                            case 32768:
                            case 65536:
                                i3 = 9437184;
                                break;
                            case 131072:
                            case 262144:
                            case 524288:
                                i3 = 35651584;
                                break;
                            default:
                                i3 = -1;
                                break;
                        }
                    } else {
                        i3 = 25344;
                    }
                    iMax2 = Math.max(i3, iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, u12.f159069a >= 21 ? 345600 : 172800);
            }
            f150604k = iMax;
        }
        return f150604k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m134565a(InterfaceC21367f interfaceC21367f, Object obj, Object obj2) {
        return interfaceC21367f.mo134588a(obj2) - interfaceC21367f.mo134588a(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m134566a(k80 k80Var, tq0 tq0Var) {
        try {
            return tq0Var.m141168a(k80Var) ? 1 : 0;
        } catch (C21363b unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m134567a(tq0 tq0Var) {
        String str = tq0Var.f158901a;
        cr0 cr0Var = f150594a;
        if (str.startsWith(cr0Var.m135021K()) || str.startsWith("c2.android")) {
            return 1;
        }
        return (u12.f159069a >= 26 || !str.equals(cr0Var.m135017G())) ? 0 : -1;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static String m134568a(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            cr0 cr0Var = f150594a;
            byte[] bArrM143603a = zq0.m143603a(cr0Var, "T01YLk1TLkhFVkNEVi5EZWNvZGVy", 0, "decode(...)");
            Charset charset = Charsets.UTF_8;
            if (new String(bArrM143603a, charset).equals(str)) {
                return new String(zq0.m143603a(cr0Var, "dmlkZW8vaGV2Y2R2", 0, "decode(...)"), charset);
            }
            if (yq0.m143310a(zq0.m143603a(cr0Var, "T01YLlJUSy52aWRlby5kZWNvZGVy", 0, "decode(...)"), charset, str) || yq0.m143310a(zq0.m143603a(cr0Var, "T01YLnJlYWx0ZWsudmlkZW8uZGVjb2Rlci50dW5uZWxlZA==", 0, "decode(...)"), charset, str)) {
                return new String(zq0.m143603a(cr0Var, "dmlkZW8vZHZfaGV2Yw==", 0, "decode(...)"), charset);
            }
            return null;
        }
        if (str2.equals(MimeTypes.AUDIO_ALAC) && new String(zq0.m143603a(f150594a, "T01YLmxnZS5hbGFjLmRlY29kZXI=", 0, "decode(...)"), Charsets.UTF_8).equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals(MimeTypes.AUDIO_FLAC) && new String(zq0.m143603a(f150594a, "T01YLmxnZS5mbGFjLmRlY29kZXI=", 0, "decode(...)"), Charsets.UTF_8).equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals(MimeTypes.AUDIO_AC3) && new String(zq0.m143603a(f150594a, "T01YLmxnZS5hYzMuZGVjb2Rlcg==", 0, "decode(...)"), Charsets.UTF_8).equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m134569a(k80 k80Var) {
        Pair<Integer, Integer> pairM134579b;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(k80Var.f154455m)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (!"video/dolby-vision".equals(k80Var.f154455m) || (pairM134579b = m134579b(k80Var)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairM134579b.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:75:0x015d A[Catch: Exception -> 0x0032, TRY_ENTER, TryCatch #4 {Exception -> 0x0032, blocks: (B:3:0x0008, B:5:0x001a, B:7:0x0024, B:78:0x017c, B:12:0x0035, B:15:0x0040, B:72:0x0155, B:75:0x015d, B:77:0x0163, B:79:0x0186, B:80:0x01a9), top: B:92:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0186 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    /* JADX INFO: renamed from: a */
    private static ArrayList<tq0> m134570a(C21362a c21362a, InterfaceC21364c interfaceC21364c) throws C21363b {
        String strM134568a;
        String str;
        String str2;
        int i3;
        boolean z2;
        boolean zIsVendor;
        String str3;
        C21362a c21362a2 = c21362a;
        try {
            ArrayList<tq0> arrayList = new ArrayList<>();
            String str4 = c21362a2.f150605a;
            int iMo134583a = interfaceC21364c.mo134583a();
            boolean zMo134587b = interfaceC21364c.mo134587b();
            int i4 = 0;
            while (i4 < iMo134583a) {
                MediaCodecInfo mediaCodecInfoMo134584a = interfaceC21364c.mo134584a(i4);
                int i5 = u12.f159069a;
                if (i5 < 29 || !mediaCodecInfoMo134584a.isAlias()) {
                    String name = mediaCodecInfoMo134584a.getName();
                    if (m134576a(mediaCodecInfoMo134584a, name, zMo134587b, str4) && (strM134568a = m134568a(mediaCodecInfoMo134584a, name, str4)) != null) {
                        try {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoMo134584a.getCapabilitiesForType(strM134568a);
                            boolean zMo134586a = interfaceC21364c.mo134586a("tunneled-playback", strM134568a, capabilitiesForType);
                            boolean zMo134585a = interfaceC21364c.mo134585a("tunneled-playback", capabilitiesForType);
                            boolean z3 = c21362a2.f150607c;
                            if ((z3 || !zMo134585a) && (!z3 || zMo134586a)) {
                                boolean zMo134586a2 = interfaceC21364c.mo134586a("secure-playback", strM134568a, capabilitiesForType);
                                boolean zMo134585a2 = interfaceC21364c.mo134585a("secure-playback", capabilitiesForType);
                                boolean z4 = c21362a2.f150606b;
                                if ((z4 || !zMo134585a2) && (!z4 || zMo134586a2)) {
                                    boolean zIsHardwareAccelerated = i5 >= 29 ? mediaCodecInfoMo134584a.isHardwareAccelerated() : !m134575a(mediaCodecInfoMo134584a, str4);
                                    boolean zM134575a = m134575a(mediaCodecInfoMo134584a, str4);
                                    if (i5 >= 29) {
                                        zIsVendor = mediaCodecInfoMo134584a.isVendor();
                                    } else {
                                        String strM137755b = C21863je.m137755b(mediaCodecInfoMo134584a.getName());
                                        f150594a.getClass();
                                        byte[] bArrDecode = Base64.decode("b214Lmdvb2dsZS4=", 0);
                                        Intrinsics.m151743i(bArrDecode, "decode(...)");
                                        zIsVendor = (strM137755b.startsWith(new String(bArrDecode, Charsets.UTF_8)) || strM137755b.startsWith("c2.android.") || strM137755b.startsWith("c2.google.")) ? false : true;
                                    }
                                    if (zMo134587b && c21362a2.f150606b == zMo134586a2) {
                                        str = strM134568a;
                                        str3 = name;
                                        i3 = i4;
                                        z2 = zMo134587b;
                                        arrayList.add(tq0.m141162a(name, str4, strM134568a, capabilitiesForType, zIsHardwareAccelerated, zM134575a, zIsVendor, false));
                                    } else {
                                        if (!zMo134587b) {
                                            try {
                                                if (!c21362a2.f150606b) {
                                                    str = strM134568a;
                                                    str3 = name;
                                                    i3 = i4;
                                                    z2 = zMo134587b;
                                                    try {
                                                        arrayList.add(tq0.m141162a(name, str4, strM134568a, capabilitiesForType, zIsHardwareAccelerated, zM134575a, zIsVendor, false));
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        str2 = str3;
                                                        if (u12.f159069a <= 23) {
                                                        }
                                                        oo0.m139503b("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                        throw e;
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                str = strM134568a;
                                                str3 = name;
                                                i3 = i4;
                                                z2 = zMo134587b;
                                                str2 = str3;
                                                if (u12.f159069a <= 23 || arrayList.isEmpty()) {
                                                    oo0.m139503b("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                    throw e;
                                                }
                                                oo0.m139503b("MediaCodecUtil", "Skipping codec " + str2 + " (failed to query capabilities)");
                                                i4 = i3 + 1;
                                                c21362a2 = c21362a;
                                                zMo134587b = z2;
                                            }
                                        }
                                        str = strM134568a;
                                        str3 = name;
                                        i3 = i4;
                                        z2 = zMo134587b;
                                        if (!z2 && zMo134586a2) {
                                            StringBuilder sb = new StringBuilder();
                                            try {
                                                sb.append(str3);
                                                sb.append(".secure");
                                                str2 = str3;
                                                try {
                                                    arrayList.add(tq0.m141162a(sb.toString(), str4, str, capabilitiesForType, zIsHardwareAccelerated, zM134575a, zIsVendor, true));
                                                    return arrayList;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    if (u12.f159069a <= 23) {
                                                    }
                                                    oo0.m139503b("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                    throw e;
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                str2 = str3;
                                            }
                                        }
                                    }
                                } else {
                                    i3 = i4;
                                    z2 = zMo134587b;
                                }
                            } else {
                                i3 = i4;
                                z2 = zMo134587b;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            str = strM134568a;
                            str2 = name;
                            i3 = i4;
                            z2 = zMo134587b;
                        }
                    } else {
                        i3 = i4;
                        z2 = zMo134587b;
                    }
                } else {
                    i3 = i4;
                    z2 = zMo134587b;
                }
                i4 = i3 + 1;
                c21362a2 = c21362a;
                zMo134587b = z2;
            }
            return arrayList;
        } catch (Exception e8) {
            throw new C21363b(e8);
        }
    }

    @CheckResult
    /* JADX INFO: renamed from: a */
    public static ArrayList m134571a(yf0 yf0Var, final k80 k80Var) {
        ArrayList arrayList = new ArrayList(yf0Var);
        m134574a(arrayList, new InterfaceC21367f() { // from class: com.yandex.mobile.ads.impl.ni2
            @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21367f
            /* JADX INFO: renamed from: a */
            public final int mo134588a(Object obj) {
                return br0.m134566a(k80Var, (tq0) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized List<tq0> m134572a(String str, boolean z2, boolean z3) throws C21363b {
        try {
            C21362a c21362a = new C21362a(str, z2, z3);
            HashMap<C21362a, List<tq0>> map = f150596c;
            List<tq0> list = map.get(c21362a);
            if (list != null) {
                return list;
            }
            int i3 = u12.f159069a;
            ArrayList<tq0> arrayListM134570a = m134570a(c21362a, i3 >= 21 ? new C21366e(z2, z3) : new C21365d());
            if (z2 && arrayListM134570a.isEmpty() && 21 <= i3 && i3 <= 23) {
                arrayListM134570a = m134570a(c21362a, new C21365d());
                if (!arrayListM134570a.isEmpty()) {
                    oo0.m139506d("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + arrayListM134570a.get(0).f158901a);
                }
            }
            m134573a(str, arrayListM134570a);
            yf0 yf0VarM143219a = yf0.m143219a((Collection) arrayListM134570a);
            map.put(c21362a, yf0VarM143219a);
            return yf0VarM143219a;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m134573a(String str, ArrayList arrayList) {
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            if (u12.f159069a < 26) {
                String str2 = u12.f159070b;
                cr0 cr0Var = f150594a;
                if (str2.equals(cr0Var.m135024N()) && arrayList.size() == 1 && ((tq0) arrayList.get(0)).f158901a.equals(cr0Var.m135017G())) {
                    arrayList.add(tq0.m141162a(cr0Var.m135022L(), MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, true, false, false));
                }
            }
            m134574a(arrayList, new InterfaceC21367f() { // from class: com.yandex.mobile.ads.impl.oi2
                @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21367f
                /* JADX INFO: renamed from: a */
                public final int mo134588a(Object obj) {
                    return br0.m134567a((tq0) obj);
                }
            });
        }
        int i3 = u12.f159069a;
        if (i3 < 21 && arrayList.size() > 1) {
            String str3 = ((tq0) arrayList.get(0)).f158901a;
            cr0 cr0Var2 = f150594a;
            if (cr0Var2.m135019I().equals(str3) || cr0Var2.m135018H().equals(str3) || cr0Var2.m135020J().equals(str3)) {
                m134574a(arrayList, new InterfaceC21367f() { // from class: com.yandex.mobile.ads.impl.pi2
                    @Override // com.yandex.mobile.ads.impl.br0.InterfaceC21367f
                    /* JADX INFO: renamed from: a */
                    public final int mo134588a(Object obj) {
                        return br0.m134578b((tq0) obj);
                    }
                });
            }
        }
        if (i3 >= 32 || arrayList.size() <= 1) {
            return;
        }
        if (f150594a.m135023M().equals(((tq0) arrayList.get(0)).f158901a)) {
            arrayList.add((tq0) arrayList.remove(0));
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m134574a(ArrayList arrayList, final InterfaceC21367f interfaceC21367f) {
        Collections.sort(arrayList, new Comparator() { // from class: com.yandex.mobile.ads.impl.mi2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return br0.m134565a(interfaceC21367f, obj, obj2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private static boolean m134575a(MediaCodecInfo mediaCodecInfo, String str) {
        if (u12.f159069a >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (xv0.m142844d(str)) {
            return true;
        }
        String strM137755b = C21863je.m137755b(mediaCodecInfo.getName());
        if (strM137755b.startsWith("arc.")) {
            return false;
        }
        cr0 cr0Var = f150594a;
        byte[] bArrM143603a = zq0.m143603a(cr0Var, "b214Lmdvb2dsZS4=", 0, "decode(...)");
        Charset charset = Charsets.UTF_8;
        if (strM137755b.startsWith(new String(bArrM143603a, charset)) || strM137755b.startsWith(new String(zq0.m143603a(cr0Var, "b214LmZmbXBlZy4=", 0, "decode(...)"), charset))) {
            return true;
        }
        if ((strM137755b.startsWith(new String(zq0.m143603a(cr0Var, "b214LnNlYy4=", 0, "decode(...)"), charset)) && strM137755b.contains(".sw.")) || strM137755b.equals(new String(zq0.m143603a(cr0Var, "b214LnFjb20udmlkZW8uZGVjb2Rlci5oZXZjc3d2ZGVj", 0, "decode(...)"), charset)) || strM137755b.startsWith("c2.android.") || strM137755b.startsWith("c2.google.")) {
            return true;
        }
        return (strM137755b.startsWith(new String(zq0.m143603a(cr0Var, "b214Lg==", 0, "decode(...)"), charset)) || strM137755b.startsWith("c2.")) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m134576a(MediaCodecInfo mediaCodecInfo, String str, boolean z2, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z2 && str.endsWith(".secure"))) {
            return false;
        }
        int i3 = u12.f159069a;
        if (i3 < 21) {
            cr0 cr0Var = f150594a;
            byte[] bArrM143603a = zq0.m143603a(cr0Var, "Q0lQQUFDRGVjb2Rlcg==", 0, "decode(...)");
            Charset charset = Charsets.UTF_8;
            if (new String(bArrM143603a, charset).equals(str) || yq0.m143310a(zq0.m143603a(cr0Var, "Q0lQTVAzRGVjb2Rlcg==", 0, "decode(...)"), charset, str) || yq0.m143310a(zq0.m143603a(cr0Var, "Q0lQVm9yYmlzRGVjb2Rlcg==", 0, "decode(...)"), charset, str) || yq0.m143310a(zq0.m143603a(cr0Var, "Q0lQQU1STkJEZWNvZGVy", 0, "decode(...)"), charset, str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str)) {
                return false;
            }
        }
        if (i3 < 18) {
            cr0 cr0Var2 = f150594a;
            byte[] bArrM143603a2 = zq0.m143603a(cr0Var2, "T01YLk1USy5BVURJTy5ERUNPREVSLkFBQw==", 0, "decode(...)");
            Charset charset2 = Charsets.UTF_8;
            if (new String(bArrM143603a2, charset2).equals(str)) {
                String str3 = new String(zq0.m143603a(cr0Var2, "YTcw", 0, "decode(...)"), charset2);
                String str4 = u12.f159070b;
                if (str3.equals(str4) || (new String(zq0.m143603a(cr0Var2, "WGlhb21p", 0, "decode(...)"), charset2).equals(u12.f159071c) && str4.startsWith(new String(zq0.m143603a(cr0Var2, "SE0=", 0, "decode(...)"), charset2)))) {
                    return false;
                }
            }
        }
        if (i3 == 16) {
            cr0 cr0Var3 = f150594a;
            byte[] bArrM143603a3 = zq0.m143603a(cr0Var3, "T01YLnFjb20uYXVkaW8uZGVjb2Rlci5tcDM=", 0, "decode(...)");
            Charset charset3 = Charsets.UTF_8;
            if (new String(bArrM143603a3, charset3).equals(str)) {
                String str5 = new String(zq0.m143603a(cr0Var3, "ZGx4dQ==", 0, "decode(...)"), charset3);
                String str6 = u12.f159070b;
                if (str5.equals(str6) || yq0.m143310a(zq0.m143603a(cr0Var3, "cHJvdG91", 0, "decode(...)"), charset3, str6) || yq0.m143310a(zq0.m143603a(cr0Var3, "dmlsbGU=", 0, "decode(...)"), charset3, str6) || yq0.m143310a(zq0.m143603a(cr0Var3, "dmlsbGVwbHVz", 0, "decode(...)"), charset3, str6) || yq0.m143310a(zq0.m143603a(cr0Var3, "dmlsbGVjMg==", 0, "decode(...)"), charset3, str6) || str6.startsWith(new String(zq0.m143603a(cr0Var3, "Z2Vl", 0, "decode(...)"), charset3)) || yq0.m143310a(zq0.m143603a(cr0Var3, "QzY2MDI=", 0, "decode(...)"), charset3, str6) || yq0.m143310a(zq0.m143603a(cr0Var3, "QzY2MDM=", 0, "decode(...)"), charset3, str6) || yq0.m143310a(zq0.m143603a(cr0Var3, "QzY2MDY=", 0, "decode(...)"), charset3, str6) || yq0.m143310a(zq0.m143603a(cr0Var3, "QzY2MTY=", 0, "decode(...)"), charset3, str6) || yq0.m143310a(zq0.m143603a(cr0Var3, "TDM2aA==", 0, "decode(...)"), charset3, str6) || yq0.m143310a(zq0.m143603a(cr0Var3, "U08tMDJF", 0, "decode(...)"), charset3, str6)) {
                    return false;
                }
            }
        }
        if (i3 == 16) {
            cr0 cr0Var4 = f150594a;
            byte[] bArrM143603a4 = zq0.m143603a(cr0Var4, "T01YLnFjb20uYXVkaW8uZGVjb2Rlci5hYWM=", 0, "decode(...)");
            Charset charset4 = Charsets.UTF_8;
            if (new String(bArrM143603a4, charset4).equals(str)) {
                String str7 = new String(zq0.m143603a(cr0Var4, "QzE1MDQ=", 0, "decode(...)"), charset4);
                String str8 = u12.f159070b;
                if (str7.equals(str8) || yq0.m143310a(zq0.m143603a(cr0Var4, "QzE1MDU=", 0, "decode(...)"), charset4, str8) || yq0.m143310a(zq0.m143603a(cr0Var4, "QzE2MDQ=", 0, "decode(...)"), charset4, str8) || yq0.m143310a(zq0.m143603a(cr0Var4, "QzE2MDU=", 0, "decode(...)"), charset4, str8)) {
                    return false;
                }
            }
        }
        if (i3 < 24) {
            cr0 cr0Var5 = f150594a;
            byte[] bArrM143603a5 = zq0.m143603a(cr0Var5, "T01YLlNFQy5hYWMuZGVj", 0, "decode(...)");
            Charset charset5 = Charsets.UTF_8;
            if ((new String(bArrM143603a5, charset5).equals(str) || yq0.m143310a(zq0.m143603a(cr0Var5, "T01YLkV4eW5vcy5BQUMuRGVjb2Rlcg==", 0, "decode(...)"), charset5, str)) && new String(zq0.m143603a(cr0Var5, "c2Ftc3VuZw==", 0, "decode(...)"), charset5).equals(u12.f159071c)) {
                String str9 = u12.f159070b;
                if (str9.startsWith(new String(zq0.m143603a(cr0Var5, "emVyb2ZsdGU=", 0, "decode(...)"), charset5)) || str9.startsWith(new String(zq0.m143603a(cr0Var5, "emVyb2x0ZQ==", 0, "decode(...)"), charset5)) || str9.startsWith(new String(zq0.m143603a(cr0Var5, "emVubHRl", 0, "decode(...)"), charset5)) || yq0.m143310a(zq0.m143603a(cr0Var5, "U0MtMDVH", 0, "decode(...)"), charset5, str9) || yq0.m143310a(zq0.m143603a(cr0Var5, "bWFyaW5lbHRlYXR0", 0, "decode(...)"), charset5, str9) || yq0.m143310a(zq0.m143603a(cr0Var5, "NDA0U0M=", 0, "decode(...)"), charset5, str9) || yq0.m143310a(zq0.m143603a(cr0Var5, "U0MtMDRH", 0, "decode(...)"), charset5, str9) || yq0.m143310a(zq0.m143603a(cr0Var5, "U0NWMzE=", 0, "decode(...)"), charset5, str9)) {
                    return false;
                }
            }
        }
        if (i3 <= 19) {
            cr0 cr0Var6 = f150594a;
            byte[] bArrM143603a6 = zq0.m143603a(cr0Var6, "T01YLlNFQy52cDguZGVj", 0, "decode(...)");
            Charset charset6 = Charsets.UTF_8;
            if (new String(bArrM143603a6, charset6).equals(str) && new String(zq0.m143603a(cr0Var6, "c2Ftc3VuZw==", 0, "decode(...)"), charset6).equals(u12.f159071c)) {
                String str10 = u12.f159070b;
                if (str10.startsWith("d2") || str10.startsWith(new String(zq0.m143603a(cr0Var6, "c2VycmFubw==", 0, "decode(...)"), charset6)) || str10.startsWith(new String(zq0.m143603a(cr0Var6, "amZsdGU=", 0, "decode(...)"), charset6)) || str10.startsWith(new String(zq0.m143603a(cr0Var6, "c2FudG9z", 0, "decode(...)"), charset6)) || str10.startsWith(new String(zq0.m143603a(cr0Var6, "dDA=", 0, "decode(...)"), charset6))) {
                    return false;
                }
            }
        }
        if (i3 <= 19) {
            String str11 = u12.f159070b;
            cr0 cr0Var7 = f150594a;
            byte[] bArrM143603a7 = zq0.m143603a(cr0Var7, "amZsdGU=", 0, "decode(...)");
            Charset charset7 = Charsets.UTF_8;
            if (str11.startsWith(new String(bArrM143603a7, charset7)) && yq0.m143310a(zq0.m143603a(cr0Var7, "T01YLnFjb20udmlkZW8uZGVjb2Rlci52cDg=", 0, "decode(...)"), charset7, str)) {
                return false;
            }
        }
        return (i3 <= 23 && MimeTypes.AUDIO_E_AC3_JOC.equals(str2) && new String(zq0.m143603a(f150594a, "T01YLk1USy5BVURJTy5ERUNPREVSLkRTUEFDMw==", 0, "decode(...)"), Charsets.UTF_8).equals(str)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m134578b(tq0 tq0Var) {
        return tq0Var.f158901a.startsWith(f150594a.m135021K()) ? 1 : 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:134:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:18:0x006b  */
    /* JADX WARN: Code duplicated, block: B:309:0x045d A[Catch: NumberFormatException -> 0x046e, TRY_LEAVE, TryCatch #3 {NumberFormatException -> 0x046e, blocks: (B:280:0x0400, B:282:0x0412, B:293:0x042f, B:309:0x045d), top: B:480:0x0400 }] */
    /* JADX WARN: Code duplicated, block: B:406:0x066b  */
    /* JADX WARN: Code duplicated, block: B:498:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x0124  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    /* JADX INFO: renamed from: b */
    public static Pair<Integer, Integer> m134579b(k80 k80Var) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Integer numValueOf;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Integer num;
        char c3;
        Integer numValueOf2;
        byte b3;
        int i15;
        int i16 = 1;
        String str = k80Var.f154452j;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(k80Var.f154455m)) {
            String str2 = k80Var.f154452j;
            if (strArrSplit.length < 3) {
                ar0.m134080a("Ignoring malformed Dolby Vision codec string: ", str2, "MediaCodecUtil");
                return null;
            }
            Matcher matcher = f150595b.matcher(strArrSplit[1]);
            if (!matcher.matches()) {
                ar0.m134080a("Ignoring malformed Dolby Vision codec string: ", str2, "MediaCodecUtil");
                return null;
            }
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                switch (strGroup) {
                    case "00":
                        c3 = 2;
                        num = 1;
                        break;
                    case "01":
                        c3 = 2;
                        num = 2;
                        break;
                    case "02":
                        num = 4;
                        c3 = 2;
                        break;
                    case "03":
                        num = 8;
                        c3 = 2;
                        break;
                    case "04":
                        i15 = 16;
                        num = i15;
                        c3 = 2;
                        break;
                    case "05":
                        i15 = 32;
                        num = i15;
                        c3 = 2;
                        break;
                    case "06":
                        i15 = 64;
                        num = i15;
                        c3 = 2;
                        break;
                    case "07":
                        i15 = 128;
                        num = i15;
                        c3 = 2;
                        break;
                    case "08":
                        i15 = 256;
                        num = i15;
                        c3 = 2;
                        break;
                    case "09":
                        i15 = 512;
                        num = i15;
                        c3 = 2;
                        break;
                    default:
                        num = null;
                        c3 = 2;
                        break;
                }
            } else {
                num = null;
                c3 = 2;
            }
            if (num == null) {
                ar0.m134080a("Unknown Dolby Vision profile string: ", strGroup, "MediaCodecUtil");
                return null;
            }
            String str3 = strArrSplit[c3];
            if (str3 != null) {
                switch (str3.hashCode()) {
                    case 1537:
                        if (!str3.equals("01")) {
                            b3 = -1;
                        } else {
                            b3 = 0;
                        }
                        break;
                    case 1538:
                        if (!str3.equals("02")) {
                            b3 = -1;
                        } else {
                            b3 = 1;
                        }
                        break;
                    case 1539:
                        if (!str3.equals("03")) {
                            b3 = -1;
                        } else {
                            b3 = 2;
                        }
                        break;
                    case 1540:
                        if (!str3.equals("04")) {
                            b3 = -1;
                        } else {
                            b3 = 3;
                        }
                        break;
                    case 1541:
                        if (!str3.equals("05")) {
                            b3 = -1;
                        } else {
                            b3 = 4;
                        }
                        break;
                    case 1542:
                        if (!str3.equals("06")) {
                            b3 = -1;
                        } else {
                            b3 = 5;
                        }
                        break;
                    case 1543:
                        if (!str3.equals("07")) {
                            b3 = -1;
                        } else {
                            b3 = 6;
                        }
                        break;
                    case 1544:
                        if (!str3.equals("08")) {
                            b3 = -1;
                        } else {
                            b3 = 7;
                        }
                        break;
                    case 1545:
                        if (!str3.equals("09")) {
                            b3 = -1;
                        } else {
                            b3 = 8;
                        }
                        break;
                    case 1567:
                        if (!str3.equals("10")) {
                            b3 = -1;
                        } else {
                            b3 = 9;
                        }
                        break;
                    case 1568:
                        if (!str3.equals("11")) {
                            b3 = -1;
                        } else {
                            b3 = 10;
                        }
                        break;
                    case 1569:
                        if (!str3.equals("12")) {
                            b3 = -1;
                        } else {
                            b3 = Ascii.f52493VT;
                        }
                        break;
                    case 1570:
                        if (!str3.equals("13")) {
                            b3 = -1;
                        } else {
                            b3 = Ascii.f52482FF;
                        }
                        break;
                    default:
                        b3 = -1;
                        break;
                }
                switch (b3) {
                    case 0:
                        numValueOf2 = 1;
                        break;
                    case 1:
                        numValueOf2 = 2;
                        break;
                    case 2:
                        numValueOf2 = 4;
                        break;
                    case 3:
                        numValueOf2 = 8;
                        break;
                    case 4:
                        numValueOf2 = 16;
                        break;
                    case 5:
                        numValueOf2 = 32;
                        break;
                    case 6:
                        numValueOf2 = 64;
                        break;
                    case 7:
                        numValueOf2 = 128;
                        break;
                    case 8:
                        numValueOf2 = 256;
                        break;
                    case 9:
                        numValueOf2 = 512;
                        break;
                    case 10:
                        numValueOf2 = 1024;
                        break;
                    case 11:
                        numValueOf2 = Integer.valueOf(C13781a.f101803n);
                        break;
                    case 12:
                        numValueOf2 = 4096;
                        break;
                    default:
                        numValueOf2 = null;
                        break;
                }
            } else {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                return new Pair<>(num, numValueOf2);
            }
            ar0.m134080a("Unknown Dolby Vision level string: ", str3, "MediaCodecUtil");
            return null;
        }
        if (f150597d.equals(strArrSplit[0]) || f150598e.equals(strArrSplit[0])) {
            String str4 = k80Var.f154452j;
            if (strArrSplit.length < 2) {
                ar0.m134080a("Ignoring malformed AVC codec string: ", str4, "MediaCodecUtil");
                return null;
            }
            try {
                if (strArrSplit[1].length() == 6) {
                    i3 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                    i4 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                } else {
                    if (strArrSplit.length < 3) {
                        oo0.m139506d("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str4);
                        return null;
                    }
                    i3 = Integer.parseInt(strArrSplit[1]);
                    i4 = Integer.parseInt(strArrSplit[2]);
                }
                if (i3 == 66) {
                    i5 = -1;
                    i6 = 1;
                } else if (i3 == 77) {
                    i5 = -1;
                    i6 = 2;
                } else if (i3 == 88) {
                    i5 = -1;
                    i6 = 4;
                } else if (i3 == 100) {
                    i5 = -1;
                    i6 = 8;
                } else if (i3 == 110) {
                    i5 = -1;
                    i6 = 16;
                } else if (i3 == 122) {
                    i5 = -1;
                    i6 = 32;
                } else if (i3 != 244) {
                    i5 = -1;
                    i6 = -1;
                } else {
                    i5 = -1;
                    i6 = 64;
                }
                if (i6 == i5) {
                    hn0.m137068a("Unknown AVC profile: ", i3, "MediaCodecUtil");
                    return null;
                }
                switch (i4) {
                    case 10:
                        i7 = -1;
                        break;
                    case 11:
                        i7 = -1;
                        i16 = 4;
                        break;
                    case 12:
                        i7 = -1;
                        i16 = 8;
                        break;
                    case 13:
                        i7 = -1;
                        i16 = 16;
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                i7 = -1;
                                i16 = 32;
                                break;
                            case 21:
                                i7 = -1;
                                i16 = 64;
                                break;
                            case 22:
                                i7 = -1;
                                i16 = 128;
                                break;
                            default:
                                switch (i4) {
                                    case 30:
                                        i7 = -1;
                                        i16 = 256;
                                        break;
                                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                        i7 = -1;
                                        i16 = 512;
                                        break;
                                    case 32:
                                        i7 = -1;
                                        i16 = 1024;
                                        break;
                                    default:
                                        i7 = -1;
                                        switch (i4) {
                                            case 40:
                                                i16 = C13781a.f101803n;
                                                break;
                                            case 41:
                                                i16 = 4096;
                                                break;
                                            case 42:
                                                i16 = Segment.SIZE;
                                                break;
                                            default:
                                                switch (i4) {
                                                    case 50:
                                                        i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                                                        break;
                                                    case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                                        i16 = 32768;
                                                        break;
                                                    case IronSourceConstants.SET_USER_ID /* 52 */:
                                                        i16 = 65536;
                                                        break;
                                                    default:
                                                        i16 = -1;
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                if (i16 != i7) {
                    return new Pair<>(Integer.valueOf(i6), Integer.valueOf(i16));
                }
                hn0.m137068a("Unknown AVC level: ", i4, "MediaCodecUtil");
                return null;
            } catch (NumberFormatException unused) {
                ar0.m134080a("Ignoring malformed AVC codec string: ", str4, "MediaCodecUtil");
                return null;
            }
        }
        if (f150599f.equals(strArrSplit[0])) {
            String str5 = k80Var.f154452j;
            if (strArrSplit.length < 3) {
                ar0.m134080a("Ignoring malformed VP9 codec string: ", str5, "MediaCodecUtil");
                return null;
            }
            try {
                int i17 = Integer.parseInt(strArrSplit[1]);
                int i18 = Integer.parseInt(strArrSplit[2]);
                if (i17 == 0) {
                    i13 = 1;
                } else if (i17 == 1) {
                    i13 = 2;
                } else if (i17 != 2) {
                    i13 = i17 != 3 ? -1 : 8;
                } else {
                    i13 = 4;
                }
                if (i13 == -1) {
                    hn0.m137068a("Unknown VP9 profile: ", i17, "MediaCodecUtil");
                    return null;
                }
                if (i18 == 10) {
                    i14 = -1;
                } else if (i18 == 11) {
                    i14 = -1;
                    i16 = 2;
                } else if (i18 == 20) {
                    i14 = -1;
                    i16 = 4;
                } else if (i18 == 21) {
                    i14 = -1;
                    i16 = 8;
                } else if (i18 == 30) {
                    i14 = -1;
                    i16 = 16;
                } else if (i18 == 31) {
                    i14 = -1;
                    i16 = 32;
                } else if (i18 == 40) {
                    i14 = -1;
                    i16 = 64;
                } else if (i18 == 41) {
                    i14 = -1;
                    i16 = 128;
                } else if (i18 == 50) {
                    i14 = -1;
                    i16 = 256;
                } else if (i18 != 51) {
                    i14 = -1;
                    switch (i18) {
                        case C13864o6.f102389f /* 60 */:
                            i16 = C13781a.f101803n;
                            break;
                        case 61:
                            i16 = 4096;
                            break;
                        case IronSourceConstants.RETRY_LIMIT /* 62 */:
                            i16 = Segment.SIZE;
                            break;
                        default:
                            i16 = -1;
                            break;
                    }
                } else {
                    i14 = -1;
                    i16 = 512;
                }
                if (i16 != i14) {
                    return new Pair<>(Integer.valueOf(i13), Integer.valueOf(i16));
                }
                hn0.m137068a("Unknown VP9 level: ", i18, "MediaCodecUtil");
                return null;
            } catch (NumberFormatException unused2) {
                ar0.m134080a("Ignoring malformed VP9 codec string: ", str5, "MediaCodecUtil");
                return null;
            }
        }
        if (f150600g.equals(strArrSplit[0]) || f150601h.equals(strArrSplit[0])) {
            String str6 = k80Var.f154452j;
            if (strArrSplit.length < 4) {
                ar0.m134080a("Ignoring malformed HEVC codec string: ", str6, "MediaCodecUtil");
                return null;
            }
            Matcher matcher2 = f150595b.matcher(strArrSplit[1]);
            if (!matcher2.matches()) {
                ar0.m134080a("Ignoring malformed HEVC codec string: ", str6, "MediaCodecUtil");
                return null;
            }
            String strGroup2 = matcher2.group(1);
            if ("1".equals(strGroup2)) {
                i8 = 1;
            } else {
                if (!"2".equals(strGroup2)) {
                    ar0.m134080a("Unknown HEVC profile string: ", strGroup2, "MediaCodecUtil");
                    return null;
                }
                i8 = 2;
            }
            String str7 = strArrSplit[3];
            if (str7 == null) {
                numValueOf = null;
            } else {
                cr0 cr0Var = f150594a;
                if (cr0Var.m135011A().equals(str7)) {
                    numValueOf = 1;
                } else if (cr0Var.m135012B().equals(str7)) {
                    numValueOf = 4;
                } else if (cr0Var.m135013C().equals(str7)) {
                    numValueOf = 16;
                } else if (cr0Var.m135014D().equals(str7)) {
                    numValueOf = 64;
                } else if (cr0Var.m135015E().equals(str7)) {
                    numValueOf = 256;
                } else if (cr0Var.m135044s().equals(str7)) {
                    numValueOf = 1024;
                } else if (cr0Var.m135045t().equals(str7)) {
                    numValueOf = 4096;
                } else if (cr0Var.m135046u().equals(str7)) {
                    numValueOf = Integer.valueOf(Http2.INITIAL_MAX_FRAME_SIZE);
                } else if (cr0Var.m135047v().equals(str7)) {
                    numValueOf = 65536;
                } else if (cr0Var.m135048w().equals(str7)) {
                    numValueOf = 262144;
                } else if (cr0Var.m135049x().equals(str7)) {
                    numValueOf = Integer.valueOf(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
                } else if (cr0Var.m135050y().equals(str7)) {
                    numValueOf = 4194304;
                } else if (cr0Var.m135051z().equals(str7)) {
                    numValueOf = 16777216;
                } else if (cr0Var.m135037l().equals(str7)) {
                    numValueOf = 2;
                } else if (cr0Var.m135038m().equals(str7)) {
                    numValueOf = 8;
                } else if (cr0Var.m135039n().equals(str7)) {
                    numValueOf = 32;
                } else if (cr0Var.m135040o().equals(str7)) {
                    numValueOf = 128;
                } else if (cr0Var.m135041p().equals(str7)) {
                    numValueOf = 512;
                } else if (cr0Var.m135029d().equals(str7)) {
                    numValueOf = Integer.valueOf(C13781a.f101803n);
                } else if (cr0Var.m135030e().equals(str7)) {
                    numValueOf = Integer.valueOf(Segment.SIZE);
                } else if (cr0Var.m135031f().equals(str7)) {
                    numValueOf = 32768;
                } else if (cr0Var.m135032g().equals(str7)) {
                    numValueOf = 131072;
                } else if (cr0Var.m135033h().equals(str7)) {
                    numValueOf = 524288;
                } else if (cr0Var.m135034i().equals(str7)) {
                    numValueOf = 2097152;
                } else if (cr0Var.m135035j().equals(str7)) {
                    numValueOf = 8388608;
                } else if (cr0Var.m135036k().equals(str7)) {
                    numValueOf = 33554432;
                } else {
                    numValueOf = null;
                }
            }
            if (numValueOf != null) {
                return new Pair<>(Integer.valueOf(i8), numValueOf);
            }
            ar0.m134080a("Unknown HEVC level string: ", str7, "MediaCodecUtil");
            return null;
        }
        if (!f150602i.equals(strArrSplit[0])) {
            if (!f150603j.equals(strArrSplit[0])) {
                return null;
            }
            String str8 = k80Var.f154452j;
            if (strArrSplit.length != 3) {
                ar0.m134080a("Ignoring malformed MP4A codec string: ", str8, "MediaCodecUtil");
                return null;
            }
            try {
                if (!MimeTypes.AUDIO_AAC.equals(xv0.m142839a(Integer.parseInt(strArrSplit[1], 16)))) {
                    return null;
                }
                int i19 = Integer.parseInt(strArrSplit[2]);
                if (i19 != 17) {
                    if (i19 == 20) {
                        i10 = -1;
                        i9 = 20;
                    } else if (i19 == 23) {
                        i9 = 23;
                    } else if (i19 == 29) {
                        i9 = 29;
                    } else if (i19 == 39) {
                        i9 = 39;
                    } else if (i19 != 42) {
                        switch (i19) {
                            case 1:
                                i10 = -1;
                                i9 = 1;
                                break;
                            case 2:
                                i10 = -1;
                                i9 = 2;
                                break;
                            case 3:
                                i10 = -1;
                                i9 = 3;
                                break;
                            case 4:
                                i10 = -1;
                                i9 = 4;
                                break;
                            case 5:
                                i10 = -1;
                                i9 = 5;
                                break;
                            case 6:
                                i10 = -1;
                                i9 = 6;
                                break;
                            default:
                                i10 = -1;
                                i9 = -1;
                                break;
                        }
                    } else {
                        i9 = 42;
                    }
                    if (i9 != i10) {
                        return new Pair<>(Integer.valueOf(i9), 0);
                    }
                    return null;
                }
                i9 = 17;
                i10 = -1;
                if (i9 != i10) {
                    return new Pair<>(Integer.valueOf(i9), 0);
                }
                return null;
            } catch (NumberFormatException unused3) {
                ar0.m134080a("Ignoring malformed MP4A codec string: ", str8, "MediaCodecUtil");
                return null;
            }
        }
        String str9 = k80Var.f154452j;
        C21744ho c21744ho = k80Var.f154467y;
        if (strArrSplit.length < 4) {
            ar0.m134080a("Ignoring malformed AV1 codec string: ", str9, "MediaCodecUtil");
            return null;
        }
        try {
            int i20 = Integer.parseInt(strArrSplit[1]);
            int i21 = Integer.parseInt(strArrSplit[2].substring(0, 2));
            int i22 = Integer.parseInt(strArrSplit[3]);
            if (i20 != 0) {
                hn0.m137068a("Unknown AV1 profile: ", i20, "MediaCodecUtil");
                return null;
            }
            if (i22 != 8 && i22 != 10) {
                hn0.m137068a("Unknown AV1 bit depth: ", i22, "MediaCodecUtil");
                return null;
            }
            int i23 = i22 == 8 ? 1 : (c21744ho == null || !(c21744ho.f153272e != null || (i11 = c21744ho.f153271d) == 7 || i11 == 6)) ? 2 : 4096;
            switch (i21) {
                case 0:
                    i12 = -1;
                    break;
                case 1:
                    i12 = -1;
                    i16 = 2;
                    break;
                case 2:
                    i12 = -1;
                    i16 = 4;
                    break;
                case 3:
                    i12 = -1;
                    i16 = 8;
                    break;
                case 4:
                    i12 = -1;
                    i16 = 16;
                    break;
                case 5:
                    i12 = -1;
                    i16 = 32;
                    break;
                case 6:
                    i12 = -1;
                    i16 = 64;
                    break;
                case 7:
                    i12 = -1;
                    i16 = 128;
                    break;
                case 8:
                    i12 = -1;
                    i16 = 256;
                    break;
                case 9:
                    i12 = -1;
                    i16 = 512;
                    break;
                case 10:
                    i12 = -1;
                    i16 = 1024;
                    break;
                case 11:
                    i12 = -1;
                    i16 = C13781a.f101803n;
                    break;
                case 12:
                    i12 = -1;
                    i16 = 4096;
                    break;
                case 13:
                    i12 = -1;
                    i16 = Segment.SIZE;
                    break;
                case 14:
                    i12 = -1;
                    i16 = Http2.INITIAL_MAX_FRAME_SIZE;
                    break;
                case 15:
                    i12 = -1;
                    i16 = 32768;
                    break;
                case 16:
                    i12 = -1;
                    i16 = 65536;
                    break;
                case 17:
                    i16 = 131072;
                    i12 = -1;
                    break;
                case 18:
                    i16 = 262144;
                    i12 = -1;
                    break;
                case 19:
                    i16 = 524288;
                    i12 = -1;
                    break;
                case 20:
                    i16 = ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
                    i12 = -1;
                    break;
                case 21:
                    i16 = 2097152;
                    i12 = -1;
                    break;
                case 22:
                    i16 = 4194304;
                    i12 = -1;
                    break;
                case 23:
                    i16 = 8388608;
                    i12 = -1;
                    break;
                default:
                    i12 = -1;
                    i16 = -1;
                    break;
            }
            if (i16 != i12) {
                return new Pair<>(Integer.valueOf(i23), Integer.valueOf(i16));
            }
            hn0.m137068a("Unknown AV1 level: ", i21, "MediaCodecUtil");
            return null;
        } catch (NumberFormatException unused4) {
            ar0.m134080a("Ignoring malformed AV1 codec string: ", str9, "MediaCodecUtil");
            return null;
        }
    }
}
