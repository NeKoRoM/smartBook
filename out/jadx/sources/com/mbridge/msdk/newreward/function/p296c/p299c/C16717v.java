package com.mbridge.msdk.newreward.function.p296c.p299c;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadPriority;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResourceType;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.OnDownloadStateListener;
import com.mbridge.msdk.foundation.download.OnProgressStateListener;
import com.mbridge.msdk.foundation.download.core.DownloadRequest;
import com.mbridge.msdk.foundation.download.core.RequestBuilder;
import com.mbridge.msdk.foundation.download.download.HTMLResourceManager;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.v */
/* JADX INFO: loaded from: classes12.dex */
public final class C16717v extends AbstractC16712q implements OnDownloadStateListener<C16686b>, OnProgressStateListener<C16686b> {

    /* JADX INFO: renamed from: a */
    private final String f124590a;

    /* JADX INFO: renamed from: b */
    private final String f124591b;

    /* JADX INFO: renamed from: c */
    private final String f124592c;

    /* JADX INFO: renamed from: d */
    private final C16686b f124593d;

    /* JADX INFO: renamed from: e */
    private final C16685a f124594e;

    /* JADX INFO: renamed from: f */
    private final AbstractC16698c f124595f;

    /* JADX INFO: renamed from: g */
    private final String f124596g;

    /* JADX INFO: renamed from: h */
    private DownloadRequest<?> f124597h;

    /* JADX INFO: renamed from: i */
    private InterfaceC16719x f124598i;

    /* JADX INFO: renamed from: j */
    private boolean f124599j;

    /* JADX INFO: renamed from: k */
    private String f124600k;

    /* JADX INFO: renamed from: l */
    private boolean f124601l;

    public C16717v(C16686b c16686b, C16685a c16685a, AbstractC16698c abstractC16698c) {
        this.f124599j = false;
        this.f124601l = false;
        this.f124593d = c16686b;
        this.f124594e = c16685a;
        this.f124595f = abstractC16698c;
        String strMo113972j = abstractC16698c.mo113972j();
        this.f124596g = strMo113972j;
        if (!TextUtils.isEmpty(strMo113972j)) {
            this.f124601l = strMo113972j.contains(".zip") && strMo113972j.contains(ResourceManager.KEY_MD5FILENAME);
        }
        String strM112503a = C16401e.m112503a(this.f124601l ? EnumC16399c.MBRIDGE_700_RES : EnumC16399c.MBRIDGE_700_HTML);
        String md5 = SameMD5.getMD5(C16500aq.m113099b(strMo113972j));
        this.f124590a = md5;
        this.f124591b = strM112503a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH;
        this.f124592c = strM112503a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + md5;
        abstractC16698c.m113957a(true);
        String resDirFromCampaign = this.f124601l ? ResourceManager.getinstance().getResDirFromCampaign(strMo113972j) : HTMLResourceManager.getInstance().getHtmlContentFromUrl(strMo113972j);
        if (TextUtils.isEmpty(resDirFromCampaign)) {
            return;
        }
        this.f124599j = true;
        abstractC16698c.m113956a(1);
        abstractC16698c.m113967a(resDirFromCampaign);
        abstractC16698c.m113959b(true);
        abstractC16698c.m113957a(false);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b3  */
    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16711p
    /* JADX INFO: renamed from: a */
    public final void mo113977a(int i3, InterfaceC16719x interfaceC16719x) {
        StringBuilder sb;
        String str;
        String str2;
        this.f124598i = interfaceC16719x;
        if (interfaceC16719x != null) {
            interfaceC16719x.mo113601a(this.f124593d, this.f124594e, this);
        }
        if (this.f124599j) {
            InterfaceC16719x interfaceC16719x2 = this.f124598i;
            if (interfaceC16719x2 != null) {
                interfaceC16719x2.mo113603b(this.f124593d, this.f124594e, this);
                return;
            }
            return;
        }
        if (this.f124601l) {
            sb = new StringBuilder();
            sb.append(this.f124590a);
            str = ".zip";
        } else {
            sb = new StringBuilder();
            sb.append(this.f124590a);
            str = ".html";
        }
        sb.append(str);
        String string = sb.toString();
        this.f124600k = this.f124591b + string;
        RequestBuilder requestBuilderWithTimeout = MBDownloadManager.getInstance().download(new DownloadMessage<>(this.f124593d, this.f124596g, string, 100, this.f124601l ? DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_ZIP : DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_HTML)).withReadTimeout(30000L).withConnectTimeout(30000L).withWriteTimeout(30000L).withDownloadPriority(DownloadPriority.IMMEDIATE).withHttpRetryCounter(5).withDirectoryPathInternal(this.f124591b).withDownloadStateListener(this).withProgressStateListener(this).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        AbstractC16698c abstractC16698c = this.f124595f;
        if (abstractC16698c != null) {
            int iMo113971b_ = abstractC16698c.mo113971b_();
            if (iMo113971b_ == 2) {
                str2 = "download_template";
            } else if (iMo113971b_ == 3) {
                str2 = "download_big_template";
            } else if (iMo113971b_ != 4) {
                str2 = "un_known";
            } else {
                str2 = "download_end_card";
            }
        } else {
            str2 = "un_known";
        }
        DownloadRequest<?> downloadRequestBuild = requestBuilderWithTimeout.with("download_scene", str2).with("do_us_fi_re", Boolean.toString(true)).build();
        this.f124597h = downloadRequestBuild;
        downloadRequestBuild.start();
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public final void onCancelDownload(DownloadMessage<C16686b> downloadMessage) {
        this.f124595f.m113956a(TextUtils.equals(this.f124597h.get("cache", "2"), "2") ? 2 : 1);
        this.f124595f.m113959b(false);
        this.f124595f.m113957a(false);
        if (this.f124595f.mo113961d()) {
            InterfaceC16719x interfaceC16719x = this.f124598i;
            if (interfaceC16719x != null) {
                interfaceC16719x.mo113603b(this.f124593d, this.f124594e, this);
                return;
            }
            return;
        }
        InterfaceC16719x interfaceC16719x2 = this.f124598i;
        if (interfaceC16719x2 != null) {
            interfaceC16719x2.mo113602a(this.f124593d, this.f124594e, this, new MBridgeError(4, MBridgeError.ERROR_MESSAGE_DOWNLOAD_DOWNLOAD_TIMEOUT));
        }
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public final void onDownloadComplete(DownloadMessage<C16686b> downloadMessage) {
        InterfaceC16719x interfaceC16719x;
        String str = MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR;
        Exception exc = null;
        try {
            try {
                if (this.f124601l) {
                    MBResourceManager.getInstance().unZip(this.f124600k, this.f124592c);
                }
                String resDirFromCampaign = this.f124601l ? ResourceManager.getinstance().getResDirFromCampaign(this.f124596g) : HTMLResourceManager.getInstance().getHtmlContentFromUrl(this.f124596g);
                this.f124595f.m113959b(true);
                this.f124595f.m113957a(false);
                this.f124595f.m113956a(TextUtils.equals(this.f124597h.get("cache", "2"), "2") ? 2 : 1);
                this.f124595f.m113967a(resDirFromCampaign);
                if (this.f124595f.mo113961d()) {
                    interfaceC16719x = this.f124598i;
                    if (interfaceC16719x == null) {
                        return;
                    }
                    interfaceC16719x.mo113603b(this.f124593d, this.f124594e, this);
                    return;
                }
                InterfaceC16719x interfaceC16719x2 = this.f124598i;
                if (interfaceC16719x2 != null) {
                    interfaceC16719x2.mo113602a(this.f124593d, this.f124594e, this, new MBridgeError(6, MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR));
                }
            } catch (Exception e3) {
                exc = e3;
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112964a("MBridgeDownloader", "onDownloadComplete.unZip: " + exc.getMessage());
                }
                if (!this.f124595f.mo113961d()) {
                    if (this.f124598i != null) {
                        this.f124598i.mo113602a(this.f124593d, this.f124594e, this, new MBridgeError(6, "unzip error:" + exc.getMessage()));
                        return;
                    }
                    return;
                }
                interfaceC16719x = this.f124598i;
                if (interfaceC16719x == null) {
                }
            }
        } catch (Throwable th) {
            if (this.f124595f.mo113961d()) {
                InterfaceC16719x interfaceC16719x3 = this.f124598i;
                if (interfaceC16719x3 != null) {
                    interfaceC16719x3.mo113603b(this.f124593d, this.f124594e, this);
                }
            } else if (this.f124598i != null) {
                if (exc != null) {
                    str = "unzip error:" + exc.getMessage();
                }
                this.f124598i.mo113602a(this.f124593d, this.f124594e, this, new MBridgeError(6, str));
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public final void onDownloadError(DownloadMessage<C16686b> downloadMessage, DownloadError downloadError) {
        String str;
        this.f124595f.m113956a(TextUtils.equals(this.f124597h.get("cache", "2"), "2") ? 2 : 1);
        this.f124595f.m113959b(false);
        this.f124595f.m113957a(false);
        if (this.f124595f.mo113961d()) {
            InterfaceC16719x interfaceC16719x = this.f124598i;
            if (interfaceC16719x != null) {
                interfaceC16719x.mo113603b(this.f124593d, this.f124594e, this);
                return;
            }
            return;
        }
        if (this.f124598i != null) {
            AbstractC16698c abstractC16698c = this.f124595f;
            if (abstractC16698c == null) {
                str = MBridgeError.ERROR_MESSAGE_DOWNLOAD_NETWORK_ERROR;
            } else {
                int iMo113971b_ = abstractC16698c.mo113971b_();
                if (iMo113971b_ == 2) {
                    str = MBridgeError.ERROR_MESSAGE_DOWNLOAD_VIDEO_TEMPLATE_ERROR;
                } else if (iMo113971b_ == 3) {
                    str = MBridgeError.ERROR_MESSAGE_DOWNLOAD_BIG_TEMPLATE_ERROR;
                } else if (iMo113971b_ != 4) {
                    str = MBridgeError.ERROR_MESSAGE_DOWNLOAD_NETWORK_ERROR;
                } else {
                    str = MBridgeError.ERROR_MESSAGE_DOWNLOAD_EC_TEMPLATE_ERROR;
                }
            }
            MBridgeError mBridgeError = new MBridgeError(2, str);
            mBridgeError.setException(downloadError.getException());
            this.f124598i.mo113602a(this.f124593d, this.f124594e, this, mBridgeError);
        }
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public final void onDownloadStart(DownloadMessage<C16686b> downloadMessage) {
    }

    @Override // com.mbridge.msdk.foundation.download.OnProgressStateListener
    public final void onProgress(DownloadMessage<C16686b> downloadMessage, DownloadProgress downloadProgress) {
    }
}
