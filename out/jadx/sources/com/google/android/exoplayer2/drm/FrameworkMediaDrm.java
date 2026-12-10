package com.google.android.exoplayer2.drm;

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
import androidx.media3.exoplayer.drm.AbstractC2800y;
import com.google.android.exoplayer2.C9702C;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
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

/* JADX INFO: loaded from: classes9.dex */
@RequiresApi
@Deprecated
public final class FrameworkMediaDrm implements ExoMediaDrm {

    /* JADX INFO: renamed from: d */
    public static final ExoMediaDrm.Provider f75179d = new ExoMediaDrm.Provider() { // from class: com.google.android.exoplayer2.drm.u
        @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.Provider
        /* JADX INFO: renamed from: a */
        public final ExoMediaDrm mo69223a(UUID uuid) {
            return FrameworkMediaDrm.m69239u(uuid);
        }
    };

    /* JADX INFO: renamed from: a */
    private final UUID f75180a;

    /* JADX INFO: renamed from: b */
    private final MediaDrm f75181b;

    /* JADX INFO: renamed from: c */
    private int f75182c;

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static class Api31 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static boolean m69244a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static void m69245b(MediaDrm mediaDrm, byte[] bArr, PlayerId playerId) {
            LogSessionId logSessionIdM68574a = playerId.m68574a();
            if (logSessionIdM68574a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            AbstractC2800y.m35045a(Assertions.m73586e(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdM68574a);
        }
    }

    private FrameworkMediaDrm(UUID uuid) {
        Assertions.m73586e(uuid);
        Assertions.m73583b(!C9702C.f73343b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f75180a = uuid;
        MediaDrm mediaDrm = new MediaDrm(m69235o(uuid));
        this.f75181b = mediaDrm;
        this.f75182c = 1;
        if (C9702C.f73345d.equals(uuid) && m69240v()) {
            m69236q(mediaDrm);
        }
    }

    /* JADX INFO: renamed from: j */
    private static byte[] m69230j(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        int iM73872u = parsableByteArray.m73872u();
        short sM73874w = parsableByteArray.m73874w();
        short sM73874w2 = parsableByteArray.m73874w();
        if (sM73874w != 1 || sM73874w2 != 1) {
            Log.m73739f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sM73874w3 = parsableByteArray.m73874w();
        Charset charset = Charsets.f85970e;
        String strM73838F = parsableByteArray.m73838F(sM73874w3, charset);
        if (strM73838F.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strM73838F.indexOf("</DATA>");
        if (iIndexOf == -1) {
            Log.m73742i("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strM73838F.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strM73838F.substring(iIndexOf);
        int i3 = iM73872u + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i3);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i3);
        byteBufferAllocate.putShort(sM73874w);
        byteBufferAllocate.putShort(sM73874w2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: k */
    private static String m69231k(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        return (Util.f80617a == 33 && "https://default.url".equals(str)) ? "" : str;
    }

    /* JADX INFO: renamed from: l */
    private static byte[] m69232l(UUID uuid, byte[] bArr) {
        return C9702C.f73344c.equals(uuid) ? ClearKeyUtil.m69085a(bArr) : bArr;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
    /* JADX INFO: renamed from: m */
    private static byte[] m69233m(UUID uuid, byte[] bArr) {
        byte[] bArrM69748e;
        UUID uuid2 = C9702C.f73346e;
        if (uuid2.equals(uuid)) {
            byte[] bArrM69748e2 = PsshAtomUtil.m69748e(bArr, uuid);
            if (bArrM69748e2 != null) {
                bArr = bArrM69748e2;
            }
            bArr = PsshAtomUtil.m69744a(uuid2, m69230j(bArr));
        }
        if (Util.f80617a < 23 && C9702C.f73345d.equals(uuid)) {
            bArrM69748e = PsshAtomUtil.m69748e(bArr, uuid);
            if (bArrM69748e != null) {
                return bArrM69748e;
            }
        } else if (uuid2.equals(uuid) && "Amazon".equals(Util.f80619c)) {
            String str = Util.f80620d;
            if ("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) {
                bArrM69748e = PsshAtomUtil.m69748e(bArr, uuid);
                if (bArrM69748e != null) {
                    return bArrM69748e;
                }
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: n */
    private static String m69234n(UUID uuid, String str) {
        return (Util.f80617a < 26 && C9702C.f73344c.equals(uuid) && (MimeTypes.VIDEO_MP4.equals(str) || MimeTypes.AUDIO_MP4.equals(str))) ? C16907C.CENC_TYPE_cenc : str;
    }

    /* JADX INFO: renamed from: o */
    private static UUID m69235o(UUID uuid) {
        return (Util.f80617a >= 27 || !C9702C.f73344c.equals(uuid)) ? uuid : C9702C.f73343b;
    }

    /* JADX INFO: renamed from: q */
    private static void m69236q(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    /* JADX INFO: renamed from: s */
    private static DrmInitData.SchemeData m69237s(UUID uuid, List list) {
        if (!C9702C.f73345d.equals(uuid)) {
            return (DrmInitData.SchemeData) list.get(0);
        }
        if (Util.f80617a >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = (DrmInitData.SchemeData) list.get(0);
            int i3 = 0;
            int length = 0;
            while (true) {
                if (i3 >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        byte[] bArr2 = (byte[]) Assertions.m73586e(((DrmInitData.SchemeData) list.get(i5)).f75158g);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i4, length2);
                        i4 += length2;
                    }
                    return schemeData.m69184b(bArr);
                }
                DrmInitData.SchemeData schemeData2 = (DrmInitData.SchemeData) list.get(i3);
                byte[] bArr3 = (byte[]) Assertions.m73586e(schemeData2.f75158g);
                if (!Util.m74015c(schemeData2.f75157f, schemeData.f75157f) || !Util.m74015c(schemeData2.f75156d, schemeData.f75156d) || !PsshAtomUtil.m69746c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i3++;
            }
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            DrmInitData.SchemeData schemeData3 = (DrmInitData.SchemeData) list.get(i6);
            int iM69750g = PsshAtomUtil.m69750g((byte[]) Assertions.m73586e(schemeData3.f75158g));
            int i7 = Util.f80617a;
            if (i7 < 23 && iM69750g == 0) {
                return schemeData3;
            }
            if (i7 >= 23 && iM69750g == 1) {
                return schemeData3;
            }
        }
        return (DrmInitData.SchemeData) list.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public /* synthetic */ void m69238t(ExoMediaDrm.OnEventListener onEventListener, MediaDrm mediaDrm, byte[] bArr, int i3, int i4, byte[] bArr2) {
        onEventListener.mo69164a(this, bArr, i3, i4, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static /* synthetic */ ExoMediaDrm m69239u(UUID uuid) {
        try {
            return m69241w(uuid);
        } catch (UnsupportedDrmException unused) {
            Log.m73736c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new DummyExoMediaDrm();
        }
    }

    /* JADX INFO: renamed from: v */
    private static boolean m69240v() {
        return "ASUS_Z00AD".equals(Util.f80620d);
    }

    /* JADX INFO: renamed from: w */
    public static FrameworkMediaDrm m69241w(UUID uuid) throws UnsupportedDrmException {
        try {
            return new FrameworkMediaDrm(uuid);
        } catch (UnsupportedSchemeException e3) {
            throw new UnsupportedDrmException(1, e3);
        } catch (Exception e4) {
            throw new UnsupportedDrmException(2, e4);
        }
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* JADX INFO: renamed from: a */
    public synchronized void mo69216a() {
        Assertions.m73588g(this.f75182c > 0);
        this.f75182c++;
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* JADX INFO: renamed from: b */
    public int mo69217b() {
        return 2;
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void closeSession(byte[] bArr) {
        this.f75181b.closeSession(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* JADX INFO: renamed from: d */
    public boolean mo69219d(byte[] bArr, String str) {
        if (Util.f80617a >= 31) {
            return Api31.m69244a(this.f75181b, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f75180a, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* JADX INFO: renamed from: e */
    public ExoMediaDrm.KeyRequest mo69220e(byte[] bArr, List list, int i3, HashMap map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeDataM69237s;
        byte[] bArrM69233m;
        String strM69234n;
        if (list != null) {
            schemeDataM69237s = m69237s(this.f75180a, list);
            bArrM69233m = m69233m(this.f75180a, (byte[]) Assertions.m73586e(schemeDataM69237s.f75158g));
            strM69234n = m69234n(this.f75180a, schemeDataM69237s.f75157f);
        } else {
            schemeDataM69237s = null;
            bArrM69233m = null;
            strM69234n = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f75181b.getKeyRequest(bArr, bArrM69233m, strM69234n, i3, map);
        byte[] bArrM69232l = m69232l(this.f75180a, keyRequest.getData());
        String strM69231k = m69231k(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strM69231k) && schemeDataM69237s != null && !TextUtils.isEmpty(schemeDataM69237s.f75156d)) {
            strM69231k = schemeDataM69237s.f75156d;
        }
        return new ExoMediaDrm.KeyRequest(bArrM69232l, strM69231k, Util.f80617a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* JADX INFO: renamed from: f */
    public void mo69221f(final ExoMediaDrm.OnEventListener onEventListener) {
        this.f75181b.setOnEventListener(onEventListener == null ? null : new MediaDrm.OnEventListener() { // from class: com.google.android.exoplayer2.drm.v
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i3, int i4, byte[] bArr2) {
                this.f75216a.m69238t(onEventListener, mediaDrm, bArr, i3, i4, bArr2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* JADX INFO: renamed from: g */
    public void mo69222g(byte[] bArr, PlayerId playerId) {
        if (Util.f80617a >= 31) {
            try {
                Api31.m69245b(this.f75181b, bArr, playerId);
            } catch (UnsupportedOperationException unused) {
                Log.m73742i("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public ExoMediaDrm.ProvisionRequest getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.f75181b.getProvisionRequest();
        return new ExoMediaDrm.ProvisionRequest(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public byte[] openSession() {
        return this.f75181b.openSession();
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public FrameworkCryptoConfig mo69218c(byte[] bArr) {
        return new FrameworkCryptoConfig(m69235o(this.f75180a), bArr, Util.f80617a < 21 && C9702C.f73345d.equals(this.f75180a) && "L3".equals(m69243r("securityLevel")));
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        if (C9702C.f73344c.equals(this.f75180a)) {
            bArr2 = ClearKeyUtil.m69086b(bArr2);
        }
        return this.f75181b.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void provideProvisionResponse(byte[] bArr) throws DeniedByServerException {
        this.f75181b.provideProvisionResponse(bArr);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public Map queryKeyStatus(byte[] bArr) {
        return this.f75181b.queryKeyStatus(bArr);
    }

    /* JADX INFO: renamed from: r */
    public String m69243r(String str) {
        return this.f75181b.getPropertyString(str);
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public synchronized void release() {
        int i3 = this.f75182c - 1;
        this.f75182c = i3;
        if (i3 == 0) {
            this.f75181b.release();
        }
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        this.f75181b.restoreKeys(bArr, bArr2);
    }
}
