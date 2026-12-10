package androidx.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.common.C2433C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.extractor.mp4.PsshAtomUtil;
import com.google.common.base.Charsets;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes13.dex */
@RequiresApi
public final class FrameworkMediaDrm implements ExoMediaDrm {

    /* JADX INFO: renamed from: d */
    public static final ExoMediaDrm.Provider f41627d = new ExoMediaDrm.Provider() { // from class: androidx.media3.exoplayer.drm.v
        @Override // androidx.media3.exoplayer.drm.ExoMediaDrm.Provider
        /* JADX INFO: renamed from: a */
        public final ExoMediaDrm mo35002a(UUID uuid) {
            return FrameworkMediaDrm.m35018u(uuid);
        }
    };

    /* JADX INFO: renamed from: a */
    private final UUID f41628a;

    /* JADX INFO: renamed from: b */
    private final MediaDrm f41629b;

    /* JADX INFO: renamed from: c */
    private int f41630c;

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static class Api31 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static boolean m35023a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static void m35024b(MediaDrm mediaDrm, byte[] bArr, PlayerId playerId) {
            LogSessionId logSessionIdM34397a = playerId.m34397a();
            if (logSessionIdM34397a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            AbstractC2800y.m35045a(Assertions.m32644e(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdM34397a);
        }
    }

    private FrameworkMediaDrm(UUID uuid) {
        Assertions.m32644e(uuid);
        Assertions.m32641b(!C2433C.f38838b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f41628a = uuid;
        MediaDrm mediaDrm = new MediaDrm(m35014o(uuid));
        this.f41629b = mediaDrm;
        this.f41630c = 1;
        if (C2433C.f38840d.equals(uuid) && m35019v()) {
            m35015q(mediaDrm);
        }
    }

    /* JADX INFO: renamed from: j */
    private static byte[] m35009j(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        int iM32871u = parsableByteArray.m32871u();
        short sM32873w = parsableByteArray.m32873w();
        short sM32873w2 = parsableByteArray.m32873w();
        if (sM32873w != 1 || sM32873w2 != 1) {
            Log.m32764f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sM32873w3 = parsableByteArray.m32873w();
        Charset charset = Charsets.f85970e;
        String strM32837F = parsableByteArray.m32837F(sM32873w3, charset);
        if (strM32837F.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strM32837F.indexOf("</DATA>");
        if (iIndexOf == -1) {
            Log.m32767i("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strM32837F.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strM32837F.substring(iIndexOf);
        int i3 = iM32871u + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i3);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i3);
        byteBufferAllocate.putShort(sM32873w);
        byteBufferAllocate.putShort(sM32873w2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: k */
    private static String m35010k(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        return (Util.f39943a < 33 || !"https://default.url".equals(str)) ? str : "";
    }

    /* JADX INFO: renamed from: l */
    private static byte[] m35011l(UUID uuid, byte[] bArr) {
        return C2433C.f38839c.equals(uuid) ? ClearKeyUtil.m34877a(bArr) : bArr;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
    /* JADX INFO: renamed from: m */
    private static byte[] m35012m(UUID uuid, byte[] bArr) {
        byte[] bArrM37813e;
        UUID uuid2 = C2433C.f38841e;
        if (uuid2.equals(uuid)) {
            byte[] bArrM37813e2 = PsshAtomUtil.m37813e(bArr, uuid);
            if (bArrM37813e2 != null) {
                bArr = bArrM37813e2;
            }
            bArr = PsshAtomUtil.m37809a(uuid2, m35009j(bArr));
        }
        if (Util.f39943a < 23 && C2433C.f38840d.equals(uuid)) {
            bArrM37813e = PsshAtomUtil.m37813e(bArr, uuid);
            if (bArrM37813e != null) {
                return bArrM37813e;
            }
        } else if (uuid2.equals(uuid) && "Amazon".equals(Util.f39945c)) {
            String str = Util.f39946d;
            if ("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) {
                bArrM37813e = PsshAtomUtil.m37813e(bArr, uuid);
                if (bArrM37813e != null) {
                    return bArrM37813e;
                }
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: n */
    private static String m35013n(UUID uuid, String str) {
        return (Util.f39943a < 26 && C2433C.f38839c.equals(uuid) && (MimeTypes.VIDEO_MP4.equals(str) || MimeTypes.AUDIO_MP4.equals(str))) ? C16907C.CENC_TYPE_cenc : str;
    }

    /* JADX INFO: renamed from: o */
    private static UUID m35014o(UUID uuid) {
        return (Util.f39943a >= 27 || !C2433C.f38839c.equals(uuid)) ? uuid : C2433C.f38838b;
    }

    /* JADX INFO: renamed from: q */
    private static void m35015q(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    /* JADX INFO: renamed from: s */
    private static DrmInitData.SchemeData m35016s(UUID uuid, List list) {
        if (!C2433C.f38840d.equals(uuid)) {
            return (DrmInitData.SchemeData) list.get(0);
        }
        if (Util.f39943a >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) list.get(0);
            int i3 = 0;
            int length = 0;
            while (true) {
                if (i3 >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        byte[] bArr2 = (byte[]) Assertions.m32644e(((DrmInitData.SchemeData) list.get(i5)).f38887g);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i4, length2);
                        i4 += length2;
                    }
                    return schemeData.m31822a(bArr);
                }
                DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) list.get(i3);
                byte[] bArr3 = (byte[]) Assertions.m32644e(schemeData2.f38887g);
                if (!Util.m32981c(schemeData2.f38886f, schemeData.f38886f) || !Util.m32981c(schemeData2.f38885d, schemeData.f38885d) || !PsshAtomUtil.m37811c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i3++;
            }
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            DrmInitData.SchemeData schemeData3 = (DrmInitData.SchemeData) list.get(i6);
            int iM37815g = PsshAtomUtil.m37815g((byte[]) Assertions.m32644e(schemeData3.f38887g));
            int i7 = Util.f39943a;
            if (i7 < 23 && iM37815g == 0) {
                return schemeData3;
            }
            if (i7 >= 23 && iM37815g == 1) {
                return schemeData3;
            }
        }
        return (DrmInitData.SchemeData) list.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void m35017t(ExoMediaDrm.OnEventListener onEventListener, MediaDrm mediaDrm, byte[] bArr, int i3, int i4, byte[] bArr2) {
        onEventListener.mo34956a(this, bArr, i3, i4, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static /* synthetic */ ExoMediaDrm m35018u(UUID uuid) {
        try {
            return m35020w(uuid);
        } catch (UnsupportedDrmException unused) {
            Log.m32761c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new DummyExoMediaDrm();
        }
    }

    /* JADX INFO: renamed from: v */
    private static boolean m35019v() {
        return "ASUS_Z00AD".equals(Util.f39946d);
    }

    /* JADX INFO: renamed from: w */
    public static FrameworkMediaDrm m35020w(UUID uuid) throws UnsupportedDrmException {
        try {
            return new FrameworkMediaDrm(uuid);
        } catch (UnsupportedSchemeException e3) {
            throw new UnsupportedDrmException(1, e3);
        } catch (Exception e4) {
            throw new UnsupportedDrmException(2, e4);
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: a */
    public synchronized void mo34995a() {
        Assertions.m32646g(this.f41630c > 0);
        this.f41630c++;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: b */
    public int mo34996b() {
        return 2;
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public void closeSession(byte[] bArr) {
        this.f41629b.closeSession(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: d */
    public boolean mo34998d(byte[] bArr, String str) {
        if (Util.f39943a >= 31) {
            return Api31.m35023a(this.f41629b, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f41628a, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: e */
    public ExoMediaDrm.KeyRequest mo34999e(byte[] bArr, List list, int i3, HashMap map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataM35016s;
        byte[] bArrM35012m;
        String strM35013n;
        if (list != null) {
            schemeDataM35016s = m35016s(this.f41628a, list);
            bArrM35012m = m35012m(this.f41628a, (byte[]) Assertions.m32644e(schemeDataM35016s.f38887g));
            strM35013n = m35013n(this.f41628a, schemeDataM35016s.f38886f);
        } else {
            schemeDataM35016s = null;
            bArrM35012m = null;
            strM35013n = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f41629b.getKeyRequest(bArr, bArrM35012m, strM35013n, i3, map);
        byte[] bArrM35011l = m35011l(this.f41628a, keyRequest.getData());
        String strM35010k = m35010k(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strM35010k) && schemeDataM35016s != null && !TextUtils.isEmpty(schemeDataM35016s.f38885d)) {
            strM35010k = schemeDataM35016s.f38885d;
        }
        return new ExoMediaDrm.KeyRequest(bArrM35011l, strM35010k, Util.f39943a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: f */
    public void mo35000f(byte[] bArr, PlayerId playerId) {
        if (Util.f39943a >= 31) {
            try {
                Api31.m35024b(this.f41629b, bArr, playerId);
            } catch (UnsupportedOperationException unused) {
                Log.m32767i("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: g */
    public void mo35001g(final ExoMediaDrm.OnEventListener onEventListener) {
        this.f41629b.setOnEventListener(onEventListener == null ? null : new MediaDrm.OnEventListener() { // from class: androidx.media3.exoplayer.drm.w
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i3, int i4, byte[] bArr2) {
                this.f41664a.m35017t(onEventListener, mediaDrm, bArr, i3, i4, bArr2);
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public ExoMediaDrm.ProvisionRequest getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.f41629b.getProvisionRequest();
        return new ExoMediaDrm.ProvisionRequest(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public byte[] openSession() {
        return this.f41629b.openSession();
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public FrameworkCryptoConfig mo34997c(byte[] bArr) {
        return new FrameworkCryptoConfig(m35014o(this.f41628a), bArr, Util.f39943a < 21 && C2433C.f38840d.equals(this.f41628a) && "L3".equals(m35022r("securityLevel")));
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        if (C2433C.f38839c.equals(this.f41628a)) {
            bArr2 = ClearKeyUtil.m34878b(bArr2);
        }
        return this.f41629b.provideKeyResponse(bArr, bArr2);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public void provideProvisionResponse(byte[] bArr) throws DeniedByServerException {
        this.f41629b.provideProvisionResponse(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public Map queryKeyStatus(byte[] bArr) {
        return this.f41629b.queryKeyStatus(bArr);
    }

    /* JADX INFO: renamed from: r */
    public String m35022r(String str) {
        return this.f41629b.getPropertyString(str);
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public synchronized void release() {
        int i3 = this.f41630c - 1;
        this.f41630c = i3;
        if (i3 == 0) {
            this.f41629b.release();
        }
    }

    @Override // androidx.media3.exoplayer.drm.ExoMediaDrm
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        this.f41629b.restoreKeys(bArr, bArr2);
    }
}
