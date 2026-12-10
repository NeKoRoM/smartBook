package com.monetization.ads.exo.drm;

import android.annotation.SuppressLint;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.yandex.mobile.ads.impl.C21557em;
import com.yandex.mobile.ads.impl.C21988le;
import com.yandex.mobile.ads.impl.C22074mk;
import com.yandex.mobile.ads.impl.InterfaceC22338qs;
import com.yandex.mobile.ads.impl.c12;
import com.yandex.mobile.ads.impl.ca1;
import com.yandex.mobile.ads.impl.gg1;
import com.yandex.mobile.ads.impl.lc1;
import com.yandex.mobile.ads.impl.oo0;
import com.yandex.mobile.ads.impl.s80;
import com.yandex.mobile.ads.impl.sg1;
import com.yandex.mobile.ads.impl.t80;
import com.yandex.mobile.ads.impl.u12;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.n */
/* JADX INFO: loaded from: classes9.dex */
@RequiresApi
public final class C17593n implements InterfaceC17591m {

    /* JADX INFO: renamed from: d */
    private static final t80 f127467d = gg1.m136690b();

    /* JADX INFO: renamed from: e */
    public static final InterfaceC17591m.c f127468e = new InterfaceC17591m.c() { // from class: com.monetization.ads.exo.drm.l0
        @Override // com.monetization.ads.exo.drm.InterfaceC17591m.c
        /* JADX INFO: renamed from: a */
        public final InterfaceC17591m mo116221a(UUID uuid) {
            return C17593n.m116229b(uuid);
        }
    };

    /* JADX INFO: renamed from: a */
    private final UUID f127469a;

    /* JADX INFO: renamed from: b */
    private final MediaDrm f127470b;

    /* JADX INFO: renamed from: c */
    private int f127471c;

    /* JADX INFO: renamed from: com.monetization.ads.exo.drm.n$a */
    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static class a {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m116234a(MediaDrm mediaDrm, byte[] bArr, lc1 lc1Var) {
            LogSessionId logSessionIdM138513a = lc1Var.m138513a();
            if (logSessionIdM138513a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            MediaDrm.PlaybackComponent playbackComponent = mediaDrm.getPlaybackComponent(bArr);
            playbackComponent.getClass();
            playbackComponent.setLogSessionId(logSessionIdM138513a);
        }

        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static boolean m116235a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }
    }

    private C17593n(UUID uuid) throws UnsupportedSchemeException {
        C21988le.m138527a(uuid);
        C21988le.m138530a("Use C.CLEARKEY_UUID instead", !C22074mk.f155558b.equals(uuid));
        this.f127469a = uuid;
        MediaDrm mediaDrm = new MediaDrm(m116226a(uuid));
        this.f127470b = mediaDrm;
        this.f127471c = 1;
        if (C22074mk.f155560d.equals(uuid) && m116232d()) {
            m116227a(mediaDrm);
        }
    }

    /* JADX INFO: renamed from: a */
    private static UUID m116226a(UUID uuid) {
        return (u12.f159069a >= 27 || !C22074mk.f155559c.equals(uuid)) ? uuid : C22074mk.f155558b;
    }

    /* JADX INFO: renamed from: a */
    private static void m116227a(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m116228a(InterfaceC17591m.b bVar, MediaDrm mediaDrm, byte[] bArr, int i3, int i4, byte[] bArr2) {
        C17571c.c cVar = C17571c.this.f127419y;
        cVar.getClass();
        cVar.obtainMessage(i3, bArr).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC17591m m116229b(UUID uuid) {
        try {
            return m116230c(uuid);
        } catch (c12 unused) {
            oo0.m139503b("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new C17587k();
        }
    }

    /* JADX INFO: renamed from: c */
    public static C17593n m116230c(UUID uuid) throws c12 {
        try {
            return new C17593n(uuid);
        } catch (UnsupportedSchemeException e3) {
            throw new c12(e3);
        } catch (Exception e4) {
            throw new c12(e4);
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m116232d() {
        return f127467d.m141030a().equals(u12.f159072d);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x008f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0209  */
    /* JADX WARN: Code duplicated, block: B:83:0x020f  */
    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: a */
    public final InterfaceC17591m.a mo116207a(byte[] bArr, @Nullable List<DrmInitData.SchemeData> list, int i3, @Nullable HashMap<String, String> map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeData;
        byte[] bArr2;
        String str;
        int i4;
        int i5;
        byte[] bArrM140716a;
        if (list != null) {
            if (!C22074mk.f155560d.equals(this.f127469a)) {
                schemeData = list.get(0);
            } else if (u12.f159069a < 28 || list.size() <= 1) {
                i4 = 0;
                while (true) {
                    if (i4 < list.size()) {
                        schemeData = list.get(0);
                        break;
                    }
                    DrmInitData.SchemeData schemeData2 = list.get(i4);
                    byte[] bArr3 = schemeData2.f127362f;
                    bArr3.getClass();
                    int iM140719d = sg1.m140719d(bArr3);
                    i5 = u12.f159069a;
                    if ((i5 >= 23 && iM140719d == 0) || (i5 >= 23 && iM140719d == 1)) {
                        schemeData = schemeData2;
                        break;
                    }
                }
            } else {
                DrmInitData.SchemeData schemeData3 = list.get(0);
                int i6 = 0;
                int length = 0;
                while (true) {
                    if (i6 < list.size()) {
                        DrmInitData.SchemeData schemeData4 = list.get(i6);
                        byte[] bArr4 = schemeData4.f127362f;
                        bArr4.getClass();
                        if (!u12.m141302a(schemeData4.f127361e, schemeData3.f127361e) || !u12.m141302a(schemeData4.f127360d, schemeData3.f127360d) || !sg1.m140715a(bArr4)) {
                            i4 = 0;
                            while (true) {
                                if (i4 < list.size()) {
                                    schemeData = list.get(0);
                                    break;
                                }
                                DrmInitData.SchemeData schemeData5 = list.get(i4);
                                byte[] bArr5 = schemeData5.f127362f;
                                bArr5.getClass();
                                int iM140719d2 = sg1.m140719d(bArr5);
                                i5 = u12.f159069a;
                                i4 = i5 >= 23 ? i4 + 1 : i4 + 1;
                                schemeData = schemeData5;
                                break;
                            }
                        }
                        length += bArr4.length;
                        i6++;
                    } else {
                        byte[] bArr6 = new byte[length];
                        int i7 = 0;
                        for (int i8 = 0; i8 < list.size(); i8++) {
                            byte[] bArr7 = list.get(i8).f127362f;
                            bArr7.getClass();
                            int length2 = bArr7.length;
                            System.arraycopy(bArr7, 0, bArr6, i7, length2);
                            i7 += length2;
                        }
                        schemeData = new DrmInitData.SchemeData(schemeData3.f127359c, schemeData3.f127360d, schemeData3.f127361e, bArr6);
                    }
                }
            }
            UUID uuid = this.f127469a;
            byte[] bArrArray = schemeData.f127362f;
            bArrArray.getClass();
            UUID uuid2 = C22074mk.f155561e;
            if (uuid2.equals(uuid)) {
                byte[] bArrM140716a2 = sg1.m140716a(uuid, bArrArray);
                if (bArrM140716a2 != null) {
                    bArrArray = bArrM140716a2;
                }
                ca1 ca1Var = new ca1(bArrArray);
                int iM134773k = ca1Var.m134773k();
                short sM134775m = ca1Var.m134775m();
                short sM134775m2 = ca1Var.m134775m();
                if (sM134775m == 1 && sM134775m2 == 1) {
                    short sM134775m3 = ca1Var.m134775m();
                    Charset charset = C21557em.f152020d;
                    String strM134754a = ca1Var.m134754a(sM134775m3, charset);
                    if (!strM134754a.contains("<LA_URL>")) {
                        int iIndexOf = strM134754a.indexOf("</DATA>");
                        if (iIndexOf == -1) {
                            oo0.m139506d("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String str2 = strM134754a.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strM134754a.substring(iIndexOf);
                        int i9 = iM134773k + 52;
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i9);
                        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferAllocate.putInt(i9);
                        byteBufferAllocate.putShort(sM134775m);
                        byteBufferAllocate.putShort(sM134775m2);
                        byteBufferAllocate.putShort((short) (str2.length() * 2));
                        byteBufferAllocate.put(str2.getBytes(charset));
                        bArrArray = byteBufferAllocate.array();
                    }
                } else {
                    oo0.m139505c("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                int length3 = (bArrArray != null ? bArrArray.length : 0) + 32;
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(length3);
                byteBufferAllocate2.putInt(length3);
                byteBufferAllocate2.putInt(1886614376);
                byteBufferAllocate2.putInt(0);
                byteBufferAllocate2.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate2.putLong(uuid2.getLeastSignificantBits());
                if (bArrArray != null && bArrArray.length != 0) {
                    byteBufferAllocate2.putInt(bArrArray.length);
                    byteBufferAllocate2.put(bArrArray);
                }
                bArrArray = byteBufferAllocate2.array();
            }
            int i10 = u12.f159069a;
            if (i10 < 23 && C22074mk.f155560d.equals(uuid)) {
                bArrM140716a = sg1.m140716a(uuid, bArrArray);
                if (bArrM140716a != null) {
                    bArrArray = bArrM140716a;
                }
            } else if (uuid2.equals(uuid)) {
                f127467d.getClass();
                byte[] bArrDecode = Base64.decode("QW1hem9u", 0);
                Intrinsics.m151743i(bArrDecode, "decode(...)");
                Charset charset2 = Charsets.UTF_8;
                if (new String(bArrDecode, charset2).equals(u12.f159071c)) {
                    byte[] bArrDecode2 = Base64.decode("QUZUQg==", 0);
                    Intrinsics.m151743i(bArrDecode2, "decode(...)");
                    String str3 = new String(bArrDecode2, charset2);
                    String str4 = u12.f159072d;
                    if (str3.equals(str4)) {
                        bArrM140716a = sg1.m140716a(uuid, bArrArray);
                        if (bArrM140716a != null) {
                            bArrArray = bArrM140716a;
                        }
                    } else {
                        byte[] bArrDecode3 = Base64.decode("QUZUUw==", 0);
                        Intrinsics.m151743i(bArrDecode3, "decode(...)");
                        if (new String(bArrDecode3, charset2).equals(str4)) {
                            bArrM140716a = sg1.m140716a(uuid, bArrArray);
                            if (bArrM140716a != null) {
                                bArrArray = bArrM140716a;
                            }
                        } else {
                            byte[] bArrDecode4 = Base64.decode("QUZUTQ==", 0);
                            Intrinsics.m151743i(bArrDecode4, "decode(...)");
                            if (new String(bArrDecode4, charset2).equals(str4)) {
                                bArrM140716a = sg1.m140716a(uuid, bArrArray);
                                if (bArrM140716a != null) {
                                    bArrArray = bArrM140716a;
                                }
                            } else {
                                byte[] bArrDecode5 = Base64.decode("QUZUVA==", 0);
                                Intrinsics.m151743i(bArrDecode5, "decode(...)");
                                if (new String(bArrDecode5, charset2).equals(str4)) {
                                    bArrM140716a = sg1.m140716a(uuid, bArrArray);
                                    if (bArrM140716a != null) {
                                        bArrArray = bArrM140716a;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            UUID uuid3 = this.f127469a;
            String str5 = schemeData.f127361e;
            if (i10 < 26 && C22074mk.f155559c.equals(uuid3) && (MimeTypes.VIDEO_MP4.equals(str5) || MimeTypes.AUDIO_MP4.equals(str5))) {
                str5 = C16907C.CENC_TYPE_cenc;
            }
            byte[] bArr8 = bArrArray;
            str = str5;
            bArr2 = bArr8;
        } else {
            schemeData = null;
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f127470b.getKeyRequest(bArr, bArr2, str, i3, map);
        UUID uuid4 = this.f127469a;
        byte[] data = keyRequest.getData();
        if (C22074mk.f155559c.equals(uuid4) && u12.f159069a < 27) {
            Charset charset3 = C21557em.f152019c;
            data = new String(data, charset3).replace('+', '-').replace('/', '_').getBytes(charset3);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && schemeData != null && !TextUtils.isEmpty(schemeData.f127360d)) {
            defaultUrl = schemeData.f127360d;
        }
        if (u12.f159069a >= 23) {
            keyRequest.getRequestType();
        }
        return new InterfaceC17591m.a(defaultUrl, data);
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public final InterfaceC17591m.d mo116208a() {
        MediaDrm.ProvisionRequest provisionRequest = this.f127470b.getProvisionRequest();
        return new InterfaceC17591m.d(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public final Map<String, String> mo116209a(byte[] bArr) {
        return this.f127470b.queryKeyStatus(bArr);
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public final void mo116210a(@Nullable final InterfaceC17591m.b bVar) {
        this.f127470b.setOnEventListener(new MediaDrm.OnEventListener() { // from class: com.monetization.ads.exo.drm.m0
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i3, int i4, byte[] bArr2) {
                this.f127465a.m116228a(bVar, mediaDrm, bArr, i3, i4, bArr2);
            }
        });
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public final void mo116211a(byte[] bArr, lc1 lc1Var) {
        if (u12.f159069a >= 31) {
            try {
                a.m116234a(this.f127470b, bArr, lc1Var);
            } catch (UnsupportedOperationException unused) {
                oo0.m139506d("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public final void mo116212a(byte[] bArr, byte[] bArr2) {
        this.f127470b.restoreKeys(bArr, bArr2);
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: a */
    public final boolean mo116213a(String str, byte[] bArr) {
        if (u12.f159069a >= 31) {
            return a.m116235a(this.f127470b, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f127469a, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: b */
    public final int mo116214b() {
        return 2;
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: b */
    public final void mo116215b(byte[] bArr) {
        this.f127470b.closeSession(bArr);
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    @Nullable
    /* JADX INFO: renamed from: b */
    public final byte[] mo116216b(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (C22074mk.f155559c.equals(this.f127469a)) {
            bArr2 = C17567a.m116090a(bArr2);
        }
        return this.f127470b.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: c */
    public final void mo116217c(byte[] bArr) throws DeniedByServerException {
        this.f127470b.provideProvisionResponse(bArr);
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: c */
    public final byte[] mo116218c() throws MediaDrmException {
        return this.f127470b.openSession();
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    /* JADX INFO: renamed from: d */
    public final InterfaceC22338qs mo116219d(byte[] bArr) throws MediaCryptoException {
        return new s80(m116226a(this.f127469a), bArr, u12.f159069a < 21 && C22074mk.f155560d.equals(this.f127469a) && "L3".equals(this.f127470b.getPropertyString("securityLevel")));
    }

    @Override // com.monetization.ads.exo.drm.InterfaceC17591m
    public final synchronized void release() {
        int i3 = this.f127471c - 1;
        this.f127471c = i3;
        if (i3 == 0) {
            this.f127470b.release();
        }
    }
}
