package com.mbridge.msdk.newreward.function.p296c.p299c;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p306h.C16787c;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.y */
/* JADX INFO: loaded from: classes12.dex */
public final class C16720y extends AbstractC16712q implements OnDownloadStateListener<C16686b>, OnProgressStateListener<C16686b> {

    /* JADX INFO: renamed from: a */
    private final C16686b f124605a;

    /* JADX INFO: renamed from: b */
    private final C16685a f124606b;

    /* JADX INFO: renamed from: c */
    private final C16709n f124607c;

    /* JADX INFO: renamed from: d */
    private final String f124608d;

    /* JADX INFO: renamed from: e */
    private final String f124609e;

    /* JADX INFO: renamed from: f */
    private final String f124610f;

    /* JADX INFO: renamed from: h */
    private final int f124612h;

    /* JADX INFO: renamed from: i */
    private DownloadRequest f124613i;

    /* JADX INFO: renamed from: j */
    private InterfaceC16719x f124614j;

    /* JADX INFO: renamed from: g */
    private boolean f124611g = false;

    /* JADX INFO: renamed from: k */
    private volatile boolean f124615k = false;

    /* JADX INFO: renamed from: l */
    private boolean f124616l = false;

    public C16720y(C16686b c16686b, C16685a c16685a, C16709n c16709n, int i3) {
        this.f124605a = c16686b;
        this.f124606b = c16685a;
        this.f124607c = c16709n;
        this.f124612h = i3;
        String strMo113972j = c16709n.mo113972j();
        this.f124608d = strMo113972j;
        String str = C16401e.m112503a(EnumC16399c.MBRIDGE_VC) + File.separator;
        this.f124609e = str;
        String strM114219a = C16787c.m114219a(strMo113972j);
        this.f124610f = strM114219a;
        String str2 = str + strM114219a;
        c16709n.m113975a(new File(str2));
        c16709n.m113957a(true);
        File file = new File(str2);
        if (file.exists() && file.isFile()) {
            c16709n.m113956a(1);
            c16709n.m113959b(true);
            c16709n.m113957a(false);
        }
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16711p
    /* JADX INFO: renamed from: a */
    public final void mo113977a(int i3, InterfaceC16719x interfaceC16719x) {
        DownloadMessage<?> downloadMessage;
        int i4;
        this.f124614j = interfaceC16719x;
        if (TextUtils.isEmpty(this.f124608d)) {
            if (this.f124607c.mo113961d()) {
                InterfaceC16719x interfaceC16719x2 = this.f124614j;
                if (interfaceC16719x2 != null) {
                    interfaceC16719x2.mo113601a(this.f124605a, this.f124606b, this);
                    this.f124614j.mo113603b(this.f124605a, this.f124606b, this);
                    return;
                }
                return;
            }
            InterfaceC16719x interfaceC16719x3 = this.f124614j;
            if (interfaceC16719x3 != null) {
                interfaceC16719x3.mo113601a(this.f124605a, this.f124606b, this);
                this.f124614j.mo113602a(this.f124605a, this.f124606b, this, new MBridgeError(5, MBridgeError.ERROR_MESSAGE_DOWNLOAD_RESOURCE_URL_ERROR));
                return;
            }
            return;
        }
        if (this.f124616l) {
            InterfaceC16719x interfaceC16719x4 = this.f124614j;
            if (interfaceC16719x4 != null) {
                interfaceC16719x4.mo113603b(this.f124605a, this.f124606b, this);
                return;
            }
            return;
        }
        this.f124615k = false;
        int videoCtnType = this.f124606b.m113847h().getVideoCtnType();
        if (i3 == 1 || (i4 = this.f124612h) == 100 || videoCtnType == 1) {
            this.f124611g = false;
            downloadMessage = new DownloadMessage<>(this.f124605a, this.f124608d, this.f124610f, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
        } else {
            this.f124611g = true;
            downloadMessage = new DownloadMessage<>(this.f124605a, this.f124608d, this.f124610f, i4, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_VIDEO);
        }
        DownloadRequest downloadRequestBuild = MBDownloadManager.getInstance().download(downloadMessage).withReadTimeout(30000L).withConnectTimeout(30000L).withWriteTimeout(30000L).withDownloadPriority(DownloadPriority.IMMEDIATE).withHttpRetryCounter(5).withDirectoryPathInternal(this.f124609e).withDownloadStateListener(this).withProgressStateListener(this).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).with("download_scene", "download_video").with("do_us_fi_re", Boolean.toString(true)).build();
        this.f124613i = downloadRequestBuild;
        downloadRequestBuild.start();
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public final void onCancelDownload(DownloadMessage<C16686b> downloadMessage) {
        if (this.f124615k) {
            InterfaceC16719x interfaceC16719x = this.f124614j;
            if (interfaceC16719x != null) {
                interfaceC16719x.mo113604b(this.f124605a, this.f124606b, this, new MBridgeError(4, MBridgeError.ERROR_MESSAGE_DOWNLOAD_DOWNLOAD_TIMEOUT));
                return;
            }
            return;
        }
        InterfaceC16719x interfaceC16719x2 = this.f124614j;
        if (interfaceC16719x2 != null) {
            interfaceC16719x2.mo113602a(this.f124605a, this.f124606b, this, new MBridgeError(2, MBridgeError.ERROR_MESSAGE_DOWNLOAD_NETWORK_ERROR));
        }
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public final void onDownloadComplete(DownloadMessage<C16686b> downloadMessage) {
        this.f124607c.m113956a(TextUtils.equals(this.f124613i.get("cache", "2"), "2") ? 2 : 1);
        this.f124607c.m113959b(true);
        this.f124607c.m113957a(false);
        this.f124616l = true;
        InterfaceC16719x interfaceC16719x = this.f124614j;
        if (interfaceC16719x != null) {
            interfaceC16719x.mo113603b(this.f124605a, this.f124606b, this);
        }
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public final void onDownloadError(DownloadMessage<C16686b> downloadMessage, DownloadError downloadError) {
        this.f124607c.m113956a(TextUtils.equals(this.f124613i.get("cache", "2"), "2") ? 2 : 1);
        this.f124607c.m113959b(false);
        this.f124607c.m113957a(false);
        MBridgeError mBridgeError = new MBridgeError(2, MBridgeError.ERROR_MESSAGE_DOWNLOAD_VIDEO_ERROR);
        mBridgeError.setException(downloadError.getException());
        InterfaceC16719x interfaceC16719x = this.f124614j;
        if (interfaceC16719x != null) {
            interfaceC16719x.mo113602a(this.f124605a, this.f124606b, this, mBridgeError);
        }
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public final void onDownloadStart(DownloadMessage<C16686b> downloadMessage) {
        InterfaceC16719x interfaceC16719x = this.f124614j;
        if (interfaceC16719x != null) {
            interfaceC16719x.mo113601a(this.f124605a, this.f124606b, this);
        }
    }

    @Override // com.mbridge.msdk.foundation.download.OnProgressStateListener
    public final void onProgress(DownloadMessage<C16686b> downloadMessage, DownloadProgress downloadProgress) {
        if (downloadProgress.getCurrentDownloadRate() >= this.f124612h) {
            this.f124607c.m113956a(TextUtils.equals(this.f124613i.get("cache", "2"), "2") ? 2 : 1);
            this.f124607c.m113959b(true);
            this.f124607c.m113957a(false);
            if (this.f124611g) {
                this.f124613i.cancel(downloadMessage);
            }
        }
    }
}
