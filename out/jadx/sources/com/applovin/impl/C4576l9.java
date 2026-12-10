package com.applovin.impl;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Charsets;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: com.applovin.impl.l9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C4576l9 implements InterfaceC5307y7 {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC5307y7.c f56048d = new InterfaceC5307y7.c() { // from class: com.applovin.impl.iz
        @Override // com.applovin.impl.InterfaceC5307y7.c
        /* JADX INFO: renamed from: a */
        public final InterfaceC5307y7 mo48879a(UUID uuid) {
            return C4576l9.m49469b(uuid);
        }
    };

    /* JADX INFO: renamed from: a */
    private final UUID f56049a;

    /* JADX INFO: renamed from: b */
    private final MediaDrm f56050b;

    /* JADX INFO: renamed from: c */
    private int f56051c;

    /* JADX INFO: renamed from: com.applovin.impl.l9$a */
    /* JADX INFO: loaded from: classes14.dex */
    private static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m49477a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }
    }

    private C4576l9(UUID uuid) {
        AbstractC4198b1.m46363a(uuid);
        AbstractC4198b1.m46367a(!AbstractC5117t2.f59160b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f56049a = uuid;
        MediaDrm mediaDrm = new MediaDrm(m49464a(uuid));
        this.f56050b = mediaDrm;
        this.f56051c = 1;
        if (AbstractC5117t2.f59162d.equals(uuid) && m49473e()) {
            m49465a(mediaDrm);
        }
    }

    /* JADX INFO: renamed from: a */
    private static C5269x6.b m49462a(UUID uuid, List list) {
        if (!AbstractC5117t2.f59162d.equals(uuid)) {
            return (C5269x6.b) list.get(0);
        }
        if (AbstractC5288xp.f60487a >= 28 && list.size() > 1) {
            C5269x6.b bVar = (C5269x6.b) list.get(0);
            int i3 = 0;
            int length = 0;
            while (true) {
                if (i3 >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        byte[] bArr2 = (byte[]) AbstractC4198b1.m46363a(((C5269x6.b) list.get(i5)).f60281f);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i4, length2);
                        i4 += length2;
                    }
                    return bVar.m53758a(bArr);
                }
                C5269x6.b bVar2 = (C5269x6.b) list.get(i3);
                byte[] bArr3 = (byte[]) AbstractC4198b1.m46363a(bVar2.f60281f);
                if (!AbstractC5288xp.m53949a((Object) bVar2.f60280d, (Object) bVar.f60280d) || !AbstractC5288xp.m53949a((Object) bVar2.f60279c, (Object) bVar.f60279c) || !AbstractC4511ji.m49070a(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i3++;
            }
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            C5269x6.b bVar3 = (C5269x6.b) list.get(i6);
            int iM49076d = AbstractC4511ji.m49076d((byte[]) AbstractC4198b1.m46363a(bVar3.f60281f));
            int i7 = AbstractC5288xp.f60487a;
            if (i7 < 23 && iM49076d == 0) {
                return bVar3;
            }
            if (i7 >= 23 && iM49076d == 1) {
                return bVar3;
            }
        }
        return (C5269x6.b) list.get(0);
    }

    /* JADX INFO: renamed from: a */
    private static String m49463a(UUID uuid, String str) {
        return (AbstractC5288xp.f60487a < 26 && AbstractC5117t2.f59161c.equals(uuid) && (MimeTypes.VIDEO_MP4.equals(str) || MimeTypes.AUDIO_MP4.equals(str))) ? C16907C.CENC_TYPE_cenc : str;
    }

    /* JADX INFO: renamed from: a */
    private static UUID m49464a(UUID uuid) {
        return (AbstractC5288xp.f60487a >= 27 || !AbstractC5117t2.f59161c.equals(uuid)) ? uuid : AbstractC5117t2.f59160b;
    }

    /* JADX INFO: renamed from: a */
    private static void m49465a(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49467a(InterfaceC5307y7.b bVar, MediaDrm mediaDrm, byte[] bArr, int i3, int i4, byte[] bArr2) {
        bVar.mo53743a(this, bArr, i3, i4, bArr2);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m49468a(UUID uuid, byte[] bArr) {
        return AbstractC5117t2.f59161c.equals(uuid) ? AbstractC4460i3.m48681a(bArr) : bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC5307y7 m49469b(UUID uuid) {
        try {
            return m49471c(uuid);
        } catch (C5103sp unused) {
            AbstractC4791oc.m50447b("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new C4353f7();
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
    /* JADX INFO: renamed from: b */
    private static byte[] m49470b(UUID uuid, byte[] bArr) {
        byte[] bArrM49073a;
        UUID uuid2 = AbstractC5117t2.f59163e;
        if (uuid2.equals(uuid)) {
            byte[] bArrM49073a2 = AbstractC4511ji.m49073a(bArr, uuid);
            if (bArrM49073a2 != null) {
                bArr = bArrM49073a2;
            }
            bArr = AbstractC4511ji.m49071a(uuid2, m49474e(bArr));
        }
        if (AbstractC5288xp.f60487a < 23 && AbstractC5117t2.f59162d.equals(uuid)) {
            bArrM49073a = AbstractC4511ji.m49073a(bArr, uuid);
            if (bArrM49073a != null) {
                return bArrM49073a;
            }
        } else if (uuid2.equals(uuid) && "Amazon".equals(AbstractC5288xp.f60489c)) {
            String str = AbstractC5288xp.f60490d;
            if ("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) {
                bArrM49073a = AbstractC4511ji.m49073a(bArr, uuid);
                if (bArrM49073a != null) {
                    return bArrM49073a;
                }
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public static C4576l9 m49471c(UUID uuid) throws C5103sp {
        try {
            return new C4576l9(uuid);
        } catch (UnsupportedSchemeException e3) {
            throw new C5103sp(1, e3);
        } catch (Exception e4) {
            throw new C5103sp(2, e4);
        }
    }

    /* JADX INFO: renamed from: e */
    private static boolean m49473e() {
        return "ASUS_Z00AD".equals(AbstractC5288xp.f60490d);
    }

    /* JADX INFO: renamed from: e */
    private static byte[] m49474e(byte[] bArr) {
        C4177ah c4177ah = new C4177ah(bArr);
        int iM46101m = c4177ah.m46101m();
        short sM46103o = c4177ah.m46103o();
        short sM46103o2 = c4177ah.m46103o();
        if (sM46103o != 1 || sM46103o2 != 1) {
            AbstractC4791oc.m50450c("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sM46103o3 = c4177ah.m46103o();
        Charset charset = Charsets.UTF_16LE;
        String strM46078a = c4177ah.m46078a(sM46103o3, charset);
        if (strM46078a.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strM46078a.indexOf("</DATA>");
        if (iIndexOf == -1) {
            AbstractC4791oc.m50452d("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strM46078a.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strM46078a.substring(iIndexOf);
        int i3 = iM46101m + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i3);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i3);
        byteBufferAllocate.putShort(sM46103o);
        byteBufferAllocate.putShort(sM46103o2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: a */
    public InterfaceC5307y7.a mo47778a(byte[] bArr, List list, int i3, HashMap map) throws NotProvisionedException {
        C5269x6.b bVarM49462a;
        byte[] bArrM49470b;
        String strM49463a;
        if (list != null) {
            bVarM49462a = m49462a(this.f56049a, list);
            bArrM49470b = m49470b(this.f56049a, (byte[]) AbstractC4198b1.m46363a(bVarM49462a.f60281f));
            strM49463a = m49463a(this.f56049a, bVarM49462a.f60280d);
        } else {
            bVarM49462a = null;
            bArrM49470b = null;
            strM49463a = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f56050b.getKeyRequest(bArr, bArrM49470b, strM49463a, i3, map);
        byte[] bArrM49468a = m49468a(this.f56049a, keyRequest.getData());
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && bVarM49462a != null && !TextUtils.isEmpty(bVarM49462a.f60279c)) {
            defaultUrl = bVarM49462a.f60279c;
        }
        return new InterfaceC5307y7.a(bArrM49468a, defaultUrl, AbstractC5288xp.f60487a >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public String m49475a(String str) {
        return this.f56050b.getPropertyString(str);
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: a */
    public synchronized void mo47779a() {
        int i3 = this.f56051c - 1;
        this.f56051c = i3;
        if (i3 == 0) {
            this.f56050b.release();
        }
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: a */
    public void mo47780a(final InterfaceC5307y7.b bVar) {
        this.f56050b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: com.applovin.impl.hz
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i3, int i4, byte[] bArr2) {
                this.f55021a.m49467a(bVar, mediaDrm, bArr, i3, i4, bArr2);
            }
        });
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: a */
    public void mo47781a(byte[] bArr) throws DeniedByServerException {
        this.f56050b.provideProvisionResponse(bArr);
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: a */
    public void mo47782a(byte[] bArr, byte[] bArr2) {
        this.f56050b.restoreKeys(bArr, bArr2);
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: a */
    public boolean mo47783a(byte[] bArr, String str) {
        if (AbstractC5288xp.f60487a >= 31) {
            return a.m49477a(this.f56050b, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f56049a, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: b */
    public InterfaceC5307y7.d mo47784b() {
        MediaDrm.ProvisionRequest provisionRequest = this.f56050b.getProvisionRequest();
        return new InterfaceC5307y7.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: b */
    public Map mo47785b(byte[] bArr) {
        return this.f56050b.queryKeyStatus(bArr);
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: b */
    public byte[] mo47786b(byte[] bArr, byte[] bArr2) {
        if (AbstractC5117t2.f59161c.equals(this.f56049a)) {
            bArr2 = AbstractC4460i3.m48683b(bArr2);
        }
        return this.f56050b.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: c */
    public int mo47787c() {
        return 2;
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: c */
    public void mo47788c(byte[] bArr) {
        this.f56050b.closeSession(bArr);
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: d */
    public byte[] mo47790d() {
        return this.f56050b.openSession();
    }

    @Override // com.applovin.impl.InterfaceC5307y7
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C4539k9 mo47789d(byte[] bArr) {
        return new C4539k9(m49464a(this.f56049a), bArr, AbstractC5288xp.f60487a < 21 && AbstractC5117t2.f59162d.equals(this.f56049a) && "L3".equals(m49475a("securityLevel")));
    }
}
