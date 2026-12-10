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
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.command.C16727c;
import com.mbridge.msdk.newreward.function.command.C16728d;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p306h.C16787c;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.r */
/* JADX INFO: loaded from: classes11.dex */
abstract class AbstractC16713r extends AbstractC16712q implements OnDownloadStateListener<C16686b>, OnProgressStateListener<C16686b> {

    /* JADX INFO: renamed from: a */
    private final C16686b f124580a;

    /* JADX INFO: renamed from: b */
    private final C16685a f124581b;

    /* JADX INFO: renamed from: c */
    private final AbstractC16697b f124582c;

    /* JADX INFO: renamed from: d */
    private final String f124583d;

    /* JADX INFO: renamed from: e */
    private final String f124584e;

    /* JADX INFO: renamed from: f */
    private DownloadRequest<?> f124585f;

    /* JADX INFO: renamed from: g */
    private final String f124586g;

    /* JADX INFO: renamed from: h */
    private InterfaceC16719x f124587h;

    /* JADX INFO: renamed from: i */
    private final String f124588i;

    /* JADX INFO: renamed from: j */
    private boolean f124589j;

    protected AbstractC16713r(C16686b c16686b, C16685a c16685a, AbstractC16697b abstractC16697b) {
        this.f124589j = false;
        this.f124580a = c16686b;
        this.f124581b = c16685a;
        this.f124582c = abstractC16697b;
        String strMo113972j = abstractC16697b.mo113972j();
        this.f124583d = strMo113972j;
        String str = C16401e.m112503a(EnumC16399c.MBRIDGE_700_XML) + File.separator;
        this.f124588i = str;
        String strM114219a = C16787c.m114219a(strMo113972j);
        this.f124584e = strM114219a;
        String str2 = str + strM114219a.replace(".zip", "").replace(".xml", "");
        this.f124586g = str2;
        abstractC16697b.m113957a(true);
        File fileM113978a = m113978a(str2);
        if (fileM113978a == null || !fileM113978a.exists()) {
            return;
        }
        this.f124589j = true;
        abstractC16697b.m113956a(1);
        abstractC16697b.m113964a(fileM113978a);
        abstractC16697b.m113959b(true);
        abstractC16697b.m113957a(false);
    }

    /* JADX INFO: renamed from: a */
    private File m113978a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str + ".xml");
        return (file.isFile() && file.exists()) ? file : m113979b(str);
    }

    /* JADX INFO: renamed from: b */
    private File m113979b(String str) throws Throwable {
        String strM114218a = C16787c.m114218a(new File(str + File.separator + "template_config.json"));
        if (TextUtils.isEmpty(strM114218a)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(strM114218a);
            if (jSONArray.length() == 0) {
                return null;
            }
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("xml_type", "");
                    if (!TextUtils.isEmpty(strOptString) && TextUtils.equals(strOptString, mo113981b())) {
                        File file = new File(str + File.separator + jSONObjectOptJSONObject.optString("name", ""));
                        if (file.exists()) {
                            return file;
                        }
                    }
                }
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112964a("MBridgeDownloader", "findTemplateFile: " + e3.getMessage());
            }
        }
        return null;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16711p
    /* JADX INFO: renamed from: a */
    public void mo113977a(int i3, InterfaceC16719x interfaceC16719x) {
        this.f124587h = interfaceC16719x;
        if (interfaceC16719x != null) {
            interfaceC16719x.mo113601a(this.f124580a, this.f124581b, this);
        }
        if (mo113980a()) {
            if (interfaceC16719x != null) {
                interfaceC16719x.mo113603b(this.f124580a, this.f124581b, this);
                return;
            }
            return;
        }
        if (this.f124589j) {
            if (interfaceC16719x != null) {
                interfaceC16719x.mo113603b(this.f124580a, this.f124581b, this);
            }
        } else {
            if (!TextUtils.isEmpty(this.f124583d)) {
                DownloadRequest<?> downloadRequestBuild = MBDownloadManager.getInstance().download(new DownloadMessage<>(this.f124580a, this.f124583d, this.f124584e, 100, DownloadResourceType.DOWNLOAD_RESOURCE_TYPE_ZIP)).withReadTimeout(30000L).withConnectTimeout(30000L).withWriteTimeout(30000L).withDownloadPriority(DownloadPriority.HIGH).withHttpRetryCounter(5).withDirectoryPathInternal(this.f124588i).withDownloadStateListener(this).withProgressStateListener(this).withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS).with("download_scene", "download_dynamic_view").with("do_us_fi_re", Boolean.toString(true)).build();
                this.f124585f = downloadRequestBuild;
                downloadRequestBuild.start();
                return;
            }
            if (this.f124582c.mo113961d()) {
                if (interfaceC16719x != null) {
                    interfaceC16719x.mo113603b(this.f124580a, this.f124581b, this);
                }
            } else if (interfaceC16719x != null) {
                interfaceC16719x.mo113602a(this.f124580a, this.f124581b, this, new MBridgeError(5, MBridgeError.ERROR_MESSAGE_DOWNLOAD_RESOURCE_URL_ERROR));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract boolean mo113980a();

    /* JADX INFO: renamed from: b */
    protected abstract String mo113981b();

    /* JADX INFO: renamed from: c */
    public C16685a mo113982c() {
        return this.f124581b;
    }

    /* JADX INFO: renamed from: d */
    public C16686b mo113983d() {
        return this.f124580a;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC16696a<?> mo113984e() {
        return this.f124582c;
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public void onCancelDownload(DownloadMessage<C16686b> downloadMessage) {
        this.f124582c.m113956a(TextUtils.equals(this.f124585f.get("cache", "2"), "2") ? 2 : 1);
        this.f124582c.m113959b(false);
        this.f124582c.m113957a(false);
        if (this.f124582c.mo113961d()) {
            InterfaceC16719x interfaceC16719x = this.f124587h;
            if (interfaceC16719x != null) {
                interfaceC16719x.mo113603b(this.f124580a, this.f124581b, this);
                return;
            }
            return;
        }
        InterfaceC16719x interfaceC16719x2 = this.f124587h;
        if (interfaceC16719x2 != null) {
            interfaceC16719x2.mo113602a(this.f124580a, this.f124581b, this, new MBridgeError(4, MBridgeError.ERROR_MESSAGE_DOWNLOAD_DOWNLOAD_TIMEOUT));
        }
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public void onDownloadComplete(DownloadMessage<C16686b> downloadMessage) {
        InterfaceC16719x interfaceC16719x;
        C16686b c16686b;
        C16685a c16685a;
        MBridgeError mBridgeError;
        InterfaceC16719x interfaceC16719x2;
        try {
            try {
                MBResourceManager.getInstance().unZip(downloadMessage.getSaveFilePath(), this.f124588i);
                this.f124582c.m113956a(TextUtils.equals(this.f124585f.get("cache", "2"), "2") ? 2 : 1);
                this.f124582c.m113959b(true);
                this.f124582c.m113957a(false);
                this.f124582c.m113964a(m113978a(this.f124586g));
                this.f124582c.m113956a(2);
                C16727c c16727cM114024b = C16728d.m114020a().m114024b();
                if (c16727cM114024b != null) {
                    c16727cM114024b.m114001a(c16727cM114024b.m113995a("metrics_config_path", this.f124586g + File.separator + "metrics_config.json", "resource_type", Integer.valueOf(mo113984e().mo113971b_())), "SharePreReceiver");
                }
                if (this.f124582c.mo113961d()) {
                    interfaceC16719x2 = this.f124587h;
                    if (interfaceC16719x2 == null) {
                        return;
                    }
                    interfaceC16719x2.mo113603b(this.f124580a, this.f124581b, this);
                    return;
                }
                interfaceC16719x = this.f124587h;
                if (interfaceC16719x != null) {
                    c16686b = this.f124580a;
                    c16685a = this.f124581b;
                    mBridgeError = new MBridgeError(6, MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR);
                    interfaceC16719x.mo113602a(c16686b, c16685a, this, mBridgeError);
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112964a("MBridgeDownloader", "onDownloadComplete.unZip: " + e3.getMessage());
                }
                if (!this.f124582c.mo113961d()) {
                    interfaceC16719x = this.f124587h;
                    if (interfaceC16719x != null) {
                        c16686b = this.f124580a;
                        c16685a = this.f124581b;
                        mBridgeError = new MBridgeError(6, MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR);
                        interfaceC16719x.mo113602a(c16686b, c16685a, this, mBridgeError);
                    }
                    return;
                }
                interfaceC16719x2 = this.f124587h;
                if (interfaceC16719x2 == null) {
                }
            }
        } catch (Throwable th) {
            if (this.f124582c.mo113961d()) {
                InterfaceC16719x interfaceC16719x3 = this.f124587h;
                if (interfaceC16719x3 != null) {
                    interfaceC16719x3.mo113603b(this.f124580a, this.f124581b, this);
                }
            } else {
                InterfaceC16719x interfaceC16719x4 = this.f124587h;
                if (interfaceC16719x4 != null) {
                    interfaceC16719x4.mo113602a(this.f124580a, this.f124581b, this, new MBridgeError(6, MBridgeError.ERROR_MESSAGE_DOWNLOAD_UN_ZIP_ERROR));
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public void onDownloadError(DownloadMessage<C16686b> downloadMessage, DownloadError downloadError) {
        String str;
        this.f124582c.m113956a(TextUtils.equals(this.f124585f.get("cache", "2"), "2") ? 2 : 1);
        this.f124582c.m113959b(false);
        this.f124582c.m113957a(false);
        if (this.f124587h != null) {
            AbstractC16697b abstractC16697b = this.f124582c;
            if (abstractC16697b == null) {
                str = MBridgeError.ERROR_MESSAGE_DOWNLOAD_NETWORK_ERROR;
            } else {
                int iMo113971b_ = abstractC16697b.mo113971b_();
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
            this.f124587h.mo113602a(this.f124580a, this.f124581b, this, mBridgeError);
        }
    }

    @Override // com.mbridge.msdk.foundation.download.OnDownloadStateListener
    public void onDownloadStart(DownloadMessage<C16686b> downloadMessage) {
    }

    @Override // com.mbridge.msdk.foundation.download.OnProgressStateListener
    public void onProgress(DownloadMessage<C16686b> downloadMessage, DownloadProgress downloadProgress) {
    }
}
